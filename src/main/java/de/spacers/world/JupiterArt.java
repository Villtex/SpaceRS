package de.spacers.world;

/**
 * Cells of the builds on the gas planets (docs/planeten/jupiter-bauwerke.md, Teil 13y1), pure: probe, lightning station,
 * observatory, refinery, tanker wreck and those on Saturn, Uranus and Neptune share one palette ({@link JupiterBuild} turns a cell into a block). The observatory's living module comes
 * from {@link IceStationLayout#module}, so its kinds keep the same names.
 */
public enum JupiterArt {
    NONE, AIR,
    // the ice station module's kinds, by the same names as IceStationLayout.Kind
    HULL, FLOOR, GLASS, BARS, SOLAR, CARPET, FRAME, ACCENT, POST, SLAB, BARREL, SLAB_TOP, STAIR_UPPER, STAIR_LOWER,
    DOOR_LOWER, DOOR_UPPER, BUTTON_NEG, BUTTON_POS, BED_FOOT, BED_HEAD, GENERATOR, DESK, LANTERN, CHEST_SUPPLIES,
    // probe
    TITANIUM, BAND, SHIELD, MELT, SCORCH, LIGHT, CHUTE_WHITE, CHUTE_ORANGE, CHAIN, DEBRIS,
    // lightning station: copper conductor, lightning rods up and down, glass insulators, the collector, batteries facing +w / -w
    CONDUCTOR, CROWN, ROD_UP, ROD_DOWN, INSULATOR, COLLECTOR, BATTERY_POS, BATTERY_NEG,
    // decks, the observatory dome and telescope; the one chest of each build
    DECK, DOME, TUBE, LENS, CHEST,
    // refinery (Teil 13y2): the envelope's orange gores and load tapes, the burner on its grate with the dead campfires,
    // the ladder up the riser, gas scoops on the booms, fuel tank blocks as the pump at the dock
    ORANGE, SEAM, GRATE, BURNER, CAMPFIRE, LADDER, SCOOP, PUMP,
    // the storm altar on the refinery deck (Teil 13z4)
    ALTAR,
    // the skeleton in the eye of Saturn's hexagon (Teil 13zv): bone by the way it runs, weathered bone, the dark in its sockets, dry skin,
    // pale threads and their ends, the mouths of the organ's pipes
    BONE_U, BONE_Y, BONE_W, OLD_BONE, SOCKET, SKIN, STRAND, STRAND_TIP, PIPE,
    // the buoy for Cassini: gold foil, the boom, the plaque, a standing lantern
    FOIL, BOOM, PLAQUE, LANTERN_UP,
    // the diamond catcher on Uranus' core (Teil 13zz2): dark rock and posts that reach down to the ground, grit, black ice, lava, skin and ribs of the
    // cups that open and close; bulbs without power, stairs up +u, the edge runners in their trough with a little ground grit, hopper and chest of the yield, console and switch, the little gantry, its titanium
    ROCK, LEG, GRIT, BLACK_ICE, LAVA, PETAL, PETAL_RIB, LAMP, STAIR_U, MILLSTONE, MILL_RIM, TROUGH, GRIT_LAYER, HOPPER, CHEST_YIELD, CONSOLE, SWITCH, PAD, GANTRY, RAIL, BARREL_TITANIUM,
    // the crushed diving ship: a crease in its hull, half blocks of its sloping floor and low ceiling
    CREASE, DECK_LOW, DECK_HIGH,
    // the buoy for Voyager 2 on Neptune (Teil 13zz8): a boom to the side, a rod along u, the balloon's blue gores
    BOOM_W, POST_U, CHUTE_BLUE;

    /** A build in its own frame: u forward, y up from its anchor, w to the side. */
    public interface Plan {
        JupiterArt block(int u, int y, int w);
    }

    /** Distance from (x, y, z) to the segment a → b. */
    static double segment(double x, double y, double z, double[] a, double[] b) {
        double dx = b[0] - a[0], dy = b[1] - a[1], dz = b[2] - a[2];
        double t = Math.clamp(((x - a[0]) * dx + (y - a[1]) * dy + (z - a[2]) * dz) / (dx * dx + dy * dy + dz * dz), 0, 1);
        double px = a[0] + t * dx - x, py = a[1] + t * dy - y, pz = a[2] + t * dz - z;
        return Math.sqrt(px * px + py * py + pz * pz);
    }

    /**
     * Whether the segment a → b passes through the cell (u ± 0.5, y .. y + 1, w ± 0.5): the cells of a line drawn this way
     * share faces, so bars along it join up (a chain only joins straight up and down).
     */
    static boolean crosses(int u, int y, int w, double[] a, double[] b) {
        double t0 = 0, t1 = 1;
        double[] lo = { u - 0.5, y, w - 0.5 };
        for (int i = 0; i < 3; i++) {
            double d = b[i] - a[i];
            if (Math.abs(d) < 1e-9) {
                if (a[i] < lo[i] || a[i] > lo[i] + 1) return false;
                continue;
            }
            double ta = (lo[i] - a[i]) / d, tb = (lo[i] + 1 - a[i]) / d;
            t0 = Math.max(t0, Math.min(ta, tb));
            t1 = Math.min(t1, Math.max(ta, tb));
            if (t0 > t1) return false;
        }
        return true;
    }

    /** Deterministic noise in [0, 1) per cell. */
    static double hash(long seed, int x, int y, int z, int salt) {
        long h = seed ^ salt * 0x632BE59BD9B4E019L;
        h ^= x * 0x9E3779B97F4A7C15L;
        h = Long.rotateLeft(h, 23) ^ y * 0xC2B2AE3D27D4EB4FL;
        h = Long.rotateLeft(h, 31) ^ z * 0x165667B19E3779F9L;
        h *= 0xFF51AFD7ED558CCDL;
        h ^= h >>> 33;
        return (h >>> 11) * 0x1.0p-53;
    }

    /** Whether the candidate chunk is the one of its grid (cells of {@code grid} chunks) that block x/z falls to. */
    static boolean fixedChunk(int cx, int cz, int x, int z, int grid) {
        int half = grid / 2;
        return Math.floorDiv((x >> 4) - cx + half, grid) == 0 && Math.floorDiv((z >> 4) - cz + half, grid) == 0;
    }
}
