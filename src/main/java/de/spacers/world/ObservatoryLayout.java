package de.spacers.world;

import de.spacers.world.JupiterArt.Plan;

/**
 * Plan of the aurora observatory above Jupiter's polar clouds (docs/planeten/jupiter-bauwerke.md, Teil 13y1), pure. A
 * deck with a landing pad before the airtight living module of the ice station ({@link IceStationLayout#module}: airlock,
 * bed, stores, oxygen generator, the one lantern), behind it a white dome with a slit and a copper telescope poking out
 * towards the aurora, solar wings to both sides (some panels gone) and a truss keel tapering to a hanging antenna below.
 * Frame: u from the pad towards the dome, y up from the deck (deck blocks at -2, so the module's floor shell at -1 sits
 * on it), w across.
 */
public final class ObservatoryLayout implements Plan {
    public static final int REACH = 24, DOWN = 17, UP = 10;
    /** The module from u = 0 (airlock) to 10; the dome around (DOME_U, -2, 0); deck from u = FRONT to BACK. */
    static final int MODULE_U = 16, DOME_U = 17, FRONT = -9, BACK = 22, HALF = 6;
    static final double DOME_R = 4.6;
    static final double[] TUBE_FOOT = { 15.5, 0.5, 0 }, TUBE_HEAD = { 21.5, 6.5, 0 }, KEEL = { 7, -15, 0 };
    static final double[][] KEEL_FEET = { { -4, -3, 4 }, { -4, -3, -4 }, { 18, -3, 4 }, { 18, -3, -4 } };

    public final long seed;
    private final IceStationLayout module;

    public ObservatoryLayout(long seed) {
        this.seed = seed;
        this.module = new IceStationLayout(seed, 0, 0);
    }

    @Override
    public JupiterArt block(int u, int y, int w) {
        if (u >= -1 && u <= 10 && Math.abs(w) <= 4) {
            JupiterArt m = JupiterArt.valueOf(this.module.module(u + MODULE_U, y, w).name());
            if (m != JupiterArt.NONE) return m;
        }
        JupiterArt d = dome(u, y, w);
        if (d != JupiterArt.NONE) return d;
        int b = Math.abs(w);
        int out = Math.max(0, Math.max(-5 - u, u - (BACK - 4))); // how far into the chamfered ends
        if (y == -2 && u >= FRONT && u <= BACK && b + out <= HALF) {
            if (b + out == HALF || u == FRONT || u == BACK) return JupiterArt.FRAME;
            if (u >= -7 && u <= -3 && b <= 3) return u == -7 || u == -3 || b == 3 ? JupiterArt.ACCENT : JupiterArt.DECK; // landing pad
            return JupiterArt.DECK;
        }
        // railing on the rim, open towards the pad
        if (y == -1 && u > -2 && u <= BACK && b + out == HALF) return JupiterArt.BARS;
        JupiterArt s = this.wing(u, y, w);
        if (s != JupiterArt.NONE) return s;
        // keel: four struts from under the deck to a point, an antenna hanging from it
        if (y < -2) {
            if (u == (int) KEEL[0] && w == 0 && y >= KEEL[1] - 2 && y < KEEL[1]) return JupiterArt.ROD_DOWN;
            for (double[] f : KEEL_FEET) if (JupiterArt.crosses(u, y, w, f, KEEL)) return JupiterArt.FRAME; // face to face, so the struts join up
            if (y == -3 && (u == -4 || u == 18) && b <= 4) return JupiterArt.SLAB; // cross beams under the deck ends
        }
        return JupiterArt.NONE;
    }

    /** Dome on the deck: white shell with a dark foot ring, a door towards the module, a slit opening towards +u; the telescope inside. */
    static JupiterArt dome(int u, int y, int w) {
        if (y < -1) return JupiterArt.NONE;
        double du = u - DOME_U, dy = y + 2, d = Math.sqrt(du * du + dy * dy + w * w);
        if (JupiterArt.segment(u, y + 0.5, w, TUBE_FOOT, TUBE_HEAD) <= 0.75) return u >= 21 && y >= 5 ? JupiterArt.LENS : JupiterArt.TUBE;
        if (u == DOME_U && w == 0 && y <= 0) return JupiterArt.POST; // the telescope's pier
        if (d > DOME_R) return JupiterArt.NONE;
        if (d <= DOME_R - 1) return JupiterArt.AIR;
        if (w == 0 && (u >= DOME_U && y >= 1 || u < DOME_U && y <= 0)) return JupiterArt.AIR; // slit and door
        return y == -1 ? JupiterArt.FRAME : JupiterArt.DOME;
    }

    /** Solar wings: a beam out to each side at mid-module, panels on both sides of it, a few missing. */
    private JupiterArt wing(int u, int y, int w) {
        int b = Math.abs(w);
        if (y != -2 || b <= HALF || b > 14 || u < 2 || u > 8) return JupiterArt.NONE;
        if (u == 5 || b == 7) return JupiterArt.FRAME;
        return JupiterArt.hash(this.seed, u, y, w, 9) < 0.12 ? JupiterArt.NONE : JupiterArt.SOLAR;
    }
}
