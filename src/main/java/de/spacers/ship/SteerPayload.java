package de.spacers.ship;

import de.spacers.SpaceRS;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/** From a pilot, every tick in the seat: the steering keys vanilla's input packet does not carry (bits below). */
public record SteerPayload(byte keys) implements CustomPacketPayload {
    public static final int PITCH_UP = 1, PITCH_DOWN = 2, ROLL_LEFT = 4, ROLL_RIGHT = 8;
    public static final Type<SteerPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "steer"));
    public static final StreamCodec<ByteBuf, SteerPayload> CODEC = ByteBufCodecs.BYTE.map(SteerPayload::new, SteerPayload::keys);

    @Override
    public Type<SteerPayload> type() {
        return TYPE;
    }

    public static void handle(SteerPayload payload, net.neoforged.neoforge.network.handling.IPayloadContext context) {
        if (context.player().getVehicle() instanceof Seat seat) seat.keys = payload.keys() & 15;
    }
}
