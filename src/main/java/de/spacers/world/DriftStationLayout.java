package de.spacers.world;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/**
 * Plan of the station in Neptune's drift ice (docs/planeten/neptun-bauwerke.md, Teil 13zz8), pure and the same in every world: rooms cut into an iceberg
 * ({@link NeptuneIce#STATION_X}) with windows of clear ice, a lock in its roof, and under its keel a string of six pressure spheres down to just above
 * the pressure floor, the last one all of glass. A lift runs through all of them in a glass tube. x east, z south from the middle of the tube, y 0 is the
 * first block of air in the hall.
 */
public final class DriftStationLayout {
    public enum Kind {
        NONE, /** The sea, where ice was cut away. */ OUT, AIR, ICE, /** Clear ice. */ PANE, PLANK, HULL, SHELL, FRAME, GLASS, COLLAR, GRATE, LAMP, LADDER, DOOR_LOWER, DOOR_UPPER, GENERATOR,
        FURNACE, WINCH, CALL, HYDROPHONE, SPEAKER, STEP_LOW, STEP_HIGH, PAD, PAD_MARK, CHAIN, ROD, DRUM, PIPE,
        TABLE, CUP, BENCH, CARPET, BED_FOOT, BED_HEAD, STOVE, CAULDRON, SHELF, BARREL, CRAFTING, ANVIL, GRINDSTONE, SMITHING, BREWING, WATER, TANK, BATTERY, SOIL, DEAD, AZALEA, VINE, LOG, LANTERN,
        CHEST_LOG, CHEST_TOOLS, CHEST_STORE, CHEST_LAB
    }

    static final int REACH = 50, DOWN = 160, UP = 44;
    /** y of the anchor in the world: the berg's middle lies 4 blocks over the floor of the hall. */
    public static final int LEVEL = NeptuneIce.STATION_Y - 4;
    /** The roof one lands on. */
    static final int ROOF = 20;
    /** The spheres: how many, the middle of the first, from one to the next; air within AIR, shell to SHELL; one walks {@link #FLOOR} under the middle. */
    public static final int SPHERES = 6, FIRST = -51, NEXT = -20;
    static final double AIR = 7.05, SHELL = 8.15;
    static final int FLOOR = 3;
    /** Stops of the lift, the lowest first, its winch beside the tube in the hall (where {@link ListeningPostLayout} has it too), how high over the hall's floor its rope goes. */
    static final int[] STOPS = new int[SPHERES + 1], WINCH = {ListeningPostLayout.WINCH_X, 0, ListeningPostLayout.WINCH_Z};
    static final int BEAM = 6;
    /** The furnace; everything it feeds: a generator for the air of the hall, the bunks, its own room, the stairs, the tube and each sphere. */
    public static final int[] FURNACE = {-17, 1, 0};
    /** Middle of the round stairs up to the roof and of the pad on it, and how wide the stairs are. */
    static final int STAIRS_Z = -15, PAD_X = -22, PAD_Z = -14;
    private static final double STAIRS_R = 4.4;
    /** The two things to listen with, in the lowest sphere. */
    public static final int[] HYDROPHONE = {0, sphere(SPHERES - 1) - FLOOR, 5}, SPEAKER = {0, sphere(SPHERES - 1) - FLOOR, -5};

    private static final int SIDE = 2 * REACH + 1, HIGH = DOWN + UP + 1;
    private static final Kind[] KINDS = Kind.values();
    private static final byte[] CELLS = new byte[SIDE * SIDE * HIGH], FACING = new byte[CELLS.length];
    /** Where it is dry: rooms, tube and lock, whatever stands in them. */
    private static final BitSet DRY = new BitSet(CELLS.length);
    public static final List<int[]> GENERATORS = new ArrayList<>();
    /** The lamps that go on with each stage: first those in the ice, then sphere after sphere. */
    public static final List<List<int[]>> LAMPS = new ArrayList<>();
    private static final int S = 0, W = 1, N = 2, E = 3;

