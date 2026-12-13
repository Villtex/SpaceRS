package de.spacers.mob;

import java.util.EnumSet;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.constant.DefaultAnimations;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.SpaceRS;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

/**
 * The life of Mercury (docs/planeten/merkur-kreaturen.md): the glow burrower, the cliff strider, the ash spitter and
 * the graphite eater, which spawn on the surface ({@link #spawn}: at night, by day one attempt in four), and the
 * peaceful hollow snail, whose shell keeps the day heat off (life/Heat). All breathe the vacuum and stand the heat and
 * cold (tag {@code can_breathe_under_water}).
 */
public final class MercuryMob {
    private MercuryMob() {}

    /**
     * Spawn rule of the enemies: solid ground below, no block light, and darkness (light 7 or less, as
     * {@link PhobosMob#surfaceSpawn}); by day {@link DungeonMob#rareByDay}.
     */
    public static <T extends Mob> boolean spawn(EntityType<T> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos,
            RandomSource random) {
        if (EntitySpawnReason.isSpawner(reason)) return true;
        boolean dark = EntitySpawnReason.ignoresLightRequirements(reason) || level.getMaxLocalRawBrightness(pos) <= 7;
        return level.getBrightness(LightLayer.BLOCK, pos) == 0 && (dark || DungeonMob.rareByDay(type, level, pos, random))
                && level.getBlockState(pos.below()).isSolid() && Mob.checkMobSpawnRules(type, level, reason, pos, random);
    }

    /** Day as the glow moth sees it (PhobosMob.Moth): the sky darkens by 4 or more at night. */
    static boolean day(Level level) {
        return level.getSkyDarken() < 4;
    }

