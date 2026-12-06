package de.spacers.oil;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Oil slick: a film of crude oil on still water (or sea ice) over an offshore oil field ({@link OilField}); bubbles of gas rise
 * through it. Floats like a lily pad, but nothing bumps into it, and it drops nothing.
 */
public class OilSlickBlock extends VegetationBlock {
    private static final VoxelShape SHAPE = Block.column(16, 0, 0.5);

    public OilSlickBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected boolean mayPlaceOn(BlockState below, BlockGetter level, BlockPos pos) {
        return (level.getFluidState(pos).is(FluidTags.WATER) || below.is(BlockTags.ICE)) && level.getFluidState(pos.above()).isEmpty();
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(6) == 0)
            level.addParticle(ParticleTypes.BUBBLE_POP, pos.getX() + random.nextDouble(), pos.getY() + 0.05, pos.getZ() + random.nextDouble(), 0, 0.02, 0);
    }
}
