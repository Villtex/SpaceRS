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
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.BlockStateModelSet;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.state.level.BlockBreakingRenderState;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.RandomSource;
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
    /** One baked block quad; x/y/z = block corner relative to the anchor block centre, {@code block} = index in {@code Mesh.blocks}. */
    private record Quad(float x, float y, float z, BakedQuad quad, QuadInstance instance, int block) {}

    /**
     * {@code liquid}: vertices of water and lava as {@code FluidRenderer} wrote them (x, y, z relative to the anchor block
     * centre, colour bits, u, v, light bits, block index), drawn translucent. {@code blocks}: shipyard positions of the
     * drawn blocks; {@code worldLight}: light coords at their world positions, refreshed every tick.
     */
    record Mesh(List<Quad> solid, List<Quad> cutout, List<Quad> translucent, List<float[]> liquid, List<BlockEntity> blockEntities,
                List<BlockPos> blocks, int[] worldLight) {
        static final Mesh EMPTY = new Mesh(List.of(), List.of(), List.of(), List.of(), List.of(), List.of(), new int[0]);
    }

    private record Draw(Pose pose, BlockPos anchor, Mesh mesh, List<BlockEntityRenderState> blockEntities, List<BlockBreakingRenderState> breaking) {}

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
            ClientLevel level = e.getLevel();
            Pose pose = ship.pose(partialTick);
            // out of view: no mesh, no light, no draw (17k); the cube around the ship holds all of it at any turn
            if (!e.getFrustum().isVisible(ship.ship.rideArea(pose))) continue;
            if (ship.dirty) {
                ship.dirty = false;
                ship.mesh = build(level, ship.ship);
                ship.litAt = Long.MIN_VALUE;
            }
            if (ship.litAt != level.getGameTime()) {
                ship.litAt = level.getGameTime();
                worldLight(level, ship.ship, ship.cur, ship.mesh);
            }
            BlockPos a = ship.ship.anchor();
            // block entity renderers check their distance to the camera: give them the camera in shipyard coordinates
            dispatcher.prepare(ship.ship.toYard(pose, cam));
            List<BlockEntityRenderState> states = new ArrayList<>();
            for (BlockEntity be : ship.mesh.blockEntities()) {
                BlockEntityRenderer<BlockEntity, ?> renderer = dispatcher.getRenderer(be);
                if (renderer == null) continue;
                BlockEntityRenderState state = dispatcher.tryExtractRenderState(be, partialTick, null, renderer.shouldRenderOffScreen());
                if (state == null) continue;
                state.lightCoords = lit(state.lightCoords, worldLightAt(level, ship.ship.toWorld(ship.cur, Vec3.atCenterOf(be.getBlockPos()))));
                states.add(state);
            }
            FRAME.add(new Draw(pose, a, ship.mesh, states, breaking(level, ship, pose, cam)));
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
            int[] light = d.mesh.worldLight();
            submitQuads(ps, collector, RenderTypes.solidMovingBlock(), d.mesh.solid(), light);
            submitQuads(ps, collector, RenderTypes.cutoutMovingBlock(), d.mesh.cutout(), light);
            submitQuads(ps, collector, RenderTypes.translucentMovingBlock(), d.mesh.translucent(), light);
            submitLiquid(ps, collector, d.mesh.liquid(), light);
            for (BlockBreakingRenderState b : d.breaking) submitCrack(ps, collector, d.anchor, b);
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

    private static void submitQuads(PoseStack ps, SubmitNodeCollector collector, RenderType type, List<Quad> quads, int[] light) {
        if (quads.isEmpty()) return;
        collector.submitCustomGeometry(ps, type, (pose, buffer) -> {
            PoseStack.Pose at = pose.copy();
            QuadInstance lit = new QuadInstance();
            for (Quad q : quads) {
                at.pose().set(pose.pose()).translate(q.x, q.y, q.z);
                int world = light[q.block];
                for (int i = 0; i < 4; i++) {
                    lit.setColor(i, q.instance.getColor(i));
                    lit.setLightCoords(i, lit(q.instance.getLightCoords(i), world));
                }
                lit.setOverlayCoords(q.instance.overlayCoords());
                buffer.putBakedQuad(at, q.quad, lit);
            }
        });
    }

    private static void submitLiquid(PoseStack ps, SubmitNodeCollector collector, List<float[]> vertices, int[] light) {
        if (vertices.isEmpty()) return;
        collector.submitCustomGeometry(ps, RenderTypes.translucentMovingBlock(), (pose, buffer) -> {
            for (float[] v : vertices)
                buffer.addVertex(pose, v[0], v[1], v[2]).setColor(Float.floatToRawIntBits(v[3])).setUv(v[4], v[5])
                        .setOverlay(OverlayTexture.NO_OVERLAY).setLight(lit(Float.floatToRawIntBits(v[6]), light[(int) v[7]]))
                        .setNormal(pose, 0, 1, 0);
        });
    }

    /** Block cracks on ship blocks: vanilla only draws those within 32 blocks of the camera, measured at the yard position. */
    private static List<BlockBreakingRenderState> breaking(ClientLevel level, ClientShips.Entry ship, Pose pose, Vec3 cam) {
        List<BlockBreakingRenderState> out = new ArrayList<>();
        for (var en : level.destructionProgress().long2ObjectEntrySet()) {
            BlockPos p = BlockPos.of(en.getLongKey());
            if (en.getValue() == null || en.getValue().isEmpty() || ClientShips.at(p.getX(), p.getZ()) != ship) continue;
            if (ship.ship.toWorld(pose, Vec3.atCenterOf(p)).distanceToSqr(cam) > 1024) continue;
            BlockState state = level.getBlockState(p);
            if (state.getRenderShape() == RenderShape.MODEL) out.add(new BlockBreakingRenderState(p, state, en.getValue().last().getProgress()));
        }
        return out;
    }

    /** Like {@code LevelRenderer.submitBlockDestroyAnimation}, at the ship's pose (already on the stack). */
    private static void submitCrack(PoseStack ps, SubmitNodeCollector collector, BlockPos a, BlockBreakingRenderState b) {
        BlockPos pos = b.blockPos();
        BlockState state = b.blockState();
        ps.pushPose();
        ps.translate(pos.getX() - a.getX() - 0.5, pos.getY() - a.getY() - 0.5, pos.getZ() - a.getZ() - 0.5);
        ps.translate(state.getOffset(pos));
        BlockStateModel model = Minecraft.getInstance().getModelManager().getBlockStateModelSet().get(state);
        RandomSource random = RandomSource.create(state.getSeed(pos));
        List<BlockStateModelPart> parts = new ArrayList<>();
        model.collectParts(BlockAndTintGetter.EMPTY, BlockPos.ZERO, state, random, parts);
        collector.submitBreakingBlockModel(ps, parts, b.progress(),
                model.hasMaterialFlag(BlockAndTintGetter.EMPTY, BlockPos.ZERO, state, BakedQuad.FLAG_TRANSLUCENT));
        ps.popPose();
    }

    /**
     * Light on a ship block from its yard light (the ship's own lamps and walls) and the light where it is in the world:
     * the brighter block light, the darker sky light (a ship in a cave goes dark, a closed cabin stays dark outside).
     */
    private static int lit(int yard, int world) {
        return Math.max(yard & 0xFFFF, world & 0xFFFF) | Math.min(yard >>> 16, world >>> 16) << 16;
    }

    private static int worldLightAt(ClientLevel level, Vec3 world) {
        BlockPos p = BlockPos.containing(world);
        // unloaded or above the world: keep the yard light
        return level.isOutsideBuildHeight(p) || !level.hasChunkAt(p) ? LightCoordsUtil.FULL_SKY : LightCoordsUtil.getLightCoords(level, p);
    }

    private static void worldLight(ClientLevel level, Ship ship, Pose pose, Mesh mesh) {
        for (int i = 0; i < mesh.blocks().size(); i++)
            mesh.worldLight()[i] = worldLightAt(level, ship.toWorld(pose, Vec3.atCenterOf(mesh.blocks().get(i))));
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

        int block;

        @Override
        public void addVertex(float x, float y, float z, int color, float u, float v, int overlay, int light, float nx, float ny, float nz) {
            out.add(new float[] {x + ox, y + oy, z + oz, Float.intBitsToFloat(color), u, v, Float.intBitsToFloat(light), block});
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
        List<BlockPos> blocks = new ArrayList<>();
        for (BlockPos p : BlockPos.betweenClosed(ship.min(), ship.max()))
            if (!level.getBlockState(p).isAir()) blocks.add(p.immutable());
        Mesh mesh = new Mesh(new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), blocks,
                new int[blocks.size()]);
        FluidRenderer fluids = new FluidRenderer(mc.getModelManager().getFluidStateModelSet());
        LiquidCapture liquid = new LiquidCapture(mesh.liquid());
        BlockPos a = ship.anchor();
        for (int i = 0; i < blocks.size(); i++) {
            BlockPos pos = blocks.get(i);
            int block = i;
            BlockState state = level.getBlockState(pos);
            if (state.hasBlockEntity() && level.getBlockEntity(pos) instanceof BlockEntity be) mesh.blockEntities().add(be);
            FluidState fluid = state.getFluidState();
            if (!fluid.isEmpty()) {
                liquid.at(pos, a);
                liquid.block = block;
                fluids.tesselate(level, pos, layer -> liquid, state, fluid);
            }
            if (state.getRenderShape() != RenderShape.MODEL) continue;
            boolean opaque = ModelBlockRenderer.forceOpaque(cutoutLeaves, state);
            renderer.tesselateBlock((x, y, z, quad, instance) -> {
                List<Quad> list = switch (opaque ? ChunkSectionLayer.SOLID : quad.materialInfo().layer()) {
                    case SOLID -> mesh.solid();
                    case CUTOUT -> mesh.cutout();
                    case TRANSLUCENT -> mesh.translucent();
                };
                list.add(new Quad(x, y, z, quad, copy(instance), block));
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
