package de.spacers.mob;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.constant.DefaultAnimations;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.world.Jupiter;
import de.spacers.world.JupiterAir;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import org.joml.Vector3d;

/**
 * The life of Jupiter, first part (Teil 13z1, docs/planeten/jupiter-kreaturen.md): the floater, a giant gas bag you can
 * stand on, the sinklings it feeds on and the cloud hunter that hunts both and the player. Jupiter has no ground, so
 * Vanilla's spawner never places anything: {@link #tick} keeps each player's layer stocked. All stand the cold and the
 * air (tag {@code can_breathe_under_water}).
 */
public final class JupiterMob {
    private JupiterMob() {}

    /** Floaters live in the ammonia and brown clouds, hunters in the same layers, sinklings in every cloud layer. */
    static final double FLOATER_LOW = 350, FLOATER_HIGH = JupiterAir.HAZE, HUNTER_LOW = JupiterAir.BROWN, HUNTER_HIGH = JupiterAir.HAZE,
            SINKLING_LOW = JupiterAir.FLOOR + 20, MARGIN = 15;
    static final int SINKLINGS_NEAR = 8, SWARM = 6, HUNTERS_NEAR = 3, FLOATER_RANGE = 160;

    /**
     * Every 5 s, around each player in the clouds: a swarm of sinklings when fewer than {@link #SINKLINGS_NEAR} are within
     * 48 blocks; now and then a floater out of sight when none is within {@link #FLOATER_RANGE}; a pack of 2 or 3 hunters
     * when fewer than {@link #HUNTERS_NEAR} are within 64, at night, by day rarely ({@link DungeonMob#rareByDay}).
     */
    public static void tick(LevelTickEvent.Post e) {
        if (!(e.getLevel() instanceof ServerLevel level) || level.dimension() != Jupiter.DIMENSION || level.getGameTime() % 100 != 0) return;
        RandomSource r = level.getRandom();
        for (ServerPlayer player : level.players()) {
            if (player.isSpectator()) continue;
            double y = player.getY();
            if (y > SINKLING_LOW && y < JupiterAir.HAZE && near(level, Sinkling.class, player, 48) < SINKLINGS_NEAR) {
                BlockPos at = around(level, player, 12, 28, SINKLING_LOW, JupiterAir.HAZE);
                for (int i = 0; at != null && i < SWARM; i++) spawn(level, Content.SINKLING.get(), at.offset(r.nextInt(5) - 2, r.nextInt(3) - 1, r.nextInt(5) - 2));
            }
            if (y > FLOATER_LOW && y < FLOATER_HIGH && r.nextInt(3) == 0 && near(level, Floater.class, player, FLOATER_RANGE) == 0) {
                BlockPos at = around(level, player, 48, 80, FLOATER_LOW + MARGIN, FLOATER_HIGH - MARGIN);
                if (at != null) spawn(level, Content.FLOATER.get(), at);
            }
            if (y > HUNTER_LOW && y < HUNTER_HIGH && level.getDifficulty() != Difficulty.PEACEFUL && r.nextInt(2) == 0
                    && near(level, Hunter.class, player, 64) < HUNTERS_NEAR) {
                BlockPos at = around(level, player, 24, 40, HUNTER_LOW + MARGIN, HUNTER_HIGH - MARGIN);
                if (at == null || level.getMaxLocalRawBrightness(at) > 7 && !DungeonMob.rareByDay(Content.CLOUD_HUNTER.get(), level, at, r)) continue;
                for (int i = 0, n = 2 + r.nextInt(2); i < n; i++) spawn(level, Content.CLOUD_HUNTER.get(), at.offset(r.nextInt(5) - 2, r.nextInt(3) - 1, r.nextInt(5) - 2));
            }
        }
    }

    private static int near(ServerLevel level, Class<? extends Entity> kind, Entity player, double range) {
        return level.getEntitiesOfClass(kind, player.getBoundingBox().inflate(range)).size();
    }

    /** A spot min..max blocks from the player at about its height (within low..high), in a loaded chunk, or null. */
    private static BlockPos around(ServerLevel level, Entity player, double min, double max, double low, double high) {
        RandomSource r = level.getRandom();
        double a = r.nextDouble() * Math.PI * 2, d = min + r.nextDouble() * (max - min);
        BlockPos at = BlockPos.containing(player.getX() + d * Math.cos(a), Mth.clamp(player.getY() + r.nextDouble() * 20 - 10, low, high),
                player.getZ() + d * Math.sin(a));
        return level.getChunkSource().hasChunk(at.getX() >> 4, at.getZ() >> 4) ? at : null;
    }

