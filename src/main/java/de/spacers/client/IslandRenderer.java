package de.spacers.client;

import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;

import de.spacers.Content;
import de.spacers.mob.TitanMob.MagicIsland;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.phys.AABB;

/** The magic island: strings its bubbles from the four mouths down to the bottom of the sea, or as short as a string has been pulled in ({@link MagicIsland#length}). */
@SuppressWarnings({"unchecked", "rawtypes"}) // GeckoLib's mixin makes every render state a GeoRenderState at runtime only
public class IslandRenderer extends LivelyRenderer<MagicIsland> {
    private static final DataTicket<float[]> STRINGS = DataTickets.create("spacers_island_strings", float[].class);
    private static final float SCALE = 1.35f;
    /** As in tools/textures.py: bubbles on a string, distance of a mouth from the middle, its lower edge, length of a cord's bone (pixels). */
    private static final int DROPS = 10;
    private static final double RIM = 28, LIP = -5, CORD = 16;

    public IslandRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, Content.MAGIC_ISLAND.get(), null, "raft", true);
        this.withScale(SCALE);
    }

    @Override
    protected AABB getBoundingBoxForCulling(MagicIsland m, float partialTick) {
        return super.getBoundingBoxForCulling(m, partialTick).inflate(1.5, 0.5, 1.5).expandTowards(0, -m.length(0), 0);
    }

    @Override
    public void extractRenderState(MagicIsland m, EntityRenderState state, float partialTick) {
        super.extractRenderState(m, state, partialTick);
        ((GeoRenderState) state).addGeckolibData(STRINGS, new float[] {m.length(0), m.length(1), m.length(2), m.length(3), m.tickCount + partialTick});
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        float[] s = ((GeoRenderState) info.renderState()).getOrDefaultGeckolibData(STRINGS, new float[5]);
        for (int i = 0; i < 4; i++) {
            double a = Math.PI / 4 + i * Math.PI / 2, x0 = RIM * Math.cos(a), z0 = RIM * Math.sin(a), down = Math.max(2, s[i] * 16 / SCALE + LIP), x = x0, y = LIP, z = z0;
            for (int k = 0; k < DROPS; k++) {
                double f = (k + 1.0) / DROPS, sway = 7 * Math.sin(Math.PI * f) * Math.min(1, down / 60);
                double nx = x0 + sway * Math.sin(s[4] * 0.045 - 0.6 * k + i), ny = LIP - down * f, nz = z0 + sway * Math.cos(s[4] * 0.037 - 0.6 * k + 2 * i);
                double dx = x - nx, dy = y - ny, dz = z - nz, d = Math.sqrt(dx * dx + dy * dy + dz * dz);
                bones.ifPresent("drop" + i + "_" + k, b -> b.setTranslation((float) nx, (float) ny, (float) nz));
                bones.ifPresent("cord" + i + "_" + k, b -> b.setTranslation((float) nx, (float) ny, (float) nz)
                        .setRotX((float) Math.asin(dz / d)).setRotZ((float) Math.atan2(dx, dy)).setScale(0.6f, (float) (d / CORD), 0.6f));
                x = nx;
                y = ny;
                z = nz;
            }
        }
    }
}
