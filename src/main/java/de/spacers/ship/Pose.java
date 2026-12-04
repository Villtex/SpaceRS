package de.spacers.ship;

import org.joml.Quaterniond;
import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.joml.Vector3dc;

/**
 * Where a ship is in the world: position of its anchor block centre and its rotation {@code rot} (ship-local to world;
 * never changed after construction). "Local" is an offset from the anchor block centre in the shipyard. Yaw in degrees
 * is positive clockwise seen from above, like {@code Rotation.CLOCKWISE_90} (east turns to south); the rotation is
 * yaw, then pitch about the ship's x axis, then roll about its z axis.
 */
public record Pose(double x, double y, double z, Quaterniondc rot) {
    public Pose(double x, double y, double z, float yaw) {
        this(x, y, z, new Quaterniond().rotationY(-Math.toRadians(yaw)));
    }

    /** Yaw, pitch and roll in degrees (the order {@code rotate} takes them). */
    public static Pose of(double x, double y, double z, double yaw, double pitch, double roll) {
        return new Pose(x, y, z, new Quaterniond().rotationYXZ(-Math.toRadians(yaw), Math.toRadians(pitch), Math.toRadians(roll)));
    }

    public Vector3d toWorld(Vector3dc local) {
        return rot.transform(local, new Vector3d()).add(x, y, z);
    }

    public Vector3d toLocal(Vector3dc world) {
        return rot.transformInverse(world.sub(x, y, z, new Vector3d()));
    }

    public Pose moved(double dx, double dy, double dz) {
        return new Pose(x + dx, y + dy, z + dz, rot);
    }

    /**
     * This pose turned by {@code turn} (rotation vector: world axis times degrees, right hand) around the local point
     * {@code pivot}, which stays where it is.
     */
    public Pose turnedAround(Vector3dc pivot, Vector3dc turn) {
        double deg = turn.length();
        if (deg == 0) return this;
        Quaterniond turned = new Quaterniond().rotationAxis(Math.toRadians(deg), turn.x() / deg, turn.y() / deg, turn.z() / deg)
                .mul(rot).normalize();
        Vector3d c = toWorld(pivot), offset = turned.transform(pivot, new Vector3d());
        return new Pose(c.x - offset.x, c.y - offset.y, c.z - offset.z, turned);
    }

    private Vector3d euler() {
        return rot.getEulerAnglesYXZ(new Vector3d());
    }

    public float yaw() {
        return (float) -Math.toDegrees(euler().y);
    }

    public float pitch() {
        return (float) Math.toDegrees(euler().x);
    }

    public float roll() {
        return (float) Math.toDegrees(euler().z);
    }

    /** Yaw rounded to whole quarter turns, 0..3 clockwise (index into {@code Rotation.values()}). */
    public int quarterTurns() {
        return Math.floorMod(Math.round(yaw() / 90f), 4);
    }

    /** Angle in degrees between two rotations. */
    public static double angle(Quaterniondc a, Quaterniondc b) {
        return Math.toDegrees(2 * Math.acos(Math.min(1, Math.abs(a.dot(b)))));
    }

    /**
     * How much an entity's yaw {@code yRot} (vanilla degrees) changes when the ship turns by {@code turn} (world frame):
     * its heading turned along and laid flat again. Entities only yaw; pitch and roll of the ship leave their view alone.
     */
    public static float yawChange(Quaterniondc turn, float yRot) {
        double r = Math.toRadians(yRot);
        Vector3d d = turn.transform(new Vector3d(-Math.sin(r), 0, Math.cos(r)));
        if (d.x * d.x + d.z * d.z < 1e-8) return 0; // heading turned straight up or down: keep it
        return wrap((float) Math.toDegrees(Math.atan2(-d.x, d.z)) - yRot);
    }

    /** A vanilla look direction (yaw, pitch in degrees) as the ship sees it: {yaw, pitch} relative to the ship. */
    public float[] lookToLocal(float yRot, float xRot) {
        double y = Math.toRadians(yRot), p = Math.toRadians(xRot);
        Vector3d d = rot.transformInverse(new Vector3d(-Math.sin(y) * Math.cos(p), -Math.sin(p), Math.cos(y) * Math.cos(p)));
        return new float[] {(float) Math.toDegrees(Math.atan2(-d.x, d.z)), (float) Math.toDegrees(Math.asin(Math.clamp(-d.y, -1, 1)))};
    }

    private static float wrap(float deg) {
        float d = deg % 360f;
        if (d >= 180f) d -= 360f;
        if (d < -180f) d += 360f;
        return d;
    }
}
