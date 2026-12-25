package de.spacers.neoforge;

import de.spacers.Content;
import de.spacers.life.JetpackItem;
import net.neoforged.neoforge.transfer.ItemAccessResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.item.ItemResource;

/** The jetpack as a fluid container that takes only hydrogen. */
class JetpackTank extends ItemAccessResourceHandler<FluidResource> {
    JetpackTank(ItemAccess access) {
        super(access, 1);
    }

    @Override
    protected FluidResource getResourceFrom(ItemResource item, int index) {
        return getAmountFrom(item, index) > 0 ? FluidResource.of(Content.HYDROGEN.get()) : FluidResource.EMPTY;
    }

    @Override
    protected int getAmountFrom(ItemResource item, int index) {
        return item.is(Content.JETPACK.get()) ? item.getOrDefault(Content.STORED_HYDROGEN.get(), 0) : 0;
    }

    @Override
    protected ItemResource update(ItemResource item, int index, FluidResource fluid, int amount) {
        return item.with(Content.STORED_HYDROGEN.get(), amount);
    }

    @Override
    public boolean isValid(int index, FluidResource fluid) {
        return fluid.getFluid() == Content.HYDROGEN.get() && itemAccess.getResource().is(Content.JETPACK.get());
    }

    @Override
    protected int getCapacity(int index, FluidResource fluid) {
        return JetpackItem.CAPACITY;
    }
}
