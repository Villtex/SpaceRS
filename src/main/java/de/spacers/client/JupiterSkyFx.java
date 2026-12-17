package de.spacers.client;

import de.spacers.world.Jupiter;
import de.spacers.world.JupiterAir;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.ViewportEvent;

/**
 * Jupiter's cloud layers (docs/planeten/jupiter.md, Teil 13u): clear black sky in the haze, then fog the colour of the
 * layer closing sight in: white ammonia clouds over the light zones and ochre over the dark belts, red-brown, dark grey
 * water clouds and the glowing red pressure floor. Faded over 20 blocks at each face. Over the Great Red Spot
 * (docs/planeten/jupiter-fleck.md) the upper clouds are brick red, lighter towards the middle, their tops higher, and
 * the eye is clear.
 */
final class JupiterSkyFx {
    /** Keyframes from the top down: y, how much fog (0 = the clear sky), sight in blocks; colour by {@link #color}. */
    private static final double[][] KEYS = {
            {730, 0, 64}, {690, 1, 32}, {510, 1, 32}, {490, 1, 24}, {260, 1, 24}, {240, 1, 20}, {90, 1, 20}, {70, 1, 10}};
    private static final float[] ZONE = {0.92f, 0.90f, 0.84f}, BELT = {0.78f, 0.60f, 0.40f}, BROWN = {0.55f, 0.33f, 0.20f},
            WATER = {0.28f, 0.29f, 0.32f}, FLOOR = {0.45f, 0.08f, 0.03f}, SPOT_MIDDLE = {0.86f, 0.55f, 0.42f}, SPOT_EDGE = {0.66f, 0.26f, 0.16f};
    /** Sight in the eye of the spot, blocks. */
    private static final double EYE_SIGHT = 64;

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
        float[] ammonia = mix(BELT, ZONE, b), brown = BROWN;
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
        if (cam.y >= JupiterAir.FLOOR) // the eye is clear, fading in over a tenth of the spot's size
            sight = (float) Mth.lerp(Mth.clamp((JupiterAir.EYE + 0.1 - JupiterAir.spot(cam.x, cam.z)) / 0.1, 0, 1), sight, Math.max(sight, EYE_SIGHT));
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
}
