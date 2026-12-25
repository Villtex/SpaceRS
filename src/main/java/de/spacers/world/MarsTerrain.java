package de.spacers.world;

/**
 * Mars terrain as a height field in blocks plus a region code for the biomes (docs/planeten/mars.md, "Gelände"):
 * lowland north / highland south with mesas along the boundary, weathered rampart craters, rift canyons with stepped
 * walls, chaos terrain and outflow channels with streamlined islands, shield volcanoes with calderas and pit chains,
 * wind-carved yardangs, dune fields, mid-latitude massifs with ice-rich debris aprons, scalloped mid latitudes and two
 * polar caps, the north one cut by Chasma Boreale; the Hellas basin, gullies on crater walls and barchans.
 * North is -z. Pure math, so it is testable without Minecraft classes.
 */
public final class MarsTerrain {
    /** Region codes, also the biome parameter (continentalness = code / 10). */
    public static final int LOWLANDS = 0, HIGHLANDS = 1, CANYON = 2, VOLCANO = 3, DUNES = 4, NORTH_CAP = 5, SOUTH_CAP = 6, YARDANGS = 7, APRONS = 8;
    static final double LOW = 62, HIGH = 100;
    /** Polar caps start here (|z|), the map ends at 17,500; mid-latitude scallops and ground ice from MID_Z. */
    static final double CAP_Z = 15_000, MID_Z = 10_000;
    static final double CANYON_CELL = 14_000, VOLCANO_CELL = 10_000;
    /** Lowest and highest possible height, for the density function's range. */
    public static final float MIN = -64, MAX = 320;
    /** Centre of the big volcano; its first caldera sits right on it, above the magma chamber. */
    public static final int BIG_VOLCANO_X = 3500, BIG_VOLCANO_Z = 3500;
    /** The one Hellas basin: centre, radius and floor height (the lowest place on Mars). */
    static final double HELLAS_X = -20_000, HELLAS_Z = 7_000, HELLAS_R = 2_500, HELLAS_FLOOR = 35;
    /** Gullies only beyond this |z| (mid latitudes). */
    static final double GULLY_Z = 6_000;

    private MarsTerrain() {}

    public static double height(int x, int z, long salt) {
        return sample(x, z, salt, false);
    }

    public static int region(int x, int z, long salt) {
        return (int) sample(x, z, salt, true);
    }

