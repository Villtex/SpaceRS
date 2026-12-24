package de.spacers.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import de.spacers.world.HarbourLight;
import de.spacers.world.Titan;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * The beacon of the harbour on Titan ({@link HarbourLight}): with power two beams that turn slowly and shine through the haze, seen from as far as
 * {@link #FAR}; without, a faint glimmer every few seconds. Drawn without fog; from far off as small and as near as the far plane needs it, which in the
 * haze comes close.
 */
final class HarbourLightFx {
    private static final double FAR = 2_500, NEAR = 600, CLIP = 110, FILL = 0.85;
    /** Ticks for a turn and between two glimmers; length and half width at the end of a beam, blocks. */
    private static final double TURN = 200, GLIMMER = 90, LONG = 170, WIDE = 9;
    private static boolean lit;

    private HarbourLightFx() {}

    static void receive(HarbourLight.Payload payload, IPayloadContext context) {
        lit = payload.lit();
    }

    static void submit(SubmitCustomGeometryEvent e) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.level.dimension() != Titan.DIMENSION) return;
        Vec3 off = HarbourLight.AT.subtract(e.getLevelRenderState().cameraRenderState.pos);
        double d = off.length(), far = lit ? FAR : NEAR;
        if (d > far || d < 0.5) return;
        double time = mc.level.getGameTime() + mc.getDeltaTracker().getGameTimeDeltaPartialTick(false), fade = Math.min(1, 2 * (1 - d / far)), k = Math.min(1, Math.min(CLIP, FILL * e.getLevelRenderState().cameraRenderState.depthFar) / d);
        // order: else the haze's deck (TitanSkyFx) may be drawn over it
        e.getSubmitNodeCollector().order(1).submitCustomGeometry(e.getPoseStack(), SystemRenderer.GLOW, (pose, vc) -> {
            if (!lit) {
                double pulse = Math.pow(Math.max(0, Math.sin(2 * Math.PI * time / GLIMMER)), 4);
                star(vc, pose, off, k, d, 0.8 + 0.006 * d, pulse * fade);
                star(vc, pose, off, k, d, 4 + 0.02 * d, 0.4 * pulse * fade);
                return;
            }
            double turn = 2 * Math.PI * time / TURN;
            Vec3 dir = new Vec3(Math.cos(turn), 0, Math.sin(turn));
            double look = Math.abs(dir.dot(off.multiply(1, 0, 1).normalize())), flash = Math.pow(look, 60) * Mth.clamp(off.horizontalDistance() / d, 0, 1); // it sweeps over whoever looks
            for (int s = -1; s <= 1; s += 2) beam(vc, pose, off, dir.scale(s), Math.max(1, 0.004 * d), k, 0.30 * fade); // wider from far off, else it would be a thread
            star(vc, pose, off, k, d, 1.2 + 0.016 * d, (0.5 + 0.5 * flash) * fade);
            star(vc, pose, off, k, d, (3 + 0.05 * d) * (1 + 2 * flash), (0.16 + 0.35 * flash) * fade);
        });
    }

    /** A cone of light, as four sheets through its axis, gone at its end. */
    private static void beam(VertexConsumer vc, PoseStack.Pose pose, Vec3 from, Vec3 dir, double size, double k, double alpha) {
        Vec3 side = new Vec3(-dir.z, 0, dir.x), up = new Vec3(0, 1, 0), end = from.add(dir.scale(LONG * size));
        for (int i = 0; i < 4; i++) {
            double a = Math.PI * i / 4;
            Vec3 w = side.scale(Math.cos(a)).add(up.scale(Math.sin(a)));
            for (int s = -1; s <= 1; s += 2) { // bright along the axis, nothing at the edge
                put(vc, pose, from, k, alpha);
                put(vc, pose, from.add(w.scale(0.4 * size * s)), k, 0);
                put(vc, pose, end.add(w.scale(WIDE * size * s)), k, 0);
                put(vc, pose, end, k, 0);
            }
        }
    }

    /** A round glow facing the eye, {@code size} blocks across to where it is gone. */
    private static void star(VertexConsumer vc, PoseStack.Pose pose, Vec3 at, double k, double d, double size, double alpha) {
        Vec3 to = at.scale(1 / d), a = Math.abs(to.y) > 0.99 ? new Vec3(1, 0, 0) : to.cross(new Vec3(0, 1, 0)).normalize(), b = to.cross(a);
        int n = 16;
        for (int i = 0; i < n; i++) {
            double p = 2 * Math.PI * i / n, q = 2 * Math.PI * (i + 1) / n;
            put(vc, pose, at, k, alpha);
            put(vc, pose, at.add(a.scale(size * Math.cos(p))).add(b.scale(size * Math.sin(p))), k, 0);
            put(vc, pose, at.add(a.scale(size * Math.cos(q))).add(b.scale(size * Math.sin(q))), k, 0);
            put(vc, pose, at, k, alpha);
        }
    }

    private static void put(VertexConsumer vc, PoseStack.Pose pose, Vec3 p, double k, double alpha) {
        SystemRenderer.vertex(vc, pose, p.x * k, p.y * k, p.z * k, 0.5, SystemRenderer.PLAIN + 0.5, ARGB.colorFromFloat((float) Mth.clamp(alpha, 0, 1), 1, 0.88f, 0.62f));
    }
}
