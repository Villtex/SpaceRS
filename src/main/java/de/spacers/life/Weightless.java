package de.spacers.life;

import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

import de.spacers.ship.CelestialBody;
import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import de.spacers.ship.Space;
import de.spacers.world.SaturnRings;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

/**
 * Players without weight (docs/planeten/saturn.md, Teil 13zn): in Saturn's rings, and in system space outside the ships (on board
 * things fall as on the ground). Nothing slows them down: with a block in reach they pull themselves along it and hold on, with a
 * {@link JetpackItem} they push where they like, with neither they drift on. Their client moves them ({@link #travel}), the server
 * works out from the same keys what the pack burns ({@link #tick}).
 */
public final class Weightless {
    /** Pulling oneself along a block: speed, blocks/tick, how hard, blocks/tick², and how far the hands reach, blocks. */
    private static final double HAND_SPEED = 0.25, HAND_FORCE = 0.05, REACH = 1;
    /** Someone close over a block (nearer than this, slower than that) sinks onto it and stands: they walk and mine as on the ground. */
    private static final double STAND = 0.5, STAND_SPEED = 0.03;

    private Weightless() {}

    /** Whether this level has places without weight. */
    public static boolean in(Level level) {
        return level.dimension() == CelestialBody.SYSTEM || SaturnRings.weightless(level);
    }

    public static boolean is(Entity e) {
        return SaturnRings.weightless(e.level()) || e.level().dimension() == CelestialBody.SYSTEM && Shipyard.aboard(e.level(), e.position()) == null;
    }

    /** Vanilla moves them: riding, creative flight, swimming, gliding. */
    private static boolean vanilla(Player p) {
        return p.isPassenger() || p.getAbilities().flying || p.isInLiquid() || p.isFallFlying();
    }

    /** The own player's movement this tick (client); {@code false} leaves it to vanilla, after the push of a pack against little gravity. */
    public static boolean travel(Player p, Vec3 keys) {
        if (vanilla(p)) return false;
        ItemStack pack = JetpackItem.ready(p);
        Vector3d want = Push.want(p.getYRot(), Math.signum(keys.z), Math.signum(keys.x), (p.isJumping() ? 1 : 0) - (p.isShiftKeyDown() ? 1 : 0));
        Vec3 v = p.getDeltaMovement();
        if (!is(p)) {
            if (JetpackItem.lifts(p, want.y)) p.setDeltaMovement(v.add(push(p, v, want, pack, false)));
            return false;
        }
        Level level = p.level();
        Ship aboard = Shipyard.aboard(level, p.position()), hull = aboard != null ? null : Shipyard.hit(level, p.getBoundingBox().inflate(REACH));
        Vec3 around = hull == null ? Vec3.ZERO : hull.drift(); // holding on to a ship from outside means keeping up with it
        boolean hands = hands(p);
        v = v.add(push(p, v.subtract(around), want, pack, hands));
        if (hands && want.y == 0 && Math.abs(v.y - around.y) <= STAND_SPEED && touches(p, p.getBoundingBox().move(0, -STAND, 0)))
            v = new Vec3(v.x, around.y - STAND_SPEED, v.z);
        p.setDeltaMovement(v);
        p.move(MoverType.SELF, v.add(orbit(p, aboard)));
        return true;
    }

    /** Whether nothing holds this player and they have nothing to push with: they drift on for ever. */
    public static boolean adrift(Player p) {
        return !p.isSpectator() && is(p) && !vanilla(p) && JetpackItem.ready(p).isEmpty() && !hands(p);
    }

    /** The change of velocity {@code v} this tick by the player's hands or pack. */
    private static Vec3 push(Player p, Vec3 v, Vector3d want, ItemStack pack, boolean hands) {
        Vector3d d = new Vector3d(v.x, v.y, v.z);
        double strong = p.hasEffect(MobEffects.SLOWNESS) ? 0.5 : 1; // bound (RingMob.Bolas) hands and pack do half as much
        boolean brake = pack.isEmpty() || !JetpackItem.brakeOff(pack) || p.onGround();
        if (hands) // flying past with the pack, the hands do not slow it down
            Push.step(d, want, pack.isEmpty() ? HAND_SPEED : Math.clamp(d.dot(want), HAND_SPEED, JetpackItem.SPEED), HAND_FORCE * strong, brake).get(d);
        else if (!pack.isEmpty()) Push.step(d, want, JetpackItem.SPEED, JetpackItem.FORCE * strong, brake && is(p)).get(d);
        else d.zero();
        return new Vec3(d.x, d.y, d.z);
    }

    /** Beside a planet everything goes round the sun with it, as the ships do ({@link Space#bodyMotion}); on board the ship carries. */
    private static Vec3 orbit(Player p, @Nullable Ship aboard) {
        Vector3d m = aboard != null ? null : Space.bodyMotion(p.level(), p.getX(), p.getY(), p.getZ());
        return m == null ? Vec3.ZERO : new Vec3(m.x, m.y, m.z);
    }

    private static boolean hands(Player p) {
        return touches(p, p.getBoundingBox().inflate(REACH));
    }

    private static boolean touches(Player p, AABB box) {
        return p.level().getBlockCollisions(p, box).iterator().hasNext() || Shipyard.hit(p.level(), box) != null;
    }

    /** Server: nobody is hurt by drifting far before they touch down, and the pack burns what the client's keys ask for. */
    public static void tick(PlayerTickEvent.Post e) {
        if (!(e.getEntity() instanceof ServerPlayer p) || p.isSpectator()) return;
        boolean floating = is(p);
        if (floating) p.resetFallDistance();
        ItemStack pack = JetpackItem.ready(p);
        if (pack.isEmpty() || vanilla(p)) return;
        Input in = p.getLastClientInput();
        Vector3d want = Push.want(p.getYRot(), (in.forward() ? 1 : 0) - (in.backward() ? 1 : 0), (in.left() ? 1 : 0) - (in.right() ? 1 : 0),
                (in.jump() ? 1 : 0) - (in.shift() ? 1 : 0));
        if (floating ? hands(p) : !JetpackItem.lifts(p, want.y)) return;
        Vec3 v = p.getKnownMovement().subtract(orbit(p, Shipyard.aboard(p.level(), p.position())));
        if (!floating && v.y > -0.5) p.resetFallDistance(); // it comes down softly
        JetpackItem.fire(p, pack, push(p, v, want, pack, false));
    }
}
