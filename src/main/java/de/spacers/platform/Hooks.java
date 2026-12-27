package de.spacers.platform;

import java.util.function.BiConsumer;

import de.spacers.life.Air;
import de.spacers.life.Heat;
import de.spacers.life.TankMenu;
import de.spacers.mob.CallistoMob;
import de.spacers.mob.EuropaMob;
import de.spacers.mob.GanymedeMob;
import de.spacers.mob.IoMob;
import de.spacers.mob.JupiterMob;
import de.spacers.mob.MercuryMob;
import de.spacers.mob.NeptuneMob;
import de.spacers.mob.RingMob;
import de.spacers.mob.TitanMob;
import de.spacers.mob.UranusMob;
import de.spacers.mob.VenusMob;
import de.spacers.oil.SurveyPayload;
import de.spacers.power.MachinePayload;
import de.spacers.ship.AssistPayload;
import de.spacers.ship.EnginePayload;
import de.spacers.ship.GantryPreviewPayload;
import de.spacers.ship.GantryStartPayload;
import de.spacers.ship.GhostShip;
import de.spacers.ship.HeatShieldPayload;
import de.spacers.ship.PilotPayload;
import de.spacers.ship.RidePayload;
import de.spacers.ship.ShipSync;
import de.spacers.ship.ShipsPayload;
import de.spacers.ship.SteerPayload;
import de.spacers.ship.TransitionPayload;
import de.spacers.world.HarbourLight;
import de.spacers.world.IoVolcanoes;
import de.spacers.world.Jupiter;
import de.spacers.world.Titan;
import de.spacers.world.Triton;
import de.spacers.world.Uranus;
import de.spacers.world.VenusVolcanoes;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;

/** What happens on the server's events: each loader calls these from its own. */
public final class Hooks {
    private Hooks() {}

    /** End of a server tick of {@code level}. */
    public static void levelTick(ServerLevel level) {
        ShipSync.tick(level);
        VenusVolcanoes.tick(level);
        IoVolcanoes.tick(level);
        VenusMob.tickJellies(level);
        VenusMob.tickBrood(level);
        JupiterMob.tick(level);
        EuropaMob.tick(level);
        IoMob.tick(level);
        TitanMob.tick(level);
        UranusMob.tick(level);
        NeptuneMob.tick(level);
        HarbourLight.tick(level);
        GanymedeMob.tick(level);
        RingMob.tick(level);
        Triton.tick(level);
        de.spacers.mob.TritonMob.tick(level);
    }

    /** The air of a living being this tick, as the game would have it; what is changed here applies. */
    public static final class Breath {
        public final LivingEntity entity;
        public boolean canBreathe;
        public int airLoss;

        public Breath(LivingEntity entity, boolean canBreathe, int airLoss) {
            this.entity = entity;
            this.canBreathe = canBreathe;
            this.airLoss = airLoss;
        }
    }

    public static void breathe(Breath breath) {
        Air.onBreathe(breath);
        Heat.onBreathe(breath.entity);
        Jupiter.onBreathe(breath.entity);
        Uranus.onBreathe(breath.entity);
        Titan.onBreathe(breath.entity);
    }

    public static void breakBlock(ServerLevel level, BlockPos pos, BlockState state, Player player) {
        MercuryMob.Eater.onBreak(level, pos, state, player);
        CallistoMob.onBreak(level, pos, player);
    }

    /** Takes our payload types, with the handler of those the server receives. */
    public interface Payloads {
        <T extends CustomPacketPayload> void toClient(CustomPacketPayload.Type<T> type, StreamCodec<? super RegistryFriendlyByteBuf, T> codec);

        <T extends CustomPacketPayload> void toServer(CustomPacketPayload.Type<T> type, StreamCodec<? super RegistryFriendlyByteBuf, T> codec,
                BiConsumer<T, Player> handler);
    }

    public static void payloads(Payloads sink) {
        sink.toClient(ShipsPayload.TYPE, ShipsPayload.CODEC);
        sink.toClient(PilotPayload.TYPE, PilotPayload.CODEC);
        sink.toClient(TransitionPayload.TYPE, TransitionPayload.CODEC);
        sink.toClient(GantryPreviewPayload.TYPE, GantryPreviewPayload.CODEC);
        sink.toClient(HeatShieldPayload.TYPE, HeatShieldPayload.CODEC);
        sink.toClient(HarbourLight.Payload.TYPE, HarbourLight.Payload.CODEC);
        sink.toClient(Triton.Blow.TYPE, Triton.Blow.CODEC);
        sink.toClient(GhostShip.Light.TYPE, GhostShip.Light.CODEC);
        sink.toClient(EnginePayload.TYPE, EnginePayload.CODEC);
        sink.toClient(SurveyPayload.TYPE, SurveyPayload.CODEC);
        sink.toClient(MachinePayload.TYPE, MachinePayload.CODEC);
        sink.toServer(TankMenu.Open.TYPE, TankMenu.Open.CODEC, TankMenu.Open::handle);
        sink.toServer(AssistPayload.TYPE, AssistPayload.CODEC, AssistPayload::handle);
        sink.toServer(SteerPayload.TYPE, SteerPayload.CODEC, SteerPayload::handle);
        sink.toServer(RidePayload.TYPE, RidePayload.CODEC, RidePayload::handle);
        sink.toServer(GantryStartPayload.TYPE, GantryStartPayload.CODEC, GantryStartPayload::handle);
    }
}
