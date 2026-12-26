package de.spacers.client;

import org.joml.Quaternionf;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.model.DefaultedEntityGeoModel;
import com.geckolib.renderer.GeoEntityRenderer;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;
import com.geckolib.renderer.layer.GeoRenderLayer;
import com.geckolib.renderer.layer.builtin.AutoGlowingGeoLayer;
import com.mojang.blaze3d.vertex.PoseStack;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.mob.SeaGod;
import de.spacers.mob.SeaSteed;
import de.spacers.mob.SeaTrident;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** The god of the sea, drawn four times his model size: trunk and head turn after whoever he looks at; without his trident or his crown he is drawn without them. */
@SuppressWarnings({"unchecked", "rawtypes"}) // GeckoLib's mixin makes every render state a GeoRenderState at runtime only
public class SeaGodRenderer extends LivelyRenderer<SeaGod> {
    private static final DataTicket<Boolean> ARMED = DataTickets.create("spacers_sea_god_armed", Boolean.class), CROWNED = DataTickets.create("spacers_sea_god_crowned", Boolean.class);
    private static final float SCALE = 4;

    public SeaGodRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, Content.SEA_GOD.get(), null, "", false, SeaGod::light);
        withScale(SCALE);
    }

    @Override
    protected AABB getBoundingBoxForCulling(SeaGod god, float partialTick) {
        return super.getBoundingBoxForCulling(god, partialTick).inflate(16, 10, 16);
    }

    /** Awake he is seen in the dark too: what moves in this sea gives light. */
    @Override
    protected int getBlockLightLevel(SeaGod god, BlockPos pos) {
        return Math.max(super.getBlockLightLevel(god, pos), god.act() == SeaGod.Act.SLEEP ? 0 : 12);
    }

    @Override
    public void extractRenderState(SeaGod god, EntityRenderState state, float partialTick) {
        super.extractRenderState(god, state, partialTick);
        ((GeoRenderState) state).addGeckolibData(ARMED, god.isArmed());
        ((GeoRenderState) state).addGeckolibData(CROWNED, god.isCrowned());
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        GeoRenderState state = (GeoRenderState) (Object) info.renderState();
        if ((Object) state instanceof LivingEntityRenderState living) {
            float yaw = Mth.clamp(Mth.wrapDegrees(living.yRot), -80, 80) * Mth.DEG_TO_RAD, pitch = Mth.clamp(living.xRot, -45, 45) * Mth.DEG_TO_RAD;
            for (String bone : new String[] {"spine", "chest", "head"}) bones.ifPresent(bone, b -> b.setRotY(b.getRotY() + yaw / 3));
            bones.ifPresent("head", b -> b.setRotX(b.getRotX() - 0.7f * pitch));
        }
        if (!state.getOrDefaultGeckolibData(ARMED, true)) bones.ifPresent("trident", b -> b.setScale(0.001f, 0.001f, 0.001f));
        if (!state.getOrDefaultGeckolibData(CROWNED, true)) bones.ifPresent("crown", b -> b.setScale(0.001f, 0.001f, 0.001f));
    }

    /** What flies out from him, along its way. */
    private abstract static class Hurled<T extends Entity & GeoEntity> extends GeoEntityRenderer<T, EntityRenderState> {
        private static final DataTicket<Vec3> WAY = DataTickets.create("spacers_sea_god_way", Vec3.class);

        Hurled(EntityRendererProvider.Context ctx, String model, String texture) {
            super(ctx, new DefaultedEntityGeoModel<T>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, model)) {
                @Override
                public Identifier getTextureResource(GeoRenderState state) {
                    return super.getTextureResource(state).withPath(p -> p.replace(model, texture));
                }
            });
            withRenderLayer((GeoRenderLayer) new AutoGlowingGeoLayer(this));
        }

        abstract Vec3 way(T entity);

        abstract void pose(PoseStack ps, Vec3 way, float size);

        @Override
        protected AABB getBoundingBoxForCulling(T entity, float partialTick) {
            return super.getBoundingBoxForCulling(entity, partialTick).inflate(SeaTrident.LONG);
        }

        @Override
        public void extractRenderState(T entity, EntityRenderState state, float partialTick) {
            super.extractRenderState(entity, state, partialTick);
            ((GeoRenderState) state).addGeckolibData(WAY, this.way(entity));
        }

        @Override
        public void adjustRenderPose(RenderPassInfo info) {
            this.pose(info.poseStack(), ((GeoRenderState) (Object) info.renderState()).getOrDefaultGeckolibData(WAY, new Vec3(0, -1, 0)), 1);
        }
    }

    /** His trident: its model stands on its butt; in somebody's hand it is small and lies along their look, beside their right shoulder. */
    public static final class Trident extends Hurled<SeaTrident> {
        private static final DataTicket<Float> SIZE = DataTickets.create("spacers_sea_trident_size", Float.class);

        public Trident(EntityRendererProvider.Context ctx) {
            super(ctx, "sea_trident", "sea_trident");
        }

        @Override
        Vec3 way(SeaTrident t) {
            return t.way();
        }

        @Override
        public void extractRenderState(SeaTrident t, EntityRenderState state, float partialTick) {
            super.extractRenderState(t, state, partialTick);
            Player p = t.holder();
            ((GeoRenderState) state).addGeckolibData(SIZE, t.size(partialTick));
            if (p == null) return;
            Vec3 look = p.getViewVector(partialTick), right = look.cross(new Vec3(0, 1, 0)).normalize(), at = p.getEyePosition(partialTick).add(right.scale(0.75)).add(look.scale(1.6)).add(0, -0.45, 0);
            state.x = at.x;
            state.y = at.y;
            state.z = at.z;
        }

        @Override
        public void adjustRenderPose(RenderPassInfo info) {
            this.pose(info.poseStack(), ((GeoRenderState) (Object) info.renderState()).getOrDefaultGeckolibData(Hurled.WAY, new Vec3(0, -1, 0)), ((GeoRenderState) (Object) info.renderState()).getOrDefaultGeckolibData(SIZE, 1f));
        }

        @Override
        void pose(PoseStack ps, Vec3 way, float size) {
            float scale = SCALE * size;
            ps.rotate(new Quaternionf().rotationTo(0, 1, 0, (float) way.x, (float) way.y, (float) way.z));
            ps.scale(scale, scale, scale);
            ps.translate(0, -(SeaTrident.LONG - SeaTrident.TIP) / SCALE, 0);
        }
    }

    /** One of his team: a hippocamp of light. */
    public static final class Steed extends Hurled<SeaSteed> {
        public Steed(EntityRendererProvider.Context ctx) {
            super(ctx, "hippocamp", "sea_steed");
        }

        @Override
        public RenderType getRenderType(EntityRenderState state, Identifier texture) {
            return RenderTypes.entityTranslucent(texture);
        }

        @Override
        Vec3 way(SeaSteed s) {
            return s.way();
        }

        @Override
        void pose(PoseStack ps, Vec3 way, float size) {
            ps.rotate(new Quaternionf().rotationY((float) Math.atan2(-way.x, -way.z)));
            ps.scale(1.4f, 1.4f, 1.4f);
        }
    }
}
