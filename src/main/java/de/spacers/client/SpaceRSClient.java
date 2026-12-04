package de.spacers.client;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.ship.PilotPayload;
import de.spacers.ship.TransitionPayload;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.fluid.FluidTintSource;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import de.spacers.ship.ShipsPayload;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ExtractBlockOutlineRenderStateEvent;
import net.neoforged.neoforge.client.event.ExtractLevelRenderStateEvent;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = SpaceRS.MODID, dist = Dist.CLIENT)
public class SpaceRSClient {
    public SpaceRSClient(IEventBus modBus) {
        modBus.addListener((RegisterClientPayloadHandlersEvent e) -> {
            e.register(ShipsPayload.TYPE, ClientShips::receive);
            e.register(PilotPayload.TYPE, ShipHud::receive);
            e.register(TransitionPayload.TYPE, ShipHud::receiveTransition);
        });
        modBus.addListener((EntityRenderersEvent.RegisterRenderers e) -> e.registerEntityRenderer(Content.SEAT.get(), NoopRenderer::new));
        modBus.addListener((RegisterKeyMappingsEvent e) -> {
            e.registerCategory(ShipHud.CATEGORY);
            e.register(ShipHud.ASSIST);
            e.register(ShipHud.TRAVEL);
            e.register(ShipHud.NOSE_DOWN);
            e.register(ShipHud.NOSE_UP);
            e.register(ShipHud.ROLL_LEFT);
            e.register(ShipHud.ROLL_RIGHT);
        });
        modBus.addListener((RegisterGuiLayersEvent e) -> {
            e.registerAbove(VanillaGuiLayers.EFFECTS, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "ship_hud"), ShipHud::render);
            e.registerAbove(VanillaGuiLayers.EFFECTS, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "oxygen"), ShipHud::renderOxygen);
            e.registerAboveAll(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "transition"), ShipHud::renderFade);
        });
        modBus.addListener((RegisterFluidModelsEvent e) -> e.register(new FluidModel.Unbaked(
                new Material(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "block/fuel_still"), false),
                new Material(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "block/fuel_flow"), false), null,
                (FluidTintSource) state -> 0xFFFFFFFF), Content.FUEL, Content.FLOWING_FUEL));
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post e) -> {
            ClientShips.tick();
            ShipHud.tick();
        });
        NeoForge.EVENT_BUS.addListener((ExtractLevelRenderStateEvent e) -> {
            ShipRenderer.extract(e);
            SystemRenderer.extract(e);
        });
        NeoForge.EVENT_BUS.addListener((SubmitCustomGeometryEvent e) -> {
            SystemRenderer.submit(e);
            ShipRenderer.submit(e);
        });
        NeoForge.EVENT_BUS.addListener((ExtractBlockOutlineRenderStateEvent e) -> ShipRenderer.outline(e));
    }
}
