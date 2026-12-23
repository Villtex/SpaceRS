package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;

import de.spacers.life.JetpackItem;
import de.spacers.ship.Ship;
import de.spacers.ship.ShipSync;
import de.spacers.ship.Shipyard;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * A move packet from a player on a ship is placed where that spot of the ship is now ({@link ShipSync#ride}): the
 * client made it in older ship poses. Vanilla then checks it as on the ground (too quick, wrongly, collisions with ship
 * blocks through {@code EntityMixin}). A player standing on a ship is not floating: without this the server kicks them
 * for flying after four seconds.
 */
@Mixin(ServerGamePacketListenerImpl.class)
abstract class ServerGamePacketListenerImplMixin {
    @Unique
    private static final String MOVE = "Lnet/minecraft/server/network/ServerGamePacketListenerImpl;handlePlayerPositionChange(DDDFFZZ)V";

    @WrapOperation(method = "handleMovePlayer", at = @At(value = "INVOKE", target = MOVE))
    private void spacers$onShip(ServerGamePacketListenerImpl self, double x, double y, double z, float yRot, float xRot,
            boolean onGround, boolean horizontalCollision, Operation<Void> original, @Local(argsOnly = true) ServerboundMovePlayerPacket packet) {
        // a packet without a position stands for the server's own (in its poses already)
        if (packet.hasPosition()) spacers$ride(self, x, y, z, yRot, xRot, onGround, horizontalCollision, original);
        else original.call(self, x, y, z, yRot, xRot, onGround, horizontalCollision);
    }

    /** The client confirms a teleport with where it is, in its poses: after a dimension change it may be a while. */
    @WrapOperation(method = "handleAcceptTeleportPacket", at = @At(value = "INVOKE", target = MOVE))
    private void spacers$acceptOnShip(ServerGamePacketListenerImpl self, double x, double y, double z, float yRot, float xRot,
            boolean onGround, boolean horizontalCollision, Operation<Void> original) {
        spacers$ride(self, x, y, z, yRot, xRot, onGround, horizontalCollision, original);
    }

    @Unique
    private static void spacers$ride(ServerGamePacketListenerImpl self, double x, double y, double z, float yRot, float xRot,
            boolean onGround, boolean horizontalCollision, Operation<Void> original) {
        ShipSync.Ride ride = ShipSync.ride(self.player, new Vec3(x, y, z), yRot);
        if (ride != null) original.call(self, ride.pos().x, ride.pos().y, ride.pos().z, ride.yaw(), xRot, onGround, horizontalCollision);
        else original.call(self, x, y, z, yRot, xRot, onGround, horizontalCollision);
    }

    @Inject(method = "noBlocksAround", at = @At("RETURN"), cancellable = true)
    private void spacers$shipBlocks(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ()) return;
        if (entity instanceof Player p && JetpackItem.carries(p)) { // hovers over a little moon
            cir.setReturnValue(false);
            return;
        }
        AABB box = entity.getBoundingBox();
        for (Ship ship : Shipyard.ships(entity.level())) {
            // same area as vanilla, turned into the shipyard (inflated a little more, the box turns with the ship)
            AABB yard = AABB.ofSize(ship.toYard(ship.pose(), box.getCenter()), box.getXsize(), box.getYsize(), box.getZsize())
                    .inflate(0.0625).expandTowards(0, -0.55, 0);
            if (!ship.yardBox().intersects(yard)) continue;
            if (!entity.level().findBlocksIn(yard).filterState(BlockBehaviour.BlockStateBase::isAir).allMatched()) {
                cir.setReturnValue(false);
                return;
            }
        }
    }
}
