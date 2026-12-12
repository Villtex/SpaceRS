package de.spacers.client;

import de.spacers.power.MachinePayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * Screen of a multiblock controller ({@link MachinePayload}): a bar per store behind glass and the machine's state;
 * only shows, holds nothing. Kept up to date by the controller while open.
 */
public class MachineScreen extends Screen {
    private static final int HI = 0xFF717B88, LO = 0xFF353C45, FACE = 0xFF4F5762, DEEP = 0xFF24292F, GLASS = 0xFF070A0E;
    private static final int TEXT = 0xFFDDDDE0, MUTED = 0xFF9AA5B1, W = 200, BAR = 8, ROW = 24;

    private MachinePayload data;

    MachineScreen(MachinePayload data) {
        super(Minecraft.getInstance().level.getBlockState(data.pos()).getBlock().getName());
        this.data = data;
    }

    static void receive(MachinePayload p, IPayloadContext context) {
        Minecraft mc = Minecraft.getInstance();
        if (p.open()) mc.gui.setScreen(new MachineScreen(p));
        else if (mc.gui.screen() instanceof MachineScreen s && s.data.pos().equals(p.pos())) s.data = p;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float partial) {
        super.extractRenderState(g, mx, my, partial);
        var status = font.split(Component.translatable(data.status(), data.arg()), W - 20);
        int h = 30 + data.bars().size() * ROW + status.size() * 10 + 6;
        int x0 = (width - W) / 2, y0 = (height - h) / 2, x = x0 + 10;
        g.fill(x0, y0, x0 + W, y0 + h, LO); // casing as the seismic station's: plate with a light top-left edge
        g.fill(x0 + 1, y0 + 1, x0 + W - 1, y0 + h - 1, FACE);
        g.fill(x0 + 1, y0 + 1, x0 + W - 1, y0 + 2, HI);
        g.fill(x0 + 1, y0 + 1, x0 + 2, y0 + h - 1, HI);
        g.text(font, title, x, y0 + 8, TEXT, false);
        int y = y0 + 24;
        for (MachinePayload.Bar b : data.bars()) {
            g.text(font, Component.translatable(b.key(), String.format("%,d", b.value()), String.format("%,d", b.max())), x, y, TEXT, false);
            int by = y + 11, len = (int) ((long) (W - 22) * b.value() / Math.max(1, b.max()));
            g.fill(x - 1, by - 1, x0 + W - 9, by + BAR + 1, DEEP);
            g.fill(x, by, x0 + W - 10, by + BAR, GLASS);
            g.fill(x, by, x + len, by + BAR, b.color());
            g.fill(x, by, x + len, by + 1, 0x40FFFFFF); // glint along the top
            y += ROW;
        }
        y += 4;
        for (FormattedCharSequence line : status) {
            g.text(font, line, x, y, MUTED, false);
            y += 10;
        }
    }
}
