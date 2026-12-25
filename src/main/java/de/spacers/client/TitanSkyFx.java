package de.spacers.client;

import de.spacers.Content;
import de.spacers.ship.Shipyard;
import de.spacers.world.DivingBell;
import de.spacers.world.Titan;
import de.spacers.world.TitanAir;
import net.minecraft.client.Camera;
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
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;

/**
 * What one sees through Titan's air ({@link TitanAir}, docs/planeten/titan.md): the orange haze closing sight in between y 160 and 600, and the
 * rare methane rain, big drops that sink as slowly as snowflakes. Also the darkness inside liquid methane, wherever it lies. The
 * colours by height are in {@code EnvironmentAttributeSystemMixin}.
 */
final class TitanSkyFx {
    /** Sight inside liquid methane, blocks; from the lit diving bell. */
    private static final float METHANE_SIGHT = 7, BELL_SIGHT = 16;
    /** Drops spawned each tick in the hardest rain, within REACH blocks round the camera. */
    private static final int DROPS = 45;
    private static final double REACH = 18;

    /** Top of the haze as seen from over it, y; rings of the deck, degrees under the horizon. */
    private static final double DECK = 630;
    private static final double[] DOWN = {0, 2.5, 6, 14, 30, 55, 90};

    private TitanSkyFx() {}

    private static boolean onTitan() {
        ClientLevel level = Minecraft.getInstance().level;
        return level != null && level.dimension() == Titan.DIMENSION;
    }

    private static float rain(Vec3 at) {
        return (float) TitanAir.rain(at.x, at.z, Minecraft.getInstance().level.getGameTime());
    }

    private static boolean inMethane(Camera camera) {
        ClientLevel level = Minecraft.getInstance().level;
        BlockPos pos = camera.blockPosition();
        var fluid = level == null ? null : level.getFluidState(pos);
        return fluid != null && fluid.getFluidType() == Content.METHANE_TYPE.get() && camera.position().y < pos.getY() + fluid.getHeight(level, pos);
    }

    static void tick() {
        Minecraft mc = Minecraft.getInstance();
        if (!onTitan() || mc.isPaused()) return;
        ClientLevel level = mc.level;
        Vec3 cam = mc.gameRenderer.mainCamera().position();
        float rain = rain(cam);
        if (rain <= 0) return;
        RandomSource random = level.getRandom();
        for (int i = (int) (DROPS * rain + random.nextFloat()); i > 0; i--) {
            double x = cam.x + (random.nextDouble() * 2 - 1) * REACH, y = cam.y - 5 + 20 * random.nextDouble(), z = cam.z + (random.nextDouble() * 2 - 1) * REACH;
            if (y > ground(level, x, z) && !ship(level, x, y, z, 12)) level.addParticle(Content.METHANE_DROP.get(), x, y, z, 0, 0, 0);
        }
        if (random.nextInt(4) == 0) {
            boolean open = level.canSeeSky(BlockPos.containing(cam));
            level.playLocalSound(cam.x + random.nextGaussian() * 6, cam.y + 1, cam.z + random.nextGaussian() * 6, open ? SoundEvents.WEATHER_RAIN : SoundEvents.WEATHER_RAIN_ABOVE,
                    SoundSource.WEATHER, (open ? 0.2f : 0.1f) * rain, 0.5f + 0.1f * random.nextFloat(), false); // heavy, slow drops
        }
    }

    /** Whether a ship's blocks (they are in no heightmap) lie within {@code up} blocks over a place. */
    static boolean ship(ClientLevel level, double x, double y, double z, double up) {
        return Shipyard.hit(level, new AABB(x - 0.1, y, z - 0.1, x + 0.1, y + up, z + 0.1)) != null;
    }

    /** Top of ground, roof or methane. */
    static int ground(ClientLevel level, double x, double z) {
        return level.getHeight(Heightmap.Types.MOTION_BLOCKING, Mth.floor(x), Mth.floor(z));
    }

    static void fog(ViewportEvent.RenderFog e) {
        if (e.getType() != FogType.ATMOSPHERIC) return;
        var fog = e.getFogData();
        if (inMethane(e.getCamera())) {
            e.setFarPlaneDistance(Minecraft.getInstance().player != null && Minecraft.getInstance().player.getVehicle() instanceof DivingBell ? BELL_SIGHT : METHANE_SIGHT);
            e.setNearPlaneDistance(0);
            fog.skyEnd = 0;
            return;
        }
        if (!onTitan()) return;
        Vec3 cam = e.getCamera().position();
        float sight = (float) TitanAir.sight(cam.y, rain(cam)), thick = Mth.clamp((180 - sight) / 100, 0, 1);
        e.setFarPlaneDistance(sight);
        e.setNearPlaneDistance(Mth.lerp(thick, e.getNearPlaneDistance(), 0));
        fog.skyEnd = Mth.lerp(thick, fog.skyEnd, 0); // nothing but haze overhead
    }

