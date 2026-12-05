package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AutopilotTest {
    @Test
    void standoffInsideInfluence() {
        for (double r : new double[] {60, 80, 660, 1500, 2200}) {
            assertTrue(Autopilot.standoff(r) > r);
            assertTrue(Autopilot.standoff(r) < Space.INFLUENCE * r);
        }
        assertEquals(760, Autopilot.standoff(660), 1e-9);
        assertEquals(120, Autopilot.standoff(80), 1e-9);
    }

    @Test
    void stopsAtPoint() {
        assertEquals(0, Autopilot.speed(0, 0, 0, 0.01, 0.1), 1e-9);
    }

    @Test
    void slowsBeforeStop() {
        // from the wanted speed, full braking stops the ship before the point
        for (double d : new double[] {10, 50, 200}) {
            double s = Autopilot.speed(d, 1000, 0, 0.005, 0.05);
            assertTrue(s * s / (2 * 0.005) <= d, "d=" + d);
        }
    }

    @Test
    void fastFarAway() {
        assertEquals(ShipPhysics.TRAVEL_SPEED, Autopilot.speed(20000, 500, 0, 0.005, 0.05), 1e-9);
    }

    @Test
    void edgeSpeedCapped() {
        assertTrue(Autopilot.speed(500, 500, 0, 1, 1) <= ShipPhysics.MAX_SPEED);
    }

    @Test
    void turnCountsWhenFast() {
        assertTrue(Autopilot.speed(1000, 0, 10, 0.01, 0.1) < Autopilot.speed(1000, 0, 0, 0.01, 0.1));
    }
}
