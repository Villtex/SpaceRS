package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import de.spacers.world.VenusProbeLayout.Art;

class VenusProbeLayoutTest {
    static final int R = VenusProbeLayout.REACH + 4, Y0 = -8, Y1 = 14;

    @Test
    void frameRoundTrips() {
        VenusProbeLayout p = new VenusProbeLayout(5);
        double[] w = p.world(1.5, -2, 0.7), l = p.local(w[0], w[1], w[2]);
        assertEquals(1.5, l[0], 1e-9);
        assertEquals(-2, l[1], 1e-9);
        assertEquals(0.7, l[2], 1e-9);
    }

    @Test
    void oneChestInsideClosedHullWithHatchAndLight() {
        for (long seed = 0; seed < 300; seed++) {
            VenusProbeLayout p = new VenusProbeLayout(seed * 7919 + 3);
            int chests = 0, light = 0, hull = 0, shield = 0, chute = 0;
            for (int x = -R; x <= R; x++) {
                for (int z = -R; z <= R; z++) {
                    boolean near = Math.sqrt(x * x + z * z) <= VenusProbeLayout.REACH;
                    for (int y = Y0; y <= Y1; y++) {
                        Art a = p.block(x, y, z);
                        if (a == Art.NONE) continue;
                        assertTrue(near, "capsule out of reach " + seed);
                        if (a == Art.CHEST) chests++;
                        if (a == Art.LIGHT) light++;
                        if (a == Art.HULL || a == Art.BAND) hull++;
                    }
                    for (int y = -1; y <= 0; y++) {
                        Art a = p.flat(x, y, z);
                        assertTrue(near || a == Art.NONE, "ground piece out of reach " + seed);
                        if (a == Art.SHIELD) shield++;
                        if (a == Art.CHUTE || a == Art.FOLD) chute++;
                    }
                }
            }
            assertEquals(1, chests, "chests " + seed);
            assertTrue(light >= 1, "light " + seed);
            assertTrue(hull >= 60, "hull " + hull + " seed " + seed);
            assertTrue(shield >= 12, "shield " + seed);
            assertTrue(chute >= 30, "chute " + chute + " seed " + seed);
            // the chest stands in the cabin: its neighbours are cabin air, the hatch, hull or the chest's floor
            int[] c = p.chest;
            int open = 0;
            for (int[] d : new int[][] { { 1, 0, 0 }, { -1, 0, 0 }, { 0, 1, 0 }, { 0, 0, 1 }, { 0, 0, -1 } }) {
                Art n = p.block(c[0] + d[0], c[1] + d[1], c[2] + d[2]);
                if (n == Art.AIR) open++;
                assertTrue(n != Art.NONE, "chest touches the outside " + seed);
            }
            assertTrue(open >= 1, "chest walled in " + seed);
            assertEquals(Art.AIR, p.block(c[0], c[1] + 1, c[2]), "a chest only opens with air above " + seed);
        }
    }

    @Test
    void varies() {
        Set<Integer> lies = new HashSet<>(), shieldSides = new HashSet<>();
        for (long seed = 0; seed < 100; seed++) {
            VenusProbeLayout p = new VenusProbeLayout(seed);
            lies.add(p.lie);
            shieldSides.add((int) Math.floor((Math.atan2(p.shieldZ, p.shieldX) + Math.PI) / (Math.PI / 4) + 0.5) % 8);
        }
        assertEquals(3, lies.size());
        assertEquals(8, shieldSides.size());
    }
}
