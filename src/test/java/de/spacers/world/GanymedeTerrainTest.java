package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GanymedeTerrainTest {
    static final long SALT = 42;

    @Test
    void heightsStayInTheWorldAndBothFacesShow() {
        int all = 0, dark = 0, bright = 0, polar = 0;
        for (int x = -18_750; x < 18_750; x += 97) {
            for (int z = -5_000; z < 5_000; z += 97) {
                GanymedeTerrain.Point p = GanymedeTerrain.at(x, z, SALT);
                assertTrue(p.height() > 20 && p.height() < 200, "height " + p.height() + " at " + x + " " + z);
                all++;
                if (p.region() == GanymedeTerrain.DARK) dark++;
                if (p.region() == GanymedeTerrain.BRIGHT) bright++;
                if (p.region() == GanymedeTerrain.POLAR) polar++;
            }
        }
        System.out.println("dark " + 100 * dark / all + " % bright " + 100 * bright / all + " % polar " + 100 * polar / all + " %");
        assertTrue(dark > 0.25 * all && bright > 0.4 * all, "dark " + dark + " bright " + bright + " of " + all);
    }

    @Test
    void galileoRegioIsDark() {
        int dark = 0, all = 0;
        for (int dx = -1_500; dx <= 1_500; dx += 100) {
            for (int dz = -1_500; dz <= 1_500; dz += 100) {
                all++;
                if (GanymedeTerrain.region((int) GanymedeTerrain.GALILEO[0] + dx, (int) GanymedeTerrain.GALILEO[1] + dz, SALT)
                        == GanymedeTerrain.DARK) dark++;
            }
        }
        assertTrue(dark > 0.85 * all, dark + " of " + all);
    }

    @Test
    void urukSulcusIsGrooved() {
        double[] u = GanymedeTerrain.URUK;
        double last = 0;
        int turns = 0, sign = 0;
        for (int v = -300; v <= 300; v += 4) { // across the band
            double h = GanymedeTerrain.height((int) (u[0] - v * Math.sin(u[2])), (int) (u[1] + v * Math.cos(u[2])), SALT);
            int s = (int) Math.signum(h - last);
            if (v > -300 && s != 0 && s != sign) turns++;
            if (s != 0) sign = s;
            last = h;
        }
        assertTrue(turns >= 16, "turns " + turns);
    }

    @Test
    void polesAreFrostedAndOsirisIsFreshIce() {
        assertEquals(GanymedeTerrain.POLAR, GanymedeTerrain.region(9_000, -8_000, SALT));
        double[] o = GanymedeTerrain.OSIRIS;
        assertEquals(GanymedeTerrain.ICE, GanymedeTerrain.region((int) o[0], (int) o[1], SALT));
        assertTrue(GanymedeTerrain.height((int) o[0] + 60, (int) o[1], SALT) < GanymedeTerrain.height((int) o[0] + (int) o[2], (int) o[1], SALT) - 5);
    }
}
