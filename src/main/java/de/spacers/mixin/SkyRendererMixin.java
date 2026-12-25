package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import de.spacers.client.SystemRenderer;
import de.spacers.ship.CelestialBody;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SkyRenderer;

/** Vanilla's sun grows with closeness to it: 2.5× on Mercury, two thirds on Mars (docs/planeten/merkur.md, Himmel). */
@Mixin(SkyRenderer.class)
abstract class SkyRendererMixin {
    @ModifyArg(method = "renderSun", index = 2,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SkyRenderer;applyCelestialBodyTransform(Lcom/mojang/blaze3d/vertex/PoseStack;FF)Lorg/joml/Matrix4f;"))
    private float spacers$sunSize(float size) {
        var level = Minecraft.getInstance().level;
        if (SystemRenderer.inEuropasOcean() || level != null && !SystemRenderer.vanillaSun(level)) return 0;
        return level == null ? size : (float) (size * CelestialBody.sunScale(level) * SystemRenderer.clear(level));
    }
}
