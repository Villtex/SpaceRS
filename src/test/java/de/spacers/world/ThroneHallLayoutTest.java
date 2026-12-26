package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import de.spacers.world.ThroneHallLayout.Kind;

class ThroneHallLayoutTest {
    private static final int[][] AROUND = {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};

    private static boolean ice(int x, int y, int z) {
        return NeptuneIce.HALL.at(x, y - 17 + 0.5, z) != NeptuneIce.NONE;
    }

    /** One can be there. */
    private static boolean free(int x, int y, int z) {
        Kind k = ThroneHallLayout.kind(x, y, z);
        return k == Kind.AIR || k == Kind.LIGHT || k == Kind.NONE && !ice(x, y, z);
    }

    @Test
    void theHallHasOneWayInAndItLeadsToTheThrone() {
        Set<List<Integer>> seen = new HashSet<>();
        ArrayDeque<int[]> next = new ArrayDeque<>(List.of(new int[] {0, 8, ThroneHallLayout.FEET_Z + 4}));
        boolean out = false;
        while (!next.isEmpty()) {
            int[] at = next.poll();
            out |= at[2] > ThroneHallLayout.FRONT + 2;
            if (at[2] > ThroneHallLayout.FRONT - 4) { // through the gate: the open sea
                if (at[2] > ThroneHallLayout.FRONT + 2 || Math.hypot(at[0], at[1] - 8) > 12) continue;
            } else assertTrue(ThroneHallLayout.open(at[0], at[1], at[2]), "a leak at " + at[0] + " " + at[1] + " " + at[2]);
            for (int[] d : AROUND) if (free(at[0] + d[0], at[1] + d[1], at[2] + d[2]) && seen.add(List.of(at[0] + d[0], at[1] + d[1], at[2] + d[2]))) next.add(new int[] {at[0] + d[0], at[1] + d[1], at[2] + d[2]});
        }
        assertTrue(out, "a way out");
        assertTrue(seen.size() > 25_000, "a large hall: " + seen.size());
    }

    @Test
    void heCanStandUpAndWalkToTheMiddle() {
        for (int z = ThroneHallLayout.FEET_Z + 1; z <= 12; z++)
            for (int x = -5; x <= 5; x++)
                for (int y = ThroneHallLayout.FEET_Y + 1; y < 24; y++) assertTrue(free(x, y, z), "in his way: " + x + " " + y + " " + z + " " + ThroneHallLayout.kind(x, y, z));
        for (int x = -3; x <= 3; x++) {
            assertFalse(free(x, ThroneHallLayout.FEET_Y + 3, ThroneHallLayout.FEET_Z - 6), "the seat");
            assertTrue(free(x, ThroneHallLayout.FEET_Y + 4, ThroneHallLayout.FEET_Z - 6), "over the seat");
        }
    }

    @Test
    void tenPillarsFromFloorToCeiling() {
        Set<Integer> all = new HashSet<>();
        for (int c = 0; c < 2 * ThroneHallLayout.PAIRS; c++) {
            int x = (int) Math.round(c % 2 == 0 ? -ThroneHallLayout.ROW : ThroneHallLayout.ROW), z = ThroneHallLayout.FIRST + c / 2 * ThroneHallLayout.NEXT;
            assertEquals(c, ThroneHallLayout.column(x, z));
            all.add(c);
            for (int y = 0; y < 20; y++) assertFalse(free(x, y, z), "whole at " + x + " " + y + " " + z);
            assertTrue(ice(x, 34, z), "up to the ceiling");
        }
        assertEquals(10, all.size());
        assertEquals(-1, ThroneHallLayout.column(0, 5));
    }

    @Test
    void itLiesBesideTheStationAndOverThePressureFloor() {
        int s = NeptuneIce.STATION_Z - NeptuneIce.HALL_Z, up = NeptuneIce.STATION_Y - NeptuneIce.HALL_Y, reach = (int) NeptuneIce.HALL.wide();
        RingTerrain.Body station = NeptuneIce.bergs(NeptuneIce.STATION_X, NeptuneIce.STATION_Z, NeptuneIce.STATION_X, NeptuneIce.STATION_Z, 1).getFirst();
        for (int x = -reach; x <= reach; x += 2)
            for (int z = -reach; z <= reach; z += 2)
                for (int y = -reach; y <= reach; y += 2) {
                    if (NeptuneIce.HALL.at(x, y, z) == NeptuneIce.NONE) continue;
                    assertTrue(y + NeptuneIce.HALL_Y > NeptuneAir.FLOOR, "over the pressure floor: " + (y + NeptuneIce.HALL_Y));
                    assertTrue(station.at(x, y - up, z - s) == NeptuneIce.NONE, "clear of the station's berg");
                    assertTrue(DriftStationLayout.kind(x, y + NeptuneIce.HALL_Y - DriftStationLayout.LEVEL, z - s) == DriftStationLayout.Kind.NONE, "clear of the station");
                }
        int[] ear = DriftStationLayout.HYDROPHONE;
        double far = Math.hypot(ear[0], Math.hypot(DriftStationLayout.LEVEL + ear[1] - ThroneHallLayout.LEVEL - ThroneHallLayout.FEET_Y, s + ear[2] - ThroneHallLayout.FEET_Z));
        assertTrue(far < HydrophoneHears.BLOCKS, "the hydrophone hears him: " + far);
    }

    /** As {@code HydrophoneBlock.HEARS}, which needs Minecraft's classes. */
    private interface HydrophoneHears {
        double BLOCKS = 200;
    }
}
