package de.spacers.client;

import static de.spacers.client.SaturnSkyFx.from;
import static de.spacers.client.SaturnSkyFx.mix;
import static de.spacers.client.SaturnSkyFx.scale;
import static de.spacers.client.SaturnSkyFx.swirl;
import static de.spacers.client.SaturnSkyFx.swirls;

import java.util.List;

import org.jspecify.annotations.Nullable;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import de.spacers.Content;
import de.spacers.client.SaturnSkyFx.Brush;
import de.spacers.mob.NeptuneMob;
import de.spacers.mob.SeaGod;
import de.spacers.mob.SeaRings;
import de.spacers.ship.GhostShip;
import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import de.spacers.world.DriftStationLayout;
import de.spacers.world.Neptune;
import de.spacers.world.NeptuneAir;
import de.spacers.world.NeptuneIce;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * What one sees and hears on Neptune ({@link NeptuneAir}, docs/planeten/neptun.md, Teil 13zz5). Over the clouds: their azure tops out to
 * the horizon with the dark spot as a wide funnel in them, and white streaks high over them that cast shadows on them. In the clouds:
 * fog in the colour of the layer, and the shock fronts, white walls that shine through it long before they are here. In the sea (Teil 13zz6)
 * everything that moves leaves a glimmer behind, and nothing else shows that it does. The colours of
 * the open haze by day and night are in {@code dimension_type/neptune.json}.
 */
final class NeptuneSkyFx {
    /** Keyframes of the fog from the top down: y, sight in blocks; colours in {@link #LAYERS}. */
    private static final double[][] KEYS = {{840, 60}, {800, 40}, {660, 40}, {620, 24}, {480, 24}, {440, 30}, {320, 30}, {280, 60}, {80, 60}, {50, 14}};
    private static final float[] AZURE = {0.20f, 0.44f, 0.92f}, DEEP_AZURE = {0.13f, 0.31f, 0.76f}, SULFIDE = {0.34f, 0.35f, 0.20f}, WATER = {0.33f, 0.39f, 0.46f}, SEA = {0.05f, 0.15f, 0.33f},
            ABYSS = {0.02f, 0.03f, 0.07f}, INDIGO = {0.07f, 0.14f, 0.42f}, HORIZON = {0.52f, 0.72f, 1.0f}, WHITE = {0.90f, 0.96f, 1.0f};
    private static final float[][] LAYERS = {AZURE, AZURE, DEEP_AZURE, SULFIDE, SULFIDE, WATER, WATER, SEA, SEA, ABYSS};
    /** What the night leaves of the colours, and the dark under the clouds; the sea glimmers by itself. */
    private static final float NIGHT = 0.12f, DEPTHS = 0.45f, GLIMMER = 0.9f;
    /** The drawn cloud tops lie this far down in the fog that begins there, so nobody sees them close by. */
    private static final double SINK = 15;
    /** The mesh of the tops: rays round the view, steps along each, from and to so far out. */
    private static final int AROUND = 120, STEPS = 60;
    private static final double NEAR = 8, HORIZON_AT = 60_000;
    /** The clouds drift west this fast, the white streaks that fast, blocks per tick. */
    private static final double DRIFT = 0.5, STREAKS = 1.1;
    /** A front is seen from this far, blocks, and once it has gone by as far as that; heard from twice as far. */
    private static final double COMING = 700, GONE = 300;

    /** This frame: 0 by noon … as vanilla turns the sun, radians; the time in ticks; the dark spot. */
    private static double sunAngle, time;
    private static NeptuneAir.Spot spot = NeptuneAir.spot(0);
    private static DustStormFx.@Nullable Howl sound;
    private static double lastFront;

    private NeptuneSkyFx() {}

    static boolean here() {
        ClientLevel level = Minecraft.getInstance().level;
        return level != null && level.dimension() == Neptune.DIMENSION;
    }

    private static float day() {
        return Mth.lerp(Mth.smoothstep(Mth.clamp((float) (Math.cos(sunAngle) + 0.2) / 0.5f, 0, 1)), NIGHT, 1);
    }

    // ---------------------------------------------------------------- in the clouds

