package de.spacers.mob;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.util.GeckoLibUtil;
import org.jspecify.annotations.Nullable;

import de.spacers.ship.Pose;
import de.spacers.ship.Rivets;
import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/** A flying creature that may settle on the outside of a ship and then goes with it, on both sides without lagging behind ({@link Ship#carry}). */
public abstract class HullSitter extends PathfinderMob implements GeoEntity {
    private static final EntityDataAccessor<Integer> PLOT = SynchedEntityData.defineId(HullSitter.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<BlockPos> SEAT = SynchedEntityData.defineId(HullSitter.class, EntityDataSerializers.BLOCK_POS);
    private static final EntityDataAccessor<Direction> FACE = SynchedEntityData.defineId(HullSitter.class, EntityDataSerializers.DIRECTION);
    private static final EntityDataAccessor<Boolean> SITS = SynchedEntityData.defineId(HullSitter.class, EntityDataSerializers.BOOLEAN);
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    protected HullSitter(EntityType<? extends HullSitter> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(PLOT, -1).define(SEAT, BlockPos.ZERO).define(FACE, Direction.UP).define(SITS, false);
    }

    /** The ship it sits on or makes for, -1 without. */
    public int plot() {
        return this.entityData.get(PLOT);
    }

    public BlockPos seat() {
        return this.entityData.get(SEAT);
    }

    public Direction face() {
        return this.entityData.get(FACE);
    }

    public boolean sits() {
        return this.entityData.get(SITS);
    }

    /** Makes for that place on the ship. */
    public void seek(Ship ship, BlockPos block, Direction face) {
        this.entityData.set(SEAT, block);
        this.entityData.set(FACE, face);
        this.entityData.set(PLOT, ship.plot());
    }

    public void letGo(@Nullable Ship ship) {
        if (this.sits()) this.setDeltaMovement(this.getLookAngle().scale(0.4).add(ship == null ? Vec3.ZERO : ship.drift()));
        this.entityData.set(SITS, false);
        this.entityData.set(PLOT, -1);
    }

    final void settle(Ship ship) {
        this.entityData.set(SITS, true);
        this.ride(ship, ship.pose());
    }

    /** Sits still on the ship at {@code pose} (on both sides, whenever the ship moves); whether it sits on this one. */
    public boolean ride(Ship ship, Pose pose) {
        if (!this.sits() || this.plot() != ship.plot()) return false;
        this.sitAt(Rivets.place(ship, pose, this.seat(), this.face()), pose);
        this.yBodyRot = this.yHeadRot = this.getYRot();
        this.setDeltaMovement(Vec3.ZERO);
        return true;
    }

    /** Takes its place at {@code at}, the middle of the face it sits on, and turns the way it sits there. */
    abstract void sitAt(Vec3 at, Pose pose);

    @Nullable Ship ship() {
        for (Ship ship : Shipyard.ships(this.level())) if (ship.plot() == this.plot()) return ship;
        return null;
    }

    @Override
    public void tick() {
        this.noPhysics = this.sits();
        super.tick();
        if (!this.sits()) return;
        Ship ship = this.ship();
        if (ship != null) this.ride(ship, ship.pose());
        else if (!this.level().isClientSide()) this.letGo(null);
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (!super.hurtServer(level, source, amount)) return false;
        this.letGo(this.ship());
        return true;
    }

    @Override
    public void travel(Vec3 input) {
        if (!this.sits()) this.move(MoverType.SELF, this.getDeltaMovement());
    }

    @Override
    public boolean isNoGravity() {
        return true;
    }

    @Override
    public boolean isPushable() {
        return !this.sits() && super.isPushable();
    }

    @Override
    protected void pushEntities() {
        if (!this.sits()) super.pushEntities();
    }

    @Override
    public boolean requiresCustomPersistence() {
        return super.requiresCustomPersistence() || this.sits();
    }

    @Override
    public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        out.putInt("plot", this.plot());
        out.store("seat", BlockPos.CODEC, this.seat());
        out.store("face", Direction.CODEC, this.face());
        out.putBoolean("sits", this.sits());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        this.entityData.set(PLOT, in.getIntOr("plot", -1));
        this.entityData.set(SEAT, in.read("seat", BlockPos.CODEC).orElse(BlockPos.ZERO));
        this.entityData.set(FACE, in.read("face", Direction.CODEC).orElse(Direction.UP));
        this.entityData.set(SITS, in.getBooleanOr("sits", false));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
