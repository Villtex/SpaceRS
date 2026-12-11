package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import de.spacers.world.SulfurMineLayout.Kind;

class SulfurMineLayoutTest {
    static final int R = SulfurMineLayout.REACH;

    private static int rooms(SulfurMineLayout p, int kind) {
        int n = 0;
        for (int[] row : p.room) for (int k : row) if (k == kind) n++;
        return n;
    }

    @Test
    void everySeedGivesAValidNet() {
        Set<Integer> geyserSides = new HashSet<>(), geyserRows = new HashSet<>();
        int loops = 0;
        for (long seed = 0; seed < 300; seed++) {
            SulfurMineLayout p = new SulfurMineLayout(seed * 7919 + 1, (int) (seed % 21), (int) (seed % 9) - 4);
            assertTrue(p.valid, "seed " + seed);
            assertEquals(1, rooms(p, SulfurMineLayout.GEYSER_ROOM));
            assertEquals(2, rooms(p, SulfurMineLayout.SPAWNER_ROOM));
            int all = SulfurMineLayout.NI * (2 * SulfurMineLayout.NJ + 1) - rooms(p, SulfurMineLayout.NO_ROOM);
            assertTrue(all >= 4 && all <= 5, "chambers " + all);
            int[][] dist = p.distances();
            int nodes = 0, edges = 0;
            for (int i = 0; i < SulfurMineLayout.NI; i++) {
                for (int j = 0; j <= 2 * SulfurMineLayout.NJ; j++) {
                    if (p.node[i][j]) {
                        nodes++;
                        assertTrue(dist[i][j] >= 0, "node not reached");
                    }
                    if (p.edgeU[i][j]) edges++;
                    if (p.edgeV[i][j]) edges++;
                    if (p.room[i][j] == SulfurMineLayout.GEYSER_ROOM) {
                        geyserSides.add(Integer.signum(j - SulfurMineLayout.NJ));
                        geyserRows.add(i);
                    }
                }
            }
            if (edges >= nodes) loops++;
        }
        assertEquals(3, geyserSides.size(), "geyser left, ahead and right");
        assertTrue(geyserRows.size() >= 3, "geyser at several distances");
        assertTrue(loops > 150, "loops in most nets: " + loops);
    }

    /** Plan cell with the mirror undone, so (u, y, v) are the plan's own coordinates. */
    private static Kind at(SulfurMineLayout p, int u, int y, int v) {
        return p.kind(u, y, p.mirror ? -v : v);
    }

    private static boolean passable(Kind k) {
        return k == Kind.AIR || k == Kind.RAIL_U || k == Kind.RAIL_V || k == Kind.RAIL_UP || k == Kind.LADDER || k == Kind.LANTERN;
    }

