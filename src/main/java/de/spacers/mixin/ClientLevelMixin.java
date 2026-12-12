package de.spacers.mixin;

import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import de.spacers.client.ClientShips;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;

/**
 * Sounds and particles from the shipyard appear at the ship: the distance checks (sound delay, particles beyond 32
 * blocks from the camera are dropped) must see the ship's position, not the yard's.
 */
@Mixin(ClientLevel.class)
abstract class ClientLevelMixin {
    @Shadow
    private void playSound(double x, double y, double z, SoundEvent sound, SoundSource source, float volume, float pitch, boolean distanceDelay, long seed) {}

    @Shadow
    private void doAddParticle(ParticleOptions particle, boolean overrideLimiter, boolean alwaysShow, double x, double y, double z, double xd, double yd, double zd) {}

    @Inject(method = "doAddParticle", at = @At("HEAD"), cancellable = true)
    private void spacers$particleFromShip(ParticleOptions particle, boolean overrideLimiter, boolean alwaysShow, double x, double y, double z,
                                          double xd, double yd, double zd, CallbackInfo ci) {
        Vec3 world = ClientShips.toWorld(x, y, z);
        if (world == null) return;
        // directed particles (flames, smoke) leave the block the way the ship faces
        Vector3d v = ClientShips.poseAt(x, z).rot().transform(new Vector3d(xd, yd, zd));
        doAddParticle(particle, overrideLimiter, alwaysShow, world.x, world.y, world.z, v.x, v.y, v.z);
        ci.cancel();
    }

    @Inject(method = "playSound(DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZJ)V", at = @At("HEAD"), cancellable = true)
    private void spacers$fromShip(double x, double y, double z, SoundEvent sound, SoundSource source, float volume, float pitch,
                                  boolean distanceDelay, long seed, CallbackInfo ci) {
        Vec3 world = ClientShips.toWorld(x, y, z);
        if (world == null) return;
        playSound(world.x, world.y, world.z, sound, source, volume, pitch, distanceDelay, seed);
        ci.cancel();
    }
}
