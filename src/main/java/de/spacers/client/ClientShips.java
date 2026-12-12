package de.spacers.client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.joml.Quaterniond;
import org.jspecify.annotations.Nullable;

import de.spacers.ship.Pose;
import net.minecraft.world.entity.PositionPath;
import net.minecraft.world.entity.PositionStep;
import de.spacers.ship.RidePayload;
import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import de.spacers.ship.ShipsPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** The ships of the client's level as last sent by the server, with the poses of the last two ticks for smooth drawing. */
public final class ClientShips {
    static final class Entry {
        Ship ship;
        Pose prev, cur;
        /**
         * Numbers of the payloads {@link #prev} and {@link #cur} came in, about one a tick while the ship moves: the client
         * may skip ticks (loading a level), which is no jump.
         */
        long prevTick, curTick;
        /** Poses received, newest first, one a server tick while the ship moves: the steps of an entity's path lie in them. */
        final List<Pose> sent = new ArrayList<>();
        boolean dirty = true;
        ShipRenderer.Mesh mesh = ShipRenderer.Mesh.EMPTY;
        /** Game time {@code mesh.worldLight} was taken at. */
        long litAt = Long.MIN_VALUE;
        /** Pose between the last two client ticks. */
        Pose pose(float partialTick) {
            return new Pose(Mth.lerp(partialTick, prev.x(), cur.x()), Mth.lerp(partialTick, prev.y(), cur.y()),
                    Mth.lerp(partialTick, prev.z(), cur.z()), prev.rot().slerp(cur.rot(), partialTick, new Quaterniond()));
        }
    }

    static final Map<Integer, Entry> SHIPS = new HashMap<>();
    /** Ticks of poses kept for paths (vanilla sends a mob's steps every few ticks). */
    private static final int KEPT_POSES = 20;
    private static ClientLevel level;
    /** Number of the newest poses received, and the one the server was last told ({@code RidePayload}). */
    private static long received, told = Long.MIN_VALUE;

    private ClientShips() {}

    static void receive(ShipsPayload payload, IPayloadContext context) {
        checkLevel();
        received = payload.stamp();
        Map<Integer, Entry> old = new HashMap<>(SHIPS);
        SHIPS.clear();
        for (Ship ship : payload.ships()) {
            Entry e = old.get(ship.plot());
            if (e == null) {
                e = new Entry();
                e.prev = e.cur = ship.pose();
                e.prevTick = e.curTick = received;
            } else if (!e.ship.min().equals(ship.min()) || !e.ship.max().equals(ship.max())) {
                e.dirty = true;
            }
            e.ship = ship;
            e.sent.addFirst(ship.pose());
            if (e.sent.size() > KEPT_POSES) e.sent.removeLast();
            SHIPS.put(ship.plot(), e);
        }
        // a new ship collides at once: a player put on it (dimension change, login) must not fall into it before the tick
        List<Ship> now = new ArrayList<>(SHIPS.size());
        for (Entry e : SHIPS.values()) now.add(e.ship.withPose(e.cur));
        Shipyard.clientShips = List.copyOf(now);
    }

    /**
     * After the client tick: take the newest poses and move the own player along with the ship it rides. Done after the
     * player's tick so its old position stays in the old pose and the frames between ticks turn both together.
     */
    static void tick() {
        checkLevel();
        List<Ship> now = new ArrayList<>(SHIPS.size());
        for (Entry e : SHIPS.values()) {
            e.prev = e.cur;
            e.cur = e.ship.pose();
            e.prevTick = e.curTick;
            e.curTick = received;
            now.add(e.ship.withPose(e.cur));
            carry(Minecraft.getInstance().level, e);
            Player player = Minecraft.getInstance().player;
            if (player != null && !player.isPassenger() && !player.isSpectator()) e.ship.pushOut(player, e.prev, e.cur);
        }
        Shipyard.clientShips = List.copyOf(now);
        // the player's next move packets are made in these poses
        if (told != received && Minecraft.getInstance().getConnection() != null) {
            told = received;
            ClientPacketDistributor.sendToServer(new RidePayload(received));
        }
        animate(Minecraft.getInstance());
    }

    /**
     * Takes a position from the server ({@code apply}): it is on the ships as last received, while this tick's poses may
     * still be older (they move on after the tick, and carry everything along once more). So the entity goes to the
     * newest poses, takes the position there (vanilla shifts an interpolation target along with the entity) and comes
     * back with it: a spot on a ship on the server is the same spot here.
     */
    public static void fromServer(Entity entity, Runnable apply) {
        for (Entry e : SHIPS.values()) if (!e.cur.equals(e.ship.pose())) e.ship.carry(entity, e.cur, e.ship.pose());
        apply.run();
        for (Entry e : SHIPS.values()) if (!e.cur.equals(e.ship.pose())) e.ship.carry(entity, e.ship.pose(), e.cur);
    }

    /**
     * Moves the own player and the other entities on the ship (their server positions arrive late and only move them
     * through interpolation, which vanilla shifts along with them) by the pose change of this tick. Jumps
     * ({@code Ship.isJump}) are left to the server, which teleports the player.
     */
    private static void carry(@Nullable ClientLevel level, Entry e) {
        if (level == null || e.prev.equals(e.cur) || e.ship.isJump(e.prev, e.cur, Math.max(1, e.curTick - e.prevTick))) return;
        for (Entity entity : level.getEntities((Entity) null, e.ship.rideArea(e.prev), entity -> !entity.isPassenger()))
            e.ship.carry(entity, e.prev, e.cur);
    }

