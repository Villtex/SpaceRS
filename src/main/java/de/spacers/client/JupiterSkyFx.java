package de.spacers.client;

import de.spacers.world.Jupiter;
import de.spacers.world.JovianDensity;
import de.spacers.world.JupiterAir;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.ExtractLevelRenderStateEvent;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import org.joml.Vector3d;

/**
 * Jupiter's cloud layers (docs/planeten/jupiter.md, Teil 13u): clear black sky in the haze, then fog the colour of the
 * layer closing sight in: white ammonia clouds over the light zones and ochre over the dark belts, red-brown, dark grey
 * water clouds and the glowing red pressure floor. Faded over 20 blocks at each face. Over the Great Red Spot
 * (docs/planeten/jupiter-fleck.md) the upper clouds are brick red, lighter towards the middle, their tops higher, and
 * the eye is clear. The polar regions (docs/planeten/jupiter-zyklone.md) are blue-grey, darker in the cyclones, clear in
 * their eyes, and under an aurora seen from above the clouds.
 */
final class JupiterSkyFx {
    /** Keyframes from the top down: y, how much fog (0 = the clear sky), sight in blocks; colour by {@link #color}. */
    private static final double[][] KEYS = {
            {730, 0, 64}, {690, 1, 32}, {510, 1, 32}, {490, 1, 24}, {260, 1, 24}, {240, 1, 20}, {90, 1, 20}, {70, 1, 10}};
    private static final float[] ZONE = {0.92f, 0.90f, 0.84f}, BELT = {0.78f, 0.60f, 0.40f}, BROWN = {0.55f, 0.33f, 0.20f},
            WATER = {0.28f, 0.29f, 0.32f}, FLOOR = {0.45f, 0.08f, 0.03f}, SPOT_MIDDLE = {0.86f, 0.55f, 0.42f}, SPOT_EDGE = {0.66f, 0.26f, 0.16f},
            POLAR = {0.62f, 0.68f, 0.76f}, POLAR_BROWN = {0.32f, 0.31f, 0.36f}, CYCLONE = {0.36f, 0.42f, 0.52f};
    /** Sight in the eye of the spot, blocks. */
    private static final double EYE_SIGHT = 64;
    /** Aurora from 70° (|z|), fading in over 2,000 blocks; curtain colours from the lower hem up. */
    private static final double AURORA_FROM = 29_200;
    /** On Ganymede from 50°, where its frost caps begin. */
    private static final double GANYMEDE_AURORA_FROM = 5_200;
    private static final int HEM = 0xFF78BE, VIOLET = 0x8264FF, BLUE = 0x506EFF;
    /** This frame's aurora: strength (0 = none), the pole's side along z (−1 north), game time. */
    private static float aurora;
    private static double auroraSide, auroraTime;

    private JupiterSkyFx() {}

    private static Vec3 camera() {
        ClientLevel level = Minecraft.getInstance().level;
        return level == null || level.dimension() != Jupiter.DIMENSION ? null : Minecraft.getInstance().gameRenderer.mainCamera().position();
    }

    /** Index of the key just above y at x/z (the cloud tops raised over the spot) and the share (0–1) of the way down to the next one. */
    private static double[] at(double x, double z, double y) {
        if (y > 690) y = Math.max(690, y - JupiterAir.lift(x, z)); // the keys are the same all through 690…510
        for (int i = 0; i < KEYS.length - 1; i++)
            if (y >= KEYS[i + 1][0]) return new double[] {i, Mth.clamp((KEYS[i][0] - y) / (KEYS[i][0] - KEYS[i + 1][0]), 0, 1)};
        return new double[] {KEYS.length - 2, 1};
    }

    private static double key(Vec3 p, int field) {
        double[] a = at(p.x, p.z, p.y);
        int i = (int) a[0];
        return Mth.lerp(a[1], KEYS[i][field], KEYS[i + 1][field]);
    }

    /** Fog colour at p (zone or belt, the spot), blended over the faces like the keys. */
    private static float[] color(Vec3 p) {
        float b = (float) (JupiterAir.band(p.z) + 1) / 2;
        float polar = (float) JupiterAir.polar(p.z);
        float[] ammonia = mix(mix(BELT, ZONE, b), POLAR, polar), brown = mix(BROWN, POLAR_BROWN, polar);
        double cy = JupiterAir.cyclone(p.x, p.z);
        float swirl = (float) (Mth.clamp((1.1 - cy) / 0.1, 0, 1) * Mth.clamp((cy - JupiterAir.EYE) / 0.15, 0, 1)); // the ring, not the eye
        if (swirl > 0) {
            ammonia = mix(ammonia, CYCLONE, swirl);
            brown = mix(brown, CYCLONE, swirl * 0.5f);
        }
        double r = JupiterAir.spot(p.x, p.z);
        float red = (float) Mth.clamp((1.1 - r) / 0.1, 0, 1); // a sharp edge, as the real one
        if (red > 0) {
            float[] spot = mix(SPOT_MIDDLE, SPOT_EDGE, (float) Math.min(1, r));
            ammonia = mix(ammonia, spot, red);
            brown = mix(brown, spot, red * 0.7f);
        }
        float[][] layers = {ammonia, ammonia, ammonia, brown, brown, WATER, WATER, FLOOR};
        double[] a = at(p.x, p.z, p.y);
        int i = (int) a[0];
        float[] c = new float[3];
        for (int k = 0; k < 3; k++) c[k] = Mth.lerp((float) a[1], layers[i][k], layers[i + 1][k]);
        return c;
    }

