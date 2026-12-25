package de.spacers.power;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

/**
 * Stores {@link #CAPACITY} FE (two nights of an oxygen generator), the solid state battery of black ice from Uranus {@link #SOLID_STATE}
 * (docs/planeten/uranus.md, Teil 13zz1), and pushes up to {@link #RATE} FE a tick out of its front.
 */
public class BatteryBlockEntity extends BlockEntity {
    public static final int CAPACITY = 200_000, SOLID_STATE = 4 * CAPACITY;
    static final int RATE = 200;

    /** While it pushes out, a cable loop back to one of its inputs must not hand the power straight back. */
    private boolean pushing;

    final SimpleEnergyHandler energy = new SimpleEnergyHandler(capacity(), RATE, RATE) {
        @Override
        public int insert(int amount, TransactionContext tx) {
            return pushing ? 0 : super.insert(amount, tx);
        }

        @Override
        protected void onEnergyChanged(int previous) {
            setChanged();
        }
    };

    private int capacity() {
        return getBlockState().getBlock() instanceof BatteryBlock b ? b.capacity : CAPACITY;
    }

    /** Adds up to {@code fe} past the transfer rate (lightning collector, generated stations); returns what went in. */
    public int charge(int fe) {
        int in = (int) Math.min(fe, capacity() - energy.getAmountAsLong());
        energy.set((int) energy.getAmountAsLong() + in);
        return in;
    }

    /** FE stored; {@link #charge} with a negative amount up to this takes it out (lightning eel). */
    public int stored() {
        return (int) energy.getAmountAsLong();
    }

    public BatteryBlockEntity(BlockPos pos, BlockState state) {
        super(Content.BATTERY_BE.get(), pos, state);
    }

    /** The front only gives, so a cable from the front cannot feed the battery back. */
    public @Nullable EnergyHandler handler(@Nullable Direction side) {
        return side == getBlockState().getValue(BatteryBlock.FACING) ? null : energy;
    }

    static void tick(Level level, BlockPos pos, BlockState state, BatteryBlockEntity be) {
        Direction front = state.getValue(BatteryBlock.FACING);
        EnergyHandler target = level.getCapability(Capabilities.Energy.BLOCK, pos.relative(front), front.getOpposite());
        if (target == null || be.energy.getAmountAsLong() == 0) return;
        be.pushing = true;
        try (var tx = Transaction.openRoot()) {
            int moved = target.insert((int) Math.min(RATE, be.energy.getAmountAsLong()), tx);
            be.energy.extract(moved, tx);
            tx.commit();
        } finally {
            be.pushing = false;
        }
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        energy.deserialize(in);
    }

    /** Broken, it keeps its charge in the dropped item (loot copy_components). */
    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (energy.getAmountAsLong() > 0) b.set(Content.STORED_ENERGY.get(), (int) energy.getAmountAsLong());
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        energy.set(in.getOrDefault(Content.STORED_ENERGY.get(), 0));
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        energy.serialize(out);
    }
}