    static {
        for (int i = 0; i < SPHERES; i++) STOPS[SPHERES - 1 - i] = sphere(i) - FLOOR; // STOPS[SPHERES] = 0: the hall
        hall();
        parlour();
        bunks();
        furnace();
        stairs();
        for (int i = 0; i < SPHERES; i++) sphere(i, sphere(i));
        tube();
        workshop(sphere(0) - FLOOR);
        store(sphere(1) - FLOOR);
        laboratory(sphere(2) - FLOOR);
        garden(sphere(3) - FLOOR);
        tanks(sphere(4) - FLOOR);
        listening(sphere(5) - FLOOR);
        mantle();
        for (int i = 0; i <= SPHERES; i++) LAMPS.add(new ArrayList<>());
        each(-REACH, REACH, -DOWN, UP, -REACH, REACH, (x, y, z) -> {
            if (kind(x, y, z) == Kind.LAMP) LAMPS.get(y > FIRST + 10 ? 0 : Math.clamp(Math.round((y - FIRST) / (double) NEXT), 0, SPHERES - 1) + 1).add(new int[] {x, y, z});
            if (kind(x, y, z) == Kind.GENERATOR) GENERATORS.add(new int[] {x, y, z});
        });
    }

    private DriftStationLayout() {}

    /** y of the middle of sphere {@code i}, 0 the uppermost. */
    public static int sphere(int i) {
        return FIRST + i * NEXT;
    }

    private static int index(int x, int y, int z) {
        return Math.abs(x) > REACH || Math.abs(z) > REACH || y < -DOWN || y > UP ? -1 : ((x + REACH) * SIDE + z + REACH) * HIGH + y + DOWN;
    }

    static Kind kind(int x, int y, int z) {
        int i = index(x, y, z);
        return i < 0 ? Kind.NONE : KINDS[CELLS[i]];
    }

    /** Which way the block there looks, as {@code Direction}'s 2D data value. */
    static int facing(int x, int y, int z) {
        return FACING[index(x, y, z)];
    }

    /** Whether the cell is inside the station, out of the sea. */
    static boolean dry(int x, int y, int z) {
        int i = index(x, y, z);
        return i >= 0 && DRY.get(i);
    }

    /** The same for a place in the world, on Neptune. */
    public static boolean dry(double x, double y, double z) {
        return NeptuneIce.atStation(x, z) && dry((int) Math.floor(x) - NeptuneIce.STATION_X, (int) Math.floor(y) - LEVEL, (int) Math.floor(z) - NeptuneIce.STATION_Z);
    }

    // ---------------------------------------------------------------- tools

    interface Cell {
        void at(int x, int y, int z);
    }

    private static void each(int x0, int x1, int y0, int y1, int z0, int z1, Cell cell) {
        for (int x = x0; x <= x1; x++) for (int z = z0; z <= z1; z++) for (int y = y0; y <= y1; y++) cell.at(x, y, z);
    }

    private static void set(int x, int y, int z, Kind k) {
        CELLS[index(x, y, z)] = (byte) k.ordinal();
    }

    private static void set(int x, int y, int z, Kind k, int facing) {
        set(x, y, z, k);
        FACING[index(x, y, z)] = (byte) facing;
    }

    private static void fill(int x0, int x1, int y0, int y1, int z0, int z1, Kind k) {
        each(x0, x1, y0, y1, z0, z1, (x, y, z) -> set(x, y, z, k));
    }

    /** Air one stands in. */
    private static void room(int x, int y, int z) {
        set(x, y, z, Kind.AIR);
        DRY.set(index(x, y, z));
    }

    /** A door across the way along x or z; {@code facing} the way through. */
    private static void door(int x, int y, int z, int facing) {
        room(x, y, z);
        room(x, y + 1, z);
        set(x, y, z, Kind.DOOR_LOWER, facing);
        set(x, y + 1, z, Kind.DOOR_UPPER, facing);
    }

    /** Whatever of the rooms in the ice has nothing round it gets ice: the berg is not the same thickness everywhere. */
    private static void mantle() {
        each(-REACH + 1, REACH - 1, -36, UP - 1, -REACH + 1, REACH - 1, (x, y, z) -> {
            if (!dry(x, y, z) && kind(x, y, z) != Kind.GENERATOR) return;
            each(x - 1, x + 1, y - 1, y + 1, z - 1, z + 1, (a, b, c) -> {
                if (kind(a, b, c) == Kind.NONE || kind(a, b, c) == Kind.OUT && b < ROOF) set(a, b, c, Kind.ICE);
            });
        });
    }

    // ---------------------------------------------------------------- in the ice

