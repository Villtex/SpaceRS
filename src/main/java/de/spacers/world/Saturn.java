package de.spacers.world;

import de.spacers.SpaceRS;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

/** The planet Saturn itself (docs/planeten/saturn.md, Ziel 2, Teil 13zu); the maths is in {@link SaturnAir}, its ring is {@link SaturnRings}. */
public final class Saturn {
    public static final ResourceKey<Level> DIMENSION = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "saturn"));

    private Saturn() {}
}
