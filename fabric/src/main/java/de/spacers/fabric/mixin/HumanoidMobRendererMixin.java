package de.spacers.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;

import de.spacers.platform.Ride;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.world.entity.LivingEntity;

/** Riders of a {@link Ride} stand if it says so. */
@Mixin(HumanoidMobRenderer.class)
abstract class HumanoidMobRendererMixin {
    @ModifyExpressionValue(method = "extractHumanoidRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isPassenger()Z"))
    private static boolean spacers$sits(boolean passenger, @Local(argsOnly = true) LivingEntity rider) {
        return passenger && !(rider.getVehicle() instanceof Ride ride && !ride.shouldRiderSit());
    }
}
