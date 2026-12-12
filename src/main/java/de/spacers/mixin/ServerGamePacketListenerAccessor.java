package de.spacers.mixin;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.phys.Vec3;

/** Where the server teleported a player and waits for the client to confirm: carried along with the ship it rides. */
@Mixin(ServerGamePacketListenerImpl.class)
public interface ServerGamePacketListenerAccessor {
    @Accessor("awaitingPositionFromClient")
    @Nullable Vec3 spacers$awaiting();

    @Accessor("awaitingPositionFromClient")
    void spacers$setAwaiting(Vec3 pos);
}
