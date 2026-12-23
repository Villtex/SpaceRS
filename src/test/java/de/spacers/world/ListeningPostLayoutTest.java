package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;

import org.junit.jupiter.api.Test;

import de.spacers.world.ListeningPostLayout.Kind;

/** The listening post's plan, and the rift it hangs in. */
class ListeningPostLayoutTest {
    /** Cells that keep air in, as OxygenGeneratorBlockEntity.seals sees them. */
    private static final Set<Kind> SEALS = EnumSet.of(Kind.HULL, Kind.RIB, Kind.FLOOR, Kind.GLASS, Kind.LAMP, Kind.DOOR_LOWER, Kind.DOOR_UPPER, Kind.SKIRT, Kind.CHAMFER,
            Kind.GRATE, Kind.BATTERY, Kind.AIR_GENERATOR, Kind.FINDER, Kind.RACK, Kind.LODESTONE, Kind.TABLE);
    /** Cells one can be in or climb through. */
    private static final Set<Kind> OPEN = EnumSet.of(Kind.NONE, Kind.AIR, Kind.LADDER, Kind.CARPET, Kind.DOOR_LOWER, Kind.DOOR_UPPER, Kind.CHAIN, Kind.CABLE);
    private static final int[][] SIX = {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};
    private static final long[] SALTS = {1, 42, 7, 99, -5, 123456, 31337, 8};

    /** Every cell reached from {@code start} over cells that pass; what is next to them goes into {@code found}. */
    private static Set<Long> flood(ListeningPostLayout p, int[] start, Predicate<int[]> pass, Set<Kind> found) {
        Set<Long> seen = new HashSet<>();
        ArrayDeque<int[]> open = new ArrayDeque<>();
        open.add(start);
        seen.add(key(start));
        while (!open.isEmpty()) {
            int[] c = open.poll();
            for (int[] d : SIX) {
                int[] n = {c[0] + d[0], c[1] + d[1], c[2] + d[2]};
                found.add(p.kind(n[0], n[1], n[2]));
                if (pass.test(n) && seen.add(key(n))) open.add(n);
            }
        }
        return seen;
    }

    private static long key(int[] c) {
        return ((long) c[0] & 0xFFFF) << 32 | ((long) c[1] & 0xFFFF) << 16 | (c[2] & 0xFFFF);
    }

    /** The three tubes that still hang straight are closed rooms, each with its oxygen generator and what belongs in it. */
    @Test
    void roomsAreSealed() {
        ListeningPostLayout p = new ListeningPostLayout(3);
        room(p, new int[] {1, ListeningPostLayout.CREW, -9}, Kind.BED_HEAD, Kind.CHEST_SUPPLIES);
        room(p, new int[] {2, ListeningPostLayout.MEASURE, 9}, Kind.LODESTONE, Kind.CHEST_TOOLS);
        room(p, new int[] {1, ListeningPostLayout.RADIO, -9}, Kind.FINDER, Kind.RACK, Kind.CHEST_LOG);
    }

    private static void room(ListeningPostLayout p, int[] at, Kind... things) {
        assertEquals(Kind.AIR_GENERATOR, p.kind(at[0], at[1] - 1, at[2]));
        assertEquals(Kind.AIR, p.kind(at[0], at[1], at[2]), "above the oxygen generator");
        Set<Kind> found = EnumSet.noneOf(Kind.class);
        // from the generator itself, as the game does it: a cable under it is a leak too
        int size = flood(p, new int[] {at[0], at[1] - 1, at[2]}, c -> !SEALS.contains(p.kind(c[0], c[1], c[2])), found).size();
        assertFalse(found.contains(Kind.NONE), "leak in the room at " + at[1]);
        assertTrue(size > 150 && size < 500, "room " + size);
        assertTrue(found.containsAll(EnumSet.of(Kind.DOOR_LOWER, things)), found.toString());
    }

