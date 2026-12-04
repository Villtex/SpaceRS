package de.spacers.ship;

import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;

/** A rocket engine: {@code FACING} is where its nozzle points, the ship is pushed the other way. */
public class EngineBlock extends DirectionalBlock {
    /** Full thrust, N. */
    final double thrust;
    /** Fuel burnt per tick at full thrust, mB. */
    final double fuelPerTick;

    public EngineBlock(Properties p, double thrust, double fuelPerTick) {
        super(p);
        this.thrust = thrust;
        this.fuelPerTick = fuelPerTick;
        registerDefaultState(defaultBlockState().setValue(FACING, net.minecraft.core.Direction.DOWN));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(FACING);
    }

    /** The nozzle points where the player looks: look down while placing to lift. */
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return defaultBlockState().setValue(FACING, ctx.getNearestLookingDirection());
    }
}