    /** A round vault over the tube, ribs to its top, planks underfoot. */
    private static void hall() {
        each(-8, 8, 0, 7, -8, 8, (x, y, z) -> {
            double d = Math.hypot(x, z);
            if (Math.pow(d / 8.4, 2) + Math.pow((y + 0.5) / 7.4, 2) < 1) room(x, y, z);
        });
        each(-9, 9, -1, 8, -9, 9, (x, y, z) -> {
            double d = Math.hypot(x, z), out = Math.pow(d / 9.5, 2) + Math.pow((y + 0.5) / 8.5, 2);
            if (y < 0) {
                if (d < 9.2) set(x, y, z, d > 7.6 || Math.abs(Math.abs(x) - Math.abs(z)) < 1 ? Kind.FRAME : Kind.PLANK);
            } else if (!dry(x, y, z) && out < 1) set(x, y, z, x != 0 && z != 0 && Math.abs(Math.abs(x) - Math.abs(z)) < 1 ? Kind.FRAME : Kind.ICE);
        });
        for (int[] at : new int[][] {{6, 6}, {6, -6}, {-6, 6}, {-6, -6}}) set(at[0], 2, at[1], Kind.LAMP);
        set(-4, -1, -4, Kind.GENERATOR);
        set(WINCH[0], WINCH[1], WINCH[2], Kind.WINCH, S);
        for (int x = -1; x <= 1; x++) set(x, BEAM, 0, Kind.DRUM);
        set(-4, 0, 5, Kind.BARREL);
        set(-5, 0, 4, Kind.BARREL);
        set(-5, 1, 4, Kind.BARREL);
    }

    /** To the east where the light of the sea comes in: the table for three, the stove, and a window as wide as the wall. */
    private static void parlour() {
        each(8, 20, 0, 4, -5, 5, (x, y, z) -> {
            if (Math.abs(z) + Math.max(0, y - 2) <= 5) room(x, y, z);
        });
        each(7, 20, -1, -1, -5, 5, (x, y, z) -> {
            if (kind(x, y, z) == Kind.NONE || x > 8) set(x, y, z, Kind.PLANK);
        });
        for (int x : new int[] {9, 13, 17}) each(x, x, 0, 5, -6, 6, (a, y, z) -> { // ribs
            if (!dry(a, y, z) && Math.abs(z) + Math.max(0, y - 2) <= 6) set(a, y, z, Kind.FRAME);
        });
        // the window, and the way the ice was cut before it
        each(21, 21, -1, 5, -6, 6, (x, y, z) -> set(x, y, z, y >= 1 && y <= 4 && Math.abs(z) + Math.max(0, y - 2) <= 4 && z != 0 ? Kind.PANE : Kind.FRAME));
        each(22, REACH, -9, 16, -16, 16, (x, y, z) -> {
            double t = x - 21;
            if (Math.abs(z) <= 4.5 + 0.32 * t && y >= 1 - 0.3 * t && y <= 4 + 0.36 * t) set(x, y, z, Kind.OUT);
        });
        each(17, 18, 0, 0, -1, 1, (x, y, z) -> set(x, y, z, Kind.TABLE));
        set(17, 1, -1, Kind.CUP);
        set(18, 1, 0, Kind.CUP);
        set(17, 1, 1, Kind.CUP);
        set(16, 0, 0, Kind.BENCH, W);
        set(19, 0, -1, Kind.BENCH, E);
        set(19, 0, 1, Kind.BENCH, E);
        set(10, 0, 5, Kind.STOVE, N);
        set(11, 0, 5, Kind.CAULDRON);
        set(12, 0, 5, Kind.BARREL);
        set(10, 0, -5, Kind.CHEST_LOG, S);
        set(12, 0, -5, Kind.LOG, S);
        each(14, 16, 0, 3, -5, -5, (x, y, z) -> {
            if (kind(x, y, z) == Kind.AIR && y < 3) set(x, y, z, Kind.SHELF);
        });
        set(20, 4, 0, Kind.LANTERN);
        for (int x : new int[] {9, 17}) for (int z : new int[] {-6, 6}) set(x, 1, z, Kind.LAMP);
    }

