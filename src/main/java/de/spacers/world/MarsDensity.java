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
 * Density functions {@code spacers:mars_height} (the {@link MarsTerrain} height in blocks), {@code spacers:mars_region}
 * (region code / 10, for the biomes), {@code spacers:mars_caves} (-1 inside the {@link MarsCaves}, else 1) and
 * {@code spacers:mars_near_tube} (1 in rock next to a lava tube, else 0; read by {@link NearTubeFilter}).
 */
public enum MarsDensity implements DensityFunction {
    HEIGHT, REGION, CAVES, NEAR_TUBE;

    public static final MapCodec<MarsDensity> HEIGHT_CODEC = MapCodec.unit(HEIGHT), REGION_CODEC = MapCodec.unit(REGION), CAVES_CODEC = MapCodec.unit(CAVES),
            NEAR_TUBE_CODEC = MapCodec.unit(NEAR_TUBE);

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
        return switch (this) {
            case HEIGHT -> Interval.of(MarsTerrain.MIN, MarsTerrain.MAX);
            case REGION -> Interval.of(0, 0.8f);
            case CAVES -> Interval.of(-1, 1);
            case NEAR_TUBE -> Interval.of(0, 1);
        };
    }

    @Override
    public @Axes int domainAxes() {
        return this == CAVES || this == NEAR_TUBE ? AXIS_X | AXIS_Y | AXIS_Z : AXIS_X | AXIS_Z;
    }

    @Override
    public MapCodec<MarsDensity> codec() {
        return switch (this) {
            case HEIGHT -> HEIGHT_CODEC;
            case REGION -> REGION_CODEC;
            case CAVES -> CAVES_CODEC;
            case NEAR_TUBE -> NEAR_TUBE_CODEC;
        };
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
                    if (kind == NEAR_TUBE) {
                        for (int y = 0; y < volume.sizeY(); y++) out.set(index + y, sampleValue(context, volume.blockX(x), volume.blockY(y), volume.blockZ(z)));
                    } else if (kind == CAVES) {
                        double[] cave = MarsCaves.cave(volume.blockX(x), volume.blockZ(z), salt);
                        for (int y = 0; y < volume.sizeY(); y++) out.set(index + y, inside(cave, volume.blockY(y)));
                    } else {
                        out.setRange(index, volume.sizeY(), value(volume.blockX(x), volume.blockZ(z)));
                    }
                    index += volume.sizeY();
                }
            }
        }

        @Override
        public float sampleValue(SamplerContext context, int x, int y, int z) {
            return switch (kind) {
                case CAVES -> inside(MarsCaves.cave(x, z, salt), y);
                case NEAR_TUBE -> MarsCaves.nearTube(x, y, z, salt) ? 1 : 0;
                default -> value(x, z);
            };
        }

        private static float inside(double[] cave, int y) {
            return cave != null && y >= cave[0] && y < cave[1] ? -1 : 1;
        }
    }
}
