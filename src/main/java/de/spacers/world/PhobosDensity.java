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
 * Density functions {@code spacers:phobos_height}, {@code phobos_region}, {@code deimos_height} and
 * {@code deimos_region}: the {@link PhobosTerrain} height in blocks and dust colour / 10 (for the biomes).
 */
public enum PhobosDensity implements DensityFunction {
    PHOBOS_HEIGHT, PHOBOS_REGION, DEIMOS_HEIGHT, DEIMOS_REGION;

    private final MapCodec<PhobosDensity> codec = MapCodec.unit(this);

    @Override
    public DensitySampler compileSampler(CompileContext context) {
        String body = this == PHOBOS_HEIGHT || this == PHOBOS_REGION ? "phobos" : "deimos";
        return new Sampler(this, context.createRandom(Identifier.fromNamespaceAndPath(SpaceRS.MODID, body)).nextLong());
    }

    @Override
    public DensityFunction rewriteChildren(DfRewriteRule rule) {
        return this;
    }

    @Override
    public Interval range() {
        return this == PHOBOS_HEIGHT || this == DEIMOS_HEIGHT ? Interval.of(PhobosTerrain.MIN, PhobosTerrain.MAX) : Interval.of(0, 0.1f);
    }

    @Override
    public @Axes int domainAxes() {
        return AXIS_X | AXIS_Z;
    }

    @Override
    public MapCodec<PhobosDensity> codec() {
        return codec;
    }

    private record Sampler(PhobosDensity kind, long salt) implements DensitySampler {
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
                case PHOBOS_HEIGHT -> (float) PhobosTerrain.phobos(x, z, salt);
                case PHOBOS_REGION -> PhobosTerrain.phobosRegion(x, z, salt) / 10f;
                case DEIMOS_HEIGHT -> (float) PhobosTerrain.deimos(x, z, salt);
                case DEIMOS_REGION -> PhobosTerrain.deimosRegion(x, z, salt) / 10f;
            };
        }
    }
}
