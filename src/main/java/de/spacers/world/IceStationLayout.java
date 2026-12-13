package de.spacers.world;

/**
 * Plan of the abandoned ice station on Mercury (docs/planeten/merkur-station.md), pure arithmetic without Minecraft
 * classes. Local frame: u runs uphill from the drill shaft on the crater floor (u = 0) to the living module in the
 * crater wall, v across (mirrored by seed), y up from the first air block above the floor at the shaft. {@code rise}
 * is how much higher the module's floor lies than the shaft. Facings in the kinds are local: "+u" points uphill.
 * {@code shear} -1, 0 or 1 turns the conveyor arm by 45 degrees: the module (a box, to stay airtight) then sits
 * {@code shear * (MODULE - 1)} blocks across, so arm and ice field lie in one of 8 directions from it.
 */
public final class IceStationLayout {
    public enum Kind {
        NONE, AIR, HULL, FLOOR, GLASS, ICE, BARS, CHAIN,
        /** The mod's solar panel (mast with panel), drifted dust against the walls, a carpet runner inside. */
        SOLAR, DUST, CARPET,
        /** Dark frame (ribs, end walls), its accent colour around the airlock, a frame wall post, a bottom slab, a barrel. */
        FRAME, ACCENT, POST, SLAB, BARREL,
        /** A frame slab in the upper half of its block (window sill). */
        SLAB_TOP,
        /** Frame stairs chamfering an edge running along u: on the upper edge (step up inwards) or the lower one. */
        STAIR_UPPER, STAIR_LOWER,
        /** Iron door in a wall across u, closed. */
        DOOR_LOWER, DOOR_UPPER,
        /** Stone button on a wall across u, pointing -u or +u. */
        BUTTON_NEG, BUTTON_POS,
        /** Ladder against the wall at -u, facing +u. */
        LADDER,
        /** Bed, foot towards -u, head towards +u. */
        BED_FOOT, BED_HEAD,
        GENERATOR, DESK, LANTERN, SPAWNER, CHEST_SUPPLIES, CHEST_TOOLS
    }

    /** Everything lies within this many blocks (horizontally) of the shaft; the piece box uses it. */
    public static final int REACH = 40;
    /** Module walls at u = MODULE..BACK, v = -SIDE..SIDE; the inner airlock wall at LOCK. */
    static final int MODULE = 16, LOCK = 18, BACK = 26, SIDE = 3;
    static final int ARM_START = 3, SHAFT_DEPTH = 9, TOWER = 28, MAX_RISE = 12;
    /** Below the deepest and above the highest cell, relative to the floor at the shaft. */
    public static final int DOWN = SHAFT_DEPTH + 2, UP = MAX_RISE + 16;

    public final long seed;
    public final boolean mirror;
    public final int rise, shear;
    /** Sideways offset of the kinked tower top per block up (sign) and where the kink starts above the module floor. */
    final int lean, kink;

    public IceStationLayout(long seed, int rise, int shear) {
        this.seed = seed;
        this.rise = Math.clamp(rise, 0, MAX_RISE);
        this.shear = Math.clamp(shear, -1, 1);
        long s = mix(seed);
        this.mirror = (s & 1) == 0;
        this.lean = (s & 2) == 0 ? 1 : -1;
        this.kink = 7 + (int) ((s >>> 8) & 1);
    }

    /** Sideways offset of the module from the shaft. */
    public int moduleV() {
        return this.shear * (MODULE - 1);
    }

    /** The block at local (u, y, v); NONE leaves the ground as it is. */
    public Kind kind(int u, int y, int v) {
        if (this.mirror) v = -v;
        if (u == -3 && v == 2 && y == 0) return Kind.CHEST_TOOLS; // on the ice next to the shaft
        Kind k = shaft(u, y, v);
        if (k != Kind.NONE) return k;
        int vm = v - moduleV();
        k = module(u, y - this.rise, vm);
        if (k != Kind.NONE) return k;
        k = arm(u, y, v - this.shear * u);
        if (k != Kind.NONE) return k;
        return tower(u, y - this.rise, vm);
    }

