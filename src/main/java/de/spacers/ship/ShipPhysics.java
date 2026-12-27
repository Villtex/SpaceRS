package de.spacers.ship;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.joml.Matrix3d;
import org.joml.Matrix3dc;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.jspecify.annotations.Nullable;

import de.spacers.platform.Net;
import de.spacers.world.GasGiant;
import de.spacers.world.Mars;
import de.spacers.world.Neptune;
import de.spacers.world.NeptuneAir;
import de.spacers.world.SaturnRings;
import de.spacers.world.Triton;
import de.spacers.world.Uranus;
import de.spacers.world.UranusAir;
import de.spacers.world.Wind;
import de.spacers.Content;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.Identifier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Free ships: gravity, air drag and collision with the world's blocks, one tick at a time. The ship turns freely about
 * its centre of mass; spin and drift of the {@link Ship} are its velocities.
 */
public final class ShipPhysics {
    /** Seconds per tick. */
    static final double TICK = 0.05;
    // shortcut: vanilla-style drag per tick in Earth's air (terminal speed ~1.2 blocks/tick, below Ship.isJump), scaled by air density
    static final double DRAG = 0.98;
    /** Speed kept per tick while resting on the ground. */
    static final double GROUND_FRICTION = 0.5;
    /** Slower than this (blocks or degrees per tick) counts as standing still, so a resting pose stays exactly equal. */
    static final double REST = 1e-4;
    /** Push of a full Mars dust storm at mean gust, m/s² (a quarter of Mars gravity). */
    static final double WIND = 0.9;
    /** Uranus' wind at its strongest (50° latitude), m/s²; it blows harder than Jupiter's, 240 m/s (docs/planeten/uranus.md). */
    static final double URANUS_WIND = 4;

    // shortcut: density by sound type, kg per full block; a table by block or tag when mass starts to matter (Teil 6)
    private static final Map<SoundType, Double> DENSITY = Map.ofEntries(
            Map.entry(SoundType.WOOD, 600.0), Map.entry(SoundType.NETHER_WOOD, 600.0), Map.entry(SoundType.CHERRY_WOOD, 600.0),
            Map.entry(SoundType.BAMBOO_WOOD, 400.0), Map.entry(SoundType.WOOL, 100.0), Map.entry(SoundType.GLASS, 2500.0),
            Map.entry(SoundType.STONE, 2500.0), Map.entry(SoundType.DEEPSLATE, 2900.0), Map.entry(SoundType.METAL, 7800.0),
            Map.entry(SoundType.IRON, 7800.0), Map.entry(SoundType.COPPER, 8900.0), Map.entry(SoundType.ANVIL, 7800.0),
            Map.entry(SoundType.NETHERITE_BLOCK, 10000.0), Map.entry(SoundType.GRAVEL, 1600.0), Map.entry(SoundType.SAND, 1600.0));
    private static final double DEFAULT_DENSITY = 1500;

    /** Top speed in blocks per tick (30 m/s), below {@code Ship.isJump} so riders are carried, not teleported. */
    // shortcut: one cap for flight in air; space travel gets its own speeds in Teil 8/9
    static final double MAX_SPEED = 1.5;
    /** Fastest turn the cockpit's reaction wheel steers to about each ship axis, degrees per tick. */
    static final double MAX_TURN = 2;
    /** Top speed with the travel drive in open system space, blocks per tick (docs/ENTWURF.md 6.5, measured in Teil 9). */
    static final double TRAVEL_SPEED = 10;
    /** The travel drive multiplies what the engines (and wheels) push, for the same fuel. */
    static final double TRAVEL_BOOST = 10;
    /** Flight assist levels the ship by this fraction of its tilt per tick (at most {@link #MAX_TURN}). */
    static final double LEVEL_RATE = 0.1;

    /** An engine at a ship-local position, pushing the ship along {@code push} (ship-local, opposite its nozzle). */
    record Engine(Vector3d pos, Direction push, EngineBlock block) {}

    /**
     * Mass properties and the collision boxes (ship-local, from the anchor block centre) of the outer blocks; engines,
     * fuel tanks (shipyard positions), the number of cockpits (each a reaction wheel), the forward of the first one and
     * the navigation computers, jump drives and gas scoops.
     */
    record Body(RigidBody rigid, List<AABB> boxes, List<Engine> engines, List<BlockPos> tanks, int cockpits, @Nullable Direction facing,
            List<BlockPos> navs, List<BlockPos> drives, List<BlockPos> scoops) {
        /** Full thrust of the engines pushing along each ship-local direction, N. */
        double[] thrust() {
            double[] cap = new double[6];
            for (Engine e : engines) cap[e.push().ordinal()] += e.block().thrust;
            return cap;
        }
    }

    private ShipPhysics() {}

