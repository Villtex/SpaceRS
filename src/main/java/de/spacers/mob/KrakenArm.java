package de.spacers.mob;

/**
 * Shape of a vent kraken's arm: {@link #PIECES} pieces and the tool at its end, bent so that the tool reaches a point. At rest the arm snakes
 * over the sea floor, raised to strike it arches. Server (what an arm hits and where it is hit) and renderer share it. Pure math, in
 * blocks, in the model's axes: x to its right, y up, the front at -z; angles in radians.
 */
public final class KrakenArm {
    public static final int ARMS = 8, PIECES = 7;
    /** The renderer draws the model 4 times its size: 9 pixels a piece, the arms rooted 8 pixels out and 4 up (tools/textures.py, vent_kraken). */
    static final double PIECE = 2.25, TOOL = 1.4, ROOT_OUT = 2, ROOT_UP = 1;
    /** Longest and shortest reach from an arm's root. */
    static final double REACH = PIECES * PIECE + TOOL - 0.2, SHORT = 3;
    private static final double[] SNAKE = new double[PIECES], ARCH = new double[PIECES];

    static {
        for (int j = 0; j < PIECES; j++) {
            SNAKE[j] = Math.cos(2 * Math.PI * j / 5.2);
            ARCH[j] = 1 - j / 3.0;
        }
    }

    private KrakenArm() {}

    /** Where arm i grows out of the ring, as a turn from the front to its right. */
    static double azimuth(int i) {
        return Math.PI / 4 * (i + 0.5);
    }

    /**
     * One arm's pose: the way to its tip as a turn from the arm's own direction ({@code yaw}, right-handed about y) and a climb
     * ({@code pitch}), the plane it bends in ({@code roll} about that way) and each piece's climb against the piece before ({@code bend}).
     */
    public record Pose(double yaw, double pitch, double roll, double[] bend) {}

    /** The pose of arm i that brings its tool to (x, y, z) from the kraken's foot; {@code raised} 0 (snaking) to 1 (arched), {@code roll} its lie at rest. */
    public static Pose pose(int i, double x, double y, double z, double raised, double roll) {
        double a = azimuth(i), dx = x - ROOT_OUT * Math.sin(a), dy = y - ROOT_UP, dz = z + ROOT_OUT * Math.cos(a), flat = Math.hypot(dx, dz);
        double turn = a - Math.atan2(dx, -dz);
        return new Pose(turn - 2 * Math.PI * Math.rint(turn / (2 * Math.PI)), Math.atan2(dy, flat), roll * (1 - raised), bend(Math.hypot(flat, dy), raised));
    }

    /** Climb of each piece against the one before (the first against the straight way) so that the tool ends {@code reach} away. */
    static double[] bend(double reach, double raised) {
        double[] w = new double[PIECES], out = new double[PIECES];
        double sum = 0;
        for (int j = 0; j < PIECES; j++) sum += Math.pow(w[j] = SNAKE[j] + (ARCH[j] - SNAKE[j]) * raised, 2);
        for (int j = 0; j < PIECES; j++) w[j] *= Math.sqrt(3.4 / sum); // half raised the two shapes partly cancel out: as strong a bend all the same
        double lo = 0, hi = 2.2;
        for (int n = 0; n < 24; n++) {
            double mid = (lo + hi) / 2, u = 0, v = 0;
            for (int j = 0; j < PIECES; j++) {
                double l = j == PIECES - 1 ? PIECE + TOOL : PIECE;
                u += l * Math.cos(mid * w[j]);
                v += l * Math.sin(mid * w[j]);
            }
            if (Math.hypot(u, v) > Math.clamp(reach, SHORT, REACH)) lo = mid;
            else hi = mid;
        }
        double u = 0, v = 0;
        for (int j = 0; j < PIECES; j++) {
            double l = j == PIECES - 1 ? PIECE + TOOL : PIECE;
            u += l * Math.cos(lo * w[j]);
            v += l * Math.sin(lo * w[j]);
        }
        double off = Math.atan2(v, u);
        for (int j = 0; j < PIECES; j++) out[j] = lo * w[j] - (j == 0 ? off : lo * w[j - 1]);
        return out;
    }

    /** The end of piece {@code piece} (0 to 6; 7: the tool) of arm i in this pose, from the kraken's foot. */
    public static double[] point(int i, Pose p, int piece) {
        double u = 0, v = 0, e = 0;
        for (int j = 0; j < Math.min(piece + 1, PIECES); j++) {
            e += p.bend[j];
            double l = piece == PIECES && j == PIECES - 1 ? PIECE + TOOL : PIECE;
            u += l * Math.cos(e);
            v += l * Math.sin(e);
        }
        // the bend's plane rolled about the way to the tip, then the way's climb and turn
        double x = -v * Math.sin(p.roll), h = v * Math.cos(p.roll), y = h * Math.cos(p.pitch) + u * Math.sin(p.pitch), z = h * Math.sin(p.pitch) - u * Math.cos(p.pitch);
        double a = azimuth(i), t = p.yaw - a;
        return new double[] {ROOT_OUT * Math.sin(a) + x * Math.cos(t) + z * Math.sin(t), ROOT_UP + y, -ROOT_OUT * Math.cos(a) - x * Math.sin(t) + z * Math.cos(t)};
    }
}
