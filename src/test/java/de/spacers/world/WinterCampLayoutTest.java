package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import de.spacers.world.WinterCampLayout.Kind;

/** The winter camp's plan and the ground it stands on. */
class WinterCampLayoutTest {
    /** What lets air through, as OxygenGeneratorBlockEntity.seals sees it. */
    private static final Set<Kind> LEAKS = EnumSet.of(Kind.AIR, Kind.CUP, Kind.SEAT, Kind.CARPET, Kind.BED_FOOT, Kind.BED_HEAD, Kind.CAULDRON, Kind.ANVIL, Kind.LECTERN, Kind.POT, Kind.CHEST_SUPPLIES, Kind.CHEST_TOOLS,
            Kind.CHAMBER_LOWER, Kind.CHAMBER_UPPER);
    private static final Set<Kind> OPEN = EnumSet.of(Kind.NONE, Kind.AIR, Kind.CARPET, Kind.DOOR_LOWER, Kind.DOOR_UPPER, Kind.CUP, Kind.SNOW);
    private static final int[][] SIX = {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};

    /** Hall, living pod, workshop and lock are each closed and small enough for the oxygen generator in their floor. */
    @Test
    void roomsAreSealed() {
        Set<Long> all = new HashSet<>();
        for (int[] g : WinterCampLayout.AIR) {
            assertEquals(Kind.AIR_GENERATOR, WinterCampLayout.kind(g[0], WinterCampLayout.FLOOR, g[1]));
            Set<Long> seen = new HashSet<>();
            ArrayDeque<int[]> open = new ArrayDeque<>();
            open.add(new int[] {g[0], WinterCampLayout.FEET, g[1]});
            seen.add(key(g[0], WinterCampLayout.FEET, g[1]));
            while (!open.isEmpty()) {
                int[] c = open.poll();
                for (int[] d : SIX) {
                    int x = c[0] + d[0], y = c[1] + d[1], z = c[2] + d[2];
                    Kind k = WinterCampLayout.kind(x, y, z);
                    assertFalse(k == Kind.NONE || k == Kind.SNOW, "leak at " + x + " " + y + " " + z);
                    if (LEAKS.contains(k) && seen.add(key(x, y, z))) open.add(new int[] {x, y, z});
                }
            }
            assertTrue(seen.size() > 60 && seen.size() < 1_900, "room of " + seen.size() + " (OxygenGeneratorBlockEntity.MAX_ROOM 2000)");
            for (long k : seen) assertTrue(all.add(k), "rooms run together");
        }
    }

    @Test
    void sixOfEach() {
        int[] n = new int[Kind.values().length];
        for (int x = -WinterCampLayout.WEST; x <= WinterCampLayout.EAST; x++)
            for (int y = -WinterCampLayout.DOWN; y <= WinterCampLayout.UP; y++)
                for (int z = -WinterCampLayout.NORTH; z <= WinterCampLayout.SOUTH; z++) n[WinterCampLayout.kind(x, y, z).ordinal()]++;
        for (Kind k : new Kind[] {Kind.CHAMBER_LOWER, Kind.CHAMBER_UPPER, Kind.CUP, Kind.SEAT, Kind.BED_FOOT, Kind.BED_HEAD}) assertEquals(6, n[k.ordinal()], k.toString());
        for (Kind k : new Kind[] {Kind.CONSOLE, Kind.WHEEL, Kind.SEISMOGRAPH, Kind.LECTERN, Kind.STOVE, Kind.CHEST_SUPPLIES, Kind.CHEST_TOOLS, Kind.BARREL_ICE}) assertEquals(1, n[k.ordinal()], k.toString());
        assertEquals(Kind.CONSOLE, WinterCampLayout.kind(WinterCampLayout.CONSOLE_X, WinterCampLayout.FEET, WinterCampLayout.CONSOLE_Z));
    }

    /** On foot from the pad through the lock to every chamber, to where each of the six goes, and to the wheel. */
    @Test
    void everythingIsInReach() {
        Set<Long> feet = new HashSet<>();
        ArrayDeque<int[]> todo = new ArrayDeque<>();
        todo.add(new int[] {WinterCampLayout.PAD_X, 0, WinterCampLayout.PAD_Z});
        while (!todo.isEmpty()) {
            int[] c = todo.poll();
            for (int[] d : SIX) for (int up = d[1] == 0 ? 1 : 0; d[1] == 0 && up >= -1; up--) {
                int x = c[0] + d[0], y = c[1] + up, z = c[2] + d[2];
                if (Math.abs(x) > 60 || z < -40 || z > 80 || !stands(x, y, z) || up > 0 && !OPEN.contains(WinterCampLayout.kind(c[0], c[1] + 2, c[2])) || up < 0 && !OPEN.contains(WinterCampLayout.kind(x, y + 2, z))) continue;
                if (feet.add(key(x, y, z))) todo.add(new int[] {x, y, z});
            }
        }
        for (int[] c : WinterCampLayout.CHAMBERS) assertTrue(feet.contains(key(c[0] - 1, WinterCampLayout.FEET, c[1])), "before chamber " + c[0] + " " + c[1]);
        assertTrue(feet.contains(key(WinterCampLayout.WHEEL_X + 2, 0, WinterCampLayout.WHEEL_Z)), "at the wheel");
        for (int who = 0; who < 6; who++) for (int part = 0; part < 2; part++) {
            WinterCampLayout.Spot s = WinterCampLayout.spot(who, part);
            assertTrue(feet.contains(key((int) Math.floor(s.x()), (int) s.y(), (int) Math.floor(s.z()))), "place " + who + " " + part);
        }
        for (int who = 0; who < 6; who++) {
            WinterCampLayout.Spot seat = WinterCampLayout.spot(who, 2), bed = WinterCampLayout.spot(who, 3);
            assertEquals(Kind.SEAT, WinterCampLayout.kind((int) Math.floor(seat.x()), WinterCampLayout.FEET, (int) Math.floor(seat.z())));
            assertEquals(Kind.BED_FOOT, WinterCampLayout.kind((int) Math.floor(bed.x()), WinterCampLayout.FEET, (int) Math.floor(bed.z())));
        }
    }

