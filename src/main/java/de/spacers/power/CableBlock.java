package de.spacers.power;

import de.spacers.platform.Stores;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;

/**
 * A power cable. It stores nothing: power put into a cable goes straight on to the machines (and batteries) next to
 * any cable it is connected to ({@link #spread}). The connection arms only show; the flow follows the cables.
 */
public class CableBlock extends PipeBlock implements SimpleWaterloggedBlock {
    /** Cables one insert searches at most. */
    static final int MAX_CABLES = 512;

    public CableBlock(Properties p) {
        super(3 / 16f, p);
        BlockState s = defaultBlockState();
        for (var prop : PROPERTY_BY_DIRECTION.values()) s = s.setValue(prop, false);
        registerDefaultState(s.setValue(BlockStateProperties.WATERLOGGED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(NORTH, EAST, SOUTH, WEST, UP, DOWN, BlockStateProperties.WATERLOGGED);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        BlockState s = defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, ctx.getLevel().getFluidState(ctx.getClickedPos()).is(Fluids.WATER));
        for (Direction d : Direction.values()) s = s.setValue(PROPERTY_BY_DIRECTION.get(d), connects(ctx.getLevel(), ctx.getClickedPos(), d));
        return s;
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction d,
            BlockPos neighbourPos, BlockState neighbour, RandomSource random) {
        if (state.getValue(BlockStateProperties.WATERLOGGED)) ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        return state.setValue(PROPERTY_BY_DIRECTION.get(d), connects(level, pos, d));
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(BlockStateProperties.WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    private static boolean connects(LevelReader level, BlockPos pos, Direction d) {
        BlockState n = level.getBlockState(pos.relative(d));
        return n.getBlock() instanceof CableBlock || n.getBlock() instanceof SolarPanelBlock
                || level instanceof Level l && Stores.get().hasEnergy(l, pos.relative(d), d.getOpposite());
    }

    /** Per level and start cable: the faces next to its network that may take power, in search order. */
    private static final Map<Level, Map<BlockPos, List<Face>>> NETS = new WeakHashMap<>();

    /** A block next to a network, entered from {@code side}. */
    private record Face(BlockPos pos, Direction side) {}

    /**
     * Any block change in a level, whatever the update flags (ships move blocks without neighbour updates): a cable or a
     * possible machine came or went, so the networks of that level are searched again.
     */
    public static void changed(Level level, BlockState old, BlockState now) {
        if (candidate(old) || candidate(now)) {
            Map<BlockPos, List<Face>> nets = NETS.get(level);
            if (nets != null) nets.clear();
        }
    }

    private static boolean candidate(BlockState s) {
        return s.getBlock() instanceof CableBlock || s.hasBlockEntity() || s.getBlock() instanceof PortBlock;
    }

    /** The faces of the network around {@code start} (≤ {@link #MAX_CABLES} cables), searched once until a block changes. */
    private static List<Face> faces(Level level, BlockPos start) {
        return NETS.computeIfAbsent(level, l -> new HashMap<>()).computeIfAbsent(start, s -> {
            List<Face> faces = new ArrayList<>();
            Set<BlockPos> seen = new HashSet<>();
            ArrayDeque<BlockPos> queue = new ArrayDeque<>();
            queue.add(s);
            seen.add(s);
            while (!queue.isEmpty()) {
                BlockPos c = queue.poll();
                for (Direction d : Direction.values()) {
                    BlockPos n = c.relative(d);
                    BlockState state = level.getBlockState(n);
                    if (state.getBlock() instanceof CableBlock) {
                        if (seen.size() < MAX_CABLES && seen.add(n)) queue.add(n);
                    } else if (candidate(state) && !(state.getBlock() instanceof SolarPanelBlock)) faces.add(new Face(n, d.getOpposite()));
                }
            }
            return faces;
        });
    }

    /** Hands {@code fe} at once to whatever takes power beside {@code pos}, asking again those that take only so much a call (batteries); returns what is left. */
    public static int push(Level level, BlockPos pos, int fe) {
        int left = fe;
        for (Direction d : Direction.values())
            for (int moved = 1; left > 0 && moved > 0; left -= moved) moved = Stores.get().insertEnergy(level, pos.relative(d), d.getOpposite(), left);
        return left;
    }

    /** Offers power to the block at {@code pos} through its {@code side}; returns what it took. */
    public interface Taker {
        int offer(BlockPos pos, Direction side, int fe);
    }

    /** Guards against another mod's cable handing power straight back into this network. */
    private static boolean busy;

    /**
     * Power put into the cable at {@code start}: offers it to every non-cable block with energy next to the network, each tick starting with another
     * one, so that a big battery does not starve what lies behind it; returns what was taken. The network is searched once ({@link #faces}), the
     * machines are asked each time (a port has power only while its machine is whole). The loader's view of a cable calls this inside its transaction.
     */
    public static int spread(Level level, BlockPos start, int fe, Taker taker) {
        if (busy || fe <= 0) return 0;
        busy = true;
        int left = fe;
        try {
            List<Face> faces = faces(level, start);
            for (int i = 0, first = (int) (level.getGameTime() % Math.max(1, faces.size())); i < faces.size() && left > 0; i++) {
                Face f = faces.get((first + i) % faces.size());
                left -= taker.offer(f.pos(), f.side(), left);
            }
        } finally {
            busy = false;
        }
        return fe - left;
    }
}
