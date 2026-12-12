package de.spacers.mob;

import java.util.EnumSet;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.PlayState;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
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
import net.minecraft.util.Mth;
import net.minecraft.util.Prediction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/**
 * The life of Phobos and Deimos (docs/planeten/phobos-kreaturen.md): the peaceful glow moth, and the boulder roller and
 * the dust hopper, which spawn on the surface in the dark ({@link #surfaceSpawn}) and move in leaps that reach far at
 * 1/20 g (world/LowGravity, {@link Leap}). All breathe the vacuum (tag {@code can_breathe_under_water}) and stand the cold.
 */
public final class PhobosMob {
    private PhobosMob() {}

    /**
     * Spawn rule: solid ground below and darkness. The night of Phobos and Deimos keeps sky light at about 4, so the
     * dimension's monster spawn light 0 could never pass in the open; dark here means light 7 or less (the top of
     * Vanilla's range) and no block light, which is dusk to dawn and caves; by day {@link DungeonMob#rareByDay}.
     */
    public static <T extends Mob> boolean surfaceSpawn(EntityType<T> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos,
            RandomSource random) {
        if (EntitySpawnReason.isSpawner(reason)) return true;
        if (reason == EntitySpawnReason.NATURAL && crowded(level, pos)) return false;
        boolean dark = EntitySpawnReason.ignoresLightRequirements(reason)
                || level.getBrightness(LightLayer.BLOCK, pos) == 0 && level.getMaxLocalRawBrightness(pos) <= 7;
        return (dark || DungeonMob.rareByDay(type, level, pos, random)) && level.getBlockState(pos.below()).isSolid() && Mob.checkMobSpawnRules(type, level, reason, pos, random);
    }

    public static final int CROWD_RANGE = 48, CROWD_MAX = 2;

    /** True when {@link #CROWD_MAX} or more hoppers and rollers already live within {@link #CROWD_RANGE} blocks (the night fills the whole mob cap otherwise). */
    public static boolean crowded(LevelAccessor level, BlockPos pos) {
        var box = new net.minecraft.world.phys.AABB(pos).inflate(CROWD_RANGE);
        return level.getEntitiesOfClass(Leaper.class, box, e -> e instanceof Hopper || e instanceof Roller).size() >= CROWD_MAX;
    }

