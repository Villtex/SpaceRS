package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import de.spacers.world.DriftStationLayout.Kind;

/** The station in the drift ice (docs/planeten/neptun-bauwerke.md). */
class NeptuneBuildsTest {
    /** Cells that keep air in, as OxygenGeneratorBlockEntity.seals sees them. */
    private static final Set<Kind> SEALS = EnumSet.of(Kind.ICE, Kind.PANE, Kind.PLANK, Kind.HULL, Kind.SHELL, Kind.FRAME, Kind.GLASS, Kind.COLLAR, Kind.GRATE, Kind.LAMP, Kind.DOOR_LOWER, Kind.DOOR_UPPER, Kind.GENERATOR,
            Kind.FURNACE, Kind.WINCH, Kind.CALL, Kind.HYDROPHONE, Kind.SPEAKER, Kind.PIPE, Kind.TABLE, Kind.BARREL, Kind.CRAFTING, Kind.SMITHING, Kind.STOVE, Kind.SHELF, Kind.TANK, Kind.BATTERY, Kind.SOIL, Kind.PAD, Kind.PAD_MARK, Kind.BENCH);
    /** What a player walks through. */
    private static final Set<Kind> OPEN = EnumSet.of(Kind.NONE, Kind.OUT, Kind.AIR, Kind.CARPET, Kind.DOOR_LOWER, Kind.DOOR_UPPER, Kind.CUP, Kind.DEAD, Kind.VINE, Kind.LADDER, Kind.LANTERN);
    private static final int[][] SIX = {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};

    /** Every generator fills one closed room, all of it dry, and together they reach everything that is dry but the lock. */
    @Test
    void everyRoomIsTight() {
        Set<List<Integer>> all = new HashSet<>();
        for (int[] g : DriftStationLayout.GENERATORS) {
            Set<List<Integer>> room = new HashSet<>();
            ArrayDeque<List<Integer>> todo = new ArrayDeque<>(List.of(List.of(g[0], g[1], g[2])));
            while (!todo.isEmpty()) {
                List<Integer> at = todo.poll();
                for (int[] d : SIX) {
                    List<Integer> to = List.of(at.get(0) + d[0], at.get(1) + d[1], at.get(2) + d[2]);
                    Kind k = DriftStationLayout.kind(to.get(0), to.get(1), to.get(2));
                    if (SEALS.contains(k)) continue;
                    assertFalse(k == Kind.NONE || k == Kind.OUT, "leak at " + to + " in the room of " + List.of(g[0], g[1], g[2]));
                    if (room.add(to)) todo.add(to);
                }
            }
            assertTrue(room.size() > 300 && room.size() < 2_000, room.size() + " cells of air at " + List.of(g[0], g[1], g[2]) + " (OxygenGeneratorBlockEntity.MAX_ROOM 2000)");
            assertFalse(room.stream().anyMatch(all::contains), "one generator is enough for a room");
            all.addAll(room);
        }
        assertEquals(DriftStationLayout.SPHERES + 5, DriftStationLayout.GENERATORS.size());
    }

    /** On foot from the pad through the lock down to the furnace, the beds and the table, and in every sphere from the lift to what stands there. */
    @Test
    void everythingIsInReach() {
        Set<List<Integer>> feet = walk(DriftStationLayout.PAD_X, DriftStationLayout.ROOF, DriftStationLayout.PAD_Z);
        assertTrue(feet.contains(List.of(-7, DriftStationLayout.ROOF, DriftStationLayout.STAIRS_Z)), "in the lock");
        assertTrue(feet.contains(List.of(3, 0, 0)), "at the lift in the hall; as low as " + feet.stream().filter(f -> Math.hypot(f.get(0), f.get(2) + 15) < 5).sorted(java.util.Comparator.comparing(f -> f.get(1))).limit(6).toList());
        assertTrue(feet.contains(List.of(DriftStationLayout.FURNACE[0] + 1, 0, 0)), "at the furnace");
        assertTrue(feet.contains(List.of(0, 0, 14)), "in the bunks");
        assertTrue(feet.contains(List.of(20, 0, 3)), "at the window");
        for (int i = 0; i < DriftStationLayout.SPHERES; i++) {
            int y = DriftStationLayout.sphere(i) - DriftStationLayout.FLOOR;
            feet = walk(3, y, 0);
            for (int[] at : new int[][] {{0, 3}, {-3, 0}, {0, -3}, {3, 3}}) assertTrue(feet.contains(List.of(at[0], y, at[1])), "all round the tube in sphere " + i + ": " + at[0] + " " + at[1]);
        }
    }

