package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.world.SaturnRings;
import net.minecraft.world.level.Level;

/** No weather in Saturn's rings: 26.3 has one weather for the server, and rain in the overworld would dim and tint the light there. */
@Mixin(Level.class)
abstract class LevelMixin {
    @Inject(method = "canHaveWeather", at = @At("HEAD"), cancellable = true)
    private void spacers$noWeather(CallbackInfoReturnable<Boolean> cir) {
        if (SaturnRings.weightless((Level) (Object) this)) cir.setReturnValue(false);
    }
}
