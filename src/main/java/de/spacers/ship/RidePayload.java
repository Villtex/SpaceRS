package de.spacers.ship;

import de.spacers.SpaceRS;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * From a client: its next move packets are made in the ship poses of {@link ShipsPayload} number {@code stamp}, so the
 * server can place them on the ships where they are now.
 */
public record RidePayload(long stamp) implements CustomPacketPayload {
    public static final Type<RidePayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "ride"));
    public static final StreamCodec<ByteBuf, RidePayload> CODEC = ByteBufCodecs.VAR_LONG.map(RidePayload::new, RidePayload::stamp);

    @Override
    public Type<RidePayload> type() {
        return TYPE;
    }

    public static void handle(RidePayload payload, IPayloadContext context) {
        if (context.player() instanceof ServerPlayer player) ShipSync.stamp(player, payload.stamp);
    }
}
