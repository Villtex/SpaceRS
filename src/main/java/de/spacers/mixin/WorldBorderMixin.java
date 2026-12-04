package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.Shipyard;
import net.minecraft.world.level.border.WorldBorder;

/**
 * The shipyard lies far outside a planet's world border (docs/ENTWURF.md 12), yet ships there must stay buildable and
 * usable: blocks in the shipyard count as inside every border.
 */
@Mixin(WorldBorder.class)
abstract class WorldBorderMixin {
    @Inject(method = "isWithinBounds(DDD)Z", at = @At("HEAD"), cancellable = true)
    private void spacers$shipyard(double x, double z, double margin, CallbackInfoReturnable<Boolean> cir) {
        if (Shipyard.isYardChunk((int) Math.floor(x) >> 4, (int) Math.floor(z) >> 4)) cir.setReturnValue(true);
    }
}
