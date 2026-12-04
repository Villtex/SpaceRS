package de.spacers.client;

import de.spacers.SpaceRS;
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
        modBus.addListener((RegisterClientPayloadHandlersEvent e) -> e.register(ShipsPayload.TYPE, ClientShips::receive));
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post e) -> ClientShips.tick());
        NeoForge.EVENT_BUS.addListener((ExtractLevelRenderStateEvent e) -> ShipRenderer.extract(e));
        NeoForge.EVENT_BUS.addListener((SubmitCustomGeometryEvent e) -> ShipRenderer.submit(e));
        NeoForge.EVENT_BUS.addListener((ExtractBlockOutlineRenderStateEvent e) -> ShipRenderer.outline(e));
    }
}
