package de.spacers.world;

import static de.spacers.world.JupiterArt.crosses;
import static de.spacers.world.JupiterArt.hash;

/**
 * Plan of the winter camp on Triton where the six sleep (docs/planeten/triton-winterlager.md, Teil 13zz14), pure. One fixed place, unturned: x east, z south, y up from the first
 * air block over the ice ({@link TritonTerrain#CAMP_X}). Like the real stations on ice shelves it stands on stilts, for its warmth would eat the ground: a red hall with a great window
 * to the west, where Mahilani blows, and the six chambers in a half circle behind it; to the north the pod they live in, to the south the workshop with the lock. In the west a wheel
 * hangs over a dead geyser, in the east their ship lies in the ice ({@code ship/CampShip}), in the south is the landing pad.
 */
public final class WinterCampLayout {
    public enum Kind {
        NONE, AIR, HULL, RED, WHITE, FRAME, GLASS, FLOOR, BELLOWS, LEG, FOOT, DECK, STAIR, RAIL,
        WATER_ICE, CLEAR, SOOT, SNOW,
        /** Copper bulb, off until the wheel has turned once. */
        LAMP, POST, CHAIN_X, MAST, ROD, DISH, SOLAR,
        CHAMBER_LOWER, CHAMBER_UPPER, TABLE, CUP, SEAT, CARPET, BED_FOOT, BED_HEAD, STOVE, CAULDRON, BENCH, ANVIL, SMITHING, SHELF, LECTERN, RADIO, SEISMOGRAPH, BARREL, POT,
        CHEST_SUPPLIES, CHEST_TOOLS, BARREL_ICE, CONSOLE, WHEEL, CABLE, AIR_GENERATOR,
        DOOR_LOWER, DOOR_UPPER, PAD, PAD_MARK, TANK, PIPE
    }

    public static final int WEST = 34, EAST = 52, NORTH = 27, SOUTH = 66, DOWN = 18, UP = 30;
    /** Height of the floor; one stands a block above it. */
    public static final int FLOOR = 8, FEET = FLOOR + 1;
    /** The chambers, clockwise from the north: x, z; each looks at the middle of the window. */
    public static final int[][] CHAMBERS = {{3, -7}, {5, -5}, {7, -2}, {7, 2}, {5, 5}, {3, 7}};
    /** Radius of the hall: a red skin, a white lining, the room. */
    private static final double HALL = 10.4, SKIN = 1.05, LINING = 2;
    /** The pods from the hall outwards, along z: where they begin and end; the wall between workshop and lock. */
    static final int POD = 12, END = 25, LOCK = 21;
    static final int CONSOLE_X = -3, CONSOLE_Z = 14;
    /** The oxygen generators in the floors of hall, living pod, workshop and lock. */
    static final int[][] AIR = {{-2, 0}, {0, -18}, {0, 17}, {1, 23}};
    /** The wheel over the dead geyser: middle, height; its shaft goes down to HOLE, where a torch belongs. */
    static final int WHEEL_X = -27, WHEEL_Z = -13, WHEEL_Y = 5, HOLE = -3;
    static final int PAD_X = 0, PAD_Z = 53;
    static final double PAD = 10;
    /** The hollow in the ice the ship sank into: middle, half length along x, half width, depth. */
    public static final int PIT_X = 36, PIT_Z = 0;
    static final double PIT_LONG = 14, PIT_WIDE = 8.5, PIT_DEEP = 15;
    /** Where the rope with the lamps ends: before the bow of the ship once it lies level. */
    static final int ROPE_END = 20;
    private static final int ROPE_Y = 5;

    /** What one of the six does at a place. */
    public enum Doing { STAND, WORK, SIT, SLEEP }

    /** A place for one of the six: feet, which way they face (degrees, 0 south, 90 west), what they do there. */
    public record Spot(double x, double y, double z, float yaw, Doing doing) {}

    /** Where each works: Jana at the console, Aurel by the chambers, Ines at the seismograph, Kofi at the bench, Noor at the radio, Pavel at the stove. */
    private static final double[][] WORK = {{-2, 14, 90}, {4, 0, -90}, {2, 14, -90}, {-2, 17, 90}, {-2, -14, 0}, {0, -23, 180}};

