package de.spacers.world;

import static de.spacers.world.MagmaChamber.kind;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import de.spacers.world.MagmaChamber.Kind;

class MagmaChamberTest {
    static final int F = 0, TOP = MagmaChamber.DEPTH;

    @Test
    void layout() {
        assertEquals(Kind.ALTAR, kind(0, 0, 0, F, TOP));
        assertEquals(Kind.FLOOR, kind(3, -1, 0, F, TOP));
        assertEquals(Kind.LAVA, kind(9, -1, 0, F, TOP));
        assertEquals(Kind.FLOOR, kind(9, -2, 0, F, TOP));
        assertEquals(Kind.SHELL, kind(9, -3, 0, F, TOP));
        assertEquals(Kind.FLOOR, kind(-16, -1, 0, F, TOP));
        assertEquals(Kind.AIR, kind(0, 24, 0, F, TOP));
        assertEquals(Kind.SHELL, kind(0, 26, 0, F, TOP));
        assertEquals(Kind.NONE, kind(0, 30, 0, F, TOP));
        assertEquals(Kind.NONE, kind(-30, 0, 0, F, TOP));
    }

    @Test
    void pillarsRiseOneOrTwoBlocksFromTheLava() {
        for (int i = 0; i < MagmaChamber.PILLARS; i++) {
            double a = 2 * Math.PI * (i + 0.5) / MagmaChamber.PILLARS;
            int x = (int) Math.round(MagmaChamber.PILLAR_CIRCLE * Math.cos(a)), z = (int) Math.round(MagmaChamber.PILLAR_CIRCLE * Math.sin(a));
            int top = MagmaChamber.pillarTop(i);
            assertTrue(top >= 1 && top <= 2);
            for (int h = -2; h < top; h++) assertEquals(Kind.PILLAR, kind(x, h, z, F, TOP), "pillar " + i + " at " + h);
            assertEquals(Kind.AIR, kind(x, top, z, F, TOP));
        }
    }

    /** The chamber's air touches only shell, floor, lava, pillars or the vent: no terrain shows inside. */
    @Test
    void shellSealsTheDome() {
        for (int x = -25; x <= 25; x++) {
            for (int z = -25; z <= 25; z++) {
                for (int h = -1; h <= 27; h++) {
                    if (kind(x, h, z, F, TOP) != Kind.AIR || Math.hypot(x - MagmaChamber.VENT_OFF, z) < MagmaChamber.VENT_R + 1) continue;
                    for (int[] o : new int[][] {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}}) {
                        assertNotEquals(Kind.NONE, kind(x + o[0], h + o[1], z + o[2], F, TOP), "open at " + x + " " + h + " " + z);
                    }
                }
            }
        }
    }

    /** Walk the spiral ramp from the chamber floor up to the caldera: never more than a step up, always headroom. */
    @Test
    void rampClimbsFromTheFloorToTheCaldera() {
        int h = -1, steps = 0; // standing on the floor block
        for (double t = 0.01; h < TOP - 3; t += 0.004) {
            double a = 2 * Math.PI * t;
            int x = (int) Math.round(MagmaChamber.VENT_OFF + 2.9 * Math.cos(a)), z = (int) Math.round(2.9 * Math.sin(a));
            int next = Integer.MIN_VALUE;
            for (int c = h + 1; c >= h - 1; c--) {
                Kind k = kind(x, c, z, F, TOP);
                if ((k == Kind.RAMP || c == -1 && k != Kind.AIR) && kind(x, c + 1, z, F, TOP) == Kind.AIR && kind(x, c + 2, z, F, TOP) == Kind.AIR) {
                    next = c;
                    break;
                }
            }
            assertNotEquals(Integer.MIN_VALUE, next, "no step at turn " + t + " from " + h + " (" + x + ", " + z + ")");
            h = Math.max(h, next);
            assertTrue(++steps < 20_000, "ramp does not climb");
        }
    }
}