    private static Set<List<Integer>> walk(int x, int y, int z) {
        Set<List<Integer>> seen = new HashSet<>(List.of(List.of(x, y, z)));
        ArrayDeque<List<Integer>> open = new ArrayDeque<>(seen);
        while (!open.isEmpty()) {
            List<Integer> c = open.poll();
            for (int[] d : SIX) {
                if (d[1] != 0) continue;
                for (int up = 1; up >= -1; up--) {
                    int nx = c.get(0) + d[0], ny = c.get(1) + up, nz = c.get(2) + d[2];
                    if (Math.hypot(nx, nz) > 34 || !free(nx, ny, nz) || !free(nx, ny + 1, nz) || free(nx, ny - 1, nz) || up == 1 && !free(c.get(0), c.get(1) + 2, c.get(2)) || up < 0 && !free(nx, c.get(1) + 1, nz)) continue;
                    if (seen.add(List.of(nx, ny, nz))) open.add(List.of(nx, ny, nz));
                    break;
                }
            }
        }
        return seen;
    }

    private static boolean free(int x, int y, int z) {
        Kind k = DriftStationLayout.kind(x, y, z);
        return OPEN.contains(k) && (k != Kind.NONE || !ice(x, y, z));
    }

    private static boolean ice(int x, int y, int z) {
        return NeptuneIce.block(NeptuneIce.STATION_X + x, DriftStationLayout.LEVEL + y, NeptuneIce.STATION_Z + z, 7) != NeptuneIce.NONE;
    }

    /** The cage fits all the way down and stops level with a door at every floor; a ladder goes beside it. */
    @Test
    void theLiftRunsThroughAllSpheres() {
        int bottom = DriftStationLayout.STOPS[0];
        assertTrue(DriftStationLayout.LEVEL + bottom - 7 > NeptuneAir.FLOOR, "over the pressure floor");
        for (int y = bottom; y < DriftStationLayout.BEAM; y++)
            for (int x = -1; x <= 1; x++) for (int z = -1; z <= 1; z++)
                assertEquals(x == -1 && z == 0 ? Kind.LADDER : Kind.AIR, DriftStationLayout.kind(x, y, z), "at " + x + " " + y + " " + z);
        for (int stop : DriftStationLayout.STOPS) {
            assertEquals(Kind.DOOR_LOWER, DriftStationLayout.kind(2, stop, 0));
            assertEquals(Kind.CALL, DriftStationLayout.kind(2, stop, 1));
            assertTrue(SEALS.contains(DriftStationLayout.kind(3, stop - 1, 0)) && DriftStationLayout.kind(3, stop, 0) == Kind.AIR, "a floor before the door at " + stop);
        }
    }

    /** The berg is the same in every world and stands alone; its roof is where the pad is, and nothing of it hangs over the pad. */
    @Test
    void theBergFitsTheStation() {
        for (long salt : new long[] {0, 5, -77}) {
            int x = NeptuneIce.STATION_X, z = NeptuneIce.STATION_Z;
            assertEquals(1, NeptuneIce.bergs(x - 5, z - 5, x + 5, z + 5, salt).stream().filter(b -> Math.hypot(b.x() - x, b.z() - z) < 40 + b.wide() / 1.6).count(), "alone");
            assertTrue(NeptuneIce.bergs(x - 400, z - 400, x + 400, z + 400, salt).size() > 30, "in a field");
        }
        int under = 0, all = 0;
        for (int x = DriftStationLayout.PAD_X - 9; x <= DriftStationLayout.PAD_X + 9; x++) for (int z = DriftStationLayout.PAD_Z - 9; z <= DriftStationLayout.PAD_Z + 9; z++) {
            all++;
            if (ice(x, DriftStationLayout.ROOF - 1, z)) under++;
            for (int y = DriftStationLayout.ROOF; y < DriftStationLayout.ROOF + 24; y++) assertFalse(ice(x, y, z), "over the pad");
        }
        assertTrue(under > 0.95 * all, "the pad lies on the roof: " + under + " of " + all);
    }

