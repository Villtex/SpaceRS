package de.spacers;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

/** What both loaders share of the mod itself; they start in {@code neoforge/SpaceRSNeoForge} and {@code fabric/SpaceRSFabric}. */
public final class SpaceRS {
    public static final String MODID = "spacers";
    public static final Logger LOGGER = LogUtils.getLogger();

    private SpaceRS() {}
}
