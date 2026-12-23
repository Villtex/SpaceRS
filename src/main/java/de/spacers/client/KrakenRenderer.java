package de.spacers.client;

import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;

import de.spacers.Content;
import de.spacers.mob.KrakenArm;
import de.spacers.mob.VentKraken;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;

/**
 * Renderer of the vent kraken, drawn 4 times its model size: its arms are not animated but posed so that each tool is where the server has it
 * ({@link KrakenArm}); an arm hacked off ends after three pieces.
 */
@SuppressWarnings({"unchecked", "rawtypes"}) // GeckoLib's mixin makes every render state a GeoRenderState at runtime only
public class KrakenRenderer extends LivelyRenderer<VentKraken> {
    private static final DataTicket<KrakenArm.Pose[]> ARMS = DataTickets.create("spacers_kraken_arms", KrakenArm.Pose[].class);
    private static final DataTicket<Integer> OFF = DataTickets.create("spacers_kraken_off", Integer.class);
    /** Pieces left of an arm hacked off. */
    private static final int STUMP = 3;

    public KrakenRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, Content.VENT_KRAKEN.get(), null, "body", false);
        withScale(4f);
    }

    @Override
    protected AABB getBoundingBoxForCulling(VentKraken k, float partialTick) {
        return super.getBoundingBoxForCulling(k, partialTick).inflate(18, 12, 18);
    }

    @Override
    public void extractRenderState(VentKraken k, EntityRenderState state, float partialTick) {
        super.extractRenderState(k, state, partialTick);
        KrakenArm.Pose[] arms = new KrakenArm.Pose[KrakenArm.ARMS];
        int off = 0;
        for (int i = 0; i < KrakenArm.ARMS; i++) {
            arms[i] = k.pose(i, Mth.rotLerp(partialTick, k.yBodyRotO, k.yBodyRot), partialTick);
            if (k.isOff(i)) off |= 1 << i;
        }
        ((GeoRenderState) state).addGeckolibData(ARMS, arms);
        ((GeoRenderState) state).addGeckolibData(OFF, off);
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        GeoRenderState state = (GeoRenderState) (Object) info.renderState();
        KrakenArm.Pose[] arms = state.getOrDefaultGeckolibData(ARMS, (KrakenArm.Pose[]) null);
        if (arms == null) return;
        int off = state.getOrDefaultGeckolibData(OFF, 0);
        for (int i = 0; i < KrakenArm.ARMS; i++) {
            KrakenArm.Pose p = arms[i];
            bones.ifPresent("aim" + i, b -> b.setRotX((float) p.pitch()).setRotY((float) p.yaw()));
            for (int j = 0; j < KrakenArm.PIECES; j++) {
                float bend = (float) p.bend()[j], roll = j == 0 ? (float) p.roll() : 0;
                bones.ifPresent("a" + i + "_" + j, b -> b.setRotX(bend).setRotZ(roll));
            }
            bones.ifPresent("end" + i, b -> b.setRotZ((float) -p.roll())); // the tool lies level
            if ((off >> i & 1) != 0) bones.ifPresent("a" + i + "_" + STUMP, b -> b.setScale(0.001f, 0.001f, 0.001f));
        }
    }
}
