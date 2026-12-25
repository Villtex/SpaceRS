package de.spacers.client;

import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.GeoBlockRenderer;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;
import com.geckolib.renderer.layer.GeoRenderLayer;
import com.geckolib.renderer.layer.builtin.AutoGlowingGeoLayer;

import de.spacers.Content;
import de.spacers.oil.GeothermalBlockEntity;
import de.spacers.power.ElectrolyzerBlock;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Formed geothermal generator like the oil rigs, plus its probe: let down until it dips into the lava below, however far that is. */
final class GeothermalRenderer extends GeoBlockRenderer<GeothermalBlockEntity, BlockEntityRenderState> {
    private static final DataTicket<Integer> DEPTH = DataTickets.create("spacers_geothermal_depth", Integer.class);

    @SuppressWarnings({"unchecked", "rawtypes"})
    GeothermalRenderer(BlockEntityRendererProvider.Context ctx) {
        super(ctx, Content.GEOTHERMAL_GENERATOR_BE.get());
        withRenderLayer((GeoRenderLayer) new AutoGlowingGeoLayer(this));
    }

    /** NeoForge culls by this; vanilla draws whatever stands in a visible section, so no {@code @Override}. */
    public AABB getRenderBoundingBox(GeothermalBlockEntity be) {
        return new AABB(be.getBlockPos()).inflate(3, 0, 3).expandTowards(0, 4, 0).expandTowards(0, -GeothermalBlockEntity.REACH, 0);
    }

    /** Only the formed machine: until then the controller and the casings are blocks of their own. */
    @Override
    public boolean shouldRender(GeothermalBlockEntity be, Vec3 camera) {
        return be.getBlockState().getValue(ElectrolyzerBlock.FORMED) && super.shouldRender(be, camera);
    }

    @Override
    public void extractRenderState(GeothermalBlockEntity be, BlockEntityRenderState state, float partialTick, Vec3 camera,
            ModelFeatureRenderer.CrumblingOverlay crumbling) {
        super.extractRenderState(be, state, partialTick, camera, crumbling);
        ((GeoRenderState) state).addGeckolibData(DEPTH, be.getLevel() == null ? 0 : be.depth(be.getLevel()));
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        Integer depth = ((GeoRenderState) info.renderState()).getGeckolibData(DEPTH);
        if (depth == null) return;
        // the rod is one block long, the tip hangs under the machine: both let down over the air above the lava
        int air = Math.max(0, depth - 1);
        bones.ifPresent("rod", b -> b.setScaleY(Math.max(air, 0.001f)).skipRender(air == 0));
        bones.ifPresent("tip", b -> b.setTranslateY(-16 * air).skipRender(depth == 0));
    }
}
