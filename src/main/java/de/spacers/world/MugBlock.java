package de.spacers.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A copper mug of tea that does not get cold (docs/planeten/neptun-bauwerke.md: the table of the ghost ship). */
public class MugBlock extends Block {
    private static final VoxelShape SHAPE = Block.box(5.5, 0, 5.5, 10.5, 5, 10.5);

    public MugBlock(Properties p) {
        super(p);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return SHAPE;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(3) == 0) level.addParticle(ParticleTypes.WHITE_SMOKE, pos.getX() + 0.45 + 0.1 * random.nextDouble(), pos.getY() + 0.35, pos.getZ() + 0.45 + 0.1 * random.nextDouble(), 0, 0.01, 0);
    }
}
