package de.spacers.world;

import java.util.Random;

/**
 * Plan of the abandoned cloud station on Venus (docs/planeten/venus-bauwerke.md, Teil 13t), pure arithmetic. Local frame:
 * u along the deck, w across, y up from the deck plane (deck blocks at y = 0). Quadrants: lab tube (the ice station's
 * module, {@link IceStationLayout#module}) at -u -w, stores and acid collectors at -u +w, landing pad at +u -w, the burst
 * balloon over +u +w, whose deck corner has sagged. Three intact balloons, solar wings to both sides, an anchor chain from
 * {@link #ANCHOR_U}/{@link #ANCHOR_W} to the ground (the piece writes the chain, it needs the ground height).
 */
public final class CloudStationLayout {
    public enum Art {
        NONE, AIR,
        // the lab tube's kinds, by the same names as IceStationLayout.Kind
        HULL, FLOOR, GLASS, BARS, SOLAR, CARPET, FRAME, ACCENT, POST, SLAB, BARREL, SLAB_TOP, STAIR_UPPER, STAIR_LOWER,
        DOOR_LOWER, DOOR_UPPER, BUTTON_NEG, BUTTON_POS, BED_FOOT, BED_HEAD, GENERATOR, DESK, LANTERN, CHEST_SUPPLIES,
        // the station's own
        DECK, PAD, RIM, SKIN, BELT, CLOTH, LIMP, CHAIN, CAULDRON, HOPPER, WINCH
    }

    /** Everything lies within this many blocks (horizontally) of the deck centre. */
    public static final int REACH = 22;
    /** Lowest and highest cell relative to the deck plane (the anchor chain below is extra). */
    public static final int DOWN = 16, UP = 28;
    /** Deck: |u| ≤ HALF_U, |w| ≤ HALF_W, corners cut at |u| + |w| ≤ CUT. Lab tube centre line at w = LAB_W. */
    static final int HALF_U = 16, HALF_W = 9, CUT = 22, LAB_W = -5;
    /** Where the anchor chain leaves the deck. */
    public static final int ANCHOR_U = -14, ANCHOR_W = 6;
    /** Intact balloons {u, w, y, radius}; the burst one. */
    static final double[][] BALLOONS = { { -9, -6, 17, 6.5 }, { -8, 7, 16, 6 }, { 4, 0, 23, 5 } };
    static final double[] BURST = { 10, 6, 14, 6 };

    public final long seed;
    /** How far the burst corner has sagged per block from the crease. */
    final double sag;
    private final IceStationLayout lab;

    public CloudStationLayout(long seed) {
        this.seed = seed;
        Random r = new Random(seed * 0x9E3779B97F4A7C15L + 41);
        this.sag = 0.15 + r.nextDouble() * 0.12;
        this.lab = new IceStationLayout(seed, 0, 0);
    }

    /** The block at local (u, y, w); NONE leaves the sky as it is. */
    public Art block(int u, int y, int w) {
        Art a = lab(u, y, w);
        if (a != Art.NONE) return a;
        a = this.lower(u, y, w);
        if (a != Art.NONE) return a;
        a = wing(u, y, w);
        if (a != Art.NONE) return a;
        a = this.burst(u, y, w);
        if (a != Art.NONE) return a;
        return this.balloons(u, y, w);
    }

    static boolean deck(int u, int w) {
        return Math.abs(u) <= HALF_U && Math.abs(w) <= HALF_W && Math.abs(u) + Math.abs(w) <= CUT;
    }

    static boolean pad(int u, int w) {
        return u >= 4 && u <= 13 && w >= -9 && w <= -1;
    }

    /** How far the deck at (u, w) has dropped (0 or negative): the quadrant under the burst balloon. */
    int drop(int u, int w) {
        return u > 2 && w > 2 ? -(int) Math.round((u - 2 + w - 2) * this.sag) : 0;
    }

    /** The lab tube: the ice station's module turned so its airlock faces the deck centre (+u). */
    private Art lab(int u, int y, int w) {
        if (u < -15 || u > -2 || Math.abs(w - LAB_W) > 4) return Art.NONE;
        return Art.valueOf(this.lab.module(12 - u, y - 1, w - LAB_W).name());
    }

    /** Deck, railings, keel, landing pad, collectors and stores; dropped with the sagging corner. */
    private Art lower(int u, int y, int w) {
        return this.deckPart(u, y - this.drop(u, w), w);
    }

