package de.spacers.world;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.oil.GeneratorBlockEntity;
import de.spacers.ship.FusionReactorBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;

/**
 * Console of the harbour on Titan (docs/planeten/titan-hafen.md): a few buckets of methane in the generator beside it start it. With power it lights the
 * harbour and its beacon ({@link HarbourLight}), and its pump draws methane out of the sea: for the generator, which so keeps itself going, and for
 * the refinery, whose hydrogen fills ships on the landing pad. It also powers the winch of the {@link DivingBell}. Cannot be broken: it knows where all
 * that is ({@link HarbourLayout}).
 */
public class HarbourConsoleBlock extends StationConsoleBlock {
    /** FE a second for the pump; what the refinery gets at most, and what must be left for the rest; what the winch is kept at. */
    static final int PUMP = 100, REFINERY = 600, RESERVE = 4_000, WINCH = 4_000;
    /** Methane a second for the generator (it burns 20) and the refinery (40), mB; hydrogen a second for the ships. */
    static final int GENERATOR = 60, SPLIT = 60, HYDROGEN = 50;
    /** Ships this near to the middle of the pad are filled, blocks. */
    static final double PAD = 14;

    public HarbourConsoleBlock(Properties p) {
        super(p);
    }

    /** The place of a cell of the plan, null while its chunk is not loaded. */
    private static @Nullable BlockPos at(Level level, BlockPos console, int x, int y, int z) {
        BlockPos p = console.offset(x - HarbourLayout.CONSOLE_X, y, z - HarbourLayout.INSTRUMENTS_Z);
        return level.isLoaded(p) ? p : null;
    }

    @Override
    void lights(ServerLevel level, BlockPos pos, boolean lit) {
        super.lights(level, pos, lit);
        FusionReactorBlock.lights(level, pos.offset(HarbourLayout.WRECK_X - HarbourLayout.CONSOLE_X, 0, 0), lit, DEPTH); // the head of the jetty and the sea bed
        HarbourLight.set(level, lit);
    }

    @Override
    void work(ServerLevel level, BlockPos pos, StationMachineBlockEntity be, long second) {
        BlockPos winch = at(level, pos, HarbourLayout.SHAFT_X + HarbourLayout.WINCH_X, 0, HarbourLayout.WINCH_Z);
        if (winch != null && level.getBlockEntity(winch) instanceof StationMachineBlockEntity w && w.stored() < WINCH && be.use(500)) w.energy.set(w.stored() + 500);
        if (!be.use(PUMP)) return;
        if (level.getBlockEntity(pos.offset(HarbourLayout.GENERATOR_X - HarbourLayout.CONSOLE_X, 0, 0)) instanceof GeneratorBlockEntity g) insert(g.oil, GENERATOR);
        refine(level, pos, be);
    }

    /** Runs the refinery as far as the power goes round; its hydrogen goes to the ships on the pad and into the round tanks. */
    private static void refine(ServerLevel level, BlockPos pos, StationMachineBlockEntity be) {
        int x = HarbourLayout.REFINERY_X, y = HarbourLayout.REFINERY_Y, z = HarbourLayout.REFINERY_Z;
        BlockPos oil = at(level, pos, x, y, z + 2), energy = at(level, pos, x + 1, y, z), fuel = at(level, pos, x - 1, y, z);
        if (oil == null || energy == null || fuel == null) return;
        insert(level.getCapability(Capabilities.Fluid.BLOCK, oil, null), SPLIT); // no capabilities until it stands complete
        var power = level.getCapability(Capabilities.Energy.BLOCK, energy, null);
        if (power != null) try (var tx = Transaction.openRoot()) {
            int given = 0;
            for (int i = 0; i < 4 && given < REFINERY; i++) given += power.insert(Math.min(REFINERY - given, Math.max(0, be.stored() - RESERVE - given)), tx); // it takes little at a time
            if (given > 0) be.use(given);
            tx.commit();
        }
        var made = level.getCapability(Capabilities.Fluid.BLOCK, fuel, null);
        if (made == null || made.getResource(0).getFluid() != Content.HYDROGEN.get()) return;
        try (var tx = Transaction.openRoot()) {
            if (made.extract(0, made.getResource(0), HYDROGEN, tx) == 0) return;
            tx.commit();
        }
        BlockPos pad = pos.offset(HarbourLayout.PAD_X - HarbourLayout.CONSOLE_X, 0, HarbourLayout.PAD_Z - HarbourLayout.INSTRUMENTS_Z);
        FusionReactorBlock.refuel(level, pad, PAD);
    }

    private static void insert(@Nullable ResourceHandler<FluidResource> tank, int methane) {
        if (tank == null) return;
        try (var tx = Transaction.openRoot()) {
            tank.insert(0, FluidResource.of(Content.METHANE.get()), methane, tx);
            tx.commit();
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof StationMachineBlockEntity be)
            player.sendOverlayMessage(Component.translatable("block.spacers.harbour_console." + (state.getValue(LIT) ? "running" : "dead"), be.stored(), StationMachineBlockEntity.CAPACITY));
        return InteractionResult.SUCCESS;
    }
}
