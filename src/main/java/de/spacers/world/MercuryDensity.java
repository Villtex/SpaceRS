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
 * Density functions {@code spacers:mercury_height} and {@code mercury_region}: the {@link MercuryTerrain} height in
 * blocks and surface kind / 10 (for the biomes).
 */
public enum MercuryDensity implements DensityFunction {
    MERCURY_HEIGHT, MERCURY_REGION;

    private final MapCodec<MercuryDensity> codec = MapCodec.unit(this);

    @Override
    public DensitySampler compileSampler(CompileContext context) {
        return new Sampler(this, context.createRandom(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "mercury")).nextLong());
    }

    @Override
    public DensityFunction rewriteChildren(DfRewriteRule rule) {
        return this;
    }

    @Override
    public Interval range() {
        return this == MERCURY_HEIGHT ? Interval.of(MercuryTerrain.MIN, MercuryTerrain.MAX) : Interval.of(0, 0.6f);
    }

    @Override
    public @Axes int domainAxes() {
        return AXIS_X | AXIS_Z;
    }

    @Override
    public MapCodec<MercuryDensity> codec() {
        return codec;
    }

    private record Sampler(MercuryDensity kind, long salt) implements DensitySampler {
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
                case MERCURY_HEIGHT -> (float) MercuryTerrain.height(x, z, salt);
                case MERCURY_REGION -> MercuryTerrain.region(x, z, salt) / 10f;
            };
        }
    }
}
