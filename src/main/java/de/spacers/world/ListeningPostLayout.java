package de.spacers.world;

/**
 * Plan of the listening post on Ganymede (docs/planeten/ganymed-station.md, Teil 13ze), pure arithmetic without Minecraft classes. It
 * hangs in one fixed rift, unturned: z along the rift, x across it, y up from the first air block beside its rim. On the ice a row of
 * antenna masts on either side, wired together, the landing pad and the solar field; across the rift a portal crane over a deck. Below it a
 * shaft for the winch's cage with three platforms, the ladder and the cable down to the radio room; from the platforms hang the crew's tube,
 * the measuring room and the radio room, and the store, whose rope snapped. On the floor of the rift another module, half in the blue ice.
 */
public final class ListeningPostLayout {
    public enum Kind {
        NONE, AIR,
        /** Copper foil plates, dark ribs, floor, glass; copper stairs: under an edge, a chamfer on top of one; grate. */
        HULL, RIB, FLOOR, GLASS, SKIRT, CHAMFER, GRATE,
        /** White: the crane, nothing else. */
        ACCENT, PAD,
        /** A mast: its foot (filled down to the ground), the lower part, the thin upper part, the knot the wires meet in, the tip. */
        FOOT, POST, POLE, KNOT, ROD,
        /** Wires and chains: along the rift, across it, hanging; chains across that end where the ice begins. */
        WIRE_Z, WIRE_X, CHAIN, TIE, BARS,
        LADDER, DOOR_LOWER, DOOR_UPPER,
        /** Copper bulb, off until the station has power. */
        LAMP,
        CABLE, SOLAR, BATTERY, AIR_GENERATOR, FINDER, RACK, WINCH, CALL,
        COIL, LODESTONE, DESK, PANEL, SEAT, LECTERN, CARPET, BED_FOOT, BED_HEAD, CAULDRON, TABLE, POT, BARREL, SPAWNER,
        ICE, FROST,
        CHEST_SUPPLIES, CHEST_LOG, CHEST_TOOLS, CHEST_STORE, CHEST_FIELD, CHEST_CORE
    }

    /** Everything lies within WEST and EAST of the anchor along x, SIDE along z, UP above and DOWN below it. */
    public static final int WEST = 30, EAST = 37, SIDE = 35, UP = 17, DOWN = 54;
    /** Standing heights: the platforms (and the modules beside them), and the floor of the rift. */
    static final int CREW = -11, MEASURE = -18, RADIO = -31, BOTTOM = -48;
    /** Where the winch's cage stops. */
    public static final int[] STOPS = {0, CREW, MEASURE, RADIO, BOTTOM};
    /** The winch on the deck (the shaft is x, z = 0), a call post beside the ladder of every other stop. */
    public static final int WINCH_X = 2, WINCH_Z = 3;
    /** The rope runs up to here. */
    public static final int BEAM = 9;
    static final int MAST_WEST = -15, MAST_EAST = 17, WIRE = 14, PAD_X = 27;
    /** The solar field's cable: its row, and the two cells torn out of it. */
    static final int FIELD_Z = 4, GAP_X = -15;
    private static final int[] MASTS = {-33, -20, -7, 7, 20, 33};

    final long seed;

    public ListeningPostLayout(long seed) {
        this.seed = seed;
    }

    /** The first air block beside the rift's rim; its floor lies {@link #BOTTOM} from there in every world. */
    static int floor(long salt) {
        return (int) Math.ceil(GanymedeTerrain.height(GanymedeTerrain.POST_X + 12, GanymedeTerrain.POST_Z, salt));
    }

    /** The block at (x, y, z) from the anchor; NONE leaves the world as it is. */
    public Kind kind(int x, int y, int z) {
        Kind k = power(x, y, z);
        if (k == Kind.NONE) k = shaft(x, y, z);
        if (k == Kind.NONE) k = crew(x, y - CREW, -7 - z);
        if (k == Kind.NONE) k = measure(x - 1, y - MEASURE, z - 7);
        if (k == Kind.NONE) k = radio(x, y - RADIO, -7 - z);
        if (k == Kind.NONE) k = store(x - 2, y, z - 9);
        if (k == Kind.NONE) k = wreck(x - 4, y, z - 15);
        if (k == Kind.NONE) k = platforms(x, y, z);
        if (k == Kind.NONE) k = ropes(x, y, z);
        if (k == Kind.NONE) k = crane(x, y, z);
        if (k == Kind.NONE) k = masts(x, y, z);
        if (k == Kind.NONE) k = field(x, y, z);
        return k;
    }

