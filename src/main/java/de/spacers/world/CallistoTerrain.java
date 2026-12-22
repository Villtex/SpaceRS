package de.spacers.world;

import static de.spacers.world.MarsTerrain.fbm;
import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

/**
 * Callisto's terrain as a height field in blocks, a surface kind for the biomes and where frost lies
 * (docs/planeten/kallisto.md, "Gelände"): a saturated, shallow crater plain with central pits, the ring basins Valhalla
 * and Asgard (bright flat centre, rings of ridges and inward-facing scarps), bright palimpsests, crater chains and
 * fields of sharp ice knobs; frost on rims and knob tops, everywhere in the polar regions. Pure math, so it is testable
 * without Minecraft.
 */
public final class CallistoTerrain {
    /** Surface kinds, also the biome parameter (continentalness = code / 10). */
    public static final int PLAINS = 0, BRIGHT = 1, KNOBS = 2, POLAR = 3;
    public static final float MIN = -64, MAX = 320;
    /** Polar region beyond this |z| (z spans ±8,750). */
    static final double POLE = 7_700;
    /** Ring basins: centre x, z, radius of the bright centre, of the outermost ring, number of rings (Valhalla 14° N 56° W, Asgard 32° N 140° W). */
    static final double[][] BASINS = {{-5_450, -1_350, 700, 4_000, 10}, {-13_600, -3_100, 350, 1_850, 6}};
    /** Floor height of the basin centres. */
    static final double CENTRE = 66;
    /** Crater layers: cell size, chance, smallest and largest radius (reach 2 r stays within one cell). */
    private static final double[][] LAYERS = {{48, 0.4, 3, 10}, {160, 0.65, 10, 35}, {560, 0.6, 35, 130}, {1_500, 0.5, 130, 350}};
    static final int CHAINS = 6;

    private CallistoTerrain() {}

    /** Knob parts this many blocks above the ground around them carry frost. */
    public static final int KNOB_FROST = 6;

    /**
     * Height, surface kind and frost (rims, polar regions) of one column; {@code ground} is the height without the ice
     * knobs (the terrain smears narrow knobs over 4-block cells, so their frost goes by the real block height, {@link HoarfrostFeature}).
     */
    public record Point(double height, int region, boolean frost, double ground) {}

    public static double height(int x, int z, long salt) {
        return at(x, z, salt).height;
    }

    public static int region(int x, int z, long salt) {
        return at(x, z, salt).region;
    }

    public static Point at(int x, int z, long salt) {
        double base = 74 + 8 * fbm(x / 2_000.0, z / 2_000.0, 3, salt ^ 1) + 2 * fbm(x / 200.0, z / 200.0, 3, salt ^ 2);
        double bright = 0, calm = 0, rings = 0;
        for (int b = 0; b < BASINS.length; b++) {
            double[] s = BASINS[b];
            double d = Math.hypot(x - s[0], z - s[1]);
            double centre = smooth(s[2] * 1.05, s[2] * 0.85, d);
            double floor = CENTRE + 1.5 * fbm(x / 300.0, z / 300.0, 2, salt ^ 3);
            base += (floor - base) * smooth(s[2] * 1.4, s[2], d);
            bright = Math.max(bright, centre);
            // the rings are younger than most craters: fewer of them, and hardly any in the centre
            calm = Math.max(calm, Math.max(0.9 * centre, 0.4 * smooth(s[3] * 1.15, s[3] * 0.95, d)));
            rings += rings(x, z, d, s, salt ^ (40 + b));
        }
        double pal = palimpsests(x, z, salt);
        bright = Math.max(bright, pal);
        calm = Math.max(calm, pal);

        Crater c = new Crater();
        craters(LAYERS, x, z, salt, c);
        chains(x, z, salt, c);
        double density = smooth(0, 0.35, fbm(x / 3_000.0, z / 3_000.0, 2, salt ^ 7)) * Math.max(0, 1 - 2 * calm); // rare in the basins
        double ground = base + c.height * (1 - calm) + rings;
        double h = Math.max(MIN + 10, Math.min(MAX - 10, ground + knobs(x, z, salt, density)));

        boolean polar = Math.abs(z) + 200 * fbm(x / 500.0, z / 500.0, 2, salt ^ 8) > POLE;
        int region = bright > 0.5 ? BRIGHT : polar ? POLAR : density > 0.5 ? KNOBS : PLAINS;
        double patch = fbm(x / 40.0, z / 40.0, 2, salt ^ 9);
        boolean frost = region != BRIGHT && (c.rim && calm < 0.5 && patch > -0.3 || polar && patch > 0.1);
        return new Point(h, region, frost, ground);
    }

    /** Sum of the craters at a point; {@link #rim} if it lies on a rim (frost there). */
    static final class Crater {
        double height;
        boolean rim;

        void add(double t, double r) {
            height += crater(t, r);
            if (r >= 8 && t > 1 - Math.min(0.2, 10 / r) && t < 1 + Math.min(0.3, 16 / r)) rim = true; // a band at most ~25 wide
        }
    }

    /** Craters of the {@code layers} (cell size, chance, smallest and largest radius) at a column, also for Ganymede. */
    static void craters(double[][] layers, int x, int z, long salt, Crater out) {
        for (int layer = 0; layer < layers.length; layer++) {
            double[] l = layers[layer];
            int cx = (int) Math.floor(x / l[0]), cz = (int) Math.floor(z / l[0]);
            for (int i = cx - 1; i <= cx + 1; i++) {
                for (int k = cz - 1; k <= cz + 1; k++) {
                    long s = hash(salt ^ 61 ^ layer, i, k);
                    if (unit(s) >= l[1]) continue;
                    double px = (i + unit(s = mix(s))) * l[0], pz = (k + unit(s = mix(s))) * l[0];
                    double r = l[2] + (l[3] - l[2]) * Math.pow(unit(mix(s)), 2);
                    out.add(Math.hypot(x - px, z - pz) / r, r);
                }
            }
        }
    }