    private static double key(double y) {
        int i = 0;
        while (i < KEYS.length - 2 && y < KEYS[i + 1][0]) i++;
        return i + Mth.clamp((KEYS[i][0] - y) / (KEYS[i][0] - KEYS[i + 1][0]), 0, 0.9999);
    }

    /** Colour of the fog at p. */
    static float[] color(Vec3 p) {
        double key = key(p.y);
        float[] c = mix(LAYERS[(int) key], LAYERS[(int) key + 1], (float) (key % 1));
        return scale(c, Math.max(Mth.lerp((float) Mth.clamp((NeptuneAir.WATER + 20 - p.y) / 60, 0, 1), DEPTHS, GLIMMER), day() * (float) NeptuneAir.light(p.x, p.z, p.y, spot)));
    }

    /** How far inside a front p is, 0 to 1: nothing but white. */
    private static float whiteout(Vec3 p) {
        return (float) (NeptuneAir.shock(p.x, p.z, p.y, time) / NeptuneAir.FRONT_PUSH);
    }

    static void fog(SpaceRSClient.Fog e) {
        if (!here() || e.type() != FogType.ATMOSPHERIC) return;
        Vec3 p = e.camera().position();
        float white = whiteout(p), s = Math.max(white, (float) NeptuneAir.clouds(p.x, p.z, p.y, spot));
        if (s <= 0) return;
        double key = key(p.y);
        float sight = Mth.lerp(white, (float) Mth.lerp(key % 1, KEYS[(int) key][1], KEYS[(int) key + 1][1]), 10);
        var fog = e.data();
        fog.environmentalEnd = Mth.lerp(s, fog.environmentalEnd, sight);
        fog.environmentalStart = Mth.lerp(s, fog.environmentalStart, 0);
        fog.skyEnd = Mth.lerp(s, fog.skyEnd, 0);
        fog.cloudEnd = Mth.lerp(s, fog.cloudEnd, sight);
    }

    static void fogColor(SpaceRSClient.Fog e) {
        if (!here()) return;
        Vec3 p = e.camera().position();
        float white = whiteout(p), s = Math.max(white, (float) NeptuneAir.clouds(p.x, p.z, p.y, spot));
        float[] c = mix(color(p), scale(WHITE, Math.max(0.35f, day())), white);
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
        spot = NeptuneAir.spot(time);
    }

    static void submit(SpaceRSClient.Submission e) {
        if (!here()) return;
        var camera = e.levelState().cameraRenderState;
        Vec3 p = camera.pos;
        float clear = 1 - (float) NeptuneAir.clouds(p.x, p.z, p.y, spot);
        double far = 0.92 * camera.depthFar;
        if (clear > 0) {
            List<double[][][]> tops = List.<double[][][]>of(tops(p));
            double[][][] streaks = streaks(p);
            float[] white = scale(WHITE, day());
            e.collector().order(-4).submitCustomGeometry(e.poseStack(), SystemRenderer.SKY, (pose, vc) -> {
                Brush brush = new Brush(vc, pose, far, clear, null);
                SaturnSkyFx.limb(brush, scale(HORIZON, day()));
                tops.forEach(brush::sheet);
            });
            SaturnSkyFx.wisps(e, -3, tops, far, clear);
            e.collector().order(-2).submitCustomGeometry(e.poseStack(), SaturnSkyFx.WISPS, (pose, vc) -> {
                Brush brush = new Brush(vc, pose, far, clear, null);
                paint(brush, streaks, 4_000, 1_000, white);
                paint(brush, streaks, 1_000, 250, white);
            });
        }
        lantern(e, p, clear);
        if (NeptuneIce.atStation(p.x, p.z)) spheres(e, p);
        if (p.y < NeptuneAir.WATER) {
            sirens(e, p);
            rings(e, p);
        }
        double front = NeptuneAir.front(p.x, p.z, time);
        if (front <= -GONE || front >= COMING || p.y < NeptuneAir.WATER - 40) return; // the sea hides them
        double[][][] wall = wall(p);
        float[] white = scale(WHITE, Math.max(0.35f, day()));
        e.collector().order(-1).submitCustomGeometry(e.poseStack(), SystemRenderer.SKY, (pose, vc) -> paint(new Brush(vc, pose, far, 0.6f, null), wall, 0, 0, white));
        e.collector().order(-1).submitCustomGeometry(e.poseStack(), SaturnSkyFx.WISPS, (pose, vc) -> {
            Brush brush = new Brush(vc, pose, far, 1, null);
            paint(brush, wall, 400, 400, white);
            paint(brush, wall, 125, 125, white);
        });
    }

