package de.spacers.ship;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.sounds.SoundSource;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Invisible seat on a cockpit. It rides the ship like any entity ({@code Ship.carry}); its pilot's keys steer the
 * ship. Gone when nobody sits on it or the cockpit is gone. Its cockpit is not saved, so a loaded seat (vanilla saves the
 * vehicle with a player who logs out; only savable entities can be ridden) leaves at once and the player stands at the
 * cockpit ({@code ShipSync.onLogin}).
 */
public class Seat extends Entity {
    /** Shipyard (or world) position of the cockpit block; server only. */
    private @Nullable BlockPos cockpit;
    /** The pilot's {@link SteerPayload} keys; server only. */
    int keys;

    public Seat(EntityType<? extends Seat> type, Level level) {
        super(type, level);
        noPhysics = true;
    }

    /** Sits {@code player} on the cockpit at {@code pos} (shipyard position if the cockpit is on a ship). */
    static void sitDown(ServerLevel level, BlockPos pos, Direction facing, Player player) {
        Ship ship = Shipyard.shipAt(level, pos.getX() + 0.5, pos.getZ() + 0.5);
        Vec3 centre = Vec3.atCenterOf(pos);
        Vec3 at = ship == null ? centre : ship.toWorld(ship.pose(), centre);
        if (!level.getEntitiesOfClass(Seat.class, AABB.ofSize(at, 0.5, 0.5, 0.5)).isEmpty()) return; // taken
        // one pilot per ship: two would both write the controls
        if (ship != null && !level.getEntities(EntityTypeTest.forClass(Seat.class),
                s -> s.isVehicle() && s.cockpit() != null && s.ship() != null && s.ship().plot() == ship.plot()).isEmpty()) {
            player.sendOverlayMessage(Component.translatable("message.spacers.seat.taken"));
            return;
        }
        Seat seat = new Seat(Content.SEAT.get(), level);
        seat.cockpit = pos.immutable();
        float yaw = facing.toYRot() + (ship == null ? 0 : Pose.yawChange(ship.pose().rot(), facing.toYRot()));
        seat.snapTo(at.x, at.y, at.z, yaw, 0);
        level.addFreshEntity(seat);
        player.setYRot(yaw);
        player.startRiding(seat);
        level.playSound(null, at.x, at.y, at.z, Content.COCKPIT_ON_SOUND.get(), SoundSource.BLOCKS, 0.8f, 1);
    }

    /** Position of the cockpit block (shipyard position on a ship); server only. */
    @Nullable BlockPos cockpit() {
        return cockpit;
    }

    /** The ship this seat's cockpit is on; server only. */
    @Nullable Ship ship() {
        return cockpit == null || !(level() instanceof ServerLevel level) ? null : Shipyard.shipAt(level, cockpit.getX() + 0.5, cockpit.getZ() + 0.5);
    }

    @Override
    public void tick() {
        super.tick();
        if (!(level() instanceof ServerLevel level)) return;
        if (cockpit == null || getPassengers().isEmpty() || !level.getBlockState(cockpit).is(Content.COCKPIT.get())) {
            ejectPassengers();
            discard();
            return;
        }
        Ship ship = ship();
        if (ship != null && getFirstPassenger() instanceof ServerPlayer pilot)
            ShipyardData.get(level).controls.put(ship.plot(),
                    new ShipyardData.Control(pilot, level.getBlockState(cockpit).getValue(CockpitBlock.FACING), keys));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {}

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {}

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {}
}
