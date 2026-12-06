package de.spacers.oil;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;

/** Crude oil in the world: still oil open to the air bubbles and fumes, so a tar pool shows from afar. */
public class CrudeOilBlock extends LiquidBlock {
    public CrudeOilBlock(FlowingFluid fluid, Properties p) {
        super(fluid, p);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource r) {
        super.animateTick(state, level, pos, r);
        if (!state.getFluidState().isSource() || !level.getBlockState(pos.above()).isAir()) return;
        double x = pos.getX() + 0.2 + r.nextDouble() * 0.6, y = pos.getY() + 0.9, z = pos.getZ() + 0.2 + r.nextDouble() * 0.6;
        level.addParticle(ParticleTypes.SMOKE, x, y, z, 0, 0.02, 0); // a bubble bursting
        if (r.nextInt(3) == 0) level.playLocalSound(x, y, z, SoundEvents.LAVA_POP, SoundSource.BLOCKS, 0.25f, 0.5f + r.nextFloat() * 0.2f, false);
        if (r.nextInt(3) == 0) level.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, x, y + 0.2, z, 0, 0.03, 0); // fumes, seen from afar
    }
}
