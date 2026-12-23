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
 * The fold-out suit panel left of the survival inventory, level with the armour slots: a small helmet in the top left
 * corner of the black player box opens and closes it, the panel holds the {@link SuitSlot}s. A widget draws before the slots, so the panel lies under them.
 */
class SuitPanel extends AbstractButton {
    private static final Identifier SLOT = Identifier.withDefaultNamespace("container/slot");
    /** Panel from the slots' left edge into the inventory's rim, so both look like one piece. */
    private static final int PANEL_X = SuitSlot.X - 5, PANEL_W = 3 - PANEL_X, PANEL_Y = SuitSlot.Y - 5, PANEL_H = SuitSlot.ROWS * 18 + 8;
    /** The button: a half-size helmet with a pixel of margin, in the player box's corner (box from 26,8 in the inventory). */
    private static final int ICON = 10, ICON_X = 26, ICON_Y = 8;
    /** Stays unfolded until folded again, also across closing the inventory. */
    private static boolean open;

    private final InventoryScreen screen;

    SuitPanel(InventoryScreen screen) {
        super(0, 0, ICON, ICON, Component.translatable("gui.spacers.suit_slots"));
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
            for (int row = 0; row < SuitSlot.ROWS; row++)
                g.blitSprite(RenderPipelines.GUI_TEXTURED, SLOT, left + SuitSlot.X - 1, top + SuitSlot.Y + row * 18 - 1, 18, 18);
        }
        setX(left + ICON_X);
        setY(top + ICON_Y);
        if (open || isHovered()) g.fill(getX(), getY(), getX() + ICON, getY() + ICON, isHovered() ? 0x60FFFFFF : 0x30FFFFFF);
        g.pose().pushMatrix();
        g.pose().translate(getX() + 1, getY() + 1);
        g.pose().scale(0.5f);
        g.fakeItem(new ItemStack(Content.SPACE_HELMET.get()), 0, 0);
        g.pose().popMatrix();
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
                JetpackLayer.extract(p, state);
            }
        });
    }

    private static ItemStack over(Player p, EquipmentSlot slot, ItemStack armour) {
        ItemStack suit = SuitSlot.worn(p, slot);
        return suit.isEmpty() ? armour : suit;
    }
}
