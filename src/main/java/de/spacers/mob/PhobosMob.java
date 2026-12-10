package de.spacers.mob;

import java.util.EnumSet;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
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
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/**
 * The life of Phobos and Deimos (docs/planeten/phobos-kreaturen.md): the peaceful glow moth. Breathes the vacuum
 * (tag {@code can_breathe_under_water}) and stands the cold like the Mars creatures.
 */
public final class PhobosMob {
    private PhobosMob() {}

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
