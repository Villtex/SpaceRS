package de.spacers.mixin;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.life.Weightless;
import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import de.spacers.world.Europa;
import de.spacers.world.Triton;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Reach to a shipyard block is measured from the player's eye moved into the shipyard at the ship's pose (the ship
 * only turns and moves, so distances stay the same). Covers clicks, block breaking and {@code stillValid} of menus. And players without weight.
 */
@Mixin(Player.class)
abstract class PlayerMixin {
    /** The ship the own player was aboard last tick, where there is no weight, and for how many ticks they have been out of all ships (client). */
    @Unique
    private @Nullable Ship spacers$aboard;
    @Unique
    private int spacers$outside;

    @Inject(method = "tick", at = @At("TAIL"))
    private void spacers$serverTick(CallbackInfo ci) {
        if (!((Object) this instanceof ServerPlayer self)) return;
        Weightless.tick(self);
        Europa.thinIce(self);
        if (Triton.flow(self) != null) self.resetFallDistance();
    }

    /** Without weight players float ({@link Weightless}). Aboard a ship their speed counts from it: leaving keeps the ship's, coming aboard takes it off. */
    @Inject(method = "travel", at = @At("HEAD"), cancellable = true)
    private void spacers$float(Vec3 input, CallbackInfo ci) {
        Player self = (Player) (Object) this;
        Ship was = spacers$aboard, now = Weightless.in(self.level()) ? Shipyard.aboard(self.level(), self.position()) : null;
        boolean floats = Weightless.in(self); // on Neptune only down in the sea; whoever sinks into it aboard has been aboard all along
        boolean other = was != null && (now == null || now.plot() != was.plot());
        if (other && floats) self.setDeltaMovement(self.getDeltaMovement().add(was.drift()));
        // not for one who has only just arrived in this dimension aboard it
        if (now != null && floats && (other || spacers$outside > 10)) self.setDeltaMovement(self.getDeltaMovement().subtract(now.drift()));
        spacers$aboard = now;
        spacers$outside = now == null ? spacers$outside + 1 : 0;
        Triton.carry(self);
        if (Weightless.travel(self, input)) ci.cancel();
    }

    /** Sneaking stops at the edge of a ship's deck too (vanilla only asks the world whether there is ground below). */
    @Inject(method = "canFallAtLeast", at = @At("RETURN"), cancellable = true)
    private void spacers$shipEdge(double dx, double dz, double minHeight, CallbackInfoReturnable<Boolean> cir) {
        Player self = (Player) (Object) this;
        AABB box = self.getBoundingBox();
        if (cir.getReturnValueZ() && Shipyard.hit(self.level(), new AABB(box.minX + 1e-7 + dx, box.minY - minHeight - 1e-7,
                box.minZ + 1e-7 + dz, box.maxX - 1e-7 + dx, box.minY, box.maxZ - 1e-7 + dz)) != null)
            cir.setReturnValue(false);
    }

    @Inject(method = "isWithinBlockInteractionRange", at = @At("HEAD"), cancellable = true)
    private void spacers$shipReach(BlockPos pos, double buffer, CallbackInfoReturnable<Boolean> cir) {
        Player self = (Player) (Object) this;
        if (!(self.level() instanceof ServerLevel level)) return;
        Vec3 eye = Shipyard.toYard(level, pos, self.getEyePosition());
        if (eye == null) return;
        double max = self.blockInteractionRange() + buffer;
        cir.setReturnValue(new AABB(pos).distanceToSqr(eye) < max * max);
    }
}
