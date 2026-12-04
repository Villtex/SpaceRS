package de.spacers.world;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

/**
 * Seal basalt: the unbreakable wall before the core's dome. One block of each wall gets a scheduled tick when the tube
 * is generated (LavaTube); when a player stands in front of it, the whole connected wall falls away. No key, no lock.
 */
public final class SealBlock extends Block {
    private static final int RANGE = 6;
    private static final int MAX = 512;

    public SealBlock(Properties props) {
        super(props);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.getEntitiesOfClass(Player.class, new AABB(pos).inflate(RANGE), p -> !p.isSpectator()).isEmpty()) {
            level.scheduleTick(pos, this, 10);
            return;
        }
        Set<BlockPos> seen = new HashSet<>();
        ArrayDeque<BlockPos> todo = new ArrayDeque<>();
        todo.add(pos);
        seen.add(pos);
        while (!todo.isEmpty() && seen.size() < MAX) {
            BlockPos at = todo.poll();
            level.setBlock(at, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
            for (Direction d : Direction.values()) {
                BlockPos next = at.relative(d);
                if (level.getBlockState(next).is(this) && seen.add(next)) todo.add(next);
            }
        }
        level.playSound(null, pos, SoundEvents.BEACON_DEACTIVATE, SoundSource.BLOCKS, 2, 0.5f);
    }
}
