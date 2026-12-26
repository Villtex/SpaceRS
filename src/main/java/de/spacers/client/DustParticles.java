package de.spacers.client;

import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;

import de.spacers.SpaceRS;
import de.spacers.world.Wind;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.oit.OitPipelineSet;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.Identifier;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.state.level.QuadParticleRenderState;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

/**
 * The particles of a Mars dust storm (Teil 13b, spawned by {@link DustStormFx}). Their textures are white and soft
 * edged (tools/textures.py, dust()); each particle takes one of the storm's colours.
 */
final class DustParticles {
    /** Wind speed at full gust, blocks per tick (22 m/s, a strong Mars storm). */
    static final double SPEED = 1.1;
    /** How fast a dust devil wanders with the wind, as a share of {@link #SPEED}. */
    static final double DEVIL_DRIFT = 0.12;
    /** Rust, ochre, pale dust and dark basalt grains. */
    private static final int[] COLORS = {0xB5603A, 0xC9A27A, 0xD8B48C, 0x9C5A36, 0x6E4A36};

    /**
     * Vanilla's particle shader drops every pixel under alpha 0.1, so a soft billow blown up to several blocks gets a
     * hard, jagged rim. The dust draws with a copy of it that fades out to nothing (shaders/core/dust.fsh), also in
     * the order-independent transparency mode (which needs its own pipelines, or particles crash there).
     */
    static final RenderPipeline PIPELINE = RenderPipeline.builder(RenderPipelines.PARTICLE_SNIPPET)
            .withLocation(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "pipeline/dust"))
            .withFragmentShader(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "core/dust"))
            .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).build();
    static final OitPipelineSet OIT = OitPipelineSet.builder("spacers_dust",
            RenderPipeline.builder(RenderPipelines.OIT_PARTICLE_SNIPPET).withFragmentShader(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "core/dust"))).build();
    private static final SingleQuadParticle.Layer LAYER = new SingleQuadParticle.Layer(true, TextureAtlas.LOCATION_PARTICLES, PIPELINE, OIT);

    private DustParticles() {}

    private static void tint(SingleQuadParticle p, RandomSource random, float shade) {
        int c = COLORS[random.nextInt(COLORS.length)];
        float s = shade * (0.9f + 0.2f * random.nextFloat());
        p.setColor(Math.min(1, (c >> 16 & 255) / 255f * s), Math.min(1, (c >> 8 & 255) / 255f * s), Math.min(1, (c & 255) / 255f * s));
    }

    /** Fade in over {@code in} ticks and out over {@code out}, as 0 to 1. */
    private static float envelope(int age, int lifetime, float in, float out) {
        return Mth.clamp(Math.min(age / in, (lifetime - age) / out), 0, 1);
    }

    /** A grain of sand racing with the wind as a streak, fluttering up and down in the gusts. */
    static class Grain extends SingleQuadParticle {
        private final float flutter, peak;

        Grain(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, TextureAtlasSprite sprite) {
            super(level, x, y, z, sprite);
            this.xd = xd;
            this.yd = yd;
            this.zd = zd;
            hasPhysics = false;
            lifetime = 30 + random.nextInt(30);
            quadSize = 0.08f + random.nextFloat() * random.nextFloat() * 0.3f;
            flutter = random.nextFloat() * Mth.TWO_PI;
            peak = 0.8f + random.nextFloat() * 0.2f;
            alpha = 0;
            tint(this, random, 1.3f);
        }

        /**
         * Faces the camera like any particle, turned so a streak lies along its flight as seen on screen: the motion of
         * its projection, (v·d − p·v_d) / d² in the camera's frame, so grains blowing at the camera fly out of the middle.
         */
        @Override
        public void extract(QuadParticleRenderState state, Camera camera, float partial) {
            Quaternionf rotation = new Quaternionf();
            getFacingCameraMode().setRotation(rotation, camera, partial);
            Vec3 cam = camera.position();
            Vector3f p = rotation.transformInverse(new Vector3f((float) (Mth.lerp(partial, xo, x) - cam.x),
                    (float) (Mth.lerp(partial, yo, y) - cam.y), (float) (Mth.lerp(partial, zo, z) - cam.z)));
            Vector3f v = rotation.transformInverse(new Vector3f((float) xd, (float) yd, (float) zd));
            float d = Math.abs(p.z), vd = Math.signum(p.z) * v.z;
            rotation.rotateZ((float) Math.atan2(v.y * d - p.y * vd, v.x * d - p.x * vd));
            extractRotatedQuad(state, camera, rotation, partial);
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
            double t = level.getGameTime(), speed = SPEED * (0.7 + 0.3 * peak);
            // ease towards the gusting wind, bob on its eddies
            xd += (Wind.x(t) * speed - xd) * 0.08;
            zd += (Wind.z(t) * speed - zd) * 0.08;
            yd += Mth.sin(age * 0.45f + flutter) * 0.012 - yd * 0.08;
            move(xd, yd, zd);
            // right in front of the lens a grain would be a big blurred bar: let it pass unseen
            double near = Math.sqrt(Minecraft.getInstance().gameRenderer.mainCamera().position().distanceToSqr(x, y, z));
            alpha = peak * envelope(age, lifetime, 4, 8) * (float) Mth.clamp((near - 1.5) / 2.5, 0, 1);
        }

        @Override
        protected Layer getLayer() {
            return LAYER;
        }
    }

    /** A shred of cloud torn along by the wind on Saturn ({@link SaturnSkyFx}) or Neptune: keeps its speed, ends at the hull of a ship. */
    static final class Shred extends Grain {
        private final float strength;

        Shred(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, TextureAtlasSprite sprite) {
            super(level, x, y, z, xd, yd, zd, sprite);
            quadSize = 0.5f + 1.6f * random.nextFloat();
            strength = 0.25f + 0.35f * random.nextFloat();
            float[] c = NeptuneSkyFx.here() ? NeptuneSkyFx.color(new Vec3(x, y, z)) : SaturnSkyFx.color(new Vec3(x, y, z));
            float light = 0.85f + 0.5f * random.nextFloat();
            setColor(Math.min(1, c[0] * light), Math.min(1, c[1] * light), Math.min(1, c[2] * light));
        }

        @Override
        public void tick() {
            xo = x;
            yo = y;
            zo = z;
            if (age++ >= lifetime || TitanSkyFx.ship(level, x, y, z, 0.1)) {
                remove();
                return;
            }
            move(xd, yd, zd);
            double near = Math.sqrt(Minecraft.getInstance().gameRenderer.mainCamera().position().distanceToSqr(x, y, z));
            alpha = strength * envelope(age, lifetime, 6, 8) * (float) Mth.clamp((near - 2) / 4, 0, 1);
        }

        @Override
        protected int getLightCoords(float partial) {
            return 0xF000F0; // its colour is the fog's, light and all
        }
    }

    /** A billow of dust: big, soft and faint, turning slowly, swelling and drifting before it thins out. */
    static final class Cloud extends SingleQuadParticle {
        private final float spin, peak, phase;

        Cloud(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, TextureAtlasSprite sprite) {
            super(level, x, y, z, sprite);
            this.xd = xd;
            this.yd = yd;
            this.zd = zd;
            hasPhysics = false;
            lifetime = 90 + random.nextInt(70);
            quadSize = 3.5f + random.nextFloat() * 4.5f;
            roll = oRoll = random.nextFloat() * Mth.TWO_PI;
            spin = (random.nextFloat() - 0.5f) * 0.04f;
            peak = 0.35f + random.nextFloat() * 0.3f;
            phase = random.nextFloat() * Mth.TWO_PI;
            alpha = 0;
            tint(this, random, 0.95f);
        }

        @Override
        public void tick() {
            xo = x;
            yo = y;
            zo = z;
            oRoll = roll;
            if (age++ >= lifetime) {
                remove();
                return;
            }
            double t = level.getGameTime();
            xd += (Wind.x(t) * SPEED * 0.65 - xd) * 0.04;
            zd += (Wind.z(t) * SPEED * 0.65 - zd) * 0.04;
            yd = Mth.sin(age * 0.05f + phase) * 0.03;
            move(xd, yd, zd);
            roll += spin;
            quadSize *= 1.004f;
            alpha = peak * envelope(age, lifetime, 25, 40);
        }

        @Override
        protected Layer getLayer() {
            return LAYER;
        }
    }

    /**
     * A puff of a dust devil: circles the devil's axis (spawned on it, at the ground), climbs, and the funnel widens
     * upwards. The axis wanders with the wind exactly like {@link DustStormFx}'s devil. Spawn speeds carry the start:
     * x = radius at the ground, y = climb per tick, z = angle.
     */
    static final class Swirl extends SingleQuadParticle {
        private double cx, cz, angle, height;
        private final double base, radius, climb;
        private final float peak, grow;

        Swirl(ClientLevel level, double x, double y, double z, double radius, double climb, double angle, TextureAtlasSprite sprite) {
            super(level, x, y, z, sprite);
            cx = x;
            cz = z;
            base = y;
            this.radius = radius;
            this.climb = climb;
            this.angle = angle;
            hasPhysics = false;
            lifetime = 70 + random.nextInt(50);
            quadSize = 0.4f + random.nextFloat() * 0.5f;
            grow = 1.012f + random.nextFloat() * 0.01f;
            roll = oRoll = random.nextFloat() * Mth.TWO_PI;
            peak = 0.35f + random.nextFloat() * 0.3f;
            alpha = 0;
            tint(this, random, 1.05f);
            place();
            xo = this.x;
            yo = this.y;
            zo = this.z;
        }

        private void place() {
            double r = radius * (1 + height * 0.2);
            setPos(cx + Math.cos(angle) * r, base + height, cz + Math.sin(angle) * r);
        }

        @Override
        public void tick() {
            xo = x;
            yo = y;
            zo = z;
            oRoll = roll;
            if (age++ >= lifetime) {
                remove();
                return;
            }
            double t = level.getGameTime();
            cx += Wind.x(t) * SPEED * DEVIL_DRIFT;
            cz += Wind.z(t) * SPEED * DEVIL_DRIFT;
            angle += 0.18 + 0.5 / (1 + height); // fast and tight at the foot, slower up in the funnel
            height += climb;
            place();
            roll += 0.05f;
            quadSize *= grow;
            alpha = peak * envelope(age, lifetime, 8, 35);
        }

        @Override
        protected Layer getLayer() {
            return LAYER;
        }
    }

    /** A billow of a spoke over Saturn's rings: dark, still, thinning out slowly. */
    static final class Spoke extends SingleQuadParticle {
        private final float peak, spin;

        Spoke(ClientLevel level, double x, double y, double z, TextureAtlasSprite sprite) {
            super(level, x, y, z, sprite);
            hasPhysics = false;
            lifetime = 160 + random.nextInt(120);
            quadSize = 5 + random.nextFloat() * 5;
            roll = oRoll = random.nextFloat() * Mth.TWO_PI;
            spin = (random.nextFloat() - 0.5f) * 0.01f;
            peak = 0.4f + random.nextFloat() * 0.3f;
            alpha = 0;
            float shade = 0.10f + random.nextFloat() * 0.08f;
            setColor(shade, shade * 0.94f, shade * 1.15f);
        }

        @Override
        public void tick() {
            oRoll = roll;
            if (age++ >= lifetime) {
                remove();
                return;
            }
            roll += spin;
            alpha = peak * envelope(age, lifetime, 40, 60);
        }

        @Override
        protected Layer getLayer() {
            return LAYER;
        }
    }

    static ParticleProvider<SimpleParticleType> spoke(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Spoke(level, x, y, z, sprites.get(random));
    }

    static ParticleProvider<SimpleParticleType> grain(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Grain(level, x, y, z, xd, yd, zd, sprites.get(random));
    }

    static ParticleProvider<SimpleParticleType> shred(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Shred(level, x, y, z, xd, yd, zd, sprites.get(random));
    }

    static ParticleProvider<SimpleParticleType> cloud(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Cloud(level, x, y, z, xd, yd, zd, sprites.get(random));
    }

    static ParticleProvider<SimpleParticleType> swirl(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Swirl(level, x, y, z, xd, yd, zd, sprites.get(random));
    }

}