    /** Where the lantern of the ghost ship burns, or null; seen from this far, blocks, by whoever is out of the clouds. */
    private static @Nullable Vec3 lantern;
    private static final double LANTERN_FAR = 2_400;

    static void receive(GhostShip.Light light) {
        lantern = light.at().orElse(null);
    }

    /** The lit spheres of the station shine through the sea, one under the other, further than one sees anything else there. */
    private static void spheres(SpaceRSClient.Submission e, Vec3 p) {
        ClientLevel level = Minecraft.getInstance().level;
        if (DriftStationLayout.dry(p.x, p.y, p.z)) return;
        for (int i = 0; i < DriftStationLayout.SPHERES; i++) {
            int[] l = DriftStationLayout.LAMPS.get(i + 1).getFirst();
            BlockPos lamp = new BlockPos(NeptuneIce.STATION_X + l[0], DriftStationLayout.LEVEL + l[1], NeptuneIce.STATION_Z + l[2]);
            if (!level.getBlockState(lamp).getOptionalValue(BlockStateProperties.LIT).orElse(false)) continue;
            Vec3 off = new Vec3(NeptuneIce.STATION_X + 0.5, DriftStationLayout.LEVEL + DriftStationLayout.sphere(i), NeptuneIce.STATION_Z + 0.5).subtract(p);
            double d = off.length();
            e.collector().order(1).submitCustomGeometry(e.poseStack(), SystemRenderer.GLOW, (pose, vc) -> {
                HarbourLightFx.star(vc, pose, off, 1, d, 15, 0.42);
                HarbourLightFx.star(vc, pose, off, 1, d, 34, 0.12);
            });
        }
    }

    /** The lamps of sirens shine as far: from out there one cannot tell them from the station's. */
    private static void sirens(SpaceRSClient.Submission e, Vec3 p) {
        float partial = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
        for (Entity at : Minecraft.getInstance().level.entitiesForRendering()) {
            if (!(at instanceof NeptuneMob.Siren siren) || !siren.lit()) continue;
            Vec3 off = siren.getPosition(partial).add(0, 2.1, 0).subtract(p);
            double d = off.length(), fade = Mth.clamp((d - 3) / 6, 0, 1);
            if (fade > 0) e.collector().order(1).submitCustomGeometry(e.poseStack(), SystemRenderer.GLOW, (pose, vc) -> {
                HarbourLightFx.star(vc, pose, off, 1, d, 2.4, 0.6 * fade);
                HarbourLightFx.star(vc, pose, off, 1, d, 8, 0.16 * fade);
            });
        }
    }

    /** Bands and pieces a ring of pressure is drawn in. */
    private static final int BANDS = 16, PIECES = 72;

    /** The rings of pressure the god of the sea strikes out of the floor of his hall ({@link SeaRings}): discs of light on both sides of him, each with a dark gap. */
    private static void rings(SpaceRSClient.Submission e, Vec3 p) {
        float partial = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
        for (Entity at : Minecraft.getInstance().level.entitiesForRendering()) {
            if (!(at instanceof SeaGod god) || god.rung(partial) > SeaRings.lasts()) continue;
            double age = god.rung(partial);
            for (int i = 0; i < SeaRings.COUNT; i++)
                for (int side = -1; side <= 1; side += 2) {
                    double out = SeaRings.at(i, age);
                    if (out <= 0 || out > SeaRings.FAR || side < 0 && out > 35 + god.getZ() - NeptuneIce.HALL_Z) continue; // not on behind the throne
                    Vec3 mid = god.getPosition(partial).add(0, SeaRings.MIDDLE_Y, side * out).subtract(p);
                    double[] gap = SeaRings.gap(god.rings(), i);
                    double seen = Math.exp(-Math.pow(mid.z / 48, 2)) * Mth.clamp(out / 4, 0, 1) * Mth.clamp((SeaRings.FAR - out) / 8, 0, 1);
                    e.collector().order(1).submitCustomGeometry(e.poseStack(), SystemRenderer.GLOW, (pose, vc) -> {
                        for (int b = 0; b < BANDS; b++)
                            for (int k = 0; k < PIECES; k++) {
                                ringPoint(vc, pose, mid, gap, b, k, age, seen);
                                ringPoint(vc, pose, mid, gap, b + 1, k, age, seen);
                                ringPoint(vc, pose, mid, gap, b + 1, k + 1, age, seen);
                                ringPoint(vc, pose, mid, gap, b, k + 1, age, seen);
                            }
                    });
                }
        }
    }

