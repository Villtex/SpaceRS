package de.spacers.world;

/**
 * Plan of the drilling station on Europa (docs/planeten/europa-bohrstation.md, Teil 13zh), pure arithmetic without Minecraft
 * classes. It stands in one fixed place, unturned: x east, z south, y up from the first air block above the ice at the
 * shaft's centre. Parts: a deck on legs with the derrick over the shaft and a crew pod beside it, landing pad, solar field
 * with a torn cable; the shaft through the ice, frozen shut halfway; at its foot an airlock corridor and a ladder down
 * into the base, four pressure spheres hanging under the ice (lock with the moon pool, crew, lab with the glass dome and the
 * sonar, and a torn, flooded one); a chain of lights from there to a diving bell above the sea floor.
 */
public final class EuropaStationLayout {
    public enum Kind {
        NONE, AIR, WATER,
        /** White pressure shell, casing, floor, dark frame, the yellow accent, bare titanium, copper of the melting head. */
        SHELL, HULL, FLOOR, FRAME, ACCENT, GLASS, TITANIUM, COPPER,
        /** The shaft's wall: Europa ice and salt veins; the ice it froze shut with; snow blown onto the deck. */
        ICE, SALT, PLUG, SNOW,
        PAD, SLAB, STEP, LADDER, DOOR_LOWER, DOOR_UPPER,
        /** Copper bulb, off until the station has power; sea lantern, always on; red torch on top of the derrick. */
        LAMP, LIGHT, TORCH,
        CHAIN, CHAIN_WET, BARS, BARS_WET,
        CABLE, BATTERY, GENERATOR, SOLAR, CONSOLE, SONAR,
        BED_FOOT, BED_HEAD, BARREL, CARPET, LECTERN, BREWING, CRAFTING, SPAWNER, REEL, COIL,
        /** Legs filled down to the ground, struts filled up to the ice. */
        LEG, STRUT,
        CHEST_SUPPLIES, CHEST_LOG, CHEST_LAB, CHEST_TOOLS, CHEST_BELL
    }

    /** Everything lies within REACH blocks of the anchor horizontally and UP above it. */
    public static final int REACH = 38, UP = 37;
    /** The control console, seen from the shaft's centre; the ladder in the shaft. */
    static final int CONSOLE_X = 4, CONSOLE_Y = 3, CONSOLE_Z = -2, LADDER_Z = 2;
    static final double SHAFT_R2 = 6.25;
    /** Pressure spheres: air within AIR_R, shell within SHELL_R; floor FLOOR_DY below the centre. */
    static final double AIR_R = 5.05, SHELL_R = 6.1;
    static final int FLOOR_DY = -3;
    static final int LOCK_X = 12, DOME_X = 29, CREW_Z = -17, WRECK_Z = 17, POD_X = -17, POD_Y = 5, BELL_X = LOCK_X + 1, PAD_X = 27;
    /** Rows of the solar field, their cable between them; the cells torn out of the cable towards the deck. */
    static final int FIELD_Z = 17, GAP_Z = 11;

    enum Ball { LOCK, CREW, DOME, WRECK, POD }

    final long seed;
    /** Relative to the anchor: lowest ice block, first water above the sea floor. */
    final int under, ground;
    /** Shaft bottom (standing height), sphere centres, diving bell centre, top and bottom of the frozen plug. */
    final int foot, centre, bell, plugTop, plugEnd;

    /** @param under lowest ice block and @param ground top of the sea floor, both from the anchor's height (negative) */
    public EuropaStationLayout(long seed, int under, int ground) {
        this.seed = seed;
        this.under = under;
        this.ground = ground;
        this.foot = under + 6;
        this.centre = under - 9;
        this.bell = ground + 8;
        this.plugTop = under / 2 + 4;
        this.plugEnd = this.plugTop - 8;
    }

    /** The block at (x, y, z) from the anchor; NONE leaves the world as it is. */
    public Kind kind(int x, int y, int z) {
        Kind k = power(x, y, z);
        if (k == Kind.NONE) k = lights(x, y, z);
        if (k == Kind.NONE) k = airlock(x, y, z);
        if (k == Kind.NONE) k = base(x, y, z);
        if (k == Kind.NONE) k = bell(x, y, z);
        if (k == Kind.NONE) k = shaft(x, y, z);
        if (k == Kind.NONE) k = derrick(x, y, z);
        if (k == Kind.NONE) k = pod(x, y, z);
        if (k == Kind.NONE) k = deck(x, y, z);
        if (k == Kind.NONE) k = field(x, y, z);
        return k;
    }

