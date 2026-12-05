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

/** Density functions {@code spacers:mars_height} (the {@link MarsTerrain} height in blocks) and {@code spacers:mars_region} (region code / 10, for the biomes). */
public enum MarsDensity implements DensityFunction {
    HEIGHT, REGION;

    public static final MapCodec<MarsDensity> HEIGHT_CODEC = MapCodec.unit(HEIGHT), REGION_CODEC = MapCodec.unit(REGION);

    @Override
    public DensitySampler compileSampler(CompileContext context) {
        return new Sampler(this, context.createRandom(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "mars")).nextLong());
    }

    @Override
    public DensityFunction rewriteChildren(DfRewriteRule rule) {
        return this;
    }

    @Override
    public Interval range() {
        return this == HEIGHT ? Interval.of(MarsTerrain.MIN, MarsTerrain.MAX) : Interval.of(0, 0.8f);
    }

    @Override
    public @Axes int domainAxes() {
        return AXIS_X | AXIS_Z;
    }

    @Override
    public MapCodec<MarsDensity> codec() {
        return this == HEIGHT ? HEIGHT_CODEC : REGION_CODEC;
    }

    private record Sampler(MarsDensity kind, long salt) implements DensitySampler {
        private float value(int x, int z) {
            return kind == HEIGHT ? (float) MarsTerrain.height(x, z, salt) : MarsTerrain.region(x, z, salt) / 10f;
        }

        @Override
        public void sampleVolume(SamplerContext context, DensityBuffer out, DensityVolume volume) {
            int index = 0; // z, then x, then y, like the vanilla samplers
            for (int z = 0; z < volume.sizeZ(); z++) {
                for (int x = 0; x < volume.sizeX(); x++) {
                    out.setRange(index, volume.sizeY(), value(volume.blockX(x), volume.blockZ(z)));
                    index += volume.sizeY();
                }
            }
        }

        @Override
        public float sampleValue(SamplerContext context, int x, int y, int z) {
            return value(x, z);
        }
    }
}
