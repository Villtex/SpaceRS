package de.spacers.world;

import java.util.Random;

import de.spacers.world.JupiterArt.Plan;

/**
 * Plan of the sunken probe just above Jupiter's pressure floor (docs/planeten/jupiter-bauwerke.md, Teil 13y1), pure. A
 * Galileo-like descent module still hanging under its parachute: a titanium frustum with a copper band, the heat-shield
 * underside half melted and dripping, a torn hole in one side with the chest inside, a mast with the one light, the
 * canopy of white and orange gores on eight lines. The probe has its own frame (a along its axis, b, c across, origin =
 * centre of the underside); {@link #block} undoes yaw and tilt cell by cell, so any lean has no holes. Plan
 * coordinates are world offsets from the anchor (the piece does not turn this build).
 */
public final class JupiterProbeLayout implements Plan {
    /** Everything lies within this many blocks horizontally of the anchor, and DOWN below / UP above it. */
    public static final int REACH = 16, DOWN = 9, UP = 16;
    static final double R_BOTTOM = 2.6, R_TOP = 1.7, BODY = 4, WALL = 1.0, CAP = 0.9, MAST_TOP = 8;
    /** Canopy: part of a sphere around the axis point CHUTE_C, from the vent out to OPEN (polar angles). */
    static final double CHUTE_C = 8, CHUTE_R = 6.5, OPEN = Math.toRadians(62), VENT = Math.toRadians(11);
    static final int GORES = 12, LINES = 8;

    public final long seed;
    public final int tiltDeg;
    /** One or two gores ripped out of the canopy, or none (-1). */
    public final int torn;
    final double cosY, sinY, cosT, sinT;
    /** Chest cell (inside, on the underside) and the light (mast top) as offsets {dx, dy, dz}. */
    public final int[] chest, light;
    private final double[][] lineTop = new double[LINES][], lineFoot = new double[LINES][];

    public JupiterProbeLayout(long seed) {
        this.seed = seed;
        Random r = new Random(seed * 0x9E3779B97F4A7C15L + 53);
        this.tiltDeg = 4 + r.nextInt(27);
        double yaw = r.nextDouble() * 2 * Math.PI, t = Math.toRadians(this.tiltDeg);
        this.cosY = Math.cos(yaw);
        this.sinY = Math.sin(yaw);
        this.cosT = Math.cos(t);
        this.sinT = Math.sin(t);
        this.torn = r.nextInt(3) == 0 ? -1 : r.nextInt(GORES);
        double rim = CHUTE_R * Math.sin(OPEN), rimA = CHUTE_C + CHUTE_R * Math.cos(OPEN);
        for (int k = 0; k < LINES; k++) {
            double az = (k + 0.5) * 2 * Math.PI / LINES;
            this.lineTop[k] = new double[] { rim * Math.cos(az), rimA, rim * Math.sin(az) };
            this.lineFoot[k] = new double[] { 1.1 * Math.cos(az), BODY + CAP, 1.1 * Math.sin(az) };
        }
        this.chest = cell(this.world(0, 0.5, 0));
        this.light = cell(this.world(0, MAST_TOP + 0.5, 0));
    }

    private static int[] cell(double[] p) {
        return new int[] { (int) Math.floor(p[0] + 0.5), (int) Math.floor(p[1]), (int) Math.floor(p[2] + 0.5) };
    }

    /** Probe frame (b across, a along the axis, c across) to offset from the anchor; the top leans towards +b. */
    double[] world(double b, double a, double c) {
        double x = b * this.cosT + a * this.sinT, y = -b * this.sinT + a * this.cosT;
        return new double[] { x * this.cosY - c * this.sinY, y, x * this.sinY + c * this.cosY };
    }

    /** Offset from the anchor to the probe frame {b, a, c}; inverse of {@link #world}. */
    double[] local(double dx, double dy, double dz) {
        double x = dx * this.cosY + dz * this.sinY, c = -dx * this.sinY + dz * this.cosY;
        return new double[] { x * this.cosT - dy * this.sinT, x * this.sinT + dy * this.cosT, c };
    }

