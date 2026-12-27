package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Set;

import de.spacers.world.TritonTerrain.Ground;
import org.junit.jupiter.api.Test;

class TritonTerrainTest {
    static final long SALT = 42;

    private static TritonTerrain.Column at(double x, double z) {
        return TritonTerrain.at((int) x, (int) z, SALT);
    }

    @Test
    void everyGroundShowsAndHeightsStayInTheWorld() {
        EnumMap<Ground, Integer> count = new EnumMap<>(Ground.class);
        int[] region = new int[4];
        int all = 0;
        for (int x = -9_250; x < 9_250; x += 29) {
            for (int z = -4_625; z < 4_625; z += 29) {
                TritonTerrain.Column c = at(x, z);
                assertTrue(c.height() > 45 && c.height() < 150, "height " + c.height() + " at " + x + " " + z);
                count.merge(c.ground(), 1, Integer::sum);
                region[c.region()]++;
                all++;
            }
        }
        System.out.println(count + " " + java.util.Arrays.toString(region) + " of " + all);
        assertEquals(Ground.values().length, count.size());
        assertTrue(region[TritonTerrain.CAP] > 0.3 * all && region[TritonTerrain.MELON] > 0.1 * all && region[TritonTerrain.PLAINS] > 0.08 * all && region[TritonTerrain.UNSEEN] > 0.25 * all);
        assertTrue(count.get(Ground.CLEAR) > 0.02 * all && count.get(Ground.CLEAR) < 0.12 * all, "windows");
    }

    /** The named places lie where the gazetteer has them. */
    @Test
    void landmarks() {
        assertTrue(at(TritonTerrain.LEVIATHAN_X - 30, TritonTerrain.LEVIATHAN_Z - 30).height() < at(TritonTerrain.LEVIATHAN_X - 110, TritonTerrain.LEVIATHAN_Z - 30).height() - 18, "Leviathan is deep");
        for (double[] w : TritonTerrain.WALLED) { // dead flat
            int floor = at(w[0], w[1]).height();
            for (int a = 0; a < 360; a += 5) {
                TritonTerrain.Column c = at(w[0] + 0.4 * w[3] * Math.cos(Math.toRadians(a)), w[1] + 0.4 * w[3] * Math.sin(Math.toRadians(a)));
                if (c.ground() == Ground.LAVA || c.ground() == Ground.CLEAR) assertTrue(c.height() <= floor + 1, "floor at " + w[0]);
            }
        }
        assertEquals(Ground.THOLIN, at(3_494, 1_259).ground()); // Zin
        assertEquals(Ground.NITROGEN, at(3_494 + 135, 1_259 + 40).ground()); // and its halo
        assertEquals(TritonTerrain.CAP, at(-26, 2_700).region());
        assertEquals(TritonTerrain.MELON, at(-1_285, -925).region()); // Bubembe Regio
        assertEquals(TritonTerrain.PLAINS, at(1_747, -591).region()); // Cipango Planum
        assertEquals(TritonTerrain.UNSEEN, at(-8_000, 0).region());
        double high = 0, low = 999;
        for (int x = -900; x < -700; x++) for (int z = -900; z < -800; z++) {
            high = Math.max(high, at(x, z).height());
            low = Math.min(low, at(x, z).height());
        }
        assertTrue(high - low > 14 && high - low < 40, "kettles " + (high - low));
    }

    /** The horn: a round place without a step under Neptune's son, and only the way round and round leads there, wide enough to walk. */
    @Test
    void theHornWindsInToALevelPlace() {
        int n = 70, w = 2 * n + 1;
        for (long salt : new long[] {0, 77, -5_555_555L}) {
            int[][] high = new int[w][w], steps = new int[w][w];
            for (int i = 0; i < w; i++) for (int j = 0; j < w; j++) {
                TritonTerrain.Column c = TritonTerrain.at(TritonTerrain.HORN_X + i - n, TritonTerrain.HORN_Z + j - n, salt);
                high[i][j] = c.height();
                if (Math.hypot(i - n, j - n) > TritonTerrain.HORN_IN - 3) continue;
                assertEquals(TritonTerrain.HORN_Y, c.height());
                assertEquals(Ground.CLEAR, c.ground());
                assertEquals(TritonTerrain.HORN_ICE, c.cover());
            }
            java.util.ArrayDeque<int[]> todo = new java.util.ArrayDeque<>(java.util.List.of(new int[] {n + 66, n}));
            steps[n + 66][n] = 1;
            while (!todo.isEmpty()) {
                int[] at = todo.poll();
                for (int[] d : new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                    int i = at[0] + d[0], j = at[1] + d[1];
                    if (i < 1 || j < 1 || i >= w - 1 || j >= w - 1 || steps[i][j] > 0) continue;
                    boolean room = true; // two blocks wide everywhere, and never more than a step up
                    for (int a = -1; a <= 1; a++) for (int b = -1; b <= 1; b++) room &= Math.abs(high[i + a][j + b] - high[at[0]][at[1]]) <= 2;
                    if (!room) continue;
                    steps[i][j] = steps[at[0]][at[1]] + 1;
                    todo.add(new int[] {i, j});
                }
            }
            assertTrue(steps[n][n] > 250, "the way in, blocks: " + steps[n][n]);
        }
    }

