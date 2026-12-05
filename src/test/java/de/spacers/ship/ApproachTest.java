package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.joml.Vector3d;
import org.junit.jupiter.api.Test;

class ApproachTest {
    @Test
    void standoffInsideInfluence() {
        for (double r : new double[] {60, 80, 660, 1500, 2200}) {
            assertTrue(Approach.standoff(r) > r);
            assertTrue(Approach.standoff(r) < Space.INFLUENCE * r);
        }
        assertEquals(760, Approach.standoff(660), 1e-9);
        assertEquals(120, Approach.standoff(80), 1e-9);
    }

    @Test
    void stopsAtPoint() {
        assertEquals(0, Approach.speed(0, 0, 0, 0.01, 0.1), 1e-9);
    }

    @Test
    void slowsBeforeStop() {
        // from the wanted speed, full braking stops the ship before the point
        for (double d : new double[] {10, 50, 200}) {
            double s = Approach.speed(d, 1000, 0, 0.005, 0.05);
            assertTrue(s * s / (2 * 0.005) <= d, "d=" + d);
        }
    }

    @Test
    void fastFarAway() {
        assertEquals(ShipPhysics.TRAVEL_SPEED, Approach.speed(20000, 500, 0, 0.005, 0.05), 1e-9);
    }

    @Test
    void edgeSpeedCapped() {
        assertTrue(Approach.speed(500, 500, 0, 1, 1) <= ShipPhysics.MAX_SPEED);
    }

    @Test
    void turnCountsWhenFast() {
        assertTrue(Approach.speed(1000, 0, 10, 0.01, 0.1) < Approach.speed(1000, 0, 0, 0.01, 0.1));
    }

    @Test
    void roundsBodyInsteadOfDiving() {
        Vector3d out = new Vector3d(1, 0, 0);
        // straight at the body's centre, a little sideways: no way in, climbs out, full speed round
        Vector3d w = Approach.round(new Vector3d(-1, 0, 0.1), out);
        assertEquals(Approach.CLIMB, w.x, 1e-9);
        assertEquals(Math.sqrt(1.01), w.z, 1e-9);
        // already leaving fast enough: unchanged
        assertEquals(new Vector3d(0.5, 0, 1), Approach.round(new Vector3d(0.5, 0, 1), out));
    }
}
