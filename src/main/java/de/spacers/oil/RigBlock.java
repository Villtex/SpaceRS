package de.spacers.oil;

import java.util.function.BiFunction;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.power.ElectrolyzerBlock;
import de.spacers.power.Multiblock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Controller of an oil machine (pumpjack, refinery): a multiblock like the electrolyzer, but once formed its casings
 * and ports hide and the controller draws the whole machine as an animated GeckoLib model. {@code LIT} = running.
 */
public class RigBlock extends Block implements EntityBlock {
    private final BiFunction<BlockPos, BlockState, RigBlockEntity> factory;
    final Multiblock shape;

    public RigBlock(Properties p, BiFunction<BlockPos, BlockState, RigBlockEntity> factory, Multiblock shape) {
        super(p);
        this.factory = factory;
        this.shape = shape;
        registerDefaultState(defaultBlockState().setValue(ElectrolyzerBlock.FACING, Direction.NORTH)
                .setValue(ElectrolyzerBlock.FORMED, false).setValue(BlockStateProperties.LIT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(ElectrolyzerBlock.FACING, ElectrolyzerBlock.FORMED, BlockStateProperties.LIT);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return defaultBlockState().setValue(ElectrolyzerBlock.FACING, ctx.getHorizontalDirection().getOpposite());
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return state.getValue(ElectrolyzerBlock.FORMED) ? RenderShape.INVISIBLE : RenderShape.MODEL;
    }

    @Override
    protected VoxelShape getOcclusionShape(BlockState state) {
        // formed, the model is lit with the light at the controller: let light in
        return state.getValue(ElectrolyzerBlock.FORMED) ? Shapes.empty() : super.getOcclusionShape(state);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return factory.apply(pos, state);
    }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide() ? null : (l, p, s, be) -> RigBlockEntity.tick(l, p, s, (RigBlockEntity) be);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
            InteractionHand hand, BlockHitResult hit) {
        // the client's copy does not know the tanks: it only answers, the server inserts
        if (state.getValue(ElectrolyzerBlock.FORMED) && level.isClientSide() && stack.is(Content.OIL_SAND.get().asItem()))
            return InteractionResult.SUCCESS;
        return state.getValue(ElectrolyzerBlock.FORMED) && level.getBlockEntity(pos) instanceof RigBlockEntity be && be.insert(stack, player)
                ? InteractionResult.SUCCESS : InteractionResult.TRY_WITH_EMPTY_HAND;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.isClientSide() || !(level.getBlockEntity(pos) instanceof RigBlockEntity be)) return InteractionResult.SUCCESS;
        if (state.getValue(ElectrolyzerBlock.FORMED)) be.open((ServerPlayer) player);
        else player.sendOverlayMessage(Component.translatable("block.spacers." + BuiltInRegistries.BLOCK.getKey(this).getPath() + ".incomplete",
                shape.missing(level, pos, state.getValue(ElectrolyzerBlock.FACING))));
        return InteractionResult.SUCCESS;
    }

    /** Broken while formed: show the casings again. */
    @Override
    protected void affectNeighborsAfterRemoval(BlockState state, ServerLevel level, BlockPos pos, boolean movedByPiston) {
        super.affectNeighborsAfterRemoval(state, level, pos, movedByPiston);
        if (state.getValue(ElectrolyzerBlock.FORMED)) shape.hide(level, pos, state.getValue(ElectrolyzerBlock.FACING), false);
    }
}
