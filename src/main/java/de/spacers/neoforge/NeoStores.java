package de.spacers.neoforge;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.platform.EnergyStore;
import de.spacers.platform.FluidStore;
import de.spacers.platform.Ports;
import de.spacers.platform.Stores;
import de.spacers.power.CableBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.TransferPreconditions;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidUtil;
import net.neoforged.neoforge.transfer.transaction.SnapshotJournal;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

/** Power, fluids and items through NeoForge's capabilities, both ways. */
final class NeoStores implements Stores {
    @Override
    public boolean hasEnergy(Level level, BlockPos pos, @Nullable Direction side) {
        return level.getCapability(Capabilities.Energy.BLOCK, pos, side) != null;
    }

    @Override
    public int insertEnergy(Level level, BlockPos pos, @Nullable Direction side, int fe) {
        EnergyHandler to = level.getCapability(Capabilities.Energy.BLOCK, pos, side);
        if (to == null) return 0;
        try (var tx = Transaction.openRoot()) {
            int moved = to.insert(fe, tx);
            tx.commit();
            return moved;
        }
    }

    @Override
    public int insertFluid(Level level, BlockPos pos, @Nullable Direction side, Fluid fluid, int mb) {
        ResourceHandler<FluidResource> to = level.getCapability(Capabilities.Fluid.BLOCK, pos, side);
        if (to == null) return 0;
        try (var tx = Transaction.openRoot()) {
            int moved = to.insert(FluidResource.of(fluid), mb, tx);
            tx.commit();
            return moved;
        }
    }

    @Override
    public int extractFluid(Level level, BlockPos pos, @Nullable Direction side, Fluid fluid, int mb) {
        ResourceHandler<FluidResource> from = level.getCapability(Capabilities.Fluid.BLOCK, pos, side);
        if (from == null) return 0;
        try (var tx = Transaction.openRoot()) {
            int moved = from.extract(FluidResource.of(fluid), mb, tx);
            tx.commit();
            return moved;
        }
    }

    @Override
    public void invalidate(Level level, BlockPos pos) {
        level.invalidateCapabilities(pos);
    }

    @Override
    public boolean useContainer(Player player, InteractionHand hand, Level level, BlockPos pos, @Nullable Direction side) {
        return FluidUtil.interactWithFluidHandler(player, hand, level, pos, side, null);
    }

    static void register(RegisterCapabilitiesEvent e) {
        Ports.register(new Ports() {
            @Override
            public <T extends BlockEntity> void energy(BlockEntityType<T> type, BiFunction<T, @Nullable Direction, @Nullable EnergyStore> store) {
                e.registerBlockEntity(Capabilities.Energy.BLOCK, type, (be, side) -> view(store.apply(be, side)));
            }

            @Override
            public <T extends BlockEntity> void fluid(BlockEntityType<T> type, Function<T, FluidStore> tank) {
                e.registerBlockEntity(Capabilities.Fluid.BLOCK, type, (be, side) -> view(tank.apply(be)));
            }

            @Override
            public void energyPort(Block port, BiFunction<Level, BlockPos, @Nullable EnergyStore> store) {
                e.registerBlock(Capabilities.Energy.BLOCK, (level, pos, state, be, side) -> view(store.apply(level, pos)), port);
            }

            @Override
            public void fluidPort(Block port, BiFunction<Level, BlockPos, @Nullable FluidStore> tank) {
                e.registerBlock(Capabilities.Fluid.BLOCK, (level, pos, state, be, side) -> view(tank.apply(level, pos)), port);
            }
        });
        e.registerBlock(Capabilities.Energy.BLOCK, (level, pos, state, be, side) -> new Cable(level, pos), Content.CABLE.get());
        e.registerBlockEntity(Capabilities.Item.BLOCK, Content.REFINERY_BE.get(), (be, side) -> RefineryItems.of(be));
        e.registerItem(Capabilities.Fluid.ITEM, (stack, access) -> new JetpackTank(access), Content.JETPACK.get());
    }

    private static @Nullable EnergyHandler view(@Nullable EnergyStore store) {
        if (store == null) return null;
        if (store.view == null) store.view = new Energy(store);
        return (Energy) store.view;
    }

    private static @Nullable ResourceHandler<FluidResource> view(@Nullable FluidStore tank) {
        return tank == null ? null : tank(tank);
    }

