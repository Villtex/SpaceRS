package de.spacers.world;

import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

import net.minecraft.world.level.Level;

/** The planets without ground (docs/planeten/jupiter.md, saturn.md, neptun.md): what the air of each does to ships and living beings at a place. */
public enum GasGiant {
    JUPITER(JupiterAir.FLOOR) {
        @Override
        public double temperature(double y) {
            return JupiterAir.temperature(y);
        }

        @Override
        public double clouds(double x, double z, double y, double time) {
            return JupiterAir.clouds(x, z, y);
        }

        @Override
        public Vector3d wind(double x, double z, double y, double time) {
            return JupiterAir.wind(x, z, y).mul(JUPITER_WIND);
        }

        @Override
        public boolean stormy(double y) {
            return JupiterAir.layer(y) == JupiterAir.Layer.WATER;
        }

        @Override
        public boolean hails(double y) {
            return this.stormy(y);
        }

        @Override
        public boolean ammonia(double y) {
            return JupiterAir.layer(y) == JupiterAir.Layer.AMMONIA || this.hails(y);
        }

        @Override
        public double helium3(double x, double z, double y) {
            return y < JupiterAir.HAZE && JupiterAir.spot(x, z) < JupiterAir.EYE ? HELIUM3_MOST : this.stormy(y) ? HELIUM3_WATER : HELIUM3;
        }
    },
    SATURN(SaturnAir.FLOOR) {
        @Override
        public double temperature(double y) {
            return SaturnAir.temperature(y);
        }

        @Override
        public double clouds(double x, double z, double y, double time) {
            return SaturnAir.clouds(x, z, y);
        }

        @Override
        public Vector3d wind(double x, double z, double y, double time) {
            return SaturnAir.wind(x, z, y).mul(SATURN_WIND);
        }

        @Override
        public boolean stormy(double y) {
            return y >= SaturnAir.WATER && y < SaturnAir.BROWN;
        }

        @Override
        public boolean hails(double y) {
            return false;
        }

        @Override
        public boolean ammonia(double y) {
            return y >= SaturnAir.AMMONIA && y < SaturnAir.HAZE;
        }

        @Override
        public double helium3(double x, double z, double y) {
            return y < SaturnAir.WATER ? HELIUM3_MOST : this.stormy(y) ? HELIUM3_WATER : HELIUM3;
        }
    },
    NEPTUNE(NeptuneAir.FLOOR) {
        @Override
        public double temperature(double y) {
            return NeptuneAir.temperature(y);
        }

        @Override
        public double clouds(double x, double z, double y, double time) {
            return NeptuneAir.clouds(x, z, y, NeptuneAir.spot(time));
        }

        @Override
        public Vector3d wind(double x, double z, double y, double time) {
            return NeptuneAir.wind(x, z, y, time).mul(NEPTUNE_WIND);
        }

        @Override
        public boolean stormy(double y) {
            return y >= NeptuneAir.WATER && y < NeptuneAir.SULFIDE;
        }

        @Override
        public boolean hails(double y) {
            return false;
        }

        @Override
        public boolean ammonia(double y) {
            return false;
        }

        @Override
        public double helium3(double x, double z, double y) {
            return 0;
        }

        @Override
        public boolean gas(double y) {
            return y >= NeptuneAir.WATER;
        }
    };

    /** Full push of the equator's wind, m/s²: a ship drifts sideways unless it steers against it. Saturn's is three times Jupiter's, as the real one; Neptune's as strong as Saturn's. */
    static final double JUPITER_WIND = 3, SATURN_WIND = 9, NEPTUNE_WIND = 9;
    /**
     * Chances per check and gas scoop to catch helium-3: in the water clouds (about one in 15 s), above them, and where there is most: three times
     * the water clouds, in the eye of the Great Red Spot (docs/planeten/jupiter-fleck.md) and in Saturn's helium rain.
     */
    static final double HELIUM3_WATER = 1 / 15.0, HELIUM3 = 1 / 150.0, HELIUM3_MOST = 3 * HELIUM3_WATER;

    /** Below this y the pressure crushes ships and living beings. */
    public final double floor;

    GasGiant(double floor) {
        this.floor = floor;
    }

    public static @Nullable GasGiant of(Level level) {
        return level.dimension() == Jupiter.DIMENSION ? JUPITER : level.dimension() == Saturn.DIMENSION ? SATURN : level.dimension() == Neptune.DIMENSION ? NEPTUNE : null;
    }

    /** °C, by height alone. */
    public abstract double temperature(double y);

    /** 0 under the clear sky to 1 where the clouds hide it. */
    public abstract double clouds(double x, double z, double y, double time);

    /** Push on a ship before gusts, m/s² (x = east, z = south). */
    public abstract Vector3d wind(double x, double z, double y, double time);

    /** Whether lightning strikes at this height: the water clouds. */
    public abstract boolean stormy(double y);

    public abstract boolean hails(double y);

    /** Whether a gas scoop catches ammonia at this height. */
    public abstract boolean ammonia(double y);

    /** Chance per check that a gas scoop catches helium-3. */
    public abstract double helium3(double x, double z, double y);

    /** Whether there is gas for a gas scoop at this height: down to the pressure floor, on Neptune down to the sea. */
    public boolean gas(double y) {
        return y >= this.floor;
    }
}
