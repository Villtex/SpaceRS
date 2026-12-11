package de.spacers.client;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import org.joml.Vector3d;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import de.spacers.ship.CelestialBody;
import de.spacers.world.Mars;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.Registry;
import net.minecraft.util.ARGB;
import net.minecraft.util.RandomSource;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.neoforged.neoforge.client.event.ExtractLevelRenderStateEvent;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;

/**
 * Sun, planets, moons and stars in system space (docs/ENTWURF.md 6.3), drawn like a sky. Bodies are tens of thousands of
 * blocks away, far past the depth range, so each is scaled towards the camera (same apparent size) until its visible
 * cap fits in front of the far plane. They write no depth and are painted far to near in one buffer, so they cover
 * each other correctly; ships and players, drawn with depth, stay in front of them.
 */
final class SystemRenderer {
    /** Unsorted on purpose: the painter's order below is the order on screen. */
    private static final RenderType SKY = RenderType.create("spacers_system_sky", RenderSetup.builder(RenderPipelines.DEBUG_QUADS).createRenderSetup());
    private static final int STARS = 1500;
    /** Share of the light a body's night side still gets, so it shows against the black sky. */
    private static final float AMBIENT = 0.08f;
    /** Star quads on the unit sphere (4 corners x, y, z each), fixed for every world. */
    private static final float[] STAR_DATA = stars();
    /** Width in the sky of a planet's moon 3,000 blocks out, degrees (further ones look smaller): Phobos 3°, Deimos 2.3°. */
    private static final double MOON_SIZE = 3;
    /** Width of a sister moon seen from a moon, degrees: a small point. */
    private static final double SISTER_SIZE = 0.6;
    /** Width of a neighbouring planet seen from a planet, degrees: a bright point. */
    private static final double PLANET_POINT = 0.5;
    /**
     * Tidally locked moons whose planet stands over x = 0, z = 0, with the planet's width in the sky, degrees
     * (docs/planeten/phobos.md, deimos.md). shortcut: by name, not a datapack field (the body codec has 16 fields, the
     * most RecordCodecBuilder takes); move it into the data when a third locked moon comes.
     */
    private static final Map<String, Double> LOCKED_WIDTH = Map.of("phobos", 40.0, "deimos", 16.0);

    private record Body(Vector3d centre, double radius, int color, double ring, boolean sun) {}

    /** Bodies relative to the camera, far to near, and the sun's centre relative to the camera; outside system space at most a moon's planet. */
    private static final List<Body> BODIES = new ArrayList<>();
    private static Vector3d sun = new Vector3d();
    /** Our own stars only in system space; on a moon vanilla draws them. */
    private static boolean stars;

    private SystemRenderer() {}

    static void extract(ExtractLevelRenderStateEvent e) {
        BODIES.clear();
        stars = e.getLevel().dimension() == CelestialBody.SYSTEM;
        Registry<CelestialBody> bodies = e.getLevel().registryAccess().lookup(CelestialBody.REGISTRY).orElse(null);
        if (bodies == null) return; // a server without our datapack registry: nothing to draw
        if (e.getLevel().dimension() != CelestialBody.SYSTEM) {
            planetInSky(e, bodies);
            return;
        }
        double time = e.getLevel().getGameTime() + e.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        var cam = e.getCamera().position();
        for (CelestialBody b : bodies) {
            Vector3d c = b.centre(bodies, time).sub(cam.x, cam.y, cam.z);
            BODIES.add(new Body(c, b.radius(), b.color(), b.ring(), b.parent().isEmpty()));
            if (b.parent().isEmpty()) sun = c;
        }
        BODIES.sort(Comparator.comparingDouble((Body b) -> b.centre.length()).reversed());
    }

