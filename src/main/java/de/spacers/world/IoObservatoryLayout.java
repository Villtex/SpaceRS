package de.spacers.world;

/**
 * Plan of the volcano observatory on Loki's east rim (docs/planeten/io-vulkanwarte.md, Teil 13zk), pure arithmetic without Minecraft
 * classes. It stands in one fixed place, unturned: x east (the plain), -x west (the lake), z south, y up from the first air block
 * above the plain at the rim. A tower of three round storeys that sank into the lava lake: the measuring room above the plain,
 * the crew's storey level with it, and down a shaft the machine room under the surface of the lava, half of it caved in; over
 * everything the great shield against falling rock, from the roof the boom of the crane. The bridge to the plain is torn.
 */
public final class IoObservatoryLayout {
    public enum Kind {
        NONE, AIR, LAVA,
        /** Weathered copper plates, dark ribs, floor, glass; copper stairs: a skirt under an edge, a chamfer on top of one; copper slab, grate. */
        HULL, RIB, FLOOR, GLASS, SKIRT, CHAMFER, SLAB, GRATE,
        /** The shield: pale ceramic, its darker spokes, and what the rock left of it. */
        CERAMIC, SPOKE, SCORCHED, MAGMA,
        /** Red: the crane and the ring of the landing pad, nothing else. */
        ACCENT, PAD, BARS, ROD, LADDER, DOOR_LOWER, DOOR_UPPER,
        /** Copper bulb, off until the station has power. */
        LAMP,
        CABLE, AIR_GENERATOR, CONSOLE, SEISMOGRAPH, CASING, PORT, GEOTHERMAL, PROBE,
        BED_FOOT, BED_HEAD, LECTERN, CARPET, CAULDRON, ANVIL, POT, SPAWNER,
        /** Desk top and the instruments standing on it. */
        DESK, PANEL,
        /** Filled down to the ground. */
        LEG,
        CHEST_FIELD, CHEST_LOG, CHEST_SUPPLIES, CHEST_SAMPLES, CHEST_TOOLS, CHEST_CORE
    }

    /** Everything lies within WEST and EAST of the anchor along x, SIDE along z, and UP above it. */
    public static final int WEST = 50, EAST = 27, SIDE = 18, UP = 27;
    /** Centres of the storeys and their radius (air); the machine room is wider. */
    static final int TOP_X = -21, MID_X = -23, LOW_X = -30;
    static final double R = 5.5, LOW_R = 7.5, WALL = 1.05;
    /** The ladder from the machine room to the measuring room, the cable beside it (z + 1). */
    static final int SHAFT_X = -26;
    /** Floors: standing height of the upper storeys, each 5 high. */
    static final int MID_Y = 0, TOP_Y = 7;
    static final int CONSOLE_X = SHAFT_X, CONSOLE_Y = TOP_Y, CONSOLE_Z = 2, SAMPLES_X = SHAFT_X + 1, SAMPLES_Z = 3;
    /** Where the crane's probe rests, under the end of its boom. */
    static final int TIP_X = -47, TIP_Y = 13, TIP_Z = 0;
    /** The bridge: its last block on the plain's side and on the tower's. */
    static final int GAP_EAST = -3, GAP_WEST = -12;
    /** The generator's controller, facing north; its lava pit lies under it. Three of its casings are missing. */
    static final int GEN_X = LOW_X - 1, GEN_Z = 2;
    static final int PAD_X = 17;

    final long seed;
    /** First air above the lava, from the anchor (negative). */
    final int lake;

    public IoObservatoryLayout(long seed, int lake) {
        this.seed = seed;
        this.lake = lake;
    }

    /** Standing height in the machine room; the lava outside reaches 5 above it. */
    int low() {
        return this.lake - 5;
    }

    /** The block at (x, y, z) from the anchor; NONE leaves the world as it is. */
    public Kind kind(int x, int y, int z) {
        Kind k = power(x, y, z);
        if (k == Kind.NONE) k = shaft(x, y, z);
        if (k == Kind.NONE) k = top(x - TOP_X, y - TOP_Y, z);
        if (k == Kind.NONE) k = mid(x - MID_X, y - MID_Y, z);
        if (k == Kind.NONE) k = low(x - LOW_X, y - low(), z);
        if (k == Kind.NONE) k = crane(x, y, z);
        if (k == Kind.NONE) k = shield(x - TOP_X, y, z);
        if (k == Kind.NONE) k = bridge(x, y, z);
        if (k == Kind.NONE) k = legs(x, y, z);
        if (k == Kind.NONE) k = field(x, y, z);
        return k;
    }

