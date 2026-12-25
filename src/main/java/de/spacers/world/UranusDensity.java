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
 * Density functions of the {@link UranusTerrain}: {@code spacers:uranus_height} (top of everything), {@code uranus_region} (surface kind /
 * 10, for the biomes), {@code uranus_solid} (±1 per block; the lava is the dimension's sea) and {@code uranus_block} (which
 * {@link UranusTerrain.Kind}, for {@link Rule}).
 */
public enum UranusDensity implements DensityFunction {
    URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID, URANUS_BLOCK;

    private static final UranusTerrain.Kind[] KINDS = UranusTerrain.Kind.values();

    private final MapCodec<UranusDensity> codec = MapCodec.unit(this);

    @Override
    public DensitySampler compileSampler(CompileContext context) {
        return new Sampler(this, context.createRandom(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "uranus")).nextLong());
    }

    @Override
    public DensityFunction rewriteChildren(DfRewriteRule rule) {
        return this;
    }

    @Override
    public Interval range() {
        return switch (this) {
            case URANUS_HEIGHT -> Interval.of(0, 320);
            case URANUS_REGION -> Interval.of(0, 0.3f);
            case URANUS_SOLID -> Interval.of(-1, 1);
            case URANUS_BLOCK -> Interval.of(0, KINDS.length);
        };
    }

    private boolean flat() {
        return this == URANUS_HEIGHT || this == URANUS_REGION;
    }

    @Override
    public @Axes int domainAxes() {
        return flat() ? AXIS_X | AXIS_Z : AXIS_X | AXIS_Y | AXIS_Z;
    }

    @Override
    public MapCodec<UranusDensity> codec() {
        return codec;
    }

    /** The terrain salt of this world, as the functions were compiled with it. */
    public static long salt(RandomState random) {
        return JovianDensity.compiled(random, URANUS_HEIGHT) instanceof Sampler s ? s.salt : 0;
    }

    /** The column a thread asked for last: the world is asked block by block, up one column after the other. */
    private record Last(int x, int z, long salt, UranusTerrain.Column column) {}

    private static final ThreadLocal<Last> LAST = new ThreadLocal<>();

    private static UranusTerrain.Column column(int x, int z, long salt) {
        Last last = LAST.get();
        if (last == null || last.x != x || last.z != z || last.salt != salt) LAST.set(last = new Last(x, z, salt, UranusTerrain.at(x, z, salt)));
        return last.column;
    }

    private record Sampler(UranusDensity kind, long salt) implements DensitySampler {
        @Override
        public void sampleVolume(SamplerContext context, DensityBuffer out, DensityVolume v) {
            int index = 0; // z, then x, then y, like the vanilla samplers
            for (int z = 0; z < v.sizeZ(); z++)
                for (int x = 0; x < v.sizeX(); x++, index += v.sizeY()) {
                    UranusTerrain.Column c = column(v.blockX(x), v.blockZ(z), salt);
                    if (kind.flat()) out.setRange(index, v.sizeY(), value(c, 0));
                    else {
                        int top = c.top();
                        for (int y = 0; y < v.sizeY(); y++) out.set(index + y, v.blockY(y) >= top ? air() : value(c, v.blockY(y)));
                    }
                }
        }

        private float air() {
            return kind == URANUS_SOLID ? -1 : 0;
        }

        private float value(UranusTerrain.Column c, int y) {
            return switch (kind) {
                case URANUS_HEIGHT -> c.top();
                case URANUS_REGION -> c.region() / 10f;
                case URANUS_SOLID -> switch (c.at(y)) {
                    case AIR, LAVA -> -1;
                    default -> 1;
                };
                case URANUS_BLOCK -> c.at(y).ordinal();
            };
        }

        @Override
        public float sampleValue(SamplerContext context, int x, int y, int z) {
            return value(column(x, z, salt), y);
        }
    }

    /** Material rule {@code spacers:uranus}: the blocks as {@link UranusTerrain} has them. */
    public record Rule() implements MaterialRule {
        public static final MapCodec<Rule> CODEC = MapCodec.unit(new Rule());

        @Override
        public MapCodec<Rule> codec() {
            return CODEC;
        }

        @Override
        public RuleEvaluator compile(MaterialRuleContext context) {
            MaterialRules.DensityGetter block = context.getDensitiesInChunk(URANUS_BLOCK, false);
            BlockState[] states = new BlockState[KINDS.length];
            for (UranusTerrain.Kind k : KINDS) states[k.ordinal()] = block(k).defaultBlockState();
            return (x, y, z) -> states[(int) block.get()];
        }

        private static Block block(UranusTerrain.Kind kind) {
            return switch (kind) {
                case BAND -> Blocks.SMOOTH_BASALT;
                case BLACK_ICE -> Content.BLACK_ICE.get();
                case GRIT -> Content.DIAMOND_GRIT.get();
                case CRYSTAL -> Content.RAW_DIAMOND_CRYSTAL.get();
                case IRON -> Blocks.RAW_IRON_BLOCK;
                case AIR, LAVA, ROCK -> Content.CORE_ROCK.get();
            };
        }
    }
}
