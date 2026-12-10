package de.spacers.mob;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeapTest {
    static final double G = 0.004; // 1/20 g in blocks per tick²

    /** Flies the leap tick by tick like LivingEntity#travel and returns where it comes down on level ground. */
    static double flown(double speed, double vy) {
        double x = 0, y = 0, v = vy;
        do {
            x += speed;
            y += v;
            v = (v - G) * 0.98;
        } while (v >= 0 || y > 0);
        return x;
    }

    @Test
    void levelLeapLandsOnTarget() {
        for (double vy : new double[] {0.05, 0.1, 0.16}) assertEquals(14, flown(Leap.speed(14, 0, vy, G), vy), 1e-9, "vy " + vy);
    }

    @Test
    void targetAboveTheArcIsNotFaster() {
        // the roller's flat leap tops out at about 0.3 blocks; a player half a block up must not double its speed
        double level = Leap.speed(14, 0, 0.05, G);
        assertTrue(Leap.speed(14, 0.5, 0.05, G) <= level, "0.5 up");
        assertTrue(Leap.speed(14, 1.5, 0.05, G) <= level, "1.5 up");
        // a reachable target above still shortens the flight
        assertTrue(Leap.speed(14, 1, 0.16, G) > Leap.speed(14, 0, 0.16, G));
    }
}
