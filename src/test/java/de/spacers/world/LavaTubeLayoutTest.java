package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LavaTubeLayoutTest {
    @Test
    void plansFitTheirReachAndKeepTheDomeApart() {
        int valid = 0;
        for (long seed = 0; seed < 500; seed++) {
            LavaTubeLayout p = new LavaTubeLayout(seed * 7919, 100, -300, seed % 3 == 0);
            if (!p.valid) continue;
            valid++;
            assertTrue(p.len >= 120 && p.len <= 180);
            double reach = LavaTubeLayout.REACH;
            for (int i = 0; i < p.len; i++) {
                assertTrue(LavaTubeLayout.dist(p.px[i], p.pz[i], 100.5, -299.5) <= reach - 6);
            }
            assertTrue(LavaTubeLayout.dist(p.domeX + 0.5, p.domeZ + 0.5, 100.5, -299.5) + LavaTubeLayout.DOME_R + 2 <= reach);
            // the tube ends on the dome's axis
            assertEquals(1, Math.abs(p.dirX) + Math.abs(p.dirZ));
            assertEquals(p.dirX, Math.cos(p.heading[p.len - 1]), 1e-9, "end heading " + seed);
            assertEquals(p.dirZ, Math.sin(p.heading[p.len - 1]), 1e-9, "end heading " + seed);
            assertTrue(p.chambers.size() >= 2 && p.chambers.size() <= 4);
            assertTrue(p.gaps.size() >= 2, "gaps " + seed);
            for (LavaTubeLayout.Chamber c : p.chambers) {
                assertTrue(c.kind() != LavaTubeLayout.Kind.ICE || seed % 3 == 0);
                assertTrue(LavaTubeLayout.dist(c.cx() + 0.5, c.cz() + 0.5, 100.5, -299.5) + 6 <= reach);
            }
        }
        assertTrue(valid > 480, "valid plans: " + valid);
    }

    @Test
    void sameSeedSamePlan() {
        LavaTubeLayout a = new LavaTubeLayout(42, 0, 0, false), b = new LavaTubeLayout(42, 0, 0, false);
        assertEquals(a.len, b.len);
        assertEquals(a.domeX, b.domeX);
        assertEquals(a.chambers, b.chambers);
        assertEquals(a.gaps, b.gaps);
    }
}
