package de.spacers.client;

import de.spacers.Content;
import de.spacers.life.SuitSlot;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.renderstate.AvatarRenderStateModifier;
import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;

/**
 * The fold-out suit panel left of the survival inventory, level with the armour slots: a tab with a helmet opens and
 * closes it, the panel holds the four {@link SuitSlot}s. A widget draws before the slots, so the panel lies under them.
 */
class SuitPanel extends AbstractButton {
    private static final Identifier SLOT = Identifier.withDefaultNamespace("container/slot");
    /** Panel from the slots' left edge into the inventory's rim, so both look like one piece. */
    private static final int PANEL_X = SuitSlot.X - 5, PANEL_W = 3 - PANEL_X, PANEL_Y = SuitSlot.Y - 5, PANEL_H = 4 * 18 + 8;
    private static final int TAB = 24;
    /** Stays unfolded until folded again, also across closing the inventory. */
    private static boolean open;

    private final InventoryScreen screen;

    SuitPanel(InventoryScreen screen) {
        super(0, 0, TAB, TAB, Component.translatable("gui.spacers.suit_slots"));
        this.screen = screen;
        setTooltip(Tooltip.create(getMessage()));
    }

    @Override
    protected void extractContents(GuiGraphicsExtractor g, int mx, int my, float partial) {
        // the recipe book takes the room left of the inventory and pushes it right: fold away meanwhile
        boolean room = screen.getLeftPos() == (screen.width - 176) / 2;
        SuitSlot.shown = open && room;
        active = room;
        if (!room) return;
        int left = screen.getLeftPos(), top = screen.getTopPos();
        if (open) {
            TankScreen.panel(g, left + PANEL_X, top + PANEL_Y, PANEL_W, PANEL_H);
            for (int row = 0; row < SuitSlot.ORDER.length; row++)
                g.blitSprite(RenderPipelines.GUI_TEXTURED, SLOT, left + SuitSlot.X - 1, top + SuitSlot.Y + row * 18 - 1, 18, 18);
        }
        // the tab sits on the outer edge: of the inventory when folded, of the panel when open
        setX(left + (open ? PANEL_X : 0) - TAB + 3);
        setY(top + PANEL_Y);
        TankScreen.panel(g, getX(), getY(), TAB, TAB);
        g.fakeItem(new ItemStack(Content.SPACE_HELMET.get()), getX() + 4, getY() + 4);
    }

    @Override
    public void onPress(InputWithModifiers input) {
        open = !open;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput out) {
        defaultButtonNarrationText(out);
    }

    /** Players are drawn with the suit in place of the armour under it (GeckoLib's side: {@code GeoArmorRendererMixin}). */
    static void register(RegisterRenderStateModifiersEvent e) {
        e.registerAvatarEntityModifier(new AvatarRenderStateModifier() {
            @Override
            public <T extends Avatar & ClientAvatarEntity> void accept(T avatar, AvatarRenderState state) {
                if (!(avatar instanceof Player p)) return;
                state.headEquipment = over(p, SuitSlot.ORDER[0], state.headEquipment);
                state.chestEquipment = over(p, SuitSlot.ORDER[1], state.chestEquipment);
                state.legsEquipment = over(p, SuitSlot.ORDER[2], state.legsEquipment);
                state.feetEquipment = over(p, SuitSlot.ORDER[3], state.feetEquipment);
            }
        });
    }

    private static ItemStack over(Player p, EquipmentSlot slot, ItemStack armour) {
        ItemStack suit = SuitSlot.worn(p, slot);
        return suit.isEmpty() ? armour : suit;
    }
}
