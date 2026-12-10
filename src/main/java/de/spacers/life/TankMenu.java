package de.spacers.life;

import de.spacers.Content;
import de.spacers.SpaceRS;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** The oxygen tab of the inventory: the two {@link TankSlots} above the player's inventory, opened with {@link Open}. */
public class TankMenu extends AbstractContainerMenu {
    /** Slot positions, also used by the screen. */
    public static final int TANK_X = 86, TANK_Y = 22, TANK_GAP = 24;

    /** Client side: the slots are filled by the menu sync. */
    public TankMenu(int id, Inventory inv) {
        this(id, inv, new TankSlots(null));
    }

    private TankMenu(int id, Inventory inv, Container tanks) {
        super(Content.TANK_MENU.get(), id);
        for (int i = 0; i < TankSlots.SIZE; i++)
            addSlot(new Slot(tanks, i, TANK_X + i * TANK_GAP, TANK_Y) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return container.canPlaceItem(getContainerSlot(), stack);
                }
            });
        addStandardInventorySlots(inv, 8, 84);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem(), before = stack.copy();
        boolean moved = index < TankSlots.SIZE ? moveItemStackTo(stack, TankSlots.SIZE, slots.size(), true)
                : stack.is(Content.OXYGEN_TANK.get()) && moveItemStackTo(stack, 0, TankSlots.SIZE, false);
        if (!moved) return ItemStack.EMPTY;
        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
        else slot.setChanged();
        return before;
    }

    @Override
    public boolean stillValid(Player player) {
        return true; // the player's own slots
    }

    /** Tab button in the inventory: open the oxygen tab. */
    public record Open() implements CustomPacketPayload {
        public static final Type<Open> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "open_tanks"));
        public static final StreamCodec<ByteBuf, Open> CODEC = StreamCodec.unit(new Open());

        @Override
        public Type<Open> type() {
            return TYPE;
        }

        public static void handle(Open p, IPayloadContext context) {
            // only from the plain inventory, not over another open menu
            if (context.player() instanceof ServerPlayer player && !player.isSpectator() && player.containerMenu == player.inventoryMenu)
                player.openMenu(new SimpleMenuProvider((id, inv, pl) -> new TankMenu(id, inv, TankSlots.of(pl)),
                        Component.translatable("gui.spacers.oxygen_tab")));
        }
    }
}
