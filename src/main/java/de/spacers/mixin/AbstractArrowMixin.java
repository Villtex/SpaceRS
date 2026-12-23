package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import de.spacers.ship.Shipyard;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;

/**
 * Arrows and tridents hit ship blocks and stay stuck in them: vanilla lets a stuck arrow fall once the world has no block
 * there, and the ship's block is in the shipyard. Riding along is {@code ShipSync.carry}.
 */
@Mixin(AbstractArrow.class)
abstract class AbstractArrowMixin {
    @WrapOperation(method = "tick", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;clipIncludingBorder(Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;"))
    private BlockHitResult spacers$ships(Level level, ClipContext ctx, Operation<BlockHitResult> original) {
        return Shipyard.clip(level, ctx, original.call(level, ctx), CollisionContext.of((AbstractArrow) (Object) this));
    }

    @Inject(method = "shouldFall", at = @At("RETURN"), cancellable = true)
    private void spacers$stuckInShip(CallbackInfoReturnable<Boolean> cir) {
        AbstractArrow self = (AbstractArrow) (Object) this;
        if (cir.getReturnValueZ() && Shipyard.hit(self.level(), new AABB(self.position(), self.position()).inflate(0.06)) != null)
            cir.setReturnValue(false);
    }
}
