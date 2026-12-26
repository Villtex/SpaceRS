package de.spacers.world;

import de.spacers.Content;
import de.spacers.platform.EnergyStore;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/** The power store of a station's console ({@link StationConsoleBlock}, {@link CraneConsoleBlock}, {@link DirectionFinderBlock}, {@link CatcherConsoleBlock}), a {@link WinchBlock.Hoist}, {@link SonarBlock} or {@link SeismographBlock}. */
public class StationMachineBlockEntity extends BlockEntity {
    static final int CAPACITY = 20_000;

    public final EnergyStore energy = new EnergyStore(CAPACITY, 500, 0, this::setChanged);

    /** Of the {@link CraneConsoleBlock}: the probe is on its way up; seconds until it moves again. Of the {@link IceFurnaceBlock}: it burns; seconds its ice lasts. */
    boolean up;
    int wait;
    /** Of the {@link CatcherConsoleBlock}: the seed of its plan (0: it stands alone), and how far the cups are open. Of the {@link IceFurnaceBlock}: how much of the station has light. */
    long seed;
    public int stage;

    public StationMachineBlockEntity(BlockPos pos, BlockState state) {
        super(Content.STATION_MACHINE_BE.get(), pos, state);
    }

    int stored() {
        return energy.amount();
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
        energy.load(in);
        up = in.getBooleanOr("up", false);
        wait = in.getIntOr("wait", 0);
        seed = in.getLongOr("seed", 0);
        stage = in.getIntOr("stage", 0);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        energy.save(out);
        out.putBoolean("up", up);
        out.putInt("wait", wait);
        out.putLong("seed", seed);
        out.putInt("stage", stage);
    }
}
