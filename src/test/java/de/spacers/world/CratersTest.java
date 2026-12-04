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
}
