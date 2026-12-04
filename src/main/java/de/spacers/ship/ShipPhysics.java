package de.spacers.ship;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;

/**
 * Free ships: gravity, air drag and collision with the world's blocks, one tick at a time. Only yaw turns the ship
 * (around its centre of mass); spin and drift of the {@link Ship} are its velocities.
 */
public final class ShipPhysics {
    /** Seconds per tick. */
    static final double TICK = 0.05;
    static final double GRAVITY = 9.81;
    // shortcut: vanilla-style drag per tick (terminal speed ~1.2 blocks/tick, below Ship.isJump); real air per planet in Teil 8
    static final double DRAG = 0.98;
    /** Speed kept per tick while resting on the ground. */
    static final double GROUND_FRICTION = 0.5;
    /** Slower than this (blocks or degrees per tick) counts as standing still, so a resting pose stays exactly equal. */
    static final double REST = 1e-4;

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
    /** Fastest turn the cockpit's reaction wheel steers to, degrees per tick. */
    static final double MAX_TURN = 2;

    /** An engine at a ship-local position, pushing the ship along {@code push} (ship-local, opposite its nozzle). */
    record Engine(Vector3d pos, Direction push) {}

    /**
     * Mass properties and the collision boxes (ship-local, from the anchor block centre) of the outer blocks; engines,
     * fuel tanks (shipyard positions) and the number of cockpits (each a reaction wheel).
     */
    record Body(RigidBody rigid, List<AABB> boxes, List<Engine> engines, List<BlockPos> tanks, int cockpits) {
        /** Full thrust of the engines pushing along each ship-local direction, N. */
        double[] thrust() {
            double[] cap = new double[6];
            for (Engine e : engines) cap[e.push().ordinal()] += EngineBlock.THRUST;
            return cap;
        }
    }

    private ShipPhysics() {}

    static double density(BlockState state) {
        return DENSITY.getOrDefault(state.getSoundType(), DEFAULT_DENSITY);
    }

    /** Reads the ship's blocks from the shipyard. */
    static Body body(ServerLevel level, Ship ship) {
        RigidBody rigid = new RigidBody();
        List<AABB> boxes = new ArrayList<>();
        List<Engine> engines = new ArrayList<>();
        List<BlockPos> tanks = new ArrayList<>();
        int cockpits = 0;
        BlockPos.MutableBlockPos n = new BlockPos.MutableBlockPos();
        for (BlockPos p : BlockPos.betweenClosed(ship.min(), ship.max())) {
            BlockState state = level.getBlockState(p);
            if (state.isAir()) continue;
            Vector3d l = ship.local(p);
            // shortcut: every block weighs a full block (slabs, torches); scale by shape volume if it shows
            rigid.addBlock(l.x, l.y, l.z, density(state));
            if (state.getBlock() instanceof EngineBlock) engines.add(new Engine(l, state.getValue(EngineBlock.FACING).getOpposite()));
            else if (state.getBlock() instanceof FuelTankBlock) tanks.add(p.immutable());
            else if (state.getBlock() instanceof CockpitBlock) cockpits++;
            VoxelShape shape = state.getCollisionShape(level, p);
            if (shape.isEmpty() || !exposed(level, p, n)) continue;
            for (AABB box : shape.toAabbs()) boxes.add(box.move(l.x - 0.5, l.y - 0.5, l.z - 0.5));
        }
        return new Body(rigid, boxes, engines, tanks, cockpits);
    }

    /** Terrain can only reach a block with a neighbour that does not fill its whole block. */
    private static boolean exposed(ServerLevel level, BlockPos p, BlockPos.MutableBlockPos n) {
        for (Direction d : Direction.values())
            if (!level.getBlockState(n.setWithOffset(p, d)).isCollisionShapeFullBlock(level, n)) return true;
        return false;
    }

    /** Fuel in all tanks of the ship, mB. */
    static int fuel(ServerLevel level, Body body) {
        int sum = 0;
        for (BlockPos p : body.tanks()) if (level.getBlockEntity(p) instanceof FuelTankBlockEntity t) sum += t.fuel();
        return sum;
    }

    /** Burns up to {@code amount} mB from the tanks; returns what it got. */
    private static int burn(ServerLevel level, Body body, int amount) {
        int got = 0;
        try (Transaction tx = Transaction.openRoot()) {
            FluidResource fuel = FluidResource.of(Content.FUEL.get());
            for (BlockPos p : body.tanks()) {
                if (got >= amount) break;
                if (level.getBlockEntity(p) instanceof FuelTankBlockEntity t) got += t.tank.extract(0, fuel, amount - got, tx);
            }
            tx.commit();
        }
        return got;
    }

