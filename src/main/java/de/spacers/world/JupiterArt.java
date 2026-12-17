package de.spacers.world;

/**
 * Cells of the floating Jupiter builds (docs/planeten/jupiter-bauwerke.md, Teil 13y1), pure: probe, lightning station and
 * observatory share one palette ({@link JupiterBuild} turns a cell into a block). The observatory's living module comes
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
    DECK, RIM, DOME, TUBE, LENS, CHEST;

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
}