    private static float[] mix(float[] from, float[] to, float t) {
        return new float[] {Mth.lerp(t, from[0], to[0]), Mth.lerp(t, from[1], to[1]), Mth.lerp(t, from[2], to[2])};
    }

    static void fog(ViewportEvent.RenderFog e) {
        Vec3 cam = camera();
        if (cam == null || e.getType() != FogType.ATMOSPHERIC) return;
        float s = (float) key(cam, 1), sight = (float) key(cam, 2);
        if (s <= 0) return;
        if (cam.y >= JupiterAir.FLOOR) // the eyes are clear, fading in over a tenth of the spot's size
            sight = (float) Mth.lerp(Mth.clamp((JupiterAir.EYE + 0.1 - Math.min(JupiterAir.spot(cam.x, cam.z), JupiterAir.cyclone(cam.x, cam.z))) / 0.1, 0, 1),
                    sight, Math.max(sight, EYE_SIGHT));
        var fog = e.getFogData();
        e.setFarPlaneDistance(Mth.lerp(s, e.getFarPlaneDistance(), sight));
        e.setNearPlaneDistance(Mth.lerp(s, e.getNearPlaneDistance(), 0));
        fog.skyEnd = Mth.lerp(s, fog.skyEnd, 0); // the black sky dome would show through dark overhead
        fog.cloudEnd = Mth.lerp(s, fog.cloudEnd, sight);
    }

    static void fogColor(ViewportEvent.ComputeFogColor e) {
        Vec3 cam = camera();
        if (cam == null) return;
        float s = (float) key(cam, 1);
        float[] c = color(cam);
        e.setRed(Mth.lerp(s, e.getRed(), c[0]));
        e.setGreen(Mth.lerp(s, e.getGreen(), c[1]));
        e.setBlue(Mth.lerp(s, e.getBlue(), c[2]));
    }

    static void extract(ExtractLevelRenderStateEvent e) {
        aurora = 0;
        boolean ganymede = e.getLevel().dimension() == JovianDensity.GANYMEDE; // its own magnetic field (Teil 13zd)
        if (!ganymede && e.getLevel().dimension() != Jupiter.DIMENSION) return;
        Vec3 cam = e.getCamera().position();
        aurora = ganymede ? (float) Mth.clamp((Math.abs(cam.z) - GANYMEDE_AURORA_FROM) / 600, 0, 1)
                : (float) (Mth.clamp((Math.abs(cam.z) - AURORA_FROM) / 2000, 0, 1) * (1 - JupiterAir.clouds(cam.x, cam.z, cam.y)));
        auroraSide = Math.signum(cam.z);
        auroraTime = e.getLevel().getGameTime() + e.getDeltaTracker().getGameTimeDeltaPartialTick(false);
    }

    /**
     * Three curtains of light across the sky towards the pole, 160° wide, slowly waving and flickering: a pink hem, violet
     * above it, fading out in blue. Painted over the sky's bodies, behind everything else.
     */
    static void submit(SubmitCustomGeometryEvent e) {
        if (aurora <= 0) return;
        float d = e.getLevelRenderState().cameraRenderState.depthFar * 0.9f;
        double t = auroraTime, side = auroraSide;
        e.getSubmitNodeCollector().submitCustomGeometry(e.getPoseStack(), SystemRenderer.SKY, (pose, vc) -> {
            int steps = 64;
            for (int k = 0; k < 3; k++) {
                double base = 10 + 8 * k, height = 18 - 3 * k;
                for (int j = 0; j < steps; j++) {
                    Vector3d[][] col = new Vector3d[2][];
                    int[] a = new int[2];
                    for (int m = 0; m < 2; m++) {
                        double phi = Math.toRadians(-80 + 160.0 * (j + m) / steps), fold = phi + 0.05 * Math.sin(phi * 5 + t / 50 + k);
                        double low = Math.toRadians(base + 3 * Math.sin(phi * 3 + t / 80 + 2 * k)), h = Math.toRadians(height);
                        col[m] = new Vector3d[] {sky(fold, low, side, d), sky(fold, low + h / 4, side, d), sky(fold, low + h, side, d)};
                        a[m] = (int) (255 * aurora * 0.55 * Math.sin(Math.PI * (j + m) / steps) * (0.65 + 0.35 * Math.sin(phi * 7 + t / 20 + 3 * k)));
                    }
                    int[][] colors = {{ARGB.color(a[0], HEM), ARGB.color(a[0] * 4 / 5, VIOLET), ARGB.color(0, BLUE)},
                            {ARGB.color(a[1], HEM), ARGB.color(a[1] * 4 / 5, VIOLET), ARGB.color(0, BLUE)}};
                    for (int row = 0; row < 2; row++) {
                        int[][] quad = {{0, row}, {1, row}, {1, row + 1}, {0, row + 1}};
                        for (int[] q : quad) {
                            Vector3d v = col[q[0]][q[1]];
                            SystemRenderer.vertex(vc, pose, v.x, v.y, v.z, 0.5, SystemRenderer.PLAIN + 0.5, colors[q[0]][q[1]]);
                        }
                    }
                }
            }
        });
    }

    /** Point on the sky at {@code d}: {@code phi} round from the pole's direction (z = side) towards east, {@code elevation} up. */
    private static Vector3d sky(double phi, double elevation, double side, double d) {
        return new Vector3d(Math.sin(phi) * Math.cos(elevation), Math.sin(elevation), side * Math.cos(phi) * Math.cos(elevation)).mul(d);
    }
}
