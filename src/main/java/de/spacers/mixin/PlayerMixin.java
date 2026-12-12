package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.Shipyard;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Reach to a shipyard block is measured from the player's eye moved into the shipyard at the ship's pose (the ship
 * only turns and moves, so distances stay the same). Covers clicks, block breaking and {@code stillValid} of menus.
 */
@Mixin(Player.class)
abstract class PlayerMixin {
    /** Sneaking stops at the edge of a ship's deck too (vanilla only asks the world whether there is ground below). */
    @Inject(method = "canFallAtLeast", at = @At("RETURN"), cancellable = true)
    private void spacers$shipEdge(double dx, double dz, double minHeight, CallbackInfoReturnable<Boolean> cir) {
        Player self = (Player) (Object) this;
        AABB box = self.getBoundingBox();
        if (cir.getReturnValueZ() && Shipyard.hitsShip(self.level(), new AABB(box.minX + 1e-7 + dx, box.minY - minHeight - 1e-7,
                box.minZ + 1e-7 + dz, box.maxX - 1e-7 + dx, box.minY, box.maxZ - 1e-7 + dz)))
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
