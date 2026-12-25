package de.spacers.world;

import static de.spacers.world.MarsTerrain.smooth;

import org.joml.Vector3d;

/**
 * Saturn's air (docs/planeten/saturn.md, Teil 13zu): no ground, only layers down to a pressure floor, the strongest wind in the
 * game up to 30° from the equator, and at the north pole the hexagon, a storm with six straight walls: inside them the cloud
 * tops lie deeper, and in the still eye in its middle deeper again. Also where the planet's ring stands in the sky and where
 * its shadow falls. Pure maths, no Minecraft classes.
 */
public final class SaturnAir {
    /** Lower faces of the layers, y: golden haze above {@link #HAZE}, then ammonia, brown and water clouds, the helium rain, the pressure floor below {@link #FLOOR}. */
    public static final double HAZE = 650, AMMONIA = 480, BROWN = 320, WATER = 190, FLOOR = 70;
    /** Tops of the haze, of the clouds in the hexagon and of those in its eye, y; and how much higher the haze piles up at the hexagon's walls, over so many blocks. */
    public static final double TOP = 850, PIT = 520, SHAFT = 330, RIM = 60, RIM_WIDE = 700;
    /** z from the equator to a pole (a quarter of the 135,000-block circumference). */
    public static final double POLE = 33_750;
    /**
     * The hexagon: middle, distance from there to its six walls (two of them face north and south) and radius of the eye, blocks. The real
     * one lies on the pole and is four times as wide; on the map, which has no pole, it would be a mere strip along the edge.
     */
    public static final double HEX_X = 0, HEX_Z = -31_500, HEX = 1_500, EYE = 350;
    /** Which way its walls face, east and south: the first 30° south of east, the others on from there by 60° each. */
    public static final double[] WALL_X = new double[6], WALL_Z = new double[6];
    static {
        for (int k = 0; k < 6; k++) {
            WALL_X[k] = Math.cos(Math.toRadians(30 + 60 * k));
            WALL_Z[k] = Math.sin(Math.toRadians(30 + 60 * k));
        }
    }
    /** On the ball in system space the hexagon does lie on the pole, its walls this far from it, degrees; ships come in and out by that picture up to {@link #CAP}. */
    static final double HEX_ANGLE = 14, CAP = 20;

    /** The equatorial jet blows up to this |z| (30°), past it weak ones {@link #WEAK} times as strong, LANE blocks wide. */
    static final double JET = 11_250, WEAK = 0.15, LANE = 3_000;
    /** The jet in the walls of the hexagon: share of the equator's strength, how far it reaches to both sides, how round its corners are, blocks. */
    static final double HEX_WIND = 0.5, HEX_REACH = 350, CORNER = 40;

    /** The ring's edges in planet radii (saturn.json: 1.25 and 6,200 of 2,700), and the zones between them (as {@link RingTerrain}): Cassini's division from and to. */
    public static final double RING_IN = 1.25, RING_OUT = 6_200 / 2_700.0;
    private static final double B_RING = RingTerrain.B_RING / RingTerrain.PLANET, CASSINI = RingTerrain.CASSINI / RingTerrain.PLANET, A_RING = RingTerrain.A_RING / RingTerrain.PLANET;
    /** The sun stands this far north of the plane of the ring, radians: the ring's shadow falls on the south. */
    public static final double SUN_NORTH = Math.toRadians(15);

    private SaturnAir() {}

    /** Distance from the walls of the hexagon, blocks: below 0 inside them. */
    public static double hexagon(double x, double z) {
        double far = -Double.MAX_VALUE;
        for (int k = 0; k < 6; k++) far = Math.max(far, across(k, x, z));
        return far - HEX;
    }

    /** How far x/z lies from the hexagon's middle towards its wall {@code k}. */
    private static double across(int k, double x, double z) {
        return (x - HEX_X) * WALL_X[k] + (z - HEX_Z) * WALL_Z[k];
    }

    /** Height of the cloud tops at x/z. */
    public static double top(double x, double z) {
        double wall = hexagon(x, z), pit = wall >= 0 ? TOP + RIM * Math.pow(smooth(RIM_WIDE, 0, wall), 2) : TOP + RIM + (PIT - TOP - RIM) * smooth(0, -30, wall);
        return pit + (SHAFT - pit) * smooth(EYE, EYE - 15, Math.hypot(x - HEX_X, z - HEX_Z));
    }

    /** How deep in the clouds a place is: 0 over their tops (black sky, stars, the ring), 1 from 40 blocks down (nothing but fog). */
    public static double clouds(double x, double z, double y) {
        return Math.clamp((top(x, z) - y) / 40, 0.0, 1.0);
    }

    /** °C at height y: −139 in the haze, 0 at the top of the water clouds, 150 at the pressure floor and below. */
    public static double temperature(double y) {
        if (y >= HAZE) return -139;
        if (y >= BROWN) return -139 * (y - BROWN) / (HAZE - BROWN);
        return Math.min(150, 150 * (BROWN - y) / (BROWN - FLOOR));
    }

    /** Share of the daylight that reaches down to y: less and less below the ammonia clouds. */
    public static double light(double y) {
        return 1 - 0.75 * smooth(AMMONIA, WATER, y);
    }

