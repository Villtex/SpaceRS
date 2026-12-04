package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import de.spacers.client.ClientShips;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.world.phys.Vec3;

/** Sounds created directly at a shipyard position (block hit sounds while mining) play at the ship. */
@Mixin(SoundEngine.class)
abstract class SoundEngineMixin {
    // NeoForge moved the body of play() here (play() only fires the sound event)
    @ModifyVariable(method = "playWithoutEvent", at = @At("STORE"), ordinal = 0)
    private Vec3 spacers$fromShip(Vec3 pos) {
        Vec3 world = ClientShips.toWorld(pos.x, pos.y, pos.z);
        return world == null ? pos : world;
    }
}
