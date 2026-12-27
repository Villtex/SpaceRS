package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;

/** Jump crystals in the dead vents of Triton (docs/planeten/triton.md, Teil 13zz13), where {@link TritonGeysers#crystal} says: they stand on the ground, or lean out of the wall behind them. */
public record JumpCrystalFeature() implements Feature {
    public static final MapCodec<JumpCrystalFeature> CODEC = MapCodec.unit(new JumpCrystalFeature());

    @Override
    public MapCodec<JumpCrystalFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        int x0 = origin.getX() & ~15, z0 = origin.getZ() & ~15;
        boolean any = false;
        for (int x = x0; x < x0 + 16; x++) {
            for (int z = z0; z < z0 + 16; z++) {
                if (!TritonGeysers.crystal(x, z)) continue;
                BlockPos at = new BlockPos(x, level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z), z);
                Direction out = Direction.UP;
                for (Direction d : Direction.Plane.HORIZONTAL) {
                    BlockPos wall = at.relative(d);
                    if (random.nextBoolean() && level.getBlockState(wall).isFaceSturdy(level, wall, d.getOpposite())) out = d.getOpposite();
                }
                level.setBlock(at, Content.JUMP_CRYSTAL_CLUSTER.get().defaultBlockState().setValue(AmethystClusterBlock.FACING, out), Block.UPDATE_CLIENTS);
                any = true;
            }
        }
        return any;
    }
}
