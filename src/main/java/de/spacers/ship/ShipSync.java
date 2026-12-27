package de.spacers.ship;

import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import org.joml.Quaterniond;
import org.jspecify.annotations.Nullable;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;

import it.unimi.dsi.fastutil.longs.LongSet;
import de.spacers.mixin.ServerGamePacketListenerAccessor;
import de.spacers.platform.Net;
import de.spacers.platform.Platform;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;

/** Sends ship poses to the clients of a dimension and each ship's shipyard chunks to the players near the ship. */
public final class ShipSync {
    /** Shipyard chunks sent to each player (vanilla only tracks the chunks around the player); see {@code ChunkMapMixin}. */
    private static final Map<ServerPlayer, LongSet> TRACKED = new WeakHashMap<>();
    /** Number of the sent ship poses each player's client makes its move packets in ({@link RidePayload}). */
    private static final Map<ServerPlayer, Long> STAMPS = new WeakHashMap<>();
    /** Sent poses kept for {@link #STAMPS} (one per tick while a ship moves): a client lagging more moves unchanged. */
    private static final int KEPT_SENDS = 100;
    /** Numbers sent so far, in all dimensions: a late stamp from the dimension a player left is found nowhere. */
    private static long sends;
    /** Player data key: ship and shipyard position the player logged out on. */
    private static final String ON_SHIP = "spacers:on_ship";

    private ShipSync() {}

    public static void tick(ServerLevel level) {
        ShipyardData data = ShipyardData.get(level);
        GhostShip.tick(level, data);
        CampShip.tick(level, data);
        if (level.tickRateManager().runsNormally()) data.tickMotion(level); // stands still under /tick freeze, like entities
        for (Ship ship : data.all()) {
            Pose last = data.lastPoses.put(ship.plot(), ship.pose());
            if (last != null && !last.equals(ship.pose())) carry(level, ship, last);
            // every tick, not only on moving: a jump may leave mobs in the deck; players push themselves out (client)
            for (Entity e : level.getEntities((Entity) null, ship.rideArea(ship.pose()),
                    e -> !e.isPassenger() && !(e instanceof ServerPlayer) && !(e instanceof net.minecraft.world.entity.projectile.Projectile)))
                ship.pushOut(e, last != null ? last : ship.pose(), ship.pose());
        }
        Reentry.tick(level, data);
        JupiterHazards.tick(level, data);
        UranusHazards.tick(level, data);
        Rivets.tick(level, data);
        RingHazards.tick(level, data);
        GasScoop.tick(level, data);
        Space.tick(level, data);
        data.lastPoses.keySet().removeIf(id -> data.get(id) == null);
        data.fuelOwed.keySet().removeIf(id -> data.get(id) == null);
        data.controls.forEach((id, c) -> {
            Ship ship = data.get(id);
            if (ship == null) return;
            ShipPhysics.Body body = data.body(level, ship);
            double lift = body.thrust()[Direction.UP.ordinal()], weight = ShipPhysics.wet(level, ship, body).mass() * ShipPhysics.gravity(level);
            Net.send(c.pilot(), new PilotPayload(ShipPhysics.fuel(level, body),
                    ShipPhysics.capacity(level, body), weight > 0 ? (float) (lift / weight) : Float.POSITIVE_INFINITY,
                    ShipPhysics.travelling(level, ship), ShipPhysics.target(level, body), ShipPhysics.jumpEnergy(level, body), !body.navs().isEmpty()));
        });
        data.controls.clear();
        if (data.changed) {
            data.changed = false;
            Net.sendAll(level, payload(data));
        }
        int range = level.getServer().getPlayerList().getViewDistance() * 16;
        for (ServerPlayer player : List.copyOf(level.players())) {
            leaveYard(level, player);
            updateChunks(level, data, player, range);
        }
    }

