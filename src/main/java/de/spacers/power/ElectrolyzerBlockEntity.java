package de.spacers.power;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.sounds.SoundSource;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;

/**
 * The electrolyzer: a 3×3×3 multiblock (like the big machines of SQ-Nuclear) that splits water into hydrogen (fuel of
 * the titanium engines; kerosene comes from the refinery) with
 * power. Checks its structure every second; works only while complete. Ports reach it through {@link #at}.
 * {@link #RATE} mB water → as much hydrogen each tick for {@link #COST} FE a mB: two solar panels in full sun run it, a full
 * ship tank (16 buckets) takes ≈ 13 minutes.
 */
public class ElectrolyzerBlockEntity extends BlockEntity {
    static final int RATE = 1, COST = 40, CAPACITY = 8_000;

    /** @ controller, C casing, G glass, E energy port, W water port, F fuel port (hydrogen out). */
    public static final Multiblock SHAPE = new Multiblock(new String[][]{
            {"E@F", "CCC", "CCC"},
            {"CGC", "G G", "CGC"},
            {"CCC", "CWC", "CCC"},
    }, c -> switch (c) {
        case '@' -> Content.ELECTROLYZER.get();
        case 'C' -> Content.MACHINE_CASING.get();
        case 'G' -> Blocks.GLASS;
        case 'E' -> Content.ENERGY_PORT.get();
        case 'W' -> Content.WATER_PORT.get();
        case 'F' -> Content.FUEL_PORT.get();
        default -> null;
    });

    final SimpleEnergyHandler energy = new SimpleEnergyHandler(20_000, 200, 0) {
        @Override
        protected void onEnergyChanged(int previous) {
            setChanged();
        }
    };
    final FluidStacksResourceHandler water = tank(true);
    final FluidStacksResourceHandler hydrogen = tank(false);

    public ElectrolyzerBlockEntity(BlockPos pos, BlockState state) {
        super(Content.ELECTROLYZER_BE.get(), pos, state);
    }

    private FluidStacksResourceHandler tank(boolean isWater) {
        return new FluidStacksResourceHandler(1, CAPACITY) {
            @Override
            public boolean isValid(int index, FluidResource resource) {
                return resource.is(isWater ? Fluids.WATER.getFluidType() : Content.HYDROGEN_TYPE.get());
            }

            @Override
            protected void onContentsChanged(int index, FluidStack previous) {
                setChanged();
            }
        };
    }

    /** The complete electrolyzer whose {@code port} (a layout letter) is at {@code pos}, or null. */
    static @Nullable ElectrolyzerBlockEntity at(Level level, BlockPos pos, char port) {
        BlockPos c = SHAPE.controller(level, pos, port);
        return c != null && level.getBlockEntity(c) instanceof ElectrolyzerBlockEntity be ? be : null;
    }

    /** Ports: energy in, water in, hydrogen out, through whichever machine they belong to. */
    public static void registerPorts(RegisterCapabilitiesEvent e) {
        e.registerBlock(Capabilities.Energy.BLOCK, (level, pos, state, be, side) -> {
            ElectrolyzerBlockEntity m = at(level, pos, 'E');
            return m == null ? null : m.energy;
        }, Content.ENERGY_PORT.get());
        e.registerBlock(Capabilities.Fluid.BLOCK, (level, pos, state, be, side) -> {
            ElectrolyzerBlockEntity m = at(level, pos, 'W');
            return m == null ? null : m.water;
        }, Content.WATER_PORT.get());
        e.registerBlock(Capabilities.Fluid.BLOCK, (level, pos, state, be, side) -> {
            ElectrolyzerBlockEntity m = at(level, pos, 'F');
            return m == null ? null : m.hydrogen;
        }, Content.FUEL_PORT.get());
    }

