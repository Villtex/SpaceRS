package de.spacers.ship;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import de.spacers.Content;
import de.spacers.world.DriftRock;
import de.spacers.world.RingTerrain;
import de.spacers.world.SaturnRings;
import de.spacers.world.Spokes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * The dangers of Saturn's rings (docs/planeten/saturn.md, Teil 13zn): a ship that flies fast into the ice loses outer blocks, rocks drift
 * through the plane and ram whoever is in their way ({@link DriftRock}), and the spokes ({@link Spokes}) strike ships with lightning,
 * but not at the dock of an ice mine, under its mast.
 */
public final class RingHazards {
    /** Ships that hit the ice faster than this (blocks/tick; 8 m/s) break it and themselves; docking and landing are slower. */
    static final double RAM = 0.4;
    /** Chance of a block that hits at {@link ShipPhysics#MAX_SPEED} to be lost, and what a ship that broke through keeps of its speed. */
    static final double LOSS = 0.8, KEPT = 0.8;
    /** Chance of a block softer than stone to be lost to a drifting rock, and the rock's mass, kg. */
    private static final double SOFT = 0.5, ROCK = 25_000;
    /** Rocks and lightning are drawn every this many ticks. */
    private static final int EVERY = 20;
    /** Lightning: chance per check and ship in the middle of a spoke, about every 15 s. */
    private static final double LIGHTNING = EVERY / 300.0;

    private RingHazards() {}

    static void tick(ServerLevel level, ShipyardData data) {
        if (!SaturnRings.weightless(level) || level.getGameTime() % EVERY != 0) return;
        for (ServerPlayer p : level.players()) if (!p.isSpectator()) DriftRock.maybe(level, p);
        for (Ship ship : List.copyOf(data.ships.values())) {
            Pose at = ship.pose();
            if (Math.abs(at.y() - RingTerrain.PLANE) > Spokes.HEIGHT || RingTerrain.atMine(at.x(), at.z()) || level.getRandom().nextDouble() >= LIGHTNING * Spokes.at(at.x(), at.z(), level.getGameTime())) continue;
            List<BlockPos> top = new ArrayList<>(Reentry.frontBlocks(level, ship, JupiterHazards.up(ship)).values());
            if (!top.isEmpty()) JupiterHazards.strike(level, ship, top.get(level.getRandom().nextInt(top.size())));
        }
    }

    /** Chance of a hard block to be lost when it meets ice at {@code speed} blocks/tick. */
    static double loss(double speed) {
        return Math.clamp((speed - RAM) / (ShipPhysics.MAX_SPEED - RAM), 0, 1) * LOSS;
    }

    /**
     * The world's blocks stopped the ship: it wanted to move by {@code v} and got as far as {@code moved} (its {@code boxes} are the
     * world boxes of {@code body} before that; {@code hits} as in {@link ShipPhysics#collide}). Where it was fast, ring ice in front and
     * some of the blocks that met it break. Returns the speed it keeps along the stopped axes.
     */
    static Vec3 ram(ServerLevel level, Ship ship, ShipPhysics.Body body, List<AABB> boxes, Vec3 v, Vec3 moved, int[] hits) {
        Vec3 kept = Vec3.ZERO;
        for (Direction.Axis axis : Direction.Axis.values()) {
            double speed = v.get(axis);
            if (speed == moved.get(axis) || hits[axis.ordinal()] >= 0 || Math.abs(speed) <= RAM) continue;
            Set<BlockPos> ice = new HashSet<>();
            List<BlockPos> lost = new ArrayList<>();
            for (int i = 0; i < boxes.size(); i++) {
                AABB front = boxes.get(i).move(moved).deflate(1e-3).expandTowards(Vec3.ZERO.with(axis, Math.copySign(0.1, speed)));
                boolean met = false;
                for (BlockPos p : BlockPos.betweenClosed(BlockPos.containing(front.minX, front.minY, front.minZ), BlockPos.containing(front.maxX, front.maxY, front.maxZ))) {
                    BlockState state = level.getBlockState(p);
                    if (state.getCollisionShape(level, p).isEmpty()) continue;
                    met = true;
                    if (state.is(Content.RING_ICE.get()) || state.is(Content.DIRTY_RING_ICE.get()) || state.is(Content.RING_DUST.get())) ice.add(p.immutable());
                }
                if (!met || level.getRandom().nextDouble() >= loss(Math.abs(speed))) continue;
                Vec3 c = body.boxes().get(i).getCenter(); // from the anchor block's centre
                lost.add(ship.anchor().offset(Mth.floor(c.x + 0.5), Mth.floor(c.y + 0.5), Mth.floor(c.z + 0.5)));
            }
            for (BlockPos p : ice) level.destroyBlock(p, false);
            for (BlockPos p : lost) JupiterHazards.breakBlock(level, ship, p);
            if (!ice.isEmpty()) kept = kept.with(axis, speed * KEPT);
        }
        return kept;
    }

    /** A drifting rock that fills {@code box} and moves by {@code v} a tick hits the ship: a knock, and soft blocks (all, if they meet fast) may break. */
    public static void struck(ServerLevel level, Ship ship, AABB box, Vec3 v) {
        Vec3 relative = v.subtract(ship.drift()), c = ship.toYard(ship.pose(), box.getCenter());
        double r = box.getXsize() / 2, hard = loss(relative.length());
        for (BlockPos p : BlockPos.betweenClosed(BlockPos.containing(c.x - r, c.y - r, c.z - r), BlockPos.containing(c.x + r, c.y + r, c.z + r))) {
            BlockState state = level.getBlockState(p);
            if (!state.isAir() && level.getRandom().nextDouble() < (state.getBlock().getExplosionResistance() < JupiterHazards.HARD ? Math.max(SOFT, hard) : hard))
                JupiterHazards.breakBlock(level, ship, p.immutable());
        }
        ShipyardData data = ShipyardData.get(level);
        double mass = ShipPhysics.wet(level, ship, data.body(level, ship)).mass();
        if (!ship.held()) data.put(ship.withDrift(ship.drift().add(relative.scale(ROCK / (ROCK + mass)))));
    }
}
