package de.spacers.mixin;

import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import de.spacers.ship.CelestialBody;
import de.spacers.world.GasGiant;
import de.spacers.world.Neptune;
import de.spacers.world.NeptuneAir;
import de.spacers.world.SaturnAir;
import de.spacers.world.SaturnRings;
import de.spacers.world.Titan;
import de.spacers.world.TitanAir;
import de.spacers.world.Uranus;
import de.spacers.world.UranusAir;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.attribute.EnvironmentAttributeLayer;
import net.minecraft.world.attribute.EnvironmentAttributeSystem;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Above the build height of a planet the sky turns black and the stars come out, fully at its space boundary
 * (docs/ENTWURF.md 6.2), the same way the air thins for ships ({@code ShipPhysics.drag}). System space is black throughout.
 * On a tidally locked moon its planet lights the night as far as it stands above the horizon and shows its day side
 * (Marslicht, docs/planeten/phobos.md), and the day darkens while the moon is in the planet's shadow; both only for the
 * eye ({@code sky_light_factor}, {@code sky_light_color}), spawning and solar power keep vanilla's sky light.
 */
@Mixin(EnvironmentAttributeSystem.class)
abstract class EnvironmentAttributeSystemMixin {
    @Inject(method = "addDynamicLayers", at = @At("TAIL"))
    private static void spacers$space(EnvironmentAttributeSystem.Builder builder, Level level, CallbackInfo ci) {
        CelestialBody body = level.registryAccess().lookup(CelestialBody.REGISTRY).isPresent() ? CelestialBody.of(level) : null;
        boolean system = level.dimension() == CelestialBody.SYSTEM; // all space; else the void biome tints its sky blue
        boolean titan = level.dimension() == Titan.DIMENSION; // its haze lets neither Saturn nor the stars through
        if (body != null && body.look().lockedWidth().isPresent() && !titan) planetLight(builder, level, body);
        if (body != null && body.isRing()) // night in the planet's shadow, by place: the rings have no day cycle of their own
            builder.addPositionalLayer(EnvironmentAttributes.SKY_LIGHT_FACTOR, (EnvironmentAttributeLayer.Positional<Float>) (factor, pos, biomes) ->
                    Mth.lerp((float) SaturnRings.sunlight(level, pos.x, pos.z), NIGHT, factor));
        if (!system && (body == null || body.spaceBoundary().isEmpty())) return;
        boolean uranus = level.dimension() == Uranus.DIMENSION, neptune = level.dimension() == Neptune.DIMENSION; // their sky turns black only over the haze
        int top = system ? Integer.MIN_VALUE / 2 : uranus || neptune ? HAZE_TOP : CelestialBody.airTop(level), boundary = system ? top + 1 : body.spaceBoundary().get();
        if (titan) {
            EnvironmentAttributeLayer.Positional<org.joml.Vector3fc> veil = (color, pos, biomes) -> // orange haze below, a blue-violet veil over it; red measures the day
                    new Vector3f(color).lerp(new Vector3f(0.55f, 0.53f, 0.95f).mul(color.x()), 1 - (float) TitanAir.cover(pos.y));
            builder.addPositionalLayer(EnvironmentAttributes.SKY_COLOR, veil);
            builder.addPositionalLayer(EnvironmentAttributes.FOG_COLOR, veil);
            builder.addPositionalLayer(EnvironmentAttributes.SKY_LIGHT_FACTOR, (EnvironmentAttributeLayer.Positional<Float>) (factor, pos, biomes) ->
                    factor * (1 - 0.35f * (float) TitanAir.rain(pos.x, pos.z, level.getGameTime())));
        }
        if (uranus) { // day in the north, night in the south, dark in the depths, by place: it has no day cycle
            EnvironmentAttributeLayer.Positional<org.joml.Vector3fc> night = (color, pos, biomes) -> new Vector3f(color).mul((float) UranusAir.day(pos.z));
            builder.addPositionalLayer(EnvironmentAttributes.SKY_COLOR, night);
            builder.addPositionalLayer(EnvironmentAttributes.FOG_COLOR, night);
            builder.addPositionalLayer(EnvironmentAttributes.STAR_BRIGHTNESS, (EnvironmentAttributeLayer.Positional<Float>) (stars, pos, biomes) -> 1 - (float) UranusAir.day(pos.z));
            builder.addPositionalLayer(EnvironmentAttributes.SKY_LIGHT_FACTOR, (EnvironmentAttributeLayer.Positional<Float>) (factor, pos, biomes) ->
                    factor * Math.max((float) UranusAir.light(pos.y, pos.z), Mth.lerp((float) Mth.clamp((pos.y - UranusAir.WATER) / 200, 0, 1), DEPTHS, NIGHT)));
        }
        EnvironmentAttributeLayer.Positional<org.joml.Vector3fc> dark = (color, pos, biomes) ->
                new Vector3f(color).mul(1 - space(pos, top, boundary));
        builder.addPositionalLayer(EnvironmentAttributes.SKY_COLOR, dark);
        builder.addPositionalLayer(EnvironmentAttributes.FOG_COLOR, dark);
        builder.addPositionalLayer(EnvironmentAttributes.STAR_BRIGHTNESS,
                (EnvironmentAttributeLayer.Positional<Float>) (stars, pos, biomes) -> Math.max(stars, space(pos, top, boundary)));
        if (titan) builder.addPositionalLayer(EnvironmentAttributes.STAR_BRIGHTNESS,
                (EnvironmentAttributeLayer.Positional<Float>) (stars, pos, biomes) -> stars * (float) (1 - TitanAir.cover(pos.y)));
        if (uranus) builder.addPositionalLayer(EnvironmentAttributes.STAR_BRIGHTNESS,
                (EnvironmentAttributeLayer.Positional<Float>) (stars, pos, biomes) -> stars * (float) (1 - UranusAir.clouds(pos.y)));
        GasGiant giant = GasGiant.of(level);
        if (giant != null) // the cloud layers hide the stars (after the space layer, which brightens them above the build height)
            builder.addPositionalLayer(EnvironmentAttributes.STAR_BRIGHTNESS,
                    (EnvironmentAttributeLayer.Positional<Float>) (stars, pos, biomes) -> stars * (float) (1 - giant.clouds(pos.x, pos.z, pos.y, level.getGameTime())));
        if (neptune) // blue light in the sea
            builder.addPositionalLayer(EnvironmentAttributes.SKY_LIGHT_COLOR, (EnvironmentAttributeLayer.Positional<org.joml.Vector3fc>) (color, pos, biomes) ->
                    new Vector3f(color).lerp(new Vector3f(0.42f, 0.68f, 1), (float) Mth.clamp((NeptuneAir.WATER - pos.y) / 40, 0, 1)));
        if (neptune) // dark under the clouds, but for the shaft of light under the dark spot
            builder.addPositionalLayer(EnvironmentAttributes.SKY_LIGHT_FACTOR, (EnvironmentAttributeLayer.Positional<Float>) (factor, pos, biomes) ->
                    Mth.lerp((float) NeptuneAir.light(pos.x, pos.z, pos.y, NeptuneAir.spot(level.getGameTime())), DEPTHS, factor));
        if (giant == GasGiant.SATURN) // its ring lights the night, deep down it is always dark
            builder.addPositionalLayer(EnvironmentAttributes.SKY_LIGHT_FACTOR, (EnvironmentAttributeLayer.Positional<Float>) (factor, pos, biomes) ->
                    Math.max(factor, NIGHT + RING_LIGHT * (float) SaturnAir.ringLight(pos.z)) * (float) SaturnAir.light(pos.y));
    }

