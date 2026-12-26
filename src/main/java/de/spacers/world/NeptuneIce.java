package de.spacers.world;

import static de.spacers.world.MarsTerrain.fbm;
import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.noise;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

import java.util.ArrayList;
import java.util.List;

/**
 * The drift ice in Neptune's sea (docs/planeten/neptun.md, Teil 13zz6): bergs of ice so hard pressed that it stays ice in the warm, floating
 * where the sea carries them, gathered in fields with open sea between. Each is a cut block with a flat top to land on, a keel and slanting
 * spires; the big ones have tunnels to a cave in their middle, whose walls glimmer with veins of heavy ice. Pure maths, no Minecraft classes.
 */
public final class NeptuneIce {
    /** The blocks: nothing, hot ice, heavy ice. */
    public static final byte NONE = 0, HOT = 1, HEAVY = 2;
    /** Bergs float round this y, at most so far over or under it. */
    static final double LEVEL = 200, SPREAD = 45;
    /** One berg at most in each cell of this many blocks; their radius from, to; they reach so far out of it, spires and all. */
    private static final double CELL = 88, SMALL = 9, BIG = 40;
    public static final double REACH = 1.6;
    /** From this radius on a berg has a cave. */
    private static final double HOLLOW = 20;

    /**
     * The berg the station is cut into (docs/planeten/neptun-bauwerke.md, Teil 13zz8), the same in every world: middle of a chunk, the middle of the berg, its radius. No cave in it,
     * no other berg close by, and a dense field round it.
     */
    public static final int STATION_X = 4_808, STATION_Y = 226, STATION_Z = 2_408;
    static final double STATION_R = 40;
    private static final double STATION_FIELD = 700, STATION_CLEAR = 24;
    private static final Berg STATION = Berg.of(STATION_X + 0.5, STATION_Y, STATION_Z + 0.5, STATION_R, 1688).solid();
    /** The largest berg of all, deep down north of the station, the same in every world too: in it is the hall of the god of the sea ({@link ThroneHallLayout}, Teil 13zz10). */
    public static final int HALL_X = 4_808, HALL_Y = 153, HALL_Z = 2_255;
    static final double HALL_R = 64;
    static final Berg HALL = Berg.of(HALL_X + 0.5, HALL_Y, HALL_Z + 0.5, HALL_R, 10590).solid();

    private NeptuneIce() {}

    /** Blocks between x/z and the middle of the station. */
    private static double station(double x, double z) {
        return Math.hypot(x - STATION_X, z - STATION_Z);
    }

    /** Whether the berg of the station, or what hangs under it, may be here. */
    public static boolean atStation(double x, double z) {
        return station(x, z) < REACH * STATION_R;
    }

    /** Whether one of the two bergs with something built in them may be here. */
    public static boolean built(double x, double z) {
        return atStation(x, z) || Math.hypot(x - HALL_X, z - HALL_Z) < REACH * HALL_R;
    }

    /** Share of the cells round x/z with a berg in it, 0 in the open sea. */
    static double field(double x, double z, long salt) {
        return 0.85 * Math.max(smooth(-0.02, 0.25, fbm(x / 900, z / 900, 2, salt)), smooth(STATION_FIELD, STATION_FIELD / 2, station(x, z)));
    }

    /** Every berg that may reach into the columns {@code x0…x1}, {@code z0…z1}. */
    public static List<RingTerrain.Body> bergs(int x0, int z0, int x1, int z1, long salt) {
        List<RingTerrain.Body> all = new ArrayList<>();
        double reach = BIG * REACH;
        for (Berg b : new Berg[] {STATION, HALL}) if (b.x >= x0 - b.wide() && b.x <= x1 + b.wide() && b.z >= z0 - b.wide() && b.z <= z1 + b.wide()) all.add(b);
        for (long i = (long) Math.floor((x0 - reach) / CELL); i * CELL <= x1 + reach; i++)
            for (long k = (long) Math.floor((z0 - reach) / CELL); k * CELL <= z1 + reach; k++) {
                long h = hash(salt, i, k);
                double x = (i + unit(h = mix(h))) * CELL, z = (k + unit(h = mix(h))) * CELL;
                if (unit(h = mix(h)) >= field(x, z, salt)) continue;
                double big = unit(h = mix(h)), r = SMALL + (BIG - SMALL) * big * big;
                if (station(x, z) < STATION_R + STATION_CLEAR + r || Math.hypot(x - HALL_X, z - HALL_Z) < HALL_R + STATION_CLEAR + r) continue;
                double y = LEVEL + (unit(h = mix(h)) + unit(h = mix(h)) - 1) * SPREAD * (1 - 0.6 * r / BIG);
                all.add(Berg.of(x, y, z, r, h));
            }
        return all;
    }

    /** The block at x/y/z. */
    public static byte block(int x, int y, int z, long salt) {
        return RingTerrain.block(bergs(x, z, x, z, salt), x + 0.5, y + 0.5, z + 0.5);
    }

    /**
     * A berg around its middle: a ball cut by planes ({@code cuts}: nx, ny, nz, distance), flat at {@code roof}, a third deeper below; {@code spires}: foot x, y, z,
     * direction x, y, z, length, half width; {@code tunnels}: the directions its two tunnels leave the cave in, x, y, z each, empty without one.
     */
    record Berg(double x, double y, double z, double r, double roof, double[] cuts, double[][] spires, double[][] tunnels, long seed) implements RingTerrain.Body {
        private static final double KEEL = 1.35;

