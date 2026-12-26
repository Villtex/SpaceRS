package de.spacers.world;

import static de.spacers.world.MarsTerrain.smooth;

import org.joml.Vector3d;

/**
 * Neptune's air (docs/planeten/neptun.md, Teil 13zz5): clouds down to a sea without a surface and a pressure floor, a hard wind to
 * the west round the equator with shock fronts racing along in it, and the Great Dark Spot, a storm that is born, wanders to the
 * equator and dies there, a hole in the clouds down to the sea. Everything that moves is worked out from the game time alone, so
 * server and client agree without sending it. Pure maths, no Minecraft classes.
 */
public final class NeptuneAir {
    /** Lower faces of the layers, y: haze above {@link #HAZE}, methane, hydrogen sulphide and water clouds, the sea, the pressure floor below {@link #FLOOR}. */
    public static final double HAZE = 820, METHANE = 640, SULFIDE = 460, WATER = 300, FLOOR = 60;
    /** Tops of the methane clouds and height of the white streaks over them, y. */
    public static final double TOP = 840, CIRRUS = 885;
    /** z from the equator to a pole (a quarter of the 105,000-block circumference), and all the way round. */
    public static final double POLE = 26_250, AROUND = 4 * POLE;
    /** Solar power against the overworld's (really 1/900). */
    public static final double SOLAR = 1 / 32.0;
    /** The magnetic poles, 47° from those it turns about (x, z blocks, on opposite sides), and how far from them the aurora stands. */
    public static final double MAGNETIC_X = 26_250, MAGNETIC_Z = 12_540, OVAL = 5_000;
    /** The wind blows west up to this latitude, degrees, and past it east, {@link #EAST} times as strong. */
    static final double CALM = 50, EAST = 0.6;

    private NeptuneAir() {}

    private static double latitude(double z) {
        return Math.min(90, 90 * Math.abs(z) / POLE);
    }

    /** East–west distance {@code dx} the short way round the planet. */
    private static double round(double dx) {
        return dx - AROUND * Math.rint(dx / AROUND);
    }

    // ---------------------------------------------------------------- the dark spot

    /** Half axes of the full-grown spot, blocks (to scale); inside {@link #EYE} it is still and clear. */
    public static final double SPOT_A = 4_400, SPOT_B = 2_200, EYE = JupiterAir.EYE;
    /** One lives this many ticks (48 hours), born at the first latitude and gone at the second, drifting west so many blocks a tick. */
    static final double LIFE = 48 * 72_000.0, BORN = 40, GONE = 4, SPOT_DRIFT = 0.025;

    /** The dark spot at one moment: its middle, its size as a share of the full-grown one, and how strong and deep it is, 0 to 1. */
    public record Spot(double x, double z, double size, double power) {
        /** Distance of x/z from the middle in half axes: 0 in the middle, 1 on the edge. */
        public double at(double x, double z) {
            return Math.hypot(round(x - this.x) / (SPOT_A * size), (z - this.z) / (SPOT_B * size));
        }

        /** From x/z to its middle {east, south}, blocks, the short way round the planet. */
        public double[] from(double x, double z) {
            return new double[] {round(this.x - x), this.z - z};
        }

        /** 1 south of the equator, −1 north of it. */
        public double side() {
            return z > 0 ? 1 : -1;
        }
    }

    /** Which spot since the beginning there is at {@code time}. */
    public static long storm(double time) {
        return (long) Math.floor(time / LIFE);
    }

    /** How its middle moves, blocks a tick to the east and to the south. */
    public static double[] spotDrift(double time) {
        return new double[] {-SPOT_DRIFT, spot(time).side() * POLE / 90 * (GONE - BORN) / LIFE};
    }

    /** The one spot there is at {@code time}, in the south and in the north by turns, each somewhere else round the planet. */
    public static Spot spot(double time) {
        double n = Math.floor(time / LIFE), age = time / LIFE - n, grown = Math.min(smooth(0, 0.04, age), smooth(1, 0.92, age));
        double side = n % 2 == 0 ? 1 : -1, x = MarsTerrain.unit(MarsTerrain.mix((long) n + 0x4E657074L)) * AROUND - SPOT_DRIFT * LIFE * age;
        return new Spot(round(x), side * POLE / 90 * (BORN + (GONE - BORN) * age), 0.25 + 0.75 * grown, grown);
    }

    /** Height of the cloud tops at x/z: a wide funnel in the spot, down to the sea in its eye. */
    public static double top(double x, double z, Spot spot) {
        return TOP - (TOP - WATER) * spot.power * smooth(0.95, EYE, spot.at(x, z));
    }

    /** How deep in the clouds a place is: 0 over their tops, 1 from 40 blocks down (nothing but fog). */
    public static double clouds(double x, double z, double y, Spot spot) {
        return Math.clamp((top(x, z, spot) - y) / 40, 0.0, 1.0);
    }

    // ---------------------------------------------------------------- by height

