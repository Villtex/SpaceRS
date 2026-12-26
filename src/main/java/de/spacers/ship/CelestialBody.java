package de.spacers.ship;

import java.util.Optional;

import org.joml.Matrix3d;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import de.spacers.SpaceRS;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.Level;

/**
 * A sun, planet or moon (docs/ENTWURF.md 6.7), one datapack file each: {@code data/<ns>/spacers/celestial_body/<id>.json}.
 * In system space it circles its {@code parent} at {@code distance} blocks, once every {@code period} ticks (0 = stands
 * still, below 0 = the other way round) starting at angle {@code phase}, counter-clockwise seen from above; drawn {@code radius} blocks big in
 * {@code color}, with a flat {@code ring} out to that radius (0 = none), with an atmosphere sphere of radius {@code atmosphere}. A body with a
 * {@code dimension} is landable: ships fly into that dimension through the atmosphere sphere and back out above
 * {@code space_boundary}; its surface x/z maps onto the sphere with {@code circumference} ({@link SphereMap}).
 * {@code gravity} (m/s^2) and {@code air_density} (1 = Earth) act on ships in that dimension; living beings there fall
 * with {@code gravity} too and jump {@code jump_height} blocks high (vanilla jump without it). Living beings can breathe
 * its air if it is {@code breathable} and at least half as thick as on the ground ({@link #thickness}). Its surface has
 * {@code temperature} (°C, by day and by night; none = vanilla, no effect). A body without ground (Jupiter) has a
 * {@code scale_height} instead: its air is {@code air_density} thick at build height and e-fold thicker every that
 * many blocks further down (thinner further up), up to the space boundary; below the world it stays as at its bottom.
 * A body with a {@code ring} at its parent's own centre ({@code distance} 0) is that planet's ring ({@link #isRing}, docs/planeten/saturn.md): a
 * disc from {@code radius} to {@code ring}, whose dimension is the same disc, {@code circumference} blocks across, turning once
 * every {@code period} ticks; ships fly in through the disc and out at {@code space_boundary} or as far below the ring.
 */
