package de.spacers.client;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.joml.Matrix3d;
import org.joml.Quaterniond;
import org.joml.Vector3d;

import org.jspecify.annotations.Nullable;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.FilterMode;

import de.spacers.SpaceRS;
import de.spacers.ship.CelestialBody;
import de.spacers.ship.SphereMap;
import de.spacers.world.GasGiant;
import de.spacers.world.Mars;
import de.spacers.world.Neptune;
import de.spacers.world.NeptuneAir;
import de.spacers.world.RingTerrain;
import de.spacers.world.SaturnRings;
import de.spacers.world.Titan;
import de.spacers.world.TitanAir;
import de.spacers.world.Uranus;
import de.spacers.world.UranusAir;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.RandomSource;
import net.minecraft.world.attribute.EnvironmentAttributes;

/**
 * Sun, planets, moons and stars in system space (docs/ENTWURF.md 6.3), drawn like a sky. Bodies are tens of thousands of
 * blocks away, far past the depth range, so each is scaled towards the camera (same apparent size) until its visible
 * cap fits in front of the far plane. They write no depth and are painted far to near in one buffer, so they cover
 * each other correctly. A body near enough to keep its true size is drawn a second time writing depth, so a ship behind
 * it is hidden and one in front stays in front. Each body wears its row of the surface atlas ({@link #ATLAS}, drawn by
 * {@code tools/textures.py}, planets()), turns about its axis, and is lit from the sun; the sun glows, air shows as a
 * bright rim, and Saturn's ring lies partly in the planet's shadow.
 */
