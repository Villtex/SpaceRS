package de.spacers.world;

import de.spacers.ship.Shipyard;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A copper mug of tea (docs/planeten/neptun-bauwerke.md). On a ship, like the ghost ship's, it still steams; in the station it has long been cold. */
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
        if (Shipyard.isYardChunk(pos.getX() >> 4, pos.getZ() >> 4) && random.nextInt(3) == 0) level.addParticle(ParticleTypes.WHITE_SMOKE, pos.getX() + 0.45 + 0.1 * random.nextDouble(), pos.getY() + 0.35, pos.getZ() + 0.45 + 0.1 * random.nextDouble(), 0, 0.01, 0);
    }
}
