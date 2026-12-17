package de.spacers.world;

import java.util.Random;

import de.spacers.world.JupiterArt.Plan;

/**
 * Plan of the lightning station in Jupiter's water clouds (docs/planeten/jupiter-bauwerke.md, Teil 13y1), pure. A
 * spindle hanging in the cloud: an airtight octagonal titanium house with rows of batteries in the middle, a lattice mast above
 * and below with a copper conductor in its core, glass insulators by the house, a crown of lightning rods at each end
 * and the collector on the top crown that draws the strikes ({@code power/LightningCollectorBlock}). Guy chains run from
 * the house's edges to both masts; a landing porch with a yellow rim lies before the door. Frame: u towards the door,
 * y up from the house floor's top (floor shell at -1), w across.
 */
public final class LightningStationLayout implements Plan {
    public static final int REACH = 11, DOWN = 32, UP = 33;
    /** House: octagon |u|, |w| ≤ R with |u| + |w| ≤ CUT; roof shell at ROOF. Porch out to u = PORCH. */
    static final int R = 4, CUT = 6, ROOF = 5, PORCH = 10;

    public final long seed;
    /** Highest conductor cell (the collector sits on it) and lowest one (the lower crown hangs below it). */
    public final int top, bottom;
    /** One guy chain has snapped: index 0..7 (four up, four down). */
    final int snapped;
    private final double[][] guyFoot = new double[8][], guyHead = new double[8][];

    public LightningStationLayout(long seed) {
        this.seed = seed;
        Random r = new Random(seed * 0x9E3779B97F4A7C15L + 67);
        this.top = 25 + r.nextInt(5);
        this.bottom = -23 - r.nextInt(5);
        this.snapped = r.nextInt(8);
        for (int k = 0; k < 4; k++) {
            int su = k == 0 ? 1 : k == 2 ? -1 : 0, sw = k == 1 ? 1 : k == 3 ? -1 : 0;
            this.guyFoot[k] = new double[] { su * R, ROOF + 1, sw * R };
            this.guyHead[k] = new double[] { su * 1.2, this.top - 6, sw * 1.2 };
            this.guyFoot[k + 4] = new double[] { su * R, -2, sw * R };
            this.guyHead[k + 4] = new double[] { su * 1.2, this.bottom + 6, sw * 1.2 };
        }
    }

    /** Height of the collector cell. */
    public int collector() {
        return this.top + 1;
    }

    @Override
    public JupiterArt block(int u, int y, int w) {
        int a = Math.abs(u), b = Math.abs(w);
        JupiterArt h = this.house(u, y, w, a, b);
        if (h != JupiterArt.NONE) return h;
        if (u > R && u <= PORCH && b <= 3 && y == -1) return u == PORCH || b == 3 ? JupiterArt.FRAME : JupiterArt.DECK;
        // the conductor down the core, the collector and a rod on top, a rod pointing down at the bottom
        if (a == 0 && b == 0) {
            if (y == this.top + 1) return JupiterArt.COLLECTOR;
            if (y == this.top + 2) return JupiterArt.ROD_UP;
            if (y > ROOF && y <= this.top || y < -1 && y >= this.bottom) return JupiterArt.CONDUCTOR;
            if (y == this.bottom - 1) return JupiterArt.ROD_DOWN;
            return JupiterArt.NONE;
        }
        // crowns: a copper ring a block below the top / above the bottom, rods at its corners and middles
        if (a <= 2 && b <= 2) {
            if (y == this.top - 2 || y == this.bottom + 2) {
                return JupiterArt.hash(this.seed, u, y, w, 1) < 0.25 ? JupiterArt.SCORCH : JupiterArt.CROWN;
            }
            boolean spike = Math.max(a, b) == 2 && (a + b) % 2 == 0 && JupiterArt.hash(this.seed, u, 0, w, 2) > 0.15;
            if (spike && (y == this.top - 1 || y == this.top)) return JupiterArt.ROD_UP;
            if (spike && (y == this.bottom + 1 || y == this.bottom)) return JupiterArt.ROD_DOWN;
        }
        // lattice: four posts, a slab ring every five blocks; glass insulators flaring out by the house
        boolean mast = y > ROOF && y < this.top - 2 || y < -1 && y > this.bottom + 2;
        if (mast && a == 1 && b == 1) return JupiterArt.POST;
        if (y == ROOF + 1 && a <= 2 && b <= 2) return JupiterArt.SLAB; // a low cap on the roof round the mast foot
        if (mast && a <= 1 && b <= 1 && Math.floorMod(y, 5) == 0) return JupiterArt.SLAB;
        if ((y == ROOF + 2 || y == -4) && (a == 0 || b == 0) && a + b <= 2) return JupiterArt.INSULATOR;
        for (int k = 0; k < 8; k++) {
            if (k != this.snapped && JupiterArt.segment(u, y + 0.5, w, this.guyFoot[k], this.guyHead[k]) <= 0.5) return JupiterArt.CHAIN;
        }
        return JupiterArt.NONE;
    }

    /** The airtight house: dark floor and plinth, casing walls with a window band, corner posts, the door at +u. */
    private JupiterArt house(int u, int y, int w, int a, int b) {
        if (a > R || b > R || a + b > CUT || y < -1 || y > ROOF) return JupiterArt.NONE;
        boolean wall = a == R || b == R || a + b == CUT;
        if (a == 0 && b == 0) return JupiterArt.CONDUCTOR; // the conductor runs through floor, room and roof
        if (y == -1) return JupiterArt.FRAME;
        if (!wall) {
            if (y == ROOF) return JupiterArt.HULL;
            if (b == R - 1 && a <= 1 && y <= 1) return w > 0 ? JupiterArt.BATTERY_NEG : JupiterArt.BATTERY_POS;
            if (u == -(R - 1) && w == 0 && y == 0) return JupiterArt.CHEST;
            if (u == -2 && w == 0 && y == ROOF - 1) return JupiterArt.LANTERN;
            return JupiterArt.AIR;
        }
        if (u == R && w == 0 && y <= 1) return y == 0 ? JupiterArt.DOOR_LOWER : JupiterArt.DOOR_UPPER;
        if (u == R && (b == 1 && y <= 2 || w == 0 && y == 2)) return JupiterArt.ACCENT;
        boolean corner = a + b == CUT && (a == R || b == R);
        if (corner || y == 0 || y == ROOF) return JupiterArt.FRAME;
        if (y == 2 && (a == R || b == R)) return JupiterArt.GLASS;
        return JupiterArt.TITANIUM; // pale walls in the dark frame
    }
}
