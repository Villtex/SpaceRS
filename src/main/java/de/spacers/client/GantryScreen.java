package de.spacers.client;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.mojang.blaze3d.platform.InputConstants;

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
 * ground that stays orange, blocks cut off at the rails red; a click turns it a quarter), the figures and warnings
 * the server worked out, and buttons to start welding or close. Style as {@link ShipHud} (TermKit modern).
 */
public class GantryScreen extends Screen {
    private static final int CARD = 0xFF2A2A2D, HEAD = 0xF019191B, EDGE = 0xFF38383C, TRACK = 0xFF161618;
    private static final int TEXT = 0xFFDDDDE0, MUTED = 0xFF8E8E96, GREEN = 0xFF46C46A;
    private static final int W = 380, H = 214, HEAD_H = 16, VIEW_W = 180, VIEW_H = 160, BTN_W = 80, BTN_H = 18;
    private static final int[] COLORS = {0x59D9FF, 0xFF9A33, 0xFF4033};

    /** Outer blocks relative to the gantry with their kind (index into {@link #COLORS}). */
    private record Cube(int x, int y, int z, int kind) {}

    private final GantryPreviewPayload data;
    private final List<Cube> cubes = new ArrayList<>();
    private int turn;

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

    /** Start and close buttons: x0, y0, x1, y1. */
    private int[][] buttons() {
        int x = x0() + W - 10 - BTN_W, y = y0() + H - 10 - BTN_H;
        return new int[][] {{x - BTN_W - 6, y, x - 6, y + BTN_H}, {x, y, x + BTN_W, y + BTN_H}};
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float partial) {
        super.extractRenderState(g, mx, my, partial);
        int x0 = x0(), y0 = y0();
        g.fill(x0, y0, x0 + W, y0 + H, EDGE);
        g.fill(x0 + 1, y0 + 1, x0 + W - 1, y0 + H - 1, CARD);
        g.fill(x0 + 1, y0 + 1, x0 + W - 1, y0 + HEAD_H, HEAD);
        g.text(font, title, x0 + 8, y0 + 5, TEXT, false);

        int vx = x0 + 8, vy = y0 + HEAD_H + 6;
        g.fill(vx - 1, vy - 1, vx + VIEW_W + 1, vy + VIEW_H + 1, EDGE);
        g.fill(vx, vy, vx + VIEW_W, vy + VIEW_H, TRACK);
        g.enableScissor(vx, vy, vx + VIEW_W, vy + VIEW_H);
        hologram(g, vx, vy);
        for (int y = vy; y < vy + VIEW_H; y += 3) g.fill(vx, y, vx + VIEW_W, y + 1, 0x30000000); // scan lines
        g.disableScissor();
        g.text(font, Component.translatable("gui.spacers.gantry.turn"), vx, vy + VIEW_H + 5, MUTED, false);

        int tx = vx + VIEW_W + 10, ty = vy, tw = x0 + W - 8 - tx;
        for (Component line : data.lines()) ty = g.textWithWordWrap(font, line, tx, ty, tw, TEXT, false) + 3;

        int[][] b = buttons();
        String[] keys = {"gui.spacers.gantry.start", "gui.spacers.gantry.close"};
        for (int i = 0; i < 2; i++) {
            boolean hover = mx >= b[i][0] && mx < b[i][2] && my >= b[i][1] && my < b[i][3];
            int accent = i == 0 ? GREEN : MUTED;
            g.fill(b[i][0], b[i][1], b[i][2], b[i][3], hover ? accent : EDGE);
            g.fill(b[i][0] + 1, b[i][1] + 1, b[i][2] - 1, b[i][3] - 1, hover ? HEAD : TRACK);
            g.centeredText(font, Component.translatable(keys[i]), (b[i][0] + b[i][2]) / 2, b[i][1] + 5, hover ? accent : TEXT);
        }
    }

    /**
     * Draws the cubes in a 2:1 isometric view fitted into the box at {@code vx, vy}: each cube a diamond on top and two
     * shaded sides, built from one-pixel columns, back to front.
     */
    private void hologram(GuiGraphicsExtractor g, int vx, int vy) {
        if (cubes.isEmpty()) return;
        List<int[]> turned = new ArrayList<>(); // x, y, z after turning, kind
        for (Cube c : cubes) {
            int x = c.x, z = c.z;
            for (int i = 0; i < turn; i++) {
                int t = x;
                x = z;
                z = -t;
            }
            turned.add(new int[] {x, c.y, z, c.kind});
        }
        turned.sort(Comparator.comparingInt(c -> c[0] + c[1] + c[2])); // larger x, y, z is nearer the viewer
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
        for (int i = 0; i < 2; i++)
            if (mx >= b[i][0] && mx < b[i][2] && my >= b[i][1] && my < b[i][3]) {
                if (i == 0) ClientPacketDistributor.sendToServer(new GantryStartPayload(data.gantry()));
                onClose();
                return true;
            }
        int vx = x0() + 8, vy = y0() + HEAD_H + 6;
        if (mx >= vx && mx < vx + VIEW_W && my >= vy && my < vy + VIEW_H) {
            turn = (turn + 1) % 4;
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }
}
