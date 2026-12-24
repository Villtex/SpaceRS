package de.spacers.life;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.ship.CelestialBody;
import de.spacers.world.DivingBell;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.living.LivingBreatheEvent;
import net.neoforged.neoforge.event.entity.living.LivingDrownEvent;

/**
 * Breathing (docs/ENTWURF.md 7): in vacuum living beings lose their air supply and drown, unless they wear a full
 * {@link SpaceSuitItem} with oxygen left or stand in a sealed room of an {@link OxygenGeneratorBlockEntity}.
 */
public final class Air {
    /** Air supply lost per tick in vacuum (vanilla under water: 1): the 300 of a full supply last 5 s. */
    static final int VACUUM_LOSS = 3;
    /** The suit's oxygen changes once a second, so its stack is not resent to the client every tick. */
    static final int SECOND = 20;

    /** Damage when out of air in vacuum: like drowning, own death message ("suffocated in the vacuum"). */
    static final ResourceKey<DamageType> VACUUM = ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "vacuum"));

    private Air() {}

    /** Whether living beings can breathe at {@code pos}. Dimensions without a body (Nether, End, other mods) have air. */
    public static boolean breathable(ServerLevel level, Vec3 pos) {
        CelestialBody body = CelestialBody.of(level);
        boolean open = body == null ? level.dimension() != CelestialBody.SYSTEM
                : body.breathable() && body.thickness(level, pos.y) >= 0.5;
        return open || OxygenGeneratorBlockEntity.inSealedRoom(level, pos);
    }

    public static void onBreathe(LivingBreatheEvent e) {
        LivingEntity living = e.getEntity();
        if (!(living.level() instanceof ServerLevel level) || living.canBreatheUnderwater()
                || living instanceof Player p && p.getAbilities().invulnerable) return;
        // eyes under water: vanilla's drowning, but on a body without air (Europa's ocean) a full suit still gives its oxygen
        boolean diving = !e.canBreathe();
        CelestialBody body = CelestialBody.of(level);
        if (diving && (body == null || body.breathable())) return;
        boolean air = !diving && breathable(level, living.getEyePosition()) || DivingBell.shelters(level, living);
        ItemStack tank = SpaceSuitItem.piece(living, EquipmentSlot.CHEST);
        int oxygen = tank.getOrDefault(Content.OXYGEN.get(), -1);
        boolean second = (level.getGameTime() + living.getId()) % SECOND == 0;
        if (air) {
            e.setCanBreathe(true); // in the diving bell the eyes are in the methane
            // the suit fills first, then one bottle at a time
            if (second && oxygen >= 0) {
                ItemStack fill = oxygen < SpaceSuitItem.CAPACITY ? tank : bottle(living, false);
                if (fill != null) {
                    fill.set(Content.OXYGEN.get(), Math.min(SpaceSuitItem.CAPACITY, fill.getOrDefault(Content.OXYGEN.get(), 0) + SpaceSuitItem.REFILL));
                    if (living instanceof Player p) TankSlots.of(p).setChanged(); // suit slots and bottles: resend for the HUD
                }
            }
            return;
        }
        if (oxygen >= 0 && SpaceSuitItem.isWornFully(living)) {
            ItemStack from = oxygen > 0 ? tank : bottle(living, true);
            if (from != null) {
                if (second) {
                    from.set(Content.OXYGEN.get(), from.getOrDefault(Content.OXYGEN.get(), 1) - 1);
                    if (living instanceof Player p) TankSlots.of(p).setChanged();
                }
                e.setCanBreathe(true);
                return;
            }
        }
        if (diving) return;
        e.setCanBreathe(false);
        e.setConsumeAirAmount(VACUUM_LOSS);
    }

    /** The first bottle in a player's {@link TankSlots} with oxygen left ({@code full}) or room left; null for none or a non-player. */
    public static @Nullable ItemStack bottle(LivingEntity living, boolean full) {
        if (!(living instanceof Player player)) return null;
        for (ItemStack s : TankSlots.of(player)) {
            if (!s.is(Content.OXYGEN_TANK.get())) continue;
            int o = s.getOrDefault(Content.OXYGEN.get(), 0);
            if (full ? o > 0 : o < SpaceSuitItem.CAPACITY) return s;
        }
        return null;
    }

    /** Out of air in vacuum, not under water: vanilla's drowning damage as vacuum damage, without bubbles. */
    public static void onDrown(LivingDrownEvent e) {
        LivingEntity living = e.getEntity();
        if (!(living.level() instanceof ServerLevel level) || !e.isDrowning() || living.isUnderWater()
                || breathable(level, living.getEyePosition())) return;
        float damage = e.getDamageAmount();
        e.setDamageAmount(0);
        e.setBubbleCount(0);
        living.hurtServer(level, new DamageSource(level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(VACUUM)), damage);
    }
}