    /** Facing of directed blocks: 0 south (+z), 1 west, 2 north, 3 east (Minecraft's 2D data values). */
    public int facing(int x, int y, int z) {
        Kind k = kind(x, y, z);
        return switch (k) {
            case SKIRT, CHAMFER -> { // rises towards the tube's axis
                int axis = z < 0 ? 0 : y > RADIO + 7 ? 1 : y > BOTTOM + 6 ? 2 : 4;
                yield x > axis ? 1 : 3;
            }
            case LADDER, CALL, WINCH, CHEST_SUPPLIES, CHEST_LOG, CHEST_TOOLS -> 1;
            case BED_FOOT, BED_HEAD, CHEST_STORE, CHEST_CORE -> 2;
            case DOOR_LOWER, DOOR_UPPER -> z < 0 ? 0 : 2;
            case SEAT -> z < 0 ? 0 : 2;
            case BATTERY -> y == 0 ? 3 : z < 0 ? 0 : 2;
            case LECTERN -> 3;
            default -> 0; // console and racks look towards the radio room's door, panels to the south
        };
    }

    // ---- power -------------------------------------------------------------------------------------------------

    /** Cable, batteries, generators, console and winch win over everything else. Cables end under the floors. */
    private static Kind power(int x, int y, int z) {
        if (x == WINCH_X && y == 0 && z == WINCH_Z) return Kind.WINCH;
        if (y == 0 && z == FIELD_Z && (x == -11 || x == -10)) return Kind.BATTERY;
        if (x == 0 && y == RADIO && z == -14) return Kind.FINDER;
        // each room's battery lies in the floor over the end of the cable and pushes into the oxygen generator beside it: a cable there would leak
        if (x == 1 && (y == CREW - 1 || y == RADIO - 1) && (z == -9 || z == -10)) return z == -9 ? Kind.AIR_GENERATOR : Kind.BATTERY;
        if (x == 2 && y == MEASURE - 1 && (z == 9 || z == 10)) return z == 9 ? Kind.AIR_GENERATOR : Kind.BATTERY;
        boolean cable = y == 0 && z == FIELD_Z && x >= -28 && x <= -12 && x != GAP_X && x != GAP_X + 1        // between the panels, torn
                || y == 0 && z == FIELD_Z && x >= -9 && x <= 3                                                // along the deck
                || y == 0 && x == 3 && z >= 1 && z < FIELD_Z
                || x == 3 && z == 1 && y <= 0 && y >= RADIO - 2                                              // down beside the ladder
                || (y == CREW - 2 || y == RADIO - 2) && (x == 4 && z <= 1 && z >= -1 || x == 3 && z <= -1 && z >= -10 || z == -10 && x >= 1 && x <= 3) // round the ladder's post
                || y == MEASURE - 2 && (x == 3 && z >= 1 && z <= 10 || x == 2 && z == 10)
                || y == RADIO - 2 && (x == 1 && z <= -10 && z >= -14 || x == 0 && z == -14)                   // on to the console
                || x == 0 && y == RADIO - 1 && z == -14;
        return cable ? Kind.CABLE : Kind.NONE;
    }

    // ---- shaft and platforms -----------------------------------------------------------------------------------

    /** The way of the cage, free from the crane to the floor, its four guide chains, ladder and post. */
    private static Kind shaft(int x, int y, int z) {
        if (y >= BEAM || y < BOTTOM - 1) return Kind.NONE;
        int ax = Math.abs(x), az = Math.abs(z);
        if (y == BOTTOM - 1) return ax <= 2 && az <= 2 ? ax == 2 && az == 2 ? Kind.LAMP : Kind.RIB : Kind.NONE;
        if (ax <= 1 && az <= 1) return Kind.AIR;
        if (ax == 2 && az == 2) return Kind.CHAIN;
        if (y >= RADIO - 1 && y < 0 && z == 0) return x == 2 ? Kind.LADDER : x == 3 ? Kind.RIB : Kind.NONE;
        return x == 3 && y == BOTTOM && z == 0 ? Kind.CALL : Kind.NONE;
    }

