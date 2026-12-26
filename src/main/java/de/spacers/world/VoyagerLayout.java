package de.spacers.world;

/**
 * Plan of the buoy for the probe Voyager 2 (docs/planeten/neptun-bauwerke.md, Teil 13zz8), pure: under a blue and white balloon hangs a copy of her, looking back at
 * the sun, the great white dish before a ten-sided body, the long lattice boom out to one side, her three little reactors to the other, the cameras behind. Below
 * her a pier to land at, with her golden record as large as a door, a plaque and a chest.
 */
final class VoyagerLayout {
    static final int REACH = 30, DOWN = 3, UP = 48, LEVEL = 880;
    /** Close to the north pole, which she passed over on 25 August 1989: 86° north (the middle of a chunk). */
    static final int X = 3_208, Z = -24_952;
    /** Height of her axis, and the balloon's middle and radius. */
    private static final int AXIS = 14, AIR_Y = 37;
    private static final double AIR_R = 9.3, DISH = 7.4;

    private VoyagerLayout() {}

    static JupiterArt block(int u, int y, int w) {
        JupiterArt a = pier(u, y, w);
        if (a == JupiterArt.NONE) a = probe(u, y - AXIS, w);
        if (a != JupiterArt.NONE) return a;
        if (Math.abs(u) == 5 && Math.abs(w) == 5 && y >= 0 && y < AIR_Y - 5) return JupiterArt.CHAIN;
        // the balloon, drawn out to a point below
        double dy = y - AIR_Y, r = Math.hypot(u, w), k = dy < 0 ? 1.35 : 1, far = Math.sqrt(r * r + dy * dy / (k * k));
        if (far > AIR_R || far < AIR_R - 1.4) return JupiterArt.NONE;
        if (r < 1.5) return JupiterArt.FRAME;
        return Math.floorMod((int) Math.floor((Math.atan2(w, u) / Math.PI + 1) * 6), 2) == 0 ? JupiterArt.CHUTE_BLUE : JupiterArt.CHUTE_WHITE;
    }

    /** A long deck, pointed at the end where ships come in; the record stands at the other. */
    private static JupiterArt pier(int u, int y, int w) {
        int half = u > 14 ? 20 - u : 6;
        boolean deck = u >= -8 && u <= 19 && Math.abs(w) <= half;
        if (y == -1 && deck) return Math.abs(w) == half || u == -8 ? JupiterArt.FRAME : u > 13 && Math.abs(w) == half - 1 ? JupiterArt.ACCENT : JupiterArt.DECK;
        if (y == -2 && u >= -7 && u <= 16 && (Math.abs(w) == 3 || Math.floorMod(u, 6) == 0 && Math.abs(w) < 3)) return JupiterArt.FRAME;
        double disc = Math.hypot(w, y - 2.0);
        if (u == -7 && y >= 0 && disc < 2.6) return disc < 0.5 ? JupiterArt.SOCKET : JupiterArt.FOIL;
        if (y != 0) return JupiterArt.NONE;
        if (u == -5 && w == 0) return JupiterArt.PLAQUE;
        if (u == -6 && w == 4) return JupiterArt.CHEST;
        return u == -6 && w == -4 || u == 13 && Math.abs(w) == 5 ? JupiterArt.LANTERN_UP : JupiterArt.NONE;
    }

    /** She herself, y from her axis; the dish looks along +u. */
    private static JupiterArt probe(int u, int y, int w) {
        double r = Math.hypot(y, w);
        double bowl = 1 + Math.floor(r * r / 14);
        if (r < DISH && u >= bowl && u <= 1 + Math.floor((r + 1) * (r + 1) / 14)) return JupiterArt.DOME;
        if (r < 0.5 && u > 1 && u < 6) return u == 5 ? JupiterArt.DOME : JupiterArt.POST_U; // the horn it sends with
        if (u >= -4 && u <= 0) { // the body: ten boxes in a ring round the tank
            double side = Math.floorMod((int) Math.round(Math.toDegrees(Math.atan2(y, w)) + 360), 36) - 18, flat = r * Math.cos(Math.toRadians(side));
            if (flat < 3.6) return u == 0 || u == -4 ? JupiterArt.FRAME : flat < 2.6 || Math.abs(side) > 14 ? JupiterArt.SOCKET : JupiterArt.TITANIUM;
        }
        if (u == -2 && y == 0) {
            if (w > 3 && w <= 28) return w == 28 || w == 16 ? JupiterArt.FRAME : JupiterArt.BOOM_W; // the magnetometers on their boom
            if (w < -3 && w >= -7) return JupiterArt.BOOM_W;
        }
        if (w < -7 && w > -18 && Math.abs(u + 2) + Math.abs(y) <= 1) return Math.floorMod(w, 4) == 0 ? JupiterArt.FRAME : JupiterArt.SOCKET; // three reactors in a row
        if (y == 0 && w == 0 && u < -4 && u >= -10) return JupiterArt.BOOM;
        if (u <= -11 && u >= -13 && Math.abs(y) <= 1 && Math.abs(w) <= 1) return u == -13 && y == 0 ? JupiterArt.LENS : JupiterArt.FOIL; // the cameras
        return JupiterArt.NONE;
    }
}
