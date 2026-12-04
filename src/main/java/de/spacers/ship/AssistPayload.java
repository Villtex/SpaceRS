package de.spacers.ship;

import de.spacers.SpaceRS;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** From a pilot: switch flight assist (or, with {@code travel}, the travel drive) of the ship they sit in on or off. */
public record AssistPayload(boolean travel) implements CustomPacketPayload {
    public static final Type<AssistPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "assist"));
    public static final StreamCodec<ByteBuf, AssistPayload> CODEC = ByteBufCodecs.BOOL.map(AssistPayload::new, AssistPayload::travel);

    @Override
    public Type<AssistPayload> type() {
        return TYPE;
    }

    public static void handle(AssistPayload payload, IPayloadContext context) {
        if (!(context.player().getVehicle() instanceof Seat seat) || !(seat.level() instanceof ServerLevel level)) return;
        Ship ship = seat.ship();
        if (ship != null) ShipyardData.get(level).put(payload.travel ? ship.withTravel(!ship.travel()) : ship.withAssist(!ship.assist()));
    }
}
