package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.mob.CleopatraGuardian;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;

/**
 * Cleopatra crater (feature {@code spacers:cleopatra}, crater biome): the guardian lies folded at the centre of the level
 * inner basin, the tellurium altar stands on a small metal frost plinth ALTAR_OFF blocks east of it, towards the
 * channel. Each goes in when its own chunk is decorated.
 */
public record CleopatraFeature() implements Feature {
    public static final MapCodec<CleopatraFeature> CODEC = MapCodec.unit(new CleopatraFeature());

    @Override
    public MapCodec<CleopatraFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        int x0 = origin.getX() & ~15, z0 = origin.getZ() & ~15, cx = VenusTerrain.CLEO_X, cz = VenusTerrain.CLEO_Z, ax = cx + CleopatraGuardian.ALTAR_OFF;
        boolean placed = false;
        if (in(ax, cz, x0, z0)) {
            BlockPos altar = top(level, ax, cz);
            for (int dx = -1; dx <= 1; dx++) {
                for (int dz = -1; dz <= 1; dz++) level.setBlock(altar.offset(dx, -1, dz), Content.METAL_FROST.get().defaultBlockState(), Block.UPDATE_CLIENTS);
            }
            level.setBlock(altar, Content.CLEOPATRA_ALTAR.get().defaultBlockState(), Block.UPDATE_CLIENTS);
            placed = true;
        }
        if (in(cx, cz, x0, z0)) {
            CleopatraGuardian g = CleopatraGuardian.dormant(level.getLevel(), top(level, cx, cz), EntitySpawnReason.CHUNK_GENERATION);
            if (g != null) {
                level.addFreshEntityWithPassengers(g);
                placed = true;
            }
        }
        return placed;
    }

    private static boolean in(int x, int z, int x0, int z0) {
        return x >= x0 && x < x0 + 16 && z >= z0 && z < z0 + 16;
    }

    private static BlockPos top(WorldGenLevel level, int x, int z) {
        return new BlockPos(x, level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z), z);
    }
}
