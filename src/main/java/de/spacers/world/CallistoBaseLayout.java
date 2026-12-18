package de.spacers.world;

/**
 * Plan of the abandoned research base on Callisto and of its small survey outposts
 * (docs/planeten/kallisto-forschungsbasis.md, Teil 13zb), pure arithmetic without Minecraft classes. The base stands in
 * one fixed place, unturned: x east (towards Jupiter), z south, y up from the first air block above the ground at the
 * landing pad's centre. Parts: landing pad (0, 0); hub (HUB_X, 0) with an airlock porch towards the pad; the living tube
 * north of the hub ending in the radio room; the lab tube west of it, sealed off by a bulkhead from its far end, which an
 * impact tore open; the fusion reactor to the south with the cable to the hub; the fuel plant east of it; the dish
 * aimed at Jupiter. Everything but the torn end is airtight once the doors are shut ({@code CallistoBaseLayoutTest}).
 */
public final class CallistoBaseLayout {
    public enum Kind {
        NONE, AIR, HULL, FLOOR, FRAME, ACCENT, POST, SLAB, SLAB_TOP, GLASS, TITANIUM, DISH,
        /** Concrete of the landing pad, a darker patch in it. */
        PAD, PAD_DARK,
        /** Frame stairs chamfering an outer edge: the tall half faces {@link #facing}; upper edge (bottom half) or lower (top half). */
        STAIR_UPPER, STAIR_LOWER,
        /** Kallisto dust (berms, drifts), ice rock, hoarfrost. */
        DUST, ICE, FROST,
        /** Pressure door (closed), its hinge-free facing along {@link #facing}. */
        DOOR_LOWER, DOOR_UPPER,
        /** Copper bulb, off until the reactor runs. */
        LAMP,
        /** Bed, foot and head; head lies towards {@link #facing}. */
        BED_FOOT, BED_HEAD,
        BARREL, BARS, CARPET, LECTERN, BREWING, CRAFTING, LANTERN, SPAWNER,
        /** Energy: reactor core, cable, the battery in the hub's floor and the oxygen generator it feeds. */
        REACTOR, CABLE, BATTERY, GENERATOR,
        /** Solar panel (facing south), fuel port, electrolyzer, rail (east-west), copper pipe along x (lightning rod), rod pointing up. */
        SOLAR, FUEL_PORT, ELECTROLYZER, RAIL, PIPE, ROD, PLATE,
        CHEST_SUPPLIES, CHEST_RADIO, CHEST_LAB, CHEST_STORES, CHEST_OUTPOST, BARREL_HELIUM
    }

    /** Everything lies within this many blocks of the anchor horizontally, and DOWN below / UP above its floor. */
    public static final int REACH = 64, DOWN = 6, UP = 20, OUTPOST_REACH = 6, OUTPOST_UP = 9;
    static final int PAD_R = 8, HUB_X = -22;
    static final double HUB_R = 5.5;
    /** Living tube along z at x = HUB_X from the hub to its end wall; lab tube along x at z = 0, bulkhead, end wall. */
    static final int LIVING_END = -20, LAB_END = -44, BULKHEAD = -37;
    /** Reactor tower centre; its core sits in the tower's north wall. */
    static final int REACTOR_X = -8, REACTOR_Z = 28, CORE_Z = REACTOR_Z - 3;
    /** Crater of the impact that tore the lab's end open. */
    static final int CRATER_X = -50, CRATER_Z = -9;
    static final double CRATER_R = 6;
    /** Dish: mast foot, centre height, radius, focal length, aim (40° up towards Jupiter in the east). */
    static final int MAST_X = -11, MAST_Z = -16, DISH_Y = 12;
    static final double DISH_R = 5, FOCUS = 7, AIM = Math.toRadians(40);

    public final long seed;

    public CallistoBaseLayout(long seed) {
        this.seed = seed;
    }

