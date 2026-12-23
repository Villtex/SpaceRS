package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.joml.Vector3d;
import org.junit.jupiter.api.Test;

import de.spacers.world.RingTerrain;

class RingMapTest {
    /** As in saturn_rings.json. */
    static final double INNER = 3_375, OUTER = 6_200, SCALE = 100_960 / 2.0 / OUTER, TOP = 200, MARGIN = 30;

    @Test
    void theDimensionIsTheDiscAtScale() {
        assertEquals(RingTerrain.INNER, INNER * SCALE, 1);
        assertEquals(RingTerrain.OUTER, OUTER * SCALE, 1);
        assertEquals(RingTerrain.PLANET, 2_700 * SCALE, 1); // saturn.json radius
    }

    @Test
    void onlyTheDiscTakesShipsIn() {
        assertTrue(RingMap.inside(new Vector3d(0, 39, -5_000), INNER, OUTER));
        assertFalse(RingMap.inside(new Vector3d(0, 41, -5_000), INNER, OUTER));
        assertFalse(RingMap.inside(new Vector3d(3_300, 0, 0), INNER, OUTER)); // between planet and ring
        assertFalse(RingMap.inside(new Vector3d(4_500, 0, 4_500), INNER, OUTER));
    }

    @Test
    void comesInOnItsSideAndStays() {
        for (double y : new double[] {-39, -3, 2, 39}) {
            Vector3d p = RingMap.toRing(new Vector3d(4_000, y, 1_000), 1.2, SCALE, TOP - MARGIN);
            assertEquals(Math.signum(y), Math.signum(p.y));
            assertTrue(Math.abs(p.y) >= RingMap.CLEAR);
            assertNull(RingMap.toSystem(p, 1.2, SCALE, INNER, OUTER, TOP, MARGIN));
        }
        // in over the very rim: still inside
        assertNull(RingMap.toSystem(RingMap.toRing(new Vector3d(6_199, 5, 0), 0, SCALE, TOP), 0, SCALE, INNER, OUTER, TOP, MARGIN));
    }

    @Test
    void goesOutWhereItCameInAndNotStraightBack() {
        Vector3d d = new Vector3d(-2_000, 39, 4_000), p = RingMap.toRing(d, 2.5, SCALE, TOP - MARGIN);
        for (double y : new double[] {TOP + 1, -TOP - 1}) {
            Vector3d out = RingMap.toSystem(new Vector3d(p.x, y, p.z), 2.5, SCALE, INNER, OUTER, TOP, MARGIN);
            assertNotNull(out);
            assertEquals(d.x, out.x, 1e-6);
            assertEquals(d.z, out.z, 1e-6);
            assertEquals(Math.signum(y) * (RingMap.HALF + MARGIN), out.y, 1e-9);
            assertFalse(RingMap.inside(out, INNER, OUTER));
        }
        for (double r : new double[] {RingTerrain.INNER - RingMap.EDGE - 1, RingTerrain.OUTER + RingMap.EDGE + 1}) { // past the edges, in the plane
            Vector3d out = RingMap.toSystem(new Vector3d(r, 0, 0), 0.3, SCALE, INNER, OUTER, TOP, MARGIN);
            assertNotNull(out);
            assertFalse(RingMap.inside(out, INNER, OUTER));
        }
    }
}
