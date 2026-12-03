package de.spacers;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(SpaceRS.MODID)
public class SpaceRS {
    public static final String MODID = "spacers";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SpaceRS(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("SpaceRS loaded");
    }
}