    /** Where number {@code who} is in a part of their day: at work, at the window or still at work, all at the table, in bed. */
    public static Spot spot(int who, int part) {
        return switch (part) {
            case 0 -> new Spot(WORK[who][0] + 0.5, FEET, WORK[who][1] + 0.5, (float) WORK[who][2], Doing.WORK);
            case 1 -> {
                double a = Math.toRadians(-50 + 20 * who);
                yield new Spot(0.5 - 7.4 * Math.cos(a), FEET, 0.5 + 7.4 * Math.sin(a), (float) (90 - Math.toDegrees(a)), Doing.STAND);
            }
            case 2 -> new Spot(who < 3 ? -1.5 : 1.5, FEET, 2 * (who % 3) - 1.5, who < 3 ? -90 : 90, Doing.SIT);
            default -> new Spot(who < 3 ? -2.5 : 3.5, FEET, -14 - 3 * (who % 3), 0, Doing.SLEEP);
        };
    }

    private WinterCampLayout() {}

    /** The block at (x, y, z) from the anchor; NONE leaves the world as it is. */
    public static Kind kind(int x, int y, int z) {
        Kind k = y >= FLOOR - 3 ? house(x, y, z) : Kind.NONE;
        if (k == Kind.NONE) k = under(x, y, z);
        if (k == Kind.NONE) k = wheel(x, y, z);
        if (k == Kind.NONE) k = pit(x, y, z);
        if (k == Kind.NONE) k = pad(x, y, z);
        return k;
    }

    /** Facing of directed blocks: 0 south (+z), 1 west, 2 north, 3 east (Minecraft's 2D data values). */
    static int facing(int x, int y, int z) {
        return switch (kind(x, y, z)) {
            case SEAT -> x > 0 ? 3 : 1; // the back of a chair
            case STAIR, BED_FOOT, BED_HEAD -> 2;
            case CONSOLE, CHEST_TOOLS, SEISMOGRAPH -> x < 0 ? 3 : 1;
            case RADIO, LECTERN -> 2;
            case CHAMBER_LOWER, CHAMBER_UPPER -> 1;
            default -> 0;
        };
    }

    // ---- the house -----------------------------------------------------------------------------------------------

    /** Outer half width of the hall at a height: a drum with a bowl under it and a flat dome. */
    private static double hall(int y) {
        return switch (y - FLOOR) {
            case -2 -> 6.3;
            case -1 -> 8.9;
            case 0, 7 -> 10;
            case 8 -> 8.8;
            case 9 -> 6.9;
            case 10 -> 4;
            default -> y > FLOOR && y < FLOOR + 7 ? HALL : -1;
        };
    }

    /** Whether a pod, thinner all round by {@code in}, holds the place: a long tube with rounded edges. */
    private static boolean pod(int x, int y, int z, double in) {
        int a = Math.abs(z);
        double ends = a == POD || a == END ? 0.8 : 0; // drawn in a little at both ends
        double w = 5.7 - ends - in, h = 4.4 - ends - in;
        return a >= POD + in && a <= END - in && Math.pow(Math.abs(x) / w, 3.4) + Math.pow(Math.abs(y - FLOOR - 3) / h, 3.4) <= 1;
    }

