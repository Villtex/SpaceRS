package de.spacers.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/** The horn of Neptune's son as a trophy: a click blows it, deeper than any goat's. */
public final class SeaHornBlock extends BustBlock {
    public SeaHornBlock(Properties props) {
        super(props);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        level.playSound(player, pos, SoundEvents.GOAT_HORN_SOUND_VARIANTS.get(3).value(), SoundSource.RECORDS, 3, 0.5f);
        level.addParticle(ParticleTypes.NOTE, pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, 0.3, 0, 0);
        return InteractionResult.SUCCESS;
    }
}
