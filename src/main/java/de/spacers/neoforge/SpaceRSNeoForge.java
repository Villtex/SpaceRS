package de.spacers.neoforge;

import java.util.function.BiConsumer;
import java.util.function.Function;

import de.spacers.Content;
import de.spacers.MothTests;
import de.spacers.ServerTests;
import de.spacers.SpaceRS;
import de.spacers.life.Air;
import de.spacers.life.TankSlots;
import de.spacers.platform.Hooks;
import de.spacers.platform.Platform;
import de.spacers.platform.Registrar;
import de.spacers.platform.Stores;
import de.spacers.ship.CelestialBody;
import de.spacers.ship.CockpitBlock;
import de.spacers.ship.ShipCommands;
import de.spacers.ship.ShipSync;
import de.spacers.ship.Space;
import de.spacers.world.LowGravity;
import de.spacers.world.Mars;
import net.minecraft.core.Holder;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.world.chunk.RegisterTicketControllersEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.living.LivingBreatheEvent;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.living.LivingDrownEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.registries.NewDatapackRegistryEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

/** Starts the mod on NeoForge; everything it registers here is NeoForge's (docs/FABRIC.md). */
@Mod(SpaceRS.MODID)
public class SpaceRSNeoForge {
    private static <R> void register(RegisterEvent e, Registrar<R> registrar) {
        e.register(registrar.key(), helper -> registrar.create(helper::register));
    }

    public SpaceRSNeoForge(IEventBus modEventBus, ModContainer modContainer) {
        Platform.set(new NeoPlatform());
        NeoPlatform.register(modEventBus);
        Stores.set(new NeoStores());
        modEventBus.addListener((RegisterTicketControllersEvent e) -> e.register(NeoPlatform.TICKETS));
        // server only for now; the client needs the bodies to draw them (Teil 9)
        modEventBus.addListener((NewDatapackRegistryEvent e) -> e.worldRegistry(CelestialBody.REGISTRY, CelestialBody.CODEC, CelestialBody.CODEC));
        // Content and the tests only note down their entries (Registrar); NeoForge creates them registry by registry
        Content.init();
        MothTests.init();
        ServerTests.init();
        NeoFluids.register(modEventBus);
        modEventBus.addListener((RegisterEvent e) -> {
            for (Registrar<?> r : Registrar.ALL) {
                if (r.key().equals(e.getRegistryKey())) register(e, r);
            }
        });
        modEventBus.addListener((EntityAttributeCreationEvent e) -> Content.attributes(e::put));
        modEventBus.addListener((RegisterSpawnPlacementsEvent e) -> Content.spawns(new Content.Spawns() {
            @Override
            public <T extends Mob> void add(EntityType<T> type, SpawnPlacementType placement, Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate) {
                e.register(type, placement, heightmap, predicate, RegisterSpawnPlacementsEvent.Operation.REPLACE);
            }
        }));
        modEventBus.addListener((RegisterGameTestsEvent e) -> {
            Function<Identifier, Holder<TestEnvironmentDefinition<?>>> env = id -> e.registerEnvironment(id, new TestEnvironmentDefinition.AllOf());
            MothTests.instances(env, e::registerTest);
            ServerTests.instances(env, e::registerTest);
        });
        modEventBus.addListener(NeoStores::register);
        StoreTests.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.STARTUP, NeoPlatform.CONFIG);
        modEventBus.addListener((RegisterPayloadHandlersEvent e) -> {
            PayloadRegistrar registrar = e.registrar("1");
            Hooks.payloads(new Hooks.Payloads() {
                @Override
                public <T extends CustomPacketPayload> void toClient(CustomPacketPayload.Type<T> type, StreamCodec<? super RegistryFriendlyByteBuf, T> codec) {
                    registrar.playToClient(type, codec);
                }

                @Override
                public <T extends CustomPacketPayload> void toServer(CustomPacketPayload.Type<T> type, StreamCodec<? super RegistryFriendlyByteBuf, T> codec,
                        BiConsumer<T, Player> handler) {
                    registrar.playToServer(type, codec, (payload, context) -> handler.accept(payload, context.player()));
                }
            });
        });
        NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent e) -> ShipCommands.register(e.getDispatcher()));
        NeoForge.EVENT_BUS.addListener((LevelTickEvent.Post e) -> {
            if (e.getLevel() instanceof ServerLevel level) Hooks.levelTick(level);
        });
        NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerLoggedInEvent e) -> {
            ShipSync.onLogin((ServerPlayer) e.getEntity());
            ShipSync.onJoin((ServerPlayer) e.getEntity());
        });
        NeoForge.EVENT_BUS.addListener((EntityJoinLevelEvent e) -> LowGravity.onJoin(e.getEntity(), e.getLevel()));
        NeoForge.EVENT_BUS.addListener((ChunkEvent.Load e) -> {
            if (!e.isNewChunk()) CockpitBlock.onChunkLoad(e.getChunk());
        });
        NeoForge.EVENT_BUS.addListener((LivingBreatheEvent e) -> {
            Hooks.Breath breath = new Hooks.Breath(e.getEntity(), e.canBreathe(), e.getConsumeAirAmount());
            Hooks.breathe(breath);
            e.setCanBreathe(breath.canBreathe);
            e.setConsumeAirAmount(breath.airLoss);
        });
        NeoForge.EVENT_BUS.addListener((LivingDrownEvent e) -> {
            if (e.isDrowning() && Air.onDrown(e.getEntity(), e.getDamageAmount())) {
                e.setDamageAmount(0);
                e.setBubbleCount(0);
            }
        });
        NeoForge.EVENT_BUS.addListener((LivingDropsEvent e) -> {
            if (e.getEntity() instanceof ServerPlayer p) e.getDrops().addAll(TankSlots.takeDrops(p));
        });
        NeoForge.EVENT_BUS.addListener((BreakBlockEvent e) -> {
            if (e.getLevel() instanceof ServerLevel level) Hooks.breakBlock(level, e.getPos(), e.getState(), e.getPlayer());
        });
        NeoForge.EVENT_BUS.addListener((PlayerInteractEvent.RightClickItem e) -> {
            InteractionResult result = Mars.pourWater(e.getEntity(), e.getLevel(), e.getHand());
            if (result != InteractionResult.SUCCESS) return;
            e.setCanceled(true);
            e.setCancellationResult(result);
        });
        NeoForge.EVENT_BUS.addListener((LevelEvent.Load e) -> {
            if (e.getLevel() instanceof ServerLevel level) Space.border(level);
        });
        NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerLoggedOutEvent e) -> ShipSync.onLogout((ServerPlayer) e.getEntity()));
        NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerChangedDimensionEvent e) -> ShipSync.onJoin((ServerPlayer) e.getEntity()));
        NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerRespawnEvent e) -> ShipSync.onJoin((ServerPlayer) e.getEntity()));
    }
}
