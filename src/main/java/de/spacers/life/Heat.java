package de.spacers.life;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.mob.MercuryMob;
import de.spacers.ship.CelestialBody;
import de.spacers.world.Europa;
import de.spacers.world.GasGiant;
import de.spacers.world.SaturnRings;
import de.spacers.world.Uranus;
import de.spacers.world.UranusAir;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.living.LivingBreatheEvent;

/**
 * Temperature (docs/ENTWURF.md 7): a body's surface swings between its day and night {@code temperature}; system space is
 * as warm as its distance to the sun. Too cold freezes living beings (vanilla frost), too hot sets them on fire, unless
 * a full {@link SpaceSuitItem} holds the temperature or they stand in a sealed room.
 */
public final class Heat {
    /** Without a suit living beings stand this, °C. */
    public static final double BARE_MIN = -20, BARE_MAX = 50;
    /** A full suit holds this, °C (Moon by day and night; not Mercury's day side, 430 °C: that takes {@link #PROTECTED_MAX}). */
    public static final double SUIT_MIN = -200, SUIT_MAX = 150;
    /** A full suit whose chest piece has {@link Content#HEAT_PROTECTED} holds this much heat, °C. */
    public static final double PROTECTED_MAX = 500;
    /** Europa's ocean is liquid, even in the cracks of the ice, °C. */
    static final double OCEAN = 2;
    static final Identifier SUN = Identifier.fromNamespaceAndPath(SpaceRS.MODID, "sun");

    private Heat() {}

    /**
     * °C at {@code pos} (eye height); {@code null} where SpaceRS sets none (Overworld and other vanilla dimensions). Without
     * open sky above (caves, shade) a body stays at the mean of day and night, whatever the hour (Mercury 125 °C, which a
     * plain suit holds), and nears a mild 20 °C deeper down ({@link CelestialBody.Temperature#underground}).
     */
    public static @Nullable Double temperature(Level level, Vec3 pos) {
        GasGiant giant = GasGiant.of(level);
        if (giant != null) return giant.temperature(pos.y); // no ground: by height alone
        if (level.dimension() == Uranus.DIMENSION) return UranusAir.temperature(pos.y); // so thick that no roof keeps it out
        CelestialBody body = CelestialBody.of(level);
        if (body != null) {
            if (body.isRing()) return body.temperature().map(t -> t.at(SaturnRings.sunlight(level, pos.x, pos.z))).orElse(null); // no ground to shelter in
            BlockPos at = BlockPos.containing(pos);
            if (level.dimension() == Europa.DIMENSION && level.getFluidState(at).is(FluidTags.WATER)) return OCEAN;
            // at the bottom of a lake of methane it is as cold as on its shore (docs/planeten/titan.md)
            if (level.canSeeSky(at) || level.getFluidState(at).getFluidType() == Content.METHANE_TYPE.get()) return body.temperature().map(t -> t.surface(daylight(level), pos.z)).orElse(null);
            int depth = level.getHeight(Heightmap.Types.MOTION_BLOCKING, at.getX(), at.getZ()) - at.getY();
            return body.temperature().map(t -> t.underground(depth)).orElse(null);
        }
        if (level.dimension() != CelestialBody.SYSTEM) return null;
        Registry<CelestialBody> bodies = CelestialBody.all(level);
        return bodies.getOptional(SUN).map(sun -> CelestialBody.Temperature.space(sun.centre(bodies, level.getGameTime()).distance(pos.x, pos.y, pos.z))).orElse(null);
    }

    /** 1 at noon, 0 at night, from the sky darkening (11 = darkest) the dimension's day cycle sets. */
    static double daylight(Level level) {
        return 1 - level.getSkyDarken() / 11.0;
    }

    /** Whether {@code e} stands {@code t} °C, with the suit it wears (if a full one). */
    public static boolean bearable(double t, LivingEntity e) {
        if (!SpaceSuitItem.isWornFully(e)) return t >= BARE_MIN && t <= BARE_MAX;
        boolean protectedSuit = SpaceSuitItem.piece(e, EquipmentSlot.CHEST).has(Content.HEAT_PROTECTED.get());
        return t >= SUIT_MIN && t <= (protectedSuit ? PROTECTED_MAX : SUIT_MAX);
    }

    /** Each tick: frost or fire for living beings outside what they stand. */
    public static void onBreathe(LivingBreatheEvent e) {
        LivingEntity living = e.getEntity();
        // vacuum creatures (tag can_breathe_under_water, Air.onBreathe) stand any temperature too
        if (!(living.level() instanceof ServerLevel level) || living.canBreatheUnderwater()
                || living instanceof Player p && p.getAbilities().invulnerable) return;
        Double t = temperature(level, living.getEyePosition());
        if (t == null || bearable(t, living)
                || OxygenGeneratorBlockEntity.inSealedRoom(level, living.getEyePosition()) || de.spacers.world.DivingBell.shelters(level, living)) return;
        if (t > 0 && MercuryMob.Snail.cools(level, living.position())) return; // in the shade of a hollow snail's shell
        if (t < 0) {
            // vanilla thaws 2 per tick; full frost hurts every 40 ticks
            int full = living.getTicksRequiredToFreeze() + 2;
            living.setTicksFrozen(Math.min(full, living.getTicksFrozen() + 3));
        } else if (living.getRemainingFireTicks() < 20) living.igniteForSeconds(2);
    }
}