    /** The deck across the rift and the three platforms under it, hung from it by chains at their corners. */
    private static Kind platforms(int x, int y, int z) {
        int ax = Math.abs(x), az = Math.abs(z), m = Math.max(ax, az);
        if (az > 6) return Kind.NONE;
        if (ax <= 9 && az <= 4) {
            if (y == -1) return az == 4 || ax == 9 ? Kind.RIB : ax == 6 && z == 0 ? Kind.LAMP : Kind.GRATE;
            if (y == -2) return az == 4 || ax == 4 ? Kind.RIB : Kind.NONE;
            if (y == 0 && (az == 4 && ax <= 8 || az == 2 && ax <= 1)) return Kind.BARS;
            if (y >= 0 && y <= 3) return Kind.AIR;
        }
        if (ax == 4 && az == 4 && y < -2 && y > RADIO - 1) return y == CREW - 1 || y == MEASURE - 1 ? Kind.RIB : Kind.CHAIN;
        for (int p = 1; p <= 3; p++) {
            int f = STOPS[p], way = p == 2 ? 1 : -1; // to the module: south for the measuring room, north for the others
            int cx = p == 2 ? 1 : 0;
            if (y == f - 1) {
                if (m <= 4) return m == 4 ? Kind.RIB : x == -3 && z == 0 ? Kind.LAMP : Kind.GRATE;
                if (z * way > 4 && Math.abs(x - cx) <= 1) return Kind.GRATE;
                if (p == 3 && z == 5 && (x == 1 || x == 2)) return Kind.GRATE; // what is left of the way to the store
            }
            if (y == f) {
                if (x == 3 && z == -1) return Kind.CALL;
                boolean gate = z * way == 4 && Math.abs(x - cx) <= 1 || p == 3 && z == 4 && (x == 1 || x == 2);
                if (m == 4 && !gate || z * way > 4 && Math.abs(x - cx) == 2) return Kind.BARS;
            }
            if (y >= f && y <= f + 2 && (m <= 4 || z * way > 4 && Math.abs(x - cx) <= 1)) return Kind.AIR;
        }
        return Kind.NONE;
    }

    // ---- the tubes ---------------------------------------------------------------------------------------------

    /** Cross-section of a tube with walls {@code h} beside its axis, standing height m = 0; AIR inside, NONE outside. */
    private static Kind tube(int dx, int m, int h) {
        int a = Math.abs(dx);
        if (m < -2 || m > h + 1 || a > h) return Kind.NONE;
        if (m == h + 1 || m == -2) return a < h - 1 ? Kind.HULL : a == h - 1 ? m > 0 ? Kind.CHAMFER : Kind.SKIRT : Kind.NONE;
        if (m == h) return a == h ? Kind.CHAMFER : a == h - 1 ? Kind.HULL : Kind.AIR;
        if (m == -1) return a == h ? Kind.SKIRT : Kind.FLOOR;
        return a == h ? Kind.HULL : Kind.AIR;
    }

    /** A tube from its door (d = 0) to its other end: ribs every four blocks, windows between them, both ends shut in a dark frame. */
    private static Kind module(int dx, int m, int d, int length, int h, int sill, int lintel) {
        Kind k = tube(dx, m, h);
        if (k == Kind.NONE || d < 0 || d >= length) return Kind.NONE;
        boolean end = d == 0 || d == length - 1, rib = d % 4 == 0 || end;
        if (k == Kind.AIR && end) {
            if (d == 0 && dx == 0 && m <= 1) return m == 0 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
            return d == 0 && Math.abs(dx) <= 1 && m <= 2 ? Kind.RIB : Kind.HULL;
        }
        if (k == Kind.AIR || k == Kind.FLOOR || k == Kind.SKIRT || k == Kind.CHAMFER) return k;
        if (rib) return Kind.RIB;
        if (Math.abs(dx) == h && m >= sill && m <= lintel) return Kind.GLASS;
        return dx == 0 && m == h + 1 && d % 4 == 2 ? Kind.LAMP : k;
    }

