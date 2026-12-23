package de.spacers.world;

import de.spacers.Content;
import de.spacers.mob.VentKraken;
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
 * The vent altar at the south edge of the field under Conamara (docs/planeten/europa-kreaturen.md, Teil 13zi2): a lure (used up) calls the vent
 * kraken out of the floor in the field's middle, ALTAR_OFF blocks north. Never while one is near, never on peaceful.
 */
public final class KrakenAltarBlock extends Block {
    /** Blocks from the middle of the field to the altar, and from its floor up to the altar. */
    static final int ALTAR_OFF = 27, PLINTH = 1;

    public KrakenAltarBlock(Properties props) {
        super(props);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!stack.is(Content.KRAKEN_LURE.get())) return InteractionResult.TRY_WITH_EMPTY_HAND;
        if (!(level instanceof ServerLevel server)) return InteractionResult.SUCCESS;
        boolean near = !server.getEntitiesOfClass(VentKraken.class, new AABB(pos).inflate(VentKraken.ARENA_R * 2, VentKraken.ARENA_UP, VentKraken.ARENA_R * 2)).isEmpty();
        if (level.getDifficulty() == Difficulty.PEACEFUL || near) {
            level.playSound(null, pos, SoundEvents.CONDUIT_DEACTIVATE, SoundSource.BLOCKS, 1, 0.6f);
            return InteractionResult.FAIL;
        }
        stack.consume(1, player);
        level.playSound(null, pos, SoundEvents.CONDUIT_ACTIVATE, SoundSource.BLOCKS, 3, 0.5f);
        VentKraken.call(server, pos.offset(0, -PLINTH, -ALTAR_OFF));
        return InteractionResult.SUCCESS_SERVER;
    }
}
