package de.spacers.world;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

/**
 * The diving bell of the harbour on Titan (docs/planeten/titan-hafen.md): a {@link WinchCage} that goes from the end of the jetty down to the bed of
 * the Ligeia Mare. While its winch has power there is air and warmth in it.
 */
public class DivingBell extends WinchCage {
    private static final int[] STOPS = {HarbourLayout.BED, 0};

    public DivingBell(EntityType<? extends DivingBell> type, Level level) {
        super(type, level);
    }

    DivingBell(ServerLevel level, BlockPos shaft) {
        super(Content.DIVING_BELL.get(), level, shaft);
    }

    /** Whether {@code living} rides in a bell with power. */
    public static boolean shelters(ServerLevel level, LivingEntity living) {
        return living.getVehicle() instanceof DivingBell bell && bell.hoist(level) instanceof StationMachineBlockEntity be && be.stored() >= COST;
    }

    @Override
    BlockPos winch() {
        return new BlockPos(HarbourLayout.WINCH_X, 0, HarbourLayout.WINCH_Z);
    }

    @Override
    int[] stops() {
        return STOPS;
    }

    @Override
    int bottom() {
        return HarbourLayout.BED;
    }

    @Override
    public double beam() {
        return HarbourLayout.GALLOWS;
    }
}
