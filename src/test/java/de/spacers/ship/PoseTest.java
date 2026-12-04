package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.joml.Vector3d;
import org.junit.jupiter.api.Test;

class PoseTest {
    private static final double EPS = 1e-9;

    @Test
    void yawIsClockwiseFromAbove() {
        Pose pose = new Pose(10, 64, -5, 90);
        Vector3d east = pose.toWorld(new Vector3d(1, 0, 0));
        assertEquals(10, east.x, EPS);
        assertEquals(64, east.y, EPS);
        assertEquals(-4, east.z, EPS); // east turned to south (+z)
    }

    @Test
    void toLocalUndoesToWorld() {
        Pose pose = new Pose(1.5, 70, 3.25, 37);
        Vector3d local = new Vector3d(4, -2, 7);
        Vector3d back = pose.toLocal(pose.toWorld(local));
        assertEquals(local.x, back.x, EPS);
        assertEquals(local.y, back.y, EPS);
        assertEquals(local.z, back.z, EPS);
    }

    @Test
    void quarterTurnsRoundToNearest() {
        assertEquals(0, new Pose(0, 0, 0, 44).quarterTurns());
        assertEquals(1, new Pose(0, 0, 0, 46).quarterTurns());
        assertEquals(3, new Pose(0, 0, 0, -90).quarterTurns());
        assertEquals(2, new Pose(0, 0, 0, 540).quarterTurns());
    }

    @Test
    void turningAroundAPivotKeepsItInPlace() {
        Pose pose = new Pose(10, 64, -5, 30);
        Vector3d pivot = new Vector3d(3, 1, -2);
        Pose turned = pose.turnedAround(pivot, 50);
        assertEquals(80, turned.yaw(), 1e-6);
        Vector3d before = pose.toWorld(pivot), after = turned.toWorld(pivot);
        assertEquals(before.x, after.x, 1e-6);
        assertEquals(before.y, after.y, 1e-6);
        assertEquals(before.z, after.z, 1e-6);
    }
}
