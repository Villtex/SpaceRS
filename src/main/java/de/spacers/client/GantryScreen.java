package de.spacers.client;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import com.mojang.blaze3d.platform.InputConstants;

import de.spacers.ship.GantryBlockEntity;
import de.spacers.ship.GantryPreviewPayload;
import de.spacers.ship.GantryStartPayload;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ARGB;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

/**
 * Check screen of the shipyard gantry: a small isometric hologram of what the gantry found between the rails (ship blue,
 * ground that stays orange, blocks cut off at the rails red; a click turns it a quarter), the figures as rows (label
 * left, value right) with bars for thrust against weight and for power, short warnings, and buttons to start welding
 * (or taking a landed ship apart, or strengthening its hull with titanium) or close. Style as {@link ShipHud} (TermKit modern).
 */
public class GantryScreen extends Screen {
    private static final int CARD = 0xFF2A2A2D, HEAD = 0xF019191B, EDGE = 0xFF38383C, TRACK = 0xFF161618;
    private static final int TEXT = 0xFFDDDDE0, MUTED = 0xFF8E8E96, GREEN = 0xFF46C46A, AMBER = 0xFFE8A33D, RED = 0xFFE05A5A, DARK = 0xFF14171D;
    private static final int W = 380, H = 214, HEAD_H = 16, VIEW_W = 180, VIEW_H = 160, BTN_W = 80, BTN_H = 18;
    private static final int[] COLORS = {0x59D9FF, 0xFF9A33, 0xFF4033};

    /** Outer blocks relative to the gantry with their kind (index into {@link #COLORS}). */
    private record Cube(int x, int y, int z, int kind) {}

    private final GantryPreviewPayload data;
    private final List<Cube> cubes = new ArrayList<>();
    private int turn;
    /** The cubes turned by {@link #turn} as x, y, z, kind, back to front; rebuilt when it turns. */
    private List<int[]> turned = List.of();

    GantryScreen(GantryPreviewPayload data) {
        super(Component.translatable("block.spacers.gantry"));
        this.data = data;
        List<List<BlockPos>> kinds = List.of(data.ship(), data.ground(), data.cut());
        Set<BlockPos> all = new HashSet<>();
        kinds.forEach(all::addAll);
        for (int k = 0; k < kinds.size(); k++)
            for (BlockPos b : kinds.get(k))
                for (Direction d : Direction.values())
                    if (!all.contains(b.relative(d))) { // inner blocks are never seen
                        BlockPos r = b.subtract(data.gantry());
                        cubes.add(new Cube(r.getX(), r.getY(), r.getZ(), k));
                        break;
                    }
        turn();
    }

