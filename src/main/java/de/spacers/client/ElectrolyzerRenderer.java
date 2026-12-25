package de.spacers.client;

import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.constant.DataTickets;
import com.geckolib.renderer.GeoBlockRenderer;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;
import com.geckolib.renderer.layer.GeoRenderLayer;
import com.geckolib.renderer.layer.builtin.AutoGlowingGeoLayer;

import de.spacers.Content;
import de.spacers.power.ElectrolyzerBlock;
import de.spacers.power.ElectrolyzerBlockEntity;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Formed electrolyzer like the oil rigs, plus the water in the cell: its height follows the water tank, drawn see-through
 * (translucent), and the gas bubbles show only while it runs.
 */
final class ElectrolyzerRenderer extends GeoBlockRenderer<ElectrolyzerBlockEntity, BlockEntityRenderState> {
    private static final DataTicket<Float> WATER = DataTickets.create("spacers_electrolyzer_water", Float.class);
    private static final DataTicket<Boolean> RUNNING = DataTickets.create("spacers_electrolyzer_running", Boolean.class);

    @SuppressWarnings({"unchecked", "rawtypes"})
    ElectrolyzerRenderer(BlockEntityRendererProvider.Context ctx) {
        super(ctx, Content.ELECTROLYZER_BE.get());
        withRenderLayer((GeoRenderLayer) new AutoGlowingGeoLayer(this));
    }

    /** NeoForge culls by this; vanilla draws whatever stands in a visible section, so no {@code @Override}. */
    public AABB getRenderBoundingBox(ElectrolyzerBlockEntity be) {
        return new AABB(be.getBlockPos()).inflate(3, 0, 3).expandTowards(0, 4, 0);
    }

    /** Only the formed machine: until then the controller and the casings are blocks of their own. */
    @Override
    public boolean shouldRender(ElectrolyzerBlockEntity be, Vec3 camera) {
        return be.getBlockState().getValue(ElectrolyzerBlock.FORMED) && super.shouldRender(be, camera);
    }

    @Override
    public RenderType getRenderType(BlockEntityRenderState state, Identifier texture) {
        return RenderTypes.entityTranslucent(texture);
    }

    @Override
    public void extractRenderState(ElectrolyzerBlockEntity be, BlockEntityRenderState state, float partialTick, Vec3 camera,
            ModelFeatureRenderer.CrumblingOverlay crumbling) {
        super.extractRenderState(be, state, partialTick, camera, crumbling);
        ((GeoRenderState) state).addGeckolibData(WATER, be.waterLevel());
        ((GeoRenderState) state).addGeckolibData(RUNNING, be.getBlockState().getValue(BlockStateProperties.LIT));
    }

    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        GeoRenderState state = (GeoRenderState) info.renderState();
        Float level = state.getGeckolibData(WATER);
        if (level == null) return;
        boolean running = Boolean.TRUE.equals(state.getGeckolibData(RUNNING));
        bones.ifPresent("water", b -> b.setScaleY(Math.max(level, 0.001f)).skipRender(level <= 0).skipChildrenRender(level <= 0));
        bones.ifPresent("bubbles", b -> b.skipRender(!running));
    }
}
