package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import de.spacers.world.CloudStationLayout.Art;

class CloudStationLayoutTest {
    static final int R = CloudStationLayout.REACH + 4, Y0 = -CloudStationLayout.DOWN - 4, Y1 = CloudStationLayout.UP + 4;

    @Test
    void withinReachOneChestOneLightSealedLab() {
        for (long seed = 0; seed < 100; seed++) {
            CloudStationLayout p = new CloudStationLayout(seed * 7919 + 3);
            int chests = 0, lights = 0, solar = 0, chains = 0;
            for (int u = -R; u <= R; u++) {
                for (int w = -R; w <= R; w++) {
                    for (int y = Y0; y <= Y1; y++) {
                        Art a = p.block(u, y, w);
                        if (a == Art.NONE) continue;
                        assertTrue(u * u + w * w <= CloudStationLayout.REACH * CloudStationLayout.REACH, "out of reach " + u + "," + w + " seed " + seed);
                        assertTrue(y >= -CloudStationLayout.DOWN && y <= CloudStationLayout.UP, "out of height " + y);
                        if (a == Art.CHEST_SUPPLIES) chests++;
                        if (a == Art.LANTERN) lights++;
                        if (a == Art.SOLAR) solar++;
                        if (a == Art.CHAIN) chains++;
                        // the lab is airtight: its air only touches walls, doors, furniture or more air
                        if (a == Art.AIR) {
                            for (int[] d : new int[][] { { 1, 0, 0 }, { -1, 0, 0 }, { 0, 1, 0 }, { 0, -1, 0 }, { 0, 0, 1 }, { 0, 0, -1 } }) {
                                assertTrue(p.block(u + d[0], y + d[1], w + d[2]) != Art.NONE, "lab leaks at " + u + "," + y + "," + w);
                            }
                        }
                    }
                }
            }
            assertEquals(1, chests, "chests " + seed);
            assertEquals(1, lights, "lights " + seed);
            assertTrue(solar >= 40, "solar " + solar);
            assertTrue(chains >= 60, "straps " + chains);
        }
    }

    @Test
    void padIsClearForLandingAndCornerSags() {
        int deepest = 0;
        for (long seed = 0; seed < 100; seed++) {
            CloudStationLayout p = new CloudStationLayout(seed);
            for (int u = 4; u <= 13; u++) {
                for (int w = -9; w <= -1; w++) {
                    assertTrue(p.block(u, 0, w) == Art.PAD || p.block(u, 0, w) == Art.RIM, "pad " + u + "," + w);
                    for (int y = 1; y <= 12; y++) assertEquals(Art.NONE, p.block(u, y, w), "over the pad " + u + "," + y + "," + w);
                }
            }
            deepest = Math.min(deepest, p.drop(16, 6));
        }
        assertTrue(deepest <= -4, "sag " + deepest);
    }
}