public record CelestialBody(Optional<ResourceKey<Level>> dimension, Optional<Identifier> parent, double distance, double radius,
        double atmosphere, double gravity, double airDensity, Optional<Integer> spaceBoundary, double circumference,
        double period, double phase, Look look, Optional<Double> jumpHeight, boolean breathable,
        Optional<Temperature> temperature, Optional<Double> scaleHeight) {
    public static final ResourceKey<Registry<CelestialBody>> REGISTRY =
            ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "celestial_body"));

    private static final Codec<Temperature> TEMPERATURE_CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.DOUBLE.fieldOf("day").forGetter(Temperature::day),
            Codec.DOUBLE.fieldOf("night").forGetter(Temperature::night),
            Codec.DOUBLE.optionalFieldOf("polar").forGetter(Temperature::polar),
            Codec.INT.optionalFieldOf("polar_z", 0).forGetter(Temperature::polarZ)).apply(i, Temperature::new));

    public static final Codec<CelestialBody> CODEC = RecordCodecBuilder.create(i -> i.group(
            ResourceKey.codec(Registries.DIMENSION).optionalFieldOf("dimension").forGetter(CelestialBody::dimension),
            Identifier.CODEC.optionalFieldOf("parent").forGetter(CelestialBody::parent),
            Codec.DOUBLE.optionalFieldOf("distance", 0.0).forGetter(CelestialBody::distance),
            Codec.DOUBLE.fieldOf("radius").forGetter(CelestialBody::radius),
            Codec.DOUBLE.optionalFieldOf("atmosphere", 0.0).forGetter(CelestialBody::atmosphere),
            Codec.DOUBLE.optionalFieldOf("gravity", 0.0).forGetter(CelestialBody::gravity),
            Codec.DOUBLE.optionalFieldOf("air_density", 0.0).forGetter(CelestialBody::airDensity),
            Codec.INT.optionalFieldOf("space_boundary").forGetter(CelestialBody::spaceBoundary),
            Codec.DOUBLE.optionalFieldOf("circumference", 0.0).forGetter(CelestialBody::circumference),
            Codec.DOUBLE.optionalFieldOf("period", 0.0).forGetter(CelestialBody::period),
            Codec.DOUBLE.optionalFieldOf("phase", 0.0).forGetter(CelestialBody::phase),
            Look.CODEC.forGetter(CelestialBody::look),
            Codec.DOUBLE.optionalFieldOf("jump_height").forGetter(CelestialBody::jumpHeight),
            Codec.BOOL.optionalFieldOf("breathable", false).forGetter(CelestialBody::breathable),
            TEMPERATURE_CODEC.optionalFieldOf("temperature").forGetter(CelestialBody::temperature),
            Codec.DOUBLE.optionalFieldOf("scale_height").forGetter(CelestialBody::scaleHeight)
    ).apply(i, CelestialBody::new));

    /**
     * How it looks in the sky, fields in the body's own file (a part of its own because a codec takes at most 16 fields):
     * {@code color}, {@code ring}, and for a tidally locked moon its planet's width in its sky in degrees,
     * {@code locked_width} (docs/planeten/phobos.md), standing overhead at x = 0 and the latitude {@code locked_latitude}
     * (degrees, north positive; off 0 the moon's orbit is tilted, so the planet keeps off the sun's path and casts no shadow).
     * A planet's axis may {@code tilt} (degrees) towards the sun; its ring and the orbits of its moons tilt with it (Uranus, {@link #axis}).
     */
    public record Look(int color, double ring, Optional<Double> lockedWidth, double lockedLatitude, double tilt) {
        static final MapCodec<Look> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                ExtraCodecs.STRING_RGB_COLOR.optionalFieldOf("color", 0xFF808080).forGetter(Look::color),
                Codec.DOUBLE.optionalFieldOf("ring", 0.0).forGetter(Look::ring),
                Codec.DOUBLE.optionalFieldOf("locked_width").forGetter(Look::lockedWidth),
                Codec.DOUBLE.optionalFieldOf("locked_latitude", 0.0).forGetter(Look::lockedLatitude),
                Codec.DOUBLE.optionalFieldOf("tilt", 0.0).forGetter(Look::tilt)).apply(i, Look::new));
    }

    /** Whether this is the ring of its parent, not a ball of its own: nothing to draw or to set course for. */
    public boolean isRing() {
        return parent.isPresent() && distance == 0 && ring() > 0;
    }

    /** Blocks in the ring's dimension per block in system space. */
    public double ringScale() {
        return circumference / 2 / ring();
    }

    /** Bearing of the sun in the ring's dimension, radians from +x towards +z. */
    public double sunBearing(Registry<CelestialBody> bodies, double time) {
        CelestialBody star = parent.flatMap(bodies::getOptional).flatMap(CelestialBody::parent).flatMap(bodies::getOptional).orElse(null);
        if (star == null) return 0;
        Vector3d s = star.centre(bodies, time).sub(centre(bodies, time)).rotateY(spin(bodies, time));
        return Math.atan2(s.z, s.x);
    }

    public int color() {
        return look.color();
    }

    public double ring() {
        return look.ring();
    }

    /** Surface temperature in °C at noon ({@code day}) and at midnight ({@code night}). */
    /** By day and by night, °C; on the surface beyond |z| {@code polarZ} the fixed {@code polar} value, if set (Mars' caps). */
    public record Temperature(double day, double night, Optional<Double> polar, int polarZ) {
        public Temperature(double day, double night) {
            this(day, night, Optional.empty(), 0);
        }

        /** System space at Earth's distance from the sun is this warm, kelvin; closer in it rises with 1/sqrt(distance). */
        static final double EARTH_KELVIN = 278;
        public static final double EARTH_DISTANCE = 50_000;

        /** At {@code daylight} 0 (night) to 1 (full day). */
        public double at(double daylight) {
            return night + (day - night) * daylight;
        }

        /** Under open sky at {@code z}: the polar value beyond {@code polarZ}, else {@link #at}. */
        public double surface(double daylight, double z) {
            return polar.filter(p -> Math.abs(z) > polarZ).orElseGet(() -> at(daylight));
        }

        /** Deep underground the rock is this warm, °C; {@link #DEPTH} blocks below the surface it is reached. */
        public static final double MILD = 20, DEPTH = 32;

        /** Without open sky, {@code depth} blocks below the surface: the day/night mean, nearing {@link #MILD} with depth. */
        public double underground(int depth) {
            double mean = at(0.5);
            return mean + (MILD - mean) * Math.clamp(depth / DEPTH, 0, 1);
        }

        /** °C in system space at {@code distance} blocks from the sun's centre. */
        public static double space(double distance) {
            return EARTH_KELVIN * Math.sqrt(EARTH_DISTANCE / Math.max(distance, 1)) - 273.15;
        }
    }

    /** The system space dimension (docs/ENTWURF.md 6.1). */
    public static final ResourceKey<Level> SYSTEM = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "system"));

    public static Registry<CelestialBody> all(Level level) {
        return level.registryAccess().lookupOrThrow(REGISTRY);
    }

    /** The body whose surface dimension {@code level} is; {@code null} for system space and other dimensions. */
    public static @Nullable CelestialBody of(Level level) {
        return all(level).stream().filter(b -> b.dimension.equals(Optional.of(level.dimension()))).findFirst().orElse(null);
    }

    /**
     * How much bigger and closer the sun is on {@code level} than on Earth (Earth's distance / distance; Mercury 2.5);
     * a moon counts its planet's distance. 1 outside the bodies and in system space.
     */
    public static double sunScale(Level level) {
        CelestialBody body = level.registryAccess().lookup(REGISTRY).isPresent() ? of(level) : null; // a server without our data
        if (body == null) return 1;
        var bodies = all(level);
        for (int i = 0; i < 8; i++) {
            CelestialBody up = body.parent().flatMap(bodies::getOptional).orElse(null);
            if (up == null || up.parent().isEmpty()) break;
            body = up;
        }
        return body.parent().isEmpty() ? 1 : Temperature.EARTH_DISTANCE / Math.max(body.distance(), 1);
    }

    /** How thick the air is at height y, 1 up to build height, thinning to 0 at the space boundary ({@code scale_height}: see above). */
    public double thickness(Level level, double y) {
        if (scaleHeight.isPresent()) return y >= spaceBoundary.orElse(Integer.MAX_VALUE) ? 0 : Math.exp((airTop(level) - Math.max(y, level.getMinY())) / scaleHeight.get());
        return spaceBoundary.map(top -> Math.clamp((top - y) / Math.max(1, top - airTop(level)), 0.0, 1.0)).orElse(1.0);
    }

    /** Where air and sky are reckoned from: the usual build top, also where a world reaches higher (Jupiter, for its floating structures, Teil 13y1). */
    public static int airTop(Level level) {
        return Math.min(level.getMaxY(), AIR_TOP);
    }

    static final int AIR_TOP = 319;

    private static boolean reportedCircle;

    /** Centre in system space at {@code time} (game ticks, partial ticks allowed). */
    public Vector3d centre(Registry<CelestialBody> bodies, double time) {
        return centre(bodies, time, 0);
    }

    private Vector3d centre(Registry<CelestialBody> bodies, double time, int depth) {
        if (depth > 8 && !reportedCircle) {
            reportedCircle = true;
            SpaceRS.LOGGER.error("Celestial bodies with parents in a circle (via {}): fix data/*/spacers/celestial_body", parent.map(Identifier::toString).orElse("?"));
        }
        CelestialBody up = depth > 8 ? null : parent.flatMap(bodies::getOptional).orElse(null); // parents in a circle: stop instead of looping forever
        Vector3d orbit = orbit(time);
        if (up == null) return orbit;
        Quaterniond tilted = up.tilted(bodies, time, depth + 1);
        return (tilted == null ? orbit : tilted.transform(orbit)).add(up.centre(bodies, time, depth + 1));
    }

    /** Offset from its parent's centre in the plane of its orbit (x/z, before the parent's {@code tilt}). */
    public Vector3d orbit(double time) {
        return SphereMap.orbit(distance, period, phase, time);
    }

    /**
     * How its axis stands at {@code time}: turns +y onto its north pole; {@code null} = upright. The tilt is always towards the
     * sun, so Uranus' north has eternal day (docs/planeten/uranus.md); moons stand like their planet.
     */
    public @Nullable Quaterniond axis(Registry<CelestialBody> bodies, double time) {
        if (look.tilt() != 0) return tilted(bodies, time, 0);
        return parent.flatMap(bodies::getOptional).map(p -> p.tilted(bodies, time, 0)).orElse(null);
    }

    private @Nullable Quaterniond tilted(Registry<CelestialBody> bodies, double time, int depth) {
        CelestialBody star = look.tilt() == 0 || depth > 8 ? null : parent.flatMap(bodies::getOptional).orElse(null);
        return star == null ? null : SphereMap.axis(look.tilt(), star.centre(bodies, time, depth + 1).sub(centre(bodies, time, depth + 1)));
    }

    /** From system space into the frame of this body's map at {@code time}: +y its north pole, +x longitude 0. */
    public Matrix3d toMap(Registry<CelestialBody> bodies, double time) {
        Matrix3d turn = new Matrix3d().rotationY(spin(bodies, time));
        Quaterniond axis = axis(bodies, time);
        return axis == null ? turn : turn.rotate(axis.conjugate());
    }

    /** From system space into the sky over surface x/z at {@code time}: east (+x), up (+y), south (+z). */
    public Matrix3d toSky(Registry<CelestialBody> bodies, double time, double x, double z) {
        return SphereMap.sky(x, z, circumference).mul(toMap(bodies, time));
    }

    /** A planet turns once in a Minecraft day, the sun in 25. */
    static final double DAY = 24000;

    /**
     * How far the sphere has turned about its axis at {@code time}, radians: its longitude 0 (surface x = 0) then points
     * this far from +x towards +z (before its {@link #axis} is tipped). A moon keeps longitude 0 towards its planet. The sky draws the surface map turned so,
     * and ships cross between system space and the surface at the point under them ({@code Space}).
     */
    public double spin(Registry<CelestialBody> bodies, double time) {
        CelestialBody planet = parent.flatMap(bodies::getOptional).orElse(null);
        if (planet == null) return 2 * Math.PI * time / (DAY * 25);
        if (isRing()) return period > 0 ? 2 * Math.PI * (time % period) / period : 0;
        if (planet.parent.isEmpty()) return 2 * Math.PI * time / DAY;
        Vector3d to = planet.centre(bodies, time).sub(centre(bodies, time));
        Quaterniond axis = axis(bodies, time);
        if (axis != null) axis.transformInverse(to);
        return Math.atan2(to.z, to.x);
    }

    /** Where this tidally locked moon's planet stands in its sky seen from surface x/z ({@link SphereMap#planetInSky}). */
    public Vector3d planetInSky(double x, double z) {
        return SphereMap.planetInSky(x, z, circumference, look.lockedLatitude());
    }

    /** Angle sun–planet–this moon in system space at {@code time}, radians: 0 = the moon sees its planet full, π = new. */
    public double planetPhase(Registry<CelestialBody> bodies, double time) {
        CelestialBody planet = parent.flatMap(bodies::getOptional).orElse(null);
        CelestialBody star = planet == null ? null : planet.parent.flatMap(bodies::getOptional).orElse(null);
        if (star == null) return 0;
        Vector3d p = planet.centre(bodies, time);
        return star.centre(bodies, time).sub(p).angle(centre(bodies, time).sub(p));
    }

    /**
     * Share of the sun this moon's planet hides from it at {@code time} (0–1, {@link SphereMap#shadow}); a tilted orbit
     * ({@code locked_latitude}) passes the shadow at that angle above or below.
     */
    public double eclipse(Registry<CelestialBody> bodies, double time) {
        CelestialBody planet = parent.flatMap(bodies::getOptional).orElse(null);
        CelestialBody star = planet == null ? null : planet.parent.flatMap(bodies::getOptional).orElse(null);
        if (star == null) return 0;
        return SphereMap.shadow(star.centre(bodies, time), planet.centre(bodies, time), centre(bodies, time), planet.radius, radius,
                distance * Math.sin(Math.toRadians(look.lockedLatitude())));
    }
}
