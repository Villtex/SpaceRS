package de.spacers.ship;

import java.util.List;

import de.spacers.SpaceRS;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/**
 * The shipyard gantry checked a ship for its player: the client shows a hologram of the blocks that come along
 * ({@code ship}), the ground that stays ({@code ground}) and blocks cut off at the rails ({@code cut}).
 */
public record GantryPreviewPayload(BlockPos gantry, List<BlockPos> ship, List<BlockPos> ground, List<BlockPos> cut) implements CustomPacketPayload {
    public static final Type<GantryPreviewPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "gantry_preview"));
    private static final StreamCodec<ByteBuf, List<BlockPos>> LIST = BlockPos.STREAM_CODEC.apply(ByteBufCodecs.list());
    public static final StreamCodec<ByteBuf, GantryPreviewPayload> CODEC = StreamCodec.composite(BlockPos.STREAM_CODEC, GantryPreviewPayload::gantry,
            LIST, GantryPreviewPayload::ship, LIST, GantryPreviewPayload::ground, LIST, GantryPreviewPayload::cut, GantryPreviewPayload::new);

    @Override
    public Type<GantryPreviewPayload> type() {
        return TYPE;
    }
}