    /** Gravity on ships in this dimension, m/s^2: its {@link CelestialBody}'s; none in system space. */
    static double gravity(Level level) {
        CelestialBody body = CelestialBody.of(level);
        return body == null ? 0 : body.gravity();
    }

    /** The same less what the thick sea of Neptune carries at height y; below 0 it pushes the ship up. */
    static double gravity(Level level, double y) {
        return level.dimension() == Neptune.DIMENSION ? gravity(level) * (1 - NeptuneAir.lift(y)) : gravity(level);
    }

    /** Speed kept per tick at height y: the body's air, thinning from build height to nothing at its space boundary. */
    static double drag(Level level, double y) {
        CelestialBody body = CelestialBody.of(level);
        if (body == null) return 1;
        return 1 - (1 - DRAG) * body.airDensity() * body.thickness(level, y);
    }

    /** Mass of a block, kg: ship parts weigh what they are (not a cube of steel, Teil 15b), others by their sound type. */
    public static double density(BlockState state) {
        Double part = Parts.MASS.get(state.getBlock());
        return part != null ? part : DENSITY.getOrDefault(state.getSoundType(), DEFAULT_DENSITY);
    }

    /** The ship's mass properties with the fuel of its tanks added at the tanks (a fresh copy, no forces yet). */
    static RigidBody wet(ServerLevel level, Ship ship, Body body) {
        RigidBody rigid = new RigidBody(body.rigid());
        for (BlockPos p : body.tanks())
            if (level.getBlockEntity(p) instanceof FuelTankBlockEntity t && t.fuel() > 0) {
                Vector3d l = ship.local(p);
                rigid.addBlock(l.x, l.y, l.z, t.mass());
            }
        return rigid;
    }

    /** Loaded on first use, after the blocks are registered. */
    private static final class Parts {
        static final Map<Block, Double> MASS = Map.ofEntries(
                Map.entry(Content.ENGINE.get(), 1000.0),
                Map.entry(Content.TITANIUM_ENGINE.get(), 1500.0),
                Map.entry(Content.CARBON_ENGINE.get(), 1750.0),
                Map.entry(Content.FUSION_ENGINE.get(), 2000.0),
                Map.entry(Content.FUEL_TANK.get(), 1500.0),
                Map.entry(Content.TITANIUM_FUEL_TANK.get(), 2500.0),
                Map.entry(Content.COCKPIT.get(), 800.0),
                Map.entry(Content.NAV_COMPUTER.get(), 300.0),
                Map.entry(Content.JUMP_DRIVE.get(), 3000.0),
                Map.entry(Content.GAS_SCOOP.get(), 1200.0),
                Map.entry(Content.CABLE.get(), 50.0),
                Map.entry(Content.TITANIUM_BLOCK.get(), 4500.0),
                Map.entry(Content.TITANIUM_HULL.get(), 2000.0),
                Map.entry(Content.PRESSURE_DOOR.get(), 500.0));
    }

    /** Reads the ship's blocks from the shipyard. */
    static Body body(ServerLevel level, Ship ship) {
        RigidBody rigid = new RigidBody();
        List<AABB> boxes = new ArrayList<>();
        List<Engine> engines = new ArrayList<>();
        List<BlockPos> tanks = new ArrayList<>(), navs = new ArrayList<>(), drives = new ArrayList<>(), scoops = new ArrayList<>();
        int cockpits = 0;
        Direction facing = null;
        BlockPos.MutableBlockPos n = new BlockPos.MutableBlockPos();
        for (BlockPos p : BlockPos.betweenClosed(ship.min(), ship.max())) {
            BlockState state = level.getBlockState(p);
            if (state.isAir()) continue;
            Vector3d l = ship.local(p);
            // shortcut: every block weighs a full block (slabs, torches); scale by shape volume if it shows
            rigid.addBlock(l.x, l.y, l.z, density(state));
            if (state.getBlock() instanceof EngineBlock b) engines.add(new Engine(l, state.getValue(EngineBlock.FACING).getOpposite(), b));
            else if (state.getBlock() instanceof FuelTankBlock) tanks.add(p.immutable());
            else if (state.getBlock() instanceof CockpitBlock && cockpits++ == 0) facing = state.getValue(CockpitBlock.FACING);
            else if (state.getBlock() instanceof NavComputerBlock) navs.add(p.immutable());
            else if (state.getBlock() instanceof JumpDriveBlock) drives.add(p.immutable());
            else if (state.is(Content.GAS_SCOOP.get())) scoops.add(p.immutable());
            VoxelShape shape = state.getCollisionShape(level, p);
            if (shape.isEmpty() || !exposed(level, p, n)) continue;
            for (AABB box : shape.toAabbs()) boxes.add(box.move(l.x - 0.5, l.y - 0.5, l.z - 0.5));
        }
        return new Body(rigid, boxes, engines, tanks, cockpits, facing, navs, drives, scoops);
    }