    @Override
    public JupiterArt block(int dx, int dy, int dz) {
        if (dx == this.chest[0] && dy == this.chest[1] && dz == this.chest[2]) return JupiterArt.CHEST;
        if (dx == this.light[0] && dy == this.light[1] && dz == this.light[2]) return JupiterArt.LIGHT;
        double[] l = this.local(dx, dy + 0.5, dz);
        double b = l[0], a = l[1], c = l[2], radial = Math.sqrt(b * b + c * c);
        JupiterArt body = this.body(dx, dy, dz, b, a, c, radial);
        if (body != JupiterArt.NONE) return body;
        if (radial < 0.7 && a > BODY + CAP && a <= MAST_TOP) return JupiterArt.BARS;
        JupiterArt chute = this.chute(dx, dy, dz, b, a, c);
        if (chute != JupiterArt.NONE) return chute;
        for (int k = 0; k < LINES; k++) {
            if (JupiterArt.segment(b, a, c, this.lineFoot[k], this.lineTop[k]) <= 0.5) return JupiterArt.CHAIN;
        }
        // melt dripping from the underside, in columns
        if (a < 0 && radial < 2.2 && JupiterArt.hash(this.seed, dx, 0, dz, 3) < 0.3 && dy >= this.world(b, 0, c)[1] - 1 - 3 * JupiterArt.hash(this.seed, dx, 0, dz, 4)) {
            return JupiterArt.hash(this.seed, dx, dy, dz, 5) < 0.4 ? JupiterArt.MELT : JupiterArt.SCORCH;
        }
        // loose parts that fell off, below the probe
        if (a < -3 && a > -8 && radial < 3.5 && JupiterArt.hash(this.seed, dx, dy, dz, 6) < 0.012) return JupiterArt.DEBRIS;
        return JupiterArt.NONE;
    }

    private JupiterArt body(int dx, int dy, int dz, double b, double a, double c, double radial) {
        if (a < -CAP || a > BODY + CAP) return JupiterArt.NONE;
        double r = a < 0 ? R_BOTTOM : a > BODY ? R_TOP : R_BOTTOM + (R_TOP - R_BOTTOM) * a / BODY;
        if (radial > r) return JupiterArt.NONE;
        if (b > 0.8 && a > 0.6 && a < 3.4 && Math.abs(c) < 1.3) return JupiterArt.AIR; // the side torn open
        if (a >= 0 && a <= BODY && radial <= r - WALL) return JupiterArt.AIR;
        double h = JupiterArt.hash(this.seed, dx, dy, dz, 1);
        if (a < 0) return h < 0.3 ? JupiterArt.MELT : h < 0.55 ? JupiterArt.SCORCH : JupiterArt.SHIELD; // heat shield, half melted
        if (a < 1.2 && h < 0.35) return JupiterArt.SCORCH; // scorched lower rim
        return a > 1.7 && a < 2.6 ? JupiterArt.BAND : JupiterArt.TITANIUM;
    }

    private JupiterArt chute(int dx, int dy, int dz, double b, double a, double c) {
        double v = a - CHUTE_C, d = Math.sqrt(b * b + v * v + c * c);
        if (Math.abs(d - CHUTE_R) > 0.55) return JupiterArt.NONE;
        double polar = Math.acos(v / d);
        if (polar < VENT || polar > OPEN) return JupiterArt.NONE;
        int gore = (int) Math.floor((Math.atan2(c, b) + Math.PI) / (2 * Math.PI) * GORES) % GORES;
        if (this.torn >= 0 && (gore == this.torn || gore == (this.torn + 1) % GORES && JupiterArt.hash(this.seed, dx, dy, dz, 7) < 0.6)) return JupiterArt.NONE;
        if (JupiterArt.hash(this.seed, dx, dy, dz, 8) < 0.05) return JupiterArt.NONE; // small holes
        return gore % 2 == 0 ? JupiterArt.CHUTE_WHITE : JupiterArt.CHUTE_ORANGE;
    }
}
