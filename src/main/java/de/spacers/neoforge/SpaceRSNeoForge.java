package de.spacers.neoforge;

import de.spacers.Content;
import de.spacers.MothTests;
import de.spacers.ServerTests;
import de.spacers.SpaceRS;
import de.spacers.life.Air;
import de.spacers.life.Heat;
import de.spacers.platform.Stores;
import de.spacers.ship.AssistPayload;
import de.spacers.ship.CelestialBody;
import de.spacers.ship.SteerPayload;
import de.spacers.ship.PilotPayload;
import de.spacers.ship.HeatShieldPayload;
import de.spacers.ship.Reentry;
import de.spacers.ship.ShipCommands;
import de.spacers.ship.Space;
import de.spacers.ship.ShipSync;
import de.spacers.ship.Shipyard;
import de.spacers.ship.ShipsPayload;
import de.spacers.ship.TransitionPayload;
import de.spacers.world.LowGravity;
import de.spacers.world.Mars;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.world.chunk.RegisterTicketControllersEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.registries.NewDatapackRegistryEvent;

/** Starts the mod on NeoForge; everything it registers here is NeoForge's (docs/FABRIC.md). */
@Mod(SpaceRS.MODID)
public class SpaceRSNeoForge {
    public SpaceRSNeoForge(IEventBus modEventBus, ModContainer modContainer) {
        Stores.set(new NeoStores());
        modEventBus.addListener((RegisterTicketControllersEvent e) -> e.register(Shipyard.TICKETS));
        // server only for now; the client needs the bodies to draw them (Teil 9)
        modEventBus.addListener((NewDatapackRegistryEvent e) -> e.worldRegistry(CelestialBody.REGISTRY, CelestialBody.CODEC, CelestialBody.CODEC));
        Content.register(modEventBus);
        modEventBus.addListener(NeoStores::register);
        MothTests.register(modEventBus);
        ServerTests.register(modEventBus);
        StoreTests.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.STARTUP, Reentry.SPEC);
        modEventBus.addListener((RegisterPayloadHandlersEvent e) -> e.registrar("1")
                .playToClient(ShipsPayload.TYPE, ShipsPayload.CODEC)
                .playToClient(PilotPayload.TYPE, PilotPayload.CODEC)
                .playToClient(TransitionPayload.TYPE, TransitionPayload.CODEC)
                .playToClient(de.spacers.ship.GantryPreviewPayload.TYPE, de.spacers.ship.GantryPreviewPayload.CODEC)
                .playToClient(HeatShieldPayload.TYPE, HeatShieldPayload.CODEC)
                .playToClient(de.spacers.world.HarbourLight.Payload.TYPE, de.spacers.world.HarbourLight.Payload.CODEC)
                .playToClient(de.spacers.ship.EnginePayload.TYPE, de.spacers.ship.EnginePayload.CODEC)
                .playToClient(de.spacers.oil.SurveyPayload.TYPE, de.spacers.oil.SurveyPayload.CODEC)
                .playToClient(de.spacers.power.MachinePayload.TYPE, de.spacers.power.MachinePayload.CODEC)
                .playToServer(de.spacers.life.TankMenu.Open.TYPE, de.spacers.life.TankMenu.Open.CODEC, de.spacers.life.TankMenu.Open::handle)
                .playToServer(AssistPayload.TYPE, AssistPayload.CODEC, AssistPayload::handle)
                .playToServer(SteerPayload.TYPE, SteerPayload.CODEC, SteerPayload::handle)
                .playToServer(de.spacers.ship.RidePayload.TYPE, de.spacers.ship.RidePayload.CODEC, de.spacers.ship.RidePayload::handle)
                .playToServer(de.spacers.ship.GantryStartPayload.TYPE, de.spacers.ship.GantryStartPayload.CODEC, de.spacers.ship.GantryStartPayload::handle));
        NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent e) -> ShipCommands.register(e.getDispatcher()));
        NeoForge.EVENT_BUS.addListener((LevelTickEvent.Post e) -> {
            if (e.getLevel() instanceof ServerLevel level) ShipSync.tick(level);
        });
        NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerLoggedInEvent e) -> {
            ShipSync.onLogin((ServerPlayer) e.getEntity());
            ShipSync.onJoin((ServerPlayer) e.getEntity());
        });
        NeoForge.EVENT_BUS.addListener(LowGravity::onJoin);
        NeoForge.EVENT_BUS.addListener(de.spacers.ship.CockpitBlock::onChunkLoad);
        NeoForge.EVENT_BUS.addListener(Air::onBreathe);
        NeoForge.EVENT_BUS.addListener(Air::onDrown);
        NeoForge.EVENT_BUS.addListener(de.spacers.life.TankSlots::onDrops);
        NeoForge.EVENT_BUS.addListener(de.spacers.life.Weightless::tick);
        NeoForge.EVENT_BUS.addListener(Heat::onBreathe);
        NeoForge.EVENT_BUS.addListener(de.spacers.world.Jupiter::onBreathe);
        NeoForge.EVENT_BUS.addListener(de.spacers.world.Uranus::onBreathe);
        NeoForge.EVENT_BUS.addListener(de.spacers.world.Titan::onBreathe);
        NeoForge.EVENT_BUS.addListener(de.spacers.mob.MercuryMob.Eater::onBreak);
        NeoForge.EVENT_BUS.addListener(de.spacers.mob.CallistoMob::onBreak);
        NeoForge.EVENT_BUS.addListener(de.spacers.world.VenusVolcanoes::tick);
        NeoForge.EVENT_BUS.addListener(de.spacers.world.IoVolcanoes::tick);
        NeoForge.EVENT_BUS.addListener(de.spacers.mob.VenusMob::tickJellies);
        NeoForge.EVENT_BUS.addListener(de.spacers.mob.VenusMob::tickBrood);
        NeoForge.EVENT_BUS.addListener(de.spacers.mob.JupiterMob::tick);
        NeoForge.EVENT_BUS.addListener(de.spacers.mob.EuropaMob::tick);
        NeoForge.EVENT_BUS.addListener(de.spacers.mob.IoMob::tick);
        NeoForge.EVENT_BUS.addListener(de.spacers.mob.TitanMob::tick);
        NeoForge.EVENT_BUS.addListener(de.spacers.mob.UranusMob::tick);
        NeoForge.EVENT_BUS.addListener(de.spacers.world.HarbourLight::tick);
        NeoForge.EVENT_BUS.addListener(de.spacers.mob.GanymedeMob::tick);
        NeoForge.EVENT_BUS.addListener(de.spacers.mob.RingMob::tick);
        NeoForge.EVENT_BUS.addListener(Mars::pourWater);
        NeoForge.EVENT_BUS.addListener(de.spacers.world.Europa::thinIce);
        NeoForge.EVENT_BUS.addListener((LevelEvent.Load e) -> {
            if (e.getLevel() instanceof ServerLevel level) Space.border(level);
        });
        NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerLoggedOutEvent e) -> ShipSync.onLogout((ServerPlayer) e.getEntity()));
        NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerChangedDimensionEvent e) -> ShipSync.onJoin((ServerPlayer) e.getEntity()));
        NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerRespawnEvent e) -> ShipSync.onJoin((ServerPlayer) e.getEntity()));
    }
}
