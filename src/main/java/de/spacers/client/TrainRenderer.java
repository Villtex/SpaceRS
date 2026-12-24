package de.spacers.client;

import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;

import de.spacers.Content;
import de.spacers.mob.TitanMob.SparkTrain;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** The spark train: puts each arch where it runs ({@link SparkTrain#arch}), along its way, rising and sinking in turn; those it has lost are not drawn. */
@SuppressWarnings({"unchecked", "rawtypes"}) // GeckoLib's mixin makes every render state a GeoRenderState at runtime only
public class TrainRenderer extends LivelyRenderer<SparkTrain> {
    /** Per arch its place in the model and the turn about y; then the time. */
    private static final DataTicket<float[]> ARCHES = DataTickets.create("spacers_train_arches", float[].class);

    public TrainRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, Content.SPARK_TRAIN.get(), null, "head", false);
    }

    @Override
    protected AABB getBoundingBoxForCulling(SparkTrain t, float partialTick) {
        return super.getBoundingBoxForCulling(t, partialTick).inflate(10, 2, 10);
    }

    @Override
    public void extractRenderState(SparkTrain t, EntityRenderState state, float partialTick) {
        super.extractRenderState(t, state, partialTick);
        int n = t.arches();
        float[] all = new float[4 * n + 1];
        double a = Math.toRadians(180 - Mth.rotLerp(partialTick, t.yBodyRotO, t.yBodyRot)), c = Math.cos(a), s = Math.sin(a);
        Vec3 first = t.arch(0, partialTick), before = first.add(Vec3.directionFromRotation(0, t.getYRot()));
        for (int i = 0; i < n; i++) {
            Vec3 at = t.arch(i, partialTick), off = at.subtract(first).scale(16), to = before.subtract(at);
            all[4 * i] = (float) -(off.x * c - off.z * s); // into the model's axes, x mirrored (KiteRenderer)
            all[4 * i + 1] = (float) off.y;
            all[4 * i + 2] = (float) (off.x * s + off.z * c);
            all[4 * i + 3] = (float) (Math.atan2(to.x * s + to.z * c, -(to.x * c - to.z * s)) + Math.PI / 2); // it was drawn looking to -z
            before = at;
        }
        all[4 * n] = t.tickCount + partialTick;
        ((GeoRenderState) state).addGeckolibData(ARCHES, all);
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        float[] all = ((GeoRenderState) info.renderState()).getOrDefaultGeckolibData(ARCHES, new float[1]);
        int n = all.length / 4;
        float time = all[4 * n];
        for (int i = 0; i < SparkTrain.MOST; i++) {
            int k = 4 * i;
            if (i >= n) bones.ifPresent("h" + i, b -> b.setScale(0.001f, 0.001f, 0.001f));
            else bones.ifPresent("h" + i, b -> b.setTranslation(all[k], all[k + 1] - 2 + 2.6f * Mth.sin(0.22f * time - k * 0.3f), all[k + 2]).setRotY(all[k + 3]));
        }
    }
}
