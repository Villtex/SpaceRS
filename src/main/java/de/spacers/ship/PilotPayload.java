package de.spacers.ship;

import de.spacers.SpaceRS;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/**
 * To the pilot every tick, for the HUD: fuel and capacity of all tanks (mB), lift thrust over weight, and whether the
 * travel drive acts right now (switched on is not enough: only in open system space).
 */
public record PilotPayload(int fuel, int capacity, float thrustToWeight, boolean travelling) implements CustomPacketPayload {
    public static final Type<PilotPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "pilot"));
    public static final StreamCodec<ByteBuf, PilotPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, PilotPayload::fuel, ByteBufCodecs.VAR_INT, PilotPayload::capacity,
            ByteBufCodecs.FLOAT, PilotPayload::thrustToWeight, ByteBufCodecs.BOOL, PilotPayload::travelling, PilotPayload::new);

    @Override
    public Type<PilotPayload> type() {
        return TYPE;
    }
}
