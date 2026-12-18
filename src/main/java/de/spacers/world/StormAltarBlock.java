package de.spacers.world;

import de.spacers.Content;
import de.spacers.mob.StormLeviathan;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;

/**
 * The storm altar on the deck of the gas refinery, beside the riser (docs/planeten/jupiter-kreaturen.md, Teil 13z4):
 * helium-3 (used up) calls the storm leviathan out of the Great Red Spot. Never while one is near, never on peaceful.
 */
public final class StormAltarBlock extends Block {
    public StormAltarBlock(Properties props) {
        super(props);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!stack.is(Content.HELIUM3.get())) return InteractionResult.TRY_WITH_EMPTY_HAND;
        if (!(level instanceof ServerLevel server)) return InteractionResult.SUCCESS;
        boolean near = !server.getEntitiesOfClass(StormLeviathan.class, new AABB(pos).inflate(StormLeviathan.ARENA_R * 2)).isEmpty();
        if (level.getDifficulty() == Difficulty.PEACEFUL || near) {
            level.playSound(null, pos, SoundEvents.BEACON_DEACTIVATE, SoundSource.BLOCKS, 1, 0.6f);
            return InteractionResult.FAIL;
        }
        stack.consume(1, player);
        level.playSound(null, pos, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 2, 0.6f);
        StormLeviathan.call(server, pos);
        return InteractionResult.SUCCESS_SERVER;
    }
}