public final class SystemRenderer {
    private static final RenderPipeline.Snippet SNIPPET = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
            .withBindGroupLayout(BindGroupLayouts.PROJECTION).withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
            .withVertexShader("core/position_tex_color").withFragmentShader("core/position_tex_color")
            .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
            .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
            .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR).withPrimitiveTopology(PrimitiveTopology.QUADS)
            .withCull(false).buildSnippet();
    /** Reverse-Z: tested against ships, writing no depth; the painter's order is the order on screen. */
    static final RenderPipeline PIPELINE = RenderPipeline.builder(SNIPPET).withLocation(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "pipeline/celestial"))
            .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false)).build();
    /** The same, writing depth: near bodies at true size, so ships behind them are hidden. */
    static final RenderPipeline DEPTH_PIPELINE = RenderPipeline.builder(SNIPPET).withLocation(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "pipeline/celestial_depth"))
            .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, true)).build();
    /** The same, adding light, which no fog dims (ShieldFx' does): the beacon of the harbour on Titan. */
    static final RenderPipeline GLOW_PIPELINE = RenderPipeline.builder(SNIPPET).withLocation(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "pipeline/celestial_glow"))
            .withColorTargetState(new ColorTargetState(BlendFunction.LIGHTNING)).withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false)).build();
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(SpaceRS.MODID, "textures/celestial/bodies.png");
    /** Unsorted on purpose: one buffer keeps the painter's order. */
    static final RenderType SKY = type("spacers_system_sky", PIPELINE), DEPTH = type("spacers_system_depth", DEPTH_PIPELINE), GLOW = type("spacers_system_glow", GLOW_PIPELINE);
    /** Rows of {@link #TEXTURE}, top to bottom (same list as {@code CELESTIAL_ATLAS} in tools/textures.py). */
    private static final List<String> ATLAS = List.of("sun", "mercury", "venus", "earth", "moon", "mars", "phobos", "deimos", "jupiter",
            "io", "europa", "ganymede", "callisto", "saturn", "titan", "uranus", "miranda", "ariel", "umbriel", "titania", "oberon", "neptune", "triton",
            "plain", "ring", "uranus_ring", "neptune_ring");
    static final int ROWS = ATLAS.size();
    /** White row (stars, glows, bodies of other datapacks in their colour), the ring's row, Uranus and Neptune and the own rows of their rings. */
    static final int PLAIN = ATLAS.indexOf("plain"), RING = ATLAS.indexOf("ring");
    private static final int URANUS = ATLAS.indexOf("uranus"), URANUS_RING = ATLAS.indexOf("uranus_ring"), NEPTUNE = ATLAS.indexOf("neptune"), NEPTUNE_RING = ATLAS.indexOf("neptune_ring");
    /** Half a pixel of a 512 pixel row (tools/textures.py MAP_H): linear filtering never reaches the next row. */
    private static final double ROW_EDGE = 0.5 / 512;
    /** Brightness of a neighbouring planet: sqrt(this · radius² / (sun distance² · distance²)), Venus seen from Earth at its closest = 1. */
    private static final double SHINE = 7.6e10;
    /** Even a far planet point shines like the faintest stars. */
    private static final double MIN_SHINE = 0.6;
    private static final int SUN_GLOW = 0xFFFFE2A0;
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
    private static final double PLANET_POINT = 0.9;
    /** Half-width of the disc that covers vanilla's sun in an eclipse, degrees (vanilla's square sun reaches ≈ 12° to a corner). */
    private static final double ECLIPSE_SIZE = 12;
    /**
     * A body to draw, relative to the camera: its atlas {@code row} tinted by {@code tint}, turned by {@code spin} (radians,
     * longitude 0 of the map then points that way from +x towards +z), with a rim of air {@code rim} radii thick (0 = none)
     * in {@code rimColor} (alpha = strength); a {@code glow} body (the sun) is unlit and has a halo. Lit from {@code light}
     * (a direction), else from the sun; a {@code point} (a far planet) has a clear night side, so only its lit part shows.
     */
    private record Body(Vector3d centre, double radius, int row, int tint, double ring, boolean glow, double spin, double rim,
            int rimColor, @Nullable Vector3d light, boolean point, @Nullable Quaterniond axis) {
        Body(Vector3d centre, double radius, int row, int tint, double ring, boolean glow, double spin, double rim, int rimColor, @Nullable Vector3d light, boolean point) {
            this(centre, radius, row, tint, ring, glow, spin, rim, rimColor, light, point, null);
        }

        Body lit(Vector3d light) {
            return new Body(centre, radius, row, tint, ring, glow, spin, rim, rimColor, light, point, axis);
        }

        /** With its pole (+y) turned by {@code axis}, ring and all. */
        Body turned(Quaterniond axis) {
            return new Body(centre, radius, row, tint, ring, glow, spin, rim, rimColor, light, point, axis);
        }

        /** Seen through haze that lets {@code share} of it through. */
        Body faded(float share) {
            return new Body(centre, radius, row, ARGB.multiplyAlpha(tint, share), ring, glow, spin, rim, ARGB.multiplyAlpha(rimColor, share), light, point, axis);
        }
    }

    private static RenderType type(String name, RenderPipeline pipeline) {
        return type(name, pipeline, TEXTURE, false);
    }

    static RenderType type(String name, RenderPipeline pipeline, Identifier texture, boolean repeat) {
        return RenderType.create(name, RenderSetup.builder(pipeline).withTexture("Sampler0", texture,
                () -> repeat ? RenderSystem.getSamplerCache().getRepeat(FilterMode.LINEAR) : RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)).createRenderSetup());
    }

    /** A body of the registry at {@code centre}, size {@code radius}, turned by {@code spin}. */
    private static Body body(Registry<CelestialBody> bodies, CelestialBody b, Vector3d centre, double radius, double spin) {
        Identifier id = bodies.getKey(b);
        int row = id != null && id.getNamespace().equals(SpaceRS.MODID) ? ATLAS.indexOf(id.getPath()) : -1;
        if (row < 0 || row >= PLAIN) row = PLAIN;
        // thin air glows faintly (Mars), thick air strongly; thickness from the atmosphere sphere, at most a tenth
        double rim = b.airDensity() > 0 ? Math.clamp(b.atmosphere() / b.radius() - 1, 0.03, 0.1) : 0;
        int rimColor = ARGB.color((int) (200 * Math.min(1, Math.pow(b.airDensity(), 0.3))), ARGB.srgbLerp(0.45f, b.color(), 0xFFFFFFFF));
        return new Body(centre, radius, row, row == PLAIN ? b.color() : 0xFFFFFFFF, b.ring() * radius / b.radius(), b.parent().isEmpty(), spin, rim, rimColor, null, false);
    }

    /** Bodies relative to the camera, far to near, and the sun's centre relative to the camera; outside system space at most a moon's planet. */
    private static final List<Body> BODIES = new ArrayList<>();
    private static Vector3d sun = new Vector3d();
    /** Our own stars only in system space and in Saturn's rings; on a moon vanilla draws them. */
    private static boolean stars;
    /** Game time of this frame, partial ticks and all: where Neptune's dark spot is. */
    private static double now;
    /** How far the stars have turned about +y, radians (in the rings, with the ring); 0 in system space. */
    private static double starSpin;

    private SystemRenderer() {}

    static void extract(SpaceRSClient.Extraction e) {
        BODIES.clear();
        starSpin = 0;
        now = e.level().getGameTime() + e.deltaTracker().getGameTimeDeltaPartialTick(false);
        RingSky.clear();
        ringsAbove = null;
        stars = e.level().dimension() == CelestialBody.SYSTEM;
        Registry<CelestialBody> bodies = e.level().registryAccess().lookup(CelestialBody.REGISTRY).orElse(null);
        if (bodies == null) return; // a server without our datapack registry: nothing to draw
        if (SaturnRings.weightless(e.level())) {
            fromTheRing(e, bodies);
            return;
        }
        if (e.level().dimension() != CelestialBody.SYSTEM) {
            planetInSky(e, bodies);
            return;
        }
        double time = e.level().getGameTime() + e.deltaTracker().getGameTimeDeltaPartialTick(false);
        var cam = e.camera().position();
        for (CelestialBody b : bodies) {
            if (b.isRing()) continue; // its planet wears it
            Vector3d c = b.centre(bodies, time).sub(cam.x, cam.y, cam.z);
            Quaterniond axis = b.axis(bodies, time);
            Body seen = body(bodies, b, c, b.radius(), b.spin(bodies, time));
            BODIES.add(axis == null ? seen : seen.turned(axis));
            if (b.parent().isEmpty()) sun = c;
        }
        BODIES.sort(Comparator.comparingDouble((Body b) -> b.centre.length()).reversed());
    }

    /** Air over the edge of the ringed planet seen from its rings, as a share of its radius, and its colour. */
    private static final double RING_VIEW_AIR = 0.02;
    private static final int RING_VIEW_AIR_COLOR = 0xB4F2D9A0;

    /**
     * From a planet's ring (docs/planeten/saturn.md): the planet beside the ring plane at its true place and size (the
     * dimension is the ring at scale), the sun circling a little above the plane until it sets behind the planet, the
     * planet's moons along the horizon, our stars turning with it all, and the ring itself out to the horizon ({@link RingSky}).
     */
    private static void fromTheRing(SpaceRSClient.Extraction e, Registry<CelestialBody> bodies) {
        CelestialBody ring = CelestialBody.of(e.level());
        CelestialBody planet = ring == null ? null : ring.parent().flatMap(bodies::getOptional).orElse(null);
        CelestialBody star = planet == null ? null : planet.parent().flatMap(bodies::getOptional).orElse(null);
        if (star == null) return;
        double time = e.level().getGameTime() + e.deltaTracker().getGameTimeDeltaPartialTick(false), scale = ring.ringScale();
        double bearing = ring.sunBearing(bodies, time);
        double[] s = RingTerrain.sun(bearing);
        var cam = e.camera().position();
        stars = true;
        starSpin = ring.spin(bodies, time);
        sun = new Vector3d(s).mul(planet.distance() * scale);
        BODIES.add(body(bodies, star, sun, star.radius() * scale, 0));
        Vector3d eye = new Vector3d(cam.x, cam.y - RingTerrain.PLANE, cam.z), light = new Vector3d(s);
        for (CelestialBody b : bodies) {
            if (b != planet && !b.parent().equals(ring.parent()) || b.isRing()) continue;
            Vector3d c = b.centre(bodies, time).sub(planet.centre(bodies, time)).rotateY(starSpin).mul(scale).sub(eye);
            Body seen = body(bodies, b, c, b.radius() * scale, b.spin(bodies, time) - starSpin).lit(light);
            BODIES.add(b == planet ? new Body(c, seen.radius, seen.row, seen.tint, 0, false, seen.spin, RING_VIEW_AIR, RING_VIEW_AIR_COLOR, light, false) : seen);
        }
        BODIES.sort(Comparator.comparingDouble((Body b) -> b.centre.length()).reversed());
        RingSky.extract(eye, bearing, Minecraft.getInstance().options.getEffectiveRenderDistance() * 16, e.level().getGameTime());
    }

    /** Whether the camera is under water on Europa: neither sun nor planets shine through the dark ocean. */
    public static boolean inEuropasOcean() {
        Minecraft mc = Minecraft.getInstance();
        return mc.level != null && mc.level.dimension() == de.spacers.world.Europa.DIMENSION
                && mc.gameRenderer.mainCamera().getFluidInCamera() == net.minecraft.world.level.material.FogType.WATER;
    }

    /** How much of sun, stars and planets gets through the air at the camera: nothing under Titan's haze or the cloud tops of Uranus and Neptune, all of it elsewhere. */
    public static float clear(Level level) {
        return sight() * air(level);
    }

    private static float air(Level level) {
        var at = Minecraft.getInstance().gameRenderer.mainCamera().position();
        double y = at.y;
        if (level.dimension() == Neptune.DIMENSION) return 1 - (float) GasGiant.NEPTUNE.clouds(at.x, at.z, y, level.getGameTime());
        return level.dimension() == Titan.DIMENSION ? 1 - (float) TitanAir.cover(y) : level.dimension() == Uranus.DIMENSION ? 1 - (float) UranusAir.clouds(y) : 1;
    }

    /** 1, down to 0 for whoever is struck with blindness or darkness: our sky knows nothing of the fog that closes in on them. */
    static float sight() {
        if (!(Minecraft.getInstance().getCameraEntity() instanceof LivingEntity seer)) return 1;
        float partial = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
        return seer.hasEffect(MobEffects.BLINDNESS) ? 0 : 1 - Math.clamp(seer.getEffectBlendFactor(MobEffects.DARKNESS, partial), 0, 1);
    }

    /** Whether vanilla's sun shows on {@code level}; not over Uranus, whose sun circles near its pole and is drawn by {@link #overUranus}. */
    public static boolean vanillaSun(Level level) {
        return level.dimension() != Uranus.DIMENSION;
    }

    /** The rings over Uranus and Neptune: where the planet's middle is from the camera, its pole; {@code null} elsewhere. */
    private static @Nullable Body ringsAbove;

    /**
     * From Uranus' cloud tops (docs/planeten/uranus.md): a planet that lies on its side has no day in its sky, so everything stands
     * where it truly is, turned with the planet: the sun near the north pole, the moons in their tilted orbits, the two planets
     * with the nearest orbits as points, and the thin rings from horizon to horizon.
     */
    private static void overUranus(SpaceRSClient.Extraction e, Registry<CelestialBody> bodies, CelestialBody self, float clear) {
        CelestialBody star = self.parent().flatMap(bodies::getOptional).orElse(null);
        if (star == null) return;
        var cam = e.camera().position();
        double time = e.level().getGameTime() + e.deltaTracker().getGameTimeDeltaPartialTick(false);
        Matrix3d sky = self.toSky(bodies, time, cam.x, cam.z);
        Vector3d here = self.centre(bodies, time);
        sun = sky.transform(star.centre(bodies, time).sub(here));
        BODIES.add(body(bodies, star, sun, sun.length() * SUN_WIDTH, 0));
        var id = bodies.getResourceKey(self).map(ResourceKey::identifier);
        Vector3d down = new Vector3d(0, -self.radius(), 0);
        for (CelestialBody b : bodies) {
            if (!b.parent().equals(id) || b.isRing()) continue;
            Vector3d c = sky.transform(b.centre(bodies, time).sub(here)).add(down);
            Body seen = body(bodies, b, c, b.radius(), Math.atan2(-c.z, -c.x));
            // by day only the lit side stands out against the bright sky, as with our own moon
            BODIES.add(new Body(c, seen.radius, seen.row, seen.tint, 0, false, seen.spin, 0, 0, new Vector3d(sun).normalize(), UranusAir.day(cam.z) > 0.5));
        }
        neighbours(bodies, self, 0, time, 100_000, 1, sky);
        BODIES.replaceAll(b -> b.faded(clear));
        BODIES.sort(Comparator.comparingDouble((Body b) -> b.centre.length()).reversed());
        Vector3d pole = sky.transform(self.axis(bodies, time).transform(new Vector3d(0, 1, 0)));
        ringsAbove = new Body(down, self.radius(), URANUS, ARGB.white(clear), self.ring(), false, 0, 0, 0, null, false).turned(new Quaterniond().rotationTo(new Vector3d(0, 1, 0), pole));
    }

    /** Half the width of the sun over Uranus, as a share of its distance: 2° across, a quarter of the sun over Earth. */
    private static final double SUN_WIDTH = 0.018;

    /** How far a ringed planet's ring is tipped towards us, degrees: its moons circle in the plane of the ring and would only see a line. */
    private static final double RING_TIP = 5;

    /** Turns the pole of a planet in direction {@code dir} square to the line of sight and north (-z), as from a moon over its equator, tipped by {@link #RING_TIP}. */
    private static Quaterniond upright(Vector3d dir) {
        Vector3d to = new Vector3d(dir).normalize(), pole = new Vector3d(0, 0, -1);
        pole.sub(new Vector3d(to).mul(pole.dot(to))).normalize().mul(Math.cos(Math.toRadians(RING_TIP))).sub(new Vector3d(to).mul(Math.sin(Math.toRadians(RING_TIP))));
        return new Quaterniond().rotationTo(new Vector3d(0, 1, 0), pole);
    }

    /**
     * On a moon, its planet stands still where the place on the tidally locked moon puts it ({@link CelestialBody#planetInSky}):
     * the Earth 55° above the south at x = 0, z = 0 (docs/planeten/mond.md), Mars overhead there (docs/planeten/phobos.md),
     * below the horizon on the far side. It shows its true phase (sun, planet and moon in system space), its lit side
     * turned towards vanilla's sun; while the moon is in the planet's shadow a dark disc covers vanilla's sun. On a planet,
     * its own moons cross the sky (docs/planeten/mars.md: Phobos and Deimos), hidden by a dust storm; on a moon, so do its
     * sister moons, as small points. The nearest planets shine as points, in the overworld only when the stars show.
     * Vanilla draws sun and stars there.
     */
    private static void planetInSky(SpaceRSClient.Extraction e, Registry<CelestialBody> bodies) {
        CelestialBody body = CelestialBody.of(e.level());
        float clear = clear(e.level());
        if (body == null || inEuropasOcean() || clear <= 0) return;
        if (e.level().dimension() == Uranus.DIMENSION) {
            overUranus(e, bodies, body, clear);
            return;
        }
        float partial = e.deltaTracker().getGameTimeDeltaPartialTick(false);
        // vanilla sun: angle 0 at noon overhead, rising in the east (+x)
        double a = Math.toRadians(e.camera().attributeProbe().getValue(EnvironmentAttributes.SUN_ANGLE, partial));
        sun = new Vector3d(-Math.sin(a), Math.cos(a), 0).mul(1e9);
        double d = 100_000;
        CelestialBody planet = body.parent().flatMap(bodies::getOptional).orElse(null);
        boolean moon = planet != null && planet.parent().isPresent(); // a planet's parent is the sun
        double time = e.level().getGameTime() + partial;
        if (moon) {
            double share = body.eclipse(bodies, time);
            if (share > 0) { // the sun behind the planet: a disc of the black sky over vanilla's sun (painted first, a bit further)
                double r = Math.sin(Math.toRadians(ECLIPSE_SIZE * CelestialBody.sunScale(e.level())));
                BODIES.add(new Body(new Vector3d(sun).normalize(d * 1.01), d * 1.01 * r, PLAIN, ARGB.color((float) share, 0xFF000000), 0, false, 0, 0, 0, null, false));
            }
            var cam = e.camera().position();
            Vector3d dir = body.planetInSky(cam.x, cam.z).mul(d);
            double r = Math.sin(Math.toRadians(body.look().lockedWidth().orElse(20.0) / 2));
            if (dir.y > -r * d) {
                Body seen = body(bodies, planet, dir, d * r, planet.spin(bodies, time)).lit(phaseLight(dir, body.planetPhase(bodies, time)));
                BODIES.add(planet.ring() > 0 ? seen.turned(upright(dir)) : seen);
            }
        }
        boolean overworld = e.level().dimension() == Level.OVERWORLD;
        if (!overworld && Mars.storm(e.level()) > 0.3f) return; // a dust storm hides the sky
        GasGiant giant = GasGiant.of(e.level());
        var at = e.camera().position();
        if (giant != null && giant.clouds(at.x, at.z, at.y, time) > 0.5) return; // so do the clouds of Jupiter and Saturn
        if (giant == GasGiant.NEPTUNE) { // its thin rings over the equator, by latitude: the pole stands as high in the north as we are from the equator
            double lat = -Math.PI / 2 * Math.clamp(at.z / NeptuneAir.POLE, -1.0, 1.0);
            ringsAbove = new Body(new Vector3d(0, -body.radius(), 0), body.radius(), NEPTUNE, ARGB.white(clear), body.ring(), false, body.spin(bodies, time), 0, 0, null, false)
                    .turned(new Quaterniond().rotationTo(new Vector3d(0, 1, 0), new Vector3d(0, Math.sin(lat), -Math.cos(lat))));
        }
        int i = 0;
        var self = bodies.getResourceKey(body).map(ResourceKey::identifier);
        var around = moon ? body.parent() : self;
        for (CelestialBody other : overworld ? List.<CelestialBody>of() : bodies) { // the overworld's moon is vanilla's
            if (other.isRing() || !other.parent().equals(around) || bodies.getResourceKey(other).map(ResourceKey::identifier).equals(self)) continue;
            // the moon runs ahead of the sky along its orbit, so it lags behind the sun's daily path; the orbits are
            // tilted to the south so the moons do not keep crossing the sun
            double m = a - 2 * Math.PI * time / other.period() - Math.toRadians(other.phase()), tilt = Math.toRadians(15 + 10 * i);
            Vector3d c = new Vector3d(-Math.sin(m), Math.cos(m) * Math.cos(tilt), Math.cos(m) * Math.sin(tilt)).mul(d);
            double width = moon ? SISTER_SIZE : MOON_SIZE / Math.sqrt(other.distance() / 3000);
            // tidally locked: the near side (longitude 0) faces us
            BODIES.add(body(bodies, other, c, d * Math.sin(Math.toRadians(width / 2)), Math.atan2(-c.z, -c.x)));
            i++;
        }
        // in the overworld the planets come out with the stars (and above the build height, where those get bright)
        float shine = overworld ? Math.min(1, 2 * e.camera().attributeProbe().getValue(EnvironmentAttributes.STAR_BRIGHTNESS, partial))
                * (1 - e.level().getRainLevel(partial)) : 1;
        if (!moon && planet != null && shine > 0) neighbours(bodies, body, a, time, d, shine, null);
        if (clear < 1) BODIES.replaceAll(b -> b.faded(clear));
        BODIES.sort(Comparator.comparingDouble((Body b) -> b.centre.length()).reversed());
    }

    /**
     * On a planet, the two planets with the nearest orbits shine as bright points on the sun's path (docs/planeten/merkur.md:
     * Venus and Earth), at their true angle from the sun as seen from here, as bright as their size and distances make
     * them ({@link #SHINE}) and lit at their true phase angle, so a near inner planet shows as a sickle. With {@code sky} (from system
     * space into this sky) they stand where that puts them instead.
     */
    private static void neighbours(Registry<CelestialBody> bodies, CelestialBody self, double sunAngle, double time, double d, float fade, @Nullable Matrix3d sky) {
        CelestialBody star = self.parent().flatMap(bodies::getOptional).orElse(null);
        if (star == null) return;
        Vector3d here = self.centre(bodies, time), toSun = star.centre(bodies, time).sub(here);
        bodies.stream().filter(b -> b != self && b.parent().equals(self.parent()))
                .sorted(Comparator.comparingDouble(b -> Math.abs(b.distance() - self.distance()))).limit(2).forEach(other -> {
                    Vector3d to = other.centre(bodies, time).sub(here);
                    // signed angle from the sun in the orbit plane (x/z)
                    double m = sunAngle - Math.atan2(toSun.x * to.z - toSun.z * to.x, toSun.x * to.x + toSun.z * to.z);
                    Vector3d c = (sky == null ? new Vector3d(-Math.sin(m), Math.cos(m), 0.05) : sky.transform(to, new Vector3d())).normalize().mul(d);
                    Vector3d oSun = star.centre(bodies, time).sub(other.centre(bodies, time));
                    double phase = oSun.angle(new Vector3d(to).negate()); // sun–planet–us
                    double shine = Math.clamp(Math.sqrt(SHINE * other.radius() * other.radius() / (oSun.lengthSquared() * to.lengthSquared())), MIN_SHINE, 1);
                    int tint = ARGB.color(fade, ARGB.scaleRGB(ARGB.srgbLerp(0.5f, other.color(), 0xFFFFFFFF), (float) shine));
                    BODIES.add(new Body(c, d * Math.sin(Math.toRadians(PLANET_POINT / 2)), PLAIN, tint, 0, false, 0, 0, 0, phaseLight(c, phase), true));
                });
    }

    /** Light on a body at {@code c} (from the camera) seen at {@code phase} (sun–body–us): from that angle away from us, turned towards the sun in our sky. */
    private static Vector3d phaseLight(Vector3d c, double phase) {
        Vector3d view = new Vector3d(c).normalize().negate(), side = new Vector3d(sun).normalize();
        side.sub(new Vector3d(view).mul(side.dot(view)));
        return side.lengthSquared() < 1e-9 ? view : view.mul(Math.cos(phase)).add(side.normalize().mul(Math.sin(phase)));
    }

    /** Before everything else in the sky, so clouds ({@link SaturnSkyFx}) and ships cover it. */
    private static final int ORDER = -9;

    static void submit(SpaceRSClient.Submission e) {
        if (BODIES.isEmpty()) return;
        float far = e.levelState().cameraRenderState.depthFar;
        PoseStack ps = e.poseStack();
        e.collector().order(ORDER).submitCustomGeometry(ps, SKY, (pose, vc) -> {
            float d = far * 0.95f;
            float cos = (float) Math.cos(starSpin), sin = (float) Math.sin(starSpin);
            for (int i = 0; stars && i < STAR_DATA.length; i += 3)
                vertex(vc, pose, (STAR_DATA[i] * cos + STAR_DATA[i + 2] * sin) * d, STAR_DATA[i + 1] * d, (STAR_DATA[i + 2] * cos - STAR_DATA[i] * sin) * d, 0.5, PLAIN + 0.5, ARGB.gray(0.6f + 0.4f * (i / 12 % 5) / 4f));
            for (Body b : BODIES) body(vc, pose, b, far, false);
            RingSky.draw(vc, pose, far);
            if (ringsAbove != null) ringsAbove(vc, pose, ringsAbove, far * 0.9);
        });
        if (BODIES.stream().anyMatch(b -> scale(b, far) == 1))
            e.collector().order(ORDER).submitCustomGeometry(ps, DEPTH, (pose, vc) -> {
                for (Body b : BODIES) if (scale(b, far) == 1) body(vc, pose, b, far, true);
            });
    }

    /** Largest scale (at most true size) that keeps the cap seen from here, and any ring, inside the far plane. */
    private static double scale(Body b, float far) {
        double dist = b.centre.length();
        double reach = Math.max(Math.sqrt(Math.max(dist * dist - b.radius * b.radius, 1)), b.ring > 0 ? dist + b.ring : 0);
        return Math.min(1, far * 0.9 / reach);
    }

    /** The body, its ring and glow; for the depth pass only the sphere. */
    private static void body(VertexConsumer vc, PoseStack.Pose pose, Body b, float far, boolean depthOnly) {
        double dist = b.centre.length();
        double s = scale(b, far);
        Vector3d c = new Vector3d(b.centre).mul(s);
        double r = b.radius * s;
        Vector3d toSun = b.light != null ? b.light : new Vector3d(sun).mul(s).sub(c).normalize();
        double angle = Math.toDegrees(Math.asin(Math.min(1, b.radius / dist)));
        int lon = (int) Math.clamp(angle * 2, 24, 64), lat = lon / 2;
        if (b.ring > 0 && !depthOnly) ring(vc, pose, b, c, s, toSun, true);
        for (int i = 0; i < lat; i++) {
            for (int j = 0; j < lon; j++) {
                int[][] ij = {{i, j}, {i + 1, j}, {i + 1, j + 1}, {i, j + 1}};
                Vector3d[] n = new Vector3d[4];
                boolean seen = false; // drawn when any corner faces the camera, so the rim has no gaps
                for (int k = 0; k < 4; k++) {
                    n[k] = sphere(ij[k][0], ij[k][1], lat, lon, b.spin);
                    if (b.axis != null) b.axis.transform(n[k]);
                    seen |= c.dot(n[k]) + r < 0; // (c + k·r)·k < 0: the corner's normal points at the camera
                }
                if (!seen) continue;
                for (int k = 0; k < 4; k++) {
                    double sunlit = Math.max(0, n[k].dot(toSun)), light = b.glow ? 1 : AMBIENT + (1 - AMBIENT) * sunlit;
                    // a planet point's night side is clear, not dark: only the lit sickle shows against a bright sky
                    int color = b.point ? ARGB.color((int) (ARGB.alpha(b.tint) * Math.sqrt(sunlit)), b.tint) : ARGB.scaleRGB(b.tint, (float) light);
                    double v = b.row + Math.clamp((double) ij[k][0] / lat, ROW_EDGE, 1 - ROW_EDGE);
                    vertex(vc, pose, c.x + n[k].x * r, c.y + n[k].y * r, c.z + n[k].z * r, (double) ij[k][1] / lon, v, color);
                }
            }
        }
        if (b.row == NEPTUNE) darkSpot(vc, pose, b, c, depthOnly ? r * 1.001 : r, toSun);
        if (depthOnly) return;
        if (b.ring > 0) ring(vc, pose, b, c, s, toSun, false);
        if (b.glow) { // a bright corona fading out to four times the sun's width
            halo(vc, pose, c, r, 1, 1.5, ARGB.color(150, SUN_GLOW), ARGB.color(50, SUN_GLOW), null);
            halo(vc, pose, c, r, 1.5, 4, ARGB.color(50, SUN_GLOW), ARGB.color(0, SUN_GLOW), null);
        } else if (b.rim > 0) { // air: a soft band over the edge and out past it, bright on the day side and against the sun
            halo(vc, pose, c, r, 1 - b.rim / 2, 1, ARGB.color(0, b.rimColor), b.rimColor, toSun);
            halo(vc, pose, c, r, 1, 1 + b.rim, b.rimColor, ARGB.color(0, b.rimColor), toSun);
        }
    }

    /**
     * A flat band facing the camera around the edge of the disc a sphere (centre {@code c}, radius {@code r}) shows,
     * from {@code inner} to {@code outer} times the edge's radius, its colour fading from {@code from} to {@code to};
     * with {@code toSun}, brighter on the lit side and all round when the sun stands behind the sphere.
     */
    private static void halo(VertexConsumer vc, PoseStack.Pose pose, Vector3d c, double r, double inner, double outer, int from, int to,
            @Nullable Vector3d toSun) {
        double d2 = c.lengthSquared();
        if (d2 <= r * r) return;
        // the visible edge is a circle nearer than the centre: at c·(1 − r²/d²), radius r·sqrt(1 − r²/d²)
        Vector3d e = new Vector3d(c).mul(1 - r * r / d2), n = new Vector3d(c).normalize();
        double edge = r * Math.sqrt(1 - r * r / d2);
        Vector3d u = n.cross(Math.abs(n.y) < 0.9 ? 0 : 1, Math.abs(n.y) < 0.9 ? 1 : 0, 0, new Vector3d()).normalize(), v = n.cross(u, new Vector3d());
        double behind = toSun == null ? 0 : 0.7 * Math.pow(Math.max(0, n.dot(toSun)), 3);
        int steps = 64;
        for (int i = 0; i < steps; i++) {
            double[] a = {2 * Math.PI * i / steps, 2 * Math.PI * (i + 1) / steps};
            double[][] corner = {{a[0], inner}, {a[0], outer}, {a[1], outer}, {a[1], inner}};
            for (double[] k : corner) {
                Vector3d dir = new Vector3d(u).mul(Math.cos(k[0])).add(new Vector3d(v).mul(Math.sin(k[0])));
                float lit = toSun == null ? 1 : (float) Math.clamp(0.15 + 0.85 * dir.dot(toSun) + behind, 0, 1);
                int col = k[1] == inner ? from : to;
                Vector3d p = dir.mul(edge * k[1]).add(e);
                vertex(vc, pose, p.x, p.y, p.z, 0.5, PLAIN + 0.5, ARGB.color((int) (ARGB.alpha(col) * lit), col));
            }
        }
    }

    /**
     * A planet's ring in the x/z plane, or square to its tipped axis: the half behind the planet before it, the half in front after it; bands and gaps from
     * the atlas, dark where the planet's shadow falls.
     */
    private static void ring(VertexConsumer vc, PoseStack.Pose pose, Body b, Vector3d c, double s, Vector3d toSun, boolean back) {
        double inner = b.radius * 1.25, outer = b.ring;
        int steps = 128, bands = 8;
        for (int i = 0; i < steps; i++) {
            double a0 = 2 * Math.PI * i / steps, a1 = 2 * Math.PI * (i + 1) / steps, mid = (a0 + a1) / 2;
            boolean behind = ringPoint(b, mid, outer * s).add(c).lengthSquared() > c.lengthSquared();
            if (behind != back) continue;
            for (int k = 0; k < bands; k++) {
                double[][] corner = {{a0, k}, {a0, k + 1}, {a1, k + 1}, {a1, k}};
                for (double[] q : corner) {
                    double rr = inner + (outer - inner) * q[1] / bands;
                    Vector3d p = ringPoint(b, q[0], rr); // from the planet's centre, true size
                    // shadow behind the planet: by the distance from the line through its centre towards the sun, with a
                    // soft edge so the coarse ring mesh shows no steps
                    double along = p.dot(toSun), off = Math.sqrt(new Vector3d(toSun).mul(along).sub(p).lengthSquared()) / b.radius;
                    double lit = along >= 0 ? 1 : Math.clamp((off - 0.9) / 0.2, 0, 1);
                    float light = (float) (AMBIENT + (1 - AMBIENT) * 0.75 * lit);
                    vertex(vc, pose, c.x + p.x * s, c.y + p.y * s, c.z + p.z * s, q[1] / bands, ringRow(b) + 0.5, ARGB.scaleRGB(ARGB.color(ARGB.alpha(b.tint), 0xFFFFFF), light));
                }
            }
        }
        if (b.row == NEPTUNE) for (Vector3d[] quad : arcs(b)) {
            if (new Vector3d(quad[0]).mul(s).add(c).lengthSquared() > c.lengthSquared() != back) continue;
            for (Vector3d p : quad) vertex(vc, pose, c.x + p.x * s, c.y + p.y * s, c.z + p.z * s, 0.5, PLAIN + 0.5, ARC);
        }
    }

    private static double ringRow(Body b) {
        return b.row == URANUS ? URANUS_RING : b.row == NEPTUNE ? NEPTUNE_RING : RING;
    }

    /** The five arcs in Neptune's outer ring, from and to, degrees: Fraternité, Égalité 1 and 2, Liberté, Courage; half their width as a share of the planet's radius, their colour. */
    private static final double[][] ARCS = {{247, 257}, {261, 264}, {265, 266}, {276, 280}, {284.5, 285.5}};
    private static final double ARC_AT = 2.543, ARC_HALF = 0.012;
    private static final int ARC = 0xE6D8C8BC;

    /** The arcs as quads from the planet's centre; they go round one and a half times while the planet turns once. */
    private static List<Vector3d[]> arcs(Body b) {
        List<Vector3d[]> quads = new ArrayList<>();
        for (double[] arc : ARCS)
            for (double from = arc[0]; from < arc[1]; from += 2) {
                double a = Math.toRadians(from) - 1.5 * b.spin, e = Math.toRadians(Math.min(from + 2, arc[1])) - 1.5 * b.spin, in = (ARC_AT - ARC_HALF) * b.radius, out = (ARC_AT + ARC_HALF) * b.radius;
                quads.add(new Vector3d[] {ringPoint(b, a, in), ringPoint(b, a, out), ringPoint(b, e, out), ringPoint(b, e, in)});
            }
        return quads;
    }

    /** Neptune's dark spot on the ball where it is just now ({@link NeptuneAir#spot}), soft at the edge, with the white clouds along its side towards the pole. */
    private static void darkSpot(VertexConsumer vc, PoseStack.Pose pose, Body b, Vector3d c, double r, Vector3d toSun) {
        NeptuneAir.Spot spot = NeptuneAir.spot(now);
        double[] out = {0, 0.4, 0.8, 1.05, 1.05, 1.2, 1.45}, dark = {0.95, 0.9, 0.75, 0}, bright = {0, 0.85, 0};
        int around = 40;
        for (int k = 0; k < out.length - 1; k++) {
            if (k == 3) continue; // between the spot and its clouds
            for (int i = 0; i < around; i++) {
                double[][] q = {{k, i}, {k + 1, i}, {k + 1, i + 1}, {k, i + 1}};
                Vector3d[] n = new Vector3d[4];
                int[] color = new int[4];
                boolean seen = false;
                for (int j = 0; j < 4; j++) {
                    int ring = (int) q[j][0];
                    double a = 2 * Math.PI * q[j][1] / around, u = out[ring] * Math.cos(a), v = out[ring] * Math.sin(a);
                    n[j] = SphereMap.toSphere(spot.x() + u * NeptuneAir.SPOT_A * spot.size(), spot.z() + v * NeptuneAir.SPOT_B * spot.size(), NeptuneAir.AROUND).rotateY(-b.spin);
                    if (b.axis != null) b.axis.transform(n[j]);
                    seen |= c.dot(n[j]) + r < 0;
                    double alpha = ring < 4 ? dark[ring] : bright[ring - 4] * Math.max(0, Math.sin(a) * spot.side() - 0.3) / 0.7;
                    color[j] = ARGB.multiplyAlpha(ARGB.scaleRGB(ring < 4 ? 0xFF16286C : 0xFFF2F8FF, (float) (AMBIENT + (1 - AMBIENT) * Math.max(0, n[j].dot(toSun)))), (float) (alpha * spot.power()));
                }
                if (seen) for (int j = 0; j < 4; j++) vertex(vc, pose, c.x + n[j].x * r, c.y + n[j].y * r, c.z + n[j].z * r, 0.5, PLAIN + 0.5, color[j]);
            }
        }
    }

    /** The rings of the planet under our feet as they span the sky at {@code d}, fading out towards the horizon that hides the rest. */
    private static void ringsAbove(VertexConsumer vc, PoseStack.Pose pose, Body b, double d) {
        double inner = b.radius * 1.55, first = (inner - 1.25 * b.radius) / (b.ring - 1.25 * b.radius);
        int steps = 256;
        for (int i = 0; i < steps; i++) {
            Vector3d[] p = new Vector3d[4];
            for (int k = 0; k < 4; k++) p[k] = ringPoint(b, 2 * Math.PI * (i + k / 2) / steps, k == 1 || k == 2 ? b.ring : inner).add(b.centre).normalize();
            if (p[0].y <= 0 && p[1].y <= 0 && p[2].y <= 0 && p[3].y <= 0) continue;
            for (int k = 0; k < 4; k++) {
                float share = (float) Math.clamp(p[k].y / 0.1, 0, 1);
                vertex(vc, pose, p[k].x * d, p[k].y * d, p[k].z * d, k == 1 || k == 2 ? 1 : first, ringRow(b) + 0.5, ARGB.multiplyAlpha(b.tint, share));
            }
        }
        if (b.row == NEPTUNE) for (Vector3d[] quad : arcs(b)) for (Vector3d q : quad) {
            q.add(b.centre).normalize();
            vertex(vc, pose, q.x * d, q.y * d, q.z * d, 0.5, PLAIN + 0.5, ARGB.multiplyAlpha(ARC, (float) Math.clamp(q.y / 0.1, 0, 1) * ARGB.alphaFloat(b.tint)));
        }
    }

    /** Point of the ring at {@code angle}, {@code r} from the planet's centre. */
    private static Vector3d ringPoint(Body b, double angle, double r) {
        Vector3d p = new Vector3d(Math.cos(angle) * r, 0, -Math.sin(angle) * r);
        return b.axis == null ? p : b.axis.transform(p);
    }

    /** Unit vector at polar angle step i (from +y) and longitude step j (from +x towards +z), turned by {@code spin}. */
    private static Vector3d sphere(int i, int j, int lat, int lon, double spin) {
        double t = Math.PI * i / lat, p = 2 * Math.PI * j / lon + spin;
        return new Vector3d(Math.sin(t) * Math.cos(p), Math.cos(t), Math.sin(t) * Math.sin(p));
    }

    /** {@code row} counts atlas rows (a fraction is the place within the row). */
    static void vertex(VertexConsumer vc, PoseStack.Pose pose, double x, double y, double z, double u, double row, int color) {
        vc.addVertex(pose, (float) x, (float) y, (float) z).setUv((float) u, (float) (row / ATLAS.size())).setColor(color);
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
