package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import de.spacers.world.IoObservatoryLayout.Kind;

/** The volcano observatory's plan for every depth of the lava the terrain can give. */
class IoObservatoryLayoutTest {
    /** Cells that keep air in, as OxygenGeneratorBlockEntity.seals sees them. */
    private static final Set<Kind> SEALS = EnumSet.of(Kind.HULL, Kind.RIB, Kind.FLOOR, Kind.GLASS, Kind.LAMP, Kind.DOOR_LOWER, Kind.DOOR_UPPER, Kind.SKIRT, Kind.CHAMFER,
            Kind.GRATE, Kind.SCORCHED, Kind.MAGMA, Kind.CASING, Kind.PORT, Kind.GEOTHERMAL, Kind.AIR_GENERATOR, Kind.CONSOLE, Kind.SEISMOGRAPH);
    private static final int[][] SIX = {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};

    private static IoObservatoryLayout[] plans() {
        IoObservatoryLayout[] all = new IoObservatoryLayout[9];
        for (int i = 0; i < all.length; i++) all[i] = new IoObservatoryLayout(i, -19 - i);
        return all;
    }

    /** All rooms are one closed volume the oxygen generator can fill, with everything in reach; the caved in half lies behind its door, closed too. */
    @Test
    void roomsAreSealed() {
        for (IoObservatoryLayout p : plans()) {
            Set<Kind> found = EnumSet.noneOf(Kind.class), caved = EnumSet.noneOf(Kind.class);
            int size = flood(p, new int[] {IoObservatoryLayout.MID_X, 0, 1}, found);
            assertTrue(size > 900 && size < 2_000, "room " + size + " (OxygenGeneratorBlockEntity.MAX_ROOM 2000)");
            assertTrue(found.containsAll(EnumSet.of(Kind.CHEST_LOG, Kind.CHEST_SUPPLIES, Kind.CHEST_SAMPLES, Kind.CHEST_TOOLS, Kind.BED_HEAD, Kind.LADDER, Kind.CABLE)), found.toString());
            assertFalse(found.contains(Kind.SPAWNER) || found.contains(Kind.CHEST_CORE), "behind the bulkhead's door");
            size = flood(p, new int[] {IoObservatoryLayout.LOW_X, p.low(), -3}, caved);
            assertTrue(size > 20 && caved.containsAll(EnumSet.of(Kind.SPAWNER, Kind.CHEST_CORE)), "caved in: " + size + " " + caved);
            assertEquals(Kind.AIR, p.kind(IoObservatoryLayout.SHAFT_X + 1, IoObservatoryLayout.MID_Y, 1), "above the oxygen generator");
        }
    }

    /** Room size over cells that do not seal; lava outside its pit or nothing at all is a leak (fails). */
    private static int flood(IoObservatoryLayout p, int[] start, Set<Kind> found) {
        Set<Long> seen = new HashSet<>();
        ArrayDeque<int[]> open = new ArrayDeque<>();
        open.add(start);
        seen.add(key(start));
        while (!open.isEmpty()) {
            int[] c = open.poll();
            for (int[] d : SIX) {
                int[] n = {c[0] + d[0], c[1] + d[1], c[2] + d[2]};
                Kind k = p.kind(n[0], n[1], n[2]);
                if (SEALS.contains(k)) continue;
                assertFalse(k == Kind.NONE, "leak at " + n[0] + " " + n[1] + " " + n[2] + " from " + p.kind(c[0], c[1], c[2]) + ", lake " + p.lake);
                if (!seen.add(key(n))) continue;
                found.add(k);
                open.add(n);
            }
        }
        return seen.size();
    }

    private static long key(int[] c) {
        return ((long) c[0] & 0xFFFF) << 32 | ((long) c[1] & 0xFFFF) << 16 | (c[2] & 0xFFFF);
    }

    /** One cable from the generator's port to everything that takes power; the machine lacks exactly three casings, over a pit of nine lava. */
    @Test
    void powerAndPit() {
        for (IoObservatoryLayout p : plans()) {
            Set<Kind> touched = EnumSet.noneOf(Kind.class);
            Set<Long> seen = new HashSet<>();
            ArrayDeque<int[]> open = new ArrayDeque<>();
            open.add(new int[] {IoObservatoryLayout.GEN_X + 1, p.low(), IoObservatoryLayout.GEN_Z - 1});
            assertEquals(Kind.PORT, p.kind(IoObservatoryLayout.GEN_X + 1, p.low(), IoObservatoryLayout.GEN_Z));
            while (!open.isEmpty()) {
                int[] c = open.poll();
                Kind k = p.kind(c[0], c[1], c[2]);
                if (!seen.add(key(c))) continue;
                touched.add(k);
                if (k == Kind.CABLE) for (int[] d : SIX) open.add(new int[] {c[0] + d[0], c[1] + d[1], c[2] + d[2]});
            }
            assertTrue(touched.containsAll(EnumSet.of(Kind.PORT, Kind.AIR_GENERATOR, Kind.CONSOLE, Kind.SEISMOGRAPH)), touched.toString());
            int casings = 0, missing = 0, lava = 0;
            for (int x = -1; x <= 1; x++) for (int z = 0; z <= 2; z++) for (int y = -1; y <= 3; y++) {
                Kind k = p.kind(IoObservatoryLayout.GEN_X + x, p.low() + y, IoObservatoryLayout.GEN_Z + z);
                if (y < 0) lava += k == Kind.LAVA ? 1 : 0;
                else if (y == 0 || x == 0 && z == 1) {
                    if (k == Kind.CASING) casings++;
                    if (k == Kind.AIR) missing++;
                }
            }
            assertEquals(9, lava);
            assertEquals(3, missing);
            assertEquals(7, casings); // 10 with the missing ones, as GeothermalBlockEntity.SHAPE wants
        }
    }

