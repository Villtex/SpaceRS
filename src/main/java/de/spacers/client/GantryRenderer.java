package de.spacers.client;

import java.util.ArrayList;
import java.util.List;

import com.geckolib.constant.DataTickets;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.GeoBlockRenderer;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;
import com.geckolib.renderer.layer.GeoRenderLayer;
import com.geckolib.renderer.layer.builtin.AutoGlowingGeoLayer;
import com.mojang.blaze3d.vertex.PoseStack;

import de.spacers.Content;
import de.spacers.ship.GantryBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Shipyard gantry: bogies, trolley, telescopic arm and torch from the GeckoLib model (moved to where the block entity says), the
 * legs and the beam as rows of gantry_truss block models between them. Lit with the light at the controller.
 */
@SuppressWarnings({"unchecked", "rawtypes"})
final class GantryRenderer extends GeoBlockRenderer<GantryBlockEntity, BlockEntityRenderState> {
    /** Gantry seen this frame: bridge position, beam height, trolley, the rails' directions from the controller block's corner. */
    record Frame(Vec3 firstRail, Vec3 back, Vec3 side, float along, float across, float beam, float reach, int span) {
        Vec3 at(double along, double across, double up) {
            return firstRail.add(back.scale(along)).add(side.scale(across)).add(0, up, 0);
        }
    }

    private static final DataTicket<Frame> FRAME = DataTickets.create("spacers_gantry", Frame.class);
    /** Rail top and the top of a bogie's foot plate above the rail blocks' bottom (model gantry, rail 7 px). */
    private static final float RAIL_TOP = 7 / 16f, FOOT_TOP = 21 / 16f;

    GantryRenderer(BlockEntityRendererProvider.Context ctx) {
        super(ctx, Content.GANTRY_BE.get());
        withRenderLayer((GeoRenderLayer) new AutoGlowingGeoLayer(this));
    }

    /** NeoForge culls by this; vanilla draws whatever stands in a visible section, so no {@code @Override}. */
    public AABB getRenderBoundingBox(GantryBlockEntity be) {
        return be.renderBox();
    }

    @Override
    public int getViewDistance() {
        return 256;
    }

    @Override
    public void extractRenderState(GantryBlockEntity be, BlockEntityRenderState state, float partialTick, Vec3 camera,
            ModelFeatureRenderer.CrumblingOverlay crumbling) {
        super.extractRenderState(be, state, partialTick, camera, crumbling);
        // the controller is a full block (no light inside): light the gantry with the light over the middle of the beam
        state.lightCoords = LightCoordsUtil.getLightCoords(be.getLevel(),
                BlockPos.containing(be.at(be.along(partialTick), be.span() / 2.0, be.beam(partialTick) + 1.5)));
        ((GeoRenderState) state).addGeckolibData(DataTickets.PACKED_LIGHT, state.lightCoords);
        Vec3 corner = Vec3.atLowerCornerOf(be.getBlockPos());
        Vec3 first = be.at(0, 0, 0).subtract(corner);
        ((GeoRenderState) state).addGeckolibData(FRAME, new Frame(first, be.at(1, 0, 0).subtract(corner).subtract(first),
                be.at(0, 1, 0).subtract(corner).subtract(first), be.along(partialTick), be.across(partialTick), be.beam(partialTick), be.reach(partialTick), be.span()));
    }

    /**
     * The model is turned by the controller's facing: model +z points along the rails (behind the controller),
     * model +x to its right seen from the front (checked in the test client); bone translations are in pixels.
     */
    @Override
    public void adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones) {
        super.adjustModelBonesForRender(info, bones);
        Frame f = ((GeoRenderState) info.renderState()).getGeckolibData(FRAME);
        if (f == null) return;
        float z = 16 * (1 + f.along());
        boolean rails = f.span() != 0;
        bones.ifPresent("bogie_a", b -> b.setTranslation(0, 16 * RAIL_TOP, z).skipRender(!rails));
        bones.ifPresent("bogie_b", b -> b.setTranslation(16 * f.span(), 16 * RAIL_TOP, z).skipRender(!rails));
        bones.ifPresent("trolley", b -> b.setTranslation(16 * f.across(), 16 * (f.beam() + 1), z).skipRender(!rails).skipChildrenRender(!rails));
        // telescopic arm: the 12 px inner tube stretches down, the torch goes with its end
        bones.ifPresent("rod", b -> b.setScaleY(1 + 16 * f.reach() / 12));
        bones.ifPresent("torch", b -> b.setTranslateY(b.getTranslateY() - 16 * f.reach()));
    }

    @Override
    public void submit(BlockEntityRenderState state, PoseStack ps, SubmitNodeCollector collector, CameraRenderState camera) {
        super.submit(state, ps, collector, camera);
        Frame f = ((GeoRenderState) state).getGeckolibData(FRAME);
        if (f == null || f.span() == 0) return;
        List<BlockStateModelPart> truss = new ArrayList<>();
        Minecraft.getInstance().getModelManager().getBlockStateModelSet().get(Content.GANTRY_TRUSS.get().defaultBlockState())
                .collectParts(RandomSource.create(42), truss);
        float leg = f.beam() - FOOT_TOP;
        int pieces = Math.max(1, Mth.ceil(leg));
        for (int row : new int[] {0, f.span()}) {
            for (int i = 0; i < pieces; i++)
                piece(ps, collector, truss, f.at(f.along(), row, FOOT_TOP + i * leg / pieces), leg / pieces, state.lightCoords);
        }
        for (int i = 0; i <= Math.abs(f.span()); i++)
            piece(ps, collector, truss, f.at(f.along(), Integer.signum(f.span()) * i, f.beam()), 1, state.lightCoords);
    }

    /** One truss block, bottom centre at {@code at}, {@code height} blocks tall. */
    private static void piece(PoseStack ps, SubmitNodeCollector collector, List<BlockStateModelPart> truss, Vec3 at, float height, int light) {
        ps.pushPose();
        ps.translate(at.x - 0.5, at.y, at.z - 0.5);
        ps.scale(1, height, 1);
        collector.submitBlockModel(ps, RenderTypes.cutoutMovingBlock(), truss, new int[0], light, OverlayTexture.NO_OVERLAY, 0);
        ps.popPose();
    }
}
