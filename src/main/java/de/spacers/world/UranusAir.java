package de.spacers.world;

import static de.spacers.world.MarsTerrain.smooth;

import org.joml.Vector3d;

/**
 * Uranus' air (docs/planeten/uranus.md, Teil 13zx): five layers from the freezing haze down to the clear, dark land on the core,
 * always day over the north and night over the south, since the planet lies on its side with the north pole towards the sun, and
 * wind by latitude. Pure maths, no Minecraft classes.
 */
public final class UranusAir {
    /** Lower faces of the layers, y: haze above {@link #HAZE}, methane clouds, hydrogen sulphide clouds, the water depth, diamond rain; below {@link #DIAMONDS} the land on the core. */
    public static final double HAZE = 800, METHANE = 620, SULFIDE = 440, WATER = 280, DIAMONDS = 120;
    /** z blocks from the equator to a pole (a quarter of the 110,000-block circumference). */
    static final double POLE = 27_500;
    /** Half as wide as the strip of twilight along the equator, degrees of latitude. */
    static final double TWILIGHT = 15;
    /** Solar power against the overworld's (really 1/370). */
    public static final double SOLAR = 1 / 16.0;
    /** The equator's wind (to the west) against the strongest one (to the east, at {@link #JET}°); calm at {@link #CALM}°. */
    static final double EQUATOR_WIND = -0.4, CALM = 20, JET = 50;
    /**
     * The magnetic poles: 59° from the poles it turns about, so 31° from the equator, on opposite sides (x, z blocks); round each
     * an oval of aurora, OVAL blocks from it.
     */
    public static final double MAGNETIC_X = 27_500, MAGNETIC_Z = 9_470, OVAL = 5_500;

    public enum Layer { HAZE, METHANE, SULFIDE, WATER, DIAMONDS, CORE }

    private UranusAir() {}

    public static Layer layer(double y) {
        return y >= HAZE ? Layer.HAZE : y >= METHANE ? Layer.METHANE : y >= SULFIDE ? Layer.SULFIDE : y >= WATER ? Layer.WATER : y >= DIAMONDS ? Layer.DIAMONDS : Layer.CORE;
    }

    /** Degrees of latitude, north positive. */
    static double latitude(double z) {
        return Math.clamp(-90 * z / POLE, -90.0, 90.0);
    }

    /** How far into the cloud tops y is: 0 above y 830 (clear sky), 1 from y 790 down (sun, stars and rings are hidden). */
    public static double clouds(double y) {
        return 1 - smooth(790, 830, y);
    }

    /** How much of a full day's light there is over the clouds at z: 1 in the north, 0 in the south, twilight at the equator. */
    public static double day(double z) {
        return smooth(-TWILIGHT, TWILIGHT, latitude(z));
    }

    /** Daylight left at height y under open sky: all of it over the hydrogen sulphide clouds, none from the diamond rain down. */
    public static double light(double y, double z) {
        return day(z) * smooth(WATER, METHANE, y);
    }

    /** °C at height y: −224 in the haze (more than a suit stands), −197 all through the methane clouds, then warmer down to 480 on the core. */
    public static double temperature(double y) {
        if (y >= METHANE) return -197 - 27 * smooth(HAZE - 10, HAZE + 10, y);
        return Math.min(480, -197 + 677 * (METHANE - y) / (METHANE - DIAMONDS));
    }

    /**
     * Wind at z, y (x = east), as a share of the strongest: west along the equator, calm at 20°, strongest at 50° to the east, calm
     * at the poles. Weak in the haze, none at the space boundary (y 1000), and dying down through the diamond rain to a still core.
     */
    public static Vector3d wind(double z, double y) {
        double lat = Math.abs(latitude(z));
        double band = lat < CALM ? EQUATOR_WIND * Math.cos(Math.PI / 2 * lat / CALM)
                : lat < JET ? Math.sin(Math.PI / 2 * (lat - CALM) / (JET - CALM)) : Math.cos(Math.PI / 2 * (lat - JET) / (90 - JET));
        double height = y > HAZE ? 0.2 + 0.8 * smooth(HAZE + 40, HAZE, y) : smooth(DIAMONDS, WATER, y);
        return new Vector3d(band * height * Math.clamp((1000 - y) / 100, 0.0, 1.0), 0, 0);
    }

    /** From x/z to the nearer magnetic pole {dx, dz}, blocks, the short way round the planet. */
    public static double[] toMagneticPole(double x, double z) {
        return toMagneticPole(x, z, MAGNETIC_X, MAGNETIC_Z, 4 * POLE);
    }

    /** The same on any planet {@code around} blocks round with a magnetic pole at {@code poleX}, {@code poleZ} and the other right opposite. */
    public static double[] toMagneticPole(double x, double z, double poleX, double poleZ, double around) {
        boolean south = z > 0;
        double dx = (south ? poleX : poleX - around / 2) - x;
        return new double[] {dx - around * Math.rint(dx / around), (south ? poleZ : -poleZ) - z};
    }
}
