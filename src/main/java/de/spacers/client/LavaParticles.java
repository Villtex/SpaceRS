package de.spacers.client;

import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.world.IoVolcanoes;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.oit.OitPipelineSet;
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
 * Liquid lava thrown up by an eruption on Venus (Teil 13m, sent by de.spacers.world.VenusVolcanoes) or Io (Teil 13zj, IoVolcanoes):
 * glowing blobs that arc up, trail drips behind them so they read as ropes of lava, fall back, splash and cool where they land.
 */
final class LavaParticles {
    private static final int FULL_BRIGHT = 0xF000F0;
    private static final float GRAVITY = 0.05f, IO_GRAVITY = 0.015f;
    /** Vanilla's opaque particle pipeline, but glowing lava shows through fog (shaders/core/lava_blob.fsh). */
    static final RenderPipeline PIPELINE = RenderPipeline.builder(RenderPipelines.PARTICLE_SNIPPET)
            .withLocation(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "pipeline/lava_blob"))
            .withFragmentShader(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "core/lava_blob"))
            .withColorTargetState(ColorTargetState.DEFAULT).build();
    private static final SingleQuadParticle.Layer LAYER = new SingleQuadParticle.Layer(false, TextureAtlas.LOCATION_PARTICLES, PIPELINE);
    /** Soft translucent ash like the Mars dust (DustParticles), but it stands out of the fog (shaders/core/ash_plume.fsh). */
    static final RenderPipeline ASH_PIPELINE = RenderPipeline.builder(RenderPipelines.PARTICLE_SNIPPET)
            .withLocation(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "pipeline/ash_plume"))
            .withFragmentShader(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "core/ash_plume"))
            .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).build();
    static final OitPipelineSet ASH_OIT = OitPipelineSet.builder(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "ash_plume"),
            RenderPipeline.builder(RenderPipelines.OIT_PARTICLE_SNIPPET).withFragmentShader(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "core/ash_plume"))).build();
    private static final SingleQuadParticle.Layer ASH = new SingleQuadParticle.Layer(true, TextureAtlas.LOCATION_PARTICLES, ASH_PIPELINE, ASH_OIT);

    /** Io's gas plume: light added up without writing depth, so the many big puffs need no sorting and cut no holes into each other. */
    static final RenderPipeline GAS_PIPELINE = RenderPipeline.builder(RenderPipelines.PARTICLE_SNIPPET)
            .withLocation(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "pipeline/gas_plume"))
            .withFragmentShader(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "core/gas_plume"))
            .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
            .withColorTargetState(new ColorTargetState(BlendFunction.LIGHTNING)).build();
    private static final SingleQuadParticle.Layer GAS = new SingleQuadParticle.Layer(false, TextureAtlas.LOCATION_PARTICLES, GAS_PIPELINE);

    private LavaParticles() {}

    private static boolean onIo(ClientLevel level) {
        return level.dimension() == IoVolcanoes.IO;
    }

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
            lifetime = head ? onIo(level) ? 260 : 160 : 14 + random.nextInt(10);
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
                boolean io = onIo(level);
                yd -= (io ? IO_GRAVITY : GRAVITY) * (head ? 1 : 0.4);
                xd *= 0.99;
                zd *= 0.99;
                double px = x, py = y, pz = z;
                move(xd, yd, zd);
                roll += 0.1f;
                if (head) {
                    // drips left behind between the last and the new spot: a rope of lava, not a dotted line
                    for (int i = 0; i < (io ? 1 : 2); i++) { // on Io the blobs fly longer, so there are more of them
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

    /**
     * A mushroom cloud of ash: for its 25 ticks it releases puffs at the vent that shoot up as a column, spread into a
     * wide cap at the top and curl down at its rim. Spawn speeds carry the shape: x = height of the cap, y = its radius.
     */
    static final class Plume extends NoRenderParticle {
        private final SpriteSet sprites;
        private final double top, cap;

        Plume(ClientLevel level, double x, double y, double z, double top, double cap, SpriteSet sprites) {
            super(level, x, y, z);
            this.sprites = sprites;
            this.top = top;
            this.cap = cap;
            lifetime = 25;
        }

        @Override
        public void tick() {
            if (age++ >= lifetime) {
                remove();
                return;
            }
            for (int i = 0; i < Math.max(1, (int) (top / 25)); i++) { // few big billows: soft enough, and cheap to draw over each other
                Minecraft.getInstance().particleEngine.add(new Puff(level, x + (random.nextDouble() - 0.5) * 5, y, z + (random.nextDouble() - 0.5) * 5,
                        top, cap, sprites));
            }
        }
    }

    /** One billow of a {@link Plume}: hot and glowing at the vent, dark grey ash once it is up. */
    static final class Puff extends SingleQuadParticle {
        private final double cx, cz, base, top, cap, angle;
        private final float grow, peak, shade, max;

        Puff(ClientLevel level, double x, double y, double z, double top, double cap, SpriteSet sprites) {
            super(level, x, y, z, sprites.get(level.getRandom()));
            cx = x;
            cz = z;
            base = y;
            this.top = top * (0.8 + 0.3 * random.nextDouble());
            this.cap = cap * (0.5 + 0.6 * random.nextDouble());
            angle = random.nextDouble() * Mth.TWO_PI;
            hasPhysics = false;
            lifetime = 220 + random.nextInt(120);
            quadSize = 4.5f + random.nextFloat() * 2.5f;
            grow = 1.006f + random.nextFloat() * 0.004f;
            max = 9 + random.nextFloat() * 4;
            roll = oRoll = random.nextFloat() * Mth.TWO_PI;
            peak = 0.9f + random.nextFloat() * 0.1f;
            shade = 0.12f + random.nextFloat() * 0.1f;
            yd = 1.6 + random.nextDouble() * 0.8;
            alpha = 0;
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
            double h = (y - base) / top, r = Math.hypot(x - cx, z - cz) / cap;
            if (h < 0.85) {
                // the stem: shoots up, slowing as it nears the cap
                yd = Math.max(0.2, yd * 0.975);
                xd *= 0.9;
                zd *= 0.9;
            } else {
                // the cap: pushed outwards until its rim, where it rolls over and sinks a little
                double out = r < 1 ? 0.25 * (1 - r) + 0.03 : 0;
                xd += (Math.cos(angle) * out - xd) * 0.1;
                zd += (Math.sin(angle) * out - zd) * 0.1;
                yd += ((r > 0.7 ? -0.04 : 0.02) - yd) * 0.1;
            }
            move(xd, yd, zd);
            roll += 0.01f;
            quadSize = Math.min(max, quadSize * grow);
            // glowing orange at the vent, cooling to ash grey within a couple of seconds
            float hot = Math.max(0, 1 - age / 40f);
            setColor(shade + hot * 0.8f, shade * 0.95f + hot * 0.35f, shade * 0.9f);
            alpha = peak * Mth.clamp(Math.min(age / 6f, (lifetime - age) / 60f), 0, 1);
        }

        @Override
        protected Layer getLayer() {
            return ASH;
        }
    }

    /**
     * An eruption plume without air to hold it up: for its 20 ticks gas and frost shoot up from the vent, each puff on its own
     * parabola, so that together they arch over as an umbrella. Spawn speeds carry the shape: x = height, y = radius, z = 1 for red sulphur.
     */
    static final class Umbrella extends NoRenderParticle {
        private final SpriteSet sprites;
        private final double top, wide;
        private final boolean red;

        Umbrella(ClientLevel level, double x, double y, double z, double top, double wide, boolean red, SpriteSet sprites) {
            super(level, x, y, z);
            this.sprites = sprites;
            this.top = top;
            this.wide = wide;
            this.red = red;
            lifetime = 20;
        }

        @Override
        public void tick() {
            if (age++ >= lifetime) {
                remove();
                return;
            }
            for (int i = 0; i < 4; i++) {
                double up = Math.sqrt(2 * IO_GRAVITY * top * (0.8 + 0.2 * random.nextDouble())), a = random.nextDouble() * Mth.TWO_PI;
                double side = wide * Math.sqrt(random.nextDouble()) * IO_GRAVITY / (2 * up); // over its flight of 2 up / g ticks
                Minecraft.getInstance().particleEngine.add(new Gas(level, x, y, z, Math.cos(a) * side, up, Math.sin(a) * side, red, sprites));
            }
        }
    }

    /** One puff of an {@link Umbrella}: lit by the lava at first, then pale (or red) dust in the sun that thins out as it falls. */
    static final class Gas extends SingleQuadParticle {
        private final double base;
        private final boolean red;
        private final float peak;

        Gas(ClientLevel level, double x, double y, double z, double xd, double yd, double zd, boolean red, SpriteSet sprites) {
            super(level, x, y, z, sprites.get(level.getRandom()));
            this.xd = xd;
            this.yd = yd;
            this.zd = zd;
            this.red = red;
            base = y;
            hasPhysics = false;
            lifetime = (int) (2 * yd / IO_GRAVITY);
            quadSize = 2;
            roll = oRoll = random.nextFloat() * Mth.TWO_PI;
            peak = 0.08f + 0.06f * random.nextFloat();
            alpha = 0;
        }

        @Override
        public void tick() {
            xo = x;
            yo = y;
            zo = z;
            oRoll = roll;
            if (age++ >= lifetime || y < base) {
                remove();
                return;
            }
            yd -= IO_GRAVITY;
            move(xd, yd, zd);
            roll += 0.004f;
            float way = age / (float) lifetime, hot = Math.max(0, 1 - age / 30f);
            quadSize = 2 + 11 * Mth.sqrt(way);
            setColor(Math.min(1, (red ? 0.78f : 0.86f) + hot), (red ? 0.42f : 0.85f) - hot * 0.2f, (red ? 0.28f : 0.78f) - hot * (red ? 0.2f : 0.6f));
            alpha = peak * Mth.clamp(Math.min(age / 5f, (1 - way) * 4), 0, 1);
        }

        /** Seen from beyond the loaded chunks too, where there is no light to look up. */
        @Override
        protected int getLightCoords(float partial) {
            return FULL_BRIGHT;
        }

        @Override
        protected Layer getLayer() {
            return GAS;
        }
    }

    static ParticleProvider<SimpleParticleType> umbrella(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Umbrella(level, x, y, z, xd, yd, zd > 0.5, sprites);
    }

    static ParticleProvider<SimpleParticleType> plume(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Plume(level, x, y, z, xd, yd, sprites);
    }

    static ParticleProvider<SimpleParticleType> blob(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Blob(level, x, y, z, xd, yd, zd, sprites, true, 0.7f + random.nextFloat() * 0.8f);
    }

    static final ParticleProvider<SimpleParticleType> FOUNTAIN = (type, level, x, y, z, xd, yd, zd, random) -> new Fountain(level, x, y, z, xd, yd);
}