    @Test
    void everythingInTheMineIsReachableFromThePortal() {
        for (long seed = 0; seed < 12; seed++) {
            SulfurMineLayout p = new SulfurMineLayout(seed * 104729 + 5, (int) (seed * 2), -3);
            Set<Long> seen = new HashSet<>();
            ArrayDeque<int[]> queue = new ArrayDeque<>();
            queue.add(new int[] {1, 0, 0});
            seen.add(key(1, 0, 0));
            while (!queue.isEmpty()) {
                int[] c = queue.poll();
                for (int[] d : new int[][] {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}}) {
                    int u = c[0] + d[0], y = c[1] + d[1], v = c[2] + d[2];
                    if (u < 1 || Math.abs(u) > R || Math.abs(v) > R || y < -SulfurMineLayout.DOWN || y > SulfurMineLayout.UP) continue;
                    if (!seen.add(key(u, y, v)) || !passable(at(p, u, y, v))) continue;
                    queue.add(new int[] {u, y, v});
                }
            }
            int spawners = 0, chests = 0, vents = 0;
            for (int u = 0; u <= R; u++) {
                for (int v = -R; v <= R; v++) {
                    for (int y = -SulfurMineLayout.DOWN; y <= 0; y++) {
                        Kind k = at(p, u, y, v);
                        if (k != Kind.SPAWNER && k != Kind.CHEST && k != Kind.VENT) continue;
                        boolean reached = seen.contains(key(u, y + 1, v)) && passable(at(p, u, y + 1, v));
                        assertTrue(reached, k + " at " + u + " " + y + " " + v + " seed " + seed);
                        if (k == Kind.SPAWNER) spawners++;
                        if (k == Kind.CHEST) chests++;
                        if (k == Kind.VENT) vents++;
                    }
                }
            }
            int rubble = 0;
            for (int u = 0; u <= R; u++) for (int v = -R; v <= R; v++) if (at(p, u, SulfurMineLayout.LEVEL, v) == Kind.RUBBLE) rubble++;
            assertTrue(rubble >= 2 * 3 * p.stubs.size(), "a collapse at every stub's end: " + rubble);
            assertEquals(2, spawners);
            assertEquals(1, vents);
            assertTrue(chests >= 4, "chests " + chests);
            // the shaft leads up to the ground under the head frame
            assertTrue(seen.contains(key(SulfurMineLayout.SHAFT, p.rise - 1, 1)), "shaft top, seed " + seed);
            assertEquals(Kind.NONE, at(p, SulfurMineLayout.SHAFT, p.rise, 1), "shaft open at the top");
            assertEquals(Kind.FRAME, at(p, SulfurMineLayout.SHAFT + 2, p.rise, 0), "collar");
            // the head frame: unbroken legs, the sheave on the deck, the strut down to the ground, the rope into the shaft
            int top = p.rise, f = SulfurMineLayout.SHAFT;
            for (int h = 1; h <= 10; h++) assertEquals(Kind.POST, at(p, f + 2, top + h, 2), "leg at " + h);
            assertEquals(Kind.GRINDSTONE, at(p, f, top + 14, 0));
            assertEquals(Kind.FRAME, at(p, f, top + 12, 0), "sheave rests on the deck");
            for (int k = 1; k <= 9; k++) assertEquals(Kind.STRUT, at(p, f - 2 - k, top + 10 - k, -2), "strut " + k);
            assertEquals(Kind.CHAIN, at(p, f, top, 0), "rope through the collar");
            assertEquals(Kind.CHAIN, at(p, f, top - 3, 0), "rope in the shaft");
        }
    }

    private static long key(int u, int y, int v) {
        return ((long) (u + 512) << 20) | ((long) (y + 512) << 10) | (v + 512);
    }

    @Test
    void machineHouseIsAirtight() {
        for (long seed = 0; seed < 4; seed++) {
            SulfurMineLayout p = new SulfurMineLayout(seed, 6, (int) seed * 3 - 5);
            int u0 = SulfurMineLayout.HOUSE_U, v0 = SulfurMineLayout.HOUSE_V, y0 = SulfurMineLayout.HY + 1 + p.houseY;
            Set<Long> seen = new HashSet<>();
            ArrayDeque<int[]> queue = new ArrayDeque<>();
            queue.add(new int[] {u0, y0, v0});
            seen.add(key(u0, y0, v0));
            int inside = 0;
            while (!queue.isEmpty()) {
                int[] c = queue.poll();
                inside++;
                for (int[] d : new int[][] {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}}) {
                    int u = c[0] + d[0], y = c[1] + d[1], v = c[2] + d[2];
                    Kind k = at(p, u, y, v);
                    assertTrue(k != Kind.NONE, "leak at " + u + " " + y + " " + v);
                    boolean open = k == Kind.AIR || k == Kind.CARPET || k == Kind.BUTTON_NEG || k == Kind.BUTTON_POS;
                    if (open && seen.add(key(u, y, v))) queue.add(new int[] {u, y, v});
                }
            }
            assertTrue(inside > 60 && inside < 200, "room " + inside);
        }
    }
}
