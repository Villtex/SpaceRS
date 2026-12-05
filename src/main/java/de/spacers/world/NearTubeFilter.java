package de.spacers.world;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;

/** Placement filter {@code spacers:near_lava_tube}: only in rock next to a Mars lava tube (olivine at the tube walls). */
public final class NearTubeFilter implements PlacementFilter {
    public static final NearTubeFilter INSTANCE = new NearTubeFilter();
    public static final MapCodec<NearTubeFilter> CODEC = MapCodec.unit(INSTANCE);

    @Override
    public boolean shouldPlace(PlacementContext ctx, RandomSource random, BlockPos pos) {
        // the density function knows the world's Mars salt
        return ctx.getLevel().getLevel().getChunkSource().randomState()
                .sampleBlockValueUncached(MarsDensity.NEAR_TUBE, pos.getX(), pos.getY(), pos.getZ()) > 0;
    }

    @Override
    public MapCodec<? extends PlacementFilter> codec() {
        return CODEC;
    }
}