    /** Terrain can only reach a block with a neighbour that does not fill its whole block. */
    private static boolean exposed(ServerLevel level, BlockPos p, BlockPos.MutableBlockPos n) {
        for (Direction d : Direction.values())
            if (!level.getBlockState(n.setWithOffset(p, d)).isCollisionShapeFullBlock(level, n)) return true;
        return false;
    }

    /** The target of the ship's first navigation computer that has one (Teil 14a). */
    static Optional<Identifier> target(ServerLevel level, Body body) {
        for (BlockPos p : body.navs())
            if (level.getBlockEntity(p) instanceof NavComputerBlockEntity nav && nav.target() != null) return Optional.of(nav.target());
        return Optional.empty();
    }

    /** Power in all jump drives of the ship, FE; -1 without one (Teil 14c). */
    static int jumpEnergy(ServerLevel level, Body body) {
        if (body.drives().isEmpty()) return -1;
        int sum = 0;
        for (BlockPos p : body.drives()) if (level.getBlockEntity(p) instanceof JumpDriveBlockEntity d) sum += d.energy.amount();
        return sum;
    }

    /** Fuel in all tanks of the ship that its engines can burn (kerosene, hydrogen), mB; all of it without engines. */
    static int fuel(ServerLevel level, Body body) {
        Set<Fluid> burnt = new HashSet<>();
        for (Engine e : body.engines()) burnt.add(e.block().fuel.get());
        int sum = 0;
        for (BlockPos p : body.tanks())
            if (level.getBlockEntity(p) instanceof FuelTankBlockEntity t && (burnt.isEmpty() || burnt.contains(t.tank.fluid())))
                sum += t.fuel();
        return sum;
    }

    /** Room in all tanks of the ship, mB. */
    static int capacity(ServerLevel level, Body body) {
        int sum = 0;
        for (BlockPos p : body.tanks()) if (level.getBlockState(p).getBlock() instanceof FuelTankBlock b) sum += b.capacity;
        return sum;
    }

    /** Burns up to {@code amount} mB of {@code fluid} from the tanks; returns what it got. */
    private static int burn(ServerLevel level, Body body, int amount, Fluid fluid) {
        int got = 0;
        for (BlockPos p : body.tanks()) {
            if (got >= amount) break;
            if (level.getBlockEntity(p) instanceof FuelTankBlockEntity t) got += t.tank.extract(fluid, amount - got);
        }
        return got;
    }

    /** Puts up to {@code amount} mB of {@code fluid} into the tanks (not into one holding another fuel); returns what went in. */
    static int fill(ServerLevel level, Body body, int amount, Fluid fluid) {
        int put = 0;
        for (BlockPos p : body.tanks()) {
            if (put >= amount) break;
            if (level.getBlockEntity(p) instanceof FuelTankBlockEntity t) put += t.tank.insert(fluid, amount - put);
        }
        return put;
    }

