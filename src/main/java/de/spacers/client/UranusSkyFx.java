package de.spacers.client;

import de.spacers.Content;
import de.spacers.world.Uranus;
import de.spacers.world.UranusAir;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;

/**
 * What one sees through Uranus' air ({@link UranusAir}, docs/planeten/uranus.md): fog the colour of each layer, white-turquoise methane, dull
 * yellow-green hydrogen sulphide, the blue-black water depth, the glittering diamond rain, and the wide dark over the core. The
 * colours of the open haze by day and night are in {@code EnvironmentAttributeSystemMixin}, its bodies in {@link SystemRenderer}.
 */
final class UranusSkyFx {
    /** Keyframes from the top down: y, how much fog (0 = the clear haze), sight in blocks, red, green, blue by day. */
    private static final double[][] KEYS = {
            {830, 0, 90, 0.80, 0.94, 0.94}, {790, 1, 40, 0.74, 0.91, 0.91}, {635, 1, 40, 0.62, 0.84, 0.84}, {605, 1, 24, 0.56, 0.60, 0.30}, {455, 1, 24, 0.36, 0.38, 0.17},
            {425, 1, 36, 0.05, 0.12, 0.24}, {295, 1, 36, 0.02, 0.05, 0.12}, {265, 1, 44, 0.012, 0.016, 0.028}, {135, 1, 44, 0.012, 0.012, 0.018}, {105, 1, 100, 0.034, 0.021, 0.019}};
    /** What the night leaves of the colours of the clouds. */
    private static final float NIGHT = 0.12f;
    /** Top of the methane clouds as seen from over it, y. */
    private static final double DECK = 812;
    /** Diamonds spawned each tick in their layer, and over the core, where most has long come down; within REACH blocks round the camera. */
    private static final int GEMS = 40, LAST_GEMS = 6;
    private static final double REACH = 20;

    private UranusSkyFx() {}

    private static boolean onUranus() {
        ClientLevel level = Minecraft.getInstance().level;
        return level != null && level.dimension() == Uranus.DIMENSION;
    }

    private static double key(double y, int field) {
        int i = 0;
        while (i < KEYS.length - 2 && y < KEYS[i + 1][0]) i++;
        return Mth.lerp(Mth.clamp((KEYS[i][0] - y) / (KEYS[i][0] - KEYS[i + 1][0]), 0, 1), KEYS[i][field], KEYS[i + 1][field]);
    }

    private static float daylight(double z) {
        return Mth.lerp((float) UranusAir.day(z), NIGHT, 1);
    }

    static void fog(ViewportEvent.RenderFog e) {
        if (!onUranus() || e.getType() != FogType.ATMOSPHERIC) return;
        double y = e.getCamera().position().y;
        float s = (float) key(y, 1), sight = (float) key(y, 2);
        if (s <= 0) return;
        var fog = e.getFogData();
        e.setFarPlaneDistance(Mth.lerp(s, e.getFarPlaneDistance(), sight));
        e.setNearPlaneDistance(Mth.lerp(s, e.getNearPlaneDistance(), 0));
        fog.skyEnd = Mth.lerp(s, fog.skyEnd, 0);
        fog.cloudEnd = Mth.lerp(s, fog.cloudEnd, sight);
    }

    static void fogColor(ViewportEvent.ComputeFogColor e) {
        if (!onUranus()) return;
        Vec3 cam = e.getCamera().position();
        float s = (float) key(cam.y, 1), day = daylight(cam.z);
        e.setRed(Mth.lerp(s, e.getRed(), day * (float) key(cam.y, 3)));
        e.setGreen(Mth.lerp(s, e.getGreen(), day * (float) key(cam.y, 4)));
        e.setBlue(Mth.lerp(s, e.getBlue(), day * (float) key(cam.y, 5)));
    }

    /** From the haze the tops of the methane clouds: a deck out to the horizon. */
    static void submit(SubmitCustomGeometryEvent e) {
        Vec3 cam = e.getLevelRenderState().cameraRenderState.pos;
        if (!onUranus()) return;
        float day = daylight(cam.z);
        TitanSkyFx.deck(e, cam.y - DECK, 1 - (float) UranusAir.clouds(cam.y), ARGB.colorFromFloat(1, day * 0.80f, day * 0.94f, day * 0.94f));
    }

    static void tick() {
        Minecraft mc = Minecraft.getInstance();
        if (!onUranus() || mc.isPaused()) return;
        ClientLevel level = mc.level;
        Vec3 cam = mc.gameRenderer.mainCamera().position();
        if (cam.y > UranusAir.WATER + 20) return;
        RandomSource random = level.getRandom();
        for (int i = cam.y > UranusAir.DIAMONDS ? GEMS : LAST_GEMS; i > 0; i--) {
            double x = cam.x + (random.nextDouble() * 2 - 1) * REACH, y = cam.y - 8 + 24 * random.nextDouble(), z = cam.z + (random.nextDouble() * 2 - 1) * REACH;
            if (y < UranusAir.WATER && y > TitanSkyFx.ground(level, x, z) && !TitanSkyFx.ship(level, x, y, z, 14)) level.addParticle(Content.DIAMOND_DROP.get(), x, y, z, 0, 0, 0);
        }
    }

    /** A diamond on its way to the core: tumbling, it flashes whenever a face turns towards us. */
    static final class Gem extends SingleQuadParticle {
        private final float phase, turn, size;
        private final double end;

        Gem(ClientLevel level, double x, double y, double z, TextureAtlasSprite sprite) {
            super(level, x, y, z, sprite);
            hasPhysics = false;
            lifetime = 30 + random.nextInt(20);
            size = quadSize = random.nextInt(12) == 0 ? 0.14f : 0.05f + 0.06f * random.nextFloat();
            phase = random.nextFloat() * Mth.TWO_PI;
            turn = 0.4f + 0.6f * random.nextFloat();
            end = TitanSkyFx.ground(level, x, z) + 0.2;
            yd = -0.55 - 1.5 * size;
            alpha = 0;
        }

        @Override
        public void tick() {
            xo = x;
            yo = y;
            zo = z;
            if (age++ >= lifetime || y <= end || TitanSkyFx.ship(level, x, y, z, 0.1)) {
                remove();
                return;
            }
            move(0, yd, 0);
            oRoll = roll;
            roll += turn * 0.3f;
            float flash = (float) Math.pow(Math.max(0, Mth.sin(age * turn + phase)), 6);
            quadSize = size * (1 + 0.6f * flash);
            setColor(0.45f + 0.55f * flash, 0.70f + 0.30f * flash, 0.85f + 0.15f * flash);
            alpha = Math.min(1, age / 4f) * (0.35f + 0.65f * flash);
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

    static ParticleProvider<SimpleParticleType> gem(SpriteSet sprites) {
        return (type, level, x, y, z, xd, yd, zd, random) -> new Gem(level, x, y, z, sprites.get(random));
    }
}
