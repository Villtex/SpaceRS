package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpokesTest {
    @Test
    void onlyOverTheBRing() {
        for (int i = 0; i < 2_000; i++) {
            double a = i * 0.00314;
            for (double r : new double[] {RingTerrain.INNER + 500, RingTerrain.B_RING - 5, RingTerrain.CASSINI + 85, RingTerrain.OUTER - 500})
                assertEquals(0, Spokes.at(r * Math.cos(a), r * Math.sin(a), 5_000));
        }
    }

    @Test
    void coverPartOfTheRingAndFade() {
        int dark = 0, all = 0;
        for (double a = 0; a < 2 * Math.PI; a += 0.0004)
            for (double r = RingTerrain.B_RING; r < RingTerrain.CASSINI; r += 500, all++)
                if (Spokes.at(r * Math.cos(a), r * Math.sin(a), 20_000) > 0.3) dark++;
        double share = (double) dark / all;
        System.out.printf("spokes cover %.1f %% of the B ring%n", 100 * share);
        assertTrue(share > 0.02 && share < 0.12, "share " + share);
        // where one stands now nothing is left a life later at the latest, or another has taken its place after a pause
        double x = 0, z = 0;
        for (double a = 0; a < 6 && x == 0; a += 0.0004)
            if (Spokes.at(37_000 * Math.cos(a), 37_000 * Math.sin(a), 20_000) > 0.8) {
                x = 37_000 * Math.cos(a);
                z = 37_000 * Math.sin(a);
            }
        double least = 1;
        for (int t = 0; t <= Spokes.LIFE; t += 100) least = Math.min(least, Spokes.at(x, z, 20_000 + t));
        assertTrue(least < 0.01, "goes away: " + least);
    }

    /** Neither a step in time nor one across the seam of the ring makes a jump. */
    @Test
    void changesSmoothly() {
        for (int i = 0; i < 20_000; i++) {
            double a = Math.PI + (i - 10_000) * 2e-5, x = 37_000 * Math.cos(a), z = 37_000 * Math.sin(a);
            assertEquals(Spokes.at(x, z, 30_000), Spokes.at(37_000 * Math.cos(a + 2e-5), 37_000 * Math.sin(a + 2e-5), 30_000), 0.07);
            assertEquals(Spokes.at(x, z, 30_000 + i), Spokes.at(x, z, 30_001 + i), 0.02);
        }
    }
}
