package de.spacers.power;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.ship.CelestialBody;
import de.spacers.world.Mars;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;

/**
 * A standing solar panel (base, post with junction box, cell array tilted toward FACING): makes up to {@link #PEAK} FE a tick in sunlight and pushes it straight into the machines next to it
 * (no storage of its own, no cables: put panels against the machine).
 */
public class SolarPanelBlock extends Block implements EntityBlock {
    public static final int PEAK = 20;
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
    private static final VoxelShape SHAPE = Shapes.or(Block.column(10, 0, 2), Block.column(3, 2, 18), Block.column(16, 17, 23));

    public SolarPanelBlock(Properties p) {
        super(p);
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(FACING);
    }

    /** The cells face the player who places it. */
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    /** Share of the light a Mars dust storm lets through on top of vanilla's rain dimming (to 75 %, measured): a quarter in all. */
    static final double STORM = 1 / 3.0;

    /**
     * FE this tick: full at noon under open sky at Earth's distance from the sun, none at night (sky light minus
     * darkening, like the daylight detector), with 1/d² of the planet's distance (Mars: half, Mercury 6.25×) and less in a dust storm.
     */
    public static int output(Level level, BlockPos pos) {
        int sky = Math.max(0, level.getEffectiveSkyBrightness(pos.above()) - 4);
        if (sky == 0) return 0;
        double sun = 1;
        CelestialBody body = CelestialBody.of(level);
        if (body != null) {
            // a moon gets its planet's sunlight; closer in than Earth there is more (Mercury 6.25×, docs/planeten/merkur.md)
            var all = CelestialBody.all(level);
            for (int i = 0; i < 8; i++) {
                CelestialBody up = body.parent().flatMap(all::getOptional).orElse(null);
                if (up == null || up.parent().isEmpty()) break;
                body = up;
            }
            double d = Math.max(body.distance(), 1);
            sun = CelestialBody.Temperature.EARTH_DISTANCE * CelestialBody.Temperature.EARTH_DISTANCE / (d * d);
        }
        return (int) Math.round(sky * PEAK / 11.0 * sun * (1 - (1 - STORM) * Mars.storm(level)));
    }

    static void tick(Level level, BlockPos pos, BlockState state, BlockEntity be) {
        int left = output(level, pos);
        for (Direction d : Direction.values()) {
            if (left <= 0) return;
            EnergyHandler target = level.getCapability(Capabilities.Energy.BLOCK, pos.relative(d), d.getOpposite());
            if (target == null) continue;
            try (var tx = Transaction.openRoot()) {
                left -= target.insert(left, tx);
                tx.commit();
            }
        }
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return newTicker(pos, state);
    }

    /** The panel's block entity only ticks; it stores nothing. */
    public static BlockEntity newTicker(BlockPos pos, BlockState state) {
        return new BlockEntity(Content.SOLAR_PANEL_BE.get(), pos, state) {};
    }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide() ? null : SolarPanelBlock::tick;
    }
}