    /** Turns the cubes a quarter more ({@link #turn}) and sorts them back to front. */
    private void turn() {
        List<int[]> list = new ArrayList<>(cubes.size());
        for (Cube c : cubes) {
            int x = c.x, z = c.z;
            for (int i = 0; i < turn; i++) {
                int t = x;
                x = z;
                z = -t;
            }
            list.add(new int[] {x, c.y, z, c.kind});
        }
        list.sort(Comparator.comparingInt(c -> c[0] + c[1] + c[2])); // larger x, y, z is nearer the viewer
        turned = list;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private int x0() {
        return (width - W) / 2;
    }

    private int y0() {
        return (height - H) / 2;
    }

    /** Start and close buttons, and over them for a docked ship with bare outer blocks the one that strengthens its hull: x0, y0, x1, y1. */
    private int[][] buttons() {
        int x = x0() + W - 10 - BTN_W, y = y0() + H - 10 - BTN_H;
        int[] start = {x - BTN_W - 6, y, x - 6, y + BTN_H}, close = {x, y, x + BTN_W, y + BTN_H};
        return data.docked() && data.bare() > 0 ? new int[][] {start, close, {start[0], y - BTN_H - 5, close[2], y - 5}} : new int[][] {start, close};
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float partial) {
        super.extractRenderState(g, mx, my, partial);
        int x0 = x0(), y0 = y0();
        g.fill(x0, y0, x0 + W, y0 + H, EDGE);
        g.fill(x0 + 1, y0 + 1, x0 + W - 1, y0 + H - 1, CARD);
        g.fill(x0 + 1, y0 + 1, x0 + W - 1, y0 + HEAD_H, HEAD);
        g.text(font, title, x0 + 8, y0 + 5, TEXT, false);
        Component turn = Component.translatable("gui.spacers.gantry.turn");
        g.text(font, turn, x0 + W - 8 - font.width(turn), y0 + 5, MUTED, false);

        int vx = x0 + 8, vy = y0 + HEAD_H + 6;
        g.fill(vx - 1, vy - 1, vx + VIEW_W + 1, vy + VIEW_H + 1, EDGE);
        g.fill(vx, vy, vx + VIEW_W, vy + VIEW_H, TRACK);
        g.enableScissor(vx, vy, vx + VIEW_W, vy + VIEW_H);
        hologram(g, vx, vy);
        for (int y = vy; y < vy + VIEW_H; y += 3) g.fill(vx, y, vx + VIEW_W, y + 1, 0x30000000); // scan lines
        g.disableScissor();
        String[] legend = {"ship", "ground", "cut"};
        for (int i = 0, lx = vx; i < 3; i++) {
            g.fill(lx, vy + VIEW_H + 5, lx + 7, vy + VIEW_H + 12, 0xFF000000 | COLORS[i]);
            Component c = Component.translatable("gui.spacers.gantry.legend." + legend[i]);
            g.text(font, c, lx + 10, vy + VIEW_H + 5, MUTED, false);
            lx += 10 + font.width(c) + 10;
        }
        figures(g, vx + VIEW_W + 10, vy, x0 + W - 8);

        int[][] b = buttons();
        String[] keys = {data.docked() ? "gui.spacers.gantry.dismantle" : "gui.spacers.gantry.start", "gui.spacers.gantry.close", "gui.spacers.gantry.plate"};
        for (int i = 0; i < b.length; i++) {
            boolean hover = mx >= b[i][0] && mx < b[i][2] && my >= b[i][1] && my < b[i][3];
            int accent = i == 1 ? MUTED : GREEN;
            g.fill(b[i][0], b[i][1], b[i][2], b[i][3], hover ? accent : EDGE);
            g.fill(b[i][0] + 1, b[i][1] + 1, b[i][2] - 1, b[i][3] - 1, hover ? HEAD : TRACK);
            g.centeredText(font, Component.translatable(keys[i]), (b[i][0] + b[i][2]) / 2, b[i][1] + 5, hover ? accent : TEXT);
        }
    }

    /** The figures between {@code x} and {@code x1}, from {@code y} down: rows, bars, then warnings or ready. */
    private void figures(GuiGraphicsExtractor g, int x, int y, int x1) {
        GantryPreviewPayload d = data;
        int needed = d.ship().size() * (d.docked() ? GantryBlockEntity.CUT_COST : GantryBlockEntity.COST);
        if (d.docked()) {
            y = row(g, x, y, x1, "blocks", Component.literal(String.valueOf(d.ship().size() + d.cut().size())), TEXT);
            y = row(g, x, y, x1, "mass", Component.literal(Math.round(d.mass() / 1000) + " t"), TEXT);
            y = power(g, x, y, x1, needed);
            y = d.bare() == 0 ? row(g, x, y, x1, "hull", Component.translatable("gui.spacers.gantry.hull_plated"), GREEN)
                    : row(g, x, y, x1, "hull", Component.translatable("gui.spacers.gantry.ingots", net.minecraft.util.Mth.positiveCeilDiv(d.bare(), GantryBlockEntity.PER_INGOT)), TEXT);
            if (!d.cut().isEmpty()) y = row(g, x, y, x1, "outside", Component.literal(String.valueOf(d.cut().size())), 0xFF000000 | COLORS[2]);
            y += 4;
            g.fill(x, y, x1, y + 1, EDGE);
            y += 5;
            if (!d.cut().isEmpty()) badge(g, x, y, "!", RED, Component.translatable("gui.spacers.gantry.warn.outside"));
            else if (d.stored() < needed) badge(g, x, y, "!", AMBER, Component.translatable("gui.spacers.gantry.warn.power_cut"));
            else badge(g, x, y, "✔", GREEN, Component.translatable("gui.spacers.gantry.ready_dismantle"));
            return;
        }
        float ratio = d.weight() > 0 ? d.lift() / d.weight() : 0;
        boolean lifts = d.weight() == 0 ? d.lift() > 0 : ratio > 1;
        y = row(g, x, y, x1, "blocks", Component.literal(String.valueOf(d.ship().size())), TEXT);
        y = row(g, x, y, x1, "mass", Component.literal(Math.round(d.mass() / 1000) + " t"), TEXT);
        y = row(g, x, y, x1, "thrust", Component.literal(Math.round(d.lift() / 1000) + " kN"), TEXT);
        if (d.weight() == 0) y = row(g, x, y, x1, "weight", Component.translatable("gui.spacers.gantry.weightless"), GREEN);
        else {
            y = row(g, x, y, x1, "weight", Component.literal(Math.round(d.weight() / 1000) + " kN"), TEXT);
            y = row(g, x, y, x1, "ratio", Component.literal(String.format(Locale.ROOT, "%.2f", ratio)), lifts ? GREEN : RED);
            y = bar(g, x, y, x1, ratio / 2, lifts ? GREEN : RED, 0.5f); // full bar = twice the weight, tick at 1
        }
        y = row(g, x, y, x1, "fuel", Component.literal(d.fuel() + " mB"), d.engines() && d.fuel() == 0 ? RED : TEXT);
        y = power(g, x, y, x1, needed);
        if (!d.ground().isEmpty()) y = row(g, x, y, x1, "ground", Component.literal(String.valueOf(d.ground().size())), 0xFF000000 | COLORS[1]);
        if (!d.cut().isEmpty()) y = row(g, x, y, x1, "cut", Component.literal(String.valueOf(d.cut().size())), 0xFF000000 | COLORS[2]);

        y += 4;
        g.fill(x, y, x1, y + 1, EDGE);
        y += 5;
        List<Component> warnings = new ArrayList<>();
        if (!d.engines()) warnings.add(Component.translatable("gui.spacers.gantry.warn.engine"));
        else if (d.weight() > 0 && d.lift() == 0) warnings.add(Component.translatable("gui.spacers.gantry.warn.no_lift"));
        else if (d.weight() > 0 && !lifts) warnings.add(Component.translatable("gui.spacers.gantry.warn.heavy"));
        if (d.engines() && d.fuel() == 0) warnings.add(Component.translatable("gui.spacers.gantry.warn.fuel"));
        if (!d.cut().isEmpty()) warnings.add(Component.translatable("gui.spacers.gantry.warn.cut"));
        for (Component w : warnings) y = badge(g, x, y, "!", RED, w);
        // short of power only pauses the welding
        if (d.stored() < needed) y = badge(g, x, y, "!", AMBER, Component.translatable("gui.spacers.gantry.warn.power"));
        else if (warnings.isEmpty()) badge(g, x, y, "✔", GREEN, Component.translatable("gui.spacers.gantry.ready"));
    }

    /** Power needed against stored, with a bar. */
    private int power(GuiGraphicsExtractor g, int x, int y, int x1, int needed) {
        int stored = data.stored();
        y = row(g, x, y, x1, "power", Component.literal(needed + " / " + (stored < 10_000 ? String.valueOf(stored) : stored / 1000 + "k") + " FE"), stored < needed ? AMBER : TEXT);
        return bar(g, x, y, x1, stored / (float) needed, stored < needed ? AMBER : GREEN, -1);
    }

    /** Label (muted, left) and value (right-aligned); returns the next row's y. */
    private int row(GuiGraphicsExtractor g, int x, int y, int x1, String key, Component value, int color) {
        g.text(font, Component.translatable("gui.spacers.gantry." + key), x, y, MUTED, false);
        g.text(font, value, x1 - font.width(value), y, color, false);
        return y + 11;
    }

    /** Bar under a row, {@code f} of it filled (clamped), with a tick at {@code tick} if that is within 0..1. */
    private static int bar(GuiGraphicsExtractor g, int x, int y, int x1, float f, int color, float tick) {
        int w = x1 - x;
        g.fill(x, y - 1, x1, y + 3, TRACK);
        g.fill(x, y - 1, x + Math.round(w * Math.clamp(f, 0, 1)), y + 3, color);
        if (tick >= 0) g.fill(x + Math.round(w * tick), y - 2, x + Math.round(w * tick) + 1, y + 4, TEXT);
        return y + 7;
    }

    /** Small coloured plate with a sign, then the text in the plate's colour; returns the next line's y. */
    private int badge(GuiGraphicsExtractor g, int x, int y, String sign, int color, Component text) {
        g.fill(x, y - 1, x + 9, y + 8, color);
        g.centeredText(font, Component.literal(sign), x + 5, y, DARK);
        g.text(font, text, x + 13, y, color, false);
        return y + 11;
    }

    /**
     * Draws the cubes in a 2:1 isometric view fitted into the box at {@code vx, vy}: each cube a diamond on top and two
     * shaded sides, built from one-pixel columns, back to front.
     */
    private void hologram(GuiGraphicsExtractor g, int vx, int vy) {
        if (turned.isEmpty()) return;
        int uMin = Integer.MAX_VALUE, uMax = Integer.MIN_VALUE, vMin = Integer.MAX_VALUE, vMax = Integer.MIN_VALUE, yMin = Integer.MAX_VALUE, yMax = Integer.MIN_VALUE;
        for (int[] c : turned) {
            uMin = Math.min(uMin, c[0] - c[2]);
            uMax = Math.max(uMax, c[0] - c[2]);
            vMin = Math.min(vMin, c[0] + c[2]);
            vMax = Math.max(vMax, c[0] + c[2]);
            yMin = Math.min(yMin, c[1]);
            yMax = Math.max(yMax, c[1]);
        }
        // cube half width a (even, so the diamond is a whole number of pixels high): as big as fits, at most 16
        int a = 16;
        while (a > 2 && ((uMax - uMin + 2) * a > VIEW_W - 8 || (vMax - vMin + 2) * a / 2 + (yMax - yMin + 1) * a > VIEW_H - 8)) a -= 2;
        int h = a / 2;
        int width = (uMax - uMin + 2) * a, height = (vMax - vMin + 2) * h + (yMax - yMin + 1) * a;
        int ox = vx + (VIEW_W - width) / 2 + a - uMin * a, oy = vy + (VIEW_H - height) / 2 + h + yMax * a - vMin * h;
        for (int[] c : turned) {
            int cx = ox + (c[0] - c[2]) * a, cy = oy + (c[0] + c[2]) * h - c[1] * a, rgb = COLORS[c[3]];
            int top = ARGB.color(0xE0, rgb), left = ARGB.color(0xE0, ARGB.scaleRGB(rgb, 0.7f)), right = ARGB.color(0xE0, ARGB.scaleRGB(rgb, 0.5f));
            for (int i = -a; i < a; i++) {
                int t = Math.round(h * (1 - (Math.abs(i + 0.5f)) / a));
                g.fill(cx + i, cy - t, cx + i + 1, cy + t, top);
                g.fill(cx + i, cy + t, cx + i + 1, cy + t + a, i < 0 ? left : right);
            }
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != InputConstants.MOUSE_BUTTON_LEFT) return super.mouseClicked(event, doubleClick);
        double mx = event.x(), my = event.y();
        int[][] b = buttons();
        for (int i = 0; i < b.length; i++)
            if (mx >= b[i][0] && mx < b[i][2] && my >= b[i][1] && my < b[i][3]) {
                if (i != 1) ClientPacketDistributor.sendToServer(new GantryStartPayload(data.gantry(), i == 2));
                onClose();
                return true;
            }
        int vx = x0() + 8, vy = y0() + HEAD_H + 6;
        if (mx >= vx && mx < vx + VIEW_W && my >= vy && my < vy + VIEW_H) {
            turn = (turn + 1) % 4;
            turn();
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }
}