    /** Three beds in niches cut into the ice. */
    private static void bunks() {
        fill(-1, 1, 3, 3, 9, 10, Kind.ICE);
        each(-6, 6, 0, 3, 11, 16, (x, y, z) -> {
            if (Math.abs(x) + Math.max(0, y - 2) <= 6) room(x, y, z);
        });
        fill(-6, 6, -1, -1, 9, 18, Kind.PLANK);
        for (int z = 8; z <= 10; z++) {
            room(0, 0, z);
            room(0, 1, z);
        }
        door(0, 0, 9, S);
        for (int i = -1; i <= 1; i++) { // niches in the far wall, a window over the one in the middle
            int x = 4 * i;
            for (int y = 0; y <= 1; y++) for (int a = x - 1; a <= x; a++) for (int z = 17; z <= 18; z++) room(a, y, z);
            set(x, 0, 17, Kind.BED_FOOT, S);
            set(x, 0, 18, Kind.BED_HEAD, S);
            set(x - 1, 0, 18, Kind.BARREL);
            set(x - 1, 1, 18, i == 1 ? Kind.CUP : Kind.AIR);
        }
        each(-1, 1, 2, 3, 17, 17, (x, y, z) -> set(x, y, z, Kind.PANE));
        each(-9, 9, 2, 12, 18, REACH, (x, y, z) -> {
            if (Math.abs(x) <= 1.5 + 0.25 * (z - 17) && y <= 3 + 0.3 * (z - 17)) set(x, y, z, Kind.OUT);
        });
        for (int x : new int[] {-3, 3}) set(x, 2, 17, Kind.LAMP);
        each(-2, 2, 0, 0, 12, 14, (x, y, z) -> set(x, y, z, Kind.CARPET));
        set(-6, 0, 12, Kind.CAULDRON);
        set(6, 0, 12, Kind.SHELF);
        set(6, 1, 12, Kind.SHELF);
        set(4, -1, 13, Kind.GENERATOR);
    }

    /** To the west: the furnace that burns ice, on a grate under a glass flue, pipes from it into the walls. */
    private static void furnace() {
        int mx = FURNACE[0];
        each(mx - 6, mx + 6, 0, 7, -6, 6, (x, y, z) -> {
            if (Math.pow(Math.hypot(x - mx, z) / 6.4, 2) + Math.pow(y / 7.6, 4) < 1) room(x, y, z);
        });
        each(mx - 7, mx + 7, -1, 0, -7, 7, (x, y, z) -> {
            double d = Math.hypot(x - mx, z);
            if (y < 0 && d < 7.3) set(x, y, z, d < 2.9 ? Kind.GRATE : d < 3.9 ? Kind.FRAME : Kind.HULL);
        });
        fill(mx - 3, mx + 3, -2, -2, -3, 3, Kind.HULL); // a grate lets air through
        for (int x = -10; x <= -8; x++) {
            room(x, 0, 0);
            room(x, 1, 0);
            set(x, -1, 0, Kind.PLANK);
        }
        door(-9, 0, 0, W);
        set(mx, 0, 0, Kind.COLLAR);
        set(mx, 1, 0, Kind.FURNACE, E);
        for (int y = 2; y <= 8; y++) set(mx, y, 0, y <= 4 ? Kind.GLASS : Kind.PIPE);
        for (int[] d : new int[][] {{2, 2}, {2, -2}, {-2, 2}, {-2, -2}}) {
            set(mx + d[0], 0, d[1], Kind.COLLAR);
            for (int y = 1; y <= 3; y++) set(mx + d[0], y, d[1], Kind.PIPE);
            set(mx + d[0], 4, d[1], Kind.LAMP);
            for (int i = 1; i <= 3; i++) set(mx + d[0] + i * d[0] / 2, 3, d[1] + i * d[1] / 2, Kind.PIPE);
        }
        for (int z : new int[] {-5, 5}) set(mx, 0, z, Kind.BARREL);
        set(mx + 1, 0, 5, Kind.BARREL);
        set(mx - 5, 0, -2, Kind.BATTERY, E);
        set(mx - 5, 0, 2, Kind.BATTERY, E);
        for (int z : new int[] {-1, 0, 1}) set(mx - 6, 1, z, Kind.GRATE);
        set(mx + 4, -1, -3, Kind.GENERATOR);
        set(mx + 4, -2, -3, Kind.HULL);
    }

    /** Which of the 16 half steps of a turn rises here, counted from beside the door. */
    private static int half(int x, int z) {
        return (int) Math.floorMod((long) Math.floor((Math.atan2(z - STAIRS_Z, -x) - Math.PI * 5 / 8) / (2 * Math.PI) * 16), 16L);
    }

