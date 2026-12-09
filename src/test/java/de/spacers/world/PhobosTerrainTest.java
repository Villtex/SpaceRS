package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PhobosTerrainTest {
    static final long SALT = 42;

    @Test
    void stickneyIsDeepWithBlueDust() {
        double floor = PhobosTerrain.phobos(PhobosTerrain.STICKNEY_X - 50, PhobosTerrain.STICKNEY_Z + 50, SALT);
        double rim = 0;
        for (int a = 0; a < 360; a += 10)
            rim = Math.max(rim, PhobosTerrain.phobos((int) (PhobosTerrain.STICKNEY_X + 200 * Math.cos(Math.toRadians(a))), (int) (200 * Math.sin(Math.toRadians(a))), SALT));
        assertTrue(rim - floor > 40, "rim " + rim + " floor " + floor);
        assertEquals(PhobosTerrain.BLUE, PhobosTerrain.phobosRegion(PhobosTerrain.STICKNEY_X, PhobosTerrain.STICKNEY_Z, SALT));
        assertEquals(PhobosTerrain.RED, PhobosTerrain.phobosRegion(1500, 500, SALT));
    }

    @Test
    void groovesCutTheSurface() {
        // along a line across the grooves, some samples sit clearly below their neighbours 8 blocks away
        int cuts = 0;
        for (int x = 0; x < 2000; x++) {
            double h = PhobosTerrain.phobos(x, 600, SALT);
            if (h < PhobosTerrain.phobos(x - 8, 600, SALT) - 1 && h < PhobosTerrain.phobos(x + 8, 600, SALT) - 1) cuts++;
        }
        assertTrue(cuts > 10, "groove samples " + cuts);
    }

    @Test
    void heightsInRangeAndDeimosIsGentle() {
        for (int x = -2000; x < 2000; x += 37) {
            for (int z = -2000; z < 2000; z += 37) {
                double p = PhobosTerrain.phobos(x, z, SALT), d = PhobosTerrain.deimos(x, z, SALT);
                assertTrue(p > 15 && p < 120, "phobos " + p);
                assertTrue(d > 45 && d < 95, "deimos " + d);
            }
        }
    }
}
