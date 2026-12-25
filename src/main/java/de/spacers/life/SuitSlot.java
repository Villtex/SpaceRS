package de.spacers.life;

import de.spacers.SpaceRS;
import net.minecraft.resources.Identifier;
import net.minecraft.world.Container;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

/**
 * One of the four suit slots, or the jetpack's under them, in the fold-out panel beside the armour slots (added to every player's InventoryMenu by
 * {@code InventoryMenuMixin}). The suit is worn over the armour: it counts for life support and is drawn in place of
 * the armour, which keeps its protection. The items live in {@link TankSlots}.
 */
public class SuitSlot extends Slot {
    /** Head to feet, top to bottom like the armour slots they sit next to. */
    public static final EquipmentSlot[] ORDER = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    private static final Identifier[] ICONS = {InventoryMenu.EMPTY_ARMOR_SLOT_HELMET, InventoryMenu.EMPTY_ARMOR_SLOT_CHESTPLATE,
            InventoryMenu.EMPTY_ARMOR_SLOT_LEGGINGS, InventoryMenu.EMPTY_ARMOR_SLOT_BOOTS, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "container/slot/jetpack")};
    /** Rows of the panel: the suit from head to feet, then the back. */
    public static final int ROWS = ORDER.length + 1;
    /** Position of the top slot, left of the inventory panel, level with the armour slots. */
    public static final int X = -20, Y = 8;
    /**
     * Client only: the panel is unfolded in the survival inventory. Hidden slots are neither drawn nor clickable (the
     * creative inventory would put them over the hotbar). The server never asks {@link #isActive}.
     */
    public static boolean shown;
    private final Identifier icon;

    public SuitSlot(Player player, int row) {
        super(live(player), row < ORDER.length ? TankSlots.suitIndex(ORDER[row]) : TankSlots.BACK, X, Y + row * 18);
        icon = ICONS[row];
    }

    @Override
    public Identifier getNoItemIcon() {
        return icon;
    }

    /** What the player wears in the suit slot for {@code slot}; empty if nothing. */
    public static ItemStack worn(Player player, EquipmentSlot slot) {
        return TankSlots.of(player).getItem(TankSlots.suitIndex(slot));
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return container.canPlaceItem(getContainerSlot(), stack);
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    @Override
    public boolean isActive() {
        return shown;
    }

    /** Reads the attachment anew on every call: loading and the client sync replace the TankSlots object. */
    private static Container live(Player p) {
        return new Container() {
            @Override
            public int getContainerSize() {
                return TankSlots.of(p).getContainerSize();
            }

            @Override
            public boolean isEmpty() {
                return TankSlots.of(p).isEmpty();
            }

            @Override
            public ItemStack getItem(int slot) {
                return TankSlots.of(p).getItem(slot);
            }

            @Override
            public ItemStack removeItem(int slot, int count) {
                return TankSlots.of(p).removeItem(slot, count);
            }

            @Override
            public ItemStack removeItemNoUpdate(int slot) {
                return TankSlots.of(p).removeItemNoUpdate(slot);
            }

            @Override
            public void setItem(int slot, ItemStack stack) {
                TankSlots.of(p).setItem(slot, stack);
            }

            @Override
            public void setChanged() {
                TankSlots.of(p).setChanged();
            }

            @Override
            public boolean stillValid(Player player) {
                return true;
            }

            @Override
            public void clearContent() {
                TankSlots.of(p).clearContent();
            }

            @Override
            public boolean canPlaceItem(int slot, ItemStack stack) {
                return TankSlots.of(p).canPlaceItem(slot, stack);
            }
        };
    }
}
