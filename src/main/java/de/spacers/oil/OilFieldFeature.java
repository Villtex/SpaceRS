package de.spacers.oil;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;

/**
 * An oil field (feature {@code spacers:oil_field}, Overworld): a flat lens of crude oil in the rock at the placed
 * height, sealed (rock that touches a cave or water stays rock), and a tar pool in a hollow on the surface above its
 * middle that gives it away. Reaches at most {@link #RX} blocks from the origin, so it stays in the chunks next to it.
 */
public record OilFieldFeature() implements Feature {
    public static final MapCodec<OilFieldFeature> CODEC = MapCodec.unit(new OilFieldFeature());
    static final int RX = 9;
    private static final BlockState AIR = Blocks.AIR.defaultBlockState();

    @Override
    public MapCodec<OilFieldFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        BlockState oil = Content.CRUDE_OIL_BLOCK.get().defaultBlockState();
        double rx = 5 + random.nextInt(RX - 4), rz = 5 + random.nextInt(RX - 4), ry = 2 + random.nextInt(3);
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos(), n = new BlockPos.MutableBlockPos();
        int placed = 0;
        for (int x = -RX; x <= RX; x++)
            for (int z = -RX; z <= RX; z++)
                for (int y = -4; y <= 4; y++) {
                    if (x * x / (rx * rx) + y * y / (ry * ry) + z * z / (rz * rz) > 1) continue;
                    if (!rock(level.getBlockState(p.setWithOffset(origin, x, y, z)))) continue;
                    boolean sealed = true;
                    for (Direction d : Direction.values()) {
                        BlockState s = level.getBlockState(n.setWithOffset(p, d));
                        if (!rock(s) && !s.is(oil.getBlock())) sealed = false;
                    }
                    if (!sealed) continue;
                    level.setBlock(p, oil, 2);
                    placed++;
                }
        if (placed == 0) return false;
        // tar pool: a hollow over the middle, oil level with its lowest ground, a hint to drill here; none in water
        int level0 = Integer.MAX_VALUE, high = Integer.MIN_VALUE;
        for (int x = -2; x <= 2; x++)
            for (int z = -2; z <= 2; z++) {
                if (!pool(x, z)) continue;
                int top = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, origin.getX() + x, origin.getZ() + z) - 1;
                if (!level.getFluidState(p.set(origin.getX() + x, top, origin.getZ() + z)).isEmpty()) return true;
                level0 = Math.min(level0, top);
                high = Math.max(high, top);
            }
        if (high - level0 > 6) return true; // too steep for a pool
        for (int x = -2; x <= 2; x++)
            for (int z = -2; z <= 2; z++) {
                if (!pool(x, z)) continue;
                p.set(origin.getX() + x, level0, origin.getZ() + z);
                if (!ground(level, p, x, z)) continue;
                int top = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, p.getX(), p.getZ()) - 1;
                for (int y = top; y > level0; y--) level.setBlock(n.set(p.getX(), y, p.getZ()), AIR, 2);
                level.setBlock(p, oil, 2);
            }
        return true;
    }

    private static boolean rock(BlockState s) {
        return s.is(BlockTags.BASE_STONE_OVERWORLD);
    }

    /** Cells of the tar pool: a round patch five across. */
    private static boolean pool(int x, int z) {
        return x * x + z * z <= 5;
    }

    /** Solid ground below and solid on every side that is not pool. */
    private static boolean ground(WorldGenLevel level, BlockPos p, int x, int z) {
        if (!level.getBlockState(p.below()).isSolid()) return false;
        for (Direction d : Direction.Plane.HORIZONTAL)
            if (!pool(x + d.getStepX(), z + d.getStepZ()) && !level.getBlockState(p.relative(d)).isSolid()) return false;
        return true;
    }
}