    private static Kind house(int x, int y, int z) {
        double d = Math.hypot(x, z), r = hall(y);
        int a = Math.abs(z);
        if (d <= r) {
            if (y == FLOOR) return floor(x, z);
            if (!room(x, y, z)) return shell(x, y, z, d);
            Kind k = hallFittings(x, y - FEET, z);
            return k == Kind.NONE ? Kind.AIR : k;
        }
        if (a > 9 && a < POD && Math.abs(x) <= 2 && y >= FLOOR && y <= FEET + 3) { // the passages
            if (Math.abs(x) == 2 || y == FEET + 3) return Kind.BELLOWS;
            return y == FLOOR ? Kind.FLOOR : Kind.AIR;
        }
        if (pod(x, y, z, 0)) {
            if (y == FLOOR) return pod(x, y, z, 1) ? floor(x, z) : Kind.FRAME;
            if (door(x, y, z)) return y == FEET ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
            if (y > FLOOR && pod(x, y, z, 1)) {
                Kind k = z < 0 ? living(x, y - FEET, z) : workshop(x, y - FEET, z);
                return k == Kind.NONE ? Kind.AIR : k;
            }
            boolean rib = (a == POD || a == END) && !pod(x, y, z < 0 ? -POD - 2 : POD + 2, 1.3) || (a - POD) % 4 == 1 && a < END && y > FLOOR - 1;
            boolean window = (y == FEET + 1 || y == FEET + 2) && Math.abs(x) >= 5 && !rib && !(z > 0 && a > LOCK - 1);
            return rib ? Kind.FRAME : window ? Kind.GLASS : y == FLOOR - 1 ? Kind.FRAME : y == FEET ? Kind.WHITE : Kind.HULL;
        }
        return roof(x, y, z);
    }

    private static boolean door(int x, int y, int z) {
        return x == 0 && (y == FEET || y == FEET + 1) && (Math.abs(z) == 10 || Math.abs(z) == POD || z == LOCK || z == END);
    }

    private static Kind floor(int x, int z) {
        for (int[] g : AIR) if (x == g[0] && z == g[1]) return Kind.AIR_GENERATOR;
        return Math.hypot(x, z) > 9 && Math.abs(z) < POD - 1 ? Kind.WHITE : Kind.FLOOR;
    }

    /** Whether this is a place in the great window, whose ribs it says. */
    private static boolean window(int x, int y, int z) {
        return y > FEET && y < FEET + 6 && Math.abs(Math.toDegrees(Math.atan2(z, -x))) < 68;
    }

    /** Whether a place in the drum of the hall is open: up to the lining, at the window up to the glass, and under a closed dome. */
    private static boolean room(int x, int y, int z) {
        double d = Math.hypot(x, z);
        return y > FLOOR && y < FLOOR + 9 && d <= Math.min(hall(y) - (window(x, y, z) ? SKIN : LINING), hall(y + 1) - 0.4) || x == 0 && Math.abs(z) == 9 && y > FLOOR && y < FEET + 2;
    }

    /** The hall's wall: red outside, white inside, a white band under the window, dark ribs in it, lamps in the dome. */
    private static Kind shell(int x, int y, int z, double d) {
        if (door(x, y, z)) return y == FEET ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
        if (y == FLOOR + 9 && Math.abs(d - 4) < 0.5 && (x + z & 1) == 0) return Kind.LAMP;
        if (y > FLOOR && (room(x, y - 1, z) || d <= hall(y) - 0.9 && y < FLOOR + 8)) return Kind.WHITE;
        if (y <= FLOOR - 1) return y == FLOOR - 1 && d > 7 ? Kind.WHITE : Kind.FRAME;
        if (window(x, y, z)) return Math.abs(Math.IEEEremainder(Math.toDegrees(Math.atan2(z, -x)) - 11, 22)) < 3.2 ? Kind.FRAME : Kind.GLASS;
        return y == FEET ? Kind.WHITE : Kind.RED;
    }

    /** Six chambers before a wall full of machines, the table where they ate; {@code y} from the feet. */
    private static Kind hallFittings(int x, int y, int z) {
        for (int[] c : CHAMBERS) if (x == c[0] && z == c[1] && y < 2) return y == 0 ? Kind.CHAMBER_LOWER : Kind.CHAMBER_UPPER;
        double d = Math.hypot(x, z);
        if (x > 1 && d > 7.35 && y < 5 && Math.abs(z) < 9) return y == 3 && (z == 0 || Math.abs(z) == 4 || Math.abs(z) == 6 && x < 5) ? Kind.LAMP : y == 4 ? Kind.WHITE : (x + 3 * z & 3) == 0 && y == 1 ? Kind.BELLOWS : Kind.HULL;
        for (int[] c : CHAMBERS) if (y == 2 && x == c[0] && z == c[1]) return Kind.FRAME;
        if (x == 0 && z == 0 && y > 3) return y == 4 ? Kind.LAMP : Kind.MAST; // over the table
        if ((x == -1 || x == 0) && Math.abs(z) <= 2) return y == 0 ? Kind.TABLE : y == 1 && (z & 1) == 0 ? Kind.CUP : Kind.NONE;
        if (y == 0 && (x == -2 || x == 1) && Math.abs(z) <= 2 && (z & 1) == 0) return Kind.SEAT;
        return y == 0 && d < 4.3 ? Kind.CARPET : Kind.NONE;
    }

