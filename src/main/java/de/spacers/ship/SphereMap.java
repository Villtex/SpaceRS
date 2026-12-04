package de.spacers.ship;

import org.joml.Vector3d;

/**
 * A planet's surface x/z and the point on its sphere in system space (docs/ENTWURF.md 12): equidistant cylindrical
 * map, x = longitude (wraps around every {@code circumference} blocks), z = latitude with north (-z) towards +y,
 * cut off at the poles (|z| at most a quarter of the circumference).
 */
public final class SphereMap {
    private SphereMap() {}

    /** Unit direction from the sphere's centre to surface point x/z. */
    public static Vector3d toSphere(double x, double z, double circumference) {
        double lon = 2 * Math.PI * x / circumference;
        double lat = -2 * Math.PI * Math.clamp(z, -circumference / 4, circumference / 4) / circumference;
        return new Vector3d(Math.cos(lat) * Math.cos(lon), Math.sin(lat), Math.cos(lat) * Math.sin(lon));
    }

    /** Surface x/z ({@code [0]}, {@code [1]}) under direction {@code dir} (any length), x within +-circumference/2. */
    public static double[] toSurface(Vector3d dir, double circumference) {
        Vector3d d = new Vector3d(dir).normalize();
        double lat = Math.asin(Math.clamp(d.y, -1, 1)), lon = Math.atan2(d.z, d.x);
        return new double[] {lon * circumference / (2 * Math.PI), -lat * circumference / (2 * Math.PI)};
    }

    /** Offset from the parent's centre in the x/z plane: from +x towards -z (north), counter-clockwise seen from above. */
    static Vector3d orbit(double distance, double period, double phase, double time) {
        double a = Math.toRadians(phase) + (period > 0 ? 2 * Math.PI * (time % period) / period : 0);
        return new Vector3d(distance * Math.cos(a), 0, -distance * Math.sin(a));
    }
}