    private static void ringPoint(VertexConsumer vc, PoseStack.Pose pose, Vec3 mid, double[] gap, int band, int piece, double age, double seen) {
        double r = SeaRings.RADIUS * band / BANDS, a = 2 * Math.PI * piece / PIECES, x = r * Math.cos(a), y = r * Math.sin(a);
        double off = Math.hypot(x - gap[0], y + SeaRings.MIDDLE_Y - gap[1]) - SeaRings.GAP, wave = 0.5 + 0.5 * Math.sin(r * 1.7 - age * 0.35);
        double bright = off < 0 ? 0 : (0.16 + 0.5 * wave * wave + 0.35 * Math.exp(-off * off)) * Mth.clamp(off / 0.8, 0, 1);
        SystemRenderer.vertex(vc, pose, mid.x + x, mid.y + y, mid.z, 0.5, SystemRenderer.PLAIN + 0.5, ARGB.colorFromFloat((float) Mth.clamp(bright * seen, 0, 1), 0.35f, 0.92f, 1));
    }

    /** One warm point in the whole eye, which flickers a little. */
    private static void lantern(SpaceRSClient.Submission e, Vec3 p, float clear) {
        Vec3 off = lantern == null ? null : lantern.subtract(p);
        double d = off == null ? 0 : off.length();
        if (d < 6 || d > LANTERN_FAR || clear <= 0) return;
        double k = Math.min(1, 0.85 * e.levelState().cameraRenderState.depthFar / d), fade = clear * Math.min(1, 2 * (1 - d / LANTERN_FAR)) * (0.85 + 0.1 * Math.sin(time * 0.31) + 0.05 * Math.sin(time * 1.13));
        e.collector().order(1).submitCustomGeometry(e.poseStack(), SystemRenderer.GLOW, (pose, vc) -> {
            HarbourLightFx.star(vc, pose, off, k, d, 0.5 + 0.008 * d, 0.9 * fade);
            HarbourLightFx.star(vc, pose, off, k, d, 3 + 0.03 * d, 0.3 * fade);
        });
    }

    /** How thick the white streaks high over the clouds are at x/z, 0 to 1; {@code out} blocks from the camera, where only the great ones still show. */
    private static double cirrus(double x, double z, double out) {
        double flow = x + STREAKS * time;
        return Mth.clamp(1.6 * (swirl(flow / 1_900, z / 330) + 0.5 * swirl(flow / 480, z / 80) * Mth.clamp(1.2 - out / 1_000, 0, 1)) - 0.45, 0, 1);
    }

    /** The place {@code k} steps out along a ray, blocks: ever wider steps. */
    private static double out(int k) {
        return k == 0 ? 0 : NEAR * Math.pow(HORIZON_AT / NEAR, (k - 1.0) / (STEPS - 1));
    }

