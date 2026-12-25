package de.spacers.platform;

import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.world.entity.Entity;

/** The Fabric side of the class of the same name in the common code: like vanilla's dragon parts, for any creature ({@link de.spacers.fabric.PartLevel}). */
public abstract class BodyPart<T extends Entity> extends Entity {
    private final T parent;

    protected BodyPart(T parent) {
        super(parent.getType(), parent.level());
        this.parent = parent;
    }

    public final T getParent() {
        return parent;
    }

    /** The creature behind a part, anything else as it is. */
    public static Entity whole(Entity e) {
        return e instanceof BodyPart<?> part ? part.getParent() : e;
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket(ServerEntity tracked) {
        throw new UnsupportedOperationException("a part is never sent by itself");
    }
}
