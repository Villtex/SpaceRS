package de.spacers.fabric;

import de.spacers.platform.Stores;
import net.fabricmc.api.ModInitializer;

/** Starts the mod on Fabric. Content and events follow in docs/FABRIC.md F2. */
public final class SpaceRSFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        Stores.set(new FabricStores());
        // F2b: registers Content here
        FabricStores.register();
    }
}