    /** The block at (x, y, z) from the anchor; NONE leaves the ground as it is. */
    public Kind kind(int x, int y, int z) {
        Kind k = special(x, y, z);
        if (k != Kind.NONE) return k;
        k = labTube(x, y, z);
        if (k != Kind.NONE) return k;
        k = livingTube(x, y, z);
        if (k != Kind.NONE) return k;
        k = porch(x, y, z);
        if (k != Kind.NONE) return k;
        k = hub(x, y, z);
        if (k != Kind.NONE) return k;
        k = pad(x, y, z);
        if (k != Kind.NONE) return k;
        k = reactor(x, y, z);
        if (k != Kind.NONE) return k;
        k = fuelPlant(x, y, z);
        if (k != Kind.NONE) return k;
        k = dish(x, y, z);
        if (k != Kind.NONE) return k;
        k = crater(x, y, z);
        if (k != Kind.NONE) return k;
        return berm(x, y, z);
    }

    /** Whether the column under a cell of this kind is filled down to the ground (pad, floors, legs). */
    public static boolean footing(Kind k, int y) {
        return y == -1 && k != Kind.NONE && k != Kind.AIR && k != Kind.CABLE || k == Kind.POST && y == 0;
    }

    /** Facing of directed blocks: 0 south (+z), 1 west, 2 north, 3 east (Minecraft's 2D data values). */
    public int facing(int x, int y, int z) {
        Kind k = kind(x, y, z);
        switch (k) {
            case BATTERY: return 1;
            case DOOR_LOWER: case DOOR_UPPER: return x == porchDoor() || x == hubDoor() ? 3 : 1; // porch doors face the pad, the bulkhead west
            case BED_FOOT: case BED_HEAD: return 2; // heads north
            case LECTERN: case CHEST_RADIO: case CHEST_LAB: return 0;
            case CHEST_STORES: case CHEST_SUPPLIES: return 2;
            case SOLAR: return 0;
            case STAIR_UPPER: case STAIR_LOWER: return away(x, y, z);
            default: return 0;
        }
    }

    // ---- parts -------------------------------------------------------------------------------------------------

    /** Single cells that win over everything: the energy path, furniture in the hub. */
    private Kind special(int x, int y, int z) {
        // the reactor's cable: north from the core, west, north past the porch, then under the hub's floor to its battery
        if (cable(x, y, z)) return Kind.CABLE;
        // battery and oxygen generator lie in the floor: the battery pushes west into the generator, which fills the room above
        if (y == -1 && z == 3 && x == HUB_X + 3) return Kind.BATTERY;
        if (y == -1 && z == 3 && x == HUB_X + 2) return Kind.GENERATOR;
        return Kind.NONE;
    }

    static boolean cable(int x, int y, int z) {
        if (y == -1 && x == REACTOR_X && z >= 20 && z <= CORE_Z) return true;
        if (y == -1 && z == 20 && x >= -14 && x <= REACTOR_X) return true;
        if (y == -1 && x == -14 && z >= 3 && z <= 20) return true;
        return y == -2 && z == 3 && x >= HUB_X + 3 && x <= -14;
    }

    private static double hubD(int x, int z) {
        return Math.sqrt(sq(x - HUB_X) + sq(z));
    }

    /** Round hub: Messe with supplies and the oxygen generator, a skylight to Jupiter, berm round its wall. */
    private Kind hub(int x, int y, int z) {
        double d = hubD(x, z);
        if (d > HUB_R || y < -1 || y > 6) return Kind.NONE;
        boolean wall = d > HUB_R - 1;
        if (y == -1) return Kind.FLOOR;
        if (y == 6) {
            // vent box and a short mast on the roof
            if (x >= HUB_X - 3 && x <= HUB_X - 2 && z >= 1 && z <= 2) return Kind.HULL;
            if (x == HUB_X + 2 && z == -2) return Kind.POST;
            return Kind.NONE;
        }
        if (y == 5) return wall ? Kind.STAIR_UPPER : d <= 1.5 ? Kind.GLASS : z == 0 && Math.abs(x - HUB_X) == 3 ? Kind.LAMP : Kind.HULL;
        if (wall) return y == 0 || y == 4 ? Kind.FRAME : Kind.HULL;
        if (y == 0) {
            if ((x == HUB_X + 1 || x == HUB_X + 2) && z == 4) return Kind.BARREL; // stores by the generator
            if (x == HUB_X - 3 && z == 3) return Kind.CHEST_SUPPLIES;
            if (x == HUB_X - 2 && z == 4) return Kind.BARREL;
            if (z == -3 && (x == HUB_X - 3 || x == HUB_X - 2)) return Kind.SLAB_TOP; // mess table
            if (z == -3 && x == HUB_X - 1) return Kind.CRAFTING;
            if (z == 0 || x == HUB_X && z < 0) return Kind.CARPET;
        }
        if (y == 1 && x == HUB_X + 2 && z == 4) return Kind.BARREL;
        return Kind.AIR;
    }

