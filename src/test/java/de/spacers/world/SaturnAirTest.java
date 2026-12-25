package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.joml.Vector3d;
import org.junit.jupiter.api.Test;

class SaturnAirTest {
    private static final double X = SaturnAir.HEX_X, Z = SaturnAir.HEX_Z;

    @Test
    void warmerWithDepthWithoutJumps() {
        assertEquals(-139, SaturnAir.temperature(950));
        assertEquals(0, SaturnAir.temperature(SaturnAir.BROWN), 1e-9);
        assertEquals(150, SaturnAir.temperature(SaturnAir.FLOOR), 1e-9);
        for (double y = 1000; y > -64; y--) {
            double step = SaturnAir.temperature(y - 1) - SaturnAir.temperature(y);
            assertTrue(step >= 0 && step < 1, "at y " + y);
        }
    }

    @Test
    void theEquatorHasTheJet() {
        assertEquals(1, SaturnAir.wind(0, 0, 400).x, 1e-9);
        assertTrue(SaturnAir.wind(0, 5_000, 400).x > 0.5);
        for (double z = 11_250; z < 27_000; z += 50) assertTrue(SaturnAir.wind(0, z, 400).length() <= 0.151 && SaturnAir.wind(0, -z, 400).length() <= 0.151, "calmer past 30°");
        assertTrue(SaturnAir.wind(0, 0, 900).x < 0.25); // weak over the haze
        assertEquals(0, SaturnAir.wind(0, 0, 1000).length(), 1e-9);
    }

    @Test
    void theHexagonHasStraightSidesAndSharpCorners() {
        // the south wall: straight, 1,500 blocks from the middle all along, the wind blowing along it to the east at the same strength
        for (double x = -700; x <= 700; x += 20) {
            assertEquals(0, SaturnAir.hexagon(X + x, Z + 1_500), 1e-6);
            Vector3d w = SaturnAir.wind(X + x, Z + 1_500, 700);
            assertEquals(0.5, w.x, 0.01);
            assertEquals(0, w.z, 0.02);
        }
        // past the corner in the east it blows to the north, 60° further round; and to the west along the north wall
        Vector3d in = SaturnAir.wind(X + 1_299, Z + 750, 700), out = SaturnAir.wind(X + 1_299, Z - 750, 700);
        assertTrue(in.x > 0.2 && in.z < -0.4, "south-east wall " + in);
        assertTrue(out.x < -0.2 && out.z < -0.4, "north-east wall " + out);
        assertTrue(SaturnAir.wind(X, Z - 1_500, 700).x < -0.49);
        // still in the eye and between it and the walls
        assertEquals(0, SaturnAir.wind(X + 100, Z, 400).length(), 1e-9);
        assertEquals(0, SaturnAir.wind(X + 900, Z, 400).length(), 1e-9);
    }

    @Test
    void noJumpInTheWind() {
        for (double[] line : new double[][] {{0, 1}, {1, 0}, {0.5, 0.866}, {0.866, 0.5}, {0.3, -0.9}}) {
            Vector3d last = SaturnAir.wind(X - 2_500 * line[0], Z - 2_500 * line[1], 700);
            for (double s = -2_500; s < 2_500; s += 2) {
                Vector3d w = SaturnAir.wind(X + s * line[0], Z + s * line[1], 700);
                assertTrue(w.distance(last) < 0.05, "at " + s);
                last = w;
            }
        }
        for (double y = 1000; y > 60; y -= 2) assertTrue(SaturnAir.wind(X, Z + 1_500, y).distance(SaturnAir.wind(X, Z + 1_500, y - 2)) < 0.05);
    }

    @Test
    void cloudTopsStepDownToTheEye() {
        assertEquals(SaturnAir.TOP + SaturnAir.RIM, SaturnAir.top(X, Z + 1_500), 1e-6);
        assertEquals(SaturnAir.TOP, SaturnAir.top(X, Z + 2_300), 1e-9);
        assertEquals(SaturnAir.PIT, SaturnAir.top(X, Z + 1_450), 1e-9);
        assertEquals(SaturnAir.SHAFT, SaturnAir.top(X + 300, Z), 1e-9);
        assertEquals(0, SaturnAir.clouds(X, Z, 340), 1e-9); // clear all the way down the eye
        assertEquals(1, SaturnAir.clouds(0, 0, 800), 1e-9);
    }

    @Test
    void shipsComeInAndOutWhereTheBallShowsTheHexagon() {
        assertNull(SaturnAir.arrival(new Vector3d(1, 2, 0)));
        assertNull(SaturnAir.departure(0, 0));
        double[] pole = SaturnAir.arrival(new Vector3d(0, 7, 0));
        assertEquals(X, pole[0], 1e-6);
        assertEquals(Z, pole[1], 1e-6);
        for (double[] p : new double[][] {{X, Z}, {X + 1_400, Z - 200}, {X - 700, Z + 1_900}}) {
            double[] back = SaturnAir.arrival(SaturnAir.departure(p[0], p[1]).mul(3_080));
            assertEquals(p[0], back[0], 1e-3);
            assertEquals(p[1], back[1], 1e-3);
        }
        assertTrue(Z - 1_500 / Math.cos(Math.PI / 6) > -SaturnAir.POLE); // the whole of it is on the map
    }

    @Test
    void theRingStandsInTheSouthAndUnderThePolesHorizon() {
        Vector3d north45 = SaturnAir.ringInSky(-16_875, 2, 0); // from the north it stands in the south (+z), and the other way round
        assertTrue(north45.y > 0 && north45.z > 0 && Math.abs(north45.x) < 1e-9);
        assertTrue(SaturnAir.ringInSky(16_875, 2, 0).z < 0);
        assertTrue(SaturnAir.ringInSky(0, 1.5, 0).y > 0.49);
        for (double a = 0; a < 6.3; a += 0.1) assertTrue(SaturnAir.ringInSky(Z, SaturnAir.RING_OUT, a).y < 0, "seen from the hexagon");
        assertEquals(0, SaturnAir.ringLight(Z), 1e-9);
        assertEquals(1, SaturnAir.ringLight(16_875), 1e-9);
    }

    @Test
    void itsShadowFallsOnTheSouth() {
        double most = 0, cassini = 1;
        for (double z = 0; z < 33_000; z += 10) {
            assertEquals(0, SaturnAir.ringShadow(-z, 0));
            double s = SaturnAir.ringShadow(z, 0);
            assertTrue(s >= -1e-9 && s <= 0.91);
            most = Math.max(most, s);
            if (z > 5_500 && z < 7_500) cassini = Math.min(cassini, s);
        }
        assertTrue(most > 0.85 && cassini < 0.2, most + " " + cassini);
        assertEquals(0, SaturnAir.ringShadow(20_000, 0), 1e-9);
        assertEquals(0, SaturnAir.ringShadow(4_000, Math.PI)); // at night
    }
}
