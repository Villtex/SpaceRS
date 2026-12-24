package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.EnumMap;

import de.spacers.world.TitanTerrain.Column;
import de.spacers.world.TitanTerrain.Ground;
import org.junit.jupiter.api.Test;

class TitanTerrainTest {
    static final long SALT = 42;

    @Test
    void everyGroundAndSurfaceShows() {
        EnumMap<Ground, Integer> count = new EnumMap<>(Ground.class);
        int[] regions = new int[4];
        int all = 0;
        for (int x = -17_500; x < 17_500; x += 61) {
            for (int z = -8_750; z < 8_750; z += 61) {
                Column c = TitanTerrain.at(x, z, SALT);
                assertTrue(c.height() > 5 && c.height() < 260, "height " + c.height() + " at " + x + " " + z);
                count.merge(c.ground(), 1, Integer::sum);
                regions[c.region()]++;
                all++;
            }
        }
        System.out.println(count + " of " + all + ", regions " + java.util.Arrays.toString(regions));
        assertEquals(Ground.values().length, count.size());
        assertTrue(count.get(Ground.SAND) > 0.06 * all && count.get(Ground.SAND) < 0.25 * all, "sand");
        for (int r : regions) assertTrue(r > 0.02 * all, "region " + r);
    }

    /** Methane must not stand higher than the ground or methane next to it, or it runs out as soon as a block changes. */
    @Test
    void methaneIsHeldIn() {
        int canyons = heldIn(11_000, -7_650, 1_480, 1_150, SALT), kraken = heldIn(4_300, -6_700, 900, 700, SALT), ontario = heldIn(17_050, 6_700, 300, 600, SALT);
        assertTrue(canyons > 60_000 && kraken > 200_000 && ontario > 40_000, canyons + " " + kraken + " " + ontario);
        for (long salt = 1; salt <= 3; salt++) { // round the seas, where a lake may come too close to a shore
            int lakes = heldIn(-3_000, -7_000, 900, 600, salt);
            assertTrue(lakes > 10_000, "lakes " + lakes);
            heldIn(3_300, -7_900, 700, 500, salt);
            heldIn(9_900, -7_300, 700, 500, salt);
        }
    }

    private static int heldIn(int x0, int z0, int w, int d, long salt) {
        Column[][] c = new Column[w][d];
        for (int x = 0; x < w; x++) for (int z = 0; z < d; z++) c[x][z] = TitanTerrain.at(x0 + x, z0 + z, salt);
        int wet = 0;
        for (int x = 1; x < w - 1; x++) {
            for (int z = 1; z < d - 1; z++) {
                if (!c[x][z].wet()) continue;
                wet++;
                for (Column n : new Column[] {c[x + 1][z], c[x - 1][z], c[x][z + 1], c[x][z - 1]})
                    assertTrue(n.top() >= c[x][z].level(), "methane " + c[x][z].level() + " over " + n.top() + " at " + (x0 + x) + " " + (z0 + z));
            }
        }
        return wet;
    }

    /** Mithrim is the highest mountain, Doom Mons stands 70 blocks over the plain beside a dry pit as deep; the seas are where they belong. */
    @Test
    void landmarks() {
        assertTrue(top(TitanTerrain.MITHRIM_X, TitanTerrain.MITHRIM_Z, 500) > 175, "Mithrim " + top(TitanTerrain.MITHRIM_X, TitanTerrain.MITHRIM_Z, 500));
        assertTrue(top(TitanTerrain.MITHRIM_X, TitanTerrain.MITHRIM_Z, 500) > top(TitanTerrain.XANADU_X, TitanTerrain.XANADU_Z, 1_500));
        int doom = top(TitanTerrain.DOOM_X, TitanTerrain.DOOM_Z, 60);
        assertTrue(doom > 135 && doom < 160, "Doom " + doom);
        Column pit = TitanTerrain.at((int) TitanTerrain.SOTRA_X, (int) TitanTerrain.SOTRA_Z, SALT);
        assertTrue(pit.height() < 20 && !pit.wet(), "Sotra " + pit);
        assertEquals(Ground.SAND, TitanTerrain.at((int) TitanTerrain.SELK_X, (int) TitanTerrain.SELK_Z, SALT).ground());
        for (int[] sea : new int[][] {{5_080, -6_050}, {10_889, -7_680}, {2_042, -8_270}, {17_190, 7_000}}) assertTrue(TitanTerrain.at(sea[0], sea[1], SALT).wet() || TitanTerrain.at(sea[0] + 70, sea[1], SALT).wet(), "sea " + sea[0]);
        for (int x = -17_500; x < 16_500; x += 37) for (int z = -4_000; z < 8_750; z += 37) assertTrue(!TitanTerrain.at(x, z, SALT).wet(), "methane at " + x + " " + z);
    }

    private static int top(double cx, double cz, int reach) {
        int top = 0;
        for (int x = -reach; x <= reach; x += 3) for (int z = -reach; z <= reach; z += 3) top = Math.max(top, TitanTerrain.at((int) cx + x, (int) cz + z, SALT).height());
        return top;
    }

