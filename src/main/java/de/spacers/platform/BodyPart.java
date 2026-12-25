package de.spacers.platform;

import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.entity.PartEntity;

/**
 * A place of its own of a {@link Multipart} creature: can be hit, clicked and stood on, but is no entity of the level.
 * NeoForge's own kind of part. The Fabric module replaces this one class of the common code with a class of the same name.
 */
public abstract class BodyPart<T extends Entity> extends PartEntity<T> {
    protected BodyPart(T parent) {
        super(parent);
    }
}
