package de.spacers.power;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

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
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

/**
 * A power cable. It stores nothing: power put into a cable goes straight on to the machines (and batteries) next to
 * any cable it is connected to ({@link Net}). The connection arms only show; the flow follows the cables.
 */
public class CableBlock extends PipeBlock {
    /** Cables one insert searches at most. */
    static final int MAX_CABLES = 512;

    public CableBlock(Properties p) {
        super(3 / 16f, p);
        BlockState s = defaultBlockState();
        for (var prop : PROPERTY_BY_DIRECTION.values()) s = s.setValue(prop, false);
        registerDefaultState(s);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(NORTH, EAST, SOUTH, WEST, UP, DOWN);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        BlockState s = defaultBlockState();
        for (Direction d : Direction.values()) s = s.setValue(PROPERTY_BY_DIRECTION.get(d), connects(ctx.getLevel(), ctx.getClickedPos(), d));
        return s;
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction d,
            BlockPos neighbourPos, BlockState neighbour, RandomSource random) {
        return state.setValue(PROPERTY_BY_DIRECTION.get(d), connects(level, pos, d));
    }

    private static boolean connects(LevelReader level, BlockPos pos, Direction d) {
        BlockState n = level.getBlockState(pos.relative(d));
        return n.getBlock() instanceof CableBlock || n.getBlock() instanceof SolarPanelBlock
                || level instanceof Level l && l.getCapability(Capabilities.Energy.BLOCK, pos.relative(d), d.getOpposite()) != null;
    }

    /** The capability of every cable: a view of the whole network from that cable. */
    public static EnergyHandler net(Level level, BlockPos pos) {
        return new Net(level, pos);
    }

    record Net(Level level, BlockPos start) implements EnergyHandler {
        /** Guards against another mod's cable handing power straight back into this network. */
        private static boolean busy;

        /**
         * Offers the power to every non-cable block with energy next to the network, in search order.
         * shortcut: searches the network on every insert (≤ 512 cables); cache it per network if many panels feed long cables.
         */
        @Override
        public int insert(int amount, TransactionContext tx) {
            if (busy || amount <= 0) return 0;
            busy = true;
            int left = amount;
            try {
                Set<BlockPos> seen = new HashSet<>();
                ArrayDeque<BlockPos> queue = new ArrayDeque<>();
                queue.add(start);
                seen.add(start);
                while (!queue.isEmpty() && left > 0) {
                    BlockPos c = queue.poll();
                    for (Direction d : Direction.values()) {
                        BlockPos n = c.relative(d);
                        if (level.getBlockState(n).getBlock() instanceof CableBlock) {
                            if (seen.size() < MAX_CABLES && seen.add(n)) queue.add(n);
                            continue;
                        }
                        EnergyHandler target = level.getCapability(Capabilities.Energy.BLOCK, n, d.getOpposite());
                        if (target != null) left -= target.insert(left, tx);
                        if (left <= 0) break;
                    }
                }
            } finally {
                busy = false;
            }
            return amount - left;
        }

        @Override
        public int extract(int amount, TransactionContext tx) {
            return 0;
        }

        @Override
        public long getAmountAsLong() {
            return 0;
        }

        @Override
        public long getCapacityAsLong() {
            return 0;
        }
    }
}
