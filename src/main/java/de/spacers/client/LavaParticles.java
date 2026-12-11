package de.spacers.client;

import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;

import de.spacers.Content;
import de.spacers.SpaceRS;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.Identifier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;

/**
 * Liquid lava thrown up by a Venus eruption (Teil 13m, sent by de.spacers.world.VenusVolcanoes): glowing blobs that
 * arc up, trail drips behind them so they read as ropes of lava, fall back, splash and cool where they land.
 */
final class LavaParticles {
    private static final int FULL_BRIGHT = 0xF000F0;
    private static final float GRAVITY = 0.05f;
    /** Vanilla's opaque particle pipeline, but glowing lava shows through fog (shaders/core/lava_blob.fsh). */
    static final RenderPipeline PIPELINE = RenderPipeline.builder(RenderPipelines.PARTICLE_SNIPPET)
            .withLocation(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "pipeline/lava_blob"))
            .withFragmentShader(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "core/lava_blob"))
            .withColorTargetState(ColorTargetState.DEFAULT).build();
    private static final SingleQuadParticle.Layer LAYER = new SingleQuadParticle.Layer(false, TextureAtlas.LOCATION_PARTICLES, PIPELINE);

    private LavaParticles() {}

    /** A blob of lava in flight; a head blob leaves a trail of smaller drips. */
    static final class Blob extends SingleQuadParticle {
        private final SpriteSet sprites;
        private final boolean head;
        private final float size;
        private int landed = -1;

        Blob(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, SpriteSet sprites, boolean head, float size) {
            super(level, x, y, z, sprites.get(level.getRandom()));
            this.sprites = sprites;
            this.head = head;
            this.xd = xd;
            this.yd = yd;
            this.zd = zd;
            hasPhysics = true;
            lifetime = head ? 160 : 14 + random.nextInt(10);
            this.size = quadSize = size;
            roll = oRoll = random.nextFloat() * Mth.TWO_PI;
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
            if (landed < 0) {
                yd -= head ? GRAVITY : GRAVITY * 0.4;
                xd *= 0.99;
                zd *= 0.99;
                double px = x, py = y, pz = z;
                move(xd, yd, zd);
                roll += 0.1f;
                if (head) {
                    // drips left behind between the last and the new spot: a rope of lava, not a dotted line
                    for (int i = 0; i < 2; i++) {
                        double f = random.nextDouble();
                        Minecraft.getInstance().particleEngine.add(new Blob(level, Mth.lerp(f, px, x), Mth.lerp(f, py, y), Mth.lerp(f, pz, z),
                                xd * 0.2 + (random.nextDouble() - 0.5) * 0.04, yd * 0.2, zd * 0.2 + (random.nextDouble() - 0.5) * 0.04, sprites, false, size * (0.55f + 0.2f * random.nextFloat())));
                    }
                }
                if (onGround || !head && age > lifetime / 2) {
                    landed = age;
                    if (head) {
                        // splash: a few pops, then the blob lies flat and cools
                        for (int i = 0; i < 3; i++) level.addParticle(ParticleTypes.LAVA, x, y + 0.1, z, 0, 0, 0);
                        lifetime = age + 30 + random.nextInt(30);
                        quadSize = size * 1.5f;
                        xd = yd = zd = 0;
                    }
                }
            }
            // cooling: white-hot to orange in the air, dark red once lying
            float cool = landed < 0 ? age / 160f * 0.2f : 0.3f + 0.6f * (age - landed) / (float) Math.max(1, lifetime - landed);
            setColor(1, 1 - cool * 0.8f, 1 - cool);
            if (!head) quadSize = size * (1 - age / (float) lifetime);
        }

        @Override
        protected int getLightCoords(float partial) {
            return FULL_BRIGHT;
        }

        @Override
        protected Layer getLayer() {
            return LAYER;
        }
    }

    /**
     * A fountain of lava, one packet a second: for its 20 ticks it throws blobs up from its spot. Spawn speeds carry the
     * shape: x = radius of the vent, y = upward speed of the blobs (their sideways speed scales with it).
     */
    static final class Fountain extends NoRenderParticle {
        private final double radius, power;

        Fountain(ClientLevel level, double x, double y, double z, double radius, double power) {
            super(level, x, y, z);
            this.radius = radius;
            this.power = power;
            lifetime = 20;
        }

        @Override
        public void tick() {
            if (age++ >= lifetime) {
                remove();
                return;
            }
            int n = (int) Math.ceil(power);
            for (int i = 0; i < n; i++) {
                double a = random.nextDouble() * Mth.TWO_PI, d = Math.sqrt(random.nextDouble()) * radius;
                double side = power * 0.25 * random.nextDouble();
                level.addParticle(Content.LAVA_BLOB.get(), true, true, x + Math.cos(a) * d, y, z + Math.sin(a) * d,
                        Math.cos(a) * side, power * (0.6 + 0.4 * random.nextDouble()), Math.sin(a) * side);
            }
        }
    }

    static ParticleProvider<SimpleParticleType> blob(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Blob(level, x, y, z, xd, yd, zd, sprites, true, 0.7f + random.nextFloat() * 0.8f);
    }

    static final ParticleProvider<SimpleParticleType> FOUNTAIN = (type, level, x, y, z, xd, yd, zd, random) -> new Fountain(level, x, y, z, xd, yd);
}
