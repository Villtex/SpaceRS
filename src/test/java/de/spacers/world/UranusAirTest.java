package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class UranusAirTest {
    /** Too cold for a suit in the haze (−200 °C), bearable in the methane clouds, and no jumps down to the 480 °C of the core. */
    @Test
    void temperatureByHeight() {
        assertEquals(-224, UranusAir.temperature(900), 0.01);
        assertEquals(-197, UranusAir.temperature(700), 0.01);
        assertEquals(480, UranusAir.temperature(120), 0.01);
        assertEquals(480, UranusAir.temperature(50), 0.01);
        for (int y = 0; y < 1000; y++) {
            double step = UranusAir.temperature(y) - UranusAir.temperature(y + 1);
            assertTrue(step >= -1e-9 && step < 4, "jump at y " + y + ": " + step);
        }
    }

    @Test
    void northIsDaySouthIsNight() {
        assertEquals(1, UranusAir.light(900, -10_000), 1e-9);
        assertEquals(0, UranusAir.light(900, 10_000), 1e-9);
        assertEquals(0.5, UranusAir.light(900, 0), 1e-9);
        assertEquals(0, UranusAir.light(200, -10_000), 1e-9); // always dark down there
    }

    /** West at the equator, still at 20°, strongest at 50° to the east; nothing at the poles, on the core and at the edge of space. */
    @Test
    void windByLatitude() {
        double degree = UranusAir.POLE / 90;
        assertEquals(-0.4, UranusAir.wind(0, 500).x, 1e-9);
        assertEquals(0, UranusAir.wind(20 * degree, 500).x, 1e-9);
        assertEquals(1, UranusAir.wind(-50 * degree, 500).x, 1e-9);
        assertEquals(0, UranusAir.wind(90 * degree, 500).x, 1e-9);
        assertEquals(0, UranusAir.wind(50 * degree, 100).x, 1e-9);
        assertEquals(0, UranusAir.wind(50 * degree, 1000).x, 1e-9);
        for (double z = -UranusAir.POLE; z < UranusAir.POLE; z += 50)
            assertTrue(Math.abs(UranusAir.wind(z + 50, 500).x - UranusAir.wind(z, 500).x) < 0.02, "jump at z " + z);
        for (int y = 0; y < 1000; y++)
            assertTrue(Math.abs(UranusAir.wind(50 * degree, y + 1).x - UranusAir.wind(50 * degree, y).x) < 0.04, "jump at y " + y);
    }

    @Test
    void magneticPolesLieAskew() {
        assertEquals(0, Math.hypot(UranusAir.toMagneticPole(27_500, 9_470)[0], UranusAir.toMagneticPole(27_500, 9_470)[1]), 1e-9);
        assertEquals(-1_000, UranusAir.toMagneticPole(-26_500 - 55_000 + 110_000, 9_470)[0], 1e-9);
        assertTrue(Math.abs(UranusAir.toMagneticPole(-50_000, 9_470)[0]) <= 55_000, "the short way round");
    }
}
