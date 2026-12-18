package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import de.spacers.world.CallistoBaseLayout.Kind;

class CallistoBaseLayoutTest {
    /** Cells that keep air in (full blocks, stairs, closed doors), as OxygenGeneratorBlockEntity.seals sees them. */
    private static final Set<Kind> SEALS = EnumSet.of(Kind.HULL, Kind.FLOOR, Kind.FRAME, Kind.ACCENT, Kind.GLASS, Kind.TITANIUM, Kind.DISH, Kind.PAD,
            Kind.PAD_DARK, Kind.STAIR_UPPER, Kind.STAIR_LOWER, Kind.DUST, Kind.ICE, Kind.FROST, Kind.DOOR_LOWER, Kind.DOOR_UPPER, Kind.LAMP, Kind.BARREL,
            Kind.BARREL_HELIUM, Kind.CRAFTING, Kind.BATTERY, Kind.GENERATOR, Kind.ELECTROLYZER, Kind.REACTOR);

    private static Kind at(CallistoBaseLayout p, int[] c) {
        return p.kind(c[0], c[1], c[2]);
    }

    /** The room the hub's oxygen generator fills: never reaches open ground, stays under the generator's limit, holds every chest but the outpost's. */
    @Test
    void roomIsSealed() {
        for (long seed = 0; seed < 50; seed++) {
            CallistoBaseLayout p = new CallistoBaseLayout(seed);
            Set<Kind> found = EnumSet.noneOf(Kind.class);
            int size = flood(p, new int[] {CallistoBaseLayout.HUB_X + 2, 0, 3}, found);
            assertTrue(size > 0 && size < 2000, "seed " + seed + ": room " + size);
            assertTrue(found.containsAll(EnumSet.of(Kind.CHEST_SUPPLIES, Kind.CHEST_RADIO, Kind.CHEST_LAB, Kind.CHEST_STORES, Kind.LANTERN)), "seed " + seed + ": " + found);
            assertFalse(found.contains(Kind.SPAWNER), "the torn end lies behind the bulkhead");
        }
    }

    /** Flood over cells that do not seal; -1 if it leaks onto open ground (NONE above the floor). */
    private static int flood(CallistoBaseLayout p, int[] start, Set<Kind> found) {
        Set<Long> seen = new HashSet<>();
        ArrayDeque<int[]> open = new ArrayDeque<>();
        open.add(start);
        seen.add(key(start));
        while (!open.isEmpty()) {
            int[] c = open.poll();
            for (int[] d : new int[][] {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}}) {
                int[] n = {c[0] + d[0], c[1] + d[1], c[2] + d[2]};
                Kind k = at(p, n);
                if (SEALS.contains(k) || k == Kind.NONE && n[1] < 0 || !seen.add(key(n))) continue;
                if (k == Kind.NONE) return -1;
                found.add(k);
                open.add(n);
            }
        }
        return seen.size();
    }

    private static long key(int[] c) {
        return ((long) c[0] & 0xFFFF) << 32 | ((long) c[1] & 0xFFFF) << 16 | (c[2] & 0xFFFF);
    }

    /** The cable runs unbroken from under the reactor core to under the hub's battery. */
    @Test
    void cableReachesBattery() {
        CallistoBaseLayout p = new CallistoBaseLayout(1);
        int[] core = {CallistoBaseLayout.REACTOR_X, 0, CallistoBaseLayout.CORE_Z};
        assertEquals(Kind.REACTOR, at(p, core));
        Set<Long> seen = new HashSet<>();
        ArrayDeque<int[]> open = new ArrayDeque<>();
        open.add(new int[] {core[0], -1, core[2]});
        boolean battery = false;
        while (!open.isEmpty()) {
            int[] c = open.poll();
            if (at(p, c) != Kind.CABLE || !seen.add(key(c))) continue;
            if (at(p, new int[] {c[0], c[1] + 1, c[2]}) == Kind.BATTERY) battery = true;
            for (int[] d : new int[][] {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}}) open.add(new int[] {c[0] + d[0], c[1] + d[1], c[2] + d[2]});
        }
        assertTrue(battery, "cable cells " + seen.size());
        assertEquals(Kind.GENERATOR, p.kind(CallistoBaseLayout.HUB_X + 2, -1, 3));
    }

    /** Everything within the piece's box; one light still on; the empty spawner, the reactor and its barrel once each. */
    @Test
    void reachAndSingles() {
        CallistoBaseLayout p = new CallistoBaseLayout(7);
        int r = CallistoBaseLayout.REACH;
        int lanterns = 0, spawners = 0, reactors = 0, helium = 0;
        for (int x = -r - 8; x <= r + 8; x++) {
            for (int z = -r - 8; z <= r + 8; z++) {
                for (int y = -CallistoBaseLayout.DOWN - 4; y <= CallistoBaseLayout.UP + 4; y++) {
                    Kind k = p.kind(x, y, z);
                    if (k == Kind.NONE) continue;
                    assertTrue(Math.abs(x) <= r && Math.abs(z) <= r && y >= -CallistoBaseLayout.DOWN && y <= CallistoBaseLayout.UP, k + " at " + x + " " + y + " " + z);
                    if (k == Kind.LANTERN) lanterns++;
                    if (k == Kind.SPAWNER) spawners++;
                    if (k == Kind.REACTOR) reactors++;
                    if (k == Kind.BARREL_HELIUM) helium++;
                }
            }
        }
        assertEquals(1, lanterns);
        assertEquals(1, spawners);
        assertEquals(1, reactors);
        assertEquals(1, helium);
    }

    /** Outposts: one chest, inside their reach. */
    @Test
    void outpost() {
        int r = CallistoBaseLayout.OUTPOST_REACH;
        for (long seed = 0; seed < 8; seed++) {
            int chests = 0;
            for (int u = -r - 3; u <= r + 3; u++)
                for (int v = -r - 3; v <= r + 3; v++)
                    for (int y = -3; y <= CallistoBaseLayout.OUTPOST_UP + 3; y++) {
                        Kind k = CallistoBaseLayout.outpost(seed, u, y, v);
                        if (k == Kind.NONE) continue;
                        assertTrue(Math.abs(u) <= r && Math.abs(v) <= r && y >= -1 && y <= CallistoBaseLayout.OUTPOST_UP);
                        if (k == Kind.CHEST_OUTPOST) chests++;
                    }
            assertEquals(1, chests);
        }
    }
}
