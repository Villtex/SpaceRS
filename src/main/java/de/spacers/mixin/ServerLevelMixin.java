package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.Shipyard;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/**
 * Entities spawned on a ship (drops, experience) appear at the ship's place in the world, not in the shipyard; block
 * cracks reach the players near the ship; a block change in the shipyard makes the ship's physics body be read again and may grow the ship; cable networks are searched again.
 */
@Mixin(ServerLevel.class)
abstract class ServerLevelMixin {
    // shortcut: position only, velocity keeps its world direction; Teil 4 decides how entities live on ships
    @Inject(method = "addFreshEntity", at = @At("HEAD"))
    private void spacers$toWorld(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        Vec3 world = Shipyard.toWorld((ServerLevel) (Object) this, entity.getX(), entity.getY(), entity.getZ());
        if (world != null) entity.setPos(world);
    }

    // vanilla sends cracks to players within 32 blocks of the yard position: measure from the ship's place instead
    @Inject(method = "destroyBlockProgress", at = @At("HEAD"), cancellable = true)
    private void spacers$crackOnShip(int breakerId, BlockPos pos, int progress, CallbackInfo ci) {
        ServerLevel level = (ServerLevel) (Object) this;
        Vec3 world = Shipyard.toWorld(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5);
        if (world == null) return;
        for (ServerPlayer player : level.players())
            if (player.getId() != breakerId && player.distanceToSqr(world) < 1024)
                player.connection.send(new ClientboundBlockDestructionPacket(breakerId, pos, progress));
        ci.cancel();
    }

    // called by Level.markAndNotifyBlock for every block change that sticks, whatever the update flags
    @Inject(method = "updatePOIOnBlockStateChange", at = @At("HEAD"))
    private void spacers$shipChanged(BlockPos pos, BlockState oldState, BlockState newState, CallbackInfo ci) {
        Shipyard.blockChanged((ServerLevel) (Object) this, pos, newState);
        de.spacers.power.CableBlock.changed((ServerLevel) (Object) this, oldState, newState);
    }
}
