package de.spacers.client;

import java.util.HashMap;
import java.util.Map;

import de.spacers.ship.Pose;
import de.spacers.ship.Ship;
import de.spacers.ship.ShipsPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** The ships of the client's level as last sent by the server, with the poses of the last two ticks for smooth drawing. */
public final class ClientShips {
    static final class Entry {
        Ship ship;
        Pose prev, cur;
        boolean dirty = true;
        ShipRenderer.Mesh mesh = ShipRenderer.Mesh.EMPTY;

        /** Pose between the last two client ticks. */
        Pose pose(float partialTick) {
            return new Pose(Mth.lerp(partialTick, prev.x(), cur.x()), Mth.lerp(partialTick, prev.y(), cur.y()),
                    Mth.lerp(partialTick, prev.z(), cur.z()), prev.yaw() + Mth.wrapDegrees(cur.yaw() - prev.yaw()) * partialTick);
        }
    }

    static final Map<Integer, Entry> SHIPS = new HashMap<>();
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

    static void tick() {
        checkLevel();
        for (Entry e : SHIPS.values()) {
            e.prev = e.cur;
            e.cur = e.ship.pose();
        }
    }

    private static void checkLevel() {
        if (level == Minecraft.getInstance().level) return;
        SHIPS.clear();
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
}
