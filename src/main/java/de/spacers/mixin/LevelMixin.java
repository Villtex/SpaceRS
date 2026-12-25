package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.world.GasGiant;
import de.spacers.world.SaturnRings;
import de.spacers.world.Titan;
import de.spacers.world.Uranus;
import net.minecraft.world.level.Level;

/** No vanilla weather in Saturn's rings, on the planets without ground, on Uranus and on Titan (its rain: {@link de.spacers.world.TitanAir#rain}): 26.3 has one weather for the server, and rain in the overworld would dim and tint the light there. */
@Mixin(Level.class)
abstract class LevelMixin {
    @Inject(method = "canHaveWeather", at = @At("HEAD"), cancellable = true)
    private void spacers$noWeather(CallbackInfoReturnable<Boolean> cir) {
        Level level = (Level) (Object) this;
        if (SaturnRings.weightless(level) || GasGiant.of(level) != null || level.dimension() == Titan.DIMENSION || level.dimension() == Uranus.DIMENSION) cir.setReturnValue(false);
    }
}
