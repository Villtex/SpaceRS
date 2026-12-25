package de.spacers.fabric;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.platform.Droplets;
import de.spacers.platform.EnergyStore;
import de.spacers.platform.FluidStore;
import de.spacers.platform.Ports;
import de.spacers.platform.Stores;
import de.spacers.power.CableBlock;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorageUtil;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StoragePreconditions;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleSlotStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.fabricmc.fabric.api.transfer.v1.transaction.base.SnapshotParticipant;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.material.Fluid;
import team.reborn.energy.api.EnergyStorage;

/** Power through Team Reborn Energy (1 E = 1 FE), fluids and items through Fabric's transfer API, both ways. Fluids outside are {@link Droplets}. */
final class FabricStores implements Stores {
    @Override
    public boolean hasEnergy(Level level, BlockPos pos, @Nullable Direction side) {
        return EnergyStorage.SIDED.find(level, pos, side) != null;
    }

    @Override
    public int insertEnergy(Level level, BlockPos pos, @Nullable Direction side, int fe) {
        EnergyStorage to = EnergyStorage.SIDED.find(level, pos, side);
        if (to == null) return 0;
        try (var tx = Transaction.openOuter()) {
            int moved = (int) to.insert(fe, tx);
            tx.commit();
            return moved;
        }
    }

    @Override
    public int insertFluid(Level level, BlockPos pos, @Nullable Direction side, Fluid fluid, int mb) {
        Storage<FluidVariant> to = FluidStorage.SIDED.find(level, pos, side);
        return to == null ? 0 : whole(mb, (droplets, tx) -> to.insert(FluidVariant.of(fluid), droplets, tx));
    }

    @Override
    public int extractFluid(Level level, BlockPos pos, @Nullable Direction side, Fluid fluid, int mb) {
        Storage<FluidVariant> from = FluidStorage.SIDED.find(level, pos, side);
        return from == null ? 0 : whole(mb, (droplets, tx) -> from.extract(FluidVariant.of(fluid), droplets, tx));
    }

    private interface Move {
        long run(long droplets, TransactionContext tx);
    }

    /** Moves up to {@code mb} and returns how many. Another mod's tank may stop within a mB: then again with only the whole ones, so that nothing is lost or made. */
    private static int whole(int mb, Move move) {
        int fits;
        try (var tx = Transaction.openOuter()) {
            long moved = move.run(Droplets.of(mb), tx);
            fits = Droplets.mb(moved);
            if (moved == Droplets.of(fits)) {
                tx.commit();
                return fits;
            }
        }
        try (var tx = Transaction.openOuter()) {
            if (move.run(Droplets.of(fits), tx) != Droplets.of(fits)) return 0;
            tx.commit();
            return fits;
        }
    }

    /** Nothing to do: Fabric's {@code BlockApiCache} asks the provider each time. */
    @Override
    public void invalidate(Level level, BlockPos pos) {}

    @Override
    public boolean useContainer(Player player, InteractionHand hand, Level level, BlockPos pos, @Nullable Direction side) {
        Storage<FluidVariant> tank = FluidStorage.SIDED.find(level, pos, side);
        return tank != null && FluidStorageUtil.interactWithFluidStorage(tank, player, hand);
    }

    /** After {@link Content} is registered. */
    static void register() {
        // Fabric keeps one provider a block, but a port may belong to several kinds of machine
        Map<Block, List<BiFunction<Level, BlockPos, @Nullable EnergyStore>>> energyPorts = new LinkedHashMap<>();
        Map<Block, List<BiFunction<Level, BlockPos, @Nullable FluidStore>>> fluidPorts = new LinkedHashMap<>();
        Ports.register(new Ports() {
            @Override
            public <T extends BlockEntity> void energy(BlockEntityType<T> type, BiFunction<T, @Nullable Direction, @Nullable EnergyStore> store) {
                EnergyStorage.SIDED.registerForBlockEntity((be, side) -> view(store.apply(be, side)), type);
            }

            @Override
            public <T extends BlockEntity> void fluid(BlockEntityType<T> type, Function<T, FluidStore> tank) {
                FluidStorage.SIDED.registerForBlockEntity((be, side) -> view(tank.apply(be)), type);
            }

            @Override
            public void energyPort(Block port, BiFunction<Level, BlockPos, @Nullable EnergyStore> store) {
                energyPorts.computeIfAbsent(port, p -> new ArrayList<>()).add(store);
            }

            @Override
            public void fluidPort(Block port, BiFunction<Level, BlockPos, @Nullable FluidStore> tank) {
                fluidPorts.computeIfAbsent(port, p -> new ArrayList<>()).add(tank);
            }
        });
        energyPorts.forEach((port, stores) -> EnergyStorage.SIDED.registerForBlocks((level, pos, state, be, side) -> view(first(stores, level, pos)), port));
        fluidPorts.forEach((port, tanks) -> FluidStorage.SIDED.registerForBlocks((level, pos, state, be, side) -> view(first(tanks, level, pos)), port));
        EnergyStorage.SIDED.registerForBlocks((level, pos, state, be, side) -> new Cable(level, pos), Content.CABLE.get());
        ItemStorage.SIDED.registerForBlockEntity((be, side) -> RefineryItems.of(be), Content.REFINERY_BE.get());
        FluidStorage.ITEM.registerForItems((stack, context) -> new JetpackTank(context), Content.JETPACK.get());
    }