    /**
     * Engine forces and reaction wheel torque for this tick (docs/ENTWURF.md 5: thrust must beat weight to lift, no
     * fuel = no thrust). Keys of the pilot ({@code control}, may be null) push with all engines of that direction;
     * flight assist stops the motion along the other axes and holds the weight, unless the ship rests on the ground.
     */
    private static void thrust(ServerLevel level, Ship ship, Body body, ShipyardData.@Nullable Control control) {
        RigidBody rigid = body.rigid();
        double mass = rigid.mass(), yaw = Math.toRadians(ship.pose().yaw());
        Input in = control == null ? Input.EMPTY : control.pilot().getLastClientInput();
        Direction fwd = control == null ? Direction.NORTH : control.forward(), side = fwd.getClockWise();
        Vector3d v = new Vector3d(ship.drift().x, ship.drift().y, ship.drift().z).rotateY(yaw).div(TICK); // ship-local, m/s
        double[] cap = body.thrust();
        int up = (in.jump() ? 1 : 0) - (in.sprint() ? 1 : 0);
        boolean grounded = up == 0 && ship.assist() && ship.drift().y == 0
                && collide(level, worldBoxes(body, ship.pose()), new Vec3(0, -0.05, 0)).y > -0.05;
        double[] force = new double[6];
        axis(force, fwd, Thrust.axis((in.forward() ? 1 : 0) - (in.backward() ? 1 : 0), ship.assist(),
                v.dot(fwd.getStepX(), 0, fwd.getStepZ()), 0, mass, cap[fwd.ordinal()], cap[fwd.getOpposite().ordinal()]));
        axis(force, side, Thrust.axis(0, ship.assist(), v.dot(side.getStepX(), 0, side.getStepZ()), 0, mass,
                cap[side.ordinal()], cap[side.getOpposite().ordinal()]));
        if (!grounded) axis(force, Direction.UP, Thrust.axis(up, ship.assist(), v.y, GRAVITY * mass, mass,
                cap[Direction.UP.ordinal()], cap[Direction.DOWN.ordinal()]));

        double demand = 0;
        for (Direction d : Direction.values()) if (force[d.ordinal()] > 0) demand += force[d.ordinal()] / EngineBlock.THRUST * EngineBlock.FUEL_PER_TICK;
        if (demand > 0) {
            // shortcut: whole mB per tick, rounded up; a fraction carried over if low throttles burn noticeably too much
            int want = (int) Math.ceil(demand), got = burn(level, body, want);
            double scale = (double) got / want;
            Vector3dc com = rigid.centreOfMass();
            for (Engine e : body.engines()) {
                if (force[e.push().ordinal()] <= 0) continue;
                double f = force[e.push().ordinal()] / cap[e.push().ordinal()] * EngineBlock.THRUST * scale;
                Vector3d push = new Vector3d(e.push().getStepX(), e.push().getStepY(), e.push().getStepZ()).mul(f).rotateY(-yaw);
                rigid.applyForce(push, e.pos().sub(com, new Vector3d()).rotateY(-yaw));
            }
        }

        // reaction wheels: steer the spin to the pilot's turn (A/D), or with flight assist to zero
        int turn = (in.right() ? 1 : 0) - (in.left() ? 1 : 0);
        if (body.cockpits() > 0 && (turn != 0 || ship.assist())) {
            double alpha = Math.toRadians(turn * MAX_TURN - ship.spin()) / (TICK * TICK);
            double cap2 = body.cockpits() * CockpitBlock.GYRO_TORQUE;
            rigid.applyYawTorque(Math.clamp(rigid.inertia().m11() * alpha, -cap2, cap2));
        }
    }

    /** Puts a force along an axis on the side of {@code d} it pushes to. */
    private static void axis(double[] force, Direction d, double f) {
        if (f > 0) force[d.ordinal()] = f;
        else if (f < 0) force[d.getOpposite().ordinal()] = -f;
    }

