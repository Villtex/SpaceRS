package de.spacers.fabric;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

import de.spacers.client.ShipRenderer;
import de.spacers.client.SpaceRSClient;
import de.spacers.ship.CockpitBlock;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderingRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

/** Starts the client part on Fabric. */
public final class SpaceRSFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        SpaceRSClient.receivers(new SpaceRSClient.Receivers() {
            @Override
            public <T extends CustomPacketPayload> void add(CustomPacketPayload.Type<T> type, Consumer<T> handler) {
                ClientPlayNetworking.registerGlobalReceiver(type, (payload, context) -> handler.accept(payload));
            }
        });
        SpaceRSClient.renderers(new SpaceRSClient.Renderers() {
            @Override
            public <T extends Entity> void registerEntityRenderer(EntityType<? extends T> type, EntityRendererProvider<T> renderer) {
                EntityRendererRegistry.register(type, renderer);
            }

            @Override
            public <T extends BlockEntity, S extends BlockEntityRenderState> void registerBlockEntityRenderer(BlockEntityType<T> type,
                    BlockEntityRendererProvider<T, S> renderer) {
                BlockEntityRendererRegistry.register(type, renderer);
            }
        });
        SpaceRSClient.menus(MenuScreens::register);
        SpaceRSClient.keys(category -> KeyMapping.Category.register(category.id()), KeyMappingHelper::registerKeyMapping);
        SpaceRSClient.hud(new SpaceRSClient.HudLayers() {
            @Override
            public void overCamera(Identifier id, BiConsumer<GuiGraphicsExtractor, DeltaTracker> layer) {
                HudElementRegistry.attachElementAfter(VanillaHudElements.MISC_OVERLAYS, id, layer::accept);
            }

            @Override
            public void overEffects(Identifier id, BiConsumer<GuiGraphicsExtractor, DeltaTracker> layer) {
                HudElementRegistry.attachElementAfter(VanillaHudElements.MOB_EFFECTS, id, layer::accept);
            }

            @Override
            public void overAll(Identifier id, BiConsumer<GuiGraphicsExtractor, DeltaTracker> layer) {
                HudElementRegistry.addLast(id, layer::accept);
            }
        });
        SpaceRSClient.pipelines(RenderPipelines::register);
        SpaceRSClient.particles(new SpaceRSClient.Particles() {
            @Override
            public <T extends ParticleOptions> void registerSpriteSet(ParticleType<T> type, Function<SpriteSet, ParticleProvider<T>> provider) {
                ParticleProviderRegistry.getInstance().register(type, provider::apply);
            }

            @Override
            public <T extends ParticleOptions> void registerSpecial(ParticleType<T> type, ParticleProvider<T> provider) {
                ParticleProviderRegistry.getInstance().register(type, provider);
            }
        });
        SpaceRSClient.fluids((model, still, flowing) -> FluidRenderingRegistry.register(still.get(), flowing.get(), model));
        ClientTickEvents.END_CLIENT_TICK.register(mc -> SpaceRSClient.tick());
        ClientEntityEvents.ENTITY_LOAD.register(PartLevel::load);
        ClientEntityEvents.ENTITY_UNLOAD.register(PartLevel::unload);
        ClientChunkEvents.CHUNK_LOAD.register((level, chunk) -> CockpitBlock.onChunkLoad(chunk));
        ScreenEvents.AFTER_INIT.register((mc, screen, width, height) -> SpaceRSClient.screen(screen, Screens.getWidgets(screen)::add));
        ItemTooltipCallback.EVENT.register((stack, context, flag, lines) -> SpaceRSClient.tooltip(stack, lines));
        LevelExtractionEvents.END_EXTRACTION.register(c -> SpaceRSClient.extract(new SpaceRSClient.Extraction(c.level(), c.camera(), c.deltaTracker())));
        LevelRenderEvents.COLLECT_SUBMITS.register(c -> SpaceRSClient.submit(new SpaceRSClient.Submission(c.levelState(), c.submitNodeCollector(), c.poseStack())));
        LevelRenderEvents.BEFORE_BLOCK_OUTLINE.register((c, outline) -> !ShipRenderer.outline(outline, c.submitNodeCollector(), c.poseStack(), c.levelState()));
    }
}