    /**
     * Height of a crater of radius {@code r} at distance {@code t} (in radii): {@link Craters#profile}, but shallow (the ice
     * crust gives way: depth about a tenth of the diameter), with a central pit instead of a peak from r 30.
     */
    static double crater(double t, double r) {
        if (t >= 2) return 0;
        double depth = Math.min(0.2 * r, 3 + 0.06 * r);
        double h = depth / Craters.DEPTH * Craters.profile(t);
        if (r >= 30) h -= 0.6 * depth * Math.exp(-sq(t / 0.12));
        return h;
    }

    /**
     * Rings of a basin {@code s} at distance {@code d}: rings spread out geometrically from the centre to the outermost
     * ring; the inner ones are ridges, the outer ones scarps facing the centre with a trough at their foot. Wobbly and
     * broken by noise.
     */
    static double rings(int x, int z, double d, double[] s, long salt) {
        double inner = s[2], outer = s[3];
        int n = (int) s[4];
        if (d < inner || d > outer * 1.1 + 400) return 0;
        double dd = d * (1 + 0.025 * fbm(x / 500.0, z / 500.0, 2, salt));
        double step = Math.log(outer / inner) / n;
        int k0 = (int) Math.round(Math.log(dd / inner) / step), ridges = (int) Math.ceil(0.4 * n);
        double h = 0;
        for (int k = Math.max(1, k0 - 1); k <= Math.min(n, k0 + 1); k++) {
            double rk = inner * Math.exp(k * step), u = dd - rk;
            double gate = smooth(-0.35, -0.15, fbm(x / 700.0, z / 700.0, 2, salt ^ k));
            if (gate <= 0) continue;
            if (k <= ridges) h += gate * (7 + 3 * unit(hash(salt, k, 1))) * Math.exp(-sq(u / 25));
            else {
                double height = 10 + 5 * unit(hash(salt, k, 2)), back = Math.min(400, 0.45 * rk * (Math.exp(step) - 1));
                h += gate * (height * smooth(-3, 3, u) * smooth(back, 0, u) - 6 * Math.exp(-sq((u + 10) / 8)));
            }
        }
        return h;
    }

    /** Palimpsests: per 3,000-block cell maybe one bright flat disc of radius 50..200; 1 inside, 0 outside. */
    static double palimpsests(int x, int z, long salt) {
        double cell = 3_000;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        long s = hash(salt ^ 51, cx, cz);
        if (unit(s) >= 0.35) return 0;
        double px = (cx + 0.1 + 0.8 * unit(s = mix(s))) * cell, pz = (cz + 0.1 + 0.8 * unit(s = mix(s))) * cell;
        double r = 50 + 150 * unit(mix(s));
        return smooth(r, 0.85 * r, Math.hypot(x - px, z - pz));
    }

    /**
     * Crater chains: {@link #CHAINS} straight rows of equal craters, 600..1,400 long, laid out once from the salt.
     */
    private static void chains(int x, int z, long salt, Crater out) {
        for (int j = 0; j < CHAINS; j++) {
            long s = hash(salt ^ 31, j, 0);
            double px = (unit(s) - 0.5) * 32_000, pz = (unit(s = mix(s)) - 0.5) * 14_000, a = Math.PI * unit(s = mix(s));
            double r = 15 + 25 * unit(s = mix(s)), spacing = 1.8 * r, len = 600 + 800 * unit(mix(s));
            double u = (x - px) * Math.cos(a) + (z - pz) * Math.sin(a), v = -(x - px) * Math.sin(a) + (z - pz) * Math.cos(a);
            if (Math.abs(v) > 2.4 * r || u < -2.4 * r || u > len + 2.4 * r) continue;
            int n = (int) (len / spacing), k0 = (int) Math.round(u / spacing);
            for (int k = Math.max(0, k0 - 1); k <= Math.min(n, k0 + 1); k++) {
                double rk = r * (0.9 + 0.2 * unit(hash(s, k, 3)));
                out.add(Math.hypot(u - k * spacing, v) / rk, rk);
            }
        }
    }

    /**
     * Ice knobs: in 20-block cells with chance {@code 0.55 · density} a sharp, lobed spike 8..25 high and 2.5..5.5 wide,
     * on a low skirt of debris.
     */
    static double knobs(int x, int z, long salt, double density) {
        if (density <= 0) return 0;
        double cell = 20, h = 0;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt ^ 71, i, k);
                if (unit(s) >= 0.55 * density) continue;
                double px = (i + unit(s = mix(s))) * cell, pz = (k + unit(s = mix(s))) * cell;
                double r = 2.5 + 3 * unit(s = mix(s)), height = 8 + 17 * sq(unit(s = mix(s)));
                double a = Math.atan2(z - pz, x - px), d = Math.hypot(x - px, z - pz);
                double t = d / (r * (1 + 0.25 * Math.sin(3 * a + 6.3 * unit(mix(s)))));
                h += 1.5 * smooth(2 * r, r, d);
                if (t >= 1) continue;
                h += height * Math.pow(1 - t, 1.5);
            }
        }
        return h;
    }

    private static double sq(double v) {
        return v * v;
    }
}
