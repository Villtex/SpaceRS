package de.spacers.mob;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.constant.DefaultAnimations;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

/**
 * The mobs of the lava tube's spawner halls (docs/planeten/mond-dungeon.md, "Gegner der Spawner-Räume"): GeckoLib
 * model with the animations "misc.idle" and "move.walk". They need no air (tag {@code can_breathe_under_water}) and
 * appear only from the dungeon's spawners.
 */
public abstract class DungeonMob extends Monster implements GeoEntity {
    static final int DAY_CHANCE = 10, DAY_RANGE = 48;

    /**
     * Where it is too bright under the open sky (day), monsters still spawn, but much rarer (user 11.12.2026; not in caves):
     * one try in {@link #DAY_CHANCE}, and none while one of the kind is within {@link #DAY_RANGE} blocks (the chance alone
     * still fills the mob cap).
     */
    public static boolean rareByDay(EntityType<?> type, ServerLevelAccessor level, BlockPos pos, RandomSource random) {
        return random.nextInt(DAY_CHANCE) == 0 && level.canSeeSky(pos)
                && level.getEntitiesOfClass(Mob.class, new AABB(pos).inflate(DAY_RANGE), m -> m.getType() == type).isEmpty();
    }

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    protected DungeonMob(EntityType<? extends DungeonMob> type, Level level, int xp) {
        super(type, level);
        this.xpReward = xp;
    }

    /** Natural spawns: the placement rules ({@code MarsMob.caveSpawn}, …) decide light; Vanilla's would forbid any bright spot. */
    @Override
    public boolean checkSpawnRules(LevelAccessor level, EntitySpawnReason reason) {
        return reason == EntitySpawnReason.NATURAL || super.checkSpawnRules(level, reason);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(DefaultAnimations.genericWalkIdleController());
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    /** Walks and bites; comes in groups (the spawner spawns up to four). */
    public static class Mite extends DungeonMob {
        public Mite(EntityType<? extends Mite> type, Level level) {
            super(type, level, 3);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 6).add(Attributes.ATTACK_DAMAGE, 2).add(Attributes.MOVEMENT_SPEED, 0.33);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1, false));
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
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

