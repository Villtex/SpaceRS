package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Interval;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.RandomState;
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
 * Density functions of the {@link TitanTerrain}: {@code spacers:titan_height} (top of ground or methane), {@code titan_region} (surface
 * kind / 10, for the biomes) and {@code titan_ground} (what lies on top, how thick, and how deep the methane, in one number, for {@link Rule}).
 */
public enum TitanDensity implements DensityFunction {
    TITAN_HEIGHT, TITAN_REGION, TITAN_GROUND;

    private static final TitanTerrain.Ground[] GROUND = TitanTerrain.Ground.values();
    /** Cover and depth of the methane stay below this, blocks. */
    private static final int DEEPEST = 64;

    private final MapCodec<TitanDensity> codec = MapCodec.unit(this);

    @Override
    public DensitySampler compileSampler(CompileContext context) {
        return new Sampler(this, context.createRandom(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "titan")).nextLong());
    }

    @Override
    public DensityFunction rewriteChildren(DfRewriteRule rule) {
        return this;
    }

    @Override
    public Interval range() {
        return switch (this) {
            case TITAN_HEIGHT -> Interval.of(0, 320);
            case TITAN_REGION -> Interval.of(0, 0.3f);
            case TITAN_GROUND -> Interval.of(0, GROUND.length * DEEPEST * DEEPEST);
        };
    }

    @Override
    public @Axes int domainAxes() {
        return AXIS_X | AXIS_Z;
    }

    @Override
    public MapCodec<TitanDensity> codec() {
        return codec;
    }

    /** The terrain salt of this world, as the functions were compiled with it. */
    public static long salt(RandomState random) {
        return JovianDensity.compiled(random, TITAN_HEIGHT) instanceof Sampler s ? s.salt : 0;
    }

    private record Sampler(TitanDensity kind, long salt) implements DensitySampler {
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
            TitanTerrain.Column c = TitanTerrain.at(x, z, salt);
            return switch (kind) {
                case TITAN_HEIGHT -> c.top();
                case TITAN_REGION -> c.region() / 10f;
                case TITAN_GROUND -> c.ground().ordinal() + GROUND.length * (Math.min(c.cover(), DEEPEST - 1) + DEEPEST * (c.top() - c.height()));
            };
        }
    }

    /** Material rule {@code spacers:titan}: the blocks of the {@link TitanTerrain}; methane where the column says so, under the cover ice rock with dipping layers of soil. */
    public record Rule() implements MaterialRule {
        public static final MapCodec<Rule> CODEC = MapCodec.unit(new Rule());

        @Override
        public MapCodec<Rule> codec() {
            return CODEC;
        }

        @Override
        public RuleEvaluator compile(MaterialRuleContext context) {
            MaterialRules.DensityGetter ground = context.getDensitiesInChunk(TITAN_GROUND, false);
            return new RuleEvaluator() {
                private int lastX, lastZ, code = -1;

                @Override
                public BlockState tryApply(int x, int y, int z) {
                    if (code < 0 || x != lastX || z != lastZ) { // the same for the whole column
                        code = (int) ground.get();
                        lastX = x;
                        lastZ = z;
                    }
                    int depth = context.stoneDepthAbove() - code / GROUND.length / DEEPEST; // 1 = topmost block of the ground
                    if (depth <= 0) return Content.METHANE_BLOCK.get().defaultBlockState();
                    Block block = depth > code / GROUND.length % DEEPEST ? null : switch (GROUND[code % GROUND.length]) {
                        case SOIL -> Content.ORGANIC_SOIL.get();
                        case SAND -> Content.ORGANIC_SAND.get();
                        case PEBBLES -> Content.TITAN_PEBBLES.get();
                        case FLOW -> Blocks.PACKED_ICE;
                        case ROCK -> null;
                    };
                    if (block == null) block = depth <= 48 && Math.floorMod(Math.floorDiv(10 * y + 2 * x + z, 10), 13) == 0 ? Content.ORGANIC_SOIL.get() : Content.TITAN_ICE_ROCK.get();
                    return block.defaultBlockState();
                }
            };
        }
    }
}