    /** Facing of directed blocks: 0 south (+z), 1 west, 2 north, 3 east (Minecraft's 2D data values). */
    public int facing(int x, int y, int z) {
        Kind k = kind(x, y, z);
        return switch (k) {
            case SKIRT, CHAMFER -> { // rises towards the axis it runs round
                int cx = y > TOP_Y - 2 ? TOP_X : y > this.lake + 3 ? MID_X : LOW_X;
                yield Math.abs(x - cx) >= Math.abs(z) ? x > cx ? 1 : 3 : z > 0 ? 2 : 0;
            }
            case LADDER, CONSOLE, DOOR_LOWER, DOOR_UPPER -> x == LOW_X && k != Kind.LADDER ? 2 : 3;
            case GEOTHERMAL, BED_FOOT, BED_HEAD, CHEST_SAMPLES, CHEST_TOOLS -> 2;
            case CHEST_SUPPLIES, CHEST_FIELD -> 1;
            default -> 0;
        };
    }

    // ---- power -------------------------------------------------------------------------------------------------

    /** Generator, cable, console and instruments win over everything else. The cable runs inside the rooms: through a wall it would let the air out. */
    private Kind power(int x, int y, int z) {
        int m = y - low(), gx = x - GEN_X, gz = z - GEN_Z;
        if (Math.abs(gx) <= 1 && gz >= 0 && gz <= 2) {
            if (m == -1) return Kind.LAVA;
            if (m == 0) {
                if (gz == 0 && gx >= 0) return gx == 0 ? Kind.GEOTHERMAL : Kind.PORT;
                return gx == -1 && gz <= 1 ? Kind.AIR : Kind.CASING; // two missing: the glow of the pit shows
            }
            if (gx == 0 && gz == 1 && m > 0 && m <= 3) return m == 3 ? Kind.AIR : Kind.CASING; // and one on top
        }
        if (x == CONSOLE_X && y == CONSOLE_Y && z == CONSOLE_Z) return Kind.CONSOLE;
        if (x == SHAFT_X + 1 && z == 1) {
            if (y == TOP_Y) return Kind.SEISMOGRAPH;
            if (y == MID_Y - 1) return Kind.AIR_GENERATOR; // in the crew's floor, the cable beside it
        }
        boolean cable = x == SHAFT_X && z == 1 && y >= low() && y <= TOP_Y || m == 0 && z == 1 && x > GEN_X && x < SHAFT_X;
        return cable ? Kind.CABLE : Kind.NONE;
    }

    // ---- the tower ---------------------------------------------------------------------------------------------

    /** Ladder and its post through all storeys; between the crew's and the machine room a square tube of its own. */
    private Kind shaft(int x, int y, int z) {
        int dx = x - SHAFT_X;
        if (y < low() || y > TOP_Y + 4) return Kind.NONE;
        if (dx == 0 && z == 0 && y <= TOP_Y) return Kind.LADDER;
        if (dx == -1 && z == 0) return Kind.RIB;
        if (y > MID_Y - 3 || y < this.lake + 2) return Kind.NONE;
        if ((dx == 0 || dx == 1) && (z == 0 || z == 1)) return Kind.AIR;
        int ex = dx < 0 ? -dx : dx - 1, ez = z < 0 ? -z : z - 1; // 1 = wall, 2 = the rings round it
        boolean ring = Math.floorMod(y, 7) == 3;
        if (ex <= 1 && ez <= 1) return ex + ez == 2 ? Kind.RIB : ring && dx == 1 ? Kind.LAMP : dx == 2 && !ring ? Kind.GLASS : Kind.HULL;
        return ring && ex <= 2 && ez <= 2 && ex + ez < 4 ? Kind.SLAB : Kind.NONE;
    }

    /** Ribs every 45 degrees round a storey. */
    private static boolean rib(int dx, int dz) {
        double a = Math.atan2(dz, dx) * 4 / Math.PI;
        return Math.abs(a - Math.rint(a)) * Math.hypot(dx, dz) * Math.PI / 4 < 0.6;
    }

