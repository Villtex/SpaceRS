package de.spacers.world;

import de.spacers.Content;
import de.spacers.mob.Core;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

/**
 * Invisible block on the floor centre of the core's dome (like the boss spawners of Twilight Forest): it gets a
 * scheduled tick when the tube is generated and calls the core as soon as a player is inside the dome, then turns to
 * air. Nothing happens on peaceful.
 */
public final class CoreSummonerBlock extends Block {
    private static final double RANGE = 13;

    public CoreSummonerBlock(Properties props) {
        super(props);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }

    @Override
    protected void onPlace(BlockState state, net.minecraft.world.level.Level level, BlockPos pos, BlockState old, boolean moved) {
        level.scheduleTick(pos, this, 20); // also when set by hand (/setblock)
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.getDifficulty() == Difficulty.PEACEFUL || level.getEntitiesOfClass(Player.class, new AABB(pos).inflate(RANGE, 20, RANGE),
                p -> !p.isSpectator() && p.distanceToSqr(net.minecraft.world.phys.Vec3.atCenterOf(pos)) < RANGE * RANGE).isEmpty()) {
            level.scheduleTick(pos, this, 20);
            return;
        }
        Core core = Content.CORE.get().create(level, EntitySpawnReason.TRIGGERED);
        if (core == null) return;
        core.setHome(pos);
        core.snapTo(pos.getX() + 0.5, pos.getY() + 7, pos.getZ() + 0.5);
        level.addFreshEntity(core);
        level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
        level.playSound(null, pos, SoundEvents.BEACON_ACTIVATE, SoundSource.HOSTILE, 4, 0.5f);
    }
}
