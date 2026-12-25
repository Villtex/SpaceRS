package de.spacers.fabric;

import de.spacers.Content;
import de.spacers.life.JetpackItem;
import de.spacers.platform.Droplets;
import net.fabricmc.fabric.api.transfer.v1.context.ContainerItemContext;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleVariantItemStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.minecraft.world.item.ItemStack;

/** The jetpack as a fluid container that takes only hydrogen. */
final class JetpackTank extends SingleVariantItemStorage<FluidVariant> {
    JetpackTank(ContainerItemContext context) {
        super(context);
    }

    @Override
    protected FluidVariant getBlankResource() {
        return FluidVariant.blank();
    }

    @Override
    protected FluidVariant getResource(ItemVariant item) {
        return getAmount(item) > 0 ? FluidVariant.of(Content.HYDROGEN.get()) : FluidVariant.blank();
    }

    @Override
    protected long getAmount(ItemVariant item) {
        return item.isOf(Content.JETPACK.get()) ? Droplets.of(JetpackItem.hydrogen(item.toStack())) : 0;
    }

    @Override
    protected long getCapacity(FluidVariant fluid) {
        return Droplets.of(JetpackItem.CAPACITY);
    }

    @Override
    protected ItemVariant getUpdatedVariant(ItemVariant item, FluidVariant fluid, long droplets) {
        ItemStack stack = item.toStack();
        stack.set(Content.STORED_HYDROGEN.get(), Droplets.mb(droplets));
        return ItemVariant.of(stack);
    }

    @Override
    protected boolean canInsert(FluidVariant fluid) {
        return fluid.isOf(Content.HYDROGEN.get());
    }

    /** Whole mB only, both ways: the pack stores no less. */
    @Override
    public long insert(FluidVariant fluid, long max, TransactionContext tx) {
        return super.insert(fluid, max - max % Droplets.PER_MB, tx);
    }

    @Override
    public long extract(FluidVariant fluid, long max, TransactionContext tx) {
        return super.extract(fluid, max - max % Droplets.PER_MB, tx);
    }
}
