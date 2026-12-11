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
    void cleopatrasInnerBasinIsLevelAndWalled() {
        for (long salt : new long[] {SALT, 1, -987_654_321L}) {
            double lo = 1e9, hi = -1e9;
            for (int dx = -30; dx <= 30; dx += 3) {
                for (int dz = -30; dz <= 30; dz += 3) {
                    if (dx * dx + dz * dz > 30 * 30) continue;
                    double h = VenusTerrain.height(VenusTerrain.CLEO_X + dx, VenusTerrain.CLEO_Z + dz, salt);
                    lo = Math.min(lo, h);
                    hi = Math.max(hi, h);
                }
            }
            assertTrue(hi - lo < 5, "basin floor " + lo + ".." + hi);
            double rim = VenusTerrain.height(VenusTerrain.CLEO_X - 45, VenusTerrain.CLEO_Z, salt);
            assertTrue(rim > hi + 8, "west wall " + rim + " over " + hi);
        }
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

    @Test
    void smallConesStandInThePlainsWithACrater() {
        int cones = 0;
        for (int x = -20_000; x < 20_000; x += 2_500) {
            for (VenusTerrain.Vent v : VenusTerrain.vents(x, 2_000, SALT)) {
                if (v.r() > 100) continue;
                cones++;
                double top = 0;
                for (int a = 0; a < 360; a += 30) {
                    double d = 1.3 * v.crater(), t = Math.toRadians(a);
                    top = Math.max(top, VenusTerrain.height((int) (v.x() + d * Math.cos(t)), (int) (v.z() + d * Math.sin(t)), SALT));
                }
                double floor = VenusTerrain.height((int) v.x(), (int) v.z(), SALT);
                assertTrue(top > floor + 3, "cone crater " + floor + " / rim " + top);
            }
        }
        assertTrue(cones >= 3, "cones " + cones);
    }

    @Test
    void conesNearIshtarAreWholeOrAbsent() {
        // only about one cone per world lies on Ishtar's edge (1.7 · RX from its middle): look in many worlds; every
        // point such a cone reaches must see it, or it is cut in half
        int checked = 0;
        for (long salt = 0; salt < 300; salt++) {
            for (int z = -22_500; z <= -7_500; z += 2_500) {
                for (int x = -10_000; x <= 10_000; x += 2_500) {
                    for (VenusTerrain.Vent v : VenusTerrain.vents(x + 1_250, z + 1_250, salt)) {
                        double edge = Math.hypot(v.x() - VenusTerrain.ISHTAR_X, (v.z() - VenusTerrain.ISHTAR_Z) * VenusTerrain.ISHTAR_RX / VenusTerrain.ISHTAR_RZ);
                        if (v.r() > 100 || Math.abs(edge - 1.7 * VenusTerrain.ISHTAR_RX) > 2.2 * v.r()) continue;
                        checked++;
                        for (int a = 0; a < 360; a += 45) {
                            double t = Math.toRadians(a), d = 2.2 * v.r();
                            assertTrue(VenusTerrain.vents((int) (v.x() + d * Math.cos(t)), (int) (v.z() + d * Math.sin(t)), salt).contains(v),
                                    "salt " + salt + ": cone at " + (int) v.x() + ", " + (int) v.z() + " missing at angle " + a);
                        }
                    }
                }
            }
        }
        assertTrue(checked >= 20, "cones on the edge " + checked);
    }

    @Test
    void geyserFieldsAreRareAndSmall() {
        java.util.List<int[]> all = new java.util.ArrayList<>();
        VenusTerrain.geysers(0, 0, 11_999, 11_999, 7, all);
        assertTrue(all.size() > 100 && all.size() < 600, "geysers " + all.size());
        java.util.List<int[]> one = new java.util.ArrayList<>();
        VenusTerrain.geysers(0, 0, 15, 15, 7, one);
        for (int[] g : one) assertTrue(g[0] >= 0 && g[0] <= 15 && g[1] >= 0 && g[1] <= 15);
    }
}
