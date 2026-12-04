package de.spacers.ship;

import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import com.mojang.serialization.Codec;

import de.spacers.SpaceRS;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.phys.Vec3;

/** The ships of one dimension, keyed by plot (which is also the ship id). */
public class ShipyardData extends SavedData {
    private static final Codec<ShipyardData> CODEC = Ship.CODEC.listOf().xmap(ShipyardData::new, d -> List.copyOf(d.ships.values()));
    private static final SavedDataType<ShipyardData> TYPE =
            new SavedDataType<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "shipyard"), ShipyardData::new, CODEC);

    final Map<Integer, Ship> ships = new TreeMap<>();
    /** Ships changed since the last sync to clients. */
    boolean changed;
    /** Pose of each ship at the end of the last tick, to move riders along (not saved). */
    final Map<Integer, Pose> lastPoses = new HashMap<>();

    private ShipyardData() {}

    private ShipyardData(List<Ship> list) {
        list.forEach(s -> ships.put(s.plot(), s));
    }

    public static ShipyardData get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(TYPE);
    }

    public Ship get(int id) {
        return ships.get(id);
    }

    public Iterable<Ship> all() {
        return ships.values();
    }

    public void put(Ship ship) {
        ships.put(ship.plot(), ship);
        changed = true;
        setDirty();
    }

    public void remove(int id) {
        ships.remove(id);
        changed = true;
        setDirty();
    }

    public int freePlot() {
        int i = 0;
        while (ships.containsKey(i)) i++;
        return i;
    }

    public void tickMotion() {
        for (Map.Entry<Integer, Ship> e : ships.entrySet()) {
            Ship s = e.getValue();
            if (s.spin() == 0 && s.drift().equals(Vec3.ZERO)) continue;
            Pose p = s.pose();
            e.setValue(s.withPose(new Pose(p.x() + s.drift().x, p.y() + s.drift().y, p.z() + s.drift().z, (p.yaw() + s.spin()) % 360f)));
            changed = true;
            setDirty();
        }
    }
}
