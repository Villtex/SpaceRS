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
 * The shipyard gantry checked a ship for its player: the client opens the check screen and shows a hologram of the
 * blocks that come along ({@code ship}), the ground that stays ({@code ground}) and blocks cut off at the rails
 * ({@code cut}), with the figures: mass in kg, upward thrust and weight here in N, fuel for its engines in mB, power
 * stored in FE, whether it has engines at all; {@code docked}: a landed ship to take apart (only blocks, mass, power, and
 * {@code cut}: blocks that would land past the rails) or to strengthen ({@code bare}: its outer blocks without titanium).
 */
public record GantryPreviewPayload(BlockPos gantry, List<BlockPos> ship, List<BlockPos> ground, List<BlockPos> cut, float mass, float lift,
        float weight, int fuel, int stored, boolean engines, boolean docked, int bare) implements CustomPacketPayload {
    public static final Type<GantryPreviewPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "gantry_preview"));
    private static final StreamCodec<ByteBuf, List<BlockPos>> LIST = BlockPos.STREAM_CODEC.apply(ByteBufCodecs.list());
    public static final StreamCodec<ByteBuf, GantryPreviewPayload> CODEC = StreamCodec.composite(BlockPos.STREAM_CODEC, GantryPreviewPayload::gantry,
            LIST, GantryPreviewPayload::ship, LIST, GantryPreviewPayload::ground, LIST, GantryPreviewPayload::cut,
            ByteBufCodecs.FLOAT, GantryPreviewPayload::mass, ByteBufCodecs.FLOAT, GantryPreviewPayload::lift, ByteBufCodecs.FLOAT, GantryPreviewPayload::weight,
            ByteBufCodecs.VAR_INT, GantryPreviewPayload::fuel, ByteBufCodecs.VAR_INT, GantryPreviewPayload::stored, ByteBufCodecs.BOOL, GantryPreviewPayload::engines, ByteBufCodecs.BOOL, GantryPreviewPayload::docked, ByteBufCodecs.VAR_INT, GantryPreviewPayload::bare,
            GantryPreviewPayload::new);

    @Override
    public Type<GantryPreviewPayload> type() {
        return TYPE;
    }
}
