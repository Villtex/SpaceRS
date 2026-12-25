package de.spacers.mob;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;

import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.platform.BodyPart;
import de.spacers.platform.Multipart;
import de.spacers.platform.Ride;
import de.spacers.world.IoTerrain;
import de.spacers.world.IoVolcanoes;
import de.spacers.world.JovianDensity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * The life of Io (docs/planeten/io-kreaturen.md): the ground itself is alive, each kind looks like a piece of it first. The crust raft
 * (a plate on the lava lake that carries whoever feeds it), the needle walker (three needles of rock on the plain), the ember star (a lump
 * thrown out by a vent) and the cinder hoop (a tyre of cooled lava). None breathes (tag {@code can_breathe_under_water}), none burns.
 */
public final class IoMob {
    static final int RAFTS_NEAR = 3, HOOPS_NEAR = 2, STARS_NEAR = 8;

    private IoMob() {}

    // --- spawning ---

    /**
     * Every 5 seconds round each player on Io: rafts on open lava, a single needle walker on the plain, hoops on cooled lava tongues
     * (both rarer by day). Ember stars come with the eruptions ({@link EmberStar#thrown}).
     */
    public static void tick(ServerLevel level) {
        if (level.dimension() != IoVolcanoes.IO || level.getGameTime() % 100 != 0
                || !level.getGameRules().get(GameRules.SPAWN_MOBS)) return;
        RandomSource r = level.getRandom();
        long salt = JovianDensity.ioSalt(level.getChunkSource().randomState());
        boolean night = level.getSkyDarken() >= 4, monsters = level.getDifficulty() != Difficulty.PEACEFUL && level.getGameRules().get(GameRules.SPAWN_MONSTERS);
        for (ServerPlayer p : level.players()) {
            // from high above, none of those below would count as near
            if (p.isSpectator() || p.getY() > IoTerrain.at(p.getBlockX(), p.getBlockZ(), salt).height() + 40) continue;
            if (r.nextInt(2) == 0 && JupiterMob.near(level, CrustRaft.class, p, 64) < RAFTS_NEAR) spawn(level, p, salt, Content.CRUST_RAFT.get(), 20, 48);
            if (!monsters) continue;
            if (r.nextInt(night ? 2 : 10) == 0 && JupiterMob.near(level, NeedleWalker.class, p, 96) == 0) spawn(level, p, salt, Content.NEEDLE_WALKER.get(), 36, 60);
            if (r.nextInt(night ? 2 : 10) == 0 && JupiterMob.near(level, CinderHoop.class, p, 80) < HOOPS_NEAR) spawn(level, p, salt, Content.CINDER_HOOP.get(), 28, 48);
        }
    }

    /** Tries a few columns min..max blocks from the player for the ground this kind lives on. */
    private static void spawn(ServerLevel level, Player player, long salt, EntityType<? extends Mob> type, double min, double max) {
        RandomSource r = level.getRandom();
        for (int i = 0; i < 12; i++) {
            double a = r.nextDouble() * Math.PI * 2, d = min + r.nextDouble() * (max - min);
            int x = Mth.floor(player.getX() + d * Math.cos(a)), z = Mth.floor(player.getZ() + d * Math.sin(a));
            if (!home(type, x, z, salt) || !level.getChunkSource().hasChunk(x >> 4, z >> 4)) continue;
            BlockPos at = new BlockPos(x, IoTerrain.at(x, z, salt).height(), z);
            // the land may have been changed since: lava or solid ground below, air above
            if (!level.getBlockState(at).isAir() || (type == Content.CRUST_RAFT.get() ? !level.getFluidState(at.below()).is(FluidTags.LAVA) : !level.getBlockState(at.below()).isSolidRender())) continue;
            Mob mob = type.create(level, EntitySpawnReason.NATURAL);
            if (mob == null) return;
            mob.snapTo(x + 0.5, at.getY() + CrustRaft.CLEAR, z + 0.5, r.nextFloat() * 360, 0);
            if (level.noCollision(mob)) level.addFreshEntity(mob);
            return;
        }
    }

    /** Whether a column of Io is where the kind lives: a lake two blocks wide each way, level plain, or lava set outside the craters. */
    private static boolean home(EntityType<?> type, int x, int z, long salt) {
        IoTerrain.Column c = IoTerrain.at(x, z, salt);
        if (type == Content.CINDER_HOOP.get()) return c.region() != IoTerrain.PATERA && (c.ground() == IoTerrain.Ground.BASALT || c.ground() == IoTerrain.Ground.HOT);
        boolean raft = type == Content.CRUST_RAFT.get();
        if (raft ? c.ground() != IoTerrain.Ground.LAVA : c.region() != IoTerrain.PLAINS && c.region() != IoTerrain.FROST || c.ground().ordinal() >= IoTerrain.Ground.CRUST.ordinal()) return false;
        for (int dx = -2; dx <= 2; dx += 2) {
            for (int dz = -2; dz <= 2; dz += 2) {
                IoTerrain.Column n = IoTerrain.at(x + dx, z + dz, salt);
                if (raft ? n.ground() != IoTerrain.Ground.LAVA : Math.abs(n.height() - c.height()) > 1) return false;
            }
        }
        return true;
    }

    private static boolean prey(LivingEntity e) {
        return e.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(e);
    }

    /** A hit that pushes its victim by {@code push} instead of Vanilla's knockback, which throws them five blocks high in Io's gravity. */
    private static boolean strike(ServerLevel level, Mob by, LivingEntity e, float damage, Vec3 push) {
        if (!e.hurtServer(level, by.damageSources().mobAttack(by), damage)) return false;
        EuropaMob.drag(e, push);
        return true;
    }

