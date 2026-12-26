package de.spacers.world;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.platform.Stores;
import de.spacers.ship.FusionReactorBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Console of the drilling station on Europa (docs/planeten/europa-bohrstation.md): with power it lights the station's copper
 * bulbs down to the diving bell and lowers the melting head through the ice plug that froze the shaft shut, a layer
 * every few seconds. Cannot be broken: there is only one, and it knows where its shaft is ({@link EuropaStationLayout}).
 */
public class StationConsoleBlock extends Block implements EntityBlock {
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    /** FE a second for the lights; FE and seconds for each layer of ice. */
    static final int LIGHTS = 100, MELT = 1_000, MELT_SECONDS = 4;
    /** The bulbs reach this far down (diving bell). */
    static final int DEPTH = 160;

    public StationConsoleBlock(Properties p) {
        super(p);
        registerDefaultState(defaultBlockState().setValue(LIT, false).setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.EAST));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(LIT, BlockStateProperties.HORIZONTAL_FACING);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new StationMachineBlockEntity(pos, state);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide() || type != Content.STATION_MACHINE_BE.get() ? null
                : (BlockEntityTicker<T>) (BlockEntityTicker<StationMachineBlockEntity>) StationConsoleBlock::tick;
    }

    private static void tick(Level world, BlockPos pos, BlockState state, StationMachineBlockEntity be) {
        long time = world.getGameTime();
        if (!(world instanceof ServerLevel level) || time % 20 != 0) return;
        ((StationConsoleBlock) state.getBlock()).feed(level, pos, state, be);
        boolean lit = be.use(LIGHTS);
        if (lit != state.getValue(LIT)) {
            level.setBlock(pos, state.setValue(LIT, lit), Block.UPDATE_ALL);
            ((StationConsoleBlock) state.getBlock()).lights(level, pos, lit);
            level.playSound(null, pos, lit ? SoundEvents.BEACON_ACTIVATE : SoundEvents.BEACON_DEACTIVATE, SoundSource.BLOCKS, 1, 1);
        }
        if (lit) ((StationConsoleBlock) state.getBlock()).work(level, pos, be, time / 20);
    }

    /** Once a second, with or without power: a console that makes its own. */
    void feed(ServerLevel level, BlockPos pos, BlockState state, StationMachineBlockEntity be) {}

    /** Switches the station's bulbs as the power comes and goes. */
    void lights(ServerLevel level, BlockPos pos, boolean lit) {
        FusionReactorBlock.lights(level, pos, lit, DEPTH);
    }

    /** Once a second while it has power: melts the shaft free. */
    void work(ServerLevel level, BlockPos pos, StationMachineBlockEntity be, long second) {
        BlockPos ice = second % MELT_SECONDS == 0 ? plug(level, pos) : null;
        if (ice != null && be.use(MELT)) melt(level, ice);
    }

    /** Hands power on to the machine at {@code to}, as much as it takes at once. */
    static void give(ServerLevel level, BlockPos to, StationMachineBlockEntity be, int most) {
        if (!level.isLoaded(to)) return;
        be.use(Stores.get().insertEnergy(level, to, null, Math.min(most, be.stored())));
    }

    private static BlockPos shaft(BlockPos pos) {
        return pos.offset(-EuropaStationLayout.CONSOLE_X, 0, -EuropaStationLayout.CONSOLE_Z);
    }

    /** The shaft's centre in the topmost layer of the ice plug; null once it is melted through. */
    private static @Nullable BlockPos plug(Level level, BlockPos pos) {
        BlockPos.MutableBlockPos p = shaft(pos).east().mutable(); // beside the drill string
        for (int i = 0; i < DEPTH / 2; i++) if (level.getBlockState(p.move(Direction.DOWN)).is(Blocks.PACKED_ICE)) return p.west();
        return null;
    }

    /** Melts one layer round {@code c}, puts the ladder back and lets the drill string down by a block. */
    private static void melt(ServerLevel level, BlockPos c) {
        for (BlockPos p : BlockPos.betweenClosed(c.offset(-2, 0, -2), c.offset(2, 0, 2))) {
            if (level.getBlockState(p).is(Blocks.PACKED_ICE)) level.setBlockAndUpdate(p, Blocks.AIR.defaultBlockState());
        }
        BlockState ladder = Blocks.LADDER.defaultBlockState().setValue(LadderBlock.FACING, Direction.NORTH);
        BlockPos rung = c.south(EuropaStationLayout.LADDER_Z);
        if (level.getBlockState(rung).isAir() && ladder.canSurvive(level, rung)) level.setBlockAndUpdate(rung, ladder);
        BlockState head = level.getBlockState(c.above()), weight = level.getBlockState(c.above(2));
        if (head.is(EuropaStation.head().getBlock()) && weight.is(Content.TITANIUM_BLOCK.get())) {
            level.setBlockAndUpdate(c, head);
            level.setBlockAndUpdate(c.above(), weight);
            level.setBlockAndUpdate(c.above(2), Blocks.IRON_CHAIN.defaultBlockState());
        }
        level.sendParticles(ParticleTypes.CLOUD, c.getX() + 0.5, c.getY() + 1.2, c.getZ() + 0.5, 40, 1.2, 0.3, 1.2, 0.02);
        level.playSound(null, c, SoundEvents.LAVA_EXTINGUISH, SoundSource.BLOCKS, 1.5f, 0.6f);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof StationMachineBlockEntity be) {
            BlockPos ice = plug(level, pos);
            player.sendOverlayMessage(Component.translatable("block.spacers.station_console." + (be.stored() < LIGHTS ? "dead" : ice == null ? "open" : "melting"),
                    be.stored(), StationMachineBlockEntity.CAPACITY, ice == null ? 0 : pos.getY() - ice.getY()));
        }
        return InteractionResult.SUCCESS;
    }
}
