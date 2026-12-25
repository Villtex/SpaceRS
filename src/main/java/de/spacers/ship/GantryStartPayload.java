package de.spacers.ship;

import de.spacers.SpaceRS;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import io.netty.buffer.ByteBuf;

/** Start buttons of the check screen of the gantry at {@code gantry}: weld the ship or take the docked one apart, or ({@code plate}) strengthen its hull. */
public record GantryStartPayload(BlockPos gantry, boolean plate) implements CustomPacketPayload {
    public static final Type<GantryStartPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "gantry_start"));
    public static final StreamCodec<ByteBuf, GantryStartPayload> CODEC = StreamCodec.composite(BlockPos.STREAM_CODEC, GantryStartPayload::gantry, ByteBufCodecs.BOOL, GantryStartPayload::plate,
            GantryStartPayload::new);

    @Override
    public Type<GantryStartPayload> type() {
        return TYPE;
    }

    public static void handle(GantryStartPayload p, IPayloadContext context) {
        // from the client: only a gantry in reach, loaded, in the player's level
        if (context.player() instanceof ServerPlayer player && player.isWithinBlockInteractionRange(p.gantry, 1)
                && player.level().isLoaded(p.gantry) && player.level().getBlockEntity(p.gantry) instanceof GantryBlockEntity be)
            be.start(player, p.plate);
    }
}
