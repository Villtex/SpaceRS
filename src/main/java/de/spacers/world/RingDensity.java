package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Interval;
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
 * Density functions of the {@link RingTerrain}, exact to the block: {@code spacers:rings_solid} (1 in ice, -1 in space) and
 * {@code spacers:rings_block} (its block code, for {@link Rule}). The same two of the {@link NeptuneIce}, {@code spacers:drift_ice_*} ({@link IceRule}).
 */
public enum RingDensity implements DensityFunction {
    RINGS_SOLID, RINGS_BLOCK, DRIFT_ICE_SOLID, DRIFT_ICE_BLOCK;

    private final MapCodec<RingDensity> codec = MapCodec.unit(this);

    @Override
    public DensitySampler compileSampler(CompileContext context) {
        return new Sampler(this, context.createRandom(Identifier.fromNamespaceAndPath(SpaceRS.MODID, neptune() ? "neptune" : "saturn_rings")).nextLong());
    }

    private boolean neptune() {
        return this == DRIFT_ICE_SOLID || this == DRIFT_ICE_BLOCK;
    }

    private boolean solid() {
        return this == RINGS_SOLID || this == DRIFT_ICE_SOLID;
    }

    @Override
    public DensityFunction rewriteChildren(DfRewriteRule rule) {
        return this;
    }

    @Override
    public Interval range() {
        return solid() ? Interval.of(-1, 1) : Interval.of(0, RingTerrain.DUST);
    }

    @Override
    public @Axes int domainAxes() {
        return AXIS_X | AXIS_Y | AXIS_Z;
    }

    @Override
    public MapCodec<RingDensity> codec() {
        return codec;
    }

    /** The salt of this world's rocks, as the functions were compiled with it. */
    public static long salt(RandomState random) {
        return JovianDensity.compiled(random, RINGS_SOLID) instanceof Sampler s ? s.salt : 0;
    }

    /** The same of Neptune's drift ice. */
    public static long iceSalt(RandomState random) {
        return JovianDensity.compiled(random, DRIFT_ICE_SOLID) instanceof Sampler s ? s.salt : 0;
    }

    private record Sampler(RingDensity kind, long salt) implements DensitySampler {
        private float value(byte block) {
            return !kind.solid() ? block : block == RingTerrain.NONE ? -1 : 1;
        }

        @Override
        public void sampleVolume(SamplerContext context, DensityBuffer out, DensityVolume v) {
            float empty = value(RingTerrain.NONE);
            out.setRange(0, v.size(), empty);
            for (RingTerrain.Body b : kind.neptune() ? NeptuneIce.bergs(v.minBlockX(), v.minBlockZ(), v.maxBlockX(), v.maxBlockZ(), salt)
                    : RingTerrain.bodies(v.minBlockX(), v.minBlockZ(), v.maxBlockX(), v.maxBlockZ(), salt)) {
                int x1 = index(b.x() + b.wide(), v.minBlockX(), v.stepBlockX(), v.sizeX()), z1 = index(b.z() + b.wide(), v.minBlockZ(), v.stepBlockZ(), v.sizeZ());
                int y1 = index(b.y() + b.high(), v.minBlockY(), v.stepBlockY(), v.sizeY());
                for (int z = index(b.z() - b.wide() - 1, v.minBlockZ(), v.stepBlockZ(), v.sizeZ()); z <= z1 && z < v.sizeZ(); z++)
                    for (int x = index(b.x() - b.wide() - 1, v.minBlockX(), v.stepBlockX(), v.sizeX()); x <= x1 && x < v.sizeX(); x++)
                        for (int y = index(b.y() - b.high() - 1, v.minBlockY(), v.stepBlockY(), v.sizeY()); y <= y1 && y < v.sizeY(); y++) {
                            int i = v.indexUnchecked(x, y, z);
                            if (out.get(i) != empty) continue;
                            byte block = b.at(v.blockX(x) + 0.5 - b.x(), v.blockY(y) + 0.5 - b.y(), v.blockZ(z) + 0.5 - b.z());
                            if (block != RingTerrain.NONE) out.set(i, value(block));
                        }
            }
        }

        /** Index of the sample at or before block coordinate {@code at}, from 0 to {@code size} (past the end). */
        private static int index(double at, int min, int step, int size) {
            return (int) Math.clamp(Math.floor((at - min) / step), 0, size);
        }

        @Override
        public float sampleValue(SamplerContext context, int x, int y, int z) {
            return value(kind.neptune() ? NeptuneIce.block(x, y, z, salt) : RingTerrain.block(x, y, z, salt));
        }
    }

    /** Material rule {@code spacers:saturn_rings}: ring ice, dirty ring ice and ring dust as {@link RingTerrain} has them. */
    public record Rule() implements MaterialRule {
        public static final MapCodec<Rule> CODEC = MapCodec.unit(new Rule());

        @Override
        public MapCodec<Rule> codec() {
            return CODEC;
        }

        @Override
        public RuleEvaluator compile(MaterialRuleContext context) {
            MaterialRules.DensityGetter block = context.getDensitiesInChunk(RINGS_BLOCK, false);
            return (x, y, z) -> (switch ((int) block.get()) {
                case RingTerrain.DIRTY -> Content.DIRTY_RING_ICE;
                case RingTerrain.DUST -> Content.RING_DUST;
                default -> Content.RING_ICE;
            }).get().defaultBlockState();
        }
    }

    /** Material rule {@code spacers:neptune}: hot ice and heavy ice as {@link NeptuneIce} has them. */
    public record IceRule() implements MaterialRule {
        public static final MapCodec<IceRule> CODEC = MapCodec.unit(new IceRule());

        @Override
        public MapCodec<IceRule> codec() {
            return CODEC;
        }

        @Override
        public RuleEvaluator compile(MaterialRuleContext context) {
            MaterialRules.DensityGetter block = context.getDensitiesInChunk(DRIFT_ICE_BLOCK, false);
            return (x, y, z) -> ((int) block.get() == NeptuneIce.HEAVY ? Content.HEAVY_ICE : Content.HOT_ICE).get().defaultBlockState();
        }
    }
}