    /** From over the haze its top: a deck out to the horizon, over the stars below it. */
    static void submit(SubmitCustomGeometryEvent e) {
        var camera = e.getLevelRenderState().cameraRenderState;
        float thick = onTitan() ? 1 - (float) TitanAir.cover(camera.pos.y) : 0;
        if (thick <= 0) return;
        float day = 1 - Minecraft.getInstance().level.getSkyDarken() / 11f;
        int color = ARGB.colorFromFloat(1, Mth.lerp(day, 0.03f, 0.80f), Mth.lerp(day, 0.02f, 0.50f), Mth.lerp(day, 0.01f, 0.20f));
        deck(e, camera.pos.y - DECK, thick, color);
    }

    /** A flat top of clouds {@code height} blocks under the camera out to the horizon, {@code thick} (0–1) opaque. */
    static void deck(SubmitCustomGeometryEvent e, double height, float thick, int color) {
        if (thick <= 0) return;
        double over = Math.max(4, height), far = 0.9 * e.getLevelRenderState().cameraRenderState.depthFar;
        e.getSubmitNodeCollector().submitCustomGeometry(e.getPoseStack(), SystemRenderer.SKY, (pose, vc) -> {
            for (int i = 0; i < DOWN.length - 1; i++)
                for (int k = 0; k < 48; k++)
                    for (int c = 0; c < 4; c++) { // degrees under the horizon; at its edge the deck fades out
                        double down = Math.toRadians(DOWN[c == 1 || c == 2 ? i + 1 : i]), round = Math.PI * (k + c / 2) / 24, d = Math.min(far, over / Math.max(1e-3, Math.sin(down)));
                        SystemRenderer.vertex(vc, pose, d * Math.cos(down) * Math.cos(round), -d * Math.sin(down), d * Math.cos(down) * Math.sin(round), 0.5, SystemRenderer.PLAIN + 0.5,
                                ARGB.color((int) (255 * (down < 1e-6 ? 0 : thick)), color));
                    }
        });
    }

    static void fogColor(ViewportEvent.ComputeFogColor e) {
        float dim;
        if (inMethane(e.getCamera())) {
            e.setRed(0.035f);
            e.setGreen(0.022f);
            e.setBlue(0.014f);
        } else if (onTitan() && (dim = 1 - 0.3f * rain(e.getCamera().position())) < 1) {
            e.setRed(e.getRed() * dim);
            e.setGreen(e.getGreen() * dim);
            e.setBlue(e.getBlue() * dim);
        }
    }

    /** A drop of methane as big as a cherry: sinks at 1.6 m/s, wobbling, until it meets the ground. Also the helium rain's ({@link SaturnSkyFx}). */
    static class Drop extends SingleQuadParticle {
        private final float size, phase, wobble;
        private final double end;

        Drop(ClientLevel level, double x, double y, double z, TextureAtlasSprite sprite, double speed, float wobble) {
            super(level, x, y, z, sprite);
            hasPhysics = false;
            lifetime = 120 + random.nextInt(60);
            size = quadSize = 0.07f + 0.05f * random.nextFloat();
            phase = random.nextFloat() * Mth.TWO_PI;
            end = ground(level, x, z) + 0.1; // a tick later it would be in the ground, black
            yd = -speed * (1 + 0.4 * random.nextFloat());
            this.wobble = wobble;
            alpha = 0;
        }

        @Override
        public void tick() {
            xo = x;
            yo = y;
            zo = z;
            if (age++ >= lifetime || y <= end || ship(level, x, y, z, 0.1)) {
                remove();
                return;
            }
            move(0.01 * wobble * Mth.sin(age * 0.2f + phase), yd, 0.01 * wobble * Mth.cos(age * 0.17f + phase));
            quadSize = size * (1 + 0.12f * wobble * Mth.sin(age * 0.6f + phase));
            alpha = Math.min(1, age / 8f);
        }

        @Override
        protected Layer getLayer() {
            return Layer.TRANSLUCENT;
        }
    }

    static ParticleProvider<SimpleParticleType> drop(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Drop(level, x, y, z, sprites.get(random), 0.07, 1);
    }
}
