package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;

/**
 * Writes the part of the {@link MagmaChamber} that lies in the chunk being decorated (feature {@code spacers:magma_chamber},
 * volcano biome). The chamber floor follows from the caldera floor over the altar, read from {@code spacers:mars_height}
 * with the world's own seed.
 */
public record MagmaChamberFeature() implements Feature {
    public static final MapCodec<MagmaChamberFeature> CODEC = MapCodec.unit(new MagmaChamberFeature());
    static final int REACH = 26;

    @Override
    public MapCodec<MagmaChamberFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        int cx = MarsTerrain.BIG_VOLCANO_X, cz = MarsTerrain.BIG_VOLCANO_Z;
        ChunkPos chunk = ChunkPos.containing(origin);
        int x0 = chunk.getMinBlockX(), z0 = chunk.getMinBlockZ();
        if (x0 + 15 < cx - REACH || x0 > cx + REACH || z0 + 15 < cz - REACH || z0 > cz + REACH) return false;
        int f = (int) Math.floor(level.getLevel().getChunkSource().randomState().sampleBlockValueUncached(MarsDensity.HEIGHT, cx, 0, cz)) - MagmaChamber.DEPTH;
        BlockState air = Blocks.AIR.defaultBlockState(), shell = Content.CHAMBER_ROCK.get().defaultBlockState();
        BlockState floor = Blocks.SMOOTH_BASALT.defaultBlockState(), lava = Blocks.LAVA.defaultBlockState(), pillar = Blocks.BASALT.defaultBlockState();
        BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
        for (int x = x0; x < x0 + 16; x++) {
            for (int z = z0; z < z0 + 16; z++) {
                int top = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z);
                for (int y = f - 5; y < Math.max(top, f + 30); y++) {
                    BlockState s = switch (MagmaChamber.kind(x - cx, y, z - cz, f, top)) {
                        case NONE -> null;
                        case AIR -> air;
                        case SHELL -> shell;
                        case FLOOR -> floor;
                        case LAVA -> lava;
                        case PILLAR, RAMP -> pillar;
                        case ALTAR -> Content.MAGMA_ALTAR.get().defaultBlockState();
                    };
                    if (s == null) continue;
                    level.setBlock(at.set(x, y, z), s, 2);
                    if (s.is(Content.MAGMA_ALTAR.get())) level.scheduleTick(at.immutable(), s.getBlock(), 20); // calls the boss when a player comes
                }
            }
        }
        return true;
    }
}
