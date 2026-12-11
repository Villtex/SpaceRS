package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.joml.Quaterniond;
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
        Pose turned = pose.turnedAround(pivot, new Vector3d(0, -50, 0)); // clockwise yaw is -y
        assertEquals(80, turned.yaw(), 1e-4);
        Vector3d before = pose.toWorld(pivot), after = turned.toWorld(pivot);
        assertEquals(before.x, after.x, 1e-6);
        assertEquals(before.y, after.y, 1e-6);
        assertEquals(before.z, after.z, 1e-6);
    }

    @Test
    void pitchLiftsTheNose() {
        Pose pose = Pose.of(0, 0, 0, 0, 30, 0);
        Vector3d north = pose.toWorld(new Vector3d(0, 0, -1));
        assertEquals(Math.sin(Math.toRadians(30)), north.y, EPS); // positive pitch: north end goes up
        assertEquals(30, pose.pitch(), 1e-4);
        assertEquals(0, pose.yaw(), 1e-4);
        Pose all = Pose.of(0, 0, 0, 40, -20, 15);
        assertEquals(40, all.yaw(), 1e-4);
        assertEquals(-20, all.pitch(), 1e-4);
        assertEquals(15, all.roll(), 1e-4);
    }

    @Test
    void rollAroundPivotKeepsIt() {
        Pose pose = Pose.of(10, 64, -5, 20, 0, 0);
        Vector3d pivot = new Vector3d(1, 2, 3);
        Pose turned = pose.turnedAround(pivot, new Vector3d(4, 0, 3));
        Vector3d before = pose.toWorld(pivot), after = turned.toWorld(pivot);
        assertEquals(before.x, after.x, 1e-9);
        assertEquals(before.y, after.y, 1e-9);
        assertEquals(before.z, after.z, 1e-9);
        assertEquals(5, Pose.angle(pose.rot(), turned.rot()), 1e-6);
    }

    @Test
    void entitiesFollowOnlyTheYaw() {
        Pose a = new Pose(0, 0, 0, 10f), b = new Pose(0, 0, 0, 35f);
        org.joml.Quaterniond turn = new org.joml.Quaterniond(b.rot()).mul(new org.joml.Quaterniond(a.rot()).conjugate());
        assertEquals(25, Pose.yawChange(turn, 170), 1e-4); // across the +-180 seam without a jump
        org.joml.Quaterniond roll = new org.joml.Quaterniond().rotationZ(Math.toRadians(30));
        assertEquals(0, Pose.yawChange(roll, 0), 1e-4); // facing south (+z), rolling about z keeps the heading
    }

    @Test
    void lookTurnsIntoTheShip() {
        Pose pose = Pose.of(0, 0, 0, 90, 30, 0);
        float[] look = pose.lookToLocal(-90, -30); // along the nose (north turned to east), 30 degrees up
        assertEquals(0, wrap(look[0] - 180), 1e-3); // ship-local north is yaw 180
        assertEquals(0, look[1], 1e-3);
    }

    private static double wrap(double d) {
        return ((d % 360) + 540) % 360 - 180;
    }

    @Test
    void snappedRoundsToTheNearestAxisAlignedRotation() {
        assertEquals(0, Pose.angle(Pose.of(0, 0, 0, 0, 10, -5).snapped().rot(), new Quaterniond()), 1e-6);
        assertEquals(0, Pose.angle(Pose.of(0, 0, 0, 0, 0, 170).snapped().rot(), Pose.of(0, 0, 0, 0, 0, 180).rot()), 1e-6);
        Pose yawed = Pose.of(0, 0, 0, 95, 3, 0).snapped();
        assertEquals(0, Pose.angle(yawed.rot(), Pose.of(0, 0, 0, 90, 0, 0).rot()), 1e-6);
        assertEquals(1, yawed.quarterTurns());
        Vector3d w = Pose.of(0, 0, 0, 37, 61, -128).snapped().toWorld(new Vector3d(1, 2, 3));
        assertEquals(Math.round(w.x), w.x, 1e-9);
        assertEquals(Math.round(w.y), w.y, 1e-9);
        assertEquals(Math.round(w.z), w.z, 1e-9);
        assertEquals(Math.sqrt(14), w.length(), 1e-9);
    }
}
