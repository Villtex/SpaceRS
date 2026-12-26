package de.spacers.client;

import de.spacers.world.Jupiter;
import de.spacers.world.JovianDensity;
import de.spacers.world.JupiterAir;
import de.spacers.world.GasGiant;
import net.minecraft.world.attribute.EnvironmentAttributes;
import de.spacers.world.Neptune;
import de.spacers.world.NeptuneAir;
import de.spacers.world.Uranus;
import de.spacers.world.UranusAir;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

/**
 * Jupiter's cloud layers (docs/planeten/jupiter.md, Teil 13u): clear black sky in the haze, then fog the colour of the
 * layer closing sight in: white ammonia clouds over the light zones and ochre over the dark belts, red-brown, dark grey
 * water clouds and the glowing red pressure floor. Faded over 20 blocks at each face. Over the Great Red Spot
 * (docs/planeten/jupiter-fleck.md) the upper clouds are brick red, lighter towards the middle, their tops higher, and
 * the eye is clear. The polar regions (docs/planeten/jupiter-zyklone.md) are blue-grey, darker in the cyclones, clear in
 * their eyes, and under an aurora seen from above the clouds. Ganymede (docs/planeten/ganymed.md) and Uranus
 * (docs/planeten/uranus.md) have auroras of their own, and Neptune.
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
    /** Ganymede's auroral ovals lie at 50° (|z|); from the equator both are a faint glow on the horizon. */
    private static final double GANYMEDE_OVAL = 5_200;
    private static final int[] JUPITER_COLORS = {0xFF78BE, 0x8264FF, 0x506EFF}, GANYMEDE_COLORS = {0xFF5A46, 0xE0508C, 0x6E5AFF}, // red: its thin oxygen
            URANUS_COLORS = {0x78FFDC, 0x5AA0FF, 0xB478FF}, NEPTUNE_COLORS = {0x5AF0FF, 0x4A7DFF, 0xA05CFF};
    /** This frame's curtains towards the north (0) and the south (1): strength (0 = none), elevation of the lowest, step to the next, height, all in degrees; then the direction they stand in (x, z). */
    private static final double[][] AURORA = new double[2][6];
    private static int[] auroraColors = JUPITER_COLORS;
    private static double auroraTime;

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

    static void fog(SpaceRSClient.Fog e) {
        Vec3 cam = camera();
        if (cam == null || e.type() != FogType.ATMOSPHERIC) return;
        float s = (float) key(cam, 1), sight = (float) key(cam, 2);
        if (s <= 0) return;
        if (cam.y >= JupiterAir.FLOOR) // the eyes are clear, fading in over a tenth of the spot's size
            sight = (float) Mth.lerp(Mth.clamp((JupiterAir.EYE + 0.1 - Math.min(JupiterAir.spot(cam.x, cam.z), JupiterAir.cyclone(cam.x, cam.z))) / 0.1, 0, 1),
                    sight, Math.max(sight, EYE_SIGHT));
        var fog = e.data();
        fog.environmentalEnd = Mth.lerp(s, fog.environmentalEnd, sight);
        fog.environmentalStart = Mth.lerp(s, fog.environmentalStart, 0);
        fog.skyEnd = Mth.lerp(s, fog.skyEnd, 0); // the black sky dome would show through dark overhead
        fog.cloudEnd = Mth.lerp(s, fog.cloudEnd, sight);
    }

    static void fogColor(SpaceRSClient.Fog e) {
        Vec3 cam = camera();
        if (cam == null) return;
        float s = (float) key(cam, 1);
        float[] c = color(cam);
        e.color().x = Mth.lerp(s, e.color().x, c[0]);
        e.color().y = Mth.lerp(s, e.color().y, c[1]);
        e.color().z = Mth.lerp(s, e.color().z, c[2]);
    }

    static void extract(SpaceRSClient.Extraction e) {
        boolean ganymede = e.level().dimension() == JovianDensity.GANYMEDE, jupiter = e.level().dimension() == Jupiter.DIMENSION;
        Vec3 cam = e.camera().position();
        auroraTime = e.level().getGameTime() + e.deltaTracker().getGameTimeDeltaPartialTick(false);
        if (e.level().dimension() == Uranus.DIMENSION) { // ovals round the magnetic poles, far from the others: towards the oval, and inside it all round
            oval(UranusAir.toMagneticPole(cam.x, cam.z), UranusAir.OVAL, (1 - UranusAir.clouds(cam.y)) * (1 - 0.85 * UranusAir.day(cam.z)));
            auroraColors = URANUS_COLORS;
            return;
        }
        if (e.level().dimension() == Neptune.DIMENSION) { // by night, at middle latitudes, as its magnetic field is tipped too (docs/planeten/neptun.md)
            double night = 1 - Mth.clamp((Math.cos(Math.toRadians(e.camera().attributeProbe().getValue(EnvironmentAttributes.SUN_ANGLE, 1))) + 0.2) / 0.5, 0, 1);
            oval(UranusAir.toMagneticPole(cam.x, cam.z, NeptuneAir.MAGNETIC_X, NeptuneAir.MAGNETIC_Z, NeptuneAir.AROUND), NeptuneAir.OVAL,
                    (1 - GasGiant.NEPTUNE.clouds(cam.x, cam.z, cam.y, auroraTime)) * night);
            auroraColors = NEPTUNE_COLORS;
            return;
        }
        for (int i = 0; i < 2; i++) {
            double z = i == 0 ? -cam.z : cam.z, near = Mth.clamp(z / GANYMEDE_OVAL, -1, 1), rise = Math.max(0, near);
            AURORA[i] = ganymede ? new double[] {Mth.clamp(0.35 + 0.65 * near, 0, 1), 2 + 32 * rise, 3 + 6 * rise, 9 + 12 * rise, 0, i * 2 - 1}
                    : new double[] {jupiter ? Mth.clamp((z - AURORA_FROM) / 2000, 0, 1) * (1 - JupiterAir.clouds(cam.x, cam.z, cam.y)) : 0, 10, 8, 18, 0, i * 2 - 1};
        }
        auroraColors = ganymede ? GANYMEDE_COLORS : JUPITER_COLORS;
    }

    /** Curtains along an oval {@code size} blocks round a magnetic pole that lies {@code to} blocks east and south: towards it, and inside it all round; {@code seen} 0 to 1. */
    private static void oval(double[] to, double size, double seen) {
        double far = Math.max(1, Math.hypot(to[0], to[1])), out = Mth.clamp((far - size) / 7_000, 0, 1), in = Mth.clamp((size + 1_000 - far) / 2_000, 0, 1);
        AURORA[0] = new double[] {seen * (1 - out), 8 + 34 * (1 - out), 8, 18, to[0] / far, to[1] / far};
        AURORA[1] = new double[] {seen * in, 30, 8, 18, -to[0] / far, -to[1] / far};
    }

    /**
     * Three curtains of light across the sky towards the pole, 160° wide, slowly waving and flickering, in three colours from
     * the hem up. Painted over the sky's bodies, behind everything else.
     */
    static void submit(SpaceRSClient.Submission e) {
        float d = e.levelState().cameraRenderState.depthFar * 0.9f;
        for (int i = 0; i < 2; i++) if (AURORA[i][0] > 0) curtains(e, AURORA[i], auroraColors, d);
    }

    private static void curtains(SpaceRSClient.Submission e, double[] shape, int[] c, float d) {
        double t = auroraTime;
        e.collector().submitCustomGeometry(e.poseStack(), SystemRenderer.SKY, (pose, vc) -> {
            int steps = 64;
            for (int k = 0; k < 3; k++) {
                double base = shape[1] + shape[2] * k, height = shape[3] * (1 - k / 6.0);
                for (int j = 0; j < steps; j++) {
                    Vector3d[][] col = new Vector3d[2][];
                    int[] a = new int[2];
                    for (int m = 0; m < 2; m++) {
                        double phi = Math.toRadians(-80 + 160.0 * (j + m) / steps), fold = phi + 0.05 * Math.sin(phi * 5 + t / 50 + k);
                        double low = Math.toRadians(base + shape[3] / 6 * Math.sin(phi * 3 + t / 80 + 2 * k)), h = Math.toRadians(height);
                        col[m] = new Vector3d[] {sky(fold, low, shape, d), sky(fold, low + h / 4, shape, d), sky(fold, low + h, shape, d)};
                        a[m] = (int) (255 * shape[0] * 0.55 * Math.sin(Math.PI * (j + m) / steps) * (0.65 + 0.35 * Math.sin(phi * 7 + t / 20 + 3 * k)));
                    }
                    int[][] colors = {{ARGB.color(a[0], c[0]), ARGB.color(a[0] * 4 / 5, c[1]), ARGB.color(0, c[2])},
                            {ARGB.color(a[1], c[0]), ARGB.color(a[1] * 4 / 5, c[1]), ARGB.color(0, c[2])}};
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

    /** Point on the sky at {@code d}: {@code phi} round from the direction the curtains of {@code shape} stand in, {@code elevation} up. */
    private static Vector3d sky(double phi, double elevation, double[] shape, double d) {
        double x = shape[4] * Math.cos(phi) + shape[5] * Math.sin(phi), z = shape[5] * Math.cos(phi) - shape[4] * Math.sin(phi);
        return new Vector3d(x * Math.cos(elevation), Math.sin(elevation), z * Math.cos(elevation)).mul(d);
    }
}
