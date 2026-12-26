package de.spacers.power;

import de.spacers.Content;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

/**
 * The electrolyzer's screen: its stores and state ({@link ElectrolyzerBlockEntity#data}), one slot where a bottle or
 * suit is filled with oxygen and two for heavy ice and its deuterium, above the player's inventory.
 */
public class ElectrolyzerMenu extends AbstractContainerMenu {
    /** Number of synced values: energy, water, hydrogen, oxygen, state, ticks of the ice at work. */
    static final int DATA = 6;
    /** The machine's own slots: bottle, heavy ice, deuterium. */
    private static final int OWN = 3;
    /** Slot positions, also used by the screen. */
    public static final int BOTTLE_X = 144, BOTTLE_Y = 46, ICE_X = 38, DEUTERIUM_X = 112, ICE_Y = 135, INVENTORY_Y = 172;

    private final ContainerData data;
    private final ContainerLevelAccess access;

    /** Client side: slot and data are filled by the menu sync. */
    public ElectrolyzerMenu(int id, Inventory inv) {
        this(id, inv, new SimpleContainer(1), new SimpleContainer(2), new SimpleContainerData(DATA), ContainerLevelAccess.NULL);
    }

    ElectrolyzerMenu(int id, Inventory inv, Container bottle, Container ice, ContainerData data, ContainerLevelAccess access) {
        super(Content.ELECTROLYZER_MENU.get(), id);
        this.data = data;
        this.access = access;
        addSlot(new Slot(bottle, 0, BOTTLE_X, BOTTLE_Y) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return container.canPlaceItem(0, stack);
            }
        });
        addSlot(new Slot(ice, 0, ICE_X, ICE_Y) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return isIce(stack);
            }
        });
        addSlot(new Slot(ice, 1, DEUTERIUM_X, ICE_Y) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }
        });
        addStandardInventorySlots(inv, 8, INVENTORY_Y);
        addDataSlots(data);
    }

    private static boolean isIce(ItemStack stack) {
        return stack.is(Content.HEAVY_ICE.get().asItem());
    }

    public int energy() {
        return data.get(0);
    }

    public int water() {
        return data.get(1);
    }

    public int hydrogen() {
        return data.get(2);
    }

    public int oxygen() {
        return data.get(3);
    }

    /** {@link ElectrolyzerBlockEntity#RUNNING} or why it stands still. */
    public int state() {
        return data.get(4);
    }

    /** How far the piece of heavy ice at work is, 0 to 1. */
    public float ice() {
        return data.get(5) / (float) ElectrolyzerBlockEntity.ICE_TICKS;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem(), before = stack.copy();
        boolean moved = index < OWN ? moveItemStackTo(stack, OWN, slots.size(), true)
                : isIce(stack) ? moveItemStackTo(stack, 1, 2, false) : stack.has(Content.OXYGEN.get()) && moveItemStackTo(stack, 0, 1, false);
        if (!moved) return ItemStack.EMPTY;
        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
        else slot.setChanged();
        return before;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(access, player, Content.ELECTROLYZER.get());
    }
}
