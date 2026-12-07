package de.spacers.client;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;

import com.mojang.blaze3d.vertex.PoseStack;

import de.spacers.ship.GantryBlockEntity;
import de.spacers.ship.GantryPreviewPayload;
import it.unimi.dsi.fastutil.floats.FloatArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * Hologram of a ship the shipyard gantry checked ({@link GantryPreviewPayload}): the outer faces of what comes along
 * glow blue with a scan line running up, the ground that stays orange, blocks cut off at the rails red. Drawn additively
 * like the heat shield, through nothing but the world; gone after {@link #LIFE} ticks or once the gantry starts.
 * Also opens the check screen ({@link GantryScreen}).
 */
public final class GantryHologram {
    private static final RenderType GLOW = RenderType.create("spacers_gantry_hologram", RenderSetup.builder(ShieldFx.PIPELINE).sortOnUpload().createRenderSetup());
    private static final int LIFE = 600;
    private static final int[] COLORS = {0x59D9FF, 0xFF9A33, 0xFF4033};

    /** Faces relative to the gantry: 4 corners of 3 floats each, and the colour of each face. */
    private record Holo(BlockPos gantry, float[] corners, int[] colors, long until) {}

    private static @Nullable Holo holo;

    private GantryHologram() {}

    static void receive(GantryPreviewPayload p, IPayloadContext context) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) return;
        FloatArrayList corners = new FloatArrayList();
        IntArrayList colors = new IntArrayList();
        List<List<BlockPos>> kinds = List.of(p.ship(), p.ground(), p.cut());
        for (int k = 0; k < kinds.size(); k++) {
            Set<BlockPos> set = new HashSet<>(kinds.get(k));
            for (BlockPos b : set) {
                for (Direction d : Direction.values()) {
                    if (set.contains(b.relative(d))) continue; // only the outer shell
                    face(corners, b.subtract(p.gantry()), d);
                    colors.add(COLORS[k]);
                }
            }
        }
        holo = new Holo(p.gantry(), corners.toFloatArray(), colors.toIntArray(), level.getGameTime() + LIFE);
        Minecraft.getInstance().gui.setScreen(new GantryScreen(p));
    }

    /** The face of block {@code b} towards {@code d}, pushed out a little so it does not flicker with the block. */
    private static void face(FloatArrayList out, BlockPos b, Direction d) {
        float e = 0.01f, at = d.getAxisDirection() == Direction.AxisDirection.POSITIVE ? 1 + e : -e;
        float[][] uv = {{-e, -e}, {1 + e, -e}, {1 + e, 1 + e}, {-e, 1 + e}};
        for (float[] c : uv) {
            float x = b.getX(), y = b.getY(), z = b.getZ();
            switch (d.getAxis()) {
                case X -> { x += at; y += c[0]; z += c[1]; }
                case Y -> { x += c[0]; y += at; z += c[1]; }
                default -> { x += c[0]; y += c[1]; z += at; }
            }
            out.add(x);
            out.add(y);
            out.add(z);
        }
    }

    static void tick() {
        ClientLevel level = Minecraft.getInstance().level;
        if (holo == null) return;
        if (level == null || level.getGameTime() > holo.until
                || !(level.getBlockEntity(holo.gantry) instanceof GantryBlockEntity be) || be.running()) holo = null;
    }

    static void submit(SubmitCustomGeometryEvent e) {
        Holo h = holo;
        ClientLevel level = Minecraft.getInstance().level;
        if (h == null || level == null) return;
        Vec3 cam = e.getLevelRenderState().cameraRenderState.pos;
        float time = level.getGameTime() + Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
        float fade = Mth.clamp((h.until - time) / 20, 0, 1);
        PoseStack ps = e.getPoseStack();
        ps.pushPose();
        ps.translate(h.gantry.getX() - cam.x, h.gantry.getY() - cam.y, h.gantry.getZ() - cam.z);
        e.getSubmitNodeCollector().submitCustomGeometry(ps, GLOW, (pose, vc) -> {
            for (int f = 0; f < h.colors.length; f++) {
                for (int i = 0; i < 4; i++) {
                    float x = h.corners[f * 12 + i * 3], y = h.corners[f * 12 + i * 3 + 1], z = h.corners[f * 12 + i * 3 + 2];
                    // faint everywhere, bright on a scan line that runs up the ship every 2.5 s
                    float scan = Mth.positiveModulo(y * 0.25f - time / 50, 1f);
                    float a = (0.1f + 0.5f * scan * scan * scan * scan * scan * scan) * fade;
                    vc.addVertex(pose, x, y, z).setColor(ARGB.color(Math.round(a * 255), h.colors[f]));
                }
            }
        });
        ps.popPose();
    }
}
