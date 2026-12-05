package de.spacers.client;

import java.util.List;

import de.spacers.ship.CelestialBody;
import de.spacers.ship.NavMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

/** Target list of the navigation computer in the flat "modern" terminal look: "no target", then every body in two columns. */
public class NavScreen extends AbstractContainerScreen<NavMenu> {
    private static final int BG = 0xFF202022, HEAD = 0xFF19191B, EDGE = 0xFF38383C, CARD = 0xFF2A2A2D;
    private static final int TEXT = 0xFFDDDDE0, MUTED = 0xFF8E8E96, GREEN = 0xFF46C46A, DARK = 0xFF14171D;
    private static final int COL_W = 112, ROW = 12, HEAD_H = 15, PAD = 5;

    private final List<Identifier> targets;
    /** Rows per column: "no target" and the bodies, split in two. */
    private final int rows;

    public NavScreen(NavMenu menu, Inventory inv, Component title) {
        super(menu, inv, title, 2 * COL_W + 3 * PAD, HEAD_H + 2 * PAD + (NavMenu.targets(inv.player.level()).size() + 2) / 2 * ROW);
        targets = NavMenu.targets(inv.player.level());
        rows = (targets.size() + 2) / 2;
    }

    /** Entry under the mouse: 0 = no target, i + 1 = targets[i]; -1 = none. */
    private int entryAt(double mx, double my) {
        double rx = mx - leftPos - PAD, ry = my - topPos - HEAD_H - PAD;
        if (rx < 0 || ry < 0) return -1;
        int col = (int) (rx / (COL_W + PAD)), row = (int) (ry / ROW);
        if (col > 1 || row >= rows || rx - col * (COL_W + PAD) >= COL_W) return -1;
        int i = col * rows + row;
        return i <= targets.size() ? i : -1;
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor g, int mx, int my, float partial) {
        super.extractBackground(g, mx, my, partial);
        int x = leftPos, y = topPos;
        g.fill(x, y, x + imageWidth, y + imageHeight, EDGE);
        g.fill(x + 1, y + 1, x + imageWidth - 1, y + imageHeight - 1, BG);
        g.fill(x + 1, y + 1, x + imageWidth - 1, y + HEAD_H, HEAD);
        g.fill(x + 1, y + HEAD_H, x + imageWidth - 1, y + HEAD_H + 1, EDGE);
        g.text(font, title, x + PAD, y + 4, MUTED, false);

        Registry<CelestialBody> bodies = minecraft.level.registryAccess().lookupOrThrow(CelestialBody.REGISTRY);
        int hover = entryAt(mx, my), choice = menu.choice();
        for (int i = 0; i <= targets.size(); i++) {
            int ex = x + PAD + i / rows * (COL_W + PAD), ey = y + HEAD_H + PAD + i % rows * ROW;
            boolean chosen = i == choice;
            if (chosen || i == hover) g.fill(ex, ey, ex + COL_W, ey + ROW - 1, chosen ? GREEN : CARD);
            int color = chosen ? DARK : i == 0 ? MUTED : TEXT;
            if (i == 0) {
                g.text(font, Component.translatable("gui.spacers.no_target"), ex + 3, ey + 2, color, false);
                continue;
            }
            Identifier id = targets.get(i - 1);
            CelestialBody b = bodies.getValue(id);
            // moons indented under their planet, with the body's own colour as a dot
            int indent = b.parent().flatMap(bodies::getOptional).map(p -> p.parent().isPresent() ? 8 : 0).orElse(0);
            g.fill(ex + 3 + indent, ey + 3, ex + 8 + indent, ey + 8, 0xFF000000 | b.color());
            g.text(font, Component.translatable("body." + id.getNamespace() + "." + id.getPath()), ex + 11 + indent, ey + 2, color, false);
        }
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor g, int mx, int my) {}

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        int i = entryAt(event.x(), event.y());
        if (i < 0) return super.mouseClicked(event, doubleClick);
        minecraft.gameMode.handleInventoryButtonClick(menu.containerId, i);
        return true;
    }
}
