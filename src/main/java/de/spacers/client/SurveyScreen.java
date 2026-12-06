package de.spacers.client;

import de.spacers.oil.PumpjackBlockEntity;
import de.spacers.oil.SeismicBlockEntity;
import de.spacers.oil.SurveyPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * Screen of the seismic station: a map of the chunks around it, north up, each tinted by the crude oil under it (dark =
 * none, amber to yellow = more), unsurveyed ones hatched; the station is the white mark. Hovering a chunk names its
 * block coordinates and oil in mB. Kept up to date by the station while open.
 */
public class SurveyScreen extends Screen {
    private static final int HI = 0xFF717B88, LO = 0xFF353C45, FACE = 0xFF4F5762, DEEP = 0xFF24292F, GLASS = 0xFF070A0E;
    private static final int TEXT = 0xFFDDDDE0, MUTED = 0xFF7F8B99, ACCENT = 0xFF7BD4FF, RED = 0xFFE05A5A;
    private static final int N = SeismicBlockEntity.SIDE, CELL = 10, MAP = N * CELL, W = MAP + 20, H = MAP + 58;
    /** Source blocks at which a chunk shows full yellow: about a mid-sized oil field. */
    private static final int FULL = 400;

    private SurveyPayload data;

    SurveyScreen(SurveyPayload data) {
        super(Component.translatable("block.spacers.seismic_station"));
        this.data = data;
    }

    static void receive(SurveyPayload p, IPayloadContext context) {
        Minecraft mc = Minecraft.getInstance();
        if (p.open()) mc.gui.setScreen(new SurveyScreen(p));
        else if (mc.gui.screen() instanceof SurveyScreen s && s.data.pos().equals(p.pos())) s.data = p;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float partial) {
        super.extractRenderState(g, mx, my, partial);
        int x0 = (width - W) / 2, y0 = (height - H) / 2, mapX = x0 + 10, mapY = y0 + 22;
        g.fill(x0, y0, x0 + W, y0 + H, LO); // casing: plate with a light top-left edge, the map behind glass
        g.fill(x0 + 1, y0 + 1, x0 + W - 1, y0 + H - 1, FACE);
        g.fill(x0 + 1, y0 + 1, x0 + W - 1, y0 + 2, HI);
        g.fill(x0 + 1, y0 + 1, x0 + 2, y0 + H - 1, HI);
        g.text(font, title, x0 + 10, y0 + 8, TEXT, false);
        g.fill(mapX - 2, mapY - 2, mapX + MAP + 2, mapY + MAP + 2, DEEP);
        g.fill(mapX - 1, mapY - 1, mapX + MAP + 1, mapY + MAP + 1, GLASS);

        int done = 0;
        long total = 0;
        for (int i = 0; i < N * N; i++) {
            int n = data.counts().get(i), cx = mapX + i % N * CELL, cy = mapY + i / N * CELL;
            if (n < 0) {
                for (int d = 0; d < CELL - 1; d += 3) g.fill(cx + d, cy + d, cx + d + 1, cy + d + 1, 0xFF2A2F36);
                continue;
            }
            done++;
            total += n;
            g.fill(cx, cy, cx + CELL - 1, cy + CELL - 1, n == 0 ? 0xFF1A242C : amber(Math.min(1f, n / (float) FULL)));
        }
        // the station: its block within the middle chunk
        int sx = mapX + SeismicBlockEntity.RADIUS * CELL + (data.pos().getX() & 15) * (CELL - 1) / 16;
        int sz = mapY + SeismicBlockEntity.RADIUS * CELL + (data.pos().getZ() & 15) * (CELL - 1) / 16;
        g.fill(sx - 1, sz - 1, sx + 2, sz + 2, 0xFF000000);
        g.fill(sx, sz, sx + 1, sz + 1, 0xFFFFFFFF);
        g.text(font, "N ↑", mapX + MAP - font.width("N ↑"), y0 + 8, MUTED, false);

        int ty = mapY + MAP + 6;
        int col = Math.floorDiv(mx - mapX, CELL), row = Math.floorDiv(my - mapY, CELL);
        if (col >= 0 && col < N && row >= 0 && row < N) {
            int n = data.counts().get(row * N + col);
            int bx = ((data.pos().getX() >> 4) + col - SeismicBlockEntity.RADIUS) * 16 + 8;
            int bz = ((data.pos().getZ() >> 4) + row - SeismicBlockEntity.RADIUS) * 16 + 8;
            g.fill(mapX + col * CELL - 1, mapY + row * CELL - 1, mapX + col * CELL + CELL, mapY + row * CELL, ACCENT);
            g.fill(mapX + col * CELL - 1, mapY + row * CELL + CELL - 1, mapX + col * CELL + CELL, mapY + row * CELL + CELL, ACCENT);
            g.text(font, n < 0 ? Component.translatable("gui.spacers.survey.unknown", bx, bz)
                    : Component.translatable("gui.spacers.survey.chunk", bx, bz, n * PumpjackBlockEntity.PER_BLOCK), mapX, ty, TEXT, false);
        } else {
            g.text(font, Component.translatable("gui.spacers.survey.total", total * PumpjackBlockEntity.PER_BLOCK), mapX, ty, TEXT, false);
        }
        BlockState station = minecraft.level.getBlockState(data.pos()); // unlit: no power, the survey stands still
        g.text(font, station.hasProperty(BlockStateProperties.LIT) && !station.getValue(BlockStateProperties.LIT)
                ? Component.translatable("gui.spacers.survey.no_power").withColor(RED)
                : Component.translatable("gui.spacers.survey.progress", done * 100 / (N * N)), mapX, ty + 11, MUTED, false);
    }

    /** Dark amber (little oil) to bright yellow (much). */
    private static int amber(float t) {
        int r = (int) (0x6A + t * (0xFF - 0x6A)), gr = (int) (0x3A + t * (0xD0 - 0x3A)), b = (int) (0x10 + t * (0x40 - 0x10));
        return 0xFF000000 | r << 16 | gr << 8 | b;
    }
}
