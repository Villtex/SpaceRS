package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;

/**
 * Hoarfrost on Callisto (docs/planeten/kallisto.md): turns the top block of every column of the chunk white where
 * {@link CallistoTerrain#at} says frost lies (crater rims, polar regions) and on ice knobs, by the real block height
 * above the ground around them. Biomes are too coarse for this.
 */
public record HoarfrostFeature() implements Feature {
    public static final MapCodec<HoarfrostFeature> CODEC = MapCodec.unit(new HoarfrostFeature());

    @Override
    public MapCodec<HoarfrostFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        long salt = CallistoDensity.salt(level.getLevel().getChunkSource().randomState());
        BlockState frost = Content.HOARFROST.get().defaultBlockState();
        int x0 = origin.getX() & ~15, z0 = origin.getZ() & ~15;
        boolean any = false;
        for (int x = x0; x < x0 + 16; x++) {
            for (int z = z0; z < z0 + 16; z++) {
                CallistoTerrain.Point p = CallistoTerrain.at(x, z, salt);
                BlockPos top = new BlockPos(x, level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1, z);
                boolean knob = p.height() - p.ground() > 1 && top.getY() - p.ground() >= CallistoTerrain.KNOB_FROST; // not on smeared ring scarps
                if (!p.frost() && !knob || !level.getBlockState(top).isSolid()) continue;
                level.setBlock(top, frost, Block.UPDATE_CLIENTS);
                any = true;
            }
        }
        return any;
    }
}