    private static double sample(double x, double z, long salt, boolean wantRegion) {
        // hemispheric dichotomy: b < 0 lowland, b > 0 highland, boundary wanders around z = 0
        double b = z + 1500 * fbm(x / 6000, z / 6000, 3, salt ^ 1);
        double t = smooth(100, 400, b);
        double low = LOW + 3 * fbm(x / 500, z / 500, 3, salt ^ 2);
        double high = HIGH + 16 * fbm(x / 400, z / 400, 4, salt ^ 3) + 10 * fbm(x / 2500, z / 2500, 2, salt ^ 4);
        double h = low + (high - low) * t;
        double mesa = mesas(x, z, b, salt);
        h = Math.max(h, low + (high - low) * mesa);
        boolean highland = h > (LOW + HIGH) / 2;

        double[] hel = hellas(x, z, salt);
        double basin = hel[0];
        h += (hel[1] - h) * basin + hel[2];

        // polar caps (z beyond +-CAP_Z, edge wobbles)
        double zc = z + 300 * fbm(x / 1200, 0.5, 2, salt ^ 5);
        double north = smooth(-CAP_Z, -CAP_Z - 700, zc), south = smooth(CAP_Z, CAP_Z + 500, zc);

        double[] v = volcano(x, z, salt), c = canyon(x, z, salt);
        h += (v[0] - c[0]) * (1 - basin);
        double volcanoMask = v[1] * (1 - basin), canyonMask = c[1] * (1 - basin);

        double[] y = yardangs(x, z, salt);
        double yardangMask = y[1] * (1 - volcanoMask) * (1 - canyonMask);
        h += yardangMask * y[0];

        double craterAmount = (1 - volcanoMask) * (1 - north) * (1 - south) * (1 - yardangMask);
        double craterFloor = 0;
        if (craterAmount > 0) {
            double[] cr = craters(x, z, salt, (0.35 + 0.65 * t) * (1 - 0.7 * basin)); // Hellas' floor is buried, few craters
            h += craterAmount * cr[0];
            craterFloor = craterAmount * cr[1];
        }

        // dune fields: patches in the lowland and on Hellas' floor, plus a belt in front of the north cap (Olympia Undae)
        double belt = smooth(-12_800, -13_400, zc) * (1 - smooth(-14_600, -15_000, zc));
        double patch = smooth(0.4, 0.55, fbm(x / 1800, z / 1800, 2, salt ^ 6));
        double dunes = Math.max(patch * Math.max(1 - t, smooth(0.9, 0.99, basin)), belt)
                * (1 - volcanoMask) * (1 - canyonMask) * (1 - north) * (1 - yardangMask);
        if (dunes > 0) h += dunes * dunes(x, z, salt);
        // barchans where sand is scarce: at the edge of the dune fields and on the floors of big craters
        double sparse = Math.max(smooth(0.05, 0.2, dunes) * (1 - smooth(0.3, 0.5, dunes)), craterFloor * (1 - dunes));
        double barchan = sparse > 0 ? sparse * (1 - volcanoMask) * (1 - canyonMask) * barchans(x, z, salt) : 0;
        h += barchan;

        double mid = smooth(MID_Z, MID_Z + 600, Math.abs(zc)) * (1 - smooth(CAP_Z - 600, CAP_Z, Math.abs(zc)));
        double apronMask = 0;
        if (mid > 0) {
            h -= mid * (1 - volcanoMask) * pits(x, z, 40, 0.4, 6, 16, 2.5, 4, salt ^ 7);
            double[] a = massif(x, z, salt);
            h += mid * a[0];
            apronMask = mid * a[1];
        }

        double boreale = 0;
        if (north > 0) {
            double[] cb = chasmaBoreale(x, z, north, salt);
            h += north * (40 - troughs(x, z, salt) * (1 - cb[1])) - cb[0];
            if (cb[1] > 0.5) h += 0.6 * dunes(x, z, salt); // dunes on the floor, as in the real one
            boreale = cb[1];
        }
        if (south > 0) h += south * (20 - pits(x, z, 30, 0.5, 5, 12, 3, 1.5, salt ^ 8));

        if (!wantRegion) return Math.max(MIN + 8, Math.min(MAX - 4, h));
        if (boreale > 0.5) return DUNES;
        if (north > 0.5) return NORTH_CAP;
        if (south > 0.5) return SOUTH_CAP;
        if (volcanoMask > 0.5) return VOLCANO;
        if (canyonMask > 0.5) return CANYON;
        if (yardangMask > 0.5) return YARDANGS;
        if (apronMask > 0.5) return APRONS;
        if (dunes > 0.5 || barchan > 0.5) return DUNES;
        return highland ? HIGHLANDS : LOWLANDS;
    }

