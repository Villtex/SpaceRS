package de.spacers.ship;

import java.util.ArrayList;
import java.util.List;

import org.joml.Vector3d;

import de.spacers.world.GasGiant;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/**
 * The dangers of Jupiter (docs/planeten/jupiter.md, Teil 13u), Saturn and Neptune to ships: below the pressure floor the hull is crushed from
 * every side; in the water clouds lightning strikes now and then, on Jupiter hail breaks soft blocks on top.
 */
final class JupiterHazards {
    /** Below the floor: chance per tick and outer block on one side, a random side each tick (a 5×5 side loses one in 2 s). */
    static final double CRUSH = 0.02;
    /** Hail and lightning are checked every this many ticks (a ship's top is found by walking its whole box). */
    static final int EVERY = 20;
    /** In the water clouds: chance per check and top block softer than stone (explosion resistance below {@link #HARD}); 20 wooden blocks lose one in about 25 s. */
    static final double HAIL = 0.0001 * EVERY;
    static final float HARD = 6;
    /** Lightning: chance per check and ship in the water clouds, about one strike a minute; it burns the top block it hits. */
    static final double LIGHTNING = EVERY / 1200.0;

    private JupiterHazards() {}

    static void tick(ServerLevel level, ShipyardData data) {
        GasGiant giant = GasGiant.of(level);
        if (giant == null) return;
        RandomSource r = level.getRandom();
        List<Integer> crushed = new ArrayList<>();
        for (Ship ship : data.all()) {
            double y = ship.pose().y();
            if (y < giant.floor) {
                var side = Reentry.frontBlocks(level, ship, Direction.getRandom(r)).values();
                if (side.isEmpty()) crushed.add(ship.plot()); // nothing left: gone, instead of sinking for ever
                for (BlockPos p : side)
                    if (r.nextDouble() < CRUSH) breakBlock(level, ship, p);
            } else if (giant.stormy(y) && level.getGameTime() % EVERY == 0 && !(giant == GasGiant.NEPTUNE && giant.clouds(ship.pose().x(), ship.pose().z(), y, level.getGameTime()) == 0)) { // the eye of the dark spot is clear
                List<BlockPos> top = new ArrayList<>(Reentry.frontBlocks(level, ship, up(ship)).values());
                if (top.isEmpty()) continue;
                if (giant.hails(y)) for (BlockPos p : top)
                    if (level.getBlockState(p).getBlock().getExplosionResistance() < HARD && r.nextDouble() < HAIL) breakBlock(level, ship, p);
                if (r.nextDouble() < LIGHTNING) strike(level, ship, top.get(r.nextInt(top.size())));
            }
        }
        crushed.forEach(data::remove);
    }

    /** The shipyard side that faces up in the world. */
    static Direction up(Ship ship) {
        Vector3d local = ship.pose().rot().transformInverse(new Vector3d(0, 1, 0));
        return Direction.getApproximateNearest(local.x, local.y, local.z);
    }

    static void breakBlock(ServerLevel level, Ship ship, BlockPos p) {
        Vec3 at = ship.toWorld(ship.pose(), Vec3.atCenterOf(p));
        level.setBlock(p, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
        level.sendParticles(ParticleTypes.POOF, at.x, at.y, at.z, 4, 0.3, 0.3, 0.3, 0.02);
        level.playSound(null, at.x, at.y, at.z, SoundEvents.ITEM_BREAK.value(), SoundSource.BLOCKS, 0.8f, 0.6f);
    }

    /** A real bolt onto the top block: vanilla flash, thunder and burns to whoever stands there; the block is gone. */
    static void strike(ServerLevel level, Ship ship, BlockPos p) {
        LightningBolt bolt = EntityTypes.LIGHTNING_BOLT.create(level, EntitySpawnReason.TRIGGERED);
        if (bolt == null) return;
        Vec3 at = ship.toWorld(ship.pose(), Vec3.atCenterOf(p));
        bolt.setPos(at.x, at.y + 0.5, at.z);
        level.addFreshEntity(bolt);
        breakBlock(level, ship, p);
    }
}
