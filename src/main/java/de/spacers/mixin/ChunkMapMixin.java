package de.spacers.mixin;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.CelestialBody;
import de.spacers.ship.ShipSync;
import de.spacers.ship.Shipyard;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;

/**
 * Shipyard chunks count as tracked by the players near their ship, so block updates in the yard reach them. Empty
 * chunks of system space are not saved (docs/ENTWURF.md 6.5): ships flying through would fill the region files.
 */
@Mixin(ChunkMap.class)
abstract class ChunkMapMixin {
    @Shadow @Final private ServerLevel level;

    @Inject(method = "isChunkTracked", at = @At("HEAD"), cancellable = true)
    private void spacers$yardTracked(ServerPlayer player, int cx, int cz, CallbackInfoReturnable<Boolean> cir) {
        if (Shipyard.isYardChunk(cx, cz))
            cir.setReturnValue(ShipSync.isTracked(player, cx, cz) && !player.connection.chunkSender.isPending(ChunkPos.pack(cx, cz)));
    }

    // shortcut: a chunk emptied by hand keeps its last saved blocks; the yard is left out for that reason. Track
    // "was saved before" when space gets breakable blocks outside ships (asteroids, Teil 12).
    @Inject(method = "save(Lnet/minecraft/world/level/chunk/ChunkAccess;)Z", at = @At("HEAD"), cancellable = true)
    private void spacers$skipEmptySpace(ChunkAccess chunk, CallbackInfoReturnable<Boolean> cir) {
        if (level.dimension() != CelestialBody.SYSTEM || Shipyard.isYardChunk(chunk.getPos().x(), chunk.getPos().z())
                || !chunk.getBlockEntitiesPos().isEmpty()) return;
        for (LevelChunkSection section : chunk.getSections()) if (!section.hasOnlyAir()) return;
        cir.setReturnValue(false);
    }
}