    /** From the ice one gets everywhere: into every module, to every chest, the spawner, the winch and each call post. */
    @Test
    void everythingInReach() {
        int side = ListeningPostLayout.SIDE;
        int[][] ground = new int[41][2 * side + 1];
        for (int x = -20; x <= 20; x++) for (int z = -side; z <= side; z++) ground[x + 20][z + side] = ground(x, z, 42);
        for (long seed = 0; seed < 20; seed++) {
            ListeningPostLayout p = new ListeningPostLayout(seed);
            Predicate<int[]> free = c -> { // above the ice, or in the rift as the terrain has it, or in the plan's own rooms
                if (Math.abs(c[0]) > 20 || Math.abs(c[2]) > side || c[1] > 12) return false;
                Kind k = p.kind(c[0], c[1], c[2]);
                return OPEN.contains(k) && (k != Kind.NONE || c[1] >= ground[c[0] + 20][c[2] + side]);
            };
            Set<Kind> found = EnumSet.noneOf(Kind.class);
            flood(p, new int[] {10, 1, 0}, free, found);
            assertTrue(found.containsAll(EnumSet.of(Kind.CHEST_SUPPLIES, Kind.CHEST_LOG, Kind.CHEST_TOOLS, Kind.CHEST_STORE, Kind.CHEST_FIELD, Kind.CHEST_CORE, Kind.SPAWNER,
                    Kind.WINCH, Kind.CALL, Kind.FINDER, Kind.LECTERN)), "seed " + seed + ": " + found);
        }
    }

    /** First free height at x, z, seen from the anchor. */
    private static int ground(int x, int z, long salt) {
        return (int) Math.ceil(GanymedeTerrain.height(GanymedeTerrain.POST_X + x, GanymedeTerrain.POST_Z + z, salt)) - ListeningPostLayout.floor(salt);
    }

    /** The cage's way is free from under the beam to the floor of the rift, the ladder unbroken with its post behind it down to the last platform. */
    @Test
    void shaftAndLadder() {
        ListeningPostLayout p = new ListeningPostLayout(5);
        for (int y = ListeningPostLayout.BOTTOM; y < ListeningPostLayout.BEAM; y++)
            for (int x = -1; x <= 1; x++) for (int z = -1; z <= 1; z++) assertEquals(Kind.AIR, p.kind(x, y, z), "shaft at " + x + " " + y + " " + z);
        for (int y = -1; y >= ListeningPostLayout.RADIO; y--) {
            assertEquals(Kind.LADDER, p.kind(2, y, 0), "ladder at " + y);
            assertEquals(Kind.RIB, p.kind(3, y, 0), "its post at " + y);
        }
        assertEquals(Kind.WINCH, p.kind(ListeningPostLayout.WINCH_X, 0, ListeningPostLayout.WINCH_Z));
        for (int s : ListeningPostLayout.STOPS) if (s < 0) assertEquals(Kind.CALL, p.kind(3, s, s == ListeningPostLayout.BOTTOM ? 0 : -1), "call post at " + s);
    }

    /** One cable from the batteries to all that takes power; the panels' cable ends two blocks short of them. */
    @Test
    void power() {
        ListeningPostLayout p = new ListeningPostLayout(1);
        Set<Kind> fed = EnumSet.noneOf(Kind.class);
        int f = ListeningPostLayout.FIELD_Z, gap = ListeningPostLayout.GAP_X;
        Set<Long> batteries = new HashSet<>();
        for (long c : flood(p, new int[] {-9, 0, f}, c -> p.kind(c[0], c[1], c[2]) == Kind.CABLE, fed)) for (int[] d : SIX) {
            int[] n = {(short) (c >> 32) + d[0], (short) (c >> 16) + d[1], (short) c + d[2]};
            if (p.kind(n[0], n[1], n[2]) != Kind.BATTERY || n[1] == 0) continue;
            batteries.add(key(n));
            assertEquals(Kind.AIR_GENERATOR, p.kind(n[0], n[1], n[2] + (p.facing(n[0], n[1], n[2]) == 0 ? 1 : -1)), "in front of the battery at " + n[1]);
        }
        assertEquals(3, batteries.size(), "one battery under each room");
        assertTrue(fed.containsAll(EnumSet.of(Kind.BATTERY, Kind.WINCH, Kind.FINDER)), fed.toString());
        assertFalse(fed.contains(Kind.SOLAR));
        Set<Kind> sun = EnumSet.noneOf(Kind.class);
        flood(p, new int[] {-28, 0, f}, c -> p.kind(c[0], c[1], c[2]) == Kind.CABLE, sun);
        assertTrue(sun.contains(Kind.SOLAR) && !sun.contains(Kind.BATTERY), sun.toString());
        assertTrue(p.kind(gap, 0, f) == Kind.NONE && p.kind(gap + 1, 0, f) == Kind.NONE && p.kind(gap - 1, 0, f) == Kind.CABLE && p.kind(gap + 2, 0, f) == Kind.CABLE);
    }

