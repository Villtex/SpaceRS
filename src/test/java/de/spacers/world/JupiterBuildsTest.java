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
            assertTrue(n.getOrDefault(JupiterArt.BARS, 0) >= 30, "lines " + n);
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
            assertTrue(n.getOrDefault(JupiterArt.ROD_UP, 0) >= 9 && n.getOrDefault(JupiterArt.BARS, 0) >= 80, "crown and guys " + n);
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

    @Test
    void refinery() {
        Set<Integer> burst = new HashSet<>(), broken = new HashSet<>();
        for (long seed = 0; seed < 40; seed++) {
            RefineryLayout p = new RefineryLayout(seed * 7919 + 5);
            Map<JupiterArt, Integer> n = scan(p, RefineryLayout.REACH, RefineryLayout.DOWN, RefineryLayout.UP, seed);
            assertEquals(1, n.getOrDefault(JupiterArt.CHEST, 0), "chests " + seed);
            assertEquals(1, n.getOrDefault(JupiterArt.BURNER, 0), "burner " + seed);
            assertEquals(0, n.getOrDefault(JupiterArt.LANTERN, 0) + n.getOrDefault(JupiterArt.LIGHT, 0), "the burner is the one light");
            assertEquals(4, n.getOrDefault(JupiterArt.DOOR_LOWER, 0) + n.getOrDefault(JupiterArt.DOOR_UPPER, 0), "airlock doors");
            assertEquals(54, n.getOrDefault(JupiterArt.SCOOP, 0), "three booms with 3 × 3 × 2 scoops");
            assertTrue(n.getOrDefault(JupiterArt.DOME, 0) + n.getOrDefault(JupiterArt.ORANGE, 0) >= 2000 && n.getOrDefault(JupiterArt.SEAM, 0) >= 200, "envelope " + n);
            assertTrue(n.getOrDefault(JupiterArt.CHAIN, 0) >= 120, "chains " + n);
            sealed(p, RefineryLayout.REACH, RefineryLayout.DOWN, RefineryLayout.UP, RefineryLayout.HOUSE_BACK, RefineryLayout.HOUSE_FRONT, "control house");
            // the envelope is open below: straight up from the burner no block until the top
            for (int y = RefineryLayout.PLATFORM + 2; y < RefineryLayout.EQ + RefineryLayout.R - 1; y++) assertEquals(JupiterArt.NONE, p.block(0, y, 0), "mouth " + y);
            // the ladder climbs from the deck to the grate, beside the riser, and comes out next to the burner with head room
            for (int y = 0; y <= RefineryLayout.PLATFORM; y++) assertEquals(JupiterArt.LADDER, p.block(1, y, 0), "ladder " + y);
            assertEquals(JupiterArt.NONE, p.block(1, RefineryLayout.PLATFORM + 1, 0));
            assertEquals(JupiterArt.BARREL, p.block(-1, RefineryLayout.PLATFORM + 1, 0), "helium-3 barrel next to the burner");
            // the dock is open towards the deck
            for (int w = -5; w <= 5; w++) assertEquals(JupiterArt.DECK, p.block(RefineryLayout.HALF_U, -1, w));
            burst.add(p.burst);
            broken.add(p.broken);
        }
        assertEquals(4, burst.size(), "burst tank varies");
        assertEquals(4, broken.size(), "broken boom varies");
    }

    @Test
    void tankerWreck() {
        Set<Integer> burst = new HashSet<>();
        int bowUp = 0, lost = 0;
        for (long seed = 0; seed < 300; seed++) {
            TankerWreckLayout p = new TankerWreckLayout(seed * 7919 + 5);
            Map<JupiterArt, Integer> n = scan(p, TankerWreckLayout.REACH, TankerWreckLayout.DOWN, TankerWreckLayout.UP, seed);
            assertEquals(2, n.getOrDefault(JupiterArt.CHEST, 0), "chests " + seed);
            assertEquals(1, n.getOrDefault(JupiterArt.LIGHT, 0), "light " + seed);
            assertTrue(n.getOrDefault(JupiterArt.TITANIUM, 0) >= 200 && n.getOrDefault(JupiterArt.BAND, 0) >= 40 && n.getOrDefault(JupiterArt.HULL, 0) >= 150,
                    "tanks, bridge and engine block " + n);
            for (int[] c : new int[][] { p.captain, p.cargo }) {
                boolean open = false;
                for (int[] d : SIDES) open |= p.block(c[0] + d[0], c[1] + d[1], c[2] + d[2]) == JupiterArt.AIR;
                assertTrue(open, "chest walled in " + seed);
            }
            double[] w = p.world(3, -1, 2), back = p.local(w[0], w[1], w[2]);
            assertEquals(3, back[0], 1e-9);
            assertEquals(-1, back[1], 1e-9);
            assertEquals(2, back[2], 1e-9);
            burst.add(p.burst);
            if (p.pitchDeg > 0) bowUp++;
            if (p.lost >= 0) lost++;
            assertTrue(p.lost != p.burst, "the burst tank is not the lost one");
        }
        assertEquals(3, burst.size(), "burst tank varies");
        assertTrue(bowUp > 100 && bowUp < 200, "bow up and down " + bowUp);
        assertTrue(lost > 100 && lost < 200, "a tank torn away in about half " + lost);
    }

    /** Chains only join straight up and down: every chain has a block above and below it. */
    @Test
    void chainsHangStraight() {
        JupiterArt.Plan[] plans = { new RefineryLayout(5), new JupiterProbeLayout(5), new LightningStationLayout(5), new ObservatoryLayout(5) };
        for (JupiterArt.Plan p : plans) {
            for (int u = -40; u <= 40; u++) {
                for (int w = -40; w <= 40; w++) {
                    for (int y = -40; y <= 70; y++) {
                        if (p.block(u, y, w) != JupiterArt.CHAIN) continue;
                        assertTrue(p.block(u, y + 1, w) != JupiterArt.NONE && p.block(u, y - 1, w) != JupiterArt.NONE, "loose chain " + p + " " + u + "," + y + "," + w);
                    }
                }
            }
        }
    }

    /** A line drawn with crosses() steps face to face, so bars and blocks along it join up. */
    @Test
    void linesJoinUp() {
        double[] a = { -3.2, 0.4, 1.7 }, b = { 6.6, 11.3, -4.1 };
        Set<String> cells = new HashSet<>();
        for (int u = -10; u <= 10; u++) for (int y = -2; y <= 13; y++) for (int w = -10; w <= 10; w++) if (JupiterArt.crosses(u, y, w, a, b)) cells.add(u + "," + y + "," + w);
        assertTrue(cells.contains("-3,0,2") && cells.contains("7,11,-4"), "ends " + cells);
        for (String s : cells) {
            String[] q = s.split(",");
            int u = Integer.parseInt(q[0]), y = Integer.parseInt(q[1]), w = Integer.parseInt(q[2]), faces = 0;
            for (int[] d : SIDES) if (cells.contains((u + d[0]) + "," + (y + d[1]) + "," + (w + d[2]))) faces++;
            assertTrue(faces >= 1, "cell without a face neighbour " + s);
        }
    }

    @Test
    void fixedPlaces() {
        // the refinery's chunk (0, 575) lies on the 575-chunk grid of its structure set and is the only one taken there
        int sx = (int) JupiterAir.SPOT_X, sz = (int) JupiterAir.SPOT_Z;
        assertEquals(0, Math.floorMod(sx >> 4, 575));
        assertEquals(0, Math.floorMod(sz >> 4, 575));
        assertTrue(JupiterArt.fixedChunk(0, 575, sx, sz, 1));
        assertTrue(!JupiterArt.fixedChunk(0, 576, sx, sz, 1) && !JupiterArt.fixedChunk(1, 575, sx, sz, 1));
        // each ring cyclone gets exactly one wreck chunk on the 8-chunk grid, inside its calm eye, none at the pole
        int wrecks = 0;
        for (int cx = -75_000 >> 4; cx <= 75_000 >> 4; cx += 8) {
            for (int cz : new int[] { -2168, -2160, -2152, 2152, 2160, 2168, -2344, 2344 }) {
                int x = cx * 16 + 8, z = cz * 16 + 8;
                double[] eye = JupiterAir.ringEye(x, z);
                if (eye == null || !JupiterArt.fixedChunk(cx, cz, (int) Math.floor(eye[0]), (int) Math.floor(eye[1]), 8)) continue;
                wrecks++;
                assertTrue(JupiterAir.cyclone(x, z) < JupiterAir.EYE, "wreck chunk in the eye " + cx + "," + cz);
            }
        }
        assertEquals(13, wrecks, "eight cyclones in the north, five in the south");
    }
}
