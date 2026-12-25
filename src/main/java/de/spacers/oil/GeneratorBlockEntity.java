package de.spacers.oil;

import de.spacers.Content;
import de.spacers.platform.EnergyStore;
import de.spacers.platform.FluidStore;
import net.minecraft.sounds.SoundSource;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

/**
 * The combustion generator: burns what a furnace burns (nine slots, the dispenser's screen; hoppers fill it) or, when
 * that runs out, crude oil or methane (one of them at a time, 1 mB a tick, buckets or pipes); {@link #RATE} FE a tick either way, given to every
 * neighbour that takes energy. Burns nothing while its store is full.
 */
public class GeneratorBlockEntity extends BaseContainerBlockEntity {
    public static final int RATE = 60, CAPACITY = 20_000, OUT = 200, OIL_CAPACITY = 4_000;

    private NonNullList<ItemStack> items = NonNullList.withSize(9, ItemStack.EMPTY);
    public final EnergyStore energy = new EnergyStore(CAPACITY, 0, OUT, this::setChanged);
    public final FluidStore oil = new FluidStore(OIL_CAPACITY, this::setChanged, Content.CRUDE_OIL.get(), Content.METHANE.get());
    /** Ticks the current item still burns. */
    int burn;

    public GeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(Content.GENERATOR_BE.get(), pos, state);
    }

    static void tick(Level level, BlockPos pos, BlockState state, GeneratorBlockEntity be) {
        int e = be.energy.amount();
        boolean on = false;
        if (e + RATE <= CAPACITY) {
            if (be.burn <= 0) be.refuel((ServerLevel) level);
            if (be.burn > 0) {
                be.burn--;
                on = true;
            } else if (be.oil.extract(be.oil.fluid(), 1) > 0) on = true;
            if (on) be.energy.set(e + RATE);
        }
        push(level, pos, be.energy);
        if (on && level.getGameTime() % 35 == 0) level.playSound(null, pos, Content.GENERATOR_SOUND.get(), SoundSource.BLOCKS, 0.7f, 1);
        if (state.getValue(BlockStateProperties.LIT) != on && (on || (level.getGameTime() + pos.hashCode()) % 20 == 0))
            level.setBlock(pos, state.setValue(BlockStateProperties.LIT, on), Block.UPDATE_CLIENTS);
    }

    /** Starts burning the first item that burns (a lava bucket leaves its bucket). */
    private void refuel(ServerLevel level) {
        for (int i = 0; i < items.size(); i++) {
            ItemStack stack = items.get(i);
            int time = stack.isEmpty() ? 0 : ResolvableInt.getFromItem(stack, DataComponents.COOKING_FUEL, CookingFuel::burnTime, getLootContext(level), 0);
            if (time <= 0) continue;
            burn = time;
            ItemStackTemplate remainder = stack.getCraftingRemainder();
            ItemStack rest = remainder == null ? ItemStack.EMPTY : remainder.create();
            stack.shrink(1);
            if (stack.isEmpty()) items.set(i, rest);
            setChanged();
            return;
        }
    }

    /** Gives {@code energy} to the neighbours of {@code pos}, up to {@link #OUT} FE a tick. */
    static void push(Level level, BlockPos pos, EnergyStore energy) {
        for (Direction d : Direction.values()) {
            if (energy.amount() == 0) return;
            energy.push(level, pos.relative(d), d.getOpposite());
        }
    }

    Component status() {
        return Component.translatable("block.spacers.generator.status", energy.amount(), RigBlockEntity.name(oil, Content.CRUDE_OIL.get()), oil.amount(), burn / 20);
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return stack.has(DataComponents.COOKING_FUEL);
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable("block.spacers.generator");
    }

    @Override
    protected NonNullList<ItemStack> getItems() {
        return items;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> items) {
        this.items = items;
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory inventory) {
        return new DispenserMenu(id, inventory, this);
    }

    @Override
    public int getContainerSize() {
        return items.size();
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        items = NonNullList.withSize(getContainerSize(), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(in, items);
        energy.load(in.childOrEmpty("energy"));
        oil.load(in.childOrEmpty("oil"));
        burn = in.getIntOr("burn", 0);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        ContainerHelper.saveAllItems(out, items);
        energy.save(out.child("energy"));
        oil.save(out.child("oil"));
        out.putInt("burn", burn);
    }
}
