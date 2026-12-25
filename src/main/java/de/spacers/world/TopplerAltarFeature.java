package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;

/**
 * The {@link TopplerAltarBlock} in the middle of the scar (feature {@code spacers:toppler_altar}, scar biome) on a low heap of iron debris, four splinters of it
 * standing round it, all leaning away.
 */
public record TopplerAltarFeature() implements Feature {
    public static final MapCodec<TopplerAltarFeature> CODEC = MapCodec.unit(new TopplerAltarFeature());
    /** Height of the splinter at each corner; its top half stands a block further out. */
    private static final int[] SPLINTERS = {3, 5, 4, 2};

    @Override
    public MapCodec<TopplerAltarFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        if (UranusTerrain.SCAR_X >> 4 != origin.getX() >> 4 || UranusTerrain.SCAR_Z >> 4 != origin.getZ() >> 4) return false;
        BlockPos floor = new BlockPos(UranusTerrain.SCAR_X, UranusTerrain.SCAR_FLOOR, UranusTerrain.SCAR_Z); // the first block of air
        for (int dx = -2; dx <= 2; dx++)
            for (int dz = -2; dz <= 2; dz++)
                if (Math.abs(dx) + Math.abs(dz) < 3) level.setBlock(floor.offset(dx, Math.abs(dx) + Math.abs(dz) < 2 ? 0 : -1, dz), Blocks.RAW_IRON_BLOCK.defaultBlockState(), Block.UPDATE_CLIENTS);
        for (int i = 0; i < 4; i++) {
            int sx = i % 2 == 0 ? -1 : 1, sz = i < 2 ? -1 : 1;
            for (int y = -1; y < SPLINTERS[i]; y++) {
                if (y <= SPLINTERS[i] / 2) level.setBlock(floor.offset(sx * 3, y, sz * 3), Blocks.RAW_IRON_BLOCK.defaultBlockState(), Block.UPDATE_CLIENTS);
                if (y >= SPLINTERS[i] / 2) level.setBlock(floor.offset(sx * 4, y, sz * 3), Blocks.RAW_IRON_BLOCK.defaultBlockState(), Block.UPDATE_CLIENTS);
            }
        }
        level.setBlock(floor.above(TopplerAltarBlock.PLINTH), Content.TOPPLER_ALTAR.get().defaultBlockState(), Block.UPDATE_CLIENTS);
        return true;
    }
}
