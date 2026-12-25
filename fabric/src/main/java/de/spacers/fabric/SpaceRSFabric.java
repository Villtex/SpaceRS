package de.spacers.fabric;

import java.util.Comparator;
import java.util.List;
import java.util.function.BiConsumer;

import de.spacers.Content;
import de.spacers.MothTests;
import de.spacers.ServerTests;
import de.spacers.life.OxygenGeneratorBlockEntity;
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
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityLevelChangeEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerBlockEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLevelEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.levelgen.Heightmap;

/** Starts the mod on Fabric; what has no event there is in {@code de.spacers.fabric.mixin}. */
public final class SpaceRSFabric implements ModInitializer {
    /** The order of creation: no event sorts it for us, later entries use earlier ones. The tab comes last. */
    private static final List<ResourceKey<? extends Registry<?>>> ORDER = List.of(Registries.DATA_COMPONENT_TYPE, Registries.SOUND_EVENT, Registries.PARTICLE_TYPE,
            Registries.FLUID, Registries.BLOCK, Registries.ENTITY_TYPE, Registries.ITEM, Registries.BLOCK_ENTITY_TYPE, Registries.MENU);

    private static void registerContent() {
        Content.init();
        MothTests.init();
        ServerTests.init();
        FabricTests.init();
        Registrar.ALL.stream().sorted(Comparator.comparingInt((Registrar<?> r) -> {
            int i = ORDER.indexOf(r.key());
            return i >= 0 ? i : r.key().equals(Registries.CREATIVE_MODE_TAB) ? ORDER.size() + 1 : ORDER.size();
        })).forEach(SpaceRSFabric::register);
        Content.attributes(FabricDefaultAttributeRegistry::register);
        Content.spawns(new Content.Spawns() {
            @Override
            public <T extends Mob> void add(EntityType<T> type, SpawnPlacementType placement, Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate) {
                SpawnPlacements.register(type, placement, heightmap, predicate);
            }
        });
    }

    @SuppressWarnings("unchecked")
    private static <R> void register(Registrar<R> registrar) {
        Registry<R> registry = (Registry<R>) BuiltInRegistries.REGISTRY.getValue(registrar.key().identifier());
        registrar.create((id, value) -> Registry.register(registry, id, value));
    }

    @Override
    public void onInitialize() {
        Platform.set(new FabricPlatform());
        Stores.set(new FabricStores());
        registerContent();
        FabricStores.register();
        FabricFluids.register();
        FabricTests.register();
        DynamicRegistries.registerSynced(CelestialBody.REGISTRY, CelestialBody.CODEC, CelestialBody.CODEC);
        Hooks.payloads(new Hooks.Payloads() {
            @Override
            public <T extends CustomPacketPayload> void toClient(CustomPacketPayload.Type<T> type, StreamCodec<? super RegistryFriendlyByteBuf, T> codec) {
                PayloadTypeRegistry.clientboundPlay().register(type, codec);
            }

            @Override
            public <T extends CustomPacketPayload> void toServer(CustomPacketPayload.Type<T> type, StreamCodec<? super RegistryFriendlyByteBuf, T> codec,
                    BiConsumer<T, Player> handler) {
                PayloadTypeRegistry.serverboundPlay().register(type, codec);
                ServerPlayNetworking.registerGlobalReceiver(type, (payload, context) -> handler.accept(payload, context.player()));
            }
        });
        CommandRegistrationCallback.EVENT.register((dispatcher, context, selection) -> ShipCommands.register(dispatcher));
        ServerTickEvents.END_LEVEL_TICK.register(Hooks::levelTick);
        ServerPlayerEvents.JOIN.register(player -> {
            ShipSync.onLogin(player);
            ShipSync.onJoin(player);
        });
        ServerPlayerEvents.LEAVE.register(ShipSync::onLogout);
        ServerPlayerEvents.AFTER_RESPAWN.register((old, player, alive) -> ShipSync.onJoin(player));
        ServerEntityLevelChangeEvents.AFTER_PLAYER_CHANGE_LEVEL.register((player, from, to) -> ShipSync.onJoin(player));
        ServerLevelEvents.LOAD.register((server, level) -> Space.border(level));
        ServerChunkEvents.CHUNK_LOAD.register((level, chunk, isNew) -> {
            if (!isNew) CockpitBlock.onChunkLoad(chunk); // server only: the client's side comes with F5
        });
        ServerEntityEvents.ENTITY_LOAD.register(LowGravity::onJoin);
        ServerEntityEvents.ENTITY_LOAD.register(PartLevel::load);
        ServerEntityEvents.ENTITY_UNLOAD.register(PartLevel::unload);
        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, blockEntity) -> {
            if (level instanceof ServerLevel server) Hooks.breakBlock(server, pos, state, player);
        });
        UseItemCallback.EVENT.register(Mars::pourWater);
        ServerLivingEntityEvents.AFTER_DEATH.register((entity, source) -> {
            if (entity instanceof ServerPlayer p && !p.isSpectator()) TankSlots.takeDrops(p).forEach(p.level()::addFreshEntity);
        });
        ServerBlockEntityEvents.BLOCK_ENTITY_LOAD.register((be, level) -> {
            if (be instanceof OxygenGeneratorBlockEntity generator) generator.onLoad();
        });
        ServerBlockEntityEvents.BLOCK_ENTITY_UNLOAD.register((be, level) -> {
            if (be instanceof OxygenGeneratorBlockEntity generator) generator.onChunkUnloaded();
        });
    }
}
