package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import de.spacers.client.ClientShips;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;

/** Sounds from the shipyard play at the ship (also keeps the distance delay from counting the trip to the yard). */
@Mixin(ClientLevel.class)
abstract class ClientLevelMixin {
    @Shadow
    private void playSound(double x, double y, double z, SoundEvent sound, SoundSource source, float volume, float pitch, boolean distanceDelay, long seed) {}

    @Inject(method = "playSound(DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZJ)V", at = @At("HEAD"), cancellable = true)
    private void spacers$fromShip(double x, double y, double z, SoundEvent sound, SoundSource source, float volume, float pitch,
                                  boolean distanceDelay, long seed, CallbackInfo ci) {
        Vec3 world = ClientShips.toWorld(x, y, z);
        if (world == null) return;
        playSound(world.x, world.y, world.z, sound, source, volume, pitch, distanceDelay, seed);
        ci.cancel();
    }
}
