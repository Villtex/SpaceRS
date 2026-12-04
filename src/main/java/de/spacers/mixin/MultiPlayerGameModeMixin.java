package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.client.ClientShips;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.phys.BlockHitResult;

/** Client half of {@code ServerPlayerGameModeMixin}: the predicted placement faces the same way as the server's. */
@Mixin(MultiPlayerGameMode.class)
abstract class MultiPlayerGameModeMixin {
    @Inject(method = "useItemOn", at = @At("HEAD"))
    private void spacers$shipLook(LocalPlayer player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {
        player.setYRot(player.getYRot() - ClientShips.yawAt(hit.getLocation().x, hit.getLocation().z));
    }

    @Inject(method = "useItemOn", at = @At("RETURN"))
    private void spacers$worldLook(LocalPlayer player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {
        player.setYRot(player.getYRot() + ClientShips.yawAt(hit.getLocation().x, hit.getLocation().z));
    }
}