    private static int hubDoor() {
        return HUB_X + 5;
    }

    private static int porchDoor() {
        return -13;
    }

    /** Airlock porch between hub and pad: two pressure doors, yellow frame round the outer one under a canopy. */
    private Kind porch(int x, int y, int z) {
        int a = Math.abs(z);
        if (x == -12) { // canopy and its posts
            if (y == 3 && a <= 1) return Kind.SLAB;
            if (a == 2 && y >= 0 && y <= 3) return Kind.POST;
            return Kind.NONE;
        }
        if (x < hubDoor() || x > porchDoor() || a > 2 || y < -1 || y > 3) return Kind.NONE;
        if (y == -1) return Kind.FLOOR;
        if (x == hubDoor() && a <= 1 && y <= 2) {
            if (z == 0 && y <= 1) return y == 0 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
            return Kind.NONE; // the hub wall stays
        }
        if (x == porchDoor()) {
            if (z == 0 && y <= 1) return y == 0 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
            if (a <= 1 && y <= 2) return Kind.ACCENT;
            return a == 2 && y == 3 ? Kind.STAIR_UPPER : Kind.HULL;
        }
        if (a == 2) return y == 3 ? Kind.STAIR_UPPER : y == 0 ? Kind.FRAME : Kind.HULL;
        if (y == 3) return Kind.HULL;
        return Kind.AIR;
    }

    /**
     * Octagonal tube section, v across and m up from its floor's top: floor at -1, roof at 5, chamfered long edges; ribs
     * stand out a block. Returns NONE outside, AIR inside.
     */
    private static Kind tube(int v, int m, boolean rib) {
        int a = Math.abs(v);
        if (rib) {
            if (a == 4 && m >= 0 && m <= 4 || a <= 2 && (m == 6 || m == -2)) return Kind.FRAME;
            if (a == 3 && m == 6 || a == 4 && m == 5) return Kind.STAIR_UPPER;
            if (a == 3 && m == -2 || a == 4 && m == -1) return Kind.STAIR_LOWER;
        }
        if (a > 3 || m < -1 || m > 5) return Kind.NONE;
        if (a == 3 && (m == -1 || m == 5)) return m == 5 ? Kind.STAIR_UPPER : Kind.STAIR_LOWER;
        if (m == -1) return Kind.FLOOR;
        if (a == 3) return m == 0 ? Kind.FRAME : Kind.HULL;
        if (m == 5) return Kind.HULL;
        return Kind.AIR;
    }

    /** Living tube north of the hub: beds, lockers, the radio room at the end with the one light. */
    private Kind livingTube(int x, int y, int z) {
        int v = x - HUB_X;
        if (z > -4 || z < LIVING_END || Math.abs(v) > 4) return Kind.NONE;
        boolean rib = z == -8 || z == -13 || z == -18;
        Kind k = tube(v, y, rib);
        if (k == Kind.NONE) return Kind.NONE;
        if (k != Kind.AIR && hubD(x, z) <= HUB_R) return Kind.NONE; // the hub's own wall where they meet
        int a = Math.abs(v);
        if (z == LIVING_END) {
            if (k != Kind.AIR) return k;
            if (a <= 1 && y == 2) return Kind.GLASS; // window to the north
            return a == 3 || y == 0 ? Kind.FRAME : Kind.HULL;
        }
        if (k != Kind.AIR) {
            if (y == 5 && a <= 1 && (z == -10 || z == -11 || z == -15 || z == -16)) return Kind.GLASS; // skylights
            if (y == 5 && v == 0 && (z == -7 || z == -13 || z == -18)) return Kind.LAMP;
            return k;
        }
        if (hubD(x, z) <= HUB_R) return Kind.AIR;
        if (y == 0) {
            if (a == 2 && (z == -10 || z == -12)) return Kind.BED_HEAD;
            if (a == 2 && (z == -9 || z == -11)) return Kind.BED_FOOT;
            if (a == 2 && (z == -6 || z == -7)) return Kind.BARREL; // lockers
            if (z == LIVING_END + 1 && v == 0) return Kind.LECTERN;
            if (z == LIVING_END + 1 && v == -2) return Kind.CHEST_RADIO;
            if (z == LIVING_END + 1 && v == 2) return Kind.BARREL;
            if (v == 0 && z >= LIVING_END + 2) return Kind.CARPET;
        }
        if (y == 1 && a == 2 && (z == -6 || z == -7)) return Kind.BARREL;
        if (y == 4 && v == 0 && z == LIVING_END + 2) return Kind.LANTERN; // the one light still on, over the radio desk
        return Kind.AIR;
    }

