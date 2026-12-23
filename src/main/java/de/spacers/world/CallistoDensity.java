package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.SpaceRS;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Interval;
import net.minecraft.world.level.levelgen.densityfunction.DensityBuffer;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import net.minecraft.world.level.levelgen.densityfunction.DfRewriteRule;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;

/**
 * Density functions {@code spacers:callisto_height} and {@code callisto_region}: the {@link CallistoTerrain} height in
 * blocks and surface kind / 10 (for the biomes).
 */
public enum CallistoDensity implements DensityFunction {
    CALLISTO_HEIGHT, CALLISTO_REGION;

    private final MapCodec<CallistoDensity> codec = MapCodec.unit(this);

    @Override
    public DensitySampler compileSampler(CompileContext context) {
        return new Sampler(this, context.createRandom(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "callisto")).nextLong());
    }

    @Override
    public DensityFunction rewriteChildren(DfRewriteRule rule) {
        return this;
    }

    @Override
    public Interval range() {
        return this == CALLISTO_HEIGHT ? Interval.of(CallistoTerrain.MIN, CallistoTerrain.MAX) : Interval.of(0, 0.3f);
    }

    @Override
    public @Axes int domainAxes() {
        return AXIS_X | AXIS_Z;
    }

    @Override
    public MapCodec<CallistoDensity> codec() {
        return codec;
    }

    /** Callisto's dimension. */
    public static final net.minecraft.resources.ResourceKey<net.minecraft.world.level.Level> DIMENSION =
            net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "callisto"));

    /** The terrain salt of this world, as the height function was compiled with it (for {@link HoarfrostFeature}). */
    public static long salt(net.minecraft.world.level.levelgen.RandomState rs) {
        return JovianDensity.compiled(rs, CALLISTO_HEIGHT) instanceof Sampler s ? s.salt : 0;
    }

    private record Sampler(CallistoDensity kind, long salt) implements DensitySampler {
        @Override
        public void sampleVolume(SamplerContext context, DensityBuffer out, DensityVolume volume) {
            int index = 0; // z, then x, then y, like the vanilla samplers
            for (int z = 0; z < volume.sizeZ(); z++) {
                for (int x = 0; x < volume.sizeX(); x++) {
                    out.setRange(index, volume.sizeY(), sampleValue(context, volume.blockX(x), 0, volume.blockZ(z)));
                    index += volume.sizeY();
                }
            }
        }

        @Override
        public float sampleValue(SamplerContext context, int x, int y, int z) {
            return switch (kind) {
                case CALLISTO_HEIGHT -> (float) CallistoTerrain.height(x, z, salt);
                case CALLISTO_REGION -> CallistoTerrain.region(x, z, salt) / 10f;
            };
        }
    }
}
