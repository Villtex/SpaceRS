package de.spacers.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/** Superionic ice (docs/planeten/uranus.md): black, hot, smooth as a mirror, and it conducts, so sparks creep over it. */
public class BlackIceBlock extends Block {
    public BlackIceBlock(Properties p) {
        super(p);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(40) != 0 || !level.getBlockState(pos.above()).isAir()) return;
        double x = pos.getX() + random.nextDouble(), z = pos.getZ() + random.nextDouble(), turn = random.nextDouble() * 2 * Math.PI;
        for (int i = 0; i < 7; i++) { // a spark running off in a crooked line
            level.addParticle(ParticleTypes.ELECTRIC_SPARK, x, pos.getY() + 1.03, z, Math.cos(turn) * 0.05, 0, Math.sin(turn) * 0.05);
            turn += random.nextGaussian() * 0.6;
            x += 0.18 * Math.cos(turn);
            z += 0.18 * Math.sin(turn);
        }
        if (random.nextInt(8) == 0) level.playLocalSound(x, pos.getY() + 1, z, SoundEvents.FIRECHARGE_USE, SoundSource.BLOCKS, 0.05f, 2, false);
    }
}
