package de.spacers.power;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.platform.EnergyStore;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * Stores {@link #CAPACITY} FE (two nights of an oxygen generator), the solid state battery of black ice from Uranus {@link #SOLID_STATE}
 * (docs/planeten/uranus.md, Teil 13zz1), and pushes up to {@link #RATE} FE a tick out of its front.
 */
public class BatteryBlockEntity extends BlockEntity {
    public static final int CAPACITY = 200_000, SOLID_STATE = 4 * CAPACITY;
    static final int RATE = 200;

    /** While it pushes out, a cable loop back to one of its inputs must not hand the power straight back. */
    private boolean pushing;

    final EnergyStore energy = new EnergyStore(capacity(), RATE, RATE, this::setChanged) {
        @Override
        public int takes(int fe) {
            return pushing ? 0 : super.takes(fe);
        }
    };

    private int capacity() {
        return getBlockState().getBlock() instanceof BatteryBlock b ? b.capacity : CAPACITY;
    }

    /** Adds up to {@code fe} past the transfer rate (lightning collector, generated stations); returns what went in. */
    public int charge(int fe) {
        int in = Math.min(fe, energy.capacity - energy.amount());
        energy.set(energy.amount() + in);
        return in;
    }

    /** FE stored; {@link #charge} with a negative amount up to this takes it out (lightning eel). */
    public int stored() {
        return energy.amount();
    }

    public BatteryBlockEntity(BlockPos pos, BlockState state) {
        super(Content.BATTERY_BE.get(), pos, state);
    }

    /** The front only gives, so a cable from the front cannot feed the battery back. */
    public @Nullable EnergyStore store(@Nullable Direction side) {
        return side == getBlockState().getValue(BatteryBlock.FACING) ? null : energy;
    }

    static void tick(Level level, BlockPos pos, BlockState state, BatteryBlockEntity be) {
        Direction front = state.getValue(BatteryBlock.FACING);
        if (be.energy.amount() == 0) return;
        be.pushing = true;
        try {
            be.energy.push(level, pos.relative(front), front.getOpposite());
        } finally {
            be.pushing = false;
        }
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        energy.load(in);
    }

    /** Broken, it keeps its charge in the dropped item (loot copy_components). */
    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (energy.amount() > 0) b.set(Content.STORED_ENERGY.get(), energy.amount());
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        energy.set(in.getOrDefault(Content.STORED_ENERGY.get(), 0));
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        energy.save(out);
    }
}
