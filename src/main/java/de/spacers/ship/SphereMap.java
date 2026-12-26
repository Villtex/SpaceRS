package de.spacers.ship;

import org.joml.Matrix3d;
import org.joml.Quaterniond;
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
        double a = Math.toRadians(phase) + (period != 0 ? 2 * Math.PI * (time % period) / period : 0);
        return new Vector3d(distance * Math.cos(a), 0, -distance * Math.sin(a));
    }

    /**
     * Turns +y onto the north pole of a body whose axis is tipped by {@code tilt} degrees towards its sun in direction {@code toSun}
     * (98 = Uranus: the pole points at the sun and a little down).
     */
    static Quaterniond axis(double tilt, Vector3d toSun) {
        Vector3d hinge = new Vector3d(0, 1, 0).cross(toSun);
        return hinge.lengthSquared() < 1e-12 ? new Quaterniond() : new Quaterniond().fromAxisAngleRad(hinge.normalize(), Math.toRadians(tilt));
    }

    /**
     * Turns directions from the body's own frame (+y its pole, +x longitude 0) into the sky at surface x/z: east (+x), up (+y), south
     * (+z). A mirror, not a rotation, as the map runs clockwise round the sphere.
     */
    static Matrix3d sky(double x, double z, double circumference) {
        double lon = 2 * Math.PI * x / circumference;
        Vector3d up = toSphere(x, z, circumference), east = new Vector3d(-Math.sin(lon), 0, Math.cos(lon)), south = up.cross(east, new Vector3d());
        return new Matrix3d(east, up, south).transpose();
    }

    /**
     * Where a tidally locked moon's planet stands in the sky seen from surface x/z: a unit vector east (+x), up (+y), south
     * (+z); overhead at x = 0 and {@code latitude} (degrees), below the horizon on the far side.
     */
    static Vector3d planetInSky(double x, double z, double circumference, double latitude) {
        double lon = 2 * Math.PI * x / circumference;
        double lat = Math.clamp(-2 * Math.PI * z / circumference, -Math.PI / 2, Math.PI / 2) - Math.toRadians(latitude);
        return new Vector3d(-Math.sin(lon), Math.cos(lat) * Math.cos(lon), Math.sin(lat) * Math.cos(lon));
    }

    /**
     * Share of the sun a planet (centre {@code planet}, radius {@code planetRadius}) hides from a moon at {@code moon} (radius
     * {@code moonRadius}) with the sun at {@code sun}: in the planet's shadow, with a soft edge as wide as the moon. A moon
     * whose orbit is tilted passes {@code above} blocks above or below the shadow's axis.
     */
    static double shadow(Vector3d sun, Vector3d planet, Vector3d moon, double planetRadius, double moonRadius, double above) {
        Vector3d axis = new Vector3d(planet).sub(sun).normalize(), rel = new Vector3d(moon).sub(planet);
        double along = rel.dot(axis);
        if (along <= 0 || moonRadius <= 0) return 0;
        double off = Math.hypot(rel.sub(axis.mul(along)).length(), above);
        return Math.clamp((planetRadius + moonRadius - off) / (2 * moonRadius), 0.0, 1.0);
    }
}
