package de.spacers.client;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.world.Mars;
import de.spacers.world.Wind;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.ViewportEvent;

/**
 * What a Mars dust storm looks and sounds like (docs/planeten/mars.md, Teil 13b; the storm is vanilla's rain, see
 * {@link Mars#storm}): sight down to {@link #SIGHT} blocks in rust-brown fog, sand grains racing with the gusts, big
 * dust billows rolling past, dust devils, a dusty veil at the screen's edges with streaks blowing across, and a howling
 * wind. On clear days a lone dust devil wanders by now and then, as on the real Mars.
 */
final class DustStormFx {
    /** How far one sees in a full storm, blocks. */
    static final float SIGHT = 32;
    private static final Identifier VEIL = Identifier.fromNamespaceAndPath(SpaceRS.MODID, "textures/misc/dust_veil.png");
    private static final Identifier STREAKS = Identifier.fromNamespaceAndPath(SpaceRS.MODID, "textures/misc/dust_streaks.png");
    private static final int DUST = 0xA86C42;

    /** A dust devil's axis: wanders with the wind, lives {@code life} ticks. */
    private static final class Devil {
        double x, z;
        int age;
        final int life;
        final double size;

        Devil(double x, double z, int life, double size) {
            this.x = x;
            this.z = z;
            this.life = life;
            this.size = size;
        }
    }

    private static final List<Devil> DEVILS = new ArrayList<>();
    private static Howl sound;
    /** Screen streaks: how far they have blown, in screen widths. */
    private static float streak;

    private DustStormFx() {}

    private static float storm() {
        ClientLevel level = Minecraft.getInstance().level;
        return level == null ? 0 : Mars.storm(level);
    }

    static void tick() {
        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
        if (level == null || mc.player == null || mc.isPaused()) return;
        if (level.dimension() != Mars.DIMENSION) {
            DEVILS.clear();
            return;
        }
        float storm = Mars.storm(level);
        RandomSource random = level.getRandom();
        Vec3 cam = mc.gameRenderer.mainCamera().position();
        double t = level.getGameTime(), wx = Wind.x(t), wz = Wind.z(t);

        if (storm > 0 && (sound == null || sound.isStopped())) {
            sound = new Howl(random, DustStormFx::storm);
            mc.getSoundManager().play(sound);
        }
        devils(level, random, cam, storm);
        if (storm <= 0) return;

        // grains: close to the camera (further out the fog swallows them), mostly upwind so they stream past;
        // outdoors only (above the ground's top)
        int grains = (int) (220 * storm + random.nextFloat());
        for (int i = 0; i < grains; i++) {
            double x = cam.x + (random.nextDouble() - 0.5) * 26 - wx * 5, z = cam.z + (random.nextDouble() - 0.5) * 26 - wz * 5;
            double y = cam.y - 3 + random.nextDouble() * 8;
            int ground = level.getHeight(Heightmap.Types.MOTION_BLOCKING, Mth.floor(x), Mth.floor(z));
            if (y < ground) {
                if (ground - cam.y > 10) continue; // a cliff or roof far above: the camera is below, sheltered
                y = ground + random.nextDouble() * random.nextDouble() * 2; // a sand plume skimming the ground
            }
            double speed = DustParticles.SPEED * (0.6 + 0.4 * random.nextDouble());
            level.addParticle(Content.DUST_GRAIN.get(), x, y, z, wx * speed, 0, wz * speed);
        }
        // billows: further out, low over the ground, a few a tick
        int clouds = (int) (8 * storm + random.nextFloat());
        for (int i = 0; i < clouds; i++) {
            double x = cam.x + (random.nextDouble() - 0.5) * 48 - wx * 20, z = cam.z + (random.nextDouble() - 0.5) * 48 - wz * 20;
            // not right at the camera: blown up that close, a billow is a flat smear filling the screen
            if (Math.abs(x - cam.x) < 6 && Math.abs(z - cam.z) < 6) continue;
            int ground = level.getHeight(Heightmap.Types.MOTION_BLOCKING, Mth.floor(x), Mth.floor(z));
            if (ground - cam.y > 10) continue;
            double y = Math.max(ground, cam.y - 6) + random.nextDouble() * 9;
            level.addParticle(Content.DUST_CLOUD.get(), x, y, z, wx * DustParticles.SPEED * 0.65, 0, wz * DustParticles.SPEED * 0.65);
        }
    }

    /** Starts, moves and feeds the dust devils: often in a storm, now and then on a clear day. */
    private static void devils(ClientLevel level, RandomSource random, Vec3 cam, float storm) {
        if (DEVILS.size() < 3 && random.nextFloat() < (storm > 0 ? storm / 120 : 1 / 2400f)) {
            double a = random.nextDouble() * Mth.TWO_PI, d = storm > 0 ? 20 + random.nextDouble() * 40 : 45 + random.nextDouble() * 60;
            DEVILS.add(new Devil(cam.x + Math.cos(a) * d, cam.z + Math.sin(a) * d, 240 + random.nextInt(260), 0.6 + random.nextDouble() * 0.8));
        }
        double t = level.getGameTime();
        DEVILS.removeIf(devil -> {
            devil.age++;
            devil.x += Wind.x(t) * DustParticles.SPEED * DustParticles.DEVIL_DRIFT;
            devil.z += Wind.z(t) * DustParticles.SPEED * DustParticles.DEVIL_DRIFT;
            double ground = level.getHeight(Heightmap.Types.MOTION_BLOCKING, Mth.floor(devil.x), Mth.floor(devil.z));
            // spin up, rage, die down
            double strength = Math.sin(Math.PI * devil.age / devil.life);
            int puffs = (int) (7 * strength + random.nextFloat());
            for (int i = 0; i < puffs; i++)
                level.addAlwaysVisibleParticle(Content.DUST_SWIRL.get(), devil.x, ground + random.nextDouble() * 0.5, devil.z,
                        devil.size * (0.4 + random.nextDouble() * 0.6), 0.12 + random.nextDouble() * 0.22, random.nextDouble() * Mth.TWO_PI);
            if (random.nextFloat() < strength) // sand kicked up around the foot
                level.addParticle(Content.DUST_GRAIN.get(), devil.x + random.nextGaussian(), ground + 0.2, devil.z + random.nextGaussian(),
                        random.nextGaussian() * 0.2, 0.15, random.nextGaussian() * 0.2);
            return devil.age >= devil.life;
        });
    }

