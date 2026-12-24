package de.spacers.world;

import de.spacers.SpaceRS;
import de.spacers.ship.CelestialBody;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

/**
 * Living beings on a body with other gravity than Earth's (docs/planeten/mond.md): they fall with the body's gravity,
 * take fall damage as if the fall were that much shorter on Earth, and jump {@code jump_height} blocks high. Transient
 * modifiers, set whenever an entity joins a level (spawn, login, dimension change), so they always match the level.
 */
public final class LowGravity {
    /** Vanilla: gravity 0.08 blocks/tick² at 9.81 m/s², jump strength 0.42, vertical air drag 0.98. */
    static final double GRAVITY = 0.08, JUMP = 0.42, DRAG = 0.98, EARTH = 9.81;
    /** Fastest fall in Titan's thick air, blocks per tick (8 m/s): as hard as a jump from 3 to 4 m on Earth (docs/planeten/titan.md). */
    static final double TITAN_FALL = 0.4;

    private LowGravity() {}

    public static void onJoin(EntityJoinLevelEvent e) {
        if (e.getLevel().isClientSide() || !(e.getEntity() instanceof LivingEntity living)) return;
        CelestialBody body = CelestialBody.of(e.getLevel());
        double ratio = body == null || body.gravity() <= 0 ? 1 : body.gravity() / EARTH;
        set(living, Attributes.GRAVITY, ratio - 1);
        // in Titan's thick air the drag, not only the gravity, sets how fast one falls, and that hurts nobody
        boolean titan = e.getLevel().dimension() == Titan.DIMENSION;
        double drag = titan ? titanDrag(GRAVITY * ratio) : DRAG;
        set(living, Attributes.AIR_DRAG_MODIFIER, (1 - drag) / (1 - DRAG) - 1);
        set(living, Attributes.FALL_DAMAGE_MULTIPLIER, titan || SaturnRings.weightless(e.getLevel()) ? -1 : ratio - 1); // weightless: EntityMixin
        set(living, Attributes.SAFE_FALL_DISTANCE, 1 / ratio - 1);
        double jump = ratio == 1 || body.jumpHeight().isEmpty() ? 1 : jumpStrength(body.jumpHeight().get(), GRAVITY * ratio, drag) / JUMP;
        set(living, Attributes.JUMP_STRENGTH, jump - 1);
    }

    /** Multiplies the attribute by {@code 1 + amount}; 0 removes the modifier. */
    private static void set(LivingEntity living, Holder<Attribute> attribute, double amount) {
        AttributeInstance instance = living.getAttribute(attribute);
        if (instance == null) return;
        Identifier id = Identifier.fromNamespaceAndPath(SpaceRS.MODID, "body_gravity");
        if (amount == 0) instance.removeModifier(id);
        else instance.addOrUpdateTransientModifier(new AttributeModifier(id, amount, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
    }

    /** Share of the speed left each tick so that a fall never gets faster than {@link #TITAN_FALL}. */
    static double titanDrag(double gravity) {
        return TITAN_FALL / (TITAN_FALL + gravity);
    }

    /** Peak height of a vanilla jump (rise {@code v}, then {@code v = (v - g)·drag} each tick; vanilla 0.98). */
    static double jumpHeight(double v, double gravity, double drag) {
        double y = 0;
        while (v > 0) {
            y += v;
            v = (v - gravity) * drag;
        }
        return y;
    }

    /** Take-off speed that reaches {@code height} under {@code gravity}. */
    public static double jumpStrength(double height, double gravity) {
        return jumpStrength(height, gravity, DRAG);
    }

    static double jumpStrength(double height, double gravity, double drag) {
        double lo = 0, hi = 4;
        for (int i = 0; i < 60; i++) {
            double mid = (lo + hi) / 2;
            if (jumpHeight(mid, gravity, drag) < height) lo = mid;
            else hi = mid;
        }
        return lo;
    }
}
