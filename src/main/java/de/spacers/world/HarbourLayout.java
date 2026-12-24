package de.spacers.world;

/**
 * Plan of the abandoned harbour on Titan's Ligeia Mare (docs/planeten/titan-hafen.md, Teil 13zs), pure arithmetic without Minecraft classes. One
 * fixed place, unturned: x east (inland), -x the sea, z south, y up from the first air block on the terrace ({@link TitanTerrain#HARBOUR_Y}).
 * A lighthouse on its rock; three boats that would not float, turned over to live in; a jetty on piles out over the deep with a gallows for the
 * diving bell, and beside the bell's landing place the fourth boat, upright, as it went down; a landing pad with a small refinery.
 */
public final class HarbourLayout {
    public enum Kind {
        NONE, AIR,
        /** Lighthouse: white wall, its dark band, plinth, narrow windows, steps (lower and upper half), newel, gallery with its rail, copper roof (stairs, block), rod. */
        WHITE, BAND, PLINTH, GLASS, STEP_LOW, STEP_HIGH, NEWEL, GALLERY, BARS, ROOF, ROOF_TOP, ROD, LIGHT,
        /** Stairs up the rock, and the rock filled in under them. */
        STAIR, ROCK,
        /** Boats: pale topsides, the red line, dark red bottom, keel and rudder, the boards they stand on, the floor inside; planks torn off. */
        TOPSIDE, LINE, BOTTOM, KEEL, SILL, FLOOR, DECK_PLANK, DEBRIS, MAST,
        /** Passages between the rooms. */
        HULL, RIB,
        /** Jetty: deck, beams, piles down to the sea bed, posts and the chains between them, gallows, landing plate at the bottom. */
        DECK, BEAM, PILE, POST, CHAIN_X, CHAIN_Z, GALLOWS, PLATE,
        /** Quay wall and slipway (slabs). */
        QUAY, SLIP_LOW, SLIP_HIGH, SLIP_RAIL,
        PATH, PAD, PAD_MARK, BUOY, TANK, LEG, PIPE, GRATE,
        /** Copper bulb, off until the station has power. */
        LAMP,
        DOOR_LOWER, DOOR_UPPER,
        CONSOLE, GENERATOR, CABLE, AIR_GENERATOR, WINCH, CALL,
        REFINERY, CASING, ENERGY_PORT, FUEL_PORT, OIL_PORT, HOPPER,
        BED_FOOT, BED_HEAD, TABLE, CUP, LECTERN, CARPET, STOVE, CAULDRON, BENCH, ANVIL, SMITHING, POT, BARREL, SPAWNER,
        CHEST_LOG, CHEST_SUPPLIES, CHEST_TOOLS, CHEST_STORE, CHEST_CORE
    }

    /** Everything lies within WEST and EAST of the anchor along x, NORTH and SOUTH along z, DOWN under and UP over it. */
    public static final int WEST = 76, EAST = 63, NORTH = 54, SOUTH = 34, DOWN = 40, UP = 48;
    static final int TOWER_X = TitanTerrain.ROCK_X, TOWER_Z = TitanTerrain.ROCK_Z, TOWER_Y = TitanTerrain.ROCK_UP;
    /** The gallery's floor and the light over it, from the foot of the tower. */
    static final int GALLERY = 25, LIGHT_Y = GALLERY + 2;
    /** The boats: middle, keel along x, bow to the sea; the lived-in one, the workshop, the torn store. */
    static final int BOAT_X = 26, LIVING_Z = -16, WORK_Z = 0, STORE_Z = 16, BOW = -11, STERN = 9;
    private static final double BEAM = 4.7, TALL = 5.7;
    /** The passage between living room and workshop. */
    static final int PASSAGE_X = BOAT_X + 6;
    static final int CONSOLE_X = BOAT_X - 1, GENERATOR_X = BOAT_X, INSTRUMENTS_Z = WORK_Z - 3;
    /** Jetty, its head, and the shaft of the bell in it (half its width). */
    static final int JETTY = -43, HEAD = -57, SHAFT_X = -50, SHAFT = 2;
    /** Winch and call post from the middle of the shaft; height of the gallows' beam over the deck; standing height on the sea bed. */
    static final int WINCH_X = 3, WINCH_Z = 3, GALLOWS = 9, BED = TitanTerrain.SEA - TitanTerrain.HARBOUR_DEEP - TitanTerrain.HARBOUR_Y;
    /** The boat that sank. */
    static final int WRECK_X = -63, WRECK_Z = 11;
    static final int PAD_X = 52, PAD_Z = -23, PAD = 6;
    /** The refinery's controller, facing north. */
    static final int REFINERY_X = 50, REFINERY_Y = 1, REFINERY_Z = 0;
    /** Pipe from the sea to the refinery; the pump at its end. */
    static final int PIPE_Z = 9, PUMP_X = -11;
    private static final int SLIP_Z = 21, SLIP = 2;