    /** Dunes 90 to 140 blocks apart and 15 to 25 high, running along the equator. */
    @Test
    void dunes() {
        int crests = 0, lines = 0;
        for (int x = -17_400; x < -14_800; x += 200) {
            boolean up = false;
            int low = 999, high = 0;
            for (int z = 300; z < 1_700; z++) {
                Column c = TitanTerrain.at(x, z, SALT);
                if (c.region() == TitanTerrain.HIGHLANDS) continue;
                low = Math.min(low, up ? 999 : c.height());
                high = Math.max(high, up ? c.height() : 0);
                if (!up && c.height() > low + 9) {
                    up = true;
                    high = c.height();
                    crests++;
                } else if (up && c.height() < high - 9) {
                    up = false;
                    low = c.height();
                }
            }
            lines++;
        }
        double apart = lines * 1_400.0 / crests;
        assertTrue(apart > 90 && apart < 145, "dunes " + apart + " apart");
    }

    /** From the methane in Vid Flumina one can walk up a head onto the plateau, 30 and more blocks higher, jumping at most two blocks. */
    @Test
    void canyonsCanBeLeft() {
        int x0 = 11_000, z0 = -7_700, w = 1_500, d = 1_250;
        int[][] h = new int[w][d];
        for (int x = 0; x < w; x++) for (int z = 0; z < d; z++) h[x][z] = TitanTerrain.at(x0 + x, z0 + z, SALT).height();
        int sx = 11_700 - x0, sz = -7_095 - z0;
        while (h[sx][sz] >= TitanTerrain.SEA) sz++;
        int wall = 0;
        for (int i = -25; i <= 25; i++) for (int k = -25; k <= 25; k++) wall = Math.max(wall, h[sx + i][sz + k] - h[sx][sz]);
        assertTrue(wall > 30, "wall " + wall);
        assertTrue(climbs(h, sx, sz, TitanTerrain.SEA + 31), "no way out of the canyon");
    }

    /** Every small lake has a beach: from its deepest place one can walk out onto the plain. */
    @Test
    void lakesCanBeLeft() {
        int w = 1_100, d = 800, lakes = 0;
        int[][] h = new int[w][d], level = new int[w][d];
        for (int x = 0; x < w; x++) {
            for (int z = 0; z < d; z++) {
                Column c = TitanTerrain.at(x - 3_000, z - 7_400, SALT);
                h[x][z] = c.height();
                level[x][z] = c.wet() ? c.level() : 0;
            }
        }
        for (int x = 100; x < w - 100; x += 3) {
            for (int z = 100; z < d - 100; z += 3) {
                if (level[x][z] == 0) continue;
                int deepX = x, deepZ = z, up = level[x][z] + 5;
                for (int i = -90; i <= 90; i++) for (int k = -90; k <= 90; k++) {
                    if (level[x + i][z + k] != level[x][z]) continue;
                    if (h[x + i][z + k] < h[deepX][deepZ]) {
                        deepX = x + i;
                        deepZ = z + k;
                    }
                }
                assertTrue(climbs(h, deepX, deepZ, up), "no way out of the lake at " + (x - 3_000) + " " + (z - 7_400));
                lakes++;
                for (int i = -90; i <= 90; i++) for (int k = -90; k <= 90; k++) level[x + i][z + k] = 0; // done with this one
            }
        }
        assertTrue(lakes >= 5, "lakes " + lakes);
    }

    /** Falls do not hurt on Titan, so somebody will jump into Sotra Patera: there is a way up again. */
    @Test
    void thePitCanBeLeft() {
        int r = 100;
        int[][] h = new int[2 * r][2 * r];
        for (int x = 0; x < 2 * r; x++) for (int z = 0; z < 2 * r; z++) h[x][z] = TitanTerrain.at((int) TitanTerrain.SOTRA_X - r + x, (int) TitanTerrain.SOTRA_Z - r + z, SALT).height();
        assertTrue(climbs(h, r, r, 78), "no way out of the pit");
    }

    /** Whether one gets from x/z up to {@code goal} on foot, jumping at most two blocks at a time. */
    private static boolean climbs(int[][] h, int sx, int sz, int goal) {
        boolean[][] seen = new boolean[h.length][h[0].length];
        ArrayDeque<int[]> open = new ArrayDeque<>();
        open.add(new int[] {sx, sz});
        seen[sx][sz] = true;
        while (!open.isEmpty()) {
            int[] p = open.poll();
            if (h[p[0]][p[1]] >= goal) return true;
            for (int[] s : new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                int x = p[0] + s[0], z = p[1] + s[1];
                if (x < 0 || z < 0 || x >= h.length || z >= h[0].length || seen[x][z] || h[x][z] > h[p[0]][p[1]] + 2) continue;
                seen[x][z] = true;
                open.add(new int[] {x, z});
            }
        }
        return false;
    }
}
