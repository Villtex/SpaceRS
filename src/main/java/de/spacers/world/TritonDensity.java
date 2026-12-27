package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Interval;
import net.minecraft.world.level.block.Block;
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
 * Density functions of the {@link TritonTerrain}: {@code spacers:triton_height}, {@code triton_region} (surface kind / 10, for the biomes) and
 * {@code triton_ground} (what lies on top and how thick, in one number, for {@link Rule}).
 */
public enum TritonDensity implements DensityFunction {
    TRITON_HEIGHT, TRITON_REGION, TRITON_GROUND;

    private static final TritonTerrain.Ground[] GROUND = TritonTerrain.Ground.values();
    /** The cover stays below this, blocks. */
    private static final int DEEPEST = 64;

    private final MapCodec<TritonDensity> codec = MapCodec.unit(this);

    @Override
    public DensitySampler compileSampler(CompileContext context) {
        return new Sampler(this, context.createRandom(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "triton")).nextLong());
    }

    @Override
    public DensityFunction rewriteChildren(DfRewriteRule rule) {
        return this;
    }

    @Override
    public Interval range() {
        return switch (this) {
            case TRITON_HEIGHT -> Interval.of(0, 320);
            case TRITON_REGION -> Interval.of(0, 0.3f);
            case TRITON_GROUND -> Interval.of(0, GROUND.length * DEEPEST);
        };
    }

    @Override
    public @Axes int domainAxes() {
        return AXIS_X | AXIS_Z;
    }

    @Override
    public MapCodec<TritonDensity> codec() {
        return codec;
    }

    /** The terrain salt of this world, as the functions were compiled with it. */
    public static long salt(RandomState random) {
        return JovianDensity.compiled(random, TRITON_HEIGHT) instanceof Sampler s ? s.salt : 0;
    }

    private record Sampler(TritonDensity kind, long salt) implements DensitySampler {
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
            TritonTerrain.Column c = TritonTerrain.at(x, z, salt);
            return switch (kind) {
                case TRITON_HEIGHT -> c.height();
                case TRITON_REGION -> c.region() / 10f;
                case TRITON_GROUND -> c.ground().ordinal() + GROUND.length * Math.min(c.cover(), DEEPEST - 1);
            };
        }
    }

    /** Material rule {@code spacers:triton}: the blocks of the {@link TritonTerrain}, under the cover dirty water ice. */
    public record Rule() implements MaterialRule {
        public static final MapCodec<Rule> CODEC = MapCodec.unit(new Rule());

        @Override
        public MapCodec<Rule> codec() {
            return CODEC;
        }

        @Override
        public RuleEvaluator compile(MaterialRuleContext context) {
            MaterialRules.DensityGetter ground = context.getDensitiesInChunk(TRITON_GROUND, false);
            return new RuleEvaluator() {
                private int lastX, lastZ, code = -1;

                @Override
                public BlockState tryApply(int x, int y, int z) {
                    if (code < 0 || x != lastX || z != lastZ) { // the same for the whole column
                        code = (int) ground.get();
                        lastX = x;
                        lastZ = z;
                    }
                    int depth = context.stoneDepthAbove(), cover = code / GROUND.length; // depth 1 = topmost block
                    Block block = switch (GROUND[code % GROUND.length]) {
                        case NITROGEN -> depth <= cover ? Content.NITROGEN_ICE.get() : null;
                        case CLEAR -> depth <= cover ? Content.CLEAR_NITROGEN_ICE.get() : depth <= cover + 2 ? Content.THOLIN_DUST.get() : null; // the dark ground the sun warms
                        case DUSTED -> depth <= cover ? Content.THOLIN_DUST.get() : depth <= cover + 7 ? Content.NITROGEN_ICE.get() : null;
                        case THOLIN -> depth <= cover ? Content.THOLIN_DUST.get() : null;
                        case LAVA -> depth <= cover ? Content.CRYOLAVA.get() : null;
                        case ICE -> null;
                    };
                    return (block == null ? Content.TRITON_ICE.get() : block).defaultBlockState();
                }
            };
        }
    }
}
