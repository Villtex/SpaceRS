package de.spacers.client;

import de.spacers.Content;
import de.spacers.life.SpaceSuitItem;
import de.spacers.life.TankMenu;
import de.spacers.life.TankSlots;
import de.spacers.life.TankMenu.Open;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

/**
 * Oxygen tab of the inventory (like Galacticraft's): the player, the two bottle slots with a gauge each, and the
 * suit's oxygen, above the normal inventory. Tabs above both this screen and the vanilla inventory switch between them.
 */
public class TankScreen extends AbstractContainerScreen<TankMenu> {
    private static final int BG = 0xFF202022, CARD = 0xFF2A2A2D, EDGE = 0xFF38383C, WELL = 0xFF161618, HI = 0xFF4A4A50,
            TEXT = 0xFFDDDDE0, MUTED = 0xFF8E8E96, GREEN = 0xFF46C46A, AMBER = 0xFFE8A33D, RED = 0xFFE05A5A, OXYGEN = 0xFF7BD4FF;
    /** Vanilla inventory face, for the tabs over the vanilla screen. */
    private static final int VANILLA = 0xFFC6C6C6, VANILLA_DARK = 0xFF8B8B8B;

    public TankScreen(TankMenu menu, Inventory inv, Component title) {
        super(menu, inv, title, 176, 166);
    }

    @Override
    protected void init() {
        super.init();
        addRenderableWidget(new Tab(this, 0, false, BG, CARD));
        addRenderableWidget(new Tab(this, 1, true, BG, CARD));
    }

    /** Adds the tabs to the vanilla survival inventory. */
    static void onInit(ScreenEvent.Init.Post e) {
        if (e.getScreen() instanceof InventoryScreen inv) {
            e.addListener(new Tab(inv, 0, true, VANILLA, VANILLA_DARK));
            e.addListener(new Tab(inv, 1, false, VANILLA, VANILLA_DARK));
        }
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor g, int mx, int my, float partial) {
        super.extractBackground(g, mx, my, partial);
        int x = leftPos, y = topPos;
        g.fill(x, y, x + imageWidth, y + imageHeight, EDGE);
        g.fill(x + 1, y + 1, x + imageWidth - 1, y + imageHeight - 1, BG);
        g.fill(x + 1, y + 1, x + imageWidth - 1, y + 2, HI);
        for (Slot s : menu.slots) well(g, x + s.x - 1, y + s.y - 1, 18, 18);
        // the player, as in the vanilla inventory
        well(g, x + 8, y + 16, 54, 54);
        InventoryScreen.extractEntityInInventoryFollowsMouse(g, x + 9, y + 17, x + 61, y + 69, 23, 0.0625f, mx, my, minecraft.player);
        // a gauge under each bottle slot
        for (int i = 0; i < TankSlots.SIZE; i++) {
            int gx = x + TankMenu.TANK_X + i * TankMenu.TANK_GAP, gy = y + TankMenu.TANK_Y + 19;
            ItemStack s = menu.slots.get(i).getItem();
            well(g, gx - 1, gy, 18, 5);
            if (!s.isEmpty())
                g.fill(gx, gy + 1, gx + Mth.ceil(16 * s.getOrDefault(Content.OXYGEN.get(), 0) / (float) SpaceSuitItem.CAPACITY), gy + 4, OXYGEN);
        }
    }

    private static void well(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        g.fill(x, y, x + w, y + h, EDGE);
        g.fill(x + 1, y + 1, x + w, y + h, WELL);
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor g, int mx, int my) {
        g.text(font, title, titleLabelX, titleLabelY, TEXT, false);
        g.text(font, playerInventoryTitle, inventoryLabelX, inventoryLabelY, MUTED, false);
        // the suit and all of it together, under the bottles
        int cx = TankMenu.TANK_X, right = imageWidth - 8;
        Integer suit = minecraft.player.getItemBySlot(EquipmentSlot.CHEST).get(Content.OXYGEN.get());
        int total = suit == null ? 0 : suit;
        for (int i = 0; i < TankSlots.SIZE; i++) total += menu.slots.get(i).getItem().getOrDefault(Content.OXYGEN.get(), 0);
        boolean worn = SpaceSuitItem.isWornFully(minecraft.player);
        line(g, cx, right, 44, "gui.spacers.suit", suit == null ? "–" : time(suit), suit == null ? MUTED : TEXT);
        line(g, cx, right, 54, "gui.spacers.oxygen_total", time(total), total == 0 ? RED : total < 120 ? AMBER : GREEN);
        // sealed or open, as a badge right of the bottles
        Component state = Component.translatable(worn ? "gui.spacers.suit_sealed" : "hud.spacers.suit_open");
        int bx = right - font.width(state) - 4, by = TankMenu.TANK_Y + 4;
        g.fill(bx, by, right, by + 11, worn ? GREEN : AMBER);
        g.text(font, state, bx + 2, by + 2, 0xFF14171D, false);
    }

    private void line(GuiGraphicsExtractor g, int x, int right, int y, String label, String value, int color) {
        g.text(font, Component.translatable(label), x, y, MUTED, false);
        g.text(font, value, right - font.width(value), y, color, false);
    }

    private static String time(int seconds) {
        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    /** A tab above the panel's top right: 0 = inventory, 1 = oxygen. */
    private static class Tab extends AbstractButton {
        private static final int W = 26, H = 22;
        private final AbstractContainerScreen<?> screen;
        private final int index, face, dark;
        private final boolean active;

        Tab(AbstractContainerScreen<?> screen, int index, boolean active, int face, int dark) {
            super(0, 0, W, H, Component.translatable(index == 0 ? "container.inventory" : "gui.spacers.oxygen_tab"));
            this.screen = screen;
            this.index = index;
            this.active = active;
            this.face = face;
            this.dark = dark;
        }

        @Override
        protected void extractContents(GuiGraphicsExtractor g, int mx, int my, float partial) {
            // follow the panel, which moves when the recipe book opens
            setX(screen.getLeftPos() + 176 - (2 - index) * (W + 2) - 2);
            setY(screen.getTopPos() - H + (active ? 3 : 2));
            int x = getX(), y = getY(), bottom = y + H - (active ? 3 : 2);
            g.fill(x, y, x + W, bottom + (active ? 3 : 0), 0xFF000000);
            g.fill(x + 1, y + 1, x + W - 1, bottom + (active ? 3 : 0), active || isHovered() ? face : dark);
            g.fakeItem(new ItemStack(index == 0 ? Items.CRAFTING_TABLE : Content.OXYGEN_TANK.get()), x + 5, y + 4);
        }

        @Override
        public void onPress(InputWithModifiers input) {
            if (active) return;
            Minecraft mc = Minecraft.getInstance();
            if (index == 1) ClientPacketDistributor.sendToServer(new Open());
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
