package de.spacers.ship;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;

/** Holds kerosene, hydrogen or methane (one at a time); all tanks of a ship feed its engines ({@link ShipPhysics}), which burn no methane. */
public class FuelTankBlockEntity extends BlockEntity {
    public final FluidStacksResourceHandler tank;

    public FuelTankBlockEntity(BlockPos pos, BlockState state) {
        super(Content.FUEL_TANK_BE.get(), pos, state);
        tank = new FluidStacksResourceHandler(1, ((FuelTankBlock) state.getBlock()).capacity) {
            @Override
            public boolean isValid(int index, FluidResource resource) {
                return resource.getFluid() == Content.FUEL.get() || resource.getFluid() == Content.HYDROGEN.get() || resource.getFluid() == Content.METHANE.get();
            }

            @Override
            protected void onContentsChanged(int index, FluidStack previous) {
                setChanged();
            }
        };
    }

    public int fuel() {
        return (int) tank.getAmountAsLong(0);
    }

    private boolean holds(Fluid fluid) {
        return tank.getResource(0).getFluid() == fluid;
    }

    /** What it holds weighs what it is: kerosene 0.8 kg/l, liquid hydrogen 0.07 kg/l, methane 0.45 kg/l (per mB). */
    double mass() {
        return fuel() * (holds(Content.HYDROGEN.get()) ? 0.07 : holds(Content.METHANE.get()) ? 0.45 : 0.8);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        tank.deserialize(in);
    }

    /** Broken, it keeps its fuel in the dropped item (loot copy_components). */
    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (fuel() > 0) b.set(holds(Content.HYDROGEN.get()) ? Content.STORED_HYDROGEN.get() : holds(Content.METHANE.get()) ? Content.STORED_METHANE.get() : Content.STORED_FUEL.get(), fuel());
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        int f = in.getOrDefault(Content.STORED_FUEL.get(), 0), h = in.getOrDefault(Content.STORED_HYDROGEN.get(), 0),
                m = in.getOrDefault(Content.STORED_METHANE.get(), 0);
        if (f > 0) tank.set(0, FluidResource.of(Content.FUEL.get()), f);
        else if (h > 0) tank.set(0, FluidResource.of(Content.HYDROGEN.get()), h);
        else if (m > 0) tank.set(0, FluidResource.of(Content.METHANE.get()), m);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        tank.serialize(out);
    }
}
