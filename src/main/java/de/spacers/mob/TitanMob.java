package de.spacers.mob;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;
import com.mojang.serialization.Codec;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.world.Titan;
import de.spacers.world.TitanDensity;
import de.spacers.world.TitanTerrain;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.entity.PartEntity;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

/**
 * The life of Titan (docs/planeten/titan-kreaturen.md), where the air carries and the sea does not: the dune skiff (a living sailing boat to ride), the
 * samara (a maple seed that cuts), the magic island (a raft of foam with strings for whoever walks on the sea bed), the canyon piper (bagpipes whose
 * breath lifts one out of the canyon) and the spark train (six arches of melted sand). None breathes (tag {@code can_breathe_under_water}).
 */
public final class TitanMob {
    /** Round the harbour only its spawner's. */
    private static final int HARBOUR = 140;

    private TitanMob() {}

    // --- spawning ---

    /** Every 5 seconds round each player on Titan, each kind in its own land; the two hunters of the open are rarer by day. */
    public static void tick(LevelTickEvent.Post e) {
        if (!(e.getLevel() instanceof ServerLevel level) || level.dimension() != Titan.DIMENSION || level.getGameTime() % 100 != 0 || !level.getGameRules().get(GameRules.SPAWN_MOBS)) return;
        RandomSource r = level.getRandom();
        long salt = TitanDensity.salt(level.getChunkSource().randomState());
        boolean night = level.getSkyDarken() >= 4, monsters = level.getDifficulty() != Difficulty.PEACEFUL && level.getGameRules().get(GameRules.SPAWN_MONSTERS);
        for (ServerPlayer p : level.players()) {
            // from high above, none of those below would count as near
            if (p.isSpectator() || Math.hypot(p.getX() - TitanTerrain.HARBOUR_X, p.getZ() - TitanTerrain.HARBOUR_Z) < HARBOUR || p.getY() > TitanTerrain.at(p.getBlockX(), p.getBlockZ(), salt).top() + 40) continue;
            if (r.nextInt(4) == 0 && JupiterMob.near(level, DuneSkiff.class, p, 96) == 0) spawn(level, p, salt, Content.DUNE_SKIFF.get(), 3 + r.nextInt(3));
            if (JupiterMob.near(level, CanyonPiper.class, p, 80) == 0) spawn(level, p, salt, Content.CANYON_PIPER.get(), 1);
            if (!monsters) continue;
            if (r.nextInt(2) == 0 && JupiterMob.near(level, MagicIsland.class, p, 80) == 0) spawn(level, p, salt, Content.MAGIC_ISLAND.get(), 1);
            if (r.nextInt(night ? 4 : 20) == 0 && JupiterMob.near(level, Samara.class, p, 80) == 0) spawn(level, p, salt, Content.SAMARA.get(), 2 + r.nextInt(3));
            if (r.nextInt(night ? 3 : 20) == 0 && JupiterMob.near(level, SparkTrain.class, p, 80) == 0) spawn(level, p, salt, Content.SPARK_TRAIN.get(), 1);
        }
    }

    /** Tries a few columns 28 to 56 blocks from the player for the ground this kind lives on; {@code count} of them beside each other. */
    private static void spawn(ServerLevel level, Player player, long salt, EntityType<? extends Mob> type, int count) {
        RandomSource r = level.getRandom();
        for (int i = 0; i < 16 && count > 0; i++) {
            double a = r.nextDouble() * Math.PI * 2, d = 28 + r.nextDouble() * 28;
            int x = Mth.floor(player.getX() + d * Math.cos(a)), z = Mth.floor(player.getZ() + d * Math.sin(a));
            if (!home(type, x, z, salt)) continue;
            for (; count > 0; count--, x += 3 + r.nextInt(3), z += r.nextInt(7) - 3) {
                if (!level.getChunkSource().hasChunk(x >> 4, z >> 4)) return;
                TitanTerrain.Column c = TitanTerrain.at(x, z, salt);
                Mob mob = type.create(level, EntitySpawnReason.NATURAL);
                if (mob == null) return;
                double y = type == Content.SAMARA.get() ? c.top() + 24 + r.nextInt(8) : type == Content.MAGIC_ISLAND.get() ? c.level() : c.height();
                mob.snapTo(x + 0.5, y, z + 0.5, r.nextFloat() * 360, 0);
                if (level.noCollision(mob)) level.addFreshEntity(mob); // the land may have been changed since
            }
        }
    }

    /** Whether a column of Titan is where the kind lives: dunes, deep methane, the bed of a canyon; a samara comes down anywhere. */
    static boolean home(EntityType<?> type, int x, int z, long salt) {
        TitanTerrain.Column c = TitanTerrain.at(x, z, salt);
        if (type == Content.SAMARA.get()) return true;
        boolean island = type == Content.MAGIC_ISLAND.get(), piper = type == Content.CANYON_PIPER.get();
        if (island ? c.level() - c.height() < MagicIsland.DEEP : piper ? !c.wet() || TitanTerrain.canyon(x, z) > -4 : c.region() != TitanTerrain.DUNES || c.wet()) return false;
        for (int dx = -3; dx <= 3; dx += 3) {
            for (int dz = -3; dz <= 3; dz += 3) {
                TitanTerrain.Column n = TitanTerrain.at(x + dx, z + dz, salt);
                if (island ? n.level() - n.height() < 3 : Math.abs(n.height() - c.height()) > 2) return false;
            }
        }
        return true;
    }

    // --- dune skiff ---

    /**
     * Dune skiff: sails before the wind along the dunes, in small herds, and leaps from their crests. Tamed with sugar it carries a rider: fast along the
     * dunes (east and west), slowly across them, and every block uphill costs it speed. Without wind of Titan's kind it only crawls. Asleep, with its
     * sail folded, at night and when its rider has left it.
     */
    public static class DuneSkiff extends PathfinderMob implements GeoEntity {
        /** Blocks a tick along the dunes; the share of it across them, and off Titan; speed won each tick; share of the speed each block uphill costs; a wild one's pace. */
        static final double TOP = 0.8, ACROSS = 0.35, CALM = 0.35, GAINS = 0.018, CLIMB = 0.05, EASY = 0.45;
        private static final EntityDataAccessor<Boolean> ASLEEP = SynchedEntityData.defineId(DuneSkiff.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), SAILS = RawAnimation.begin().thenLoop("move.walk"), SLEEPS = RawAnimation.begin().thenLoop("sleep");
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private boolean tame, leaping;
        /** How fast the ground has been rising under it, blocks a tick: what throws it off a crest. */
        private double lift;
        private int fright;
        private float course = Float.NaN;

        public DuneSkiff(EntityType<? extends DuneSkiff> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 30).add(Attributes.STEP_HEIGHT, 1.1).add(Attributes.KNOCKBACK_RESISTANCE, 0.8);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(ASLEEP, false);
        }

        public boolean asleep() {
            return this.entityData.get(ASLEEP);
        }

