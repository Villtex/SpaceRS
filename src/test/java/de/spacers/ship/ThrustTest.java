package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ThrustTest {
    private static final double EPS = 1e-9;

    @Test
    void keysUseAllThrustOfThatDirection() {
        assertEquals(400_000, Thrust.axis(1, true, 5, 0, 1000, 400_000, 100_000), EPS);
        assertEquals(-100_000, Thrust.axis(-1, false, 0, 0, 1000, 400_000, 100_000), EPS);
        assertEquals(0, Thrust.axis(-1, true, 0, 0, 1000, 400_000, 0), EPS); // no engines that way
    }

    @Test
    void assistHoversAndBrakesWithinThrust() {
        assertEquals(1000 * 9.81, Thrust.axis(0, true, 0, 1000 * 9.81, 1000, 400_000, 0), EPS);
        // falling 2 m/s: weight plus stopping 2 m/s in one tick
        assertEquals(1000 * 9.81 + 1000 * 2 / 0.05, Thrust.axis(0, true, -2, 1000 * 9.81, 1000, 400_000, 0), EPS);
        assertEquals(5_000, Thrust.axis(0, true, 0, 1000 * 9.81, 1000, 5_000, 0), EPS); // too weak: all it has
        assertEquals(-3_000, Thrust.axis(0, true, 10, 0, 1000, 400_000, 3_000), EPS); // brake with the other side
        assertEquals(0, Thrust.axis(0, true, 10, 0, 1000, 400_000, 0), EPS);
    }

    @Test
    void noAssistNoKeyNoThrust() {
        assertEquals(0, Thrust.axis(0, false, -2, 9810, 1000, 400_000, 400_000), EPS);
    }
}
