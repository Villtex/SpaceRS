package de.spacers.client;

import com.mojang.blaze3d.vertex.PoseStack;

import de.spacers.SpaceRS;
import de.spacers.life.TankSlots;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/** The jetpack on the player's back: its item model, hung from the body so it bends along when sneaking. */
class JetpackLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private static final ContextKey<ItemStackRenderState> PACK = new ContextKey<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "jetpack"));

    JetpackLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) {
        super(parent);
    }

    static void extract(Player p, AvatarRenderState state) {
        ItemStack pack = TankSlots.of(p).getItem(TankSlots.BACK);
        if (pack.isEmpty()) return;
        ItemStackRenderState model = new ItemStackRenderState();
        Minecraft.getInstance().getItemModelResolver().updateForLiving(model, pack, ItemDisplayContext.NONE, p);
        state.setRenderData(PACK, model);
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector out, int light, AvatarRenderState state, float yRot, float xRot) {
        ItemStackRenderState model = state.getRenderData(PACK);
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