    /**
     * Engine forces and reaction wheel torque for this tick (docs/ENTWURF.md 5: thrust must beat weight to lift, no
     * fuel = no thrust). Keys of the pilot ({@code control}, may be null) push with all engines of that direction;
     * flight assist stops the motion along the other axes and holds the weight, unless the ship rests on the ground. The
     * {@link Autopilot} steers like flight assist, but to its wanted velocity instead of standing still, and yaws the
     * stronger end of the ship's engines towards the push it needs.
     */
    private static void thrust(ServerLevel level, Ship ship, Body body, RigidBody rigid, ShipyardData.@Nullable Control control,
            List<Hull> hulls) {
        Quaterniondc rot = ship.pose().rot();
        double mass = rigid.mass();
        Input in = control == null ? Input.EMPTY : control.pilot().getLastClientInput();
        int keys = control == null ? 0 : control.keys();
        Direction fwd = control != null ? control.forward() : body.facing() != null ? body.facing() : Direction.NORTH, side = fwd.getClockWise();
        Vector3d v = rot.transformInverse(new Vector3d(ship.drift().x, ship.drift().y, ship.drift().z)).div(TICK); // ship-local, m/s
        Vector3d up = rot.transformInverse(new Vector3d(0, 1, 0)); // world up, ship-local
        double boost = travelling(level, ship) ? TRAVEL_BOOST : 1;
        double[] cap = body.thrust();
        Direction strong = cap[fwd.ordinal()] >= cap[fwd.getOpposite().ordinal()] ? fwd : fwd.getOpposite();
        boolean auto = ship.autopilot(), assist = ship.assist() || auto;
        Vector3d rel = v; // velocity the engines steer to zero: the ship's own, or how far it is off the autopilot's
        if (auto) {
            double near = cap[strong.ordinal()] / mass * TICK * TICK; // blocks/tick²
            Vector3d want = Autopilot.velocity(level, ship, body, near, near * TRAVEL_BOOST);
            rel = v.sub(rot.transformInverse(want).div(TICK), new Vector3d());
        }
        for (int i = 0; i < cap.length; i++) cap[i] *= boost;
        int lift = (in.jump() ? 1 : 0) - (in.sprint() ? 1 : 0);
        boolean grounded = !auto && lift == 0 && ship.assist() && ship.drift().y == 0
                && collide(level, worldBoxes(body, ship.pose()), new Vec3(0, -0.05, 0), hulls, null).y > -0.05;
        double weight = grounded ? 0 : gravity(level, ship.pose().y()) * mass;
        double[] force = new double[6];
        // each ship axis holds its share of the weight (all of it on the up axis while level)
        double along = Thrust.axis((in.forward() ? 1 : 0) - (in.backward() ? 1 : 0), assist, dot(rel, fwd),
                weight * dot(up, fwd), mass, cap[fwd.ordinal()], cap[fwd.getOpposite().ordinal()]);
        // autopilot: the long axis pushes only once the ship has turned to within 45° of the push it lacks; pushing
        // while turning would swing the lack round with the ship
        Vector3d lack = new Vector3d(-rel.x, 0, -rel.z);
        if (auto && along != 0 && dot(lack, along > 0 ? fwd : fwd.getOpposite()) < Math.sqrt(0.5) * lack.length()) along = 0;
        axis(force, fwd, along);
        axis(force, side, Thrust.axis(0, assist, dot(rel, side), weight * dot(up, side), mass,
                cap[side.ordinal()], cap[side.getOpposite().ordinal()]));
        if (!grounded) axis(force, Direction.UP, Thrust.axis(lift, assist, rel.y, weight * up.y, mass,
                cap[Direction.UP.ordinal()], cap[Direction.DOWN.ordinal()]));

        // each engine of a direction runs at the same throttle; the boost burns no more; per fuel (kerosene, hydrogen)
        Map<Fluid, Double> demand = new HashMap<>();
        for (Engine e : body.engines()) if (force[e.push().ordinal()] > 0)
            demand.merge(e.block().fuel.get(), force[e.push().ordinal()] / cap[e.push().ordinal()] * e.block().fuelPerTick, Double::sum);
        if (!demand.isEmpty()) {
            // whole mB from the tanks, the fraction is owed to the next tick (rounding up burnt +29 % while hovering)
            Map<Fluid, Double> scale = new HashMap<>(), owed = ShipyardData.get(level).fuelOwed.computeIfAbsent(ship.plot(), p -> new HashMap<>());
            demand.forEach((fluid, d) -> {
                double due = d + owed.getOrDefault(fluid, 0.0);
                int want = (int) due, got = want > 0 ? burn(level, body, want, fluid) : 0;
                boolean dry = want > 0 ? got < want : fuel(level, body) == 0;
                owed.put(fluid, dry ? 0 : due - want);
                scale.put(fluid, want > 0 ? (double) got / want : dry ? 0 : 1);
            });
            Vector3dc com = rigid.centreOfMass();
            Vector3d centre = new Vector3d();
            double sum = 0, throttle = 0;
            for (Engine e : body.engines()) {
                if (force[e.push().ordinal()] <= 0) continue;
                double share = force[e.push().ordinal()] / cap[e.push().ordinal()] * scale.get(e.block().fuel.get());
                double f = share * e.block().thrust * boost;
                Vector3d push = rot.transform(new Vector3d(e.push().getStepX(), e.push().getStepY(), e.push().getStepZ()).mul(f));
                rigid.applyForce(push, rot.transform(e.pos().sub(com, new Vector3d())));
                centre.fma(f, e.pos());
                if (level.dimension() == Triton.DIMENSION && share > 0 && (level.getGameTime() + e.pos().hashCode()) % 4 == 0) { // its flame eats the ice
                    Vector3d nozzle = ship.pose().toWorld(e.pos()), out = push.normalize(new Vector3d()).negate();
                    Triton.flame(level, new Vec3(nozzle.x, nozzle.y, nozzle.z), new Vec3(out.x, out.y, out.z), share);
                }
                sum += f;
                throttle = Math.max(throttle, share);
            }
            if (sum > 0) Net.sendAll(level, new EnginePayload(ship.plot(), (float) throttle,
                    new org.joml.Vector3f((float) (centre.x / sum), (float) (centre.y / sum), (float) (centre.z / sum))));
        }

        // Reaction wheels, per ship axis: steer the turn rate to the pilot's keys or, with flight assist, back to level
        // (pitch, roll) and to no yaw, cancelling the engines' torque of this tick as far as the wheels can.
        // Axes (right hand): pitch about the side axis (nose up +), yaw about down (right +), roll about forward (right +).
        if (body.cockpits() == 0 || shock(level, ship) > 0) return;
        Vector3d spin = rot.transformInverse(new Vector3d(ship.spin().x, ship.spin().y, ship.spin().z)); // ship-local, degrees/tick
        Vector3d engineTorque = rot.transformInverse(new Vector3d(rigid.torque()));
        // turn that brings the ship's up back to world up, ship-local degrees/tick
        Vector3d upright = new Vector3d(0, 1, 0).cross(up);
        double tilt = Math.toDegrees(Math.atan2(upright.length(), up.y));
        if (upright.length() > 1e-9) upright.normalize(Math.min(tilt * LEVEL_RATE, MAX_TURN));
        Vector3d torque = new Vector3d();
        double torqueCap = body.cockpits() * CockpitBlock.GYRO_TORQUE * boost; // also holds the boosted engines' torque
        int[] input = {key(keys, SteerPayload.PITCH_UP, SteerPayload.PITCH_DOWN), (in.right() ? 1 : 0) - (in.left() ? 1 : 0),
                key(keys, SteerPayload.ROLL_RIGHT, SteerPayload.ROLL_LEFT)};
        Vector3d[] axes = {vec(side), new Vector3d(0, -1, 0), vec(fwd)};
        // autopilot: yaw the stronger end towards the (level) push it lacks; hold the heading while it is on course
        double yaw = 0;
        if (auto && lack.length() > Autopilot.STILL / TICK) {
            Vector3d s = vec(strong);
            yaw = Math.clamp(Math.toDegrees(Math.atan2(-s.cross(lack, new Vector3d()).y, s.dot(lack))) * LEVEL_RATE, -MAX_TURN, MAX_TURN);
        }
        Matrix3dc inertia = rigid.inertia();
        for (int i = 0; i < 3; i++) {
            if (input[i] == 0 && !assist) continue;
            Vector3d a = axes[i];
            double target = input[i] != 0 ? input[i] * MAX_TURN : i == 1 ? yaw : grounded ? 0 : upright.dot(a);
            double alpha = Math.toRadians(target - spin.dot(a)) / (TICK * TICK);
            torque.fma(Math.clamp(inertia.transform(new Vector3d(a)).dot(a) * alpha - engineTorque.dot(a), -torqueCap, torqueCap), a);
        }
        rigid.applyTorque(rot.transform(torque));
    }