    static void tick(Level level, BlockPos pos, BlockState state, ElectrolyzerBlockEntity be) {
        state = SHAPE.update(level, pos, state, "EWF");
        if (level.getGameTime() % 20 == 0) be.payload(false).send((ServerLevel) level);
        if (!state.getValue(ElectrolyzerBlock.FORMED) || be.waiting() != null) return;
        int w = (int) be.water.getAmountAsLong(0), f = (int) be.hydrogen.getAmountAsLong(0);
        int e = (int) be.energy.getAmountAsLong();
        be.energy.set(e - RATE * COST);
        be.water.set(0, w == RATE ? FluidResource.EMPTY : FluidResource.of(Fluids.WATER), w - RATE);
        be.hydrogen.set(0, FluidResource.of(Content.HYDROGEN.get()), f + RATE);
        if (level.getGameTime() % 40 == 0) level.playSound(null, pos, Content.ELECTROLYZER_SOUND.get(), SoundSource.BLOCKS, 0.6f, 1);
    }

    /** Why the formed machine stands still (a translation key), or null while it runs. */
    @Nullable String waiting() {
        if (water.getAmountAsLong(0) < RATE) return "gui.spacers.machine.no_water";
        if (hydrogen.getAmountAsLong(0) + RATE > CAPACITY) return "gui.spacers.machine.full";
        if (energy.getAmountAsLong() < RATE * COST) return "gui.spacers.machine.no_power";
        return null;
    }

    /** Its screen: power, water, hydrogen and what it is doing. */
    MachinePayload payload(boolean open) {
        int missing = getBlockState().getValue(ElectrolyzerBlock.FORMED) ? 0 : SHAPE.missing(level, worldPosition, getBlockState().getValue(ElectrolyzerBlock.FACING));
        String w = waiting();
        return new MachinePayload(worldPosition, List.of(
                new MachinePayload.Bar("gui.spacers.machine.energy", (int) energy.getAmountAsLong(), (int) energy.getCapacityAsLong(), MachinePayload.ENERGY),
                new MachinePayload.Bar("gui.spacers.machine.water", (int) water.getAmountAsLong(0), CAPACITY, MachinePayload.WATER),
                new MachinePayload.Bar("gui.spacers.machine.hydrogen", (int) hydrogen.getAmountAsLong(0), CAPACITY, MachinePayload.HYDROGEN)),
                missing > 0 ? "block.spacers.electrolyzer.incomplete" : w != null ? w : "gui.spacers.machine.running", missing, open);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        energy.deserialize(in.childOrEmpty("energy"));
        water.deserialize(in.childOrEmpty("water"));
        // saves from before 06.12.2026 call the tank "fuel"
        in.child("hydrogen").or(() -> in.child("fuel")).ifPresent(hydrogen::deserialize);
    }

    /** Broken, the controller keeps power, water and hydrogen in the dropped item (loot copy_components). */
    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (energy.getAmountAsLong() > 0) b.set(Content.STORED_ENERGY.get(), (int) energy.getAmountAsLong());
        if (water.getAmountAsLong(0) > 0) b.set(Content.STORED_WATER.get(), (int) water.getAmountAsLong(0));
        if (hydrogen.getAmountAsLong(0) > 0) b.set(Content.STORED_HYDROGEN.get(), (int) hydrogen.getAmountAsLong(0));
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        energy.set(in.getOrDefault(Content.STORED_ENERGY.get(), 0));
        int w = in.getOrDefault(Content.STORED_WATER.get(), 0);
        int f = in.getOrDefault(Content.STORED_HYDROGEN.get(), in.getOrDefault(Content.STORED_FUEL.get(), 0)); // or an older item
        if (w > 0) water.set(0, FluidResource.of(Fluids.WATER), w);
        if (f > 0) hydrogen.set(0, FluidResource.of(Content.HYDROGEN.get()), f);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        energy.serialize(out.child("energy"));
        water.serialize(out.child("water"));
        hydrogen.serialize(out.child("hydrogen"));
    }
}
