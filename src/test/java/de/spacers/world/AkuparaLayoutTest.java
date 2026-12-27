package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.EnumSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import de.spacers.world.AkuparaLayout.Kind;

/** The garden on the back of the tortoise. */
class AkuparaLayoutTest {
    private static final Set<Kind> SOFT = EnumSet.of(Kind.NONE, Kind.AIR, Kind.WHEAT, Kind.SHORT_GRASS, Kind.FLOWER, Kind.REED, Kind.LANTERN);

    /** The dome closes over the meadow everywhere but at the way in, water lies in a bowl, and nothing sticks out of its box. */
    @Test
    void isWhole() {
        int[] n = new int[Kind.values().length];
        for (int x = -AkuparaLayout.SIDE - 1; x <= AkuparaLayout.SIDE + 1; x++) for (int y = -AkuparaLayout.DOWN - 1; y <= AkuparaLayout.UP + 1; y++) for (int z = -AkuparaLayout.AFT - 1; z <= AkuparaLayout.FORE + 1; z++) {
            Kind k = AkuparaLayout.kind(x, y, z);
            n[k.ordinal()]++;
            if (Math.abs(x) > AkuparaLayout.SIDE || y < -AkuparaLayout.DOWN || y > AkuparaLayout.UP || z < -AkuparaLayout.AFT || z > AkuparaLayout.FORE) assertEquals(Kind.NONE, k, "outside its box " + x + " " + y + " " + z);
            boolean in = AkuparaLayout.shelters(x, y, z);
            if (in && y > 0 && k != Kind.ICE) for (int[] d : new int[][] {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, 0, 1}, {0, 0, -1}})
                if (!(x == 0 && z <= -3)) assertTrue(AkuparaLayout.kind(x + d[0], y + d[1], z + d[2]) != Kind.NONE, "a hole in the dome by " + x + " " + y + " " + z);
            if (k == Kind.WATER) for (int[] d : new int[][] {{1, 0, 0}, {-1, 0, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}}) assertTrue(!SOFT.contains(AkuparaLayout.kind(x + d[0], y + d[1], z + d[2])), "the pond runs out");
            if (k == Kind.REED) assertTrue(AkuparaLayout.kind(x + 1, 0, z) == Kind.WATER || AkuparaLayout.kind(x - 1, 0, z) == Kind.WATER || AkuparaLayout.kind(x, 0, z + 1) == Kind.WATER || AkuparaLayout.kind(x, 0, z - 1) == Kind.WATER, "reed without water");
        }
        System.out.printf("garden: %d ice, %d grass, %d water, %d wheat, %d plates%n", n[Kind.ICE.ordinal()], n[Kind.GRASS.ordinal()], n[Kind.WATER.ordinal()], n[Kind.WHEAT.ordinal()], n[Kind.PLATE.ordinal()]);
        assertTrue(n[Kind.GRASS.ordinal()] > 25 && n[Kind.WATER.ordinal()] >= 5 && n[Kind.WHEAT.ordinal()] == 4 && n[Kind.LOG.ordinal()] == 2 && n[Kind.LANTERN.ordinal()] == 1);
    }

    /** Up her tail, plate by plate, and in through the door. */
    @Test
    void oneCanClimbIn() {
        int y = -AkuparaLayout.DOWN + 1; // feet on the lowest plate
        int z = -AkuparaLayout.AFT;
        while (z < -AkuparaLayout.AFT + 3 && SOFT.contains(AkuparaLayout.kind(0, y - 1, z))) z++;
        assertTrue(y - 1 + AkuparaLayout.LEGS < 2.5, "a jump from the ice, " + (y - 1 + AkuparaLayout.LEGS));
        for (; z < 0; z++) {
            if (!SOFT.contains(AkuparaLayout.kind(0, y, z))) y++;
            assertTrue(SOFT.contains(AkuparaLayout.kind(0, y, z)) && SOFT.contains(AkuparaLayout.kind(0, y + 1, z)) && !SOFT.contains(AkuparaLayout.kind(0, y - 1, z)), "at " + z + ", " + y);
        }
        assertEquals(1, y);
    }
}
