package de.spacers.neoforge;

import de.spacers.SpaceRS;
import de.spacers.client.SpaceRSClient;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

/** Starts the client part on NeoForge. */
@Mod(value = SpaceRS.MODID, dist = Dist.CLIENT)
public class SpaceRSNeoForgeClient {
    public SpaceRSNeoForgeClient(IEventBus modBus) {
        SpaceRSClient.register(modBus);
    }
}
