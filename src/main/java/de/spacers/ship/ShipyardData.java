package de.spacers.ship;

import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import org.joml.Vector3d;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import de.spacers.SpaceRS;
import de.spacers.world.Triton;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** The ships of one dimension, keyed by plot (which is also the ship id). */
public class ShipyardData extends SavedData {
    // NBT map keys are strings
    private static final Codec<Map<Integer, Integer>> TICKS = Codec.unboundedMap(Codec.STRING.xmap(Integer::parseInt, String::valueOf), Codec.INT);
    // saves before Teil 17q hold only the list of ships
    private static final Codec<ShipyardData> CODEC = Codec.withAlternative(RecordCodecBuilder.create(i -> i.group(
            Ship.CODEC.listOf().fieldOf("ships").forGetter(d -> List.copyOf(d.ships.values())),
            TICKS.optionalFieldOf("reentry", Map.of()).forGetter(d -> d.reentry)
    ).apply(i, ShipyardData::new)), Ship.CODEC.listOf().xmap(l -> new ShipyardData(l, Map.of()), d -> List.copyOf(d.ships.values())));
    private static final SavedDataType<ShipyardData> TYPE =
            new SavedDataType<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "shipyard"), ShipyardData::new, CODEC, null);

    final Map<Integer, Ship> ships = new TreeMap<>();
    /** Ships changed since the last sync to clients. */
    boolean changed;
    /** Pose of each ship at the end of the last tick, to move riders along (not saved). */
    final Map<Integer, Pose> lastPoses = new HashMap<>();
    /** The last poses sent to clients by number: move packets name the one they were made in ({@link RidePayload}). */
    final java.util.TreeMap<Long, Map<Integer, Pose>> sentPoses = new java.util.TreeMap<>();
    /** Fuel burnt but not yet taken from the tanks per ship and fluid, mB below 1 (not saved). */
    final Map<Integer, Map<net.minecraft.world.level.material.Fluid, Double>> fuelOwed = new HashMap<>();
    /** Mass and collision boxes of each free ship, dropped when its blocks change (not saved). */
    final Map<Integer, ShipPhysics.Body> bodies = new HashMap<>();

    /** Blocks per tick: a change of the carrying body's motion bigger than this means the ship went from one body to another. */
    private static final double BODY_CHANGE = 0.05;

    /** How far the body carrying each ship moved it last tick; it keeps that as drift when it leaves the body's reach (not saved). */
    final Map<Integer, Vector3d> carried = new HashMap<>();

    /** Ticks of re-entry each ship has left ({@link Reentry}); saved, so a restart carries on glowing. */
    final Map<Integer, Integer> reentry = new HashMap<>();

    /** Who flies a ship this tick: set by its {@link Seat}, cleared after the tick (not saved). */
    final Map<Integer, Control> controls = new HashMap<>();

    /** Ticks a free ship stays unchanged before it sleeps: not stepped until {@link #wake} (17k: 10 rafts of 5,000 blocks cost 25 ms a tick). */
    private static final int SLEEP_AFTER = 20;
    /** Ticks each free ship has stayed unchanged (not saved: after loading every ship steps until it is still again). */
    private final Map<Integer, Integer> quiet = new HashMap<>();
    /** World box, one block wider, of each sleeping ship: a block change in it wakes the ship. */
    private final Map<Integer, AABB> sleeping = new HashMap<>();
    /** World hulls of the ships, obstacles to the others; dropped when a ship's pose or blocks change (not saved). */
    private final Map<Integer, ShipPhysics.Hull> hulls = new HashMap<>();

    /** The pilot of a ship, the forward direction (ship-local) of the cockpit they sit in and their {@link SteerPayload} keys. */
    record Control(ServerPlayer pilot, Direction forward, int keys) {}

    private ShipyardData() {}

    private ShipyardData(List<Ship> list, Map<Integer, Integer> reentry) {
        list.forEach(s -> ships.put(s.plot(), s));
        this.reentry.putAll(reentry);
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
        wake(ship.plot());
        dropHull(ship.plot());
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

    /** The ship steps again from the next tick on (its blocks, pose, motion or the ground around it changed). */
    void wake(int id) {
        quiet.remove(id);
        sleeping.remove(id);
    }

    /** A block changed in the world at {@code pos}: ships asleep next to it wake (ground taken away, a block put against them). */
    void wakeNear(net.minecraft.core.BlockPos pos) {
        if (sleeping.isEmpty()) return;
        Vec3 c = Vec3.atCenterOf(pos);
        for (Integer id : List.copyOf(sleeping.keySet())) if (sleeping.get(id).contains(c)) wake(id);
    }

    /** The ship's blocks changed: its body and hull are read again and it wakes. */
    void blocksChanged(int id) {
        bodies.remove(id);
        dropHull(id);
        wake(id);
    }

    /** The ship's hull is out of date: ships asleep against where it was wake (one resting on it would hang in the air). */
    private void dropHull(int id) {
        ShipPhysics.Hull was = hulls.remove(id);
        if (was != null) wakeTouching(was.bounds());
    }

    private void wakeTouching(AABB box) {
        for (Integer id : List.copyOf(sleeping.keySet())) if (sleeping.get(id).intersects(box)) wake(id);
    }

    ShipPhysics.Body body(ServerLevel level, Ship ship) {
        return bodies.computeIfAbsent(ship.plot(), id -> ShipPhysics.body(level, ship));
    }

    public void tickMotion(ServerLevel level) {
        bodies.keySet().removeIf(id -> !ships.containsKey(id));
        carried.keySet().removeIf(id -> !ships.containsKey(id));
        quiet.keySet().removeIf(id -> !ships.containsKey(id));
        sleeping.keySet().removeIf(id -> !ships.containsKey(id));
        hulls.keySet().removeIf(id -> !ships.containsKey(id));
        // the other ships are obstacles to each one (none with one ship); a hull follows its ship as it moves this tick
        if (ships.size() > 1) for (Ship s : ships.values()) if (!hulls.containsKey(s.plot())) hull(level, s, hulls);
        for (Map.Entry<Integer, Ship> e : ships.entrySet()) {
            Ship s = e.getValue(), next;
            if (!s.held()) {
                if (sleeping.containsKey(s.plot()) && !controls.containsKey(s.plot()) && Triton.flow(level, sleeping.get(s.plot())) == null) continue; // a geyser that starts under it wakes it
                List<ShipPhysics.Hull> others = new java.util.ArrayList<>(hulls.values());
                others.remove(hulls.get(s.plot()));
                List<ShipPhysics.Contact> contacts = new java.util.ArrayList<>();
                next = ShipPhysics.step(level, s, body(level, s), controls.get(s.plot()), others, contacts);
                for (ShipPhysics.Contact c : contacts) next = knock(level, next, c);
                Vector3d along = Space.bodyMotion(level, next.pose().x(), next.pose().y(), next.pose().z());
                Vector3d was = along == null ? carried.remove(s.plot()) : carried.put(s.plot(), along);
                if (along != null) next = next.withPose(next.pose().moved(along.x, along.y, along.z));
                if (was != null) {
                    // left a body's reach (into open space or a bigger body's): keep what the body's motion gave it; a
                    // circling body changes its step by ~1e-5 a tick, a body change by tenths
                    Vector3d lost = along == null ? was : was.sub(along, new Vector3d());
                    if (lost.length() > BODY_CHANGE) next = next.withMotion(next.pose(), next.spin(), next.drift().add(lost.x, lost.y, lost.z));
                }
                // a contact alone does not wake: a ship resting on another knocks it every tick, so the top one sleeps first
                if (!next.equals(s) || controls.containsKey(s.plot()) || s.autopilot()) wake(s.plot());
                else if (quiet.merge(s.plot(), 1, Integer::sum) >= SLEEP_AFTER) {
                    ShipPhysics.Body b = body(level, s);
                    List<AABB> boxes = b.boxes().isEmpty() ? List.of() : ShipPhysics.worldBoxes(b, s.pose());
                    // only lying on something: one hovering on its engines burns fuel, one in empty space is carried by bodies
                    if (!boxes.isEmpty() && ShipPhysics.collide(level, boxes, new Vec3(0, -0.05, 0), others, null).y > -0.05)
                        sleeping.put(s.plot(), ShipPhysics.Hull.of(s.plot(), boxes).bounds().inflate(1));
                }
            } else {
                if (s.spin().equals(Vec3.ZERO) && s.drift().equals(Vec3.ZERO)) continue;
                // like a free ship: wait for the chunks ahead, or riders there are not found and stay behind
                ShipPhysics.Body b = body(level, s);
                if (!b.boxes().isEmpty() && !ShipPhysics.loaded(level, ShipPhysics.worldBoxes(b, s.pose()), s.drift())) continue;
                next = s.withPose(s.pose().turnedAround(new Vector3d(), new Vector3d(s.spin().x, s.spin().y, s.spin().z))
                        .moved(s.drift().x, s.drift().y, s.drift().z));
            }
            if (next.equals(s)) continue;
            e.setValue(next);
            if (hulls.containsKey(s.plot()) && !next.pose().equals(s.pose())) {
                dropHull(s.plot());
                hull(level, next, hulls);
            }
            setDirty();
            if (!next.pose().equals(s.pose())) changed = true;
        }
    }

    private void hull(ServerLevel level, Ship ship, Map<Integer, ShipPhysics.Hull> hulls) {
        ShipPhysics.Body b = body(level, ship);
        if (!b.boxes().isEmpty()) hulls.put(ship.plot(), ShipPhysics.Hull.of(ship.plot(), ShipPhysics.worldBoxes(b, ship.pose())));
    }

    /** {@code ship} ran into another ship: both get their speeds along the axis from the knock (a held one stays). */
    private Ship knock(ServerLevel level, Ship ship, ShipPhysics.Contact c) {
        Ship other = ships.get(c.other());
        if (other == null) return ship;
        double mb = other.held() ? Double.POSITIVE_INFINITY : ShipPhysics.wet(level, other, body(level, other)).mass();
        double[] v = Impulse.bump(c.mass(), c.speed(), mb, other.drift().get(c.axis()));
        if (!other.held()) {
            ships.put(other.plot(), other.withMotion(other.pose(), other.spin(), other.drift().with(c.axis(), v[1])));
            wake(other.plot());
            setDirty();
        }
        return ship.withMotion(ship.pose(), ship.spin(), ship.drift().with(c.axis(), v[0]));
    }
}
