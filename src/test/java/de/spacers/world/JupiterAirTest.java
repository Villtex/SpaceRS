package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import de.spacers.world.JupiterAir.Layer;

class JupiterAirTest {
    @Test
    void layersTopToBottom() {
        assertEquals(Layer.HAZE, JupiterAir.layer(900));
        assertEquals(Layer.AMMONIA, JupiterAir.layer(600));
        assertEquals(Layer.BROWN, JupiterAir.layer(300));
        assertEquals(Layer.WATER, JupiterAir.layer(100));
        assertEquals(Layer.FLOOR, JupiterAir.layer(79));
    }

    @Test
    void warmerWithDepthWithoutJumps() {
        assertEquals(-110, JupiterAir.temperature(950));
        assertEquals(-110, JupiterAir.temperature(JupiterAir.HAZE), 1e-9);
        assertEquals(0, JupiterAir.temperature(JupiterAir.BROWN), 1e-9);
        assertEquals(150, JupiterAir.temperature(JupiterAir.FLOOR), 1e-9);
        assertEquals(150, JupiterAir.temperature(-60));
        for (double y = 1000; y > -64; y -= 1) assertTrue(JupiterAir.temperature(y - 1) >= JupiterAir.temperature(y));
    }

    @Test
    void bandsTurnAndFade() {
        assertEquals(1, JupiterAir.wind(0, 400), 1e-9); // equator, in the clouds: full eastward
        assertTrue(JupiterAir.wind(3000, 400) < -0.9); // next band west
        assertEquals(0, JupiterAir.wind(1500, 400), 1e-9); // calm where they meet
        assertTrue(JupiterAir.zone(0) && !JupiterAir.zone(3000));
        assertEquals(0.2, JupiterAir.wind(0, 700.0001), 1e-3); // the haze is weak
        assertEquals(0, JupiterAir.wind(0, 1000), 1e-9);
        assertEquals(0.4, Math.abs(JupiterAir.wind(36_000, 400)), 0.05); // near the pole
    }

    @Test
    void scoopTakesMoreDeeperAndFaster() {
        assertEquals(0, JupiterAir.scooped(3, 0.05)); // hovering: nothing
        assertEquals(2.5, JupiterAir.scooped(1, 0.5), 1e-9); // 5 mB a block
        assertTrue(JupiterAir.scooped(3, 0.5) > JupiterAir.scooped(0.16, 0.5));
        assertTrue(JupiterAir.scooped(1, 1) > JupiterAir.scooped(1, 0.5));
    }
}
