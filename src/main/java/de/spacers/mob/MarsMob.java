package de.spacers.mob;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.constant.DefaultAnimations;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.life.SpaceSuitItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/**
 * The Mars cave life (docs/planeten/mars-kreaturen.md): GeckoLib models, natural spawns only underground in the dark
 * ({@link #caveSpawn}). All breathe the thin air (tag {@code can_breathe_under_water}) and stand the cold.
 */
public final class MarsMob {
    private MarsMob() {}

    /** Spawn rule: no sky above (caves, lava tubes, ice caves); monsters need darkness, else {@link DungeonMob#rareByDay}. */
    public static <T extends Mob> boolean caveSpawn(EntityType<T> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos,
            net.minecraft.util.RandomSource random) {
        if (EntitySpawnReason.isSpawner(reason)) return true;
        if (level.canSeeSky(pos) || !level.getBlockState(pos.below()).isSolid()) return false;
        return type.getCategory() != net.minecraft.world.entity.MobCategory.MONSTER
                || Monster.checkMonsterSpawnRules(type, level, reason, pos, random)
                || DungeonMob.rareByDay(type, level, pos, random) && Mob.checkMobSpawnRules(type, level, reason, pos, random);
    }

    /** Flat armoured beetle in groups; eats hematite out of the cave walls; arrows do half damage on its shell. */
    public static class Crawler extends DungeonMob {
        public Crawler(EntityType<? extends Crawler> type, Level level) {
            super(type, level, 5);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 12).add(Attributes.ATTACK_DAMAGE, 3)
                    .add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.ARMOR, 4);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.1, false));
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            return super.hurtServer(level, source, source.is(DamageTypeTags.IS_PROJECTILE) ? amount / 2 : amount);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.getTarget() != null || this.random.nextInt(200) != 0) return;
            // gnaw a hematite ore next to it down to bare rock
            for (BlockPos p : BlockPos.betweenClosed(this.blockPosition().offset(-1, 0, -1), this.blockPosition().offset(1, 1, 1))) {
                if (level.getBlockState(p).is(Content.HEMATITE_ORE.get())) {
                    level.setBlockAndUpdate(p, Content.MARS_STONE.get().defaultBlockState());
                    level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.HEMATITE_ORE.get().defaultBlockState()),
                            p.getX() + 0.5, p.getY() + 0.5, p.getZ() + 0.5, 12, 0.3, 0.3, 0.3, 0.05);
                    this.playSound(SoundEvents.STONE_BREAK, 0.6f, 1.3f);
                    this.heal(4);
                    return;
                }
            }
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && this.walkAnimation.isMoving() && this.random.nextInt(3) == 0) this.spawnSprintParticle();
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.SILVERFISH_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.SILVERFISH_DEATH;
        }
    }

    /**
     * Lava tube worm: lurks under the floor (only a mound of sand shows), rises when a player comes close, bites and pulls
     * them in, and dives again when nobody is near. Cannot be hurt while buried.
     */
    public static class Worm extends DungeonMob {
        private static final EntityDataAccessor<Boolean> BURIED = SynchedEntityData.defineId(Worm.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), DOWN = RawAnimation.begin().thenLoop("buried");
        private int up, cooldown;

        public Worm(EntityType<? extends Worm> type, Level level) {
            super(type, level, 10);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 40).add(Attributes.ATTACK_DAMAGE, 6)
                    .add(Attributes.MOVEMENT_SPEED, 0.22).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.FOLLOW_RANGE, 20);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(BURIED, true);
        }

        public boolean isBuried() {
            return this.entityData.get(BURIED);
        }

        private void setBuried(boolean buried) {
            this.entityData.set(BURIED, buried);
            this.refreshDimensions();
            this.playSound(buried ? SoundEvents.SAND_BREAK : SoundEvents.ROOTED_DIRT_BREAK, 1, 0.6f);
            dust(12);
        }

        @Override
        public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
            super.onSyncedDataUpdated(key);
            if (BURIED.equals(key)) this.refreshDimensions();
        }

        @Override
        protected EntityDimensions getDefaultDimensions(Pose pose) {
            EntityDimensions d = super.getDefaultDimensions(pose);
            return isBuried() ? d.scale(1, 0.25f) : d;
        }

        private void dust(int n) {
            if (this.level() instanceof ServerLevel level) {
                BlockState below = level.getBlockState(this.blockPosition().below());
                if (!below.isAir()) level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, below), this.getX(), this.getY() + 0.1, this.getZ(), n, 0.4, 0.1, 0.4, 0.05);
            }
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity target = this.getTarget();
            double dist = target == null ? 99 : this.distanceTo(target);
            if (cooldown > 0) cooldown--;
            if (isBuried()) {
                if (dist < 4.5) {
                    setBuried(false);
                    up = 0;
                } else if (target != null && this.tickCount % 20 == 0) {
                    this.getNavigation().moveTo(target, 1);
                }
                if (this.getNavigation().isInProgress() && this.tickCount % 5 == 0) dust(3);
                return;
            }
            this.getNavigation().stop();
            if (target != null) this.getLookControl().setLookAt(target);
            if (target != null && dist < 3 && cooldown == 0) {
                this.swingForAttack(InteractionHand.MAIN_HAND);
                if (this.doHurtTarget(level, target)) {
                    // grab: pull the victim towards the worm
                    Vec3 pull = this.position().subtract(target.position()).normalize().scale(0.6);
                    target.setDeltaMovement(target.getDeltaMovement().add(pull.x, 0.15, pull.z));
                    target.syncVelocity = true;
                }
                cooldown = 25;
            }
            up = dist < 6 ? 0 : up + 1;
            if (up > 100) setBuried(true);
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (source.is(DamageTypes.IN_WALL) || isBuried() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return false;
            return super.hurtServer(level, source, amount);
        }

        @Override
        public boolean isPushable() {
            return false;
        }

        @Override
        public void tick() {
            super.tick();
            // warm breath of the volcano out of the maw
            if (this.level().isClientSide() && !isBuried() && this.random.nextInt(25) == 0) {
                this.level().addParticle(ParticleTypes.SMOKE, this.getX(), this.getY() + 2.3, this.getZ(), 0, 0.04, 0);
            }
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putBoolean("Buried", isBuried());
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.entityData.set(BURIED, in.getBooleanOr("Buried", true));
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<>("main", 15, test -> test.setAndContinue(isBuried() ? DOWN : IDLE)));
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return isBuried() ? null : SoundEvents.SNIFFER_SCENTING;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.SNIFFER_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.SNIFFER_DEATH;
        }
    }

    /** Floating, jelly-like drifter of the ice caves; its touch freezes like powder snow. */
    public static class Drifter extends DungeonMob {
        private int cooldown;

        public Drifter(EntityType<? extends Drifter> type, Level level) {
            super(type, level, 6);
            this.moveControl = new FlyingMoveControl(this, 10, true);
            this.setNoGravity(true);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 14).add(Attributes.ATTACK_DAMAGE, 2)
                    .add(Attributes.MOVEMENT_SPEED, 0.15).add(Attributes.FLYING_SPEED, 0.25);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(6, new WaterAvoidingRandomFlyingGoal(this, 0.6));
        }

        @Override
        protected PathNavigation createNavigation(Level level) {
            return new FlyingPathNavigation(this, level);
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (cooldown > 0) cooldown--;
            LivingEntity target = this.getTarget();
            if (target != null && this.hasLineOfSight(target)) {
                // drift slowly towards the chest of the target
                Vec3 to = target.position().add(0, target.getBbHeight() * 0.6, 0).subtract(this.position());
                this.setDeltaMovement(this.getDeltaMovement().scale(0.9).add(to.normalize().scale(0.02)));
                if (to.length() < 1.3 && cooldown == 0) this.swingForAttack(InteractionHand.MAIN_HAND);
                if (to.length() < 1.3 && cooldown == 0 && this.doHurtTarget(level, target)) {
                    target.setTicksFrozen(Math.max(target.getTicksFrozen(), target.getTicksRequiredToFreeze() + 100));
                    this.playSound(SoundEvents.POWDER_SNOW_STEP, 1, 0.7f);
                    cooldown = 30;
                }
            } else if (!level.getBlockState(this.blockPosition().below()).isAir()) {
                this.setDeltaMovement(this.getDeltaMovement().add(0, 0.02, 0)); // hover above the floor
            }
            if (this.tickCount % 4 == 0) level.sendParticles(ParticleTypes.SNOWFLAKE, this.getX(), this.getY() + 0.3, this.getZ(), 1, 0.2, 0.2, 0.2, 0);
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.AMETHYST_BLOCK_RESONATE;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.GLASS_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.GLASS_BREAK;
        }
    }

    /** Six-legged climber; casts dust webs at its prey (they hold like cobwebs and crumble after a minute). */
    public static class Weaver extends Spider implements GeoEntity {
        @Override
        public boolean checkSpawnRules(net.minecraft.world.level.LevelAccessor level, EntitySpawnReason reason) {
            return reason == EntitySpawnReason.NATURAL || super.checkSpawnRules(level, reason); // as DungeonMob
        }

        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private int webCooldown = 100;

        public Weaver(EntityType<? extends Weaver> type, Level level) {
            super(type, level);
            this.xpReward = 7;
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 18).add(Attributes.ATTACK_DAMAGE, 4).add(Attributes.MOVEMENT_SPEED, 0.3);
        }

        @Override
        public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData data) {
            return data; // no vanilla spider jockeys or effects on Mars
        }

        @Override
        public void makeStuckInBlock(BlockState state, Vec3 speed) {
            if (!state.is(Content.DUST_WEB.get())) super.makeStuckInBlock(state, speed);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (webCooldown > 0) webCooldown--;
            LivingEntity target = this.getTarget();
            if (webCooldown == 0 && target != null && this.distanceTo(target) < 10 && this.distanceTo(target) > 2.5 && this.hasLineOfSight(target)) {
                BlockPos at = target.blockPosition();
                if (level.getBlockState(at).canBeReplaced() && !level.getBlockState(at).liquid()) {
                    level.setBlockAndUpdate(at, Content.DUST_WEB.get().defaultBlockState());
                    level.playSound(null, at, SoundEvents.WOOL_PLACE, SoundSource.HOSTILE, 1, 0.6f);
                    level.sendParticles(ParticleTypes.WHITE_ASH, target.getX(), target.getY() + 1, target.getZ(), 20, 0.4, 0.5, 0.4, 0);
                }
                webCooldown = 160 + this.random.nextInt(80);
            }
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && this.walkAnimation.isMoving() && this.random.nextInt(4) == 0) this.spawnSprintParticle();
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(DefaultAnimations.genericWalkIdleController());
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }
    }

    /**
     * Air newt: small, slow lava tube animal that eats perchlorate (food for breeding) and breathes out oxygen: an oxygen
     * tank used on it gains 60 s, then the newt needs 5 minutes.
     */
    public static class Newt extends Animal implements GeoEntity {
        static final int OXYGEN = 60, PAUSE = 6000;
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private int pause;

        public Newt(EntityType<? extends Newt> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Animal.createAnimalAttributes().add(Attributes.MAX_HEALTH, 8).add(Attributes.MOVEMENT_SPEED, 0.18).add(Attributes.TEMPT_RANGE, 10);
        }

        @Override
        protected void registerGoals() {
            this.goalSelector.addGoal(1, new PanicGoal(this, 1.6));
            this.goalSelector.addGoal(2, new BreedGoal(this, 1));
            this.goalSelector.addGoal(3, new TemptGoal(this, 1.2, this::isFood, false));
            this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.1));
            this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1));
            this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6));
            this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        }

        @Override
        public boolean isFood(ItemStack stack) {
            return stack.is(Content.PERCHLORATE.get());
        }

        @Override
        public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
            return Content.AIR_NEWT.get().create(level, EntitySpawnReason.BREEDING);
        }

        @Override
        public InteractionResult mobInteract(Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (!stack.is(Content.OXYGEN_TANK.get())) return super.mobInteract(player, hand);
            int oxygen = stack.getOrDefault(Content.OXYGEN.get(), 0);
            if (pause > 0 || this.isBaby() || oxygen >= SpaceSuitItem.CAPACITY) return InteractionResult.FAIL;
            if (this.level() instanceof ServerLevel level) {
                stack.set(Content.OXYGEN.get(), Math.min(SpaceSuitItem.CAPACITY, oxygen + OXYGEN));
                pause = PAUSE;
                level.playSound(null, this.blockPosition(), SoundEvents.BUBBLE_COLUMN_UPWARDS_INSIDE, SoundSource.NEUTRAL, 1, 1.4f);
                level.sendParticles(ParticleTypes.BUBBLE_POP, this.getX(), this.getY() + 0.4, this.getZ(), 15, 0.3, 0.2, 0.3, 0.02);
            }
            return InteractionResult.SUCCESS;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (pause > 0) pause--;
            else if (!this.isBaby() && this.random.nextInt(60) == 0) {
                level.sendParticles(ParticleTypes.BUBBLE_POP, this.getX(), this.getY() + 0.3, this.getZ(), 3, 0.2, 0.05, 0.2, 0.01);
            }
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("OxygenPause", pause);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            pause = in.getIntOr("OxygenPause", 0);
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
        protected SoundEvent getAmbientSound() {
            return SoundEvents.FROG_AMBIENT;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.FROG_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.FROG_DEATH;
        }
    }
}
