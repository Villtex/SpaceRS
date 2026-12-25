package de.spacers.client;

import org.joml.Quaternionf;
import org.joml.Vector3f;

import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;

import de.spacers.Content;
import de.spacers.mob.Organist;
import de.spacers.mob.OrganistArm;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;

/**
 * Renderer of the organist, drawn 3 times its model size: its arms are not animated but posed so that each hand is where the server has it
 * ({@link OrganistArm}), and its hood turns after its prey however its body turns.
 */
@SuppressWarnings({"unchecked", "rawtypes"}) // GeckoLib's mixin makes every render state a GeoRenderState at runtime only
public class OrganistRenderer extends LivelyRenderer<Organist> {
    private static final DataTicket<OrganistArm.Pose[]> ARMS = DataTickets.create("spacers_organist_arms", OrganistArm.Pose[].class);
    private static final DataTicket<Integer> OFF = DataTickets.create("spacers_organist_off", Integer.class);
    private static final DataTicket<Float> LOOK = DataTickets.create("spacers_organist_look", Float.class);

    public OrganistRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, Content.ORGANIST.get(), null, "cape", false);
        withScale(3f);
    }

    @Override
    protected AABB getBoundingBoxForCulling(Organist o, float partialTick) {
        return super.getBoundingBoxForCulling(o, partialTick).inflate(20, 12, 20);
    }

    @Override
    public void extractRenderState(Organist o, EntityRenderState state, float partialTick) {
        super.extractRenderState(o, state, partialTick);
        OrganistArm.Pose[] arms = new OrganistArm.Pose[OrganistArm.ARMS];
        int off = 0;
        float yaw = Mth.rotLerp(partialTick, o.yBodyRotO, o.yBodyRot);
        for (int i = 0; i < arms.length; i++) {
            arms[i] = o.pose(i, yaw, partialTick);
            if (o.isOff(i)) off |= 1 << i;
        }
        ((GeoRenderState) state).addGeckolibData(ARMS, arms);
        ((GeoRenderState) state).addGeckolibData(OFF, off);
        ((GeoRenderState) state).addGeckolibData(LOOK, Mth.wrapDegrees(Mth.rotLerp(partialTick, o.yHeadRotO, o.yHeadRot) - yaw) * Mth.DEG_TO_RAD);
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        GeoRenderState state = (GeoRenderState) (Object) info.renderState();
        OrganistArm.Pose[] arms = state.getOrDefaultGeckolibData(ARMS, (OrganistArm.Pose[]) null);
        if (arms == null) return;
        float look = state.getOrDefaultGeckolibData(LOOK, 0f);
        bones.ifPresent("neck", b -> b.setRotY(b.getRotY() + look));
        int off = state.getOrDefaultGeckolibData(OFF, 0);
        for (int i = 0; i < arms.length; i++) {
            OrganistArm.Pose p = arms[i];
            boolean gone = (off >> i & 1) != 0;
            bones.ifPresent("aim" + i, b -> {
                b.setRotX((float) p.pitch()).setRotY((float) p.yaw());
                if (gone) b.setScale(0.001f, 0.001f, 0.001f);
            });
            bones.ifPresent("u" + i, b -> b.setRotX((float) p.upper()).setRotZ((float) p.roll()));
            bones.ifPresent("f" + i, b -> b.setRotX((float) p.fore()));
            // whatever the arm does, the hand lies level, palm down
            Vector3f level = new Quaternionf().rotateX((float) -(p.upper() + p.fore())).rotateZ((float) -p.roll()).rotateX((float) -p.pitch()).getEulerAnglesZYX(new Vector3f());
            bones.ifPresent("h" + i, b -> b.setRotX(level.x).setRotY(level.y).setRotZ(level.z));
        }
    }
}
