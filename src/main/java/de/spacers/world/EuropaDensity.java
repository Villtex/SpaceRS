package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Interval;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.densityfunction.DensityBuffer;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import net.minecraft.world.level.levelgen.densityfunction.DfRewriteRule;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.level.levelgen.material.MaterialRuleContext;
import net.minecraft.world.level.levelgen.material.MaterialRules;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.material.rule.RuleEvaluator;

/**
 * Density functions of the {@link EuropaTerrain}: {@code spacers:europa_height} (top of the ice), {@code europa_region} (surface
 * kind / 10, for the biomes), {@code europa_solid} (1 in ice and rock, -1 in water and air, exact to the block) and
 * {@code europa_surface} (what ice and sea floor are made of and the floor's height in one number, for {@link Rule}).
 */
public enum EuropaDensity implements DensityFunction {
    EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE;

    private static final EuropaTerrain.Ice[] ICE = EuropaTerrain.Ice.values();
    private static final EuropaTerrain.Bed[] BED = EuropaTerrain.Bed.values();
    private static final int KINDS = ICE.length * BED.length, MIN_Y = -64;

    private final MapCodec<EuropaDensity> codec = MapCodec.unit(this);

    @Override
    public DensitySampler compileSampler(CompileContext context) {
        return new Sampler(this, context.createRandom(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "europa")).nextLong());
    }

    @Override
    public DensityFunction rewriteChildren(DfRewriteRule rule) {
        return this;
    }

    @Override
    public Interval range() {
        return switch (this) {
            case EUROPA_HEIGHT -> Interval.of(-64, 320);
            case EUROPA_REGION -> Interval.of(0, 0.2f);
            case EUROPA_SOLID -> Interval.of(-1, 1);
            case EUROPA_SURFACE -> Interval.of(0, KINDS * (EuropaTerrain.SPLIT - MIN_Y));
        };
    }

    @Override
    public @Axes int domainAxes() {
        return this == EUROPA_SOLID ? AXIS_X | AXIS_Y | AXIS_Z : AXIS_X | AXIS_Z;
    }

    @Override
    public MapCodec<EuropaDensity> codec() {
        return codec;
    }

    /** The terrain salt of this world, as the functions were compiled with it (for {@link EuropaStation} and the sonar). */
    public static long salt(net.minecraft.world.level.levelgen.RandomState random) {
        return JovianDensity.compiled(random, EUROPA_HEIGHT) instanceof Sampler s ? s.salt : 0;
    }

    private record Sampler(EuropaDensity kind, long salt) implements DensitySampler {
        private float value(EuropaTerrain.Column c, int y) {
            return switch (kind) {
                case EUROPA_HEIGHT -> c.top();
                case EUROPA_REGION -> c.region() / 10f;
                case EUROPA_SOLID -> c.solid(y) ? 1 : -1;
                case EUROPA_SURFACE -> c.ice().ordinal() + ICE.length * c.bed().ordinal() + KINDS * (c.floor() - MIN_Y);
            };
        }

        @Override
        public void sampleVolume(SamplerContext context, DensityBuffer out, DensityVolume volume) {
            int index = 0; // z, then x, then y, like the vanilla samplers
            for (int z = 0; z < volume.sizeZ(); z++) {
                for (int x = 0; x < volume.sizeX(); x++) {
                    EuropaTerrain.Column c = EuropaTerrain.at(volume.blockX(x), volume.blockZ(z), salt);
                    for (int y = 0; y < volume.sizeY(); y++) out.set(index++, value(c, volume.blockY(y)));
                }
            }
        }

        @Override
        public float sampleValue(SamplerContext context, int x, int y, int z) {
            return value(EuropaTerrain.at(x, z, salt), y);
        }
    }

    /** Material rule {@code spacers:europa}: the blocks of ice shell and sea floor, by the depth below their own surface (vanilla's stone depth runs on through the water, so it only serves for the ice). */
    public record Rule() implements MaterialRule {
        public static final MapCodec<Rule> CODEC = MapCodec.unit(new Rule());

        @Override
        public MapCodec<Rule> codec() {
            return CODEC;
        }

        @Override
        public RuleEvaluator compile(MaterialRuleContext context) {
            MaterialRules.DensityGetter surface = context.getDensitiesInChunk(EUROPA_SURFACE, false);
            return new RuleEvaluator() {
                private int lastX, lastZ, code = -1;

                @Override
                public BlockState tryApply(int x, int y, int z) {
                    if (code < 0 || x != lastX || z != lastZ) { // the same for the whole column
                        code = (int) surface.get();
                        lastX = x;
                        lastZ = z;
                    }
                    if (y >= EuropaTerrain.SPLIT) {
                        int depth = context.stoneDepthAbove(); // 1 = topmost block
                        return switch (ICE[code % ICE.length]) {
                            case SKIN -> Blocks.ICE.defaultBlockState();
                            case SALT -> (depth <= 4 ? Content.SALT_ICE : Content.EUROPA_ICE).get().defaultBlockState();
                            case SNOW -> depth <= 2 ? Blocks.SNOW_BLOCK.defaultBlockState() : Content.EUROPA_ICE.get().defaultBlockState();
                            case CLEAR -> Content.EUROPA_ICE.get().defaultBlockState();
                        };
                    }
                    EuropaTerrain.Bed bed = BED[code % KINDS / ICE.length];
                    int depth = code / KINDS + MIN_Y - y;
                    if (bed == EuropaTerrain.Bed.SILT && depth <= 4) return Content.SEAFLOOR_SILT.get().defaultBlockState();
                    return Content.SEAFLOOR_ROCK.get().defaultBlockState().setValue(SeafloorRockBlock.VENT, bed == EuropaTerrain.Bed.VENT && depth == 1);
                }
            };
        }
    }
}
