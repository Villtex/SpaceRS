package de.spacers.client;

import java.util.ArrayList;
import java.util.List;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.QuadInstance;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Quaternionf;

import de.spacers.ship.Pose;
import de.spacers.ship.Ship;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockStateModelSet;
import net.minecraft.client.renderer.block.FluidRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.ExtractBlockOutlineRenderStateEvent;
import net.neoforged.neoforge.client.event.ExtractLevelRenderStateEvent;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;

/**
 * Draws ships at their pose. The block quads of a ship are tesselated once from the shipyard (with its light and face
 * culling) and replayed every frame through the submit pipeline; block entity renderers run with the ship's pose.
 */
public final class ShipRenderer {
    /** One baked block quad; x/y/z = block corner relative to the anchor block centre. */
    private record Quad(float x, float y, float z, BakedQuad quad, QuadInstance instance) {}

    /**
     * {@code liquid}: vertices of water and lava as {@code FluidRenderer} wrote them (x, y, z relative to the anchor block
     * centre, colour bits, u, v, light bits), drawn translucent.
     */
    record Mesh(List<Quad> solid, List<Quad> cutout, List<Quad> translucent, List<float[]> liquid, List<BlockEntity> blockEntities) {
        static final Mesh EMPTY = new Mesh(List.of(), List.of(), List.of(), List.of(), List.of());
    }

    private record Draw(Pose pose, BlockPos anchor, Mesh mesh, List<BlockEntityRenderState> blockEntities) {}

    /** Filled while extracting, drawn in the submit of the same frame (both on the render thread). */
    private static final List<Draw> FRAME = new ArrayList<>();

    private ShipRenderer() {}

    static void extract(ExtractLevelRenderStateEvent e) {
        FRAME.clear();
        if (ClientShips.SHIPS.isEmpty()) return;
        float partialTick = e.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        Vec3 cam = e.getCamera().position();
        BlockEntityRenderDispatcher dispatcher = Minecraft.getInstance().levelRenderer.blockEntityRenderDispatcher();
        for (ClientShips.Entry ship : ClientShips.SHIPS.values()) {
            if (ship.dirty) {
                ship.dirty = false;
                ship.mesh = build(e.getLevel(), ship.ship);
            }
            Pose pose = ship.pose(partialTick);
            BlockPos a = ship.ship.anchor();
            // block entity renderers check their distance to the camera: give them the camera in shipyard coordinates
            dispatcher.prepare(ship.ship.toYard(pose, cam));
            List<BlockEntityRenderState> states = new ArrayList<>();
            for (BlockEntity be : ship.mesh.blockEntities()) {
                BlockEntityRenderer<BlockEntity, ?> renderer = dispatcher.getRenderer(be);
                if (renderer == null) continue;
                BlockEntityRenderState state = dispatcher.tryExtractRenderState(be, partialTick, null, renderer.shouldRenderOffScreen());
                if (state != null) states.add(state);
            }
            FRAME.add(new Draw(pose, a, ship.mesh, states));
        }
        dispatcher.prepare(cam);
    }

    static void submit(SubmitCustomGeometryEvent e) {
        if (FRAME.isEmpty()) return;
        var levelState = e.getLevelRenderState();
        Vec3 cam = levelState.cameraRenderState.pos;
        PoseStack ps = e.getPoseStack();
        SubmitNodeCollector collector = e.getSubmitNodeCollector();
        BlockEntityRenderDispatcher dispatcher = Minecraft.getInstance().levelRenderer.blockEntityRenderDispatcher();
        for (Draw d : FRAME) {
            ps.pushPose();
            ps.translate(d.pose.x() - cam.x, d.pose.y() - cam.y, d.pose.z() - cam.z);
            ps.rotate(new Quaternionf(d.pose.rot()));
            submitQuads(ps, collector, RenderTypes.solidMovingBlock(), d.mesh.solid());
            submitQuads(ps, collector, RenderTypes.cutoutMovingBlock(), d.mesh.cutout());
            submitQuads(ps, collector, RenderTypes.translucentMovingBlock(), d.mesh.translucent());
            submitLiquid(ps, collector, d.mesh.liquid());
            for (BlockEntityRenderState state : d.blockEntities) {
                ps.pushPose();
                ps.translate(state.blockPos.getX() - d.anchor.getX() - 0.5, state.blockPos.getY() - d.anchor.getY() - 0.5,
                        state.blockPos.getZ() - d.anchor.getZ() - 0.5);
                dispatcher.submit(state, ps, collector, levelState.cameraRenderState);
                ps.popPose();
            }
            ps.popPose();
        }
    }