    /** Six beds, a stove, the log. */
    private static Kind living(int x, int y, int z) {
        int a = Math.abs(x), n = -z;
        if (y == 4 && x == 0 && n % 4 == 3) return Kind.LAMP;
        if (y == 0 && a == 3 && n >= 14 && n <= 21 && (n - 14) % 3 != 2) return (n - 14) % 3 == 0 ? Kind.BED_FOOT : Kind.BED_HEAD;
        if (n == 24 && a <= 3 && y == 0) return switch (x) {
            case -3 -> Kind.BARREL;
            case -2 -> Kind.CAULDRON;
            case -1, 1 -> Kind.TABLE;
            case 0 -> Kind.STOVE;
            case 2 -> Kind.CHEST_SUPPLIES;
            default -> Kind.POT;
        };
        if (n == 24 && a <= 2 && y == 2) return Kind.SHELF;
        if (n == 13 && y == 0 && a == 2) return x < 0 ? Kind.RADIO : Kind.LECTERN;
        if (n == 13 && y == 1 && x == -2) return Kind.RADIO;
        return y == 0 && x == 0 && n > 13 && n < 23 ? Kind.CARPET : Kind.NONE;
    }

    /** The workshop, and behind its wall the lock. */
    private static Kind workshop(int x, int y, int z) {
        if (z == LOCK) return Kind.HULL;
        if (y == 4 && x == 0 && (z == 15 || z == 19 || z == 23)) return Kind.LAMP;
        if (z > LOCK) return y == 0 && x == -3 && z == 22 ? Kind.BARREL : Kind.NONE;
        if (x == CONSOLE_X && z == CONSOLE_Z && y == 0) return Kind.CONSOLE;
        if (y == 0 && x == 3 && z == 14) return Kind.SEISMOGRAPH;
        if (y == 0 && Math.abs(x) == 3 && z >= 16 && z <= 20) return x < 0 ? switch (z) {
            case 16 -> Kind.BENCH;
            case 17 -> Kind.ANVIL;
            case 18 -> Kind.SMITHING;
            case 19 -> Kind.CHEST_TOOLS;
            default -> Kind.BARREL;
        } : z == 18 ? Kind.TABLE : z == 20 ? Kind.BARREL : z == 16 ? Kind.SHELF : Kind.NONE;
        if (y == 1 && x == 3 && z == 20) return Kind.BARREL;
        return Kind.NONE;
    }

    /** What stands on the roofs, and what blew onto them. */
    private static Kind roof(int x, int y, int z) {
        int top = FLOOR + 11;
        if (x == 0 && z == 0 && y >= top) return y < top + 7 ? Kind.MAST : y == top + 7 ? Kind.LAMP : y == top + 8 ? Kind.ROD : Kind.NONE;
        if (z == 0 && y == top + 4 && Math.abs(x) <= 2 || x == 0 && y == top + 5 && Math.abs(z) <= 1) return Kind.RAIL;
        int pod = FLOOR + 8;
        if (z < 0) { // a dish on a post, tipped to the sun
            if (x == 0 && z == -19 && y >= pod && y < pod + 2) return Kind.MAST;
            double u = (x * 0.0 + (z + 19) * 0.6 + (y - pod - 3.2) * 0.8), across = Math.hypot(x, (z + 19) * 0.8 - (y - pod - 3.2) * 0.6);
            if (across < 4.3 && Math.abs(u - 0.09 * across * across) < 0.7) return Kind.DISH;
            if (across < 0.6 && u > 0 && u < 2.6) return Kind.ROD;
        } else if (y == pod && Math.abs(x) <= 3 && z >= 14 && z <= 20 && z != 17 && x != 0) return Kind.SOLAR;
        Kind below = y > FLOOR + 6 && y < FLOOR + 12 ? houseTop(x, y - 1, z) : Kind.NONE;
        return below != Kind.NONE && hash(141, x, y, z, 0) < 1.1 * hash(142, Math.floorDiv(x + 1, 3), y, Math.floorDiv(z, 3), 0) - 0.15 && below != Kind.GLASS ? Kind.SNOW : Kind.NONE;
    }

