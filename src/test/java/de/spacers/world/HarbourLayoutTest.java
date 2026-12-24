package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import de.spacers.world.HarbourLayout.Kind;

/** The harbour's plan and its place on the shore of the Ligeia Mare. */
class HarbourLayoutTest {
    /** Cells that keep air in, as OxygenGeneratorBlockEntity.seals sees them. */
    private static final Set<Kind> SEALS = EnumSet.of(Kind.TOPSIDE, Kind.LINE, Kind.BOTTOM, Kind.KEEL, Kind.SILL, Kind.FLOOR, Kind.GLASS, Kind.HULL, Kind.RIB, Kind.LAMP, Kind.DOOR_LOWER, Kind.DOOR_UPPER,
            Kind.CONSOLE, Kind.GENERATOR, Kind.AIR_GENERATOR, Kind.TABLE, Kind.STOVE, Kind.BENCH, Kind.SMITHING, Kind.BARREL);
    /** What a player walks through. */
    private static final Set<Kind> OPEN = EnumSet.of(Kind.NONE, Kind.AIR, Kind.CARPET, Kind.DOOR_LOWER, Kind.DOOR_UPPER, Kind.CUP);
    private static final int[][] SIX = {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};
    private static final HarbourLayout[] PLANS = {new HarbourLayout(0), new HarbourLayout(1), new HarbourLayout(77), new HarbourLayout(-5)};

    /** Living room, passage and workshop are one closed volume with everything in it, that the oxygen generator in the workshop can fill. */
    @Test
    void roomsAreSealed() {
        for (HarbourLayout p : PLANS) {
            Set<Kind> found = EnumSet.noneOf(Kind.class);
            Set<Long> seen = new HashSet<>();
            ArrayDeque<int[]> open = new ArrayDeque<>();
            int[] start = {HarbourLayout.GENERATOR_X + 2, 1, HarbourLayout.INSTRUMENTS_Z};
            assertEquals(Kind.AIR_GENERATOR, p.kind(start[0], 0, start[2]));
            assertEquals(Kind.AIR, p.kind(start[0], 1, start[2]));
            open.add(start);
            seen.add(key(start[0], start[1], start[2]));
            while (!open.isEmpty()) {
                int[] c = open.poll();
                for (int[] d : SIX) {
                    int x = c[0] + d[0], y = c[1] + d[1], z = c[2] + d[2];
                    Kind k = p.kind(x, y, z);
                    found.add(k);
                    if (SEALS.contains(k)) continue;
                    assertFalse(k == Kind.NONE, "leak at " + x + " " + y + " " + z + " from " + p.kind(c[0], c[1], c[2]));
                    if (seen.add(key(x, y, z))) open.add(new int[] {x, y, z});
                }
            }
            assertTrue(seen.size() > 500 && seen.size() < 2_000, "room " + seen.size() + " (OxygenGeneratorBlockEntity.MAX_ROOM 2000)");
            assertTrue(found.containsAll(EnumSet.of(Kind.CHEST_LOG, Kind.CHEST_SUPPLIES, Kind.CHEST_TOOLS, Kind.LECTERN, Kind.BED_HEAD, Kind.CONSOLE, Kind.GENERATOR, Kind.CABLE, Kind.DOOR_LOWER, Kind.LAMP)), found.toString());
            assertFalse(found.contains(Kind.SPAWNER), "the store is outside");
        }
    }

    /** Six went on to Titan: six berths, six cups. */
    @Test
    void sixOfEach() {
        for (HarbourLayout p : PLANS) {
            int[] n = new int[Kind.values().length];
            for (int x = -HarbourLayout.WEST; x <= HarbourLayout.EAST; x++)
                for (int y = -HarbourLayout.DOWN; y <= HarbourLayout.UP; y++)
                    for (int z = -HarbourLayout.NORTH; z <= HarbourLayout.SOUTH; z++) n[p.kind(x, y, z).ordinal()]++;
            assertEquals(6, n[Kind.BED_FOOT.ordinal()]);
            assertEquals(6, n[Kind.BED_HEAD.ordinal()]);
            assertEquals(6, n[Kind.CUP.ordinal()]);
            for (Kind k : new Kind[] {Kind.CHEST_LOG, Kind.CHEST_SUPPLIES, Kind.CHEST_TOOLS, Kind.CHEST_STORE, Kind.CHEST_CORE, Kind.SPAWNER, Kind.CONSOLE, Kind.GENERATOR, Kind.REFINERY, Kind.OIL_PORT, Kind.HOPPER, Kind.LIGHT,
                    Kind.WINCH}) assertEquals(1, n[k.ordinal()], k.toString());
            assertEquals(2, n[Kind.CALL.ordinal()], "one on the jetty, one on the sea bed");
        }
    }