    /** Crew's tube: kitchen by the door, three beds behind. */
    private static Kind crew(int dx, int m, int d) {
        Kind k = module(dx, m, d, 15, 3, 1, 1);
        if (k != Kind.AIR || m != 0) return k;
        if (Math.abs(dx) == 2) {
            if (d == 8 || d == 11 && dx < 0) return Kind.BED_FOOT;
            if (d == 9 || d == 12 && dx < 0) return Kind.BED_HEAD;
            if (dx < 0) return d == 2 ? Kind.CAULDRON : d == 3 ? Kind.TABLE : d == 5 ? Kind.LECTERN : d == 6 ? Kind.POT : Kind.AIR;
            return d == 4 || d == 5 ? Kind.DESK : d == 12 ? Kind.CHEST_SUPPLIES : d == 13 ? Kind.POT : Kind.AIR;
        }
        return dx == 0 && d >= 2 && d <= 12 ? Kind.CARPET : Kind.AIR;
    }

    /** Measuring room: a glass nose to the south, the lodestone in its coil, outside the boom with the great coil. */
    private static Kind measure(int dx, int m, int d) {
        if (d >= 13 && d <= 19) {
            double r = Math.hypot(dx, m - 1);
            if (d == 18 && r > 1.5 && r < 2.6) return Kind.COIL;
            return dx == 0 && m == 1 || d == 18 && (dx == 0 || m == 1) && r < 2 ? Kind.RIB : Kind.NONE;
        }
        Kind k = module(dx, m, d, 13, 3, 1, 1);
        if (d > 8 && m >= 0 && (k == Kind.HULL || k == Kind.LAMP) || d == 12 && k == Kind.RIB && m >= 0 && Math.abs(dx) < 3 && m < 4) return dx == 0 && m == 1 ? Kind.RIB : Kind.GLASS;
        if (k != Kind.AIR) return k;
        if (dx == -2 && d >= 3 && d <= 8) return m == 0 ? Kind.DESK : m == 1 && d % 2 == 1 ? Kind.PANEL : Kind.AIR;
        if (m == 0 && d == 7 && dx == 1) return Kind.LODESTONE;
        if (m == 0 && dx == 2) return d == 4 ? Kind.CHEST_TOOLS : d == 5 ? Kind.TABLE : d == 10 ? Kind.SEAT : Kind.AIR;
        return Kind.AIR;
    }

    /** Radio room, wider than the others: the console before a wall of dials, great windows onto the blue ice. */
    private static Kind radio(int dx, int m, int d) {
        Kind k = module(dx, m, d, 12, 4, 1, 3);
        if (d == 11 && m >= 3 && k == Kind.HULL && Math.abs(dx) <= 2) return Kind.GLASS;
        if (k != Kind.AIR) return k;
        int a = Math.abs(dx);
        if (d == 10 && m <= 2) return Kind.RACK;
        if (a == 3 && d == 9 && m <= 1) return Kind.RACK;
        if (d == 7 && a >= 1 && a <= 2) return m == 0 ? Kind.DESK : m == 1 && dx != -1 ? Kind.PANEL : Kind.AIR;
        if (m != 0) return Kind.AIR;
        if (dx == 0 && d == 5) return Kind.SEAT;
        if (dx == 3) return d == 2 ? Kind.CHEST_LOG : d == 3 ? Kind.POT : Kind.AIR;
        return dx == -3 && d == 2 ? Kind.LECTERN : a <= 1 && d >= 3 && d <= 6 ? Kind.CARPET : Kind.AIR;
    }

    /** The store: the rope at its door snapped, now it hangs head down, a step every two blocks, its door over the drop. */
    private Kind store(int dx, int y, int d) {
        int m = y - (RADIO - 6 + Math.floorDiv(Math.clamp(d, 0, 12), 2));
        if (d < 0) return d >= -3 && m == -1 && Math.abs(dx) <= 1 && unit(dx, d, 1) < 0.8 ? Kind.GRATE : Kind.NONE;
        Kind k = module(dx, m, d, 13, 3, 1, 1);
        if (k == Kind.LAMP) return Kind.HULL;
        if (k == Kind.DOOR_LOWER || k == Kind.DOOR_UPPER) return Kind.AIR;
        if (k != Kind.AIR) return k;
        if (m == 0 && dx == 0 && d == 11) return Kind.CHEST_STORE;
        double slid = unit(dx * 31 + m, d, 2) + 0.35 * m + 0.05 * d; // what was on the shelves lies at the lower end
        return d >= 1 && (Math.abs(dx) == 2 && slid < 0.75 && m <= 1 || m == 0 && dx != 0 && slid < 0.3) ? Kind.BARREL : Kind.AIR;
    }

