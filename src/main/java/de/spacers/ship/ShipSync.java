package de.spacers.ship;

import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import org.joml.Quaterniond;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import org.joml.Quaterniond;

import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.LevelChunk;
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
        if (level.tickRateManager().runsNormally()) data.tickMotion(level); // stands still under /tick freeze, like entities
        for (Ship ship : data.all()) {
            Pose last = data.lastPoses.put(ship.plot(), ship.pose());
            if (last != null && !last.equals(ship.pose())) carry(level, ship, last);
        }
        Reentry.tick(level, data);
        Space.tick(level, data);
        data.lastPoses.keySet().removeIf(id -> data.get(id) == null);
        data.fuelOwed.keySet().removeIf(id -> data.get(id) == null);
        data.controls.forEach((id, c) -> {
            Ship ship = data.get(id);
            if (ship == null) return;
            ShipPhysics.Body body = data.body(level, ship);
            double lift = body.thrust()[Direction.UP.ordinal()], weight = ShipPhysics.wet(level, ship, body).mass() * ShipPhysics.gravity(level);
            PacketDistributor.sendToPlayer(c.pilot(), new PilotPayload(ShipPhysics.fuel(level, body),
                    ShipPhysics.capacity(level, body), weight > 0 ? (float) (lift / weight) : Float.POSITIVE_INFINITY,
                    ShipPhysics.travelling(level, ship), ShipPhysics.target(level, body), ShipPhysics.jumpEnergy(level, body)));
        });
        data.controls.clear();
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
        boolean jump = ship.isJump(last, ship.pose());
        for (Entity e : level.getEntities((Entity) null, ship.rideArea(last), e -> !e.isPassenger())) {
            if (!(e instanceof ServerPlayer player)) {
                ship.carry(e, last, ship.pose());
                continue;
            }
            Vec3 yard = ship.toYard(last, player.position());
            if (!jump || !ship.carries(yard)) continue;
            Vec3 to = ship.toWorld(ship.pose(), yard);
            player.connection.teleport(to.x, to.y, to.z, player.getYRot() + Pose.yawChange(Ship.turn(last, ship.pose()), player.getYRot()),
                    player.getXRot());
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
            tag.putFloat("yaw", player.getYRot() + Pose.yawChange(new Quaterniond(ship.pose().rot()).conjugate(), player.getYRot()));
            if (player.getVehicle() instanceof Seat seat && seat.cockpit() != null) tag.store("seat", BlockPos.CODEC, seat.cockpit());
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
        float yaw = tag.getFloatOr("yaw", 0);
        player.connection.teleport(to.x, to.y, to.z, yaw + Pose.yawChange(ship.pose().rot(), yaw), player.getXRot());
        // the pilot sits at the controls again (vanilla's saved seat has no cockpit and leaves at once)
        BlockPos seat = tag.read("seat", BlockPos.CODEC).orElse(null);
        if (seat != null && player.level() instanceof ServerLevel level && level.getBlockState(seat).getBlock() instanceof CockpitBlock)
            Seat.sitDown(level, seat, level.getBlockState(seat).getValue(CockpitBlock.FACING), player);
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