    /** Pieces lying on the local ground, at the first air block (broken solar wing, scattered bars). */
    public Kind ground(int u, int v) {
        if (this.mirror) v = -v;
        // abandoned cargo by the ice field
        if (u >= -5 && u <= -3 && v >= -5 && v <= -4 && unit(u, v, 6) < 0.55) return Kind.BARREL;
        v -= moduleV();
        // a small solar field beside the module, one mast snapped off
        if (v == 7 && u >= 18 && u <= 24 && u % 2 == 0) return unit(u, v, 1) < 0.25 ? Kind.POST : Kind.SOLAR;
        // dust drifted against the module's walls
        int a = Math.abs(v);
        if (u >= MODULE - 1 && u <= BACK + 1 && (a == 4 && unit(u, v, 7) < 0.6 || a == 5 && unit(u, v, 7) < 0.25)) return Kind.DUST;
        if (u >= 30 && u <= 34 && Math.abs(v) <= 4 && unit(u, v, 2) < 0.12) return Kind.BARS;
        // and at the foot of the module
        if (u >= 11 && u <= 13 && v >= 4 && v <= 5 && unit(u, v, 6) < 0.55) return Kind.BARREL;
        return Kind.NONE;
    }

    /** Whether the column under this cell is filled down to the ground (stilts, the module's footing). */
    public boolean footing(int u, int y, int v) {
        if (this.mirror) v = -v;
        int m = y - this.rise, a = Math.abs(v - moduleV());
        if (m == -2 && rib(u) && a == 2) return true; // legs under the ribs
        if (m == -1 && (u == TOWER - 1 || u == TOWER + 1) && a == 1) return true;
        return arch(u) && Math.abs(v - this.shear * u) == 1 && y == deck(u) - 1;
    }

    private static boolean rib(int u) {
        return u == MODULE || u == (MODULE + BACK) / 2 || u == BACK;
    }

    private static boolean arch(int u) {
        return u == 6 || u == 10 || u == 14;
    }

    /** Drill shaft through the exposed ice field, with a ladder and the burrower spawner at the bottom. */
    private Kind shaft(int u, int y, int v) {
        if (y >= 0 || y < -SHAFT_DEPTH - 1) return Kind.NONE;
        int a = Math.max(Math.abs(u), Math.abs(v));
        if (y == -SHAFT_DEPTH - 1 && a <= 2) return Kind.ICE;
        if (a <= 1) {
            if (y == -SHAFT_DEPTH && u == 0 && v == 0) return Kind.SPAWNER;
            return u == -1 && v == 0 ? Kind.LADDER : Kind.AIR;
        }
        if (a == 2) return Kind.ICE;
        // the uncovered ice around the shaft, ragged
        if (y >= -2 && u * u + v * v <= sq(4 + 1.5 * unit(u, v, 3))) return Kind.ICE;
        return Kind.NONE;
    }

    /**
     * The living module, m = height above its floor's top (floor shell at -1, roof at 5): an octagonal tube with chamfered
     * long edges, three outer frame ribs on legs, a yellow-framed airlock under a canopy, raised solar panels, a vent box
     * and an antenna on the roof.
     */
    Kind module(int u, int m, int v) {
        int a = Math.abs(v);
        // roof: a row of solar panels (some masts bare), vent box, antenna mast
        if (m == 6 && u >= 17 && u <= 25 && !rib(u) && v >= 1 && v <= 2) return unit(u, v, 4) < 0.2 ? Kind.POST : Kind.SOLAR;
        if (m == 6 && u >= 18 && u <= 19 && v >= -2 && v <= -1) return Kind.HULL;
        if (u == 24 && v == -1 && m >= 6 && m <= 9) return Kind.BARS;
        // airlock porch: canopy, posts, outside button
        if (u == MODULE - 1) {
            if (m == 2 && a <= 1) return Kind.SLAB;
            if (a == 2 && m >= 0 && m <= 2) return Kind.POST;
            if (v == 1 && m == 1) return Kind.BUTTON_NEG;
        }
        if (rib(u)) {
            if (a == 4 && m >= 0 && m <= 4 || a <= 2 && (m == 6 || m == -2)) return Kind.FRAME;
            if (a == 3 && m == 6 || a == 4 && m == 5) return Kind.STAIR_UPPER;
            if (a == 3 && m == -2 || a == 4 && m == -1) return Kind.STAIR_LOWER;
        }
        // window sills and lintels around the window band
        if (a == 4 && u >= 18 && u <= 24 && (m == 1 || m == 3)) return m == 1 ? Kind.SLAB_TOP : Kind.SLAB;
        if (u < MODULE || u > BACK || a > SIDE || m < -1 || m > 5) return Kind.NONE;
        boolean end = u == MODULE || u == BACK;
        if (a == SIDE && (m == -1 || m == 5)) return end ? Kind.FRAME : m == 5 ? Kind.STAIR_UPPER : Kind.STAIR_LOWER;
        if (u == MODULE && v == 0 && (m == 0 || m == 1)) return m == 0 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
        if (u == MODULE && (a == 1 && m <= 2 || v == 0 && m == 2)) return Kind.ACCENT;
        if (a == SIDE && m == 2 && u >= 18 && u <= 24) return Kind.GLASS;
        if (a == SIDE && m == 0) return Kind.FRAME; // dark plinth band
        if (m == -1) return Kind.FLOOR;
        if (end || a == SIDE || m == 5) return Kind.HULL;
        // inside
        if (u == LOCK) {
            if (v == 0 && (m == 0 || m == 1)) return m == 0 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
            return Kind.HULL;
        }
        if (m == 1 && u == MODULE + 1 && v == 1) return Kind.BUTTON_POS;
        if (m == 1 && u == LOCK - 1 && v == -1) return Kind.BUTTON_NEG;
        if (m == 1 && u == LOCK + 1 && v == -1) return Kind.BUTTON_POS;
        if (m == 0) {
            if (a == 2 && u == 24) return Kind.BED_FOOT;
            if (a == 2 && u == 25) return Kind.BED_HEAD;
            if (v == 0 && u == 25) return Kind.CHEST_SUPPLIES;
            if (v == 2 && u == LOCK + 1) return Kind.GENERATOR;
            if (v == -2 && u == 22) return Kind.DESK;
            if (v == 0 && u >= LOCK + 1 && u <= 24) return Kind.CARPET;
        }
        if (v == 2 && (u == 20 || u == 21) && m <= 1 - (u - 20)) return Kind.BARREL; // stores, stacked by the generator
        if (m == 4 && v == -2 && u == 22) return Kind.LANTERN; // the one light still on, over the radio desk
        return Kind.AIR;
    }