    final long seed;

    public HarbourLayout(long seed) {
        this.seed = seed;
    }

    /** The block at (x, y, z) from the anchor; NONE leaves the world as it is. */
    public Kind kind(int x, int y, int z) {
        Kind k = tower(x - TOWER_X, y - TOWER_Y, z - TOWER_Z);
        if (k == Kind.NONE) k = rooms(x, y, z);
        if (k == Kind.NONE) k = jetty(x, y, z);
        if (k == Kind.NONE) k = wreck(x - WRECK_X, y - BED, z - WRECK_Z);
        if (k == Kind.NONE) k = refinery(x, y, z);
        if (k == Kind.NONE) k = shore(x, y, z);
        return k;
    }

    /** Facing of directed blocks: 0 south (+z), 1 west, 2 north, 3 east (Minecraft's 2D data values). */
    public int facing(int x, int y, int z) {
        int dx = x - TOWER_X, dz = z - TOWER_Z;
        return switch (kind(x, y, z)) {
            case ROOF -> Math.abs(dx) >= Math.abs(dz) ? dx > 0 ? 1 : 3 : dz > 0 ? 2 : 0; // rises to the middle
            case STAIR, REFINERY, WINCH, CALL -> 2;
            case DOOR_LOWER, DOOR_UPPER -> x > BOAT_X ? 3 : 0;
            case BED_FOOT, BED_HEAD, CHEST_LOG, LECTERN, CHEST_CORE -> 3;
            case CHEST_SUPPLIES, CHEST_STORE -> 1;
            case CHEST_TOOLS -> 2;
            default -> 0;
        };
    }

    private double chance(int x, int y, int z) {
        return MarsTerrain.unit(MarsTerrain.hash(this.seed ^ y * 7_919L, x, z));
    }

    // ---- lighthouse --------------------------------------------------------------------------------------------

    private Kind tower(int x, int y, int z) {
        double d = Math.hypot(x, z);
        if (y < -1 || d > 7 || y > GALLERY + 11) return y >= -TOWER_Y - 1 ? climb(x, y, z) : Kind.NONE;
        double r = y < 10 ? 5.4 : y < 15 ? 4.9 : y < 21 ? 4.5 : 4.1; // narrower at the band and twice above it
        if (y == GALLERY) { // the last steps come up through the floor
            int half = half(x, z);
            return d > 5.4 ? Kind.NONE : d < 0.5 || d > 2.9 || half > 3 && half < 12 ? Kind.GALLERY : half == 2 || half == 3 ? step(x, y, z) : Kind.AIR;
        }
        if (y > GALLERY) {
            int up = y - GALLERY;
            if (x == 0 && z == 0) return up == 1 ? Kind.NEWEL : up == 2 ? Kind.LIGHT : up < 5 ? Kind.AIR : up == 5 ? Kind.LAMP : up < 9 ? Kind.ROOF_TOP : Kind.ROD;
            if (up <= 4) {
                if (d > 4.6 && d <= 5.4) return up == 1 ? Kind.BARS : Kind.NONE;
                boolean door = up <= 2 && z == 0 && x == -3; // to the sea, where the floor is whole
                return d > 2.6 && d <= 3.6 ? door ? Kind.AIR : up == 1 && x != 0 && z != 0 && Math.abs(x) == Math.abs(z) || Math.abs(x) == Math.abs(z) ? Kind.NEWEL : up == 4 ? Kind.WHITE : Kind.GLASS : d <= 2.6 ? Kind.AIR : Kind.NONE;
            }
            double roof = 4.6 - 1.15 * (up - 5); // a hat of copper
            return d <= roof ? d > roof - 1.15 ? Kind.ROOF : Kind.ROOF_TOP : Kind.NONE;
        }
        if (y == -1) return d <= 6.2 ? Kind.PLINTH : Kind.NONE;
        if (y == 0 && d > r && d <= 6.2 && !(z > 0 && Math.abs(x) <= 1)) return Kind.PLINTH;
        if (d > r) return Kind.NONE;
        if (d > r - 1.15) {
            if (z > 0 && x == 0 && y <= 1) return y == 0 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
            boolean window = y % 7 == 4 && (x == 0 || z == 0) || y % 7 == 5 && (x == 0 || z == 0);
            return window && !(z > 0 && y < 8) ? Kind.GLASS : y >= 10 && y <= 14 ? Kind.BAND : Kind.WHITE;
        }
        if (x == 0 && z == 0) return Kind.NEWEL;
        Kind s = step(x, y, z);
        return s != Kind.NONE ? s : Kind.AIR;
    }

