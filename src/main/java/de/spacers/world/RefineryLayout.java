package de.spacers.world;

import java.util.Random;

import de.spacers.world.JupiterArt.Plan;

/**
 * Plan of the abandoned gas refinery in the eye of the Great Red Spot (docs/planeten/jupiter-bauwerke.md, Teil 13y2),
 * pure. One huge envelope of hot hydrogen, open at the bottom (white and orange gores, load tapes, soot round the mouth),
 * the burner on a grate under its mouth (the one light, a barrel for its helium-3 beside it, {@code ship/RefineryBurnerBlock}), reached by a ladder up the gas
 * riser from the deck. The deck hangs from the envelope on chains: a row of tanks (one burst) under a header pipe,
 * two compressors, an airtight control house with an airlock at the back, the docking pad with a yellow rim at the front,
 * and four booms with gas scoops reaching down and out (one broken off). Frame: u towards the dock, y up from the deck
 * (deck blocks at -1), w across.
 */
public final class RefineryLayout implements Plan {
    public static final int REACH = 31, DOWN = 15, UP = 57;
    /** Envelope: mouth at MOUTH (radius MOUTH_R), widest at EQ (radius R), round top up to EQ + R. */
    static final int MOUTH = 20, EQ = 34, R = 22, GORES = 16;
    static final double MOUTH_R = 6;
    /** Deck |u| ≤ HALF_U, |w| ≤ HALF_W, corners cut at |u| + |w| ≤ CUT; the dock from HALF_U out to DOCK, |w| ≤ DOCK_W. */
    static final int HALF_U = 17, HALF_W = 12, CUT = 25, DOCK = 30, DOCK_W = 6;
    /** Burner platform (grate) at PLATFORM, the burner on it; the riser and the ladder from the deck up to it. */
    static final int PLATFORM = 15, TANK_W = -9, TANK_TOP = 6, HEADER = 8;
    static final int[] TANK_U = { -6, 0, 6, 12 };
    /** Control house: u from HOUSE_BACK to HOUSE_FRONT (outer door), |w| ≤ HOUSE_W, roof at HOUSE_ROOF. */
    static final int HOUSE_BACK = -17, HOUSE_FRONT = -11, HOUSE_W = 4, HOUSE_ROOF = 3;
    static final double[][] BOOM_ROOT = { { -8, -2, 12 }, { 8, -2, 12 }, { -8, -2, -12 }, { 8, -2, -12 } };

    public final long seed;
    /** The burst tank (index in TANK_U) and the boom broken off (index in BOOM_ROOT). */
    public final int burst, broken;
    private final double[][] cableFoot, cableHead, boomEnd = new double[4][];

    public RefineryLayout(long seed) {
        this.seed = seed;
        Random r = new Random(seed * 0x9E3779B97F4A7C15L + 71);
        this.burst = r.nextInt(TANK_U.length);
        this.broken = r.nextInt(BOOM_ROOT.length);
        for (int k = 0; k < 4; k++) {
            double[] root = BOOM_ROOT[k];
            this.boomEnd[k] = new double[] { root[0], -12, Math.signum(root[2]) * 21 };
        }
        // chains from the envelope down to the deck corners, its sides and the dock's far corners
        double[][] feet = { { 15, 0.5, 10 }, { 15, 0.5, -10 }, { -15, 0.5, 10 }, { -15, 0.5, -10 }, { 3, 0.5, 11 }, { 3, 0.5, -11 },
                { 29, 0.5, 5 }, { 29, 0.5, -5 } };
        this.cableFoot = feet;
        this.cableHead = new double[feet.length][];
        for (int k = 0; k < feet.length; k++) {
            double y = k < 6 ? 24 : 30, rho = radius(y) - 0.5, a = Math.atan2(feet[k][2], feet[k][0]);
            this.cableHead[k] = new double[] { rho * Math.cos(a), y, rho * Math.sin(a) };
        }
    }

