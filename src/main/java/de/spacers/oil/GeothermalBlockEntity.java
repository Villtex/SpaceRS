package de.spacers.oil;

import de.spacers.Content;
import de.spacers.power.ElectrolyzerBlock;
import de.spacers.power.Multiblock;
import de.spacers.world.IoVolcanoes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;

/**
 * The geothermal generator (docs/planeten/io-vulkanwarte.md): a probe hangs into the lava below, the heat drives a turbine. Counts the
 * lava sources in the 3x3 blocks under the machine, up to {@link #REACH} below it, and uses none up. {@link #RATE} FE a tick
 * over all nine on Io, half as much anywhere else; given to whatever takes energy next to its port.
 */
public class GeothermalBlockEntity extends RigBlockEntity {
    public static final int RATE = 60, REACH = 4, OUT = 200;

    /** @ controller, C casing, E energy port (out); the exchanger with the turbine stands in the middle. */
    public static final Multiblock SHAPE = new Multiblock(new String[][]{
            {"E@C", "CCC", "CCC"},
            {"   ", " C ", "   "},
            {"   ", " C ", "   "},
            {"   ", " C ", "   "},
    }, c -> switch (c) {
        case '@' -> Content.GEOTHERMAL_GENERATOR.get();
        case 'C' -> Content.MACHINE_CASING.get();
        case 'E' -> Content.ENERGY_PORT.get();
        default -> null;
    }, new String[][]{ // hidden casings: collision height in 2 px (tools/casing_heights.py)
            {"666", "686", "666"},
            {"000", "080", "000"},
            {"000", "080", "000"},
            {"000", "070", "000"},
    });

    /** Lava sources under the machine, looked for once a second. */
    private int lava;

    public GeothermalBlockEntity(BlockPos pos, BlockState state) {
        super(Content.GEOTHERMAL_GENERATOR_BE.get(), pos, state);
    }

    @Override
    protected SimpleEnergyHandler store() {
        return store(0, OUT);
    }

    @Override
    protected String ports() {
        return "E";
    }

    @Override
    protected SoundEvent sound() {
        return Content.GENERATOR_SOUND.get();
    }

    @Override
    int soundTicks() {
        return 35;
    }

    @Override
    protected boolean work(ServerLevel level) {
        if (level.getGameTime() % 20 == 0) lava = sources(level, depth(level));
        int e = (int) energy.getAmountAsLong(), made = rate(level, lava);
        boolean on = made > 0 && e + made <= energy.getCapacityAsLong();
        if (on) energy.set(e + made);
        GeneratorBlockEntity.push(level, Multiblock.cell(worldPosition, getBlockState().getValue(ElectrolyzerBlock.FACING), 0, 0, 0), energy);
        return on;
    }

    static int rate(Level level, int lava) {
        return (level.dimension() == IoVolcanoes.IO ? RATE : RATE / 2) * lava / 9;
    }

    private BlockPos centre() {
        Direction f = getBlockState().getValue(ElectrolyzerBlock.FACING);
        return Multiblock.cell(worldPosition, f, 1, 0, 1);
    }

    /** How many blocks below the machine its probe meets lava, with nothing but air in between; 0 if it does not. */
    public int depth(Level level) {
        BlockPos c = centre();
        for (int d = 1; d <= REACH; d++) {
            BlockPos at = c.below(d);
            if (level.getFluidState(at).is(FluidTags.LAVA)) return d;
            if (!level.getBlockState(at).isAir()) return 0;
        }
        return 0;
    }

    private int sources(Level level, int depth) {
        int n = 0;
        if (depth > 0) for (BlockPos p : BlockPos.betweenClosed(centre().offset(-1, -depth, -1), centre().offset(1, -depth, 1))) {
            FluidState f = level.getFluidState(p);
            if (f.is(FluidTags.LAVA) && f.isSource()) n++;
        }
        return n;
    }

    @Override
    Component status() {
        return Component.translatable("block.spacers.geothermal_generator.status", lava, rate(level, lava), energy.getAmountAsLong());
    }
}
