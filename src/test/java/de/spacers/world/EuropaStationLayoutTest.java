package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import de.spacers.world.EuropaStationLayout.Kind;

/** The drilling station's plan for thin and thick ice, shallow and deep sea. */
class EuropaStationLayoutTest {
    /** Cells that keep air in, as OxygenGeneratorBlockEntity.seals sees them. */
    private static final Set<Kind> SEALS = EnumSet.of(Kind.SHELL, Kind.HULL, Kind.FLOOR, Kind.FRAME, Kind.ACCENT, Kind.GLASS, Kind.TITANIUM, Kind.LAMP, Kind.LIGHT,
            Kind.DOOR_LOWER, Kind.DOOR_UPPER, Kind.BARREL, Kind.CRAFTING, Kind.BATTERY, Kind.GENERATOR, Kind.SONAR);
    private static final int[][] SIX = {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};

    private static EuropaStationLayout[] plans() {
        EuropaStationLayout[] all = new EuropaStationLayout[36];
        for (int i = 0; i < all.length; i++) all[i] = new EuropaStationLayout(i, -26 - i % 6 * 4, -88 - i / 6 * 7);
        return all;
    }

    private static Kind at(EuropaStationLayout p, int[] c) {
        return p.kind(c[0], c[1], c[2]);
    }

    /** The air above the moon pools stays in: the base and the diving bell are each one closed room with their chests, water only below. */
    @Test
    void roomsAreSealed() {
        for (EuropaStationLayout p : plans()) {
            Set<Kind> base = EnumSet.noneOf(Kind.class), bell = EnumSet.noneOf(Kind.class);
            int size = flood(p, new int[] {EuropaStationLayout.LOCK_X - 4, p.centre - 2, -2}, base);
            assertTrue(size > 900 && size < 2_000, "base " + size);
            assertTrue(base.containsAll(EnumSet.of(Kind.CHEST_LOG, Kind.CHEST_LAB, Kind.BED_HEAD, Kind.LADDER)), base.toString());
            assertFalse(base.contains(Kind.SPAWNER), "the torn sphere lies behind its door");
            size = flood(p, new int[] {EuropaStationLayout.BELL_X, p.bell, 0}, bell);
            assertTrue(size > 50 && size < 400 && bell.contains(Kind.CHEST_BELL), "bell " + size + " " + bell);
            assertEquals(Kind.GENERATOR, p.kind(EuropaStationLayout.LOCK_X - 4, p.centre - 3, -2));
            assertEquals(Kind.GENERATOR, p.kind(EuropaStationLayout.BELL_X + 3, p.bell - 2, -2));
            assertEquals(Kind.AIR, p.kind(EuropaStationLayout.BELL_X + 3, p.bell - 1, -2), "above the bell's generator");
        }
    }

    /** Room size over cells that do not seal; water below seals (moon pool), water beside or nothing at all is a leak (fails). */
    private static int flood(EuropaStationLayout p, int[] start, Set<Kind> found) {
        Set<Long> seen = new HashSet<>();
        ArrayDeque<int[]> open = new ArrayDeque<>();
        open.add(start);
        seen.add(key(start));
        while (!open.isEmpty()) {
            int[] c = open.poll();
            for (int[] d : SIX) {
                int[] n = {c[0] + d[0], c[1] + d[1], c[2] + d[2]};
                Kind k = at(p, n);
                if (SEALS.contains(k) || k == Kind.WATER && d[1] < 0) continue;
                assertFalse(k == Kind.NONE || k == Kind.WATER || k == Kind.CABLE, "leak: " + k + " at " + n[0] + " " + (n[1] - p.centre) + " " + n[2] + " from " + at(p, c));
                if (!seen.add(key(n))) continue;
                found.add(k);
                open.add(n);
            }
        }
        return seen.size();
    }

    private static long key(int[] c) {
        return ((long) c[0] & 0xFFFF) << 32 | ((long) c[1] & 0xFFFF) << 16 | (c[2] & 0xFFFF);
    }