    private static int key(int keys, int plus, int minus) {
        return ((keys & plus) != 0 ? 1 : 0) - ((keys & minus) != 0 ? 1 : 0);
    }

    private static Vector3d vec(Direction d) {
        return new Vector3d(d.getStepX(), d.getStepY(), d.getStepZ());
    }

    /** Travel drive (or autopilot) on and in open system space, away from every body (near one it would overshoot arrivals). */
    static boolean travelling(ServerLevel level, Ship ship) {
        return (ship.travel() || ship.autopilot()) && level.dimension() == CelestialBody.SYSTEM && Space.bodyMotion(level, ship.pose().x(), ship.pose().y(), ship.pose().z()) == null;
    }

    private static double dot(Vector3d v, Direction d) {
        return v.x * d.getStepX() + v.y * d.getStepY() + v.z * d.getStepZ();
    }

    /** Puts a force along an axis on the side of {@code d} it pushes to. */
    private static void axis(double[] force, Direction d, double f) {
        if (f > 0) force[d.ordinal()] = f;
        else if (f < 0) force[d.getOpposite().ordinal()] = -f;
    }

    /**
     * Side wind of a Mars dust storm (docs/planeten/mars.md): a gusting push towards the west on ships in the air, up to
     * {@link #WIND} m/s² (flight assist steers against it). Ships resting on the ground stay put.
     */
    private static void wind(ServerLevel level, Ship ship, Body body, RigidBody rigid, List<Hull> hulls) {
        GasGiant giant = GasGiant.of(level);
        if (giant != null) { // the bands' wind by latitude, or a storm's; nothing to rest on
            double t = level.getGameTime();
            rigid.applyForce(giant.wind(ship.pose().x(), ship.pose().z(), ship.pose().y(), t).mul(rigid.mass() * Wind.gust(t)), new Vector3d());
            if (giant == GasGiant.NEPTUNE) shock(level, ship, body, rigid);
            // the storm leviathan's whirl in its second phase (Teil 13z4)
            if (giant == GasGiant.JUPITER) rigid.applyForce(de.spacers.mob.StormLeviathan.gale(level, ship.pose().x(), ship.pose().y(), ship.pose().z()).mul(rigid.mass()), new Vector3d());
            return;
        }
        if (level.dimension() == Uranus.DIMENSION) { // by latitude; still where there is ground
            rigid.applyForce(UranusAir.wind(ship.pose().z(), ship.pose().y()).mul(URANUS_WIND * rigid.mass() * Wind.gust(level.getGameTime())), new Vector3d());
            return;
        }
        if (level.dimension() == Triton.DIMENSION || !Triton.jets(level).isEmpty()) { // a geyser throws up what is over it, its plume takes it along
            Vector3d gas = Triton.flow(level, Hull.of(ship.plot(), worldBoxes(body, ship.pose())).bounds());
            if (gas != null) {
                gas.sub(ship.drift().x, ship.drift().y, ship.drift().z).mul(GEYSER_DRAG / TICK);
                rigid.applyForce(gas.mul(rigid.mass() * Math.min(1, GEYSER / Math.max(GEYSER, gas.length()))), new Vector3d());
            }
        }
        float storm = Mars.storm(level);
        if (storm <= 0 || collide(level, worldBoxes(body, ship.pose()), new Vec3(0, -0.05, 0), hulls, null).y > -0.05) return;
        double t = level.getGameTime(), f = WIND * storm * rigid.mass();
        rigid.applyForce(new Vector3d(Wind.x(t) * f, 0, Wind.z(t) * f), new Vector3d());
    }