    /** The ship one tick later; {@code control} is its pilot this tick, if any. */
    static Ship step(ServerLevel level, Ship ship, Body body, ShipyardData.@Nullable Control control) {
        RigidBody rigid = body.rigid();
        if (rigid.mass() <= 0 || body.boxes().isEmpty()) return ship;
        Vector3dc com = rigid.centreOfMass();
        rigid.clearForces();
        rigid.applyForce(new Vector3d(0, -GRAVITY * rigid.mass(), 0), new Vector3d());
        if (!body.engines().isEmpty() || body.cockpits() > 0) thrust(level, ship, body, control);
        Vector3d a = rigid.acceleration().mul(TICK * TICK);
        Vec3 v = ship.drift().add(a.x, a.y, a.z).scale(DRAG);
        if (v.length() > MAX_SPEED) v = v.scale(MAX_SPEED / v.length());
        double spin = (ship.spin() + Math.toDegrees(rigid.yawAcceleration()) * TICK * TICK) * DRAG;
        // spin past what the wheel steers to, the cap that keeps riders carried (Ship.isJump: 10 degrees)
        spin = Math.clamp(spin, -3 * MAX_TURN, 3 * MAX_TURN);

        Pose pose = ship.pose();
        if (Math.abs(spin) >= REST) {
            Pose turned = pose.turnedAround(com, (float) spin);
            if (overlaps(level, worldBoxes(body, turned))) spin = 0;
            else pose = turned;
        } else spin = 0;

        List<AABB> boxes = worldBoxes(body, pose);
        AABB all = boxes.get(0);
        for (AABB b : boxes) all = all.minmax(b);
        all = all.expandTowards(v);
        // unloaded chunks read as empty: stand still rather than fall through the ground
        if (!level.hasChunksAt(Mth.floor(all.minX), Mth.floor(all.minZ), Mth.floor(all.maxX), Mth.floor(all.maxZ)))
            return ship;

        Vec3 moved = collide(level, boxes, v);
        boolean ground = v.y < 0 && moved.y != v.y;
        double friction = ground ? GROUND_FRICTION : 1;
        Vec3 drift = new Vec3(rest(moved.x != v.x ? 0 : v.x * friction), rest(moved.y != v.y ? 0 : v.y),
                rest(moved.z != v.z ? 0 : v.z * friction));
        spin = rest(spin * friction);
        if (moved.lengthSqr() > REST * REST)
            pose = new Pose(pose.x() + moved.x, pose.y() + moved.y, pose.z() + moved.z, pose.yaw());
        return ship.withMotion(pose, (float) spin, drift);
    }

    private static double rest(double v) {
        return Math.abs(v) < REST ? 0 : v;
    }

    /** The body's boxes at {@code pose}, each widened to the axis-aligned box around it (yaw only, heights stay exact). */
    // shortcut: a turned box collides as its axis-aligned bounds, so near 45 degrees a ship rests on corners up to 0.2 blocks past its edge
    static List<AABB> worldBoxes(Body body, Pose pose) {
        double rad = Math.toRadians(pose.yaw());
        double cos = Math.abs(Math.cos(rad)), sin = Math.abs(Math.sin(rad));
        List<AABB> out = new ArrayList<>(body.boxes().size());
        for (AABB b : body.boxes()) {
            Vec3 lc = b.getCenter();
            Vector3d c = pose.toWorld(new Vector3d(lc.x, lc.y, lc.z));
            double hx = b.getXsize() / 2, hy = b.getYsize() / 2, hz = b.getZsize() / 2;
            double ex = cos * hx + sin * hz, ez = sin * hx + cos * hz;
            out.add(new AABB(c.x - ex, c.y - hy, c.z - ez, c.x + ex, c.y + hy, c.z + ez));
        }
        return out;
    }

    private static boolean overlaps(ServerLevel level, List<AABB> boxes) {
        for (AABB b : boxes) {
            AABB inner = b.deflate(1e-4);
            for (VoxelShape s : blockShapes(level, inner)) if (s.toAabbs().stream().anyMatch(inner::intersects)) return true;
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

    /** How far the boxes get along {@code move} before hitting world blocks: vanilla's per-axis sweep, Y first. */
    static Vec3 collide(ServerLevel level, List<AABB> boxes, Vec3 move) {
        List<List<VoxelShape>> shapes = new ArrayList<>(boxes.size());
        for (AABB b : boxes) shapes.add(blockShapes(level, b.expandTowards(move)));
        double dy = move.y;
        for (int i = 0; i < boxes.size() && dy != 0; i++) dy = Shapes.collide(Direction.Axis.Y, boxes.get(i), shapes.get(i), dy);
        double dx = move.x;
        for (int i = 0; i < boxes.size() && dx != 0; i++) dx = Shapes.collide(Direction.Axis.X, boxes.get(i).move(0, dy, 0), shapes.get(i), dx);
        double dz = move.z;
        for (int i = 0; i < boxes.size() && dz != 0; i++) dz = Shapes.collide(Direction.Axis.Z, boxes.get(i).move(dx, dy, 0), shapes.get(i), dz);
        return new Vec3(dx, dy, dz);
    }
}