    /** Lab tube west of the hub; behind the closed bulkhead its end lies open to the crater. */
    private Kind labTube(int x, int y, int z) {
        if (x > HUB_X - 4 || x < LAB_END || Math.abs(z) > 4) return Kind.NONE;
        boolean rib = x == -31 || x == BULKHEAD + 1 || x == -42;
        Kind k = tube(z, y, rib);
        if (k == Kind.NONE) return Kind.NONE;
        if (k != Kind.AIR && hubD(x, z) <= HUB_R) return Kind.NONE;
        int a = Math.abs(z);
        if (x <= BULKHEAD - 1 && torn(x, y, z)) return Kind.NONE;
        if (x == LAB_END) return k != Kind.AIR ? k : a == 3 || y == 0 ? Kind.FRAME : Kind.HULL;
        if (k != Kind.AIR) return y == 5 && z == 0 && (x == -29 || x == -34) ? Kind.LAMP : k;
        if (hubD(x, z) <= HUB_R) return Kind.AIR;
        if (x == BULKHEAD) {
            if (z == 0 && y <= 1) return y == 0 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
            return Kind.HULL;
        }
        if (x < BULKHEAD) { // the torn end: dust blown in, frost, the empty spawner Callisto's creatures will fill (13zc)
            if (y == 0 && x == -41 && z == 1) return Kind.SPAWNER;
            if (y == 0 && unit(x, z, 9) < 0.35) return Kind.DUST;
            if (y == 0 && unit(x, z, 10) < 0.3) return Kind.FROST;
            return Kind.AIR;
        }
        if (y == 0) {
            if (z == -2 && x >= -33 && x <= -29) return x == -30 || x == -32 ? Kind.BREWING : Kind.SLAB_TOP; // lab bench
            if (z == -2 && x == -35) return Kind.CHEST_LAB;
            if (z == 2 && x == -29) return Kind.CHEST_STORES;
            if (z == 2 && x >= -35 && x <= -32) return Kind.BARREL;
            if (z == 0) return Kind.CARPET;
        }
        if (y == 1 && z == 2 && (x == -34 || x == -35)) return Kind.BARREL;
        return Kind.AIR;
    }

    /** The torn shell of the lab's end: ragged, more on the side the impact came from (north-west). */
    private boolean torn(int x, int y, int z) {
        Kind k = tube(z, y, false);
        if (k == Kind.AIR) return false;
        double reach = (BULKHEAD - 1 - x) / 7.0; // 0 at the bulkhead, 1 at the end
        double side = z < 0 ? 0.35 : 0;
        return y >= 0 && unit(x, z * 31 + y, 11) < reach * 0.7 + side - 0.1;
    }

    /** Round landing pad with its yellow ring and eight landing lights; the sky above it cleared. */
    private Kind pad(int x, int y, int z) {
        double r = Math.sqrt(x * x + z * z);
        if (y == -1 && r <= PAD_R + 0.5) {
            if (r > PAD_R - 0.7) return Kind.ACCENT;
            return unit(x, z, 1) < 0.08 ? Kind.PAD_DARK : Kind.PAD;
        }
        for (int i = 0; i < 8; i++) {
            if (i == 4) continue; // none in front of the porch
            double t = i * Math.PI / 4;
            if (x == (int) Math.round((PAD_R + 2) * Math.cos(t)) && z == (int) Math.round((PAD_R + 2) * Math.sin(t)) && y >= 0 && y <= 1)
                return y == 0 ? Kind.POST : Kind.LAMP;
        }
        // the fuel port on a pedestal at the east edge, where the pipe from the tanks ends
        if (x == PAD_R + 3 && z == 0 && y >= 0 && y <= 1) return y == 0 ? Kind.FRAME : Kind.FUEL_PORT;
        if (y >= 0 && y <= 8 && r <= PAD_R + 0.5) return Kind.AIR;
        return Kind.NONE;
    }

