package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import com.llamalad7.mixinextras.sugar.Local;

import de.spacers.ship.Shipyard;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;

/** Thrown projectiles (snowballs, eggs, fireballs) and the trident's entity checks hit ship blocks ({@link Shipyard#clip}). */
@Mixin(ProjectileUtil.class)
abstract class ProjectileUtilMixin {
    @WrapOperation(method = {"getHitResult", "getHitEntitiesAlong"}, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;clipIncludingBorder(Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;"))
    private static BlockHitResult spacers$ships(Level level, ClipContext ctx, Operation<BlockHitResult> original,
            @Local(argsOnly = true) Entity source) {
        return Shipyard.clip(level, ctx, original.call(level, ctx), CollisionContext.of(source));
    }
}
