package de.spacers.mob;

import java.util.EnumSet;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.world.LowGravity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

/**
 * The life of Callisto (docs/planeten/kallisto-kreaturen.md), all calm until disturbed: the knob lurker in the ice knob
 * fields (spawns at night, {@link MercuryMob#spawn}), the mirror beetle on the bright basin ice, the frost tick (only from
 * the spawner in the research base) and the crater leaper, a mount. All breathe the vacuum and stand the cold (tag
 * {@code can_breathe_under_water}).
 */
public final class CallistoMob {
    private CallistoMob() {}

    private static boolean hoarfrost(ItemStack stack) {
        return stack.is(Content.HOARFROST.get().asItem());
    }

    /** Mining near a knob lurker wakes it: it goes for the player as if hit. */
    public static void onBreak(BreakBlockEvent e) {
        Player player = e.getPlayer();
        if (!(e.getLevel() instanceof ServerLevel level) || player.isCreative() || player.isSpectator()) return;
        for (KnobLurker lurker : level.getEntitiesOfClass(KnobLurker.class, new AABB(e.getPos()).inflate(KnobLurker.ALERT))) lurker.setLastHurtByMob(player);
    }

    /**
     * Knob lurker: at home it folds up (legs flat against its ice cone, eyes dark) and looks like one of the ice knobs
     * round it. A player within {@link #WAKE} blocks, mining within {@link #ALERT} or a hit wakes it: it unfolds and
     * stings; the sting freezes ({@link #FROST} ticks of frost, as in powder snow). With no target left it walks home and
     * folds again; folded it has {@link #SHELL_ARMOUR} more armour.
     */
    public static class KnobLurker extends DungeonMob {
        static final double WAKE = 4, ALERT = 6;
        static final int FROST = 120, SHELL_ARMOUR = 6, FOLD_AFTER = 40;
        private static final EntityDataAccessor<Boolean> FOLDED = SynchedEntityData.defineId(KnobLurker.class, EntityDataSerializers.BOOLEAN);
        private static final Identifier SHELL = Identifier.fromNamespaceAndPath(SpaceRS.MODID, "folded_shell");
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), WALK = RawAnimation.begin().thenLoop("move.walk"),
                FOLD = RawAnimation.begin().thenLoop("folded");
        private BlockPos home;
        private int still;