    /** Titanium tower with framed bands, the core in its north wall, radiator wings east and west, the helium-3 barrel. */
    private Kind reactor(int x, int y, int z) {
        int dx = x - REACTOR_X, dz = z - REACTOR_Z;
        double d = Math.sqrt(dx * dx + dz * dz);
        if (y == 0 && dx == 0 && z == CORE_Z) return Kind.REACTOR;
        if (y == 0 && dx == 2 && z == CORE_Z - 1) return Kind.BARREL_HELIUM;
        if (d <= 3.5 && y >= -1 && y <= 10) {
            if (y == 10) return d <= 1.5 ? Kind.HULL : Kind.NONE; // vent box on top
            if (y == 9) return d > 2.5 ? Kind.STAIR_UPPER : Kind.TITANIUM;
            if (dx == 0 && z == CORE_Z && y == 1) return Kind.LAMP; // shows the core running
            if (Math.abs(dx) == 1 && z == CORE_Z && y <= 1 || dx == 0 && z == CORE_Z && y == 2) return Kind.FRAME;
            return y == 0 || y == 5 || y == 8 ? Kind.FRAME : Kind.TITANIUM;
        }
        // radiator wings: a sheet of bars framed by slabs, held off the ground on posts
        int a = Math.abs(dx);
        if (dz == 0 && a >= 4 && a <= 9) {
            if (y == 1 || y == 8) return Kind.SLAB;
            if (y >= 2 && y <= 7) return a == 9 ? Kind.POST : Kind.BARS;
            if (y == 0 && (a == 5 || a == 9)) return Kind.POST;
        }
        return Kind.NONE;
    }

    /** Fuel plant: ice trench with a rail, electrolyzer shed, three upright tanks, a copper pipe to the pad's fuel port. */
    private Kind fuelPlant(int x, int y, int z) {
        // trench dug into the ice rock, a rail along its bottom, barrels of ice at its end
        if (x >= 12 && x <= 26 && z >= 18 && z <= 21) {
            if (y == -1 || y == -2) {
                if (y == -2 && z == 19 && x >= 13 && x <= 24) return Kind.RAIL;
                if (y == -2 && x == 26 && z == 20) return Kind.BARREL;
                return Kind.AIR;
            }
            if (y == -3) return Kind.ICE;
        }
        // upright tanks: white with a dark band and cap
        for (int t = -1; t <= 1; t++) {
            int cx = 22, cz = 5 * t;
            int dx = x - cx, dz = z - cz;
            if (Math.abs(dx) <= 1 && Math.abs(dz) <= 1 && y >= 0 && y <= 7) {
                if (y == 7) return dx == 0 && dz == 0 ? Kind.SLAB : Kind.NONE;
                return y == 0 || y == 4 ? Kind.FRAME : Kind.DISH;
            }
        }
        // pipe from the middle tank to the fuel port, on two posts
        if (z == 0 && x >= PAD_R + 4 && x <= 20) {
            if (y == 1) return Kind.PIPE;
            if (y == 0 && (x == 14 || x == 18)) return Kind.POST;
        }
        // electrolyzer shed, open towards the trench
        if (x >= 14 && x <= 19 && z >= 10 && z <= 14 && y >= -1 && y <= 4) {
            boolean edge = x == 14 || x == 19 || z == 10;
            if (y == -1) return Kind.FLOOR;
            if (y == 4) return x == 14 || x == 19 || z == 10 || z == 14 ? Kind.STAIR_UPPER : Kind.HULL;
            if (edge) return (x == 14 || x == 19) && (z == 10 || z == 14) ? Kind.FRAME : y == 0 ? Kind.FRAME : Kind.HULL;
            if (y == 0 && x == 16 && z == 11) return Kind.ELECTROLYZER;
            if (y == 0 && x == 17 && z == 11) return Kind.BARREL;
            return Kind.AIR;
        }
        // rover without wheels, its axle stubs on the ice
        if (x >= 6 && x <= 9 && z >= 22 && z <= 24) {
            boolean corner = (x == 6 || x == 9) && (z == 22 || z == 24);
            if (y == 0) return corner ? Kind.POST : Kind.NONE;
            if (y == 1) return Kind.HULL;
            if (y == 2) return x == 9 ? Kind.GLASS : x == 6 && z == 23 ? Kind.ROD : Kind.NONE;
        }
        return Kind.NONE;
    }

