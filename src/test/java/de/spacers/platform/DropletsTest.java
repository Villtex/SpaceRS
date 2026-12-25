package de.spacers.platform;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DropletsTest {
    @Test
    void bucketsAndBack() {
        assertEquals(81_000, Droplets.of(1_000));
        for (int mb = 0; mb < 20_000; mb++) assertEquals(mb, Droplets.mb(Droplets.of(mb)));
        assertEquals(Integer.MAX_VALUE, Droplets.mb(Droplets.of(Integer.MAX_VALUE)));
    }

    /** What does not make a whole mB is not taken: a third of a bucket (a bottle) leaves 27 droplets with the giver. */
    @Test
    void theRestIsLeft() {
        assertEquals(0, Droplets.mb(80));
        assertEquals(333, Droplets.mb(27_000));
        assertEquals(27, 27_000 - Droplets.of(Droplets.mb(27_000)));
        for (long d = 0; d < 1_000; d++) {
            long rest = d - Droplets.of(Droplets.mb(d));
            assertTrue(rest >= 0 && rest < Droplets.PER_MB, d + " leaves " + rest);
        }
    }

    /** "As much as there is" is a common question of pipes. */
    @Test
    void doesNotOverflow() {
        assertEquals(Integer.MAX_VALUE, Droplets.mb(Long.MAX_VALUE));
    }
}
