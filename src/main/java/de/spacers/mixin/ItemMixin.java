package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Items that aim themselves (buckets, bottles, lily pads, boats) also see ship blocks: the ray is cast through every
 * ship in shipyard coordinates, and a closer ship hit is returned in shipyard coordinates, as the crosshair pick does.
 */
@Mixin(Item.class)
abstract class ItemMixin {
    @Inject(method = "getPlayerPOVHitResult", at = @At("RETURN"), cancellable = true)
    private static void spacers$ships(Level level, Player player, ClipContext.Fluid fluid, CallbackInfoReturnable<BlockHitResult> cir) {
        Vec3 from = player.getEyePosition();
        Vec3 to = from.add(player.getLookAngle().scale(player.blockInteractionRange()));
        BlockHitResult world = cir.getReturnValue();
        double best = world.getType() == HitResult.Type.MISS ? Double.MAX_VALUE : world.getLocation().distanceToSqr(from);
        for (Ship ship : Shipyard.ships(level)) {
            if (!ship.rideArea(ship.pose()).inflate(player.blockInteractionRange()).contains(from)) continue;
            Vec3 a = ship.toYard(ship.pose(), from);
            BlockHitResult hit = level.clip(new ClipContext(a, ship.toYard(ship.pose(), to), ClipContext.Block.OUTLINE, fluid, player));
            if (hit.getType() == HitResult.Type.MISS || hit.getLocation().distanceToSqr(a) >= best) continue;
            best = hit.getLocation().distanceToSqr(a);
            cir.setReturnValue(hit);
        }
    }
}
