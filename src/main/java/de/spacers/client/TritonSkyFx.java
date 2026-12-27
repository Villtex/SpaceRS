package de.spacers.client;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.client.SaturnSkyFx.Brush;
import de.spacers.life.Heat;
import de.spacers.mob.SeaSon;
import de.spacers.world.Triton;
import de.spacers.world.TritonGeysers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/**
 * What one sees and hears of Triton's thin air (docs/planeten/triton.md): a faint blue haze along the horizon, and the geysers ({@link TritonGeysers}, {@link Triton.Jet}):
 * dark columns that bend at a right angle high up, drawn as sheets of billowing dust that turn to the eye. No fog dims them, and what lies beyond the loaded
 * land is drawn in front of the far plane, so the columns show from far over the horizon of blocks.
 */
final class TritonSkyFx {
    private static final RenderType PLUME = SystemRenderer.type("spacers_triton_plume", SystemRenderer.PIPELINE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "textures/celestial/plume.png"), true);
    /** The great columns are seen from this far, the small ones and one's own from as far as that, blocks. */
    private static final double FAR = 3_200, NEAR = 700;
    /** Colours of the gas: at the vent, where it is ice more than dust, and of the dust, on the sunny side and away from the sun. */
    private static final float[] ICE = {1, 0.95f, 0.94f}, DUST = {0.62f, 0.53f, 0.50f}, HAZE = {0.42f, 0.53f, 0.72f};
    /** The haze: degrees over the horizon, and how thick it is there. */
    private static final double[] HAZE_UP = {-40, -3, 0, 1.2, 3, 6, 11}, HAZE_THICK = {0.9, 0.9, 0.8, 0.55, 0.28, 0.1, 0};
    /** Across a sheet: where its rows of corners lie and how thick the gas is there. */
    private static final double[] ACROSS = {-1, -0.72, -0.25, 0.25, 0.72, 1}, THICK = {0, 0.75, 1, 1, 0.75, 0};
    /** Bend between column and plume, blocks. */
    private static final double BEND = 16;

    private TritonSkyFx() {}

    static void receive(Triton.Blow blow) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level != null) blow.receive(level);
    }

    /** A point on the middle line of the gas: where, half width, how thick (0–1), how much ice is in it (0–1). */
    private record Knot(Vec3 at, double wide, double thick, double ice) {}

    static void submit(SpaceRSClient.Submission e) {
        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
        if (level == null || level.dimension() != Triton.DIMENSION && Triton.jets(level).isEmpty()) return;
        var camera = e.levelState().cameraRenderState;
        Vec3 cam = camera.pos;
        double far = camera.depthFar, time = level.getGameTime() + mc.getDeltaTracker().getGameTimeDeltaPartialTick(false), day = Heat.daylight(level);
        if (level.dimension() == Triton.DIMENSION) {
            float haze = (float) (0.42 * (0.12 + 0.88 * day) * Mth.clamp(1.3 - cam.y / 420, 0, 1));
            if (haze > 0.01) e.collector().order(-8).submitCustomGeometry(e.poseStack(), SystemRenderer.SKY, (pose, vc) -> haze(new Brush(vc, pose, far, haze, null)));
        }
        cracks(e, level, cam, mc.getDeltaTracker().getGameTimeDeltaPartialTick(false));
        List<List<Knot>> gas = new ArrayList<>();
        if (level.dimension() == Triton.DIMENSION) for (TritonGeysers.Vent v : TritonGeysers.alive(cam.x, cam.z, FAR)) {
            double s = v.strength(day, time), d = Math.hypot(v.x() - cam.x, v.z() - cam.z);
            if (s < 0.02 || !v.great() && d > NEAR) continue;
            Vec3 at = new Vec3(v.x() + 0.5, TritonGeysers.GROUND - 0.7 * v.deep(), v.z() + 0.5);
            double fade = Mth.clamp((v.great() ? FAR : NEAR) / 100 - d / 100, 0, 1) * Math.min(1, 1.6 * s);
            if (v.great()) great(gas, v, at, fade, time);
            else gas.add(fountain(at, v.r(), 0.7 * v.deep() + TritonGeysers.SMALL * s, fade));
        }
        for (Triton.Jet j : Triton.jets(level)) {
            double left = j.until() - time, on = Triton.JET_TIME - left;
            if (left > 0) gas.add(fountain(Vec3.atBottomCenterOf(j.at()), Triton.JET_R, Triton.JET_HIGH * Mth.clamp(on / 25, 0.05, 1), Mth.clamp(left / 60, 0, 1)));
        }
        if (gas.isEmpty()) return;
        gas.sort(Comparator.comparingDouble((List<Knot> g) -> g.get(0).at.distanceToSqr(cam)).reversed());
        float light = (float) (0.22 + 0.78 * day);
        e.collector().order(1).submitCustomGeometry(e.poseStack(), PLUME, (pose, vc) -> gas.forEach(g -> {
            for (int layer = 0; layer < 3; layer++) sheet(vc, pose, g, cam, far, time, layer, light);
        }));
    }

    private static final int PIECES = 96;

    /** The calls of Neptune's son ({@link SeaSon}) run through his ice as white cracks; a ring that draws in shows where he will come down. */
    private static void cracks(SpaceRSClient.Submission e, ClientLevel level, Vec3 cam, float partial) {
        for (Entity at : level.entitiesForRendering()) {
            if (!(at instanceof SeaSon son)) continue;
            Vec3 mid = son.middle().subtract(cam);
            for (int i = 0; i < SeaSon.RINGS; i++) crack(e, mid, son.ring(i, partial), 3.4, 0xFFE6F6FF, i);
            crack(e, new Vec3(son.getX() - cam.x, mid.y, son.getZ() - cam.z), son.mark(partial), 1.1, 0xFFFF7A5A, 7);
        }
    }

    /** A jagged ring lying on the ice, bright in front, with splits running back from it. */
    private static void crack(SpaceRSClient.Submission e, Vec3 mid, double r, double wide, int color, int seed) {
        if (r <= 0) return;
        e.collector().order(1).submitCustomGeometry(e.poseStack(), SystemRenderer.GLOW, (pose, vc) -> {
            for (int k = 0; k < PIECES; k++) for (int[] c : new int[][] {{k, 0}, {k, 1}, {k + 1, 1}, {k + 1, 0}}) {
                int n = c[0] % PIECES;
                double a = 2 * Math.PI * n / PIECES, jag = Mth.frac(Math.sin(n * 12.9898 + seed * 78.233) * 43758.5453), out = c[1] == 1 ? r + 0.35 * jag : Math.max(0, r - wide * (0.25 + 1.4 * jag * jag));
                SystemRenderer.vertex(vc, pose, mid.x + out * Math.cos(a), mid.y + 0.07, mid.z + out * Math.sin(a), 0.5, SystemRenderer.PLAIN + 0.5, c[1] == 1 ? color : color & 0xFFFFFF | 0x18000000);
            }
        });
    }

    /** From below the edge of the loaded land up to where the black begins. */
    private static void haze(Brush brush) {
        for (int i = 0; i < 48; i++) for (int k = 0; k < HAZE_UP.length - 1; k++) for (int[] q : new int[][] {{i, k}, {i, k + 1}, {i + 1, k + 1}, {i + 1, k}}) {
            double a = 2 * Math.PI * q[0] / 48, h = Math.toRadians(HAZE_UP[q[1]]);
            brush.sky(Math.cos(a) * Math.cos(h), Math.sin(h), Math.sin(a) * Math.cos(h), 0.5, SystemRenderer.PLAIN, ARGB.colorFromFloat((float) (brush.alpha() * HAZE_THICK[q[1]]), HAZE[0], HAZE[1], HAZE[2]));
        }
    }

    /** Column, bend and plume of a great geyser, and the dust sinking from the plume's end. */
    private static void great(List<List<Knot>> gas, TritonGeysers.Vent v, Vec3 at, double fade, double time) {
        List<Knot> main = new ArrayList<>();
        double top = TritonGeysers.TOP, foot = at.y;
        for (int i = 0; i <= 14; i++) {
            double y = Mth.lerp(i / 14.0, foot, top - BEND);
            main.add(new Knot(new Vec3(at.x + sway(y, time), y, at.z + sway(y + 90, time)), TritonGeysers.wide(v.r(), y), fade, Mth.clamp(1 - (y - foot) / 45, 0, 1)));
        }
        double wide = TritonGeysers.wide(v.r(), top);
        for (int i = 1; i <= 4; i++) {
            double a = Math.PI / 8 * i;
            main.add(new Knot(new Vec3(at.x - BEND * (1 - Math.cos(a)), top - BEND * (1 - Math.sin(a)), at.z), wide + i, fade, 0));
        }
        for (int i = 1; i <= 12; i++) {
            double k = i / 12.0, west = BEND + k * (TritonGeysers.PLUME - BEND);
            main.add(new Knot(new Vec3(at.x - west, top + 2 * sway(west, time), at.z + 2 * sway(west + 40, time)), wide + 4 + 13 * k, fade * Math.min(1, 3 * (1 - k)), 0));
        }
        gas.add(main);
        for (int s = 0; s < 4; s++) { // a curtain of dust under the plume's end
            double west = TritonGeysers.SINKS + 14 + 19 * s, side = 7 * Math.sin(2.4 * s);
            List<Knot> fall = new ArrayList<>();
            for (int i = 0; i <= 8; i++) {
                double y = Mth.lerp(i / 8.0, top + 16, TritonGeysers.GROUND - 6);
                fall.add(new Knot(new Vec3(at.x - west - 0.05 * (top - y), y, at.z + side + 1.5 * sway(y, time)), 13, i == 0 ? 0 : 0.42 * fade * Mth.clamp(1.1 - i / 9.0, 0, 1), 0));
            }
            gas.add(fall);
        }
    }

    private static double sway(double along, double time) {
        return 0.9 * Math.sin(along / 23 - time / 31) + 0.5 * Math.sin(along / 9 - time / 13);
    }

    /** A small geyser: a stem that spreads into a crown and thins out. */
    private static List<Knot> fountain(Vec3 at, double r, double high, double fade) {
        List<Knot> out = new ArrayList<>();
        for (int i = 0; i <= 10; i++) {
            double k = i / 10.0;
            out.add(new Knot(at.add(0, high * k * (1 + 0.12 * k), 0), r * (1 + 0.6 * k + 2.4 * k * k * k), fade * Mth.clamp(2.2 * (1 - k), 0, 1), 1 - 0.6 * k));
        }
        return out;
    }

    /** One layer of a sheet along {@code g}, turned to the eye; the dust on it runs along with the gas, each layer at its own pace. */
    private static void sheet(VertexConsumer vc, PoseStack.Pose pose, List<Knot> g, Vec3 cam, double far, double time, int layer, float light) {
        double tile = 58 + 23 * layer, run = -time * (0.75 + 0.2 * layer) / tile, grow = 1.18 - 0.16 * layer, along = 0;
        boolean falls = g.get(0).at.y > g.get(g.size() - 1).at.y;
        if (falls) run *= 0.4;
        double[][] last = null;
        for (int i = 0; i < g.size(); i++) {
            Knot k = g.get(i);
            Vec3 dir = g.get(Math.min(i + 1, g.size() - 1)).at.subtract(g.get(Math.max(i - 1, 0)).at).normalize(), to = k.at.subtract(cam), side = dir.cross(to);
            double off = side.length(); // from the middle line to the eye
            side = off < 1e-3 ? new Vec3(0, 0, 1) : side.scale(1 / off);
            if (i > 0) along += k.at.distanceTo(g.get(i - 1).at);
            double sun = side.x > 0 ? 1 : -1; // which edge looks east; the sun is never far from the line east to west
            double thick = k.thick * (0.9 - 0.12 * layer) * Mth.clamp(1.5 * off / Math.max(1, k.wide) - 1, 0, 1); // not from inside: a sheet would turn on its heel there
            double[][] row = new double[ACROSS.length][];
            for (int c = 0; c < ACROSS.length; c++) {
                Vec3 p = to.add(side.scale(ACROSS[c] * k.wide * grow));
                double near = Math.min(1, 0.88 * far / p.length()), lit = Math.min(1, light * (0.78 + 0.22 * Math.abs(ACROSS[c]) + 0.1 * sun * ACROSS[c]));
                row[c] = new double[] {p.x * near, p.y * near, p.z * near, 0.5 + 0.5 * ACROSS[c] * Math.max(1, k.wide / 9) + 0.37 * layer, along / tile + run, thick * THICK[c],
                        lit * Mth.lerp(k.ice, DUST[0], ICE[0]), lit * Mth.lerp(k.ice, DUST[1], ICE[1]), lit * Mth.lerp(k.ice, DUST[2], ICE[2])};
            }
            if (last != null) for (int c = 0; c < ACROSS.length - 1; c++) for (double[] q : new double[][] {last[c], last[c + 1], row[c + 1], row[c]})
                vc.addVertex(pose, (float) q[0], (float) q[1], (float) q[2]).setUv((float) q[3], (float) q[4]).setColor(ARGB.colorFromFloat((float) q[5], (float) q[6], (float) q[7], (float) q[8]));
            last = row;
        }
    }

    // --- close by ---

    private static Roar roar;

    static void tick() {
        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
        if (mc.isPaused()) return;
        if (level == null || level.dimension() != Triton.DIMENSION && Triton.jets(level).isEmpty()) return;
        Vec3 cam = mc.gameRenderer.mainCamera().position();
        if (Roar.loudest(level, cam) != null && (roar == null || !mc.getSoundManager().isActive(roar))) mc.getSoundManager().play(roar = new Roar());
        RandomSource random = level.getRandom();
        for (int i = 0; i < 16; i++) { // grains flying past whoever is in the gas or beside it
            double x = cam.x + 9 * (random.nextDouble() * 2 - 1), y = cam.y + 7 * (random.nextDouble() * 2 - 1), z = cam.z + 9 * (random.nextDouble() * 2 - 1);
            var f = Triton.flow(level, x, y, z);
            if (f != null) level.addParticle(f.y < 0 ? ParticleTypes.ASH : random.nextInt(3) == 0 ? ParticleTypes.CLOUD : ParticleTypes.WHITE_ASH, x, y, z, 0.8 * f.x, 0.8 * f.y, 0.8 * f.z);
        }
    }

    /** The roar of the loudest geyser round the camera, heard from the nearest point of its column. */
    private static final class Roar extends AbstractTickableSoundInstance {
        private Roar() {
            super(Content.GEYSER_SOUND.get(), SoundSource.WEATHER, RandomSource.create());
            looping = true;
            volume = 0.01f;
            place(Minecraft.getInstance().level, Minecraft.getInstance().gameRenderer.mainCamera().position());
        }

        /** {x, y, z, loudness} or null where all is quiet. */
        private static double @org.jspecify.annotations.Nullable [] loudest(ClientLevel level, Vec3 cam) {
            double[] best = null;
            double most = 0, day = Heat.daylight(level), time = level.getGameTime();
            if (level.dimension() == Triton.DIMENSION) for (TritonGeysers.Vent v : TritonGeysers.alive(cam.x, cam.z, 160)) {
                double loud = v.strength(day, time) * (v.great() ? 6 : 2.5), y = Mth.clamp(cam.y, TritonGeysers.GROUND, v.top()), near = loud / (8 + cam.distanceTo(new Vec3(v.x(), y, v.z())));
                if (near > most) {
                    most = near;
                    best = new double[] {v.x(), y, v.z(), loud};
                }
            }
            for (Triton.Jet j : Triton.jets(level)) {
                double y = Mth.clamp(cam.y, j.at().getY(), j.at().getY() + Triton.JET_HIGH), near = 2.5 / (8 + cam.distanceTo(new Vec3(j.at().getX(), y, j.at().getZ())));
                if (j.until() > time && near > most) {
                    most = near;
                    best = new double[] {j.at().getX(), y, j.at().getZ(), 2.5};
                }
            }
            return best;
        }

        private boolean place(ClientLevel level, Vec3 cam) {
            double[] at = level == null ? null : loudest(level, cam);
            if (at != null) {
                x = at[0];
                y = at[1];
                z = at[2];
            }
            volume += ((at == null ? 0 : (float) at[3]) - volume) * 0.1f;
            return at != null || volume > 0.02f;
        }

        @Override
        public boolean canStartSilent() {
            return true;
        }

        @Override
        public void tick() {
            if (!place(Minecraft.getInstance().level, Minecraft.getInstance().gameRenderer.mainCamera().position())) stop();
        }
    }
}
