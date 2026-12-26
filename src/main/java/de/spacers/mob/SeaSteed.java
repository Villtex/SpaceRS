package de.spacers.mob;

import java.util.HashSet;
import java.util.Set;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/** One of the four hippocamps of light and foam before the chariot of the god of the sea (docs/planeten/neptun-boss.md, phase 3): it rears up, races once straight through the hall and is gone. */
public class SeaSteed extends Entity implements GeoEntity {
    static final double SPEED = 1.15, WIDE = 1.9;
    /** Ticks: rearing up while a trail shows its way; racing. */
    static final int REARS = 18, RUNS = 75;
    private static final EntityDataAccessor<Vector3fc> WAY = SynchedEntityData.defineId(SeaSteed.class, EntityDataSerializers.VECTOR3);
    private static final RawAnimation GALLOPS = RawAnimation.begin().thenLoop("move.walk");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private @Nullable SeaGod god;
    private final Set<Entity> struck = new HashSet<>();

    public SeaSteed(EntityType<? extends SeaSteed> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    static void send(ServerLevel level, SeaGod god, Vec3 from, Vec3 at) {
        SeaSteed s = new SeaSteed(Content.SEA_STEED.get(), level);
        s.god = god;
        s.entityData.set(WAY, at.subtract(from).normalize().toVector3f());
        s.setPos(from);
        level.addFreshEntity(s);
        level.playSound(null, s.blockPosition(), SoundEvents.HORSE_ANGRY, SoundSource.HOSTILE, 5, 0.6f);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder data) {
        data.define(WAY, new Vector3f(0, 0, 1));
    }

    public Vec3 way() {
        return new Vec3(this.entityData.get(WAY));
    }

    @Override
    public void tick() {
        super.tick();
        Vec3 way = this.way();
        if (this.level().isClientSide()) {
            for (int i = 0; i < 5; i++) { // foam, and at first the way it will take
                Vec3 p = this.position().add(0, 0.6, 0).add(way.scale(this.tickCount < REARS ? 60 * this.random.nextDouble() : -3 * this.random.nextDouble()));
                this.level().addAlwaysVisibleParticle(this.tickCount < REARS ? ParticleTypes.GLOW : ParticleTypes.END_ROD, true, p.x + 0.3 * this.random.nextGaussian(), p.y + 0.5 * this.random.nextGaussian(), p.z + 0.3 * this.random.nextGaussian(), 0, 0, 0);
            }
            return;
        }
        ServerLevel level = (ServerLevel) this.level();
        if (this.god == null || this.god.isRemoved() || this.tickCount > REARS + RUNS) {
            level.sendParticles(ParticleTypes.END_ROD, true, true, this.getX(), this.getY() + 1, this.getZ(), 40, 0.6, 0.8, 0.6, 0.1);
            this.discard();
            return;
        }
        if (this.tickCount < REARS) return;
        if (this.tickCount % 8 == 0) level.playSound(null, this.blockPosition(), SoundEvents.HORSE_GALLOP, SoundSource.HOSTILE, 4, 0.7f);
        this.setPos(this.position().add(way.scale(SPEED)));
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(0.4), e -> e != this.god && SeaGod.prey(e)))
            if (this.struck.add(e)) this.god.blow(level, e, way, 1);
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        return false;
    }

    @Override
    public boolean shouldBeSaved() {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {}

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {}

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<SeaSteed>("main", test -> test.setAndContinue(GALLOPS)));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
