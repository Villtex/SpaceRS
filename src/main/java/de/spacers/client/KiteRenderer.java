package de.spacers.client;

import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;

import de.spacers.Content;
import de.spacers.mob.GanymedeMob.LightKite;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** The light kite: puts the sail where the wind has it ({@link LightKite#sail}) and stretches the thread to it. */
@SuppressWarnings({"unchecked", "rawtypes"}) // GeckoLib's mixin makes every render state a GeoRenderState at runtime only
public class KiteRenderer extends LivelyRenderer<LightKite> {
    private static final DataTicket<Vec3> SAIL = DataTickets.create("spacers_kite_sail", Vec3.class);
    /** As in tools/textures.py: where the thread begins and how long its bone is (pixels). */
    private static final Vec3 REEL = new Vec3(0, 16, 1);
    private static final float THREAD = 16;

    public KiteRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, Content.LIGHT_KITE.get(), null, "stone", false);
    }

    @Override
    protected AABB getBoundingBoxForCulling(LightKite kite, float partialTick) {
        return super.getBoundingBoxForCulling(kite, partialTick).inflate(9, 0, 9).expandTowards(0, LightKite.HIGH + 4, 0);
    }

    @Override
    public void extractRenderState(LightKite kite, EntityRenderState state, float partialTick) {
        super.extractRenderState(kite, state, partialTick);
        Vec3 t = kite.sail(partialTick).scale(16);
        double a = Math.toRadians(180 - Mth.rotLerp(partialTick, kite.yBodyRotO, kite.yBodyRot)), c = Math.cos(a), s = Math.sin(a); // into the model's axes, x mirrored (VentKraken.toWorld)
        ((GeoRenderState) state).addGeckolibData(SAIL, new Vec3(-(t.x * c - t.z * s), t.y, t.x * s + t.z * c));
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        Vec3 sail = ((GeoRenderState) info.renderState()).getOrDefaultGeckolibData(SAIL, new Vec3(0, 300, 0)), way = sail.subtract(REEL), dir = way.normalize();
        // its face down to whoever stands at the stone, its tail down the wind
        bones.ifPresent("sail", b -> b.setTranslation((float) sail.x, (float) sail.y, (float) sail.z).setRotX(b.getRotX() - 1.05f).setRotY(b.getRotY() + (float) Math.atan2(-sail.x, sail.z)));
        bones.ifPresent("string", b -> b.setRotX((float) Math.asin(dir.z)).setRotZ((float) Math.atan2(dir.x, dir.y)).setScale(0.5f, (float) (way.length() - 6) / THREAD, 0.5f));
    }
}
