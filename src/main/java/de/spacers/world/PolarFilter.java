package de.spacers.world;

import java.util.Optional;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import de.spacers.ship.CelestialBody;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;

/**
 * Placement filter {@code spacers:polar}: only where |z| is beyond {@code min_z} (default: the body's own polar region,
 * a quarter of its circumference, e.g. 7,500 on the moon; Mars ground ice uses 10,000) and y is at most {@code max_y}.
 */
public final class PolarFilter implements PlacementFilter {
    public static final MapCodec<PolarFilter> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            Codec.INT.optionalFieldOf("min_z").forGetter(f -> f.minZ),
            Codec.INT.optionalFieldOf("max_y", Integer.MAX_VALUE).forGetter(f -> f.maxY)).apply(i, PolarFilter::new));
    private final Optional<Integer> minZ;
    private final int maxY;

    private PolarFilter(Optional<Integer> minZ, int maxY) {
        this.minZ = minZ;
        this.maxY = maxY;
    }

    @Override
    public boolean shouldPlace(PlacementContext ctx, RandomSource random, BlockPos pos) {
        if (pos.getY() > maxY) return false;
        double from = minZ.map(Integer::doubleValue).orElseGet(() -> {
            CelestialBody body = CelestialBody.of(ctx.getLevel().getLevel());
            return body == null ? Double.MAX_VALUE : body.circumference() / 4;
        });
        return Math.abs(pos.getZ()) > from;
    }

    @Override
    public MapCodec<? extends PlacementFilter> codec() {
        return CODEC;
    }
}