    /** Everything lies in the piece's box, single things once; wires and chains hang on something at both ends. */
    @Test
    void reachAndSingles() {
        for (long seed = 0; seed < 10; seed++) {
            ListeningPostLayout p = new ListeningPostLayout(seed);
            EnumMap<Kind, Integer> n = new EnumMap<>(Kind.class);
            for (int x = -ListeningPostLayout.WEST - 3; x <= ListeningPostLayout.EAST + 3; x++)
                for (int z = -ListeningPostLayout.SIDE - 3; z <= ListeningPostLayout.SIDE + 3; z++)
                    for (int y = -ListeningPostLayout.DOWN - 3; y <= ListeningPostLayout.UP + 3; y++) {
                        Kind k = p.kind(x, y, z);
                        if (k == Kind.NONE) continue;
                        assertTrue(x >= -ListeningPostLayout.WEST && x <= ListeningPostLayout.EAST && Math.abs(z) <= ListeningPostLayout.SIDE && y <= ListeningPostLayout.UP
                                && y >= -ListeningPostLayout.DOWN, k + " at " + x + " " + y + " " + z);
                        n.merge(k, 1, Integer::sum);
                        if (k == Kind.CHAIN && !(x == 6 && y == -8 && z == 11)) held(p, x, y, z, 0, 1, 0); // that one snapped
                        if (k == Kind.WIRE_X) held(p, x, y, z, 1, 0, 0);
                        if (k == Kind.WIRE_Z) held(p, x, y, z, 0, 0, 1);
                    }
            for (Kind k : EnumSet.of(Kind.WINCH, Kind.FINDER, Kind.SPAWNER, Kind.CHEST_SUPPLIES, Kind.CHEST_LOG, Kind.CHEST_TOOLS, Kind.CHEST_STORE, Kind.CHEST_FIELD, Kind.CHEST_CORE))
                assertEquals(1, n.getOrDefault(k, 0), k + " in " + seed);
            assertEquals(3, n.get(Kind.AIR_GENERATOR));
            assertEquals(3, n.get(Kind.DOOR_LOWER));
            assertEquals(n.get(Kind.BED_HEAD), n.get(Kind.BED_FOOT));
            assertEquals(12, n.get(Kind.SOLAR));
        }
    }

    private static void held(ListeningPostLayout p, int x, int y, int z, int dx, int dy, int dz) {
        assertTrue(p.kind(x + dx, y + dy, z + dz) != Kind.NONE && p.kind(x + dx, y + dy, z + dz) != Kind.AIR, "loose end at " + x + " " + y + " " + z);
        Kind below = p.kind(x - dx, y - dy, z - dz);
        assertTrue(below != Kind.NONE && below != Kind.AIR, "loose end at " + x + " " + y + " " + z);
    }

    /** In every world the rift has the depth the plan counts on, the ice beside it is level, and what hangs in it hangs free. */
    @Test
    void site() {
        ListeningPostLayout p = new ListeningPostLayout(2);
        for (long salt : SALTS) {
            assertEquals(ListeningPostLayout.BOTTOM, ground(0, 0, salt), "floor of the rift in " + salt);
            for (int x = -ListeningPostLayout.WEST; x <= ListeningPostLayout.EAST; x++)
                for (int z = -ListeningPostLayout.SIDE; z <= ListeningPostLayout.SIDE; z++)
                    if (x < -16 || x > 16) assertEquals(-0.5, ground(x, z, salt), 1.51, "ice at " + x + " " + z + " in " + salt);
        }
        for (int z = -21; z <= 26; z++)
            for (int x = -9; x <= 9; x++)
                for (int y = ListeningPostLayout.RADIO - 9; y <= -4; y++) {
                    Kind k = p.kind(x, y, z);
                    if (k != Kind.NONE && k != Kind.AIR && k != Kind.BARS && k != Kind.TIE) assertTrue(y >= ground(x, z, 42), k + " in the ice at " + x + " " + y + " " + z);
                }
    }
}
