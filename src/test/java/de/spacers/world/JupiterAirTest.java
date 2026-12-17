package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import de.spacers.world.JupiterAir.Layer;
import org.joml.Vector3d;

class JupiterAirTest {
    @Test
    void layersTopToBottom() {
        assertEquals(Layer.HAZE, JupiterAir.layer(900));
        assertEquals(Layer.AMMONIA, JupiterAir.layer(600));
        assertEquals(Layer.BROWN, JupiterAir.layer(300));
        assertEquals(Layer.WATER, JupiterAir.layer(100));
        assertEquals(Layer.FLOOR, JupiterAir.layer(79));
    }

    @Test
    void warmerWithDepthWithoutJumps() {
        assertEquals(-110, JupiterAir.temperature(950));
        assertEquals(-110, JupiterAir.temperature(JupiterAir.HAZE), 1e-9);
        assertEquals(0, JupiterAir.temperature(JupiterAir.BROWN), 1e-9);
        assertEquals(150, JupiterAir.temperature(JupiterAir.FLOOR), 1e-9);
        assertEquals(150, JupiterAir.temperature(-60));
        for (double y = 1000; y > -64; y -= 1) assertTrue(JupiterAir.temperature(y - 1) >= JupiterAir.temperature(y));
    }

    @Test
    void bandsTurnAndFade() {
        assertEquals(1, wind(0, 0, 400).x, 1e-9); // equator, in the clouds: full eastward
        assertTrue(wind(0, 3000, 400).x < -0.9); // next band west
        assertEquals(0, wind(0, 1500, 400).length(), 1e-9); // calm where they meet
        assertTrue(JupiterAir.zone(0) && !JupiterAir.zone(3000));
        assertEquals(0.2, wind(0, 0, 700.0001).x, 1e-3); // the haze is weak
        assertEquals(0, wind(0, 0, 1000).length(), 1e-9);
        assertEquals(0.6, Math.abs(wind(0, 24_000, 400).x) / Math.abs(JupiterAir.band(24_000)), 0.05); // weaker towards the poles
        assertEquals(0, wind(0, 24_000, 400).z, 1e-9); // bands blow along x only
    }

    @Test
    void redSpotTurnsAroundAStillEye() {
        double x = JupiterAir.SPOT_X, z = JupiterAir.SPOT_Z, a = JupiterAir.SPOT_A, b = JupiterAir.SPOT_B;
        assertEquals(0, wind(x, z, 400).length(), 1e-9); // the middle
        assertEquals(0, wind(x + 0.2 * a, z, 400).length(), 1e-9); // still the eye
        Vector3d east = wind(x + 0.8 * a, z, 400), north = wind(x, z - 0.8 * b, 400);
        assertTrue(east.z < -1.4 && east.x > 0.4); // east end: north, and out to the east
        assertTrue(north.x < -1.4 && north.z < -0.4); // north end: west (counter-clockwise from above), and out to the north
        assertEquals(1.5 * Math.sqrt(1 + 1 / 9.0), east.length(), 1e-9);
        assertEquals(0.2 * east.length(), wind(x + 0.8 * a, z, 700.0001).length(), 1e-3); // weak in the haze, like the bands
        // seamless: no jump crossing the spot from its middle out past the blend into the bands, west to east and north to south
        for (double[] d : new double[][] {{1, 0}, {0, 1}, {0.6, 0.8}}) {
            Vector3d last = wind(x, z, 400);
            for (double r = 0; r < 1.6; r += 0.002) {
                Vector3d w = wind(x + d[0] * r * a, z + d[1] * r * b, 400);
                assertTrue(w.distance(last) < 0.05, "jump at r " + r);
                last = w;
            }
            assertEquals(wind(1e9, z + d[1] * 1.5 * b, 400).x, wind(x + d[0] * 1.5 * a, z + d[1] * 1.5 * b, 400).x, 1e-9); // outside: the band alone
        }
    }

