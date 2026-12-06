package de.spacers.oil;

import java.util.Arrays;

import de.spacers.Content;
import de.spacers.power.Multiblock;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * The seismic station: a thumper whose blows are read by geophones. Surveys the chunks within {@link #RADIUS} of its
 * own, one a tick for {@link #COST} FE, over and over, and counts the crude oil source blocks in each; its screen
 * ({@link SurveyPayload}) shows them as a map.
 */
public class SeismicBlockEntity extends RigBlockEntity {
    public static final int RADIUS = 8, SIDE = 2 * RADIUS + 1;
    static final int COST = 20;

    /** @ controller, C casing, E energy port; the thumper's tower stands in the middle. */
    public static final Multiblock SHAPE = new Multiblock(new String[][]{
            {"E@C", "CCC", "CCC"},
            {"   ", " C ", "   "},
            {"   ", " C ", "   "},
    }, c -> switch (c) {
        case '@' -> Content.SEISMIC_STATION.get();
        case 'C' -> Content.MACHINE_CASING.get();
        case 'E' -> Content.ENERGY_PORT.get();
        default -> null;
    });

    /** Oil source blocks per chunk, rows north to south, west to east; -1 = not surveyed (yet, or not loaded). */
    final int[] survey = new int[SIDE * SIDE];
    private int next;

    public SeismicBlockEntity(BlockPos pos, BlockState state) {
        super(Content.SEISMIC_STATION_BE.get(), pos, state);
        Arrays.fill(survey, -1);
    }

    @Override
    String ports() {
        return "E";
    }

    @Override
    boolean work(ServerLevel level) {
        if (!use(COST)) return false;
        int cx = (worldPosition.getX() >> 4) + next % SIDE - RADIUS, cz = (worldPosition.getZ() >> 4) + next / SIDE - RADIUS;
        // shortcut: only chunks already loaded (a player stands at the station, so nearly all are); never saved, a reload surveys anew
        LevelChunk chunk = level.getChunkSource().getChunkNow(cx, cz);
        if (chunk != null) survey[next] = count(chunk, Content.CRUDE_OIL_BLOCK.get());
        next = (next + 1) % survey.length;
        if (level.getGameTime() % 20 == 0) // keeps open screens up to date
            for (ServerPlayer p : level.players())
                if (worldPosition.closerToCenterThan(p.position(), 8)) PacketDistributor.sendToPlayer(p, payload(false));
        return true;
    }

    static int count(LevelChunk chunk, Block oil) {
        int n = 0;
        for (LevelChunkSection s : chunk.getSections()) {
            if (s.hasOnlyAir() || !s.maybeHas(b -> b.is(oil))) continue;
            for (int y = 0; y < 16; y++)
                for (int z = 0; z < 16; z++)
                    for (int x = 0; x < 16; x++) {
                        BlockState b = s.getBlockState(x, y, z);
                        if (b.is(oil) && b.getFluidState().isSource()) n++;
                    }
        }
        return n;
    }

    SurveyPayload payload(boolean open) {
        return new SurveyPayload(worldPosition, Arrays.stream(survey).boxed().toList(), open);
    }

    @Override
    void open(ServerPlayer player) {
        PacketDistributor.sendToPlayer(player, payload(true));
    }

    @Override
    Component status() {
        return Component.translatable("block.spacers.seismic_station.status", energy.getAmountAsLong());
    }
}
