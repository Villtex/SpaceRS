package de.spacers.mixin;

import java.util.ArrayList;
import java.util.List;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.Shipyard;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.server.level.ChunkMap;
import net.minecraft.server.network.PlayerChunkSender;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.LevelChunk;

/**
 * Shipyard chunks go out first: vanilla sends the nearest chunks first, and the yard lies 27 million blocks away, so a
 * player logging in on a ship would hang in the air until the whole view distance has arrived.
 */
@Mixin(PlayerChunkSender.class)
abstract class PlayerChunkSenderMixin {
    @Shadow @Final private LongSet pendingChunks;

    @Inject(method = "collectChunksToSend", at = @At("HEAD"), cancellable = true)
    private void spacers$yardFirst(ChunkMap chunkMap, ChunkPos playerPos, CallbackInfoReturnable<List<LevelChunk>> cir) {
        List<LevelChunk> yard = new ArrayList<>();
        for (long pos : pendingChunks) {
            ChunkPos chunkPos = ChunkPos.unpack(pos);
            if (!Shipyard.isYardChunk(chunkPos.x(), chunkPos.z())) continue;
            LevelChunk chunk = chunkMap.getChunkToSend(pos);
            if (chunk != null) yard.add(chunk);
        }
        if (yard.isEmpty()) return;
        for (LevelChunk chunk : yard) pendingChunks.remove(chunk.getPos().pack());
        cir.setReturnValue(yard);
    }
}
