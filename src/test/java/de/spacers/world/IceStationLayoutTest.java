package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.EnumSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import de.spacers.world.IceStationLayout.Kind;

class IceStationLayoutTest {
    static final int R = IceStationLayout.REACH;

    private static int count(IceStationLayout p, Kind k) {
        int n = 0;
        for (int u = -R; u <= R; u++)
            for (int v = -R; v <= R; v++)
                for (int y = -IceStationLayout.DOWN; y <= IceStationLayout.UP; y++) if (p.kind(u, y, v) == k) n++;
        return n;
    }

    @Test
    void twoChestsOneSpawnerOneLight() {
        for (long seed = 0; seed < 40; seed++) {
            for (int rise : new int[] {0, 5, 12, 30}) {
                IceStationLayout p = new IceStationLayout(seed, rise, (int) (seed % 3) - 1);
                assertEquals(1, count(p, Kind.CHEST_SUPPLIES));
                assertEquals(1, count(p, Kind.CHEST_TOOLS));
                assertEquals(1, count(p, Kind.SPAWNER));
                assertEquals(1, count(p, Kind.LANTERN));
                assertEquals(4, count(p, Kind.DOOR_LOWER) + count(p, Kind.DOOR_UPPER));
            }
        }
    }

    @Test
    void everythingWithinReach() {
        for (int shear = -1; shear <= 1; shear++) {
        IceStationLayout p = new IceStationLayout(7, 12, shear);
        for (int u = -60; u <= 60; u++)
            for (int v = -60; v <= 60; v++) {
                boolean inside = Math.max(Math.abs(u), Math.abs(v)) <= R;
                if (!inside) assertEquals(Kind.NONE, p.ground(u, v));
                for (int y = -IceStationLayout.DOWN - 3; y <= IceStationLayout.UP + 3; y++) {
                    Kind k = p.kind(u, y, v);
                    if (!inside || y < -IceStationLayout.DOWN || y > IceStationLayout.UP) assertEquals(Kind.NONE, k, u + " " + y + " " + v);
                }
            }
        }
    }

    /** Air inside the module only touches walls, doors and furniture: no hole to the outside except the closed airlock. */
    @Test
    void moduleIsSealed() {
        Set<Kind> sealing = EnumSet.of(Kind.HULL, Kind.FRAME, Kind.ACCENT, Kind.STAIR_UPPER, Kind.STAIR_LOWER, Kind.FLOOR, Kind.GLASS, Kind.DOOR_LOWER, Kind.DOOR_UPPER);
        Set<Kind> inside = EnumSet.of(Kind.AIR, Kind.BUTTON_NEG, Kind.BUTTON_POS, Kind.BED_FOOT, Kind.BED_HEAD,
                Kind.GENERATOR, Kind.DESK, Kind.LANTERN, Kind.CHEST_SUPPLIES, Kind.CARPET, Kind.BARREL);
        for (long seed = 0; seed < 20; seed++) {
            IceStationLayout p = new IceStationLayout(seed, (int) seed % 13, (int) (seed % 3) - 1);
            int rooms = 0, off = p.mirror ? -p.moduleV() : p.moduleV();
            for (int u = IceStationLayout.MODULE + 1; u < IceStationLayout.BACK; u++)
                for (int v = off - 2; v <= off + 2; v++)
                    for (int m = 0; m <= 4; m++) {
                        int y = p.rise + m;
                        Kind k = p.kind(u, y, v);
                        if (!inside.contains(k)) continue;
                        rooms++;
                        int[][] n = {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};
                        for (int[] d : n) {
                            Kind o = p.kind(u + d[0], y + d[1], v + d[2]);
                            assertTrue(sealing.contains(o) || inside.contains(o), "leak at " + u + " " + y + " " + v + " -> " + o);
                        }
                    }
            assertTrue(rooms > 150, "rooms " + rooms);
        }
    }

    @Test
    void bothMirrorsOccur() {
        Set<Boolean> seen = new java.util.HashSet<>();
        for (long seed = 0; seed < 20; seed++) seen.add(new IceStationLayout(seed, 4, 0).mirror);
        assertEquals(2, seen.size());
    }

    @Test
    void walkwayClimbsAtMostOneBlockPerStep() {
        IceStationLayout p = new IceStationLayout(3, 12, 0);
        for (int u = IceStationLayout.ARM_START; u < IceStationLayout.MODULE - 1; u++)
            assertTrue(p.deck(u + 1) - p.deck(u) <= 1);
        assertEquals(p.rise, p.deck(IceStationLayout.MODULE - 1));
    }

    /** A sheared arm runs diagonally: its deck at u lies shear * u across, and it reaches the module's porch. */
    @Test
    void diagonalArmLinksShaftAndDoor() {
        IceStationLayout p = new IceStationLayout(4, 6, 1);
        int sign = p.mirror ? -1 : 1;
        for (int u = 7; u < IceStationLayout.MODULE; u++) { // nearer the shaft the ice field lies over the deck
            assertEquals(Kind.HULL, p.kind(u, p.deck(u) - 1, sign * u), "deck at " + u);
        }
        assertTrue(p.kind(10, p.deck(10) - 1, 0) != Kind.HULL); // not the straight arm any more
        assertEquals(Kind.DOOR_LOWER, p.kind(IceStationLayout.MODULE, p.rise, sign * (IceStationLayout.MODULE - 1)));
    }
}