    private static void spawn(ServerLevel level, EntityType<? extends Mob> type, BlockPos at) {
        Mob mob = type.create(level, EntitySpawnReason.NATURAL);
        if (mob == null) return;
        mob.snapTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5, level.getRandom().nextFloat() * 360, 0);
        if (level.noCollision(mob)) level.addFreshEntity(mob);
    }

    // --- floater ---

    /**
     * Floater: a giant gas bag that drifts slowly with the wind of its band and holds still while someone stands on its
     * back (the only ground on Jupiter; solid like a boat). With an empty bucket it gives hydrogen, then needs {@link #PAUSE}
     * ticks (bubbles from its vents show it is ready). Hurt, it sinks for a while. It strains sinklings from the air.
     */
    public static class Floater extends PathfinderMob implements GeoEntity {
        static final int PAUSE = 6000, SINK = 100;
        /** Blocks per tick: drifting with the wind, sinking when hurt, climbing back into its layer. */
        static final double DRIFT = 0.04, SINKING = 0.03, CLIMB = 0.02;
        private static final EntityDataAccessor<Boolean> SPENT = SynchedEntityData.defineId(Floater.class, EntityDataSerializers.BOOLEAN);
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private int pause, sinking;

        public Floater(EntityType<? extends Floater> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 200).add(Attributes.MOVEMENT_SPEED, 0.05).add(Attributes.KNOCKBACK_RESISTANCE, 1);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(SPENT, false);
        }

        public boolean isSpent() {
            return this.entityData.get(SPENT);
        }

        /** Solid like a boat or a shulker: players and mobs stand on it. */
        @Override
        public boolean canBeCollidedWith(Entity other) {
            return this.isAlive();
        }

        @Override
        public boolean isPushable() {
            return false;
        }

        @Override
        protected void pushEntities() {} // they stand on it, it does not shove them

        /** Always: a summon with NBT would load NoGravity:0 over a flag set in the constructor. */
        @Override
        public boolean isNoGravity() {
            return true;
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean hurt = super.hurtServer(level, source, amount);
            if (hurt) sinking = SINK;
            return hurt;
        }

        @Override
        protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (!stack.is(Items.BUCKET)) return super.mobInteract(player, hand);
            if (this.isSpent()) return InteractionResult.FAIL;
            if (this.level() instanceof ServerLevel level) {
                player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, new ItemStack(Content.HYDROGEN_BUCKET.get())));
                pause = PAUSE;
                this.entityData.set(SPENT, true);
                level.playSound(null, player.blockPosition(), SoundEvents.BUCKET_FILL, SoundSource.NEUTRAL, 1, 0.7f);
            }
            return InteractionResult.SUCCESS;
        }

        /** Someone stands on its back (on the ground of it: flying things above it do not count). */
        boolean carrying() {
            AABB box = this.getBoundingBox();
            return !this.level().getEntitiesOfClass(LivingEntity.class, new AABB(box.minX, box.maxY - 0.01, box.minZ, box.maxX, box.maxY + 0.5, box.maxZ),
                    e -> e != this && e.onGround()).isEmpty(); // standing, not a sinkling or hunter drifting past
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (pause > 0 && --pause == 0) this.entityData.set(SPENT, false);
            if (this.tickCount % 20 == 0) { // strain a sinkling from the air
                level.getEntitiesOfClass(Sinkling.class, this.getBoundingBox().inflate(2)).stream().findFirst().ifPresent(s -> {
                    level.sendParticles(ParticleTypes.GLOW, s.getX(), s.getY(), s.getZ(), 4, 0.2, 0.2, 0.2, 0);
                    s.discard();
                });
            }
            double vy;
            if (sinking > 0) {
                sinking--;
                vy = -SINKING;
            } else if (this.getY() < FLOATER_LOW) {
                vy = CLIMB;
            } else if (this.getY() > FLOATER_HIGH - MARGIN) {
                vy = -CLIMB;
            } else {
                vy = 0;
            }
            if (sinking == 0 && carrying()) { // holds still for its rider: a moving box would slip out under their feet
                this.setDeltaMovement(Vec3.ZERO);
                return;
            }
            Vector3d wind = JupiterAir.wind(this.getX(), this.getZ(), this.getY());
            double along = Math.hypot(wind.x, wind.z), yaw = this.getYRot() * Mth.DEG_TO_RAD;
            // with the wind; in the calm (where bands meet, in an eye) it keeps on its way
            double dx = along > 0.05 ? wind.x / along : -Math.sin(yaw), dz = along > 0.05 ? wind.z / along : Math.cos(yaw);
            this.setDeltaMovement(dx * DRIFT, vy, dz * DRIFT);
            float face = (float) (Mth.atan2(dz, dx) * Mth.RAD_TO_DEG) - 90;
            this.setYRot(Mth.approachDegrees(this.getYRot(), face, 0.5f));
            this.yBodyRot = this.yHeadRot = this.getYRot();
        }

        @Override
        public void tick() {
            super.tick();
            if (!this.level().isClientSide() || isSpent() || this.random.nextInt(3) != 0) return;
            // ready: bubbles rise from the vents on its back
            this.level().addParticle(ParticleTypes.BUBBLE_POP, this.getRandomX(0.3), this.getY() + this.getBbHeight() + 0.1, this.getRandomZ(0.3), 0, 0.08, 0);
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("GasPause", pause);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            pause = in.getIntOr("GasPause", 0);
            this.entityData.set(SPENT, pause > 0);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(DefaultAnimations.genericWalkIdleController());
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }

        @Override
        public int getAmbientSoundInterval() {
            return 400;
        }

        @Override
        protected float getSoundVolume() {
            return 3;
        }

        @Override
        public float getVoicePitch() {
            return 0.5f + 0.1f * this.random.nextFloat();
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.ELDER_GUARDIAN_AMBIENT;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.ELDER_GUARDIAN_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.ELDER_GUARDIAN_DEATH;
        }
    }

    // --- sinkling ---

    /** Sinkling: a tiny glowing float that sinks slowly and now and then pulses back up a few blocks. Floaters eat them. */
    public static class Sinkling extends PathfinderMob implements GeoEntity {
        /** Pulse up, blocks per tick, and the pull down each tick (with the air drag of 0.98 it sinks at most 0.03 a tick). */
        static final double PULSE = 0.06, SINK = 0.0006;
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private int pulse;

        public Sinkling(EntityType<? extends Sinkling> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 2).add(Attributes.MOVEMENT_SPEED, 0.1);
        }

        /** Always: a summon with NBT would load NoGravity:0 over a flag set in the constructor. */
        @Override
        public boolean isNoGravity() {
            return true;
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (--pulse > 0 && this.getY() > SINKLING_LOW) {
                this.setDeltaMovement(this.getDeltaMovement().add(0, -SINK, 0));
            } else if (pulse <= 0) {
                pulse = 60 + this.random.nextInt(80);
                double up = this.getY() > JupiterAir.HAZE ? 0 : PULSE * (this.getY() < SINKLING_LOW ? 2 : 1);
                this.setDeltaMovement((this.random.nextDouble() - 0.5) * 0.05, up, (this.random.nextDouble() - 0.5) * 0.05);
            }
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(DefaultAnimations.genericWalkIdleController());
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.BUBBLE_POP;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.BUBBLE_POP;
        }
    }

    // --- cloud hunter ---

    /**
     * Cloud hunter: hunts players and floaters in packs. Circles its prey out in the fog (only its eyes show), then stoops
     * on it (5 damage, only a small push: a fall from a ship is death on Jupiter) and jets off into the fog again.
     */
    public static class Hunter extends DungeonMob {
        static final double STOOP = 0.8, CIRCLE = 12, ABOVE = 4;
        private static final EntityDataAccessor<Boolean> DIVING = SynchedEntityData.defineId(Hunter.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), JET = RawAnimation.begin().thenLoop("move.walk"),
                DIVE = RawAnimation.begin().thenLoop("dive");
        private double angle;
        /** Ticks left of circling (> 0), diving (0 with DIVING) or jetting away (< 0). */
        private int phase = 80;

        public Hunter(EntityType<? extends Hunter> type, Level level) {
            super(type, level, 8);
            this.moveControl = new FlyingMoveControl(this, 10, true);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 24).add(Attributes.ATTACK_DAMAGE, 5)
                    .add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.FLYING_SPEED, 0.4).add(Attributes.FOLLOW_RANGE, 32);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Floater.class, 40, false, false, null));
            this.goalSelector.addGoal(6, new WaterAvoidingRandomFlyingGoal(this, 0.8) {
                @Override
                public boolean canUse() {
                    return Hunter.this.getTarget() == null && super.canUse();
                }
            });
        }

        @Override
        protected PathNavigation createNavigation(Level level) {
            return new FlyingPathNavigation(this, level);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(DIVING, false);
        }

        public boolean isDiving() {
            return this.entityData.get(DIVING);
        }

        /** Always: a summon with NBT would load NoGravity:0 over a flag set in the constructor. */
        @Override
        public boolean isNoGravity() {
            return true;
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity target = this.getTarget();
            if (target == null || !target.isAlive()) {
                this.entityData.set(DIVING, false);
                phase = 60;
                // stay in the ammonia and brown clouds
                if (this.getY() < HUNTER_LOW + MARGIN) this.setDeltaMovement(this.getDeltaMovement().add(0, 0.02, 0));
                else if (this.getY() > HUNTER_HIGH - MARGIN) this.setDeltaMovement(this.getDeltaMovement().add(0, -0.02, 0));
                return;
            }
            this.getNavigation().stop();
            // a floater is struck on its flank, a player at the middle of its body
            Vec3 aim = target.position().add(0, Math.min(target.getBbHeight() * 0.5, 1.5), 0);
            if (isDiving()) {
                this.setDeltaMovement(aim.subtract(this.position()).normalize().scale(STOOP));
                if (this.getBoundingBox().inflate(0.4).intersects(target.getBoundingBox())) {
                    this.swingForAttack(InteractionHand.MAIN_HAND);
                    if (this.doHurtTarget(level, target) && !(target instanceof Floater)) {
                        Vec3 push = target.position().subtract(this.position()).multiply(1, 0, 1);
                        if (push.lengthSqr() > 1e-4) target.setDeltaMovement(target.getDeltaMovement().add(push.normalize().scale(0.25).add(0, 0.1, 0)));
                        target.syncVelocity = true;
                    }
                    flee();
                } else if (++phase > 30) {
                    flee(); // missed
                }
            } else if (phase < 0) {
                phase++;
                this.getMoveControl().setWantedPosition(this.getX() + Math.cos(angle) * 6, aim.y + 8, this.getZ() + Math.sin(angle) * 6, 1.6);
                if (phase == 0) phase = 60 + this.random.nextInt(60);
            } else {
                double r = CIRCLE + target.getBbWidth() * 0.5;
                angle += 0.02; // slow enough that it keeps up with the point on the circle
                this.getMoveControl().setWantedPosition(target.getX() + r * Math.cos(angle), aim.y + ABOVE, target.getZ() + r * Math.sin(angle), 1.2);
                this.getLookControl().setLookAt(target, 30, 30);
                if (--phase <= 0 && this.hasLineOfSight(target)) {
                    this.entityData.set(DIVING, true);
                    phase = 0;
                    this.playSound(SoundEvents.PHANTOM_SWOOP, 1.2f, 1.3f);
                }
            }
        }

        private void flee() {
            this.entityData.set(DIVING, false);
            Vec3 v = this.getDeltaMovement(); // shoots on past its prey and climbs away
            angle = Math.atan2(v.z, v.x);
            phase = -40;
        }

        @Override
        public void tick() {
            super.tick();
            // the siphon jets puffs of gas behind it, only when it shoots along
            if (this.level().isClientSide() && (isDiving() || this.getDeltaMovement().lengthSqr() > 0.04) && this.random.nextInt(3) == 0) {
                float yaw = this.yBodyRot * Mth.DEG_TO_RAD;
                this.level().addParticle(ParticleTypes.POOF, this.getX() + Mth.sin(yaw) * 0.8, this.getY() + 0.2, this.getZ() - Mth.cos(yaw) * 0.8, 0, 0, 0);
            }
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<Hunter>("main", 5, test -> test.setAndContinue(
                    test.animatable().isDiving() ? DIVE : test.isMoving() ? JET : IDLE)));
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.GLOW_SQUID_AMBIENT;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.SQUID_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.SQUID_DEATH;
        }
    }
}