    /**
     * Wind at x/z, y (x = east, z = south) as a share of the equator's full strength, before gusts: a broad jet to the east round the
     * equator, weak ones towards the poles, and the jet along the walls of the hexagon, counter-clockwise seen from above, straight
     * along each and turning sharply at the corners. Weak over the haze, none at the space boundary (y 1000).
     */
    public static Vector3d wind(double x, double z, double y) {
        double far = Math.abs(z), east = far < JET ? Math.pow(Math.cos(Math.PI / 2 * far / JET), 2) : WEAK * Math.pow(Math.sin(Math.PI * (far - JET) / LANE), 2);
        double height = y > TOP ? 0.3 * Math.max(0, 1000 - y) / (1000 - TOP) : 1 - 0.7 * smooth(HAZE, TOP, y);
        Vector3d w = new Vector3d(east * height, 0, 0);
        double wall = hexagon(x, z);
        if (wall > HEX_REACH) return w;
        Vector3d jet = new Vector3d();
        for (int k = 0; k < 6; k++) {
            double share = Math.exp((across(k, x, z) - HEX - wall) / CORNER);
            jet.add(WALL_Z[k] * share, 0, -WALL_X[k] * share);
        }
        if (jet.lengthSquared() > 0) jet.normalize();
        jet.mul(HEX_WIND * smooth(HEX_REACH, 0, Math.abs(wall)) * smooth(TOP + 60, TOP, y));
        return w.lerp(jet, smooth(HEX_REACH, 0, wall));
    }

    // ---------------------------------------------------------------- the hexagon from space

    /** Where a ship coming in over direction {@code dir} of the turning ball arrives, x and z: over the pole in or beside the hexagon; {@code null} elsewhere (the usual map). */
    public static double @org.jspecify.annotations.Nullable [] arrival(Vector3d dir) {
        double angle = Math.toDegrees(dir.angle(new Vector3d(0, 1, 0)));
        if (angle > CAP) return null;
        double r = angle / HEX_ANGLE * HEX, lon = Math.atan2(dir.z, dir.x);
        return new double[] {HEX_X + r * Math.cos(lon), HEX_Z + r * Math.sin(lon)};
    }

    /** The other way: the direction over which a ship leaves from x/z; {@code null} away from the hexagon. */
    public static @org.jspecify.annotations.Nullable Vector3d departure(double x, double z) {
        double dx = x - HEX_X, dz = z - HEX_Z, angle = Math.toRadians(Math.hypot(dx, dz) / HEX * HEX_ANGLE), lon = Math.atan2(dz, dx);
        return angle > Math.toRadians(CAP) ? null : new Vector3d(Math.sin(angle) * Math.cos(lon), Math.cos(angle), Math.sin(angle) * Math.sin(lon));
    }

    // ---------------------------------------------------------------- the ring

    /** Latitude of z, radians, north positive. */
    private static double latitude(double z) {
        return -Math.PI / 2 * Math.clamp(z / POLE, -1.0, 1.0);
    }

    /** Where the point of the ring {@code r} planet radii out and {@code angle} radians east of here stands in the sky at z: east, up (below 0 under the horizon), south. */
    public static Vector3d ringInSky(double z, double r, double angle) {
        double lat = latitude(z), tilt = Math.abs(lat) < 0.012 ? 0.012 : lat; // from the equator itself the ring would be thinner than a hair
        return new Vector3d(r * Math.sin(angle), r * Math.cos(angle) * Math.cos(tilt) - 1, r * Math.cos(angle) * Math.sin(tilt));
    }

    /** Direction to the sun seen from the planet's middle: towards the meridian here, east, north; {@code sunAngle} 0 at noon, as vanilla turns it. */
    public static Vector3d sun(double sunAngle) {
        return new Vector3d(Math.cos(SUN_NORTH) * Math.cos(sunAngle), -Math.cos(SUN_NORTH) * Math.sin(sunAngle), Math.sin(SUN_NORTH));
    }

    /** How much of the sun the ring takes from the cloud tops at z, 0 to 1: dark stripes over the south, a bright line between them under Cassini's division. */
    public static double ringShadow(double z, double sunAngle) {
        double lat = latitude(z), t = -Math.sin(lat) / Math.sin(SUN_NORTH);
        if (t <= 0 || Math.cos(sunAngle) <= 0) return 0;
        Vector3d sun = sun(sunAngle);
        return thickness(Math.hypot(Math.cos(lat) + t * sun.x, t * sun.y));
    }

    /** How little light the ring lets through at {@code r} planet radii. */
    static double thickness(double r) {
        double soft = 0.015;
        return 0.2 * smooth(RING_IN - soft, RING_IN + soft, r) + 0.7 * smooth(B_RING - soft, B_RING + soft, r) - 0.8 * smooth(CASSINI - soft, CASSINI + soft, r)
                + 0.45 * smooth(A_RING - soft, A_RING + soft, r) - 0.55 * smooth(RING_OUT - soft, RING_OUT + soft, r);
    }

    /** How brightly the ring lights the night at z, 0 to 1: most at middle latitudes; edge-on over the equator, under the horizon round the poles. */
    public static double ringLight(double z) {
        double lat = Math.abs(latitude(z));
        return Math.sin(2 * lat) * smooth(Math.toRadians(64), Math.toRadians(48), lat);
    }
}
