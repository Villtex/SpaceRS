package de.spacers.world;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;

/** The power store of a station's console ({@link StationConsoleBlock}, {@link CraneConsoleBlock}, {@link DirectionFinderBlock}, {@link CatcherConsoleBlock}), a {@link WinchBlock.Hoist}, {@link SonarBlock} or {@link SeismographBlock}. */
public class StationMachineBlockEntity extends BlockEntity {
    static final int CAPACITY = 20_000;

    public final SimpleEnergyHandler energy = new SimpleEnergyHandler(CAPACITY, 500, 0) {
        @Override
        protected void onEnergyChanged(int previous) {
            setChanged();
        }
    };

    /** Only the {@link CraneConsoleBlock}: the probe is on its way up; seconds until it moves again. */
    boolean up;
    int wait;
    /** Only the {@link CatcherConsoleBlock}: the seed of its plan (0: it stands alone), and how far the cups are open. */
    long seed;
    public int stage;

    public StationMachineBlockEntity(BlockPos pos, BlockState state) {
        super(Content.STATION_MACHINE_BE.get(), pos, state);
    }

    int stored() {
        return (int) energy.getAmountAsLong();
    }

    /** Takes {@code fe} out if there is that much. */
    boolean use(int fe) {
        if (stored() < fe) return false;
        energy.set(stored() - fe);
        return true;
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        energy.deserialize(in);
        up = in.getBooleanOr("up", false);
        wait = in.getIntOr("wait", 0);
        seed = in.getLongOr("seed", 0);
        stage = in.getIntOr("stage", 0);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        energy.serialize(out);
        out.putBoolean("up", up);
        out.putInt("wait", wait);
        out.putLong("seed", seed);
        out.putInt("stage", stage);
    }
}
