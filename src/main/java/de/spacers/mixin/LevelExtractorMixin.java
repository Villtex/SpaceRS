package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import de.spacers.client.ClientShips;
import de.spacers.ship.Shipyard;
import net.minecraft.client.renderer.extract.LevelExtractor;

/** Block and light changes in the shipyard rebuild the ship mesh instead of a (wrapped-around) vanilla section. */
@Mixin(LevelExtractor.class)
abstract class LevelExtractorMixin {
    @Inject(method = "setSectionDirty(IIIZ)V", at = @At("HEAD"), cancellable = true)
    private void spacers$yardDirty(int sx, int sy, int sz, boolean playerChanged, CallbackInfo ci) {
        if (!Shipyard.isYardChunk(sx, sz)) return;
        ClientShips.markDirty(sx, sz);
        ci.cancel();
    }
}
