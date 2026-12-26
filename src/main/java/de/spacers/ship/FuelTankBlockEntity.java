package de.spacers.ship;

import de.spacers.Content;
import de.spacers.platform.FluidStore;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/** Holds kerosene, hydrogen, fusion fuel or methane (one at a time); all tanks of a ship feed its engines ({@link ShipPhysics}), which burn no methane. */
public class FuelTankBlockEntity extends BlockEntity {
    public final FluidStore tank;

    public FuelTankBlockEntity(BlockPos pos, BlockState state) {
        super(Content.FUEL_TANK_BE.get(), pos, state);
        tank = new FluidStore(((FuelTankBlock) state.getBlock()).capacity, this::setChanged, Content.FUEL.get(), Content.HYDROGEN.get(), Content.METHANE.get(), Content.FUSION_FUEL.get());
    }

    public int fuel() {
        return tank.amount();
    }

    /** What it holds weighs what it is: kerosene 0.8 kg/l, liquid hydrogen 0.07 kg/l, methane 0.45 kg/l, fusion fuel 0.2 kg/l (per mB). */
    double mass() {
        return fuel() * (tank.holds(Content.HYDROGEN.get()) ? 0.07 : tank.holds(Content.METHANE.get()) ? 0.45 : tank.holds(Content.FUSION_FUEL.get()) ? 0.2 : 0.8);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        tank.load(in);
    }

    /** Broken, it keeps its fuel in the dropped item (loot copy_components). */
    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (fuel() > 0) b.set(tank.holds(Content.HYDROGEN.get()) ? Content.STORED_HYDROGEN.get() : tank.holds(Content.METHANE.get()) ? Content.STORED_METHANE.get()
                : tank.holds(Content.FUSION_FUEL.get()) ? Content.STORED_FUSION_FUEL.get() : Content.STORED_FUEL.get(), fuel());
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        int f = in.getOrDefault(Content.STORED_FUEL.get(), 0), h = in.getOrDefault(Content.STORED_HYDROGEN.get(), 0),
                m = in.getOrDefault(Content.STORED_METHANE.get(), 0), d = in.getOrDefault(Content.STORED_FUSION_FUEL.get(), 0);
        if (f > 0) tank.set(Content.FUEL.get(), f);
        else if (h > 0) tank.set(Content.HYDROGEN.get(), h);
        else if (m > 0) tank.set(Content.METHANE.get(), m);
        else if (d > 0) tank.set(Content.FUSION_FUEL.get(), d);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        tank.save(out);
    }
}