    /** A lamp in every sphere goes on with its own stage. */
    @Test
    void theSpheresLightOneAfterTheOther() {
        assertEquals(DriftStationLayout.SPHERES + 1, DriftStationLayout.LAMPS.size());
        for (int i = 1; i <= DriftStationLayout.SPHERES; i++) {
            int mid = DriftStationLayout.sphere(i - 1);
            assertTrue(DriftStationLayout.LAMPS.get(i).size() >= 4 && DriftStationLayout.LAMPS.get(i).stream().allMatch(l -> Math.abs(l[1] - mid) < 9), "sphere " + i);
        }
    }

    /** What a block of the ship weighs, kg, as ShipPhysics has it. */
    private static double weight(GhostShipLayout.Kind k) {
        return switch (k) {
            case NONE, AIR -> 0;
            case SAIL, SEAM, CARPET -> 100;
            case WINDOW, TANK -> 2_500;
            case HELM, WHEEL -> 800;
            case NAV -> 300;
            case ENGINE_DOWN, ENGINE_AFT, ENGINE_FORE, ENGINE_PORT, ENGINE_STARBOARD -> 1_750;
            case LIGHT, STRAND, STRAND_TIP, MUG -> 1_500;
            default -> 600;
        };
    }

    /** Its engines lift the ghost ship, and with the ballast it hangs level on them. */
    @Test
    void theGhostShipCanFly() {
        double[] m = new double[4];
        int[] lift = new int[1];
        ship((u, y, w, k) -> {
            double kg = weight(k);
            add(m, u, y, w, kg);
            if (k == GhostShipLayout.Kind.ENGINE_DOWN) lift[0]++;
        });
        int[] load = GhostShipLayout.trim(m[1], m[2], m[3]);
        for (int i = 0; i < load.length; i++) {
            int[] at = GhostShipLayout.BALLAST.get(i);
            assertEquals(GhostShipLayout.Kind.AIR, GhostShipLayout.kind(at[0], at[1], at[2]));
            add(m, at[0], at[1], at[2], GhostShipLayout.WEIGHTS[load[i]]);
        }
        assertTrue(Math.hypot(m[1], m[3]) < 5_000, "pulls " + m[1] + " to the bow, " + m[3] + " to starboard");
        assertTrue(Math.abs(m[2] / m[0]) < 0.5, "over the driving engines by " + m[2] / m[0]);
        assertTrue(lift[0] * 1e6 / (m[0] * 11) > 1.4, lift[0] + " engines for " + m[0] / 1000 + " t");
    }

    private static void add(double[] m, int u, int y, int w, double kg) {
        m[0] += kg;
        m[1] += kg * (u - GhostShipLayout.LIFT_AT);
        m[2] += kg * (y - GhostShipLayout.PUSH_AT);
        m[3] += kg * w;
    }

    interface Plank {
        void at(int u, int y, int w, GhostShipLayout.Kind k);
    }

    private static void ship(Plank plank) {
        for (int u = GhostShipLayout.AFT; u <= GhostShipLayout.FORE; u++)
            for (int y = -GhostShipLayout.DOWN; y <= GhostShipLayout.UP; y++)
                for (int w = -GhostShipLayout.SIDE; w <= GhostShipLayout.SIDE; w++) plank.at(u, y, w, GhostShipLayout.kind(u, y, w));
    }

