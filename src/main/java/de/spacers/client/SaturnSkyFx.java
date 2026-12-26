package de.spacers.client;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.joml.Vector3d;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.world.MarsTerrain;
import de.spacers.world.Saturn;
import de.spacers.world.SaturnAir;
import de.spacers.world.Wind;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * What one sees on Saturn ({@link SaturnAir}, docs/planeten/saturn.md, Teil 13zu). Over the haze: the ring as an arc from horizon to
 * horizon, dark where the planet's shadow falls on it at night, and the golden cloud tops out to the horizon with the ring's shadow in
 * stripes over the south; at the pole the hexagon sunk into them, six straight walls round a blue-green floor and the eye in its middle.
 * In the clouds: fog in the colour of the layer. Far down it rains liquid helium.
 */
final class SaturnSkyFx {
    /** Keyframes of the fog from the top down: y, sight in blocks; colours in {@link #LAYERS}. */
    private static final double[][] KEYS = {{850, 60}, {660, 48}, {640, 36}, {490, 36}, {470, 26}, {330, 26}, {310, 20}, {200, 20}, {180, 32}, {80, 28}, {60, 10}};
    private static final float[] GOLD = {0.90f, 0.75f, 0.48f}, BAND = {0.79f, 0.60f, 0.35f}, AMMONIA = {0.93f, 0.87f, 0.74f}, BROWN = {0.52f, 0.34f, 0.19f},
            WATER = {0.25f, 0.28f, 0.35f}, RAIN = {0.17f, 0.13f, 0.22f}, FLOOR = {0.45f, 0.17f, 0.05f}, HORIZON = {1.0f, 0.88f, 0.64f},
            HEXAGON = {0.36f, 0.62f, 0.58f}, DEEP = {0.13f, 0.30f, 0.35f}, SHAFT = {0.03f, 0.08f, 0.11f};
    /** Colour of the fog at each key; {@code null}: the haze, by latitude. */
    private static final float[][] LAYERS = {null, null, AMMONIA, AMMONIA, BROWN, BROWN, WATER, WATER, RAIN, RAIN, FLOOR};
    /** The drawn cloud tops lie this far down in the fog that begins there, so nobody sees them close by. */
    private static final double SINK = 15, DECK = SaturnAir.TOP - SINK, PIT = SaturnAir.PIT - SINK, SHAFT_Y = SaturnAir.SHAFT - SINK;
    /** The mesh of the tops: rays round the view (the hexagon's corners get their own), steps along each up to the hexagon and past it, how far out it reaches. */
    private static final int AROUND = 108, NEAR = 10, FAR = 24;
    private static final double HORIZON_AT = 60_000;
    /** From this far the hexagon is out of sight. */
    private static final double SEEN = 15_000;
    /** The clouds drift this fast, in the walls of the hexagon that fast, blocks per tick. */
    private static final double DRIFT = 0.5, JET = 1.4;
    /** Wisps on the sheets of clouds: a tiling picture in two sizes, blocks a tile; each fades out where the view gets flatter than the first slope, down to the second. */
    static final RenderType WISPS = SystemRenderer.type("spacers_saturn_wisps", SystemRenderer.PIPELINE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "textures/celestial/wisps.png"), true);
    static final double[][] TILES = {{260, 0.25, 0.07}, {1_700, 0.09, 0.018}};
    private static final int DROPS = 40;
    private static final double REACH = 16;

    /** This frame: 0 by noon … as vanilla turns the sun, radians; and the time in ticks. */
    private static double sunAngle, time;

    private SaturnSkyFx() {}

    private static boolean here() {
        ClientLevel level = Minecraft.getInstance().level;
        return level != null && level.dimension() == Saturn.DIMENSION;
    }

    // ---------------------------------------------------------------- in the clouds

    /** How bright the clouds are at p: by day, at night by the ring's light, and less and less far down. */
    private static float light(double z, double y) {
        double day = Mth.smoothstep(Mth.clamp((float) (Math.cos(sunAngle) + 0.2) / 0.5f, 0, 1));
        return (float) (Mth.lerp(day, 0.07 + 0.16 * SaturnAir.ringLight(z), 1 - 0.45 * SaturnAir.ringShadow(z, sunAngle)) * SaturnAir.light(y));
    }

    /** Colour of the haze at z: the bands only shimmer through. */
    private static float[] haze(double z) {
        return mix(GOLD, BAND, (float) (0.5 + 0.5 * Math.cos(z * 2 * Math.PI / 3_400)) * 0.7f);
    }

    /** The keyframe over y, and in the fraction how far down it is to the next one. */
    private static double key(double y) {
        int i = 0;
        while (i < KEYS.length - 2 && y < KEYS[i + 1][0]) i++;
        return i + Mth.clamp((KEYS[i][0] - y) / (KEYS[i][0] - KEYS[i + 1][0]), 0, 0.9999);
    }

    /** Colour of the fog at p. */
    static float[] color(Vec3 p) {
        double key = key(p.y);
        int i = (int) key;
        float t = (float) (key - i);
        float[] haze = haze(p.z), c = mix(LAYERS[i] == null ? haze : LAYERS[i], LAYERS[i + 1] == null ? haze : LAYERS[i + 1], t);
        float in = (float) Mth.clamp(-SaturnAir.hexagon(p.x, p.z) / 60, 0, 1); // blue-green in the hexagon, down to the water clouds
        c = mix(c, mix(HEXAGON, DEEP, (float) Mth.clamp((SaturnAir.PIT - p.y) / 200, 0, 1)), in * (float) Mth.clamp((p.y - 220) / 120, 0, 1));
        float glow = (float) Mth.clamp((90 - p.y) / 20, 0, 1); // the pressure floor glows by itself
        return scale(c, Mth.lerp(glow, light(p.z, p.y), 1));
    }

    static float[] mix(float[] from, float[] to, float t) {
        return new float[] {Mth.lerp(t, from[0], to[0]), Mth.lerp(t, from[1], to[1]), Mth.lerp(t, from[2], to[2])};
    }

    static float[] scale(float[] c, float f) {
        return new float[] {c[0] * f, c[1] * f, c[2] * f};
    }

    /** Smooth noise, −1 to 1. */
    static double swirl(double x, double z) {
        return MarsTerrain.noise(x, z, 0x636C6F7564L);
    }

    /** The same round a circle without a seam: about {@code size} spots round it at {@code angle}, {@code across} the other way. */
    static double swirls(double angle, double size, double across) {
        double x = size / 2 * Math.cos(angle), z = size / 2 * Math.sin(angle);
        return 0.5 * (swirl(x + 100, z + across) + swirl(x - across, z - 100));
    }

    static void fog(SpaceRSClient.Fog e) {
        if (!here() || e.type() != FogType.ATMOSPHERIC) return;
        Vec3 p = e.camera().position();
        float s = (float) SaturnAir.clouds(p.x, p.z, p.y);
        if (s <= 0) return;
        double key = key(p.y);
        float sight = (float) Mth.lerp(key % 1, KEYS[(int) key][1], KEYS[(int) key + 1][1]);
        var fog = e.data();
        fog.environmentalEnd = Mth.lerp(s, fog.environmentalEnd, sight);
        fog.environmentalStart = Mth.lerp(s, fog.environmentalStart, 0);
        fog.skyEnd = Mth.lerp(s, fog.skyEnd, 0); // the black sky would show through overhead
        fog.cloudEnd = Mth.lerp(s, fog.cloudEnd, sight);
    }

    static void fogColor(SpaceRSClient.Fog e) {
        if (!here()) return;
        Vec3 p = e.camera().position();
        float s = (float) SaturnAir.clouds(p.x, p.z, p.y);
        float[] c = color(p);
        e.color().x = Mth.lerp(s, e.color().x, c[0]);
        e.color().y = Mth.lerp(s, e.color().y, c[1]);
        e.color().z = Mth.lerp(s, e.color().z, c[2]);
    }

    // ---------------------------------------------------------------- over the clouds

    static void extract(SpaceRSClient.Extraction e) {
        if (!here()) return;
        float partial = e.deltaTracker().getGameTimeDeltaPartialTick(false);
        sunAngle = Math.toRadians(e.camera().attributeProbe().getValue(EnvironmentAttributes.SUN_ANGLE, partial));
        time = e.level().getGameTime() + partial;
    }

    /**
     * The painter: corners given from the camera, all pushed out to the far plane, so ships and buildings stay in front; what comes last covers
     * what came before. {@code sight}: down to 0 in blindness and darkness. {@code tile}: paints the wisps of that size over the sheets instead of the sheets themselves.
     */
    record Brush(VertexConsumer vc, PoseStack.Pose pose, double far, float alpha, float sight, double @Nullable [] tile) {
        Brush(VertexConsumer vc, PoseStack.Pose pose, double far, float alpha, double @Nullable [] tile) {
            this(vc, pose, far, alpha, SystemRenderer.sight(), tile);
        }

        void corner(double x, double y, double z, double u, double v, int color) {
            double s = far / Math.max(1e-3, Math.sqrt(x * x + y * y + z * z));
            vc.addVertex(pose, (float) (x * s), (float) (y * s), (float) (z * s)).setUv((float) u, (float) v).setColor(ARGB.scaleRGB(color, sight));
        }

        /** A plain white pixel or the ring from the sky's atlas. */
        void sky(double x, double y, double z, double u, int row, int color) {
            corner(x, y, z, u, (row + 0.5) / SystemRenderer.ROWS, color);
        }

        /** A sheet of corners (x, y, z from the camera, red, green, blue, place along and across the wisps in blocks), painted from the end of the second index to its start. */
        void sheet(double[][][] at) {
            for (int k = at[0].length - 2; k >= 0; k--)
                for (int i = 0; i < at.length - 1; i++) {
                    double[][] quad = {at[i][k], at[i][k + 1], at[i + 1][k + 1], at[i + 1][k]};
                    if (tile == null) {
                        for (double[] c : quad) sky(c[0], c[1], c[2], 0.5, SystemRenderer.PLAIN, color(c, 0, 1, alpha));
                    } else if (quad[0].length > 6 && fade(quad[0]) + fade(quad[1]) + fade(quad[2]) + fade(quad[3]) > 0) {
                        for (double[] c : quad) corner(c[0], c[1], c[2], c[6] / tile[0], c[7] / tile[0], color(c, 0.18, 1.1, alpha * fade(c)));
                    }
                }
        }

        /** How well the wisps show at a corner: not where one looks along the sheet, there they would flicker. */
        private double fade(double[] c) {
            double steep = Math.abs(c[1]) / Math.max(1e-6, Math.sqrt(c[0] * c[0] + c[2] * c[2]));
            return 0.6 * Mth.clamp((steep - tile[2]) / (tile[1] - tile[2]), 0, 1);
        }

        private static int color(double[] c, double add, double times, double alpha) {
            double bright = Math.max(c[3], Math.max(c[4], c[5])) * add;
            return ARGB.colorFromFloat((float) alpha, (float) Math.clamp(c[3] * times + bright, 0, 1), (float) Math.clamp(c[4] * times + bright, 0, 1), (float) Math.clamp(c[5] * times + bright, 0, 1));
        }
    }

    static void submit(SpaceRSClient.Submission e) {
        var camera = e.levelState().cameraRenderState;
        Vec3 p = camera.pos;
        float clear = here() ? 1 - (float) SaturnAir.clouds(p.x, p.z, p.y) : 0;
        if (clear <= 0) return;
        double far = 0.92 * camera.depthFar;
        boolean hole = Math.hypot(p.x - SaturnAir.HEX_X, p.z - SaturnAir.HEX_Z) < SEEN, inside = SaturnAir.hexagon(p.x, p.z) < 0;
        List<double[][][]> pit = hole ? hexagon(p) : List.of(), tops = !inside || p.y > DECK + SaturnAir.RIM ? tops(p, hole) : List.of();
        e.collector().order(-4).submitCustomGeometry(e.poseStack(), SystemRenderer.SKY, (pose, vc) -> {
            Brush brush = new Brush(vc, pose, far, clear, null);
            ring(brush, p.z);
            limb(brush, scale(HORIZON, light(p.z, p.y)));
            pit.forEach(brush::sheet);
        });
        wisps(e, -3, pit, far, clear);
        e.collector().order(-2).submitCustomGeometry(e.poseStack(), SystemRenderer.SKY, (pose, vc) -> tops.forEach(new Brush(vc, pose, far, clear, null)::sheet));
        wisps(e, -1, tops, far, clear);
    }

    static void wisps(SpaceRSClient.Submission e, int order, List<double[][][]> sheets, double far, float clear) {
        e.collector().order(order).submitCustomGeometry(e.poseStack(), WISPS, (pose, vc) -> {
            for (double[] tile : TILES) sheets.forEach(new Brush(vc, pose, far, clear, tile)::sheet);
        });
    }

    /** The ring over the sky: its bands from the atlas, brighter from the north, where the sun shines on it; at night the planet's shadow bites a piece out of its middle. */
    private static void ring(Brush brush, double z) {
        int steps = 288, bands = 16;
        Vector3d sun = SaturnAir.sun(sunAngle);
        double side = z < 0 ? 0.95 : 0.6;
        for (int i = 0; i < steps; i++)
            for (int k = 0; k < bands; k++) {
                int t = i < steps / 2 ? 0 : 1; // a quad is split across its corners: mirrored here, so the shadow has the same edge on both sides
                double[][] corner = {{i + t, k}, {i + t, k + 1}, {i + 1 - t, k + 1}, {i + 1 - t, k}};
                Vector3d[] at = new Vector3d[4];
                boolean up = false;
                for (int c = 0; c < 4; c++) {
                    at[c] = SaturnAir.ringInSky(z, radius(corner[c][1] / bands), 2 * Math.PI * corner[c][0] / steps);
                    up |= at[c].y > 0;
                }
                if (!up) continue;
                for (int c = 0; c < 4; c++) {
                    double r = radius(corner[c][1] / bands), a = 2 * Math.PI * corner[c][0] / steps;
                    Vector3d q = new Vector3d(r * Math.cos(a), r * Math.sin(a), 0);
                    double along = q.dot(sun), away = Math.sqrt(Math.max(0, q.lengthSquared() - along * along)), lit = along >= 0 ? 1 : Mth.clamp((away - 0.97) / 0.06, 0, 1);
                    brush.sky(at[c].x, at[c].y, at[c].z, Mth.clamp(corner[c][1] / bands, 0.0005, 0.9995), SystemRenderer.RING, ARGB.color(brush.alpha, ARGB.gray((float) (0.04 + side * 0.96 * lit))));
                }
            }
    }

    private static double radius(double across) {
        return Mth.lerp(across, SaturnAir.RING_IN, SaturnAir.RING_OUT);
    }

    /** The glow of the air over the horizon, in colour {@code c}. */
    static void limb(Brush brush, float[] c) {
        double[] up = {-3, 0, 2.5, 7, 16}, strength = {0.75, 0.75, 0.35, 0.12, 0};
        for (int i = 0; i < 48; i++)
            for (int k = 0; k < up.length - 1; k++)
                for (int[] q : new int[][] {{i, k}, {i, k + 1}, {i + 1, k + 1}, {i + 1, k}}) {
                    double a = 2 * Math.PI * q[0] / 48, h = Math.toRadians(up[q[1]]);
                    brush.sky(Math.cos(a) * Math.cos(h), Math.sin(h), Math.sin(a) * Math.cos(h), 0.5, SystemRenderer.PLAIN, ARGB.colorFromFloat((float) (brush.alpha * strength[q[1]]), c[0], c[1], c[2]));
                }
    }

    /**
     * The golden tops out to the horizon, but for the hexagon: on every ray from under the camera a sheet up to its near wall and one
     * from its far wall on, painted from far to near.
     */
    private static List<double[][][]> tops(Vec3 p, boolean hole) {
        double[] rays = new double[AROUND + (hole ? 6 : 0)];
        for (int i = 0; i < AROUND; i++) rays[i] = 2 * Math.PI * i / AROUND;
        for (int i = AROUND; i < rays.length; i++) { // the corners get rays of their own, so the edges between them come out straight
            double a = Math.toRadians(60 * i), r = SaturnAir.HEX / Math.cos(Math.PI / 6);
            rays[i] = Mth.positiveModulo(Math.atan2(SaturnAir.HEX_Z + r * Math.sin(a) - p.z, SaturnAir.HEX_X + r * Math.cos(a) - p.x), 2 * Math.PI);
        }
        Arrays.sort(rays);
        double over = Math.max(4, p.y - DECK);
        double[][][] near = new double[rays.length + 1][][], far = new double[rays.length + 1][][];
        for (int i = 0; i < rays.length; i++) {
            double dx = Math.cos(rays[i]), dz = Math.sin(rays[i]), in = 0, out = Double.MAX_VALUE;
            double along = Math.max(0, (SaturnAir.HEX_X - p.x) * dx + (SaturnAir.HEX_Z - p.z) * dz);
            for (int k = 0; k < 6 && hole; k++) {
                double nx = SaturnAir.WALL_X[k], nz = SaturnAir.WALL_Z[k], left = SaturnAir.HEX - (p.x - SaturnAir.HEX_X) * nx - (p.z - SaturnAir.HEX_Z) * nz, speed = dx * nx + dz * nz;
                if (speed > 1e-9) out = Math.min(out, left / speed);
                else if (speed < -1e-9) in = Math.max(in, left / speed);
                else if (left < 0) out = -1;
            }
            if (!hole || out <= in) in = out = hole ? along : 0; // it misses the hexagon
            near[i] = ray(p, dx, dz, 0, in, over, NEAR);
            far[i] = ray(p, dx, dz, out, HORIZON_AT, over, FAR);
        }
        near[rays.length] = near[0];
        far[rays.length] = far[0];
        return List.of(far, near);
    }

    /** Corners of the tops along a ray from {@code from} to {@code to} blocks out, evenly in the view and denser towards the horizon. */
    private static double[][] ray(Vec3 p, double dx, double dz, double from, double to, double over, int steps) {
        double[][] at = new double[steps + 1][];
        double a = Math.atan2(over, from), b = Math.atan2(over, to);
        for (int k = 0; k <= steps; k++) {
            double out = k == 0 ? from : k == steps ? to : over / Math.tan(Mth.lerp(1 - Math.pow(1 - (double) k / steps, 2), a, b)), x = p.x + dx * out, z = p.z + dz * out;
            // billows: small ones close by, great ones further out; none at the edge of the hexagon
            double flow = x - DRIFT * time, small = swirl(flow / 85, z / 50) * Mth.clamp(1 - out / 900, 0, 1), great = swirl(flow / 520, z / 230) * Mth.clamp(1.3 - out / 9_000, 0, 1);
            double wall = SaturnAir.hexagon(x, z), rise = wall <= 0 ? SaturnAir.RIM : SaturnAir.top(x, z) - SaturnAir.TOP, lift = (10 * small + 26 * great) * Mth.clamp(wall / 250, 0, 1) * Mth.clamp(over / 60, 0, 1);
            float[] c = scale(haze(z), (float) (light(z, DECK) * (1 + 0.13 * small + 0.2 * great)));
            c = mix(c, scale(HORIZON, light(z, DECK)), (float) Mth.clamp((out - 2_500) / 40_000, 0, 1) * 0.75f);
            at[k] = new double[] {dx * out, rise + lift - over, dz * out, c[0], c[1], c[2], dx * out + from(p.x - DRIFT * time), dz * out + from(p.z)};
        }
        return at;
    }

    /** A place along the wisps, whole tiles taken off, so floats stay fine enough. */
    static double from(double blocks) {
        return blocks % (TILES[0][0] * TILES[1][0]);
    }

    /** The hexagon sunk into the tops: the walls that face the camera, the shaft of the eye and the floor with the eye in it. */
    private static List<double[][][]> hexagon(Vec3 p) {
        List<double[][][]> sheets = new ArrayList<>();
        double x0 = SaturnAir.HEX_X - p.x, z0 = SaturnAir.HEX_Z - p.z, half = SaturnAir.HEX * Math.tan(Math.PI / 6), sunX = -Math.sin(sunAngle);
        float light = light(SaturnAir.HEX_Z, DECK);
        for (int k = 0; k < 6; k++) {
            double nx = SaturnAir.WALL_X[k], nz = SaturnAir.WALL_Z[k];
            if (-x0 * nx - z0 * nz >= SaturnAir.HEX) continue; // seen from behind: the tops cover it
            double[][][] wall = new double[49][11][];
            for (int i = 0; i <= 48; i++)
                for (int j = 0; j <= 10; j++) {
                    double s = half * (i / 24.0 - 1), down = j / 10.0, y = Mth.lerp(down, DECK + SaturnAir.RIM, PIT);
                    double streak = swirl((s - JET * time) / 210 + 40 * k, y / 26) + 0.5 * swirl((s - JET * time) / 70 + 90 * k, y / 11);
                    float[] c = mix(mix(GOLD, BROWN, (float) (0.45 * down)), HEXAGON, (float) (0.75 * down * down));
                    c = scale(c, (float) (light * (0.74 - 0.24 * nx * sunX - 0.1 * down + 0.16 * streak)));
                    wall[i][j] = new double[] {x0 + nx * SaturnAir.HEX + nz * s, y - p.y, z0 + nz * SaturnAir.HEX - nx * s, c[0], c[1], c[2], from(s - JET * time), 2 * y + 577 * k};
                }
            sheets.add(wall);
        }
        int round = 96;
        if (p.y > SHAFT_Y) {
            double[][][] bottom = new double[round + 1][4][], shaft = new double[round + 1][9][];
            for (int i = 0; i <= round; i++) {
                double a = 2 * Math.PI * (i % round) / round, cos = Math.cos(a), sin = Math.sin(a);
                for (int j = 0; j < 4; j++) {
                    double r = (SaturnAir.EYE + 4) * (3 - j) / 3; // a little under the shaft, so no gap shows
                    float[] c = scale(mix(SHAFT, DEEP, 0.35f * (1 - j / 3f)), 0.3f + 0.7f * light);
                    bottom[i][j] = new double[] {x0 + r * cos, SHAFT_Y - p.y, z0 + r * sin, c[0], c[1], c[2]};
                }
                for (int j = 0; j < 9; j++) {
                    double down = j / 8.0, y = Mth.lerp(down, PIT, SHAFT_Y);
                    double streak = swirls(a + 0.0012 * time + 1.2 * down, 14, y / 24);
                    float[] c = scale(mix(HEXAGON, SHAFT, (float) Math.sqrt(down) * 0.9f), light * (float) (0.9 + 0.22 * streak));
                    shaft[i][j] = new double[] {x0 + SaturnAir.EYE * cos, y - p.y, z0 + SaturnAir.EYE * sin, c[0], c[1], c[2]};
                }
            }
            sheets.add(bottom);
            // of the shaft only the side turned towards us; from inside it that is all of it
            for (int i = 0; i < round; i++) {
                double a = 2 * Math.PI * (i + 0.5) / round;
                if (-x0 * Math.cos(a) - z0 * Math.sin(a) < SaturnAir.EYE) sheets.add(new double[][][] {shaft[i], shaft[i + 1]});
            }
        }
        if (p.y <= PIT) return sheets;
        double[][][] floor = new double[round + 1][13][];
        for (int i = 0; i <= round; i++) {
            double a = 2 * Math.PI * (i % round) / round, edge = SaturnAir.HEX / Math.cos(Mth.positiveModulo(a, Math.PI / 3) - Math.PI / 6);
            for (int j = 0; j <= 12; j++) {
                double f = j / 12.0, r = Mth.lerp(f, SaturnAir.EYE, edge);
                double arms = swirls(a + 0.0006 * time + 1.6 * Math.log(r / SaturnAir.EYE), 7, r / 160), lift = 14 * arms * Math.sin(Math.PI * f);
                float[] c = scale(mix(DEEP, HEXAGON, (float) (0.55 + 0.35 * f + 0.4 * arms)), light);
                floor[i][j] = new double[] {x0 + r * Math.cos(a), PIT + lift - p.y, z0 + r * Math.sin(a), c[0], c[1], c[2], SaturnAir.HEX_X + r * Math.cos(a), SaturnAir.HEX_Z + r * Math.sin(a)};
            }
        }
        sheets.add(floor);
        return sheets;
    }

    // ---------------------------------------------------------------- the wind and the helium rain

    /** Speed of the clouds in the full wind of the equator, blocks per tick; shreds of them spawned each tick there. */
    private static final double FLOW = 1.2;
    private static final int SHREDS = 40;
    private static DustStormFx.@Nullable Howl sound;

    /** How hard the wind blows round the camera, 0 to about 1; nothing over the clouds. */
    private static float gale() {
        if (!here()) return 0;
        Vec3 p = Minecraft.getInstance().gameRenderer.mainCamera().position();
        return (float) SaturnAir.wind(p.x, p.z, p.y).length();
    }

    static void tick() {
        Minecraft mc = Minecraft.getInstance();
        if (!here() || mc.isPaused()) return;
        Vec3 p = mc.gameRenderer.mainCamera().position();
        float gale = gale();
        if (gale > 0.02f && (sound == null || sound.isStopped())) {
            sound = new DustStormFx.Howl(mc.level.getRandom(), SaturnSkyFx::gale);
            mc.getSoundManager().play(sound);
        }
        double hard = Mth.clamp((SaturnAir.WATER + 10 - p.y) / 30, 0, 1) * Mth.clamp((p.y - SaturnAir.FLOOR + 10) / 20, 0, 1);
        RandomSource random = mc.level.getRandom();
        shreds(mc.level, p, SaturnAir.wind(p.x, p.z, p.y), SaturnAir.clouds(p.x, p.z, p.y));
        for (int i = (int) (DROPS * hard); i > 0; i--) {
            double x = p.x + (random.nextDouble() * 2 - 1) * REACH, y = p.y - 6 + 22 * random.nextDouble(), z = p.z + (random.nextDouble() * 2 - 1) * REACH;
            if (!TitanSkyFx.ship(mc.level, x, y, z, 12)) mc.level.addParticle(Content.HELIUM_DROP.get(), x, y, z, 0, 0, 0);
        }
    }

    /** Shreds of cloud streaming past {@code p} in {@code wind} (a share of the equator's); fewer the thinner the {@code clouds}. */
    static void shreds(ClientLevel level, Vec3 p, Vector3d wind, double clouds) {
        RandomSource random = level.getRandom();
        int count = (int) (SHREDS * Math.min(1, 1.5 * wind.length()) * clouds + random.nextFloat());
        wind.mul(FLOW * Wind.gust(level.getGameTime()));
        for (int i = count; i > 0; i--) { // mostly upwind, so they stream past
            double x = p.x + (random.nextDouble() - 0.5) * 36 - wind.x * 12, y = p.y + (random.nextDouble() - 0.5) * 22, z = p.z + (random.nextDouble() - 0.5) * 36 - wind.z * 12;
            if (!TitanSkyFx.ship(level, x, y, z, 8)) level.addParticle(Content.CLOUD_SHRED.get(), x, y, z, wind.x * (0.8 + 0.4 * random.nextDouble()), 0, wind.z * (0.8 + 0.4 * random.nextDouble()));
        }
    }

    /** A drop of liquid helium: falls straight and fast and shines in the dark. */
    private static final class Drop extends TitanSkyFx.Drop {
        Drop(ClientLevel level, double x, double y, double z, TextureAtlasSprite sprite) {
            super(level, x, y, z, sprite, 0.55, 0);
            lifetime = 30 + random.nextInt(15);
        }

        @Override
        protected int getLightCoords(float partial) {
            return FULL_BRIGHT;
        }
    }

    private static final int FULL_BRIGHT = 0xF000F0;

    static ParticleProvider<SimpleParticleType> drop(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Drop(level, x, y, z, sprites.get(random));
    }
}
