package de.spacers.ship;

import org.jspecify.annotations.Nullable;

import de.spacers.power.ElectrolyzerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Controller of the shipyard gantry ({@link GantryBlockEntity}), placed facing the player at the start of a rail row;
 * the rails run away from its front. Used with an empty hand it starts welding the ship between the rows.
 */
public class GantryBlock extends Block implements EntityBlock {
    public GantryBlock(Properties p) {
        super(p);
        registerDefaultState(defaultBlockState().setValue(ElectrolyzerBlock.FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(ElectrolyzerBlock.FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return defaultBlockState().setValue(ElectrolyzerBlock.FACING, ctx.getHorizontalDirection().getOpposite());
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new GantryBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide() ? (l, p, s, be) -> GantryBlockEntity.clientTick(l, p, s, (GantryBlockEntity) be)
                : (l, p, s, be) -> GantryBlockEntity.serverTick(l, p, s, (GantryBlockEntity) be);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof GantryBlockEntity be) be.use((ServerPlayer) player);
        return InteractionResult.SUCCESS;
    }
}
