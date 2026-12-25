package de.spacers.platform;

import java.util.function.Supplier;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.material.FlowingFluid;

/**
 * One of our fluids, for {@link Platform#source} and {@link Platform#flowing}: ticks between two flow steps, how far
 * it looks for a slope, and the levels it loses per block.
 */
public record FluidSpec(String name, Supplier<FlowingFluid> source, Supplier<FlowingFluid> flowing, Supplier<LiquidBlock> block,
        Supplier<Item> bucket, int tickRate, int slope, int dropOff) {}
