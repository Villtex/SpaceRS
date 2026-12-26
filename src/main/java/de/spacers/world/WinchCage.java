package de.spacers.world;

import org.jspecify.annotations.Nullable;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.platform.Ride;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * The cage on the listening post's winch: up to four stand in it, the first one's keys drive it (forward up, back down), otherwise it goes
 * where it was called ({@link WinchBlock}) and settles at a stop close by. It draws its power from the hoist on the deck. Its box is only
 * the floor, which carries whoever steps on it.
 */
public class WinchCage extends Entity implements GeoEntity, Ride {
    /** Blocks a tick; FE for each tick it moves; from this near it settles at a stop; height of its floor and of all of it. */
    static final double SPEED = 0.25, NEAR = 1.2;
    static final int COST = 10, SEATS = 4;
    public static final double FLOOR = 0.2, HEIGHT = 2.8;
    /** Height of the deck, from which the stops count; the client draws the rope up from there. */
    private static final EntityDataAccessor<Integer> DECK = SynchedEntityData.defineId(WinchCage.class, EntityDataSerializers.INT);
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    /** Height it was called to; not saved. */
    private @Nullable Double called;
    /** Ticks until the keys are explained: right on boarding vanilla's own line would cover it. */
    private int explain;

    public WinchCage(EntityType<? extends WinchCage> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    WinchCage(ServerLevel level, BlockPos shaft) {
        this(Content.WINCH_CAGE.get(), level, shaft);
    }

    WinchCage(EntityType<? extends WinchCage> type, ServerLevel level, BlockPos shaft) {
        this(type, level);
        this.entityData.set(DECK, shaft.getY());
        this.snapTo(shaft.getX() + 0.5, shaft.getY(), shaft.getZ() + 0.5, 0, 0);
    }

    public int deck() {
        return this.entityData.get(DECK);
    }

    /** The winch it hangs on, null if it is gone. */
    @Nullable StationMachineBlockEntity hoist(ServerLevel level) {
        return level.getBlockEntity(new BlockPos(this.getBlockX(), deck(), this.getBlockZ()).offset(winch())) instanceof StationMachineBlockEntity be ? be : null;
    }

    /** The winch from the middle of the shaft; heights over the deck where it settles, the lowest first; how far the shaft goes down; the beam it hangs from. */
    BlockPos winch() {
        return new BlockPos(ListeningPostLayout.WINCH_X, 0, ListeningPostLayout.WINCH_Z);
    }

    int[] stops() {
        return onNeptune() ? DriftStationLayout.STOPS : ListeningPostLayout.STOPS;
    }

    int bottom() {
        return onNeptune() ? DriftStationLayout.STOPS[0] : ListeningPostLayout.BOTTOM;
    }

    public double beam() {
        return onNeptune() ? DriftStationLayout.BEAM : ListeningPostLayout.BEAM;
    }

    /** It is the lift of the station in the drift ice too ({@link DriftStationLayout}), its winch at the same place beside the shaft. */
    private boolean onNeptune() {
        return level().dimension() == Neptune.DIMENSION;
    }

    void call(double y) {
        this.called = y;
    }

    @Override
    public void tick() {
        super.tick();
        if (!(level() instanceof ServerLevel level)) return;
        double want = this.getFirstPassenger() instanceof ServerPlayer p ? keys(p) : 0;
        if (want != 0) this.called = null;
        else {
            double to = this.called != null ? this.called : stop();
            want = Mth.clamp(to - this.getY(), -SPEED, SPEED);
            if (want == 0) this.called = null;
        }
        if (want == 0 || !move(level, want)) return;
        if (this.tickCount % 8 == 0) level.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.CHAIN_STEP, SoundSource.BLOCKS, 0.7f, want > 0 ? 0.9f : 0.7f);
    }

    private double keys(ServerPlayer p) {
        if (this.explain > 0 && --this.explain == 0) p.sendOverlayMessage(Component.translatable("entity.spacers.winch_cage.keys"));
        Input in = p.getLastClientInput();
        return in.forward() == in.backward() ? 0 : in.forward() ? SPEED : -SPEED;
    }

    /** The height of a stop close by, else where it is. */
    private double stop() {
        for (int s : stops()) if (Math.abs(deck() + s - this.getY()) < NEAR) return deck() + s;
        return this.getY();
    }

    /** Moves up or down if there is power, room, and shaft left. */
    private boolean move(ServerLevel level, double dy) {
        double y = Mth.clamp(this.getY() + dy, deck() + bottom(), deck());
        StationMachineBlockEntity hoist = hoist(level);
        if (y == this.getY() || hoist == null || !level.noBlockCollision(this, new AABB(this.getX() - 1.3, y + 0.01, this.getZ() - 1.3, this.getX() + 1.3, y + HEIGHT, this.getZ() + 1.3))
                || !hoist.use(COST)) return false;
        this.setPos(this.getX(), y, this.getZ());
        return true;
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand, Vec3 at) {
        if (!level().isClientSide() && !player.isSecondaryUseActive()) player.startRiding(this);
        return InteractionResult.SUCCESS;
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return this.getPassengers().size() < SEATS;
    }

    @Override
    protected void addPassenger(Entity passenger) {
        super.addPassenger(passenger);
        this.explain = 50;
    }

    /** They stand, the first in the middle, the others in the corners. */
    @Override
    protected Vec3 getPassengerAttachmentPoint(Entity passenger, EntityDimensions size, float scale) {
        int i = this.getPassengers().indexOf(passenger);
        double out = i <= 0 ? 0 : 0.8;
        return new Vec3(i == 1 ? out : -out, FLOOR + passenger.getVehicleAttachmentPoint(this).y, i == 2 ? out : -out);
    }

    @Override
    public boolean shouldRiderSit() {
        return false;
    }

    /** Off to the side the passenger looks to, if there is a platform; between the stops they stay standing on the floor. */
    @Override
    public Vec3 getDismountLocationForPassenger(LivingEntity passenger) {
        Vec3 best = new Vec3(this.getX(), this.getY() + FLOOR, this.getZ()), look = Vec3.directionFromRotation(0, passenger.getYRot());
        double most = -2;
        for (Direction d : Direction.Plane.HORIZONTAL) {
            Vec3 p = new Vec3(this.getX() + 3 * d.getStepX(), Math.round(this.getY()), this.getZ() + 3 * d.getStepZ());
            double dot = look.dot(d.getUnitVec3());
            BlockPos below = BlockPos.containing(p).below();
            if (dot <= most || Math.abs(p.y - this.getY()) > 0.6 || !level().getBlockState(below).isFaceSturdy(level(), below, Direction.UP)
                    || !level().noCollision(passenger, passenger.getDimensions(passenger.getPose()).makeBoundingBox(p))) continue;
            most = dot;
            best = p;
        }
        return best;
    }

    @Override
    public boolean canBeCollidedWith(@Nullable Entity other) {
        return true;
    }

    @Override
    public boolean isPickable() {
        return !this.isRemoved();
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        return false;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DECK, 0);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        this.entityData.set(DECK, in.getIntOr("Deck", this.getBlockY()));
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {
        out.putInt("Deck", deck());
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {}

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