    /**
     * Vanilla animates random blocks around the player only (torch flames, smoke, dripping): do the same around the
     * player's spot on each nearby ship. The particles land in the yard and {@code ParticleMixin} moves them to the ship.
     */
    private static void animate(Minecraft mc) {
        if (mc.level == null || mc.player == null || mc.isPaused()) return;
        for (Entry e : SHIPS.values()) {
            Vec3 p = e.ship.toYard(e.cur, mc.player.position());
            if (!AABB.encapsulatingFullBlocks(e.ship.min(), e.ship.max()).inflate(32).contains(p)) continue;
            mc.level.animateTick(Mth.floor(p.x), Mth.floor(p.y), Mth.floor(p.z));
        }
    }

    private static void checkLevel() {
        if (level == Minecraft.getInstance().level) return;
        SHIPS.clear();
        Shipyard.clientShips = List.of();
        told = Long.MIN_VALUE;
        level = Minecraft.getInstance().level;
    }

    /** A shipyard section changed (blocks, light, chunk arrived or left): rebuild the meshes of ships next to it. */
    public static void markDirty(int sectionX, int sectionZ) {
        for (Entry e : SHIPS.values()) {
            Ship s = e.ship;
            if (sectionX >= (s.min().getX() >> 4) - 1 && sectionX <= (s.max().getX() >> 4) + 1
                    && sectionZ >= (s.min().getZ() >> 4) - 1 && sectionZ <= (s.max().getZ() >> 4) + 1) e.dirty = true;
        }
    }

    /**
     * A path from the server: each step lies on the ships as they were in its tick ({@code back} ticks before the
     * newest poses). A step on a ship goes to the same spot in the newest poses, where {@link #fromServer} takes it.
     */
    public static PositionPath fromServer(PositionPath path) {
        if (!(path instanceof PositionPath.Stepped stepped)) return path;
        List<PositionStep> steps = new ArrayList<>(stepped.steps());
        int back = 0;
        for (int i = steps.size() - 1; i >= 0; i--) {
            PositionStep step = steps.get(i);
            steps.set(i, new PositionStep(toNewest(step.position(), back), step.tickOffset()));
            back += step.tickOffset();
        }
        return PositionPath.stepped(steps);
    }

    private static Vec3 toNewest(Vec3 world, int back) {
        for (Entry e : SHIPS.values()) {
            Pose then = e.sent.get(Math.min(back, e.sent.size() - 1));
            Vec3 yard = e.ship.toYard(then, world);
            if (e.ship.carries(yard)) return e.ship.toWorld(e.ship.pose(), yard);
        }
        return world;
    }

    /** The ship carrying a point of the world (an entity's feet) this tick, if any. */
    static @Nullable Entry riding(Vec3 world) {
        for (Entry e : SHIPS.values()) if (e.ship.carries(e.ship.toYard(e.cur, world))) return e;
        return null;
    }

    /** Pose of the ship holding shipyard position x, z, or {@code null} when it is not on a ship. */
    public static @Nullable Pose poseAt(double x, double z) {
        Entry e = at(x, z);
        return e == null ? null : e.cur;
    }

    static @Nullable Entry at(double x, double z) {
        return Shipyard.isYardChunk(Mth.floor(x) >> 4, Mth.floor(z) >> 4) ? SHIPS.get(Shipyard.plotOf(x)) : null;
    }

    /** World position of a shipyard point (sounds, particles); {@code null} if it is not on a ship. */
    public static @Nullable Vec3 toWorld(double x, double y, double z) {
        Entry e = at(x, z);
        return e == null ? null : e.ship.toWorld(e.cur, new Vec3(x, y, z));
    }

    /**
     * After vanilla picked what the crosshair is on: cast the same ray through every ship (in shipyard coordinates) and
     * take a ship block if it is closer. The hit stays in shipyard coordinates, so breaking, placing and using send the
     * real block position to the server.
     */
    public static void pick(Minecraft mc, float partialTick) {
        Entity cam = mc.getCameraEntity();
        if (cam == null || mc.player == null || mc.level == null || SHIPS.isEmpty()) return;
        Vec3 from = cam.getEyePosition(partialTick);
        Vec3 to = from.add(cam.getViewVector(partialTick).scale(mc.player.blockInteractionRange()));
        double best = mc.hitResult == null || mc.hitResult.getType() == HitResult.Type.MISS ? Double.MAX_VALUE
                : mc.hitResult.getLocation().distanceToSqr(from);
        for (Entry e : SHIPS.values()) {
            Pose pose = e.pose(partialTick);
            Vec3 a = e.ship.toYard(pose, from);
            BlockHitResult hit = mc.level.clip(new ClipContext(a, e.ship.toYard(pose, to), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, cam));
            if (hit.getType() == HitResult.Type.MISS || hit.getLocation().distanceToSqr(a) >= best) continue;
            best = hit.getLocation().distanceToSqr(a);
            mc.hitResult = hit;
            mc.crosshairPickEntity = null;
        }
    }
}