    /** The winding stair: half a block with each step round the newel, a turn every 8 blocks. */
    private static Kind step(int x, int y, int z) {
        double d = Math.hypot(x, z);
        if (d < 0.5 || d > 2.9 || y > GALLERY) return Kind.NONE;
        int half = half(x, z), at = Math.floorMod(y, 8) * 2;
        return half == at ? Kind.STEP_LOW : half == at + 1 ? Kind.STEP_HIGH : Kind.NONE;
    }

    /** How many half blocks the stair has risen here since it last passed the door. */
    private static int half(int x, int z) {
        double turn = Math.atan2(z, x) / (2 * Math.PI) + 0.75;
        return (int) (16 * (turn - Math.floor(turn)));
    }

    /** Stairs from the terrace up the rock to the door; (x, y, z) from the foot of the tower. */
    private static Kind climb(int x, int y, int z) {
        int k = z - 6; // steps still to go up from here
        if (Math.abs(x) > 1 || k < 0 || k > TOWER_Y) return Kind.NONE;
        int top = -k - 1;
        return y == top ? k == 0 ? Kind.PLINTH : Kind.STAIR : y < top && y >= -TOWER_Y - 1 ? Kind.ROCK : y > top && y < top + 4 ? Kind.AIR : Kind.NONE;
    }

    // ---- boats -------------------------------------------------------------------------------------------------

    /** How far a cell of a boat lies inside its hull, {@code less} blocks thinner than it is: keel up, bow at BOW, u along it, v across, h up from the rail it lies on. */
    private static boolean inside(double u, double v, double h, double less) {
        if (u < BOW + less || u > STERN - less * 0.85) return false;
        double fore = Math.max(0, (-1 - u + less) / 10.4), aft = Math.max(0, (u - 3) / 14), slim = 1 - Math.pow(fore, 2.1) - aft * aft;
        double w = BEAM * slim - less, t = TALL * (1 - 0.75 * Math.pow(fore, 2.6)) - less;
        return w > 0 && t > 0 && Math.pow(Math.abs(v) / w, 2.5) + Math.pow(Math.max(0, h) / t, 2.5) <= 1;
    }

    /** Shell of a boat lying keel up on a sill: AIR inside, NONE outside. */
    private static Kind boat(int u, int y, int v) {
        if (y < 0 || Math.abs(v) > 6) return Kind.NONE;
        boolean out = inside(u, v, y + 0.4, 0), in = inside(u, v, y + 0.4, 1.12);
        if (in) return Kind.AIR;
        if (out) return y == 1 && Math.abs(v) >= 3 && Math.floorMod(u, 4) == 1 ? Kind.GLASS : y < 2 ? Kind.TOPSIDE : y == 2 ? Kind.LINE : Kind.BOTTOM;
        if (v == 0 && u >= BOW && u <= STERN && inside(u, 0, y - 0.6, 0)) return Kind.KEEL; // along the ridge
        if (v == 0 && u >= STERN && u <= STERN + 2 && y >= 3 && y <= 7 - (u - STERN)) return Kind.KEEL; // the rudder
        return Kind.NONE;
    }

