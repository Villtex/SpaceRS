package de.spacers.ship;

import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

/** Sends ship poses to the clients of a dimension and each ship's shipyard chunks to the players near the ship. */
public final class ShipSync {
    /** Shipyard chunks sent to each player (vanilla only tracks the chunks around the player); see {@code ChunkMapMixin}. */
    private static final Map<ServerPlayer, LongSet> TRACKED = new WeakHashMap<>();
    /** Player data key: ship and shipyard position the player logged out on. */
    private static final String ON_SHIP = "spacers:on_ship";

    private ShipSync() {}

    public static void tick(ServerLevel level) {
        ShipyardData data = ShipyardData.get(level);
        data.tickMotion();
        for (Ship ship : data.all()) {
            Pose last = data.lastPoses.put(ship.plot(), ship.pose());
            if (last != null && !last.equals(ship.pose())) carry(level, ship, last);
        }
        data.lastPoses.keySet().removeIf(id -> data.get(id) == null);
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

    /**
     * Moves the entities riding a ship from where the ship was last tick to where it is now. Players move themselves on
     * their clients (the server only checks their moves), except on jumps, where the server teleports them.
     */
    private static void carry(ServerLevel level, Ship ship, Pose last) {
        boolean jump = Ship.isJump(last, ship.pose());
        float turn = ship.pose().yaw() - last.yaw();
        int r = ship.reach() + 2;
        AABB box = ship.yardBox();
        AABB area = new AABB(last.x() - r, last.y() + box.minY - ship.anchor().getY() - 1, last.z() - r,
                last.x() + r, last.y() + box.maxY - ship.anchor().getY() + 4, last.z() + r);
        for (Entity e : level.getEntities((Entity) null, area, e -> !e.isPassenger() && (jump || !(e instanceof Player)))) {
            Vec3 yard = ship.toYard(last, e.position());
            if (!ship.carries(yard)) continue;
            Vec3 to = ship.toWorld(ship.pose(), yard);
            if (e instanceof ServerPlayer player) {
                player.connection.teleport(to.x, to.y, to.z, player.getYRot() + turn, player.getXRot());
                continue;
            }
            e.setPos(to);
            e.setYRot(e.getYRot() + turn);
            e.setYHeadRot(e.getYHeadRot() + turn);
            e.setDeltaMovement(e.getDeltaMovement().yRot((float) Math.toRadians(-turn)));
        }
    }

    /** Logging out on a ship: remember the spot on the ship, so the player comes back there wherever the ship is then. */
    public static void onLogout(ServerPlayer player) {
        for (Ship ship : ShipyardData.get(player.level()).all()) {
            Vec3 yard = ship.toYard(ship.pose(), player.position());
            if (!ship.carries(yard)) continue;
            CompoundTag tag = new CompoundTag();
            tag.putInt("ship", ship.plot());
            tag.store("pos", Vec3.CODEC, yard);
            tag.putFloat("yaw", player.getYRot() - ship.pose().yaw());
            player.getPersistentData().put(ON_SHIP, tag);
            return;
        }
        player.getPersistentData().remove(ON_SHIP);
    }

    public static void onLogin(ServerPlayer player) {
        CompoundTag tag = player.getPersistentData().getCompoundOrEmpty(ON_SHIP);
        player.getPersistentData().remove(ON_SHIP);
        Ship ship = ShipyardData.get(player.level()).get(tag.getIntOr("ship", -1));
        Vec3 yard = tag.read("pos", Vec3.CODEC).orElse(null);
        if (ship == null || yard == null) return;
        Vec3 to = ship.toWorld(ship.pose(), yard);
        player.connection.teleport(to.x, to.y, to.z, tag.getFloatOr("yaw", 0) + ship.pose().yaw(), player.getXRot());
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
            int reach = ship.reach();
            double dx = player.getX() - ship.pose().x(), dz = player.getZ() - ship.pose().z();
            if (dx * dx + dz * dz > (double) (range + reach) * (range + reach)) continue;
            for (int cx = ship.minChunk().x(); cx <= ship.maxChunk().x(); cx++)
                for (int cz = ship.minChunk().z(); cz <= ship.maxChunk().z(); cz++) {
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