    /** Everything lies in the piece's box, each single thing once; the ladder runs unbroken with its post behind it; the probe hangs free over the lava. */
    @Test
    void reachAndSingles() {
        for (IoObservatoryLayout p : new IoObservatoryLayout[] {plans()[0], plans()[4], plans()[8]}) {
            java.util.EnumMap<Kind, Integer> n = new java.util.EnumMap<>(Kind.class);
            for (int x = -IoObservatoryLayout.WEST - 3; x <= IoObservatoryLayout.EAST + 3; x++)
                for (int z = -IoObservatoryLayout.SIDE - 3; z <= IoObservatoryLayout.SIDE + 3; z++)
                    for (int y = p.lake - 10; y <= IoObservatoryLayout.UP + 3; y++) {
                        Kind k = p.kind(x, y, z);
                        if (k == Kind.NONE) continue;
                        assertTrue(x >= -IoObservatoryLayout.WEST && x <= IoObservatoryLayout.EAST && Math.abs(z) <= IoObservatoryLayout.SIDE && y <= IoObservatoryLayout.UP
                                && y >= p.lake - 7, k + " at " + x + " " + y + " " + z);
                        n.merge(k, 1, Integer::sum);
                    }
            for (Kind k : EnumSet.of(Kind.CONSOLE, Kind.SEISMOGRAPH, Kind.AIR_GENERATOR, Kind.GEOTHERMAL, Kind.PORT, Kind.PROBE, Kind.SPAWNER, Kind.CHEST_FIELD, Kind.CHEST_LOG,
                    Kind.CHEST_SUPPLIES, Kind.CHEST_SAMPLES, Kind.CHEST_TOOLS, Kind.CHEST_CORE)) assertEquals(1, n.getOrDefault(k, 0), k.toString());
            assertEquals(n.get(Kind.BED_HEAD), n.get(Kind.BED_FOOT));
            assertEquals(2, n.get(Kind.DOOR_LOWER));
            for (int y = p.low(); y <= IoObservatoryLayout.TOP_Y; y++) {
                assertEquals(Kind.LADDER, p.kind(IoObservatoryLayout.SHAFT_X, y, 0), "ladder at " + y);
                assertEquals(Kind.RIB, p.kind(IoObservatoryLayout.SHAFT_X - 1, y, 0), "its post at " + y);
            }
            for (int y = IoObservatoryLayout.TIP_Y - 1; y >= p.lake; y--) assertEquals(Kind.NONE, p.kind(IoObservatoryLayout.TIP_X, y, 0), "under the probe at " + y);
            assertEquals(Kind.ACCENT, p.kind(IoObservatoryLayout.TIP_X, IoObservatoryLayout.TIP_Y + 1, 0));
        }
    }

    /** The gap in the bridge: a running jump on Io clears it with a little to spare, a walking one does not (9.7 and 4.6 blocks, measured in the test client). */
    @Test
    void theGapIsJustAJump() {
        double gap = IoObservatoryLayout.GAP_EAST - IoObservatoryLayout.GAP_WEST - 1 - 0.6; // the player's feet overhang both edges
        assertTrue(gap < 9.7 - 1.5 && gap > 4.6 + 1, "gap " + gap);
        for (IoObservatoryLayout p : plans()) {
            for (int x = IoObservatoryLayout.GAP_WEST; x <= IoObservatoryLayout.GAP_EAST; x++)
                assertEquals(x == IoObservatoryLayout.GAP_WEST || x == IoObservatoryLayout.GAP_EAST ? Kind.GRATE : Kind.NONE, p.kind(x, -1, 0), "plank at " + x);
        }
    }

    /** The building site is level in every world, and the lava lies as deep as the plans above allow. */
    @Test
    void site() {
        for (long salt : new long[] {1, 42, 7, 99, -5, 123456, 31337, 8}) {
            int floor = IoTerrain.at(IoTerrain.WARD_X, IoTerrain.WARD_Z, salt).height(), lake = IoTerrain.at(IoTerrain.LOKI_X + 200, IoTerrain.WARD_Z, salt).height() - floor;
            assertTrue(lake <= -19 && lake >= -27, "lava at " + lake + " in " + salt);
            for (int x = 0; x <= IoObservatoryLayout.EAST; x++)
                for (int z = -IoObservatoryLayout.SIDE; z <= IoObservatoryLayout.SIDE; z++)
                    assertEquals(floor, IoTerrain.at(IoTerrain.WARD_X + x, IoTerrain.WARD_Z + z, salt).height(), 1.01, "plain at " + x + " " + z + " in " + salt);
            for (int x = -IoObservatoryLayout.WEST; x <= -12; x++)
                assertEquals(IoTerrain.Ground.LAVA, IoTerrain.at(IoTerrain.WARD_X + x, IoTerrain.WARD_Z, salt).ground(), "open lava at " + x + " in " + salt);
        }
    }

    /** The forecast names exactly the tick an eruption begins, and 0 while one lasts. */
    @Test
    void forecast() {
        for (long seed = 1; seed < 40; seed++) {
            IoTerrain.Patera p = new IoTerrain.Patera(0, 0, 30, 40, 1, 200, true, IoTerrain.LOKI_X * seed);
            for (long t = 0; t < 60_000; t += 377) {
                long in = p.next(t);
                assertEquals(in == 0, p.erupting(t) >= 0);
                if (in > 0) assertTrue(p.erupting(t + in) == 0 && p.erupting(t + in - 1) == -1, "at " + t + " in " + in);
            }
        }
    }
}