    /** Living boat, workshop with its lock, the passage between them, and the torn store. */
    private Kind rooms(int x, int y, int z) {
        int u = x - BOAT_X;
        if (y < -1 || y > 8 || u < BOW - 1 || u > STERN + 6 || z < LIVING_Z - 7 || z > STORE_Z + 9) return Kind.NONE;
        Kind living = boat(u, y, z - LIVING_Z), work = boat(u, y, z - WORK_Z), store = boat(u, y, z - STORE_Z);
        if (y == -1) { // boards under everything one stands on
            boolean in = boat(u, 0, z - LIVING_Z) != Kind.NONE || boat(u, 0, z - WORK_Z) != Kind.NONE || passage(x, 0, z) != Kind.NONE || lock(u, 0, z) != Kind.NONE;
            return in || boat(u, 0, z - STORE_Z) != Kind.NONE ? boat(u, 0, z - LIVING_Z) == Kind.AIR || boat(u, 0, z - WORK_Z) == Kind.AIR || boat(u, 0, z - STORE_Z) == Kind.AIR ? Kind.FLOOR : Kind.SILL : Kind.NONE;
        }
        Kind p = passage(x, y, z);
        if (living == Kind.AIR) return living(u, y, z - LIVING_Z);
        if (work == Kind.AIR) return work(u, y, z - WORK_Z);
        if (p == Kind.AIR && z > LIVING_Z && z < WORK_Z) return Kind.AIR;
        Kind l = lock(u, y, z);
        if (l != Kind.NONE) return l;
        if (living != Kind.NONE) return living;
        if (work != Kind.NONE) return work;
        if (p != Kind.NONE) return p;
        return store(u, y, z - STORE_Z, store);
    }

    /** A low passage from the living room to the workshop. */
    private static Kind passage(int x, int y, int z) {
        int dx = Math.abs(x - PASSAGE_X);
        if (dx > 2 || y > 3 || z < LIVING_Z + 3 || z > WORK_Z - 3) return Kind.NONE;
        return dx <= 1 && y <= 2 ? Kind.AIR : dx == 2 && y == 3 ? Kind.NONE : dx == 2 && y == 1 && z % 3 == 0 ? Kind.GLASS : (z % 4 == 0) ? Kind.RIB : Kind.HULL;
    }

    /** The lock at the workshop's stern: two pressure doors with a small chamber between them. */
    private static Kind lock(int u, int y, int z) {
        int v = Math.abs(z - WORK_Z);
        if (u < STERN || u > STERN + 4 || v > 1 || y > 2) return Kind.NONE;
        boolean way = v == 0 && y <= 1;
        if (way && (u == STERN || u == STERN + 4)) return y == 0 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
        return way ? Kind.AIR : u == STERN ? Kind.NONE : u == STERN + 4 ? Kind.RIB : Kind.HULL;
    }

    /** Six berths, a table with six cups, the log at the bow. */
    private static Kind living(int u, int y, int v) {
        if (y == 4 && v == 0 && (u == -4 || u == 1 || u == 6)) return Kind.LAMP;
        if (y == 0) {
            if (Math.abs(v) == 3 && u >= -3 && u <= 4 && Math.floorMod(u, 3) < 2) return Math.floorMod(u, 3) == 0 ? Kind.BED_FOOT : Kind.BED_HEAD;
            if (v <= -1 && v >= -2 && u >= 5 && u <= 7) return Kind.TABLE;
            if (u == -8 && v == 0) return Kind.CHEST_LOG;
            if (u == -7 && v == 1) return Kind.LECTERN;
            if (u == 8 && v == -1) return Kind.CHEST_SUPPLIES;
            if (u == 8 && v == 1) return Kind.STOVE;
            if (u == 8 && v == 2) return Kind.CAULDRON;
            if (Math.abs(v) <= 1 && u >= -4 && u <= 4) return Kind.CARPET;
        }
        return y == 1 && v <= -1 && v >= -2 && u >= 5 && u <= 7 ? Kind.CUP : Kind.AIR;
    }

