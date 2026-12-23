package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;

/**
 * The altar of the kraken's lair (feature {@code spacers:kraken_altar}, ocean biome): on a plinth of sea floor rock with a small smoking vent at
 * each corner, {@link KrakenAltarBlock#ALTAR_OFF} blocks south of the field's middle. The plinth lies within one chunk's reach.
 */
public record KrakenAltarFeature() implements Feature {
    public static final MapCodec<KrakenAltarFeature> CODEC = MapCodec.unit(new KrakenAltarFeature());
    private static final int[] VENTS = {4, 2, 3, 5};

    @Override
    public MapCodec<KrakenAltarFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        int x = EuropaTerrain.LAIR_X, z = EuropaTerrain.LAIR_Z + KrakenAltarBlock.ALTAR_OFF;
        if (x >> 4 != origin.getX() >> 4 || z >> 4 != origin.getZ() >> 4) return false;
        BlockPos floor = new BlockPos(x, EuropaTerrain.LAIR_FLOOR, z); // the first block of water
        BlockState rock = Content.SEAFLOOR_ROCK.get().defaultBlockState();
        for (int dx = -3; dx <= 3; dx++) {
            for (int dz = -3; dz <= 3; dz++) {
                if (Math.abs(dx) + Math.abs(dz) < 6) level.setBlock(floor.offset(dx, 0, dz), rock, Block.UPDATE_CLIENTS);
            }
        }
        for (int i = 0; i < 4; i++) {
            BlockPos foot = floor.offset(i % 2 == 0 ? -2 : 2, 0, i < 2 ? -2 : 2);
            for (int y = 1; y <= VENTS[i]; y++) level.setBlock(foot.above(y), rock.setValue(SeafloorRockBlock.VENT, y == VENTS[i]), Block.UPDATE_CLIENTS);
        }
        level.setBlock(floor.above(KrakenAltarBlock.PLINTH), Content.KRAKEN_ALTAR.get().defaultBlockState(), Block.UPDATE_CLIENTS);
        return true;
    }
}