    private Art deckPart(int u, int y, int w) {
        if (!deck(u, w)) return Art.NONE;
        boolean edge = !deck(u + 1, w) || !deck(u - 1, w) || !deck(u, w + 1) || !deck(u, w - 1);
        boolean anchor = u == ANCHOR_U && w == ANCHOR_W;
        if (y == 0) {
            if (anchor) return Art.CHAIN;
            if (pad(u, w)) return u == 4 || u == 13 || w == -9 || w == -1 ? Art.RIM : Art.PAD;
            if (edge) return Art.FRAME;
            if (this.drop(u, w) < 0 && this.hash(u, 0, w, 1) < 0.12) return Art.NONE; // plates torn out where it sagged
            return Art.DECK;
        }
        if (y == 1) {
            if (anchor) return Art.WINCH;
            if (edge && !pad(u, w) && !(u >= -3 && u <= 1) && this.hash(u, 1, w, 2) > 0.25) return Art.BARS;
            if (w == 8 && (u == -12 || u == -9 || u == -6)) return Art.CAULDRON;
            // limp skin of the burst balloon lying on the deck
            double bu = u - BURST[0], bw = w - BURST[1];
            if (bu * bu + bw * bw < 14 && this.hash(u, 1, w, 3) < 0.6 && this.deckPart(u, 0, w) != Art.NONE) return Art.LIMP;
        }
        if (w == 8 && y == 2 && (u == -12 || u == -9 || u == -6)) return Art.HOPPER; // funnels over the acid kettles
        // stores by the lab porch, some stacked
        if (u >= -4 && u <= -2 && w >= 3 && w <= 5 && this.hash(u, 0, w, 4) < 0.6 && (y == 1 || y == 2 && this.hash(u, 0, w, 5) < 0.4)) return Art.BARREL;
        // keel under the deck
        if (y == -1 && !edge && (w == 0 || u % 8 == 0)) return Art.FRAME;
        if (y == -2 && w == 0 && u % 8 == 0) return Art.POST;
        return Art.NONE;
    }

    /** Solar wings to both sides: a spar with a grid of top slabs carrying real solar panels; the burst side is broken short. */
    private Art wing(int u, int y, int w) {
        int a = Math.abs(w), end = w > 0 ? 14 + (int) (this.hash(u, 0, 0, 6) * 3) : 18;
        if (u < -3 || u > 1 || a <= HALF_W || a > end) return Art.NONE;
        if (y == 0) return u == -1 ? Art.FRAME : this.hash(u, 0, w, 7) < 0.08 ? Art.NONE : Art.SLAB_TOP;
        if (y == 1 && u != -1 && this.hash(u, 0, w, 7) >= 0.08) return this.hash(u, 1, w, 8) < 0.15 ? Art.NONE : Art.SOLAR;
        return Art.NONE;
    }

    /** Intact balloons: white shells with grey belts, held by chain straps from whatever stands below them. */
    private Art balloons(int u, int y, int w) {
        for (double[] b : BALLOONS) {
            double du = u - b[0], dy = y - b[2], dw = w - b[1], d = Math.sqrt(du * du + dy * dy + dw * dw);
            if (d <= b[3] && d > b[3] - 1.3) return dy == 0 || du == 0 || dw == 0 ? Art.BELT : Art.SKIN;
            if (Math.abs(du) == 3 && Math.abs(dw) == 2 && d > b[3] && y < b[2] && !pad(u, w) && y > this.top(u, w)) return Art.CHAIN;
        }
        return Art.NONE;
    }

    /** The burst balloon: a torn belt ring on two straps, the limp skin hanging from it, over the deck edge to below it. */
    private Art burst(int u, int y, int w) {
        double du = u - BURST[0], dw = w - BURST[1], h = Math.sqrt(du * du + dw * dw);
        int cy = (int) BURST[2];
        if ((u == 4 || u == 16) && w == 6 && y < cy && y > this.top(u, w)) return Art.CHAIN; // the two straps left
        if (h >= BURST[3] - 0.5 && h < BURST[3] + 0.5) {
            if (y == cy) return this.hash(u, 0, w, 9) < 0.75 ? Art.BELT : Art.NONE;
            if (y > cy && y <= cy + 2 && this.hash(u, y, w, 10) < 0.35) return Art.SKIN; // shreds of the upper half
            // torn strips hang only on the side away from the station, with gaps between them
            boolean outer = du * BURST[0] + dw * BURST[1] > 0, strip = this.hash(u, 0, w, 12) < 0.45;
            int len = 2 + (int) (this.hash(u, 0, w, 11) * 16);
            if (outer && strip && y < cy && y >= cy - len && y > this.top(u, w)) return Art.CLOTH;
        }
        return Art.NONE;
    }

    /** Highest lab or deck cell in this column (lower than the deck's underside if there is none). */
    private int top(int u, int w) {
        for (int y = 10; y >= -DOWN; y--) {
            if (lab(u, y, w) != Art.NONE || this.lower(u, y, w) != Art.NONE) return y;
        }
        return -DOWN - 1;
    }

    /** Deterministic noise in [0, 1) per cell. */
    double hash(int x, int y, int z, int salt) {
        long h = this.seed ^ salt * 0x632BE59BD9B4E019L;
        h ^= x * 0x9E3779B97F4A7C15L;
        h = Long.rotateLeft(h, 23) ^ y * 0xC2B2AE3D27D4EB4FL;
        h = Long.rotateLeft(h, 31) ^ z * 0x165667B19E3779F9L;
        h *= 0xFF51AFD7ED558CCDL;
        h ^= h >>> 33;
        return (h >>> 11) * 0x1.0p-53;
    }
}
