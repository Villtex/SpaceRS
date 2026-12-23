package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Interval;
import net.minecraft.world.level.Level;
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
import net.minecraft.world.level.levelgen.densityfunction.op.SliceFunction;
import net.minecraft.world.level.levelgen.material.MaterialRuleContext;
import net.minecraft.world.level.levelgen.material.MaterialRules;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.material.rule.RuleEvaluator;

/**
 * Density functions {@code spacers:ganymede_height} and {@code ganymede_region}: the {@link GanymedeTerrain} height in
 * blocks and surface kind / 10 (for the biomes); the same for the {@link IoTerrain}, and {@code spacers:ganymede_ground} and
 * {@code spacers:io_ground}, what the ground is made of (for {@link GanymedeRule} and {@link IoRule}).
 */
public enum JovianDensity implements DensityFunction {
    GANYMEDE_HEIGHT, GANYMEDE_REGION, GANYMEDE_GROUND, IO_HEIGHT, IO_REGION, IO_GROUND;

    public static final ResourceKey<Level> GANYMEDE =
            ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "ganymede"));

    private static final IoTerrain.Ground[] GROUND = IoTerrain.Ground.values();
    private static final GanymedeTerrain.Ground[] GANYMEDE_GROUNDS = GanymedeTerrain.Ground.values();

    private final MapCodec<JovianDensity> codec = MapCodec.unit(this);

    @Override
    public DensitySampler compileSampler(CompileContext context) {
        return new Sampler(this, context.createRandom(Identifier.fromNamespaceAndPath(SpaceRS.MODID, ordinal() < IO_HEIGHT.ordinal() ? "ganymede" : "io")).nextLong());
    }

    @Override
    public DensityFunction rewriteChildren(DfRewriteRule rule) {
        return this;
    }

    @Override
    public Interval range() {
        return switch (this) {
            case GANYMEDE_HEIGHT, IO_HEIGHT -> Interval.of(GanymedeTerrain.MIN, GanymedeTerrain.MAX);
            case GANYMEDE_REGION, IO_REGION -> Interval.of(0, 0.3f);
            case GANYMEDE_GROUND -> Interval.of(0, GANYMEDE_GROUNDS.length * (GanymedeTerrain.MAX - GanymedeTerrain.MIN + 1));
            case IO_GROUND -> Interval.of(0, GROUND.length);
        };
    }

    @Override
    public @Axes int domainAxes() {
        return AXIS_X | AXIS_Z;
    }

    @Override
    public MapCodec<JovianDensity> codec() {
        return codec;
    }

    /** Ganymede's terrain salt of this world. */
    public static long ganymedeSalt(RandomState random) {
        return compiled(random, GANYMEDE_HEIGHT) instanceof Sampler s ? s.salt : 0;
    }

    /** Io's terrain salt of this world, as the functions were compiled with it (for {@link IoVolcanoes}). */
    public static long ioSalt(RandomState random) {
        return compiled(random, IO_HEIGHT) instanceof Sampler s ? s.salt : 0;
    }

    /** The sampler {@code f} itself compiled to: the game wraps one that does not depend on y into a slice, which hides the salt in it. */
    static DensitySampler compiled(RandomState random, DensityFunction f) {
        DensitySampler s = random.getSampler(f);
        return s instanceof SliceFunction.YSampler slice ? slice.input() : s;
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
                case GANYMEDE_GROUND -> {
                    GanymedeTerrain.Point p = GanymedeTerrain.at(x, z, salt);
                    yield p.ground().ordinal() + GANYMEDE_GROUNDS.length * (p.cap() - (int) GanymedeTerrain.MIN);
                }
                case IO_HEIGHT -> IoTerrain.at(x, z, salt).height();
                case IO_REGION -> IoTerrain.at(x, z, salt).region() / 10f;
                case IO_GROUND -> IoTerrain.at(x, z, salt).ground().ordinal();
            };
        }
    }

    /** Material rule {@code spacers:ganymede}: the blocks of the {@link GanymedeTerrain}; clean ice, with a dark cover on the old land. */
    public record GanymedeRule() implements MaterialRule {
        public static final MapCodec<GanymedeRule> CODEC = MapCodec.unit(new GanymedeRule());

        @Override
        public MapCodec<GanymedeRule> codec() {
            return CODEC;
        }

        @Override
        public RuleEvaluator compile(MaterialRuleContext context) {
            MaterialRules.DensityGetter ground = context.getDensitiesInChunk(GANYMEDE_GROUND, false);
            return new RuleEvaluator() {
                private int lastX, lastZ, code = -1;

                @Override
                public BlockState tryApply(int x, int y, int z) {
                    if (code < 0 || x != lastX || z != lastZ) { // once per column: asked for every block it took ten times as long
                        code = (int) ground.get();
                        lastX = x;
                        lastZ = z;
                    }
                    int depth = context.stoneDepthAbove(), cap = code / GANYMEDE_GROUNDS.length + (int) GanymedeTerrain.MIN; // depth 1 = topmost block
                    Block block = switch (GANYMEDE_GROUNDS[code % GANYMEDE_GROUNDS.length]) {
                        case DARK -> depth <= 3 ? Content.GANYMEDE_DARK_DUST.get() : null;
                        case BRIGHT -> depth <= 2 ? Content.GANYMEDE_DUST.get() : null;
                        case FROST -> depth <= 2 ? Content.HOARFROST.get() : null;
                        case SMOOTH -> depth <= 6 ? Content.GANYMEDE_SMOOTH_ICE.get() : null;
                        case RIFT -> cap - y < 6 ? Content.GANYMEDE_SMOOTH_ICE.get() : cap - y < 14 ? null : cap - y < 28 ? Blocks.PACKED_ICE : Blocks.BLUE_ICE;
                        case CLIFF -> null;
                    };
                    if (block == null) // the dark cover, and below it thin dark layers, dipping, where a cliff may show them
                        block = y >= cap || depth <= 12 && Math.floorMod(Math.floorDiv(10 * y + 3 * x + 2 * z, 10), 19) == 0 ? Content.GANYMEDE_ROCK.get() : Content.GANYMEDE_ICE.get();
                    return block.defaultBlockState();
                }
            };
        }
    }

    /** Material rule {@code spacers:io}: the blocks of the {@link IoTerrain}, exact to the column (biomes are only 4 wide). */
    public record IoRule() implements MaterialRule {
        public static final MapCodec<IoRule> CODEC = MapCodec.unit(new IoRule());
        /** Depth of the lava lakes. */
        private static final int LAKE = 5;

        @Override
        public MapCodec<IoRule> codec() {
            return CODEC;
        }

        @Override
        public RuleEvaluator compile(MaterialRuleContext context) {
            MaterialRules.DensityGetter ground = context.getDensitiesInChunk(IO_GROUND, false);
            return (x, y, z) -> {
                int depth = context.stoneDepthAbove(); // 1 = topmost block
                Block block = depth > 12 ? null : switch (GROUND[(int) ground.get()]) {
                    case YELLOW -> depth <= 3 ? Content.YELLOW_SULFUR.get() : null;
                    case ORANGE -> depth <= 3 ? Content.ORANGE_SULFUR.get() : null;
                    case RED -> depth <= 3 ? Content.RED_SULFUR.get() : null;
                    case FROST -> depth <= 2 ? Content.SULFUR_DIOXIDE_FROST.get() : depth <= 4 ? Content.YELLOW_SULFUR.get() : null;
                    case CRUST -> depth <= 2 ? Content.SULFUR_CRUST.get() : null;
                    case CLIFF -> switch (Math.floorMod(y, 17)) { // sulphur between the old lavas
                        case 0, 1 -> Content.ORANGE_SULFUR.get();
                        case 7 -> Content.SULFUR_CRUST.get();
                        case 12 -> Content.RED_SULFUR.get();
                        default -> null;
                    };
                    case ROCK -> switch (Math.floorMod(Math.floorDiv(10 * y + 4 * x + 3 * z, 10), 37)) { // the layers of a tilted block dip
                        case 0, 1 -> Content.ORANGE_SULFUR.get();
                        case 15 -> Content.SULFUR_DIOXIDE_FROST.get();
                        default -> null;
                    };
                    case BASALT -> null;
                    case HOT -> depth == 1 ? Blocks.MAGMA_BLOCK : null;
                    case LAVA -> depth <= LAKE ? Blocks.LAVA : null;
                };
                return (block == null ? Content.IO_BASALT.get() : block).defaultBlockState();
            };
        }
    }
}