    /**
     * On a moon, its planet stands still in the sky (docs/planeten/mond.md): 55° above the southern horizon, 20° wide,
     * lit from vanilla's sun, so it shows phases over the day. On Phobos and Deimos ({@link #LOCKED_WIDTH}) the planet
     * stands where the place on the tidally locked moon puts it: overhead at x = 0, z = 0, sinking towards the edge of
     * the near side, below the horizon on the far side (docs/planeten/phobos.md). On a planet, its own moons cross the
     * sky (docs/planeten/mars.md: Phobos and Deimos), hidden by a dust storm; on a moon, so do its sister moons, as small
     * points. Vanilla draws sun and stars there.
     */
    private static void planetInSky(ExtractLevelRenderStateEvent e, Registry<CelestialBody> bodies) {
        CelestialBody body = CelestialBody.of(e.getLevel());
        if (body == null) return;
        float partial = e.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        // vanilla sun: angle 0 at noon overhead, rising in the east (+x)
        double a = Math.toRadians(e.getCamera().attributeProbe().getValue(EnvironmentAttributes.SUN_ANGLE, partial));
        sun = new Vector3d(-Math.sin(a), Math.cos(a), 0).mul(1e9);
        double d = 100_000;
        CelestialBody planet = body.parent().flatMap(bodies::getOptional).orElse(null);
        boolean moon = planet != null && planet.parent().isPresent(); // a planet's parent is the sun
        if (moon) {
            String id = bodies.getResourceKey(body).map(k -> k.identifier().getPath()).orElse("");
            Double width = LOCKED_WIDTH.get(id);
            Vector3d dir;
            if (width == null) {
                double up = Math.toRadians(55);
                dir = new Vector3d(0, Math.sin(up), Math.cos(up));
                width = 20.0;
            } else {
                // the place's longitude and latitude (north is -z), then the planet's direction in east/up/south
                var cam = e.getCamera().position();
                double lon = 2 * Math.PI * cam.x / body.circumference(), lat = Math.clamp(-2 * Math.PI * cam.z / body.circumference(), -Math.PI / 2, Math.PI / 2);
                dir = new Vector3d(-Math.sin(lon), Math.cos(lat) * Math.cos(lon), Math.sin(lat) * Math.cos(lon));
            }
            double r = Math.sin(Math.toRadians(width / 2));
            if (dir.y > -r) BODIES.add(new Body(dir.mul(d), d * r, planet.color(), 0, false));
        }
        // the overworld's moon is vanilla's; a dust storm hides the sky
        if (e.getLevel().dimension() == Level.OVERWORLD || Mars.storm(e.getLevel()) > 0.3f) return;
        double time = e.getLevel().getGameTime() + partial;
        int i = 0;
        var self = bodies.getResourceKey(body).map(ResourceKey::identifier);
        var around = moon ? body.parent() : self;
        for (CelestialBody other : bodies) {
            if (!other.parent().equals(around) || bodies.getResourceKey(other).map(ResourceKey::identifier).equals(self)) continue;
            // the moon runs ahead of the sky along its orbit, so it lags behind the sun's daily path; the orbits are
            // tilted to the south so the moons do not keep crossing the sun
            double m = a - 2 * Math.PI * time / other.period() - Math.toRadians(other.phase()), tilt = Math.toRadians(15 + 10 * i);
            Vector3d c = new Vector3d(-Math.sin(m), Math.cos(m) * Math.cos(tilt), Math.cos(m) * Math.sin(tilt)).mul(d);
            double width = moon ? SISTER_SIZE : MOON_SIZE / Math.sqrt(other.distance() / 3000);
            BODIES.add(new Body(c, d * Math.sin(Math.toRadians(width / 2)), other.color(), 0, false));
            i++;
        }
        if (!moon && planet != null) neighbours(bodies, body, a, time, d);
        BODIES.sort(Comparator.comparingDouble((Body b) -> b.centre.length()).reversed());
    }

    /**
     * On a planet, the two planets with the nearest orbits shine as bright points on the sun's path (docs/planeten/merkur.md:
     * Venus and Earth), at their true angle from the sun as seen from here.
     */
    private static void neighbours(Registry<CelestialBody> bodies, CelestialBody self, double sunAngle, double time, double d) {
        CelestialBody star = self.parent().flatMap(bodies::getOptional).orElse(null);
        if (star == null) return;
        Vector3d here = self.centre(bodies, time), toSun = star.centre(bodies, time).sub(here);
        bodies.stream().filter(b -> b != self && b.parent().equals(self.parent()))
                .sorted(Comparator.comparingDouble(b -> Math.abs(b.distance() - self.distance()))).limit(2).forEach(other -> {
                    Vector3d to = other.centre(bodies, time).sub(here);
                    // signed angle from the sun in the orbit plane (x/z)
                    double m = sunAngle - Math.atan2(toSun.x * to.z - toSun.z * to.x, toSun.x * to.x + toSun.z * to.z);
                    Vector3d c = new Vector3d(-Math.sin(m), Math.cos(m), 0.05).normalize().mul(d);
                    BODIES.add(new Body(c, d * Math.sin(Math.toRadians(PLANET_POINT / 2)), ARGB.srgbLerp(0.5f, other.color(), 0xFFFFFFFF), 0, true));
                });
    }

    static void submit(SubmitCustomGeometryEvent e) {
        if (BODIES.isEmpty()) return;
        float far = e.getLevelRenderState().cameraRenderState.depthFar;
        PoseStack ps = e.getPoseStack();
        e.getSubmitNodeCollector().submitCustomGeometry(ps, SKY, (pose, vc) -> {
            float d = far * 0.95f;
            for (int i = 0; stars && i < STAR_DATA.length; i += 3)
                vertex(vc, pose, STAR_DATA[i] * d, STAR_DATA[i + 1] * d, STAR_DATA[i + 2] * d, ARGB.gray(0.6f + 0.4f * (i / 12 % 5) / 4f));
            for (Body b : BODIES) body(vc, pose, b, far);
        });
    }

