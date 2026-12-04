package de.spacers.ship;

import de.spacers.SpaceRS;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/**
 * To each player on a ship right before it changes dimension: the client fades in from white (entry glow through air) or
 * black (airless body); on {@code reentry} the screen edges glow for {@link Reentry#TICKS}.
 */
public record TransitionPayload(boolean glow, boolean reentry) implements CustomPacketPayload {
    public static final Type<TransitionPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "transition"));
    public static final StreamCodec<ByteBuf, TransitionPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, TransitionPayload::glow, ByteBufCodecs.BOOL, TransitionPayload::reentry, TransitionPayload::new);

    @Override
    public Type<TransitionPayload> type() {
        return TYPE;
    }
}