    /** To the north the winding stairs up to the roof, over them a turret of glass with the lock, before it the place to land. */
    private static void stairs() {
        each(-6, 6, -1, ROOF + 6, STAIRS_Z - 6, STAIRS_Z + 6, (x, y, z) -> {
            double d = Math.hypot(x, z - STAIRS_Z), top = y - ROOF, dome = top < 2 ? d : Math.sqrt(d * d + (top - 2) * (top - 2) * 1.6);
            int half = half(x, z);
            if (y == -1) {
                if (d < 5.5) set(x, y, z, Kind.PLANK);
            } else if (d < 0.5 && y < ROOF + 2) {
                set(x, y, z, Kind.FRAME);
                DRY.set(index(x, y, z));
            } else if (y == ROOF - 1 && d < 5.5 && (half < 1 || half > 7)) set(x, y, z, d > STAIRS_R ? Kind.HULL : Kind.PLANK);
            else if (d <= STAIRS_R && (y < ROOF || dome <= STAIRS_R)) {
                room(x, y, z);
                int at = Math.floorMod(y, 8) * 2;
                if (y < ROOF && half == at) set(x, y, z, Kind.STEP_LOW);
                if (y < ROOF && half == at + 1) set(x, y, z, Kind.STEP_HIGH);
            } else if (y >= ROOF && dome < 5.6) set(x, y, z, top < 1 ? Kind.HULL : (x == 0 || z == STAIRS_Z || top == 4) ? Kind.FRAME : Kind.GLASS);
            else if (y < ROOF && d < 5.6) set(x, y, z, Math.floorMod(y, 8) == 7 ? Kind.FRAME : Kind.ICE);
        });
        for (int y : new int[] {2, 6, 10, 14}) for (int s = -1; s <= 1; s += 2) set(5 * s, y, STAIRS_Z, Kind.LAMP);
        for (int z = -8; z >= -11; z--) {
            room(0, 0, z);
            room(0, 1, z);
            set(0, -1, z, Kind.PLANK);
        }
        door(0, 0, -9, N);
        set(2, -1, STAIRS_Z + 2, Kind.GENERATOR);
        // the lock, to the west
        fill(-10, -5, ROOF - 1, ROOF + 3, STAIRS_Z - 2, STAIRS_Z + 2, Kind.HULL);
        each(-9, -5, ROOF, ROOF + 2, STAIRS_Z - 1, STAIRS_Z + 1, DriftStationLayout::room);
        for (int x : new int[] {-5, -9}) {
            each(x, x, ROOF, ROOF + 2, STAIRS_Z - 1, STAIRS_Z + 1, (a, y, z) -> set(a, y, z, Kind.HULL));
            door(x, ROOF, STAIRS_Z, W);
        }
        each(-4, -4, ROOF, ROOF + 1, STAIRS_Z, STAIRS_Z, DriftStationLayout::room);
        for (int s = -1; s <= 1; s += 2) {
            set(-7, ROOF + 1, STAIRS_Z + 2 * s, Kind.GLASS);
            set(-10, ROOF + 2, STAIRS_Z + 2 * s, Kind.LAMP);
        }
        each(-10, -10, ROOF, ROOF + 2, STAIRS_Z - 1, STAIRS_Z + 1, (x, y, z) -> set(x, y, z, Kind.OUT));
        // an aerial on the turret
        for (int y = ROOF + 6; y < ROOF + 16; y++) set(0, y, STAIRS_Z, y < ROOF + 10 ? Kind.FRAME : Kind.CHAIN);
        set(0, ROOF + 5, STAIRS_Z, Kind.FRAME);
        set(0, ROOF + 16, STAIRS_Z, Kind.LAMP);
        set(0, ROOF + 17, STAIRS_Z, Kind.ROD);
        // the pad
        int px = PAD_X, pz = PAD_Z;
        each(px - 13, px + 13, ROOF - 2, ROOF + 18, pz - 13, pz + 13, (x, y, z) -> {
            double d = Math.hypot(x - px, z - pz);
            if (kind(x, y, z) != Kind.NONE) return;
            if (y >= ROOF && d < 13) set(x, y, z, Kind.OUT);
            else if (y == ROOF - 1 && d < 9.5) set(x, y, z, d > 8.4 || d < 4.5 && Math.abs(Math.abs(x - px) - 2) < 1 && Math.abs(z - pz) < 4 && (Math.abs(x - px) > 1 || z == pz) || z == pz && Math.abs(x - px) < 3 ? Kind.PAD_MARK : Kind.PAD);
            else if (y == ROOF - 2 && d < 8.4) set(x, y, z, Kind.FRAME);
            else if (y == ROOF - 1 && x > px && Math.abs(z - STAIRS_Z) <= 1) set(x, y, z, Kind.PAD);
        });
        for (int i = 0; i < 4; i++) set(px + (i < 2 ? -7 : 7), ROOF - 1, pz + (i % 2 == 0 ? -6 : 6), Kind.LAMP);
        set(-11, ROOF, STAIRS_Z + 3, Kind.BARREL);
        set(-12, ROOF, STAIRS_Z + 3, Kind.BARREL);
    }

