package de.spacers.ship;

import org.joml.Vector3d;
import org.joml.Vector3dc;

/**
 * Where a ship is in the world: position of its anchor block centre and yaw in degrees
 * (positive = clockwise seen from above, like {@code Rotation.CLOCKWISE_90}: east turns to south).
 * "Local" is an offset from the anchor block centre in the shipyard.
 */
public record Pose(double x, double y, double z, float yaw) {
    public Vector3d toWorld(Vector3dc local) {
        return local.rotateY(-Math.toRadians(yaw), new Vector3d()).add(x, y, z);
    }

    public Vector3d toLocal(Vector3dc world) {
        return world.sub(x, y, z, new Vector3d()).rotateY(Math.toRadians(yaw));
    }

    /** Yaw rounded to whole quarter turns, 0..3 clockwise (index into {@code Rotation.values()}). */
    public int quarterTurns() {
        return Math.floorMod(Math.round(yaw / 90f), 4);
    }
}