    /** Radius of the envelope at height y: a widening throat from the mouth to the equator, a half sphere above. */
    static double radius(double y) {
        if (y < MOUTH) return MOUTH_R; // the open mouth continues down, so the envelope has no floor
        if (y <= EQ) return MOUTH_R + (R - MOUTH_R) * Math.sin(Math.PI / 2 * (y - MOUTH) / (EQ - MOUTH));
        double h = y - EQ;
        return h >= R ? -1 : Math.sqrt(R * R - h * h);
    }

    static boolean inside(int u, int y, int w) {
        return Math.sqrt(u * u + w * w) < radius(y + 0.5);
    }

    @Override
    public JupiterArt block(int u, int y, int w) {
        if (y >= MOUTH) return this.envelope(u, y, w);
        JupiterArt a = this.burner(u, y, w);
        if (a != JupiterArt.NONE) return a;
        a = this.house(u, y, w);
        if (a != JupiterArt.NONE) return a;
        a = this.deck(u, y, w);
        if (a != JupiterArt.NONE) return a;
        a = this.plant(u, y, w);
        if (a != JupiterArt.NONE) return a;
        for (int k = 0; k < this.cableFoot.length; k++) {
            if (JupiterArt.segment(u, y + 0.5, w, this.cableFoot[k], this.cableHead[k]) <= 0.5) return JupiterArt.CHAIN;
        }
        if (y < -1) return this.booms(u, y, w);
        return JupiterArt.NONE;
    }

    /** One-block shell of the envelope: gores in white and orange, load tapes on every other seam and round the equator, soot near the mouth. */
    private JupiterArt envelope(int u, int y, int w) {
        if (!inside(u, y, w)) return JupiterArt.NONE;
        if (inside(u + 1, y, w) && inside(u - 1, y, w) && inside(u, y, w + 1) && inside(u, y, w - 1) && inside(u, y + 1, w) && inside(u, y - 1, w)) {
            return JupiterArt.NONE; // inside the envelope: the hot gas
        }
        if (y <= MOUTH + 1 && Math.sqrt(u * u + w * w) < MOUTH_R + 1.5) return JupiterArt.FRAME; // the mouth hoop
        if (y < MOUTH + 5 && JupiterArt.hash(this.seed, u, y, w, 1) < 0.5 - 0.1 * (y - MOUTH)) return JupiterArt.SCORCH;
        if (y == EQ) return JupiterArt.SEAM;
        double turn = (Math.atan2(w, u) / (2 * Math.PI) + 1) * GORES, rho = Math.sqrt(u * u + w * w);
        double off = turn - 2 * Math.round(turn / 2); // to the nearest even seam, in gores
        if (Math.abs(off) * 2 * Math.PI * rho / GORES < 0.55) return JupiterArt.SEAM;
        return (int) Math.floor(turn) % 2 == 0 ? JupiterArt.DOME : JupiterArt.ORANGE;
    }

    /** Under the mouth: the grate with the burner, magma and dead campfires, its chains, the riser and ladder down to the deck. */
    private JupiterArt burner(int u, int y, int w) {
        double rho = Math.sqrt(u * u + w * w);
        if (y == PLATFORM && rho <= 4.5) return u == 1 && w == 0 ? JupiterArt.LADDER : rho > 3.6 ? JupiterArt.FRAME : JupiterArt.GRATE;
        if (y == PLATFORM + 1 && Math.abs(u) <= 1 && Math.abs(w) <= 1) {
            if (u == 0 && w == 0) return JupiterArt.BURNER;
            if (u != 0 && w != 0) return JupiterArt.CAMPFIRE;
            return u == 1 ? JupiterArt.NONE : u == -1 ? JupiterArt.BARREL : JupiterArt.MELT; // the ladder comes up at +u; helium-3 goes into the barrel
        }
        if (y >= 0 && y < PLATFORM) {
            if (u == 0 && w == 0) return JupiterArt.TUBE;
            if (u == 1 && w == 0) return JupiterArt.LADDER;
        }
        if (y > PLATFORM && y < MOUTH) {
            for (int k = 0; k < 4; k++) {
                double a = Math.PI / 4 + k * Math.PI / 2, c = Math.cos(a), s = Math.sin(a);
                if (JupiterArt.segment(u, y + 0.5, w, new double[] { 4 * c, PLATFORM + 0.5, 4 * s }, new double[] { 6.5 * c, MOUTH, 6.5 * s }) <= 0.5) return JupiterArt.CHAIN;
            }
        }
        return JupiterArt.NONE;
    }