    // ---------------------------------------------------------------- the string of spheres

    /** The glass tube of the lift, from the hall to the lowest sphere, a ladder in it for when there is no power. */
    private static void tube() {
        int bottom = sphere(SPHERES - 1) - FLOOR;
        each(-3, 3, bottom - 2, BEAM + 1, -3, 3, (x, y, z) -> {
            int a = Math.max(Math.abs(x), Math.abs(z)), b = Math.min(Math.abs(x), Math.abs(z));
            boolean iced = y < 0 && y > -34, ball = false;
            for (int i = 0; i < SPHERES; i++) ball |= Math.abs(y + 0.5 - sphere(i)) < SHELL;
            if (a <= 1 && y >= bottom && y < BEAM) {
                room(x, y, z);
                if (x == -1 && z == 0) set(x, y, z, Kind.LADDER, E);
            } else if (a <= 2 && y < BEAM || a <= 1 && y < bottom) set(x, y, z, y < bottom ? Kind.HULL : b == 2 ? Kind.FRAME : iced ? Kind.HULL : Kind.GLASS);
            else if (a <= 2 && y == BEAM && kind(x, y, z) != Kind.DRUM) set(x, y, z, Kind.FRAME);
            else if (a == 3 && b < 3 && y < 0 && y > bottom && !iced && !ball) { // ribs, so that it does not look like a straw
                if (Math.floorMod(y - FIRST, 4) == 2) set(x, y, z, Kind.FRAME);
            }
        });
        set(0, bottom - 1, 0, Kind.GENERATOR);
        set(0, bottom - 2, 0, Kind.HULL);
        for (int stop : STOPS) {
            door(2, stop, 0, E);
            set(2, stop, 1, Kind.CALL, E); // level with the cage: that is how the post knows it is here
        }
    }