    /** From the console one unbroken cable reaches both batteries and the sonar; the solar panels hang on the other side of the gap. */
    @Test
    void cable() {
        for (EuropaStationLayout p : plans()) {
            Set<Kind> station = new HashSet<>(), field = new HashSet<>();
            int batteries = wire(p, new int[] {EuropaStationLayout.CONSOLE_X, 2, EuropaStationLayout.CONSOLE_Z}, station);
            assertTrue(station.containsAll(EnumSet.of(Kind.CONSOLE, Kind.SONAR, Kind.BATTERY)) && !station.contains(Kind.SOLAR), station.toString());
            assertEquals(2, batteries);
            wire(p, new int[] {0, 0, EuropaStationLayout.FIELD_Z}, field);
            assertTrue(field.contains(Kind.SOLAR) && !field.contains(Kind.CONSOLE), field.toString());
        }
    }

    private static int wire(EuropaStationLayout p, int[] start, Set<Kind> touched) {
        Set<Long> seen = new HashSet<>();
        ArrayDeque<int[]> open = new ArrayDeque<>();
        open.add(start);
        int batteries = 0, cables = 0;
        while (!open.isEmpty()) {
            int[] c = open.poll();
            Kind k = at(p, c);
            if (!seen.add(key(c))) continue;
            touched.add(k);
            if (k == Kind.BATTERY) batteries++;
            if (k == Kind.CABLE) cables++;
            if (k == Kind.CABLE) for (int[] d : SIX) open.add(new int[] {c[0] + d[0], c[1] + d[1], c[2] + d[2]});
        }
        assertTrue(cables < 480, "a network holds 512 cables (CableBlock.MAX_CABLES), the player needs a few: " + cables);
        return batteries;
    }

    /** Everything lies in the piece's box, each single thing once; chains and lights hang without a gap; the ladder is broken only by the plug. */
    @Test
    void reachAndSingles() {
        for (EuropaStationLayout p : new EuropaStationLayout[] {plans()[0], plans()[17], plans()[35]}) {
            int r = EuropaStationLayout.REACH, consoles = 0, sonars = 0, spawners = 0, torches = 0, solar = 0;
            for (int x = -r - 3; x <= r + 3; x++)
                for (int z = -r - 3; z <= r + 3; z++)
                    for (int y = p.ground; y <= EuropaStationLayout.UP + 3; y++) {
                        Kind k = p.kind(x, y, z);
                        if (k == Kind.NONE) continue;
                        assertTrue(Math.abs(x) <= r && Math.abs(z) <= r && y <= EuropaStationLayout.UP, k + " at " + x + " " + y + " " + z);
                        if (k == Kind.CONSOLE) consoles++;
                        if (k == Kind.SONAR) sonars++;
                        if (k == Kind.SPAWNER) spawners++;
                        if (k == Kind.TORCH) torches++;
                        if (k == Kind.SOLAR) solar++;
                    }
            assertEquals(1, consoles);
            assertEquals(1, sonars);
            assertEquals(1, spawners);
            assertEquals(1, torches);
            assertEquals(12, solar);
            for (int y = p.bell + 5; y <= p.centre - 5; y++) {
                Kind k = p.kind(EuropaStationLayout.LOCK_X + 4, y, 0);
                assertTrue(k == Kind.CHAIN_WET || k == Kind.LIGHT, "chain of lights: " + k + " at " + y);
            }
            assertTrue(SEALS.contains(p.kind(EuropaStationLayout.LOCK_X + 4, p.centre - 4, 0)) && SEALS.contains(p.kind(EuropaStationLayout.LOCK_X + 4, p.bell + 4, 0)), "the chain holds on both ends");
            for (int y = p.foot; y <= 2; y++) {
                boolean plug = y <= p.plugTop && y >= p.plugEnd;
                assertEquals(plug ? Kind.PLUG : Kind.LADDER, p.kind(0, y, EuropaStationLayout.LADDER_Z));
            }
            assertTrue(p.plugEnd > p.foot + 2, "room below the plug");
            assertEquals(Kind.COPPER, p.kind(0, p.plugTop + 1, 0));
        }
    }
}