    /** Slow basalt golem that throws players far (dangerous at the gaps) and does not get knocked back itself. */
    public static class Guardian extends DungeonMob {
        public Guardian(EntityType<? extends Guardian> type, Level level) {
            super(type, level, 15);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 60).add(Attributes.ATTACK_DAMAGE, 8)
                    .add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.ATTACK_KNOCKBACK, 3)
                    .add(Attributes.STEP_HEIGHT, 1);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1, true));
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.6));
        }

        @Override
        public void tick() {
            super.tick();
            if (!this.level().isClientSide()) return;
            if (this.walkAnimation.isMoving() && this.random.nextInt(2) == 0) this.spawnSprintParticle();
            if (this.random.nextInt(30) == 0) {
                Vec3 chest = this.position().add(Vec3.directionFromRotation(0, this.yBodyRot).scale(0.4)).add(0, 1.5, 0);
                this.level().addParticle(ParticleTypes.GLOW, chest.x, chest.y, chest.z, 0, 0.02, 0);
            }
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.IRON_GOLEM_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.IRON_GOLEM_DEATH;
        }
    }

    /** Floating light crystal: keeps its distance and shoots light shards that blind for a moment. */
    public static class Wisp extends DungeonMob implements RangedAttackMob {
        /** Closer than this it backs away (Vanilla's RangedAttackGoal only stands still). */
        static final double TOO_CLOSE = 6;

        public Wisp(EntityType<? extends Wisp> type, Level level) {
            super(type, level, 8);
            this.moveControl = new FlyingMoveControl(this, 20, true);
            this.setNoGravity(true);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 16).add(Attributes.MOVEMENT_SPEED, 0.25)
                    .add(Attributes.FLYING_SPEED, 0.4);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(2, new RangedAttackGoal(this, 1, 40, 12));
            this.goalSelector.addGoal(6, new WaterAvoidingRandomFlyingGoal(this, 0.8));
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
            // hover: rise while the block below is not air, so it floats a block or two above the floor
            if (!level.getBlockState(this.blockPosition().below()).isAir()) this.setDeltaMovement(this.getDeltaMovement().add(0, 0.03, 0));
            // too close: drift away from the target, a little upwards (after the goals, so this move wins)
            LivingEntity target = this.getTarget();
            if (target != null && target.isAlive() && this.distanceToSqr(target) < TOO_CLOSE * TOO_CLOSE) {
                Vec3 away = this.position().subtract(target.position()).multiply(1, 0, 1);
                if (away.lengthSqr() < 1e-4) away = new Vec3(this.random.nextDouble() - 0.5, 0, this.random.nextDouble() - 0.5);
                Vec3 to = this.position().add(away.normalize().scale(4)).add(0, 0.5, 0);
                this.getMoveControl().setWantedPosition(to.x, to.y, to.z, 1.2);
            }
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && this.random.nextInt(8) == 0) {
                this.level().addParticle(ParticleTypes.END_ROD, this.getRandomX(0.6), this.getY() + 0.2 + this.random.nextDouble() * 0.7,
                        this.getRandomZ(0.6), 0, -0.01, 0);
            }
        }

        @Override
        public void performRangedAttack(LivingEntity target, float power) {
            Shard shard = new Shard(this.level(), this, new ItemStack(Content.SELENITE.get()));
            double dx = target.getX() - this.getX(), dz = target.getZ() - this.getZ();
            double dy = target.getY(0.5) - shard.getY();
            shard.shoot(dx, dy, dz, 0.8f, 2);
            this.level().addFreshEntity(shard);
            this.playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 1, 1.4f);
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.AMETHYST_BLOCK_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.AMETHYST_BLOCK_BREAK;
        }
    }

    /** Half see-through, now and then invisible; its touch drains oxygen from the suit and from one bottle rather than health. */
    public static class Wraith extends DungeonMob {
        /** Seconds of suit oxygen a hit takes. */
        static final int DRAIN = 30;

        public Wraith(EntityType<? extends Wraith> type, Level level) {
            super(type, level, 8);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 20).add(Attributes.ATTACK_DAMAGE, 1).add(Attributes.MOVEMENT_SPEED, 0.28);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1, false));
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            // invisible for 3 s out of every 8
            if ((this.tickCount + this.getId()) % 160 == 0) this.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 60, 0, false, false));
        }

        @Override
        public boolean doHurtTarget(ServerLevel level, Entity target) {
            boolean hurt = super.doHurtTarget(level, target);
            if (hurt && target instanceof LivingEntity living) {
                drain(de.spacers.life.SpaceSuitItem.piece(living, EquipmentSlot.CHEST));
                if (living instanceof Player p) {
                    // and one bottle: the tank slots first, then the inventory
                    for (ItemStack s : com.google.common.collect.Iterables.concat(de.spacers.life.TankSlots.of(p), p.getInventory())) {
                        if (s.is(Content.OXYGEN_TANK.get()) && s.getOrDefault(Content.OXYGEN.get(), 0) > 0) {
                            drain(s);
                            break;
                        }
                    }
                    de.spacers.life.TankSlots.of(p).setChanged();
                }
            }
            return hurt;
        }

        private static void drain(ItemStack stack) {
            Integer oxygen = stack.get(Content.OXYGEN.get());
            if (oxygen != null) stack.set(Content.OXYGEN.get(), Math.max(0, oxygen - DRAIN));
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && !this.isInvisible() && this.random.nextInt(3) == 0) {
                this.level().addParticle(new BlockParticleOption(ParticleTypes.FALLING_DUST, Content.REGOLITH.get().defaultBlockState()),
                        this.getRandomX(0.5), this.getY() + this.random.nextDouble() * 1.2, this.getRandomZ(0.5), 0, 0, 0);
            }
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.VEX_AMBIENT;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.VEX_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.VEX_DEATH;
        }
    }

    /** Small dark crystal the core calls in the eclipse phase: fast, hard to see in the dark (6 health). */
    public static class Shade extends DungeonMob {
        public Shade(EntityType<? extends Shade> type, Level level) {
            super(type, level, 2);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 6).add(Attributes.ATTACK_DAMAGE, 3)
                    .add(Attributes.MOVEMENT_SPEED, 0.38).add(Attributes.FOLLOW_RANGE, 32);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2, false));
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && this.random.nextInt(this.walkAnimation.isMoving() ? 2 : 6) == 0) {
                this.level().addParticle(ParticleTypes.REVERSE_PORTAL, this.getRandomX(0.4), this.getY() + this.random.nextDouble() * 0.7, this.getRandomZ(0.4), 0, 0, 0);
            }
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.AMETHYST_BLOCK_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.AMETHYST_CLUSTER_BREAK;
        }
    }
}