    /** Fretted terrain: flat-topped mesas with steep sides in a band along the dichotomy boundary; 0..1 of the highland step. */
    static double mesas(double x, double z, double b, long salt) {
        if (b < -900 || b > 450) return 0;
        double p = smooth(-800, 300, b); // chance of a mesa per cell
        double cell = 140, best = 0, wobble = 18 * fbm(x / 40, z / 40, 2, salt ^ 9);
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt ^ 0x51ED, i, k);
                if (unit(s) >= p) continue;
                double px = (i + 0.3 + 0.4 * unit(s = mix(s))) * cell, pz = (k + 0.3 + 0.4 * unit(s = mix(s))) * cell;
                double r = cell * (0.45 + 0.35 * unit(mix(s)));
                double d = Math.hypot(x - px, z - pz) + wobble;
                best = Math.max(best, clamp((r - d) / 6));
            }
        }
        return best;
    }

    /** Centre, radius and seed of a shield volcano. */
    record Volcano(double px, double pz, double r, long s) {}

    /** The shield volcano of the cell around (x, z), or null: the first and largest near the origin. */
    static Volcano volcanoSite(double x, double z, long salt) {
        int i = (int) Math.floor(x / VOLCANO_CELL), k = (int) Math.floor(z / VOLCANO_CELL);
        long s = hash(salt ^ 0x7015, i, k);
        if (i == 0 && k == 0) return new Volcano(BIG_VOLCANO_X, BIG_VOLCANO_Z, 2800, s);
        if (unit(s) > 0.35) return null; // few giants, as on Mars
        double px = (i + 0.3 + 0.4 * unit(s = mix(s))) * VOLCANO_CELL;
        double pz = (k + 0.3 + 0.4 * unit(s = mix(s))) * VOLCANO_CELL;
        double r = 1200 + 1400 * unit(s = mix(s));
        return Math.abs(pz) > MID_Z ? null : new Volcano(px, pz, r, s); // none in the high latitudes
    }

    /** {height to add, mask}: one shield volcano per cell, the first and largest near the origin. */
    static double[] volcano(double x, double z, long salt) {
        Volcano v = volcanoSite(x, z, salt);
        if (v == null) return new double[] {0, 0};
        double px = v.px, pz = v.pz, r = v.r;
        long s = v.s;
        double top = 200 * r / 2800, cliff = 0.2 * top;
        double dx = x - px, dz = z - pz, dist = Math.hypot(dx, dz);
        double angle = Math.atan2(dz, dx);
        double edge = r * (1 + 0.08 * fbm(Math.cos(angle) * 3, Math.sin(angle) * 3, 2, s ^ 1)); // irregular outline
        if (dist > edge + 12) return new double[] {0, 0};
        double h;
        if (dist > edge) {
            h = cliff * (edge + 12 - dist) / 12; // the scarp at the foot (Olympus Rupes)
        } else {
            double q = dist / edge;
            h = cliff + (top - cliff) * 0.5 * (1 + Math.cos(Math.PI * q));
            // lava channels: ridged radial texture on the flanks
            double n = fbm(angle * edge / 60, dist / 250, 2, s ^ 2);
            h += 3 * (1 - Math.abs(n)) * (1 - Math.abs(n)) * smooth(0.1, 0.3, q);
            h -= calderas(dx, dz, r, top, s, px == BIG_VOLCANO_X && pz == BIG_VOLCANO_Z);
            h -= pitChains(dx, dz, dist, angle, r, s);
        }
        return new double[] {h, dist < edge ? 1 : 0};
    }

    /** Two to four overlapping summit calderas with steep walls, each with its own floor depth. */
    static double calderas(double dx, double dz, double r, double top, long s, boolean centred) {
        int n = 2 + (int) (3 * unit(s = mix(s ^ 3)));
        double cut = 0;
        for (int j = 0; j < n; j++) {
            double ox = (unit(s = mix(s)) - 0.5) * 0.12 * r, oz = (unit(s = mix(s)) - 0.5) * 0.12 * r;
            if (centred && j == 0) ox = oz = 0; // the vent down to the magma chamber starts here
            double rc = r * (0.04 + 0.05 * unit(s = mix(s)));
            double depth = Math.min(30, top * (0.08 + 0.07 * unit(s = mix(s))));
            cut = Math.max(cut, depth * clamp((rc - Math.hypot(dx - ox, dz - oz)) / 6));
        }
        return cut;
    }

    /** Lines of deep round pits on the flanks, running down from the summit (collapsed lava tubes, Arsia Mons). */
    static double pitChains(double dx, double dz, double dist, double angle, double r, long s) {
        double cut = 0;
        for (int j = 0; j < 3; j++) {
            long cs = chainSeed(s, j);
            double a = 2 * Math.PI * unit(cs);
            double along = dx * Math.cos(a) + dz * Math.sin(a), across = -dx * Math.sin(a) + dz * Math.cos(a);
            if (Math.abs(across) > 14 || along < 0.3 * r || along > 0.8 * r) continue;
            long ps = pitSeed(cs, along);
            if (unit(ps) > 0.7) continue;
            double centre = (Math.floor(along / 60) + 0.5) * 60, rp = pitRadius(ps);
            double d = Math.hypot(along - centre, across);
            // deep enough to open into the lava tube below (MarsCaves.TUBE_DEPTH)
            cut = Math.max(cut, (30 + 6 * unit(mix(ps ^ 1))) * clamp((rp - d) / 1.5));
        }
        return cut;
    }

    /** Seed of pit chain j (0..2) of a volcano with seed s; the chain runs from the summit in direction 2*pi*unit(seed). */
    static long chainSeed(long s, int j) {
        for (int i = 0; i <= j; i++) s = mix(s ^ (17 + i));
        return s;
    }

    /** Seed of the 60-block segment of a chain at distance {@code along}; a pit sits in its middle if unit(seed) <= 0.7. */
    static long pitSeed(long chainSeed, double along) {
        return mix(chainSeed ^ (long) Math.floor(along / 60));
    }

    static double pitRadius(long pitSeed) {
        return 5 + 5 * unit(mix(pitSeed));
    }

    /**
     * {depth to subtract, mask}: in a row along the equator, per cell at most one long east-west rift (with a shorter
     * parallel companion, like Ius and Tithonium Chasma); most rifts end in chaos terrain in the east, from which an
     * outflow channel runs north into the lowland (like the chaos and Ares/Simud Valles east of Valles Marineris).
     */
    static double[] canyon(double x, double z, long salt) {
        if (z > 4_500 || z < -12_500) return new double[] {0, 0};
        int ci = (int) Math.floor(x / CANYON_CELL);
        double[] best = {0, 0};
        for (int i = ci - 1; i <= ci + 1; i++) { // chaos and channel may reach into the next cell
            long s = hash(salt ^ 0xCA1, i, 0);
            if (unit(s) > 0.85) continue;
            double len = 6000 + 4000 * unit(s = mix(s)), half = 200 + 200 * unit(s = mix(s)), depth = 65 + 20 * unit(s = mix(s));
            double a = (unit(s = mix(s)) - 0.5) * 0.5; // within ~15 degrees of east-west
            double margin = len / 2 + half + 200;
            double px = i * CANYON_CELL + margin + (CANYON_CELL - 2 * margin) * unit(s = mix(s));
            double pz = (unit(s = mix(s)) - 0.5) * 0.4 * CANYON_CELL;
            double dx = x - px, dz = z - pz;
            double u = dx * Math.cos(a) + dz * Math.sin(a), v = -dx * Math.sin(a) + dz * Math.cos(a);
            if (i == ci && Math.abs(u) <= len / 2) {
                double side = unit(mix(s ^ 5)) < 0.5 ? -1 : 1, shift = (unit(mix(s ^ 6)) - 0.5) * 0.4 * len;
                best = deeper(best, chasma(u, v, len, half, depth, s));
                best = deeper(best, chasma(u - shift, v - side * (2.6 * half + 150), 0.55 * len, 0.7 * half, 0.8 * depth, mix(s ^ 7)));
            }
            if (unit(mix(s ^ 11)) < 0.65) {
                double end = len / 2 + 300;
                best = deeper(best, chaos(x, z, u - end, v, 0.7 * depth, s));
                best = deeper(best, outflow(x, z, px + end * Math.cos(a), pz + end * Math.sin(a), s));
            }
        }
        return best;
    }

    private static double[] deeper(double[] a, double[] b) {
        return b[0] > a[0] ? b : a;
    }

    /** Chaos terrain: an oval sunk below the plain, broken into tilted-looking blocks with valleys between them. */
    static double[] chaos(double x, double z, double cu, double v, double depth, long s) {
        double e = (cu / 800) * (cu / 800) + (v / 600) * (v / 600);
        if (e >= 1) return new double[] {0, 0};
        double fade = smooth(1, 0.7, e), cell = 70;
        // distance to the nearest Voronoi edge decides block or valley
        int gx = (int) Math.floor(x / cell), gz = (int) Math.floor(z / cell);
        double d1 = 1e9, d2 = 1e9;
        long nearest = 0;
        for (int i = gx - 1; i <= gx + 1; i++) {
            for (int k = gz - 1; k <= gz + 1; k++) {
                long c = hash(s ^ 0xC4A05, i, k);
                double d = Math.hypot(x - (i + unit(mix(c))) * cell, z - (k + unit(mix(mix(c)))) * cell);
                if (d < d1) { d2 = d1; d1 = d; nearest = c; } else if (d < d2) d2 = d;
            }
        }
        double edge = (d2 - d1) / 2;
        boolean block = unit(nearest) < 0.75 - 0.4 * e; // fewer blocks towards the rim
        double keep = block ? smooth(3, 8, edge) * (1 - 0.35 * unit(mix(nearest ^ 3))) : 0;
        return new double[] {depth * fade * (1 - keep), fade > 0.5 ? 1 : 0};
    }

    /** Outflow channel from (sx, sz) north into the lowland: flat floor, widening and shallowing, teardrop islands. */
    static double[] outflow(double x, double z, double sx, double sz, long s) {
        double t = sz - z, lenC = 5000 + 3000 * unit(mix(s ^ 12));
        if (t < 0 || t > lenC) return new double[] {0, 0};
        double centre = sx + 500 * Math.sin(t / 1800 + 6 * unit(mix(s ^ 13))) * smooth(0, 600, t) + 300 * fbm(t / 2500, 3.5, 2, s ^ 14);
        double w = 180 + 200 * t / lenC, g = x - centre;
        double q = Math.abs(g) / w;
        if (q >= 1) return new double[] {0, 0};
        double cut = 28 * (1 - 0.7 * t / lenC) * smooth(1, 0.75, q) * smooth(lenC, lenC - 800, t);
        // streamlined islands: blunt upstream (south), tail pointing downstream (north)
        for (int k = (int) Math.floor(t / 700) - 1; k <= (int) Math.floor(t / 700); k++) {
            long is = mix(s ^ 0x15 ^ k * 0x9E3779B9L);
            if (unit(is) > 0.55) continue;
            double r = 40 + 60 * unit(is = mix(is)), f = t - (k + 0.5) * 700, o = g - (unit(mix(is)) - 0.5) * 0.6 * w;
            double inside = f < 0 ? r - Math.hypot(f, o) : r * (1 - f / (3 * r)) - Math.abs(o);
            cut *= 1 - clamp(inside / 3);
        }
        return new double[] {cut, cut > 6 ? 1 : 0};
    }

    /** One rift in its own frame (u along, v across): stepped walls, landslide fans, a layered mound on the floor. */
    static double[] chasma(double u, double v, double len, double half, double depth, long s) {
        if (Math.abs(u) > len / 2 || Math.abs(v) > 2 * half + 200) return new double[] {0, 0};
        v -= 120 * fbm(u / 1500, 0.5, 2, s ^ 1);
        double width = half * Math.sqrt(Math.max(0, 1 - Math.pow(2 * u / len, 4))) * (1 + 0.25 * fbm(u / 400, 1.5, 2, s ^ 2));
        if (width <= 1) return new double[] {0, 0};
        double q = Math.abs(v) / width;
        if (q >= 1) return new double[] {0, 0};
        double d = depth * smooth(1, 0.55, q);
        double step = 12; // stepped walls: flat benches, steep risers
        d = step * (Math.floor(d / step) + smooth(0.6, 1, d / step - Math.floor(d / step)));
        // landslide fans at the foot of the walls
        long fs = mix(s ^ (long) Math.floor(u / 400));
        if (unit(fs) < 0.5) {
            double side = unit(mix(fs)) < 0.5 ? -1 : 1, centre = (Math.floor(u / 400) + 0.5) * 400;
            double lobe = Math.exp(-Math.pow((u - centre) / 90, 2));
            if (v * side > 0) d -= depth * 0.35 * lobe * smooth(0.15, 0.6, q) * smooth(1, 0.8, q);
        }
        // a layered mound on the floor (like Mount Sharp)
        double mu = (unit(mix(s ^ 9)) - 0.5) * 0.5 * len;
        double mound = 1 - Math.pow((u - mu) / (0.12 * len), 2) - Math.pow(v / (0.35 * half), 2);
        if (mound > 0) d -= depth * 0.55 * Math.sqrt(mound);
        return new double[] {Math.max(0, d), q < 0.9 ? 1 : 0};
    }

    /**
     * {height to add, mask}: yardangs (Medusae Fossae): a soft deposit near the equator carved by the east wind into
     * long streamlined ridges, blunt at the upwind (east) end, tapering downwind.
     */
    static double[] yardangs(double x, double z, long salt) {
        double m = smooth(0.42, 0.55, fbm(x / 4000, z / 4000, 2, salt ^ 20)) * (1 - smooth(5000, 7000, Math.abs(z)));
        if (m <= 0) return new double[] {0, 0};
        double cw = 200, cl = 30, ridge = 0;
        int ci = (int) Math.floor(x / cw), ck = (int) Math.floor(z / cl);
        for (int i = ci - 1; i <= ci + 1; i++) {
            for (int k = ck - 1; k <= ck + 1; k++) {
                long s = hash(salt ^ 0x7A2D, i, k);
                if (unit(s) > 0.8) continue;
                double hx = (i + unit(s = mix(s))) * cw, hz = (k + 0.3 + 0.4 * unit(s = mix(s))) * cl;
                double len = 80 + 100 * unit(s = mix(s)), wid = 6 + 6 * unit(s = mix(s)), top = 8 + 10 * unit(mix(s));
                double f = hx - x, g = z - hz; // f: 0 at the head, growing downwind (west)
                if (f < -wid || f > len) continue;
                double w = f < 0 ? Math.sqrt(wid * wid - f * f) : wid * Math.sqrt(1 - f / len);
                if (w <= 0 || Math.abs(g) >= w) continue;
                double along = f < 0 ? 1 : Math.pow(1 - f / len, 0.7);
                ridge = Math.max(ridge, top * along * Math.sqrt(1 - (g / w) * (g / w)));
            }
        }
        return new double[] {m * (4 + ridge), m};
    }

    /** {height to add, apron mask}: mid-latitude massifs, each in an ice-rich, lobate debris apron with brain-terrain ridges. */
    static double[] massif(double x, double z, long salt) {
        double cell = 1100;
        int i = (int) Math.floor(x / cell), k = (int) Math.floor(z / cell);
        long s = hash(salt ^ 0x3A55, i, k);
        if (unit(s) > 0.3) return new double[] {0, 0};
        double px = (i + 0.35 + 0.3 * unit(s = mix(s))) * cell, pz = (k + 0.35 + 0.3 * unit(s = mix(s))) * cell;
        double r = 50 + 70 * unit(s = mix(s)), top = 25 + 20 * unit(s = mix(s));
        double dx = x - px, dz = z - pz, d = Math.hypot(dx, dz), angle = Math.atan2(dz, dx);
        double reach = 2.6 * r * (1 + 0.15 * fbm(Math.cos(angle) * 2, Math.sin(angle) * 2, 2, s)); // lobate outline
        if (d >= reach) return new double[] {0, 0};
        double rock = top * clamp((r - d) / 8);
        double q = Math.max(0, (d - r) / (reach - r));
        double apron = 0.35 * top * Math.sqrt(1 - q) * (1 + 0.08 * Math.sin(d / 5 + 3 * fbm(dx / 60, dz / 60, 2, s ^ 1)));
        return new double[] {Math.max(rock, apron), d > r - 2 ? 1 : 0};
    }

    /** Chasma Boreale: one wide canyon cutting from the edge of the north cap almost to the pole, through the layered ice. */
    static double[] chasmaBoreale(double x, double z, double north, long salt) {
        double x0 = (unit(hash(salt ^ 0xB0, 0, 0)) - 0.5) * 50_000;
        double along = -(z + CAP_Z) + 300; // 0 a little outside the cap edge, growing towards the pole
        if (along < 0 || along > 2_600) return new double[] {0, 0};
        double across = x - x0 - 600 * Math.sin(along / 900);
        double half = 450 - 250 * along / 2_600;
        double q = Math.abs(across) / half;
        if (q >= 1) return new double[] {0, 0};
        double cut = (40 * north + 8) * smooth(1, 0.6, q) * smooth(2_600, 2_200, along);
        return new double[] {cut, cut > 20 ? 1 : 0};
    }

    /**
     * Hellas: {share of the basin's own height 0..1, that height, rugged rim mountains to add}. Gentle slopes from the
     * floor up to a ring of peaks; the edge wobbles.
     */
    static double[] hellas(double x, double z, long salt) {
        double d = Math.hypot(x - HELLAS_X, z - HELLAS_Z);
        if (d > 1.4 * HELLAS_R) return new double[] {0, 0, 0};
        double t = (d + 200 * fbm(x / 900, z / 900, 2, salt ^ 20)) / HELLAS_R;
        double floor = HELLAS_FLOOR + 3 * fbm(x / 400, z / 400, 2, salt ^ 21);
        double ring = Math.exp(-(t - 1) * (t - 1) / (0.09 * 0.09));
        return new double[] {smooth(0.95, 0.55, t), floor, ring * 45 * (1 - Math.abs(fbm(x / 250, z / 250, 3, salt ^ 22)))};
    }

    /**
     * Weathered craters: shallow (depth ~ diameter / 10), filled floors, central peaks in big ones, rampart ejecta,
     * gullies on the pole-facing walls of big ones in mid latitudes. {height to add, floor of a big crater 0..1}.
     */
    static double[] craters(double x, double z, long salt, double density) {
        double[][] layers = {{64, 0.35, 4, 14}, {256, 0.3, 14, 45}, {1024, 0.3, 45, 180}, {3000, 0.3, 180, 450}};
        double h = 0, floor = 0, gullyLat = smooth(GULLY_Z, GULLY_Z + 600, Math.abs(z));
        for (int layer = 0; layer < layers.length; layer++) {
            double[] l = layers[layer];
            double cell = l[0];
            int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
            for (int i = cx - 1; i <= cx + 1; i++) {
                for (int k = cz - 1; k <= cz + 1; k++) {
                    long s = hash(salt ^ (0xC2A7 + layer), i, k);
                    if (unit(s) >= l[1] * density) continue;
                    double px = (i + unit(s = mix(s))) * cell, pz = (k + unit(s = mix(s))) * cell;
                    double r = l[2] + (l[3] - l[2]) * Math.pow(unit(s = mix(s)), 2);
                    if (Math.abs(x - px) > 2 * r || Math.abs(z - pz) > 2 * r) continue;
                    boolean rampart = unit(mix(s)) < 0.6;
                    double dist = Math.hypot(x - px, z - pz);
                    h += r * crater(dist / r, r, rampart);
                    if (r >= 30 && gullyLat > 0) h += gullyLat * gullies(x - px, z - pz, r, z, mix(s ^ 0x6A11));
                    if (r >= 40) floor = Math.max(floor, smooth(0.6, 0.4, dist / r));
                }
            }
        }
        return new double[] {h, floor};
    }

    /**
     * Gullies on the pole-facing inner wall of a crater (offset dx, dz from its centre, radius r, at latitude z): narrow
     * channels from below the rim down to the foot of the wall, each ending in a small debris fan on the floor.
     */
    static double gullies(double dx, double dz, double r, double z, long s) {
        double dist = Math.hypot(dx, dz), t = dist / r;
        if (t < 0.48 || t > 0.97) return 0;
        double facing = smooth(0.3, 0.7, -Math.signum(z) * dz / dist); // the wall on the equator side faces the pole
        if (facing == 0) return 0;
        double spacing = 7, along = (Math.atan2(dz, dx) + Math.PI) * r / spacing; // gully slots along the rim
        if (unit(mix(s ^ (long) Math.floor(along))) > 0.6) return 0;
        double across = Math.abs(along - Math.floor(along) - 0.5) * spacing * t; // blocks from the slot's middle line
        double channel = 1.5 * clamp(1 - across / 1.25) * smooth(0.97, 0.9, t) * smooth(0.63, 0.7, t);
        double fan = t < 0.66 ? 1.2 * clamp(1 - across / (1.25 + 25 * (0.66 - t))) * (t - 0.48) / 0.18 : 0;
        return facing * (fan - channel);
    }

    /** Crescent dunes on an east wind: gentle back to the east, steep slip face to the west, horns reaching west. */
    static double barchans(double x, double z, long salt) {
        double cell = 90, h = 0;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt ^ 0xBA7C, i, k);
                if (unit(s) >= 0.5) continue;
                double px = (i + unit(s = mix(s))) * cell, pz = (k + unit(s = mix(s))) * cell;
                double w = 15 + 25 * unit(mix(s)), v = 2 * (z - pz) / w;
                if (Math.abs(v) >= 1) continue;
                double side = 1 - v * v, d = px - x - 0.6 * w * v * v; // d: blocks downwind (west) of the crest
                double shape = d <= 0 ? clamp(1 + d / (0.7 * w * side + 2)) : clamp(1 - d / 2);
                h = Math.max(h, Math.min(6, w / 6) * side * shape * shape * (3 - 2 * shape));
            }
        }
        return h;
    }

    /** Height of a crater of radius 1 at distance t (radius r in blocks only decides the central peak). */
    static double crater(double t, double r, boolean rampart) {
        if (t >= 2) return 0;
        if (t >= 1) {
            double rim = 0.06 * (2 - t) * (2 - t);
            // rampart ejecta: a flat lobe out to ~1.7 r ending in a low ridge
            return rampart ? Math.max(rim, 0.035 * smooth(1.85, 1.65, t)) : rim;
        }
        double bowl = Math.max(0.2 * (t * t - 1), -0.2 * 0.6) + 0.06 * t * t * t * t;
        if (r > 40) bowl += 0.1 * smooth(0.18, 0, t); // central peak
        return bowl;
    }

    /** Transverse dunes across an east wind: gentle stoss side, steep lee side, crests broken up by noise. */
    static double dunes(double x, double z, long salt) {
        double p = (x + 60 * fbm(z / 300, x / 300, 2, salt ^ 10)) / 45;
        double f = p - Math.floor(p);
        double shape = f < 0.75 ? f / 0.75 : (1 - f) / 0.25;
        double amp = 7 * smooth(-0.3, 0.3, fbm(x / 160, z / 90, 2, salt ^ 11));
        return amp * shape * shape * (3 - 2 * shape);
    }

    /** North cap troughs: curved bands, steep on the equator side, gentle on the pole side, up to 14 blocks deep. */
    static double troughs(double x, double z, long salt) {
        double q = (z + 500 * Math.sin(x / 2300 + 2 * fbm(x / 4000, 0.5, 2, salt ^ 12))) / 900;
        double f = q - Math.floor(q);
        double cut = f < 0.06 ? f / 0.06 : f < 0.3 ? 1 - (f - 0.06) / 0.24 : 0;
        return 14 * cut * smooth(-0.4, 0.2, fbm(x / 1500, z / 1500, 2, salt ^ 13));
    }

    /** Round pits with a flat floor: cell size, chance, radius range, depth and wall width in blocks. */
    static double pits(double x, double z, double cell, double chance, double rMin, double rMax, double depth, double wall, long salt) {
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        double cut = 0;
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt, i, k);
                if (unit(s) >= chance) continue;
                double px = (i + unit(s = mix(s))) * cell, pz = (k + unit(s = mix(s))) * cell;
                double r = rMin + (rMax - rMin) * unit(mix(s));
                cut = Math.max(cut, depth * clamp((r - Math.hypot(x - px, z - pz)) / wall));
            }
        }
        return cut;
    }

    /** Fractal value noise in about -1..1. */
    static double fbm(double x, double z, int octaves, long salt) {
        double sum = 0, amp = 1, norm = 0;
        for (int o = 0; o < octaves; o++) {
            sum += amp * noise(x, z, salt + o);
            norm += amp;
            amp *= 0.5;
            x *= 2.03;
            z *= 2.03;
        }
        return sum / norm;
    }

    public static double noise(double x, double z, long salt) {
        int ix = (int) Math.floor(x), iz = (int) Math.floor(z);
        double fx = fade(x - ix), fz = fade(z - iz);
        double a = lattice(salt, ix, iz), b = lattice(salt, ix + 1, iz);
        double c = lattice(salt, ix, iz + 1), d = lattice(salt, ix + 1, iz + 1);
        return a + (b - a) * fx + (c - a) * fz + (a - b - c + d) * fx * fz;
    }

    private static double lattice(long salt, int x, int z) {
        return unit(hash(salt, x, z)) * 2 - 1;
    }

    private static double fade(double t) {
        return t * t * t * (t * (t * 6 - 15) + 10);
    }

    /** 0 at a, 1 at b (either order), smooth in between. */
    static double smooth(double a, double b, double x) {
        double t = clamp((x - a) / (b - a));
        return t * t * (3 - 2 * t);
    }

    static double clamp(double t) {
        return t < 0 ? 0 : t > 1 ? 1 : t;
    }

    static long hash(long salt, long i, long k) {
        return mix(salt ^ i * 0x9E3779B97F4A7C15L ^ k * 0xC2B2AE3D27D4EB4FL);
    }

    /** SplitMix64 finaliser (as in {@link Craters}). */
    static long mix(long z) {
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return z ^ (z >>> 31);
    }

    static double unit(long s) {
        return (s >>> 11) * 0x1.0p-53;
    }
}
