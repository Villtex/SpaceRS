package de.spacers.world;

import java.util.Random;

import de.spacers.world.JupiterArt.Plan;

/**
 * Plan of the expedition's lost tanker held aloft in the eye of a polar cyclone (docs/planeten/jupiter-bauwerke.md,
 * Teil 13y2), pure. Along a dark keel girder: three spherical titanium tanks with copper bands in their cradles (one
 * burst open, sometimes one torn away with only its cradle left), the bridge at the bow (window band, some panes
 * broken, an open hatch, the captain's chest, a mast with the one light), the engine block at the stern torn open at
 * the back with the cargo chest inside and the stumps of the two engines. The ship has its own frame (a along the keel
 * towards the bow, b up, c across) and is only pitched, bow up or down, about the cross axis: spheres and straight
 * edges stay clean (turned about three axes every face came out ragged). The piece turns it in 4 directions.
 * Frame of the plan: u forward, y up from the anchor, w across.
 */
public final class TankerWreckLayout implements Plan {
    public static final int REACH = 28, DOWN = 15, UP = 15;
    static final double[] TANK_A = { -10, -0.5, 9 };
    static final double TANK_R = 4.8;
    /** Bridge from BRIDGE to BOW, engine block from STERN to STERN_END, keel girder between. */
    static final double BRIDGE = 14, BOW = 22, STERN = -23, STERN_END = -16;

    public final long seed;
    public final int pitchDeg;
    /** The burst tank; the tank torn away (only its cradle left), or -1. */
    public final int burst, lost;
    private final double cos, sin;
    /** Captain's and cargo chest, the light, as {u, y, w}. */
    public final int[] captain, cargo, light;

    public TankerWreckLayout(long seed) {
        this.seed = seed;
        Random r = new Random(seed * 0x9E3779B97F4A7C15L + 89);
        this.pitchDeg = (r.nextBoolean() ? 1 : -1) * (8 + r.nextInt(9));
        this.burst = r.nextInt(TANK_A.length);
        this.lost = r.nextBoolean() ? -1 : (this.burst + 1 + r.nextInt(TANK_A.length - 1)) % TANK_A.length;
        this.cos = Math.cos(Math.toRadians(this.pitchDeg));
        this.sin = Math.sin(Math.toRadians(this.pitchDeg));
        this.captain = this.cell(BRIDGE + 1.5, -4.5, -2);
        this.cargo = this.cell(STERN + 3, -4.5, 0);
        this.light = this.cell(16, 5, 0);
    }

    /** Ship frame to plan offset {u, y, w}. */
    double[] world(double a, double b, double c) {
        return new double[] { a * this.cos - b * this.sin, a * this.sin + b * this.cos, c };
    }

    /** Plan offset to ship frame {a, b, c}; inverse of {@link #world}. */
    double[] local(double u, double y, double w) {
        return new double[] { u * this.cos + y * this.sin, -u * this.sin + y * this.cos, w };
    }

    private int[] cell(double a, double b, double c) {
        double[] p = this.world(a, b, c);
        return new int[] { (int) Math.floor(p[0] + 0.5), (int) Math.floor(p[1]), (int) Math.floor(p[2] + 0.5) };
    }

    private static boolean at(int[] p, int u, int y, int w) {
        return p[0] == u && p[1] == y && p[2] == w;
    }

