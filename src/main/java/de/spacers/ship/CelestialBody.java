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
import net.minecraft.world.level.Level;

/**
 * A sun, planet or moon (docs/ENTWURF.md 6.7), one datapack file each: {@code data/<ns>/spacers/celestial_body/<id>.json}.
 * In system space its centre lies {@code distance} blocks along +x from its {@code parent}'s (orbits come in Teil 9),
 * drawn {@code radius} blocks big, with an atmosphere sphere of radius {@code atmosphere}. A body with a
 * {@code dimension} is landable: ships fly into that dimension through the atmosphere sphere and back out above
 * {@code space_boundary}; its surface x/z maps onto the sphere with {@code circumference} ({@link SphereMap}).
 * {@code gravity} (m/s^2) and {@code air_density} (1 = Earth) act on ships in that dimension.
 */
public record CelestialBody(Optional<ResourceKey<Level>> dimension, Optional<Identifier> parent, double distance, double radius,
        double atmosphere, double gravity, double airDensity, Optional<Integer> spaceBoundary, double circumference) {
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
            Codec.DOUBLE.optionalFieldOf("circumference", 0.0).forGetter(CelestialBody::circumference)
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

    /** Centre in system space. */
    public Vector3d centre(Registry<CelestialBody> bodies) {
        Vector3d c = parent.flatMap(bodies::getOptional).map(p -> p.centre(bodies)).orElseGet(Vector3d::new);
        return c.add(distance, 0, 0);
    }
}
