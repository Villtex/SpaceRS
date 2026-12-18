package de.spacers.mob;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.function.BiPredicate;

import org.jspecify.annotations.Nullable;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.constant.DefaultAnimations;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.life.Air;
import de.spacers.life.SpaceSuitItem;
import de.spacers.life.TankSlots;
import de.spacers.power.BatteryBlockEntity;
import de.spacers.ship.Pose;
import de.spacers.ship.RefineryBurnerBlock;
import de.spacers.ship.Ship;
import de.spacers.ship.ShipyardData;
import de.spacers.world.Jupiter;
import de.spacers.world.JupiterAir;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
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
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import org.joml.Vector3d;

/**
 * The life of Jupiter (docs/planeten/jupiter-kreaturen.md). Teil 13z1: the floater, a giant gas bag you can stand on, the
 * sinklings it feeds on and the cloud hunter that hunts both and the player. Teil 13z2: the deep eater that bites ships,
 * the lightning eel, ice swarmers and the aurora wraith over the poles. Teil 13z3: the gas leech of the refinery
 * (the boss of Teil 13z4 lives in {@link StormLeviathan}). Jupiter has no ground, so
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
            if (level.getDifficulty() == Difficulty.PEACEFUL) continue;
            // 13z3: gas leeches only in the refinery, whatever the time of day
            if (GasLeech.nearRefinery(player, 90) && level.getEntitiesOfClass(GasLeech.class, new AABB(GasLeech.BURNER).inflate(GasLeech.CAP_RANGE)).size() < GasLeech.CAP) GasLeech.spawnOne(level);
            if (y > HUNTER_LOW && y < HUNTER_HIGH && r.nextInt(2) == 0 && near(level, Hunter.class, player, 64) < HUNTERS_NEAR)
                pack(level, Content.CLOUD_HUNTER.get(), around(level, player, 24, 40, HUNTER_LOW + MARGIN, HUNTER_HIGH - MARGIN), 2 + r.nextInt(2));
            // 13z2: deep eaters and lightning eels below, ice swarmers in the ammonia clouds, aurora wraiths over the poles
            if (y > DeepEater.LOW && y < DeepEater.HIGH + MARGIN && r.nextInt(3) == 0 && near(level, DeepEater.class, player, 64) < 2)
                pack(level, Content.DEEP_EATER.get(), around(level, player, 20, 36, DeepEater.LOW, DeepEater.HIGH), 1 + r.nextInt(2));
            if (y > LightningEel.LOW - MARGIN && y < LightningEel.HIGH && r.nextInt(3) == 0 && near(level, LightningEel.class, player, 64) < 3)
                pack(level, Content.LIGHTNING_EEL.get(), around(level, player, 20, 36, LightningEel.LOW, LightningEel.HIGH - MARGIN), 1 + r.nextInt(2));
            if (y > IceSwarmer.LOW && y < IceSwarmer.HIGH && r.nextInt(3) == 0 && near(level, IceSwarmer.class, player, 48) == 0)
                pack(level, Content.ICE_SWARMER.get(), around(level, player, 16, 28, IceSwarmer.LOW + MARGIN, IceSwarmer.HIGH - MARGIN), 6 + r.nextInt(5));
            if (y > AuroraWraith.LOW - MARGIN && JupiterAir.polar(player.getZ()) > 0.5 && r.nextInt(3) == 0 && near(level, AuroraWraith.class, player, 64) < 2)
                pack(level, Content.AURORA_WRAITH.get(), around(level, player, 20, 36, AuroraWraith.LOW, AuroraWraith.HIGH - 5), 1);
        }
    }

    /** n monsters round a spot (null: none), in the dark, by day rarely ({@link DungeonMob#rareByDay}). */
    private static void pack(ServerLevel level, EntityType<? extends Mob> type, BlockPos at, int n) {
        RandomSource r = level.getRandom();
        if (at == null || level.getMaxLocalRawBrightness(at) > 7 && !DungeonMob.rareByDay(type, level, at, r)) return;
        for (int i = 0; i < n; i++) spawn(level, type, at.offset(r.nextInt(5) - 2, r.nextInt(3) - 1, r.nextInt(5) - 2));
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
    public static class Hunter extends Flier {
        static final double STOOP = 0.8, CIRCLE = 12, ABOVE = 4;
        private static final EntityDataAccessor<Boolean> DIVING = SynchedEntityData.defineId(Hunter.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), JET = RawAnimation.begin().thenLoop("move.walk"),
                DIVE = RawAnimation.begin().thenLoop("dive");
        private double angle;
        /** Ticks left of circling (> 0), diving (0 with DIVING) or jetting away (< 0). */
        private int phase = 80;

        public Hunter(EntityType<? extends Hunter> type, Level level) {
            super(type, level, 8, 10);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 24).add(Attributes.ATTACK_DAMAGE, 5)
                    .add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.FLYING_SPEED, 0.4).add(Attributes.FOLLOW_RANGE, 32);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Floater.class, 40, false, false, null));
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
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity target = this.getTarget();
            if (target == null || !target.isAlive()) {
                this.entityData.set(DIVING, false);
                phase = 60;
                keepIn(HUNTER_LOW + MARGIN, HUNTER_HIGH - MARGIN); // the ammonia and brown clouds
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

    // --- shared by the fliers that hunt (13z2) ---

    /**
     * A monster that flies: no gravity, a flying path, wanders while it has no target. {@link #chase} flies at a target and
     * bites once a second with only Vanilla's small push (a fall from a ship is death on Jupiter).
     */
    abstract static class Flier extends DungeonMob {
        private int cooldown;

        Flier(EntityType<? extends Flier> type, Level level, int xp, int turn) {
            super(type, level, xp);
            this.moveControl = new FlyingMoveControl(this, turn, true);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(6, new WaterAvoidingRandomFlyingGoal(this, 0.8) {
                @Override
                public boolean canUse() {
                    return Flier.this.getTarget() == null && super.canUse();
                }
            });
        }

        @Override
        protected PathNavigation createNavigation(Level level) {
            return new FlyingPathNavigation(this, level);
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
            if (cooldown > 0) cooldown--;
        }

        /** Ticks until it may bite again. */
        int cooldown() {
            return cooldown;
        }

        /** A nudge back into its layer. */
        void keepIn(double low, double high) {
            if (this.getY() < low) this.setDeltaMovement(this.getDeltaMovement().add(0, 0.02, 0));
            else if (this.getY() > high) this.setDeltaMovement(this.getDeltaMovement().add(0, -0.02, 0));
        }

        /** Flies at the target's middle and bites when it touches it, at most once every {@code every} ticks; true on a hit. */
        boolean chase(ServerLevel level, LivingEntity target, double speed, int every) {
            this.getNavigation().stop();
            this.getMoveControl().setWantedPosition(target.getX(), target.getY() + target.getBbHeight() * 0.5, target.getZ(), speed);
            this.getLookControl().setLookAt(target, 30, 30);
            if (cooldown > 0 || !this.getBoundingBox().inflate(0.9).intersects(target.getBoundingBox())) return false;
            cooldown = every;
            this.swingForAttack(InteractionHand.MAIN_HAND);
            return this.doHurtTarget(level, target);
        }
    }

    /** A block of a ship a creature clings to: the ship's plot and the block in the shipyard. */
    record Hull(int plot, BlockPos block) {
        /** The ship block nearest to the mob that passes {@code test}, of any ship within {@code range} blocks of its hull; or null. */
        static @Nullable Hull nearest(ServerLevel level, Entity mob, double range, BiPredicate<BlockState, BlockPos> test) {
            Hull best = null;
            double bestD = range * range;
            for (Ship ship : ShipyardData.get(level).all()) {
                Pose pose = ship.pose();
                double reach = Math.sqrt(3) * (ship.reach() + 1) + range;
                if (mob.distanceToSqr(pose.x(), pose.y(), pose.z()) > reach * reach) continue;
                Vec3 yard = ship.toYard(pose, mob.position());
                for (BlockPos p : BlockPos.betweenClosed(ship.min(), ship.max())) {
                    double d = p.distToCenterSqr(yard);
                    if (d < bestD && test.test(level.getBlockState(p), p)) {
                        bestD = d;
                        best = new Hull(ship.plot(), p.immutable());
                    }
                }
            }
            return best;
        }

        @Nullable Ship ship(ServerLevel level) {
            return ShipyardData.get(level).get(plot);
        }

        /** World centre of the block where its ship is now; null once the ship or the block is gone. */
        @Nullable Vec3 at(ServerLevel level) {
            Ship ship = ship(level);
            return ship == null || level.getBlockState(block).isAir() ? null : ship.toWorld(ship.pose(), Vec3.atCenterOf(block));
        }

        /** Flies the mob to the face of the block it looks at; true once it is there. */
        boolean cling(ServerLevel level, Mob mob, double speed) {
            Vec3 c = at(level);
            if (c == null) return false;
            Vec3 out = mob.position().subtract(c);
            Vec3 want = c.add(out.lengthSqr() < 1e-4 ? Vec3.ZERO : out.normalize().scale(1.2));
            mob.getMoveControl().setWantedPosition(want.x, want.y - mob.getBbHeight() * 0.5, want.z, speed);
            mob.getLookControl().setLookAt(c);
            return mob.getBoundingBox().inflate(0.8).contains(c) || mob.position().distanceTo(c) < 2;
        }
    }

    // --- deep eater ---

    /**
     * Deep eater (scavenger): armoured, heat-proof, from the hot depths near the pressure floor. It clings to ships and
     * bites hull blocks out (never blocks with contents: chests, tanks, machines); each bite grows an armour plate (up to
     * {@link #MAX_PLATES}) and heals it. It only fights back. Badly hurt, it dives under the pressure floor, where none can follow.
     */
    public static class DeepEater extends Flier {
        static final double LOW = JupiterAir.FLOOR + 5, HIGH = 200, SHIP_RANGE = 24;
        static final int MAX_PLATES = 3, BITE = 40, MEALS = 16;
        static final float FLEE = 0.35f;
        private static final EntityDataAccessor<Integer> PLATES = SynchedEntityData.defineId(DeepEater.class, EntityDataSerializers.INT);
        private static final Identifier ARMOUR = Identifier.fromNamespaceAndPath(SpaceRS.MODID, "deep_eater_plates");
        private static final RawAnimation[] GROWN = {RawAnimation.begin().thenLoop("crystals_0"), RawAnimation.begin().thenLoop("crystals_1"),
                RawAnimation.begin().thenLoop("crystals_2"), RawAnimation.begin().thenLoop("crystals_3")};
        /** What it has eaten, given back on death. */
        private final List<ItemStack> eaten = new ArrayList<>();
        private @Nullable Hull hull;
        private int bite = BITE;

        public DeepEater(EntityType<? extends DeepEater> type, Level level) {
            super(type, level, 10, 10);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 30).add(Attributes.ATTACK_DAMAGE, 4).add(Attributes.ARMOR, 4)
                    .add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.FLYING_SPEED, 0.3).add(Attributes.FOLLOW_RANGE, 24)
                    .add(Attributes.KNOCKBACK_RESISTANCE, 0.5);
        }

        @Override
        protected void registerGoals() { // no player target: it is after the ship, and only fights back
            this.goalSelector.addGoal(6, new WaterAvoidingRandomFlyingGoal(this, 0.8) {
                @Override
                public boolean canUse() {
                    return DeepEater.this.getTarget() == null && hull == null && super.canUse();
                }
            });
            this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(PLATES, 0);
        }

        public int plates() {
            return this.entityData.get(PLATES);
        }

        private void grow() {
            int n = Math.min(MAX_PLATES, eaten.size());
            this.entityData.set(PLATES, n);
            this.getAttribute(Attributes.ARMOR).addOrUpdateTransientModifier(new AttributeModifier(ARMOUR, 2 * n, AttributeModifier.Operation.ADD_VALUE));
        }

        /** Hull blocks it can bite: solid, breakable, without contents. */
        static boolean edible(BlockState state, BlockPos pos, ServerLevel level) {
            return !state.isAir() && !state.hasBlockEntity() && state.getFluidState().isEmpty() && state.getDestroySpeed(level, pos) >= 0;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.getHealth() < this.getMaxHealth() * FLEE) { // down under the pressure floor, gone for good
                this.getNavigation().stop();
                this.getMoveControl().setWantedPosition(this.getX(), JupiterAir.FLOOR - 20, this.getZ(), 1.6);
                if (this.getY() < JupiterAir.FLOOR - 3) {
                    level.sendParticles(ParticleTypes.LARGE_SMOKE, this.getX(), this.getY(), this.getZ(), 12, 0.4, 0.4, 0.4, 0.02);
                    this.discard();
                }
                return;
            }
            LivingEntity target = this.getTarget();
            if (target != null && target.isAlive()) {
                hull = null;
                chase(level, target, 1.2, 20);
                return;
            }
            if (hull == null && this.tickCount % 20 == 0) hull = Hull.nearest(level, this, SHIP_RANGE, (s, p) -> edible(s, p, level));
            if (hull == null) {
                keepIn(LOW, HIGH);
                return;
            }
            this.getNavigation().stop();
            if (!hull.cling(level, this, 1.2)) {
                if (hull.at(level) == null) hull = null;
                bite = BITE;
                return;
            }
            if (--bite > 0) return;
            bite = BITE;
            BlockState state = level.getBlockState(hull.block());
            Vec3 at = hull.at(level);
            if (edible(state, hull.block(), level) && at != null) {
                level.setBlock(hull.block(), Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
                level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, state), at.x, at.y, at.z, 16, 0.3, 0.3, 0.3, 0.1);
                level.playSound(null, at.x, at.y, at.z, SoundEvents.GENERIC_EAT.value(), SoundSource.HOSTILE, 1, 0.6f);
                this.swingForAttack(InteractionHand.MAIN_HAND);
                ItemStack meal = new ItemStack(state.getBlock().asItem());
                if (!meal.isEmpty() && eaten.size() < MEALS) eaten.add(meal);
                this.heal(4);
                grow();
            }
            hull = null; // next bite: the next block in, or another face
        }

        @Override
        protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean killedByPlayer) {
            super.dropCustomDeathLoot(level, source, killedByPlayer);
            eaten.forEach(s -> this.spawnAtLocation(level, s));
        }

        @Override
        public void tick() {
            super.tick();
            // heat of the depths: smoke from the gill slits
            if (this.level().isClientSide() && this.random.nextInt(4) == 0)
                this.level().addParticle(ParticleTypes.SMOKE, this.getRandomX(0.5), this.getY() + this.getBbHeight() * 0.7, this.getRandomZ(0.5), 0, 0.03, 0);
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.store("Eaten", ItemStack.CODEC.listOf(), eaten);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            eaten.clear();
            in.read("Eaten", ItemStack.CODEC.listOf()).ifPresent(eaten::addAll);
            grow();
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(DefaultAnimations.genericWalkIdleController());
            controllers.add(new AnimationController<>("plates", 0, test -> test.setAndContinue(GROWN[plates()])));
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.RAVAGER_AMBIENT;
        }

        @Override
        protected float getSoundVolume() {
            return 0.6f;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.TURTLE_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.TURTLE_DEATH;
        }
    }

    // --- lightning eel ---

    /**
     * Lightning eel: swims in the thunder clouds. A bolt within {@link #DRAW} blocks charges it (now and then it draws a
     * harmless bolt itself), so does rubbing on a ship's batteries, which it empties. Charged, it glows and sparks and
     * discharges on the first prey within {@link #ZAP} blocks: {@link #ZAP_DAMAGE} to everything round it and a moment of
     * slowness. Uncharged it only bites (3).
     */
    public static class LightningEel extends Flier {
        static final double LOW = JupiterAir.FLOOR + 40, HIGH = JupiterAir.BROWN, DRAW = 16, ZAP = 4, SHIP_RANGE = 16;
        static final float ZAP_DAMAGE = 8;
        /** FE it drinks from each battery of a ship it rubs on, per second. */
        static final int DRINK = 5000, OWN_BOLT = 1200, SEEK = 600;
        private static final EntityDataAccessor<Boolean> CHARGED = SynchedEntityData.defineId(LightningEel.class, EntityDataSerializers.BOOLEAN);
        private @Nullable Hull hull;
        private int rest;

        public LightningEel(EntityType<? extends LightningEel> type, Level level) {
            super(type, level, 8, 15);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 20).add(Attributes.ATTACK_DAMAGE, 3)
                    .add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.FLYING_SPEED, 0.35).add(Attributes.FOLLOW_RANGE, 24);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(CHARGED, false);
        }

        public boolean isCharged() {
            return this.entityData.get(CHARGED);
        }

        private void charge() {
            if (isCharged()) return;
            this.entityData.set(CHARGED, true);
            this.playSound(SoundEvents.BEACON_POWER_SELECT, 1, 1.6f);
        }

        /** Lightning feeds it instead of burning it. */
        @Override
        public void thunderHit(ServerLevel level, LightningBolt bolt) {
            charge();
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (!isCharged()) {
                if (this.tickCount % 5 == 0 && !level.getEntitiesOfClass(LightningBolt.class, this.getBoundingBox().inflate(DRAW)).isEmpty()) charge();
                else if (JupiterAir.layer(this.getY()) == JupiterAir.Layer.WATER && this.random.nextInt(OWN_BOLT) == 0) {
                    LightningBolt bolt = EntityTypes.LIGHTNING_BOLT.create(level, EntitySpawnReason.TRIGGERED);
                    if (bolt != null) { // a flash and thunder onto itself, harmless
                        bolt.setVisualOnly(true);
                        bolt.setPos(this.getX(), this.getY(), this.getZ());
                        level.addFreshEntity(bolt);
                        charge();
                    }
                }
            }
            LivingEntity target = this.getTarget();
            if (target != null && target.isAlive()) {
                hull = null;
                if (isCharged() && this.distanceTo(target) < ZAP) zap(level);
                else chase(level, target, 1.1, 20);
                return;
            }
            if (hull == null && --rest <= 0 && this.tickCount % 40 == 0) hull = Hull.nearest(level, this, SHIP_RANGE, (s, p) -> !s.isAir());
            if (hull == null) {
                keepIn(LOW, HIGH);
                return;
            }
            this.getNavigation().stop();
            if (!hull.cling(level, this, 1)) {
                if (hull.at(level) == null) hull = null;
                return;
            }
            if (this.tickCount % 20 != 0) return;
            Ship ship = hull.ship(level);
            int drunk = 0;
            for (BlockPos p : BlockPos.betweenClosed(ship.min(), ship.max()))
                if (level.getBlockEntity(p) instanceof BatteryBlockEntity b) drunk -= b.charge(-Math.min(DRINK, b.stored()));
            if (drunk > 0) {
                charge();
                level.sendParticles(ParticleTypes.ELECTRIC_SPARK, this.getX(), this.getY() + 0.3, this.getZ(), 10, 0.6, 0.3, 0.6, 0.1);
            } else {
                hull = null; // nothing to drink here: swim on, look for ships again in SEEK ticks
                rest = SEEK;
            }
        }

        /** Discharges onto everything within {@link #ZAP} blocks but its own kind. */
        private void zap(ServerLevel level) {
            this.entityData.set(CHARGED, false);
            this.swingForAttack(InteractionHand.MAIN_HAND);
            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(ZAP), e -> !(e instanceof LightningEel) && e.isAlive())) {
                if (e instanceof Player p && (p.isCreative() || p.isSpectator())) continue;
                e.hurtServer(level, this.damageSources().mobAttack(this), ZAP_DAMAGE);
                e.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 1), this);
            }
            level.sendParticles(ParticleTypes.ELECTRIC_SPARK, this.getX(), this.getY() + 0.3, this.getZ(), 60, ZAP / 2, 1, ZAP / 2, 0.3);
            level.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.LIGHTNING_BOLT_IMPACT, SoundSource.HOSTILE, 1.5f, 1.4f);
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && isCharged() && this.random.nextInt(2) == 0)
                this.level().addParticle(ParticleTypes.ELECTRIC_SPARK, this.getRandomX(1.5), this.getRandomY(), this.getRandomZ(1.5), 0, 0, 0);
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putBoolean("Charged", isCharged());
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.entityData.set(CHARGED, in.getBooleanOr("Charged", false));
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return isCharged() ? SoundEvents.BEACON_AMBIENT : SoundEvents.GUARDIAN_AMBIENT;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.GUARDIAN_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.GUARDIAN_DEATH;
        }
    }

    // --- ice swarmer ---

    /**
     * Ice swarmer: a little wing of ammonia ice that buzzes round its prey in swarms and darts in to bite (1) and freeze
     * ({@link #FROST} ticks of powder-snow frost each, up to fully frozen and a little past). It shatters into hail when it dies.
     */
    public static class IceSwarmer extends Flier {
        static final double LOW = JupiterAir.AMMONIA, HIGH = JupiterAir.HAZE, ORBIT = 3;
        static final int FROST = 50, EVERY = 40;
        private final double phase = this.random.nextDouble() * Math.PI * 2;

        public IceSwarmer(EntityType<? extends IceSwarmer> type, Level level) {
            super(type, level, 2, 20);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 4).add(Attributes.ATTACK_DAMAGE, 1)
                    .add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.FLYING_SPEED, 0.5).add(Attributes.FOLLOW_RANGE, 24);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity target = this.getTarget();
            if (target == null || !target.isAlive()) {
                keepIn(LOW, HIGH);
                return;
            }
            if (cooldown() > EVERY / 2) { // buzz round it, each on its own circle, then dart in
                double a = this.tickCount * 0.12 + phase;
                this.getNavigation().stop();
                this.getMoveControl().setWantedPosition(target.getX() + ORBIT * Math.cos(a), target.getEyeY() + Math.sin(a * 1.7 + phase), target.getZ() + ORBIT * Math.sin(a), 1.2);
                this.getLookControl().setLookAt(target, 30, 30);
            } else if (chase(level, target, 1.4, EVERY + this.random.nextInt(20))) {
                target.setTicksFrozen(Math.min(target.getTicksRequiredToFreeze() + 40, target.getTicksFrozen() + FROST));
                level.sendParticles(ParticleTypes.SNOWFLAKE, target.getX(), target.getY(0.6), target.getZ(), 8, 0.3, 0.4, 0.3, 0.02);
            }
        }

        @Override
        public void die(DamageSource source) {
            super.die(source);
            if (this.level() instanceof ServerLevel level) { // shatters into hail
                level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.PACKED_ICE.defaultBlockState()), this.getX(), this.getY(0.5), this.getZ(), 20, 0.2, 0.2, 0.2, 0.2);
                level.sendParticles(ParticleTypes.ITEM_SNOWBALL, this.getX(), this.getY(0.5), this.getZ(), 10, 0.2, 0.2, 0.2, 0.1);
            }
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && this.random.nextInt(4) == 0)
                this.level().addParticle(ParticleTypes.SNOWFLAKE, this.getX(), this.getY(), this.getZ(), 0, -0.02, 0);
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.AMETHYST_BLOCK_CHIME;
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

    // --- aurora wraith ---

    /**
     * Aurora wraith: a see-through veil in the colours of the aurora, in the haze over the poles. It glides up without a
     * sound and sucks {@link #DRAIN} seconds of oxygen out of the suit at each touch (2 damage); hit, it slips a few blocks away.
     */
    public static class AuroraWraith extends Flier {
        static final double LOW = JupiterAir.HAZE + 100, HIGH = 1000;
        static final int DRAIN = 30, EVERY = 40;

        public AuroraWraith(EntityType<? extends AuroraWraith> type, Level level) {
            super(type, level, 10, 10);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 20).add(Attributes.ATTACK_DAMAGE, 2)
                    .add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.FLYING_SPEED, 0.25).add(Attributes.FOLLOW_RANGE, 32);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity target = this.getTarget();
            if (target == null || !target.isAlive()) keepIn(LOW, HIGH);
            else if (chase(level, target, 0.9, EVERY)) drain(target, DRAIN);
        }

        /** Takes oxygen out of the suit, or once it is empty out of the first bottle with some left. */
        static void drain(LivingEntity e, int seconds) {
            ItemStack suit = SpaceSuitItem.piece(e, EquipmentSlot.CHEST);
            ItemStack from = suit.getOrDefault(Content.OXYGEN.get(), 0) > 0 ? suit : Air.bottle(e, true);
            if (from == null) return;
            from.set(Content.OXYGEN.get(), Math.max(0, from.getOrDefault(Content.OXYGEN.get(), 0) - seconds));
            if (e instanceof Player p) TankSlots.of(p).setChanged();
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean hurt = super.hurtServer(level, source, amount);
            if (hurt && this.isAlive()) { // slips away a few blocks
                for (int i = 0; i < 8; i++) {
                    double a = this.random.nextDouble() * Math.PI * 2, d = 5 + this.random.nextDouble() * 4;
                    Vec3 to = this.position().add(d * Math.cos(a), this.random.nextDouble() * 4 - 2, d * Math.sin(a));
                    if (level.noCollision(this, this.getBoundingBox().move(to.subtract(this.position())))) {
                        level.sendParticles(ParticleTypes.END_ROD, this.getX(), this.getY(0.5), this.getZ(), 12, 0.3, 0.6, 0.3, 0.05);
                        this.teleportTo(to.x, to.y, to.z);
                        this.playSound(SoundEvents.AMETHYST_BLOCK_RESONATE, 1, 1.5f);
                        break;
                    }
                }
            }
            return hurt;
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && this.random.nextInt(3) == 0)
                this.level().addParticle(ParticleTypes.END_ROD, this.getRandomX(0.6), this.getRandomY(), this.getRandomZ(0.6), 0, -0.01, 0);
        }

        @Override
        protected @Nullable SoundEvent getAmbientSound() {
            return null; // it glides up without a sound
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.ALLAY_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.ALLAY_DEATH;
        }
    }

    // --- gas leech ---

    /**
     * Gas leech (Teil 13z3): swollen see-through leeches that nest in the tanks and pipes of the refinery and drink hydrogen.
     * They crawl over the deck and are harmless (they drink at the tanks, and fight back only when hit) until the burner
     * burns; then they come out and go for players. They burst when they die: a small jet of flame sets whatever is within
     * {@link #BURST} blocks alight, but burns no blocks. Spawned by {@link #tick} only at the refinery, at most {@link #CAP}.
     */
    public static class GasLeech extends DungeonMob {
        static final int CAP = 6, BURST = 2, BURN_SECONDS = 4;
        static final double CAP_RANGE = 40;
        /** The burner stands on its platform 16 blocks above the deck (RefineryLayout.PLATFORM + 1), deck at y 400. */
        static final BlockPos BURNER = BlockPos.containing(JupiterAir.SPOT_X, 416, JupiterAir.SPOT_Z);
        private boolean burning;

        public GasLeech(EntityType<? extends GasLeech> type, Level level) {
            super(type, level, 4);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 16).add(Attributes.ATTACK_DAMAGE, 3)
                    .add(Attributes.MOVEMENT_SPEED, 0.22).add(Attributes.FOLLOW_RANGE, 24).add(Attributes.ATTACK_KNOCKBACK, 0.2);
        }

        /** True when {@code e} is within {@code range} blocks (and 80 in height) of the refinery's middle. */
        static boolean nearRefinery(Entity e, double range) {
            return Math.abs(e.getY() - BURNER.getY()) < 80 && Math.hypot(e.getX() - BURNER.getX(), e.getZ() - BURNER.getZ()) < range;
        }

        /** One leech on a free spot of the deck (a few tries; none when all are blocked). */
        static void spawnOne(ServerLevel level) {
            RandomSource r = level.getRandom();
            for (int i = 0; i < 6; i++) {
                BlockPos at = new BlockPos(BURNER.getX() + r.nextInt(21) - 10, BURNER.getY() - 16, BURNER.getZ() + r.nextInt(21) - 10);
                if (!level.hasChunkAt(at)) return;
                Mob mob = Content.GAS_LEECH.get().create(level, EntitySpawnReason.NATURAL);
                if (mob == null) return;
                mob.snapTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5, r.nextFloat() * 360, 0);
                if (level.noCollision(mob) && !level.noCollision(mob.getBoundingBox().move(0, -0.5, 0))) {
                    level.addFreshEntity(mob);
                    return;
                }
            }
        }

        /** Does the refinery's burner burn? */
        static boolean burnerLit(ServerLevel level) {
            if (!level.hasChunkAt(BURNER)) return false;
            BlockState s = level.getBlockState(BURNER);
            return s.getBlock() instanceof RefineryBurnerBlock && s.getValue(RefineryBurnerBlock.LIT);
        }

        @Override
        protected void registerGoals() {
            this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1, false));
            this.goalSelector.addGoal(5, new DrinkGoal());
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.6));
            this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8));
            this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
            this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true) {
                @Override
                public boolean canUse() {
                    return GasLeech.this.burning && super.canUse();
                }
            });
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.tickCount % 20 == 0) this.burning = level.dimension() == Jupiter.DIMENSION && burnerLit(level);
            LivingEntity target = this.getTarget();
            // the burner went out: only the one that hit it is still fought
            if (!this.burning && target != null && this.getLastHurtByMob() != target) this.setTarget(null);
        }

        /** Bursts: flames, and a few seconds of fire on everything near (not other leeches), no block damage. */
        @Override
        public void die(DamageSource source) {
            super.die(source);
            if (!(this.level() instanceof ServerLevel level)) return;
            level.sendParticles(ParticleTypes.FLAME, this.getX(), this.getY(0.5), this.getZ(), 40, 0.5, 0.4, 0.5, 0.08);
            level.sendParticles(ParticleTypes.SMOKE, this.getX(), this.getY(0.5), this.getZ(), 12, 0.4, 0.3, 0.4, 0.03);
            this.playSound(SoundEvents.FIRECHARGE_USE, 1, 1.2f);
            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(BURST), e -> e != this && !(e instanceof GasLeech)))
                e.igniteForSeconds(BURN_SECONDS);
        }

        /** Walks to a tank and drinks there for a few seconds (bubbles rise from the tank). */
        private class DrinkGoal extends Goal {
            private BlockPos tank;
            private int drinking;

            DrinkGoal() {
                this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
            }

            @Override
            public boolean canUse() {
                if (GasLeech.this.getTarget() != null || GasLeech.this.getRandom().nextInt(80) != 0) return false;
                BlockPos here = GasLeech.this.blockPosition(), best = null;
                for (BlockPos p : BlockPos.betweenClosed(here.offset(-8, -1, -8), here.offset(8, 3, 8))) {
                    if (GasLeech.this.level().getBlockState(p).is(Content.TITANIUM_FUEL_TANK.get()) && (best == null || p.distSqr(here) < best.distSqr(here))) best = p.immutable();
                }
                this.tank = best;
                return best != null;
            }

            @Override
            public boolean canContinueToUse() {
                return GasLeech.this.getTarget() == null && this.drinking < 100 && this.tank != null;
            }

            @Override
            public void start() {
                this.drinking = 0;
                GasLeech.this.getNavigation().moveTo(this.tank.getX() + 0.5, this.tank.getY(), this.tank.getZ() + 0.5, 0.8);
            }

            @Override
            public void tick() {
                Vec3 c = Vec3.atCenterOf(this.tank);
                GasLeech.this.getLookControl().setLookAt(c);
                if (GasLeech.this.position().distanceTo(c) < 2.6) {
                    this.drinking++;
                    GasLeech.this.getNavigation().stop();
                    if (this.drinking % 10 == 0 && GasLeech.this.level() instanceof ServerLevel level)
                        level.sendParticles(ParticleTypes.BUBBLE_POP, c.x, c.y + 0.5, c.z, 3, 0.3, 0.3, 0.3, 0.02);
                } else if (GasLeech.this.getNavigation().isDone()) {
                    this.tank = null; // cannot get there
                }
            }

            @Override
            public void stop() {
                this.tank = null;
            }
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.BUBBLE_POP;
        }

        @Override
        protected @Nullable SoundEvent getAmbientSound() {
            return null;
        }
    }
}