    /** The measuring room: glass all round, the roof with its vents and the mast of the shield. */
    private Kind top(int dx, int m, int z) {
        double r = Math.hypot(dx, z);
        if (m >= 0 && m < 5) {
            if (r > R + WALL) return Kind.NONE;
            if (r > R) return rib(dx, z) ? Kind.RIB : m >= 1 && m <= 3 ? Kind.GLASS : Kind.HULL;
            if (r == 0) return Kind.RIB; // under the mast
            boolean desk = r > 4.3 && Math.abs(z) >= 3 && dx > SAMPLES_X - TOP_X || r == 1;
            if (m == 1) return desk && unit(dx, z, 4) < 0.45 ? Kind.PANEL : Kind.AIR;
            if (m > 0) return Kind.AIR;
            if (desk) return Kind.DESK;
            if (dx == SAMPLES_X - TOP_X && z == SAMPLES_Z) return Kind.CHEST_SAMPLES;
            if (dx == 4 && Math.abs(z) == 2) return Kind.POT;
            return dx == 3 && z == 0 ? Kind.LECTERN : Kind.AIR;
        }
        if (m == -1) return r <= R + WALL ? Kind.FLOOR : r <= R + 2.1 ? Kind.SKIRT : Kind.NONE;
        if (m == 5) return Math.abs(dx) == 3 && Math.abs(z) == 3 || r == 0 ? Kind.LAMP : r <= R + WALL ? Kind.HULL : r <= R + 2.1 ? Kind.CHAMFER : Kind.NONE;
        if (m == 6) return r <= 1.1 ? Kind.RIB : r <= 3.7 ? Kind.HULL : r <= 4.8 ? Kind.CHAMFER : Kind.NONE;
        if (m == 7 && dx == 2 && Math.abs(z) == 2) return Kind.GRATE;
        // a rock that came through the shield, stuck in the roof
        if (m == 7 && dx >= -3 && dx <= -2 && z >= 2 && z <= 3 || m == 8 && dx == -3 && z == 3) return m == 7 && dx == -2 && z == 2 ? Kind.MAGMA : Kind.SCORCHED;
        return m > 6 && y(m) <= shieldY(0) && r <= 1.1 ? Kind.RIB : Kind.NONE; // the mast
    }

    private static int y(int m) {
        return m + TOP_Y;
    }

    /** Where the crew lived: beds to the south, the log to the north, the door to the bridge in the east. */
    private Kind mid(int dx, int m, int z) {
        double r = Math.hypot(dx, z);
        if (m >= 0 && m < 5) {
            if (r > R + WALL) return Kind.NONE;
            if (r > R) {
                if (dx == 6 && z == 0 && m <= 1) return m == 0 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
                if (dx == 6 && Math.abs(z) <= 1 && m <= 2) return Kind.RIB;
                return rib(dx, z) ? Kind.RIB : m >= 1 && m <= 2 ? Kind.GLASS : Kind.HULL;
            }
            if (m > 0) return Kind.AIR;
            if ((dx == 0 || dx == 2) && z >= 3 && z <= 4) return z == 3 ? Kind.BED_HEAD : Kind.BED_FOOT;
            if (z == -4 && dx >= -1 && dx <= 2) return dx == 0 ? Kind.LECTERN : dx == -1 ? Kind.CHEST_LOG : dx == 1 ? Kind.CAULDRON : Kind.POT;
            if (dx == 4 && z == -3) return Kind.CHEST_SUPPLIES;
            return Math.abs(dx - 1) <= 1 && Math.abs(z) <= 1 ? Kind.CARPET : Kind.AIR;
        }
        if (m == 5) return Math.abs(dx) == 3 && Math.abs(z) == 3 ? Kind.LAMP : r <= R + WALL ? Kind.HULL : Kind.NONE;
        if (m == -1) return r <= R + WALL ? Kind.FLOOR : r <= R + 2.1 ? Kind.SLAB : Kind.NONE;
        return m == -2 ? r <= R ? Kind.RIB : r <= R + WALL ? Kind.SKIRT : Kind.NONE : Kind.NONE;
    }

