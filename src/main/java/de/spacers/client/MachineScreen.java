package de.spacers.client;

import de.spacers.power.MachinePayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * Screen of a multiblock controller ({@link MachinePayload}, the heat shield) in the Modern style: a bar per store and the machine's state;
 * only shows, holds nothing. Kept up to date by the controller while open.
 */
public class MachineScreen extends Screen {
    private static final int W = 200, BAR = 8, ROW = 24;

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
        var status = font.split(Component.translatable(data.status(), data.arg()), W - 24);
        int h = ModernGui.HEAD_H + 10 + data.bars().size() * ROW + status.size() * 10 + 8;
        int x0 = (width - W) / 2, y0 = (height - h) / 2, x = x0 + 8;
        boolean ok = !data.status().endsWith(".incomplete");
        ModernGui.panel(g, font, x0, y0, W, h, title, Component.translatable(ok ? "gui.spacers.machine.ready_badge" : "gui.spacers.machine.incomplete_badge"),
                ok ? ModernGui.GOOD : ModernGui.BAD);
        int y = y0 + ModernGui.HEAD_H + 7;
        for (MachinePayload.Bar b : data.bars()) {
            g.text(font, Component.translatable(b.key(), String.format("%,d", b.value()), String.format("%,d", b.max())), x, y, ModernGui.TEXT, false);
            ModernGui.bar(g, x, y + 11, W - 16, BAR, b.value() / (float) Math.max(1, b.max()), b.color());
            y += ROW;
        }
        g.fill(x0 + 6, y, x0 + W - 6, y + 1, ModernGui.EDGE);
        y += 5;
        g.fill(x, y + 2, x + 4, y + 6, ok ? ModernGui.GOOD : ModernGui.BAD);
        for (FormattedCharSequence line : status) {
            g.text(font, line, x + 8, y, ModernGui.TEXT, false);
            y += 10;
        }
    }
}
