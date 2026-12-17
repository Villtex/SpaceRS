package de.spacers.world;

import java.util.Random;

import de.spacers.world.JupiterArt.Plan;

/**
 * Plan of the expedition's lost tanker held aloft in the eye of a polar cyclone (docs/planeten/jupiter-bauwerke.md,
 * Teil 13y2), pure. Along a dark keel girder: the bridge at the bow (broken windows, an open hatch, the captain's chest,
 * a mast with the one light), four big titanium tanks with copper bands (two burst open), the engine block at the stern
 * torn open at the back, with the cargo chest inside and the stumps of the two engines that were ripped off. The ship
 * has its own frame (a along the keel towards the bow, b up, c across, origin on the keel's middle); {@link #block}
 * undoes yaw, pitch and roll cell by cell, so any lean has no holes. Plan coordinates are world offsets from the anchor.
 */
public final class TankerWreckLayout implements Plan {
    public static final int REACH = 27, DOWN = 16, UP = 16;
    static final double[] TANK_A = { -10.5, -4.5, 1.5, 7.5 };
    static final double TANK_R = 3.2, TANK_HALF = 2;
    /** Bridge from BRIDGE to BOW, |c| ≤ 3, b from -2 to 3; engine block from STERN to STERN + 6, half size 3.5. */
    static final int BRIDGE = 12, BOW = 20, STERN = -20;

    public final long seed;
    public final int yawDeg, pitchDeg, rollDeg;
    /** Which two tanks burst. */
    final int burstA, burstB;
    /** Rows of the rotation: world = m · local, local = mᵀ · world. */
    private final double[][] m = new double[3][3];
    /** Captain's and cargo chest, the light, as offsets {dx, dy, dz}. */
    public final int[] captain, cargo, light;

    public TankerWreckLayout(long seed) {
        this.seed = seed;
        Random r = new Random(seed * 0x9E3779B97F4A7C15L + 89);
        this.yawDeg = r.nextInt(360);
        this.pitchDeg = (r.nextBoolean() ? 1 : -1) * (8 + r.nextInt(15));
        this.rollDeg = (r.nextBoolean() ? 1 : -1) * (10 + r.nextInt(26));
        this.burstA = r.nextInt(4);
        this.burstB = (this.burstA + 1 + r.nextInt(3)) % 4;
        double y = Math.toRadians(this.yawDeg), p = Math.toRadians(this.pitchDeg), o = Math.toRadians(this.rollDeg);
        for (int k = 0; k < 3; k++) {
            double[] e = new double[3];
            e[k] = 1;
            // roll about the keel, pitch the bow up or down, then yaw
            double a = e[0], b = e[1] * Math.cos(o) - e[2] * Math.sin(o), c = e[1] * Math.sin(o) + e[2] * Math.cos(o);
            double a2 = a * Math.cos(p) - b * Math.sin(p), b2 = a * Math.sin(p) + b * Math.cos(p);
            double[] wv = { a2 * Math.cos(y) - c * Math.sin(y), b2, a2 * Math.sin(y) + c * Math.cos(y) };
            for (int i = 0; i < 3; i++) this.m[i][k] = wv[i];
        }
        this.captain = this.cell(BRIDGE + 1.5, -0.5, -1.5);
        this.cargo = this.cell(STERN + 3, -1.5, 0);
        this.light = this.cell(15, 6.5, 0);
    }

    /** Ship frame to offset from the anchor. */
    double[] world(double a, double b, double c) {
        return new double[] { this.m[0][0] * a + this.m[0][1] * b + this.m[0][2] * c, this.m[1][0] * a + this.m[1][1] * b + this.m[1][2] * c,
                this.m[2][0] * a + this.m[2][1] * b + this.m[2][2] * c };
    }

    /** Offset from the anchor to the ship frame {a, b, c}; inverse of {@link #world}. */
    double[] local(double x, double y, double z) {
        return new double[] { this.m[0][0] * x + this.m[1][0] * y + this.m[2][0] * z, this.m[0][1] * x + this.m[1][1] * y + this.m[2][1] * z,
                this.m[0][2] * x + this.m[1][2] * y + this.m[2][2] * z };
    }

    private int[] cell(double a, double b, double c) {
        double[] p = this.world(a, b, c);
        return new int[] { (int) Math.floor(p[0] + 0.5), (int) Math.floor(p[1]), (int) Math.floor(p[2] + 0.5) };
    }

    private static boolean at(int[] p, int x, int y, int z) {
        return p[0] == x && p[1] == y && p[2] == z;
    }

