package de.spacers.client;

import de.spacers.world.Wind;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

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

    /** A grain of sand racing with the wind, fluttering up and down in the gusts. */
    static final class Grain extends SingleQuadParticle {
        private final float flutter, peak;

        Grain(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, TextureAtlasSprite sprite) {
            super(level, x, y, z, sprite);
            this.xd = xd;
            this.yd = yd;
            this.zd = zd;
            hasPhysics = false;
            lifetime = 30 + random.nextInt(30);
            quadSize = 0.03f + random.nextFloat() * random.nextFloat() * 0.09f;
            flutter = random.nextFloat() * Mth.TWO_PI;
            peak = 0.55f + random.nextFloat() * 0.45f;
            alpha = 0;
            tint(this, random, 1);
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
            alpha = peak * envelope(age, lifetime, 4, 8);
        }

        @Override
        protected Layer getLayer() {
            return Layer.TRANSLUCENT;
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
            quadSize = 1.6f + random.nextFloat() * 3.4f;
            roll = oRoll = random.nextFloat() * Mth.TWO_PI;
            spin = (random.nextFloat() - 0.5f) * 0.04f;
            peak = 0.12f + random.nextFloat() * 0.2f;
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
            quadSize *= 1.006f;
            alpha = peak * envelope(age, lifetime, 25, 40);
        }

        @Override
        protected Layer getLayer() {
            return Layer.TRANSLUCENT;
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
            quadSize = 0.25f + random.nextFloat() * 0.35f;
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
            return Layer.TRANSLUCENT;
        }
    }

    static ParticleProvider<SimpleParticleType> grain(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Grain(level, x, y, z, xd, yd, zd, sprites.get(random));
    }

    static ParticleProvider<SimpleParticleType> cloud(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Cloud(level, x, y, z, xd, yd, zd, sprites.get(random));
    }

    static ParticleProvider<SimpleParticleType> swirl(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Swirl(level, x, y, z, xd, yd, zd, sprites.get(random));
    }

}
