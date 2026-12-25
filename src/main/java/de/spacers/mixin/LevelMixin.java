package de.spacers.mixin;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.CelestialBody;
import de.spacers.world.Mars;
import net.minecraft.world.level.Level;

/**
 * Of all bodies only Earth and Mars (its dust storm) have vanilla weather, and system space has none: 26.3 has one weather for the server, and
 * rain in the overworld would dim and tint the light there and take power from solar panels.
 */
@Mixin(Level.class)
abstract class LevelMixin {
    /** Asked for every entity in every tick, and always the same. */
    @Unique
    private @Nullable Boolean spacers$noWeather;

    @Inject(method = "canHaveWeather", at = @At("HEAD"), cancellable = true)
    private void spacers$noWeather(CallbackInfoReturnable<Boolean> cir) {
        if (spacers$noWeather == null) {
            Level level = (Level) (Object) this;
            CelestialBody body = level.registryAccess().lookup(CelestialBody.REGISTRY).isPresent() ? CelestialBody.of(level) : null; // a server without our data
            spacers$noWeather = level.dimension() == CelestialBody.SYSTEM || body != null && !body.breathable() && level.dimension() != Mars.DIMENSION;
        }
        if (spacers$noWeather) cir.setReturnValue(false);
    }
}