    /** The azure tops out to the horizon, the funnel of the dark spot sunk into them, painted along rays from under the camera. */
    private static double[][][] tops(Vec3 p) {
        double[][][] at = new double[AROUND + 1][STEPS + 1][];
        float day = day();
        double shade = Mth.clamp((NeptuneAir.CIRRUS - NeptuneAir.TOP) * Math.tan(sunAngle), -250, 250) * (Math.cos(sunAngle) > 0 ? 1 : 0);
        for (int i = 0; i < AROUND; i++) {
            double dx = Math.cos(2 * Math.PI * i / AROUND), dz = Math.sin(2 * Math.PI * i / AROUND);
            for (int k = 0; k <= STEPS; k++) {
                double out = out(k), x = p.x + dx * out, z = p.z + dz * out, r = spot.at(x, z), flow = x + DRIFT * time;
                double small = swirl(flow / 85, z / 50) * Mth.clamp(1 - out / 900, 0, 1), great = swirl(flow / 620, z / 210) * Mth.clamp(1.3 - out / 9_000, 0, 1);
                float[] c = mix(AZURE, DEEP_AZURE, (float) (0.5 + 0.5 * Math.cos(z * 2 * Math.PI / 5_200)));
                double lift = 8 * small + 20 * great, bright = 1 + 0.1 * small + 0.16 * great;
                if (r < 1.6 && spot.power() > 0) {
                    double angle = Math.atan2(z - spot.z(), x - spot.x()), arms = swirls(angle + spot.side() * (0.0004 * time + 1.8 * Math.log(r + 0.15)), 9, 5 * r);
                    c = mix(c, INDIGO, (float) (spot.power() * Mth.clamp((1.06 - r) / 0.2, 0, 1)));
                    c = mix(c, SEA, (float) (spot.power() * Mth.clamp((0.42 - r) / 0.15, 0, 1)));
                    double in = Mth.clamp((1.05 - r) / 0.2, 0, 1) * Mth.clamp((r - NeptuneAir.EYE) / 0.1, 0, 1);
                    bright = Mth.lerp(spot.power() * in, bright, 1 + 0.45 * arms);
                    lift *= 1 - spot.power() * Mth.clamp((0.5 - r) / 0.25, 0, 1);
                    // the bright clouds that ride along its edge on the side of the pole
                    double pole = (z - spot.z()) * spot.side() / Math.max(1, Math.hypot(x - spot.x(), z - spot.z()));
                    double cloud = Mth.clamp((r - 0.98) / 0.1, 0, 1) * Mth.clamp((1.5 - r) / 0.3, 0, 1) * Mth.clamp(1.6 * pole - 0.4, 0, 1);
                    c = mix(c, WHITE, (float) (spot.power() * cloud * Mth.clamp(0.75 + 0.6 * great + 0.4 * small, 0, 1)));
                }
                c = scale(c, (float) (day * bright * (1 - 0.35 * cirrus(x + shade, z, out) * Mth.clamp(1.4 - out / 5_000, 0, 1))));
                c = mix(c, scale(HORIZON, day), (float) Mth.clamp((out - 3_000) / 40_000, 0, 1) * 0.75f);
                at[i][k] = new double[] {dx * out, NeptuneAir.top(x, z, spot) - SINK + lift - p.y, dz * out, c[0], c[1], c[2], dx * out + from(p.x + DRIFT * time), dz * out + from(p.z)};
            }
        }
        at[AROUND] = at[0];
        return at;
    }

    /**
     * A sheet of corners {x, y, z from the camera, opacity, place along and across the wisps in blocks} in colour {@code c}: plain, or with {@code along} and
     * {@code across} the wisps on it, a tile so many blocks long and wide.
     */
    private static void paint(Brush brush, double[][][] at, double along, double across, float[] c) {
        for (int k = at[0].length - 2; k >= 0; k--)
            for (int i = 0; i < at.length - 1; i++)
                for (double[] q : new double[][] {at[i][k], at[i][k + 1], at[i + 1][k + 1], at[i + 1][k]}) {
                    int color = ARGB.colorFromFloat((float) (brush.alpha() * q[3]), c[0], c[1], c[2]);
                    if (along == 0) brush.sky(q[0], q[1], q[2], 0.5, SystemRenderer.PLAIN, color);
                    else brush.corner(q[0], q[1], q[2], q[4] / along, q[5] / across, color);
                }
    }

    /** Places on the wisps count from here, blocks: whole tiles of every size taken off, so floats stay fine enough. */
    private static double tiles(double blocks) {
        return blocks % 4_000;
    }