    /** The module that fell: nose down in the blue ice, open at the end the crew left it by. */
    private Kind wreck(int dx, int y, int d) {
        int m = y - (BOTTOM - Math.floorDiv(Math.clamp(d, 0, 12), 4));
        Kind k = module(dx, m, d, 13, 3, 1, 1);
        if (k == Kind.NONE) return d >= 4 && d <= 14 && m >= 0 && m <= 5 && Math.abs(dx) <= 4 && unit(dx * 31 + m, d, 3) < 0.1 * (d - 3) - 0.12 * m ? Kind.ICE : Kind.NONE;
        if (d == 0 && (k == Kind.DOOR_LOWER || k == Kind.DOOR_UPPER || k == Kind.HULL && unit(dx, m, 4) < 0.7)) return Kind.AIR;
        if (k == Kind.LAMP) return Kind.HULL;
        if (k == Kind.AIR) {
            if (m == 0 && dx == 0 && d == 7) return Kind.SPAWNER; // filing swarms (13zf)
            if (m == 0 && dx == -1 && d == 11) return Kind.CHEST_CORE;
            if (Math.abs(dx) == 2 && unit(dx * 31 + m, d, 5) < 0.05 * d - 0.15 * m) return Kind.ICE;
            return m == 0 && dx != 0 && unit(dx, d, 6) < 0.15 ? Kind.BARREL : Kind.AIR;
        }
        return k == Kind.HULL && unit(dx * 31 + m, d, 7) < 0.05 * d - 0.1 ? Kind.ICE : k == Kind.GLASS && unit(dx, d, 8) < 0.5 ? Kind.ICE : k;
    }

    // ---- ropes, crane, masts -----------------------------------------------------------------------------------

    /**
     * What the tubes hang on: beams from rim to rim with chains straight down to their ribs, for the radio room, which hangs under the crew's, ties
     * into the ice on both sides. One beam still carries the end of the chain that snapped.
     */
    private static Kind ropes(int x, int y, int z) {
        boolean crew = z == -11 || z == -19, measure = z == 11 || z == 15, store = z == 21;
        if (y == -1 && (crew && Math.abs(x) <= 11 || (measure || store) && Math.abs(x - 2) <= 11)) return Kind.RIB;
        if (y < -1 && (crew && Math.abs(x) == 1 && y > CREW + 4 || measure && Math.abs(x - 1) == 1 && y > MEASURE + 4 || store && x == 3 && y > RADIO + 4 || z == 11 && x == 6 && y > -9))
            return Kind.CHAIN;
        return (z == -11 || z == -15) && (y == RADIO || y == RADIO + 3) && Math.abs(x) > 4 && Math.abs(x) < 9 ? Kind.TIE : Kind.NONE;
    }

    /** Portal crane: legs on both rims, a lattice beam over the shaft, the hoist's house with its drum on top. */
    private static Kind crane(int x, int y, int z) {
        int ax = Math.abs(x), az = Math.abs(z);
        if (ax > 13 || az > 4 || y < 0 || y > UP) return Kind.NONE;
        for (int s = -1; s <= 1; s += 2) // each leg a pair of struts, wider at the foot
            if (ax >= 11 && ax <= 12 && JupiterArt.crosses(ax, y, z, new double[] {12, 0, 3 * s}, new double[] {11, BEAM, s})) return y == 0 ? Kind.FOOT : Kind.ACCENT;
        if (ax == 12 && y == 3 && az <= 2 || y == BEAM && ax == 2 && az == 2) return Kind.RIB; // braces; what the guide chains hang on
        if (az == 1) {
            if (y == BEAM || y == BEAM + 2 && ax <= 10) return Kind.ACCENT;
            if (y == BEAM + 1 && Math.floorMod(ax, 3) == 1 && ax <= 10) return Kind.ACCENT;
        }
        if (az == 0) {
            if (y == BEAM && (ax == 13 || ax <= 2)) return ax <= 2 ? Kind.RIB : Kind.ACCENT;
            if (y == BEAM && ax == 7) return Kind.LAMP;
            if (y == BEAM + 1 && ax <= 1) return Kind.COIL; // the drum
        }
        if (ax <= 2 && az <= 1) {
            if (y == BEAM + 3) return ax == 2 ? Kind.RIB : Kind.HULL;
            if (y == BEAM + 4) return ax == 2 ? Kind.RIB : az == 1 ? Kind.GLASS : Kind.AIR;
            if (y == BEAM + 5) return Kind.HULL;
            return y == BEAM + 6 && az == 0 ? ax == 0 ? Kind.POST : ax == 1 ? Kind.GRATE : Kind.NONE : y == BEAM + 7 && x == 0 && z == 0 ? Kind.ROD : Kind.NONE;
        }
        return Kind.NONE;
    }

