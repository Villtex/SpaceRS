package de.spacers.ship;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.power.ElectrolyzerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Controller of the heat shield multiblock ({@link HeatShieldBlockEntity#SHAPE}): faces the player who placed it, the
 * tiles and the emitter lie behind it. Using it shows the stored energy or what is missing.
 */
public class HeatShieldBlock extends Block implements EntityBlock {
    public HeatShieldBlock(Properties p) {
        super(p);
        registerDefaultState(defaultBlockState().setValue(ElectrolyzerBlock.FACING, Direction.NORTH).setValue(ElectrolyzerBlock.FORMED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(ElectrolyzerBlock.FACING, ElectrolyzerBlock.FORMED);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return defaultBlockState().setValue(ElectrolyzerBlock.FACING, ctx.getHorizontalDirection().getOpposite());
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new HeatShieldBlockEntity(pos, state);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide() || type != Content.HEAT_SHIELD_BE.get() ? null
                : (BlockEntityTicker<T>) (BlockEntityTicker<HeatShieldBlockEntity>) HeatShieldBlockEntity::tick;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof HeatShieldBlockEntity be)
            player.sendOverlayMessage(state.getValue(ElectrolyzerBlock.FORMED)
                    ? Component.translatable("block.spacers.heat_shield_controller.status", be.energy.getAmountAsLong(), HeatShieldBlockEntity.CAPACITY)
                    : Component.translatable("block.spacers.heat_shield_controller.incomplete",
                            HeatShieldBlockEntity.SHAPE.missing(level, pos, state.getValue(ElectrolyzerBlock.FACING))));
        return InteractionResult.SUCCESS;
    }

    /** The emitter on top of the multiblock: a ceramic mast with a crystal that glows while the shield is complete. */
    public static class Emitter extends Block {
        private static final VoxelShape SHAPE = Shapes.or(Block.column(16, 0, 3), Block.column(6, 3, 10), Block.column(14, 7, 9),
                Block.column(6, 10, 15));

        public Emitter(Properties p) {
            super(p);
            registerDefaultState(defaultBlockState().setValue(BlockStateProperties.LIT, false));
        }

        @Override
        protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
            b.add(BlockStateProperties.LIT);
        }

        @Override
        protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            return SHAPE;
        }
    }
}
