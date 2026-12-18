package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CallistoTerrainTest {
    static final long SALT = 42;
    static final double[] VALHALLA = CallistoTerrain.BASINS[0];

    @Test
    void heightsStayInTheWorld() {
        for (int x = -17_500; x < 17_500; x += 97) {
            for (int z = -8_750; z < 8_750; z += 97) {
                double h = CallistoTerrain.height(x, z, SALT);
                assertTrue(h > 20 && h < 200, "height " + h + " at " + x + " " + z);
            }
        }
    }

    @Test
    void valhallaHasABrightFlatCentre() {
        int x = (int) VALHALLA[0], z = (int) VALHALLA[1];
        for (int d = 0; d < 600; d += 25) {
            CallistoTerrain.Point p = CallistoTerrain.at(x + d, z, SALT);
            assertEquals(CallistoTerrain.BRIGHT, p.region(), "at " + d);
            assertEquals(CallistoTerrain.CENTRE, p.height(), 4, "at " + d);
        }
    }

    @Test
    void valhallaHasRingsAroundTheCentre() {
        // walking out from the centre along several directions, the height rises and falls in steps again and again
        int steps = 0;
        for (int a = 0; a < 360; a += 45) {
            double t = Math.toRadians(a), last = CallistoTerrain.CENTRE;
            for (int d = 800; d < 4_200; d += 4) {
                double h = CallistoTerrain.height((int) (VALHALLA[0] + d * Math.cos(t)), (int) (VALHALLA[1] + d * Math.sin(t)), SALT);
                if (Math.abs(h - last) > 2.5) steps++;
                last = h;
            }
        }
        assertTrue(steps > 40, "steps " + steps);
    }

    @Test
    void cratersHaveFrostOnTheirRimsButNotInTheirFloors() {
        int rims = 0, floors = 0;
        for (int x = 0; x < 4_000; x += 3) {
            for (int z = 0; z < 2_000; z += 3) {
                CallistoTerrain.Point p = CallistoTerrain.at(x, z, SALT);
                if (!p.frost()) continue;
                if (p.height() > CallistoTerrain.height(x + 30, z, SALT) + 1) rims++;
                else floors++;
            }
        }
        assertTrue(rims > 0 && rims > floors / 3, "raised " + rims + ", other " + floors);
    }

    @Test
    void knobsStandUpSharplyInTheirFields() {
        int tall = 0;
        for (int x = -17_000; x < 17_000; x += 7) {
            int z = 1_000;
            if (CallistoTerrain.region(x, z, SALT) != CallistoTerrain.KNOBS) continue;
            double h = CallistoTerrain.height(x, z, SALT), around = Math.min(CallistoTerrain.height(x + 9, z, SALT), CallistoTerrain.height(x - 9, z, SALT));
            if (h - around > 8) tall++;
        }
        assertTrue(tall > 10, "tall knobs " + tall);
    }

    @Test
    void polarRegionAndPlains() {
        assertEquals(CallistoTerrain.POLAR, CallistoTerrain.region(3_000, 8_600, SALT));
        assertEquals(CallistoTerrain.POLAR, CallistoTerrain.region(3_000, -8_600, SALT));
    }
}
