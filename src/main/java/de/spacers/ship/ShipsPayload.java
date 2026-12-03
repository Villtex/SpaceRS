package de.spacers.ship;

import java.util.List;

import de.spacers.SpaceRS;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/** All ships of the receiver's dimension, sent whenever one of them changes (every tick while one moves). */
public record ShipsPayload(List<Ship> ships) implements CustomPacketPayload {
    public static final Type<ShipsPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "ships"));
    public static final StreamCodec<ByteBuf, ShipsPayload> CODEC = ByteBufCodecs.fromCodec(Ship.CODEC.listOf()).map(ShipsPayload::new, ShipsPayload::ships);

    @Override
    public Type<ShipsPayload> type() {
        return TYPE;
    }
}
