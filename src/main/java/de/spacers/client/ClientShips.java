package de.spacers.client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.jspecify.annotations.Nullable;

import de.spacers.ship.Pose;
import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import de.spacers.ship.ShipsPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** The ships of the client's level as last sent by the server, with the poses of the last two ticks for smooth drawing. */
public final class ClientShips {
    static final class Entry {
        Ship ship;
        Pose prev, cur;
        boolean dirty = true;
        ShipRenderer.Mesh mesh = ShipRenderer.Mesh.EMPTY;
        /** Optical tilt (degrees, ship-local: pitch about x, roll about z) of the last two ticks; drawing only. */
        float pitch, roll, prevPitch, prevRoll;
        Vec3 lastDrift = Vec3.ZERO;

        /**
         * Leans the drawn ship into its horizontal acceleration, like a hovering craft (docs/ENTWURF.md 5: yaw plus
         * optical tilt). Collisions, clicks and riders do not tilt.
         */
        void tilt() {
            Vec3 a = ship.drift().subtract(lastDrift).scale(400).yRot((float) Math.toRadians(cur.yaw())); // m/s^2, ship-local
            lastDrift = ship.drift();
            prevPitch = pitch;
            prevRoll = roll;
            pitch += (Mth.clamp((float) a.z * TILT, -MAX_TILT, MAX_TILT) - pitch) * 0.2f;
            roll += (Mth.clamp((float) -a.x * TILT, -MAX_TILT, MAX_TILT) - roll) * 0.2f;
        }

        /** Pose between the last two client ticks. */
        Pose pose(float partialTick) {
            return new Pose(Mth.lerp(partialTick, prev.x(), cur.x()), Mth.lerp(partialTick, prev.y(), cur.y()),
                    Mth.lerp(partialTick, prev.z(), cur.z()), prev.yaw() + Mth.wrapDegrees(cur.yaw() - prev.yaw()) * partialTick);
        }
    }

    static final Map<Integer, Entry> SHIPS = new HashMap<>();
    /** Optical tilt per m/s^2 of acceleration and its limit, degrees. */
    private static final float TILT = 0.5f, MAX_TILT = 4;
    private static ClientLevel level;

    private ClientShips() {}

    static void receive(ShipsPayload payload, IPayloadContext context) {
        checkLevel();
        Map<Integer, Entry> old = new HashMap<>(SHIPS);
        SHIPS.clear();
        for (Ship ship : payload.ships()) {
            Entry e = old.get(ship.plot());
            if (e == null) {
                e = new Entry();
                e.prev = e.cur = ship.pose();
            } else if (!e.ship.min().equals(ship.min()) || !e.ship.max().equals(ship.max())) {
                e.dirty = true;
            }
            e.ship = ship;
            SHIPS.put(ship.plot(), e);
        }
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
            e.tilt();
            now.add(e.ship.withPose(e.cur));
            carry(Minecraft.getInstance().level, e);
        }
        Shipyard.clientShips = List.copyOf(now);
        animate(Minecraft.getInstance());
    }

    /**
     * Moves the own player and the other entities on the ship (their server positions arrive late and only move them
     * through interpolation, which vanilla shifts along with them) by the pose change of this tick. Jumps
     * ({@code Ship.isJump}) are left to the server, which teleports the player.
     */
    private static void carry(@Nullable ClientLevel level, Entry e) {
        if (level == null || e.prev.equals(e.cur) || Ship.isJump(e.prev, e.cur)) return;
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

    /** The ship carrying a point of the world (an entity's feet) this tick, if any. */
    static @Nullable Entry riding(Vec3 world) {
        for (Entry e : SHIPS.values()) if (e.ship.carries(e.ship.toYard(e.cur, world))) return e;
        return null;
    }

    /** Yaw of the ship holding shipyard position x, z, or 0 when it is not on a ship. */
    public static float yawAt(double x, double z) {
        Entry e = at(x, z);
        return e == null ? 0 : e.cur.yaw();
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
