package de.spacers.mob;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import de.spacers.world.ThroneHallLayout;
import de.spacers.world.ThroneHallLayout.Kind;

class SeaRingsTest {
    /** Blocks a tick somebody swims in a sprint (life/Weightless). */
    private static final double SPRINT = 0.26;

    @Test
    void oneSwimsFromGapToGapInTime() {
        for (int seed = 0; seed < 500; seed++)
            for (int i = 0; i < SeaRings.COUNT; i++) {
                double[] gap = SeaRings.gap(seed, i);
                assertFalse(SeaRings.strikes(seed, i, gap[0], gap[1]), "the gap lets one through");
                assertTrue(gap[1] - SeaRings.GAP > 0.5 && gap[1] + SeaRings.GAP < ThroneHallLayout.HIGH - 4, "over the floor and under the ceiling: " + gap[1]);
                if (i == 0) continue;
                double[] last = SeaRings.gap(seed, i - 1);
                double way = Math.hypot(gap[0] - last[0], gap[1] - last[1]);
                assertTrue(way < SPRINT * SeaRings.NEXT && way > 3, "from one to the next: " + way);
            }
    }

    @Test
    void theRingsFillTheHallAndNoPillarStandsInTheMiddleOfAGap() {
        for (int seed = 0; seed < 200; seed++) {
            for (int x = -18; x <= 18; x += 4) for (int y = 0; y < 28; y += 4) if (Math.hypot(x - SeaRings.gap(seed, 0)[0], y - SeaRings.gap(seed, 0)[1]) > SeaRings.GAP) assertTrue(SeaRings.strikes(seed, 0, x, y), x + " " + y);
            double[] gap = SeaRings.gap(seed, 0);
            for (int z = -12; z < 34; z++) assertEquals(Kind.NONE, ThroneHallLayout.pillar((int) Math.floor(gap[0]), (int) Math.floor(gap[1]) + ThroneHallLayout.FEET_Y, z));
        }
    }

    @Test
    void oneAfterTheOther() {
        assertTrue(SeaRings.at(1, SeaRings.NEXT - 1) < 0 && SeaRings.at(1, SeaRings.NEXT + 1) > 0);
        assertTrue(SeaRings.at(SeaRings.COUNT - 1, SeaRings.lasts() + 3) > SeaRings.FAR);
    }
}