    /** Hardest push of a geyser on Triton on a ship, m/s², and share of the speed it lags behind the gas that it makes up each second. */
    private static final double GEYSER = 4, GEYSER_DRAG = 0.4;

    /** Share of a shock front's push on a ship that turns its bow (or stern) to it, and how hard the front throws round one it hits broadside, rad/s² at full push. */
    private static final double HEAD_ON = 0.35, THROW = 2;

    private static double shock(ServerLevel level, Ship ship) {
        return level.dimension() != Neptune.DIMENSION ? 0 : NeptuneAir.shock(ship.pose().x(), ship.pose().z(), ship.pose().y(), level.getGameTime());
    }

    /**
     * A shock front in Neptune's wind (docs/planeten/neptun.md): a jolt to the west for a ship with its bow or stern to it; one lying across it is pushed
     * harder, rolls over and swings round, and its reaction wheels do not hold it until the front is past ({@link #thrust}).
     */
    private static void shock(ServerLevel level, Ship ship, Body body, RigidBody rigid) {
        double push = shock(level, ship);
        if (push <= 0) return;
        Quaterniondc rot = ship.pose().rot();
        Vector3d bow = rot.transform(vec(body.facing() != null ? body.facing() : Direction.NORTH)), west = new Vector3d(-1, 0, 0);
        double across = Math.hypot(bow.y, bow.z);
        rigid.applyForce(new Vector3d(west).mul(push * rigid.mass() * (HEAD_ON + (1 - HEAD_ON) * across)), new Vector3d());
        // its top is pushed over to the west and its bow round with the wind
        Vector3d turn = new Vector3d(0, 1, 0).cross(west).mul(across).add(bow.cross(west)).mul(THROW * push / NeptuneAir.FRONT_PUSH);
        rigid.applyTorque(rot.transform(rigid.inertia().transform(rot.transformInverse(turn))));
    }

    /** The world boxes of another ship of the level, an obstacle like the ground ({@link #step}). */
    record Hull(int plot, List<AABB> boxes, AABB bounds) {
        static Hull of(int plot, List<AABB> boxes) {
            AABB all = boxes.get(0);
            for (AABB b : boxes) all = all.minmax(b);
            return new Hull(plot, boxes, all);
        }
    }

    /** This tick another ship stopped this one on {@code axis}: it came at {@code speed} (blocks/tick) with {@code mass} (kg). */
    record Contact(int other, Direction.Axis axis, double speed, double mass) {}

