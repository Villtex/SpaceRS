package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import de.spacers.client.ClientShips;
import net.minecraft.client.Minecraft;

/** The crosshair can hit ship blocks. */
@Mixin(Minecraft.class)
abstract class MinecraftMixin {
    @Inject(method = "pick(F)V", at = @At("TAIL"))
    private void spacers$pickShips(float partialTicks, CallbackInfo ci) {
        ClientShips.pick((Minecraft) (Object) this, partialTicks);
    }
}