    /** One pressure sphere: white, with a collar at the tube and four portholes; the lowest all of glass between thin ribs. */
    private static void sphere(int i, int mid) {
        boolean glass = i == SPHERES - 1;
        each(-9, 9, mid - 9, mid + 9, -9, 9, (x, y, z) -> {
            double dy = y - mid, d = Math.hypot(x, z), r = Math.sqrt(d * d + dy * dy);
            if (r > SHELL) return;
            if (r > AIR) {
                double port = Math.hypot(Math.min(Math.abs(x), Math.abs(z)), dy + 0.5);
                set(x, y, z, d < 3.7 ? Kind.COLLAR : glass ? (dy == 0 || x == 0 || z == 0 ? Kind.FRAME : Kind.GLASS) : port < 1.9 ? Kind.GLASS : port < 2.9 ? Kind.FRAME : Kind.SHELL);
            } else if (dy >= -FLOOR) room(x, y, z);
            else if (dy == -FLOOR - 1) set(x, y, z, glass ? (Math.abs(x) < 3 && Math.abs(z) < 3 || x == 0 || z == 0 || d > 5.4 ? Kind.FRAME : Kind.GLASS) : Kind.HULL);
            else set(x, y, z, glass ? Kind.AIR : Kind.HULL);
        });
        for (int[] at : new int[][] {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}}) {
            set(3 * at[0], mid + 6, 3 * at[1], Kind.LAMP);
            if (!glass) set(5 * at[0], mid - 1, 5 * at[1], Kind.LAMP);
        }
        set(0, mid - FLOOR - 1, -4, Kind.GENERATOR);
    }

    private static void workshop(int y) {
        set(4, y, 4, Kind.CRAFTING);
        set(3, y, 5, Kind.SMITHING);
        set(-4, y, 4, Kind.ANVIL, W);
        set(-5, y, 3, Kind.GRINDSTONE, E);
        set(-4, y, -4, Kind.CHEST_TOOLS, E);
        set(-5, y, -3, Kind.BARREL);
        set(-5, y + 1, -3, Kind.BARREL);
        set(4, y, -4, Kind.TANK);
        set(4, y + 1, -4, Kind.PIPE);
        set(4, y + 2, -4, Kind.PIPE);
    }

    private static void store(int y) {
        for (int[] at : new int[][] {{4, 4, 3}, {3, 5, 2}, {5, 3, 2}, {-4, 4, 2}, {-3, 5, 1}, {4, -4, 2}, {5, -3, 1}, {-5, 3, 3}}) for (int k = 0; k < at[2]; k++) set(at[0], y + k, at[1], Kind.BARREL);
        set(-4, y, -4, Kind.CHEST_STORE, E);
        set(-5, y, 0, Kind.CHEST_STORE, E);
        set(-3, y, -5, Kind.CHAIN);
        for (int k = 1; k < 7; k++) if (dry(-3, y + k, -5)) set(-3, y + k, -5, Kind.CHAIN);
    }

    /** A basin where something was kept, and nothing swims any more. */
    private static void laboratory(int y) {
        each(-6, -4, y, y + 2, -2, 2, (x, yy, z) -> {
            if (dry(x, yy, z)) set(x, yy, z, yy == y ? Kind.HULL : x == -4 || Math.abs(z) == 2 ? Kind.GLASS : yy == y + 2 ? Kind.GLASS : Kind.WATER);
        });
        set(4, y, 4, Kind.BREWING);
        set(3, y, 5, Kind.TABLE);
        set(5, y, 3, Kind.TABLE);
        set(5, y + 1, 3, Kind.CUP);
        set(4, y, -4, Kind.CHEST_LAB, W);
        set(3, y, -5, Kind.SHELF);
        set(3, y + 1, -5, Kind.SHELF);
        set(-2, y, 5, Kind.CAULDRON);
    }

    /** Beds of earth all round; one plant is left. */
    private static void garden(int y) {
        each(-6, 6, y, y, -6, 6, (x, yy, z) -> {
            double d = Math.hypot(x, z);
            if (!dry(x, yy, z) || d < 4.6 || Math.abs(z) <= 1 && x > 0) return;
            set(x, yy, z, Kind.SOIL);
            if (dry(x, yy + 1, z) && Math.floorMod(3 * x + 5 * z, 4) != 0) set(x, yy + 1, z, x == -5 && z == 2 ? Kind.AZALEA : Kind.DEAD);
        });
        for (int[] at : new int[][] {{-4, 3}, {4, -3}, {3, 4}}) for (int k = 0; k < 3; k++) if (dry(at[0], y + 8 - k, at[1])) set(at[0], y + 8 - k, at[1], Kind.VINE);
    }

    private static void tanks(int y) {
        for (int[] at : new int[][] {{4, 4}, {-4, 4}, {-4, -4}, {4, -4}}) for (int k = 0; k < 6; k++) if (dry(at[0], y + k, at[1])) set(at[0], y + k, at[1], k < 3 ? Kind.TANK : Kind.PIPE);
        set(-5, y, 0, Kind.BATTERY, E);
        set(-5, y, 1, Kind.BATTERY, E);
        set(-5, y, -1, Kind.GRATE);
        set(0, y, 5, Kind.GRATE);
        set(1, y, 5, Kind.GRATE);
    }

    /** Down here they listened. */
    private static void listening(int y) {
        set(HYDROPHONE[0], y, HYDROPHONE[2], Kind.HYDROPHONE, N);
        set(SPEAKER[0], y, SPEAKER[2], Kind.SPEAKER, S);
        set(0, y, 4, Kind.BENCH, N);
        for (int[] at : new int[][] {{3, 3}, {3, -3}, {-3, 3}, {-3, -3}}) set(at[0], y - 1, at[1], Kind.LAMP); // underfoot, so that one still sees out
        set(4, y, 3, Kind.LOG, W);
        set(-4, y, 3, Kind.CARPET);
        set(-4, y, 2, Kind.CARPET);
        set(-5, y, 2, Kind.CUP);
    }
}