    /** Along the north wall what makes power, light and air; along the south wall the bench. */
    private static Kind work(int u, int y, int v) {
        if (y == 4 && v == 0 && (u == -4 || u == 1 || u == 6)) return Kind.LAMP;
        if (y != 0) return Kind.AIR;
        int i = u - (GENERATOR_X - BOAT_X);
        if (v == INSTRUMENTS_Z - WORK_Z) return i == -1 ? Kind.CONSOLE : i == 0 ? Kind.GENERATOR : i == 1 ? Kind.CABLE : i == 2 ? Kind.AIR_GENERATOR : i == -3 ? Kind.BARREL : Kind.AIR;
        if (v == 3) return u == -3 ? Kind.BENCH : u == -2 ? Kind.SMITHING : u == 0 ? Kind.ANVIL : u == 2 ? Kind.CHEST_TOOLS : u == 4 ? Kind.POT : Kind.AIR;
        return u == -8 && v == 0 ? Kind.BARREL : Kind.AIR;
    }

    /** The third boat: its side stove in, no door, its planks lying about. */
    private Kind store(int u, int y, int v, Kind hull) {
        double hole = Math.hypot((u - 2) / 4.4, (y - 2.6) / 3.1) + 0.35 * chance(u, y, v);
        boolean torn = v > 0 && hole < 1 || v == 0 && u == STERN && y <= 1;
        if (hull == Kind.AIR || hull != Kind.NONE && torn) {
            if (y == 0 && v == 0 && u == -4) return Kind.SPAWNER;
            if (y == 0 && u == -8 && v == 0) return Kind.CHEST_STORE;
            if (y == 0 && hull == Kind.AIR && Math.abs(v) == 3 && u % 3 == 0) return u < 0 ? Kind.BARREL : v < 0 ? Kind.POT : Kind.DEBRIS;
            return Kind.AIR;
        }
        if (hull != Kind.NONE) return hull;
        return y == 0 && v > 4 && Math.hypot(u - 2, v - 5) < 5 && chance(u, 3, v) < 0.17 ? Kind.DEBRIS : Kind.NONE;
    }

    // ---- jetty -------------------------------------------------------------------------------------------------

    private Kind jetty(int x, int y, int z) {
        int a = Math.abs(z);
        if (x < HEAD || x > 3 || a > 7) return Kind.NONE;
        boolean head = x <= JETTY;
        int half = head ? 7 : 2;
        if (a > half) return Kind.NONE;
        int sx = Math.abs(x - SHAFT_X);
        boolean pile = head ? (a == 7 && (x == HEAD || x == JETTY || x == SHAFT_X)) : a == 2 && Math.floorMod(x, 7) == 0;
        if (y == -1) {
            if (head && sx <= SHAFT && a <= SHAFT) return Kind.AIR;
            if (head && (sx == SHAFT + 1 && a <= SHAFT + 1 || a == SHAFT + 1 && sx <= SHAFT + 1) || a == half) return Kind.BEAM;
            return !head && x < -8 && z == (chance(x, 2, 0) < 0.5 ? 1 : -1) && chance(x, 1, 0) < 0.12 ? Kind.NONE : Kind.DECK; // a plank gone here and there
        }
        if (y < -1) {
            if (pile) return y == -2 ? Kind.BEAM : y == -3 ? Kind.PILE : Kind.NONE; // the writer goes on down to the bed
            if (!head && Math.floorMod(x, 7) == 0 && y == -2) return Kind.BEAM;
            return ground(x, y, z);
        }
        Kind g = gallows(x, y, z);
        if (g != Kind.NONE) return g;
        if (head && x == SHAFT_X + WINCH_X && z == WINCH_Z && y == 0) return Kind.WINCH;
        if (head && x == SHAFT_X + WINCH_X && z == -WINCH_Z && y == 0) return Kind.CALL;
        if (a == half || head && x == HEAD) {
            boolean post = head ? Math.floorMod(x - HEAD, 7) == 0 && a == 7 || x == HEAD && a == 0 : Math.floorMod(x, 7) == 0 || x == 3;
            if (head && x == JETTY && a < 7 || x > 0 && x < 3) return Kind.NONE;
            if (post) return y <= 1 ? Kind.POST : y == 2 && (head ? a == 7 && x != SHAFT_X : z > 0 && Math.floorMod(x, 14) == 0) ? Kind.LAMP : Kind.NONE;
            if (y == 1) return x == HEAD && a < 7 ? Kind.CHAIN_Z : Kind.CHAIN_X;
        }
        return Kind.NONE;
    }

