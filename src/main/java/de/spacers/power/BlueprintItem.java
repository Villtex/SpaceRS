package de.spacers.power;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Blueprint of a multiblock machine (Teil 17f, Nutzer 12.12.2026): right-click builds the whole machine facing the player,
 * its front on the clicked block, from blocks in the player's inventory (free in creative). Kept, not used up.
 */
public class BlueprintItem extends Item {
    private final Supplier<Multiblock> shape;

    public BlueprintItem(Properties p, Supplier<Multiblock> shape) {
        super(p);
        this.shape = shape;
    }

    @Override
    public InteractionResult useOn(UseOnContext ctx) {
        Level level = ctx.getLevel();
        if (level.isClientSide()) return InteractionResult.SUCCESS;
        if (!(ctx.getPlayer() instanceof ServerPlayer player)) return InteractionResult.PASS;
        BlockPos pos = ctx.getClickedPos();
        if (!level.getBlockState(pos).canBeReplaced()) pos = pos.relative(ctx.getClickedFace());
        Direction facing = ctx.getHorizontalDirection().getOpposite();
        Map<BlockPos, BlockState> blocks = shape.get().blocksAt(pos, facing);
        Map<Item, Integer> need = new LinkedHashMap<>();
        for (var e : blocks.entrySet()) {
            BlockPos c = e.getKey();
            if (level.isOutsideBuildHeight(c) || !level.getBlockState(c).canBeReplaced()) {
                player.sendOverlayMessage(Component.translatable("item.spacers.blueprint.blocked",
                        level.getBlockState(c).getBlock().getName(), c.getX(), c.getY(), c.getZ()));
                return InteractionResult.FAIL;
            }
            need.merge(e.getValue().getBlock().asItem(), 1, Integer::sum);
        }
        if (!player.isCreative()) {
            for (var e : need.entrySet()) {
                int missing = e.getValue() - count(player.getInventory(), e.getKey());
                if (missing > 0) {
                    player.sendOverlayMessage(Component.translatable("item.spacers.blueprint.missing", missing, new ItemStack(e.getKey()).getHoverName()));
                    return InteractionResult.FAIL;
                }
            }
            need.forEach((item, n) -> take(player.getInventory(), item, n));
        }
        shape.get().place(level, pos, facing);
        BlockState controller = blocks.get(pos);
        var sound = controller.getSoundType(level, pos, player);
        level.playSound(null, pos, sound.getPlaceSound(), SoundSource.BLOCKS, sound.getVolume(), sound.getPitch());
        return InteractionResult.SUCCESS;
    }

    private static int count(Inventory inv, Item item) {
        int n = 0;
        for (int i = 0; i < inv.getContainerSize(); i++) if (inv.getItem(i).is(item)) n += inv.getItem(i).getCount();
        return n;
    }

    private static void take(Inventory inv, Item item, int n) {
        for (int i = 0; i < inv.getContainerSize() && n > 0; i++) {
            ItemStack s = inv.getItem(i);
            if (!s.is(item)) continue;
            int k = Math.min(n, s.getCount());
            s.shrink(k);
            n -= k;
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
        tooltip.accept(Component.translatable("item.spacers.blueprint.tip").withStyle(ChatFormatting.GRAY));
    }
}
