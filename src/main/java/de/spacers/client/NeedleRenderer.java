package de.spacers.client;

import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;

import de.spacers.Content;
import de.spacers.mob.IoMob.NeedleWalker;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Renderer of the needle walker: the needle that stabs goes where the server has it ({@link NeedleWalker#thrust}), and the sinews stretch
 * from the core's knot to wherever the needles' tops are. Standing still its glow is out.
 */
@SuppressWarnings({"unchecked", "rawtypes"}) // GeckoLib's mixin makes every render state a GeoRenderState at runtime only
public class NeedleRenderer extends LivelyRenderer<NeedleWalker> {
    private static final DataTicket<Vec3> THRUST = DataTickets.create("spacers_needle_thrust", Vec3.class);
    private static final DataTicket<Integer> NEEDLE = DataTickets.create("spacers_needle", Integer.class);
    /** As in tools/textures.py: height of the knot, how each needle leans (degrees about x and z). */
    private static final double KNOT = 91;
    private static final double[][] LEAN = {{-4.5, 1.5}, {3.5, -4}, {1.5, 5.5}};

    public NeedleRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, Content.NEEDLE_WALKER.get(), null, "core", false, w -> w.state() == NeedleWalker.STILL ? "_dim" : "");
    }

    /** Toppled it lies far outside its box. */
    @Override
    protected AABB getBoundingBoxForCulling(NeedleWalker w, float partialTick) {
        return super.getBoundingBoxForCulling(w, partialTick).inflate(5, 1, 5);
    }

    @Override
    public void extractRenderState(NeedleWalker w, EntityRenderState state, float partialTick) {
        super.extractRenderState(w, state, partialTick);
        float yaw = Mth.rotLerp(partialTick, w.yBodyRotO, w.yBodyRot);
        Vec3 t = w.thrust(partialTick, yaw).scale(16);
        double a = Math.toRadians(180 - yaw), c = Math.cos(a), s = Math.sin(a); // into the model's axes, x mirrored (VentKraken.toWorld)
        ((GeoRenderState) state).addGeckolibData(THRUST, new Vec3(-(t.x * c - t.z * s), t.y, t.x * s + t.z * c));
        ((GeoRenderState) state).addGeckolibData(NEEDLE, w.needle());
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        GeoRenderState state = (GeoRenderState) (Object) info.renderState();
        Vec3 t = state.getOrDefaultGeckolibData(THRUST, Vec3.ZERO);
        if (t != Vec3.ZERO) bones.ifPresent("leg" + state.getOrDefaultGeckolibData(NEEDLE, 0),
                b -> b.setTranslation(b.getTranslateX() + (float) t.x, b.getTranslateY() + (float) t.y, b.getTranslateZ() + (float) t.z));
        for (int i = 0; i < 3; i++) {
            int n = i;
            bones.ifPresent("leg" + n, leg -> bones.ifPresent("sinew" + n, sinew -> {
                double[] at = top(n, leg.getTranslateX(), leg.getTranslateZ(), -leg.getRotX()), rest = top(n, 0, 0, 0);
                sinew.setRotY(sinew.getRotY() + (float) (Math.atan2(at[0], -at[1]) - Math.atan2(rest[0], -rest[1])))
                        .setScaleZ(sinew.getScaleZ() * (float) (Math.hypot(at[0], at[1]) / Math.hypot(rest[0], rest[1])));
            }));
        }
    }

    /** Where needle n crosses the height of the knot, x and z from the middle (pixels), moved by dx, dz and tilted by tip (radians about x). */
    private static double[] top(int n, double dx, double dz, double tip) {
        return new double[] {NeedleWalker.footX(n) + dx + KNOT * Math.sin(Math.toRadians(LEAN[n][1])), NeedleWalker.footZ(n) + dz - KNOT * Math.sin(Math.toRadians(LEAN[n][0]) + tip)};
    }
}