    private static Kind houseTop(int x, int y, int z) {
        return Math.hypot(x, z) <= hall(y) || pod(x, y, z, 0) ? Kind.HULL : Kind.NONE;
    }

    // ---- under it ------------------------------------------------------------------------------------------------

    private static Kind under(int x, int y, int z) {
        int a = Math.abs(x), b = Math.abs(z);
        // the stairs down from the lock
        if (z > END && z <= END + 3 && a <= 2 && y >= FLOOR && y <= FEET) return y == FLOOR ? Kind.DECK : a == 2 || z == END + 3 && a == 2 ? Kind.RAIL : Kind.NONE;
        int step = z - END - 3; // 1 .. 8
        if (step >= 1 && step <= FLOOR && a <= 1 && y == FLOOR - step) return Kind.STAIR;
        if (step >= 1 && step < FLOOR && a <= 1 && y == FLOOR - step - 1) return Kind.FRAME;
        if (step >= 1 && step <= FLOOR && a == 2 && (y == FLOOR - step || y == FLOOR - step + 1)) return Kind.RAIL;
        if (y < 0 || y > FLOOR - 1) return Kind.NONE;
        // the legs: thick above, thin below, each on a broad ski
        int[][] legs = {{6, 6}, {4, 14}, {4, 23}};
        for (int[] l : legs) {
            if (a == l[0] && b == l[1]) return y > 3 ? Kind.HULL : Kind.LEG;
            if (y == 0 && Math.abs(a - l[0]) <= 1 && Math.abs(b - l[1]) <= 2) return Kind.FOOT;
        }
        // braces from the legs to the belly
        for (int s = -1; s <= 1; s += 2) {
            if (b == 14 && crosses(x, y, 0, new double[] {4 * s, 4.5, 0}, new double[] {s, 7.5, 0}) || b == 23 && crosses(x, y, 0, new double[] {4 * s, 4.5, 0}, new double[] {s, 7.5, 0})) return Kind.FRAME;
            if (a == b && crosses(x, y, 0, new double[] {6 * s, 3.5, 0}, new double[] {2 * s, 7.5, 0})) return Kind.FRAME;
        }
        if (a == 0 && b == 0 && y == FLOOR - 3) return Kind.LAMP;
        return Kind.NONE;
    }

    // ---- the wheel over the dead geyser ----------------------------------------------------------------------------

    private static Kind wheel(int x, int y, int z) {
        int dx = x - WHEEL_X, dz = z - WHEEL_Z;
        // the cable home: along the ground to a leg of the hall and up it
        if (y == 0 && (z == WHEEL_Z && x > WHEEL_X + 3 && x <= -9 || x == -9 && z >= WHEEL_Z && z <= -6 || z == -6 && x >= -9 && x < -7)) return Kind.CABLE;
        if (x == -7 && z == -6 && y > 0 && y < FLOOR - 1) return Kind.CABLE;
        double d = Math.hypot(dx, dz);
        if (d > 7) return Kind.NONE;
        if (dx == 0 && dz == 0) {
            if (y == WHEEL_Y) return Kind.WHEEL;
            if (y == WHEEL_Y + 2) return Kind.FRAME;
            if (y == WHEEL_Y + 1) return Kind.LEG;
            if (y >= HOLE && y < 0) return y == -1 ? Kind.CLEAR : Kind.AIR;
        }
        if (y < 0 && y >= HOLE - 2 && d < 3.5) return y == -1 ? d < 1.5 ? Kind.FRAME : Kind.HULL : Kind.WATER_ICE;
        for (int i = 0; i < 4; i++) { // four legs, bent in over the wheel
            int sx = i < 2 ? 1 : -1, sz = (i & 1) == 0 ? 1 : -1;
            if (dx * sx == 4 && dz * sz == 4 && y >= 0 && y <= WHEEL_Y + 1) return y == 0 ? Kind.HULL : Kind.FRAME;
            if (dx * sx == dz * sz && dx * sx > 0 && dx * sx < 4 && y == WHEEL_Y + 2) return Kind.FRAME;
            if (dx * sx + 1 == dz * sz && dx * sx >= 0 && dx * sx < 4 && y == WHEEL_Y + 2) return Kind.FRAME;
        }
        if (dx == 4 && dz == 0 && y == 0) return Kind.CABLE;
        if (dx == 3 && dz == 3 && y == 0) return Kind.BARREL_ICE;
        return Kind.NONE;
    }

