package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.EnumMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.Test;

/** Plans of the floating Jupiter builds (Teil 13y1): reach, one chest, the light, sealed rooms, variety. */
class JupiterBuildsTest {
    static final int[][] SIDES = { { 1, 0, 0 }, { -1, 0, 0 }, { 0, 1, 0 }, { 0, -1, 0 }, { 0, 0, 1 }, { 0, 0, -1 } };

    /** Counts every art of the plan and checks that nothing lies outside reach and height (scanned 4 blocks beyond). */
    static Map<JupiterArt, Integer> scan(JupiterArt.Plan p, int reach, int down, int up, long seed) {
        Map<JupiterArt, Integer> n = new EnumMap<>(JupiterArt.class);
        int r = reach + 4;
        for (int u = -r; u <= r; u++) {
            for (int w = -r; w <= r; w++) {
                for (int y = -down - 4; y <= up + 4; y++) {
                    JupiterArt a = p.block(u, y, w);
                    if (a == JupiterArt.NONE) continue;
                    assertTrue(Math.abs(u) <= reach && Math.abs(w) <= reach, "out of reach " + u + "," + w + " seed " + seed);
                    assertTrue(y >= -down && y <= up, "out of height " + y + " seed " + seed);
                    n.merge(a, 1, Integer::sum);
                }
            }
        }
        return n;
    }

    /** Air of a sealed room only touches walls, doors, furniture or more air (checked for air cells with u in [u0, u1]). */
    static void sealed(JupiterArt.Plan p, int reach, int down, int up, int u0, int u1, String what) {
        for (int u = u0; u <= u1; u++) {
            for (int w = -reach; w <= reach; w++) {
                for (int y = -down; y <= up; y++) {
                    if (p.block(u, y, w) != JupiterArt.AIR) continue;
                    for (int[] d : SIDES) assertTrue(p.block(u + d[0], y + d[1], w + d[2]) != JupiterArt.NONE, what + " leaks at " + u + "," + y + "," + w);
                }
            }
        }
    }

    @Test
    void probe() {
        Set<Integer> tilts = new HashSet<>();
        int torn = 0;
        for (long seed = 0; seed < 300; seed++) {
            JupiterProbeLayout p = new JupiterProbeLayout(seed * 7919 + 5);
            Map<JupiterArt, Integer> n = scan(p, JupiterProbeLayout.REACH, JupiterProbeLayout.DOWN, JupiterProbeLayout.UP, seed);
            assertEquals(1, n.getOrDefault(JupiterArt.CHEST, 0), "chests " + seed);
            assertEquals(1, n.getOrDefault(JupiterArt.LIGHT, 0), "light " + seed);
            assertTrue(n.getOrDefault(JupiterArt.TITANIUM, 0) >= 20, "hull " + n);
            assertTrue(n.getOrDefault(JupiterArt.CHUTE_WHITE, 0) + n.getOrDefault(JupiterArt.CHUTE_ORANGE, 0) >= 80, "canopy " + n);
            assertTrue(n.getOrDefault(JupiterArt.CHAIN, 0) >= 18, "lines " + n);
            // the chest lies open to the air inside, so it can be reached through the torn side
            int[] c = p.chest;
            boolean open = false;
            for (int[] d : SIDES) open |= p.block(c[0] + d[0], c[1] + d[1], c[2] + d[2]) == JupiterArt.AIR;
            assertTrue(open, "chest walled in " + seed);
            tilts.add(p.tiltDeg / 10);
            if (p.torn >= 0) torn++;
        }
        assertEquals(Set.of(0, 1, 2, 3), tilts, "tilts");
        assertTrue(torn > 150 && torn < 250, "torn canopies " + torn);
    }

    @Test
    void lightningStation() {
        for (long seed = 0; seed < 300; seed++) {
            LightningStationLayout p = new LightningStationLayout(seed * 7919 + 5);
            Map<JupiterArt, Integer> n = scan(p, LightningStationLayout.REACH, LightningStationLayout.DOWN, LightningStationLayout.UP, seed);
            assertEquals(1, n.getOrDefault(JupiterArt.CHEST, 0), "chests " + seed);
            assertEquals(1, n.getOrDefault(JupiterArt.LANTERN, 0), "light " + seed);
            assertEquals(1, n.getOrDefault(JupiterArt.COLLECTOR, 0), "collector " + seed);
            assertEquals(JupiterArt.COLLECTOR, p.block(0, p.collector(), 0));
            assertEquals(12, n.getOrDefault(JupiterArt.BATTERY_POS, 0) + n.getOrDefault(JupiterArt.BATTERY_NEG, 0), "batteries");
            assertEquals(2, n.getOrDefault(JupiterArt.DOOR_LOWER, 0) + n.getOrDefault(JupiterArt.DOOR_UPPER, 0), "door");
            assertTrue(n.getOrDefault(JupiterArt.ROD_UP, 0) >= 9 && n.getOrDefault(JupiterArt.CHAIN, 0) >= 80, "crown and guys " + n);
            // the collector must sit in the water clouds (y 80..250) whatever height the station gets (house floor 160..214)
            assertTrue(214 + p.collector() < 250 && 160 + p.bottom > 80, "collector out of the water clouds");
            sealed(p, LightningStationLayout.REACH, LightningStationLayout.DOWN, LightningStationLayout.UP, -LightningStationLayout.REACH, LightningStationLayout.REACH, "house");
        }
    }

    @Test
    void observatory() {
        for (long seed = 0; seed < 100; seed++) {
            ObservatoryLayout p = new ObservatoryLayout(seed * 7919 + 5);
            Map<JupiterArt, Integer> n = scan(p, ObservatoryLayout.REACH, ObservatoryLayout.DOWN, ObservatoryLayout.UP, seed);
            assertEquals(1, n.getOrDefault(JupiterArt.CHEST_SUPPLIES, 0), "chests " + seed);
            assertEquals(1, n.getOrDefault(JupiterArt.LANTERN, 0), "light " + seed);
            assertEquals(4, n.getOrDefault(JupiterArt.BED_FOOT, 0) + n.getOrDefault(JupiterArt.BED_HEAD, 0), "two beds");
            assertTrue(n.getOrDefault(JupiterArt.DOME, 0) >= 60 && n.getOrDefault(JupiterArt.TUBE, 0) >= 6, "dome and telescope " + n);
            assertTrue(n.getOrDefault(JupiterArt.SOLAR, 0) >= 40, "solar " + n);
            sealed(p, ObservatoryLayout.REACH, ObservatoryLayout.DOWN, ObservatoryLayout.UP, 0, 10, "module");
            // the telescope pokes out of the dome through the slit
            assertEquals(JupiterArt.LENS, p.block(21, 6, 0));
            // the deck carries the airlock porch and leads round the module to the dome door
            for (int u = -1; u <= 13; u++) assertTrue(p.block(u, -2, 5) == JupiterArt.DECK && p.block(u, -1, 5) == JupiterArt.NONE, "walkway " + u);
        }
    }
}
