package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MercuryTerrainTest {
    static final long SALT = 42;

    @Test
    void heightsStayInTheWorld() {
        for (int x = -25_000; x < 25_000; x += 211) {
            for (int z = -12_500; z < 12_500; z += 211) {
                double h = MercuryTerrain.height(x, z, SALT);
                assertTrue(h > 0 && h < 250, "height " + h + " at " + x + " " + z);
            }
        }
    }

    @Test
    void calorisHasAMountainRingAroundALavaFloor() {
        double rim = 0;
        for (int a = 0; a < 360; a += 5) {
            double r = MercuryTerrain.CALORIS_R, t = Math.toRadians(a);
            rim = Math.max(rim, MercuryTerrain.height((int) (MercuryTerrain.CALORIS_X + r * Math.cos(t)), (int) (MercuryTerrain.CALORIS_Z + r * Math.sin(t)), SALT));
        }
        int fx = (int) MercuryTerrain.CALORIS_X + 1_200, fz = (int) MercuryTerrain.CALORIS_Z;
        assertTrue(rim - MercuryTerrain.height(fx, fz, SALT) > 40, "rim " + rim);
        assertEquals(MercuryTerrain.SMOOTH, MercuryTerrain.region(fx, fz, SALT));
    }

    @Test
    void grabensRadiateFromCalorisCentre() {
        // around a circle 300 blocks out, some samples sit in a graben, clearly below their neighbours
        int cuts = 0;
        for (int a = 0; a < 3600; a++) {
            double t = Math.toRadians(a / 10.0), dt = 6 / 300.0;
            int x = (int) (MercuryTerrain.CALORIS_X + 300 * Math.cos(t)), z = (int) (MercuryTerrain.CALORIS_Z + 300 * Math.sin(t));
            double h = MercuryTerrain.height(x, z, SALT);
            double l = MercuryTerrain.height((int) (MercuryTerrain.CALORIS_X + 300 * Math.cos(t - dt)), (int) (MercuryTerrain.CALORIS_Z + 300 * Math.sin(t - dt)), SALT);
            double r = MercuryTerrain.height((int) (MercuryTerrain.CALORIS_X + 300 * Math.cos(t + dt)), (int) (MercuryTerrain.CALORIS_Z + 300 * Math.sin(t + dt)), SALT);
            if (h < l - 2 && h < r - 2) cuts++;
        }
        assertTrue(cuts > 50, "graben samples " + cuts);
    }

    @Test
    void scarpsAreSteepAndLong() {
        // somewhere on the planet a scarp rises more than 15 blocks within 8 blocks
        int steep = 0;
        for (int x = -25_000; x < 25_000; x += 97) {
            for (int z = -10_000; z < 10_000; z += 7) {
                if (Math.abs(MercuryTerrain.scarps(x, z + 8, SALT) - MercuryTerrain.scarps(x, z, SALT)) > 15) steep++;
            }
        }
        assertTrue(steep > 20, "steep samples " + steep);
    }

    @Test
    void northIsASmoothLavaPlain() {
        double min = 1e9, max = -1e9;
        int smooth = 0, n = 0;
        for (int x = -20_000; x < 20_000; x += 397) {
            for (int z = -10_000; z > -11_000; z -= 97) {
                double h = MercuryTerrain.height(x, z, SALT);
                min = Math.min(min, h);
                max = Math.max(max, h);
                n++;
                if (MercuryTerrain.region(x, z, SALT) == MercuryTerrain.SMOOTH) smooth++;
            }
        }
        assertTrue(smooth > n * 0.7, smooth + " of " + n);
        assertTrue(max - min < 60, "range " + min + ".." + max);
    }
}
