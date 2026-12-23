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
 * Density functions {@code spacers:venus_height} and {@code venus_region}: the {@link VenusTerrain} height in
 * blocks and surface kind / 10 (for the biomes).
 */
public enum VenusDensity implements DensityFunction {
    VENUS_HEIGHT, VENUS_REGION;

    private final MapCodec<VenusDensity> codec = MapCodec.unit(this);

    @Override
    public DensitySampler compileSampler(CompileContext context) {
        return new Sampler(this, context.createRandom(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "venus")).nextLong());
    }

    @Override
    public DensityFunction rewriteChildren(DfRewriteRule rule) {
        return this;
    }

    @Override
    public Interval range() {
        return this == VENUS_HEIGHT ? Interval.of(VenusTerrain.MIN, VenusTerrain.MAX) : Interval.of(0, 1.1f);
    }

    @Override
    public @Axes int domainAxes() {
        return AXIS_X | AXIS_Z;
    }

    @Override
    public MapCodec<VenusDensity> codec() {
        return codec;
    }

    /** The terrain salt of this world, as the height function was compiled with it (for {@link VenusVolcanoes}). */
    public static long salt(net.minecraft.world.level.levelgen.RandomState rs) {
        return JovianDensity.compiled(rs, VENUS_HEIGHT) instanceof Sampler s ? s.salt : 0;
    }

    record Sampler(VenusDensity kind, long salt) implements DensitySampler {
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
                case VENUS_HEIGHT -> (float) VenusTerrain.height(x, z, salt);
                case VENUS_REGION -> VenusTerrain.region(x, z, salt) / 10f;
            };
        }
    }
}
