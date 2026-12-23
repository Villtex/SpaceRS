package de.spacers.power;

import de.spacers.world.Jupiter;
import de.spacers.world.JupiterAir;
import de.spacers.world.SaturnRings;
import de.spacers.world.Spokes;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Lightning collector on the crown of the lightning station (docs/planeten/jupiter-bauwerke.md, Teil 13y1): in Jupiter's
 * water clouds and in the {@link Spokes} of Saturn's rings (Teil 13zo) it draws a real bolt every few seconds and gives {@link #CHARGE} FE in
 * all (about 250 FE a tick, so stacking batteries gains nothing) to the cable beside it and the batteries in the column below. Elsewhere it
 * waits; it keeps its own scheduled tick going (the structure schedules the first).
 */
public class LightningCollectorBlock extends Block {
    /** Ticks between strikes: MIN plus up to SPREAD. */
    static final int MIN = 40, SPREAD = 80;
    /** FE per strike, shared out among the batteries within REACH blocks sideways and DEPTH below. */
    static final int CHARGE = 20_000, REACH = 5, DEPTH = 40;
    /** How thick a spoke has to be over it. */
    private static final double SPOKE = 0.3;

    public LightningCollectorBlock(Properties p) {
        super(p);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState old, boolean moved) {
        super.onPlace(state, level, pos, old, moved);
        if (!old.is(this)) level.scheduleTick(pos, this, MIN);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        level.scheduleTick(pos, this, MIN + random.nextInt(SPREAD));
        if (!charged(level, pos)) return;
        LightningBolt bolt = EntityTypes.LIGHTNING_BOLT.create(level, EntitySpawnReason.TRIGGERED);
        if (bolt == null) return;
        bolt.setPos(pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5);
        level.addFreshEntity(bolt);
        int left = CableBlock.push(level, pos, CHARGE);
        for (BlockPos p : BlockPos.betweenClosed(pos.offset(-REACH, -DEPTH, -REACH), pos.offset(REACH, -1, REACH))) {
            if (left == 0) break;
            if (level.getBlockEntity(p) instanceof BatteryBlockEntity b) left -= b.charge(left);
        }
    }

    /** Whether the air, or the dust, here is full of lightning. */
    private static boolean charged(ServerLevel level, BlockPos pos) {
        return level.dimension() == Jupiter.DIMENSION ? JupiterAir.layer(pos.getY()) == JupiterAir.Layer.WATER
                : SaturnRings.weightless(level) && Spokes.at(pos.getX(), pos.getZ(), level.getGameTime()) > SPOKE;
    }
}
