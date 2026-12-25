package de.spacers.world;

/**
 * Plan of the crushed diving ship on Uranus' core (docs/planeten/uranus-bauwerke.md, Teil 13zz2), pure: 38 blocks of titanium, its bow stuck in the black
 * ice, its stern up in the dark, squeezed to a third in the middle like a tin. There the frames and the keel have kept their size and stand
 * out round the hull like a cage. One window is missing, from there all the creases run out over the hull; through it one gets in, and stooping
 * through the narrow part to the stern. +u is the bow, the missing window looks to +w, y 0 is the first block over the ice.
 */
final class DiverLayout {
    static final int REACH = 24, DOWN = 9, UP = 18;
    static final int BOW = 19, STERN = -19;
    /** The missing window (this u and the next), and where the hull is narrowest. */
    static final int WINDOW = 8, WAIST = -3;
    private static final double WIDE = 4.7, SLOPE = 0.22, MIDDLE = 3.6;
    /** Creases that run out from the missing window. */
    private static final int CREASES = 9;

    private DiverLayout() {}

    /** Height of the ship's middle line at u. */
    static double middle(double u) {
        return MIDDLE - SLOPE * u;
    }

    /** Half the ship's thickness at u; without the dents. */
    static double radius(double u) {
        if (u > BOW || u < STERN) return 0;
        double r = WIDE - 2.85 * Math.exp(-(u - WAIST) * (u - WAIST) / 20.0);
        if (u > 9) r *= Math.sqrt(Math.max(0, 1 - (u - 9) * (u - 9) / 106));
        if (u < -13) r *= 1 - 0.0117 * (u + 13) * (u + 13);
        return r;
    }

    /** Floor and ceiling one walks between at u, in half blocks. */
    static double floor(double u) {
        return Math.rint(2 * (middle(u) - Math.clamp(0.62 * radius(u), 1.0, 2.4))) / 2;
    }

    static double ceiling(double u) {
        return Math.rint(2 * (middle(u) + Math.clamp(0.62 * radius(u), 1.0, 3.4))) / 2;
    }

    /** How deep the hull is creased here, 0 to 1: lines that fan out from the missing window, {@code around} blocks from it round the hull. */
    private static double crease(double u, double around) {
        double du = u - WINDOW - 0.5, far = Math.hypot(du, around), ray = (Math.atan2(around, du) + 0.05 * Math.sin(far / 3)) / (2 * Math.PI) * CREASES + 0.5;
        double off = Math.abs(ray - Math.rint(ray)) * 2 * Math.PI / CREASES * far;
        return far > 2 && far < 30 ? Math.max(0, 1 - off / 1.1) : 0;
    }

    /** Whether the ship's way in for a player leads through here: a passage one block wide where the hull is too narrow for more. */
    private static boolean way(int u, int y, int w) {
        return u > STERN + 2 && u < 16 && w == 0 && y + 1 > floor(u) && y < ceiling(u);
    }

    static JupiterArt block(int u, int y, int w) {
        double dy = y + 0.5 - middle(u), r = Math.hypot(dy, w), full = radius(u), angle = Math.atan2(dy, w);
        if (full > 0) {
            double fold = crease(u, angle * Math.max(2, full)), hull = full - (full > 3 ? 0.6 : 0.2) * fold;
            if (w > 2 && r <= full + 0.3 && (u == WINDOW || u == WINDOW + 1) && pane(dy)) return JupiterArt.AIR;
            if (r <= hull) {
                boolean bulkhead = u <= STERN + 1, shell = r > hull - 1.05 || bulkhead;
                if (!shell || way(u, y, w) && !bulkhead) return inside(u, y, w, full);
                if (Math.abs(w) > 2 && u > 3 && u < 15 && Math.floorMod(u - WINDOW, 4) < 2) {
                    if (pane(dy)) return JupiterArt.LENS;
                    if (pane(dy + 1) || pane(dy - 1)) return JupiterArt.FRAME;
                }
                if (u > 15 && dy > -0.8) return JupiterArt.LENS; // the pilot's window
                return fold > 0.45 ? JupiterArt.CREASE : u == 15 || u == -9 || u == -15 ? JupiterArt.BAND : JupiterArt.TITANIUM;
            }
        }
        // the cage round the waist: frames, the keel under it, a stringer above that has snapped
        if (Math.abs(u - WAIST) <= 7) {
            double was = WIDE + 0.1;
            boolean frame = u == WAIST - 5 || u == WAIST - 1 || u == WAIST + 3;
            if (frame && Math.abs(r - was) < 0.55 && !(u == WAIST - 1 && angle > 0.4 && angle < 1.5) && !(u == WAIST + 3 && angle > 2.2 && angle < 2.8)) return JupiterArt.FRAME;
            if (w == 0 && (Math.abs(dy + was) < 0.6 || Math.abs(dy - was) < 0.6 && u != WAIST + 1 && u != WAIST)) return JupiterArt.FRAME;
        }
        return stern(u, w, dy, r);
    }

    private static boolean pane(double dy) {
        return dy > -2 && dy < 0.5;
    }

    /** Rudders and the nozzle of its engine. */
    private static JupiterArt stern(int u, int w, double dy, double r) {
        if (u < STERN && u >= STERN - 3) return r < 2.1 + 0.35 * (STERN - u) && r > 1.1 + 0.35 * (STERN - u) ? JupiterArt.FRAME : JupiterArt.NONE;
        if (u >= STERN && u <= STERN + 6) {
            double reach = 7.2 - 0.55 * (u - STERN);
            if ((w == 0 || Math.abs(dy) < 0.5) && r < reach && r > radius(u) - 0.6) return r > reach - 1.1 ? JupiterArt.ACCENT : JupiterArt.TITANIUM;
        }
        return JupiterArt.NONE;
    }

    private static JupiterArt inside(int u, int y, int w, double full) {
        double low = floor(u), high = ceiling(u);
        if (full < 3 && w != 0) return JupiterArt.TITANIUM;
        if (y + 1 <= low) return JupiterArt.FRAME;
        if (y == Math.floor(low)) {
            JupiterArt stands = furniture(u, w);
            if (stands != JupiterArt.AIR) return stands;
        }
        if (y < low) return JupiterArt.DECK_LOW;
        if (full >= 3 && !(w == 0 && y >= high)) return JupiterArt.AIR;
        return y + 1 <= high || full >= 3 ? JupiterArt.AIR : y < high ? JupiterArt.DECK_HIGH : JupiterArt.TITANIUM;
    }

    /** What stands on the floor (sunk by half a block where that is a slab). */
    private static JupiterArt furniture(int u, int w) {
        if (u == 13 && w == 0) return JupiterArt.PLAQUE;
        if (u == 6 && w == -2) return JupiterArt.CHEST;
        if (u == 10 && w == -3) return JupiterArt.LANTERN_UP; // the one light
        if (u == 4 && w == -2 || u == 5 && w == 2) return JupiterArt.BARREL;
        if (u == -15 && w == 0) return JupiterArt.CHEST_SUPPLIES;
        if (u == -13 && Math.abs(w) == 2 || u == -12 && w == -2 || u == -11 && w == 2) return JupiterArt.BARREL;
        return JupiterArt.AIR;
    }
}