    /** Sight closes in to {@link #SIGHT} blocks; the sky goes under in the dust too. */
    static void fog(ViewportEvent.RenderFog e) {
        float s = storm();
        if (s <= 0 || e.getType() != FogType.ATMOSPHERIC) return;
        var fog = e.getFogData();
        e.setFarPlaneDistance(Mth.lerp(s, e.getFarPlaneDistance(), SIGHT));
        e.setNearPlaneDistance(Mth.lerp(s, e.getNearPlaneDistance(), 0));
        fog.skyEnd = Mth.lerp(s, fog.skyEnd, SIGHT);
        fog.cloudEnd = Mth.lerp(s, fog.cloudEnd, SIGHT);
    }

    /** Rust-orange fog, a little brighter than vanilla's rain fog (day and night), darker in the gusts. */
    static void fogColor(ViewportEvent.ComputeFogColor e) {
        ClientLevel level = Minecraft.getInstance().level;
        float s = storm();
        if (s <= 0 || level == null) return;
        float l = Math.max(e.getRed(), Math.max(e.getGreen(), e.getBlue())) * (float) (1.1 - 0.12 * Wind.gust(level.getGameTime() + e.getPartialTick()));
        e.setRed(Mth.lerp(s, e.getRed(), Math.min(1, l * 1.3f)));
        e.setGreen(Mth.lerp(s, e.getGreen(), Math.min(1, l * 0.86f)));
        e.setBlue(Mth.lerp(s, e.getBlue(), Math.min(1, l * 0.55f)));
    }

    /**
     * Dust on the visor: a veil at the screen's edges that thickens in the gusts, and streaks blowing across the screen
     * as fast as the wind crosses the view (none when facing straight into it). Only outdoors.
     */
    static void overlay(GuiGraphicsExtractor g, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        float s = storm();
        if (s <= 0 || mc.player == null || !mc.level.canSeeSky(BlockPos.containing(mc.player.getEyePosition()))) return;
        double t = mc.level.getGameTime() + delta.getGameTimeDeltaPartialTick(false);
        float gust = (float) Wind.gust(t);
        int w = g.guiWidth(), h = g.guiHeight();
        int dust = ARGB.scaleRGB(DUST, Math.max(0.2f, 1 - mc.level.getSkyDarken() / 12f)); // dim at night
        g.blit(RenderPipelines.GUI_TEXTURED, VEIL, 0, 0, 0, 0, w, h, w, h, ARGB.color(s * (0.45f + 0.25f * gust), dust));
        // wind across the view: positive = blowing to the right of the screen
        double yaw = Math.toRadians(mc.gameRenderer.mainCamera().yRot());
        double across = Wind.x(t) * -Math.cos(yaw) + Wind.z(t) * -Math.sin(yaw);
        streak = (float) ((streak + across * 0.035 * delta.getGameTimeDeltaTicks()) % 1 + 1) % 1;
        int o = (int) (streak * w);
        int color = ARGB.color(s * (0.15f + 0.35f * (float) Math.min(1, Math.abs(across))), dust);
        g.blit(RenderPipelines.GUI_TEXTURED, STREAKS, o - w, 0, 0, 0, w, h, w, h, color);
        g.blit(RenderPipelines.GUI_TEXTURED, STREAKS, o, 0, 0, 0, w, h, w, h, color);
    }

    /** The storm's howl: loud with the storm and its gusts, muffled under a roof, gone with the storm. Also the wind's on Saturn ({@link SaturnSkyFx}). */
    static final class Howl extends AbstractTickableSoundInstance {
        private final Supplier<Float> strength;

        Howl(RandomSource random, Supplier<Float> strength) {
            super(Content.DUST_STORM_SOUND.get(), SoundSource.WEATHER, random);
            this.strength = strength;
            looping = true;
            delay = 0;
            relative = true;
            attenuation = SoundInstance.Attenuation.NONE;
            volume = 0.01f;
        }

        @Override
        public boolean canStartSilent() {
            return true;
        }

        @Override
        public void tick() {
            Minecraft mc = Minecraft.getInstance();
            float s = strength.get();
            if (s <= 0 || mc.player == null) {
                stop();
                return;
            }
            double gust = Wind.gust(mc.level.getGameTime());
            boolean outside = mc.level.canSeeSky(BlockPos.containing(mc.player.getEyePosition()));
            float target = s * (float) (0.25 + 0.4 * gust / 1.65) * (outside ? 1 : 0.35f);
            volume += (target - volume) * 0.1f;
            pitch = (float) (0.8 + 0.2 * gust);
        }
    }
}
