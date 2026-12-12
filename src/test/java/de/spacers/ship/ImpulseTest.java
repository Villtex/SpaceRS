package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class ImpulseTest {
    private static final double EPS = 1e-9;

    @Test
    void slowContactMovesTogether() {
        // 0.05 apart: no bounce, both go on at the common speed (momentum kept)
        assertArrayEquals(new double[] {0.025, 0.025}, Impulse.bump(1000, 0.05, 1000, 0), EPS);
        assertArrayEquals(new double[] {0.04, 0.04}, Impulse.bump(4000, 0.05, 1000, 0), EPS);
    }

    @Test
    void fastHitBouncesALittle() {
        // equal masses, 1 block/tick: common speed 0.5, restitution 0.3 splits them by 0.3
        assertArrayEquals(new double[] {0.35, 0.65}, Impulse.bump(1000, 1, 1000, 0), EPS);
    }

    @Test
    void heldShipDoesNotMove() {
        assertArrayEquals(new double[] {0, 0}, Impulse.bump(1000, 0.05, Double.POSITIVE_INFINITY, 0), EPS);
        assertArrayEquals(new double[] {-0.3, 0}, Impulse.bump(1000, 1, Double.POSITIVE_INFINITY, 0), EPS);
    }
}
