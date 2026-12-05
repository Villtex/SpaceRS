package de.spacers.world;

import de.spacers.Content;
import de.spacers.mob.Colossus;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;

/**
 * The magma altar in the centre of the magma chamber (docs/planeten/mars-kreaturen.md): fresh from world generation it
 * calls the colossus as soon as a player enters the chamber (scheduled ticks, like CoreSummonerBlock); after that a
 * player calls it again with olivine (used up). Never while one is alive, never on peaceful.
 */
public final class MagmaAltarBlock extends Block {
    public static final BooleanProperty FRESH = BooleanProperty.create("fresh");

    public MagmaAltarBlock(Properties props) {
        super(props);
        this.registerDefaultState(this.stateDefinition.any().setValue(FRESH, true));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FRESH);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState old, boolean moved) {
        if (state.getValue(FRESH) && !old.is(this)) level.scheduleTick(pos, this, 20); // also when set by hand (/setblock)
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!state.getValue(FRESH)) return;
        boolean visited = !level.getEntitiesOfClass(Player.class, new AABB(pos).inflate(MagmaChamber.DOME_R, MagmaChamber.DOME_H, MagmaChamber.DOME_R),
                p -> !p.isSpectator() && MagmaChamber.inArena(p.getX() - pos.getX() - 0.5, p.getY() - pos.getY(), p.getZ() - pos.getZ() - 0.5)).isEmpty();
        if (level.getDifficulty() == Difficulty.PEACEFUL || !visited) {
            level.scheduleTick(pos, this, 20);
            return;
        }
        level.setBlock(pos, state.setValue(FRESH, false), Block.UPDATE_ALL);
        if (!awake(level, pos)) Colossus.summon(level, pos);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!stack.is(Content.OLIVINE.get())) return InteractionResult.TRY_WITH_EMPTY_HAND;
        if (!(level instanceof ServerLevel server)) return InteractionResult.SUCCESS;
        if (state.getValue(FRESH) || level.getDifficulty() == Difficulty.PEACEFUL || awake(server, pos)) {
            level.playSound(null, pos, SoundEvents.LAVA_EXTINGUISH, SoundSource.BLOCKS, 1, 0.8f);
            return InteractionResult.FAIL;
        }
        stack.consume(1, player);
        Colossus.summon(server, pos);
        return InteractionResult.SUCCESS_SERVER;
    }

    private static boolean awake(ServerLevel level, BlockPos pos) {
        return !level.getEntitiesOfClass(Colossus.class, new AABB(pos).inflate(MagmaChamber.DOME_R + 4, MagmaChamber.DOME_H, MagmaChamber.DOME_R + 4)).isEmpty();
    }
}