    static Tank tank(FluidStore tank) {
        if (tank.view == null) tank.view = new Tank(tank);
        return (Tank) tank.view;
    }

    private static final class Energy extends SnapshotJournal<Integer> implements EnergyHandler {
        private final EnergyStore store;

        Energy(EnergyStore store) {
            this.store = store;
        }

        @Override
        public long getAmountAsLong() {
            return store.amount();
        }

        @Override
        public long getCapacityAsLong() {
            return store.capacity;
        }

        @Override
        public int insert(int amount, TransactionContext tx) {
            TransferPreconditions.checkNonNegative(amount);
            return move(store.takes(amount), 1, tx);
        }

        @Override
        public int extract(int amount, TransactionContext tx) {
            TransferPreconditions.checkNonNegative(amount);
            return move(store.gives(amount), -1, tx);
        }

        private int move(int n, int sign, TransactionContext tx) {
            if (n > 0) {
                updateSnapshots(tx);
                store.setQuietly(store.amount() + sign * n);
            }
            return n;
        }

        @Override
        protected Integer createSnapshot() {
            return store.amount();
        }

        @Override
        protected void revertToSnapshot(Integer before) {
            store.setQuietly(before);
        }

        @Override
        protected void onRootCommit(Integer before) {
            if (store.amount() != before) store.changed();
        }
    }

    static final class Tank extends SnapshotJournal<FluidStore.Held> implements ResourceHandler<FluidResource> {
        private final FluidStore tank;

        Tank(FluidStore tank) {
            this.tank = tank;
        }

        @Override
        public int size() {
            return 1;
        }

        @Override
        public FluidResource getResource(int index) {
            Objects.checkIndex(index, 1);
            return tank.amount() == 0 ? FluidResource.EMPTY : FluidResource.of(tank.fluid());
        }

        @Override
        public long getAmountAsLong(int index) {
            Objects.checkIndex(index, 1);
            return tank.amount();
        }

        @Override
        public long getCapacityAsLong(int index, FluidResource resource) {
            Objects.checkIndex(index, 1);
            return resource.isEmpty() || isValid(index, resource) ? tank.capacity : 0;
        }

        /** Our fluids carry no components; one that does would lose them in the tank. */
        @Override
        public boolean isValid(int index, FluidResource resource) {
            return resource.isComponentsPatchEmpty() && tank.allows(resource.getFluid());
        }

        @Override
        public int insert(int index, FluidResource resource, int amount, TransactionContext tx) {
            Objects.checkIndex(index, 1);
            TransferPreconditions.checkNonEmptyNonNegative(resource, amount);
            int n = isValid(index, resource) ? tank.takes(resource.getFluid(), amount) : 0;
            if (n > 0) {
                updateSnapshots(tx);
                tank.setQuietly(new FluidStore.Held(resource.getFluid(), tank.amount() + n));
            }
            return n;
        }

        @Override
        public int extract(int index, FluidResource resource, int amount, TransactionContext tx) {
            Objects.checkIndex(index, 1);
            TransferPreconditions.checkNonEmptyNonNegative(resource, amount);
            int n = resource.isComponentsPatchEmpty() ? tank.gives(resource.getFluid(), amount) : 0;
            if (n > 0) {
                updateSnapshots(tx);
                tank.setQuietly(new FluidStore.Held(resource.getFluid(), tank.amount() - n));
            }
            return n;
        }

        @Override
        protected FluidStore.Held createSnapshot() {
            return tank.held();
        }

        @Override
        protected void revertToSnapshot(FluidStore.Held before) {
            tank.setQuietly(before);
        }

        @Override
        protected void onRootCommit(FluidStore.Held before) {
            if (!tank.held().equals(before)) tank.changed();
        }
    }

    /** A view of the whole network from the cable at {@code pos}: it stores nothing. */
    private record Cable(Level level, BlockPos pos) implements EnergyHandler {
        @Override
        public int insert(int amount, TransactionContext tx) {
            return CableBlock.spread(level, pos, amount, (to, side, fe) -> {
                EnergyHandler taker = level.getCapability(Capabilities.Energy.BLOCK, to, side);
                return taker == null ? 0 : taker.insert(fe, tx);
            });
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
