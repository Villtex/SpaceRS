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
 * water clouds and the glowing red pressure floor. Faded over 20 blocks at each face.
 */
final class JupiterSkyFx {
    /** Keyframes from the top down: y, how much fog (0 = the clear sky), sight in blocks; colour by {@link #color}. */
    private static final double[][] KEYS = {
            {730, 0, 64}, {690, 1, 32}, {510, 1, 32}, {490, 1, 24}, {260, 1, 24}, {240, 1, 20}, {90, 1, 20}, {70, 1, 10}};
    private static final float[] ZONE = {0.92f, 0.90f, 0.84f}, BELT = {0.78f, 0.60f, 0.40f}, BROWN = {0.55f, 0.33f, 0.20f},
            WATER = {0.28f, 0.29f, 0.32f}, FLOOR = {0.45f, 0.08f, 0.03f};

    private JupiterSkyFx() {}

    private static Vec3 camera() {
        ClientLevel level = Minecraft.getInstance().level;
        return level == null || level.dimension() != Jupiter.DIMENSION ? null : Minecraft.getInstance().gameRenderer.mainCamera().position();
    }

    /** Index of the key just above y and the share (0–1) of the way down to the next one. */
    private static double[] at(double y) {
        for (int i = 0; i < KEYS.length - 1; i++)
            if (y >= KEYS[i + 1][0]) return new double[] {i, Mth.clamp((KEYS[i][0] - y) / (KEYS[i][0] - KEYS[i + 1][0]), 0, 1)};
        return new double[] {KEYS.length - 2, 1};
    }

    private static double key(double y, int field) {
        double[] a = at(y);
        int i = (int) a[0];
        return Mth.lerp(a[1], KEYS[i][field], KEYS[i + 1][field]);
    }

    /** Fog colour at y (and z for zone or belt), blended over the faces like the keys. */
    private static float[] color(double y, double z) {
        float b = (float) (JupiterAir.band(z) + 1) / 2;
        float[] ammonia = {Mth.lerp(b, BELT[0], ZONE[0]), Mth.lerp(b, BELT[1], ZONE[1]), Mth.lerp(b, BELT[2], ZONE[2])};
        float[][] layers = {ammonia, ammonia, ammonia, BROWN, BROWN, WATER, WATER, FLOOR};
        double[] a = at(y);
        int i = (int) a[0];
        float[] c = new float[3];
        for (int k = 0; k < 3; k++) c[k] = Mth.lerp((float) a[1], layers[i][k], layers[i + 1][k]);
        return c;
    }

    static void fog(ViewportEvent.RenderFog e) {
        Vec3 cam = camera();
        if (cam == null || e.getType() != FogType.ATMOSPHERIC) return;
        float s = (float) key(cam.y, 1), sight = (float) key(cam.y, 2);
        if (s <= 0) return;
        var fog = e.getFogData();
        e.setFarPlaneDistance(Mth.lerp(s, e.getFarPlaneDistance(), sight));
        e.setNearPlaneDistance(Mth.lerp(s, e.getNearPlaneDistance(), 0));
        fog.skyEnd = Mth.lerp(s, fog.skyEnd, 0); // the black sky dome would show through dark overhead
        fog.cloudEnd = Mth.lerp(s, fog.cloudEnd, sight);
    }

    static void fogColor(ViewportEvent.ComputeFogColor e) {
        Vec3 cam = camera();
        if (cam == null) return;
        float s = (float) key(cam.y, 1);
        float[] c = color(cam.y, cam.z);
        e.setRed(Mth.lerp(s, e.getRed(), c[0]));
        e.setGreen(Mth.lerp(s, e.getGreen(), c[1]));
        e.setBlue(Mth.lerp(s, e.getBlue(), c[2]));
    }
}