    @Test
    void redSpotCloudsReachHigher() {
        assertEquals(0.5, JupiterAir.clouds(30_000, 0, 710), 1e-9);
        assertEquals(0.5, JupiterAir.clouds(JupiterAir.SPOT_X, JupiterAir.SPOT_Z, 760), 1e-9);
        assertEquals(0, JupiterAir.lift(JupiterAir.SPOT_X + JupiterAir.SPOT_A, JupiterAir.SPOT_Z), 1e-9); // flat at the edge
        assertTrue(JupiterAir.spot(JupiterAir.SPOT_X, JupiterAir.SPOT_Z + 0.2 * JupiterAir.SPOT_B) < JupiterAir.EYE);
    }

    @Test
    void polarRegionsHaveCyclones() {
        double lift = 10 / 3.0;
        assertEquals(0.15, wind(0, 30_000, 400).x, 1e-9); // no bands past 65°, a weak east wind
        assertEquals(0, JupiterAir.polar(25_000), 1e-9);
        assertEquals(1, JupiterAir.polar(-27_000), 1e-9);
        // north: eight at z -34,600 from x 9,375 every 18,750, counter-clockwise from above, pulling in, lifting in the eye
        for (int k = -4; k < 4; k++) assertEquals(lift, wind(9375 + 18_750 * k, -34_600, 400).y, 1e-9, "north " + k);
        assertEquals(0, wind(9375, -34_600, 400).x, 1e-9);
        Vector3d east = wind(9375 + 0.8 * 750, -34_600, 400);
        assertTrue(east.z < -0.9 && east.x < -0.3 && east.y == 0); // north round the east end, pulled back west
        // south: five at z +34,600 every 30,000, clockwise
        for (int k = -2; k < 3; k++) assertEquals(lift, wind(30_000 * k, 34_600, 400).y, 1e-9, "south " + k);
        Vector3d southEast = wind(0.8 * 1100, 34_600, 400);
        assertTrue(southEast.z > 0.9 && southEast.x < -0.3);
        // the ones on the poles: an east wind along the edge, pulling towards the pole, lifting on it
        Vector3d n = wind(0, -37_500 + 0.8 * 750, 400), s = wind(0, 37_500 - 0.8 * 1100, 400);
        assertTrue(n.x > 0.9 && n.z < -0.3 && s.x > 0.9 && s.z > 0.3);
        assertEquals(lift, wind(5000, 37_500, 400).y, 1e-9);
        assertEquals(0.2 * lift, wind(9375, -34_600, 700.0001).y, 1e-3); // weak in the haze
        assertEquals(0, JupiterAir.cyclone(9375 - 18_750 * 4, -34_600), 1e-9);
        assertTrue(JupiterAir.cyclone(0, 0) > 100);
        // seamless from the bands over the ring cyclones to the pole, and past it
        for (double x : new double[] {9375, 9375 + 500, 0, 15_000}) {
            Vector3d last = wind(x, 20_000, 400), lastN = wind(x, -20_000, 400);
            for (double z = 20_000; z < 39_000; z += 2) {
                Vector3d w = wind(x, z, 400), wn = wind(x, -z, 400);
                assertTrue(w.distance(last) < 0.05 && wn.distance(lastN) < 0.05, "jump at x " + x + " z " + z);
                last = w;
                lastN = wn;
            }
        }
    }

    private static Vector3d wind(double x, double z, double y) {
        return JupiterAir.wind(x, z, y);
    }

    @Test
    void scoopTakesMoreDeeperAndFaster() {
        assertEquals(0, JupiterAir.scooped(3, 0.05)); // hovering: nothing
        assertEquals(2.5, JupiterAir.scooped(1, 0.5), 1e-9); // 5 mB a block
        assertTrue(JupiterAir.scooped(3, 0.5) > JupiterAir.scooped(0.16, 0.5));
        assertTrue(JupiterAir.scooped(1, 1) > JupiterAir.scooped(1, 0.5));
    }
}