    @Override
    public JupiterArt block(int u, int y, int w) {
        if (at(this.captain, u, y, w) || at(this.cargo, u, y, w)) return JupiterArt.CHEST;
        if (at(this.light, u, y, w)) return JupiterArt.LIGHT;
        double[] l = this.local(u, y + 0.5, w);
        double a = l[0], b = l[1], c = l[2];
        if (a >= BRIDGE) return this.bridge(u, y, w, a, b, c);
        if (a < STERN_END) return this.stern(u, y, w, a, b, c);
        for (int k = 0; k < TANK_A.length; k++) {
            double da = a - TANK_A[k], d = Math.sqrt(da * da + b * b + c * c);
            if (k != this.lost && d <= TANK_R) return this.tank(u, y, w, b, d, k == this.burst);
            // the cradle: a saddle from the keel up to the tank's underside
            if (Math.abs(da) < 0.6 && b > -5 && b < -1 && Math.abs(c) <= 3.5 && d > TANK_R - 0.5) return JupiterArt.FRAME;
        }
        if (b > -6.5 && b <= -4 && Math.abs(c) <= 1.5) return JupiterArt.FRAME; // keel girder, 3 × 3
        return JupiterArt.NONE;
    }

    /** A spherical tank: titanium skin, copper band round the middle; a burst one torn open on top with scorched edges. */
    private JupiterArt tank(int u, int y, int w, double b, double d, boolean burst) {
        if (d <= TANK_R - 1) return JupiterArt.NONE;
        if (burst && b > 1) {
            double h = JupiterArt.hash(this.seed, u, y, w, 1);
            if (h < 0.55) return JupiterArt.NONE;
            if (h < 0.8) return JupiterArt.SCORCH;
        }
        return Math.abs(b) < 0.5 ? JupiterArt.BAND : JupiterArt.TITANIUM;
    }

    /** The bridge: dark floor and roof edges, casing walls, a band of windows (some broken), an open hatch, a mast; a tapered nose. */
    private JupiterArt bridge(int u, int y, int w, double a, double b, double c) {
        if (Math.abs(c) < 0.6 && Math.abs(a - 16) < 0.6 && b > 1.5 && b <= 4.5) return JupiterArt.POST;
        double nose = Math.max(0, a - (BOW - 2)), cw = 3.5 - nose, top = 1.5 - nose;
        if (a > BOW || Math.abs(c) > cw || b < -6 || b > top) return JupiterArt.NONE;
        if (Math.abs(c) <= cw - 1 && b > -5 && b <= top - 1 && a > BRIDGE + 1 && a < BOW - 1) return JupiterArt.AIR;
        if (c > 2.5 && a > 16 && a < 17.5 && b > -5 && b <= -3) return JupiterArt.AIR; // the hatch, hanging open
        if (b <= -5) return JupiterArt.FRAME;
        if (b > -1.5 && b <= -0.5) return JupiterArt.hash(this.seed, u, y, w, 2) < 0.3 ? JupiterArt.AIR : JupiterArt.GLASS;
        return b > top - 1 && Math.abs(c) > cw - 1 ? JupiterArt.FRAME : JupiterArt.HULL;
    }

    /** Engine block: casing with dark edges, torn open at the back, soot, the stumps of two engines behind it. */
    private JupiterArt stern(int u, int y, int w, double a, double b, double c) {
        double h = JupiterArt.hash(this.seed, u, y, w, 3);
        if (a < STERN) {
            for (int s = -1; s <= 1; s += 2) {
                double rho = Math.hypot(b + 2, c - 2 * s);
                if (rho <= 1.5 && a > STERN - 3 + 2 * h) return rho > 0.8 ? (h < 0.5 ? JupiterArt.SCORCH : JupiterArt.BAND) : JupiterArt.NONE;
            }
            return JupiterArt.NONE;
        }
        if (b < -6 || b > 2 || Math.abs(c) > 4) return JupiterArt.NONE;
        if (b > -5 && b <= 1 && Math.abs(c) <= 3 && a > STERN + 1 && a < STERN_END - 1) return JupiterArt.AIR;
        if (a <= STERN + 1 && Math.hypot(b + 2, c) < 2.5 + h) return JupiterArt.AIR; // the back torn open
        if (a < STERN + 2.5 && h < 0.4) return JupiterArt.SCORCH;
        return (b <= -5 || b > 1) && Math.abs(c) > 3 ? JupiterArt.FRAME : JupiterArt.HULL;
    }
}
