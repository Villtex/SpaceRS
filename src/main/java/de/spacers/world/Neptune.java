package de.spacers.world;

import de.spacers.SpaceRS;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

/** The planet Neptune (docs/planeten/neptun.md, Teil 13zz5); the maths is in {@link NeptuneAir}. */
public final class Neptune {
    public static final ResourceKey<Level> DIMENSION = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "neptune"));

    private Neptune() {}
}