    /** Facing of directed blocks: 0 south (+z), 1 west, 2 north, 3 east (Minecraft's 2D data values). */
    public int facing(int x, int y, int z) {
        return switch (kind(x, y, z)) {
            case DOOR_LOWER, DOOR_UPPER -> z == 0 ? 3 : 0;
            case BED_FOOT, BED_HEAD -> x < 0 ? 1 : 2;
            case LADDER -> x == 0 ? 2 : 3;
            case BATTERY -> y > this.bell ? 3 : 1;
            case STEP -> 1;
            case CONSOLE, CHEST_BELL -> 3;
            default -> 0;
        };
    }

    // ---- power -------------------------------------------------------------------------------------------------

    /** Cable, batteries, generators, console and sonar win over everything else. */
    private Kind power(int x, int y, int z) {
        int floor = this.centre + FLOOR_DY, low = this.centre - 7;
        if (x == CONSOLE_X && y == CONSOLE_Y && z == CONSOLE_Z) return Kind.CONSOLE;
        if (x == DOME_X && y == this.centre - 6 && z == 0) return Kind.SONAR;
        // each battery lies in the shell and pushes into the generator beside it, which fills the room above
        if (z == -2 && y == floor && (x == LOCK_X - 5 || x == LOCK_X - 4)) return x == LOCK_X - 5 ? Kind.BATTERY : Kind.GENERATOR;
        if (z == -2 && y == this.bell - 2 && (x == BELL_X + 4 || x == BELL_X + 3)) return x == BELL_X + 4 ? Kind.BATTERY : Kind.GENERATOR;
        boolean cable = y == 0 && z == FIELD_Z && x >= -10 && x <= CONSOLE_X                                  // between the panels
                || y == 0 && x == CONSOLE_X && z >= CONSOLE_Z && z < FIELD_Z && z != GAP_Z && z != GAP_Z + 1   // to the deck, torn
                || x == CONSOLE_X && z == CONSOLE_Z && y >= 0 && y < CONSOLE_Y                                 // up to the console
                || y == 0 && z == -2 && x >= 2 && x < CONSOLE_X
                || x == 2 && z == -2 && y <= 0 && y >= floor                                                   // down in the shaft's wall
                || y == floor && z == -2 && x >= 2 && x < LOCK_X - 5                                           // to the lock's battery
                || x == LOCK_X - 6 && z == -2 && y <= floor && y >= low                                        // under the spheres to the sonar
                || y == low && z == -2 && x >= LOCK_X - 6 && x <= DOME_X
                || y == low && x == DOME_X && z >= -2 && z <= 0
                || x == BELL_X + 5 && z == -2 && y <= low && y >= this.bell - 2;                               // down to the diving bell
        return cable ? Kind.CABLE : Kind.NONE;
    }

    /** The chain of lights from the lock's belly to the bell's shoulder. */
    private Kind lights(int x, int y, int z) {
        if (x != LOCK_X + 4 || z != 0 || y > this.centre - 5 || y < this.bell + 5) return Kind.NONE;
        return (this.centre - 5 - y) % 9 == 4 ? Kind.LIGHT : Kind.CHAIN_WET;
    }

    // ---- shaft and airlock -------------------------------------------------------------------------------------

    private Kind shaft(int x, int y, int z) {
        double r2 = x * x + z * z;
        if (r2 > 13 || y > 2 || y < this.foot - 1) return Kind.NONE;
        if (r2 <= SHAFT_R2) {
            if (y == this.foot - 1) return Kind.FLOOR;
            if (y <= this.plugTop && y >= this.plugEnd) return Kind.PLUG;
            if (x == 0 && z == LADDER_Z) return Kind.LADDER;
            if (x == 0 && z == 0 && y > this.plugTop) return y == this.plugTop + 1 ? Kind.COPPER : y == this.plugTop + 2 ? Kind.TITANIUM : Kind.CHAIN;
            return Kind.AIR;
        }
        if (y == 2) return Kind.ACCENT;
        if (y >= 0) return Kind.HULL;
        if (Math.floorMod(y, 6) == 0) return Math.abs(x) == 3 && z == 0 ? Kind.LAMP : Kind.TITANIUM;
        int sector = (int) Math.floor((Math.atan2(z, x) / Math.PI + 1) * 9 + 0.07 * y); // salt veins, slanting
        return unit(sector, 0, 1) < 0.3 ? Kind.SALT : Kind.ICE;
    }

