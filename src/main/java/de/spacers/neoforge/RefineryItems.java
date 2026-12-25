package de.spacers.neoforge;

import java.util.Objects;

import de.spacers.Content;
import de.spacers.oil.RefineryBlockEntity;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.TransferPreconditions;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.SnapshotJournal;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

/** The refinery for hoppers and pipes: slot 0 takes oil sand, pressed out at once (the oil tank keeps the transaction), slot 1 gives graphite. */
final class RefineryItems extends SnapshotJournal<Integer> implements ResourceHandler<ItemResource> {
    private static final int SAND = 0, GRAPHITE = 1;
    private final RefineryBlockEntity refinery;

    private RefineryItems(RefineryBlockEntity refinery) {
        this.refinery = refinery;
    }

    static RefineryItems of(RefineryBlockEntity refinery) {
        if (refinery.items == null) refinery.items = new RefineryItems(refinery);
        return (RefineryItems) refinery.items;
    }

    @Override
    public int size() {
        return 2;
    }

    @Override
    public ItemResource getResource(int index) {
        return getAmountAsLong(index) == 0 ? ItemResource.EMPTY : ItemResource.of(Content.GRAPHITE.get());
    }

    @Override
    public long getAmountAsLong(int index) {
        return Objects.checkIndex(index, 2) == SAND ? 0 : refinery.graphite();
    }

    /** Asked with the empty resource too (hoppers: "is it full?"). */
    @Override
    public long getCapacityAsLong(int index, ItemResource resource) {
        return resource.isEmpty() || isValid(index, resource) ? Item.ABSOLUTE_MAX_STACK_SIZE : 0;
    }

    @Override
    public boolean isValid(int index, ItemResource resource) {
        return Objects.checkIndex(index, 2) == SAND && resource.is(Content.OIL_SAND.get().asItem());
    }

    @Override
    public int insert(int index, ItemResource resource, int amount, TransactionContext tx) {
        TransferPreconditions.checkNonEmptyNonNegative(resource, amount);
        int n = isValid(index, resource) ? Math.min(amount, refinery.sandRoom()) : 0;
        return n <= 0 ? 0 : NeoStores.tank(refinery.oil).insert(0, FluidResource.of(Content.CRUDE_OIL.get()), n * RefineryBlockEntity.SAND_OIL, tx) / RefineryBlockEntity.SAND_OIL;
    }

    @Override
    public int extract(int index, ItemResource resource, int amount, TransactionContext tx) {
        TransferPreconditions.checkNonEmptyNonNegative(resource, amount);
        int n = Objects.checkIndex(index, 2) == GRAPHITE && resource.equals(ItemResource.of(Content.GRAPHITE.get())) ? Math.min(amount, refinery.graphite()) : 0;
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
    protected void revertToSnapshot(Integer before) {
        refinery.graphite(before);
    }

    @Override
    protected void onRootCommit(Integer before) {
        refinery.setChanged();
    }
}
