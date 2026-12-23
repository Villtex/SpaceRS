package de.spacers.client;

import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.constant.DataTickets;
import com.geckolib.renderer.GeoEntityRenderer;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;

import de.spacers.Content;
import de.spacers.world.ListeningPostLayout;
import de.spacers.world.WinchCage;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.phys.AABB;

/** The listening post's cage; its rope (a bone 16 px long) stretches up to the crane's beam. */
@SuppressWarnings({"unchecked", "rawtypes"}) // GeckoLib's mixin makes every render state a GeoRenderState at runtime only
public class WinchCageRenderer extends GeoEntityRenderer<WinchCage, EntityRenderState> {
    private static final DataTicket<Float> ROPE = DataTickets.create("spacers_rope", Float.class);

    public WinchCageRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, Content.WINCH_CAGE.get());
    }

    @Override
    protected AABB getBoundingBoxForCulling(WinchCage cage, float partialTick) {
        return super.getBoundingBoxForCulling(cage, partialTick).setMaxY(cage.deck() + ListeningPostLayout.BEAM);
    }

    @Override
    public void extractRenderState(WinchCage cage, EntityRenderState state, float partialTick) {
        super.extractRenderState(cage, state, partialTick);
        ((GeoRenderState) state).addGeckolibData(ROPE, (float) (cage.deck() + ListeningPostLayout.BEAM - cage.getPosition(partialTick).y - WinchCage.HEIGHT));
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        float length = ((GeoRenderState) info.renderState()).getOrDefaultGeckolibData(ROPE, 1f);
        bones.ifPresent("rope", b -> b.setScaleY(length));
    }
}