    /** The crosshair is on a ship block (see {@code ClientShips.pick}): draw its outline at the ship's pose instead of in the yard. */
    static void outline(ExtractBlockOutlineRenderStateEvent e) {
        BlockPos pos = e.getBlockPos();
        ClientShips.Entry ship = ClientShips.at(pos.getX(), pos.getZ());
        if (ship == null) return;
        Pose pose = ship.pose(Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false));
        BlockPos a = ship.ship.anchor();
        e.addCustomRenderer((state, collector, ps, levelState) -> {
            Vec3 cam = levelState.cameraRenderState.pos;
            ps.pushPose();
            ps.translate(pose.x() - cam.x, pose.y() - cam.y, pose.z() - cam.z);
            ps.rotate(new Quaternionf(pose.rot()));
            ps.translate(pos.getX() - a.getX() - 0.5, pos.getY() - a.getY() - 0.5, pos.getZ() - a.getZ() - 0.5);
            collector.submitShapeOutline(ps, state.shape(), RenderTypes.linesTranslucent(), ARGB.black(102),
                    Minecraft.getInstance().gameRenderer.gameRenderState().windowRenderState.appropriateLineWidth, state.isTranslucent());
            ps.popPose();
            return true; // no vanilla outline in the yard
        });
    }

    private static void submitQuads(PoseStack ps, SubmitNodeCollector collector, RenderType type, List<Quad> quads) {
        if (quads.isEmpty()) return;
        collector.submitCustomGeometry(ps, type, (pose, buffer) -> {
            PoseStack.Pose at = pose.copy();
            for (Quad q : quads) {
                at.pose().set(pose.pose()).translate(q.x, q.y, q.z);
                buffer.putBakedQuad(at, q.quad, q.instance);
            }
        });
    }

    private static void submitLiquid(PoseStack ps, SubmitNodeCollector collector, List<float[]> vertices) {
        if (vertices.isEmpty()) return;
        collector.submitCustomGeometry(ps, RenderTypes.translucentMovingBlock(), (pose, buffer) -> {
            for (float[] v : vertices)
                buffer.addVertex(pose, v[0], v[1], v[2]).setColor(Float.floatToRawIntBits(v[3])).setUv(v[4], v[5])
                        .setOverlay(OverlayTexture.NO_OVERLAY).setLight(Float.floatToRawIntBits(v[6])).setNormal(pose, 0, 1, 0);
        });
    }

    /** Collects the vertices {@code FluidRenderer} writes (block-local to its section) relative to the anchor block centre. */
    private static final class LiquidCapture implements VertexConsumer {
        final List<float[]> out;
        float ox, oy, oz;

        LiquidCapture(List<float[]> out) {
            this.out = out;
        }

        void at(BlockPos pos, BlockPos anchor) {
            ox = (pos.getX() & ~15) - anchor.getX() - 0.5f;
            oy = (pos.getY() & ~15) - anchor.getY() - 0.5f;
            oz = (pos.getZ() & ~15) - anchor.getZ() - 0.5f;
        }

        @Override
        public void addVertex(float x, float y, float z, int color, float u, float v, int overlay, int light, float nx, float ny, float nz) {
            out.add(new float[] {x + ox, y + oy, z + oz, Float.intBitsToFloat(color), u, v, Float.intBitsToFloat(light)});
        }

        // FluidRenderer only uses the call above
        @Override public VertexConsumer addVertex(float x, float y, float z) { throw new UnsupportedOperationException(); }
        @Override public VertexConsumer setColor(int r, int g, int b, int a) { return this; }
        @Override public VertexConsumer setColor(int argb) { return this; }
        @Override public VertexConsumer setUv(float u, float v) { return this; }
        @Override public VertexConsumer setUv1(int u, int v) { return this; }
        @Override public VertexConsumer setUv2(int u, int v) { return this; }
        @Override public VertexConsumer setUv3(float u, float v) { return this; }
        @Override public VertexConsumer setNormal(float x, float y, float z) { return this; }
        @Override public VertexConsumer setLineWidth(float width) { return this; }
    }

    /** Tesselates every block of the ship from the client's copy of the shipyard. */
    private static Mesh build(ClientLevel level, Ship ship) {
        Minecraft mc = Minecraft.getInstance();
        boolean cutoutLeaves = mc.options.cutoutLeaves().get();
        ModelBlockRenderer renderer = new ModelBlockRenderer(mc.options.ambientOcclusion().get(), true, mc.getBlockColors());
        BlockStateModelSet models = mc.getModelManager().getBlockStateModelSet();
        Mesh mesh = new Mesh(new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
        FluidRenderer fluids = new FluidRenderer(mc.getModelManager().getFluidStateModelSet());
        LiquidCapture liquid = new LiquidCapture(mesh.liquid());
        BlockPos a = ship.anchor();
        for (BlockPos p : BlockPos.betweenClosed(ship.min(), ship.max())) {
            BlockState state = level.getBlockState(p);
            if (state.isAir()) continue;
            if (state.hasBlockEntity() && level.getBlockEntity(p) instanceof BlockEntity be) mesh.blockEntities().add(be);
            FluidState fluid = state.getFluidState();
            if (!fluid.isEmpty()) {
                liquid.at(p, a);
                fluids.tesselate(level, p.immutable(), layer -> liquid, state, fluid);
            }
            if (state.getRenderShape() != RenderShape.MODEL) continue;
            BlockPos pos = p.immutable();
            boolean opaque = ModelBlockRenderer.forceOpaque(cutoutLeaves, state);
            renderer.tesselateBlock((x, y, z, quad, instance) -> {
                List<Quad> list = switch (opaque ? ChunkSectionLayer.SOLID : quad.materialInfo().layer()) {
                    case SOLID -> mesh.solid();
                    case CUTOUT -> mesh.cutout();
                    case TRANSLUCENT -> mesh.translucent();
                };
                list.add(new Quad(x, y, z, quad, copy(instance)));
            }, pos.getX() - a.getX() - 0.5f, pos.getY() - a.getY() - 0.5f, pos.getZ() - a.getZ() - 0.5f,
                    level, pos, state, models.get(state), state.getSeed(pos));
        }
        return mesh;
    }

    /** The renderer reuses its QuadInstance for every quad. */
    private static QuadInstance copy(QuadInstance from) {
        QuadInstance to = new QuadInstance();
        for (int i = 0; i < 4; i++) {
            to.setColor(i, from.getColor(i));
            to.setLightCoords(i, from.getLightCoords(i));
        }
        to.setOverlayCoords(from.overlayCoords());
        return to;
    }
}
