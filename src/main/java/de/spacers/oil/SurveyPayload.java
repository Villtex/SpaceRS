package de.spacers.oil;

import java.util.List;

import de.spacers.SpaceRS;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/**
 * The survey of the seismic station at {@code pos} ({@link SeismicBlockEntity#survey}, {@code SIDE}² chunks): opens its
 * screen ({@code open}) or updates it if open.
 */
public record SurveyPayload(BlockPos pos, List<Integer> counts, boolean open) implements CustomPacketPayload {
    public static final Type<SurveyPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "survey"));
    public static final StreamCodec<ByteBuf, SurveyPayload> CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, SurveyPayload::pos,
            ByteBufCodecs.VAR_INT.apply(ByteBufCodecs.list(SeismicBlockEntity.SIDE * SeismicBlockEntity.SIDE)), SurveyPayload::counts,
            ByteBufCodecs.BOOL, SurveyPayload::open,
            SurveyPayload::new);

    @Override
    public Type<SurveyPayload> type() {
        return TYPE;
    }
}