    // ---- the ship's grave ------------------------------------------------------------------------------------------

    /** Depth of the hollow, 0 at its edge. */
    static double pit(double x, double z) {
        double t = Math.hypot((x - PIT_X) / PIT_LONG, (z - PIT_Z) / PIT_WIDE) + 0.09 * Math.sin(x * 0.9 + z * 0.4) * Math.cos(z * 0.8);
        return t >= 1 ? 0 : PIT_DEEP * Math.pow(1 - t * t, 0.45);
    }

    /** When a block of the ice over the ship goes off as gas, 0 to 1: from the top down, but not in layers. */
    public static double goes(int x, int y, int z) {
        return 0.6 * hash(144, x, y, z, 0) - 0.4 * y / (PIT_DEEP + 1);
    }

    private static Kind pit(int x, int y, int z) {
        double deep = pit(x, z);
        if (y < 0 && deep > 0 && -y <= deep + 2) return -y <= deep ? Kind.CLEAR : Kind.SOOT;
        // a rope with lamps from the hall to the bow
        if (z == 0 && x > 9 && x <= ROPE_END && y >= 0 && y <= ROPE_Y) {
            if (x % 5 == 0) return y == ROPE_Y ? Kind.LAMP : Kind.POST;
            return y == ROPE_Y ? Kind.CHAIN_X : Kind.NONE;
        }
        return Kind.NONE;
    }

    // ---- the landing pad -------------------------------------------------------------------------------------------

    private static Kind pad(int x, int y, int z) {
        double d = Math.hypot(x - PAD_X, z - PAD_Z);
        if (y < 0 && y > -5) {
            if (y == -1 && d <= PAD) return d > PAD - 1 && Math.floorMod(x + z, 5) == 0 ? Kind.LAMP : d > PAD - 1.6 || d < 4.5 && d > 3.4 ? Kind.PAD_MARK : Kind.PAD;
            if (y == -1 && Math.abs(x) <= 1 && z > END + 10 && z < PAD_Z) return Kind.DECK;
            if (d < PAD + 5) return Kind.WATER_ICE;
        }
        // two round tanks on legs, the pipe to the pad
        for (int s = 0; s < 2; s++) {
            int tx = x - 16, tz = z - 48 - 8 * s, ty = y - 4;
            double t = Math.sqrt(tx * tx + ty * ty + tz * tz);
            if (t <= 3.3) return ty == 0 && t > 2.4 ? Kind.RED : Kind.TANK;
            if (Math.abs(tx) == 2 && Math.abs(tz) == 2 && y >= 0 && y < 4) return Kind.LEG;
            if (tz == 0 && y == 0 && tx < 0 && x > PAD_X + PAD - 1) return Kind.PIPE;
            if (tx == 0 && tz == 0 && y == 0) return Kind.PIPE;
        }
        for (int[] p : new int[][] {{-12, 45}, {12, 62}, {-12, 62}}) if (x == p[0] && z == p[1] && y >= 0 && y <= 5) return y == 5 ? Kind.LAMP : Kind.POST;
        return Kind.NONE;
    }
}
