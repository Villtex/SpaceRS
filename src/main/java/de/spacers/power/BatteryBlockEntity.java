package de.spacers.power;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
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

/** Stores {@link #CAPACITY} FE (two nights of an oxygen generator) and pushes up to {@link #RATE} FE a tick out of its front. */
public class BatteryBlockEntity extends BlockEntity {
    static final int CAPACITY = 200_000, RATE = 200;

    final SimpleEnergyHandler energy = new SimpleEnergyHandler(CAPACITY, RATE, RATE) {
        @Override
        protected void onEnergyChanged(int previous) {
            setChanged();
        }
    };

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
        try (var tx = Transaction.openRoot()) {
            int moved = target.insert((int) Math.min(RATE, be.energy.getAmountAsLong()), tx);
            be.energy.extract(moved, tx);
            tx.commit();
        }
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        energy.deserialize(in);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        energy.serialize(out);
    }
}
