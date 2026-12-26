package de.spacers.ship;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.jspecify.annotations.Nullable;

import de.spacers.mob.UranusMob.Rivetling;
import de.spacers.world.Uranus;
import de.spacers.world.UranusAir;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/**
 * Rivetlings on ships in Uranus' air (docs/planeten/uranus-kreaturen.md): they settle in rows on a hull that is not strengthened, as many as it takes, and each
 * keeps the pressure off {@link #HOLDS} outer blocks ({@link UranusHazards#bare}). Up in the haze they let go.
 */
public final class Rivets {
    /** Outer blocks one rivetling holds, as many as an ingot of titanium in the gantry. */
    public static final int HOLDS = GantryBlockEntity.PER_INGOT;
    /** They notice a hull this far off, blocks. */
    public static final double SEES = 48;
    /** The sides first, where one sees them, the deck last. */
    private static final Direction[] FACES = {Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.DOWN, Direction.UP};

    /** A place on the hull: block in the shipyard and which of its faces. */
    record Seat(BlockPos block, Direction face) {}

    private Rivets() {}

    /** Rivetlings that sit on the ship or (not {@code sitting}) are on their way to it too. */
    private static List<Rivetling> on(ServerLevel level, Ship ship, boolean sitting) {
        return level.getEntitiesOfClass(Rivetling.class, ship.rideArea(ship.pose()).inflate(sitting ? 2 : 2 * SEES), r -> r.isAlive() && r.plot() == ship.plot() && (r.sits() || !sitting));
    }

    /** Outer blocks of the ship that rivetlings hold. */
    static int held(ServerLevel level, Ship ship) {
        return HOLDS * on(level, ship, true).size();
    }

    /** How many more rivetlings the ships near {@code e} could take. */
    public static int wanted(ServerLevel level, Entity e) {
        int wanted = 0;
        for (Ship ship : ShipyardData.get(level).all())
            if (ship.rideArea(ship.pose()).inflate(SEES).contains(e.position())) wanted += wanted(level, ship) - on(level, ship, false).size();
        return Math.max(0, wanted);
    }

    private static int wanted(ServerLevel level, Ship ship) {
        return Math.ceilDiv(Math.max(0, Reentry.hull(level, ship).size() - ship.plated()), HOLDS);
    }

    static void tick(ServerLevel level, ShipyardData data) {
        if (level.dimension() != Uranus.DIMENSION || level.getGameTime() % 20 != 10) return;
        for (Ship ship : data.all()) settle(level, ship);
    }

    /** Sends the rivetlings near the ship to free places, and off again where they are not needed or their block is gone. */
    public static void settle(ServerLevel level, Ship ship) {
        List<Rivetling> on = on(level, ship, false);
        List<Rivetling> free = new ArrayList<>(level.getEntitiesOfClass(Rivetling.class, ship.rideArea(ship.pose()).inflate(SEES), Rivetling::isFree));
        if (on.isEmpty() && free.isEmpty()) return;
        int wanted = ship.pose().y() > UranusAir.HAZE ? 0 : wanted(level, ship);
        if (wanted == 0) {
            on.forEach(r -> r.letGo(ship));
            return;
        }
        List<Seat> seats = seats(level, ship);
        Set<Seat> known = new HashSet<>(seats), taken = new HashSet<>();
        int sitting = 0;
        for (Rivetling r : on) {
            Seat seat = new Seat(r.seat(), r.face());
            if (sitting >= wanted || !known.contains(seat) || !taken.add(seat)) r.letGo(ship);
            else sitting++;
        }
        Vec3 at = new Vec3(ship.pose().x(), ship.pose().y(), ship.pose().z());
        free.sort(Comparator.comparingDouble(r -> r.distanceToSqr(at)));
        var next = seats.stream().filter(s -> !taken.contains(s)).iterator();
        for (Rivetling r : free) {
            if (sitting++ >= wanted || !next.hasNext()) return;
            Seat seat = next.next();
            r.seek(ship, seat.block(), seat.face());
        }
    }

    /** Every place on the hull, row by row. */
    private static List<Seat> seats(ServerLevel level, Ship ship) {
        List<Seat> out = new ArrayList<>();
        for (Direction face : FACES) {
            Map<Long, BlockPos> front = Reentry.frontBlocks(level, ship, face);
            front.values().stream().filter(p -> level.getBlockState(p).isFaceSturdy(level, p, face))
                    .sorted(Comparator.<BlockPos>comparingInt(BlockPos::getY).thenComparingInt(BlockPos::getZ).thenComparingInt(BlockPos::getX)).forEach(p -> out.add(new Seat(p, face)));
        }
        return out;
    }

    /** The foremost place on top of the ship, straight ahead of its helm if there is one: where a front rider sits ({@code NeptuneMob}). Null if there is none. */
    public static @Nullable BlockPos bow(ServerLevel level, Ship ship) {
        ShipPhysics.Body body = ShipyardData.get(level).body(level, ship);
        Direction ahead = body.facing() != null ? body.facing() : Direction.NORTH, side = ahead.getClockWise();
        Vec3 com = new Vec3(body.rigid().centreOfMass().x(), 0, body.rigid().centreOfMass().z());
        return Reentry.frontBlocks(level, ship, Direction.UP).values().stream().filter(p -> level.getBlockState(p).isFaceSturdy(level, p, Direction.UP))
                .max(Comparator.comparingDouble(p -> {
                    Vec3 d = Vec3.atLowerCornerOf(p.subtract(ship.anchor())).subtract(com);
                    return d.dot(ahead.getUnitVec3()) - 0.6 * Math.abs(d.dot(side.getUnitVec3()));
                })).orElse(null);
    }

    /** Where the middle of that face is in the world at {@code pose}. */
    public static Vec3 place(Ship ship, Pose pose, BlockPos block, Direction face) {
        return ship.toWorld(pose, Vec3.atCenterOf(block).add(face.getStepX() * 0.5, face.getStepY() * 0.5, face.getStepZ() * 0.5));
    }
}