    /** Level ground of plain nitrogen ice, whatever the world; the vent next door is still one. */
    @Test
    void groundIsLevel() {
        for (long salt : new long[] {0, 1, 77, -5}) {
            for (int x = -WinterCampLayout.WEST; x <= WinterCampLayout.EAST; x += 2)
                for (int z = -WinterCampLayout.NORTH; z <= WinterCampLayout.SOUTH; z += 2) {
                    TritonTerrain.Column c = TritonTerrain.at(TritonTerrain.CAMP_X + x, TritonTerrain.CAMP_Z + z, salt);
                    assertEquals(TritonTerrain.CAMP_Y, c.height(), "at " + x + " " + z);
                    assertEquals(TritonTerrain.Ground.NITROGEN, c.ground());
                }
            assertTrue(TritonTerrain.at(260, 2_371, salt).height() < TritonTerrain.CAMP_Y - 8, "the vent");
        }
    }

    /** Their ship is lighter than its engines lift, and with the ballast it hangs level on them. */
    @Test
    void theShipCanFly() {
        double[] m = new double[4];
        int lift = 0;
        for (int u = CampShipLayout.AFT - 1; u <= CampShipLayout.FORE + 1; u++) for (int y = -CampShipLayout.DOWN - 1; y <= CampShipLayout.UP + 1; y++) for (int w = -CampShipLayout.SIDE - 1; w <= CampShipLayout.SIDE + 1; w++) {
            CampShipLayout.Kind k = CampShipLayout.kind(u, y, w);
            if (u < CampShipLayout.AFT || u > CampShipLayout.FORE || y < -CampShipLayout.DOWN || y > CampShipLayout.UP || Math.abs(w) > CampShipLayout.SIDE) assertEquals(CampShipLayout.Kind.NONE, k, "outside its box");
            if (k == CampShipLayout.Kind.ENGINE_DOWN) lift++;
            add(m, u, y, w, switch (k) { // as ShipPhysics has it, kg
                case NONE, AIR -> 0;
                case HULL -> 2_000;
                case BAND, WHITE, DARK, GLASS, TANK -> 2_500;
                case HELM, WHEEL -> 800;
                case NAV -> 300;
                case ENGINE_DOWN, ENGINE_AFT, ENGINE_FORE, ENGINE_PORT, ENGINE_STARBOARD -> 1_750;
                case LIGHT, POT -> 1_500;
                case DOOR_LOWER, DOOR_UPPER -> 500;
                default -> 600;
            });
        }
        System.out.printf("camp ship: %.0f t, its weight %.2f before the lift, %.2f over the push, %d engines%n", m[0] / 1000, m[1] / m[0], m[2] / m[0], lift);
        int[] load = GhostShipLayout.trim(CampShipLayout.BALLAST, CampShipLayout.LIFT_AT, CampShipLayout.PUSH_AT, m[1], m[2], m[3]);
        for (int i = 0; i < load.length; i++) {
            int[] at = CampShipLayout.BALLAST.get(i);
            CampShipLayout.Kind k = CampShipLayout.kind(at[0], at[1], at[2]);
            assertTrue(k == CampShipLayout.Kind.AIR || k == CampShipLayout.Kind.NONE);
            add(m, at[0], at[1], at[2], GhostShipLayout.WEIGHTS[load[i]]);
        }
        assertTrue(Math.hypot(m[1], m[3]) < 5_000, "pulls " + m[1] + " to the bow, " + m[3] + " to starboard");
        assertTrue(Math.abs(m[2] / m[0]) < 0.5, "over the driving engines by " + m[2] / m[0]);
        assertTrue(lift * 1e6 / (m[0] * 11) > 1.4, lift + " engines for " + m[0] / 1000 + " t");
    }

    private static void add(double[] m, int u, int y, int w, double kg) {
        m[0] += kg;
        m[1] += kg * (u - CampShipLayout.LIFT_AT);
        m[2] += kg * (y - CampShipLayout.PUSH_AT);
        m[3] += kg * w;
    }

    private static boolean stands(int x, int y, int z) {
        Kind under = WinterCampLayout.kind(x, y - 1, z);
        return OPEN.contains(WinterCampLayout.kind(x, y, z)) && OPEN.contains(WinterCampLayout.kind(x, y + 1, z)) && (y == 0 ? under != Kind.AIR : !OPEN.contains(under));
    }

    private static long key(int x, int y, int z) {
        return (x + 512L) << 40 | (y + 512L) << 20 | z + 512L;
    }
}
