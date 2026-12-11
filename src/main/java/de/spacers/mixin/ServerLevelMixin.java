package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.Shipyard;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/**
 * Entities spawned on a ship (drops, experience) appear at the ship's place in the world, not in the shipyard; a block
 * change in the shipyard makes the ship's physics body be read again and may grow the ship.
 */
@Mixin(ServerLevel.class)
abstract class ServerLevelMixin {
    // shortcut: position only, velocity keeps its world direction; Teil 4 decides how entities live on ships
    @Inject(method = "addFreshEntity", at = @At("HEAD"))
    private void spacers$toWorld(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        Vec3 world = Shipyard.toWorld((ServerLevel) (Object) this, entity.getX(), entity.getY(), entity.getZ());
        if (world != null) entity.setPos(world);
    }

    // called by Level.markAndNotifyBlock for every block change that sticks, whatever the update flags
    @Inject(method = "updatePOIOnBlockStateChange", at = @At("HEAD"))
    private void spacers$shipChanged(BlockPos pos, BlockState oldState, BlockState newState, CallbackInfo ci) {
        Shipyard.blockChanged((ServerLevel) (Object) this, pos, newState);
    }
}
