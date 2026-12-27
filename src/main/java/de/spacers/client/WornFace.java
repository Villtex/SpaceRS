package de.spacers.client;

import java.util.List;

import com.geckolib.renderer.base.GeoRenderer;
import com.geckolib.renderer.layer.builtin.BlockAndItemGeoLayer;

import de.spacers.mob.TritonMob;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ResolvableProfile;

/** The face the Ilomba wears: the head of the player it has seen, on its bone {@code face}. */
@SuppressWarnings({"unchecked", "rawtypes"}) // as in LivelyRenderer
final class WornFace extends BlockAndItemGeoLayer {
    WornFace(EntityRendererProvider.Context ctx, GeoRenderer renderer) {
        super(ctx, renderer);
    }

    @Override
    public void addRenderData(com.geckolib.animatable.GeoAnimatable snake, Object related, com.geckolib.renderer.base.GeoRenderState state, float partialTick) {
        state.addGeckolibData(CONTENTS, this.getRelevantBones(snake, related, state, partialTick)); // an empty list too: the state is used again
    }

    @Override
    protected List<RenderData> getRelevantBones(com.geckolib.animatable.GeoAnimatable snake, Object related, com.geckolib.renderer.base.GeoRenderState state, float partialTick) {
        Player p = ((TritonMob.Ilomba) snake).face();
        if (p == null) return List.of();
        ItemStack head = new ItemStack(Items.PLAYER_HEAD);
        head.set(DataComponents.PROFILE, ResolvableProfile.createResolved(p.getGameProfile()));
        ItemStackRenderState item = new ItemStackRenderState();
        this.itemModelResolver.updateForLiving(item, head, ItemDisplayContext.HEAD, (TritonMob.Ilomba) snake);
        return List.of(RenderData.item("face", ItemDisplayContext.HEAD, item));
    }
}
