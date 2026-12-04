package de.spacers.mixin;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import de.spacers.ship.Shipyard;
import net.minecraft.network.protocol.Packet;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.players.PlayerList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Sounds and level events in the shipyard reach the players near the ship, not near the yard. */
@Mixin(PlayerList.class)
abstract class PlayerListMixin {
    @Shadow @Final private MinecraftServer server;

    @Shadow
    public abstract void broadcast(@Nullable Player except, double x, double y, double z, double range, ResourceKey<Level> dimension, Packet<?> packet);

    @Inject(method = "broadcast", at = @At("HEAD"), cancellable = true)
    private void spacers$fromShip(@Nullable Player except, double x, double y, double z, double range, ResourceKey<Level> dimension,
                                  Packet<?> packet, CallbackInfo ci) {
        ServerLevel level = server.getLevel(dimension);
        Vec3 world = level == null ? null : Shipyard.toWorld(level, x, y, z);
        if (world == null) return;
        broadcast(except, world.x, world.y, world.z, range, dimension, packet);
        ci.cancel();
    }
}
