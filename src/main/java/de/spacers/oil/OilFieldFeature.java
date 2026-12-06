package de.spacers.oil;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;

/**
 * An oil field (feature {@code spacers:oil_field}, Overworld): a flat lens of crude oil in the rock at the placed
 * height, sealed (rock that touches a cave or water stays rock), and a small tar pool on the surface above its middle
 * that gives it away. Reaches at most {@link #RX} blocks from the origin, so it stays in the chunks next to it.
 */
public record OilFieldFeature() implements Feature {
    public static final MapCodec<OilFieldFeature> CODEC = MapCodec.unit(new OilFieldFeature());
    static final int RX = 9;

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
        // tar pool: oil where the ground holds it on every side, a hint to dig or drill here
        int top = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, origin.getX(), origin.getZ()) - 1;
        for (int x = -1; x <= 1; x++)
            for (int z = -1; z <= 1; z++) {
                if (Math.abs(x) + Math.abs(z) == 2 && random.nextBoolean()) continue;
                p.set(origin.getX() + x, top, origin.getZ() + z);
                if (level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, p.getX(), p.getZ()) - 1 != top || !ground(level, p)) continue;
                level.setBlock(p, oil, 2);
            }
        return true;
    }

    private static boolean rock(BlockState s) {
        return s.is(BlockTags.BASE_STONE_OVERWORLD);
    }

    /** Solid ground below and on the four sides (or oil already placed there). */
    private static boolean ground(WorldGenLevel level, BlockPos p) {
        if (!level.getBlockState(p).isSolid() || !level.getBlockState(p.below()).isSolid()) return false;
        for (Direction d : Direction.Plane.HORIZONTAL) {
            BlockState s = level.getBlockState(p.relative(d));
            if (!s.isSolid() && !s.is(Content.CRUDE_OIL_BLOCK.get())) return false;
        }
        return true;
    }
}
