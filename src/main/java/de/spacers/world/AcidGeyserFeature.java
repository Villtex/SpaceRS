package de.spacers.world;

import java.util.ArrayList;
import java.util.List;

import com.mojang.serialization.MapCodec;
import de.spacers.Content;
import de.spacers.mob.VenusMob;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;

/** Puts the acid geyser vents of {@link VenusTerrain#geysers} that fall into this chunk on the surface, each in a ring of sulphur crust, with one or two acid runners. */
public record AcidGeyserFeature() implements Feature {
    public static final MapCodec<AcidGeyserFeature> CODEC = MapCodec.unit(new AcidGeyserFeature());

    @Override
    public MapCodec<AcidGeyserFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        int x0 = origin.getX() & ~15, z0 = origin.getZ() & ~15;
        List<int[]> vents = new ArrayList<>();
        VenusTerrain.geysers(x0, z0, x0 + 15, z0 + 15, level.getSeed(), vents);
        for (int[] v : vents) {
            BlockPos top = new BlockPos(v[0], level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, v[0], v[1]) - 1, v[1]);
            if (!level.getFluidState(top).isEmpty()) continue;
            for (int dx = -1; dx <= 1; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    BlockPos p = top.offset(dx, 0, dz);
                    if (level.getBlockState(p).isSolid()) level.setBlock(p, Content.SULFUR_CRUST.get().defaultBlockState(), Block.UPDATE_CLIENTS);
                }
            }
            level.setBlock(top, Content.ACID_VENT.get().defaultBlockState(), Block.UPDATE_CLIENTS);
            // its acid runners (mob/VenusMob.Runner): kept, or the first despawn check would leave the vents empty for good
            for (int i = 1 + random.nextInt(2); i > 0; i--) {
                VenusMob.Runner runner = Content.ACID_RUNNER.get().create(level.getLevel(), EntitySpawnReason.CHUNK_GENERATION);
                if (runner == null) break;
                runner.snapTo(top.getX() + 0.5 + 2 * i - 3, top.getY() + 1, top.getZ() + 1.5, random.nextFloat() * 360, 0);
                runner.setPersistenceRequired();
                runner.finalizeSpawn(level, level.getCurrentDifficultyAt(top), EntitySpawnReason.CHUNK_GENERATION, null);
                level.addFreshEntityWithPassengers(runner);
            }
        }
        return !vents.isEmpty();
    }
}
