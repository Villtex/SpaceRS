package de.spacers.mixin;

import java.util.Set;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import de.spacers.client.ClientShips;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.PositionPath;
import net.minecraft.world.entity.Relative;

/**
 * Positions from the server are on the ships as last received, a tick ahead of the poses the client draws and carries
 * in ({@link ClientShips#fromServer}): the own player put back by the server, other entities riding a ship.
 */
@Mixin(ClientPacketListener.class)
abstract class ClientPacketListenerMixin {
    @WrapOperation(method = {"handleMovePlayer", "handleTeleportEntity"}, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;setValuesFromPositionPacket(Lnet/minecraft/world/entity/PositionMoveRotation;Ljava/util/Set;Lnet/minecraft/world/entity/Entity;Z)Z"))
    private boolean spacers$teleportOnShip(PositionMoveRotation change, Set<Relative> relatives, Entity entity, boolean interpolate,
            Operation<Boolean> original) {
        boolean[] result = new boolean[1];
        ClientShips.fromServer(entity, () -> result[0] = original.call(change, relatives, entity, interpolate));
        return result[0];
    }

    @WrapOperation(method = {"handleMoveEntity", "handleEntityPositionSync"}, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/Entity;moveOrInterpolateTo(Lnet/minecraft/world/entity/PositionPath;FF)V"))
    private void spacers$moveOnShip(Entity entity, PositionPath path, float yRot, float xRot, Operation<Void> original) {
        PositionPath end = spacers$end(entity, path);
        ClientShips.fromServer(entity, () -> original.call(entity, end, yRot, xRot));
    }

    @WrapOperation(method = "handleMoveEntity", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/Entity;moveOrInterpolateTo(Lnet/minecraft/world/entity/PositionPath;)V"))
    private void spacers$moveOnShip(Entity entity, PositionPath path, Operation<Void> original) {
        PositionPath end = spacers$end(entity, path);
        ClientShips.fromServer(entity, () -> original.call(entity, end));
    }

    /**
     * The steps of a path (one per tick since the last packet) lie in older and older ship poses: on a ship only its end
     * counts, the ship's own motion moves the entity in between.
     */
    @Unique
    private static PositionPath spacers$end(Entity entity, PositionPath path) {
        return ClientShips.onShip(entity.position()) ? PositionPath.of(path.endPosition()) : path;
    }
}