    /** Three masts, three mugs, one light; nothing of it outside its box; all of it hangs together. */
    @Test
    void theGhostShipIsWhole() {
        int[] n = new int[GhostShipLayout.Kind.values().length];
        Set<List<Integer>> all = new HashSet<>();
        ship((u, y, w, k) -> {
            n[k.ordinal()]++;
            if (k != GhostShipLayout.Kind.NONE && k != GhostShipLayout.Kind.AIR) all.add(List.of(u, y, w));
        });
        assertEquals(3, n[GhostShipLayout.Kind.MUG.ordinal()]);
        assertEquals(1, n[GhostShipLayout.Kind.LIGHT.ordinal()]);
        assertEquals(1, n[GhostShipLayout.Kind.HELM.ordinal()]);
        assertEquals(6, n[GhostShipLayout.Kind.ENGINE_AFT.ordinal()]);
        for (int u = GhostShipLayout.AFT - 1; u <= GhostShipLayout.FORE + 1; u++)
            for (int w = -GhostShipLayout.SIDE - 1; w <= GhostShipLayout.SIDE + 1; w++)
                for (int y = -GhostShipLayout.DOWN - 1; y <= GhostShipLayout.UP + 1; y++)
                    if (u < GhostShipLayout.AFT || u > GhostShipLayout.FORE || Math.abs(w) > GhostShipLayout.SIDE || y < -GhostShipLayout.DOWN || y > GhostShipLayout.UP)
                        assertEquals(GhostShipLayout.Kind.NONE, GhostShipLayout.kind(u, y, w), "outside its box");
        ArrayDeque<List<Integer>> todo = new ArrayDeque<>(List.of(List.of(0, 0, 3)));
        Set<List<Integer>> seen = new HashSet<>(todo);
        while (!todo.isEmpty()) {
            List<Integer> at = todo.poll();
            for (int dx = -1; dx <= 1; dx++) for (int dy = -1; dy <= 1; dy++) for (int dz = -1; dz <= 1; dz++) {
                List<Integer> to = List.of(at.get(0) + dx, at.get(1) + dy, at.get(2) + dz);
                if (all.contains(to) && seen.add(to)) todo.add(to);
            }
        }
        all.removeAll(seen);
        assertTrue(all.isEmpty(), "adrift: " + all);
    }

    /** From the main deck to the helm, into the cabin and to its table, onto the forecastle; the ladder goes from the hatch to the lower deck. */
    @Test
    void oneCanWalkTheGhostShip() {
        Set<List<Integer>> feet = new HashSet<>(List.of(List.of(2, 1, 3)));
        ArrayDeque<List<Integer>> open = new ArrayDeque<>(feet);
        while (!open.isEmpty()) {
            List<Integer> c = open.poll();
            for (int[] d : SIX) for (int up = 1; up >= -1 && d[1] == 0; up--) {
                int u = c.get(0) + d[0], y = c.get(1) + up, w = c.get(2) + d[2];
                if (!clear(u, y, w) || !clear(u, y + 1, w) || clear(u, y - 1, w) || up == 1 && !clear(c.get(0), c.get(1) + 2, c.get(2))) continue;
                if (feet.add(List.of(u, y, w))) open.add(List.of(u, y, w));
                break;
            }
        }
        assertTrue(feet.contains(List.of(GhostShipLayout.HELM[0] - 1, GhostShipLayout.HELM[1], 0)), "at the helm");
        assertTrue(feet.contains(List.of(-16, 1, 0)), "at the table");
        assertTrue(feet.contains(List.of(GhostShipLayout.LOG[0], 1, GhostShipLayout.LOG[2] - 1)), "at the log");
        assertTrue(feet.contains(List.of(16, GhostShipLayout.HEAD + 1, 2)), "on the forecastle");
        assertTrue(feet.contains(List.of(5, 1, 2)) && clear(5, 0, 0) && clear(5, -1, 0) && clear(5, -2, 0) && clear(5, -3, 0), "through the hatch");
        for (int y = GhostShipLayout.LOWER + 1; y <= 0; y++) assertEquals(GhostShipLayout.Kind.LADDER, GhostShipLayout.kind(6, y, 0));
    }

    private static boolean clear(int u, int y, int w) {
        return switch (GhostShipLayout.kind(u, y, w)) {
            case NONE, AIR, CARPET, DOOR_LOWER, DOOR_UPPER, MUG, STRAND, STRAND_TIP -> true;
            default -> false;
        };
    }
}
