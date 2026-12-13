package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CratersTest {
    @Test
    void profileHasBowlRimAndFadesOut() {
        assertTrue(Craters.profile(0) < 0);
        assertEquals(Craters.profile(0), Craters.profile(0.3), 2e-3); // (nearly) flat floor
        assertTrue(Craters.profile(0.95) > 0); // inner side of the rim already above the land
        assertEquals(Craters.RIM, Craters.profile(1), 1e-9);
        assertEquals(Craters.profile(1 - 1e-9), Craters.profile(1 + 1e-9), 1e-6); // no step at the rim
        assertEquals(0, Craters.profile(2), 1e-9);
        assertEquals(0, Craters.profile(5), 1e-9);
    }

    @Test
    void heightStaysInRangeAndHasCraters() {
        int below = 0, above = 0;
        for (int x = -2000; x < 2000; x += 7) {
            for (int z = -2000; z < 2000; z += 7) {
                double h = Craters.height(x, z, 42);
                assertTrue(h >= Craters.MIN && h <= Craters.MAX, "height " + h);
                if (h < -1) below++;
                if (h > 0.5) above++;
            }
        }
        assertTrue(below > 1000 && above > 1000, below + " " + above);
        assertEquals(Craters.height(123, -456, 42), Craters.height(123, -456, 42));
        assertTrue(Craters.height(123, -456, 42) != Craters.height(123, -456, 43) || Craters.height(500, 500, 42) != Craters.height(500, 500, 43));
    }

    @Test
    void polarRegionDenserDeeperAndWithMassifs() {
        double lowEq = 0, lowPole = 0, highEq = 0, highPole = 0;
        int craterEq = 0, craterPole = 0;
        for (int x = 0; x < 6000; x += 5) {
            for (int z = 0; z < 2000; z += 5) {
                double eq = Craters.height(x, z, 42), pole = Craters.height(x, z + 10_000, 42);
                assertTrue(pole >= Craters.MIN && pole <= Craters.MAX, "height " + pole);
                lowEq = Math.min(lowEq, eq); lowPole = Math.min(lowPole, pole);
                highEq = Math.max(highEq, eq); highPole = Math.max(highPole, pole);
                if (eq < -1) craterEq++;
                if (pole < -1) craterPole++;
            }
        }
        assertTrue(craterPole > 1.3 * craterEq, craterPole + " vs " + craterEq);
        assertTrue(lowPole < lowEq, lowPole + " vs " + lowEq);
        assertTrue(highPole > highEq + 20, "massifs " + highPole + " vs " + highEq);
        assertEquals(0, Craters.pole(7_000));
        assertEquals(1, Craters.pole(-8_100));
    }

    @Test
    void noCliffsAtTheEdgeOfThePolarRegion() {
        double worst = 0;
        for (int x = 0; x < 8000; x += 3) {
            for (int z = Craters.POLE - 200; z < Craters.POLE + Craters.POLE_RAMP + 200; z++) {
                worst = Math.max(worst, Math.abs(Craters.height(x, z + 1, 42) - Craters.height(x, z, 42)));
            }
        }
        assertTrue(worst < 6, "step " + worst);
    }
}