    /** Every fan points to the north-east, its vent at the south-western tip. */
    @Test
    void fansBlowNorthEast() {
        Set<TritonGeysers.Vent> dead = new HashSet<>();
        for (int x = -9_000; x < 9_000; x += 320) for (int z = 1_000; z < 4_500; z += 320) for (TritonGeysers.Fan f : TritonGeysers.fans(x, z)) {
            assertTrue(f.cos() > 0.4 && f.sin() < -0.4);
            if (!f.vent().alive()) dead.add(f.vent());
            assertTrue(TritonGeysers.soot(f.vent().x() + 40 * f.cos(), f.vent().z() + 40 * f.sin()) > 0.3);
        }
        assertTrue(dead.size() > 70 && dead.size() < 160, "dead vents " + dead.size());
        for (TritonGeysers.Vent v : dead) {
            assertNotNull(TritonGeysers.ventOver(v.x(), v.z()));
            assertEquals(TritonTerrain.CAP, at(v.x(), v.z()).region());
        }
    }

    /** Whoever falls into a funnel, a pit, a kettle, a lake or a crack gets out with jumps of two blocks. */
    @Test
    void nobodyIsTrapped() {
        for (TritonGeysers.Vent v : TritonGeysers.GREAT) climbs(v.x(), v.z(), 60);
        for (TritonGeysers.Fan f : TritonGeysers.fans(-2_000, 3_000)) climbs(f.vent().x(), f.vent().z(), 60);
        for (double[] c : TritonTerrain.CHAINS) for (int i = 0; i < 7; i++) {
            double n = Math.hypot(c[2] - c[0], c[3] - c[1]);
            climbs(c[0] + (c[2] - c[0]) / n * i * TritonTerrain.PIT_STEP, c[1] + (c[3] - c[1]) / n * i * TritonTerrain.PIT_STEP, 50);
        }
        climbs(TritonTerrain.LEVIATHAN_X - 20, TritonTerrain.LEVIATHAN_Z - 20, 160);
        for (double[] w : TritonTerrain.WALLED) climbs(w[0], w[1], (int) w[2] + 60);
        for (double[] c : TritonTerrain.CRACKS) climbs(c[0], c[1], 230);
        climbs(1_259, -1_336, 60);
        for (int i = 0; i < 12; i++) climbs(-1_300 + 47 * i, -500 + 31 * i, 120);
        for (int i = 0; i < 12; i++) climbs(-7_000 + 170 * i, -900 + 90 * i, 200);
    }

    /** Breadth first in steps of at most two blocks up, until {@code far} blocks away. */
    private static void climbs(double fromX, double fromZ, int far) {
        int x0 = (int) fromX, z0 = (int) fromZ;
        ArrayDeque<int[]> todo = new ArrayDeque<>();
        Set<Long> seen = new HashSet<>();
        todo.add(new int[] {x0, z0, at(x0, z0).height()});
        seen.add((long) x0 << 32 ^ z0 & 0xFFFFFFFFL);
        while (!todo.isEmpty()) {
            int[] c = todo.poll();
            if (Math.max(Math.abs(c[0] - x0), Math.abs(c[1] - z0)) >= far) return;
            for (int[] d : new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                int x = c[0] + d[0], z = c[1] + d[1], h = at(x, z).height();
                if (h - c[2] <= 2 && seen.add((long) x << 32 ^ z & 0xFFFFFFFFL)) todo.add(new int[] {x, z, h});
            }
        }
        throw new AssertionError("no way out from " + x0 + " " + z0);
    }
}