    /** The airtight control house at the back: airlock (outer door, one cell, inner door), chest, desk, oxygen generator, roof vent and antenna. */
    private JupiterArt house(int u, int y, int w) {
        int b = Math.abs(w);
        if (u < HOUSE_BACK || u > HOUSE_FRONT || b > HOUSE_W || y < 0 || y > HOUSE_ROOF + 3) return JupiterArt.NONE;
        if (y > HOUSE_ROOF) {
            if (u == -15 && w == 2) return y == HOUSE_ROOF + 3 ? JupiterArt.ROD_UP : JupiterArt.POST;
            if (y == HOUSE_ROOF + 1 && u >= -13 && u <= -12 && w >= -3 && w <= -2) return JupiterArt.SLAB;
            return JupiterArt.NONE;
        }
        boolean wall = u == HOUSE_BACK || u == HOUSE_FRONT || b == HOUSE_W;
        if (y == HOUSE_ROOF) return wall ? JupiterArt.FRAME : JupiterArt.HULL;
        if (w == 0 && (u == HOUSE_FRONT || u == HOUSE_FRONT - 2)) return y == 0 ? JupiterArt.DOOR_LOWER : y == 1 ? JupiterArt.DOOR_UPPER : JupiterArt.FRAME;
        if (u == HOUSE_FRONT - 1 && w == 0) return y == 2 ? JupiterArt.FRAME : JupiterArt.AIR; // the airlock
        if ((u == HOUSE_FRONT - 1 || u == HOUSE_FRONT - 2) && b == 1) return JupiterArt.TITANIUM; // its walls
        if (wall) {
            boolean corner = (u == HOUSE_BACK || u == HOUSE_FRONT) && b == HOUSE_W;
            if (u == HOUSE_FRONT && b == 1) return JupiterArt.ACCENT;
            if (corner || y == 0) return JupiterArt.FRAME;
            return y == 1 ? JupiterArt.GLASS : JupiterArt.TITANIUM;
        }
        if (y == 0 && u == HOUSE_BACK + 1) {
            if (w == -3) return JupiterArt.CHEST;
            if (w == 0) return JupiterArt.DESK;
            if (w == 3) return JupiterArt.GENERATOR;
            if (w == 2) return JupiterArt.BARREL;
        }
        if (y == 0 && u >= HOUSE_BACK + 2 && u <= HOUSE_FRONT - 3 && b <= 1) return JupiterArt.CARPET;
        return JupiterArt.AIR;
    }

    /** Deck with a dark rim and railing, beams below, the docking pad out front with its yellow rim and struts. */
    private JupiterArt deck(int u, int y, int w) {
        int a = Math.abs(u), b = Math.abs(w);
        boolean main = a <= HALF_U && b <= HALF_W && a + b <= CUT, dock = u > HALF_U && u <= DOCK && b <= DOCK_W;
        if (y == -1) {
            if (dock) return u == DOCK || b == DOCK_W ? JupiterArt.ACCENT : JupiterArt.DECK;
            if (!main) return JupiterArt.NONE;
            boolean rim = a == HALF_U || b == HALF_W || a + b == CUT;
            return rim && !(u == HALF_U && b < DOCK_W) ? JupiterArt.FRAME : JupiterArt.DECK;
        }
        if (y == 0 && main && (a == HALF_U || b == HALF_W || a + b == CUT) && !(u == HALF_U && b <= DOCK_W)) return JupiterArt.BARS;
        if (y == -2 && (main && a < HALF_U && (w == -8 || w == 0 || w == 8) || (dock || u == HALF_U) && b == DOCK_W - 1)) return JupiterArt.FRAME;
        return JupiterArt.NONE;
    }

