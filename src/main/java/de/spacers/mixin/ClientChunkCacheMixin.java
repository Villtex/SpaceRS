package de.spacers.mixin;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.client.ClientShips;
import de.spacers.ship.Shipyard;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundLevelChunkPacketData;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.status.ChunkStatus;

/**
 * Shipyard chunks are far from the player, outside the vanilla storage ring around the view centre: keep them in a
 * map of their own. Vanilla section rendering never sees them; {@code ShipRenderer} draws them at the ship's pose.
 */
@Mixin(ClientChunkCache.class)
abstract class ClientChunkCacheMixin {
    @Shadow @Final private ClientLevel level;
    @Shadow @Final private LevelChunk emptyChunk;
    @Unique private final Map<Long, LevelChunk> spacers$yard = new ConcurrentHashMap<>();

    @Inject(method = "replaceWithPacketData", at = @At("HEAD"), cancellable = true)
    private void spacers$replace(int x, int z, ClientboundLevelChunkPacketData data, CallbackInfoReturnable<LevelChunk> cir) {
        if (!Shipyard.isYardChunk(x, z)) return;
        ChunkPos pos = new ChunkPos(x, z);
        LevelChunk chunk = spacers$yard.computeIfAbsent(pos.pack(), k -> new LevelChunk(level, pos));
        chunk.replaceWithPacketData(x, z, data);
        level.onChunkLoaded(pos);
        ClientShips.markDirty(x, z);
        cir.setReturnValue(chunk);
    }

    @Inject(method = "getChunk(IILnet/minecraft/world/level/chunk/status/ChunkStatus;Z)Lnet/minecraft/world/level/chunk/LevelChunk;", at = @At("HEAD"), cancellable = true)
    private void spacers$get(int x, int z, ChunkStatus status, boolean load, CallbackInfoReturnable<LevelChunk> cir) {
        if (!Shipyard.isYardChunk(x, z)) return;
        LevelChunk chunk = spacers$yard.get(ChunkPos.pack(x, z));
        cir.setReturnValue(chunk != null ? chunk : load ? emptyChunk : null);
    }

    @Inject(method = "drop", at = @At("HEAD"), cancellable = true)
    private void spacers$drop(ChunkPos pos, CallbackInfo ci) {
        if (!Shipyard.isYardChunk(pos.x(), pos.z())) return;
        LevelChunk chunk = spacers$yard.remove(pos.pack());
        if (chunk != null) level.unload(chunk);
        ClientShips.markDirty(pos.x(), pos.z());
        ci.cancel();
    }
}
