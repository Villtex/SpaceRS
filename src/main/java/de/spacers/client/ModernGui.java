package de.spacers.client;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

/** Drawing in the "Modern" style of the machine screens (skill spacers-style, like SQ-Nuclear's TermKit). */
final class ModernGui {
    static final int CARD = 0xFF2A2A2D, HEAD = 0xFF19191B, EDGE = 0xFF38383C, TRACK = 0xFF161618;
    static final int TEXT = 0xFFDDDDE0, MUTED = 0xFF8E8E96, WHITE = 0xFFFFFFFF, INK = 0xFF14171D;
    static final int GOOD = 0xFF46C46A, WARN = 0xFFE8A33D, BAD = 0xFFE05A5A;
    static final int HEAD_H = 16;

    private ModernGui() {}

    /** The card with a header row: title left, a state plaque right (text, colour). */
    static void panel(GuiGraphicsExtractor g, Font font, int x, int y, int w, int h, Component title, Component plaque, int plaqueColor) {
        g.fill(x, y, x + w, y + h, EDGE);
        g.fill(x + 1, y + 1, x + w - 1, y + h - 1, CARD);
        g.fill(x + 1, y + 1, x + w - 1, y + HEAD_H, HEAD);
        g.fill(x + 1, y + HEAD_H, x + w - 1, y + HEAD_H + 1, EDGE);
        g.text(font, title, x + 6, y + 4, TEXT, false);
        int pw = font.width(plaque) + 6;
        g.fill(x + w - 5 - pw, y + 3, x + w - 5, y + HEAD_H - 2, plaqueColor);
        g.text(font, plaque, x + w - 2 - pw, y + 4, INK, false);
    }

    /** A recessed frame (slot, well): edge line, dark inside. */
    static void well(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        g.fill(x, y, x + w, y + h, EDGE);
        g.fill(x + 1, y + 1, x + w - 1, y + h - 1, TRACK);
    }

    /** An upright tank gauge filled to {@code f} (0–1) from below: glass highlight, ticks at the quarters. */
    static void gauge(GuiGraphicsExtractor g, int x, int y, int w, int h, float f, int color) {
        well(g, x, y, w, h);
        int top = y + h - 1 - Math.round((h - 2) * Math.max(0, Math.min(1, f)));
        if (top < y + h - 1) {
            g.fill(x + 1, top, x + w - 1, y + h - 1, color);
            g.fill(x + 1, top, x + w - 1, top + 1, mix(color, WHITE, 0.45f)); // surface
            g.fill(x + 2, top + 1, x + 3, y + h - 2, mix(color, WHITE, 0.3f)); // light from the left
            g.fill(x + w - 3, top + 1, x + w - 2, y + h - 2, mix(color, 0xFF000000, 0.25f));
        }
        for (int i = 1; i < 4; i++) g.fill(x + w - 5, y + h * i / 4, x + w - 1, y + h * i / 4 + 1, 0x80000000 | EDGE & 0xFFFFFF);
        g.fill(x + 1, y + 1, x + w - 1, y + 2, 0x30FFFFFF); // glass glint
    }

    /** A horizontal bar filled to {@code f}. */
    static void bar(GuiGraphicsExtractor g, int x, int y, int w, int h, float f, int color) {
        well(g, x, y, w, h);
        int len = Math.round((w - 2) * Math.max(0, Math.min(1, f)));
        g.fill(x + 1, y + 1, x + 1 + len, y + h - 1, color);
        if (len > 0) g.fill(x + 1, y + 1, x + 1 + len, y + 2, mix(color, WHITE, 0.4f));
    }

    static int mix(int a, int b, float t) {
        int r = (int) (((a >> 16) & 255) * (1 - t) + ((b >> 16) & 255) * t), gr = (int) (((a >> 8) & 255) * (1 - t) + ((b >> 8) & 255) * t);
        int bl = (int) ((a & 255) * (1 - t) + (b & 255) * t);
        return a & 0xFF000000 | r << 16 | gr << 8 | bl;
    }
}
