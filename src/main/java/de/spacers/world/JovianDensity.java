package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.SpaceRS;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Interval;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.densityfunction.DensityBuffer;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import net.minecraft.world.level.levelgen.densityfunction.DfRewriteRule;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;

/**
 * Density functions {@code spacers:ganymede_height} and {@code ganymede_region}: the {@link GanymedeTerrain} height in
 * blocks and surface kind / 10 (for the biomes).
 */
public enum JovianDensity implements DensityFunction {
    GANYMEDE_HEIGHT, GANYMEDE_REGION;

    public static final ResourceKey<Level> GANYMEDE =
            ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "ganymede"));

    private final MapCodec<JovianDensity> codec = MapCodec.unit(this);

    @Override
    public DensitySampler compileSampler(CompileContext context) {
        return new Sampler(this, context.createRandom(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "ganymede")).nextLong());
    }

    @Override
    public DensityFunction rewriteChildren(DfRewriteRule rule) {
        return this;
    }

    @Override
    public Interval range() {
        return this == GANYMEDE_HEIGHT ? Interval.of(GanymedeTerrain.MIN, GanymedeTerrain.MAX) : Interval.of(0, 0.3f);
    }

    @Override
    public @Axes int domainAxes() {
        return AXIS_X | AXIS_Z;
    }

    @Override
    public MapCodec<JovianDensity> codec() {
        return codec;
    }

    private record Sampler(JovianDensity kind, long salt) implements DensitySampler {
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
                case GANYMEDE_HEIGHT -> (float) GanymedeTerrain.height(x, z, salt);
                case GANYMEDE_REGION -> GanymedeTerrain.region(x, z, salt) / 10f;
            };
        }
    }
}