    private static final double[][] WARMTH = {{830, -218}, {810, -201}, {METHANE, -201}, {SULFIDE, -20}, {400, 0}, {WATER, 0}, {270, 20}, {180, 20}, {FLOOR, 150}};

    /** °C at height y: −218 in the haze and −201 in the methane clouds (both more than a suit stands), 0 in the water clouds, a mild 20 in the sea, 150 at the pressure floor. */
    public static double temperature(double y) {
        if (y >= WARMTH[0][0]) return WARMTH[0][1];
        for (int i = 1; i < WARMTH.length; i++) {
            double[] over = WARMTH[i - 1], under = WARMTH[i];
            if (y >= under[0]) return over[1] + (under[1] - over[1]) * (over[0] - y) / (over[0] - under[0]);
        }
        return 150;
    }

    /** Share of the daylight that reaches down to a place: none under the clouds, but in the eye of the spot a shaft of it far into the sea. */
    public static double light(double x, double z, double y, Spot spot) {
        return Math.max(smooth(WATER, METHANE, y), spot.power * smooth(0.5, EYE, spot.at(x, z)) * smooth(FLOOR, WATER, y));
    }

    // ---------------------------------------------------------------- wind

    /** How hard it blows at height y: weak in the haze, all of it in the hydrogen sulphide clouds, nothing in the sea and at the space boundary (y 1000). */
    private static double height(double y) {
        double h = y >= HAZE ? 0.2 + 0.6 * smooth(HAZE + 40, HAZE, y) : y >= METHANE ? 1 - 0.2 * smooth(METHANE, HAZE, y) : smooth(WATER, SULFIDE, y);
        return h * Math.clamp((1000 - y) / 100, 0.0, 1.0);
    }

    /** The wind to the east by latitude (below 0 to the west), as a share of the equator's. */
    private static double zonal(double z) {
        double lat = latitude(z);
        return lat < CALM ? -Math.cos(Math.PI / 2 * lat / CALM) : EAST * Math.sin(Math.PI * (lat - CALM) / (90 - CALM));
    }

    /** Wind at x/z, y (x = east, z = south) as a share of the equator's full strength, before gusts; on the edge of the spot half as strong again, turning as an anticyclone. */
    public static Vector3d wind(double x, double z, double y, double time) {
        Spot s = spot(time);
        Vector3d w = new Vector3d(zonal(z), 0, 0);
        JupiterAir.whirl(w, round(x - s.x), z - s.z, SPOT_A * s.size, SPOT_B * s.size, s.side(), JupiterAir.SPOT_WIND * s.power, JupiterAir.SPOT_OUT, 0);
        return w.mul(height(y));
    }

    /** Share of a ship's weight the sea carries at height y: more the deeper, all of it at y 200, where it floats by itself; further down it pushes up. */
    public static double lift(double y) {
        return Math.clamp((WATER - y) / (WATER - NeptuneIce.LEVEL), 0.0, (WATER - FLOOR) / (WATER - NeptuneIce.LEVEL));
    }

    // ---------------------------------------------------------------- shock fronts

    /** So many fronts round the planet, racing west this many blocks per tick (a ship adrift in the wind makes at most 1.5): one comes by about every three minutes. */
    static final int FRONTS = 12;
    public static final double FRONT_SPEED = 2.5;
    private static final double SPACING = AROUND / FRONTS;
    /** Half as thick as a front is, blocks, and the push in its middle, m/s². */
    public static final double FRONT_HALF = 20, FRONT_PUSH = 20;

    /** How far east of x/z the nearest front stands, blocks: above 0 it is still coming, below 0 it has gone by. */
    public static double front(double x, double z, double time) {
        double bend = 500 * Math.sin(z / 2_600), at = (x + FRONT_SPEED * time - bend) / SPACING, near = Double.MAX_VALUE;
        for (double k = Math.floor(at) - 1; k <= Math.floor(at) + 2; k++) { // each a little early or late
            double d = (k + 0.3 * (2 * MarsTerrain.unit(MarsTerrain.mix(Math.floorMod((long) k, FRONTS) + 0x46726F6EL)) - 1) - at) * SPACING;
            if (Math.abs(d) < Math.abs(near)) near = d;
        }
        return near;
    }

    /** How strong fronts are at a place, 0 to 1: only where the west wind is at its fastest, none in and round the spot. */
    public static double fronts(double x, double z, double y, Spot spot) {
        return smooth(0.45, 0.75, -zonal(z) * height(y)) * (1 - spot.power * smooth(1.5, 1.1, spot.at(x, z)));
    }

    /** Push of a front on a ship at x/z, y now, m/s² to the west; 0 between them. */
    public static double shock(double x, double z, double y, double time) {
        double d = front(x, z, time);
        return Math.abs(d) >= FRONT_HALF ? 0 : FRONT_PUSH * Math.cos(Math.PI / 2 * d / FRONT_HALF) * fronts(x, z, y, spot(time));
    }
}