    /** Two posts beside the shaft, a beam over it, braces; the bell's chain goes up to the beam. */
    private static Kind gallows(int x, int y, int z) {
        int a = Math.abs(z);
        if (x != SHAFT_X || y > GALLOWS) return Kind.NONE;
        if (y == GALLOWS && a <= 5) return Kind.GALLOWS;
        if (a == 5) return Kind.GALLOWS;
        return a == 4 && y >= GALLOWS - 2 || a == 3 && y == GALLOWS - 1 ? Kind.GALLOWS : Kind.NONE; // braces
    }

    /** On the sea bed under the shaft: a plate the bell comes down on, a call post and four lamps. */
    private static Kind ground(int x, int y, int z) {
        int sx = Math.abs(x - SHAFT_X), a = Math.abs(z), m = Math.max(sx, a);
        if (y == BED - 1) return m <= 4 && sx + a < 7 ? Kind.PLATE : Kind.NONE;
        if (y == BED && x == SHAFT_X + WINCH_X && z == -WINCH_Z) return Kind.CALL;
        if (sx == 4 && a == 2) return y == BED ? Kind.POST : y == BED + 1 ? Kind.LAMP : Kind.NONE;
        return Kind.NONE;
    }

    /** The fourth boat, upright on the bed, open to the sea; u along it, y from the bed. */
    private Kind wreck(int u, int y, int v) {
        if (y < -1 || y > 13 || u < BOW - 1 || u > STERN + 1 || Math.abs(v) > 6) return Kind.NONE;
        int h = 5 - y; // from the rail down
        if (u == -2 && v == 0 && y >= 0) return y == 13 ? Kind.LAMP : Kind.MAST;
        if (h < 0) return Kind.NONE;
        boolean out = inside(u, v, h + 0.4, 0), in = inside(u, v, h + 0.4, 1.12);
        if (in) {
            if (y == 5 && u < -5) return Kind.DECK_PLANK; // the foredeck
            if (h == 4) return u == 5 && v == 0 ? Kind.CHEST_CORE : u == 2 && Math.abs(v) == 2 ? Kind.BARREL : u == 7 && v == 1 ? Kind.POT : Kind.NONE;
            return Kind.NONE;
        }
        if (out) return h < 2 ? Kind.TOPSIDE : h == 2 ? Kind.LINE : Kind.BOTTOM;
        return v == 0 && y >= -1 && inside(u, 0, h - 0.6, 0) ? Kind.KEEL : Kind.NONE;
    }

    // ---- refinery, pad, shore ----------------------------------------------------------------------------------

