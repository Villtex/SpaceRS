package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MarsTerrainTest {
    static final long SALT = 42;

    @Test
    void firstVolcanoReachesBuildHeightWithCaldera() {
        double max = 0;
        for (int x = 3000; x < 4000; x += 4) for (int z = 3000; z < 4000; z += 4) max = Math.max(max, MarsTerrain.height(x, z, SALT));
        assertTrue(max > 270 && max <= MarsTerrain.MAX, "summit " + max);
        assertEquals(MarsTerrain.VOLCANO, MarsTerrain.region(3500 + 1500, 3500, SALT));
        assertTrue(MarsTerrain.height(3500, 3500, SALT) < max - 5, "caldera floor below the rim");
    }

    @Test
    void lowlandNorthHighlandSouthCapsAtThePoles() {
        int lowN = 0, highS = 0, n = 0;
        for (int x = -30_000; x < 30_000; x += 997) {
            if (MarsTerrain.height(x, -6000, SALT) < 75) lowN++;
            if (MarsTerrain.height(x, 6000, SALT) > 85) highS++;
            n++;
        }
        assertTrue(lowN > n * 0.7 && highS > n * 0.7, lowN + " " + highS + " of " + n);
        assertEquals(MarsTerrain.NORTH_CAP, MarsTerrain.region(1000, -17_000, SALT));
        assertEquals(MarsTerrain.SOUTH_CAP, MarsTerrain.region(1000, 17_000, SALT));
    }

    @Test
    void heightsInRangeAndEveryRegionOccurs() {
        boolean[] seen = new boolean[9];
        for (int x = -35_000; x < 35_000; x += 211) {
            for (int z = -17_500; z < 17_500; z += 211) {
                double h = MarsTerrain.height(x, z, SALT);
                assertTrue(h >= MarsTerrain.MIN && h <= MarsTerrain.MAX, "height " + h);
                seen[MarsTerrain.region(x, z, SALT)] = true;
            }
        }
        for (int r = 0; r < seen.length; r++) assertTrue(seen[r], "region " + r);
    }

    @Test
    void craterProfileContinuous() {
        for (double t : new double[] {1, 2}) {
            assertEquals(MarsTerrain.crater(t - 1e-9, 50, true), MarsTerrain.crater(t + 1e-9, 50, true), 1e-6);
        }
        assertTrue(MarsTerrain.crater(0.5, 10, false) < 0);
        assertTrue(MarsTerrain.crater(1.5, 10, true) > MarsTerrain.crater(1.5, 10, false)); // rampart lobe
    }

    @Test
    void outflowChannelRunsNorthAndFades() {
        double[] start = MarsTerrain.outflow(1000, -50, 1000, 0, 7);
        assertTrue(start[0] > 15, "deep near the chaos: " + start[0]);
        assertEquals(0, MarsTerrain.outflow(1000, 50, 1000, 0, 7)[0]); // nothing upstream (south) of the start
        assertEquals(0, MarsTerrain.outflow(1000, -9000, 1000, 0, 7)[0]); // ends in the lowland
    }

    @Test
    void chasmaBorealeCutsThroughTheCap() {
        double x0 = -100_000, best = 0;
        for (int x = -25_000; x < 25_000; x += 20) {
            double cut = MarsTerrain.chasmaBoreale(x, -16_000, 1, SALT)[0];
            if (cut > best) { best = cut; x0 = x; }
        }
        assertTrue(best > 40, "deeper than the cap: " + best);
        assertTrue(MarsTerrain.height((int) x0, -16_000, SALT) < MarsTerrain.LOW + 15, "floor near the ground below the ice");
    }

    @Test
    void hellasIsTheLowestPlaceWithAMountainRim() {
        double floor = MarsTerrain.height((int) MarsTerrain.HELLAS_X, (int) MarsTerrain.HELLAS_Z, SALT);
        assertTrue(floor < 45, "floor " + floor);
        double rim = 0;
        for (int a = 0; a < 360; a += 2) {
            double r = MarsTerrain.HELLAS_R;
            rim = Math.max(rim, MarsTerrain.height((int) (MarsTerrain.HELLAS_X + r * Math.cos(Math.toRadians(a))), (int) (MarsTerrain.HELLAS_Z + r * Math.sin(Math.toRadians(a))), SALT));
        }
        assertTrue(rim > 130, "rim " + rim);
    }

    @Test
    void gulliesOnlyOnThePoleFacingWall() {
        // south of the equator (+z) the pole lies at +z, so the wall on the -z side faces it
        double poleFacing = 0, other = 0;
        for (int a = 0; a < 3600; a++) {
            double ang = Math.toRadians(a / 10.0), dx = 0.8 * 50 * Math.cos(ang), dz = 0.8 * 50 * Math.sin(ang);
            double g = MarsTerrain.gullies(dx, dz, 50, 8000, 3);
            if (dz < -20) poleFacing = Math.min(poleFacing, g);
            if (dz > 0) other = Math.min(other, g);
        }
        assertTrue(poleFacing < -1, "channels " + poleFacing);
        assertEquals(0, other);
        assertTrue(MarsTerrain.gullies(0, -0.55 * 50, 50, -8000, 3) == 0, "north of the equator the other wall");
    }

    @Test
    void barchanHornsPointWest() {
        // find one barchan and compare its crest (highest point) with the tips of its horns
        double best = 0; int bx = 0, bz = 0;
        for (int x = 0; x < 400; x++) for (int z = 0; z < 400; z++) {
            double h = MarsTerrain.barchans(x, z, SALT);
            if (h > best) { best = h; bx = x; bz = z; }
        }
        assertTrue(best > 2 && best <= 6, "height " + best);
        // a few blocks west of the crest the slip face has dropped; the same distance east the back is still high
        assertTrue(MarsTerrain.barchans(bx - 3, bz, SALT) < MarsTerrain.barchans(bx + 3, bz, SALT));
    }
}
