package de.spacers.world;

import java.util.List;

import de.spacers.Content;
import de.spacers.mob.CleopatraGuardian;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;

/**
 * The tellurium altar at the east edge of Cleopatra's inner basin (docs/planeten/venus-kreaturen.md): tellurium (used
 * up) wakes the guardian lying folded at the crater centre, ALTAR_OFF blocks west, or lets a new one rise once it has
 * fallen. Never while one is awake, never on peaceful.
 */
public final class CleopatraAltarBlock extends Block {
    public CleopatraAltarBlock(Properties props) {
        super(props);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!stack.is(Content.TELLURIUM.get())) return InteractionResult.TRY_WITH_EMPTY_HAND;
        if (!(level instanceof ServerLevel server)) return InteractionResult.SUCCESS;
        List<CleopatraGuardian> near = server.getEntitiesOfClass(CleopatraGuardian.class, new AABB(pos).inflate(CleopatraGuardian.ARENA_R + 20, 24, CleopatraGuardian.ARENA_R + 20));
        CleopatraGuardian sleeping = near.stream().filter(CleopatraGuardian::isDormant).findFirst().orElse(null);
        if (level.getDifficulty() == Difficulty.PEACEFUL || sleeping == null && !near.isEmpty()) {
            level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_HIT, SoundSource.BLOCKS, 1, 0.5f);
            return InteractionResult.FAIL;
        }
        stack.consume(1, player);
        level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 2, 0.6f);
        CleopatraGuardian.call(server, pos.offset(-CleopatraGuardian.ALTAR_OFF, 0, 0), sleeping);
        return InteractionResult.SUCCESS_SERVER;
    }
}