    private static <S> @Nullable S first(List<BiFunction<Level, BlockPos, @Nullable S>> machines, Level level, BlockPos pos) {
        for (var m : machines) {
            S store = m.apply(level, pos);
            if (store != null) return store;
        }
        return null;
    }

    private static @Nullable EnergyStorage view(@Nullable EnergyStore store) {
        if (store == null) return null;
        if (store.view == null) store.view = new Energy(store);
        return (Energy) store.view;
    }

    private static @Nullable Storage<FluidVariant> view(@Nullable FluidStore tank) {
        return tank == null ? null : tank(tank);
    }

    static Tank tank(FluidStore tank) {
        if (tank.view == null) tank.view = new Tank(tank);
        return (Tank) tank.view;
    }

    private static int clamp(long amount) {
        StoragePreconditions.notNegative(amount);
        return (int) Math.min(Integer.MAX_VALUE, amount);
    }

    private static final class Energy extends SnapshotParticipant<Integer> implements EnergyStorage {
        private final EnergyStore store;

        Energy(EnergyStore store) {
            this.store = store;
        }

        @Override
        public long getAmount() {
            return store.amount();
        }

        @Override
        public long getCapacity() {
            return store.capacity;
        }

        @Override
        public long insert(long max, TransactionContext tx) {
            return move(store.takes(clamp(max)), 1, tx);
        }

        @Override
        public long extract(long max, TransactionContext tx) {
            return move(store.gives(clamp(max)), -1, tx);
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
        protected void readSnapshot(Integer before) {
            store.setQuietly(before);
        }

        @Override
        protected void onFinalCommit() {
            store.changed();
        }
    }

    static final class Tank extends SnapshotParticipant<FluidStore.Held> implements SingleSlotStorage<FluidVariant> {
        private final FluidStore tank;

        Tank(FluidStore tank) {
            this.tank = tank;
        }

        @Override
        public boolean isResourceBlank() {
            return tank.amount() == 0;
        }

        @Override
        public FluidVariant getResource() {
            return FluidVariant.of(tank.fluid());
        }

        @Override
        public long getAmount() {
            return Droplets.of(tank.amount());
        }

        @Override
        public long getCapacity() {
            return Droplets.of(tank.capacity);
        }

        /** Our fluids carry no components; one that does would lose them in the tank. */
        @Override
        public long insert(FluidVariant fluid, long max, TransactionContext tx) {
            StoragePreconditions.notBlankNotNegative(fluid, max);
            return move(fluid, fluid.hasComponents() ? 0 : tank.takes(fluid.getFluid(), Droplets.mb(max)), 1, tx);
        }

        @Override
        public long extract(FluidVariant fluid, long max, TransactionContext tx) {
            StoragePreconditions.notBlankNotNegative(fluid, max);
            return move(fluid, fluid.hasComponents() ? 0 : tank.gives(fluid.getFluid(), Droplets.mb(max)), -1, tx);
        }

        private long move(FluidVariant fluid, int mb, int sign, TransactionContext tx) {
            if (mb > 0) {
                updateSnapshots(tx);
                tank.setQuietly(new FluidStore.Held(fluid.getFluid(), tank.amount() + sign * mb));
            }
            return Droplets.of(mb);
        }

        @Override
        protected FluidStore.Held createSnapshot() {
            return tank.held();
        }

        @Override
        protected void readSnapshot(FluidStore.Held before) {
            tank.setQuietly(before);
        }

        @Override
        protected void onFinalCommit() {
            tank.changed();
        }
    }

    /** A view of the whole network from the cable at {@code pos}: it stores nothing. */
    private record Cable(Level level, BlockPos pos) implements EnergyStorage {
        @Override
        public long insert(long max, TransactionContext tx) {
            return CableBlock.spread(level, pos, clamp(max), (to, side, fe) -> {
                EnergyStorage taker = EnergyStorage.SIDED.find(level, to, side);
                return taker == null ? 0 : (int) taker.insert(fe, tx);
            });
        }

        @Override
        public boolean supportsExtraction() {
            return false;
        }

        @Override
        public long extract(long max, TransactionContext tx) {
            return 0;
        }

        @Override
        public long getAmount() {
            return 0;
        }

        @Override
        public long getCapacity() {
            return 0;
        }
    }
}
