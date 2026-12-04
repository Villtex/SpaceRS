package de.spacers.ship;

import java.util.Optional;

import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

import com.mojang.serialization.Codec;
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
 * still) starting at angle {@code phase}, counter-clockwise seen from above; drawn {@code radius} blocks big in
 * {@code color}, with a flat {@code ring} out to that radius (0 = none), with an atmosphere sphere of radius {@code atmosphere}. A body with a
 * {@code dimension} is landable: ships fly into that dimension through the atmosphere sphere and back out above
 * {@code space_boundary}; its surface x/z maps onto the sphere with {@code circumference} ({@link SphereMap}).
 * {@code gravity} (m/s^2) and {@code air_density} (1 = Earth) act on ships in that dimension; living beings there fall
 * with {@code gravity} too and jump {@code jump_height} blocks high (vanilla jump without it). Living beings can breathe
 * its air if it is {@code breathable} and at least half as thick as on the ground ({@link #thickness}).
 */
public record CelestialBody(Optional<ResourceKey<Level>> dimension, Optional<Identifier> parent, double distance, double radius,
        double atmosphere, double gravity, double airDensity, Optional<Integer> spaceBoundary, double circumference,
        double period, double phase, int color, double ring, Optional<Double> jumpHeight, boolean breathable) {
    public static final ResourceKey<Registry<CelestialBody>> REGISTRY =
            ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "celestial_body"));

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
            ExtraCodecs.STRING_RGB_COLOR.optionalFieldOf("color", 0xFF808080).forGetter(CelestialBody::color),
            Codec.DOUBLE.optionalFieldOf("ring", 0.0).forGetter(CelestialBody::ring),
            Codec.DOUBLE.optionalFieldOf("jump_height").forGetter(CelestialBody::jumpHeight),
            Codec.BOOL.optionalFieldOf("breathable", false).forGetter(CelestialBody::breathable)
    ).apply(i, CelestialBody::new));

    /** The system space dimension (docs/ENTWURF.md 6.1). */
    public static final ResourceKey<Level> SYSTEM = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "system"));

    public static Registry<CelestialBody> all(Level level) {
        return level.registryAccess().lookupOrThrow(REGISTRY);
    }

    /** The body whose surface dimension {@code level} is; {@code null} for system space and other dimensions. */
    public static @Nullable CelestialBody of(Level level) {
        return all(level).stream().filter(b -> b.dimension.equals(Optional.of(level.dimension()))).findFirst().orElse(null);
    }

    /** How thick the air is at height y, 1 up to build height, thinning to 0 at the space boundary. */
    public double thickness(Level level, double y) {
        return spaceBoundary.map(top -> Math.clamp((top - y) / Math.max(1, top - level.getMaxY()), 0.0, 1.0)).orElse(1.0);
    }

    /** Centre in system space at {@code time} (game ticks, partial ticks allowed). */
    public Vector3d centre(Registry<CelestialBody> bodies, double time) {
        return centre(bodies, time, 0);
    }

    private Vector3d centre(Registry<CelestialBody> bodies, double time, int depth) {
        Vector3d c = depth > 8 ? new Vector3d() // parents in a circle: stop instead of looping forever
                : parent.flatMap(bodies::getOptional).map(p -> p.centre(bodies, time, depth + 1)).orElseGet(Vector3d::new);
        return c.add(SphereMap.orbit(distance, period, phase, time));
    }
}
