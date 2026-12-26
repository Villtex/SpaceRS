package de.spacers.ship;

import java.util.ArrayList;
import java.util.List;

import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

import de.spacers.SpaceRS;
import de.spacers.mob.HullSitter;
import de.spacers.platform.Net;
import de.spacers.world.GasGiant;
import de.spacers.world.RingTerrain;
import de.spacers.world.Saturn;
import de.spacers.world.SaturnAir;
import de.spacers.world.Uranus;
import de.spacers.world.UranusTerrain;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;

/**
 * Ships changing dimension (docs/ENTWURF.md 6.2, 6.4): above a planet's space boundary into system space, over the
 * point of the planet's sphere that matches their x/z; into a planet's atmosphere sphere in system space down into the
 * planet's dimension at the matching x/z. A planet's ring is entered through its disc ({@link RingMap}). On a planet without ground ships go
 * round it: past the edge of the map in the east or west they come in on the other side. The ship keeps its turn and velocity; passengers and cargo come along.
 */
public final class Space {
    /** Arrival this far outside the atmosphere sphere, or below the space boundary, so a ship does not flip straight back. */
    static final double MARGIN = 30;

    private record Move(Ship ship, ServerLevel to, Pose pose) {}

    /** Ships this many times a body's {@link NavMenu#reach} from a body's centre travel along with it. */
    static final double INFLUENCE = 2;

    private Space() {}

    /**
     * How far the body x/y/z is close to moves this tick in system space (the innermost such body; moons inside
     * their planet's reach win), so ships parked and players floating by a planet stay by it; {@code null} elsewhere.
     */
    public static @Nullable Vector3d bodyMotion(Level level, double x, double y, double z) {
        if (level.dimension() != CelestialBody.SYSTEM) return null;
        Registry<CelestialBody> bodies = CelestialBody.all(level);
        long t = level.getGameTime();
        CelestialBody near = null;
        double reach = Double.MAX_VALUE;
        for (CelestialBody body : bodies) {
            double r = INFLUENCE * NavMenu.reach(body);
            if (r < reach && body.centre(bodies, t).distance(x, y, z) < r) {
                near = body;
                reach = r;
            }
        }
        return near == null ? null : near.centre(bodies, t + 1).sub(near.centre(bodies, t));
    }

    /**
     * A planet dimension gets a world border as wide as its circumference (docs/ENTWURF.md 12), once, while it still
     * has vanilla's default border; the Overworld keeps its own.
     */
    public static void border(ServerLevel level) {
        CelestialBody body = CelestialBody.of(level);
        if (body == null || body.circumference() <= 0 || level.dimension() == Level.OVERWORLD) return;
        if (level.getWorldBorder().getSize() >= 5.9e7) level.getWorldBorder().setSize(body.circumference() + (body.isRing() ? 4 * RingMap.EDGE : 0)); // a ring: ships leave before the border
    }

    /** After the ships of {@code level} moved this tick: send those past a boundary to their new dimension. */
    static void tick(ServerLevel level, ShipyardData data) {
        Registry<CelestialBody> bodies = CelestialBody.all(level);
        List<Move> moves = new ArrayList<>();
        if (level.dimension() == CelestialBody.SYSTEM) {
            for (CelestialBody body : bodies) {
                ServerLevel to = body.dimension().map(level.getServer()::getLevel).orElse(null);
                if (to == null || body.atmosphere() <= 0 && !body.isRing()) continue;
                Vector3d centre = body.centre(bodies, level.getGameTime());
                for (Ship ship : data.all()) {
                    Vector3d d = new Vector3d(ship.pose().x(), ship.pose().y(), ship.pose().z()).sub(centre);
                    if (body.isRing()) {
                        if (!RingMap.inside(d, body.radius(), body.ring())) continue;
                        Vector3d at = RingMap.toRing(d, body.spin(bodies, level.getGameTime()), body.ringScale(), body.spaceBoundary().orElse(to.getMaxY()) - RingTerrain.PLANE - MARGIN);
                        moves.add(new Move(ship, to, new Pose(at.x, RingTerrain.PLANE + at.y, at.z, ship.pose().rot())));
                        continue;
                    }
                    if (d.length() >= body.atmosphere()) continue;
                    // the point of the turning sphere under the ship, as the sky draws it (a red spot seen is the red spot reached)
                    body.toMap(bodies, level.getGameTime()).transform(d);
                    double[] xz = to.dimension() == Saturn.DIMENSION ? SaturnAir.arrival(d) : null; // into the hexagon on its pole
                    if (xz == null) xz = SphereMap.toSurface(d, body.circumference());
                    double y = body.spaceBoundary().orElse(to.getMaxY()) - MARGIN;
                    moves.add(new Move(ship, to, new Pose(xz[0], y, xz[1], ship.pose().rot())));
                }
            }
        } else {
            CelestialBody body = CelestialBody.of(level);
            ServerLevel to = level.getServer().getLevel(CelestialBody.SYSTEM);
            if (body == null || body.spaceBoundary().isEmpty() || to == null) return;
            for (Ship ship : data.all()) {
                if (body.isRing()) {
                    Vector3d d = RingMap.toSystem(new Vector3d(ship.pose().x(), ship.pose().y() - RingTerrain.PLANE, ship.pose().z()), body.spin(bodies, level.getGameTime()),
                            body.ringScale(), body.radius(), body.ring(), body.spaceBoundary().get() - RingTerrain.PLANE, MARGIN);
                    if (d == null) continue;
                    d.add(body.centre(bodies, level.getGameTime()));
                    moves.add(new Move(ship, to, new Pose(d.x, d.y, d.z, ship.pose().rot())));
                    continue;
                }
                if (ship.pose().y() <= body.spaceBoundary().get()) {
                    double x = ship.pose().x(), round = body.circumference();
                    // the wind carries ships round the planet, where there is no ground to stop at (over Uranus' highest crystals)
                    if ((GasGiant.of(level) != null || level.dimension() == Uranus.DIMENSION && ship.pose().y() > UranusTerrain.HIGHEST + ship.reach()) && Math.abs(x) > round / 2)
                        moves.add(new Move(ship, level, new Pose(x - Math.signum(x) * (round - MARGIN), ship.pose().y(), ship.pose().z(), ship.pose().rot())));
                    continue;
                }
                Vector3d at = level.dimension() == Saturn.DIMENSION ? SaturnAir.departure(ship.pose().x(), ship.pose().z()) : null;
                if (at == null) at = SphereMap.toSphere(ship.pose().x(), ship.pose().z(), body.circumference());
                body.toMap(bodies, level.getGameTime()).transformTranspose(at).mul(body.atmosphere() + MARGIN).add(body.centre(bodies, level.getGameTime()));
                moves.add(new Move(ship, to, new Pose(at.x, at.y, at.z, ship.pose().rot())));
            }
        }
        for (Move m : moves) move(level, m.ship, m.to, m.pose);
    }