    private static void dust(ServerLevel level, Entity at, int n, double spread) {
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.PHOBOS_DUST.get().defaultBlockState()),
                at.getX(), at.getY() + 0.1, at.getZ(), n, spread, 0.1, spread, 0.08);
    }

    /** A mob that moves in leaps: take off with {@link #leapTo}, call {@link #landed()} every tick. */
    abstract static class Leaper extends DungeonMob {
        /** Horizontal velocity of the running leap; held every tick, which cancels the air drag so the mob glides evenly. */
        private Vec3 glide = Vec3.ZERO;
        /** Ticks since take-off, 0 while on the ground. */
        protected int airTicks;

        Leaper(EntityType<? extends Leaper> type, Level level, int xp) {
            super(type, level, xp);
        }

        /** Faces {@code to} and takes off for a leap that comes down there, rising with {@code vy} blocks per tick. */
        protected void leapTo(Vec3 to, double vy) {
            Vec3 d = to.subtract(this.position());
            double dist = Math.hypot(d.x, d.z);
            float yaw = (float) (Mth.atan2(d.z, d.x) * Mth.RAD_TO_DEG) - 90;
            this.setYRot(yaw);
            this.setYBodyRot(yaw);
            this.setYHeadRot(yaw);
            glide = dist < 1e-3 ? Vec3.ZERO : new Vec3(d.x, 0, d.z).scale(Leap.speed(dist, d.y, vy, this.getGravity()) / dist);
            this.setDeltaMovement(glide.x, vy, glide.z);
            airTicks = 1;
        }

        /** Holds the glide of a running leap; true in the tick after it came down. */
        protected boolean landed() {
            if (airTicks == 0) return false;
            if (airTicks++ > 3 && this.onGround() || airTicks > 600) {
                airTicks = 0;
                glide = Vec3.ZERO;
                return true;
            }
            this.setDeltaMovement(glide.x, this.getDeltaMovement().y, glide.z);
            return false;
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }
    }

    /**
     * Looks like one of the boulders that lie everywhere on Phobos. Shut it lies still and shrugs off arrows (melee does
     * half damage); a player within 6 blocks makes it unfold. Then it rolls at the player in long flat leaps and rams: 5
     * damage and a hard knock that sends a player 10 to 15 blocks at 1/20 g. After 8 s without prey it shuts again.
     */
    public static class Roller extends Leaper {
        private static final EntityDataAccessor<Boolean> OPEN = SynchedEntityData.defineId(Roller.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation CLOSED = RawAnimation.begin().thenLoop("closed"), IDLE = RawAnimation.begin().thenLoop("open_idle"),
                ROLL = RawAnimation.begin().thenLoop("roll"), UNFOLD = RawAnimation.begin().thenPlay("unfold"), FOLD = RawAnimation.begin().thenPlay("fold");
        static final int WAKE_RANGE = 6, REACH = 18, LEAP_RANGE = 14, SHUT_AFTER = 160;
        private int idle, cooldown, rammed;

        public Roller(EntityType<? extends Roller> type, Level level) {
            super(type, level, 10);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 24).add(Attributes.ATTACK_DAMAGE, 5).add(Attributes.ARMOR, 6)
                    .add(Attributes.MOVEMENT_SPEED, 0.22).add(Attributes.FOLLOW_RANGE, REACH);
        }

        @Override
        protected void registerGoals() { // no look and stroll goals: it lies still, and shut its head must not follow anyone
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
            this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(OPEN, false);
        }

        public boolean isOpen() {
            return this.entityData.get(OPEN);
        }

        private void setOpen(ServerLevel level, boolean open) {
            this.entityData.set(OPEN, open);
            this.triggerAnim("action", open ? "unfold" : "fold");
            this.playSound(open ? SoundEvents.PISTON_EXTEND : SoundEvents.PISTON_CONTRACT, 1, open ? 0.5f : 0.7f);
            dust(level, this, 10, 0.8);
            idle = 0;
            cooldown = 25; // the unfolding takes a second
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (cooldown > 0) cooldown--;
            if (rammed > 0) rammed--;
            boolean landed = landed();
            if (!isOpen()) {
                if (this.tickCount % 5 == 0) {
                    Player near = level.getNearestPlayer(this.getX(), this.getY(), this.getZ(), WAKE_RANGE, EntitySelector.NO_CREATIVE_OR_SPECTATOR);
                    if (near != null) {
                        setOpen(level, true);
                        this.setTarget(near);
                    }
                }
                return;
            }
            LivingEntity target = this.getTarget();
            boolean inReach = target != null && target.isAlive() && this.distanceToSqr(target) < REACH * REACH;
            idle = inReach ? 0 : idle + 1;
            if (idle > SHUT_AFTER && airTicks == 0) {
                setOpen(level, false);
                this.setTarget(null);
                this.getNavigation().stop();
                return;
            }
            if (landed) {
                dust(level, this, 25, 1.0);
                this.playSound(SoundEvents.STONE_FALL, 1.2f, 0.6f);
            }
            if (!inReach) return;
            this.getLookControl().setLookAt(target, 30, 30);
            if (rammed == 0 && this.getBoundingBox().inflate(0.2).intersects(target.getBoundingBox())) ram(level, target);
            if (airTicks > 0 || !this.onGround() || cooldown > 0) return;
            if (this.distanceTo(target) > LEAP_RANGE) {
                this.getNavigation().moveTo(target, 1);
            } else {
                this.getNavigation().stop();
                this.leapTo(target.position(), 0.05);
                this.playSound(SoundEvents.ARMADILLO_ROLL, 1, 0.6f);
                cooldown = 12 + this.random.nextInt(12);
            }
        }

        private void ram(ServerLevel level, LivingEntity target) {
            rammed = 20;
            this.swingForAttack(InteractionHand.MAIN_HAND);
            if (!this.doHurtTarget(level, target)) return;
            Vec3 away = target.position().subtract(this.position()).multiply(1, 0, 1).normalize();
            double hold = 1 - target.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE);
            target.setDeltaMovement(away.x * 1.6 * hold, 0.4 * hold, away.z * 1.6 * hold);
            target.syncVelocity = true;
            dust(level, target, 20, 0.6);
            this.playSound(SoundEvents.ANVIL_LAND, 0.8f, 0.5f);
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!isOpen()) {
                if (source.is(DamageTypeTags.IS_PROJECTILE)) { // arrows bounce off the shell
                    this.playSound(SoundEvents.ARMADILLO_HURT_REDUCED, 1, 0.8f);
                    return false;
                }
                amount /= 2;
            }
            return super.hurtServer(level, source, amount);
        }

        @Override
        public boolean isPushable() {
            return isOpen() && super.isPushable();
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putBoolean("Open", isOpen());
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.entityData.set(OPEN, in.getBooleanOr("Open", false));
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<>("main", 4, test -> test.setAndContinue(!isOpen() ? CLOSED : this.onGround() ? IDLE : ROLL)));
            controllers.add(new AnimationController<>("action", 2, test -> PlayState.STOP).triggerableAnim("unfold", UNFOLD).triggerableAnim("fold", FOLD));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return isOpen() ? SoundEvents.DEEPSLATE_BREAK : null;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.DEEPSLATE_BREAK;
        }
    }

    /**
     * Long-legged jumper, comes in groups. From 8 to 16 blocks away it crouches and leaps in a high arc onto the player
     * (4 damage, blindness for 2 s, a cloud of dust), rests 1.5 s on the ground and leaps away 6 to 10 blocks.
     */
    public static class Hopper extends Leaper {
        private static final EntityDataAccessor<Integer> PHASE = SynchedEntityData.defineId(Hopper.class, EntityDataSerializers.INT);
        private static final int FREE = 0, WINDUP = 1, AIR = 2, REST = 3;
        private static final RawAnimation WALK = RawAnimation.begin().thenLoop("move.walk"), STAND = RawAnimation.begin().thenLoop("misc.idle"),
                CROUCH = RawAnimation.begin().thenLoop("windup"), FLY = RawAnimation.begin().thenLoop("air"), PANT = RawAnimation.begin().thenLoop("pant");
        private int timer, cooldown;
        /** The running or next leap goes away from the player (after the landing on it, or when it is too close). */
        private boolean away;

        public Hopper(EntityType<? extends Hopper> type, Level level) {
            super(type, level, 6);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 16).add(Attributes.ATTACK_DAMAGE, 4)
                    .add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.FOLLOW_RANGE, 24);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.7));
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(PHASE, FREE);
        }

        private int phase() {
            return this.entityData.get(PHASE);
        }

        private void setPhase(int phase, int ticks) {
            this.entityData.set(PHASE, phase);
            timer = ticks;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity target = this.getTarget();
            if (landed()) land(level, target);
            int phase = phase();
            if (phase != FREE) this.getNavigation().stop();
            switch (phase) {
                case WINDUP -> {
                    if (--timer > 0) break;
                    if (!away && target == null) setPhase(FREE, 0);
                    else launch(target);
                }
                case REST -> {
                    if (--timer <= 0) setPhase(WINDUP, 6); // the next leap is away
                }
                case FREE -> think(target);
                default -> { }
            }
        }

        private void think(LivingEntity target) {
            if (cooldown > 0) cooldown--;
            if (target == null || !target.isAlive() || cooldown > 0 || !this.onGround()) return;
            double dist = this.distanceTo(target);
            if (away || dist < 8) {
                away = true;
                setPhase(WINDUP, 6);
            } else if (dist <= 16 && this.hasLineOfSight(target)) {
                setPhase(WINDUP, 10);
            } else if (dist > 16 && this.tickCount % 10 == 0) {
                this.getNavigation().moveTo(target, 1);
            }
        }

        private void launch(LivingEntity target) {
            Vec3 to;
            if (away) {
                Vec3 from = target != null ? this.position().subtract(target.position()).multiply(1, 0, 1) : Vec3.ZERO;
                if (from.lengthSqr() < 0.01) from = new Vec3(1, 0, 0).yRot(this.random.nextFloat() * Mth.TWO_PI);
                to = this.position().add(from.normalize().yRot((this.random.nextFloat() - 0.5f) * 1.2f).scale(6 + this.random.nextInt(5)));
            } else {
                to = target.position();
            }
            this.leapTo(to, away ? 0.1 : 0.16);
            this.setPhase(AIR, 0);
            this.playSound(SoundEvents.RABBIT_JUMP, 1, 0.6f);
        }

        private void land(ServerLevel level, LivingEntity target) {
            dust(level, this, away ? 12 : 45, away ? 0.5 : 1.3);
            this.playSound(SoundEvents.GRAVEL_FALL, 1.2f, 0.7f);
            if (away) { // back from the leap away: look for the next prey
                away = false;
                cooldown = 20;
                setPhase(FREE, 0);
                return;
            }
            if (target != null && Math.hypot(target.getX() - this.getX(), target.getZ() - this.getZ()) < 2.2 && Math.abs(target.getY() - this.getY()) < 2.5) {
                this.swingForAttack(InteractionHand.MAIN_HAND);
                if (this.doHurtTarget(level, target)) target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40));
            }
            away = true;
            setPhase(REST, 30);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<>("main", 3, test -> test.setAndContinue(switch (phase()) {
                case WINDUP -> CROUCH;
                case AIR -> FLY;
                case REST -> PANT;
                default -> test.isMoving() ? WALK : STAND;
            })));
        }

        @Override
        public float getVoicePitch() {
            return 0.7f;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.RABBIT_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.RABBIT_DEATH;
        }
    }

    /** Spawn rule of the moth: solid ground below, light does not matter (it flies by day and night). */
    public static <T extends Mob> boolean mothSpawn(EntityType<T> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos,
            RandomSource random) {
        return EntitySpawnReason.isSpawner(reason) || level.getBlockState(pos.below()).isSolid();
    }

    /**
     * Glow moth: glides in slow arcs just above the ground, lands now and then, circles light sources at night. Coal feeds
     * and breeds it; a glass bottle used on it yields glowstone dust (the bottle stays), then it needs 5 minutes and its
     * wings only smoulder meanwhile.
     */
    public static class Moth extends Animal implements GeoEntity {
        static final int PAUSE = 6000, MAX_HEIGHT = 6;
        private static final EntityDataAccessor<Boolean> SPENT = SynchedEntityData.defineId(Moth.class, EntityDataSerializers.BOOLEAN);
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private int pause, rest;

        public Moth(EntityType<? extends Moth> type, Level level) {
            super(type, level);
            this.moveControl = new FlyingMoveControl(this, 20, true);
            this.setNoGravity(true);
        }

        public static AttributeSupplier.Builder attributes() {
            return Animal.createAnimalAttributes().add(Attributes.MAX_HEALTH, 6).add(Attributes.MOVEMENT_SPEED, 0.2)
                    .add(Attributes.FLYING_SPEED, 0.4).add(Attributes.TEMPT_RANGE, 10);
        }

        @Override
        protected void registerGoals() {
            this.goalSelector.addGoal(1, new PanicGoal(this, 1.5));
            this.goalSelector.addGoal(2, new BreedGoal(this, 1));
            this.goalSelector.addGoal(3, new TemptGoal(this, 1.1, this::isFood, false));
            this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.1));
            this.goalSelector.addGoal(5, new LightGoal());
            this.goalSelector.addGoal(6, new RestGoal());
            this.goalSelector.addGoal(7, new WaterAvoidingRandomFlyingGoal(this, 0.5));
            this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 6));
            this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));
        }

        @Override
        protected PathNavigation createNavigation(Level level) {
            return new FlyingPathNavigation(this, level);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(SPENT, false);
        }

        /** Client: the veins smoulder (renderer picks the dim texture). */
        public boolean isSpent() {
            return this.entityData.get(SPENT);
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        public boolean isFood(ItemStack stack) {
            return stack.is(Items.COAL);
        }

        @Override
        public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
            return Content.GLOW_MOTH.get().create(level, EntitySpawnReason.BREEDING);
        }

        @Override
        public InteractionResult mobInteract(Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (!stack.is(Items.GLASS_BOTTLE)) return super.mobInteract(player, hand);
            if (this.isSpent() || this.isBaby()) return InteractionResult.FAIL; // isSpent: synced, so the client agrees

            if (this.level() instanceof ServerLevel level) {
                // drops the dust at the player's feet when the inventory is full
                player.getInventory().placeItemBackInInventory(new ItemStack(Items.GLOWSTONE_DUST), Prediction.SERVER_ONLY);
                pause = PAUSE;
                this.entityData.set(SPENT, true);
                level.playSound(null, this.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.NEUTRAL, 1, 1.4f);
                level.sendParticles(ParticleTypes.GLOW, this.getX(), this.getY() + 0.3, this.getZ(), 12, 0.4, 0.2, 0.4, 0.02);
            }
            return InteractionResult.SUCCESS;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (pause > 0 && --pause == 0) this.entityData.set(SPENT, false);
            if (rest > 0) {
                this.setDeltaMovement(this.getDeltaMovement().multiply(0.5, 1, 0.5).add(0, this.onGround() ? 0 : -0.03, 0));
                return;
            }
            // glide 1 to 6 blocks above the ground: up when it is too low, down when it has risen too high
            int gap = 0;
            BlockPos pos = this.blockPosition();
            while (gap <= MAX_HEIGHT && !level.getBlockState(pos.below(gap)).isSolid()) gap++;
            if (gap < 1) this.setDeltaMovement(this.getDeltaMovement().add(0, 0.02, 0));
            else if (gap > MAX_HEIGHT) this.setDeltaMovement(this.getDeltaMovement().add(0, -0.02, 0));
            if (pause == 0 && !this.isBaby() && this.tickCount % 30 == 0 && this.random.nextInt(3) == 0) {
                level.sendParticles(ParticleTypes.GLOW, this.getX(), this.getY() + 0.2, this.getZ(), 1, 0.4, 0.05, 0.4, 0.01); // ready
            }
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("GlowPause", pause);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            pause = in.getIntOr("GlowPause", 0);
            this.entityData.set(SPENT, pause > 0);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            // sitting (wings folded, slowly opening) on the ground, gliding in the air
            controllers.add(new AnimationController<Moth>("move", 6, test -> test.setAndContinue(
                    test.animatable().onGround() ? RawAnimation.begin().thenLoop("misc.idle") : RawAnimation.begin().thenLoop("move.fly"))));
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.AMETHYST_BLOCK_RESONATE;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.AMETHYST_BLOCK_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.AMETHYST_BLOCK_BREAK;
        }

        /** Lands now and then and folds its wings for 5 to 10 s. */
        private class RestGoal extends Goal {
            RestGoal() {
                this.setFlags(EnumSet.of(Flag.MOVE));
            }

            @Override
            public boolean canUse() {
                return !Moth.this.isBaby() && Moth.this.random.nextInt(400) == 0;
            }

            @Override
            public void start() {
                rest = 100 + Moth.this.random.nextInt(100);
                Moth.this.getNavigation().stop();
            }

            @Override
            public boolean canContinueToUse() {
                return rest > 0;
            }

            @Override
            public void tick() {
                rest--;
            }

            @Override
            public void stop() {
                rest = 0;
            }
        }

        /** At night: finds a block that gives light 10 or more within 16 blocks and circles it. */
        private class LightGoal extends Goal {
            private BlockPos light;
            private double angle;
            private int nextScan; // tick count; the scan below is heavy, and on Phobos most scans find nothing

            LightGoal() {
                this.setFlags(EnumSet.of(Flag.MOVE));
            }

            private boolean night() {
                return Moth.this.level().getSkyDarken() >= 4;
            }

            private boolean lit(BlockPos pos) {
                return Moth.this.level().getBlockState(pos).getLightEmission() >= 10;
            }

            @Override
            public boolean canUse() {
                if (!night() || Moth.this.isBaby() || Moth.this.tickCount < nextScan) return false;
                BlockPos here = Moth.this.blockPosition();
                double best = Double.MAX_VALUE;
                light = null;
                // 33 x 17 x 33 blocks, at night only
                for (BlockPos p : BlockPos.betweenClosed(here.offset(-16, -8, -16), here.offset(16, 8, 16))) {
                    double d = p.distSqr(here);
                    if (d < best && lit(p)) {
                        best = d;
                        light = p.immutable();
                    }
                }
                nextScan = Moth.this.tickCount + (light == null ? 300 : 100) + Moth.this.random.nextInt(100);
                return light != null;
            }

            @Override
            public boolean canContinueToUse() {
                return night() && lit(light) && Moth.this.distanceToSqr(Vec3.atCenterOf(light)) < 24 * 24;
            }

            @Override
            public void tick() {
                angle += 0.03; // slow enough for the moth to keep up, else it ends up hovering over the light
                Vec3 c = Vec3.atCenterOf(light);
                Moth.this.getMoveControl().setWantedPosition(c.x + 2.5 * Math.cos(angle), c.y + 1 + 0.5 * Math.sin(angle * 0.5),
                        c.z + 2.5 * Math.sin(angle), 0.6);
            }
        }
    }
}