    /** The machine room, its floor on the bottom of the lake: glass to the south with the lava behind it; north of a bulkhead it caved in. */
    private Kind low(int dx, int m, int z) {
        double r = Math.hypot(dx, z);
        if (m == -1 || m == -2) return r <= LOW_R + WALL ? m == -1 ? Kind.FLOOR : Kind.RIB : Kind.NONE;
        if (m == 5) return dx == 1 && z == 5 || dx == -4 && z == 0 || dx == 5 && z == 4 ? Kind.LAMP : r <= LOW_R + WALL ? Kind.HULL : r <= LOW_R + 2.1 ? Kind.CHAMFER : Kind.NONE;
        if (m == 6) return r <= 4.7 ? Kind.HULL : r <= 5.8 ? Kind.CHAMFER : Kind.NONE;
        if (m < 0 || m > 5 || r > LOW_R + WALL) return Kind.NONE;
        if (z <= -3) return caved(dx, m, z, r);
        if (r > LOW_R) return rib(dx, z) ? Kind.RIB : m >= 1 && m <= 3 && z >= 0 ? Kind.GLASS : Kind.HULL;
        if (z == -2) return dx == 0 && m <= 1 ? m == 0 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER : Math.abs(dx) <= 1 && m <= 2 ? Kind.RIB : Kind.HULL;
        if (m == 0 && dx == 6 && z == 3) return Kind.CHEST_TOOLS;
        if (m == 0 && dx == 5 && z == 4) return Kind.ANVIL;
        return Kind.AIR;
    }

    /** Lava that broke in and set, a hollow left in it with the spawner and the last chest. */
    private Kind caved(int dx, int m, int z, double r) {
        if (dx == 0 && z == -3 && m <= 1) return Kind.AIR;
        if (dx * dx / 10.0 + (z + 5) * (z + 5) / 4.2 + m * m / 8.0 < 1) {
            if (m == 0 && z == -5 && dx == -1) return Kind.SPAWNER; // ember stars (13zl)
            return m == 0 && z == -6 && dx == 1 ? Kind.CHEST_CORE : Kind.AIR;
        }
        if (r > LOW_R && unit(dx * 31 + m, z, 1) < 0.45) return Kind.HULL;
        return r <= LOW_R && unit(dx * 31 + m, z, 2) < 0.14 ? Kind.MAGMA : Kind.SCORCHED;
    }

    // ---- shield, crane, legs -----------------------------------------------------------------------------------

    /** Height of the shield at r blocks from the mast. */
    private static int shieldY(double r) {
        return 26 - (int) Math.round(r * r / 38);
    }

    private static Kind shield(int dx, int y, int z) {
        double r = Math.hypot(dx, z);
        if (r > 12.4 || y > UP || y < 19) return Kind.NONE;
        double hole = Math.min(Math.hypot(dx + 6, z - 5) - 2.4, Math.hypot(dx - 6, z + 7) - 1.8); // where rocks went through
        int at = shieldY(r);
        if (y == at) return hole < 0 ? Kind.NONE : hole < 1.1 ? Kind.SCORCHED : r > 11.4 ? Kind.HULL : rib(dx, z) ? Kind.SPOKE : Kind.CERAMIC;
        return y == at - 1 && r <= 9.5 && rib(dx, z) && hole >= 1.1 ? Kind.RIB : Kind.NONE;
    }

    /** The crane: a red lattice boom out over the lake, held by a stay from the mast, a weight at its other end; the probe at rest. */
    private static Kind crane(int x, int y, int z) {
        if (x == TIP_X && y == TIP_Y && z == TIP_Z) return Kind.PROBE;
        if (x >= -19 && x <= -17 && y >= 14 && y <= 16 && Math.abs(z) <= 1) return Kind.RIB;
        if (z != 0) return Kind.NONE;
        if (x >= TIP_X - 1 && x <= -17) {
            if (y == 14) return Kind.ACCENT;
            if (y == 16 && x >= TIP_X + 3 || y == 15 && (x == TIP_X + 2 || Math.floorMod(x, 3) == 0 && x > TIP_X + 2)) return Kind.ACCENT;
        }
        return JupiterArt.crosses(x, y, z, new double[] {TOP_X - 1, 21, 0}, new double[] {-41, 17, 0}) ? Kind.BARS : Kind.NONE;
    }