    /**
     * The ship one tick later; {@code control} is its pilot this tick, if any. The other ships' {@code hulls} stop it like
     * the ground; each axis one of them stopped goes into {@code contacts}.
     */
    static Ship step(ServerLevel level, Ship ship, Body body, ShipyardData.@Nullable Control control, List<Hull> hulls,
            List<Contact> contacts) {
        if (body.rigid().mass() <= 0 || body.boxes().isEmpty()) return ship;
        if (ship.autopilot()) ship = Autopilot.update(level, ship, body, control);
        // unloaded chunks read as empty: stand still rather than fall through the ground (before the engines burn fuel);
        // and wait until entities there tick, or riders (pilot seat, passengers) are no longer found and stay behind
        if (!loaded(level, worldBoxes(body, ship.pose()), ship.drift())) return ship;
        RigidBody rigid = wet(level, ship, body);
        Vector3dc com = rigid.centreOfMass();
        rigid.clearForces();
        rigid.applyForce(new Vector3d(0, -gravity(level, ship.pose().y()) * rigid.mass(), 0), new Vector3d());
        wind(level, ship, body, rigid, hulls);
        double drag = drag(level, ship.pose().y());
        if (!body.engines().isEmpty() || body.cockpits() > 0) thrust(level, ship, body, rigid, control, hulls);
        Vector3d a = rigid.acceleration().mul(TICK * TICK);
        Vec3 v = ship.drift().add(a.x, a.y, a.z).scale(drag);
        double max = travelling(level, ship) ? TRAVEL_SPEED : MAX_SPEED;
        if (v.length() > max) v = v.scale(max / v.length());
        Vector3d alpha = rigid.angularAcceleration(ship.pose().rot());
        Vector3d spin = new Vector3d(ship.spin().x, ship.spin().y, ship.spin().z)
                .add(Math.toDegrees(alpha.x) * TICK * TICK, Math.toDegrees(alpha.y) * TICK * TICK, Math.toDegrees(alpha.z) * TICK * TICK).mul(drag);
        // spin past what the wheel steers to, the cap that keeps riders carried (Ship.isJump: 10 degrees)
        if (spin.length() > 3 * MAX_TURN) spin.mul(3 * MAX_TURN / spin.length());

        Pose pose = ship.pose();
        if (spin.length() >= REST) {
            Pose turned = pose.turnedAround(com, spin);
            if (overlaps(level, worldBoxes(body, turned), hulls)) {
                // against the ground: still let it yaw (products of inertia tip a yawing ship a hair into the ground)
                spin.set(0, spin.y, 0);
                turned = pose.turnedAround(com, spin);
                if (overlaps(level, worldBoxes(body, turned), hulls)) spin.zero();
                else pose = turned;
            } else pose = turned;
        } else spin.zero();

        List<AABB> boxes = worldBoxes(body, pose);
        AABB all = boxes.get(0);
        for (AABB b : boxes) all = all.minmax(b);
        // below the world of a planet nothing stops a fall: stop it there (engines still lift it out), or the pose grows
        // without end; not without gravity (system space, Saturn's rings), where "down" is just another way to fly
        if (gravity(level) > 0 && all.minY < level.getMinY() - 64 && v.y < 0) v = new Vec3(v.x, 0, v.z);
        if (!loaded(level, boxes, v)) return ship;

        Direction.Axis[] axes = Direction.Axis.values();
        int[] hits = {-1, -1, -1};
        Vec3 moved = collide(level, boxes, v, hulls, hits);
        // shortcut: the knock goes through the centres, no spin from it; give ships angular impulse if glancing hits look wrong
        for (Direction.Axis axis : axes)
            if (hits[axis.ordinal()] >= 0) contacts.add(new Contact(hits[axis.ordinal()], axis, v.get(axis), rigid.mass()));
        boolean ground = v.y < 0 && moved.y != v.y && gravity(level) > 0;
        double friction = ground ? GROUND_FRICTION : 1;
        Vec3 kept = !SaturnRings.weightless(level) ? Vec3.ZERO : RingHazards.ram(level, ship, body, boxes, v, moved, hits);
        Vec3 drift = new Vec3(rest(moved.x != v.x ? kept.x : v.x * friction), rest(moved.y != v.y ? kept.y : v.y),
                rest(moved.z != v.z ? kept.z : v.z * friction));
        spin.mul(friction);
        if (spin.length() < REST) spin.zero();
        if (moved.lengthSqr() > REST * REST) pose = pose.moved(moved.x, moved.y, moved.z);
        return ship.withMotion(pose, new Vec3(spin.x, spin.y, spin.z), drift);
    }

    /** Whether the chunks the boxes reach when moving by {@code v} are loaded and their entities tick. */
    static boolean loaded(ServerLevel level, List<AABB> boxes, Vec3 v) {
        AABB all = boxes.get(0);
        for (AABB b : boxes) all = all.minmax(b);
        all = all.expandTowards(v);
        for (int cx = Mth.floor(all.minX) >> 4; cx <= Mth.floor(all.maxX) >> 4; cx++)
            for (int cz = Mth.floor(all.minZ) >> 4; cz <= Mth.floor(all.maxZ) >> 4; cz++)
                if (!level.areEntitiesActuallyLoadedAndTicking(new ChunkPos(cx, cz))) return false;
        return true;
    }

    private static double rest(double v) {
        return Math.abs(v) < REST ? 0 : v;
    }

