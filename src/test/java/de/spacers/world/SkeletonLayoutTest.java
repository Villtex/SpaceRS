package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

class SkeletonLayoutTest {
    private static boolean free(JupiterArt a) {
        return a == JupiterArt.NONE || a == JupiterArt.AIR || a == JupiterArt.CARPET || a == JupiterArt.STRAND || a == JupiterArt.STRAND_TIP;
    }

    private static boolean stands(int u, int y, int w) {
        return free(SkeletonLayout.block(u, y, w)) && free(SkeletonLayout.block(u, y + 1, w)) && !free(SkeletonLayout.block(u, y - 1, w));
    }

    /** Where one gets on foot from the middle of the open hand, one block up at most. */
    private static Set<List<Integer>> walk() {
        Set<List<Integer>> seen = new HashSet<>();
        ArrayDeque<List<Integer>> todo = new ArrayDeque<>(List.of(List.of(0, 0, SkeletonLayout.PALM_W)));
        while (!todo.isEmpty()) {
            List<Integer> at = todo.poll();
            if (!seen.add(at)) continue;
            for (int[] d : new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}})
                for (int dy = 1; dy >= -2; dy--) {
                    int u = at.get(0) + d[0], y = at.get(1) + dy, w = at.get(2) + d[1];
                    if (!stands(u, y, w)) continue;
                    todo.add(List.of(u, y, w));
                    break;
                }
        }
        return seen;
    }

    @Test
    void onFootFromTheHandToTheOrganAndTheCabin() {
        Set<List<Integer>> walk = walk();
        assertTrue(walk.contains(List.of(0, 0, 0)), "the middle of the skin");
        for (int[] p : SkeletonLayout.PIPES) {
            assertEquals(JupiterArt.PIPE, SkeletonLayout.block(p[0], 1, p[1]));
            assertTrue(walk.contains(List.of(p[0] + 1, 0, p[1])), "before pipe " + p[2]);
        }
        assertTrue(walk.contains(List.of(SkeletonLayout.CABIN_U - 2, 0, 0)), "before the cabin's bolted door");
        assertEquals(JupiterArt.BARS, SkeletonLayout.block(SkeletonLayout.CABIN_U - 1, 1, 0));
    }

    @Test
    void theSkinHasNoHoleAndNobodyWalksOffIt() {
        for (int u = -28; u < 28; u++)
            for (int w = -24; w < 24; w++)
                if (SkeletonLayout.onSkin(u + 0.5, w + 0.5)) assertTrue(!free(SkeletonLayout.block(u, -1, w)), "hole at " + u + " " + w);
        for (List<Integer> at : walk()) {
            int u = at.get(0), w = at.get(2);
            if (w > 18) continue; // the way to the hand has open sides
            for (int[] d : new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                boolean drop = true;
                for (int y = at.get(1) + 1; y >= at.get(1) - 3; y--) drop &= free(SkeletonLayout.block(u + d[0], y, w + d[1]));
                assertTrue(!drop, "one can fall at " + at);
            }
        }
    }

    @Test
    void roomToLandInTheHand() {
        for (int u = -7; u <= 6; u++)
            for (int w = -7; w <= 6; w++) {
                if (Math.hypot(u + 0.5, w + 0.5) > 7.5) continue;
                assertTrue(!free(SkeletonLayout.block(u, -1, SkeletonLayout.PALM_W + w)));
                for (int y = 0; y <= SkeletonLayout.Y1; y++) assertTrue(free(SkeletonLayout.block(u, y, SkeletonLayout.PALM_W + w)), "over the palm at " + u + " " + y + " " + w);
            }
    }

    @Test
    void whatHangsHangsFromSomething() {
        int threads = 0;
        for (int u = SkeletonLayout.U0; u <= SkeletonLayout.U1; u++)
            for (int w = SkeletonLayout.W0; w <= SkeletonLayout.W1; w++)
                for (int y = SkeletonLayout.Y0; y < SkeletonLayout.Y1; y++) {
                    JupiterArt a = SkeletonLayout.block(u, y, w), up = SkeletonLayout.block(u, y + 1, w);
                    if (a == JupiterArt.CHAIN) assertTrue(up == JupiterArt.CHAIN || SkeletonLayout.bone(u, y + 1, w), "chain at " + u + " " + y + " " + w);
                    if (a != JupiterArt.STRAND && a != JupiterArt.STRAND_TIP) continue;
                    assertTrue(up == JupiterArt.STRAND || SkeletonLayout.bone(u, y + 1, w), "thread at " + u + " " + y + " " + w);
                    threads++;
                }
        assertTrue(threads > 300, threads + " threads");
    }

    @Test
    void theSongOfTheLogIsAnswered() {
        int played = 0;
        for (int n : new int[] {3, 6, 1, 5, 2, 4}) played = SkeletonLayout.follow(played, n);
        assertEquals(6, played);
        assertEquals(1, SkeletonLayout.follow(4, 3)); // wrong, but it is the first note
        assertEquals(0, SkeletonLayout.follow(2, 4));
    }

    @Test
    void theBuoyHangsTogether() {
        Set<List<Integer>> seen = new HashSet<>();
        ArrayDeque<List<Integer>> todo = new ArrayDeque<>(List.of(List.of(0, -1, 0)));
        while (!todo.isEmpty()) {
            List<Integer> at = todo.poll();
            if (CassiniLayout.block(at.get(0), at.get(1), at.get(2)) == JupiterArt.NONE || !seen.add(at)) continue;
            for (int[] d : new int[][] {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}}) todo.add(List.of(at.get(0) + d[0], at.get(1) + d[1], at.get(2) + d[2]));
        }
        int all = 0;
        for (int u = -CassiniLayout.REACH - 1; u <= CassiniLayout.REACH + 1; u++)
            for (int y = -CassiniLayout.DOWN - 1; y <= CassiniLayout.UP + 1; y++)
                for (int w = -CassiniLayout.REACH - 1; w <= CassiniLayout.REACH + 1; w++) if (CassiniLayout.block(u, y, w) != JupiterArt.NONE) all++;
        assertEquals(all, seen.size());
    }
}