    /** Four legs it once stood on, spread to the lake's bottom; the north-western one is broken off. */
    private Kind legs(int x, int y, int z) {
        if (y > -3 || y < low()) return Kind.NONE;
        int end = low();
        if (JupiterArt.crosses(x, y, z, new double[] {MID_X - 4, -3, 4}, new double[] {LOW_X - 11, end, 10})
                || JupiterArt.crosses(x, y, z, new double[] {MID_X + 4, -3, 4}, new double[] {MID_X + 7, end, 9})
                || JupiterArt.crosses(x, y, z, new double[] {MID_X + 4, -3, -4}, new double[] {MID_X + 7, end, -9})
                || (y > -9 || y < this.lake + 3) && JupiterArt.crosses(x, y, z, new double[] {MID_X - 4, -3, -4}, new double[] {LOW_X - 11, end, -10})) return Kind.RIB;
        return Kind.NONE;
    }

    // ---- bridge and plain --------------------------------------------------------------------------------------

    private Kind bridge(int x, int y, int z) {
        int az = Math.abs(z);
        if (x >= GAP_EAST && x <= 0 || x <= GAP_WEST && x > MID_X + 6) {
            int torn = x == GAP_EAST || x == GAP_WEST ? 0 : 2; // the broken ends: only the middle plank reaches so far
            if (y == -1 && az <= torn) return az == 2 ? Kind.SLAB : Kind.GRATE;
            if (y == 0 && az == 2 && torn == 2) return Kind.BARS;
            if (y >= 0 && y <= 3 && az <= 1) return Kind.AIR;
            if (y == -2 && z == 0 && torn == 2) return Kind.RIB;
        }
        if (JupiterArt.crosses(x, y, z, new double[] {0, -7, 0}, new double[] {-2, -2, 0}) && y < -1) return Kind.RIB;
        // two pylons where the bridge leaves the plain
        if (x == 1 && az == 3 && y >= 0 && y <= 4) return y == 4 ? Kind.LAMP : Kind.RIB;
        return x == 1 && az == 3 && y == 5 ? Kind.SLAB : Kind.NONE;
    }

    /** On the plain: path, landing pad, instruments, a rover. */
    private Kind field(int x, int y, int z) {
        double r = Math.hypot(x - PAD_X, z);
        if (r <= 8.5) {
            if (y == -1) return r > 7.3 ? Kind.ACCENT : Kind.PAD;
            if (y >= 0 && y <= 6) return Kind.AIR;
        }
        if (y == -1 && x > 0 && x <= 9 && Math.abs(z) <= 1) return Math.abs(z) == 1 && unit(x, z, 3) < 0.4 ? Kind.NONE : Kind.GRATE;
        for (int i = 0; i < 8; i++) {
            if (i == 4) continue; // the way from the bridge
            double t = i * Math.PI / 4;
            if (x == PAD_X + (int) Math.round(9.6 * Math.cos(t)) && z == (int) Math.round(9.6 * Math.sin(t)) && (y == 0 || y == 1)) return y == 0 ? Kind.LEG : Kind.LAMP;
        }
        // measuring masts, the box of the crew that kept them
        if (x == 5 && z == -9 || x == 3 && z == 10 || x == 9 && z == 13) return y == 0 ? Kind.LEG : y == 1 || y == 2 ? Kind.RIB : y == 3 ? Kind.ROD : Kind.NONE;
        if (y == 0 && x == 4 && z == -5) return Kind.CHEST_FIELD;
        int u = x - 8, w = z + 16; // the rover: chassis, cab, mast
        if (u >= 0 && u <= 4 && w >= 0 && w <= 2) {
            if (y == 0) return (u == 0 || u == 4) && w != 1 ? Kind.RIB : u > 0 && u < 4 ? Kind.HULL : Kind.NONE;
            if (y == 1) return u == 3 ? Kind.GLASS : u >= 1 ? Kind.HULL : Kind.SLAB;
            return y == 2 && u == 1 && w == 1 ? Kind.ROD : Kind.NONE;
        }
        return Kind.NONE;
    }

    private double unit(int x, int z, int salt) {
        return CallistoBaseLayout.unit(this.seed, x, z, salt);
    }
}