    /** The white streaks, from over or under them; they thin out where the camera flies through. */
    private static double[][][] streaks(Vec3 p) {
        double over = NeptuneAir.CIRRUS - p.y, close = Mth.clamp((Math.abs(over) - 4) / 12, 0, 1);
        double[][][] at = new double[AROUND + 1][STEPS * 4 / 5 + 1][];
        for (int i = 0; i < AROUND; i++)
            for (int k = 0; k < at[i].length; k++) {
                double a = 2 * Math.PI * i / AROUND, out = out(k), x = out * Math.cos(a), z = out * Math.sin(a), far = Mth.clamp((8_000 - out) / 6_000, 0, 1);
                at[i][k] = new double[] {x, over, z, close * far * cirrus(p.x + x, p.z + z, out), x + tiles(p.x + STREAKS * time), z + tiles(p.z)};
            }
        at[AROUND] = at[0];
        return at;
    }

    /** The nearest shock front: a white wall right across the wind, torn at the edges, that shines through the fog. */
    private static double[][][] wall(Vec3 p) {
        int wide = 72, high = 28;
        double[][][] at = new double[wide + 1][high + 1][];
        for (int i = 0; i <= wide; i++) {
            double s = 2.0 * i / wide - 1, z = 900 * s * Math.abs(s), x = NeptuneAir.front(p.x, p.z + z, time);
            double seen = Mth.clamp((p.y - NeptuneAir.WATER + 40) / 40, 0, 1) * Mth.clamp((COMING - x) / 300, 0, 1) * Mth.clamp((x + GONE) / GONE, 0, 1) * (1 - s * s);
            for (int j = 0; j <= high; j++) {
                double y = Mth.lerp((double) j / high, NeptuneAir.WATER, NeptuneAir.HAZE + 60), torn = 0.75 + 0.45 * swirl((p.z + z) / 130 + 31, (y - 0.4 * time) / 110);
                at[i][j] = new double[] {x, y - p.y, z, NeptuneAir.fronts(p.x, p.z + z, y, spot) * Mth.clamp(torn, 0, 1) * seen, z + tiles(p.z), y - tiles(0.8 * time)};
            }
        }
        return at;
    }

    // ---------------------------------------------------------------- the wind and the fronts

    /** How loud the wind is round the camera, 0 to about 2: it rises to a roar as a front comes. */
    private static float gale() {
        if (!here()) return 0;
        Vec3 p = Minecraft.getInstance().gameRenderer.mainCamera().position();
        double front = NeptuneAir.front(p.x, p.z, time), near = Mth.clamp(front > 0 ? 1 - front / (2 * COMING) : 1 + front / GONE, 0, 1);
        return (float) (NeptuneAir.wind(p.x, p.z, p.y, time).length() + 1.2 * near * near * NeptuneAir.fronts(p.x, p.z, p.y, spot));
    }

    static void tick() {
        Minecraft mc = Minecraft.getInstance();
        if (!here() || mc.isPaused()) return;
        Vec3 p = mc.gameRenderer.mainCamera().position();
        if (gale() > 0.02f && (sound == null || sound.isStopped())) {
            sound = new DustStormFx.Howl(mc.level.getRandom(), NeptuneSkyFx::gale);
            mc.getSoundManager().play(sound);
        }
        double front = NeptuneAir.front(p.x, p.z, time), strength = NeptuneAir.fronts(p.x, p.z, p.y, spot);
        if (front <= 0 && lastFront > 0 && lastFront < 50 && strength > 0.1) // the bang as it goes through
            mc.level.playLocalSound(p.x, p.y, p.z, SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, (float) (2 * strength), 0.5f, false);
        lastFront = front;
        if (p.y < NeptuneAir.WATER + SEEN) glimmer(mc.level, p);
        SaturnSkyFx.shreds(mc.level, p, NeptuneAir.wind(p.x, p.z, p.y, time), NeptuneAir.clouds(p.x, p.z, p.y, spot));
    }

    // ---------------------------------------------------------------- the sea glimmers where something moves

    /** Glimmer is made this near to the camera, blocks; slower than so many blocks a tick nothing stirs it up. */
    private static final double SEEN = 64, STILL = 0.04;
    /** Specks for each block a being or a ship moves in a tick, at most so many a tick; and faint ones adrift round the camera, so that one sees oneself move. */
    private static final double WAKE = 9, SHIP_WAKE = 60;
    private static final int MOST = 40, ADRIFT = 3;

