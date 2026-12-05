package de.spacers.ship;

import de.spacers.SpaceRS;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/** The heat shield of ship {@code plot} holds off re-entry this tick: the client draws the plasma sheath around it. */
public record HeatShieldPayload(int plot) implements CustomPacketPayload {
    public static final Type<HeatShieldPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "heat_shield"));
    public static final StreamCodec<ByteBuf, HeatShieldPayload> CODEC = ByteBufCodecs.VAR_INT.map(HeatShieldPayload::new, HeatShieldPayload::plot);

    @Override
    public Type<HeatShieldPayload> type() {
        return TYPE;
    }
}