    /** What became of a mast: 0 stands, 1 bent over, 2 torn off (it hangs in the rift by its wire). */
    private static int broken(boolean east, int z) {
        return !east && z == 7 || east && z == 33 ? 1 : east && z == -20 ? 2 : 0;
    }

    /** Twelve masts in two rows with their wires; the torn one hangs from the northern cross wire. */
    private static Kind masts(int x, int y, int z) {
        if (x == -2 && z == -33 && y < WIRE && y > -19) {
            int down = -4 - y; // along the hanging mast, foot up
            return down < 0 ? Kind.CHAIN : down < 6 ? Kind.POST : down < 12 ? Kind.POLE : down < 13 ? Kind.KNOT : down < 14 ? Kind.POLE : Kind.NONE;
        }
        for (int zz : MASTS) {
            for (int s = 0; s < 2; s++) {
                int mx = s == 0 ? MAST_WEST : MAST_EAST, state = broken(s == 1, zz), out = s == 0 ? -1 : 1;
                if (x == mx && z == zz && y >= 0) {
                    if (y == 0) return Kind.FOOT;
                    if (state > 0) return y < 6 - 2 * state ? Kind.POST : Kind.NONE;
                    return y < 8 ? Kind.POST : y < WIRE ? Kind.POLE : y == WIRE ? Kind.KNOT : y <= WIRE + 2 ? Kind.ROD : Kind.NONE;
                }
                if (state == 1 && z == zz && JupiterArt.crosses(x, y, 0, new double[] {mx + out, 3.5, 0}, new double[] {mx + 9 * out, 0.5, 0})) return Kind.BARS;
            }
        }
        if (y != WIRE) return Kind.NONE;
        if (x > MAST_WEST && x < MAST_EAST && (z == -33 || z == -7 || z == 20)) return Kind.WIRE_X;
        if (x == MAST_WEST && (z > -33 && z < -7 || z > 20 && z < 33) || x == MAST_EAST && z > -7 && z < 20) return Kind.WIRE_Z;
        return Kind.NONE;
    }

    /** On the ice: landing pad with its way, solar field, crates. */
    private Kind field(int x, int y, int z) {
        double r = Math.hypot(x - PAD_X, z);
        if (r <= 8.5) {
            if (y == -1) return r > 7.3 || r < 2.3 && r > 1.2 ? Kind.HULL : Kind.PAD;
            if (y >= 0 && y <= 6) return Kind.AIR;
        }
        if (y == -1 && x > 9 && x < PAD_X - 7 && Math.abs(z) <= 1) return Math.abs(z) == 1 && unit(x, z, 9) < 0.4 ? Kind.NONE : Kind.GRATE;
        for (int i = 0; i < 8; i++) {
            if (i == 4) continue; // the way from the deck
            double t = i * Math.PI / 4;
            if (x == PAD_X + (int) Math.round(9.6 * Math.cos(t)) && z == (int) Math.round(9.6 * Math.sin(t)) && (y == 0 || y == 1)) return y == 0 ? Kind.FOOT : Kind.LAMP;
        }
        if (y == 0 && Math.abs(z - FIELD_Z) == 1 && x >= -28 && x <= -18 && x % 2 == 0) return Kind.SOLAR;
        if (y == 0 && (x == 11 && z == 6 || x == 12 && z == 7) || y == 1 && x == 12 && z == 7) return Kind.BARREL;
        // crates that fell, frost blown between them
        if (y == BOTTOM && z >= 4 && z <= 13 || y == BOTTOM && z <= -4 && z >= -14) {
            if (x == -3 && z == 7) return Kind.CHEST_FIELD;
            double u = Math.abs(x) <= 4 ? unit(x, z, 10) : 1;
            return u < 0.05 ? Kind.BARREL : u < 0.09 ? Kind.HULL : u < 0.16 ? Kind.FROST : Kind.NONE;
        }
        return Kind.NONE;
    }

    private double unit(int x, int z, int salt) {
        return CallistoBaseLayout.unit(this.seed, x, z, salt);
    }
}
