package de.spacers.client;

import java.util.List;

import de.spacers.Content;
import de.spacers.life.SpaceSuitItem;
import de.spacers.power.ElectrolyzerMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import static de.spacers.client.ModernGui.*;

/**
 * The electrolyzer's screen in the Modern style: four tank gauges (power, water, hydrogen, oxygen) with the flow from
 * water into both gases, the bottle slot fed from the oxygen tank, the machine's state, heavy ice turning into deuterium, the player's inventory below.
 */
public class ElectrolyzerScreen extends AbstractContainerScreen<ElectrolyzerMenu> {
    private static final int ENERGY = 0xFFE05A5A, WATER = 0xFF3A78C9, HYDROGEN = 0xFF7BD4FF, OXYGEN = 0xFFE4E7EC, DEUTERIUM = 0xFF57DBE8;
    private static final int GAUGE_Y = 24, GAUGE_H = 58, GAUGE_W = 18;
    /** The gauges left to right: x, translation key, capacity, colour. */
    private static final int[] GX = {10, 38, 86, 112};
    private static final String[] KEYS = {"energy", "water", "hydrogen", "oxygen"};
    private static final int[] CAP = {20_000, 8_000, 8_000, 4_000}, COLOR = {ENERGY, WATER, HYDROGEN, OXYGEN};

    public ElectrolyzerScreen(ElectrolyzerMenu menu, Inventory inv, Component title) {
        super(menu, inv, title, 176, ElectrolyzerMenu.INVENTORY_Y + 84);
    }

    private int value(int i) {
        return switch (i) {
            case 0 -> menu.energy();
            case 1 -> menu.water();
            case 2 -> menu.hydrogen();
            default -> menu.oxygen();
        };
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor g, int mx, int my, float partial) {
        super.extractBackground(g, mx, my, partial);
        int x = leftPos, y = topPos, state = menu.state();
        boolean ice = state == 5, running = state == 0 || ice, water = state == 0;
        panel(g, font, x, y, imageWidth, imageHeight, Component.translatable("gui.spacers.electrolyzer.title"),
                Component.translatable(running ? "gui.spacers.electrolyzer.on" : "gui.spacers.electrolyzer.off"), running ? GOOD : WARN);

        long t = Util.getMillis();
        for (int i = 0; i < 4; i++) {
            int gx = x + GX[i], gy = y + GAUGE_Y;
            float f = value(i) / (float) CAP[i];
            gauge(g, gx, gy, GAUGE_W, GAUGE_H, f, COLOR[i]);
            if (water && i > 0) // gas and water bubble while it runs
                for (int b = 0; b < 3; b++) {
                    int top = gy + GAUGE_H - 2 - Math.round((GAUGE_H - 3) * f);
                    int by = gy + GAUGE_H - 3 - (int) ((t / (40 + 13 * b) + b * 17) % Math.max(1, gy + GAUGE_H - 3 - top));
                    if (by > top) g.fill(gx + 4 + b * 4, by, gx + 5 + b * 4, by + 1, 0xC0FFFFFF);
                }
            g.centeredText(font, Component.translatable("gui.spacers.electrolyzer." + KEYS[i] + "_short"), gx + GAUGE_W / 2, gy + GAUGE_H + 4, MUTED);
            int v = value(i); // 5 digits do not fit under a gauge: 12.3k
            String amount = v < 10_000 ? Integer.toString(v) : String.format("%.1fk", v / 1000f);
            g.centeredText(font, amount, gx + GAUGE_W / 2, gy + GAUGE_H + 14, TEXT);
            if (mx >= gx && mx < gx + GAUGE_W && my >= gy && my < gy + GAUGE_H)
                g.setTooltipForNextFrame(Component.translatable("gui.spacers.machine." + KEYS[i],
                        String.format("%,d", value(i)), String.format("%,d", CAP[i])), mx, my);
        }
        // the flow: water splits into hydrogen and oxygen
        int sx = x + GX[1] + GAUGE_W + 2, sy = y + GAUGE_Y + GAUGE_H / 2;
        arrow(g, sx, sy, GX[2] - GX[1] - GAUGE_W - 4, water ? WATER : EDGE, water, t);
        g.text(font, "⚡", sx + 9, sy - 13, water ? WARN : MUTED, false);

        // the bottle: oxygen flows from the tank into it
        int bx = x + ElectrolyzerMenu.BOTTLE_X, by = y + ElectrolyzerMenu.BOTTLE_Y;
        g.centeredText(font, Component.translatable("gui.spacers.electrolyzer.bottle"), bx + 8, y + GAUGE_Y, MUTED);
        ItemStack bottle = menu.slots.get(0).getItem();
        boolean filling = !bottle.isEmpty() && bottle.getOrDefault(Content.OXYGEN.get(), 0) < SpaceSuitItem.CAPACITY && menu.oxygen() > 0;
        arrow(g, x + GX[3] + GAUGE_W + 2, by + 7, bx - x - GX[3] - GAUGE_W - 5, filling ? OXYGEN : EDGE, filling, t);
        well(g, bx - 1, by - 1, 18, 18);
        if (!bottle.isEmpty()) {
            int s = bottle.getOrDefault(Content.OXYGEN.get(), 0);
            bar(g, bx - 1, by + 19, 18, 4, s / (float) SpaceSuitItem.CAPACITY, HYDROGEN);
            g.centeredText(font, String.format("%d:%02d", s / 60, s % 60), bx + 8, by + 26, TEXT);
        }

        // what it is doing, wrapped under the gauges
        int ly = y + GAUGE_Y + GAUGE_H + 26;
        g.fill(x + 6, ly - 3, x + imageWidth - 6, ly - 2, EDGE);
        g.fill(x + 8, ly + 2, x + 12, ly + 6, running ? GOOD : WARN);
        List<net.minecraft.util.FormattedCharSequence> lines = font.split(Component.translatable("gui.spacers.electrolyzer.state." + state), imageWidth - 24);
        for (int i = 0; i < Math.min(2, lines.size()); i++) g.text(font, lines.get(i), x + 16, ly + i * 10, TEXT, false);

        // heavy ice into deuterium
        int ix = x + ElectrolyzerMenu.ICE_X, dx = x + ElectrolyzerMenu.DEUTERIUM_X, iy = y + ElectrolyzerMenu.ICE_Y;
        arrow(g, ix + 20, iy + 5, dx - ix - 24, ice ? DEUTERIUM : EDGE, ice, t);
        bar(g, ix + 20, iy + 12, dx - ix - 24, 3, menu.ice(), DEUTERIUM);
        g.text(font, "D", dx + 22, iy + 5, ice ? DEUTERIUM : MUTED, false);

        for (Slot s : menu.slots) if (s.index > 0) well(g, x + s.x - 1, y + s.y - 1, 18, 18);
        g.text(font, playerInventoryTitle, x + 8, y + ElectrolyzerMenu.INVENTORY_Y - 10, MUTED, false);
    }

    /** A flow arrow of length {@code len} to the right; moving dashes while {@code on}. */
    private static void arrow(GuiGraphicsExtractor g, int x, int y, int len, int color, boolean on, long t) {
        int shift = on ? (int) (t / 80 % 4) : 0;
        for (int i = -shift; i < len - 3; i += 4) if (i >= 0) g.fill(x + i, y, x + i + 2, y + 1, color);
        for (int k = 0; k < 3; k++) g.fill(x + len - 3 + k, y - 2 + k, x + len - 2 + k, y + 3 - k, color);
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor g, int mx, int my) {
        // drawn with the panel
    }
}
