package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.client.SpaceRSClient;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.world.level.material.FogType;

/** Our worlds' fog, its reach and its colour. */
@Mixin(FogRenderer.class)
abstract class FogRendererMixin {
    @Shadow
    protected abstract FogType getFogType(Camera camera);

    @Inject(method = "setupFog", at = @At("RETURN"))
    private void spacers$fog(Camera camera, int renderDistance, DeltaTracker delta, float darken, ClientLevel level, CallbackInfoReturnable<FogData> cir) {
        SpaceRSClient.fog(new SpaceRSClient.Fog(camera, delta.getGameTimeDeltaPartialTick(false), getFogType(camera), cir.getReturnValue()));
    }
}
