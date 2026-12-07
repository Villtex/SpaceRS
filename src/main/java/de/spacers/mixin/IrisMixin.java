package de.spacers.mixin;

import de.spacers.SpaceRS;
import de.spacers.ship.CelestialBody;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.pipeline.VanillaRenderingPipeline;
import net.irisshaders.iris.pipeline.WorldRenderingPipeline;
import net.irisshaders.iris.shaderpack.materialmap.NamespacedId;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Optional Iris support: shader packs only know Overworld, Nether and End and draw an Overworld sky with clouds in
 * unknown worlds. In airless worlds (Moon, system space) SpaceRS turns shaders off so its black sky shows, unless the
 * pack maps that dimension itself in its dimension.properties (Nutzer 07.12.2026, docs/ENTWURF.md 12).
 * Skipped without Iris ({@code @Pseudo}).
 */
@Pseudo
@Mixin(value = Iris.class, remap = false)
abstract class IrisMixin {
    /** Airless worlds keep their own id, so Iris builds a pipeline of their own instead of reusing the Overworld's. */
    @Inject(method = "getCurrentDimension", at = @At("RETURN"), cancellable = true)
    private static void spacers$ownId(CallbackInfoReturnable<NamespacedId> cir) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || level.registryAccess().lookup(CelestialBody.REGISTRY).isEmpty()) return;
        CelestialBody body = CelestialBody.of(level);
        if (level.dimension() == CelestialBody.SYSTEM || body != null && body.airDensity() == 0) {
            var id = level.dimension().identifier();
            cir.setReturnValue(new NamespacedId(id.getNamespace(), id.getPath()));
        }
    }

    @Inject(method = "createPipeline", at = @At("HEAD"), cancellable = true)
    private static void spacers$noShaders(NamespacedId dimension, CallbackInfoReturnable<WorldRenderingPipeline> cir) {
        if (dimension.getNamespace().equals(SpaceRS.MODID)
                && Iris.getCurrentPack().filter(pack -> !pack.getDimensionMap().containsKey(dimension)).isPresent())
            cir.setReturnValue(new VanillaRenderingPipeline());
    }
}
