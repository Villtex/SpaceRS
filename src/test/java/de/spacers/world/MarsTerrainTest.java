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
}