    private static void body(VertexConsumer vc, PoseStack.Pose pose, Body b, float far) {
        double dist = b.centre.length();
        // largest scale (at most true size) that keeps the cap seen from here, and any ring, inside the far plane
        double reach = Math.max(Math.sqrt(Math.max(dist * dist - b.radius * b.radius, 1)), b.ring > 0 ? dist + b.ring : 0);
        double s = Math.min(1, far * 0.9 / reach);
        Vector3d c = new Vector3d(b.centre).mul(s);
        double r = b.radius * s;
        Vector3d toSun = new Vector3d(sun).mul(s).sub(c).normalize();
        double angle = Math.toDegrees(Math.asin(Math.min(1, b.radius / dist)));
        int lon = (int) Math.clamp(angle * 2, 24, 64), lat = lon / 2;
        if (b.ring > 0) ring(vc, pose, b, c, s, true);
        for (int i = 0; i < lat; i++) {
            for (int j = 0; j < lon; j++) {
                Vector3d[] n = {sphere(i, j, lat, lon), sphere(i + 1, j, lat, lon), sphere(i + 1, j + 1, lat, lon), sphere(i, j + 1, lat, lon)};
                boolean seen = false; // drawn when any corner faces the camera, so the rim has no gaps
                for (Vector3d k : n) seen |= c.dot(k) + r < 0; // (c + k·r)·k < 0: the corner's normal points at the camera
                if (!seen) continue;
                for (Vector3d k : n) {
                    double light = b.sun ? 1 : AMBIENT + (1 - AMBIENT) * Math.max(0, k.dot(toSun));
                    vertex(vc, pose, c.x + k.x * r, c.y + k.y * r, c.z + k.z * r, ARGB.scaleRGB(b.color, (float) light));
                }
            }
        }
        if (b.ring > 0) ring(vc, pose, b, c, s, false);
    }

    /** Saturn's ring in the x/z plane: the half behind the planet before it, the half in front after it. */
    private static void ring(VertexConsumer vc, PoseStack.Pose pose, Body b, Vector3d c, double s, boolean back) {
        double inner = b.radius * 1.25 * s, outer = b.ring * s;
        int steps = 64;
        int color = ARGB.scaleRGB(ARGB.color(220, b.color), (float) (AMBIENT + (1 - AMBIENT) * 0.6));
        for (int i = 0; i < steps; i++) {
            double a0 = 2 * Math.PI * i / steps, a1 = 2 * Math.PI * (i + 1) / steps, mid = (a0 + a1) / 2;
            boolean behind = new Vector3d(c.x + Math.cos(mid) * outer, c.y, c.z - Math.sin(mid) * outer).lengthSquared() > c.lengthSquared();
            if (behind != back) continue;
            vertex(vc, pose, c.x + Math.cos(a0) * inner, c.y, c.z - Math.sin(a0) * inner, color);
            vertex(vc, pose, c.x + Math.cos(a0) * outer, c.y, c.z - Math.sin(a0) * outer, color);
            vertex(vc, pose, c.x + Math.cos(a1) * outer, c.y, c.z - Math.sin(a1) * outer, color);
            vertex(vc, pose, c.x + Math.cos(a1) * inner, c.y, c.z - Math.sin(a1) * inner, color);
        }
    }

    private static Vector3d sphere(int i, int j, int lat, int lon) {
        double t = Math.PI * i / lat, p = 2 * Math.PI * j / lon;
        return new Vector3d(Math.sin(t) * Math.cos(p), Math.cos(t), Math.sin(t) * Math.sin(p));
    }

    private static void vertex(VertexConsumer vc, PoseStack.Pose pose, double x, double y, double z, int color) {
        vc.addVertex(pose, (float) x, (float) y, (float) z).setColor(color);
    }

    private static float[] stars() {
        RandomSource random = RandomSource.create(10842L);
        float[] data = new float[STARS * 12];
        for (int i = 0; i < STARS; i++) {
            Vector3d n = new Vector3d(random.nextGaussian(), random.nextGaussian(), random.nextGaussian()).normalize();
            double s = 0.0015 + random.nextFloat() * 0.002;
            Vector3d u = n.cross(Math.abs(n.y) < 0.9 ? 0 : 1, Math.abs(n.y) < 0.9 ? 1 : 0, 0, new Vector3d()).normalize(s);
            Vector3d v = n.cross(u, new Vector3d()).normalize(s);
            int[][] corners = {{-1, -1}, {1, -1}, {1, 1}, {-1, 1}};
            for (int k = 0; k < 4; k++) {
                int o = i * 12 + k * 3, a = corners[k][0], b = corners[k][1];
                data[o] = (float) (n.x + a * u.x + b * v.x);
                data[o + 1] = (float) (n.y + a * u.y + b * v.y);
                data[o + 2] = (float) (n.z + a * u.z + b * v.z);
            }
        }
        return data;
    }
}
