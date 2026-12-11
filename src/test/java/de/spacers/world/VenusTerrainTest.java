package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VenusTerrainTest {
    static final long SALT = 42;

    @Test
    void heightsStayInTheWorldAndPlainsDominate() {
        int plains = 0, n = 0;
        for (int x = -47_500; x < 47_500; x += 307) {
            for (int z = -23_750; z < 23_750; z += 307) {
                double h = VenusTerrain.height(x, z, SALT);
                assertTrue(h > 30 && h <= 310, "height " + h + " at " + x + " " + z);
                n++;
                if (h < 80) plains++;
            }
        }
        assertTrue(plains > n / 2, plains + " of " + n + " below y 80");
    }

    @Test
    void maatMonsHasLavaInItsSummitCrater() {
        int x = (int) VenusTerrain.MAAT_X, z = (int) VenusTerrain.MAAT_Z;
        assertEquals(VenusTerrain.LAVA, VenusTerrain.region(x, z, SALT));
        double floor = VenusTerrain.height(x, z, SALT), rim = VenusTerrain.height(x + (int) VenusTerrain.CALDERA_R + 5, z, SALT);
        assertTrue(floor > 190 && rim > floor + 8, "floor " + floor + ", rim " + rim);
    }

    @Test
    void maxwellMontesReachesBuildHeightUnderMetalFrost() {
        double top = 0;
        int frost = 0;
        for (int x = 3_000; x < 5_000; x += 23) {
            for (int z = -17_000; z < -13_000; z += 23) {
                top = Math.max(top, VenusTerrain.height(x, z, SALT));
                if (VenusTerrain.region(x, z, SALT) == VenusTerrain.FROST) frost++;
            }
        }
        assertTrue(top > 290, "top " + top);
        assertTrue(frost > 100, "frost samples " + frost);
        double plateau = VenusTerrain.height((int) VenusTerrain.ISHTAR_X, (int) VenusTerrain.ISHTAR_Z, SALT);
        assertTrue(plateau > 135 && plateau < 170, "Lakshmi " + plateau);
    }

    @Test
    void channelsKeepTheirWidthThroughTheBends() {
        // per stretch of 100 columns: cut area / length of the centre line = width, the same in straight parts and bends
        VenusTerrain.Spot s = new VenusTerrain.Spot();
        double min = 1e9, max = 0, area = 0, length = 0, last = Double.NaN;
        for (int u = 200; u < 2_800; u++) {
            int lo = Integer.MAX_VALUE, hi = Integer.MIN_VALUE;
            for (int v = -400; v <= 400; v++) {
                if (VenusTerrain.channel(u, v, 0, 0, 0, 3_000, 12, 4, 7, false, s) > 2) {
                    area++;
                    lo = Math.min(lo, v);
                    hi = Math.max(hi, v);
                }
            }
            double mid = (lo + hi) / 2.0;
            if (!Double.isNaN(last)) length += Math.hypot(1, mid - last);
            last = mid;
            if (u % 100 == 99) {
                min = Math.min(min, area / length);
                max = Math.max(max, area / length);
                area = 0;
                length = 0;
            }
        }
        assertTrue(min > 11.5 && max < 14.5, "width " + min + ".." + max);
    }
}
