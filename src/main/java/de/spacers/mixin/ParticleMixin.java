package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import de.spacers.client.ClientShips;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.phys.Vec3;

/** Particles spawned in the shipyard (block cracks, break effects) appear at the ship. */
@Mixin(Particle.class)
abstract class ParticleMixin {
    @Shadow protected double xo, yo, zo, x, y, z;

    @Shadow
    public abstract void setPos(double x, double y, double z);

    // particles made through ClientLevel.addParticle get their velocity turned in ClientLevelMixin; direct ones (block bits) fly at random anyway
    @Inject(method = "<init>(Lnet/minecraft/client/multiplayer/ClientLevel;DDD)V", at = @At("TAIL"))
    private void spacers$toShip(ClientLevel level, double px, double py, double pz, CallbackInfo ci) {
        Vec3 world = ClientShips.toWorld(px, py, pz);
        if (world == null) return;
        setPos(world.x, world.y, world.z);
        xo = x;
        yo = y;
        zo = z;
    }
}
