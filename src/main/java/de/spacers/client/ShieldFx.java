package de.spacers.client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.joml.Quaternionf;
import org.joml.Vector3d;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;

import de.spacers.SpaceRS;
import de.spacers.ship.HeatShieldPayload;
import de.spacers.ship.Pose;
import de.spacers.ship.Ship;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.ExtractLevelRenderStateEvent;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * The heat shield at work ({@link HeatShieldPayload}, sent every tick it holds): a blue shield bubble around the ship,
 * brightest at its front, and in front of it a bow shock of glowing plasma that streams back past the ship, both drawn
 * additively; sparks trail behind. Fades in and out over half a second.
 */
public final class ShieldFx {
    public static final RenderPipeline PIPELINE = RenderPipeline.builder(RenderPipelines.LIGHTNING_SNIPPET)
            .withLocation(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "pipeline/heat_shield"))
            .withColorTargetState(new ColorTargetState(BlendFunction.LIGHTNING))
            // reverse-Z: tested against the world, but writes no depth so both layers and the ship inside show
            .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
            .withCull(false).build();
    private static final RenderType PLASMA = RenderType.create("spacers_heat_shield", RenderSetup.builder(PIPELINE).sortOnUpload().createRenderSetup());
    private static final int FADE = 10, RINGS = 14, SEGMENTS = 32;

    /** Ship plot → client tick the shield first and last held. */
    private static final Map<Integer, long[]> ACTIVE = new HashMap<>();

    /** One sheathed ship this frame, in its local frame: centre, bubble radii, flight direction and two sides. */
    private record Draw(Pose pose, Vector3d centre, Vector3d radii, Vector3d dir, Vector3d u, Vector3d v, float alpha, float time) {}

    private static final List<Draw> FRAME = new ArrayList<>();

    private ShieldFx() {}

    static void receive(HeatShieldPayload payload, IPayloadContext context) {
        long now = now();
        ACTIVE.computeIfAbsent(payload.plot(), p -> new long[]{now, now})[1] = now;
    }

    private static long now() {
        ClientLevel level = Minecraft.getInstance().level;
        return level == null ? 0 : level.getGameTime();
    }

    /** Client tick: forget faded shields, throw sparks off the rim of the bow shock. */
    static void tick() {
        long now = now();
        ACTIVE.values().removeIf(t -> now - t[1] > FADE + 2 || now < t[1]);
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) return;
        RandomSource random = level.getRandom();
        for (Map.Entry<Integer, long[]> e : ACTIVE.entrySet()) {
            if (now - e.getValue()[1] > 1) continue;
            Draw d = frame(e.getKey(), e.getValue(), 1, 0);
            if (d == null) continue;
            for (int i = 0; i < 4; i++) {
                double phi = random.nextDouble() * Math.PI * 2, s = 0.6 + random.nextDouble() * 0.4;
                Vector3d at = d.pose.toWorld(sheath(d, s, phi, 1));
                Vector3d back = d.pose.rot().transform(new Vector3d(d.dir)).mul(-0.25);
                level.addParticle(random.nextInt(3) == 0 ? ParticleTypes.ELECTRIC_SPARK : ParticleTypes.FLAME,
                        at.x, at.y, at.z, back.x, back.y, back.z);
            }
        }
    }

    static void extract(ExtractLevelRenderStateEvent e) {
        FRAME.clear();
        float partialTick = e.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        for (Map.Entry<Integer, long[]> entry : ACTIVE.entrySet()) {
            Draw d = frame(entry.getKey(), entry.getValue(), partialTick, partialTick);
            if (d != null && d.alpha > 0) FRAME.add(d);
        }
    }

    /** The sheath of ship {@code plot} at {@code partialTick}, or null if the ship is gone. */
    private static Draw frame(int plot, long[] ticks, float partialTick, float fadeTick) {
        ClientShips.Entry entry = ClientShips.SHIPS.get(plot);
        if (entry == null) return null;
        Ship ship = entry.ship;
        Pose pose = entry.pose(partialTick);
        float time = now() + fadeTick;
        float alpha = Mth.clamp((time - ticks[0]) / FADE, 0, 1) * Mth.clamp(1 - (time - ticks[1] - 1) / FADE, 0, 1);
        Vector3d half = new Vector3d(ship.max().getX() - ship.min().getX() + 1, ship.max().getY() - ship.min().getY() + 1,
                ship.max().getZ() - ship.min().getZ() + 1).mul(0.5);
        Vector3d centre = new Vector3d(ship.min().getX() - ship.anchor().getX() - 0.5, ship.min().getY() - ship.anchor().getY() - 0.5,
                ship.min().getZ() - ship.anchor().getZ() - 0.5).add(half);
        // an ellipsoid with radii √3 × the half size holds the whole box
        Vector3d radii = new Vector3d(half).mul(1.75).add(0.5, 0.5, 0.5);
        // flight direction in the ship's frame, like Reentry.front; straight down when it barely moves
        Vec3 drift = ship.drift().lengthSqr() > 0.01 ? ship.drift() : new Vec3(0, -1, 0);
        Vector3d dir = pose.rot().transformInverse(new Vector3d(drift.x, drift.y, drift.z)).normalize();
        Vector3d u = new Vector3d(Math.abs(dir.y) < 0.9 ? 0 : 1, Math.abs(dir.y) < 0.9 ? 1 : 0, 0).cross(dir).normalize();
        return new Draw(pose, centre, radii, dir, u, new Vector3d(dir).cross(u), alpha, time);
    }

    static void submit(SubmitCustomGeometryEvent e) {
        if (FRAME.isEmpty()) return;
        Vec3 cam = e.getLevelRenderState().cameraRenderState.pos;
        PoseStack ps = e.getPoseStack();
        for (Draw d : FRAME) {
            ps.pushPose();
            ps.translate(d.pose.x() - cam.x, d.pose.y() - cam.y, d.pose.z() - cam.z);
            ps.rotate(new Quaternionf(d.pose.rot()));
            e.getSubmitNodeCollector().submitCustomGeometry(ps, PLASMA, (pose, vc) -> {
                bubble(vc, pose, d);
                plasma(vc, pose, d, 1, 0);
                plasma(vc, pose, d, 1.3, 2.1);
            });
            ps.popPose();
        }
    }

    /** Shield bubble: faint all round, bright where the plasma hits, with ripples running from the front to the back. */
    private static void bubble(VertexConsumer vc, PoseStack.Pose pose, Draw d) {
        grid(vc, pose, (s, phi) -> {
            double theta = s * Math.PI, f = Math.cos(theta);
            Vector3d n = new Vector3d(d.dir).mul(f).add(side(d, phi).mul(Math.sin(theta)));
            return n.mul(d.radii).add(d.centre);
        }, (s, phi) -> {
            double f = Math.cos(s * Math.PI), front = Math.max(f, 0);
            double ripple = 0.5 + 0.5 * Math.sin(f * 9 + d.time * 0.35);
            double shimmer = 0.5 + 0.5 * Math.sin(phi * 6 + d.time * 0.2 + f * 3);
            double a = 0.015 + 0.16 * front * front * ripple + 0.05 * ripple * shimmer * (1 - Math.abs(f));
            return ARGB.colorFromFloat((float) (a * d.alpha), (float) Mth.lerp(front, 0.48, 0.85), (float) Mth.lerp(front, 0.83, 0.95), 1f);
        });
    }

    /** One layer of the bow shock: a paraboloid from just ahead of the bubble back past the ship, white-hot to red. */
    private static void plasma(VertexConsumer vc, PoseStack.Pose pose, Draw d, double scale, double phase) {
        grid(vc, pose, (s, phi) -> sheath(d, s, phi, scale), (s, phi) -> {
            double flow = 0.5 + 0.5 * Math.sin(s * 14 - d.time * 0.8 + phase + Math.sin(phi * 3 + d.time * 0.1) * 2);
            double streak = 0.6 + 0.4 * Math.sin(phi * 9 + Math.sin(d.time * 0.13 + s * 3 + phase) * 2);
            double a = Math.pow(1 - s, 1.5) * (0.04 + 0.4 * flow * flow * flow * streak) / scale;
            // white-yellow at the nose, orange, red at the tail
            float r = 1f, g = (float) Mth.clamp(0.85 - s * 1.3, 0.2, 0.85), b = (float) Mth.clamp(0.55 - s * 2.5, 0.08, 0.55);
            return ARGB.colorFromFloat((float) (a * d.alpha), r, g, b);
        });
    }

    /** Point of the bow shock at {@code s} (0 nose, 1 tail) and angle {@code phi} around the flight direction. */
    private static Vector3d sheath(Draw d, double s, double phi, double scale) {
        // distance from the centre to the bubble along the flight direction, and the bubble's largest radius
        Vector3d q = new Vector3d(d.dir).div(d.radii);
        double front = 1 / q.length(), wide = Math.max(d.radii.x, Math.max(d.radii.y, d.radii.z)) * scale;
        double nose = front + 0.4 * scale, length = nose + wide * 1.8;
        double radius = wide * 1.15 * Math.sqrt(s) + 0.15 * s * Math.sin(phi * 5 + d.time * 0.9 + s * 7);
        return new Vector3d(d.dir).mul(nose - length * s * s).add(side(d, phi).mul(radius)).add(d.centre);
    }

    private static Vector3d side(Draw d, double phi) {
        return new Vector3d(d.u).mul(Math.cos(phi)).add(new Vector3d(d.v).mul(Math.sin(phi)));
    }

    private interface Surface {
        Vector3d at(double s, double phi);
    }

    private interface Shade {
        int color(double s, double phi);
    }

    /** Quads over s ∈ [0, 1] and phi around the axis. */
    private static void grid(VertexConsumer vc, PoseStack.Pose pose, Surface surface, Shade shade) {
        for (int i = 0; i < RINGS; i++)
            for (int j = 0; j < SEGMENTS; j++) {
                double s0 = (double) i / RINGS, s1 = (double) (i + 1) / RINGS;
                double p0 = Math.PI * 2 * j / SEGMENTS, p1 = Math.PI * 2 * (j + 1) / SEGMENTS;
                vertex(vc, pose, surface.at(s0, p0), shade.color(s0, p0));
                vertex(vc, pose, surface.at(s1, p0), shade.color(s1, p0));
                vertex(vc, pose, surface.at(s1, p1), shade.color(s1, p1));
                vertex(vc, pose, surface.at(s0, p1), shade.color(s0, p1));
            }
    }

    private static void vertex(VertexConsumer vc, PoseStack.Pose pose, Vector3d p, int color) {
        vc.addVertex(pose, (float) p.x, (float) p.y, (float) p.z).setColor(color);
    }
}
