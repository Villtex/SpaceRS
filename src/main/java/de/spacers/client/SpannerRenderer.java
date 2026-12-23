package de.spacers.client;

import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;

import de.spacers.Content;
import de.spacers.mob.GanymedeMob.RiftSpanner;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.phys.AABB;

/** The rift spanner: lays the strips of its band one after the other along {@link RiftSpanner#curve}, from the knot to the feet in the walls. */
@SuppressWarnings({"unchecked", "rawtypes"}) // GeckoLib's mixin makes every render state a GeoRenderState at runtime only
public class SpannerRenderer extends LivelyRenderer<RiftSpanner> {
    private static final DataTicket<Float> WIDTH = DataTickets.create("spacers_band_width", Float.class), PULL = DataTickets.create("spacers_band_pull", Float.class),
            TIME = DataTickets.create("spacers_band_time", Float.class);
    /** As in tools/textures.py: strips on each side, half width of the knot, length of a strip, depth of a foot's pad, height of the band (pixels). */
    private static final int STRIPS = 6;
    private static final double KNOT = 7, STRIP = 16, PAD = 7;

    public SpannerRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, Content.RIFT_SPANNER.get(), null, "knot", true);
    }

    @Override
    protected AABB getBoundingBoxForCulling(RiftSpanner s, float partialTick) {
        return super.getBoundingBoxForCulling(s, partialTick).inflate(s.width() / 2, 2, s.width() / 2);
    }

    @Override
    public void extractRenderState(RiftSpanner s, EntityRenderState state, float partialTick) {
        super.extractRenderState(s, state, partialTick);
        GeoRenderState geo = (GeoRenderState) state;
        geo.addGeckolibData(WIDTH, s.width());
        geo.addGeckolibData(PULL, (float) s.pull(partialTick));
        geo.addGeckolibData(TIME, s.tickCount + partialTick);
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        GeoRenderState state = (GeoRenderState) info.renderState();
        double width = Math.max(4, state.getOrDefaultGeckolibData(WIDTH, 0f)), pull = state.getOrDefaultGeckolibData(PULL, 0f), time = state.getOrDefaultGeckolibData(TIME, 0f);
        double wall = width * 8 - PAD, step = (wall - KNOT) / STRIPS;
        bones.ifPresent("knot", b -> b.setTranslateY(b.getTranslateY() - (float) (16 * pull)));
        for (int side = -1; side <= 1; side += 2) {
            int s = side;
            for (int i = 0; i < STRIPS; i++) {
                double x = KNOT + i * step, y = height(x, width, pull, time), dy = height(x + step, width, pull, time) - y, at = KNOT + STRIP * i;
                bones.ifPresent((s > 0 ? "r" : "l") + i, b -> b.setTranslation((float) (s * (x - at)), (float) y, 0)
                        .setRotZ((float) (-s * Math.atan2(dy, step))).setScaleX((float) (Math.hypot(step, dy) / STRIP)));
            }
            bones.ifPresent(s > 0 ? "foot_r" : "foot_l", b -> b.setTranslation((float) (s * (wall - KNOT - STRIP * STRIPS)), (float) height(wall, width, pull, time), 0));
        }
    }

    /** Height of the band x pixels from its middle, with a slow ripple that dies out at the knot and the walls. */
    private static double height(double x, double width, double pull, double time) {
        double u = Math.min(1, x / (width * 8));
        return 16 * RiftSpanner.curve(u, width, pull) + 1.1 * Math.sin(time * 0.07 - 7 * u) * Math.sin(Math.PI * u);
    }
}
