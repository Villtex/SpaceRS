package de.spacers.neoforge;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

import de.spacers.SpaceRS;
import de.spacers.client.ShipRenderer;
import de.spacers.client.SpaceRSClient;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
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
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ExtractBlockOutlineRenderStateEvent;
import net.neoforged.neoforge.client.event.ExtractLevelRenderStateEvent;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

/** Starts the client part on NeoForge. */
@Mod(value = SpaceRS.MODID, dist = Dist.CLIENT)
public class SpaceRSNeoForgeClient {
    public SpaceRSNeoForgeClient(IEventBus modBus) {
        modBus.addListener((RegisterClientPayloadHandlersEvent e) -> SpaceRSClient.receivers(new SpaceRSClient.Receivers() {
            @Override
            public <T extends CustomPacketPayload> void add(CustomPacketPayload.Type<T> type, Consumer<T> handler) {
                e.register(type, (payload, context) -> handler.accept(payload));
            }
        }));
        modBus.addListener((EntityRenderersEvent.RegisterRenderers e) -> SpaceRSClient.renderers(new SpaceRSClient.Renderers() {
            @Override
            public <T extends Entity> void registerEntityRenderer(EntityType<? extends T> type, EntityRendererProvider<T> renderer) {
                e.registerEntityRenderer(type, renderer);
            }

            @Override
            public <T extends BlockEntity, S extends BlockEntityRenderState> void registerBlockEntityRenderer(BlockEntityType<T> type,
                    BlockEntityRendererProvider<T, S> renderer) {
                e.registerBlockEntityRenderer(type, renderer);
            }
        }));
        modBus.addListener((RegisterMenuScreensEvent e) -> SpaceRSClient.menus(e::register));
        modBus.addListener((RegisterKeyMappingsEvent e) -> SpaceRSClient.keys(e::registerCategory, e::register));
        modBus.addListener((RegisterGuiLayersEvent e) -> SpaceRSClient.hud(new SpaceRSClient.HudLayers() {
            @Override
            public void overCamera(Identifier id, BiConsumer<GuiGraphicsExtractor, DeltaTracker> layer) {
                e.registerAbove(VanillaGuiLayers.CAMERA_OVERLAYS, id, layer::accept);
            }

            @Override
            public void overEffects(Identifier id, BiConsumer<GuiGraphicsExtractor, DeltaTracker> layer) {
                e.registerAbove(VanillaGuiLayers.EFFECTS, id, layer::accept);
            }

            @Override
            public void overAll(Identifier id, BiConsumer<GuiGraphicsExtractor, DeltaTracker> layer) {
                e.registerAboveAll(id, layer::accept);
            }
        }));
        modBus.addListener((RegisterRenderPipelinesEvent e) -> SpaceRSClient.pipelines(e::registerPipeline));
        modBus.addListener((RegisterParticleProvidersEvent e) -> SpaceRSClient.particles(new SpaceRSClient.Particles() {
            @Override
            public <T extends ParticleOptions> void registerSpriteSet(ParticleType<T> type, Function<SpriteSet, ParticleProvider<T>> provider) {
                e.registerSpriteSet(type, provider::apply);
            }

            @Override
            public <T extends ParticleOptions> void registerSpecial(ParticleType<T> type, ParticleProvider<T> provider) {
                e.registerSpecial(type, provider);
            }
        }));
        modBus.addListener((RegisterFluidModelsEvent e) -> SpaceRSClient.fluids(e::register));
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post e) -> SpaceRSClient.tick());
        NeoForge.EVENT_BUS.addListener((ScreenEvent.Init.Post e) -> SpaceRSClient.screen(e.getScreen(), e::addListener));
        NeoForge.EVENT_BUS.addListener((ItemTooltipEvent e) -> SpaceRSClient.tooltip(e.getItemStack(), e.getToolTip()));
        NeoForge.EVENT_BUS.addListener((ExtractLevelRenderStateEvent e) ->
                SpaceRSClient.extract(new SpaceRSClient.Extraction(e.getLevel(), e.getCamera(), e.getDeltaTracker())));
        NeoForge.EVENT_BUS.addListener((SubmitCustomGeometryEvent e) ->
                SpaceRSClient.submit(new SpaceRSClient.Submission(e.getLevelRenderState(), e.getSubmitNodeCollector(), e.getPoseStack())));
        NeoForge.EVENT_BUS.addListener((ExtractBlockOutlineRenderStateEvent e) -> e.addCustomRenderer(ShipRenderer::outline));
    }
}