    private static void glimmer(ClientLevel level, Vec3 p) {
        RandomSource random = level.getRandom();
        for (Entity e : level.getEntities((Entity) null, AABB.ofSize(p, 2 * SEEN, 2 * SEEN, 2 * SEEN), e -> !e.isPassenger() && !e.isSpectator())) {
            double moved = e.position().distanceTo(new Vec3(e.xo, e.yo, e.zo));
            if (moved < STILL || moved > 4 || Shipyard.aboard(level, e.position()) != null) continue;
            AABB box = e.getBoundingBox();
            for (int i = (int) Math.min(MOST, moved * WAKE * Math.max(1, box.getSize()) + random.nextFloat()); i > 0; i--)
                speck(level, box.minX + random.nextDouble() * box.getXsize(), box.minY + random.nextDouble() * box.getYsize(), box.minZ + random.nextDouble() * box.getZsize(), 1);
        }
        for (Ship ship : Shipyard.ships(level)) { // along its hull, wherever the water runs past
            double moved = ship.drift().length() + Math.toRadians(ship.spin().length()) * 4;
            AABB hull = ship.yardBox();
            if (moved < STILL || new Vec3(ship.pose().x(), ship.pose().y(), ship.pose().z()).distanceTo(p) > SEEN + hull.getSize()) continue;
            for (int i = (int) Math.min(MOST, moved * SHIP_WAKE); i > 0; i--) {
                double[] at = {random.nextDouble(), random.nextDouble(), random.nextDouble()};
                at[random.nextInt(3)] = random.nextBoolean() ? 0 : 1;
                Vec3 w = ship.toWorld(ship.pose(), new Vec3(Mth.lerp(at[0], hull.minX - 0.3, hull.maxX + 0.3), Mth.lerp(at[1], hull.minY - 0.3, hull.maxY + 0.3), Mth.lerp(at[2], hull.minZ - 0.3, hull.maxZ + 0.3)));
                speck(level, w.x, w.y, w.z, 1.6);
            }
        }
        for (int i = 0; i < ADRIFT; i++) {
            double x = p.x + (random.nextDouble() * 2 - 1) * 18, y = p.y + (random.nextDouble() * 2 - 1) * 12, z = p.z + (random.nextDouble() * 2 - 1) * 18;
            if (Shipyard.aboard(level, new Vec3(x, y, z)) == null) speck(level, x, y, z, 0.4);
        }
    }

    /** One speck, {@code bright} times as big and clear as a being's. */
    private static void speck(ClientLevel level, double x, double y, double z, double bright) {
        if (y < NeptuneAir.WATER && !DriftStationLayout.dry(x, y, z)) level.addParticle(Content.SEA_GLIMMER.get(), x, y, z, bright, 0, 0);
    }

    /** A speck of the sea's light: flares up, wanders off slowly and goes out. */
    static final class Glimmer extends SingleQuadParticle {
        private final float bright, phase;

        Glimmer(ClientLevel level, double x, double y, double z, float bright, TextureAtlasSprite sprite) {
            super(level, x, y, z, sprite);
            hasPhysics = false;
            this.bright = bright;
            lifetime = 40 + random.nextInt(50);
            quadSize = (0.05f + 0.07f * random.nextFloat()) * (0.6f + 0.4f * bright);
            phase = random.nextFloat() * Mth.TWO_PI;
            xd = 0.012 * random.nextGaussian();
            yd = 0.012 * random.nextGaussian();
            zd = 0.012 * random.nextGaussian();
            setColor(0.25f + 0.35f * random.nextFloat(), 0.80f + 0.2f * random.nextFloat(), 1);
            alpha = 0;
        }

        @Override
        public void tick() {
            xo = x;
            yo = y;
            zo = z;
            if (age++ >= lifetime) {
                remove();
                return;
            }
            move(xd, yd, zd);
            alpha = Math.min(1, bright) * Math.min(1, age / 3f) * (1 - (float) age / lifetime) * (0.8f + 0.2f * Mth.sin(age * 0.4f + phase));
        }

        @Override
        protected int getLightCoords(float partial) {
            return 0xF000F0;
        }

        @Override
        protected Layer getLayer() {
            return Layer.TRANSLUCENT;
        }
    }

    static ParticleProvider<SimpleParticleType> glimmer(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Glimmer(level, x, y, z, (float) xd, sprites.get(random));
    }
}
