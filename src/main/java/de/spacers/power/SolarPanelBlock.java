package de.spacers.power;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.platform.Stores;
import de.spacers.SpaceRS;
import de.spacers.ship.CelestialBody;
import de.spacers.ship.Shipyard;
import de.spacers.world.Mars;
import de.spacers.world.Neptune;
import de.spacers.world.NeptuneAir;
import de.spacers.world.Titan;
import de.spacers.world.Uranus;
import de.spacers.world.UranusAir;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;

/**
 * A standing solar panel (base, post with junction box, cell array tilted toward FACING): makes up to {@link #PEAK} FE a tick in sunlight and pushes it straight into the machines next to it
 * (no storage of its own, no cables: put panels against the machine). {@code factor} multiplies the output (1 for the plain panel, 2 for the tellurium one).
 */
public class SolarPanelBlock extends Block implements EntityBlock {
    public static final int PEAK = 20;
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
    private static final VoxelShape SHAPE = Shapes.or(Block.column(10, 0, 2), Block.column(3, 2, 18), Block.column(16, 17, 23));

    private final int factor;

    public SolarPanelBlock(Properties p, int factor) {
        super(p);
        this.factor = factor;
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
    static final double VENUS_CLOUDS = 0.1;
    static final ResourceKey<Level> VENUS = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "venus"));

    /**
     * FE this tick: full at noon under open sky at Earth's distance from the sun, none at night (sky light minus
     * darkening, like the daylight detector), with 1/d² of the planet's distance (Mars: half, Mercury 6.25×) and less in a dust storm.
     */
    public static int output(Level level, BlockPos pos) {
        int sky = Math.max(0, level.getEffectiveSkyBrightness(pos.above()) - 4);
        if (sky == 0) return 0;
        // under Venus' closed cloud deck only scattered light arrives: a tenth, day and night alike (docs/planeten/venus.md)
        if (level.dimension() == VENUS) return (int) Math.round(PEAK * VENUS_CLOUDS);
        if (level.dimension() == Titan.DIMENSION) return 0; // a thousandth of the light gets down through the haze (docs/planeten/titan.md)
        Vec3 at = level instanceof ServerLevel server ? Shipyard.toWorld(server, pos.getX(), pos.getY(), pos.getZ()) : null; // a panel on a ship: where the ship is
        if (at == null) at = Vec3.atLowerCornerOf(pos);
        // eternal day in the north, eternal night in the south, nothing deep in the clouds (docs/planeten/uranus.md)
        if (level.dimension() == Uranus.DIMENSION) return (int) Math.round(PEAK * UranusAir.SOLAR * UranusAir.light(at.y, at.z));
        // above the clouds a thirty-second, under them nothing but in the eye of the dark spot (docs/planeten/neptun.md)
        if (level.dimension() == Neptune.DIMENSION) return (int) Math.round(sky * PEAK / 11.0 * NeptuneAir.SOLAR * NeptuneAir.light(at.x, at.z, at.y, NeptuneAir.spot(level.getGameTime())));
        // closer in than Earth there is more sunlight (Mercury 6.25×, docs/planeten/merkur.md)
        double scale = CelestialBody.sunScale(level), sun = scale * scale * de.spacers.world.SaturnRings.sunlight(level, at.x, at.z);
        return (int) Math.round(sky * PEAK / 11.0 * sun * (1 - (1 - STORM) * Mars.storm(level)));
    }

    static void tick(Level level, BlockPos pos, BlockState state, BlockEntity be) {
        int left = output(level, pos) * ((SolarPanelBlock) state.getBlock()).factor;
        for (Direction d : Direction.values()) {
            if (left <= 0) return;
            left -= Stores.get().insertEnergy(level, pos.relative(d), d.getOpposite(), left);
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
