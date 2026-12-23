package de.spacers.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import de.spacers.Content;
import de.spacers.world.RingTerrain;
import de.spacers.world.SaturnRings;
import de.spacers.world.Spokes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;

/**
 * A spoke over Saturn's B ring from close by ({@link Spokes}): dark sheets, billows of dust with sparks between them, and dim sight inside. From afar
 * {@link RingSky} darkens the ring under it.
 */
final class SpokeFx {
    /** Billows are drawn this far from the camera, blocks, and this many places are tried a tick; sight in the thick of it, blocks. */
    private static final double RANGE = 110;
    private static final int TRIES = 26;
    private static final float SIGHT = 70;

    /**
     * The dust as a whole: dark sheets this high over and under the plane for a look from above, upright ones along every second line of
     * the grid for a look from the side, thinning out upwards and downwards; the grid's cells are this wide, the camera in the middle.
     */
    private static final double[] SHEETS = {-34, -22, -11, 11, 22, 34};
    private static final int CELL = 12, DARK = 0x100D14;
    private static final double SHEET = 0.3, UPRIGHT = 0.3, TALL = 42;
    /** Thickness of the spokes at the corners of the cells, the first corner's x and z, cells along a side; none outside the rings. */
    private static float[] grid = {};
    private static double gridX, gridZ;
    private static int cells;

    private SpokeFx() {}

    static void tick() {
        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
        if (level == null || !SaturnRings.weightless(level)) cells = 0;
        if (level == null || mc.isPaused() || !SaturnRings.weightless(level)) return;
        RandomSource r = level.getRandom();
        Vec3 cam = mc.gameRenderer.mainCamera().position();
        int half = mc.options.getEffectiveRenderDistance() * 16 / CELL;
        cells = 2 * half;
        if (grid.length != (cells + 1) * (cells + 1)) grid = new float[(cells + 1) * (cells + 1)];
        gridX = (Math.floor(cam.x / CELL) - half) * CELL;
        gridZ = (Math.floor(cam.z / CELL) - half) * CELL;
        for (int i = 0; i < grid.length; i++) grid[i] = (float) Spokes.at(gridX + i / (cells + 1) * CELL, gridZ + i % (cells + 1) * CELL, level.getGameTime());
        for (int i = 0; i < TRIES; i++) {
            double a = r.nextDouble() * Mth.TWO_PI, d = RANGE * Math.sqrt(r.nextDouble()), x = cam.x + d * Math.cos(a), z = cam.z + d * Math.sin(a);
            if (d < 7 || r.nextDouble() > Spokes.at(x, z, level.getGameTime())) continue; // blown up right at the camera a billow fills the screen
            double y = RingTerrain.PLANE + Spokes.HEIGHT * 0.6 * Mth.clamp(r.nextGaussian() / 2, -1, 1);
            level.addAlwaysVisibleParticle(Content.SPOKE_DUST.get(), x, y, z, 0, 0, 0);
            if (r.nextInt(3) == 0) level.addAlwaysVisibleParticle(ParticleTypes.ELECTRIC_SPARK, x, y, z, r.nextGaussian() * 0.3, r.nextGaussian() * 0.3, r.nextGaussian() * 0.3);
        }
    }

    /** The sheets, out to where {@link RingSky} takes over. */
    static void submit(SubmitCustomGeometryEvent e) {
        if (cells == 0) return;
        Vec3 cam = e.getLevelRenderState().cameraRenderState.pos;
        e.getSubmitNodeCollector().submitCustomGeometry(e.getPoseStack(), SystemRenderer.SKY, (pose, vc) -> {
            for (int i = 0; i < cells; i++) for (int k = 0; k < cells; k++) {
                int a = i * (cells + 1) + k, b = a + cells + 1;
                if (grid[a] + grid[a + 1] + grid[b] + grid[b + 1] < 0.05f) continue;
                for (double y : SHEETS) {
                    corner(vc, pose, cam, i, k, y, SHEET);
                    corner(vc, pose, cam, i, k + 1, y, SHEET);
                    corner(vc, pose, cam, i + 1, k + 1, y, SHEET);
                    corner(vc, pose, cam, i + 1, k, y, SHEET);
                }
                for (int side = -1; side <= 1; side += 2) {
                    if (i % 2 == 0) upright(vc, pose, cam, i, k, i, k + 1, side * TALL);
                    if (k % 2 == 0) upright(vc, pose, cam, i, k, i + 1, k, side * TALL);
                }
            }
        });
    }

    /** Between two corners of the grid from the plane to {@code y} over it, where it is gone. */
    private static void upright(VertexConsumer vc, PoseStack.Pose pose, Vec3 cam, int i, int k, int i1, int k1, double y) {
        corner(vc, pose, cam, i, k, 0, UPRIGHT);
        corner(vc, pose, cam, i1, k1, 0, UPRIGHT);
        corner(vc, pose, cam, i1, k1, y, 0);
        corner(vc, pose, cam, i, k, y, 0);
    }

    private static void corner(VertexConsumer vc, PoseStack.Pose pose, Vec3 cam, int i, int k, double y, double strength) {
        double x = gridX + i * CELL - cam.x, z = gridZ + k * CELL - cam.z, up = RingTerrain.PLANE + y - cam.y, out = Math.hypot(x, z) / (cells / 2 * CELL);
        // clear right at the camera, where a sheet would show as a plane through the rocks
        double alpha = strength * grid[i * (cells + 1) + k] * Mth.clamp((1 - out) * 5, 0, 1) * Mth.clamp(Math.sqrt(x * x + up * up + z * z) / 40, 0, 1);
        SystemRenderer.vertex(vc, pose, x, up, z, 0.5, SystemRenderer.PLAIN + 0.5, ARGB.color((float) alpha, DARK));
    }

    /** How deep in a spoke the camera is, 0 to 1. */
    private static double depth(Vec3 cam) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || !SaturnRings.weightless(level)) return 0;
        return Spokes.at(cam.x, cam.z, level.getGameTime()) * Mth.clamp(1.6 - 1.6 * Math.abs(cam.y - RingTerrain.PLANE) / Spokes.HEIGHT, 0, 1);
    }

    /** After {@link RingSky#fog}, which takes all fog away. */
    static void fog(ViewportEvent.RenderFog e) {
        double s = depth(e.getCamera().position());
        if (s <= 0.05 || e.getType() != FogType.ATMOSPHERIC) return;
        var fog = e.getFogData();
        fog.environmentalStart = 0;
        fog.environmentalEnd = (float) (SIGHT / (s * s)); // far off at the rim, close in the middle
        fog.skyEnd = fog.environmentalEnd * 2;
    }

    static void fogColor(ViewportEvent.ComputeFogColor e) {
        float s = (float) depth(e.getCamera().position());
        if (s <= 0.05) return;
        e.setRed(Mth.lerp(s, e.getRed(), 0.10f));
        e.setGreen(Mth.lerp(s, e.getGreen(), 0.095f));
        e.setBlue(Mth.lerp(s, e.getBlue(), 0.12f));
    }
}
