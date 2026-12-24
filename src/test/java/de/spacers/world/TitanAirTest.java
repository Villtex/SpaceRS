package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TitanAirTest {
    /** Rare, and more often round the poles; it comes and goes and has an edge, both without a jump. */
    @Test
    void methaneRain() {
        double equator = share(0), pole = share(-7_500);
        System.out.println("rain: equator " + equator + ", pole " + pole);
        assertTrue(equator > 0.005 && equator < 0.04, "equator " + equator);
        assertTrue(pole > 0.05 && pole < 0.2, "pole " + pole);
        double last = TitanAir.rain(0, -7_500, 0);
        for (int t = 1; t < 100_000; t++) {
            double now = TitanAir.rain(0, -7_500, t);
            assertTrue(Math.abs(now - last) < 0.01, "jump at tick " + t);
            last = now;
        }
        last = TitanAir.rain(-17_500, -7_500, 5_000);
        for (int x = -17_499; x < 17_500; x++) {
            double now = TitanAir.rain(x, -7_500, 5_000);
            assertTrue(Math.abs(now - last) < 0.01, "jump at x " + x);
            last = now;
        }
    }

    private static double share(double z) {
        int wet = 0, all = 0;
        for (double x = -17_000; x <= 17_000; x += 500) {
            for (int t = 0; t < 2_400_000; t += 1_000, all++) if (TitanAir.rain(x, z, t) > 0.3) wet++;
        }
        return (double) wet / all;
    }

    @Test
    void hazeByHeight() {
        assertEquals(180, TitanAir.sight(90, 0), 1);
        assertEquals(80, TitanAir.sight(90, 1), 1);
        assertEquals(40, TitanAir.sight(300, 1), 1);
        assertTrue(TitanAir.sight(780, 0) > 500);
        assertEquals(1, TitanAir.cover(550), 1e-9);
        assertEquals(0, TitanAir.cover(700), 1e-9);
        for (int y = 0; y < 1_000; y++) assertTrue(Math.abs(TitanAir.sight(y + 1, 0) - TitanAir.sight(y, 0)) < 6, "sight jumps at " + y);
    }

    /** The drag {@link LowGravity} sets on Titan: a fall of any depth ends at {@link Titan#FALL}, 8 m/s. */
    @Test
    void fallsEndGently() {
        double g = LowGravity.GRAVITY * 1.35 / LowGravity.EARTH, drag = LowGravity.titanDrag(g), v = 0;
        for (int i = 0; i < 2_000; i++) v = (v + g) * drag;
        assertEquals(0.4, v, 1e-6);
        assertEquals(2, LowGravity.jumpHeight(LowGravity.jumpStrength(2, g, drag), g, drag), 0.01);
    }
}
