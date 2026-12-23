package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import org.junit.jupiter.api.Test;

class GanymedeTerrainTest {
    static final long SALT = 42;

    @Test
    void heightsStayInTheWorldAndEveryKindOfLandShows() {
        int all = 0;
        int[] regions = new int[4];
        Map<GanymedeTerrain.Ground, Integer> grounds = new EnumMap<>(GanymedeTerrain.Ground.class);
        for (int x = -18_750; x < 18_750; x += 97) {
            for (int z = -9_375; z < 9_375; z += 97) {
                GanymedeTerrain.Point p = GanymedeTerrain.at(x, z, SALT);
                assertTrue(p.height() > -10 && p.height() < 220, "height " + p.height() + " at " + x + " " + z);
                all++;
                regions[p.region()]++;
                grounds.merge(p.ground(), 1, Integer::sum);
            }
        }
        for (int r = 0; r < 4; r++) assertTrue(regions[r] > 0.03 * all, "region " + r + ": " + regions[r] + " of " + all);
        assertEquals(GanymedeTerrain.Ground.values().length, grounds.size(), grounds.toString());
    }

    @Test
    void galileoRegioIsDark() {
        int dark = 0, all = 0;
        for (int dx = -1_500; dx <= 1_500; dx += 100) {
            for (int dz = -900; dz <= 1_500; dz += 100) { // the frost cap begins further north
                all++;
                if (GanymedeTerrain.region((int) GanymedeTerrain.GALILEO[0] + dx, (int) GanymedeTerrain.GALILEO[1] + dz, SALT) == GanymedeTerrain.DARK) dark++;
            }
        }
        assertTrue(dark > 0.75 * all, dark + " of " + all);
    }

    /** Across Uruk Sulcus: tilted blocks, higher than one can jump, with a steep and a gentle side. */
    @Test
    void urukSulcusIsTiltedBlocks() {
        GanymedeTerrain.Band u = GanymedeTerrain.BANDS[14];
        double lo = 999, hi = -999, up = 0, down = 0, last = Double.NaN;
        for (int v = -400; v <= 400; v++) {
            double h = GanymedeTerrain.height((int) (u.x() - v * u.sin()), (int) (u.z() + v * u.cos()), SALT);
            lo = Math.min(lo, h);
            hi = Math.max(hi, h);
            if (h > last + 0.05) up++;
            if (h < last - 0.05) down++;
            last = h;
        }
        assertTrue(hi - lo > 18, "relief " + (hi - lo));
        assertTrue(Math.max(up, down) > 1.5 * Math.min(up, down), "up " + up + " down " + down);
    }

    /** Arbela Sulcus is smooth ice, and somewhere in it a rift is open, deep enough to climb down into. */
    @Test
    void arbelaSulcusHasOpenRifts() {
        GanymedeTerrain.Band a = GanymedeTerrain.BANDS[15];
        int smooth = 0, all = 0;
        double deepest = 0;
        for (int u = -1_500; u <= 1_500; u += 5) {
            for (int v = -150; v <= 150; v += 5) {
                GanymedeTerrain.Point p = GanymedeTerrain.at((int) (a.x() + u * a.cos() - v * a.sin()), (int) (a.z() + u * a.sin() + v * a.cos()), SALT);
                all++;
                if (p.ground() == GanymedeTerrain.Ground.SMOOTH) smooth++;
                if (p.ground() == GanymedeTerrain.Ground.RIFT) deepest = Math.max(deepest, p.cap() - p.height());
            }
        }
        assertTrue(smooth > 0.6 * all, smooth + " of " + all);
        assertTrue(deepest > 35, "deepest " + deepest);
    }

    /** Whoever climbs or falls into a rift of Arbela Sulcus can walk out again, in steps of at most two blocks (the jump there). */
    @Test
    void oneCanWalkOutOfTheRifts() {
        GanymedeTerrain.Band a = GanymedeTerrain.BANDS[15];
        int rifts = 0;
        for (int u = -1_500; u <= 1_500; u += 20) {
            for (int v = -150; v <= 150; v += 4) {
                int x = (int) (a.x() + u * a.cos() - v * a.sin()), z = (int) (a.z() + u * a.sin() + v * a.cos());
                GanymedeTerrain.Point p = GanymedeTerrain.at(x, z, SALT);
                if (p.ground() != GanymedeTerrain.Ground.RIFT || p.cap() - p.height() < 38) continue;
                rifts++;
                assertTrue(leadsOut(x, z, p.cap() - 3), "no way out of the rift at " + x + " " + z);
            }
        }
        assertTrue(rifts > 3, "rifts " + rifts);
    }

    private static boolean leadsOut(int x0, int z0, double rim) {
        Queue<int[]> open = new ArrayDeque<>(List.of(new int[] {x0, z0}));
        Set<Long> seen = new HashSet<>();
        while (!open.isEmpty() && seen.size() < 40_000) {
            int[] c = open.poll();
            double h = Math.floor(GanymedeTerrain.height(c[0], c[1], SALT));
            if (h >= rim) return true;
            for (int[] d : new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                int x = c[0] + d[0], z = c[1] + d[1];
                if (Math.floor(GanymedeTerrain.height(x, z, SALT)) - h <= 2 && seen.add((long) x << 32 | z & 0xFFFFFFFFL)) open.add(new int[] {x, z});
            }
        }
        return false;
    }

    @Test
    void frostLiesOnThePolesAndOsirisIsFreshIce() {
        double[] o = GanymedeTerrain.OSIRIS;
        assertEquals(GanymedeTerrain.Ground.FROST, GanymedeTerrain.at((int) (o[0] + 1.3 * o[2]), (int) o[1], SALT).ground());
        assertTrue(GanymedeTerrain.height((int) o[0] + 60, (int) o[1], SALT) < GanymedeTerrain.height((int) o[0] + (int) o[2], (int) o[1], SALT) - 10);
        int[] frost = new int[2];
        for (int x = -18_000; x < 18_000; x += 150)
            for (int i = 0; i < 2; i++) if (GanymedeTerrain.at(x, i == 0 ? -500 : -8_500, SALT).ground() == GanymedeTerrain.Ground.FROST) frost[i]++;
        assertTrue(frost[1] > 0.5 * 240 && frost[0] < 0.25 * 240, "equator " + frost[0] + " pole " + frost[1]);
    }
}