    /** Height of the walkway's air above the deck at u on the conveyor arm. */
    int deck(int u) {
        return (int) Math.round(this.rise * (u - ARM_START) / (double) (MODULE - 1 - ARM_START));
    }

    /** Conveyor arm from the ice field up to the module door: deck, railings, frame arches, cut free through the slope. */
    private Kind arm(int u, int y, int v) {
        if (u < ARM_START || u >= MODULE || Math.abs(v) > 2) return Kind.NONE;
        int d = deck(u), a = Math.abs(v);
        if (y == d - 1 && a <= 1) return a == 1 ? Kind.FRAME : Kind.HULL;
        if (arch(u)) {
            if (a == 2 && y >= d && y <= d + 2) return Kind.POST;
            if (y == d + 3) return a == 2 ? Kind.FRAME : Kind.SLAB;
        }
        if (a == 2) return y == d ? (unit(u, v, 5) < 0.2 ? Kind.NONE : Kind.BARS) : Kind.NONE;
        if (y >= d && y <= d + 2) return Kind.AIR;
        return Kind.NONE;
    }

    /** Drill tower behind the module, kinked sideways above {@link #kink}, a chain hanging from its tip. */
    private Kind tower(int u, int m, int v) {
        if (u < TOWER - 1 || u > TOWER + 1 || m < -1) return Kind.NONE;
        if (m < this.kink) {
            if (Math.abs(u - TOWER) == 1 && Math.abs(v) == 1) return m <= 3 ? Kind.POST : Kind.BARS;
            if (m == 3 && Math.abs(v) <= 1 && (Math.abs(u - TOWER) == 1 || Math.abs(v) == 1)) return Kind.BARS;
            if (m == this.kink - 1 && Math.abs(v) <= 1) return Kind.BARS; // full platform the kinked top stands on
            return Kind.NONE;
        }
        int k = m - this.kink, top = 5;
        if (u != TOWER || k > top) return Kind.NONE;
        int off = this.lean * (int) Math.round(k * 0.6), tip = this.lean * (int) Math.round(top * 0.6);
        if (v == off) return Kind.BARS;
        if (v == tip && k >= top - 3) return Kind.CHAIN; // hangs under the tip
        return Kind.NONE;
    }

    private double unit(int u, int v, int salt) {
        return (mix(this.seed ^ (u * 73856093L) ^ (v * 19349663L) ^ (salt * 83492791L)) >>> 11) * 0x1.0p-53;
    }

    private static long mix(long z) {
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return z ^ (z >>> 31);
    }

    private static double sq(double x) {
        return x * x;
    }
}
