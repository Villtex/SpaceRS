package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

import org.junit.jupiter.api.Test;

import de.spacers.world.IceMineLayout.Kind;
import de.spacers.world.IceMineLayout.Picture;

/** The ice mines' plan over many seeds: no two alike, each one whole. */
class IceMineLayoutTest {
    /** Cells that keep air in, as OxygenGeneratorBlockEntity.seals sees them. */
    private static final Set<Kind> SEALS = EnumSet.of(Kind.HULL, Kind.RIB, Kind.ACCENT, Kind.GLASS, Kind.LAMP, Kind.DOOR_LOWER, Kind.DOOR_UPPER, Kind.BATTERY, Kind.GENERATOR,
            Kind.CONSOLE, Kind.PANEL, Kind.CRATE, Kind.BARREL, Kind.CRAFTING, Kind.BAG, Kind.BAG_HEAD, Kind.SEAT);
    private static final Set<Kind> ROCK = EnumSet.of(Kind.ICE, Kind.DIRTY, Kind.DUST);
    private static final int[][] SIX = {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};
    private static final int SEEDS = 200;

    private static long key(int u, int y, int w) {
        return (u + 512L) << 40 | (y + 512L) << 20 | w + 512L;
    }

    /** Every cell reached from u/y/w over cells {@code open} lets through; {@code found} gets all kinds it met, walls too. */
    private static Set<Long> flood(IceMineLayout p, int u, int y, int w, Predicate<Kind> open, Set<Kind> found) {
        Set<Long> seen = new HashSet<>();
        ArrayDeque<int[]> todo = new ArrayDeque<>();
        todo.add(new int[] {u, y, w});
        seen.add(key(u, y, w));
        while (!todo.isEmpty()) {
            int[] c = todo.poll();
            for (int[] d : SIX) {
                int[] n = {c[0] + d[0], c[1] + d[1], c[2] + d[2]};
                Kind k = p.kind(n[0], n[1], n[2]);
                found.add(k);
                if (open.test(k) && seen.add(key(n[0], n[1], n[2]))) todo.add(n);
            }
        }
        return seen;
    }

    /** Node and whole tubes are one closed room the oxygen generator can fill, with everything in reach; the airlock is a room of its own. */
    @Test
    void roomsAreSealed() {
        for (long seed = 0; seed < SEEDS; seed++) {
            IceMineLayout p = new IceMineLayout(seed);
            Set<Kind> found = EnumSet.noneOf(Kind.class);
            int size = flood(p, IceMineLayout.NODE, p.ring, 0, k -> !SEALS.contains(k), found).size();
            assertFalse(found.contains(Kind.NONE) || found.contains(Kind.CABLE), "leak in " + seed);
            assertTrue(size > 500 && size < 2_000, "room " + size); // OxygenGeneratorBlockEntity.MAX_ROOM
            assertTrue(found.containsAll(EnumSet.of(Kind.CHEST_LOG, Kind.CHEST_STORES, Kind.CRATE, Kind.CONSOLE, Kind.GENERATOR, Kind.BED_HEAD, Kind.BAG, Kind.LAMP, Kind.DOOR_LOWER)), seed + " " + found);
            assertFalse(found.contains(Kind.SPAWNER) || found.contains(Kind.CHEST_TORN), "behind the door: " + seed);
            found.clear();
            flood(p, IceMineLayout.NODE + 9, p.ring, 0, k -> !SEALS.contains(k), found);
            assertFalse(found.contains(Kind.NONE), "airlock leaks in " + seed);
        }
    }

    /** From the door of the torn tube past the rock to spawner and chest, and out through the hole. */
    @Test
    void tornTubeIsOpen() {
        for (long seed = 0; seed < SEEDS; seed++) {
            IceMineLayout p = new IceMineLayout(seed);
            Set<Kind> found = EnumSet.noneOf(Kind.class);
            Set<Long> room = new HashSet<>();
            ArrayDeque<int[]> todo = new ArrayDeque<>();
            todo.add(new int[] {IceMineLayout.NODE, p.ring, p.torn * (IceMineLayout.NECK + 1)});
            assertEquals(Kind.AIR, p.kind(IceMineLayout.NODE, p.ring, p.torn * (IceMineLayout.NECK + 1)));
            while (!todo.isEmpty()) {
                int[] c = todo.poll();
                if (!room.add(key(c[0], c[1], c[2]))) continue;
                for (int[] d : SIX) {
                    Kind k = p.kind(c[0] + d[0], c[1] + d[1], c[2] + d[2]);
                    found.add(k);
                    if (k == Kind.AIR) todo.add(new int[] {c[0] + d[0], c[1] + d[1], c[2] + d[2]});
                }
            }
            assertTrue(found.containsAll(EnumSet.of(Kind.SPAWNER, Kind.CHEST_TORN, Kind.DOOR_LOWER, Kind.NONE)), seed + " " + found);
            assertTrue(found.stream().anyMatch(ROCK::contains), "the rock sticks in it: " + seed);
        }
    }

