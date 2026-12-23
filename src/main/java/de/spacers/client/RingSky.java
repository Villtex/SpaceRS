package de.spacers.client;

import org.joml.Vector3d;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import de.spacers.world.RingTerrain;
import de.spacers.world.SaturnRings;
import de.spacers.world.Spokes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FogType;
import net.neoforged.neoforge.client.event.ViewportEvent;
import org.jspecify.annotations.Nullable;

/**
 * Saturn's ring seen from inside it (docs/planeten/saturn.md): from where the loaded rocks end out to the horizon, on the
 * plane of the ring, in the bands of the ring's atlas row ({@link SystemRenderer#RING}), dark in the planet's shadow. Close to
 * the plane the ring is seen edge-on: a narrow glowing band round the horizon. Painted in {@link SystemRenderer}'s buffer
 * after planet and sun, every corner pushed out to the far plane, so the rocks and ships stay in front.
 */
final class RingSky {
    /** Corners round the view and from near to far; the last ones lie past the far edge of the ring. */
    private static final int AROUND = 160, OUT = 48;
    /** Corners of the mesh: x, y, z from the camera and place across the atlas row; and their colours. */
    private static final float[] MESH = new float[(AROUND + 1) * (OUT + 1) * 4];
    private static final int[] COLORS = new int[(AROUND + 1) * (OUT + 1)];
    private static final double FARTHEST = 2.1 * RingTerrain.OUTER;
    /** The ring's clumps blur into an even band by this distance, blocks. */
    private static final double CLUMPS_SEEN = 1_800;
    /** Light on the ring at night, and by day (the sun stands low over it). */
    private static final double NIGHT = 0.05, DAY = 0.8;
    /** How much of the light the middle of a spoke takes. */
    private static final double SPOKE = 0.75;
    /** The edge-on band: half its height (tangent), and the distance from the plane within which it fades, blocks. */
    private static final double BAND = 0.011, BAND_FADE = 30;

    /** The camera from the planet's centre, blocks; {@code null} outside the rings. */
    private static @Nullable Vector3d eye;
    private static double sunBearing, near, time;

    private RingSky() {}

    static void clear() {
        eye = null;
    }

    static void extract(Vector3d camera, double bearing, double renderDistance, double gameTime) {
        time = gameTime;
        eye = camera;
        sunBearing = bearing;
        near = renderDistance;
    }

    /** Nothing dims in space: vanilla's fog at the edge of the loaded chunks would blacken the far rocks and peaks. */
    static void fog(ViewportEvent.RenderFog e) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || !SaturnRings.weightless(level) || e.getType() != FogType.ATMOSPHERIC) return;
        var fog = e.getFogData();
        fog.environmentalStart = fog.renderDistanceStart = 1e6f;
        fog.environmentalEnd = fog.renderDistanceEnd = 2e6f;
    }

    static void draw(VertexConsumer vc, PoseStack.Pose pose, float far) {
        if (eye == null) return;
        double d = far * 0.93, first = 0.75 * near, grow = Math.pow(FARTHEST / first, 1.0 / OUT);
        for (int i = 0; i <= AROUND; i++) {
            for (int k = 0; k <= OUT; k++) {
                double a = 2 * Math.PI * (i % AROUND) / AROUND, out = first * Math.pow(grow, k), x = eye.x + out * Math.cos(a), z = eye.z + out * Math.sin(a);
                double s = d / Math.sqrt(out * out + eye.y * eye.y), r = Math.hypot(x, z);
                // the lines of clumps show in the near ring, as they do in the rocks before it
                double clumps = out < CLUMPS_SEEN ? Math.clamp(RingTerrain.clumps(x, z, r), 0.6, 1) : 1, alpha = Math.clamp((out / near - 0.75) * 2, 0, 1);
                int o = (i * (OUT + 1) + k) * 4;
                MESH[o] = (float) ((x - eye.x) * s);
                MESH[o + 1] = (float) (-eye.y * s);
                MESH[o + 2] = (float) ((z - eye.z) * s);
                MESH[o + 3] = (float) across(r);
                COLORS[o / 4] = light(x, z, alpha * Mth.lerp(Math.clamp(out / CLUMPS_SEEN, 0, 1), clumps, 1));
            }
        }
        for (int i = 0; i < AROUND; i++) {
            double[] a = {2 * Math.PI * i / AROUND, 2 * Math.PI * (i + 1) / AROUND};
            for (int k = 0; k < OUT && !hidden((a[0] + a[1]) / 2, first * Math.pow(grow, k)); k++) {
                corner(vc, pose, i, k);
                corner(vc, pose, i, k + 1);
                corner(vc, pose, i + 1, k + 1);
                corner(vc, pose, i + 1, k);
            }
            double thin = Math.clamp(1.3 - Math.abs(eye.y) / BAND_FADE, 0, 1);
            if (thin > 0) for (int side = -1; side <= 1; side += 2) {
                band(vc, pose, d, a[0], 0, thin);
                band(vc, pose, d, a[0], side * BAND, 0);
                band(vc, pose, d, a[1], side * BAND, 0);
                band(vc, pose, d, a[1], 0, thin);
            }
        }
    }

    private static void corner(VertexConsumer vc, PoseStack.Pose pose, int i, int k) {
        int n = i * (OUT + 1) + k, o = n * 4;
        SystemRenderer.vertex(vc, pose, MESH[o], MESH[o + 1], MESH[o + 2], MESH[o + 3], SystemRenderer.RING + 0.5, COLORS[n]);
    }

    /** Whether the ring {@code out} blocks away in direction {@code a} lies behind the planet. */
    private static boolean hidden(double a, double out) {
        double along = -(eye.x * Math.cos(a) + eye.z * Math.sin(a)), off = Math.abs(eye.x * Math.sin(a) - eye.z * Math.cos(a));
        return along > 0 && out > along && off < RingTerrain.PLANET;
    }

    /** A corner of the edge-on band, {@code up} above the horizon: the colour of the ring some way off in that direction. */
    private static void band(VertexConsumer vc, PoseStack.Pose pose, double d, double a, double up, double alpha) {
        double x = Math.cos(a), z = Math.sin(a), out = 6 * near;
        SystemRenderer.vertex(vc, pose, x * d, up * d, z * d, across(Math.hypot(eye.x + x * out, eye.z + z * out)), SystemRenderer.RING + 0.5, light(eye.x + x * out, eye.z + z * out, alpha));
    }

    /** Place across the atlas row, 0 at the inner to 1 at the outer edge (clear beyond both). */
    private static double across(double r) {
        return Math.clamp((r - RingTerrain.INNER) / (RingTerrain.OUTER - RingTerrain.INNER), 0.0005, 0.9995);
    }

    private static int light(double x, double z, double alpha) {
        double spoke = 1 - SPOKE * Spokes.at(x, z, time);
        return ARGB.color((float) alpha, ARGB.gray((float) (spoke * (NIGHT + (DAY - NIGHT) * RingTerrain.sunlight(x, z, sunBearing)))));
    }
}
