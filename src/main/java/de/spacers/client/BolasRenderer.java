package de.spacers.client;

import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;

import de.spacers.Content;
import de.spacers.mob.RingMob.Bolas;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;

/** The bolas: turns its two heads as far round their middle as they are ({@link Bolas#turned}), whichever way the body looks. */
@SuppressWarnings({"unchecked", "rawtypes"}) // GeckoLib's mixin makes every render state a GeoRenderState at runtime only
public class BolasRenderer extends LivelyRenderer<Bolas> {
    private static final DataTicket<Float> TURN = DataTickets.create("spacers_bolas_turn", Float.class);

    public BolasRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, Content.BOLAS.get(), null, "spin", false);
    }

    @Override
    protected AABB getBoundingBoxForCulling(Bolas b, float partialTick) {
        return super.getBoundingBoxForCulling(b, partialTick).inflate(1.5);
    }

    @Override
    public void extractRenderState(Bolas b, EntityRenderState state, float partialTick) {
        super.extractRenderState(b, state, partialTick);
        double t = b.turned(partialTick), a = Math.toRadians(180 - Mth.rotLerp(partialTick, b.yBodyRotO, b.yBodyRot)), c = Math.cos(a), s = Math.sin(a);
        double x = Math.cos(t), z = Math.sin(t); // into the model's axes, x mirrored (KiteRenderer)
        ((GeoRenderState) state).addGeckolibData(TURN, (float) Math.atan2(x * s + z * c, -(x * c - z * s)));
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        float turn = ((GeoRenderState) info.renderState()).getOrDefaultGeckolibData(TURN, 0f);
        for (String bone : new String[] {"spin", "coil"}) bones.ifPresent(bone, b -> b.setRotY(b.getRotY() + turn));
    }
}
