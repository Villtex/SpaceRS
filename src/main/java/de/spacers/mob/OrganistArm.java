package de.spacers.mob;

/**
 * The organist's arms (docs/planeten/saturn-boss.md, Teil 13zw) as arithmetic: two bones from the shoulder to the hand, posed from where the hand
 * is, in the model's axes from its foot (front -z). Raised, the elbow stands high over the shoulder; lowered, it lies on the ground and with it the
 * whole forearm, like the hand of a clock. {@code client/OrganistRenderer} draws the same pose.
 */
public final class OrganistArm {
    public static final int ARMS = 6;
    /** The renderer draws the model 3 times its size: shoulders 5 pixels out and 34 up, 40 and 64 pixels to elbow and wrist (tools/textures.py, organist). */
    static final double ROOT_OUT = 0.9375, ROOT_UP = 6.375, UPPER = 7.5, FORE = 12;
    static final double REACH = UPPER + FORE - 0.05, SHORT = FORE - UPPER + 0.3;

    private OrganistArm() {}

    static double azimuth(int i) {
        return Math.PI / 3 * i;
    }

    /**
     * The way from shoulder to hand as a turn from the arm's own direction ({@code yaw}, right-handed about y) and a climb ({@code pitch}); the plane
     * the arm bends in ({@code roll} about that way, 0 = elbow up); the climb of the upper arm against that way and of the forearm against the upper arm.
     */
    public record Pose(double yaw, double pitch, double roll, double upper, double fore) {}

    /** The pose of arm i that brings its hand to (x, y, z); {@code raised} 1 (elbow up) to 0 (elbow down). */
    public static Pose pose(int i, double x, double y, double z, double raised) {
        double a = azimuth(i), dx = x - ROOT_OUT * Math.sin(a), dy = y - ROOT_UP, dz = z + ROOT_OUT * Math.cos(a), flat = Math.hypot(dx, dz);
        double turn = a - Math.atan2(dx, -dz), d = Math.clamp(Math.hypot(flat, dy), SHORT, REACH);
        double shoulder = Math.acos((UPPER * UPPER + d * d - FORE * FORE) / (2 * UPPER * d)), elbow = Math.acos((UPPER * UPPER + FORE * FORE - d * d) / (2 * UPPER * FORE));
        return new Pose(turn - 2 * Math.PI * Math.rint(turn / (2 * Math.PI)), Math.atan2(dy, flat), Math.PI * (1 - raised), shoulder, elbow - Math.PI);
    }

    /** The point of arm i {@code along} the forearm: 0 the elbow, 1 the wrist. */
    public static double[] point(int i, Pose p, double along) {
        double e = p.upper + p.fore, u = UPPER * Math.cos(p.upper) + along * FORE * Math.cos(e), v = UPPER * Math.sin(p.upper) + along * FORE * Math.sin(e);
        // the plane rolled about the way to the hand, then the way's climb and turn
        double x = -v * Math.sin(p.roll), h = v * Math.cos(p.roll), y = h * Math.cos(p.pitch) + u * Math.sin(p.pitch), z = h * Math.sin(p.pitch) - u * Math.cos(p.pitch);
        double a = azimuth(i), t = p.yaw - a;
        return new double[] {ROOT_OUT * Math.sin(a) + x * Math.cos(t) + z * Math.sin(t), ROOT_UP + y, -ROOT_OUT * Math.cos(a) - x * Math.sin(t) + z * Math.cos(t)};
    }
}