    /** On foot, a block up at a time: from the pad to the workshop's door, the store, the end of the jetty, up the lighthouse to its gallery, and out of the sea over the slipway. */
    @Test
    void everythingIsInReach() {
        for (HarbourLayout p : PLANS) {
            Set<Long> feet = walk(p, HarbourLayout.PAD_X, 0, HarbourLayout.PAD_Z);
            assertTrue(feet.contains(key(HarbourLayout.BOAT_X + HarbourLayout.STERN + 2, 0, 0)), "in the lock");
            assertTrue(feet.contains(key(HarbourLayout.BOAT_X - 7, 0, HarbourLayout.STORE_Z)), "at the store's chest");
            assertTrue(feet.contains(key(HarbourLayout.SHAFT_X + 3, 0, 0)), "at the bell's shaft; as far as " + feet.stream().mapToLong(k -> (k >> 40) - 512).min());
            assertTrue(feet.contains(key(HarbourLayout.TOWER_X - 4, HarbourLayout.TOWER_Y + HarbourLayout.GALLERY + 1, HarbourLayout.TOWER_Z)), "on the gallery; as high as " + feet.stream().mapToLong(k -> (k >> 20 & 0xFFFFF) - 512).max());
            assertTrue(feet.contains(key(-11, -7, 21)) || feet.contains(key(-10, -7, 21)) || feet.contains(key(-11, -8, 21)), "down the slipway");
        }
    }

    /** Where feet can stand, from a start: solid below, two blocks free, up one block at most, down any way. Slabs count as half a block of step. */
    private static Set<Long> walk(HarbourLayout p, int x, int y, int z) {
        Set<Long> seen = new HashSet<>();
        ArrayDeque<int[]> open = new ArrayDeque<>();
        open.add(new int[] {x, y, z});
        seen.add(key(x, y, z));
        while (!open.isEmpty()) {
            int[] c = open.poll();
            for (int[] d : SIX) {
                if (d[1] != 0) continue;
                for (int up = 1; up >= -2; up--) {
                    int nx = c[0] + d[0], ny = c[1] + up, nz = c[2] + d[2];
                    if (Math.abs(nx) > 80 || Math.abs(nz) > 60 || !free(p, nx, ny, nz) || !free(p, nx, ny + 1, nz) || free(p, nx, ny - 1, nz)) continue;
                    if (up == 1 && !free(p, c[0], c[1] + 2, c[2]) || up < 0 && !free(p, nx, c[1] + 1, nz)) continue;
                    if (seen.add(key(nx, ny, nz))) open.add(new int[] {nx, ny, nz});
                    break;
                }
            }
        }
        return seen;
    }

    private static boolean free(HarbourLayout p, int x, int y, int z) {
        Kind k = p.kind(x, y, z);
        return OPEN.contains(k) && (k != Kind.NONE || y >= 0 || x < 0);
    }

    /** The boat is safe on its plate: the shaft is free from the deck to the bed. */
    @Test
    void shaftIsFree() {
        for (HarbourLayout p : PLANS)
            for (int y = HarbourLayout.BED; y < HarbourLayout.GALLOWS; y++)
                for (int x = -HarbourLayout.SHAFT; x <= HarbourLayout.SHAFT; x++)
                    for (int z = -HarbourLayout.SHAFT; z <= HarbourLayout.SHAFT; z++) {
                        Kind k = p.kind(HarbourLayout.SHAFT_X + x, y, z);
                        assertTrue(k == Kind.NONE || k == Kind.AIR, k + " in the shaft at " + y);
                    }
    }

    /** The terrace is level, the bell comes down on the sea bed, in every world. */
    @Test
    void stands() {
        for (long salt : new long[] {0, 5, -77, 123_456}) {
            for (int x = 1; x <= 55; x += 3)
                for (int z = -26; z <= 26; z += 2) {
                    TitanTerrain.Column c = TitanTerrain.at(TitanTerrain.HARBOUR_X + x, TitanTerrain.HARBOUR_Z + z, salt);
                    assertTrue(c.height() == TitanTerrain.HARBOUR_Y && !c.wet(), "terrace at " + x + " " + z + ": " + c);
                }
            for (int x = HarbourLayout.WRECK_X - 8; x <= HarbourLayout.SHAFT_X + 4; x++)
                for (int z = -5; z <= 15; z++) {
                    TitanTerrain.Column c = TitanTerrain.at(TitanTerrain.HARBOUR_X + x, TitanTerrain.HARBOUR_Z + z, salt);
                    assertTrue(c.wet() && Math.abs(c.height() - TitanTerrain.HARBOUR_Y - HarbourLayout.BED) <= 1, "bed at " + x + " " + z + ": " + c);
                }
            TitanTerrain.Column rock = TitanTerrain.at(TitanTerrain.HARBOUR_X + HarbourLayout.TOWER_X, TitanTerrain.HARBOUR_Z + HarbourLayout.TOWER_Z, salt);
            assertEquals(TitanTerrain.HARBOUR_Y + HarbourLayout.TOWER_Y, rock.height(), "the lighthouse's rock");
        }
    }

    private static long key(int x, int y, int z) {
        return (x + 512L) << 40 | (y + 512L) << 20 | z + 512L;
    }
}
