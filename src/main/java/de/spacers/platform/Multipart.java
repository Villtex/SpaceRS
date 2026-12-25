package de.spacers.platform;

/**
 * A creature with {@link BodyPart}s. NeoForge asks every entity for these two, Fabric only those with this interface.
 * The parts take the entity ids right after their creature's, on the client too ({@code recreateFromPacket}).
 */
public interface Multipart {
    boolean isMultipartEntity();

    BodyPart<?>[] getParts();
}