    private static void debris(ServerLevel level, double x, double y, double z, int count, double wide, double high) {
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.IO_BASALT.get().defaultBlockState()), x, y, z, count, wide, high, wide, 0.1);
    }

    // --- crust raft ---

    /**
     * Crust raft: seven plates of basalt adrift on the lava, crawling over the crust between. Sulphur in the hand draws it to the shore, sulphur eaten
     * lets one ride it, {@link #MEAL} ticks each; it goes where its rider looks. Hungry, it glows for {@link #WARN} ticks, then goes under slowly.
     * It is solid: whoever gets off stands on it.
     */
    public static class CrustRaft extends PathfinderMob implements GeoEntity, Ride {
        static final int MEAL = 1_200, FULL = 6_000, WARN = 300;
        static final double SPEED = 0.32, CRAWL = 0.07, TEMPT = 24, FRIEND = 48;
        /** How far its flat underside stays above a block of lava's edge, so that it slides over crust lying level with the lake. */
        static final double CLEAR = 0.02;
        /** How deep it goes before it throws its rider off; how fast (blocks per tick). */
        static final double UNDER = 1.6, SINKING = 0.015;
        static final byte WILD = 0, FED = 1, HUNGRY = 2, SINK = 3;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(CrustRaft.class, EntityDataSerializers.BYTE);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), CRAWLS = RawAnimation.begin().thenLoop("move.walk"), SINKS = RawAnimation.begin().thenLoop("sink");
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private int food;
        private double sunk;
        private @Nullable UUID friend;
        private @Nullable Vec3 drift;

        public CrustRaft(EntityType<? extends CrustRaft> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 40).add(Attributes.ARMOR, 6).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.STEP_HEIGHT, 0);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, WILD);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        /** Its seams and the edges of its plates light up: flashing while it is hungry, steadily as it goes under. */
        public boolean flares() {
            return this.state() == SINK || this.state() == HUNGRY && this.tickCount / 6 % 2 == 0;
        }

        static boolean isFood(ItemStack stack) {
            return stack.is(Content.SULFUR.get());
        }

        @Override
        protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (isFood(stack) && this.food <= FULL - MEAL) {
                if (this.level() instanceof ServerLevel level) {
                    stack.consume(1, player);
                    this.food += MEAL;
                    this.friend = player.getUUID();
                    this.playSound(SoundEvents.STRIDER_EAT, 1, 0.6f);
                    level.sendParticles(ParticleTypes.HAPPY_VILLAGER, this.getX(), this.getY() + 0.7, this.getZ(), 10, 1, 0.2, 1, 0);
                }
                return InteractionResult.SUCCESS;
            }
            if (hand != InteractionHand.MAIN_HAND || this.isVehicle() || player.isSecondaryUseActive()) return super.mobInteract(player, hand);
            if (this.level().isClientSide()) return InteractionResult.SUCCESS;
            if (this.food > 0) player.startRiding(this);
            else player.sendOverlayMessage(Component.translatable("entity.spacers.crust_raft.hungry"));
            return InteractionResult.SUCCESS;
        }

        /** Not part of the AI step: that one rests while a player steers. */
        private void digest(ServerLevel level) {
            if (this.food > 0) this.food--;
            byte s = this.food > WARN ? FED : this.food > 0 ? HUNGRY : this.isVehicle() ? SINK : WILD;
            if (s != this.state()) {
                this.entityData.set(STATE, s);
                if (s >= HUNGRY) this.playSound(SoundEvents.LAVA_AMBIENT, 3, 0.5f);
            }
            if (s >= HUNGRY && this.tickCount % 20 == 0) {
                this.playSound(SoundEvents.LAVA_POP, 2, 0.6f);
                level.sendParticles(ParticleTypes.LAVA, this.getX(), this.getY() + 0.3, this.getZ(), s == SINK ? 12 : 5, 1, 0.1, 1, 0);
            }
            if (this.sunk > UNDER) this.ejectPassengers();
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.isVehicle()) return;
            if (this.carrying()) { // a moving box would slip out under their feet
                this.setDeltaMovement(this.getDeltaMovement().multiply(0, 1, 0));
                return;
            }
            Player to = level.getNearestPlayer(this.getX(), this.getY(), this.getZ(), TEMPT, p -> p instanceof Player q && (isFood(q.getMainHandItem()) || isFood(q.getOffhandItem())));
            if (to == null && this.food > 0 && this.friend != null && level.getPlayerByUUID(this.friend) instanceof Player f && f.distanceToSqr(this) < FRIEND * FRIEND) to = f;
            if (to != null) {
                this.drift = null;
                this.steer(to.distanceToSqr(this) > 6 ? to.position() : this.position(), 0.16);
                return;
            }
            if (this.drift == null || this.horizontalCollision || this.random.nextInt(300) == 0 || this.position().subtract(this.drift).horizontalDistanceSqr() < 4) this.drift = this.openLava(level);
            this.steer(this.drift, 0.03);
        }

        private void steer(Vec3 to, double speed) {
            Vec3 want = to.subtract(this.position()).multiply(1, 0, 1);
            double far = want.length();
            this.drive(far < 0.2 ? Vec3.ZERO : want.scale(Math.min(speed, far * 0.2) / far));
            if (far > 0.5) EuropaMob.face(this, want, false, 3);
        }

        /** Turns its speed a little towards the wanted one: it is heavy. */
        private void drive(Vec3 want) {
            if (!this.afloat() && want.length() > CRAWL) want = want.normalize().scale(CRAWL);
            Vec3 v = this.getDeltaMovement();
            this.setDeltaMovement(v.x + (want.x - v.x) * 0.1, v.y, v.z + (want.z - v.z) * 0.1);
        }

        private Vec3 openLava(ServerLevel level) {
            for (int i = 0; i < 6; i++) {
                Vec3 to = this.position().add(this.random.nextInt(33) - 16, 0, this.random.nextInt(33) - 16);
                BlockPos at = BlockPos.containing(to).below();
                if (level.isLoaded(at) && level.getFluidState(at).is(FluidTags.LAVA)) return to;
            }
            return this.position();
        }

        /** Someone stands on it. */
        private boolean carrying() {
            AABB box = this.getBoundingBox();
            return !this.level().getEntitiesOfClass(Player.class, new AABB(box.minX, box.maxY - 0.01, box.minZ, box.maxX, box.maxY + 0.3, box.maxZ), Player::onGround).isEmpty();
        }

        /** Where its underside floats over the lava here, NaN where there is none: looks up too, for it may have gone under. */
        private double waterline() {
            BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos(this.getBlockX(), Mth.floor(this.getY() + 2.2), this.getBlockZ());
            for (int i = 0; i < 4; i++, at.move(0, -1, 0)) {
                FluidState f = this.level().getFluidState(at);
                if (f.is(FluidTags.LAVA)) return at.getY() + f.getHeight(this.level(), at) + 1 / 9.0 + CLEAR;
            }
            return Double.NaN;
        }

        private boolean afloat() {
            return this.getY() < this.waterline() + 0.3; // false for NaN
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level() instanceof ServerLevel level) this.digest(level);
            if (this.state() == SINK) this.sunk = Math.min(UNDER + 0.2, this.sunk + SINKING);
            else this.sunk = Math.max(0, this.sunk - 2 * SINKING);
            if (this.level().isClientSide() && this.random.nextInt(20) == 0)
                this.level().addParticle(ParticleTypes.SMOKE, this.getRandomX(0.9), this.getY() + 0.3, this.getRandomZ(0.9), 0, 0.02, 0);
        }

        @Override
        public void travel(Vec3 input) {
            double line = this.waterline();
            Vec3 v = this.getDeltaMovement();
            double vy = this.afloat() ? Mth.clamp((line - this.sunk - this.getY()) * 0.3, -0.12, 0.12) : v.y - this.getGravity();
            this.setDeltaMovement(v.x, vy, v.z);
            this.move(MoverType.SELF, this.getDeltaMovement());
        }

        // riding: runs on the rider's client

        @Override
        public @Nullable LivingEntity getControllingPassenger() {
            return this.getFirstPassenger() instanceof Player p ? p : null;
        }

        @Override
        protected Vec3 getRiddenInput(Player rider, Vec3 input) {
            return new Vec3(0, 0, rider.zza > 0 ? 1 : rider.zza < 0 ? -0.4 : 0);
        }

        @Override
        protected void tickRidden(Player rider, Vec3 input) {
            super.tickRidden(rider, input);
            this.setYRot(Mth.wrapDegrees(Mth.approachDegrees(this.getYRot(), rider.getYRot(), 5)));
            this.yBodyRot = this.yHeadRot = this.getYRot();
            this.drive(Vec3.directionFromRotation(0, this.getYRot()).scale(SPEED * input.z));
        }

        /** The rider stands on it, on its own feet: sitting they would hang in the lava. */
        @Override
        protected Vec3 getPassengerAttachmentPoint(Entity passenger, EntityDimensions size, float scale) {
            return new Vec3(0, size.height() + passenger.getVehicleAttachmentPoint(this).y, 0);
        }

        @Override
        public boolean shouldRiderSit() {
            return false;
        }

        /** So that a rider can feed it. Only NeoForge has this, so no {@code @Override}; on Fabric {@code ProjectileUtilMixin}. */
        public boolean canRiderInteract() {
            return true;
        }

        @Override
        public boolean canBeCollidedWith(@Nullable Entity other) {
            return this.isAlive();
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
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        /** It does not fight back, it makes off. */
        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean hurt = super.hurtServer(level, source, amount);
            if (hurt && source.getEntity() != null) {
                Vec3 away = this.position().subtract(source.getEntity().position()).multiply(1, 0, 1).normalize();
                this.drift = this.position().add(away.scale(20));
                if (!this.isVehicle()) this.setDeltaMovement(away.x * 0.3, this.getDeltaMovement().y, away.z * 0.3);
            }
            return hurt;
        }

        @Override
        public boolean requiresCustomPersistence() {
            return super.requiresCustomPersistence() || this.food > 0 || this.isVehicle();
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("Food", this.food);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.food = in.getIntOr("Food", 0);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<CrustRaft>("main", 12, test -> test.setAndContinue(test.animatable().state() == SINK ? SINKS : test.isMoving() ? CRAWLS : IDLE)));
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.BASALT_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.BASALT_BREAK;
        }
    }

    // --- needle walker ---

    /**
     * Needle walker: three needles of rock and a core hung between their tops. Quite still until someone walks through; then one needle after the other
     * is lifted and driven into the ground where its prey stands. Only the core takes full damage, and it hangs out of reach: hack off a needle
     * ({@link #NEEDLE_HEALTH}) and the walker topples to that side, its core on the ground for {@link #DOWN} ticks.
     */
    public static class NeedleWalker extends DungeonMob implements Multipart {
        static final double WAKES = 2.4, REACH = 3.4, LOSES = 32;
        static final int NEEDLE_HEALTH = 12, PAUSE = 14, CALM = 100;
        /** What a needle passes on of its wounds. */
        static final float NUMB = 0.15f;
        /** A stab, in ticks from its start: lifted over the target, driven in, stuck till, back in its place. */
        public static final int LIFT = 12, STRIKE = 15, STUCK = 32, BACK = 44;
        /** The target is followed for so long, then the spot is fixed. */
        private static final int AIMS = 5;
        /** Toppling, lying, getting up. */
        static final int FALLS = 10, DOWN = 110, RISES = 30;
        /** The model (tools/textures.py): needles from the middle and the height of the core (blocks), knot of the sinews (pixels). */
        private static final double RADIUS = 22 / 16.0, CORE_AT = 81 / 16.0, LIES = 70 / 16.0;
        public static final byte STILL = 0, WALK = 1, STAB = 2, FALL = 3, RISE = 4;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(NeedleWalker.class, EntityDataSerializers.BYTE);
        /** The needle that stabs or is gone. */
        private static final EntityDataAccessor<Byte> NEEDLE = SynchedEntityData.defineId(NeedleWalker.class, EntityDataSerializers.BYTE);
        /** Where it stabs, from its own position. */
        private static final EntityDataAccessor<Vector3fc> AIM = SynchedEntityData.defineId(NeedleWalker.class, EntityDataSerializers.VECTOR3);
        private static final RawAnimation STANDS = RawAnimation.begin().thenLoop("still"), IDLE = RawAnimation.begin().thenLoop("misc.idle"), WALKS = RawAnimation.begin().thenLoop("move.walk");
        private static final RawAnimation[] TOPPLES = new RawAnimation[3], GETS_UP = new RawAnimation[3];
        static {
            for (int i = 0; i < 3; i++) {
                TOPPLES[i] = RawAnimation.begin().thenPlayAndHold("fall_" + i);
                GETS_UP[i] = RawAnimation.begin().thenPlayAndHold("rise_" + i);
            }
        }
        private static final int CORE = -1;
        private final Part[] parts = {new Part(this, 0), new Part(this, 1), new Part(this, 2), new Part(this, CORE)};
        private final float[] wounds = new float[3];
        private int clock, pause, calm;

        /** A place it can be hit: a needle, or its core. */
        public static final class Part extends BodyPart<NeedleWalker> {
            final int needle;
            private final EntityDimensions size;

            Part(NeedleWalker walker, int needle) {
                super(walker);
                this.needle = needle;
                this.size = needle == CORE ? EntityDimensions.scalable(0.9f, 0.9f) : EntityDimensions.scalable(0.75f, 5);
                this.refreshDimensions();
            }

            @Override
            protected void defineSynchedData(SynchedEntityData.Builder data) {}

            @Override
            protected void readAdditionalSaveData(ValueInput in) {}

            @Override
            protected void addAdditionalSaveData(ValueOutput out) {}

            /** Still, it is all stone; toppled, its needles lie flat. */
            @Override
            public boolean isPickable() {
                byte s = this.getParent().state();
                return this.getParent().isAlive() && (this.needle == CORE ? s != STILL : s < FALL);
            }

            @Override
            public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
                return this.getParent().hurtPart(level, this, source, amount);
            }

            @Override
            public boolean is(Entity other) {
                return this == other || this.getParent() == other;
            }

            @Override
            public EntityDimensions getDimensions(Pose pose) {
                return this.size;
            }

            @Override
            public boolean shouldBeSaved() {
                return false;
            }
        }

        public NeedleWalker(EntityType<? extends NeedleWalker> type, Level level) {
            super(type, level, 15);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 45).add(Attributes.ATTACK_DAMAGE, 8).add(Attributes.MOVEMENT_SPEED, 0.23)
                    .add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.STEP_HEIGHT, 1.1).add(Attributes.FOLLOW_RANGE, 24);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, STILL);
            builder.define(NEEDLE, (byte) 0);
            builder.define(AIM, new Vector3f());
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        public int needle() {
            return this.entityData.get(NEEDLE);
        }

        private void setState(byte state) {
            this.entityData.set(STATE, state);
            this.clock = 0;
        }

        @Override
        public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
            super.onSyncedDataUpdated(data);
            if (data.equals(STATE)) this.clock = 0;
        }

        @Override
        protected void registerGoals() {
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        }

        // --- where its needles and core are (both sides) ---

        /** Foot of a needle in the model, in pixels: x and z as in tools/textures.py, the front is -z. */
        public static double footX(int i) {
            return 16 * RADIUS * Math.sin(2 * Math.PI * i / 3);
        }

        public static double footZ(int i) {
            return -16 * RADIUS * Math.cos(2 * Math.PI * i / 3);
        }

        private static Vec3 foot(int i, float yaw) {
            return VentKraken.toWorld(-footX(i) / 16, 0, footZ(i) / 16, yaw);
        }

        /** How far the needle that stabs is out of its place {@code part} of the way into this tick, in blocks along the world's axes. */
        public Vec3 thrust(float part, float yaw) {
            if (this.state() != STAB) return Vec3.ZERO;
            Vec3 way = new Vec3(this.entityData.get(AIM)).subtract(foot(this.needle(), yaw));
            double[] s = stroke(this.clock + part);
            return new Vec3(way.x * s[0], way.y * s[0] + s[1], way.z * s[0]);
        }

        /** The course of a stab: how much of the way to its target (0..1) and how high over it (blocks) the needle is after {@code t} ticks. */
        static double[] stroke(double t) {
            if (t < LIFT) return new double[] {smooth(t / LIFT), 1.7 * smooth(t / LIFT)};
            if (t < STRIKE) return new double[] {1, 1.7 - 2.1 * Mth.square((t - LIFT) / (STRIKE - LIFT))};
            if (t < STUCK) return new double[] {1, -0.4};
            if (t < BACK) return new double[] {1 - smooth((t - STUCK) / (BACK - STUCK)), -0.4 * (1 - (t - STUCK) / (BACK - STUCK)) + 0.8 * Math.sin(Math.PI * (t - STUCK) / (BACK - STUCK))};
            return new double[] {0, 0};
        }

        private static double smooth(double v) {
            return v * v * (3 - 2 * v);
        }

        private void placeParts() {
            for (Part p : parts) {
                Vec3 at;
                if (p.needle != CORE) {
                    at = foot(p.needle, this.yBodyRot).scale(0.85); // they lean inwards
                    if (this.state() == STAB && p.needle == this.needle()) at = at.add(this.thrust(0, this.yBodyRot));
                } else if (this.state() == FALL || this.state() == RISE && this.clock < RISES / 2) {
                    Vec3 lies = foot(this.needle(), this.yBodyRot).scale(LIES / RADIUS);
                    double down = this.state() == RISE ? 1 : Math.min(1, this.clock / (double) FALLS);
                    at = new Vec3(lies.x * down, down < 1 ? CORE_AT * (1 - down * down) : this.floor(lies), lies.z * down);
                } else {
                    at = new Vec3(0, CORE_AT - 0.42, 0);
                }
                p.setOldPosAndRot();
                p.setPos(this.position().add(at));
            }
        }

        /** Height of the ground, from its own feet, where the core comes down: at most two blocks up or down. */
        private double floor(Vec3 at) {
            for (int dy = 2; dy >= -2; dy--) {
                BlockPos p = BlockPos.containing(this.getX() + at.x, this.getY() + dy - 0.5, this.getZ() + at.z);
                if (!this.level().getBlockState(p).getCollisionShape(this.level(), p).isEmpty()) return p.getY() + 1 - this.getY();
            }
            return 0;
        }

        @Override
        public void recreateFromPacket(ClientboundAddEntityPacket packet) {
            super.recreateFromPacket(packet);
            for (int i = 0; i < parts.length; i++) parts[i].setId(packet.getId() + i + 1); // as the server's counter did (VentKraken)
        }

        @Override
        public boolean isMultipartEntity() {
            return true;
        }

        @Override
        public BodyPart<?>[] getParts() {
            return parts;
        }

        /** Its parts are hit, not the empty space between the needles. */
        @Override
        public boolean isPickable() {
            return false;
        }

        // --- behaviour ---

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity t = this.getTarget();
            if (t != null && (!prey(t) || t.distanceToSqr(this) > LOSES * LOSES)) this.setTarget(t = null);
            switch (this.state()) {
                case STILL -> {
                    if (t == null) t = this.between(level);
                    if (t != null) this.wake(t);
                }
                case STAB -> this.stab(level, t);
                case FALL -> {
                    if (this.clock == FALLS) this.crash(level);
                    if (this.clock >= FALLS + DOWN) this.setState(RISE);
                }
                case RISE -> {
                    if (this.clock < RISES) break;
                    wounds[this.needle()] = 0;
                    this.pause = PAUSE;
                    this.setState(WALK);
                }
                default -> this.walk(level, t);
            }
            if (this.state() == WALK) return;
            this.getNavigation().stop();
            this.setDeltaMovement(this.getDeltaMovement().multiply(0, 1, 0));
            this.yBodyRot = this.yHeadRot = this.getYRot(); // its needles stay where they are
        }

        /** Someone who walks between its needles. */
        private @Nullable LivingEntity between(ServerLevel level) {
            return level.getNearestPlayer(this.getX(), this.getY(), this.getZ(), 6, p -> p instanceof Player q && prey(q) && q.position().subtract(this.position()).horizontalDistance() < WAKES);
        }

        private void wake(LivingEntity t) {
            this.setTarget(t);
            this.pause = 3;
            this.calm = 0;
            this.setState(WALK);
            this.playSound(SoundEvents.GRINDSTONE_USE, 1.5f, 0.5f);
            debris((ServerLevel) this.level(), this.getX(), this.getY() + 0.3, this.getZ(), 60, 1.2, 0.2);
        }

        private void walk(ServerLevel level, @Nullable LivingEntity t) {
            if (this.pause > 0) this.pause--;
            if (t == null) {
                this.getNavigation().stop();
                t = this.between(level);
                if (t != null) this.setTarget(t);
                else if (++this.calm > CALM && this.onGround()) this.setState(STILL);
                return;
            }
            this.calm = 0;
            double d = t.position().subtract(this.position()).horizontalDistance();
            if (d < REACH && Math.abs(t.getY() - this.getY()) < 3) {
                this.getNavigation().stop();
                if (this.pause == 0) {
                    this.aim(t);
                    this.setState(STAB);
                    this.playSound(SoundEvents.GRINDSTONE_USE, 1.2f, 0.7f);
                }
            } else if (this.tickCount % 10 == 0) {
                this.getNavigation().moveTo(t, 1);
            }
        }

        /** Takes the needle nearest to the target. */
        private void aim(LivingEntity t) {
            Vec3 to = t.position().subtract(this.position());
            if (to.horizontalDistance() > REACH + 0.6) to = to.scale((REACH + 0.6) / to.horizontalDistance());
            int best = 0;
            for (int i = 1; i < 3; i++) if (foot(i, this.yBodyRot).distanceToSqr(to) < foot(best, this.yBodyRot).distanceToSqr(to)) best = i;
            if (this.state() != STAB) this.entityData.set(NEEDLE, (byte) best); // once lifted it stays that one
            this.entityData.set(AIM, new Vec3(to.x, this.floor(to), to.z).toVector3f());
        }

        private void stab(ServerLevel level, @Nullable LivingEntity t) {
            if (this.clock <= AIMS && t != null) this.aim(t);
            Vec3 at = this.position().add(new Vec3(this.entityData.get(AIM)));
            if (this.clock < STRIKE) level.sendParticles(ParticleTypes.SMALL_FLAME, at.x, at.y + 0.1, at.z, 2, 0.35, 0, 0.35, 0); // here it comes down
            if (this.clock == STRIKE) {
                level.playSound(null, at.x, at.y, at.z, SoundEvents.POINTED_DRIPSTONE_LAND, SoundSource.HOSTILE, 3, 0.5f);
                debris(level, at.x, at.y + 0.2, at.z, 50, 0.4, 0.2);
                for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, new AABB(at.x - 0.7, at.y - 1, at.z - 0.7, at.x + 0.7, at.y + 2, at.z + 0.7), v -> v != this && prey(v)))
                    strike(level, this, e, (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE), e.position().subtract(at).multiply(1, 0, 1).normalize().scale(0.25).add(0, 0.08, 0));
            }
            if (this.clock >= BACK) {
                this.pause = PAUSE;
                this.setState(WALK);
            }
        }

        /** Its whole length comes down on the side of the lost needle. */
        private void crash(ServerLevel level) {
            Vec3 dir = foot(this.needle(), this.yBodyRot).normalize();
            Set<LivingEntity> hit = new HashSet<>();
            for (double d = 1; d < 5.5; d += 0.9) {
                Vec3 at = this.position().add(dir.scale(d));
                debris(level, at.x, at.y + 0.2, at.z, 20, 0.6, 0.1);
                hit.addAll(level.getEntitiesOfClass(LivingEntity.class, AABB.ofSize(at.add(0, 0.8, 0), 1.6, 1.6, 1.6), v -> v != this && prey(v)));
            }
            for (LivingEntity e : hit) strike(level, this, e, 4, Vec3.ZERO);
            this.playSound(SoundEvents.ANVIL_LAND, 1.5f, 0.4f);
        }

        /** The core feels every blow; a needle takes its own wounds and passes little on, until it breaks. */
        boolean hurtPart(ServerLevel level, Part part, DamageSource source, float amount) {
            if (source.getEntity() == null || source.getEntity() == this || !part.isPickable()) return false; // blasts without a hand behind them count once, on the walker
            if (this.state() == STILL && source.getEntity() instanceof LivingEntity by && prey(by)) this.wake(by);
            if (part.needle == CORE) return super.hurtServer(level, source, amount);
            level.playSound(null, part.blockPosition(), SoundEvents.BASALT_BREAK, SoundSource.HOSTILE, 1.5f, 0.7f);
            debris(level, part.getX(), part.getY() + 1.4, part.getZ(), 12, 0.3, 0.4);
            super.hurtServer(level, source, amount * NUMB);
            wounds[part.needle] += amount;
            if (wounds[part.needle] >= NEEDLE_HEALTH && this.isAlive()) this.topple(level, part);
            return true;
        }

        private void topple(ServerLevel level, Part part) {
            this.entityData.set(NEEDLE, (byte) part.needle);
            this.setState(FALL);
            this.playSound(SoundEvents.DEEPSLATE_BREAK, 3, 0.4f);
            debris(level, part.getX(), part.getY() + 2.4, part.getZ(), 120, 0.4, 1.5);
        }

        /** A group of rocks does not vanish before one's eyes. */
        @Override
        public boolean removeWhenFarAway(double distanceSqr) {
            return distanceSqr > 96 * 96;
        }

        /** Straight at the walker: blasts, fire, commands; a sword that sweeps past its needles does not count. */
        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            return !source.is(DamageTypes.PLAYER_ATTACK) && super.hurtServer(level, source, amount);
        }

        @Override
        public void tick() {
            super.tick();
            this.clock++;
            this.placeParts();
            if (!this.level().isClientSide() || this.state() == STILL) return;
            Part core = parts[3];
            if (this.random.nextInt(6) == 0) this.level().addParticle(ParticleTypes.FLAME, core.getRandomX(0.6), core.getRandomY(), core.getRandomZ(0.6), 0, 0.01, 0);
        }

        @Override
        public boolean isPushable() {
            return false;
        }

        @Override
        protected void pushEntities() {}

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<NeedleWalker>("main", 4, test -> test.setAndContinue(switch (test.animatable().state()) {
                case STILL -> STANDS;
                case FALL -> TOPPLES[test.animatable().needle()];
                case RISE -> GETS_UP[test.animatable().needle()];
                case STAB -> IDLE;
                default -> test.isMoving() ? WALKS : IDLE;
            })));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.BLAZE_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.DEEPSLATE_BREAK;
        }

        @Override
        public float getVoicePitch() {
            return 0.5f;
        }
    }

    // --- ember star ---

    /**
     * Ember star: falls from the sky in an eruption and lies among the lumps, folded up as one. Someone near makes it unfold, come cartwheeling and hang
     * on: its prey burns until they hit it. Its heat runs out ({@link #HEAT}); cold it is a star of stone that the first blow shatters.
     */
    public static class EmberStar extends DungeonMob {
        static final double WAKES = 5, LEAP = 4.5;
        /** Heat it lands with; awake it loses one a tick, folded one in four. Then so long a stone. */
        static final int HEAT = 1_200, STONE_TIME = 1_200, OPENS = 12, HOLD = 100, PAUSE = 40, LEAP_TIME = 12;
        public static final byte LUMP = 0, OPEN = 1, WHEEL = 2, CLING = 3, STONE = 4;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(EmberStar.class, EntityDataSerializers.BYTE);
        private static final EntityDataAccessor<Integer> HOST = SynchedEntityData.defineId(EmberStar.class, EntityDataSerializers.INT);
        private static final EntityDimensions ON_EDGE = EntityDimensions.scalable(1, 1.7f);
        private static final RawAnimation FOLDED = RawAnimation.begin().thenLoop("closed"), IDLE = RawAnimation.begin().thenLoop("misc.idle"), WHEELS = RawAnimation.begin().thenLoop("move.walk"),
                CLINGS = RawAnimation.begin().thenLoop("cling"), DEAD = RawAnimation.begin().thenLoop("stone");
        private int heat = HEAT, clock, pause;
        /** Thrown out by a vent and still in the air; leaping, with this speed over the ground. */
        private boolean thrown;
        private @Nullable Vec3 leap;

        public EmberStar(EntityType<? extends EmberStar> type, Level level) {
            super(type, level, 6);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 18).add(Attributes.ATTACK_DAMAGE, 4)
                    .add(Attributes.MOVEMENT_SPEED, 0.34).add(Attributes.STEP_HEIGHT, 1.1).add(Attributes.KNOCKBACK_RESISTANCE, 0.6).add(Attributes.FOLLOW_RANGE, 20);
        }

        /** One of the lumps an eruption throws (VenusVolcanoes.bomb) is a star; false if there are enough of them or no monsters here. */
        public static boolean thrown(ServerLevel level, Vec3 from, Vec3 speed) {
            if (level.getDifficulty() == Difficulty.PEACEFUL || !level.getGameRules().get(GameRules.SPAWN_MONSTERS)
                    || level.getEntitiesOfClass(EmberStar.class, new AABB(BlockPos.containing(from)).inflate(96)).size() >= STARS_NEAR) return false;
            EmberStar star = Content.EMBER_STAR.get().create(level, EntitySpawnReason.EVENT);
            if (star == null) return false;
            star.snapTo(from.x, from.y, from.z, level.getRandom().nextInt(4) * 90, 0);
            star.setDeltaMovement(speed);
            star.thrown = true;
            return level.addFreshEntity(star);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, LUMP);
            builder.define(HOST, -1);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        private void setState(byte state) {
            this.entityData.set(STATE, state);
            this.entityData.set(HOST, -1);
            this.clock = 0;
            this.leap = null;
        }

        /** Whom it hangs on. */
        public @Nullable Entity host() {
            int id = this.entityData.get(HOST);
            return id < 0 ? null : this.level().getEntity(id);
        }

        @Override
        public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
            super.onSyncedDataUpdated(data);
            if (!data.equals(STATE)) return;
            this.refreshDimensions();
            this.noPhysics = this.state() == CLING; // on its host it goes through walls with them
        }

        @Override
        protected EntityDimensions getDefaultDimensions(Pose pose) {
            return this.state() == WHEEL ? ON_EDGE : super.getDefaultDimensions(pose);
        }

        @Override
        protected void registerGoals() {
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            this.clock++;
            if (this.pause > 0) this.pause--;
            byte s = this.state();
            if (s == STONE) {
                if (this.clock > STONE_TIME) this.crumble(level);
                return;
            }
            if (this.thrown) return;
            if (s != LUMP || this.tickCount % 4 == 0) this.heat--;
            if (this.heat <= 0) {
                this.getNavigation().stop();
                if (s == CLING) this.letGo();
                this.setState(STONE);
                this.playSound(SoundEvents.LAVA_EXTINGUISH, 1, 0.8f);
                level.sendParticles(ParticleTypes.LARGE_SMOKE, this.getX(), this.getY() + 0.5, this.getZ(), 15, 0.4, 0.3, 0.4, 0.02);
                return;
            }
            LivingEntity t = this.getTarget();
            if (t == null || !prey(t)) this.setTarget(t = level.getNearestPlayer(this.getX(), this.getY(), this.getZ(), s == LUMP ? WAKES : 16, p -> p instanceof Player q && prey(q) && this.hasLineOfSight(q)));
            switch (s) {
                case LUMP -> {
                    if (t == null || !this.onGround()) break;
                    this.setState(OPEN);
                    this.playSound(SoundEvents.MAGMA_CUBE_SQUISH, 1.5f, 0.6f);
                }
                case OPEN -> {
                    if (this.clock > OPENS && t != null) this.setState(WHEEL);
                    else if (t == null && this.clock > 100) this.setState(LUMP);
                }
                case CLING -> {
                    if (!(this.host() instanceof LivingEntity on) || !prey(on) || on.isInWater() || this.clock > HOLD) this.letGo();
                    else if (this.clock % 20 == 0) on.igniteForSeconds(3);
                }
                default -> this.wheel(level, t);
            }
        }

        private void wheel(ServerLevel level, @Nullable LivingEntity t) {
            if (t == null) {
                this.setState(OPEN);
                return;
            }
            if (this.pause == 0 && this.getBoundingBox().inflate(0.25).intersects(t.getBoundingBox())) {
                boolean hurt = strike(level, this, t, (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE), t.getDeltaMovement());
                this.setState(hurt ? CLING : WHEEL);
                if (hurt) {
                    this.entityData.set(HOST, t.getId());
                    this.getNavigation().stop();
                    t.igniteForSeconds(4);
                    this.playSound(SoundEvents.MAGMA_CUBE_SQUISH, 1.5f, 0.9f);
                } else {
                    this.pause = PAUSE;
                }
                return;
            }
            Vec3 to = t.position().subtract(this.position());
            if (this.leap != null) {
                if (this.onGround() && this.clock > 2) this.leap = null;
                else this.setDeltaMovement(this.leap.x, this.getDeltaMovement().y, this.leap.z);
            } else if (this.pause == 0 && this.onGround() && to.horizontalDistance() < LEAP && to.horizontalDistance() > 1.5 && Math.abs(to.y) < 2) {
                // a flat leap that takes LEAP_TIME ticks, whatever the gravity
                this.leap = to.scale(1.0 / LEAP_TIME);
                this.setDeltaMovement(this.leap.x, 0.5 * this.getGravity() * LEAP_TIME + Math.max(0, to.y) / LEAP_TIME + 0.05, this.leap.z);
                this.clock = 0;
                this.playSound(SoundEvents.MAGMA_CUBE_JUMP, 1, 1.2f);
            } else if (this.pause > 0) { // knocked off: rolls away first
                Vec3 away = this.position().subtract(to.multiply(1, 0, 1).normalize().scale(4));
                if (this.pause % 10 == 0) this.getNavigation().moveTo(away.x, away.y, away.z, 1);
            } else if (this.tickCount % 5 == 0) {
                this.getNavigation().moveTo(t, 1);
            }
        }

        private void letGo() {
            Entity on = this.host();
            this.setState(WHEEL);
            this.pause = PAUSE;
            if (on == null) return;
            Vec3 off = Vec3.directionFromRotation(0, on instanceof LivingEntity l ? l.yBodyRot : on.getYRot());
            Vec3 to = on.position().add(off.scale(1.2)).add(0, 0.3, 0);
            this.setPos(this.level().noCollision(this, ON_EDGE.makeBoundingBox(to)) ? to : on.position());
            this.setDeltaMovement(off.scale(0.4).add(0, 0.15, 0));
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean hurt = super.hurtServer(level, source, this.state() == STONE ? this.getMaxHealth() * 10 : amount);
            if (hurt && this.isAlive() && this.state() == CLING) this.letGo();
            return hurt;
        }

        private void crumble(ServerLevel level) {
            debris(level, this.getX(), this.getY() + 0.4, this.getZ(), 40, 0.4, 0.3);
            this.playSound(SoundEvents.BASALT_BREAK, 1, 0.8f);
            this.discard();
        }

        @Override
        public void die(DamageSource source) {
            super.die(source);
            if (this.level() instanceof ServerLevel level) debris(level, this.getX(), this.getY() + 0.4, this.getZ(), this.state() == STONE ? 60 : 15, 0.4, 0.3);
        }

        @Override
        public void tick() {
            super.tick();
            if (this.state() == CLING && this.host() instanceof LivingEntity on) { // both sides: no lag behind its host
                Vec3 f = Vec3.directionFromRotation(0, on.yBodyRot);
                double out = on.getBbWidth() / 2 + 0.15;
                this.setPos(on.getX() + f.x * out, on.getY() + on.getBbHeight() * 0.2, on.getZ() + f.z * out);
                this.setYRot(on.yBodyRot);
                this.yBodyRot = this.yHeadRot = on.yBodyRot;
                this.setDeltaMovement(Vec3.ZERO);
            }
            if (!this.level().isClientSide() || this.state() == STONE) return;
            boolean flies = this.state() == LUMP && this.getDeltaMovement().lengthSqr() > 0.05;
            if (flies || this.random.nextInt(this.state() == LUMP ? 30 : 4) == 0) {
                this.level().addParticle(ParticleTypes.FLAME, this.getRandomX(0.5), this.getRandomY(), this.getRandomZ(0.5), 0, 0.01, 0);
                if (flies) this.level().addAlwaysVisibleParticle(ParticleTypes.LARGE_SMOKE, this.getX(), this.getY() + 0.5, this.getZ(), 0, 0, 0);
            }
        }

        @Override
        public void travel(Vec3 input) {
            if (this.state() == CLING) return;
            if (!this.thrown || !(this.level() instanceof ServerLevel level)) {
                super.travel(this.state() == WHEEL ? input : Vec3.ZERO);
                return;
            }
            // in flight like the other lumps (falling blocks): no drag that would drop it back into the vent
            this.move(MoverType.SELF, this.getDeltaMovement());
            Vec3 v = this.getDeltaMovement();
            this.setDeltaMovement(v.x * 0.98, (v.y - 0.04) * 0.98, v.z * 0.98);
            if (this.isInLava()) this.discard(); // back in the melt
            if (!this.onGround()) return;
            this.thrown = false;
            this.setDeltaMovement(Vec3.ZERO);
            level.sendParticles(ParticleTypes.LAVA, this.getX(), this.getY() + 0.3, this.getZ(), 12, 0.5, 0.3, 0.5, 0);
            level.sendParticles(ParticleTypes.EXPLOSION, true, true, this.getX(), this.getY() + 0.5, this.getZ(), 2, 0.5, 0.3, 0.5, 0);
            this.playSound(SoundEvents.GENERIC_EXPLODE.value(), 3, 0.8f);
        }

        /** The spawner of the observatory works in any light. */
        @Override
        public boolean checkSpawnRules(LevelAccessor level, EntitySpawnReason reason) {
            return true;
        }

        @Override
        public boolean isPushable() {
            return this.state() != CLING && super.isPushable();
        }

        @Override
        protected void pushEntities() {
            if (this.state() != CLING) super.pushEntities();
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("Heat", this.heat);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.heat = in.getIntOr("Heat", HEAT);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<EmberStar>("main", 5, test -> test.setAndContinue(switch (test.animatable().state()) {
                case OPEN -> IDLE;
                case WHEEL -> WHEELS;
                case CLING -> CLINGS;
                case STONE -> DEAD;
                default -> FOLDED;
            })));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.MAGMA_CUBE_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.BASALT_BREAK;
        }
    }

    // --- cinder hoop ---

    /**
     * Cinder hoop: a tyre that rolls its prey down in a straight line. Who steps aside sees it run out like a coin and lie flat for {@link #FLAT_TIME} ticks.
     */
    public static class CinderHoop extends DungeonMob {
        static final double SPEED = 0.5, FAR = 18;
        static final int WINDS_UP = 14, STEERS = 16, SPINS = 30, FLAT_TIME = 60, GETS_UP = 12, PAUSE = 30;
        public static final byte ROLL = 0, CHARGE = 1, SPIN = 2, FLAT = 3, UP = 4;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(CinderHoop.class, EntityDataSerializers.BYTE);
        private static final EntityDimensions LYING = EntityDimensions.scalable(1.9f, 0.65f);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), ROLLS = RawAnimation.begin().thenLoop("move.walk"), COIN = RawAnimation.begin().thenPlayAndHold("spin"),
                LIES = RawAnimation.begin().thenLoop("flat"), STANDS_UP = RawAnimation.begin().thenPlayAndHold("up");
        private final Set<LivingEntity> hit = new HashSet<>();
        private int clock, pause;
        private double run;
        private Vec3 way = Vec3.ZERO;
        /** Client: how far it has turned (radians), last tick and now. */
        private float turnedO, turned;

        public CinderHoop(EntityType<? extends CinderHoop> type, Level level) {
            super(type, level, 10);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 28).add(Attributes.ATTACK_DAMAGE, 6)
                    .add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.KNOCKBACK_RESISTANCE, 0.8).add(Attributes.STEP_HEIGHT, 1.1).add(Attributes.FOLLOW_RANGE, 28);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, ROLL);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        public float turned(float part) {
            return Mth.lerp(part, this.turnedO, this.turned);
        }

        private void setState(byte state) {
            this.entityData.set(STATE, state);
            this.clock = 0;
        }

        @Override
        public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
            super.onSyncedDataUpdated(data);
            if (data.equals(STATE)) this.refreshDimensions();
        }

        @Override
        protected EntityDimensions getDefaultDimensions(Pose pose) {
            return this.state() == FLAT ? LYING : super.getDefaultDimensions(pose);
        }

        @Override
        protected void registerGoals() {
            this.goalSelector.addGoal(0, new FloatGoal(this));
            this.goalSelector.addGoal(6, new RandomStrollGoal(this, 0.8));
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
            this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            this.clock++;
            if (this.pause > 0) this.pause--;
            LivingEntity t = this.getTarget();
            switch (this.state()) {
                case CHARGE -> this.charge(level, t);
                case SPIN -> this.rest(SPINS, FLAT);
                case FLAT -> this.rest(FLAT_TIME, UP);
                case UP -> this.rest(GETS_UP, ROLL);
                default -> {
                    if (t == null || !t.isAlive() || this.pause > 0) return;
                    if (t.distanceToSqr(this) < FAR * FAR && this.onGround() && this.hasLineOfSight(t)) {
                        this.getNavigation().stop();
                        this.way = t.position().subtract(this.position()).multiply(1, 0, 1).normalize();
                        this.hit.clear();
                        this.run = 0;
                        this.setState(CHARGE);
                        this.playSound(SoundEvents.GRINDSTONE_USE, 1.5f, 1.4f);
                    } else if (this.tickCount % 10 == 0) {
                        this.getNavigation().moveTo(t, 1);
                    }
                }
            }
        }

        private void rest(int time, byte next) {
            this.getNavigation().stop();
            this.setDeltaMovement(this.getDeltaMovement().multiply(0.6, 1, 0.6));
            if (this.clock == 1 && next == UP) this.playSound(SoundEvents.ANVIL_LAND, 0.8f, 0.6f);
            if (this.clock >= time) this.setState(next);
        }

        /** Draws back a little, then rolls straight on; it can hardly steer, and only at first. */
        private void charge(ServerLevel level, @Nullable LivingEntity t) {
            this.getNavigation().stop();
            if (t != null && this.clock < WINDS_UP + STEERS) {
                Vec3 to = t.position().subtract(this.position()).multiply(1, 0, 1).normalize();
                double turn = this.clock < WINDS_UP ? 1 : 0.06;
                if (to.dot(this.way) > 0 || turn == 1) this.way = this.way.lerp(to, turn).normalize();
            }
            EuropaMob.face(this, this.way, false, 30);
            boolean draws = this.clock < WINDS_UP;
            Vec3 v = this.way.scale(draws ? -0.06 : SPEED);
            this.setDeltaMovement(v.x, this.getDeltaMovement().y, v.z);
            if (draws) return;
            this.run += SPEED;
            if (this.clock % 4 == 0) debris(level, this.getX(), this.getY() + 0.1, this.getZ(), 4, 0.2, 0.05);
            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(0.25, 0, 0.25), e -> e != this && !(e instanceof CinderHoop) && prey(e))) {
                if (!this.hit.add(e)) continue;
                Vec3 off = e.position().subtract(this.position());
                double side = Math.signum(off.x * -this.way.z + off.z * this.way.x) * 0.45;
                if (strike(level, this, e, (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE), new Vec3(this.way.x * 0.5 - this.way.z * side, 0.25, this.way.z * 0.5 + this.way.x * side))) this.playSound(SoundEvents.ANVIL_LAND, 1, 1.3f);
            }
            boolean past = t == null || t.position().subtract(this.position()).dot(this.way) < -4;
            boolean wall = this.horizontalCollision && this.clock > WINDS_UP + 2;
            if (!wall && !past && this.run < FAR + 8) return;
            this.pause = PAUSE;
            this.setState(wall || this.hit.isEmpty() ? SPIN : ROLL);
            if (wall) this.setDeltaMovement(this.way.scale(-0.2));
        }

        @Override
        public void tick() {
            super.tick();
            if (!this.level().isClientSide()) return;
            this.turnedO = this.turned;
            double dx = this.getX() - this.xo, dz = this.getZ() - this.zo;
            Vec3 f = Vec3.directionFromRotation(0, this.yBodyRot);
            if (this.state() == ROLL || this.state() == CHARGE) this.turned += (float) (dx * f.x + dz * f.z); // its radius is one block
            if (this.random.nextInt(this.state() == CHARGE ? 1 : 12) == 0)
                this.level().addParticle(this.state() == CHARGE ? ParticleTypes.FLAME : ParticleTypes.SMOKE, this.getRandomX(0.5), this.getRandomY(), this.getRandomZ(0.5), 0, 0.02, 0);
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<CinderHoop>("main", 2, test -> test.setAndContinue(switch (test.animatable().state()) {
                case SPIN -> COIN;
                case FLAT -> LIES;
                case UP -> STANDS_UP;
                default -> test.isMoving() ? ROLLS : IDLE;
            })));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.BASALT_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.BASALT_BREAK;
        }

        @Override
        public float getVoicePitch() {
            return 0.7f;
        }
    }
}
