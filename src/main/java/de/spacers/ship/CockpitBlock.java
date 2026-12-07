package de.spacers.ship;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * The pilot's seat with a console in front ({@code FACING} = forward of the ship for its pilot). Using it sits the
 * player down ({@link Seat}); it also holds a reaction wheel that turns the ship.
 */
public class CockpitBlock extends HorizontalDirectionalBlock {
    /** Yaw torque of the built-in reaction wheel, N m. */
    static final double GYRO_TORQUE = 200_000;
    private static final VoxelShape SEAT = Block.box(0, 0, 0, 16, 8, 16);
    /** Console along the north side for a north-facing cockpit, turned with FACING. */
    private static final java.util.Map<Direction, VoxelShape> SHAPES = Shapes.rotateHorizontal(Shapes.or(SEAT, Block.box(0, 8, 0, 16, 16, 4)));

    public CockpitBlock(Properties p) {
        super(p);
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(FACING);
    }

    /** Placed facing the way the player looks, so the player sits down looking ahead. */
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return defaultBlockState().setValue(FACING, ctx.getHorizontalDirection());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return SHAPES.get(state.getValue(FACING));
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (player.isPassenger()) return InteractionResult.PASS;
        if (player.isShiftKeyDown() && level instanceof ServerLevel server && Shipyard.shipAt(server, pos.getX() + 0.5, pos.getZ() + 0.5) == null) {
            // survival: ships are assembled by a shipyard gantry (docs/ENTWURF.md 12, 07.12.2026)
            if (!player.isCreative()) {
                player.sendOverlayMessage(Component.translatable("message.spacers.use_gantry"));
                return InteractionResult.SUCCESS;
            }
            try {
                Ship ship = Shipyard.assemble(server, pos, player);
                player.sendOverlayMessage(Component.translatable("message.spacers.ship_assembled", ship.plot()));
            } catch (CommandSyntaxException e) {
                player.sendOverlayMessage(Component.translatable("message.spacers.ship_not_assembled", ComponentUtils.fromMessage(e.getRawMessage())));
            }
            return InteractionResult.SUCCESS;
        }
        if (level instanceof ServerLevel server) Seat.sitDown(server, pos, state.getValue(FACING), player);
        return InteractionResult.SUCCESS;
    }
}
