package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import de.spacers.life.SuitSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractCraftingMenu;
import net.minecraft.world.inventory.InventoryMenu;

/** The suit slots and the jetpack's after the vanilla ones (indices 46–50), on client and server alike so the indices match. */
@Mixin(InventoryMenu.class)
abstract class InventoryMenuMixin extends AbstractCraftingMenu {
    private InventoryMenuMixin() {
        super(null, 0, 0, 0);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void spacers$suitSlots(Inventory inventory, boolean active, Player owner, CallbackInfo ci) {
        for (int row = 0; row < SuitSlot.ROWS; row++) addSlot(new SuitSlot(owner, row));
    }
}