    /** The body's boxes at {@code pose}, each widened to the axis-aligned box around it (a pure yaw keeps heights exact). */
    // shortcut: a turned box collides as its axis-aligned bounds, so near 45 degrees a ship rests on corners up to 0.2 blocks past its edge
    static List<AABB> worldBoxes(Body body, Pose pose) {
        Matrix3d r = new Matrix3d().rotation(pose.rot());
        List<AABB> out = new ArrayList<>(body.boxes().size());
        for (AABB b : body.boxes()) {
            Vec3 lc = b.getCenter();
            Vector3d c = pose.toWorld(new Vector3d(lc.x, lc.y, lc.z));
            double hx = b.getXsize() / 2, hy = b.getYsize() / 2, hz = b.getZsize() / 2;
            double ex = Math.abs(r.m00) * hx + Math.abs(r.m10) * hy + Math.abs(r.m20) * hz;
            double ey = Math.abs(r.m01) * hx + Math.abs(r.m11) * hy + Math.abs(r.m21) * hz;
            double ez = Math.abs(r.m02) * hx + Math.abs(r.m12) * hy + Math.abs(r.m22) * hz;
            out.add(new AABB(c.x - ex, c.y - ey, c.z - ez, c.x + ex, c.y + ey, c.z + ez));
        }
        return out;
    }

    private static boolean overlaps(ServerLevel level, List<AABB> boxes, List<Hull> hulls) {
        for (AABB b : boxes) {
            AABB inner = b.deflate(1e-4);
            for (VoxelShape s : blockShapes(level, inner)) if (s.toAabbs().stream().anyMatch(inner::intersects)) return true;
            for (Hull h : hulls)
                if (h.bounds().intersects(inner) && h.boxes().stream().anyMatch(inner::intersects)) return true;
        }
        return false;
    }

    /**
     * Collision shapes (moved to their place) of the world blocks in the cells {@code box} touches, plus the layer below
     * for blocks taller than one (fences, walls). Vanilla {@code getBlockCollisions} looks one cell further on every
     * side, five times the lookups for a block-sized box.
     */
    private static List<VoxelShape> blockShapes(ServerLevel level, AABB box) {
        List<VoxelShape> out = new ArrayList<>();
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        for (int x = Mth.floor(box.minX); x < Mth.ceil(box.maxX); x++)
            for (int z = Mth.floor(box.minZ); z < Mth.ceil(box.maxZ); z++)
                for (int y = Mth.floor(box.minY) - 1; y < Mth.ceil(box.maxY); y++) {
                    BlockState state = level.getBlockState(p.set(x, y, z));
                    if (state.isAir()) continue;
                    VoxelShape shape = state.getCollisionShape(level, p);
                    if (!shape.isEmpty()) out.add(shape.move(x, y, z));
                }
        return out;
    }

    /**
     * How far the boxes get along {@code move} before hitting world blocks or the other ships' {@code hulls}: vanilla's
     * per-axis sweep, Y first. If {@code hits} is given, it gets the ship that stopped each axis (by axis ordinal), else -1.
     */
    static Vec3 collide(ServerLevel level, List<AABB> boxes, Vec3 move, List<Hull> hulls, int @Nullable [] hits) {
        List<List<VoxelShape>> shapes = new ArrayList<>(boxes.size());
        AABB reach = null;
        for (AABB b : boxes) {
            AABB swept = b.expandTowards(move);
            shapes.add(blockShapes(level, swept));
            reach = reach == null ? swept : reach.minmax(swept);
        }
        // only the hull boxes the sweep can reach: two big ships side by side are thousands of boxes each
        Map<Integer, List<VoxelShape>> near = new HashMap<>();
        for (Hull h : hulls) {
            if (!h.bounds().intersects(reach)) continue;
            for (AABB b : h.boxes()) if (b.intersects(reach)) near.computeIfAbsent(h.plot(), k -> new ArrayList<>()).add(Shapes.create(b));
        }
        double dy = sweep(Direction.Axis.Y, boxes, Vec3.ZERO, shapes, near, move.y, hits);
        double dx = sweep(Direction.Axis.X, boxes, new Vec3(0, dy, 0), shapes, near, move.x, hits);
        double dz = sweep(Direction.Axis.Z, boxes, new Vec3(dx, dy, 0), shapes, near, move.z, hits);
        return new Vec3(dx, dy, dz);
    }

    /** One axis of {@link #collide}: the boxes (moved by {@code by}) against the ground, then against each nearby hull. */
    private static double sweep(Direction.Axis axis, List<AABB> boxes, Vec3 by, List<List<VoxelShape>> shapes,
            Map<Integer, List<VoxelShape>> near, double d, int @Nullable [] hits) {
        for (int i = 0; i < boxes.size() && d != 0; i++) d = Shapes.collide(axis, boxes.get(i).move(by), shapes.get(i), d);
        for (Map.Entry<Integer, List<VoxelShape>> h : near.entrySet()) {
            double was = d;
            for (int i = 0; i < boxes.size() && d != 0; i++) d = Shapes.collide(axis, boxes.get(i).move(by), h.getValue(), d);
            if (d != was && hits != null) hits[axis.ordinal()] = h.getKey();
        }
        return d;
    }
}
