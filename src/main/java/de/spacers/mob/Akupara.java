package de.spacers.mob;

import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;

import de.spacers.Content;
import de.spacers.ship.AkuparaGarden;
import de.spacers.ship.Pose;
import de.spacers.ship.Ship;
import de.spacers.world.AkuparaLayout;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/**
 * Akupara (docs/planeten/triton-kreaturen.md, Teil 13zz15): the tortoise that carries a world on her back, the only one there is. She is neck, legs and tail; her shell is a ship
 * ({@link AkuparaGarden}) that goes where she wants, and she goes with it as it moves, so that the two never come apart. Slowly she walks round the dark spots that bear her name; seagrass
 * in a hand leads her; struck, she draws in her head and waits.
 */
public class Akupara extends HullSitter {
    /** The dark spots Akupara Maculae, and how far round them she goes. */
    public static final int HOME_X = 3_655, HOME_Z = 1_120;
    private static final double ROAMS = 420, SPEED = 0.03, CLIMB = 0.05, SMELLS = 28, NEAR = 9;
    private static final int HIDES = 400;
    private static final EntityDataAccessor<Boolean> HIDDEN = SynchedEntityData.defineId(Akupara.class, EntityDataSerializers.BOOLEAN), WALKS = SynchedEntityData.defineId(Akupara.class, EntityDataSerializers.BOOLEAN);
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), WALK = RawAnimation.begin().thenLoop("move.walk"), HIDE = RawAnimation.begin().thenLoop("hide");
    private float course;
    private int turnAt, hides;

    public Akupara(EntityType<? extends Akupara> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder attributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 200).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.MOVEMENT_SPEED, 0.1);
    }

    /** Puts her down on the ice at {@code feet}, garden and all. */
    public static @Nullable Akupara place(ServerLevel level, Vec3 feet, float yaw) {
        Akupara a = Content.AKUPARA.get().create(level, EntitySpawnReason.NATURAL);
        if (a == null) return null;
        a.snapTo(feet.x, feet.y, feet.z, yaw, 0);
        a.course = yaw;
        a.grow(level);
        level.addFreshEntity(a);
        return a;
    }

    private void grow(ServerLevel level) {
        Ship ship = AkuparaGarden.get(level, AkuparaGarden.create(level, this.position(), this.getYRot()));
        if (ship == null) return;
        this.seek(ship, ship.anchor(), Direction.UP);
        this.settle(ship);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(HIDDEN, false).define(WALKS, false);
    }

    /** Her feet are under the shell, and she looks where it looks. */
    @Override
    void sitAt(Vec3 at, Pose pose) {
        Vector3d f = pose.rot().transform(new Vector3d(0, 0, 1));
        this.setPos(pose.x(), pose.y() - AkuparaLayout.LEGS, pose.z());
        this.setYRot((float) Math.toDegrees(Math.atan2(-f.x, f.z)));
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (!this.sits()) { // out of an egg, or a command
            this.grow(level);
            return;
        }
        Ship ship = AkuparaGarden.get(level, this.plot());
        if (ship == null) return;
        if (this.hides > 0 && --this.hides == 0) this.entityData.set(HIDDEN, false);
        Player food = level.getNearestPlayer(this.getX(), this.getY(), this.getZ(), SMELLS, p -> p instanceof Player q && (q.getMainHandItem().is(Items.SEAGRASS) || q.getOffhandItem().is(Items.SEAGRASS)));
        boolean goes = this.hides == 0;
        if (food != null) {
            Vec3 to = food.position().subtract(this.position());
            this.course = (float) Math.toDegrees(Math.atan2(-to.x, to.z));
            goes &= to.horizontalDistance() > NEAR;
        } else if (this.tickCount >= this.turnAt) {
            this.turnAt = this.tickCount + 600 + this.random.nextInt(1_200);
            Vec3 home = new Vec3(HOME_X - this.getX(), 0, HOME_Z - this.getZ());
            boolean far = home.length() > ROAMS && home.length() < 4 * ROAMS; // one from an egg goes wherever it likes
            this.course = far ? (float) Math.toDegrees(Math.atan2(-home.x, home.z)) : Mth.wrapDegrees(this.course + 140 * (this.random.nextFloat() - 0.5f));
        }
        float turn = goes ? Mth.clamp(Mth.wrapDegrees(this.course - this.getYRot()) * 0.02f, -0.25f, 0.25f) : 0;
        double ground = this.ground(level, 0), ahead = this.ground(level, 5);
        if (Math.abs(ahead - ground) > 4.5 && food == null && goes) { // too steep: another way
            this.course = Mth.wrapDegrees(this.course + 70);
            goes = false;
        }
        double up = Mth.clamp((ground - this.getY()) * 0.06, -CLIMB, CLIMB);
        AkuparaGarden.walk(level, ship, goes ? SPEED : 0, Math.abs(up) < 0.002 ? 0 : up, turn);
        this.entityData.set(WALKS, goes);
    }

    /** Height of the ice under her feet, the highest but a little less, {@code ahead} blocks further on. */
    private double ground(ServerLevel level, double ahead) {
        double most = -64, sum = 0;
        for (int i = 0; i < 4; i++) {
            Vec3 foot = new Vec3(i % 2 == 0 ? 3.2 : -3.2, 0, (i < 2 ? 3 : -3) + ahead).yRot(-this.getYRot() * Mth.DEG_TO_RAD);
            double y = level.getHeight(Heightmap.Types.MOTION_BLOCKING, Mth.floor(this.getX() + foot.x), Mth.floor(this.getZ() + foot.z));
            most = Math.max(most, y);
            sum += y / 4;
        }
        return Math.max(sum, most - 1);
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (source.is(net.minecraft.world.damagesource.DamageTypes.IN_WALL)) return false;
        int plot = this.plot();
        BlockPos seat = this.seat();
        boolean hurt = super.hurtServer(level, source, amount);
        Ship ship = AkuparaGarden.get(level, plot);
        if (hurt && ship != null && this.isAlive()) { // others let go of their ship; she cannot
            this.seek(ship, seat, Direction.UP);
            this.settle(ship);
            this.hides = HIDES;
            this.entityData.set(HIDDEN, true);
        }
        return hurt;
    }

    @Override
    public void die(DamageSource source) {
        if (this.level() instanceof ServerLevel level && this.plot() >= 0) AkuparaGarden.drop(level, this.plot());
        super.die(source);
    }

    /** One walks up her tail, so she may not shove. */
    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean canBeCollidedWith(@Nullable Entity other) {
        return false;
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return SoundEvents.SNIFFER_IDLE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.TURTLE_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.TURTLE_DEATH;
    }

    @Override
    public float getVoicePitch() {
        return 0.5f;
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        out.putFloat("course", this.course);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        this.course = in.getFloatOr("course", 0);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<Akupara>("main", 20, test -> test.setAndContinue(this.entityData.get(HIDDEN) ? HIDE : this.entityData.get(WALKS) ? WALK : IDLE)));
    }
}
