package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.joml.Vector3d;
import org.junit.jupiter.api.Test;

class JumpTest {
    @Test
    void distanceToStopPoint() {
        Vector3d centre = new Vector3d(1000, 0, 0);
        // the moon's stop point is 760 from its centre: from 8000 away it is 7240, from inside (100 away) 660
        assertEquals(7240, JumpCost.distance(new Vector3d(1000, 0, 8000), centre, 660), 1e-9);
        assertEquals(660, JumpCost.distance(new Vector3d(1100, 0, 0), centre, 660), 1e-9);
        assertEquals(0, JumpCost.distance(new Vector3d(1760, 0, 0), centre, 660), 1e-9);
    }

    @Test
    void costGrowsWithDistance() {
        assertEquals(0, JumpCost.energy(0));
        assertEquals(25_000, JumpCost.energy(5000));
        assertEquals(2_000_000, JumpCost.energy(400_000));
        assertEquals(JumpDriveBlockEntity.CAPACITY, JumpCost.energy(400_000)); // one drive holds the longest jump
        assertEquals(1, JumpCost.crystals(0));
        assertEquals(1, JumpCost.crystals(10_000));
        assertEquals(2, JumpCost.crystals(10_001));
        assertEquals(12, JumpCost.crystals(115_000));
    }
}
