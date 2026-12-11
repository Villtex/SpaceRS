package de.spacers.client;

import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;

import de.spacers.Content;
import de.spacers.mob.VenusMob;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/** The lava slinger (mob/VenusMob.Slinger): the tongue bone (4 px long) stretches to whatever it holds. */
public class SlingerRenderer extends LivelyRenderer<VenusMob.Slinger> {
    private static final DataTicket<Float> TONGUE = DataTickets.create("spacers_tongue", Float.class);
    /** Length of the tongue cube in the model, pixels; where the mouth sits in front of the entity's origin, blocks. */
    private static final float TONGUE_PX = 4, MOUTH_FORWARD = 0.7f, MOUTH_UP = 0.25f;

    public SlingerRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, Content.LAVA_SLINGER.get(), "head", "body", false);
    }

    @Override
    public void extractRenderState(VenusMob.Slinger entity, EntityRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        Entity held = entity.held();
        float length = 0;
        if (held != null) {
            Vec3 mouth = entity.getPosition(partialTick).add(Vec3.directionFromRotation(0, entity.getPreciseBodyRotation(partialTick)).scale(MOUTH_FORWARD))
                    .add(0, MOUTH_UP, 0);
            length = (float) held.getPosition(partialTick).add(0, held.getBbHeight() * 0.5, 0).distanceTo(mouth);
        }
        ((GeoRenderState) state).addGeckolibData(TONGUE, length);
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        float length = ((GeoRenderState) info.renderState()).getOrDefaultGeckolibData(TONGUE, 0f);
        bones.ifPresent("tongue", b -> b.setScale(1, 1, length <= 0 ? 0.001f : length * 16 / TONGUE_PX));
    }
}
