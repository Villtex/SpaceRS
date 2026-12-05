package de.spacers.world;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;

/** Placement filter {@code spacers:polar}: only where |z| is beyond {@code min_z} (default: the moon's polar ice, docs/planeten/mond.md; Mars ground ice uses 10,000). */
public final class PolarFilter implements PlacementFilter {
    public static final MapCodec<PolarFilter> CODEC = Codec.INT.optionalFieldOf("min_z", 7_500).xmap(PolarFilter::new, f -> f.minZ);
    private final int minZ;

    private PolarFilter(int minZ) {
        this.minZ = minZ;
    }

    @Override
    public boolean shouldPlace(PlacementContext ctx, RandomSource random, BlockPos pos) {
        return Math.abs(pos.getZ()) > minZ;
    }

    @Override
    public MapCodec<? extends PlacementFilter> codec() {
        return CODEC;
    }
}
