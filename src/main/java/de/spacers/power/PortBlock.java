package de.spacers.power;

import de.spacers.platform.Stores;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/**
 * A port of a multiblock machine: hands out the machine's energy or tank through its capability (registered in
 * {@code Content}) while the machine is complete. Buckets work on it like on a tank.
 */
public class PortBlock extends CasingBlock {
    public PortBlock(Properties p) {
        super(p);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
            InteractionHand hand, BlockHitResult hit) {
        return Stores.get().useContainer(player, hand, level, pos, hit.getDirection())
                ? InteractionResult.SUCCESS : InteractionResult.TRY_WITH_EMPTY_HAND;
    }
}