    /** Where the sky of Uranus and Neptune starts to turn black, y, and what the eye still makes out in the eternal dark below its clouds. */
    private static final int HAZE_TOP = 850;
    private static final float DEPTHS = 0.22f;

    /** Night sky light factor of the moon timelines (docs/ENTWURF.md 12) and what a full planet overhead or Saturn's ring adds to it. */
    private static final float NIGHT = 0.24f, PLANET_LIGHT = 0.45f, RING_LIGHT = 0.25f;

    private static void planetLight(EnvironmentAttributeSystem.Builder builder, Level level, CelestialBody moon) {
        var bodies = CelestialBody.all(level);
        int planet = moon.parent().flatMap(bodies::getOptional).map(CelestialBody::color).orElse(0xFFFFFFFF);
        double half = Math.toRadians(moon.look().lockedWidth().orElseThrow() / 2);
        float size = (float) Math.min(1, Math.pow(Math.sin(half) / Math.sin(Math.toRadians(20)), 2)); // Mars from Phobos = 1
        // how much of a full planet overhead lights the place: day side seen from here × height above the horizon × size
        java.util.function.ToDoubleFunction<Vec3> lit = pos -> (1 + Math.cos(moon.planetPhase(bodies, level.getGameTime()))) / 2
                * Math.max(0, moon.planetInSky(pos.x, pos.z).y) * size;
        builder.addPositionalLayer(EnvironmentAttributes.SKY_LIGHT_FACTOR, (EnvironmentAttributeLayer.Positional<Float>) (factor, pos, biomes) -> {
            float dark = Mth.lerp((float) moon.eclipse(bodies, level.getGameTime()), factor, Math.min(factor, NIGHT));
            return Math.max(dark, NIGHT + PLANET_LIGHT * (float) lit.applyAsDouble(pos));
        });
        // the night light takes on the planet's colour; only as far as it is night: the timelines turn white (day) towards
        // #7a7aff (night), so 1 − red measures the night
        Vector3f tint = new Vector3f(ARGB.redFloat(planet), ARGB.greenFloat(planet), ARGB.blueFloat(planet));
        builder.addPositionalLayer(EnvironmentAttributes.SKY_LIGHT_COLOR, (EnvironmentAttributeLayer.Positional<org.joml.Vector3fc>) (color, pos, biomes) ->
                new Vector3f(color).lerp(tint, Math.min(1, 1.2f * (1 - color.x())) * (float) lit.applyAsDouble(pos)));
    }

    private static float space(Vec3 pos, int top, int boundary) {
        return (float) Mth.clamp((pos.y - top) / (boundary - top), 0, 1);
    }
}