    /** The cable runs from the catcher to both batteries but for exactly {@link IceMineLayout#GAP} blocks in a row on the ring. */
    @Test
    void cableLacksThreeBlocks() {
        for (long seed = 0; seed < SEEDS; seed++) {
            IceMineLayout p = new IceMineLayout(seed);
            assertEquals(Kind.COLLECTOR, p.kind(IceMineLayout.MAST + 1, p.top, 0));
            Set<Kind> up = EnumSet.noneOf(Kind.class), in = EnumSet.noneOf(Kind.class);
            Set<Long> mast = flood(p, IceMineLayout.MAST + 1, p.top - 1, 0, k -> k == Kind.CABLE, up);
            Set<Long> house = flood(p, IceMineLayout.NODE - 5, p.ring - 1, 0, k -> k == Kind.CABLE, in);
            assertTrue(up.contains(Kind.COLLECTOR) && !up.contains(Kind.BATTERY) && in.contains(Kind.BATTERY) && !in.contains(Kind.COLLECTOR), "seed " + seed);
            for (int w : new int[] {-2, 0}) assertTrue(p.kind(IceMineLayout.NODE - 4, p.ring - 1, w) == Kind.BATTERY && house.contains(key(IceMineLayout.NODE - 5, p.ring - 1, w)));
            // the two ends are as far apart as the missing blocks, one step each (a corner can hide one)
            int least = 99;
            for (long a : mast) for (long b : house) least = Math.min(least, (int) (Math.abs((a >> 40) - (b >> 40)) + Math.abs((a >> 20 & 0xFFFFF) - (b >> 20 & 0xFFFFF)) + Math.abs((a & 0xFFFFF) - (b & 0xFFFFF))));
            assertEquals(IceMineLayout.GAP + 1, least, "seed " + seed);
        }
    }

    /** Foot and discs hang apart from each other; where one drifted onto the ring it lies on it, touching no other ice. */
    @Test
    void discsDoNotTouch() {
        for (long seed = 0; seed < 60; seed++) {
            IceMineLayout p = new IceMineLayout(seed);
            Set<Long> ice = new HashSet<>();
            for (int u = -22; u <= 13; u++) for (int w = -25; w <= 25; w++) for (int y = p.ring - 5; y <= p.top; y++) {
                boolean net = p.picture == Picture.NET && -p.side * w > 13;
                if (!net && ROCK.contains(p.kind(u, y, w))) ice.add(key(u, y, w));
            }
            int big = 0;
            while (!ice.isEmpty()) {
                ArrayDeque<Long> todo = new ArrayDeque<>();
                todo.add(ice.iterator().next());
                ice.remove(todo.peek());
                int size = 0;
                while (!todo.isEmpty()) {
                    long c = todo.poll();
                    size++;
                    for (int[] d : SIX) {
                        long n = c + ((long) d[0] << 40) + ((long) d[1] << 20) + d[2];
                        if (ice.remove(n)) todo.add(n);
                    }
                }
                if (size > 60) big++;
            }
            assertEquals(1 + p.lift.length, big, "pieces of the pinnacle in " + seed + " " + p.picture);
        }
    }

