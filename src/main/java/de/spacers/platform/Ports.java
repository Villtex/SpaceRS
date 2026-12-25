package de.spacers.platform;

import java.util.function.BiFunction;
import java.util.function.Function;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.oil.RigBlockEntity;
import de.spacers.power.BatteryBlockEntity;
import de.spacers.power.ElectrolyzerBlockEntity;
import de.spacers.ship.HeatShieldBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

/**
 * What our machines offer to cables, pipes and other mods; each loader hands in its own way of registering it. A port block may belong to several
 * kinds of machine: they are asked in order until one gives a store. Cable, jetpack and the refinery's items are registered by the loaders themselves.
 */
public interface Ports {
    <T extends BlockEntity> void energy(BlockEntityType<T> type, BiFunction<T, @Nullable Direction, @Nullable EnergyStore> store);

    <T extends BlockEntity> void fluid(BlockEntityType<T> type, Function<T, FluidStore> tank);

    void energyPort(Block port, BiFunction<Level, BlockPos, @Nullable EnergyStore> store);

    void fluidPort(Block port, BiFunction<Level, BlockPos, @Nullable FluidStore> tank);

    static void register(Ports p) {
        p.fluid(Content.FUEL_TANK_BE.get(), be -> be.tank);
        p.energy(Content.OXYGEN_GENERATOR_BE.get(), (be, side) -> be.energy);
        p.energy(Content.STATION_MACHINE_BE.get(), (be, side) -> be.energy);
        p.energy(Content.JUMP_DRIVE_BE.get(), (be, side) -> be.energy);
        p.energy(Content.GANTRY_BE.get(), (be, side) -> be.energy());
        ElectrolyzerBlockEntity.registerPorts(p);
        RigBlockEntity.registerPorts(p);
        p.energy(Content.GENERATOR_BE.get(), (be, side) -> be.energy);
        p.fluid(Content.GENERATOR_BE.get(), be -> be.oil);
        HeatShieldBlockEntity.registerPort(p);
        p.energy(Content.BATTERY_BE.get(), BatteryBlockEntity::store);
    }
}
