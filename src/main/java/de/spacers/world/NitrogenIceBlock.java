package de.spacers.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.HalfTransparentBlock;
import net.minecraft.world.level.block.state.BlockState;

/** Nitrogen ice, white or clear (docs/planeten/triton.md): goes off as gas next to anything warm ({@link Triton#thaw}), a few seconds after that came, then bit by bit. */
public class NitrogenIceBlock extends HalfTransparentBlock {
    private static final int DELAY = 60;

    public NitrogenIceBlock(Properties p) {
        super(p.randomTicks());
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState old, boolean moved) {
        level.scheduleTick(pos, this, DELAY); // it may close a hollow with something warm in it
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction side, BlockPos next, BlockState nextState, RandomSource random) {
        if (Triton.burns(nextState)) ticks.scheduleTick(pos, this, DELAY);
        return super.updateShape(state, level, ticks, pos, side, next, nextState, random);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        Triton.thaw(level, pos);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        Triton.thaw(level, pos);
    }
}
