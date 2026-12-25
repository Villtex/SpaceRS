package de.spacers.platform;

import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/** Sends our payloads from the server, plain vanilla on both loaders. */
public final class Net {
    private Net() {}

    public static void send(ServerPlayer player, CustomPacketPayload payload) {
        player.connection.send(new ClientboundCustomPayloadPacket(payload));
    }

    /** To every player in {@code level}. */
    public static void sendAll(ServerLevel level, CustomPacketPayload payload) {
        level.getServer().getPlayerList().broadcastAll(new ClientboundCustomPayloadPacket(payload), level.dimension());
    }
}
