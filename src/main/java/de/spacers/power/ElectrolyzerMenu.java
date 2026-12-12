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
 * The electrolyzer's screen: its stores and state ({@link ElectrolyzerBlockEntity#data}) and one slot where a bottle or
 * suit is filled with oxygen, above the player's inventory.
 */
public class ElectrolyzerMenu extends AbstractContainerMenu {
    /** Number of synced values: energy, water, hydrogen, oxygen, state. */
    static final int DATA = 5;
    /** Slot positions, also used by the screen. */
    public static final int BOTTLE_X = 144, BOTTLE_Y = 46, INVENTORY_Y = 146;

    private final ContainerData data;
    private final ContainerLevelAccess access;

    /** Client side: slot and data are filled by the menu sync. */
    public ElectrolyzerMenu(int id, Inventory inv) {
        this(id, inv, new SimpleContainer(1), new SimpleContainerData(DATA), ContainerLevelAccess.NULL);
    }

    ElectrolyzerMenu(int id, Inventory inv, Container bottle, ContainerData data, ContainerLevelAccess access) {
        super(Content.ELECTROLYZER_MENU.get(), id);
        this.data = data;
        this.access = access;
        addSlot(new Slot(bottle, 0, BOTTLE_X, BOTTLE_Y) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return container.canPlaceItem(0, stack);
            }
        });
        addStandardInventorySlots(inv, 8, INVENTORY_Y);
        addDataSlots(data);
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

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem(), before = stack.copy();
        boolean moved = index == 0 ? moveItemStackTo(stack, 1, slots.size(), true)
                : stack.has(Content.OXYGEN.get()) && moveItemStackTo(stack, 0, 1, false);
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
