package de.spacers.world;

import com.mojang.serialization.MapCodec;
import de.spacers.Content;
import de.spacers.mob.MercuryMob;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;

/**
 * Puts one or two hollow snails on the hollow dust of a new chunk (one try in eight per placement). The hollows are too
 * small for Vanilla's natural spawning, which picks a random height and samples biomes at chunk corners.
 */
public record HollowSnailFeature() implements Feature {
    public static final MapCodec<HollowSnailFeature> CODEC = MapCodec.unit(new HollowSnailFeature());

    @Override
    public MapCodec<HollowSnailFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        if (random.nextInt(8) != 0 || !level.getBlockState(origin.below()).is(Content.HOLLOW_DUST.get())) return false;
        for (int i = 1 + random.nextInt(2); i > 0; i--) {
            MercuryMob.Snail snail = Content.HOLLOW_SNAIL.get().create(level.getLevel(), EntitySpawnReason.CHUNK_GENERATION);
            if (snail == null) return false;
            snail.snapTo(origin.getX() + 0.5 + i - 1, origin.getY(), origin.getZ() + 0.5, random.nextFloat() * 360, 0);
            snail.finalizeSpawn(level, level.getCurrentDifficultyAt(origin), EntitySpawnReason.CHUNK_GENERATION, null);
            level.addFreshEntityWithPassengers(snail);
        }
        return true;
    }
}
