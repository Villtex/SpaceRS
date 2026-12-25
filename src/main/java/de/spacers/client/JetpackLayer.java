package de.spacers.client;

import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.base.GeoRenderState;
import com.mojang.blaze3d.vertex.PoseStack;

import de.spacers.life.TankSlots;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/** The jetpack on the player's back: its item model, hung from the body so it bends along when sneaking. */
public class JetpackLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private static final DataTicket<ItemStackRenderState> PACK = DataTickets.create("spacers_jetpack", ItemStackRenderState.class);

    public JetpackLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) {
        super(parent);
    }

    public static void extract(Player p, AvatarRenderState state) {
        ItemStack pack = TankSlots.of(p).getItem(TankSlots.BACK);
        ItemStackRenderState model = null; // the state is used again each frame: clear what it had
        if (!pack.isEmpty()) {
            model = new ItemStackRenderState();
            Minecraft.getInstance().getItemModelResolver().updateForLiving(model, pack, ItemDisplayContext.NONE, p);
        }
        ((GeoRenderState) state).addGeckolibData(PACK, model);
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector out, int light, AvatarRenderState state, float yRot, float xRot) {
        ItemStackRenderState model = ((GeoRenderState) state).getGeckolibData(PACK);
        if (model == null) return;
        pose.pushPose();
        getParentModel().body.translateAndRotate(pose);
        // tools/textures.py jetpack(): the model's 8/16/4 is the neck, its south the player's back; model space hangs upside down
        pose.translate(0, 0.5, 0.25);
        pose.scale(-1, -1, 1);
        model.submit(pose, out, light, OverlayTexture.NO_OVERLAY, state.outlineColor);
        pose.popPose();
    }
}