    /** Inside the piece's box and, but for loose bits, the bay the ring keeps free; each single thing once; every picture, tube and tank count comes up. */
    @Test
    void reachAndVariety() {
        Map<Picture, Integer> pictures = new EnumMap<>(Picture.class);
        int[] tubes = new int[4], discs = new int[7], tanks = new int[5], crew = new int[4];
        int least = 999, most = 0;
        for (long seed = 0; seed < SEEDS; seed++) {
            IceMineLayout p = new IceMineLayout(seed);
            pictures.merge(p.picture, 1, Integer::sum);
            int n = 0, t = 0;
            for (int i = 0; i < 4; i++) {
                if (p.tubes[i] > 0) n++;
                if (p.tubes[i] == 2) crew[i]++;
                if (p.tanks[i]) t++;
            }
            tubes[n]++;
            tanks[t]++;
            discs[p.lift.length]++;
            if (seed >= 30) continue;
            Map<Kind, Integer> count = new EnumMap<>(Kind.class);
            int low = 0, high = 0;
            for (int u = -IceMineLayout.REACH - 3; u <= IceMineLayout.REACH + 3; u++)
                for (int w = -IceMineLayout.REACH - 3; w <= IceMineLayout.REACH + 3; w++)
                    for (int y = -IceMineLayout.DOWN - 4; y <= IceMineLayout.UP + 4; y++) {
                        Kind k = p.kind(u, y, w);
                        if (k == Kind.NONE) continue;
                        assertTrue(Math.abs(u) <= IceMineLayout.REACH && Math.abs(w) <= IceMineLayout.REACH && y >= -IceMineLayout.DOWN && y <= IceMineLayout.UP, k + " at " + u + " " + y + " " + w);
                        assertTrue(Math.hypot(u - RingTerrain.BAY_OUT, w) < RingTerrain.BAY, k + " outside the bay at " + u + " " + w + " in " + seed);
                        count.merge(k, 1, Integer::sum);
                        low = Math.min(low, y);
                        high = Math.max(high, y);
                    }
            least = Math.min(least, high - low);
            most = Math.max(most, high - low);
            for (Kind k : EnumSet.of(Kind.CONSOLE, Kind.GENERATOR, Kind.CRATE, Kind.COLLECTOR, Kind.RED_LAMP, Kind.SPAWNER, Kind.CHEST_LOG, Kind.CHEST_STORES, Kind.CHEST_TORN, Kind.BED_FOOT, Kind.BED_HEAD, Kind.TABLE))
                assertTrue(count.getOrDefault(k, 0) == 1 || k == Kind.TABLE, k + " " + count.get(k) + " in " + seed);
            assertEquals(3, count.get(Kind.DOOR_LOWER));
            assertEquals(t - (p.burst < 0 ? 0 : 1), count.getOrDefault(Kind.VALVE, 0));
            assertEquals(p.burst >= 0, count.containsKey(Kind.BLUE));
            assertEquals(p.picture == Picture.NET, count.containsKey(Kind.NET));
        }
        System.out.printf("ice mines: %d to %d high, %s, tubes %s, discs %s, tanks %s, crew's tube %s%n", least, most, pictures, java.util.Arrays.toString(tubes),
                java.util.Arrays.toString(discs), java.util.Arrays.toString(tanks), java.util.Arrays.toString(crew));
        assertEquals(3, pictures.size());
        for (int i : new int[] {2, 3}) assertTrue(tubes[i] > 20);
        for (int i = 3; i <= 6; i++) assertTrue(discs[i] > 20);
        for (int i = 2; i <= 4; i++) assertTrue(tanks[i] > 20);
        for (int i : crew) assertTrue(i > 20);
    }

    /** The mines stand at the rim, 3,000 to 5,500 blocks from one to the next, and their bay is free of rocks in every world. */
    @Test
    void sites() {
        Set<String> all = new HashSet<>();
        int[] first = null, last = null;
        double least = 1e9, most = 0;
        for (int i = 0; i < 4_000; i++) {
            double a = i * 2 * Math.PI / 4_000;
            int[] m = RingTerrain.mine(RingTerrain.MINE_RADIUS * Math.cos(a), RingTerrain.MINE_RADIUS * Math.sin(a));
            assertEquals(java.util.Arrays.toString(m), java.util.Arrays.toString(RingTerrain.mine(m[0], m[1])), "its own nearest");
            if (all.add(m[0] + "/" + m[1])) {
                if (last != null) {
                    least = Math.min(least, Math.hypot(m[0] - last[0], m[1] - last[1]));
                    most = Math.max(most, Math.hypot(m[0] - last[0], m[1] - last[1]));
                }
                if (first == null) first = m;
                last = m;
            }
        }
        assertEquals(RingTerrain.MINES, all.size());
        System.out.printf("ice mines: %d, %.0f to %.0f blocks apart, the first at %d/%d%n", all.size(), least, most, first[0], first[1]);
        assertTrue(least > 1_400 && most < 7_000);
        for (long salt : new long[] {1, 42, 99}) for (String at : all) {
            int x = Integer.parseInt(at.split("/")[0]), z = Integer.parseInt(at.split("/")[1]);
            int[] m = RingTerrain.mine(x, z);
            double turn = m[2] * Math.PI / 2, mx = x + RingTerrain.BAY_OUT * Math.cos(turn), mz = z + RingTerrain.BAY_OUT * Math.sin(turn);
            for (RingTerrain.Body b : RingTerrain.bodies(x - 60, z - 60, x + 60, z + 60, salt))
                assertTrue(Math.hypot(b.x() - mx, b.z() - mz) > RingTerrain.BAY + b.wide() - 0.5, "rock in the bay of " + at);
        }
    }

    /** Lightning for every mine: a spoke over the pinnacle at least every ten minutes, for two or three. */
    @Test
    void spokesFeedTheMast() {
        for (int i = 0; i < 40; i++) {
            int[] m = RingTerrain.mine(RingTerrain.MINE_RADIUS * Math.cos(i), RingTerrain.MINE_RADIUS * Math.sin(i));
            int dark = 0, wait = 0, longest = 0;
            for (int t = 0; t < 10 * Spokes.LIFE; t += 20) {
                if (Spokes.at(m[0], m[1], t) > 0.3) {
                    dark++;
                    wait = 0;
                } else longest = Math.max(longest, wait += 20);
            }
            double minutes = dark * 20 / 1_200.0 / 10;
            assertTrue(longest < 12_000 && minutes > 1.8 && minutes < 3.5, "waits " + longest + ", lasts " + minutes);
        }
    }
}