    /** Dish aimed at Jupiter on a lattice mast beside the radio room. */
    private Kind dish(int x, int y, int z) {
        int dx = x - MAST_X, dz = z - MAST_Z;
        if (y >= 0 && y <= DISH_Y - 1 && Math.abs(dx) <= 1 && Math.abs(dz) <= 1) {
            if (dx == 0 && dz == 0) return y >= DISH_Y - 3 ? Kind.FRAME : Kind.NONE;
            if (Math.abs(dx) == 1 && Math.abs(dz) == 1) return Kind.POST;
            return y % 4 == 3 ? Kind.SLAB : Kind.NONE;
        }
        Kind k = DISH_CELLS.get(cell(dx, y - DISH_Y, dz));
        return k == null ? Kind.NONE : k;
    }

    /**
     * The dish as cells, mapped forwards from points on its surface so the bowl is one block thick without holes: a
     * shallow paraboloid aimed along n (in the x-y plane), its rim dark, and the feed arm out to the focus.
     */
    private static final java.util.Map<Long, Kind> DISH_CELLS = new java.util.HashMap<>();

    static {
        double nx = Math.cos(AIM), ny = Math.sin(AIM), px = -ny, py = nx;
        for (double a = -DISH_R; a <= DISH_R; a += 0.2) {
            for (double b = -DISH_R; b <= DISH_R; b += 0.2) {
                double r = Math.sqrt(a * a + b * b);
                if (r > DISH_R) continue;
                double along = r * r / (4 * FOCUS);
                long key = cell((int) Math.round(a * px + along * nx), (int) Math.round(a * py + along * ny), (int) Math.round(b));
                DISH_CELLS.merge(key, r > DISH_R - 0.6 ? Kind.FRAME : Kind.DISH, (old, now) -> old == Kind.DISH ? old : now);
            }
        }
        for (double t = 0.6; t <= FOCUS - 1; t += 0.2) DISH_CELLS.putIfAbsent(cell((int) Math.round(t * nx), (int) Math.round(t * ny), 0), Kind.FRAME);
    }

    private static long cell(int x, int y, int z) {
        return ((long) x & 0xFFFF) << 32 | ((long) y & 0xFFFF) << 16 | (z & 0xFFFF);
    }

    /** Small impact crater by the lab's end with a ragged dust rim and scattered debris. */
    private Kind crater(int x, int y, int z) {
        double r = Math.sqrt(sq(x - CRATER_X) + sq(z - CRATER_Z));
        if (r < CRATER_R && y <= -1) {
            double depth = 3 * (1 - sq(r / CRATER_R));
            if (y >= -Math.round(depth)) return Kind.AIR;
            if (y == -Math.round(depth) - 1) return Kind.FROST;
            return Kind.NONE;
        }
        if (r >= CRATER_R && r < CRATER_R + 1.5 && y == 0 && unit(x, z, 12) < 0.7) return Kind.DUST;
        if (r >= CRATER_R + 2 && r < CRATER_R + 9 && y == 0) {
            double u = unit(x, z, 13);
            if (u < 0.04) return Kind.HULL;
            if (u < 0.07) return Kind.BARS;
        }
        return Kind.NONE;
    }

