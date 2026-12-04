package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

/**
 * While using an item on a ship block the player looks in ship directions, so stairs, furnaces and the like are
 * placed facing the same way relative to the ship as the player sees them. Client side: {@code MultiPlayerGameModeMixin}.
 */
@Mixin(ServerPlayerGameMode.class)
abstract class ServerPlayerGameModeMixin {
    @Unique
    private float spacers$yRot, spacers$xRot;

    @Inject(method = "useItemOn", at = @At("HEAD"))
    private void spacers$shipLook(ServerPlayer player, Level level, ItemStack stack, InteractionHand hand, BlockHitResult hit,
                                  CallbackInfoReturnable<InteractionResult> cir) {
        Ship ship = Shipyard.shipAt((ServerLevel) level, hit.getLocation().x, hit.getLocation().z);
        if (ship == null) return;
        spacers$yRot = player.getYRot();
        spacers$xRot = player.getXRot();
        float[] look = ship.pose().lookToLocal(spacers$yRot, spacers$xRot);
        player.setYRot(look[0]);
        player.setXRot(look[1]);
    }

    @Inject(method = "useItemOn", at = @At("RETURN"))
    private void spacers$worldLook(ServerPlayer player, Level level, ItemStack stack, InteractionHand hand, BlockHitResult hit,
                                   CallbackInfoReturnable<InteractionResult> cir) {
        Ship ship = Shipyard.shipAt((ServerLevel) level, hit.getLocation().x, hit.getLocation().z);
        if (ship == null) return;
        player.setYRot(spacers$yRot);
        player.setXRot(spacers$xRot);
    }
}
