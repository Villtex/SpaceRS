package de.spacers.world;

import static de.spacers.world.MarsTerrain.clamp;
import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

import java.util.ArrayList;
import java.util.List;

import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

/**
 * Where Triton's geysers stand and how their gas moves (docs/planeten/triton.md, "Wärme und Geysire"). The same in every world, so server, client and
 * terrain work it out for themselves and nothing is sent. The great ones blow while the sun shines: a column straight up to {@link #TOP}, where it bends at a
 * right angle, a plume from there to the west, and at its end a curtain of dust sinking to the ground. Small ones take turns. Everywhere on the
 * cap lie dead vents, each at the tip of a fan of soot blown to the north-east. Pure math, testable.
 */
public final class TritonGeysers {
    /** Height all the great columns bend at (8 km), length of the plume (150 km), where its dust begins to sink, blocks. */
    public static final double TOP = 290, PLUME = 330, SINKS = 265;
    /** Speed of the gas in the column, the plume and the sinking dust, blocks/tick; whoever rides along sideways gets a little more than half of it (vanilla brakes them). */
    static final double UP = 0.9, WEST = 0.72, DOWN = 0.35;
    /** A small geyser rises to this height above the ground, blows for ON of every CYCLE ticks. */
    public static final double SMALL = 55;
    static final long CYCLE = 2_400, ON = 900;
    /** Level the gas comes out at (the floor of the vents is deeper). */
    public static final double GROUND = TritonTerrain.PLAIN + 5;
    private static final double FAN_CELL = 640;

    private TritonGeysers() {}

    /** A vent: middle, radius of its throat, depth of the funnel; whether gas comes out, and whether of a great geyser. */
    public record Vent(double x, double z, double r, double deep, boolean alive, boolean great, long seed) {
        /** Height of the gas over a place in the column. */
        public double top() {
            return great ? TOP : GROUND + SMALL;
        }

        /** How hard it blows, 0 to 1, by the daylight (0 to 1) and the time. */
        public double strength(double day, double time) {
            double sun = smooth(0.35, 0.75, day);
            if (!alive || sun <= 0) return 0;
            if (great) return sun;
            double t = (time + unit(seed) * CYCLE) % CYCLE;
            return sun * smooth(0, 40, t) * smooth(ON, ON - 60, t);
        }
    }

    /** Mahilani (50.5° S 0.5° W), Hili (57° S 35° E), and the two Voyager saw but nobody named. */
    static final Vent[] GREAT = {new Vent(-26, 2_595, 5, 16, true, true, 1), new Vent(1_799, 2_929, 5, 16, true, true, 2), new Vent(-1_580, 2_240, 4.5, 15, true, true, 3),
            new Vent(3_420, 2_620, 4.5, 15, true, true, 4)};
    /** Fields of small geysers {x, z}, five vents each. */
    static final int[][] FIELDS = {{240, 2_330}, {1_560, 3_160}, {-780, 1_830}, {-3_350, 2_750}, {2_600, 3_420}, {5_900, 2_480}, {-6_700, 3_050}, {700, 3_900}};
    private static final List<Vent> SMALL_ONES = new ArrayList<>();

    static {
        for (int[] f : FIELDS) for (int i = 0; i < 5; i++) {
            long s = hash(TritonTerrain.FIXED ^ 40, f[0], i);
            double a = 2 * Math.PI * (i + 0.7 * unit(s)) / 5, d = 16 + 16 * unit(mix(s));
            SMALL_ONES.add(new Vent(f[0] + Math.round(d * Math.cos(a)), f[1] + Math.round(d * Math.sin(a)), 1.8, 4, true, false, s));
        }
    }

    /** A fan of soot: its vent, direction it was blown in, length. */
    record Fan(Vent vent, double cos, double sin, double length) {}

    private static @Nullable Fan fan(int i, int j) {
        long s = hash(TritonTerrain.FIXED ^ 41, i, j), s2 = mix(s), s3 = mix(s2), s4 = mix(s3), s5 = mix(s4);
        if (unit(s) > 0.8) return null;
        double x = (i + 0.1 + 0.8 * unit(s2)) * FAN_CELL, z = (j + 0.1 + 0.8 * unit(s3)) * FAN_CELL;
        if (TritonTerrain.cap(x, z) < 90 || Math.abs(x) > 9_100 || z > 4_500) return null;
        for (Vent g : GREAT) if (Math.hypot(g.x - x, g.z - z) < 260) return null; // they have fans of their own
        double a = Math.toRadians(45 + 24 * (unit(s4) - 0.5)), size = unit(s5);
        return new Fan(new Vent(Math.round(x), Math.round(z), 2.5 + 1.5 * size, 9 + 4 * size, false, false, s), Math.cos(a), -Math.sin(a), 70 + 150 * size);
    }

    /** Fans of dead vents that may reach a place, and the ones of the great geysers. */
    static List<Fan> fans(double x, double z) {
        List<Fan> out = new ArrayList<>();
        int i = (int) Math.floor(x / FAN_CELL), j = (int) Math.floor(z / FAN_CELL);
        for (int di = -1; di <= 1; di++) for (int dj = -1; dj <= 1; dj++) {
            Fan f = fan(i + di, j + dj);
            if (f != null) out.add(f);
        }
        for (Vent g : GREAT) if (Math.hypot(g.x - x, g.z - z) < 260) out.add(new Fan(g, Math.sqrt(0.5), -Math.sqrt(0.5), 220));
        return out;
    }