    /** Dust heaped against hub and tubes (against the cold), the abandoned solar field, barrels by the pad. */
    private Kind berm(int x, int y, int z) {
        if (y < 0) return Kind.NONE;
        // the solar field south of the lab, panels missing
        if (z == 7 || z == 10) {
            if (x <= -30 && x >= -42 && x % 2 == 0 && y == 0) return unit(x, z, 3) < 0.3 ? Kind.POST : unit(x, z, 4) < 0.15 ? Kind.NONE : Kind.SOLAR;
        }
        if (y == 0 && x >= 4 && x <= 6 && z >= -12 && z <= -10 && unit(x, z, 6) < 0.6) return Kind.BARREL;
        double top = -1;
        double d = hubD(x, z);
        if (d > HUB_R && d <= HUB_R + 4) top = Math.max(top, 3 - (d - HUB_R) * 0.9);
        int v = Math.abs(x - HUB_X);
        if (z <= -4 && z >= LIVING_END - 1 && v >= 4) top = Math.max(top, 3 - (v - 4) - (z == LIVING_END - 1 ? 1 : 0));
        int w = Math.abs(z);
        if (x <= HUB_X - 4 && x >= BULKHEAD && w >= 4) top = Math.max(top, 3 - (w - 4));
        // the porch's sides are buried too, its door stays clear
        if (x >= hubDoor() && x <= porchDoor() && w >= 3) top = Math.max(top, 2 - (w - 3));
        top -= unit(x, z, 8) < 0.3 ? 1 : 0;
        return y <= top ? Kind.DUST : Kind.NONE;
    }

    /** Facing of a chamfer stair: towards the middle of its part, so its low step looks outwards. */
    private static int away(int x, int y, int z) {
        double cx, cz;
        if (hubD(x, z) <= HUB_R + 0.5 && y >= 5) {
            cx = HUB_X;
            cz = 0;
        } else if (x <= HUB_X - 4 && Math.abs(z) <= 4) {
            cx = x;
            cz = 0;
        } else if (z <= -4 && Math.abs(x - HUB_X) <= 4) {
            cx = HUB_X;
            cz = z;
        } else if (Math.abs(x - REACTOR_X) <= 4 && Math.abs(z - REACTOR_Z) <= 4) {
            cx = REACTOR_X;
            cz = REACTOR_Z;
        } else if (x >= 14 && x <= 19 && z >= 10 && z <= 14) {
            cx = 16.5;
            cz = 12;
        } else {
            cx = x;
            cz = 0; // the porch runs along x
        }
        double ux = cx - x, uz = cz - z;
        if (Math.abs(ux) >= Math.abs(uz)) return ux > 0 ? 3 : 1;
        return uz > 0 ? 0 : 2;
    }

    // ---- outposts ----------------------------------------------------------------------------------------------

    /** A small survey outpost in local u, v (turned by the writer): pad, seismometer, antenna, a dead panel, a chest. */
    public static Kind outpost(long seed, int u, int y, int v) {
        int a = Math.max(Math.abs(u), Math.abs(v));
        if (y == -1 && a <= 2) return Kind.PAD;
        if (u == 0 && v == 0) return y == 0 ? Kind.HULL : y == 1 ? Kind.PLATE : Kind.NONE; // seismometer under its lid
        if (u == 2 && v == 2) {
            if (y <= 2 && y >= 0) return Kind.POST;
            if (y >= 3 && y <= 6) return Kind.BARS;
            if (y == 7) return Kind.ROD;
            return Kind.NONE;
        }
        if (y == 0) {
            if (u == -2 && v == 2) return Kind.SOLAR;
            if (u == -2 && v == -2) return (seed & 1) == 0 ? Kind.POST : Kind.SOLAR; // snapped or still standing
            if (u == 2 && v == -2) return Kind.CHEST_OUTPOST;
            if (u == 3 && (v == -1 || v == 0) && ((seed >>> 1) & 1) == 0) return Kind.BARREL;
            if (a <= 2 && unit(seed, u, v, 5) < 0.25) return Kind.DUST;
        }
        return Kind.NONE;
    }

    // ---- helpers -----------------------------------------------------------------------------------------------

    private double unit(int x, int z, int salt) {
        return unit(this.seed, x, z, salt);
    }

    static double unit(long seed, int x, int z, int salt) {
        return (mix(seed ^ (x * 73856093L) ^ (z * 19349663L) ^ (salt * 83492791L)) >>> 11) * 0x1.0p-53;
    }

    static long mix(long z) {
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return z ^ (z >>> 31);
    }

    private static double sq(double x) {
        return x * x;
    }
}