    private static Kind refinery(int x, int y, int z) {
        int dx = x - REFINERY_X, dy = y - REFINERY_Y, dz = z - REFINERY_Z;
        if (Math.abs(dx) <= 1 && dz >= 0 && dz <= 2 && dy >= 0 && dy <= 3) { // RefineryBlockEntity.SHAPE, facing north: its left is east
            if (dy == 0 && dz == 0) return dx == 0 ? Kind.REFINERY : dx > 0 ? Kind.ENERGY_PORT : Kind.FUEL_PORT;
            if (dy == 0) return dz == 2 && dx == 0 ? Kind.OIL_PORT : Kind.CASING;
            if (dy == 1) return dz > 0 ? Kind.CASING : Kind.NONE;
            return dx == 0 && dz == 2 ? Kind.CASING : Kind.NONE;
        }
        if (y == 0 && dx == 0 && dz == 0) return Kind.HOPPER;
        if (y == 0 && dx == 0 && dz == -1) return Kind.BARREL;
        if (y == 0 && Math.abs(dx) <= 2 && dz >= 0 && dz <= 3) return Kind.PLINTH;
        // the pipe: from the pump in the sea over the quay to the oil port
        if (dx == 0 && dz >= 3 && z <= PIPE_Z && y == 1) return Kind.PIPE;
        if (z == PIPE_Z && y == 0 && x >= -1 && x <= REFINERY_X) return Kind.PIPE;
        if (z == PIPE_Z && x == -1 && y < 0 && y >= -7) return Kind.PIPE;
        if (z == PIPE_Z && y == -7 && x < -1 && x >= PUMP_X) return Kind.PIPE;
        if (Math.abs(x - PUMP_X) <= 1 && Math.abs(z - PIPE_Z) <= 1 && y <= -7 && y >= -9) return Kind.GRATE;
        for (int side = 0; side < 2; side++) { // two round tanks on legs
            int tx = x - 57, tz = z - (9 + 10 * side), ty = y - 5;
            double d = Math.sqrt(tx * tx + ty * ty + tz * tz);
            if (d <= 3.6 && d > 2.5) return ty == 0 ? Kind.RIB : Kind.TANK;
            if (Math.abs(tx) == 2 && Math.abs(tz) == 2 && y >= 0 && y < 4) return Kind.LEG;
            if (tx == 0 && tz == 0 && y == 9) return Kind.POST;
        }
        return Kind.NONE;
    }

    private Kind shore(int x, int y, int z) {
        int px = Math.abs(x - PAD_X), pz = Math.abs(z - PAD_Z);
        if (y == -1 && px <= PAD && pz <= PAD && px + pz < 2 * PAD - 1) {
            double d = Math.hypot(px, pz);
            return d > 3.4 && d < 4.6 ? Kind.PAD_MARK : Kind.PAD;
        }
        if (px == PAD + 1 && pz == PAD + 1 && y >= 0 && y <= 2) return y == 2 ? Kind.LAMP : Kind.POST;
        // slipway: where the boats went in, and where one can walk out of the sea
        int down = 1 - x; // half blocks under the terrace
        if (Math.abs(z - SLIP_Z) <= SLIP && down >= 0 && down <= 13) {
            int half = -down - 1, top = Math.floorDiv(half, 2) - 1;
            if (y == top) return Math.abs(z - SLIP_Z) == 1 ? Kind.SLIP_RAIL : Math.floorMod(half, 2) == 0 ? Kind.SLIP_LOW : Kind.SLIP_HIGH;
            return y < top && y >= -8 ? Kind.QUAY : Kind.NONE;
        }
        if (x == 0 && z >= -28 && z <= 28 && y <= -1 && y >= -7) return Kind.QUAY;
        if (y == -1 && path(x, z)) return Kind.PATH;
        // lamps by the way, buoys that never floated
        if ((x == 12 || x == 41) && z == 4 || x == 8 && z == -26) return y >= 0 && y <= 2 ? Kind.POST : y == 3 ? Kind.LAMP : Kind.NONE;
        for (int i = 0; i < 4; i++) {
            int bx = x - (4 + 3 * i), bz = z - (i % 2 == 0 ? 27 : 29);
            if (bx == 0 && bz == 0 && y >= 0 && y <= 2) return y == 0 ? Kind.LINE : y == 1 ? Kind.WHITE : Kind.POST;
            if (Math.abs(bx) + Math.abs(bz) == 1 && y == 0) return Kind.BUOY;
        }
        return Kind.NONE;
    }

    /** From the lock round the workshop to the jetty, to the lighthouse's stairs, and to the pad and the refinery. */
    private static boolean path(int x, int z) {
        boolean south = z >= 5 && z <= 7 && x >= 8 && x <= 43, quay = x >= 4 && x <= 9 && z >= -33 && z <= 7, jetty = Math.abs(z) <= 1 && x >= 1 && x <= 9;
        boolean yard = x >= 41 && x <= 43 && z >= -17 && z <= 7, across = z >= -4 && z <= -2 && x >= 43 && x <= 52, pad = z >= -17 && z <= -15 && x >= 41 && x <= 53;
        return south || quay && x <= 6 || jetty || yard || across || pad;
    }
}
