package de.spacers.client;

import java.util.HashMap;
import java.util.Map;

import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3i;

import com.mojang.blaze3d.vertex.PoseStack;

import de.spacers.Content;
import de.spacers.world.DriftRock;
import de.spacers.world.RingTerrain;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.TntRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;

/** A drifting rock: the ring's own blocks in the shape of a rock, tumbling slowly about an axis of its own. */
class DriftRockRenderer extends EntityRenderer<DriftRock, DriftRockRenderer.State> {
    /** Blocks from the middle to the farthest cell. */
    private static final int REACH = 2;
    private final BlockModelResolver models;

    static class State extends EntityRenderState {
        final Map<Vector3i, BlockModelRenderState> cells = new HashMap<>();
        final Vector3f axis = new Vector3f();
        float angle;
    }

    DriftRockRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
        this.models = ctx.getBlockModelResolver();
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(DriftRock rock, State state, float partial) {
        super.extractRenderState(rock, state, partial);
        long seed = rock.getUUID().getMostSignificantBits();
        state.axis.set((seed & 255) - 127.5f, (seed >> 8 & 255) - 127.5f, (seed >> 16 & 255) - 127.5f).normalize();
        state.angle = (rock.tickCount + partial) * 0.02f;
        state.cells.clear();
        RingTerrain.Body shape = rock.shape();
        for (int x = -REACH; x <= REACH; x++) for (int y = -REACH; y <= REACH; y++) for (int z = -REACH; z <= REACH; z++) {
            byte block = shape.at(x, y, z);
            if (block == RingTerrain.NONE || shape.at(x + 1, y, z) != 0 && shape.at(x - 1, y, z) != 0 && shape.at(x, y + 1, z) != 0
                    && shape.at(x, y - 1, z) != 0 && shape.at(x, y, z + 1) != 0 && shape.at(x, y, z - 1) != 0) continue; // nothing, or hidden inside
            BlockModelRenderState model = new BlockModelRenderState();
            models.update(model, (block == RingTerrain.DIRTY ? Content.DIRTY_RING_ICE : block == RingTerrain.DUST ? Content.RING_DUST : Content.RING_ICE).get().defaultBlockState(),
                    TntRenderer.BLOCK_DISPLAY_CONTEXT);
            state.cells.put(new Vector3i(x, y, z), model);
        }
    }

    @Override
    public void submit(State state, PoseStack pose, SubmitNodeCollector out, CameraRenderState camera) {
        pose.pushPose();
        pose.translate(0, state.boundingBoxHeight / 2, 0);
        pose.rotate(new Quaternionf().rotationAxis(state.angle, state.axis));
        state.cells.forEach((at, model) -> {
            pose.pushPose();
            pose.translate(at.x - 0.5f, at.y - 0.5f, at.z - 0.5f);
            model.submit(pose, out, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
            pose.popPose();
        });
        pose.popPose();
        super.submit(state, pose, out, camera);
    }
}