    /** Tanks under the header pipe (one burst), compressors, their pipes, the pump at the dock, barrels. */
    private JupiterArt plant(int u, int y, int w) {
        if (y < 0 || y > HEADER) return JupiterArt.NONE;
        for (int k = 0; k < TANK_U.length; k++) {
            int du = u - TANK_U[k], dw = w - TANK_W;
            double rho = Math.sqrt(du * du + dw * dw);
            if (rho > 2.5 || y > TANK_TOP + 1) continue;
            boolean shell = y == TANK_TOP + 1 ? rho <= 1.5 : y == 0 || rho > 1.5;
            if (!shell) return JupiterArt.NONE;
            if (k == this.burst && y >= 3) {
                double h = JupiterArt.hash(this.seed, u, y, w, 2);
                if (h < 0.15 * (y - 2) || dw > 0 && y >= 3 + Math.abs(du)) return JupiterArt.NONE; // torn open towards the deck
                if (h < 0.15 * (y - 2) + 0.35) return JupiterArt.SCORCH;
            }
            return y == 3 ? JupiterArt.BAND : JupiterArt.TITANIUM;
        }
        // header over the tank tops, with drops into each, on to the pump at the dock
        if (y == HEADER && w == TANK_W && u >= TANK_U[0] && u <= 15) return JupiterArt.TUBE;
        if (u == 15 && w == TANK_W) return y == 0 ? JupiterArt.PUMP : JupiterArt.TUBE;
        // compressors: casing boxes on dark corners with a slab lid, a pipe up and across to the header
        for (int cu : new int[] { -4, 2 }) {
            int du = Math.abs(u - cu), dw = Math.abs(w - 9);
            if (du <= 1 && dw <= 1 && y <= 3) return y == 3 ? JupiterArt.SLAB : du == 1 && dw == 1 ? JupiterArt.FRAME : y == 1 && dw == 1 ? JupiterArt.BARS : JupiterArt.HULL;
            if (u == cu && (w == 9 && y > 3 || y == HEADER && w > TANK_W && w < 9)) return JupiterArt.TUBE;
        }
        // barrels by the burst tank and on the pad's edge
        if (y == 0) {
            int bu = TANK_U[this.burst];
            if (w == -6 && (u == bu - 3 || u == bu - 2) || u == 16 && (w == -5 || w == 5) || u == -9 && w == 10) return JupiterArt.BARREL;
        }
        return JupiterArt.NONE;
    }

    /** Four booms reaching down and out, each with a block of gas scoops at its end; one broken off half way. */
    private JupiterArt booms(int u, int y, int w) {
        for (int k = 0; k < 4; k++) {
            double[] root = BOOM_ROOT[k], end = this.boomEnd[k];
            if (k == this.broken) {
                double[] half = { root[0], (root[1] + end[1]) / 2, (root[2] + end[2]) / 2 };
                if (JupiterArt.segment(u, y + 0.5, w, root, half) <= 0.6) return JupiterArt.hash(this.seed, u, y, w, 3) < 0.3 ? JupiterArt.SCORCH : JupiterArt.FRAME;
                continue;
            }
            if (Math.abs(u - end[0]) <= 1 && Math.abs(w - end[2]) <= 1 && y >= end[1] - 1 && y <= end[1]) return JupiterArt.SCOOP;
            if (JupiterArt.segment(u, y + 0.5, w, root, end) <= 0.6) return JupiterArt.FRAME;
        }
        return JupiterArt.NONE;
    }
}
