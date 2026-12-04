package de.spacers.ship;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;

/** Holds rocket fuel; all tanks of a ship feed its engines ({@link ShipPhysics}). */
public class FuelTankBlockEntity extends BlockEntity {
    static final int CAPACITY = 16_000;

    public final FluidStacksResourceHandler tank = new FluidStacksResourceHandler(1, CAPACITY) {
        @Override
        public boolean isValid(int index, FluidResource resource) {
            return resource.is(Content.FUEL.get());
        }

        @Override
        protected void onContentsChanged(int index, FluidStack previous) {
            setChanged();
        }
    };

    public FuelTankBlockEntity(BlockPos pos, BlockState state) {
        super(Content.FUEL_TANK_BE.get(), pos, state);
    }

    public int fuel() {
        return (int) tank.getAmountAsLong(0);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        tank.deserialize(in);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        tank.serialize(out);
    }
}
