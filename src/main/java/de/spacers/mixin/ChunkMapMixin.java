package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.ShipSync;
import de.spacers.ship.Shipyard;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.ChunkPos;

/** Shipyard chunks count as tracked by the players near their ship, so block updates in the yard reach them. */
@Mixin(ChunkMap.class)
abstract class ChunkMapMixin {
    @Inject(method = "isChunkTracked", at = @At("HEAD"), cancellable = true)
    private void spacers$yardTracked(ServerPlayer player, int cx, int cz, CallbackInfoReturnable<Boolean> cir) {
        if (Shipyard.isYardChunk(cx, cz))
            cir.setReturnValue(ShipSync.isTracked(player, cx, cz) && !player.connection.chunkSender.isPending(ChunkPos.pack(cx, cz)));
    }
}
