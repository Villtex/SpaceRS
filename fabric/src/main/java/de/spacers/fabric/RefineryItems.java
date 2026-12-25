package de.spacers.fabric;

import de.spacers.Content;
import de.spacers.oil.RefineryBlockEntity;
import de.spacers.platform.Droplets;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.StoragePreconditions;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleSlotStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.fabricmc.fabric.api.transfer.v1.transaction.base.SnapshotParticipant;

/** The refinery for hoppers and pipes: takes oil sand, pressed out at once (the oil tank keeps the transaction), and gives graphite. */
final class RefineryItems extends SnapshotParticipant<Integer> implements SingleSlotStorage<ItemVariant> {
    private final RefineryBlockEntity refinery;

    private RefineryItems(RefineryBlockEntity refinery) {
        this.refinery = refinery;
    }

    static RefineryItems of(RefineryBlockEntity refinery) {
        if (refinery.items == null) refinery.items = new RefineryItems(refinery);
        return (RefineryItems) refinery.items;
    }

    @Override
    public boolean isResourceBlank() {
        return refinery.graphite() == 0;
    }

    @Override
    public ItemVariant getResource() {
        return isResourceBlank() ? ItemVariant.blank() : ItemVariant.of(Content.GRAPHITE.get());
    }

    @Override
    public long getAmount() {
        return refinery.graphite();
    }

    @Override
    public long getCapacity() {
        return Content.GRAPHITE.get().getDefaultMaxStackSize();
    }

    @Override
    public long insert(ItemVariant item, long max, TransactionContext tx) {
        StoragePreconditions.notBlankNotNegative(item, max);
        int n = item.isOf(Content.OIL_SAND.get().asItem()) ? (int) Math.min(max, refinery.sandRoom()) : 0;
        return n == 0 ? 0 : Droplets.mb(FabricStores.tank(refinery.oil).insert(FluidVariant.of(Content.CRUDE_OIL.get()), Droplets.of(n * RefineryBlockEntity.SAND_OIL), tx)) / RefineryBlockEntity.SAND_OIL;
    }

    @Override
    public long extract(ItemVariant item, long max, TransactionContext tx) {
        StoragePreconditions.notBlankNotNegative(item, max);
        int n = item.equals(ItemVariant.of(Content.GRAPHITE.get())) ? (int) Math.min(max, refinery.graphite()) : 0;
        if (n > 0) {
            updateSnapshots(tx);
            refinery.graphite(refinery.graphite() - n);
        }
        return n;
    }

    @Override
    protected Integer createSnapshot() {
        return refinery.graphite();
    }

    @Override
    protected void readSnapshot(Integer before) {
        refinery.graphite(before);
    }

    @Override
    protected void onFinalCommit() {
        refinery.setChanged();
    }
}