    @Override
    public JupiterArt block(int x, int y, int z) {
        if (at(this.captain, x, y, z) || at(this.cargo, x, y, z)) return JupiterArt.CHEST;
        if (at(this.light, x, y, z)) return JupiterArt.LIGHT;
        double[] l = this.local(x, y + 0.5, z);
        double a = l[0], b = l[1], c = l[2];
        if (a > BRIDGE - 1.5 && a <= BOW + 0.5) return this.bridge(x, y, z, a, b, c);
        if (a < STERN + 6.5) return this.stern(x, y, z, a, b, c);
        for (int k = 0; k < TANK_A.length; k++) {
            if (Math.abs(a - TANK_A[k]) <= TANK_HALF + 0.5) {
                JupiterArt t = this.tank(x, y, z, a - TANK_A[k], b, c, k == this.burstA || k == this.burstB);
                if (t != JupiterArt.NONE) return t;
            }
        }
        // keel girder under the tanks
        if (a < BRIDGE && b > -4.5 && b <= -3 && Math.abs(c) <= 1.2) return JupiterArt.FRAME;
        return JupiterArt.NONE;
    }

    /** A tank along the keel: titanium skin and end caps, a copper band round the middle; burst ones torn open on top. */
    private JupiterArt tank(int x, int y, int z, double da, double b, double c, boolean burst) {
        double rho = Math.sqrt(b * b + c * c);
        if (rho > TANK_R || Math.abs(da) > TANK_HALF + 0.5) return JupiterArt.NONE;
        if (rho <= TANK_R - 1 && Math.abs(da) <= TANK_HALF - 0.5) return JupiterArt.NONE;
        if (burst && b > 0) {
            double h = JupiterArt.hash(this.seed, x, y, z, 1);
            if (h < 0.3 + 0.2 * b) return JupiterArt.NONE;
            if (h < 0.75) return JupiterArt.SCORCH;
        }
        return Math.abs(da) < 0.5 ? JupiterArt.BAND : JupiterArt.TITANIUM;
    }

    /** The bridge: dark floor and edges, casing walls, a band of windows (some broken), an open hatch, a mast on the roof; a neck back to the tanks. */
    private JupiterArt bridge(int x, int y, int z, double a, double b, double c) {
        if (a < BRIDGE) { // the neck
            return Math.abs(c) <= 1.5 && b > -3 && b <= 1 ? JupiterArt.HULL : JupiterArt.NONE;
        }
        if (Math.abs(c) <= 0.6 && b > 3 && b <= 6 && Math.abs(a - 15) <= 0.6) return JupiterArt.POST;
        double cw = 3.5 - Math.max(0, a - (BOW - 2)), top = 3.5 - Math.max(0, a - (BOW - 1));
        if (Math.abs(c) > cw || b < -2.5 || b > top) return JupiterArt.NONE;
        boolean inside = Math.abs(c) <= cw - 1 && b > -1.5 && b <= top - 1 && a < BOW - 0.5;
        if (inside) return JupiterArt.AIR;
        if (c > 2 && a > 13.5 && a < 15.5 && b > -1.5 && b < 0.5) return JupiterArt.AIR; // the hatch, hanging open
        if (b < -1.5) return JupiterArt.FRAME;
        if (b > 0.5 && b < 1.5 && Math.abs(c) < cw - 0.6 + (a > BOW - 3 ? 1 : 0)) {
            return JupiterArt.hash(this.seed, x, y, z, 2) < 0.35 ? JupiterArt.AIR : JupiterArt.GLASS;
        }
        return b > top - 1 && Math.abs(c) > cw - 1 ? JupiterArt.FRAME : JupiterArt.HULL; // casing like the engine block, set off from the tanks
    }

    /** Engine block: casing with dark edges, torn open at the back, the stumps of two engines, soot. */
    private JupiterArt stern(int x, int y, int z, double a, double b, double c) {
        double h = JupiterArt.hash(this.seed, x, y, z, 3);
        if (a < STERN) { // the engine stumps behind it, ragged
            for (int s = -1; s <= 1; s += 2) {
                double d = Math.hypot(b, c - 2 * s);
                if (d <= 1.4 && a > STERN - 2.5 + h * 1.5) return d > 0.7 ? JupiterArt.SCORCH : JupiterArt.BAND;
            }
            return JupiterArt.NONE;
        }
        if (Math.abs(b) > 3.5 || Math.abs(c) > 3.5) return JupiterArt.NONE;
        boolean shell = Math.abs(b) > 2.5 || Math.abs(c) > 2.5 || a < STERN + 1 || a > STERN + 5.5;
        if (!shell) return JupiterArt.AIR;
        if (a < STERN + 1 && Math.hypot(b, c) < 2.6 + h) return JupiterArt.AIR; // the back torn open
        if (a < STERN + 2 && h < 0.5) return JupiterArt.SCORCH;
        return Math.abs(b) > 2.5 && Math.abs(c) > 2.5 ? JupiterArt.FRAME : JupiterArt.HULL;
    }
}
