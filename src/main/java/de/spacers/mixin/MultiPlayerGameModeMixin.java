package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.client.ClientShips;
import de.spacers.ship.Pose;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.phys.BlockHitResult;

/** Client half of {@code ServerPlayerGameModeMixin}: the predicted placement faces the same way as the server's. */
@Mixin(MultiPlayerGameMode.class)
abstract class MultiPlayerGameModeMixin {
    @Unique
    private float spacers$yRot, spacers$xRot;

    @Inject(method = "useItemOn", at = @At("HEAD"))
    private void spacers$shipLook(LocalPlayer player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {
        Pose pose = ClientShips.poseAt(hit.getLocation().x, hit.getLocation().z);
        if (pose == null) return;
        spacers$yRot = player.getYRot();
        spacers$xRot = player.getXRot();
        float[] look = pose.lookToLocal(spacers$yRot, spacers$xRot);
        player.setYRot(look[0]);
        player.setXRot(look[1]);
    }

    @Inject(method = "useItemOn", at = @At("RETURN"))
    private void spacers$worldLook(LocalPlayer player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {
        if (ClientShips.poseAt(hit.getLocation().x, hit.getLocation().z) == null) return;
        player.setYRot(spacers$yRot);
        player.setXRot(spacers$xRot);
    }
}
