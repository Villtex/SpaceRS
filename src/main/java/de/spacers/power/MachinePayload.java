package de.spacers.power;

import java.util.List;

import de.spacers.SpaceRS;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * What the multiblock controller at {@code pos} shows in its screen (electrolyzer, heat shield): bars and a status line
 * (translation key with one number); opens the screen ({@code open}) or updates it if open.
 */
public record MachinePayload(BlockPos pos, List<Bar> bars, String status, int arg, boolean open) implements CustomPacketPayload {
    public static final Type<MachinePayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "machine"));
    public static final StreamCodec<ByteBuf, MachinePayload> CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, MachinePayload::pos,
            Bar.CODEC.apply(ByteBufCodecs.list(8)), MachinePayload::bars,
            ByteBufCodecs.STRING_UTF8, MachinePayload::status,
            ByteBufCodecs.VAR_INT, MachinePayload::arg,
            ByteBufCodecs.BOOL, MachinePayload::open,
            MachinePayload::new);

    /** One bar: translation key taking value and max, its fill colour (ARGB). */
    public record Bar(String key, int value, int max, int color) {
        static final StreamCodec<ByteBuf, Bar> CODEC = StreamCodec.composite(
                ByteBufCodecs.STRING_UTF8, Bar::key, ByteBufCodecs.VAR_INT, Bar::value, ByteBufCodecs.VAR_INT, Bar::max,
                ByteBufCodecs.INT, Bar::color, Bar::new);
    }

    public static final int ENERGY = 0xFFE05A5A, WATER = 0xFF4A8FE0, HYDROGEN = 0xFF7BD4FF;

    /** Keeps open screens of players near the controller up to date (once a second). */
    public void send(ServerLevel level) {
        for (ServerPlayer p : level.players())
            if (pos.closerToCenterThan(p.position(), 8)) PacketDistributor.sendToPlayer(p, this);
    }

    @Override
    public Type<MachinePayload> type() {
        return TYPE;
    }
}
