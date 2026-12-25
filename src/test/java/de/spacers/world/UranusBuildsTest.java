package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.Test;

class UranusBuildsTest {
    private static final long[] SEEDS = {1, 2, 3, 77, 123_456_789L};
    private static final int[][] SIDES = {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};

    /** On level ground: what the plan leaves alone is rock below y 0 and air above. */
    private static JupiterArt world(JupiterArt.Plan plan, int u, int y, int w) {
        JupiterArt a = plan.block(u, y, w);
        return a != JupiterArt.NONE ? a : y < 0 ? JupiterArt.ROCK : JupiterArt.AIR;
    }

    private static boolean free(JupiterArt a) {
        return switch (a) {
            case AIR, CARPET, GRIT_LAYER, DOOR_LOWER, DOOR_UPPER, SWITCH -> true;
            default -> false;
        };
    }

    /** Everywhere one gets on foot from u/y/w: stairs and steps of one block up, three down. */
    private static Set<List<Integer>> walk(JupiterArt.Plan plan, int u, int y, int w) {
        Set<List<Integer>> seen = new HashSet<>();
        ArrayDeque<List<Integer>> todo = new ArrayDeque<>(List.of(List.of(u, y, w)));
        while (!todo.isEmpty()) {
            List<Integer> at = todo.poll();
            if (Math.abs(at.get(0)) > CatcherLayout.REACH || Math.abs(at.get(2)) > CatcherLayout.REACH || !seen.add(at)) continue;
            for (int[] d : new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}})
                for (int dy = 1; dy >= -3; dy--) {
                    int uu = at.get(0) + d[0], yy = at.get(1) + dy, ww = at.get(2) + d[1];
                    JupiterArt floor = world(plan, uu, yy - 1, ww);
                    if (!free(world(plan, uu, yy, ww)) || !free(world(plan, uu, yy + 1, ww)) || free(floor) || floor == JupiterArt.LAVA) continue;
                    todo.add(List.of(uu, yy, ww));
                    break;
                }
        }
        return seen;
    }

    @Test
    void onFootFromThePadToEverything() {
        for (long seed : SEEDS) {
            CatcherLayout plan = CatcherLayout.of(seed);
            Set<List<Integer>> walk = walk(plan, -40, 1, 0);
            assertTrue(walk.contains(List.of(CatcherLayout.CONSOLE[0] - 1, CatcherLayout.FLOOR, 0)), "the console, seed " + seed);
            assertTrue(walk.contains(List.of(CatcherLayout.YIELD[0], CatcherLayout.FLOOR, CatcherLayout.YIELD[2] + 1)), "the yield, seed " + seed);
            assertTrue(walk.contains(List.of(0, CatcherLayout.FLOOR, CatcherLayout.SPHERE_W)), "the pressure sphere, seed " + seed);
            assertTrue(walk.contains(List.of(CatcherLayout.RAIL_U + 2, 1, -CatcherLayout.RAIL_W)), "the gantry, seed " + seed);
            assertTrue(walk.contains(List.of(CatcherLayout.ELECTRODE[0], 0, 0)), "between the electrodes, seed " + seed);
        }
    }

    @Test
    void thePressureSphereIsTight() {
        CatcherLayout plan = CatcherLayout.of(5);
        Set<List<Integer>> room = new HashSet<>();
        ArrayDeque<List<Integer>> todo = new ArrayDeque<>(List.of(List.of(CatcherLayout.GENERATOR[0], CatcherLayout.GENERATOR[1] + 1, CatcherLayout.GENERATOR[2])));
        while (!todo.isEmpty()) {
            List<Integer> at = todo.poll();
            if (!room.add(at)) continue;
            assertTrue(room.size() < 700, "it leaks at " + at);
            for (int[] d : SIDES) {
                int u = at.get(0) + d[0], y = at.get(1) + d[1], w = at.get(2) + d[2];
                JupiterArt a = world(plan, u, y, w);
                switch (a) {
                    case HULL, DECK, GLASS, LAMP, FRAME, GENERATOR, DOOR_LOWER, DOOR_UPPER -> {} // full blocks and closed doors
                    default -> todo.add(List.of(u, y, w));
                }
            }
        }
        assertTrue(room.size() > 300, room.size() + " blocks of air");
        assertTrue(room.stream().allMatch(at -> at.get(2) > CatcherLayout.R + 4), "the lock is outside");
    }

    @Test
    void theLavaStaysInTheCrack() {
        for (long seed : SEEDS) {
            CatcherLayout plan = CatcherLayout.of(seed);
            int lava = 0;
            for (int u = -30; u <= 30; u++)
                for (int w = -30; w <= 30; w++)
                    for (int y = -CatcherLayout.DOWN; y < 0; y++) {
                        if (plan.block(u, y, w) != JupiterArt.LAVA) continue;
                        lava++;
                        for (int[] d : SIDES) if (d[1] <= 0) assertFalse(free(world(plan, u + d[0], y + d[1], w + d[2])), "lava runs out at " + u + " " + y + " " + w);
                    }
            assertTrue(lava > 80, lava + " of lava");
        }
    }

    /** Closed as built; open at the last stage, wider and with nothing left of the buds; no cup ever over the landing pad, none through anything. */
    @Test
    void theCupsOpenAndClose() {
        for (long seed : SEEDS) {
            CatcherLayout plan = CatcherLayout.of(seed);
            Map<List<Integer>, JupiterArt> now = new HashMap<>();
            each(plan, (u, y, w, a) -> {
                if (a == JupiterArt.PETAL || a == JupiterArt.PETAL_RIB) now.put(List.of(u, y, w), a);
            });
            Map<List<Integer>, JupiterArt> built = new HashMap<>(now);
            for (int s = 0; s < CatcherLayout.STAGES; s++) turn(plan, s, s + 1, now);
            assertTrue(now.size() > 3_000, now.size() + " blocks of cups");
            Map<List<Integer>, JupiterArt> atOnce = new HashMap<>(built);
            turn(plan, 0, CatcherLayout.STAGES, atOnce);
            assertEquals(atOnce.keySet(), now.keySet(), "stage by stage or at once");
            for (List<Integer> at : now.keySet())
                assertFalse(at.get(1) > 6 && at.get(0) <= CatcherLayout.PAD_U && at.get(0) >= CatcherLayout.PAD_END && Math.abs(at.get(2)) <= CatcherLayout.PAD_W, "over the pad: " + at);
            for (int s = CatcherLayout.STAGES; s > 0; s--) turn(plan, s, s - 1, now);
            assertEquals(built.keySet(), now.keySet(), "closed as before");
        }
    }

    private static void turn(CatcherLayout plan, int from, int to, Map<List<Integer>, JupiterArt> cells) {
        plan.turn(from, to, (u, y, w, a) -> {
            if (a == JupiterArt.AIR) cells.remove(List.of(u, y, w));
            else cells.put(List.of(u, y, w), a);
        });
    }

    /** Over the heaps on the ground the grit always lies in a pipe. */
    @Test
    void theStemsAreWhole() {
        for (long seed : SEEDS) {
            CatcherLayout plan = CatcherLayout.of(seed);
            int[] bare = {0};
            each(plan, (u, y, w, a) -> {
                if (a != JupiterArt.GRIT || y < 7) return;
                for (int[] d : SIDES) if (d[1] == 0 && free(world(plan, u + d[0], y, w + d[2]))) bare[0]++;
            });
            assertEquals(0, bare[0], "open sides, seed " + seed);
        }
    }

    @Test
    void roomToLandOnThePad() {
        for (long seed : SEEDS) {
            CatcherLayout plan = CatcherLayout.of(seed);
            for (int u = CatcherLayout.RAIL_END; u <= CatcherLayout.RAIL_U; u++)
                for (int w = 1 - CatcherLayout.RAIL_W; w < CatcherLayout.RAIL_W; w++) {
                    assertFalse(free(plan.block(u, 0, w)));
                    for (int y = 1; y <= CatcherLayout.UP; y++) assertTrue(free(world(plan, u, y, w)), "seed " + seed + ", over the pad at " + u + " " + y + " " + w);
                }
        }
    }

    private static void each(CatcherLayout plan, CatcherLayout.Change cell) {
        for (int u = -CatcherLayout.REACH; u <= CatcherLayout.REACH; u++)
            for (int w = -CatcherLayout.REACH; w <= CatcherLayout.REACH; w++) for (int y = 0; y <= CatcherLayout.UP; y++) cell.at(u, y, w, plan.block(u, y, w));
    }

    /** Through the missing window and stooping (1.5 blocks) to the chest in the stern, no step higher than half a block on the way. */
    @Test
    void throughTheCrushedShip() {
        for (int y = 0; y <= 1; y++) for (int w = 1; w <= 5; w++) assertTrue(free(world(DiverLayout::block, DiverLayout.WINDOW, y, w)), "in at the window, " + y + " " + w);
        double before = Double.NaN, roof = 0;
        for (int u = DiverLayout.WINDOW; u > -14; u--) {
            double floor = 0, ceiling = 0;
            for (int y = 14; y > -7; y--) {
                JupiterArt a = world(DiverLayout::block, u, y, 0);
                if (free(a)) {
                    if (ceiling == 0) ceiling = y + 1;
                } else if (a == JupiterArt.DECK_HIGH) ceiling = y + 0.5;
                else if (ceiling != 0) {
                    floor = a == JupiterArt.DECK_LOW ? y + 0.5 : y + 1;
                    break;
                }
                if (y > DiverLayout.middle(u) + 1) ceiling = 0; // still over the hull
            }
            assertTrue(ceiling - floor >= 1.5, "too low at " + u + ": " + floor + " to " + ceiling);
            if (!Double.isNaN(before)) {
                assertTrue(Math.abs(floor - before) <= 0.5, "step at " + u + ": " + before + " to " + floor);
                assertTrue(Math.min(ceiling, roof) - Math.max(floor, before) >= 1.5, "too low between " + u + " and the next");
            }
            before = floor;
            roof = ceiling;
        }
        int chests = 0, lights = 0, missing = 0;
        for (int u = -DiverLayout.REACH; u <= DiverLayout.REACH; u++)
            for (int y = -DiverLayout.DOWN; y <= DiverLayout.UP; y++)
                for (int w = -DiverLayout.REACH; w <= DiverLayout.REACH; w++) {
                    JupiterArt a = DiverLayout.block(u, y, w);
                    if (a == JupiterArt.CHEST || a == JupiterArt.CHEST_SUPPLIES) chests++;
                    if (a == JupiterArt.LANTERN_UP) lights++;
                    if (Math.abs(w) == DiverLayout.REACH || Math.abs(u) == DiverLayout.REACH) assertEquals(JupiterArt.NONE, a);
                    if (w > 0 && DiverLayout.block(u, y, -w) == JupiterArt.LENS && a != JupiterArt.LENS) missing++;
                }
        assertEquals(2, chests);
        assertEquals(1, lights);
        assertTrue(missing >= 4, "one window is missing: " + missing);
    }
}
