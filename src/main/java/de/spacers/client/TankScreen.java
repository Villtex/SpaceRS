package de.spacers.client;

import java.util.function.Consumer;

import de.spacers.Content;
import de.spacers.life.SpaceSuitItem;
import de.spacers.life.SuitSlot;
import de.spacers.life.TankMenu;
import de.spacers.life.TankSlots;
import de.spacers.life.TankMenu.Open;
import de.spacers.mixin.AbstractContainerScreenAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Oxygen tab of the inventory (like Galacticraft's): the player, the two bottle slots with a gauge each, and the
 * suit's oxygen, above the normal inventory. Tabs above both this screen and the vanilla inventory switch between them.
 */
public class TankScreen extends AbstractContainerScreen<TankMenu> {
    // vanilla container colours, so the tab looks like the inventory next to it
    private static final int FACE = 0xFFC6C6C6, LIGHT = 0xFFFFFFFF, SHADE = 0xFF555555, DARK = 0xFF373737, BLACK = 0xFF000000,
            TEXT = 0xFF404040, GREEN = 0xFF2E7D32, AMBER = 0xFFB26A00, RED = 0xFFB3261E, OXYGEN = 0xFF4FA8E0;
    /** First text row under the bottles and their gauges. */
    private static final int ROW_Y = TankMenu.TANK_Y + 27;
    private static final Identifier SLOT = Identifier.withDefaultNamespace("container/slot");

    public TankScreen(TankMenu menu, Inventory inv, Component title) {
        super(menu, inv, title, 176, 166);
    }

    @Override
    protected void init() {
        super.init();
        addRenderableWidget(new Tab(this, 0, false));
        addRenderableWidget(new Tab(this, 1, true));
    }

    /** Adds the tabs and the suit panel to the vanilla survival inventory. */
    static void onInit(Screen screen, Consumer<AbstractWidget> widgets) {
        SuitSlot.shown = false; // until a suit panel draws itself unfolded
        if (screen instanceof InventoryScreen inv) {
            widgets.accept(new Tab(inv, 0, true));
            widgets.accept(new Tab(inv, 1, false));
            widgets.accept(new SuitPanel(inv));
        }
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor g, int mx, int my, float partial) {
        super.extractBackground(g, mx, my, partial);
        int x = leftPos, y = topPos;
        panel(g, x, y, imageWidth, imageHeight);
        for (Slot s : menu.slots) g.blitSprite(RenderPipelines.GUI_TEXTURED, SLOT, x + s.x - 1, y + s.y - 1, 18, 18);
        // the player on black, as in the vanilla inventory
        well(g, x + 7, y + 7, 51, 72, BLACK);
        InventoryScreen.extractEntityInInventoryFollowsMouse(g, x + 8, y + 8, x + 57, y + 78, 30, 0.0625f, mx, my, minecraft.player);
        // a gauge under each bottle slot
        for (int i = 0; i < TankSlots.SIZE; i++) {
            int gx = x + TankMenu.TANK_X + i * TankMenu.TANK_GAP, gy = y + TankMenu.TANK_Y + 19;
            ItemStack s = menu.slots.get(i).getItem();
            well(g, gx - 1, gy, 18, 5, 0xFF8B8B8B);
            if (!s.isEmpty())
                g.fill(gx, gy + 1, gx + Mth.ceil(16 * s.getOrDefault(Content.OXYGEN.get(), 0) / (float) SpaceSuitItem.CAPACITY), gy + 4, OXYGEN);
        }
    }

    /** A vanilla panel: black rim with cut corners, white light top left, grey shade bottom right. */
    static void panel(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        g.fill(x + 2, y, x + w - 3, y + 1, BLACK);
        g.fill(x + 3, y + h - 1, x + w - 2, y + h, BLACK);
        g.fill(x, y + 2, x + 1, y + h - 3, BLACK);
        g.fill(x + w - 1, y + 3, x + w, y + h - 2, BLACK);
        g.fill(x + 1, y + 1, x + w - 1, y + h - 1, FACE);
        g.fill(x + 1, y + 1, x + w - 3, y + 3, LIGHT);
        g.fill(x + 1, y + 1, x + 3, y + h - 3, LIGHT);
        g.fill(x + 3, y + h - 3, x + w - 1, y + h - 1, SHADE);
        g.fill(x + w - 3, y + 3, x + w - 1, y + h - 1, SHADE);
        g.fill(x + 1, y + 1, x + 2, y + 2, BLACK);
        g.fill(x + w - 2, y + h - 2, x + w - 1, y + h - 1, BLACK);
    }

    /** A recessed area like a vanilla slot: dark top and left, white bottom and right. */
    private static void well(GuiGraphicsExtractor g, int x, int y, int w, int h, int inside) {
        g.fill(x, y, x + w, y + h, DARK);
        g.fill(x + 1, y + 1, x + w, y + h, LIGHT);
        g.fill(x + 1, y + 1, x + w - 1, y + h - 1, inside);
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor g, int mx, int my) {
        // everything right of the player, one entry per row so no text runs into a slot
        int cx = TankMenu.TANK_X, right = imageWidth - 8;
        g.text(font, fit(title.getString(), right - cx), cx, titleLabelY, TEXT, false);
        Integer suit = SpaceSuitItem.piece(minecraft.player, EquipmentSlot.CHEST).get(Content.OXYGEN.get());
        int total = suit == null ? 0 : suit;
        for (int i = 0; i < TankSlots.SIZE; i++) total += menu.slots.get(i).getItem().getOrDefault(Content.OXYGEN.get(), 0);
        line(g, cx, right, ROW_Y, "gui.spacers.suit", suit == null ? "–" : time(suit), TEXT);
        line(g, cx, right, ROW_Y + 11, "gui.spacers.oxygen_total", time(total), total == 0 ? RED : total < 120 ? AMBER : GREEN);
        boolean worn = SpaceSuitItem.isWornFully(minecraft.player);
        String state = Component.translatable(worn ? "gui.spacers.suit_sealed" : "gui.spacers.suit_open").getString();
        g.text(font, fit(state, right - cx), cx, ROW_Y + 22, worn ? GREEN : AMBER, false);
    }

    /** Label left, value right; a label too long for the space left is cut off. */
    private void line(GuiGraphicsExtractor g, int x, int right, int y, String label, String value, int color) {
        g.text(font, fit(Component.translatable(label).getString(), right - x - font.width(value) - 4), x, y, TEXT, false);
        g.text(font, value, right - font.width(value), y, color, false);
    }

    private String fit(String text, int width) {
        return font.width(text) <= width ? text : font.plainSubstrByWidth(text, width - font.width("…")) + "…";
    }

    private static String time(int seconds) {
        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    /** A tab above the panel's top left, with the creative inventory's tab sprites: 0 = inventory, 1 = oxygen. */
    private static class Tab extends AbstractButton {
        private final AbstractContainerScreen<?> screen;
        private final int index;
        private final boolean active;

        Tab(AbstractContainerScreen<?> screen, int index, boolean active) {
            super(0, 0, 26, 28, Component.translatable(index == 0 ? "container.inventory" : "gui.spacers.oxygen_tab"));
            this.screen = screen;
            this.index = index;
            this.active = active;
        }

        @Override
        protected void extractContents(GuiGraphicsExtractor g, int mx, int my, float partial) {
            // follow the panel, which moves when the recipe book opens
            setX(((AbstractContainerScreenAccessor) screen).spacers$left() + index * 27);
            setY(((AbstractContainerScreenAccessor) screen).spacers$top() - 28);
            Identifier sprite = Identifier.withDefaultNamespace("container/creative_inventory/tab_top_"
                    + (active ? "selected_" : "unselected_") + (index + 1));
            // the selected tab runs into the panel; the other ends at its edge, as if behind it
            if (active) g.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, getX(), getY(), 26, 32);
            else g.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, 26, 32, 0, 0, getX(), getY(), 26, 28);
            g.fakeItem(new ItemStack(index == 0 ? Items.CRAFTING_TABLE : Content.OXYGEN_TANK.get()), getX() + 5, getY() + 9);
        }

        @Override
        public void onPress(InputWithModifiers input) {
            if (active) return;
            Minecraft mc = Minecraft.getInstance();
            if (index == 1) SpaceRSClient.send(new Open());
            else {
                mc.player.closeContainer();
                mc.gui.setScreen(new InventoryScreen(mc.player));
            }
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput out) {
            defaultButtonNarrationText(out);
        }
    }
}
