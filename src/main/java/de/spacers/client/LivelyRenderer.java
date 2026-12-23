package de.spacers.client;

import com.geckolib.animatable.GeoAnimatable;
import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.model.DefaultedEntityGeoModel;
import com.geckolib.renderer.GeoEntityRenderer;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;
import com.geckolib.renderer.layer.GeoRenderLayer;
import com.geckolib.renderer.layer.builtin.AutoGlowingGeoLayer;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;

import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * Renderer of the Mars creatures (docs/planeten/mars-kreaturen.md, decision 5): the head turns to what the mob looks at,
 * an attack rears back and then snaps forward, a hit squashes the body for a moment; glowing pixels from the glow mask.
 * These add to whatever the keyframe animation does to the same bones. A variant picks a texture by the mob's state
 * ({@code <id><suffix>.png}, the glow layer finds its own {@code _glowmask}).
 */
@SuppressWarnings({"unchecked", "rawtypes"}) // GeckoLib's mixin makes every render state a GeoRenderState at runtime only
public class LivelyRenderer<T extends LivingEntity & GeoAnimatable> extends GeoEntityRenderer<T, EntityRenderState> {
    private static final DataTicket<Float> SWING = DataTickets.create("spacers_swing", Float.class);
    private static final DataTicket<Float> HURT = DataTickets.create("spacers_hurt", Float.class);
    private static final DataTicket<Float> ROLL = DataTickets.create("spacers_roll", Float.class);
    private static final DataTicket<String> VARIANT = DataTickets.create("spacers_variant", String.class);
    private final String head, root;
    private final boolean translucent;
    private final Function<T, String> variant;
    private String pitched, rolled;
    private BiFunction<T, Float, Float> roll;

    /** head: bone that follows the look (null: none); root: bone that lunges and flinches. */
    public LivelyRenderer(EntityRendererProvider.Context ctx, EntityType<? extends T> type, String head, String root, boolean translucent) {
        this(ctx, type, head, root, translucent, mob -> "");
    }

    /** variant: suffix of the texture for the mob's state, "" for {@code <id>.png} (glow moth, glow burrower, colossus). */
    public LivelyRenderer(EntityRendererProvider.Context ctx, EntityType<? extends T> type, String head, String root, boolean translucent,
            Function<T, String> variant) {
        super(ctx, new DefaultedEntityGeoModel<T>(EntityType.getKey(type)) {
            @Override
            public Identifier getTextureResource(GeoRenderState state) {
                Identifier base = super.getTextureResource(state);
                String suffix = state.getOrDefaultGeckolibData(VARIANT, "");
                return suffix.isEmpty() ? base : base.withPath(p -> p.replace(".png", suffix + ".png"));
            }
        });
        this.head = head;
        this.root = root;
        this.translucent = translucent;
        this.variant = variant;
        withRenderLayer((GeoRenderLayer) new AutoGlowingGeoLayer(this));
    }

    /** A bone that tips by the mob's whole pitch (swimmers that lie along their way). */
    public LivelyRenderer<T> pitching(String bone) {
        this.pitched = bone;
        return this;
    }

    /** A bone that turns about its axle by the angle the mob gives (entity, partial tick; radians, forwards). */
    public LivelyRenderer<T> rolling(String bone, BiFunction<T, Float, Float> angle) {
        this.rolled = bone;
        this.roll = angle;
        return this;
    }

    @Override
    public RenderType getRenderType(EntityRenderState state, Identifier texture) {
        return translucent ? RenderTypes.entityTranslucent(texture) : super.getRenderType(state, texture);
    }

    @Override
    public void extractRenderState(T entity, EntityRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        ((GeoRenderState) state).addGeckolibData(SWING, entity.getSwingAnimation(partialTick));
        ((GeoRenderState) state).addGeckolibData(HURT, Math.max(0, entity.hurtTime - partialTick) / 10f);
        ((GeoRenderState) state).addGeckolibData(VARIANT, variant.apply(entity));
        if (roll != null) ((GeoRenderState) state).addGeckolibData(ROLL, roll.apply(entity, partialTick));
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        Object state = info.renderState();
        float swing = ((GeoRenderState) state).getOrDefaultGeckolibData(SWING, 0f);
        float hurt = ((GeoRenderState) state).getOrDefaultGeckolibData(HURT, 0f);
        // anticipation: rear back over the first third of the swing, snap past rest, settle
        float lunge = swing <= 0 ? 0 : swing < 0.35f ? -swing / 0.35f : swing < 0.55f ? -1 + 2.4f * (swing - 0.35f) / 0.2f : 1.4f * (1 - swing) / 0.45f;
        if (head != null && state instanceof LivingEntityRenderState living) {
            bones.ifPresent(head, b -> b.setRotY(b.getRotY() + Mth.clamp(Mth.wrapDegrees(living.yRot), -60, 60) * Mth.DEG_TO_RAD)
                    .setRotX(b.getRotX() - (Mth.clamp(living.xRot, -40, 40) + 20 * lunge) * Mth.DEG_TO_RAD)); // GeckoLib: +x tips the nose up
        }
        if (pitched != null && state instanceof LivingEntityRenderState living) bones.ifPresent(pitched, b -> b.setRotX(b.getRotX() - living.xRot * Mth.DEG_TO_RAD));
        if (rolled != null) bones.ifPresent(rolled, b -> b.setRotX(b.getRotX() - ((GeoRenderState) state).getOrDefaultGeckolibData(ROLL, 0f)));
        bones.ifPresent(root, b -> b.setTranslateZ(b.getTranslateZ() - 1.5f * lunge)
                .setRotX(b.getRotX() + 12 * hurt * Mth.DEG_TO_RAD)
                .setScale(b.getScaleX() * (1 + 0.08f * hurt), b.getScaleY() * (1 - 0.15f * hurt), b.getScaleZ() * (1 + 0.08f * hurt)));
    }
}
