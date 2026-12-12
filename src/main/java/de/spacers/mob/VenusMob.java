package de.spacers.mob;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.constant.DefaultAnimations;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.world.VenusVolcanoes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.Prediction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

/**
 * The life of Venus, first part (Teil 13o, docs/planeten/venus-kreaturen.md): the peaceful cloud jelly in the cloud deck
 * ({@link #tickJellies}: the deck lies above the build height, Vanilla's spawner never gets there), the glow ray over the
 * lava plains, the lava slinger in the lava and the crevice lurker of the tesserae. Venus has no night (fixed dusk), so the
 * enemies spawn by their ground alone ({@link #spawn}). All stand the heat and need no air (tag
 * {@code can_breathe_under_water}).
 */
public final class VenusMob {
    private VenusMob() {}

    /** At most this many of one kind within {@link #CROWD_RANGE} blocks: without night the monster cap alone fills the plains. */
    static final int CROWD = 2, CROWD_RANGE = 64;

    /** Spawn rule of the ground enemies: solid ground below, Vanilla's mob rules, not crowded; no light limit (fixed dusk). */
    public static <T extends Mob> boolean spawn(EntityType<T> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos,
            RandomSource random) {
        if (EntitySpawnReason.isSpawner(reason)) return true;
        return level.getBlockState(pos.below()).isSolid() && !crowded(type, level, pos) && Mob.checkMobSpawnRules(type, level, reason, pos, random);
    }

    /** Spawn rule of the lava slinger: in lava, not crowded. */
    public static <T extends Mob> boolean lavaSpawn(EntityType<T> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos,
            RandomSource random) {
        return EntitySpawnReason.isSpawner(reason) || level.getFluidState(pos).is(FluidTags.LAVA) && !crowded(type, level, pos);
    }

    private static boolean crowded(EntityType<?> type, ServerLevelAccessor level, BlockPos pos) {
        return level.getEntitiesOfClass(Mob.class, new AABB(pos).inflate(CROWD_RANGE), m -> m.getType() == type).size() >= CROWD;
    }

