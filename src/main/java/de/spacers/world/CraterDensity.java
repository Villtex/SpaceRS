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

/** Density function {@code spacers:craters}: the {@link Craters} height offset in blocks, the same for every y. */
public enum CraterDensity implements DensityFunction {
    INSTANCE;

    public static final MapCodec<CraterDensity> CODEC = MapCodec.unit(INSTANCE);

    @Override
    public DensitySampler compileSampler(CompileContext context) {
        return new Sampler(context.createRandom(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "craters")).nextLong());
    }

    @Override
    public DensityFunction rewriteChildren(DfRewriteRule rule) {
        return this;
    }

    @Override
    public Interval range() {
        return Interval.of(Craters.MIN, Craters.MAX);
    }

    @Override
    public @Axes int domainAxes() {
        return AXIS_X | AXIS_Z;
    }

    @Override
    public MapCodec<CraterDensity> codec() {
        return CODEC;
    }

    private record Sampler(long salt) implements DensitySampler {
        @Override
        public void sampleVolume(SamplerContext context, DensityBuffer out, DensityVolume volume) {
            int index = 0; // z, then x, then y, like the vanilla samplers
            for (int z = 0; z < volume.sizeZ(); z++) {
                for (int x = 0; x < volume.sizeX(); x++) {
                    out.setRange(index, volume.sizeY(), (float) Craters.height(volume.blockX(x), volume.blockZ(z), salt));
                    index += volume.sizeY();
                }
            }
        }

        @Override
        public float sampleValue(SamplerContext context, int x, int y, int z) {
            return (float) Craters.height(x, z, salt);
        }
    }
}
