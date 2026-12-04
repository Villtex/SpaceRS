package de.spacers.world;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;

/** Placement filter {@code spacers:polar}: only in the polar regions of a body (|z| beyond the arrival latitudes, docs/planeten/mond.md). */
public final class PolarFilter implements PlacementFilter {
    public static final PolarFilter INSTANCE = new PolarFilter();
    public static final MapCodec<PolarFilter> CODEC = MapCodec.unit(INSTANCE);
    /** Half the moon's z range of latitudes (circumference / 4). shortcut: the moon's value; read it from the body when a second landable body gets ice. */
    static final int POLE_Z = 7_500;

    private PolarFilter() {}

    @Override
    public boolean shouldPlace(PlacementContext ctx, RandomSource random, BlockPos pos) {
        return Math.abs(pos.getZ()) > POLE_Z;
    }

    @Override
    public MapCodec<? extends PlacementFilter> codec() {
        return CODEC;
    }
}