    /** Pushes {@code target} away from {@code from}, as hard as its knockback resistance lets it. */
    private static void shove(Entity from, LivingEntity target, double side, double up) {
        Vec3 away = target.position().subtract(from.position()).multiply(1, 0, 1);
        away = away.lengthSqr() < 1e-4 ? Vec3.ZERO : away.normalize();
        double hold = 1 - target.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE);
        target.setDeltaMovement(away.x * side * hold, up * hold, away.z * side * hold);
        target.syncVelocity = true;
    }

    // --- cloud jelly ---

    /** The cloud deck (client/VenusSkyFx draws the fog of it), with a margin the jellies keep from its faces. */
    static final double DECK_BOTTOM = 400, DECK_TOP = 750, MARGIN = 20;
    static final int JELLIES_NEAR = 4;
    /** Jellies of a cloud station (world/CloudStation) keep within this many blocks of their home, and 6 of its height. */
    public static final int STATION_RANGE = 20, STATION_BAND = 6;

    /**
     * Every 5 s: around each player in the cloud deck, tops the jellies within 64 blocks up to {@link #JELLIES_NEAR}, one at a
     * time, 18 to 32 blocks away (just out of sight in the fog) in free air.
     */
    public static void tickJellies(LevelTickEvent.Post e) {
        if (!(e.getLevel() instanceof ServerLevel level) || level.dimension() != VenusVolcanoes.VENUS || level.getGameTime() % 100 != 0) return;
        RandomSource r = level.getRandom();
        for (ServerPlayer player : level.players()) {
            if (player.isSpectator() || player.getY() < DECK_BOTTOM || player.getY() > DECK_TOP) continue;
            if (level.getEntitiesOfClass(Jelly.class, player.getBoundingBox().inflate(64)).size() >= JELLIES_NEAR) continue;
            double a = r.nextDouble() * Math.PI * 2, d = 18 + r.nextDouble() * 14; // just beyond the 16 blocks of sight in the deck
            double y = Mth.clamp(player.getY() + r.nextDouble() * 20 - 10, DECK_BOTTOM + MARGIN, DECK_TOP - MARGIN);
            BlockPos at = BlockPos.containing(player.getX() + d * Math.cos(a), y, player.getZ() + d * Math.sin(a));
            // the deck lies above the build height, where isLoaded(pos) is always false: ask for the chunk
            if (!level.getChunkSource().hasChunk(at.getX() >> 4, at.getZ() >> 4) || !level.getBlockState(at).isAir()) continue;
            Jelly jelly = Content.CLOUD_JELLY.get().create(level, EntitySpawnReason.NATURAL);
            if (jelly == null) continue;
            jelly.snapTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5, r.nextFloat() * 360, 0);
            level.addFreshEntity(jelly);
        }
    }

    /**
     * Cloud jelly: drifts through the cloud deck, pulsing, and keeps inside it. With an empty bottle it gives sulphuric
     * acid, then needs {@link #PAUSE} ticks (acid dripping from it shows it is ready again). On a lead it follows down and
     * glows like a lantern (glow mask only: Minecraft has no moving light). Lightning lights it up (client/VenusSkyFx).
     */
    public static class Jelly extends PathfinderMob implements GeoEntity {
        static final int PAUSE = 6000;
        private static final EntityDataAccessor<Boolean> SPENT = SynchedEntityData.defineId(Jelly.class, EntityDataSerializers.BOOLEAN);
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private int pause;

        public Jelly(EntityType<? extends Jelly> type, Level level) {
            super(type, level);
            this.moveControl = new FlyingMoveControl(this, 10, true);
            this.setNoGravity(true);
        }

        public static AttributeSupplier.Builder attributes() {
            return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 16).add(Attributes.MOVEMENT_SPEED, 0.1).add(Attributes.FLYING_SPEED, 0.15);
        }

        @Override
        protected void registerGoals() {
            this.goalSelector.addGoal(1, new PanicGoal(this, 1.6));
            this.goalSelector.addGoal(6, new WaterAvoidingRandomFlyingGoal(this, 0.6));
            this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8));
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

        public boolean isSpent() {
            return this.entityData.get(SPENT);
        }

        @Override
        public boolean removeWhenFarAway(double distance) {
            return !this.isLeashed(); // the spawner keeps the deck stocked; a jelly on a lead stays
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (!stack.is(Items.GLASS_BOTTLE)) return super.mobInteract(player, hand);
            if (this.isSpent()) return InteractionResult.FAIL;
            if (this.level() instanceof ServerLevel level) {
                stack.consume(1, player);
                player.getInventory().placeItemBackInInventory(new ItemStack(Content.SULFURIC_ACID.get()), Prediction.SERVER_ONLY);
                pause = PAUSE;
                this.entityData.set(SPENT, true);
                level.playSound(null, this.blockPosition(), SoundEvents.BOTTLE_FILL, SoundSource.NEUTRAL, 1, 0.8f);
                level.sendParticles(ParticleTypes.FALLING_HONEY, this.getX(), this.getY() + 0.5, this.getZ(), 10, 0.5, 0.2, 0.5, 0);
            }
            return InteractionResult.SUCCESS;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (pause > 0 && --pause == 0) this.entityData.set(SPENT, false);
            if (this.isLeashed()) return; // follows its lead out of the deck
            if (this.hasHome()) { // a station jelly: keep near the station's height
                double home = this.getHomePosition().getY();
                if (this.getY() < home - STATION_BAND) this.setDeltaMovement(this.getDeltaMovement().add(0, 0.01, 0));
                else if (this.getY() > home + STATION_BAND) this.setDeltaMovement(this.getDeltaMovement().add(0, -0.01, 0));
                return;
            }
            // keep inside the cloud deck; drift down slowly when outside it (also when it was led out and let go)
            if (this.getY() < DECK_BOTTOM + MARGIN) this.setDeltaMovement(this.getDeltaMovement().add(0, 0.01, 0));
            else if (this.getY() > DECK_TOP - MARGIN) this.setDeltaMovement(this.getDeltaMovement().add(0, -0.01, 0));
        }

        @Override
        public void tick() {
            super.tick();
            if (!this.level().isClientSide()) return;
            // ready: drops of acid hang from the rim
            if (!isSpent() && this.random.nextInt(8) == 0) {
                this.level().addParticle(ParticleTypes.DRIPPING_HONEY, this.getRandomX(0.6), this.getY() + 0.8, this.getRandomZ(0.6), 0, 0, 0);
            }
        }

        /** Client, from client/VenusSkyFx: a lightning flash lights the jelly up. */
        public void flash(float strength) {
            for (int i = 0; i < 2 + (int) (10 * strength); i++) {
                this.level().addParticle(ParticleTypes.ELECTRIC_SPARK, this.getRandomX(0.7), this.getY() + 0.3 + this.random.nextDouble() * 1.4,
                        this.getRandomZ(0.7), 0, 0.02, 0);
            }
            this.level().addParticle(ParticleTypes.GLOW, this.getX(), this.getY() + 1.2, this.getZ(), 0, 0.02, 0);
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("AcidPause", pause);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            pause = in.getIntOr("AcidPause", 0);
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
        protected SoundEvent getAmbientSound() {
            return SoundEvents.AMETHYST_BLOCK_RESONATE;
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

    // --- glow ray ---

    /**
     * Glow ray: glides 2 to 5 blocks over the lava plains in the thick air. With prey it circles it 4 blocks up, then dives
     * on it (4 damage, thrown back, 2 s fire) and climbs away to circle again.
     */
    public static class Ray extends DungeonMob {
        static final int MIN_HEIGHT = 2, MAX_HEIGHT = 5;
        static final double STOOP = 0.7;
        private static final EntityDataAccessor<Boolean> DIVING = SynchedEntityData.defineId(Ray.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), FLY = RawAnimation.begin().thenLoop("move.walk"),
                DIVE = RawAnimation.begin().thenLoop("dive");
        private double angle;
        /** Ticks left of circling (> 0), diving (0 with DIVING) or climbing away (< 0). */
        private int phase = 80;

        public Ray(EntityType<? extends Ray> type, Level level) {
            super(type, level, 8);
            this.moveControl = new FlyingMoveControl(this, 10, true);
            this.setNoGravity(true);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 20).add(Attributes.ATTACK_DAMAGE, 4)
                    .add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.FLYING_SPEED, 0.35).add(Attributes.FOLLOW_RANGE, 24);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(6, new WaterAvoidingRandomFlyingGoal(this, 0.7) {
                @Override
                public boolean canUse() {
                    return Ray.this.getTarget() == null && super.canUse();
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
                // glide 2 to 5 blocks above the ground
                int gap = 0;
                BlockPos pos = this.blockPosition();
                while (gap <= MAX_HEIGHT && !level.getBlockState(pos.below(gap)).isSolid() && level.getFluidState(pos.below(gap)).isEmpty()) gap++;
                if (gap < MIN_HEIGHT) this.setDeltaMovement(this.getDeltaMovement().add(0, 0.03, 0));
                else if (gap > MAX_HEIGHT) this.setDeltaMovement(this.getDeltaMovement().add(0, -0.02, 0));
                return;
            }
            this.getNavigation().stop();
            if (isDiving()) {
                // a stoop, not the lazy gliding of the move control
                this.setDeltaMovement(target.position().add(0, target.getBbHeight() * 0.5, 0).subtract(this.position()).normalize().scale(STOOP));
                if (this.getBoundingBox().inflate(0.4).intersects(target.getBoundingBox())) {
                    this.swingForAttack(InteractionHand.MAIN_HAND);
                    if (this.doHurtTarget(level, target)) {
                        shove(this, target, 0.9, 0.35);
                        target.igniteForSeconds(2);
                    }
                    climb();
                } else if (++phase > 30) {
                    climb(); // missed
                }
            } else if (phase < 0) {
                phase++;
                this.getMoveControl().setWantedPosition(this.getX() + Math.cos(angle) * 4, target.getY() + 6, this.getZ() + Math.sin(angle) * 4, 1.4);
                if (phase == 0) phase = 60 + this.random.nextInt(40);
            } else {
                angle += 0.06;
                this.getMoveControl().setWantedPosition(target.getX() + 6 * Math.cos(angle), target.getY() + 4, target.getZ() + 6 * Math.sin(angle), 1.2);
                this.getLookControl().setLookAt(target, 30, 30);
                if (--phase <= 0 && this.hasLineOfSight(target)) {
                    this.entityData.set(DIVING, true);
                    phase = 0;
                    this.playSound(SoundEvents.PHANTOM_SWOOP, 1.2f, 0.7f);
                }
            }
        }

        private void climb() {
            this.entityData.set(DIVING, false);
            angle = Math.atan2(this.getZ() - (this.getTarget() == null ? this.getZ() : this.getTarget().getZ()),
                    this.getX() - (this.getTarget() == null ? this.getX() : this.getTarget().getX()));
            phase = -30;
        }

        @Override
        public void tick() {
            super.tick();
            // embers trail from the glowing seams of the wings
            if (this.level().isClientSide() && this.random.nextInt(isDiving() ? 1 : 6) == 0) {
                float yaw = this.yBodyRot * Mth.DEG_TO_RAD;
                double side = (this.random.nextBoolean() ? 1 : -1) * 0.9;
                this.level().addParticle(ParticleTypes.SMALL_FLAME, this.getX() + Math.cos(yaw) * side, this.getY() + 0.2, this.getZ() + Math.sin(yaw) * side, 0, 0, 0);
            }
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<Ray>("main", 5, test -> test.setAndContinue(
                    test.animatable().isDiving() ? DIVE : test.isMoving() ? FLY : IDLE)));
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.PHANTOM_FLAP;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.PHANTOM_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.PHANTOM_DEATH;
        }
    }

    // --- lava slinger ---

    /**
     * Lava slinger: lies in the lava, only eyes and back above it. Shoots its tongue at prey up to {@link #REACH} blocks
     * away, holds on and pulls it in (weaker against a sprinting player) and bites when it arrives. Lets go after 3 s, when
     * hurt, or when the prey gets out of reach. Comes down the flanks with the lava of eruptions (world/VenusVolcanoes).
     */
    public static class Slinger extends DungeonMob {
        static final double REACH = 10, PULL = 0.3, PULL_SPRINTING = 0.12;
        static final int AIM = 12, HOLD = 60, COOLDOWN = 80;
        private static final EntityDataAccessor<Integer> HELD = SynchedEntityData.defineId(Slinger.class, EntityDataSerializers.INT);
        private int aim, held, cooldown = 40;

        /** Spawns in lava: Vanilla's check forbids any liquid in the box (the strider overrides it the same way). */
        @Override
        public boolean checkSpawnObstruction(LevelReader level) {
            return level.isUnobstructed(this);
        }

        public Slinger(EntityType<? extends Slinger> type, Level level) {
            super(type, level, 10);
            this.setPathfindingMalus(PathType.LAVA, 0);
            this.setPathfindingMalus(PathType.FIRE, 0);
            this.setPathfindingMalus(PathType.FIRE_IN_NEIGHBOR, 0);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 30).add(Attributes.ATTACK_DAMAGE, 3).add(Attributes.ARMOR, 4)
                    .add(Attributes.MOVEMENT_SPEED, 0.15).add(Attributes.KNOCKBACK_RESISTANCE, 0.8).add(Attributes.FOLLOW_RANGE, 16);
        }

        /** World/VenusVolcanoes: a slinger rides the lava where it spills over a crater rim. */
        public static void comeWithLava(ServerLevel level, BlockPos at) {
            Slinger slinger = Content.LAVA_SLINGER.get().create(level, EntitySpawnReason.EVENT);
            if (slinger == null) return;
            slinger.snapTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5, level.getRandom().nextFloat() * 360, 0);
            level.addFreshEntity(slinger);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.6) {
                @Override
                public boolean canUse() {
                    return !Slinger.this.isInLava() && super.canUse(); // in the lava it lurks
                }
            });
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(HELD, -1);
        }

        /** Client renderer: the entity on the tongue, or null. */
        public Entity held() {
            int id = this.entityData.get(HELD);
            return id < 0 ? null : this.level().getEntity(id);
        }

        @Override
        public boolean canStandOnFluid(net.minecraft.world.level.material.FluidState fluid) {
            return false;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (cooldown > 0) cooldown--;
            if (held() instanceof LivingEntity prey) {
                pull(level, prey);
                return;
            }
            LivingEntity target = this.getTarget();
            if (target == null || !target.isAlive() || cooldown > 0) {
                aim = 0;
                return;
            }
            this.getLookControl().setLookAt(target, 60, 60);
            double dist = this.distanceTo(target);
            if (aim > 0) {
                if (++aim >= AIM) {
                    aim = 0;
                    if (dist <= REACH + 1 && this.hasLineOfSight(target)) grab(target);
                    else cooldown = 20;
                }
            } else if (dist <= REACH && this.hasLineOfSight(target)) {
                aim = 1;
                this.swingForAttack(InteractionHand.MAIN_HAND); // rears back, then the tongue lashes out
                this.playSound(SoundEvents.FROG_TONGUE, 1.5f, 0.6f);
            }
        }

        private void grab(LivingEntity prey) {
            this.entityData.set(HELD, prey.getId());
            held = 0;
            this.playSound(SoundEvents.SLIME_ATTACK, 1.2f, 0.5f);
        }

        private void pull(ServerLevel level, LivingEntity prey) {
            this.getLookControl().setLookAt(prey, 90, 90);
            Vec3 d = this.position().subtract(prey.position());
            double dist = d.length();
            if (!prey.isAlive() || dist > REACH + 3 || ++held > HOLD) {
                release();
                return;
            }
            if (dist < 1.8) {
                this.swingForAttack(InteractionHand.MAIN_HAND);
                this.doHurtTarget(level, prey);
                release();
                return;
            }
            double pull = prey.isSprinting() ? PULL_SPRINTING : PULL;
            Vec3 v = d.normalize().scale(pull);
            prey.setDeltaMovement(v.x, Math.max(v.y, prey.onGround() ? 0.12 : prey.getDeltaMovement().y), v.z);
            prey.syncVelocity = true;
        }

        private void release() {
            this.entityData.set(HELD, -1);
            cooldown = COOLDOWN;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean hurt = super.hurtServer(level, source, amount);
            if (hurt && held() != null) release(); // hit: it lets go
            return hurt;
        }

        @Override
        public void tick() {
            super.tick();
            if (this.isInLava()) {
                // float so that eyes and back stand out of the lava, bob a little
                double depth = this.getFluidHeight(FluidTags.LAVA);
                Vec3 v = this.getDeltaMovement();
                this.setDeltaMovement(v.x, depth > 0.55 ? Math.min(v.y + 0.06, 0.08) : v.y * 0.5, v.z);
            }
            if (this.level().isClientSide() && this.isInLava() && this.random.nextInt(15) == 0) {
                this.level().addParticle(ParticleTypes.LAVA, this.getRandomX(0.5), this.getY() + 0.6, this.getRandomZ(0.5), 0, 0, 0);
            }
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.FROG_AMBIENT;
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

    // --- crevice lurker ---

    /**
     * Crevice lurker: lies hidden as a basalt plate in the grooves of the tesserae (snapped to the block grid, only the
     * seams glow). A player stepping onto it is seized: cannot move or jump for {@link #HOLD} ticks, bitten every second.
     * Lets go when hurt; afterwards it hunts on foot and hides again when it has had no prey for 10 s.
     */
    public static class Lurker extends DungeonMob {
        static final int HOLD = 60, REHIDE = 200;
        private static final EntityDataAccessor<Boolean> HIDDEN = SynchedEntityData.defineId(Lurker.class, EntityDataSerializers.BOOLEAN);
        private static final Identifier GRIP = Identifier.fromNamespaceAndPath(SpaceRS.MODID, "crevice_lurker_grip");
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), WALK = RawAnimation.begin().thenLoop("move.walk"),
                HIDE = RawAnimation.begin().thenLoop("hidden");
        private LivingEntity held;
        private int holding, idle;

        public Lurker(EntityType<? extends Lurker> type, Level level) {
            super(type, level, 9);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 28).add(Attributes.ATTACK_DAMAGE, 5).add(Attributes.ARMOR, 6)
                    .add(Attributes.MOVEMENT_SPEED, 0.22).add(Attributes.KNOCKBACK_RESISTANCE, 0.6).add(Attributes.FOLLOW_RANGE, 16);
        }

        @Override
        protected void registerGoals() {
            this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.1, false) {
                @Override
                public boolean canUse() {
                    return !isHidden() && super.canUse();
                }
            });
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.6) {
                @Override
                public boolean canUse() {
                    return !isHidden() && super.canUse();
                }
            });
            this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8) {
                @Override
                public boolean canUse() {
                    return !isHidden() && super.canUse();
                }
            });
            // no target goals while hidden: it waits to be stepped on (HurtByTarget still wakes it)
            this.targetSelector.addGoal(1, new net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal(this));
            this.targetSelector.addGoal(2, new net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>(this, Player.class, true) {
                @Override
                public boolean canUse() {
                    return !isHidden() && super.canUse();
                }
            });
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(HIDDEN, true);
        }

        public boolean isHidden() {
            return this.entityData.get(HIDDEN);
        }

        private void setHidden(boolean hidden) {
            this.entityData.set(HIDDEN, hidden);
            this.refreshDimensions();
            if (hidden) snap();
        }

        /** Hidden it lies square on the block grid, like the rock around it. */
        private void snap() {
            this.getNavigation().stop();
            this.snapTo(Math.floor(this.getX()) + 0.5, this.getY(), Math.floor(this.getZ()) + 0.5, 0, 0);
            this.setYBodyRot(0);
            this.setYHeadRot(0);
        }

        @Override
        public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, EntitySpawnReason reason, SpawnGroupData data) {
            SpawnGroupData out = super.finalizeSpawn(level, difficulty, reason, data);
            snap();
            return out;
        }

        @Override
        public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
            super.onSyncedDataUpdated(key);
            if (HIDDEN.equals(key)) this.refreshDimensions();
        }

        @Override
        protected EntityDimensions getDefaultDimensions(Pose pose) {
            EntityDimensions d = super.getDefaultDimensions(pose);
            return isHidden() ? d.scale(1, 0.45f) : d;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (held != null) {
                grip(level);
                return;
            }
            if (isHidden()) {
                this.setYBodyRot(0);
                this.setYHeadRot(0);
                for (Player p : level.getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(0, 0.6, 0),
                        p -> !p.isCreative() && !p.isSpectator())) {
                    seize(level, p);
                    return;
                }
                return;
            }
            LivingEntity target = this.getTarget();
            idle = target != null && target.isAlive() ? 0 : idle + 1;
            if (idle > REHIDE && this.onGround()) setHidden(true);
        }

        private void seize(ServerLevel level, LivingEntity prey) {
            setHidden(false);
            held = prey;
            holding = 0;
            this.setTarget(prey);
            prey.getAttribute(Attributes.MOVEMENT_SPEED).addOrUpdateTransientModifier(new AttributeModifier(GRIP, -1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
            prey.getAttribute(Attributes.JUMP_STRENGTH).addOrUpdateTransientModifier(new AttributeModifier(GRIP, -1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
            prey.setDeltaMovement(0, Math.min(0, prey.getDeltaMovement().y), 0);
            prey.syncVelocity = true;
            this.playSound(SoundEvents.STONE_BREAK, 1.2f, 0.5f);
            level.sendParticles(ParticleTypes.LAVA, this.getX(), this.getY() + 0.4, this.getZ(), 6, 0.4, 0.1, 0.4, 0);
        }

        private void grip(ServerLevel level) {
            this.getLookControl().setLookAt(held, 90, 90);
            if (!held.isAlive() || ++holding > HOLD || this.distanceTo(held) > 3) {
                letGo();
                return;
            }
            if (holding % 20 == 1) {
                this.swingForAttack(InteractionHand.MAIN_HAND);
                this.doHurtTarget(level, held);
            }
        }

        private void letGo() {
            if (held == null) return;
            var speed = held.getAttribute(Attributes.MOVEMENT_SPEED);
            var jump = held.getAttribute(Attributes.JUMP_STRENGTH);
            if (speed != null) speed.removeModifier(GRIP);
            if (jump != null) jump.removeModifier(GRIP);
            held = null;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (source.is(DamageTypes.IN_WALL)) return false;
            boolean hurt = super.hurtServer(level, source, amount);
            if (hurt) {
                letGo();
                if (isHidden()) setHidden(false);
                idle = 0;
            }
            return hurt;
        }

        @Override
        public void remove(RemovalReason reason) {
            letGo(); // never leave a player stuck (died, unloaded)
            super.remove(reason);
        }

        @Override
        public boolean isPushable() {
            return !isHidden() && super.isPushable();
        }

        @Override
        public void tick() {
            super.tick();
            if (!this.level().isClientSide()) return;
            if (isHidden()) {
                if (this.random.nextInt(40) == 0) this.level().addParticle(ParticleTypes.SMOKE, this.getRandomX(0.5), this.getY() + 0.1, this.getRandomZ(0.5), 0, 0.01, 0);
            } else if (this.walkAnimation.isMoving() && this.random.nextInt(4) == 0) {
                this.spawnSprintParticle();
            }
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putBoolean("Hidden", isHidden());
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.entityData.set(HIDDEN, in.getBooleanOr("Hidden", true));
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<>("main", 6, test -> test.setAndContinue(isHidden() ? HIDE : test.isMoving() ? WALK : IDLE)));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.STONE_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.STONE_BREAK;
        }
    }

    // --- acid runner ---

    /**
     * Acid runner: lives at the acid geysers (spawned with them, world/AcidGeyserFeature) and stands the acid. Its bite
     * does little harm but eats {@link #CORRODE} durability off one armour piece. Hurt below half its life, it runs to the
     * nearest vent within {@link #VENT_RANGE} blocks and heals there.
     */
    public static class Runner extends DungeonMob {
        static final int CORRODE = 10, VENT_RANGE = 16;
        private static final net.minecraft.core.particles.DustParticleOptions ACID_DROPS = new net.minecraft.core.particles.DustParticleOptions(0xC8F05A, 1.0f);

        public Runner(EntityType<? extends Runner> type, Level level) {
            super(type, level, 6);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 18).add(Attributes.ATTACK_DAMAGE, 2)
                    .add(Attributes.MOVEMENT_SPEED, 0.32).add(Attributes.FOLLOW_RANGE, 20).add(Attributes.STEP_HEIGHT, 1.1);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(1, new VentGoal());
            this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2, false));
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.7));
        }

        @Override
        public boolean doHurtTarget(ServerLevel level, Entity target) {
            if (!super.doHurtTarget(level, target)) return false;
            if (target instanceof LivingEntity living) {
                java.util.List<net.minecraft.world.entity.EquipmentSlot> worn = new java.util.ArrayList<>();
                for (var slot : net.minecraft.world.entity.EquipmentSlot.VALUES) {
                    if (slot.isArmor() && living.getItemBySlot(slot).isDamageableItem()) worn.add(slot);
                }
                if (!worn.isEmpty()) {
                    var slot = worn.get(this.random.nextInt(worn.size()));
                    living.getItemBySlot(slot).hurtAndBreak(CORRODE, living, slot);
                }
                level.sendParticles(ACID_DROPS, living.getX(), living.getY() + living.getBbHeight() * 0.5, living.getZ(), 12, 0.3, 0.4, 0.3, 0);
                this.playSound(SoundEvents.GENERIC_EXTINGUISH_FIRE, 0.8f, 1.6f);
            }
            return true;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            return !source.is(de.spacers.world.AcidVentBlock.ACID) && super.hurtServer(level, source, amount);
        }

        @Override
        public void tick() {
            super.tick();
            if (!this.level().isClientSide()) return;
            if (this.random.nextInt(12) == 0) this.level().addParticle(ACID_DROPS, this.getRandomX(0.4), this.getY() + 0.8, this.getRandomZ(0.4), 0, 0, 0);
            if (this.walkAnimation.isMoving() && this.random.nextInt(5) == 0) this.spawnSprintParticle();
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.SPIDER_AMBIENT;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.SPIDER_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.SPIDER_DEATH;
        }

        /** Runs to the nearest acid vent when below half its life and heals 1 a second on it until whole again. */
        private class VentGoal extends net.minecraft.world.entity.ai.goal.Goal {
            private BlockPos vent;
            private int ticks;

            VentGoal() {
                this.setFlags(java.util.EnumSet.of(Flag.MOVE));
            }

            @Override
            public boolean canUse() {
                // below half its life; the scan is not free: look about twice a second
                if (Runner.this.getHealth() >= Runner.this.getMaxHealth() / 2 || Runner.this.random.nextInt(10) != 0) return false;
                vent = null;
                BlockPos here = Runner.this.blockPosition();
                double best = Double.MAX_VALUE;
                for (BlockPos p : BlockPos.betweenClosed(here.offset(-VENT_RANGE, -6, -VENT_RANGE), here.offset(VENT_RANGE, 6, VENT_RANGE))) {
                    if (Runner.this.level().getBlockState(p).is(Content.ACID_VENT.get()) && p.distSqr(here) < best) {
                        best = p.distSqr(here);
                        vent = p.immutable();
                    }
                }
                return vent != null;
            }

            @Override
            public void start() {
                ticks = 0;
                Runner.this.getNavigation().moveTo(vent.getX() + 0.5, vent.getY() + 1, vent.getZ() + 0.5, 1.4);
            }

            @Override
            public boolean canContinueToUse() {
                return ticks < 600 && Runner.this.getHealth() < Runner.this.getMaxHealth() && Runner.this.level().getBlockState(vent).is(Content.ACID_VENT.get());
            }

            @Override
            public void tick() {
                ticks++;
                if (Runner.this.distanceToSqr(Vec3.atCenterOf(vent.above())) > 1.5 * 1.5) {
                    if (ticks % 20 == 0) Runner.this.getNavigation().moveTo(vent.getX() + 0.5, vent.getY() + 1, vent.getZ() + 0.5, 1.4);
                    return;
                }
                Runner.this.getNavigation().stop();
                if (ticks % 20 == 0) Runner.this.heal(1);
            }
        }
    }

    // --- rift brood ---

    static final ResourceKey<net.minecraft.world.level.biome.Biome> DOMES = ResourceKey.create(net.minecraft.core.registries.Registries.BIOME,
            Identifier.fromNamespaceAndPath(SpaceRS.MODID, "venus_domes"));
    static final int SWARM_MIN = 8, SWARM_MAX = 12, SWARM_RANGE = 24;

    /**
     * Every 2 s, one chance in four for each player standing on a pancake dome with no brood within {@link #SWARM_RANGE}
     * blocks: a swarm of 8 to 12 crawls out of the cracks around them, 3 to 7 blocks away.
     */
    static final int SWARM_COOLDOWN = 1800; // 90 s per player
    private static final java.util.Map<java.util.UUID, Long> LAST_SWARM = new java.util.HashMap<>();

    public static void tickBrood(LevelTickEvent.Post e) {
        if (!(e.getLevel() instanceof ServerLevel level) || level.dimension() != VenusVolcanoes.VENUS || level.getGameTime() % 40 != 0) return;
        RandomSource r = level.getRandom();
        long now = level.getGameTime();
        LAST_SWARM.values().removeIf(t -> now - t >= SWARM_COOLDOWN); // also drops players who logged out
        for (ServerPlayer player : level.players()) {
            if (LAST_SWARM.containsKey(player.getUUID())) continue;
            if (player.isSpectator() || player.isCreative() || !player.onGround() || r.nextInt(4) != 0) continue;
            if (!level.getBiome(player.blockPosition()).is(DOMES)) continue;
            if (!level.getEntitiesOfClass(Brood.class, player.getBoundingBox().inflate(SWARM_RANGE)).isEmpty()) continue;
            for (int i = SWARM_MIN + r.nextInt(SWARM_MAX - SWARM_MIN + 1); i > 0; i--) {
                double a = r.nextDouble() * Math.PI * 2, d = 3 + r.nextDouble() * 4;
                int x = Mth.floor(player.getX() + d * Math.cos(a)), z = Mth.floor(player.getZ() + d * Math.sin(a));
                BlockPos at = ground(level, new BlockPos(x, player.getBlockY(), z));
                if (at == null) continue; // a cliff below or a wall above
                Brood brood = Content.RIFT_BROOD.get().create(level, EntitySpawnReason.EVENT);
                if (brood == null) continue;
                brood.snapTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5, r.nextFloat() * 360, 0);
                brood.setTarget(player);
                level.addFreshEntity(brood);
                level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(ParticleTypes.BLOCK, level.getBlockState(at.below())),
                        at.getX() + 0.5, at.getY() + 0.1, at.getZ() + 0.5, 8, 0.2, 0.05, 0.2, 0.05);
            }
            LAST_SWARM.put(player.getUUID(), now);
            level.playSound(null, player.blockPosition(), SoundEvents.SILVERFISH_AMBIENT, SoundSource.HOSTILE, 1.5f, 0.7f);
        }
    }

    /** Free ground within 4 blocks up or down of {@code near} (the heightmaps of the Venus chunks are no help here), or null. */
    private static BlockPos ground(ServerLevel level, BlockPos near) {
        for (int dy = 4; dy >= -4; dy--) {
            BlockPos p = near.above(dy);
            if (level.getBlockState(p.below()).isSolid() && level.getBlockState(p).isAir() && level.getBlockState(p.above()).isAir()) return p;
        }
        return null;
    }

    /**
     * Rift brood: a small crawler of the domes, harmless alone, dangerous as a swarm ({@link #tickBrood}). Fragile: a
     * player's hit counts four times, so the sweep of a sword (1 damage) clears all it touches.
     */
    public static class Brood extends DungeonMob {
        public Brood(EntityType<? extends Brood> type, Level level) {
            super(type, level, 1);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 4).add(Attributes.ATTACK_DAMAGE, 1)
                    .add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.FOLLOW_RANGE, 24);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2, false));
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            return super.hurtServer(level, source, source.is(DamageTypes.PLAYER_ATTACK) ? amount * 4 : amount);
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && this.walkAnimation.isMoving() && this.random.nextInt(6) == 0) this.spawnSprintParticle();
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.SILVERFISH_AMBIENT;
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

    // --- frost eater ---

    /**
     * Frost eater: the graphite eater's kin on Maxwell Montes (MercuryMob.Eater: grows armour with each meal, fights when
     * hurt or when a player mines its ore nearby). Eats metal frost and tellurium ore, leaving Venus basalt; drops a
     * tellurium for each meal. Its mirror plates turn every projectile back: only melee hurts it.
     */
    public static class FrostEater extends MercuryMob.Eater {
        public FrostEater(EntityType<? extends FrostEater> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return MercuryMob.Eater.attributes().add(Attributes.MAX_HEALTH, 24).add(Attributes.MOVEMENT_SPEED, 0.2);
        }

        @Override
        protected boolean eats(net.minecraft.world.level.block.state.BlockState state) {
            return state.is(Content.METAL_FROST.get()) || state.is(Content.TELLURIUM_ORE.get());
        }

        @Override
        protected net.minecraft.world.level.block.state.BlockState leftover() {
            return Content.VENUS_BASALT.get().defaultBlockState();
        }

        @Override
        protected ItemStack meal(int eaten) {
            return new ItemStack(Content.TELLURIUM.get(), eaten);
        }

        @Override
        public net.minecraft.world.entity.projectile.ProjectileDeflection deflection(net.minecraft.world.entity.projectile.Projectile projectile) {
            this.playSound(SoundEvents.SHIELD_BLOCK.value(), 1, 1.4f);
            return net.minecraft.world.entity.projectile.ProjectileDeflection.REVERSE;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            return !source.is(net.minecraft.tags.DamageTypeTags.IS_PROJECTILE) && super.hurtServer(level, source, amount);
        }

        @Override
        public void tick() {
            super.tick();
            // the plates glint
            if (this.level().isClientSide() && this.random.nextInt(25) == 0) {
                this.level().addParticle(ParticleTypes.END_ROD, this.getRandomX(0.6), this.getY() + this.random.nextDouble() * 0.6, this.getRandomZ(0.6), 0, 0.01, 0);
            }
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(DefaultAnimations.genericWalkIdleController()); // no crystal stages: its crest is fixed
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.CHAIN_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.CHAIN_BREAK;
        }
    }
}

