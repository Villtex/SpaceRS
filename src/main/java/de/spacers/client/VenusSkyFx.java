package de.spacers.client;

import de.spacers.world.VenusVolcanoes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.minecraft.world.level.material.FogType;

/**
 * The Venus sky (docs/planeten/venus.md, Teil 13m): the acid cloud deck at y 400–750 closes sight in to
 * {@link #SIGHT} blocks of pale yellow, and lightning in it flashes the haze and rumbles. Inside the deck it is all
 * around and close; from below only a far glow now and then with thunder arriving seconds later. Nothing strikes, so
 * it is all drawn on the client.
 */
final class VenusSkyFx {
    /** How far one sees inside the cloud deck, blocks. */
    static final float SIGHT = 16;
    static final double DECK_BOTTOM = 400, DECK_TOP = 750, EDGE = 30;

    private static float flash, flashO, again;
    private static int next = 200, rekindle;

    private VenusSkyFx() {}

    /** How deep in the cloud deck a height is: 0 outside, 1 inside, faded over {@link #EDGE} blocks at its faces. */
    static float deck(double y) {
        float in = (float) Math.min((y - DECK_BOTTOM + EDGE) / EDGE, (DECK_TOP + EDGE - y) / EDGE);
        return Mth.clamp(in, 0, 1);
    }

    private static boolean onVenus() {
        ClientLevel level = Minecraft.getInstance().level;
        return level != null && level.dimension() == VenusVolcanoes.VENUS;
    }

    private static double camY() {
        return Minecraft.getInstance().gameRenderer.mainCamera().position().y;
    }

    static void tick() {
        Minecraft mc = Minecraft.getInstance();
        if (!onVenus() || mc.isPaused()) {
            flash = flashO = 0;
            return;
        }
        flashO = flash;
        flash *= 0.75f;
        if (rekindle > 0 && --rekindle == 0) flash = Math.max(flash, again); // lightning flickers: a second stroke
        if (--next > 0) return;
        RandomSource r = mc.level.getRandom();
        boolean inside = deck(camY()) > 0.5f;
        next = inside ? 40 + r.nextInt(120) : 300 + r.nextInt(900);
        float near = inside ? 0.45f + 0.55f * r.nextFloat() : 0.12f + 0.2f * r.nextFloat();
        flash = Math.max(flash, near);
        // the cloud jellies light up with the stroke
        for (var jelly : mc.level.getEntitiesOfClass(de.spacers.mob.VenusMob.Jelly.class, mc.player.getBoundingBox().inflate(48))) jelly.flash(near);
        if (r.nextInt(3) > 0) {
            again = near * (0.6f + 0.3f * r.nextFloat());
            rekindle = 3 + r.nextInt(5);
        }
        // thunder comes later and lower the further away the stroke was
        int delay = (int) ((1 - near) * 90) + r.nextInt(15);
        mc.getSoundManager().playDelayed(new SimpleSoundInstance(SoundEvents.LIGHTNING_BOLT_THUNDER.location(), SoundSource.WEATHER,
                0.15f + 0.85f * near, 0.5f + 0.25f * near + 0.1f * r.nextFloat(), r, false, 0, SoundInstance.Attenuation.NONE, 0, 0, 0, true), delay);
    }

    /** Inside the cloud deck sight closes in to {@link #SIGHT} blocks. */
    static void fog(ViewportEvent.RenderFog e) {
        if (!onVenus() || e.getType() != FogType.ATMOSPHERIC) return;
        float s = deck(camY());
        if (s <= 0) return;
        var fog = e.getFogData();
        e.setFarPlaneDistance(Mth.lerp(s, e.getFarPlaneDistance(), SIGHT));
        e.setNearPlaneDistance(Mth.lerp(s, e.getNearPlaneDistance(), 0));
        fog.skyEnd = Mth.lerp(s, fog.skyEnd, SIGHT);
        fog.cloudEnd = Mth.lerp(s, fog.cloudEnd, SIGHT);
    }

    /** Pale sulphur-yellow inside the deck, bright sunlit haze above it; a lightning flash lights it up nearly white. */
    static void fogColor(ViewportEvent.ComputeFogColor e) {
        if (!onVenus()) return;
        double y = camY();
        float s = deck(y), f = Mth.lerp((float) e.getPartialTick(), flashO, flash);
        float red = Mth.lerp(s, e.getRed(), 0.86f), green = Mth.lerp(s, e.getGreen(), 0.76f), blue = Mth.lerp(s, e.getBlue(), 0.42f);
        if (y > DECK_TOP) { // over the cloud tops the sun shines
            float a = 1 - s;
            red = Mth.lerp(a, red, 0.97f);
            green = Mth.lerp(a, green, 0.92f);
            blue = Mth.lerp(a, blue, 0.74f);
        }
        e.setRed(Mth.lerp(f, red, 1));
        e.setGreen(Mth.lerp(f, green, 0.96f));
        e.setBlue(Mth.lerp(f, blue, 0.82f));
    }
}
