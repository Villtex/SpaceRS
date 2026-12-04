package de.spacers.mixin;

import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import de.spacers.ship.CelestialBody;
import net.minecraft.util.Mth;
import net.minecraft.world.attribute.EnvironmentAttributeLayer;
import net.minecraft.world.attribute.EnvironmentAttributeSystem;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Above the build height of a planet the sky turns black and the stars come out, fully at its space boundary
 * (docs/ENTWURF.md 6.2), the same way the air thins for ships ({@code ShipPhysics.drag}). System space is black throughout.
 */
@Mixin(EnvironmentAttributeSystem.class)
abstract class EnvironmentAttributeSystemMixin {
    @Inject(method = "addDynamicLayers", at = @At("TAIL"))
    private static void spacers$space(EnvironmentAttributeSystem.Builder builder, Level level, CallbackInfo ci) {
        CelestialBody body = level.registryAccess().lookup(CelestialBody.REGISTRY).isPresent() ? CelestialBody.of(level) : null;
        boolean system = level.dimension() == CelestialBody.SYSTEM; // all space; else the void biome tints its sky blue
        if (!system && (body == null || body.spaceBoundary().isEmpty())) return;
        int top = system ? Integer.MIN_VALUE / 2 : level.getMaxY(), boundary = system ? top + 1 : body.spaceBoundary().get();
        EnvironmentAttributeLayer.Positional<org.joml.Vector3fc> dark = (color, pos, biomes) ->
                new Vector3f(color).mul(1 - space(pos, top, boundary));
        builder.addPositionalLayer(EnvironmentAttributes.SKY_COLOR, dark);
        builder.addPositionalLayer(EnvironmentAttributes.FOG_COLOR, dark);
        builder.addPositionalLayer(EnvironmentAttributes.STAR_BRIGHTNESS,
                (EnvironmentAttributeLayer.Positional<Float>) (stars, pos, biomes) -> Math.max(stars, space(pos, top, boundary)));
    }

    private static float space(Vec3 pos, int top, int boundary) {
        return (float) Mth.clamp((pos.y - top) / (boundary - top), 0, 1);
    }
}
