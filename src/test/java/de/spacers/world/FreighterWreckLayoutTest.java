package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import de.spacers.world.FreighterWreckLayout.Art;

class FreighterWreckLayoutTest {
    static final int R = FreighterWreckLayout.REACH + 6, Y0 = -16, Y1 = 40;

    @Test
    void twoChestsAllInReachAndPlausibleSize() {
        for (long seed = 0; seed < 200; seed++) {
            FreighterWreckLayout p = new FreighterWreckLayout(seed * 7919 + 3);
            int chests = 0, blocks = 0;
            for (int x = -R; x <= R; x++) {
                for (int z = -R; z <= R; z++) {
                    boolean near = Math.sqrt(x * x + z * z) <= FreighterWreckLayout.REACH;
                    for (int y = Y0; y <= Y1; y++) {
                        Art a = p.block(x, y, z);
                        if (a == Art.NONE) continue;
                        assertTrue(near, "ship block out of reach " + seed + " at " + x + "," + y + "," + z);
                        if (a == Art.CHEST_CAPTAIN || a == Art.CHEST_CARGO) chests++;
                        else if (a != Art.AIR) blocks++;
                    }
                    for (int y = 0; y <= 1; y++) assertTrue(near || p.flat(x, y, z) == Art.NONE, "ground piece out of reach " + seed);
                }
            }
            assertEquals(2, chests, "chests " + seed);
            assertTrue(blocks >= 250 && blocks <= 900, "blocks " + blocks + " seed " + seed);
        }
    }

    @Test
    void varies() {
        Set<Integer> lagen = new HashSet<>(), yaws = new HashSet<>();
        for (long seed = 0; seed < 200; seed++) {
            FreighterWreckLayout p = new FreighterWreckLayout(seed * 7919 + 3);
            lagen.add(p.lage);
            yaws.add(p.yaw);
            assertTrue(p.pitch >= 20 && p.pitch <= 30);
        }
        assertEquals(3, lagen.size());
        assertEquals(8, yaws.size());
    }

    /** The underside of an upright wreck rises at the pitch angle (least-squares slope over the bow and middle; torn cells and ribs blur it by a few degrees). */
    @Test
    void measuredTiltMatchesPitch() {
        int checked = 0;
        for (long seed = 0; seed < 200; seed++) {
            FreighterWreckLayout p = new FreighterWreckLayout(seed * 7919 + 3);
            if (p.lage != 0) continue;
            double fx = Math.cos(Math.toRadians(p.yaw * 45)), fz = Math.sin(Math.toRadians(p.yaw * 45));
            double n = 0, sx = 0, sy = 0, sxx = 0, sxy = 0;
            for (double u = 7; u <= 16; u += 0.25) {
                double d = u * Math.cos(Math.toRadians(p.pitch));
                int x = (int) Math.round(d * fx), z = (int) Math.round(d * fz), low = Y0;
                for (int y = Y0; y <= Y1; y++) if (p.block(x, y, z) != Art.NONE) { low = y; break; }
                n++; sx += d; sy += low; sxx += d * d; sxy += d * low;
            }
            double slope = (n * sxy - sx * sy) / (n * sxx - sx * sx);
            double deg = Math.toDegrees(Math.atan(slope));
            assertTrue(Math.abs(deg - p.pitch) <= 6, "measured " + deg + " pitch " + p.pitch + " seed " + seed);
            checked++;
        }
        assertTrue(checked > 30);
    }
}