        public KnobLurker(EntityType<? extends KnobLurker> type, Level level) {
            super(type, level, 7);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 24).add(Attributes.ATTACK_DAMAGE, 4).add(Attributes.ARMOR, 4)
                    .add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.KNOCKBACK_RESISTANCE, 0.3).add(Attributes.FOLLOW_RANGE, 16);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(FOLDED, false);
        }

        public boolean isFolded() {
            return this.entityData.get(FOLDED);
        }

        private void setFolded(boolean folded) {
            if (folded == isFolded()) return;
            this.entityData.set(FOLDED, folded);
            if (folded) this.getAttribute(Attributes.ARMOR).addOrUpdateTransientModifier(new AttributeModifier(SHELL, SHELL_ARMOUR, AttributeModifier.Operation.ADD_VALUE));
            else this.getAttribute(Attributes.ARMOR).removeModifier(SHELL);
            if (!folded && this.level() instanceof ServerLevel level) { // unfolds with a breath of frost
                level.sendParticles(ParticleTypes.SNOWFLAKE, this.getX(), this.getY() + 0.8, this.getZ(), 25, 0.5, 0.4, 0.5, 0.05);
                this.playSound(SoundEvents.POWDER_SNOW_BREAK, 1, 0.6f);
            }
        }

        @Override
        protected void registerGoals() {
            // not DungeonMob's: it only wakes for players close by
            this.goalSelector.addGoal(0, new Folded());
            this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.1, true));
            this.goalSelector.addGoal(4, new GoHome());
            this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8));
            this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
            this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 5, true, false,
                    (target, level) -> target.distanceToSqr(this) < WAKE * WAKE));
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (home == null && this.onGround()) home = this.blockPosition();
            if (this.getTarget() != null) {
                still = 0;
                setFolded(false);
            } else if (home != null && this.blockPosition().distSqr(home) <= 2 && this.getNavigation().isDone() && ++still > FOLD_AFTER) {
                setFolded(true);
            }
        }

        @Override
        public boolean doHurtTarget(ServerLevel level, Entity target) {
            boolean hit = super.doHurtTarget(level, target);
            if (hit && target instanceof LivingEntity living && living.canFreeze())
                living.setTicksFrozen(Math.min(living.getTicksRequiredToFreeze() + 40, living.getTicksFrozen() + FROST));
            return hit;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            setFolded(false);
            return super.hurtServer(level, source, amount);
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && !isFolded() && this.random.nextInt(25) == 0) { // cold breath under the rim
                Vec3 mouth = this.position().add(Vec3.directionFromRotation(0, this.yBodyRot).scale(0.45)).add(0, 0.55, 0);
                this.level().addParticle(ParticleTypes.SNOWFLAKE, mouth.x, mouth.y, mouth.z, 0, 0.01, 0);
            }
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putBoolean("Folded", isFolded());
            if (home != null) out.store("Home", BlockPos.CODEC, home);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            setFolded(in.getBooleanOr("Folded", false));
            home = in.read("Home", BlockPos.CODEC).orElse(null);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<KnobLurker>("main", 8, test -> test.setAndContinue(isFolded() ? FOLD : test.isMoving() ? WALK : IDLE)));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.GLASS_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.GLASS_BREAK;
        }

        /** Folded it holds still: no walking, no looking round (a knob does not turn its head). */
        private class Folded extends Goal {
            Folded() {
                this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
            }

            @Override
            public boolean canUse() {
                return isFolded();
            }

            @Override
            public void start() {
                KnobLurker.this.getNavigation().stop();
            }
        }

        /** Without a target it walks back to where it lives. */
        private class GoHome extends Goal {
            GoHome() {
                this.setFlags(EnumSet.of(Flag.MOVE));
            }

            @Override
            public boolean canUse() {
                return KnobLurker.this.getTarget() == null && home != null && KnobLurker.this.blockPosition().distSqr(home) > 2;
            }

            @Override
            public void start() {
                KnobLurker.this.getNavigation().moveTo(home.getX() + 0.5, home.getY(), home.getZ() + 0.5, 0.9);
            }

            @Override
            public boolean canContinueToUse() {
                return canUse() && !KnobLurker.this.getNavigation().isDone();
            }
        }
    }

    /**
     * Mirror beetle: grazes the frost on the bright basin ice in small groups; hoarfrost tempts and breeds it. Hurt, the
     * group turns on the attacker ({@link HurtByTargetGoal#setAlertOthers}) and aims its shells: by day, under the open
     * sky, it focuses the sunlight for {@link #AIM_DAY} ticks onto it (3 damage, burning 3 s), at night it only flashes
     * (blind 2 s, after {@link #AIM_NIGHT} ticks). Then it runs away.
     */
    public static class MirrorBeetle extends Animal implements GeoEntity {
        static final int AIM_DAY = 40, AIM_NIGHT = 20, FLEE = 100;
        static final double RANGE = 12;
        private static final EntityDataAccessor<Boolean> BEAM = SynchedEntityData.defineId(MirrorBeetle.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), WALK = RawAnimation.begin().thenLoop("move.walk"),
                AIM = RawAnimation.begin().thenLoop("beam");
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private int flee;
        private Vec3 fleeFrom;

        public MirrorBeetle(EntityType<? extends MirrorBeetle> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Animal.createAnimalAttributes().add(Attributes.MAX_HEALTH, 20).add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.TEMPT_RANGE, 8)
                    .add(Attributes.FOLLOW_RANGE, 16);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(BEAM, false);
        }

        public boolean isAiming() {
            return this.entityData.get(BEAM);
        }

        @Override
        protected void registerGoals() {
            this.goalSelector.addGoal(1, new Aim());
            this.goalSelector.addGoal(2, new Flee());
            this.goalSelector.addGoal(3, new BreedGoal(this, 1));
            this.goalSelector.addGoal(4, new TemptGoal(this, 1.1, this::isFood, false));
            this.goalSelector.addGoal(5, new FollowParentGoal(this, 1.1));
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
            this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6));
            this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
        }

        @Override
        public boolean isFood(ItemStack stack) {
            return hoarfrost(stack);
        }

        @Override
        public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
            return Content.MIRROR_BEETLE.get().create(level, EntitySpawnReason.BREEDING);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (flee > 0) flee--;
            // grazing: dips its head and scrapes the frost; puffs of it fly
            if (!isAiming() && this.random.nextInt(300) == 0 && this.onGround()) {
                this.swingForAttack(InteractionHand.MAIN_HAND);
                level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, level.getBlockState(this.blockPosition().below())),
                        this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.3, 0.05, 0.3, 0.05);
                this.heal(2);
            }
        }

        @Override
        public void tick() {
            super.tick();
            // by day the polished shell glints in the sun
            if (this.level().isClientSide() && MercuryMob.day(this.level()) && this.random.nextInt(40) == 0)
                this.level().addParticle(ParticleTypes.END_ROD, this.getRandomX(0.5), this.getY() + 0.7, this.getRandomZ(0.5), 0, 0.005, 0);
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<MirrorBeetle>("main", 5, test -> test.setAndContinue(isAiming() ? AIM : test.isMoving() ? WALK : IDLE)));
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.AMETHYST_BLOCK_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.GLASS_BREAK;
        }

        /** Walks into range, then stands still and holds its shells on the target until the light is gathered; fires and flees. */
        private class Aim extends Goal {
            private int aim;

            Aim() {
                this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
            }

            @Override
            public boolean canUse() {
                LivingEntity t = MirrorBeetle.this.getTarget();
                return flee == 0 && t != null && t.isAlive();
            }

            @Override
            public void start() {
                aim = 0;
            }

            @Override
            public void stop() {
                MirrorBeetle.this.entityData.set(BEAM, false);
            }

            @Override
            public boolean requiresUpdateEveryTick() {
                return true;
            }

            @Override
            public void tick() {
                LivingEntity t = MirrorBeetle.this.getTarget();
                if (t == null || !(MirrorBeetle.this.level() instanceof ServerLevel level)) return;
                MirrorBeetle.this.getLookControl().setLookAt(t, 30, 30);
                boolean inRange = MirrorBeetle.this.distanceToSqr(t) < RANGE * RANGE && MirrorBeetle.this.hasLineOfSight(t);
                MirrorBeetle.this.entityData.set(BEAM, inRange);
                if (!inRange) {
                    if (MirrorBeetle.this.getNavigation().isDone()) MirrorBeetle.this.getNavigation().moveTo(t, 1.1);
                    return;
                }
                MirrorBeetle.this.getNavigation().stop();
                boolean sun = MercuryMob.day(level) && level.canSeeSky(MirrorBeetle.this.blockPosition().above());
                aim++;
                Vec3 from = MirrorBeetle.this.position().add(0, 0.7, 0), to = t.getEyePosition().add(0, -0.3, 0);
                if (sun && aim % 2 == 0) { // the gathered light: a bright line onto the target
                    for (double f = 0; f <= 1; f += 0.15) {
                        Vec3 p = from.lerp(to, f);
                        level.sendParticles(ParticleTypes.END_ROD, p.x, p.y, p.z, 1, 0, 0, 0, 0);
                    }
                }
                if (aim < (sun ? AIM_DAY : AIM_NIGHT)) return;
                if (sun) {
                    t.igniteForSeconds(3);
                    t.hurtServer(level, MirrorBeetle.this.damageSources().mobAttack(MirrorBeetle.this), 3);
                    level.sendParticles(ParticleTypes.FLAME, to.x, to.y, to.z, 10, 0.2, 0.2, 0.2, 0.02);
                } else {
                    t.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40), MirrorBeetle.this);
                    level.sendParticles(ParticleTypes.END_ROD, from.x, from.y, from.z, 30, 0.3, 0.3, 0.3, 0.15);
                }
                MirrorBeetle.this.playSound(SoundEvents.AMETHYST_BLOCK_RESONATE, 1, 1.5f);
                flee = FLEE;
                fleeFrom = t.position();
                MirrorBeetle.this.setTarget(null);
            }
        }

        /** After firing it runs off for a while; a new hurt sets the target again. */
        private class Flee extends Goal {
            Flee() {
                this.setFlags(EnumSet.of(Flag.MOVE));
            }

            @Override
            public boolean canUse() {
                return flee > 0 && fleeFrom != null;
            }

            @Override
            public void start() {
                Vec3 to = DefaultRandomPos.getPosAway(MirrorBeetle.this, 16, 7, fleeFrom);
                if (to != null) MirrorBeetle.this.getNavigation().moveTo(to.x, to.y, to.z, 1.6);
            }

            @Override
            public boolean canContinueToUse() {
                return flee > 0 && !MirrorBeetle.this.getNavigation().isDone();
            }
        }
    }

    /**
     * Frost tick: comes only from the spawner in the torn end of the research base. Bites a player once and clings to the
     * back of the suit, where it drinks {@link #DRAIN} seconds of oxygen every {@link #EVERY} ticks. Crouching twice
     * shakes it off; water and lava too. Nothing can ride a player in 26.3 (Entity#startRiding refuses vehicles whose type
     * is not saved), so it keeps itself on the back: the host is synced, server and client place it there every tick.
     */
    public static class FrostTick extends DungeonMob {
        static final int DRAIN = 4, EVERY = 40, SHAKES = 2, REGRIP = 60;
        private static final EntityDataAccessor<Integer> HOST = SynchedEntityData.defineId(FrostTick.class, EntityDataSerializers.INT);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), WALK = RawAnimation.begin().thenLoop("move.walk"),
                CLING = RawAnimation.begin().thenLoop("cling");
        private int shakes, regrip;
        private boolean wasCrouching;

        public FrostTick(EntityType<? extends FrostTick> type, Level level) {
            super(type, level, 3);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 8).add(Attributes.ATTACK_DAMAGE, 1).add(Attributes.MOVEMENT_SPEED, 0.3)
                    .add(Attributes.FOLLOW_RANGE, 16);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(HOST, -1);
        }

        /** The player it clings to, or null. */
        public Player host() {
            int id = this.entityData.get(HOST);
            return id >= 0 && this.level().getEntity(id) instanceof Player p ? p : null;
        }

        /** Only the spawner makes it, in the dark or not (the torn module lies open to the sky). */
        @Override
        public boolean checkSpawnRules(LevelAccessor level, EntitySpawnReason reason) {
            return true;
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2, false));
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
        }

        @Override
        public boolean doHurtTarget(ServerLevel level, Entity target) {
            if (host() != null) return false; // on the back it drinks, it does not bite (the knockback would shove the player)
            boolean hit = super.doHurtTarget(level, target);
            if (hit && regrip == 0 && target instanceof Player p && !p.isCreative() && !p.isInWater() && !p.isInLava()) {
                this.entityData.set(HOST, p.getId());
                shakes = 0;
                wasCrouching = p.isShiftKeyDown();
                this.getNavigation().stop();
            }
            return hit;
        }

        @Override
        public void tick() {
            super.tick();
            Player p = host();
            if (p != null) sitOn(p);
            if (this.level().isClientSide()) {
                if (p == null && this.walkAnimation.isMoving() && this.random.nextInt(4) == 0) this.spawnSprintParticle();
                return;
            }
            if (regrip > 0) regrip--;
            if (p == null) {
                if (this.entityData.get(HOST) >= 0) this.entityData.set(HOST, -1); // host gone (logged out, other dimension)
                return;
            }
            boolean crouching = p.isShiftKeyDown();
            if (crouching && !wasCrouching) shakes++;
            wasCrouching = crouching;
            if (shakes >= SHAKES || p.isInWater() || p.isInLava() || !p.isAlive() || p.isCreative() || p.isSpectator()) {
                this.entityData.set(HOST, -1);
                regrip = REGRIP;
                this.setDeltaMovement(Vec3.directionFromRotation(0, p.yBodyRot).scale(-0.4).add(0, 0.3, 0));
                return;
            }
            if (this.tickCount % EVERY == 0) {
                JupiterMob.AuroraWraith.drain(p, DRAIN);
                ((ServerLevel) this.level()).sendParticles(ParticleTypes.SNOWFLAKE, this.getX(), this.getY() + 0.2, this.getZ(), 4, 0.15, 0.1, 0.15, 0.01);
            }
        }

        /** On the back of the suit, facing the way the player faces. */
        private void sitOn(Player p) {
            Vec3 back = Vec3.directionFromRotation(0, p.yBodyRot).scale(-0.45); // behind the suit's backpack
            this.setPos(p.getX() + back.x, p.getY() + p.getBbHeight() * 0.45, p.getZ() + back.z);
            this.setDeltaMovement(Vec3.ZERO);
            this.setYRot(p.yBodyRot);
            this.yBodyRot = this.yHeadRot = p.yBodyRot;
            this.resetFallDistance();
        }

        @Override
        public boolean isPushable() {
            return host() == null && super.isPushable();
        }

        @Override
        protected void pushEntities() {
            if (host() == null) super.pushEntities();
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<FrostTick>("main", 3, test -> test.setAndContinue(host() != null ? CLING : test.isMoving() ? WALK : IDLE)));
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
     * Crater leaper: a calm grazer, tamed like a horse (ride it until it stops bucking; hoarfrost makes it quicker) and then
     * steered without a saddle. Its charged jump is made for Callisto's low gravity: up to {@link #LEAP_HEIGHT} blocks high
     * and {@link #LEAP_DIST} far, no fall damage.
     */
    public static class CraterLeaper extends AbstractHorse implements GeoEntity {
        static final double LEAP_HEIGHT = 8, LEAP_DIST = 25;
        /** Callisto's gravity per tick² for living beings (LowGravity: 0.08 · 1.24 / 9.81): its legs are made for it. */
        static final double CALLISTO_G = 0.08 * 1.24 / 9.81;
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), WALK = RawAnimation.begin().thenLoop("move.walk"),
                AIR = RawAnimation.begin().thenLoop("leap");
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private Vec3 leap;
        private int leapTicks;

        public CraterLeaper(EntityType<? extends CraterLeaper> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return createBaseHorseAttributes().add(Attributes.MAX_HEALTH, 30).add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.TEMPT_RANGE, 10);
        }

        /** Tamed it needs no saddle: the rider steers and jumps. */
        @Override
        public boolean isSaddled() {
            return this.isTamed();
        }

        @Override
        public boolean canUseSlot(EquipmentSlot slot) {
            return slot != EquipmentSlot.SADDLE && slot != EquipmentSlot.BODY && super.canUseSlot(slot);
        }

        @Override
        public void openCustomInventoryScreen(Player player) {
            // no saddle, no armour, no chest: nothing to show
        }

        @Override
        public boolean isFood(ItemStack stack) {
            return hoarfrost(stack);
        }

        @Override
        public InteractionResult mobInteract(Player player, InteractionHand hand) {
            if (!this.isVehicle() && isFood(player.getItemInHand(hand))) return this.fedFood(player, player.getItemInHand(hand));
            return super.mobInteract(player, hand);
        }

        /** Hoarfrost heals, calms (taming) and lets the young grow. */
        @Override
        protected boolean handleEating(Player player, ItemStack stack) {
            if (!hoarfrost(stack)) return false;
            boolean used = false;
            if (this.getHealth() < this.getMaxHealth()) {
                this.heal(2);
                used = true;
            }
            if (this.isBaby() && !this.level().isClientSide()) {
                this.ageUp(30);
                used = true;
            }
            if (!this.isTamed() && this.getTemper() < this.getMaxTemper() && !this.level().isClientSide()) {
                this.modifyTemper(5);
                used = true;
            }
            if (used) this.playSound(SoundEvents.GENERIC_EAT.value(), 0.8f, 0.8f);
            return used;
        }

        /**
         * The long leap: take-off speed for up to {@link #LEAP_HEIGHT} high and {@link #LEAP_DIST} far on Callisto. The legs
         * stay the same elsewhere, so under more gravity (a leaper brought home by ship) it is only a short hop.
         */
        @Override
        protected void executeRidersJump(float amount, Vec3 input) {
            double vy = LowGravity.jumpStrength(Math.max(1.5, LEAP_HEIGHT * amount), CALLISTO_G);
            double speed = input.z > 0 ? Leap.speed(LEAP_DIST * amount, 0, vy, CALLISTO_G) : 0;
            leap = Vec3.directionFromRotation(0, this.getYRot()).scale(speed);
            leapTicks = 0;
            this.setDeltaMovement(leap.x, vy, leap.z);
            this.needsSync = true;
        }

        @Override
        protected void tickRidden(Player controller, Vec3 riddenInput) {
            super.tickRidden(controller, riddenInput);
            if (leap == null) return;
            // keep the leap's speed: air drag would cut it short (as PhobosMob.Leaper)
            if (++leapTicks > 3 && (this.onGround() || this.horizontalCollision || this.isInWater())) leap = null;
            else this.setDeltaMovement(leap.x, this.getDeltaMovement().y, leap.z);
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && this.walkAnimation.isMoving() && this.onGround() && this.random.nextInt(3) == 0) this.spawnSprintParticle();
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<CraterLeaper>("main", 4,
                    test -> test.setAndContinue(!this.onGround() && !this.isInWater() ? AIR : test.isMoving() ? WALK : IDLE)));
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.CAMEL_AMBIENT;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.CAMEL_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.CAMEL_DEATH;
        }
    }
}
