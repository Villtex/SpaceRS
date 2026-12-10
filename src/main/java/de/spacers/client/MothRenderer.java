package de.spacers.client;

import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.model.DefaultedEntityGeoModel;
import com.geckolib.renderer.base.GeoRenderState;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.mob.PhobosMob;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.Identifier;

/** Glow moth: after giving glowstone dust the veins smoulder, drawn with the {@code glow_moth_dim} texture and glow mask. */
@SuppressWarnings({"unchecked", "rawtypes"})
public class MothRenderer extends LivelyRenderer<PhobosMob.Moth> {
    private static final DataTicket<Boolean> SPENT = DataTickets.create("spacers_spent", Boolean.class);

    public MothRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new DefaultedEntityGeoModel<PhobosMob.Moth>(Content.GLOW_MOTH.get()) {
            @Override
            public Identifier getTextureResource(GeoRenderState state) {
                return state.getOrDefaultGeckolibData(SPENT, false) ? Identifier.fromNamespaceAndPath(SpaceRS.MODID, "textures/entity/glow_moth_dim.png")
                        : super.getTextureResource(state);
            }
        }, "head", "body", false);
    }

    @Override
    public void extractRenderState(PhobosMob.Moth moth, EntityRenderState state, float partialTick) {
        super.extractRenderState(moth, state, partialTick);
        ((GeoRenderState) state).addGeckolibData(SPENT, moth.isSpent());
    }
}