    /**
     * Nobody stands in the shipyard (a teleport there by command, or out of an old save): its blocks are drawn on the
     * ships, not where they are. A player there goes to the same spot of the ship in the world, or to the spawn point.
     */
    private static void leaveYard(ServerLevel level, ServerPlayer player) {
        if (!Shipyard.isYardChunk(player.chunkPosition().x(), player.chunkPosition().z())) return;
        Ship ship = Shipyard.shipAt(level, player.getX(), player.getZ());
        if (ship != null) {
            Vec3 to = ship.toWorld(ship.pose(), player.position());
            player.teleportTo(to.x, to.y, to.z);
            return;
        }
        // the spawn point is the overworld's in every level (system space has no ground there)
        ServerLevel overworld = level.getServer().overworld();
        Vec3 to = Vec3.atBottomCenterOf(overworld.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, overworld.getRespawnData().pos()));
        player.teleport(new TeleportTransition(overworld, to, Vec3.ZERO, player.getYRot(), player.getXRot(), TeleportTransition.DO_NOTHING));
    }

    /** A player joined the level (login, dimension change, respawn): start from scratch. */
    public static void onJoin(ServerPlayer player) {
        TRACKED.remove(player);
        ShipsPayload payload = payload(ShipyardData.get(player.level()));
        Net.send(player, payload);
        // the client was just put here in these poses (on a ship after a dimension change or login)
        STAMPS.put(player, payload.stamp());
    }

    static void stamp(ServerPlayer player, long stamp) {
        // one from the dimension the player just left would undo the one set on joining
        if (ShipyardData.get(player.level()).sentPoses.containsKey(stamp)) STAMPS.put(player, stamp);
    }

    /** A move packet's position and yaw, moved to the same spot on the ship where it is now. */
    public record Ride(Vec3 pos, float yaw) {}

    /**
     * Where a player's move packet ({@code pos}, {@code yaw}) is on the server: the client made it in older ship poses
     * (by the latency), so a spot on a ship is moved to where that spot is now. {@code null} if it is on no ship, or the
     * client's poses are unknown (then the packet stands as it is).
     */
    public static @Nullable Ride ride(ServerPlayer player, Vec3 pos, float yaw) {
        Long stamp = STAMPS.get(player);
        ShipyardData data = ShipyardData.get(player.level());
        Map<Integer, Pose> sent = stamp == null ? null : data.sentPoses.get(stamp);
        if (sent == null) return null;
        for (Map.Entry<Integer, Pose> e : sent.entrySet()) {
            Ship ship = data.get(e.getKey());
            if (ship == null) continue;
            Vec3 yard = ship.toYard(e.getValue(), pos);
            if (!ship.carries(yard)) continue;
            return new Ride(ship.toWorld(ship.pose(), yard), yaw + Pose.yawChange(Ship.turn(e.getValue(), ship.pose()), yaw));
        }
        return null;
    }

    /**
     * Moves the entities riding a ship from where the ship was last tick to where it is now. Clients move their player
     * the same way ({@code ClientShips}), except on jumps, where the server teleports them.
     */
    private static void carry(ServerLevel level, Ship ship, Pose last) {
        boolean jump = ship.isJump(last, ship.pose(), 1);
        for (Entity e : level.getEntities((Entity) null, ship.rideArea(last), e -> !e.isPassenger())) {
            if (!(e instanceof ServerPlayer player) || !jump) {
                ship.carry(e, last, ship.pose());
                // a client that has not confirmed a teleport yet (still loading after a dimension change) is put there
                // on confirming: that spot rides along too
                if (e instanceof ServerPlayer player && player.connection instanceof ServerGamePacketListenerAccessor c
                        && c.spacers$awaiting() != null) {
                    Vec3 yard = ship.toYard(last, c.spacers$awaiting());
                    if (ship.carries(yard)) c.spacers$setAwaiting(ship.toWorld(ship.pose(), yard));
                }
                continue;
            }
            Vec3 yard = ship.toYard(last, player.position());
            if (!ship.carries(yard)) continue;
            Vec3 to = ship.toWorld(ship.pose(), yard);
            player.connection.teleport(to.x, to.y, to.z, player.getYRot() + Pose.yawChange(Ship.turn(last, ship.pose()), player.getYRot()),
                    player.getXRot());
        }
    }

    /** Logging out on a ship: remember the spot on the ship, so the player comes back there wherever the ship is then. */
    public static void onLogout(ServerPlayer player) {
        if (Platform.get().savedData(player).contains(ON_SHIP)) return; // done already: a stopping Fabric server may report it twice
        for (Ship ship : ShipyardData.get(player.level()).all()) {
            Vec3 yard = ship.toYard(ship.pose(), player.position());
            if (!ship.carries(yard)) continue;
            CompoundTag tag = new CompoundTag();
            tag.putInt("ship", ship.plot());
            tag.store("pos", Vec3.CODEC, yard);
            tag.putFloat("yaw", player.getYRot() + Pose.yawChange(new Quaterniond(ship.pose().rot()).conjugate(), player.getYRot()));
            if (player.getVehicle() instanceof Seat seat && seat.cockpit() != null) {
                tag.store("seat", BlockPos.CODEC, seat.cockpit());
                seat.discard(); // or vanilla saves it with the player and puts them back on it after onLogin
            }
            Platform.get().savedData(player).put(ON_SHIP, tag);
            return;
        }
    }

    public static void onLogin(ServerPlayer player) {
        CompoundTag tag = Platform.get().savedData(player).getCompoundOrEmpty(ON_SHIP);
        Platform.get().savedData(player).remove(ON_SHIP);
        Ship ship = ShipyardData.get(player.level()).get(tag.getIntOr("ship", -1));
        Vec3 yard = tag.read("pos", Vec3.CODEC).orElse(null);
        if (ship == null || yard == null) return;
        Vec3 to = ship.toWorld(ship.pose(), yard);
        float yaw = tag.getFloatOr("yaw", 0);
        player.connection.teleport(to.x, to.y, to.z, yaw + Pose.yawChange(ship.pose().rot(), yaw), player.getXRot());
        // the pilot sits at the controls again
        BlockPos seat = tag.read("seat", BlockPos.CODEC).orElse(null);
        if (seat != null && player.level() instanceof ServerLevel level && level.getBlockState(seat).getBlock() instanceof CockpitBlock)
            Seat.sitDown(level, seat, level.getBlockState(seat).getValue(CockpitBlock.FACING), player);
    }

    public static boolean isTracked(ServerPlayer player, int cx, int cz) {
        LongSet chunks = TRACKED.get(player);
        return chunks != null && chunks.contains(ChunkPos.pack(cx, cz));
    }

    private static ShipsPayload payload(ShipyardData data) {
        Map<Integer, Pose> poses = new java.util.HashMap<>();
        for (Ship ship : data.all()) poses.put(ship.plot(), ship.pose());
        long stamp = ++sends;
        data.sentPoses.put(stamp, poses);
        if (data.sentPoses.size() > KEPT_SENDS) data.sentPoses.pollFirstEntry();
        return new ShipsPayload(stamp, List.copyOf(data.ships.values()));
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
