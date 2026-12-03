package de.spacers;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import de.spacers.ship.ShipCommands;
import de.spacers.ship.Shipyard;
import de.spacers.ship.ShipyardData;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.world.chunk.RegisterTicketControllersEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

@Mod(SpaceRS.MODID)
public class SpaceRS {
    public static final String MODID = "spacers";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SpaceRS(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener((RegisterTicketControllersEvent e) -> e.register(Shipyard.TICKETS));
        NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent e) -> ShipCommands.register(e.getDispatcher()));
        NeoForge.EVENT_BUS.addListener((LevelTickEvent.Post e) -> {
            if (e.getLevel() instanceof ServerLevel level) ShipyardData.get(level).tickSpin();
        });
    }
}
