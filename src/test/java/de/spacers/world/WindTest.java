package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WindTest {
    @Test
    void blowsWestWithGusts() {
        double min = Double.MAX_VALUE, max = 0;
        for (int t = 0; t < 100_000; t += 7) {
            double x = Wind.x(t), z = Wind.z(t), s = Math.hypot(x, z);
            assertTrue(x < 0, "east wind at " + t);
            assertTrue(Math.abs(z) < -x, "never more than 45° off west at " + t);
            min = Math.min(min, s);
            max = Math.max(max, s);
        }
        assertTrue(min > 0.3 && min < 0.6, "lulls " + min);
        assertTrue(max > 1.4 && max < 1.7, "gusts " + max);
    }
}