    /** Moves the ship, everything riding it and its pilots to {@code pose} in {@code to}. */
    static void move(ServerLevel from, Ship ship, ServerLevel to, Pose pose) {
        List<Entity> riders = new ArrayList<>();
        List<Seat> seats = new ArrayList<>();
        for (Entity e : from.getEntities((Entity) null, ship.rideArea(ship.pose()), e -> !e.isPassenger())) {
            if (!ship.carries(ship.toYard(ship.pose(), e.position()))) continue;
            if (e instanceof Seat seat) seats.add(seat);
            else riders.add(e);
        }

        // load the arrival area first (the short pause is allowed, docs/ENTWURF.md 10 #9)
        ChunkPos centre = ChunkPos.containing(BlockPos.containing(pose.x(), pose.y(), pose.z()));
        int r = (ship.reach() >> 4) + 1;
        to.getChunkSource().addTicketWithRadius(TicketType.PORTAL, centre, r + 1);
        for (int cx = -r; cx <= r; cx++) for (int cz = -r; cz <= r; cz++) to.getChunk(centre.x() + cx, centre.z() + cz);

        CelestialBody body = CelestialBody.of(to);
        boolean reentry = body != null && body.airDensity() > 0 && from.dimension() == CelestialBody.SYSTEM;
        if (body == null) body = CelestialBody.of(from);
        TransitionPayload fade = new TransitionPayload(body != null && body.airDensity() > 0, reentry);
        Ship moved = Shipyard.transfer(from, ship, to, pose);
        if (reentry) ShipyardData.get(to).reentry.put(moved.plot(), Reentry.TICKS);
        ShipyardData.get(to).lastPoses.put(moved.plot(), pose); // riders are carried from the first tick there
        BlockPos shift = moved.anchor().subtract(ship.anchor());
        Vec3 offset = Vec3.atLowerCornerOf(shift);
        for (Entity e : riders) {
            if (e instanceof ServerPlayer player) Net.send(player, fade);
            Vec3 at = moved.toWorld(pose, ship.toYard(ship.pose(), e.position()).add(offset));
            Entity there = e.teleport(new TeleportTransition(to, at, e.getDeltaMovement(), e.getYRot(), e.getXRot(), TeleportTransition.DO_NOTHING));
            if (there instanceof HullSitter sitter && sitter.plot() == ship.plot()) sitter.seek(moved, sitter.seat().offset(shift), sitter.face());
        }
        for (Seat seat : seats) {
            BlockPos cockpit = seat.cockpit();
            if (cockpit == null || !(seat.getFirstPassenger() instanceof ServerPlayer pilot)) continue;
            BlockPos now = cockpit.offset(shift);
            Net.send(pilot, fade);
            pilot.stopRiding();
            Vec3 at = moved.toWorld(pose, Vec3.atCenterOf(now));
            pilot.teleport(new TeleportTransition(to, at, Vec3.ZERO, pilot.getYRot(), pilot.getXRot(), TeleportTransition.DO_NOTHING));
            Seat.sitDown(to, now, to.getBlockState(now).getValue(CockpitBlock.FACING), pilot);
        }
        SpaceRS.LOGGER.info("Ship {} moved from {} to {} as ship {} at {}", ship.plot(), from.dimension().identifier(),
                to.dimension().identifier(), moved.plot(), pose);
    }
}