    private static void dust(ServerLevel level, Entity at, int n, double spread) {
        BlockState below = level.getBlockState(at.blockPosition().below());
        if (below.isAir()) below = Content.MERCURY_DUST.get().defaultBlockState();
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, below), at.getX(), at.getY() + 0.1, at.getZ(), n, spread, 0.1, spread, 0.08);
    }

    /** Pushes {@code target} away from {@code from}, as hard as its knockback resistance lets it. */
    private static void shove(Entity from, LivingEntity target, double side, double up) {
        Vec3 away = target.position().subtract(from.position()).multiply(1, 0, 1);
        away = away.lengthSqr() < 1e-4 ? Vec3.ZERO : away.normalize();
        double hold = 1 - target.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE);
        target.setDeltaMovement(away.x * side * hold, up * hold, away.z * side * hold);
        target.syncVelocity = true;
    }

    /**
     * Glow burrower: stores the day's heat (glowing seams between its bands). Lies dug in by day and comes out at night.
     * Hurt, it dives, tunnels to its prey under the dust and bursts out under it: 5 damage, thrown up, set on fire. It
     * cannot be hurt while dug in. Out of the ground it cools down over half a Mercury night ({@link #HEAT}); cooled,
     * the seams only smoulder and it no longer sets its prey on fire. Dug in by day it heats up again.
     */
    public static class Burrower extends DungeonMob {
        /** Ticks out of the ground until it has cooled (the Mercury night lasts 36,000). */
        static final int HEAT = 18000;
        private static final EntityDataAccessor<Boolean> BURIED = SynchedEntityData.defineId(Burrower.class, EntityDataSerializers.BOOLEAN);
        private static final EntityDataAccessor<Boolean> COOLED = SynchedEntityData.defineId(Burrower.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), WALK = RawAnimation.begin().thenLoop("move.walk"),
                DOWN = RawAnimation.begin().thenLoop("buried");
        private int cooldown, diveCooldown, heat = HEAT;

        public Burrower(EntityType<? extends Burrower> type, Level level) {
            super(type, level, 8);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 26).add(Attributes.ATTACK_DAMAGE, 5).add(Attributes.ARMOR, 4)
                    .add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.KNOCKBACK_RESISTANCE, 0.5).add(Attributes.FOLLOW_RANGE, 20);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8) {
                @Override
                public boolean canUse() {
                    return !isBuried() && super.canUse();
                }
            });
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(BURIED, true);
            builder.define(COOLED, false);
        }

        public boolean isBuried() {
            return this.entityData.get(BURIED);
        }

        public boolean isCooled() {
            return this.entityData.get(COOLED);
        }

        private void setHeat(int heat) {
            this.heat = heat;
            if (isCooled() != (heat == 0)) this.entityData.set(COOLED, heat == 0);
        }

        private void setBuried(ServerLevel level, boolean buried) {
            this.entityData.set(BURIED, buried);
            this.refreshDimensions();
            this.playSound(buried ? SoundEvents.SAND_BREAK : SoundEvents.ROOTED_DIRT_BREAK, 1, 0.6f);
            dust(level, this, 20, 0.6);
        }

        @Override
        public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
            super.onSyncedDataUpdated(key);
            if (BURIED.equals(key)) this.refreshDimensions();
        }

        @Override
        protected EntityDimensions getDefaultDimensions(Pose pose) {
            EntityDimensions d = super.getDefaultDimensions(pose);
            return isBuried() ? d.scale(1, 0.35f) : d;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (cooldown > 0) cooldown--;
            if (diveCooldown > 0) diveCooldown--;
            if (!isBuried() && heat > 0) setHeat(heat - 1);
            else if (isBuried() && day(level) && heat < HEAT) setHeat(HEAT); // the day's heat soaks back in
            LivingEntity target = this.getTarget();
            boolean hunting = target != null && target.isAlive();
            if (isBuried()) {
                if (!hunting) {
                    this.getNavigation().stop();
                    if (!day(level) && this.random.nextInt(200) == 0) setBuried(level, false); // nightfall: out it comes
                    return;
                }
                // tunnel to the prey under the dust and burst out beneath it
                if (this.tickCount % 10 == 0) this.getNavigation().moveTo(target, 1.4);
                if (this.tickCount % 3 == 0) dust(level, this, 3, 0.3);
                if (Math.hypot(target.getX() - this.getX(), target.getZ() - this.getZ()) < 1.3 && Math.abs(target.getY() - this.getY()) < 2) {
                    erupt(level, target);
                }
                return;
            }
            if (!hunting) {
                if (day(level) && this.onGround() && this.tickCount % 40 == 0) setBuried(level, true);
                return;
            }
            this.getLookControl().setLookAt(target, 30, 30);
            double dist = this.distanceTo(target);
            if (dist < 2.2 && cooldown == 0) {
                this.swingForAttack(InteractionHand.MAIN_HAND);
                this.doHurtTarget(level, target);
                cooldown = 20;
            } else if (dist > 7 && diveCooldown == 0 && this.onGround()) {
                setBuried(level, true); // too far: tunnel there
            } else if (this.tickCount % 10 == 0) {
                this.getNavigation().moveTo(target, 1.1);
            }
        }

        private void erupt(ServerLevel level, LivingEntity target) {
            setBuried(level, false);
            this.getNavigation().stop();
            dust(level, this, 40, 1.0);
            level.sendParticles(ParticleTypes.LAVA, this.getX(), this.getY() + 0.3, this.getZ(), 6, 0.4, 0.1, 0.4, 0);
            this.swingForAttack(InteractionHand.MAIN_HAND);
            if (this.doHurtTarget(level, target)) {
                shove(this, target, 0.2, 0.9);
                if (!isCooled()) target.igniteForSeconds(3);
            }
            cooldown = 30;
            diveCooldown = 100;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (source.is(DamageTypes.IN_WALL) || isBuried() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return false;
            boolean hurt = super.hurtServer(level, source, amount);
            if (hurt && this.isAlive() && diveCooldown == 0 && source.getEntity() instanceof LivingEntity) {
                setBuried(level, true); // hit: dive and come up under the attacker
                diveCooldown = 80;
            }
            return hurt;
        }

        @Override
        public boolean isPushable() {
            return !isBuried() && super.isPushable();
        }

        @Override
        public void tick() {
            super.tick();
            if (!this.level().isClientSide()) return;
            if (isBuried()) { // heat shimmer over the mound
                if (this.random.nextInt(isCooled() ? 30 : 6) == 0) this.level().addParticle(ParticleTypes.SMOKE, this.getRandomX(0.5), this.getY() + 0.3, this.getRandomZ(0.5), 0, 0.02, 0);
            } else {
                if (this.walkAnimation.isMoving() && this.random.nextInt(3) == 0) this.spawnSprintParticle();
                if (!isCooled() && this.random.nextInt(20) == 0) this.level().addParticle(ParticleTypes.SMALL_FLAME, this.getRandomX(0.6), this.getY() + 0.4, this.getRandomZ(0.6), 0, 0.01, 0);
            }
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putBoolean("Buried", isBuried());
            out.putInt("Heat", heat);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.entityData.set(BURIED, in.getBooleanOr("Buried", true));
            setHeat(in.getIntOr("Heat", HEAT));
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<>("main", 8, test -> test.setAndContinue(isBuried() ? DOWN : test.isMoving() ? WALK : IDLE)));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.ARMADILLO_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.ARMADILLO_DEATH;
        }
    }

    /**
     * Cliff strider: a long-legged climber of the scarps and crater walls (climbs like a spider). From 2.5 or more blocks
     * above its prey it pounces down onto it; every hit shoves the prey hard away from it, off the slope. Without prey it
     * now and then lies in wait at the edge of a drop ({@link LurkGoal}).
     */
    public static class Strider extends Spider implements GeoEntity {
        @Override
        public boolean checkSpawnRules(net.minecraft.world.level.LevelAccessor level, EntitySpawnReason reason) {
            return reason == EntitySpawnReason.NATURAL || super.checkSpawnRules(level, reason); // as DungeonMob
        }

        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), WALK = RawAnimation.begin().thenLoop("move.walk"),
                AIR = RawAnimation.begin().thenLoop("air");
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        /** Horizontal velocity of a running pounce (held every tick, as PhobosMob.Leaper). */
        private Vec3 glide = Vec3.ZERO;
        private int airTicks, pounceCooldown = 60;

        public Strider(EntityType<? extends Strider> type, Level level) {
            super(type, level);
            this.xpReward = 7;
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 18).add(Attributes.ATTACK_DAMAGE, 4)
                    .add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.FOLLOW_RANGE, 24);
        }

        @Override
        protected void registerGoals() { // not the spider's: those only hunt in the dark
            this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1, true));
            this.goalSelector.addGoal(4, new LurkGoal());
            this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
            this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8));
            this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
            this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        }

        @Override
        public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData data) {
            return data; // no vanilla spider jockeys or effects
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (pounceCooldown > 0) pounceCooldown--;
            LivingEntity target = this.getTarget();
            if (airTicks > 0) {
                this.getNavigation().stop();
                if (airTicks++ > 3 && this.onGround() || airTicks > 200) land(level, target);
                else this.setDeltaMovement(glide.x, this.getDeltaMovement().y, glide.z);
                return;
            }
            if (target == null || !target.isAlive() || pounceCooldown > 0 || !(this.onGround() || this.isClimbing())) return;
            Vec3 d = target.position().subtract(this.position());
            double dist = Math.hypot(d.x, d.z);
            if (-d.y >= 2.5 && dist >= 2 && dist <= 14 && this.hasLineOfSight(target)) pounce(d, dist);
        }

        private void pounce(Vec3 d, double dist) {
            double vy = 0.25;
            glide = new Vec3(d.x, 0, d.z).scale(Leap.speed(dist, d.y, vy, this.getGravity()) / dist);
            this.setDeltaMovement(glide.x, vy, glide.z);
            this.getNavigation().stop();
            airTicks = 1;
            pounceCooldown = 80;
            this.playSound(SoundEvents.SPIDER_AMBIENT, 1, 0.6f);
        }

        private void land(ServerLevel level, LivingEntity target) {
            airTicks = 0;
            glide = Vec3.ZERO;
            dust(level, this, 20, 0.8);
            this.playSound(SoundEvents.SPIDER_STEP, 1.2f, 0.6f);
            if (target != null && target.isAlive() && this.distanceTo(target) < 2.5) {
                this.swingForAttack(InteractionHand.MAIN_HAND);
                this.doHurtTarget(level, target);
            }
        }

        @Override
        public boolean doHurtTarget(ServerLevel level, Entity target) {
            boolean hit = super.doHurtTarget(level, target);
            if (hit && target instanceof LivingEntity living) shove(this, living, 1.2, 0.35);
            return hit;
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && this.walkAnimation.isMoving() && this.random.nextInt(4) == 0) this.spawnSprintParticle();
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<Strider>("main", 4, test -> test.setAndContinue(
                    !test.animatable().onGround() && !test.animatable().isClimbing() ? AIR : test.isMoving() ? WALK : IDLE)));
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }

        /**
         * Without prey, now and then: walk to the edge of a drop of {@link #DROP} or more blocks within {@link #RANGE}
         * and wait there 20-60 s looking down, so prey passing below gets pounced on.
         */
        class LurkGoal extends Goal {
            static final int DROP = 4, RANGE = 10, TRIES = 24;
            private BlockPos edge;
            private Direction facing;
            private int wait;

            LurkGoal() {
                this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
            }

            @Override
            public boolean canUse() {
                if (getTarget() != null || getRandom().nextInt(120) != 0) return false;
                for (int i = 0; i < TRIES; i++) {
                    BlockPos p = blockPosition().offset(getRandom().nextInt(2 * RANGE + 1) - RANGE, getRandom().nextInt(7) - 3,
                            getRandom().nextInt(2 * RANGE + 1) - RANGE);
                    if (!level().getBlockState(p.below()).isFaceSturdy(level(), p.below(), Direction.UP) || !level().getBlockState(p).isAir()) continue;
                    for (Direction d : Direction.Plane.HORIZONTAL) {
                        if (isDrop(p.relative(d))) {
                            edge = p;
                            facing = d;
                            return true;
                        }
                    }
                }
                return false;
            }

            /** Air from {@code p} down {@link #DROP} blocks. */
            private boolean isDrop(BlockPos p) {
                for (int i = 0; i <= DROP; i++) {
                    if (!level().getBlockState(p.below(i)).isAir()) return false;
                }
                return true;
            }

            @Override
            public void start() {
                wait = 400 + getRandom().nextInt(800);
                getNavigation().moveTo(edge.getX() + 0.5, edge.getY(), edge.getZ() + 0.5, 0.9);
            }

            @Override
            public boolean canContinueToUse() {
                return getTarget() == null && wait > 0;
            }

            @Override
            public void stop() {
                getNavigation().stop();
            }

            @Override
            public void tick() {
                if (distanceToSqr(Vec3.atBottomCenterOf(edge)) > 1) {
                    if (getNavigation().isDone()) wait = 0; // cannot get there
                    return;
                }
                getNavigation().stop();
                wait--;
                Vec3 below = Vec3.atCenterOf(edge.relative(facing, 3).below(DROP));
                getLookControl().setLookAt(below.x, below.y, below.z);
            }
        }
    }

    /**
     * Ash spitter: sits half sunk in the bright ash around the vents and hardly moves. Spits lumps of glowing ash in an
     * arc from up to 12 blocks ({@link AshClump}: slowness and a moment of blindness); butts with its head up close.
     */
    public static class Spitter extends DungeonMob implements RangedAttackMob {
        private int butt;

        public Spitter(EntityType<? extends Spitter> type, Level level) {
            super(type, level, 10);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 30).add(Attributes.ATTACK_DAMAGE, 6).add(Attributes.ATTACK_KNOCKBACK, 1.5)
                    .add(Attributes.MOVEMENT_SPEED, 0.12).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.FOLLOW_RANGE, 16);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(2, new RangedAttackGoal(this, 0.6, 40, 60, 12));
            this.goalSelector.addGoal(6, new RandomStrollGoal(this, 0.5, 600));
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (butt > 0) butt--;
            LivingEntity target = this.getTarget();
            if (butt == 0 && target != null && target.isAlive() && this.distanceTo(target) < 2.6) {
                this.swingForAttack(InteractionHand.MAIN_HAND);
                this.doHurtTarget(level, target);
                butt = 30;
            }
        }

        @Override
        public void performRangedAttack(LivingEntity target, float power) {
            AshClump clump = new AshClump(this.level(), this);
            double dx = target.getX() - this.getX(), dz = target.getZ() - this.getZ();
            double dy = target.getY(0.3) - clump.getY();
            clump.shoot(dx, dy + Math.hypot(dx, dz) * 0.2, dz, 1.0f, 3);
            this.level().addFreshEntity(clump);
            this.swingForAttack(InteractionHand.MAIN_HAND);
            this.playSound(SoundEvents.LLAMA_SPIT, 1.2f, 0.5f);
        }

        @Override
        public boolean isPushable() {
            return false;
        }

        @Override
        public void tick() {
            super.tick();
            // smoke out of the vents on its back, now and then an ember
            if (this.level().isClientSide()) {
                if (this.random.nextInt(5) == 0) this.level().addParticle(ParticleTypes.SMOKE, this.getRandomX(0.3), this.getY() + 1.25, this.getRandomZ(0.3), 0, 0.04, 0);
                if (this.random.nextInt(40) == 0) this.level().addParticle(ParticleTypes.LAVA, this.getX(), this.getY() + 1.2, this.getZ(), 0, 0, 0);
            }
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.BLAZE_BURN;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.MAGMA_CUBE_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.MAGMA_CUBE_DEATH;
        }
    }

    /**
     * Graphite eater: wanders the dark rock and eats graphite ore (the ore turns to graphite rock); each ore grows a
     * crystal on its back and 2 armour, up to three. Leaves players alone unless hurt or one mines graphite ore near it.
     * Drops one graphite plus one for each ore it ate.
     */
    public static class Eater extends DungeonMob {
        static final int MAX_CRYSTALS = 3, ALERT = 12;
        private static final EntityDataAccessor<Integer> CRYSTALS = SynchedEntityData.defineId(Eater.class, EntityDataSerializers.INT);
        private static final Identifier ARMOUR = Identifier.fromNamespaceAndPath(SpaceRS.MODID, "graphite_crystals");
        private static final RawAnimation[] GROWN = {RawAnimation.begin().thenLoop("crystals_0"), RawAnimation.begin().thenLoop("crystals_1"),
                RawAnimation.begin().thenLoop("crystals_2"), RawAnimation.begin().thenLoop("crystals_3")};

        public Eater(EntityType<? extends Eater> type, Level level) {
            super(type, level, 8);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 22).add(Attributes.ATTACK_DAMAGE, 5).add(Attributes.ARMOR, 2)
                    .add(Attributes.MOVEMENT_SPEED, 0.22).add(Attributes.FOLLOW_RANGE, 16);
        }

        @Override
        protected void registerGoals() { // no player target goal: it only fights back
            this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.1, false));
            this.goalSelector.addGoal(4, new FeedGoal());
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.7));
            this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8));
            this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(CRYSTALS, 0);
        }

        public int crystals() {
            return this.entityData.get(CRYSTALS);
        }

        private void setCrystals(int n) {
            this.entityData.set(CRYSTALS, n);
            this.getAttribute(Attributes.ARMOR).addOrUpdateTransientModifier(new AttributeModifier(ARMOUR, 2 * n, AttributeModifier.Operation.ADD_VALUE));
        }

        /** The ore it eats (VenusMob.FrostEater eats other ore). */
        protected boolean eats(BlockState state) {
            return state.is(Content.GRAPHITE_ORE.get());
        }

        /** What is left where it ate. */
        protected BlockState leftover() {
            return Content.GRAPHITE_STONE.get().defaultBlockState();
        }

        /** The extra drop for each ore eaten. */
        protected ItemStack meal(int eaten) {
            return new ItemStack(Content.GRAPHITE.get(), eaten);
        }

        /** A player mining its ore makes the eaters within 12 blocks go for them. */
        public static void onBreak(BreakBlockEvent e) {
            Player player = e.getPlayer();
            if (!(e.getLevel() instanceof ServerLevel level) || player.isCreative() || player.isSpectator()) return;
            // as if hit: HurtByTargetGoal then hunts the player and drops them again out of range
            for (Eater eater : level.getEntitiesOfClass(Eater.class, new AABB(e.getPos()).inflate(ALERT), m -> m.eats(e.getState()))) eater.setLastHurtByMob(player);
        }

        @Override
        protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean killedByPlayer) {
            super.dropCustomDeathLoot(level, source, killedByPlayer);
            if (crystals() > 0) this.spawnAtLocation(level, meal(crystals()));
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && this.walkAnimation.isMoving() && this.random.nextInt(4) == 0) this.spawnSprintParticle();
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("Crystals", crystals());
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            setCrystals(in.getIntOr("Crystals", 0));
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(DefaultAnimations.genericWalkIdleController());
            controllers.add(new AnimationController<>("crystals", 0, test -> test.setAndContinue(GROWN[Math.min(MAX_CRYSTALS, crystals())])));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.AMETHYST_BLOCK_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.AMETHYST_CLUSTER_BREAK;
        }

        /** Now and then walks to a graphite ore within 6 blocks and eats it. */
        private class FeedGoal extends Goal {
            private BlockPos ore;
            private int ticks;

            FeedGoal() {
                this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
            }

            @Override
            public boolean canUse() {
                if (Eater.this.getTarget() != null || Eater.this.random.nextInt(200) != 0) return false;
                BlockPos here = Eater.this.blockPosition();
                ore = null;
                for (BlockPos p : BlockPos.betweenClosed(here.offset(-6, -2, -6), here.offset(6, 2, 6))) {
                    if (eats(Eater.this.level().getBlockState(p))) {
                        ore = p.immutable();
                        return true;
                    }
                }
                return false;
            }

            @Override
            public void start() {
                ticks = 0;
                Eater.this.getNavigation().moveTo(ore.getX() + 0.5, ore.getY(), ore.getZ() + 0.5, 1);
            }

            @Override
            public boolean canContinueToUse() {
                return ore != null && ticks < 200 && Eater.this.getTarget() == null && eats(Eater.this.level().getBlockState(ore));
            }

            @Override
            public void tick() {
                ticks++;
                Eater.this.getLookControl().setLookAt(Vec3.atCenterOf(ore));
                if (Eater.this.distanceToSqr(Vec3.atCenterOf(ore)) > 2.5 * 2.5 || !(Eater.this.level() instanceof ServerLevel level)) return;
                BlockState eaten = level.getBlockState(ore);
                level.setBlockAndUpdate(ore, leftover());
                level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, eaten),
                        ore.getX() + 0.5, ore.getY() + 0.5, ore.getZ() + 0.5, 15, 0.3, 0.3, 0.3, 0.05);
                Eater.this.playSound(SoundEvents.AMETHYST_BLOCK_BREAK, 0.8f, 0.7f);
                Eater.this.swingForAttack(InteractionHand.MAIN_HAND);
                Eater.this.heal(4);
                setCrystals(Math.min(MAX_CRYSTALS, crystals() + 1));
                ore = null;
            }
        }
    }

    /**
     * Hollow snail: grazes the pale dust of the hollows (the dust stays; it only nibbles). Its shell keeps the day heat
     * off: whoever stands within {@link #COOL} blocks of it does not burn on the day side ({@link #cools}, life/Heat).
     * Hollow dust feeds and breeds it.
     */
    public static class Snail extends Animal implements GeoEntity {
        public static final double COOL = 3;
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

        public Snail(EntityType<? extends Snail> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Animal.createAnimalAttributes().add(Attributes.MAX_HEALTH, 20).add(Attributes.MOVEMENT_SPEED, 0.1).add(Attributes.TEMPT_RANGE, 10);
        }

        /** Whether a hollow snail is within {@link #COOL} blocks of {@code pos}. */
        public static boolean cools(Level level, Vec3 pos) {
            return !level.getEntitiesOfClass(Snail.class, AABB.ofSize(pos, 2 * COOL, 2 * COOL, 2 * COOL)).isEmpty();
        }

        @Override
        protected void registerGoals() {
            this.goalSelector.addGoal(1, new PanicGoal(this, 1.5));
            this.goalSelector.addGoal(2, new BreedGoal(this, 1));
            this.goalSelector.addGoal(3, new TemptGoal(this, 1.2, this::isFood, false));
            this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.1));
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
            this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6));
            this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        }

        @Override
        public boolean isFood(ItemStack stack) {
            return stack.is(Content.HOLLOW_DUST.get().asItem());
        }

        @Override
        public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
            return Content.HOLLOW_SNAIL.get().create(level, EntitySpawnReason.BREEDING);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            // graze: dip the head into the hollow dust, puffs of it fly
            if (this.random.nextInt(300) == 0 && level.getBlockState(this.blockPosition().below()).is(Content.HOLLOW_DUST.get())) {
                this.swingForAttack(InteractionHand.MAIN_HAND);
                dust(level, this, 10, 0.3);
                this.playSound(SoundEvents.GENERIC_EAT.value(), 0.6f, 0.6f);
                this.heal(2);
            }
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        public void tick() {
            super.tick();
            // by day the cool round the shell shows as drifting frost
            if (this.level().isClientSide() && day(this.level()) && this.random.nextInt(3) == 0) {
                double a = this.random.nextDouble() * Math.PI * 2, r = this.random.nextDouble() * COOL;
                this.level().addParticle(ParticleTypes.SNOWFLAKE, this.getX() + r * Math.cos(a), this.getY() + 0.3 + this.random.nextDouble(),
                        this.getZ() + r * Math.sin(a), 0, -0.01, 0);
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
            return SoundEvents.SLIME_HURT_SMALL;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.SLIME_DEATH_SMALL;
        }
    }
}