    /** At the shaft's foot: two pressure doors, then the ladder down through the ice into the lock. */
    private Kind airlock(int x, int y, int z) {
        int a = Math.abs(z), well = LOCK_X - 4;
        if (x >= 3 && x <= well + 1 && a <= 1 && y >= this.foot - 1 && y <= this.foot + 2) {
            if (a == 0 && x <= well && (y == this.foot || y == this.foot + 1)) {
                if (x == 3 || x == 6) return y == this.foot ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
                return Kind.AIR;
            }
            if (a == 0 && x == well && y == this.foot - 1) return Kind.LADDER;
            return x == 3 || x == 6 || y == this.foot - 1 ? Kind.FRAME : Kind.HULL;
        }
        if (y < this.foot - 1 && y > this.centre + FLOOR_DY && Math.abs(x - well) <= 1 && a <= 1) {
            if (a == 0 && x == well) return Kind.LADDER;
            if (a == 0 && x == well - 1) return Kind.FRAME; // what the ladder hangs on
            return dist(Ball.LOCK, x, y, z) > AIR_R ? Kind.HULL : Kind.NONE;
        }
        return Kind.NONE;
    }

    // ---- the spheres under the ice ------------------------------------------------------------------------------

    private double dist(Ball b, int x, int y, int z) {
        int dx = x - (b == Ball.DOME ? DOME_X : b == Ball.POD ? POD_X : LOCK_X), dy = y - (b == Ball.POD ? POD_Y : this.centre);
        int dz = z - (b == Ball.CREW ? CREW_Z : b == Ball.WRECK ? WRECK_Z : 0);
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    private Kind base(int x, int y, int z) {
        int m = y - this.centre;
        if (m > this.under + 2 - this.centre || m < -7) return Kind.NONE;
        if (dist(Ball.LOCK, x, y, z) <= AIR_R) return lock(x - LOCK_X, m, z);
        if (dist(Ball.CREW, x, y, z) <= AIR_R) return crew(x - LOCK_X, m, z - CREW_Z);
        if (dist(Ball.DOME, x, y, z) <= AIR_R) return dome(x - DOME_X, m, z);
        if (dist(Ball.WRECK, x, y, z) <= AIR_R) return wreck(x - LOCK_X, m, z - WRECK_Z);
        // the moon pool goes on through the ballast and out of the shell
        if (m < FLOOR_DY && m >= -6 && pool(x - LOCK_X, z)) return Kind.WATER;
        Kind k = tubes(x, m, z);
        if (k != Kind.NONE) return k;
        for (Ball b : new Ball[] {Ball.LOCK, Ball.CREW, Ball.DOME, Ball.WRECK})
            if (dist(b, x, y, z) <= SHELL_R) return shell(b, x - (b == Ball.DOME ? DOME_X : LOCK_X), m, z - (b == Ball.CREW ? CREW_Z : b == Ball.WRECK ? WRECK_Z : 0));
        for (Ball b : new Ball[] {Ball.LOCK, Ball.CREW, Ball.DOME, Ball.WRECK}) {
            int dx = x - (b == Ball.DOME ? DOME_X : LOCK_X), dz = z - (b == Ball.CREW ? CREW_Z : b == Ball.WRECK ? WRECK_Z : 0);
            if (Math.abs(dx) == 3 && Math.abs(dz) == 3 && m >= 5) return Kind.STRUT;
        }
        return Kind.NONE;
    }

    private Kind shell(Ball b, int dx, int m, int dz) {
        int ax = Math.abs(dx), az = Math.abs(dz);
        if (b == Ball.WRECK && dz > -3 && unit(dx * 31 + m, dz, 2) < 0.12 + 0.09 * (dz + 3)) return Kind.WATER; // torn open to the south
        if (dx == 0 && m == 6 && dz == 0 || ax == 3 && az == 3 && m == 3) return Kind.LAMP;
        if (m == FLOOR_DY) return Kind.FRAME;
        if (b == Ball.DOME && m < FLOOR_DY) return dx == 0 || dz == 0 ? Kind.FRAME : Kind.GLASS;
        if (Math.abs(m) <= 1 && (ax <= 1 && az >= 5 || az <= 1 && ax >= 5)) return Kind.GLASS;
        if (Math.abs(m) <= 2 && (ax <= 2 && az >= 4 || az <= 2 && ax >= 4)) return Kind.FRAME; // round the windows
        return m >= 3 && (dx == 0 || dz == 0) ? Kind.FRAME : Kind.SHELL;
    }

    private static boolean pool(int dx, int dz) {
        return dx >= 0 && dx <= 2 && Math.abs(dz) <= 1;
    }

    /** Lock: the moon pool with its yellow rim, lockers in the corners. */
    private static Kind lock(int dx, int m, int dz) {
        if (m < FLOOR_DY) return pool(dx, dz) ? Kind.WATER : Kind.HULL; // ballast
        if (m == FLOOR_DY) return pool(dx, dz) ? Kind.WATER : Math.max(Math.abs(dx - 1), Math.abs(dz)) == 2 ? Kind.ACCENT : Kind.FLOOR;
        if (m == FLOOR_DY + 1 && Math.abs(dx) == 3 && Math.abs(dz) == 3) return Kind.BARREL;
        if (m == FLOOR_DY + 2 && dx == 3 && Math.abs(dz) == 3) return Kind.BARREL;
        return Kind.AIR;
    }

    /** Crew sphere: four beds, the log at the north window. */
    private static Kind crew(int dx, int m, int dz) {
        if (m < FLOOR_DY) return Kind.HULL;
        if (m == FLOOR_DY) return Kind.FLOOR;
        if (m == FLOOR_DY + 1) {
            if (Math.abs(dx) == 3 && dz >= -2 && dz <= 2 && dz != 0) return dz == -2 || dz == 1 ? Kind.BED_HEAD : Kind.BED_FOOT;
            if (dz == -4 && Math.abs(dx) <= 1) return dx == 0 ? Kind.LECTERN : dx == 1 ? Kind.CHEST_LOG : Kind.BARREL;
            if (dx == 0 && dz >= -3) return Kind.CARPET;
        }
        return Kind.AIR;
    }

    /** Lab: bench to the north, a glowing fish tank to the south, the hole in the floor to the glass dome and the sonar. */
    private static Kind dome(int dx, int m, int dz) {
        int ax = Math.abs(dx);
        if (m < FLOOR_DY) return Kind.AIR;
        if (m == FLOOR_DY) {
            if (dx == -1 && dz == 0) return Kind.LADDER;
            if (dx * dx + dz * dz < 2.5) return Kind.AIR;
            return dz == 4 && dx == 0 ? Kind.LIGHT : Kind.FLOOR;
        }
        if (dz == 4 && ax <= 1 && m <= FLOOR_DY + 2) return Kind.WATER;
        if (m <= FLOOR_DY + 2 && (dz == 3 && ax <= 1 || dz == 4 && ax == 2) || m == FLOOR_DY + 3 && dz == 4 && ax <= 1) return Kind.GLASS;
        if (m == FLOOR_DY + 1 && dz == -4) return dx == 0 ? Kind.CHEST_LAB : dx == -1 ? Kind.BREWING : dx == 1 ? Kind.CRAFTING : Kind.BARREL;
        return Kind.AIR;
    }

    private Kind wreck(int dx, int m, int dz) {
        if (m < FLOOR_DY) return unit(dx * 31 + m, dz, 3) < 0.7 ? Kind.HULL : Kind.WATER;
        if (m == FLOOR_DY) return unit(dx, dz, 4) < 0.12 + 0.05 * dz ? Kind.WATER : Kind.FLOOR;
        if (m == FLOOR_DY + 1) {
            if (dx == 0 && dz == 0) return Kind.SPAWNER; // empty until the creatures of the deep (13zi) nest here
            if (dx == -3 && dz == -2) return Kind.CHEST_TOOLS;
            if (dx == 3 && dz == -2) return Kind.BARREL;
            if (unit(dx, dz, 5) < 0.12) return Kind.BARS_WET;
        }
        return Kind.WATER;
    }

    /** Tubes from the lock to the other spheres; the one to the torn sphere is shut by a pressure door and flooded behind it. */
    private static Kind tubes(int x, int m, int z) {
        boolean east = x > LOCK_X && x < DOME_X && Math.abs(z) <= 2;
        int across = Math.abs(east ? z : x - LOCK_X), along = east ? x - LOCK_X : Math.abs(z);
        if (across > 2 || m < FLOOR_DY || m > 1 || along < 3 || along > 14) return Kind.NONE;
        if (across == 2 || m == FLOOR_DY || m == 1) {
            if (m == FLOOR_DY && across < 2) return Kind.FLOOR;
            if (m == 1 && across == 0 && (along == 6 || along == 11)) return Kind.LAMP;
            return along == 8 ? Kind.FRAME : across == 2 && m == -1 ? Kind.GLASS : Kind.SHELL;
        }
        if (!east && z == 7) return across == 0 && m <= -1 ? m == -2 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER : Kind.HULL;
        return !east && z > 7 ? Kind.WATER : Kind.AIR;
    }

    /** Diving bell above the sea floor: open at the bottom, on four legs. */
    private Kind bell(int x, int y, int z) {
        int dx = x - BELL_X, m = y - this.bell;
        double r = Math.sqrt(dx * dx + z * z), d = m > 0 ? Math.sqrt(r * r + m * m) : r;
        if (m == -3 && Math.abs(dx) == 3 && Math.abs(z) == 3) return Kind.LEG;
        if (m < -2 || d > 5.15) return Kind.NONE;
        if (d > 4.05) {
            if (m == -2) return Kind.FRAME;
            if (m == 5 && r == 0 || m == 2 && Math.abs(dx) == 3 && Math.abs(z) == 3) return Kind.LAMP;
            if (m <= 0 && (Math.abs(dx) <= 1 || Math.abs(z) <= 1)) return Kind.GLASS;
            return m == 1 || m == 5 || m > 1 && (dx == 0 || z == 0) ? Kind.FRAME : Kind.SHELL;
        }
        if (m == -2) return r < 2.1 ? Kind.WATER : r < 3 ? Kind.ACCENT : Kind.FLOOR;
        if (m == -1 && z == 0 && dx == -3) return Kind.CHEST_BELL;
        if (m == -1 && dx == 0 && Math.abs(z) == 3) return Kind.BARREL;
        return Kind.AIR;
    }

    // ---- on the ice --------------------------------------------------------------------------------------------

    /** Half the derrick's width at height y. */
    private static double half(double y) {
        return 7 - 5.5 * (y - 3) / 24;
    }

    /** Derrick: four leaning legs, belts of slabs, one brace a side and storey, the big sheave wheel, a red light on top. */
    private static Kind derrick(int x, int y, int z) {
        if (y < 3 || y > UP || Math.abs(x) > 8 || Math.abs(z) > 8) return Kind.NONE;
        if (y >= 28) {
            double ring = Math.hypot(x, y - 32);
            if (x == 0 && y == 36 && z == 0) return Kind.TORCH;
            if (z == 0 && ring < 0.5) return Kind.TITANIUM;
            if (z == 0 && ring > 2.5 && ring < 3.5) return Kind.FRAME;
            if (z == 0 && ring < 2.6 && (x == 0 || y == 32)) return Kind.BARS;
            if (Math.abs(z) == 1 && x == 0 && y >= 29 && y <= 32) return Kind.FRAME;
            return y == 28 && Math.abs(x) <= 2 && Math.abs(z) <= 2 ? Kind.FRAME : Kind.NONE;
        }
        if (x == 0 && z == 0) return y == 27 ? Kind.TITANIUM : Kind.CHAIN;
        for (int sx = -1; sx <= 1; sx += 2)
            for (int sz = -1; sz <= 1; sz += 2)
                if (JupiterArt.crosses(x, y, z, new double[] {7 * sx, 3, 7 * sz}, new double[] {1.5 * sx, 28, 1.5 * sz})) return Kind.FRAME;
        if (y == 9 || y == 15 || y == 21) {
            if (Math.max(Math.abs(x), Math.abs(z)) == (int) Math.round(half(y))) return Kind.SLAB;
        }
        for (int s = 0; s < 4; s++) { // storeys
            double y0 = 3 + 6 * s, y1 = y0 + 6, a = half(y0) - 0.5, b = half(y1) - 0.5;
            int turn = s % 2 == 0 ? 1 : -1;
            for (int side = -1; side <= 1; side += 2) {
                if (JupiterArt.crosses(x, y, z, new double[] {-a * turn, y0, side * a}, new double[] {b * turn, y1, side * b})
                        || JupiterArt.crosses(x, y, z, new double[] {side * a, y0, a * turn}, new double[] {side * b, y1, -b * turn})) return Kind.HULL;
            }
        }
        return Kind.NONE;
    }

    /** Crew pod: a sphere like those below, cut flat at the bottom, on legs beside the deck. */
    private Kind pod(int x, int y, int z) {
        double d = dist(Ball.POD, x, y, z);
        int dx = x - POD_X, m = y - POD_Y;
        if (y == 0 && Math.abs(dx) == 3 && Math.abs(z) == 3) return Kind.LEG;
        if (d > SHELL_R || m < -4 || dx == 6) return Kind.NONE;
        if (m == -4) return Kind.HULL;
        if (d > AIR_R) {
            if (dx == 5 && z == 0 && m <= -1 && m >= -2) return m == -2 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
            if (dx == 5) return Math.abs(z) <= 1 && m <= 0 && m > FLOOR_DY ? Kind.ACCENT : m == FLOOR_DY ? Kind.FRAME : Kind.SHELL;
            return shell(Ball.POD, dx, m, z);
        }
        if (m == FLOOR_DY) return Kind.FLOOR;
        if (m == FLOOR_DY + 1) {
            if (Math.abs(z) == 2 && (dx == -3 || dx == -2)) return dx == -3 ? Kind.BED_HEAD : Kind.BED_FOOT;
            if (z == -4 && Math.abs(dx) <= 1) return dx == 0 ? Kind.CHEST_SUPPLIES : dx == 1 ? Kind.CRAFTING : Kind.BARREL;
            if (z == 0 && dx >= -3) return Kind.CARPET;
        }
        return Kind.AIR;
    }

    /** Eight-sided deck on legs with a railing, stairs to the landing pad, the bridge to the pod, a cable reel. */
    private Kind deck(int x, int y, int z) {
        int ax = Math.abs(x), az = Math.abs(z), m = Math.max(ax, az), s = ax + az;
        if (x >= 11 && x <= 13 && az <= 1 && y >= 0 && y <= 5) return y == 13 - x ? Kind.STEP : y < 13 - x ? Kind.FRAME : Kind.AIR;
        if (x == -11 && az <= 1 && y == 2) return Kind.FLOOR;
        if (m > 10 || s > 14 || y < 0 || y > 6) return Kind.NONE;
        boolean edge = m == 10 || s >= 13;
        if (y == 2) return edge ? Kind.FRAME : Kind.FLOOR;
        if (y < 2) return y == 0 && (ax == 9 && az == 3 || ax == 3 && az == 9) ? Kind.LEG : y == 1 && (ax == 9 && az == 3 || ax == 3 && az == 9) ? Kind.FRAME : Kind.AIR;
        if (y == 3) {
            if (edge && !(ax == 10 && az <= 1)) return Kind.BARS;
            double r2 = x * x + z * z;
            if (r2 > SHAFT_R2 && r2 <= 13 && !(x == 0 && z > 0)) return Kind.BARS; // round the shaft, open at the ladder
        }
        int rx = x + 4, ry = y - 4, rz = z - 7; // cable reel
        if (Math.abs(rx) <= 1 && Math.abs(ry) <= 1 && Math.abs(rz) <= 1) return rx == 0 ? Kind.COIL : Kind.REEL;
        if (y == 3) {
            if (z == 6 && (x == 5 || x == 6) || x == 6 && z == 5) return Kind.BARREL;
            if (unit(x, z, 6) < 0.16) return Kind.SNOW;
        }
        return y == 4 && x == 6 && z == 6 ? Kind.BARREL : Kind.NONE;
    }

    /** Landing pad, solar field, the rover frozen into the ice. */
    private Kind field(int x, int y, int z) {
        double r = Math.hypot(x - PAD_X, z);
        if (r <= 8.5) {
            if (y == -1) return r > 7.3 ? Kind.ACCENT : Kind.PAD;
            if (y >= 0 && y <= 6) return Kind.AIR;
        }
        for (int i = 0; i < 8; i++) {
            if (i == 4) continue; // the way from the deck
            double t = i * Math.PI / 4;
            if (x == PAD_X + (int) Math.round(10 * Math.cos(t)) && z == (int) Math.round(10 * Math.sin(t)) && (y == 0 || y == 1)) return y == 0 ? Kind.LEG : Kind.LAMP;
        }
        if (y == 0 && Math.abs(z - FIELD_Z) == 1 && x >= -10 && x <= 0 && x % 2 == 0) return Kind.SOLAR;
        int u = x - 17, w = z + 15; // nose up, stern in the ice
        if (u >= 0 && u <= 4 && w >= 0 && w <= 2) {
            int base = u / 2 - 1;
            if (y == base || y == base + 1) return u == 4 && y == base + 1 ? Kind.GLASS : Kind.HULL;
            if (u == 0 && w == 1 && y == base + 2) return Kind.BARS;
        }
        return Kind.NONE;
    }

    private double unit(int x, int z, int salt) {
        return CallistoBaseLayout.unit(this.seed, x, z, salt);
    }
}
