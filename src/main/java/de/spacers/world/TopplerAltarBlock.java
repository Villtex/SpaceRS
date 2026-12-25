package de.spacers.world;

import de.spacers.Content;
import de.spacers.mob.Toppler;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/**
 * The altar of iron debris in the middle of the impact scar on Uranus (docs/planeten/uranus-boss.md, Teil 13zz4): a block of diamond (used up) wakes the
 * {@link Toppler}. Never while one is near, never on peaceful.
 */
public final class TopplerAltarBlock extends Block {
    /** Blocks from the ice up to the altar. */
    static final int PLINTH = 1;

    public TopplerAltarBlock(Properties props) {
        super(props);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!stack.is(Items.DIAMOND_BLOCK)) return InteractionResult.TRY_WITH_EMPTY_HAND;
        if (!(level instanceof ServerLevel server)) return InteractionResult.SUCCESS;
        if (!Toppler.call(server, pos.below(PLINTH))) {
            level.playSound(null, pos, SoundEvents.ANVIL_PLACE, SoundSource.BLOCKS, 1, 0.5f);
            return InteractionResult.FAIL;
        }
        stack.consume(1, player);
        level.playSound(null, pos, SoundEvents.WARDEN_EMERGE, SoundSource.BLOCKS, 4, 0.5f);
        return InteractionResult.SUCCESS_SERVER;
    }
}
