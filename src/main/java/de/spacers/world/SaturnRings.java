package de.spacers.world;

import de.spacers.SpaceRS;
import de.spacers.ship.CelestialBody;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

/** The dimension of Saturn's rings (docs/planeten/saturn.md, Teil 13zm; its rocks: {@link RingTerrain}): weightless, dark in the planet's shadow. */
public final class SaturnRings {
    public static final ResourceKey<Level> DIMENSION =
            ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "saturn_rings"));

    private SaturnRings() {}

    /** Whether nothing falls in {@code level}. */
    public static boolean weightless(Level level) {
        return level.dimension() == DIMENSION;
    }

    /** Share of the sunlight that reaches x/z: 1 by day, 0 in Saturn's shadow; 1 in every other dimension. */
    public static double sunlight(Level level, double x, double z) {
        CelestialBody ring = level.dimension() == DIMENSION ? CelestialBody.of(level) : null;
        return ring == null ? 1 : RingTerrain.sunlight(x, z, ring.sunBearing(CelestialBody.all(level), level.getGameTime()));
    }
}
