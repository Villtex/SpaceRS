package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.joml.Vector3d;
import org.junit.jupiter.api.Test;

class OrbitTest {
    private static void assertAt(double x, double z, Vector3d v) {
        assertEquals(x, v.x, 1e-9);
        assertEquals(0, v.y, 1e-9);
        assertEquals(z, v.z, 1e-9);
    }

    @Test
    void orbitTurnsCounterClockwiseFromAbove() {
        assertAt(100, 0, SphereMap.orbit(100, 400, 0, 0));
        assertAt(0, -100, SphereMap.orbit(100, 400, 0, 100)); // a quarter later: north (-z)
        assertAt(-100, 0, SphereMap.orbit(100, 400, 0, 200));
        assertAt(100, 0, SphereMap.orbit(100, 400, 0, 400 * 1_000_000.0)); // back after whole turns, even late
    }

    @Test
    void phaseAndStandingBodies() {
        assertAt(0, -100, SphereMap.orbit(100, 400, 90, 0));
        assertAt(100, 0, SphereMap.orbit(100, 0, 0, 12345));
    }
}