        static Berg of(double x, double y, double z, double r, long seed) {
            long h = mix(seed);
            double[] cuts = new double[44];
            for (int i = 0; i < cuts.length; i += 4) {
                double up = 1.7 * unit(h = mix(h)) - 0.95, a = 2 * Math.PI * unit(h = mix(h)), flat = Math.sqrt(1 - up * up);
                cuts[i] = flat * Math.cos(a);
                cuts[i + 1] = up;
                cuts[i + 2] = flat * Math.sin(a);
                cuts[i + 3] = r * (0.6 + 0.35 * unit(h = mix(h)));
            }
            double[][] spires = new double[2 + (int) (4 * unit(h = mix(h)))][];
            for (int i = 0; i < spires.length; i++) {
                double a = 2 * Math.PI * unit(h = mix(h)), up = unit(h = mix(h)) < 0.6 ? 0.45 + 0.4 * unit(h = mix(h)) : -0.9 + 0.5 * unit(h = mix(h)), flat = Math.sqrt(1 - up * up);
                double dx = flat * Math.cos(a), dz = flat * Math.sin(a), length = r * (0.6 + 0.3 * unit(h = mix(h)));
                spires[i] = new double[] {0.6 * r * dx, 0.35 * r * up, 0.6 * r * dz, dx, up, dz, length, r * (0.13 + 0.1 * unit(h = mix(h)))};
            }
            double[][] tunnels = new double[r < HOLLOW ? 0 : 2][];
            double turn = 2 * Math.PI * unit(h = mix(h));
            for (int i = 0; i < tunnels.length; i++) { // out on opposite sides, one a little up, one down
                double a = turn + Math.PI * i + 1.2 * (unit(h = mix(h)) - 0.5), up = i == 0 ? 0.15 : -0.45, flat = Math.sqrt(1 - up * up);
                tunnels[i] = new double[] {flat * Math.cos(a), up, flat * Math.sin(a)};
            }
            return new Berg(x, y, z, r, r * (0.3 + 0.2 * unit(h = mix(h))), cuts, spires, tunnels, h);
        }

        Berg solid() {
            return new Berg(x, y, z, r, roof, cuts, spires, new double[0][], seed);
        }

        @Override
        public double wide() {
            return REACH * r;
        }

        @Override
        public double high() {
            return REACH * r;
        }

        @Override
        public byte at(double dx, double dy, double dz) {
            double h = dy > 0 ? dy : dy / KEEL, depth = Math.min(roof - dy, 1.1 * r - Math.sqrt(dx * dx + h * h + dz * dz));
            for (int i = 0; i < cuts.length && depth >= 0; i += 4) depth = Math.min(depth, cuts[i + 3] - cuts[i] * dx - cuts[i + 1] * h - cuts[i + 2] * dz);
            boolean core = depth >= 0;
            for (int i = 0; i < spires.length && !core; i++) if (spire(spires[i], dx, dy, dz)) return HOT;
            if (!core) return NONE;
            double cave = cave(dx, dy, dz);
            if (cave < 0) return NONE;
            if (cave < 1.3 && noise((x + dx - 0.7 * dy) / 3.5, (z + dz + 0.7 * dy) / 3.5, seed ^ 5) > 0.35) return HEAVY; // crystals on the walls of the cave
            // two sheets of heavy ice right through it, torn into patches
            for (int i = 0; i < 2; i++) {
                double across = cuts[4 * i] * dx + cuts[4 * i + 1] * dy + cuts[4 * i + 2] * dz;
                if (Math.abs(across - 0.12 * r * (i == 0 ? 1 : -1)) < 0.75 && noise((x + dx + 0.6 * dy) / 6, (z + dz - 0.6 * dy) / 6, seed + i) > 0.25) return HEAVY;
            }
            return HOT;
        }

        /** Inside a six-sided spire that runs out to a point. */
        private static boolean spire(double[] s, double dx, double dy, double dz) {
            double px = dx - s[0], py = dy - s[1], pz = dz - s[2], along = px * s[3] + py * s[4] + pz * s[5];
            if (along < 0 || along > s[6]) return false;
            double flat = Math.sqrt(1 - s[4] * s[4]), ux = -s[5] / flat, uz = s[3] / flat; // u level, v square to it and to the spire
            double u = px * ux + pz * uz, v = px * uz * -s[4] + py * flat + pz * ux * s[4];
            double out = Math.max(Math.abs(u), Math.max(Math.abs(0.5 * u + 0.866 * v), Math.abs(0.5 * u - 0.866 * v)));
            return out < s[7] * Math.min(1, 1.6 * (1 - along / s[6]));
        }

        /** Blocks from the wall of the cave or of one of its tunnels, below 0 inside them; far away without one. */
        private double cave(double dx, double dy, double dz) {
            if (tunnels.length == 0) return 9;
            double rough = noise(dx / 5 + dy / 7, dz / 5 - dy / 7, seed), wide = 0.34 * r, high = 0.2 * r;
            double wall = (Math.sqrt(dx * dx / (wide * wide) + dy * dy / (high * high) + dz * dz / (wide * wide)) - 1 - 0.15 * rough) * high;
            for (double[] t : tunnels) {
                double along = dx * t[0] + dy * t[1] + dz * t[2];
                if (along > 0) wall = Math.min(wall, Math.sqrt(Math.max(0, dx * dx + dy * dy + dz * dz - along * along)) - 2.4 - 0.7 * rough);
            }
            return wall;
        }
    }
}
