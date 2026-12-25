package de.spacers.world;

import com.mojang.serialization.Codec;

import de.spacers.SpaceRS;
import de.spacers.platform.Net;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.phys.Vec3;

/** Whether the beacon of the harbour on Titan burns: kept with the world and told to everyone on Titan, for ships see it from far beyond the loaded chunks. */
public final class HarbourLight extends SavedData {
    /** Where it shines. */
    public static final Vec3 AT = new Vec3(TitanTerrain.HARBOUR_X + HarbourLayout.TOWER_X + 0.5, TitanTerrain.HARBOUR_Y + HarbourLayout.TOWER_Y + HarbourLayout.LIGHT_Y + 0.5,
            TitanTerrain.HARBOUR_Z + HarbourLayout.TOWER_Z + 0.5);
    private static final SavedDataType<HarbourLight> TYPE = new SavedDataType<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "harbour_light"), () -> new HarbourLight(false),
            Codec.BOOL.xmap(HarbourLight::new, d -> d.lit), null);

    private boolean lit;

    private HarbourLight(boolean lit) {
        this.lit = lit;
    }

    static void set(ServerLevel level, boolean lit) {
        HarbourLight data = level.getDataStorage().computeIfAbsent(TYPE);
        data.lit = lit;
        data.setDirty();
    }

    public static void tick(ServerLevel level) {
        if (level.dimension() == Titan.DIMENSION && level.getGameTime() % 40 == 0 && !level.players().isEmpty())
            Net.sendAll(level, new Payload(level.getDataStorage().computeIfAbsent(TYPE).lit));
    }

    public record Payload(boolean lit) implements CustomPacketPayload {
        public static final Type<Payload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "harbour_light"));
        public static final StreamCodec<ByteBuf, Payload> CODEC = ByteBufCodecs.BOOL.map(Payload::new, Payload::lit);

        @Override
        public Type<Payload> type() {
            return TYPE;
        }
    }
}
