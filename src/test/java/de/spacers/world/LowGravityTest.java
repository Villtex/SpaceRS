package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LowGravityTest {
    @Test
    void vanillaJumpIsAboutOneAndAQuarterBlocks() {
        assertEquals(1.25, LowGravity.jumpHeight(LowGravity.JUMP, LowGravity.GRAVITY, LowGravity.DRAG), 0.01);
    }

    @Test
    void moonJumpReachesTwoBlocksWithLessTakeOffSpeed() {
        double g = LowGravity.GRAVITY * 1.62 / LowGravity.EARTH;
        double v = LowGravity.jumpStrength(2.0, g);
        assertEquals(2.0, LowGravity.jumpHeight(v, g, LowGravity.DRAG), 0.01);
        assertTrue(v < LowGravity.JUMP, "v " + v);
        int ticks = 0; // time in the air ≈ 1.8 s (docs/planeten/mond.md)
        for (double y = 0, s = v; y >= 0; ticks++) {
            y += s;
            s = (s - g) * LowGravity.DRAG;
        }
        assertTrue(ticks > 30 && ticks < 40, "ticks " + ticks);
    }
}