        @Override
        protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (stack.is(Items.SUGAR) && (!this.tame || this.getHealth() < this.getMaxHealth())) {
                if (this.level() instanceof ServerLevel level) {
                    stack.consume(1, player);
                    this.heal(4);
                    this.playSound(SoundEvents.HORSE_EAT, 1, 1.4f);
                    boolean won = this.tame || this.random.nextInt(3) == 0;
                    this.tame = won;
                    level.sendParticles(won ? ParticleTypes.HEART : ParticleTypes.SMOKE, this.getX(), this.getY() + 1.6, this.getZ(), 6, 0.5, 0.3, 0.5, 0.02);
                }
                return InteractionResult.SUCCESS;
            }
            if (hand != InteractionHand.MAIN_HAND || this.isVehicle() || player.isSecondaryUseActive()) return super.mobInteract(player, hand);
            if (this.level().isClientSide()) return InteractionResult.SUCCESS;
            if (this.tame) player.startRiding(this);
            else player.sendOverlayMessage(net.minecraft.network.chat.Component.translatable("entity.spacers.dune_skiff.wild"));
            return InteractionResult.SUCCESS;
        }

        /** What the wind gives it on this heading at most. */
        private double wind() {
            double along = Math.abs(Mth.sin(this.getYRot() * Mth.DEG_TO_RAD));
            return TOP * (ACROSS + (1 - ACROSS) * along) * (this.level().dimension() == Titan.DIMENSION ? 1 : CALM);
        }

        /** Turns to {@code yaw} and takes up speed, {@code throttle} of what the wind gives (0: brakes). The runner holds its line: nothing goes sideways. */
        private void drive(float yaw, double throttle) {
            this.setYRot(Mth.wrapDegrees(Mth.approachDegrees(this.getYRot(), yaw, 4)));
            this.yBodyRot = this.yHeadRot = this.getYRot();
            Vec3 dir = Vec3.directionFromRotation(0, this.getYRot()), v = this.getDeltaMovement();
            double ahead = v.x * dir.x + v.z * dir.z;
            if (this.onGround()) ahead += Mth.clamp(throttle * this.wind() - ahead, throttle > 0 ? -GAINS : -3 * GAINS, GAINS);
            this.setDeltaMovement(dir.x * ahead, v.y, dir.z * ahead);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.isVehicle()) return;
            if (this.fright > 0) this.fright--;
            boolean sleeps = this.fright == 0 && (this.tame || level.getSkyDarken() >= 4 && level.dimension() == Titan.DIMENSION);
            this.entityData.set(ASLEEP, sleeps);
            if (sleeps) {
                this.drive(this.getYRot(), 0);
                return;
            }
            if (this.tickCount % 20 == 0 || Float.isNaN(this.course)) this.plot(level);
            this.drive(this.course, this.fright > 0 ? 1 : EASY);
        }

        /** Follows the first of its herd; that one sails to and fro along the dunes and turns back at their edge. */
        private void plot(ServerLevel level) {
            DuneSkiff first = this;
            for (DuneSkiff s : level.getEntitiesOfClass(DuneSkiff.class, this.getBoundingBox().inflate(40), s -> !s.tame && s.isAlive())) if (s.getId() < first.getId()) first = s;
            if (first != this && !Float.isNaN(first.course)) {
                Vec3 to = first.position().add(Vec3.directionFromRotation(0, first.course).scale(14)).subtract(this.position()); // to where it will be, so that they do not crowd
                this.course = this.distanceToSqr(first) < 36 ? first.course : (float) (Mth.atan2(to.z, to.x) * Mth.RAD_TO_DEG) - 90;
                return;
            }
            if (Float.isNaN(this.course) || this.random.nextInt(40) == 0) this.course = (this.random.nextBoolean() ? 90 : -90) + this.random.nextInt(31) - 15;
            Vec3 ahead = this.position().add(Vec3.directionFromRotation(0, this.course).scale(24));
            boolean edge = level.dimension() == Titan.DIMENSION && TitanTerrain.at(Mth.floor(ahead.x), Mth.floor(ahead.z), TitanDensity.salt(level.getChunkSource().randomState())).region() != TitanTerrain.DUNES;
            if (this.horizontalCollision || edge) this.course = Mth.wrapDegrees(this.course + 180 + this.random.nextInt(61) - 30);
        }

        @Override
        public void tick() {
            super.tick();
            if (!this.level().isClientSide()) {
                if (this.isVehicle()) this.entityData.set(ASLEEP, false);
                return;
            }
            if (this.sailing() && this.onGround()) {
                Vec3 at = this.position().subtract(Vec3.directionFromRotation(0, this.getYRot()).scale(1.2));
                for (int s = -1; s <= 1; s++) {
                    Vec3 p = at.add(Vec3.directionFromRotation(0, this.getYRot() + 90).scale(1.3 * s));
                    this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, this.getBlockStateOn()), p.x, p.y + 0.1, p.z, 0, 0.15, 0);
                }
                if (this.tickCount % 7 == 0) this.level().playLocalSound(this, SoundEvents.SAND_HIT, this.getSoundSource(), 0.6f, 0.6f);
            }
        }

        boolean sailing() {
            return Math.hypot(this.getX() - this.xo, this.getZ() - this.zo) > 0.08;
        }

        /** Rises with the ground, is thrown off a crest as fast as it came up, and otherwise keeps its runner on the sand. */
        @Override
        public void travel(Vec3 input) {
            boolean stood = this.onGround();
            double y = this.getY();
            Vec3 v = this.getDeltaMovement();
            double fall = (v.y - this.getGravity()) * 0.973;
            if (!stood && !this.leaping && !this.level().noCollision(this, this.getBoundingBox().move(0, -1.3, 0))) fall = Math.min(fall, -0.4);
            this.setDeltaMovement(v.x, fall, v.z);
            this.move(MoverType.SELF, this.getDeltaMovement());
            double up = this.getY() - y;
            v = this.getDeltaMovement();
            if (stood) {
                this.lift = 0.8 * this.lift + 0.2 * Math.max(0, up);
                if (up > 0.3) this.setDeltaMovement(v.x * (1 - CLIMB * up), v.y, v.z * (1 - CLIMB * up));
                else if (!this.onGround() && this.lift > 0.09) {
                    this.leaping = true;
                    this.setDeltaMovement(v.x, Math.min(0.4, 1.3 * this.lift), v.z);
                    this.lift = 0;
                }
            }
            if (this.onGround() || this.getDeltaMovement().y < -0.1) this.leaping = false;
            if (this.isInLiquid()) this.setDeltaMovement(this.getDeltaMovement().multiply(0.85, 0.9, 0.85));
        }

        // riding: runs on the rider's client

        @Override
        public @Nullable LivingEntity getControllingPassenger() {
            return this.getFirstPassenger() instanceof Player p ? p : null;
        }

        @Override
        protected Vec3 getRiddenInput(Player rider, Vec3 input) {
            return new Vec3(0, 0, rider.zza > 0 ? 1 : 0);
        }

        /** Without a key it runs on; the back key brakes. */
        @Override
        protected void tickRidden(Player rider, Vec3 input) {
            super.tickRidden(rider, input);
            double now = this.getDeltaMovement().horizontalDistance();
            this.drive(rider.getYRot(), rider.zza > 0 ? 1 : rider.zza < 0 ? 0 : Math.min(1, 0.985 * now / this.wind()));
        }

        /** Astern of the mast. */
        @Override
        protected Vec3 getPassengerAttachmentPoint(Entity passenger, EntityDimensions size, float scale) {
            return new Vec3(0, 0.72, -0.5).yRot(-this.getYRot() * Mth.DEG_TO_RAD);
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        /** It does not fight back: the whole herd makes off. */
        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!super.hurtServer(level, source, amount)) return false;
            if (source.getEntity() != null && !this.tame) {
                float away = (float) (Mth.atan2(this.getZ() - source.getEntity().getZ(), this.getX() - source.getEntity().getX()) * Mth.RAD_TO_DEG) - 90;
                for (DuneSkiff s : level.getEntitiesOfClass(DuneSkiff.class, this.getBoundingBox().inflate(24), s -> !s.tame)) {
                    s.fright = 160;
                    s.course = away;
                }
            }
            return true;
        }

        @Override
        public boolean requiresCustomPersistence() {
            return super.requiresCustomPersistence() || this.tame || this.isVehicle();
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putBoolean("Tame", this.tame);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.tame = in.getBooleanOr("Tame", false);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<DuneSkiff>("main", 12, test -> test.setAndContinue(test.animatable().asleep() ? SLEEPS : test.animatable().sailing() ? SAILS : IDLE)));
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }

        @Override
        protected @Nullable SoundEvent getAmbientSound() {
            return this.asleep() ? null : SoundEvents.SNIFFER_IDLE;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.CAMEL_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.CAMEL_DEATH;
        }

        @Override
        public float getVoicePitch() {
            return 1.5f;
        }
    }

    // --- samara ---

    /**
     * Samara: a maple seed with one wing. Whirls down out of the haze in a corkscrew; the edge of its wing cuts whoever it passes. If it misses it drives its
     * thorn into the ground and is helpless for {@link #STUCK_FOR} ticks (double damage), then it screws itself up again. Under a roof it hangs asleep.
     */
    public static class Samara extends RingMob.Drifter {
        /** {@code NEAR}: from here on it can no longer turn: time enough to step aside. */
        static final double SEES = 30, HIGH = 11, WAKES = 9, NEAR = 5, REACH = 0.8;
        static final int STUCK_FOR = 60, DIVES = 80, RISES = 30, WAIT = 90;
        public static final byte GLIDE = 0, HANG = 1, DIVE = 2, STUCK = 3, RISE = 4;
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), HANGS = RawAnimation.begin().thenLoop("hang"), CUTS = RawAnimation.begin().thenLoop("dive"),
                SHAKES = RawAnimation.begin().thenLoop("stuck");
        private Vec3 way = Vec3.ZERO;
        /** So near its prey that it can no longer turn. */
        private boolean close;

        public Samara(EntityType<? extends Samara> type, Level level) {
            super(type, level, 8);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 20).add(Attributes.ATTACK_DAMAGE, 6).add(Attributes.KNOCKBACK_RESISTANCE, 0.8);
        }

        /** Free height above ({@code up}) or below it, {@code most} at the farthest. */
        private double room(boolean up, double most) {
            Vec3 from = this.getBoundingBox().getCenter(), to = from.add(0, up ? most : -most, 0);
            BlockHitResult hit = this.level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, up ? ClipContext.Fluid.NONE : ClipContext.Fluid.ANY, this));
            return hit.getType() == HitResult.Type.MISS ? most : hit.getLocation().distanceTo(from);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity t = this.hunt(level, SEES);
            switch (this.state()) {
                case HANG -> {
                    this.setDeltaMovement(Vec3.ZERO);
                    if (this.room(true, 1) > 0.9) this.setState(GLIDE); // its roof is gone
                    else if (t != null && this.distanceToSqr(t) < WAKES * WAKES) this.dive();
                }
                case DIVE -> this.cut(level, t);
                case STUCK -> {
                    this.setDeltaMovement(Vec3.ZERO);
                    if (this.clock > STUCK_FOR) this.setState(RISE);
                }
                case RISE -> {
                    steer(new Vec3(0, 0.34, 0), 0.05);
                    if (this.clock < RISES && !this.verticalCollision) return;
                    this.pause = WAIT;
                    this.setState(GLIDE);
                }
                default -> this.glide(t);
            }
        }

        private void steer(Vec3 want, double force) {
            RingMob.steer(this, want, force);
        }

        /** Circles above its prey until it has a clear way down; without any it drifts, high over the ground, or hangs itself up under a near roof. */
        private void glide(@Nullable LivingEntity t) {
            if (this.clock % 14 == 0) this.playSound(SoundEvents.BREEZE_WHIRL, t == null ? 0.7f : 1.6f, 0.7f);
            double turn = 0.05 * this.tickCount + this.getId();
            Vec3 round = new Vec3(Math.cos(turn), 0, Math.sin(turn));
            if (t == null) {
                double over = this.room(true, 5);
                if (over < 5) {
                    this.steer(new Vec3(0, 0.15, 0), 0.05);
                    if (over < 0.75) this.setState(HANG);
                    return;
                }
                this.steer(round.scale(0.12).add(0, this.room(false, 2 * HIGH) < HIGH ? 0.1 : -0.1, 0), 0.02);
                return;
            }
            Vec3 to = EuropaMob.middle(t).add(round.scale(5)).add(0, HIGH, 0).subtract(this.position());
            this.steer(to.normalize().scale(Math.min(0.4, 0.1 * to.length())), 0.04);
            boolean above = this.getY() > t.getEyeY() + 3 || this.verticalCollision;
            if (this.pause > 0 || !above || to.horizontalDistanceSqr() > 100 || !RingMob.sees(this, t)) return;
            // one after the other
            if (this.level().getEntitiesOfClass(Samara.class, this.getBoundingBox().inflate(24), s -> s.state() == DIVE).isEmpty()) this.dive();
        }

        private void dive() {
            this.playSound(SoundEvents.BREEZE_WHIRL, 2.5f, 1.2f);
            this.close = false;
            this.setState(DIVE);
        }

        /** Down in a corkscrew: aims until it is close, then it can only go on. */
        private void cut(ServerLevel level, @Nullable LivingEntity t) {
            if (this.clock % 5 == 0) this.playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1, Math.min(2, 0.8f + 0.02f * this.clock));
            if (this.clock > 2 && (this.horizontalCollision || this.verticalCollision)) {
                boolean ground = this.room(false, 1.2) < 1.2;
                this.setDeltaMovement(Vec3.ZERO);
                this.setState(ground ? STUCK : RISE);
                if (!ground) return;
                this.playSound(SoundEvents.TRIDENT_HIT_GROUND, 2, 0.7f);
                level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, level.getBlockState(this.blockPosition().below())), this.getX(), this.getY() + 0.1, this.getZ(), 30, 0.4, 0.1, 0.4, 0.1);
                return;
            }
            if (this.clock > DIVES) {
                this.setState(RISE);
                return;
            }
            Vec3 to = t == null ? Vec3.ZERO : EuropaMob.middle(t).subtract(EuropaMob.middle(this));
            if (!this.close) this.way = t == null ? new Vec3(0, -1, 0) : to.normalize();
            if (to.length() < NEAR) this.close = true;
            Vec3 side = this.way.cross(new Vec3(0, 1, 0)), a = side.lengthSqr() < 1e-3 ? new Vec3(1, 0, 0) : side.normalize(), b = this.way.cross(a);
            double turn = 0.5 * this.clock, wide = Math.min(0.3, 0.03 * to.length());
            this.steer(this.way.scale(0.52).add(a.scale(wide * Math.cos(turn))).add(b.scale(wide * Math.sin(turn))), 0.12);
            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(REACH, 0.2, REACH), e -> !(e instanceof Samara) && RingMob.prey(e) && RingMob.sees(this, e))) {
                Vec3 off = e.position().subtract(this.position()).multiply(1, 0, 1).normalize();
                if (!GanymedeMob.strike(level, this, e, (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE), new Vec3(-0.35 * off.z, 0.12, 0.35 * off.x))) continue;
                this.playSound(SoundEvents.PLAYER_ATTACK_CRIT, 1.5f, 0.8f);
                level.sendParticles(ParticleTypes.SWEEP_ATTACK, e.getX(), e.getY() + 1, e.getZ(), 1, 0, 0, 0, 0);
                this.setState(RISE);
                return;
            }
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!super.hurtServer(level, source, this.state() == STUCK ? 2 * amount : amount)) return false;
            if (this.state() == HANG && this.isAlive()) this.dive();
            return true;
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<Samara>("main", 4, test -> test.setAndContinue(switch (test.animatable().state()) {
                case HANG -> HANGS;
                case DIVE, RISE -> CUTS;
                case STUCK -> SHAKES;
                default -> IDLE;
            })));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.PARROT_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.PARROT_DEATH;
        }

        @Override
        public float getVoicePitch() {
            return 0.6f;
        }
    }

    // --- magic island ---

    /**
     * Magic island: the only thing that floats on methane. One can stand on it, and laden it makes for the nearest shore. From the four mouths under its rim
     * strings of bubbles hang down to the bottom: whoever walks into one down there is held and hauled up to the mouth. A blow frees them; up at the
     * surface the island throws them on its own back. Beaten itself it bursts, and rises again after {@link #AWAY} ticks.
     */
    public static class MagicIsland extends DungeonMob {
        /** From the middle to a string, blocks (28 pixels of the model, {@code IslandRenderer.SCALE}); how near one must come to a string; length of a string at the mouth. */
        public static final double RIM = 2.36, NEAR = 0.7, MOUTH = 1.3;
        static final double HAUL = 0.11, LADEN = 0.09, ADRIFT = 0.02;
        /** Blocks of methane it needs under it. */
        static final int DEEP = 6;
        static final int SHORE = 150, MOST = 24, AWAY = 160, FULL = 100, BURSTS = 14;
        public static final byte FLOAT = 0, FEED = 1, GONE = 2;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(MagicIsland.class, EntityDataSerializers.BYTE);
        private static final EntityDataAccessor<Byte> STRING = SynchedEntityData.defineId(MagicIsland.class, EntityDataSerializers.BYTE);
        private static final EntityDataAccessor<Float> DEPTH = SynchedEntityData.defineId(MagicIsland.class, EntityDataSerializers.FLOAT);
        private static final EntityDataAccessor<Float> PULLED = SynchedEntityData.defineId(MagicIsland.class, EntityDataSerializers.FLOAT);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), FEEDS = RawAnimation.begin().thenLoop("feed"), BURST = RawAnimation.begin().thenLoop("gone");
        private final Map<Entity, Integer> thrown = new HashMap<>();
        private @Nullable LivingEntity held;
        private @Nullable Vec3 heading;
        private int clock, rest;
        private float beaten;

        public MagicIsland(EntityType<? extends MagicIsland> type, Level level) {
            super(type, level, 12);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 50).add(Attributes.ATTACK_DAMAGE, 4).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.STEP_HEIGHT, 0);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, FLOAT);
            builder.define(STRING, (byte) 0);
            builder.define(DEPTH, 0f);
            builder.define(PULLED, 0f);
        }

        @Override
        protected void registerGoals() {}

        public byte state() {
            return this.entityData.get(STATE);
        }

        private void setState(byte state) {
            this.entityData.set(STATE, state);
            this.clock = 0;
        }

        /** How far string {@code i} hangs down, blocks. */
        public float length(int i) {
            return this.state() == GONE ? 0.6f : this.state() == FEED && this.entityData.get(STRING) == i ? this.entityData.get(PULLED) : this.entityData.get(DEPTH);
        }

        /** Where string {@code i} hangs from, from the middle: the island never turns. */
        public static Vec3 rim(int i) {
            double a = Math.PI / 4 + i * Math.PI / 2;
            return new Vec3(RIM * Math.cos(a), 0, -RIM * Math.sin(a));
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            this.clock++;
            if (this.rest > 0) this.rest--;
            if (this.beaten > 0) this.beaten -= 0.05f;
            this.thrown.entrySet().removeIf(t -> this.land(t.getKey()) || t.setValue(t.getValue() - 1) <= 0);
            if (this.tickCount % 20 == 1) this.entityData.set(DEPTH, (float) this.sound(level));
            switch (this.state()) {
                case FEED -> this.feed(level);
                case GONE -> {
                    if (this.clock > AWAY) {
                        this.setState(FLOAT);
                        this.playSound(SoundEvents.PUFFER_FISH_BLOW_UP, 3, 0.5f);
                    }
                }
                default -> {
                    if (this.rest == 0) this.fish(level);
                }
            }
            if (this.tickCount % 40 == 0 || this.heading == null) this.heading = this.steerFor(level, this.laden());
            RingMob.steer(this, this.heading.scale(this.laden() ? LADEN : ADRIFT).add(0, this.getDeltaMovement().y, 0), 0.005);
        }

        /** Down to the bottom from its waterline, {@link #MOST} blocks at the farthest. */
        private double sound(ServerLevel level) {
            BlockPos.MutableBlockPos at = this.blockPosition().mutable();
            int deep = 0;
            while (deep < MOST && !level.getFluidState(at.move(0, -1, 0)).isEmpty()) deep++;
            return deep;
        }

        /** Laden, the way to the nearest shore in sight ({@link #SHORE} blocks); else a way that stays over deep methane. */
        private Vec3 steerFor(ServerLevel level, boolean shore) {
            Vec3 best = Vec3.ZERO;
            double near = SHORE, far = shore ? SHORE : 14;
            int first = this.random.nextInt(16);
            for (int k = 0; k < 16; k++) {
                Vec3 dir = Vec3.directionFromRotation(0, 22.5f * (first + k));
                double d = 3;
                BlockPos at;
                while (d < far && level.hasChunkAt(at = BlockPos.containing(this.position().add(dir.scale(d)).add(0, shore ? -0.5 : -0.5 - DEEP / 2.0, 0))) && level.getFluidState(at).getFluidType() == Content.METHANE_TYPE.get()) d += 3;
                if (!shore) {
                    if (d >= far) return dir;
                } else if (d < near && level.hasChunkAt(BlockPos.containing(this.position().add(dir.scale(d))))) {
                    near = d;
                    best = dir;
                }
            }
            return best;
        }

        private boolean laden() {
            return !this.riders(Player.class).isEmpty();
        }

        private <T extends Entity> List<T> riders(Class<T> kind) {
            AABB box = this.getBoundingBox();
            return this.level().getEntitiesOfClass(kind, new AABB(box.minX, box.maxY - 0.05, box.minZ, box.maxX, box.maxY + 0.3, box.maxZ), e -> e != this && !e.isSpectator() && !e.isPassenger());
        }

        /** Whoever comes too near to one of its strings, down in the methane. */
        private void fish(ServerLevel level) {
            double deep = this.entityData.get(DEPTH);
            AABB under = new AABB(this.position(), this.position()).inflate(RIM + 1, 0, RIM + 1).expandTowards(0, -deep, 0);
            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, under, e -> !(e instanceof MagicIsland) && RingMob.prey(e) && !e.isPassenger() && e.getFluidHeight(Content.METHANE_TYPE.get()) > 0 && e.getY() < this.getY() - 2 && RingMob.sees(this, e))) {
                for (int i = 0; i < 4; i++) {
                    if (this.position().add(rim(i)).subtract(e.position()).horizontalDistance() > NEAR) continue;
                    this.held = e;
                    this.entityData.set(STRING, (byte) i);
                    this.entityData.set(PULLED, (float) (this.getY() - e.getY()));
                    this.setState(FEED);
                    this.playSound(SoundEvents.BUBBLE_COLUMN_WHIRLPOOL_INSIDE, 2, 0.8f);
                    e.playSound(SoundEvents.SLIME_ATTACK, 1, 0.6f);
                    return;
                }
            }
        }

        /** Hauls its catch up to the mouth and eats at them there. */
        private void feed(ServerLevel level) {
            LivingEntity e = this.held;
            if (e == null || !RingMob.prey(e) || e.isPassenger() || e.level() != level || e.distanceToSqr(this) > (MOST + 4) * (MOST + 4)) {
                this.let(false);
                return;
            }
            double pulled = Math.max(MOUTH, this.entityData.get(PULLED) - HAUL);
            this.entityData.set(PULLED, (float) pulled);
            Vec3 to = this.position().add(rim(this.entityData.get(STRING))).add(0, -pulled - 0.5 * e.getBbHeight(), 0).subtract(e.position());
            EuropaMob.drag(e, to.length() > 0.6 ? to.normalize().scale(0.6) : to);
            if (this.clock % 12 == 0) level.sendParticles(ParticleTypes.BUBBLE_POP, e.getX(), e.getY() + 1, e.getZ(), 10, 0.3, 0.6, 0.3, 0.02);
            if (pulled <= MOUTH && this.clock % 20 == 0) {
                this.playSound(SoundEvents.SLIME_SQUISH, 1.5f, 0.5f);
                GanymedeMob.strike(level, this, e, (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE), Vec3.ZERO);
            }
        }

        /** Lets go of its catch; {@code up}: with a jerk that throws them on its back. */
        private void let(boolean up) {
            LivingEntity e = this.held;
            this.held = null;
            this.rest = FULL;
            this.setState(FLOAT);
            if (e == null || !e.isAlive()) return;
            this.playSound(SoundEvents.PUFFER_FISH_BLOW_OUT, 2, 0.7f);
            if (!up) return;
            this.thrown.put(e, 60);
        }

        /** Out from under it, up, and once above its edge a push over the middle. */
        private boolean land(Entity e) {
            if (e.isRemoved()) return true;
            Vec3 in = this.position().subtract(e.position()).multiply(1, 0, 1);
            boolean over = e.getY() > this.getBoundingBox().maxY + 0.1;
            boolean under = e.getBoundingBox().inflate(0.05, 20, 0.05).intersects(this.getBoundingBox());
            EuropaMob.drag(e, over ? in.scale(0.09).add(0, 0.05, 0) : under ? in.normalize().scale(-0.2) : new Vec3(0, 0.45, 0));
            return over;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!super.hurtServer(level, source, amount)) return false;
            if (this.held != null && source.getEntity() == this.held) {
                this.let(this.entityData.get(PULLED) < 3);
                return true;
            }
            this.beaten += amount;
            if (this.beaten > BURSTS && this.state() != GONE && this.isAlive()) {
                this.let(false);
                this.beaten = 0;
                this.setState(GONE);
                this.playSound(SoundEvents.BUBBLE_COLUMN_UPWARDS_INSIDE, 3, 0.6f);
                level.sendParticles(ParticleTypes.CLOUD, this.getX(), this.getY() + 0.6, this.getZ(), 60, 1.4, 0.3, 1.4, 0.05);
            }
            return true;
        }

        /** Its waterline over the methane here, NaN without any: looks up too, for it may have gone under. */
        private double waterline() {
            BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos(this.getBlockX(), Mth.floor(this.getY() + 5), this.getBlockZ());
            for (int i = 0; i < 8; i++, at.move(0, -1, 0)) {
                FluidState f = this.level().getFluidState(at);
                if (f.getFluidType() == Content.METHANE_TYPE.get()) return at.getY() + f.getHeight(this.level(), at) - 0.12;
            }
            return Double.NaN;
        }

        @Override
        public void travel(Vec3 input) {
            double line = this.waterline() - (this.state() == GONE ? 3.5 : 0);
            Vec3 v = this.getDeltaMovement();
            double vy = Double.isNaN(line) ? v.y - this.getGravity() : Mth.clamp((line - this.getY()) * 0.15, -0.1, 0.1);
            this.setDeltaMovement(v.x, vy, v.z);
            this.move(MoverType.SELF, this.getDeltaMovement());
        }

        @Override
        public void tick() {
            super.tick();
            this.setYRot(0);
            this.yBodyRot = this.yBodyRotO = this.yHeadRot = this.yHeadRotO = 0;
            Vec3 went = new Vec3(this.getX() - this.xo, 0, this.getZ() - this.zo);
            if (this.state() != GONE && went.lengthSqr() > 1e-8 && went.lengthSqr() < 0.1)
                for (Entity e : this.riders(Entity.class)) if (e.canSimulateMovement()) e.move(MoverType.SELF, went); // those on it go with it; players on their own client
            if (this.level().isClientSide() && this.random.nextInt(3) == 0)
                this.level().addParticle(ParticleTypes.BUBBLE_POP, this.getRandomX(1), this.getY() + 0.3, this.getRandomZ(1), 0, 0.02, 0);
        }

        @Override
        public boolean canBeCollidedWith(@Nullable Entity other) {
            return this.isAlive() && this.state() != GONE;
        }

        @Override
        public boolean isPickable() {
            return super.isPickable() && this.state() != GONE;
        }

        @Override
        public boolean isPushable() {
            return false;
        }

        @Override
        protected void pushEntities() {}

        @Override
        public boolean isPushedByFluid() {
            return false;
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<MagicIsland>("main", 10, test -> test.setAndContinue(switch (test.animatable().state()) {
                case FEED -> FEEDS;
                case GONE -> BURST;
                default -> IDLE;
            })));
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.BUBBLE_COLUMN_BUBBLE_POP;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.BUBBLE_POP;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.PUFFER_FISH_BLOW_OUT;
        }

        @Override
        public float getVoicePitch() {
            return 0.5f;
        }
    }

    // --- canyon piper ---

    /**
     * Canyon piper: living bagpipes in the stream of a canyon. With someone near it breathes in (draws in whatever is about) and out: a chord, and a gust
     * straight up that carries whoever stands at it over the rim, to the side they look to. Sneaking one stays down. Struck it lowers its horns and
     * blows at whoever it was.
     */
    public static class CanyonPiper extends PathfinderMob implements GeoEntity {
        static final double HEARS = 20, DRAWS = 9, GUST = 3.2, UP = 0.75, OVER = 4;
        static final int REST = 100, IN = 60, OUT = 40, CARRIES = 140, AIMS = 7, GRIM = 18;
        public static final byte IDLE = 0, INHALE = 1, BLOW = 2, ANGRY = 3;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(CanyonPiper.class, EntityDataSerializers.BYTE);
        private static final RawAnimation SITS = RawAnimation.begin().thenLoop("misc.idle"), SWELLS = RawAnimation.begin().thenPlayAndHold("inhale"), PLAYS = RawAnimation.begin().thenPlayAndHold("blow"),
                AIMING = RawAnimation.begin().thenLoop("angry");
        /** Pitches of its horns: a fourth, a fifth and an octave over a drone. */
        private static final float[] CHORD = {0.5f, 0.67f, 0.75f, 1};
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        /** Who is on their way up, and for how many ticks more it carries them. */
        private final Map<Entity, Integer> flung = new HashMap<>();
        private int clock;
        private double rim;
        private @Nullable LivingEntity foe;

        public CanyonPiper(EntityType<? extends CanyonPiper> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 60).add(Attributes.ATTACK_DAMAGE, 5).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.MOVEMENT_SPEED, 0);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, IDLE);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        private void setState(byte state) {
            this.entityData.set(STATE, state);
            this.clock = 0;
        }

        private void chord(float volume, float high) {
            for (float p : CHORD) this.playSound(SoundEvents.NOTE_BLOCK_DIDGERIDOO.value(), volume, p * high);
        }

        private static boolean light(Entity e) {
            return e.isAlive() && !e.isPassenger() && (e instanceof ItemEntity || e instanceof LivingEntity l && !(e instanceof CanyonPiper) && RingMob.prey(l) && !l.isShiftKeyDown());
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            this.clock++;
            this.flung.entrySet().removeIf(f -> this.carry(level, f.getKey()) || f.setValue(f.getValue() - 1) <= 0);
            switch (this.state()) {
                case INHALE -> {
                    if (this.clock == 1) this.playSound(SoundEvents.BREEZE_INHALE, 3, 0.5f);
                    for (Entity e : level.getEntities(this, this.getBoundingBox().inflate(DRAWS, 4, DRAWS), CanyonPiper::light)) {
                        Vec3 in = this.position().subtract(e.position()).multiply(1, 0, 1);
                        if (in.length() > 2.4) EuropaMob.drag(e, e.getKnownMovement().add(in.normalize().scale(0.045)));
                    }
                    if (this.clock > IN) {
                        this.rim = this.rim(level);
                        this.setState(BLOW);
                    }
                }
                case BLOW -> {
                    if (this.clock % 10 == 1) this.chord(4, 1);
                    level.sendParticles(ParticleTypes.CLOUD, this.getX(), this.getY() + 5, this.getZ(), 6, 0.8, 0.5, 0.8, 0.01);
                    level.sendParticles(ParticleTypes.GUST, this.getX(), this.getY() + 6 + 0.75 * this.clock, this.getZ(), 1, 0.5, 0.5, 0.5, 0);
                    for (Entity e : level.getEntities(this, this.getBoundingBox().inflate(GUST - 1.3, 1, GUST - 1.3).expandTowards(0, 12, 0), CanyonPiper::light)) this.flung.putIfAbsent(e, CARRIES);
                    if (this.clock > OUT) this.setState(IDLE);
                }
                case ANGRY -> {
                    LivingEntity e = this.foe;
                    if (e != null) EuropaMob.face(this, e.position().subtract(this.position()), false, 30);
                    if (this.clock == AIMS && e != null && e.distanceToSqr(this) < 144) this.blast(level, e);
                    if (this.clock > GRIM) this.setState(IDLE);
                }
                default -> {
                    if (this.clock > REST && level.hasNearbyAlivePlayer(this.getX(), this.getY(), this.getZ(), HEARS)) this.breathe();
                }
            }
        }

        /** Breathes in, then out. */
        public void breathe() {
            this.setState(INHALE);
        }

        private void blast(ServerLevel level, LivingEntity e) {
            this.chord(4, 1.3f);
            Vec3 way = e.position().subtract(this.position()).multiply(1, 0, 1).normalize();
            for (int i = 2; i < 9; i++) level.sendParticles(ParticleTypes.GUST, this.getX() + way.x * i, this.getY() + 1.5, this.getZ() + way.z * i, 1, 0.2, 0.2, 0.2, 0);
            GanymedeMob.strike(level, this, e, (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE), way.scale(1.5).add(0, 0.25, 0));
        }

        /** The highest ground round about: the rim of the canyon. */
        private double rim(ServerLevel level) {
            int high = this.getBlockY();
            for (int dx = -16; dx <= 16; dx += 4)
                for (int dz = -16; dz <= 16; dz += 4) high = Math.max(high, level.getHeight(Heightmap.Types.MOTION_BLOCKING, this.getBlockX() + dx, this.getBlockZ() + dz));
            return high;
        }

        /** Up in the gust until they are clear of the rim, then over firm ground: to the nearest, if they can the way they look. True once it is done with them. */
        private boolean carry(ServerLevel level, Entity e) {
            if (!light(e) || e.level() != level || e.verticalCollision && !e.onGround()) return true; // under a roof, or they sneak: let down
            if (e.getY() < this.rim + OVER) {
                Vec3 in = this.position().subtract(e.position()).multiply(1, 0, 1);
                EuropaMob.drag(e, in.scale(in.length() > 1.5 ? 0.06 : 0).add(0, Math.min(UP, Math.max(0, e.getKnownMovement().y) + 0.12), 0));
                return false;
            }
            if (this.firm(level, e.position())) return true;
            Vec3 look = Vec3.directionFromRotation(0, e.getYRot()), best = look;
            double most = -9;
            for (int k = 0; k < 16; k++) {
                Vec3 dir = look.yRot(k * Mth.TWO_PI / 16);
                int d = 4;
                while (d < 40 && !this.firm(level, e.position().add(dir.scale(d)))) d += 4;
                if (look.dot(dir) - d / 20.0 <= most) continue;
                most = look.dot(dir) - d / 20.0;
                best = dir;
            }
            EuropaMob.drag(e, best.scale(0.55).add(0, 0.02, 0));
            return false;
        }

        /** Land about as high as the rim. */
        private boolean firm(ServerLevel level, Vec3 at) {
            return level.getHeight(Heightmap.Types.MOTION_BLOCKING, Mth.floor(at.x), Mth.floor(at.z)) > this.rim - 12;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!super.hurtServer(level, source, amount)) return false;
            if (this.state() != ANGRY && source.getEntity() instanceof LivingEntity by && RingMob.prey(by)) {
                this.foe = by;
                this.setState(ANGRY);
            }
            return true;
        }

        @Override
        public boolean isPushable() {
            return false;
        }

        @Override
        protected void pushEntities() {}

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<CanyonPiper>("main", 6, test -> test.setAndContinue(switch (test.animatable().state()) {
                case INHALE -> SWELLS;
                case BLOW -> PLAYS;
                case ANGRY -> AIMING;
                default -> SITS;
            })));
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.PUFFER_FISH_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.PUFFER_FISH_BLOW_OUT;
        }

        @Override
        public float getVoicePitch() {
            return 0.4f;
        }
    }

    // --- spark train ---

    /**
     * Spark train: up to six arches of melted sand that follow each other through the dunes. It circles its prey; charged, a spark leaps between two of its
     * arches and strikes whatever is in the way. Each arch has a life of its own ({@link #ARCH}): break one and the train falls in two. A single arch only flees.
     */
    public static class SparkTrain extends DungeonMob implements GanymedeMob.Parted {
        public static final int MOST = 6;
        static final float ARCH = 8;
        /** Blocks from arch to arch, radius of its circle, speeds. */
        static final double GAP = 1.75, ROUND = 2.9, FAST = 0.36, SLOW = 0.1, SEES = 24;
        static final int CIRCLES = 26, CHARGES = 16, WAIT = 30;
        private static final EntityDataAccessor<Byte> COUNT = SynchedEntityData.defineId(SparkTrain.class, EntityDataSerializers.BYTE);
        private static final EntityDataAccessor<Boolean> CHARGED = SynchedEntityData.defineId(SparkTrain.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), CHARGING = RawAnimation.begin().thenLoop("charge");
        private final GanymedeMob.Part[] parts = GanymedeMob.Part.of(this, MOST);
        /** Where its first arch has been, the latest first: the others run along it. On both sides. */
        private final List<Vec3> trail = new ArrayList<>();
        private float[] arches = {ARCH, ARCH, ARCH, ARCH, ARCH, ARCH};
        private double heading = Double.NaN;
        private int clock;

        public SparkTrain(EntityType<? extends SparkTrain> type, Level level) {
            super(type, level, 12);
            this.noPhysics = true;
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, MOST * ARCH).add(Attributes.ATTACK_DAMAGE, 5).add(Attributes.KNOCKBACK_RESISTANCE, 1);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(COUNT, (byte) MOST);
            builder.define(CHARGED, false);
        }

        @Override
        protected void registerGoals() {}

        public int arches() {
            return this.entityData.get(COUNT);
        }

        public boolean charged() {
            return this.entityData.get(CHARGED);
        }

        /** Where arch {@code i} stands, {@code part} of a tick on. */
        public Vec3 arch(int i, float part) {
            Vec3 at = new Vec3(Mth.lerp(part, this.xo, this.getX()), Mth.lerp(part, this.yo, this.getY()), Mth.lerp(part, this.zo, this.getZ()));
            double left = i * GAP;
            for (Vec3 to : this.trail) {
                double d = to.distanceTo(at);
                if (d >= left) return d < 1e-6 ? at : at.lerp(to, left / d);
                left -= d;
                at = to;
            }
            return at.subtract(Vec3.directionFromRotation(0, this.getYRot()).scale(left)); // just come up: straight behind
        }

        // --- moving ---

        /** Top of the ground within three blocks of {@code y}, NaN if there is none it could dive through. */
        private static double ground(Level level, double x, double y, double z) {
            BlockPos.MutableBlockPos at = BlockPos.containing(x, y + 3, z).mutable();
            for (int i = 0; i < 7; i++, at.move(0, -1, 0)) {
                boolean solid = level.getBlockState(at).isSolidRender();
                if (solid) return i == 0 ? Double.NaN : at.getY() + 1;
            }
            return Double.NaN;
        }

        /** One step on its heading, over or through the sand; false before a wall or an edge. */
        private boolean run(ServerLevel level, double speed) {
            double x = this.getX() + speed * Math.cos(this.heading), z = this.getZ() + speed * Math.sin(this.heading), y = ground(level, x, this.getY(), z);
            if (Double.isNaN(y) || Math.abs(y - this.getY()) > 2.2) return false;
            this.setPos(x, Mth.lerp(0.35, this.getY(), y), z);
            this.setYRot((float) (this.heading * Mth.RAD_TO_DEG) - 90);
            this.yBodyRot = this.yHeadRot = this.getYRot();
            return true;
        }

        private void veer(double to, double most) {
            this.heading += Mth.clamp(Math.IEEEremainder(to - this.heading, 2 * Math.PI), -most, most);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (Double.isNaN(this.heading)) this.heading = (this.getYRot() + 90) * Mth.DEG_TO_RAD;
            this.clock++;
            LivingEntity t = this.getTarget();
            if (t != null && (!RingMob.prey(t) || t.distanceToSqr(this) > 4 * SEES * SEES)) this.setTarget(t = null);
            if (t == null && this.tickCount % 10 == 0) this.setTarget(t = level.getNearestPlayer(this.getX(), this.getY(), this.getZ(), SEES, e -> e instanceof Player p && RingMob.prey(p) && RingMob.sees(this, p)));
            if (t == null) {
                this.entityData.set(CHARGED, false);
                this.veer(this.heading + 0.04 * Math.sin(0.05 * this.tickCount), 0.05);
                if (!this.run(level, SLOW)) this.heading += 2;
                return;
            }
            double dx = t.getX() - this.getX(), dz = t.getZ() - this.getZ(), far = Math.hypot(dx, dz), to = Math.atan2(dz, dx);
            if (this.arches() == 1) this.veer(to + Math.PI, 0.3); // alone it has nothing to spark with
            else if (far > ROUND + 1.5) this.veer(to - Math.asin(ROUND / far), 0.3); // in on the tangent
            else this.veer(to - Math.PI / 2 + 0.5 * (far - ROUND), 0.35);
            if (!this.run(level, FAST)) this.heading += 0.8;
            if (far > ROUND + 2.5 || this.arches() == 1) this.clock = Math.min(this.clock, 0);
            this.entityData.set(CHARGED, this.clock > CIRCLES);
            if (this.clock > CIRCLES && this.clock % 4 == 0) {
                Vec3 at = this.arch(this.random.nextInt(this.arches()), 1);
                level.sendParticles(ParticleTypes.ELECTRIC_SPARK, at.x, at.y + 0.9, at.z, 6, 0.4, 0.3, 0.4, 0.3);
                this.playSound(SoundEvents.AMETHYST_BLOCK_RESONATE, 1, 1.4f + 0.03f * (this.clock - CIRCLES));
            }
            if (this.clock > CIRCLES + CHARGES) this.spark(level, t);
        }

        /** Leaps between the two arches that have the prey most nearly between them; whoever is in its way is struck. */
        private void spark(ServerLevel level, LivingEntity t) {
            Vec3 a = this.arch(0, 1), b = this.arch(this.arches() - 1, 1);
            double best = Double.MAX_VALUE;
            for (int i = 0; i < this.arches(); i++) {
                for (int k = i + 1; k < this.arches(); k++) {
                    double off = off(t.position(), this.arch(i, 1), this.arch(k, 1));
                    if (off >= best) continue;
                    best = off;
                    a = this.arch(i, 1);
                    b = this.arch(k, 1);
                }
            }
            this.clock = -WAIT;
            this.playSound(SoundEvents.LIGHTNING_BOLT_IMPACT, 0.8f, 1.8f);
            int steps = (int) (a.distanceTo(b) * 5);
            for (int i = 0; i <= steps; i++) {
                Vec3 p = a.lerp(b, i / (double) steps);
                level.sendParticles(ParticleTypes.ELECTRIC_SPARK, p.x, p.y + 0.8 + 0.25 * Math.sin(i * 1.9), p.z, 2, 0.05, 0.12, 0.05, 0.02);
            }
            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, new AABB(a, b).inflate(1, 1.5, 1), e -> !(e instanceof SparkTrain) && RingMob.prey(e)))
                if (off(e.position(), a, b) < 0.9 && RingMob.sees(this, e)) GanymedeMob.strike(level, this, e, (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE), e.getKnownMovement().multiply(0.3, 0, 0.3));
        }

        /** How far {@code p} is from the line between two points, seen from above. */
        static double off(Vec3 p, Vec3 a, Vec3 b) {
            Vec3 ab = b.subtract(a).multiply(1, 0, 1), ap = p.subtract(a).multiply(1, 0, 1);
            double t = ab.lengthSqr() < 1e-6 ? 0 : Mth.clamp(ap.dot(ab) / ab.lengthSqr(), 0, 1);
            return ap.subtract(ab.scale(t)).length();
        }

        @Override
        public void tick() {
            Vec3 was = this.position();
            super.tick();
            if (this.trail.isEmpty() || this.trail.get(0).distanceToSqr(was) > 0.01) this.trail.add(0, was);
            double length = 0;
            for (int i = 1; i < this.trail.size(); i++) {
                length += this.trail.get(i).distanceTo(this.trail.get(i - 1));
                if (length > MOST * GAP) this.trail.subList(i + 1, this.trail.size()).clear();
            }
            for (GanymedeMob.Part p : this.parts) p.place(p.index < this.arches() ? this.arch(p.index, 1).subtract(0, 0.15, 0) : this.position(), 1.1, 1.1);
            if (!this.level().isClientSide() || this.random.nextInt(2) > 0 || this.position().distanceToSqr(was) < 1e-4) return;
            Vec3 at = this.arch(this.random.nextInt(this.arches()), 1);
            BlockPos under = BlockPos.containing(at.x, at.y - 0.4, at.z);
            this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, this.level().getBlockState(under)), at.x, at.y + 0.1, at.z, 0, 0.2, 0);
        }

        @Override
        public void travel(Vec3 input) {} // run() moves it

        @Override
        public boolean isNoGravity() {
            return true;
        }

        // --- its arches ---

        @Override
        public boolean pickable(GanymedeMob.Part part) {
            return part.index < this.arches();
        }

        @Override
        public boolean solid(GanymedeMob.Part part) {
            return false;
        }

        @Override
        public boolean hurtPart(ServerLevel level, GanymedeMob.Part part, DamageSource source, float amount) {
            int i = part.index;
            if (i >= this.arches()) return false;
            float before = this.getHealth();
            if (!super.hurtServer(level, source, Math.min(amount, this.arches[i]))) return false;
            if (source.getEntity() instanceof LivingEntity by && RingMob.prey(by)) this.setTarget(by);
            this.arches[i] -= before - this.getHealth();
            if (this.arches[i] >= 0.01 || !this.isAlive()) return true;
            if (this.arches() > 1) this.fallApart(level, i);
            else { // healed it has life left, but nothing to live in
                this.setHealth(0);
                this.die(source);
            }
            return true;
        }

        /** Struck as a whole (blasts, falls out of the world): the first arch takes it. */
        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            return amount > MOST * ARCH ? super.hurtServer(level, source, amount) : this.hurtPart(level, this.parts[0], source, amount);
        }

        /** Arch {@code i} is gone: those before it go on, those behind it are a train of their own. */
        private void fallApart(ServerLevel level, int i) {
            Vec3 at = this.arch(i, 1);
            this.playSound(SoundEvents.GLASS_BREAK, 2, 0.6f);
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, net.minecraft.world.level.block.Blocks.OBSIDIAN.defaultBlockState()), at.x, at.y + 0.5, at.z, 40, 0.5, 0.5, 0.5, 0.1);
            this.spawnAtLocation(level, new ItemStack(this.random.nextBoolean() ? Items.REDSTONE : Items.GLOWSTONE_DUST), at.subtract(this.position()));
            int behind = this.arches() - 1 - i;
            if (i > 0 && behind > 0) {
                SparkTrain rest = Content.SPARK_TRAIN.get().create(level, EntitySpawnReason.TRIGGERED);
                if (rest != null) {
                    rest.become(this, i + 1, behind);
                    rest.heading = this.heading + 2;
                    level.addFreshEntity(rest);
                }
            }
            if (i > 0) this.become(this, 0, i);
            else this.become(this, 1, behind);
        }

        /** Takes over {@code count} arches of {@code from}, the first of them its arch {@code first}. */
        private void become(SparkTrain from, int first, int count) {
            Vec3 at = from.arch(first, 1);
            List<Vec3> way = new ArrayList<>();
            for (int k = first + 1; k < from.arches(); k++) way.add(from.arch(k, 1));
            float[] left = new float[MOST];
            float sum = 0;
            for (int k = 0; k < count; k++) sum += left[k] = from.arches[first + k];
            this.arches = left;
            this.snapTo(at.x, at.y, at.z, from.getYRot(), 0);
            this.trail.clear();
            this.trail.addAll(way);
            this.entityData.set(COUNT, (byte) count);
            this.setHealth(sum);
            this.setTarget(from.getTarget());
            this.clock = -WAIT;
        }

        /** Only its arches can be hit. */
        @Override
        public boolean isPickable() {
            return false;
        }

        @Override
        public boolean isPushable() {
            return false;
        }

        @Override
        protected void pushEntities() {}

        @Override
        public boolean isMultipartEntity() {
            return true;
        }

        @Override
        public PartEntity<?>[] getParts() {
            return this.parts;
        }

        @Override
        public void recreateFromPacket(ClientboundAddEntityPacket packet) {
            super.recreateFromPacket(packet);
            GanymedeMob.Part.number(this.parts, packet);
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            List<Float> left = new ArrayList<>();
            for (int i = 0; i < this.arches(); i++) left.add(this.arches[i]);
            out.store("Arches", Codec.FLOAT.listOf(), left);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            in.read("Arches", Codec.FLOAT.listOf(1, MOST)).ifPresent(left -> {
                this.arches = new float[MOST];
                for (int i = 0; i < left.size(); i++) this.arches[i] = left.get(i);
                this.entityData.set(COUNT, (byte) left.size());
            });
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<SparkTrain>("main", 5, test -> test.setAndContinue(test.animatable().charged() ? CHARGING : IDLE)));
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.SAND_BREAK;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.GLASS_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.GLASS_BREAK;
        }

        @Override
        public float getVoicePitch() {
            return 0.7f;
        }
    }
}