    /** Vent whose funnel or rim lies at a place. */
    static @Nullable Vent ventOver(double x, double z) {
        if (z < 700) return null;
        for (Vent v : SMALL_ONES) if (Math.abs(v.x - x) < 14 && Math.abs(v.z - z) < 14 && Math.hypot(v.x - x, v.z - z) < v.r * 2.6 + 9) return v;
        for (Fan f : fans(x, z)) if (Math.hypot(f.vent.x - x, f.vent.z - z) < f.vent.r * 2.6 + 9) return f.vent;
        return null;
    }

    /** Whether jump crystals grow on the ground there (Teil 13zz13): in the throats of dead vents, thick at the bottom, up to half the wall. */
    static boolean crystal(int x, int z) {
        Vent v = ventOver(x, z);
        return v != null && !v.alive && unit(hash(v.seed, x, z)) < 0.35 * smooth(1.7 * v.r, 0.5 * v.r, Math.hypot(v.x - x, v.z - z));
    }

    /** How thick the soot of old eruptions lies, 0 to about 1. */
    static double soot(double x, double z) {
        double most = 0;
        for (Fan f : fans(x, z)) {
            double dx = x - f.vent.x, dz = z - f.vent.z, u = dx * f.cos + dz * f.sin, v = Math.abs(dz * f.cos - dx * f.sin), wide = 6 + 0.32 * u;
            most = Math.max(most, 1.3 - Math.hypot(dx, dz) / 14);
            if (u > 0 && u < f.length) most = Math.max(most, 1.2 * (1 - u / f.length) * clamp(1.4 * (1 - v / wide)));
        }
        return clamp(most);
    }

    /** Middles of the fields of small geysers, x and z. */
    public static int[][] fields() {
        return FIELDS;
    }

    /** Living vents whose gas may be seen or felt within {@code reach} blocks. */
    public static List<Vent> alive(double x, double z, double reach) {
        List<Vent> out = new ArrayList<>();
        for (Vent v : GREAT) if (Math.hypot(v.x - x, v.z - z) < reach + PLUME) out.add(v);
        for (Vent v : SMALL_ONES) if (Math.hypot(v.x - x, v.z - z) < reach) out.add(v);
        return out;
    }

    /** Dead vents within {@code reach} blocks, the nearest first. */
    static List<Vent> dead(double x, double z, double reach) {
        List<Vent> out = new ArrayList<>();
        for (int i = (int) Math.floor((x - reach) / FAN_CELL); i <= (x + reach) / FAN_CELL; i++) for (int j = (int) Math.floor((z - reach) / FAN_CELL); j <= (z + reach) / FAN_CELL; j++) {
            Fan f = fan(i, j);
            if (f != null && Math.hypot(f.vent.x - x, f.vent.z - z) < reach) out.add(f.vent);
        }
        out.sort(java.util.Comparator.comparingDouble(v -> Math.hypot(v.x - x, v.z - z)));
        return out;
    }

    /** Half width of the column at a height. */
    public static double wide(double r, double y) {
        return r + 0.018 * Math.max(0, y - GROUND);
    }

    /** What the gas drives everything towards at a place, blocks/tick; {@code null} where there is none. */
    public static @Nullable Vector3d flow(double x, double y, double z, double day, double time) {
        if (day < 0.35 || z < 1_500 || y < 60 || y > TOP + 16) return null;
        for (Vent v : GREAT) {
            double west = v.x - x, side = Math.abs(z - v.z);
            if (west < -20 || west > PLUME + 40 || side > 30) continue;
            double s = v.strength(day, time);
            if (s > 0.3) {
                Vector3d f = great(v, west, y, z - v.z);
                if (f != null) return f;
            }
        }
        if (y > GROUND + SMALL) return null;
        for (Vent v : SMALL_ONES) if (Math.abs(v.x - x) < 4 && Math.abs(v.z - z) < 4 && v.strength(day, time) > 0.3) return column(v.x - x, v.z - z, v.r, y, GROUND + SMALL);
        return null;
    }

    private static @Nullable Vector3d great(Vent v, double west, double y, double dz) {
        if (y > TOP - 14 && west > -wide(v.r, y) && west < PLUME + 20 && Math.abs(dz) < 11 + 0.04 * west) // the plume, at its end it comes down
            return new Vector3d(-WEST, west > SINKS + 20 ? -DOWN : 0.03 * (TOP - 2 - y), -0.01 * dz);
        if (y <= TOP - 14 && west > SINKS && west < PLUME + 40 && Math.abs(dz) < 26) return new Vector3d(-0.05, -DOWN, 0);
        return y <= TOP - 14 ? column(west, -dz, v.r, y, TOP) : null;
    }

    /** Up inside a column of radius {@code r}, and in towards its middle ({@code dx}, {@code dz} from here). */
    static @Nullable Vector3d column(double dx, double dz, double r, double y, double top) {
        double wide = wide(r, y);
        return dx * dx + dz * dz > wide * wide || y > top ? null : new Vector3d(0.03 * dx, UP * smooth(top + 6, top - 12, y), 0.03 * dz);
    }
}
