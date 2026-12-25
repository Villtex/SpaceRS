package de.spacers.world;

/**
 * Plan of the buoy for the probe Cassini (docs/planeten/saturn-sechseck.md, Teil 13zv), pure: from a small balloon hangs a copy of her, a great
 * white dish on a tapering body in gold foil, the long boom out to one side; under her a pier to land at, with a plaque and a chest.
 */
final class CassiniLayout {
    static final int REACH = 15, DOWN = 3, UP = 34;
    /** Where she burned up on 15 September 2017: 9° north, 53° west (the middle of a chunk). */
    static final int X = -19_832, Z = -3_512;
    /** The balloon: middle and radius. */
    private static final int AIR_Y = 27;
    private static final double AIR_R = 6.2;

    private CassiniLayout() {}

    static JupiterArt block(int u, int y, int w) {
        double r = Math.hypot(u, w);
        // the pier: a round deck on a dark rim, a yellow edge where ships land
        if (y == -1 && r < 7.5) return r > 6.5 ? JupiterArt.FRAME : JupiterArt.DECK;
        if (y == -1 && Math.abs(w) <= 4 && u > 0 && u <= REACH) return u == REACH || Math.abs(w) == 4 ? JupiterArt.ACCENT : JupiterArt.DECK;
        if (y == -2 && r < 5.5) return JupiterArt.FRAME;
        if (y == -3 && r < 2.5) return JupiterArt.FRAME;
        if (y == 0 && u == -5 && w == 0) return JupiterArt.PLAQUE;
        if (y == 0 && u == -4 && w == 3) return JupiterArt.CHEST;
        if (y == 0 && u == -4 && w == -3) return JupiterArt.LANTERN_UP;
        // she stands on a post: engine, body in foil, the dish looking up
        if (r < 0.5 && y >= 0 && y < 4) return JupiterArt.POST;
        if (y == 4 && r < 1.2) return JupiterArt.SCORCH;
        if (y >= 5 && y <= 11 && r < (y < 7 ? 1.5 : y < 10 ? 2.3 : 1.5)) return y == 7 ? JupiterArt.FRAME : JupiterArt.FOIL;
        if (y == 9 && w == 0 && u < -1 && u >= -13) return JupiterArt.BOOM; // the magnetometer's boom
        if (y == 8 && u == 0 && Math.abs(w) > 2 && Math.abs(w) <= 5) return Math.abs(w) == 5 ? JupiterArt.SOCKET : JupiterArt.FOIL; // cameras on one side, the plasma instruments on the other
        if (r < 5.6 && y >= 12 + Math.floor(r * r / 10) && y <= 12 + Math.floor((r + 0.9) * (r + 0.9) / 10)) return JupiterArt.DOME;
        if (r < 0.5 && (y == 13 || y == 14)) return JupiterArt.POST;
        if (r < 1.1 && y == 15) return JupiterArt.DOME;
        // the balloon on four chains, white with two orange gores
        double far = Math.sqrt(r * r + (y - AIR_Y) * (double) (y - AIR_Y));
        if (far < AIR_R && far > AIR_R - 1.3) return Math.abs(u) <= 1 || Math.abs(w) <= 1 ? JupiterArt.CHUTE_ORANGE : JupiterArt.CHUTE_WHITE;
        if (Math.abs(u) == 4 && Math.abs(w) == 4 && y >= 0 && y < AIR_Y - 2) return JupiterArt.CHAIN;
        return JupiterArt.NONE;
    }
}
