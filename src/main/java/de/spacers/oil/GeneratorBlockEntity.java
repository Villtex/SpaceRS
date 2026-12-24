package de.spacers.oil;

import de.spacers.Content;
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
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;

/**
 * The combustion generator: burns what a furnace burns (nine slots, the dispenser's screen; hoppers fill it) or, when
 * that runs out, crude oil or methane (one of them at a time, 1 mB a tick, buckets or pipes); {@link #RATE} FE a tick either way, given to every
 * neighbour that takes energy. Burns nothing while its store is full.
 */
public class GeneratorBlockEntity extends BaseContainerBlockEntity {
    public static final int RATE = 60, CAPACITY = 20_000, OUT = 200, OIL_CAPACITY = 4_000;

    private NonNullList<ItemStack> items = NonNullList.withSize(9, ItemStack.EMPTY);
    public final SimpleEnergyHandler energy = new SimpleEnergyHandler(CAPACITY, 0, OUT) {
        @Override
        protected void onEnergyChanged(int previous) {
            setChanged();
        }
    };
    public final FluidStacksResourceHandler oil = new FluidStacksResourceHandler(1, OIL_CAPACITY) {
        @Override
        public boolean isValid(int index, FluidResource resource) {
            return resource.getFluid() == Content.CRUDE_OIL.get() || resource.getFluid() == Content.METHANE.get();
        }

        @Override
        protected void onContentsChanged(int index, FluidStack previous) {
            setChanged();
        }
    };
    /** Ticks the current item still burns. */
    int burn;

    public GeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(Content.GENERATOR_BE.get(), pos, state);
    }

    static void tick(Level level, BlockPos pos, BlockState state, GeneratorBlockEntity be) {
        int e = (int) be.energy.getAmountAsLong();
        boolean on = false;
        if (e + RATE <= CAPACITY) {
            if (be.burn <= 0) be.refuel((ServerLevel) level);
            if (be.burn > 0) {
                be.burn--;
                on = true;
            } else if (be.oil.getAmountAsLong(0) > 0) {
                long o = be.oil.getAmountAsLong(0) - 1;
                be.oil.set(0, o == 0 ? FluidResource.EMPTY : be.oil.getResource(0), (int) o);
                on = true;
            }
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
            int time = stack.isEmpty() ? 0 : ResolvableInt.getFromItem(stack, DataComponents.COOKING_FUEL, CookingFuel::burnTime, getLootContext(level, stack), 0);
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
    static void push(Level level, BlockPos pos, SimpleEnergyHandler energy) {
        for (Direction d : Direction.values()) {
            int left = (int) Math.min(OUT, energy.getAmountAsLong());
            if (left <= 0) return;
            EnergyHandler target = level.getCapability(Capabilities.Energy.BLOCK, pos.relative(d), d.getOpposite());
            if (target == null) continue;
            try (var tx = Transaction.openRoot()) {
                energy.extract(target.insert(left, tx), tx);
                tx.commit();
            }
        }
    }

    Component status() {
        return Component.translatable("block.spacers.generator.status", energy.getAmountAsLong(), RigBlockEntity.name(oil, Content.CRUDE_OIL.get()), oil.getAmountAsLong(0), burn / 20);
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
        energy.deserialize(in.childOrEmpty("energy"));
        oil.deserialize(in.childOrEmpty("oil"));
        burn = in.getIntOr("burn", 0);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        ContainerHelper.saveAllItems(out, items);
        energy.serialize(out.child("energy"));
        oil.serialize(out.child("oil"));
        out.putInt("burn", burn);
    }
}
