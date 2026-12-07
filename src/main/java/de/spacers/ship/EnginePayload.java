package de.spacers.ship;

import org.joml.Vector3fc;

import de.spacers.SpaceRS;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/**
 * Engines of ship {@code plot} burn this tick (sent every tick they do): {@code throttle} 0..1 of the hardest working
 * one, {@code local} the thrust-weighted centre of the burning engines (offset from the anchor block centre).
 */
public record EnginePayload(int plot, float throttle, Vector3fc local) implements CustomPacketPayload {
    public static final Type<EnginePayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "engine"));
    public static final StreamCodec<ByteBuf, EnginePayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, EnginePayload::plot, ByteBufCodecs.FLOAT, EnginePayload::throttle,
            ByteBufCodecs.VECTOR3F, EnginePayload::local, EnginePayload::new);

    @Override
    public Type<EnginePayload> type() {
        return TYPE;
    }
}
