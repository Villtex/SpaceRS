package de.spacers.power;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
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
 * The electrolyzer: a 3×3×3 multiblock (like the big machines of SQ-Nuclear) that splits water into rocket fuel with
 * power. Checks its structure every second; works only while complete. Ports reach it through {@link #at}.
 * {@link #RATE} mB water → as much fuel each tick for {@link #COST} FE a mB: two solar panels in full sun run it, a full
 * ship tank (16 buckets) takes ≈ 13 minutes.
 */
public class ElectrolyzerBlockEntity extends BlockEntity {
    static final int RATE = 1, COST = 40, CAPACITY = 8_000;

    /**
     * Layers bottom to top; rows front (the controller's side) to back; columns left to right seen from the front.
     * @ controller, C casing, G glass, E energy port, W water port, F fuel port, space = anything.
     */
    static final String[][] LAYOUT = {
            {"E@F", "CCC", "CCC"},
            {"CGC", "G G", "CGC"},
            {"CCC", "CWC", "CCC"},
    };

    final SimpleEnergyHandler energy = new SimpleEnergyHandler(20_000, 200, 0) {
        @Override
        protected void onEnergyChanged(int previous) {
            setChanged();
        }
    };
    final FluidStacksResourceHandler water = tank(true);
    final FluidStacksResourceHandler fuel = tank(false);

    public ElectrolyzerBlockEntity(BlockPos pos, BlockState state) {
        super(Content.ELECTROLYZER_BE.get(), pos, state);
    }

    private FluidStacksResourceHandler tank(boolean isWater) {
        return new FluidStacksResourceHandler(1, CAPACITY) {
            @Override
            public boolean isValid(int index, FluidResource resource) {
                return resource.is(isWater ? Fluids.WATER.getFluidType() : Content.FUEL_TYPE.get());
            }

            @Override
            protected void onContentsChanged(int index, FluidStack previous) {
                setChanged();
            }
        };
    }

    /** World position of layout cell (column {@code x}, layer {@code y}, row {@code z}) for a controller at {@code pos}. */
    static BlockPos cell(BlockPos pos, Direction facing, int x, int y, int z) {
        // seen from the front the viewer's right is the controller's counter-clockwise side; rows go away from the front
        return pos.relative(facing.getCounterClockWise(), x - 1).above(y).relative(facing.getOpposite(), z);
    }

    private static @Nullable Block block(char c) {
        return switch (c) {
            case '@' -> Content.ELECTROLYZER.get();
            case 'C' -> Content.MACHINE_CASING.get();
            case 'G' -> Blocks.GLASS;
            case 'E' -> Content.ENERGY_PORT.get();
            case 'W' -> Content.WATER_PORT.get();
            case 'F' -> Content.FUEL_PORT.get();
            default -> null;
        };
    }

    /** Number of layout cells around the controller at {@code pos} that do not hold their block. */
    static int missing(Level level, BlockPos pos, Direction facing) {
        int n = 0;
        for (int y = 0; y < LAYOUT.length; y++)
            for (int z = 0; z < 3; z++)
                for (int x = 0; x < 3; x++) {
                    Block b = block(LAYOUT[y][z].charAt(x));
                    if (b != null && !level.getBlockState(cell(pos, facing, x, y, z)).is(b)) n++;
                }
        return n;
    }

    /** The complete electrolyzer whose {@code port} (a layout letter) is at {@code pos}, or null. */
    static @Nullable ElectrolyzerBlockEntity at(Level level, BlockPos pos, char port) {
        for (int y = 0; y < LAYOUT.length; y++)
            for (int z = 0; z < 3; z++) {
                int x = LAYOUT[y][z].indexOf(port);
                if (x < 0) continue;
                for (Direction facing : Direction.Plane.HORIZONTAL) {
                    // the controller sits at layout (1, 0, 0): step back from the port's cell
                    BlockPos c = cell(pos, facing, 2 - x, -y, -z);
                    BlockState s = level.getBlockState(c);
                    if (s.is(Content.ELECTROLYZER.get()) && s.getValue(ElectrolyzerBlock.FACING) == facing && s.getValue(ElectrolyzerBlock.FORMED)
                            && level.getBlockEntity(c) instanceof ElectrolyzerBlockEntity be) return be;
                }
            }
        return null;
    }

    /** Ports: energy in, water in, fuel out, through whichever machine they belong to. */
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
            return m == null ? null : m.fuel;
        }, Content.FUEL_PORT.get());
    }

    static void tick(Level level, BlockPos pos, BlockState state, ElectrolyzerBlockEntity be) {
        if ((level.getGameTime() + pos.hashCode()) % 20 == 0) {
            boolean formed = missing(level, pos, state.getValue(ElectrolyzerBlock.FACING)) == 0;
            if (state.getValue(ElectrolyzerBlock.FORMED) != formed) {
                level.setBlock(pos, state = state.setValue(ElectrolyzerBlock.FORMED, formed), 3);
                // ports hand out this machine's storage only while formed: neighbours must ask again
                Direction facing = state.getValue(ElectrolyzerBlock.FACING);
                for (int y = 0; y < LAYOUT.length; y++) for (int z = 0; z < 3; z++) for (int x = 0; x < 3; x++)
                    if ("EWF".indexOf(LAYOUT[y][z].charAt(x)) >= 0) level.invalidateCapabilities(cell(pos, facing, x, y, z));
            }
        }
        if (!state.getValue(ElectrolyzerBlock.FORMED)) return;
        int w = (int) be.water.getAmountAsLong(0), f = (int) be.fuel.getAmountAsLong(0);
        int e = (int) be.energy.getAmountAsLong();
        if (w < RATE || f + RATE > CAPACITY || e < RATE * COST) return;
        be.energy.set(e - RATE * COST);
        be.water.set(0, w == RATE ? FluidResource.EMPTY : FluidResource.of(Fluids.WATER), w - RATE);
        be.fuel.set(0, FluidResource.of(Content.FUEL.get()), f + RATE);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        energy.deserialize(in.childOrEmpty("energy"));
        water.deserialize(in.childOrEmpty("water"));
        fuel.deserialize(in.childOrEmpty("fuel"));
    }

    /** Broken, the controller keeps power, water and fuel in the dropped item (loot copy_components). */
    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (energy.getAmountAsLong() > 0) b.set(Content.STORED_ENERGY.get(), (int) energy.getAmountAsLong());
        if (water.getAmountAsLong(0) > 0) b.set(Content.STORED_WATER.get(), (int) water.getAmountAsLong(0));
        if (fuel.getAmountAsLong(0) > 0) b.set(Content.STORED_FUEL.get(), (int) fuel.getAmountAsLong(0));
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        energy.set(in.getOrDefault(Content.STORED_ENERGY.get(), 0));
        int w = in.getOrDefault(Content.STORED_WATER.get(), 0), f = in.getOrDefault(Content.STORED_FUEL.get(), 0);
        if (w > 0) water.set(0, FluidResource.of(Fluids.WATER), w);
        if (f > 0) fuel.set(0, FluidResource.of(Content.FUEL.get()), f);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        energy.serialize(out.child("energy"));
        water.serialize(out.child("water"));
        fuel.serialize(out.child("fuel"));
    }
}
