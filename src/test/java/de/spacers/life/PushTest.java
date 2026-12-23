package de.spacers.life;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.joml.Vector3d;
import org.junit.jupiter.api.Test;

class PushTest {
    private static final double SPEED = 0.5, FORCE = 0.01;

    /** Velocity after {@code ticks} of the same keys. */
    private static Vector3d after(int ticks, Vector3d v, Vector3d want, boolean steady) {
        for (int i = 0; i < ticks; i++) v = v.add(Push.step(v, want, SPEED, FORCE, steady), new Vector3d());
        return v;
    }

    @Test
    void speedsUpToTheTopAndNoFurther() {
        Vector3d north = Push.want(180, 1, 0, 0);
        assertEquals(0.1, after(10, new Vector3d(), north, true).length(), 1e-9);
        Vector3d v = after(200, new Vector3d(), north, true);
        assertEquals(-SPEED, v.z, 1e-9);
        assertTrue(Push.step(v, north, SPEED, FORCE, true).length() < 1e-9, "costs nothing at the top");
    }

    @Test
    void theBrakeStopsWhatNoKeyAsksFor() {
        Vector3d drift = new Vector3d(0.2, 0.1, 0);
        assertTrue(after(60, drift, new Vector3d(), true).length() < 1e-9);
        assertEquals(drift, after(60, drift, new Vector3d(), false), "without it one drifts on");
        // with a key: the brake takes out the sideways part, without it stays
        Vector3d south = Push.want(0, 1, 0, 0);
        assertEquals(0, after(200, drift, south, true).x, 1e-9);
        assertEquals(0.2, after(200, drift, south, false).x, 1e-9);
    }

    @Test
    void keysFollowTheLook() {
        // yaw 0 looks south (+z), its left is east (+x); yaw 90 looks west
        assertTrue(Push.want(0, 1, 0, 0).distance(0, 0, 1) < 1e-9);
        assertTrue(Push.want(0, 0, 1, 0).distance(1, 0, 0) < 1e-9);
        assertTrue(Push.want(90, 1, 0, 0).distance(-1, 0, 0) < 1e-9);
        assertEquals(1, Push.want(30, 1, -1, 1).length(), 1e-9);
        assertEquals(0, Push.want(30, 0, 0, 0).length());
    }
}
