package de.spacers.ship;

import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.LevelChunk;
import net.neoforged.neoforge.network.PacketDistributor;

/** Sends ship poses to the clients of a dimension and each ship's shipyard chunks to the players near the ship. */
public final class ShipSync {
    /** Shipyard chunks sent to each player (vanilla only tracks the chunks around the player); see {@code ChunkMapMixin}. */
    private static final Map<ServerPlayer, LongSet> TRACKED = new WeakHashMap<>();

    private ShipSync() {}

    public static void tick(ServerLevel level) {
        ShipyardData data = ShipyardData.get(level);
        data.tickSpin();
        if (data.changed) {
            data.changed = false;
            PacketDistributor.sendToPlayersInDimension(level, payload(data));
        }
        int range = level.getServer().getPlayerList().getViewDistance() * 16;
        for (ServerPlayer player : level.players()) updateChunks(level, data, player, range);
    }

    /** A player joined the level (login, dimension change, respawn): start from scratch. */
    public static void onJoin(ServerPlayer player) {
        TRACKED.remove(player);
        PacketDistributor.sendToPlayer(player, payload(ShipyardData.get(player.level())));
    }

    public static boolean isTracked(ServerPlayer player, int cx, int cz) {
        LongSet chunks = TRACKED.get(player);
        return chunks != null && chunks.contains(ChunkPos.pack(cx, cz));
    }

    private static ShipsPayload payload(ShipyardData data) {
        return new ShipsPayload(List.copyOf(data.ships.values()));
    }

    private static void updateChunks(ServerLevel level, ShipyardData data, ServerPlayer player, int range) {
        LongSet had = TRACKED.getOrDefault(player, LongSet.of());
        LongSet now = new LongOpenHashSet();
        for (Ship ship : data.all()) {
            int reach = Math.max(Math.max(ship.max().getX() - ship.anchor().getX(), ship.anchor().getX() - ship.min().getX()),
                    Math.max(ship.max().getZ() - ship.anchor().getZ(), ship.anchor().getZ() - ship.min().getZ()));
            double dx = player.getX() - ship.pose().x(), dz = player.getZ() - ship.pose().z();
            if (dx * dx + dz * dz > (double) (range + reach) * (range + reach)) continue;
            for (int cx = ship.min().getX() >> 4; cx <= ship.max().getX() >> 4; cx++)
                for (int cz = ship.min().getZ() >> 4; cz <= ship.max().getZ() >> 4; cz++) {
                    long pos = ChunkPos.pack(cx, cz);
                    if (had.contains(pos)) {
                        now.add(pos);
                        continue;
                    }
                    LevelChunk chunk = level.getChunkSource().getChunkNow(cx, cz);
                    if (chunk == null) continue; // not loaded yet, try next tick
                    player.connection.chunkSender.markChunkPendingToSend(chunk);
                    now.add(pos);
                }
        }
        for (long pos : had) if (!now.contains(pos)) player.connection.chunkSender.dropChunk(player, ChunkPos.unpack(pos));
        if (now.isEmpty()) TRACKED.remove(player);
        else TRACKED.put(player, now);
    }
}
