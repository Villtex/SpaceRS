package de.spacers.mob;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.world.Europa;
import de.spacers.world.EuropaDensity;
import de.spacers.world.EuropaTerrain;
import net.minecraft.core.BlockPos;
import net.minecraft.core.UUIDUtil;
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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.fish.WaterAnimal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LightBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import org.jspecify.annotations.Nullable;

/**
 * The life of Europa's ocean (docs/planeten/europa-kreaturen.md), five body plans of their own: the lantern jelly (a string of
 * lights, lies round a diver who feeds it), the vent crab (a chimney on two claws), the echo hunter (umbrella and spear, finds
 * only what moves), the rift eel (a jack-in-the-box under thin ice) and the plume colony (a bed of pipes that snaps). The
 * swimmers steer themselves through the open water instead of finding paths. All live in water and stand the cold (tag
 * {@code can_breathe_under_water}).
 */
public final class EuropaMob {
    /** Top of the open water (the ice skin is its topmost block); echo hunters keep below DEEP. */
    static final int SEA = EuropaTerrain.SEA, DEEP = 45;
    static final int JELLIES_NEAR = 8, CRABS_NEAR = 3, COLONIES_NEAR = 4;

    private EuropaMob() {}

    // --- spawning ---

    /**
     * Every 5 seconds round each player in Europa's water: jellies in strings of 3 to 5, single echo hunters in the deep, crabs and
     * colonies on the vent fields; on the ice a rift eel under a skin of thin ice.
     */
    public static void tick(LevelTickEvent.Post e) {
        if (!(e.getLevel() instanceof ServerLevel level) || level.dimension() != Europa.DIMENSION || level.getGameTime() % 100 != 0
                || !level.getGameRules().get(GameRules.SPAWN_MOBS)) return;
        RandomSource r = level.getRandom();
        long salt = EuropaDensity.salt(level.getChunkSource().randomState());
        for (ServerPlayer player : level.players()) {
            if (player.isSpectator()) continue;
            boolean diving = player.getY() < SEA - 4;
            if (diving && r.nextInt(2) == 0 && JupiterMob.near(level, LanternJelly.class, player, 48) < JELLIES_NEAR) {
                BlockPos at = around(player, r, 16, 36, (int) Mth.clamp(player.getY() + r.nextInt(24) - 12, -10, 60));
                for (int i = 3 + r.nextInt(3); i > 0; i--) spawn(level, Content.LANTERN_JELLY.get(), at.offset(r.nextInt(9) - 4, r.nextInt(5) - 2, r.nextInt(9) - 4));
            }
            if (level.getDifficulty() == Difficulty.PEACEFUL || !level.getGameRules().get(GameRules.SPAWN_MONSTERS)) continue;
            if (player.getY() < DEEP + 10 && r.nextInt(4) == 0 && JupiterMob.near(level, EchoHunter.class, player, 64) < 2)
                spawn(level, Content.ECHO_HUNTER.get(), around(player, r, 28, 44, (int) Mth.clamp(player.getY() + r.nextInt(20) - 10, -10, DEEP)));
            if (diving && JupiterMob.near(level, VentCrab.class, player, 48) < CRABS_NEAR) onVents(level, player, r, salt, Content.VENT_CRAB.get());
            if (diving && JupiterMob.near(level, PlumeColony.class, player, 48) < COLONIES_NEAR) onVents(level, player, r, salt, Content.PLUME_COLONY.get());
            if (player.getY() > SEA - 16 && JupiterMob.near(level, RiftEel.class, player, 48) < 2) {
                for (int i = 0; i < 12; i++) { // a random spot rarely has thin ice
                    BlockPos at = around(player, r, 12, 32, SEA - 3);
                    if (EuropaTerrain.at(at.getX(), at.getZ(), salt).ice() != EuropaTerrain.Ice.SKIN || !Europa.thin(level, at.atY(SEA - 1))) continue;
                    spawn(level, Content.RIFT_EEL.get(), at);
                    break;
                }
            }
        }
    }

    /** Tries a few columns near the player for the floor of a vent field, beside the chimneys. */
    private static void onVents(ServerLevel level, Player player, RandomSource r, long salt, EntityType<? extends Mob> type) {
        for (int i = 0; i < 6; i++) {
            BlockPos at = around(player, r, 14, 44, 0);
            if (!EuropaTerrain.onVentField(at.getX(), at.getZ(), salt)) continue;
            spawn(level, type, at.atY(EuropaTerrain.at(at.getX(), at.getZ(), salt).floor()));
            return;
        }
    }

    private static BlockPos around(Entity player, RandomSource r, double min, double max, int y) {
        double a = r.nextDouble() * Math.PI * 2, d = min + r.nextDouble() * (max - min);
        return BlockPos.containing(player.getX() + d * Math.cos(a), y, player.getZ() + d * Math.sin(a));
    }

    private static void spawn(ServerLevel level, EntityType<? extends Mob> type, BlockPos at) {
        if (!level.getChunkSource().hasChunk(at.getX() >> 4, at.getZ() >> 4) || !level.getBlockState(at).is(Blocks.WATER)) return;
        Mob mob = type.create(level, EntitySpawnReason.NATURAL);
        if (mob == null) return;
        mob.snapTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5, level.getRandom().nextFloat() * 360, 0);
        if (level.noCollision(mob)) level.addFreshEntity(mob);
    }

    // --- swimming ---

    /** Turns the mob's speed towards a point; it faces where it goes, nose up or down too if {@code pitch}. */
    static void steer(Mob mob, Vec3 to, double speed, double turn, boolean pitch) {
        Vec3 want = to.subtract(mob.position());
        double far = want.length();
        want = far < 0.1 ? Vec3.ZERO : want.scale(Math.min(speed, far * 0.3) / far);
        Vec3 v = mob.getDeltaMovement();
        v = v.add(want.subtract(v).scale(turn));
        mob.setDeltaMovement(v);
        if (v.horizontalDistanceSqr() > 4e-4) face(mob, v, pitch, 8);
    }

    static void face(Mob mob, Vec3 way, boolean pitch, float step) {
        mob.setYRot(Mth.wrapDegrees(Mth.approachDegrees(mob.getYRot(), (float) (Mth.atan2(way.z, way.x) * Mth.RAD_TO_DEG) - 90, step)));
        mob.yBodyRot = mob.yHeadRot = mob.getYRot();
        mob.setXRot(pitch ? Mth.approachDegrees(mob.getXRot(), (float) -(Mth.atan2(way.y, way.horizontalDistance()) * Mth.RAD_TO_DEG), step) : 0);
    }

    static Vec3 middle(Entity e) {
        return e.getBoundingBox().getCenter();
    }

    /** Sets a held or pushed entity's speed; players move themselves, so they are told. */
    static void drag(Entity e, Vec3 v) {
        e.setDeltaMovement(v);
        e.syncVelocity = true;
        e.resetFallDistance();
    }

    /** A hunter of the open water: own steering (no drag, no paths), sinks only out of the water, looks where it swims. */
    abstract static class Swimmer extends DungeonMob {
        Swimmer(EntityType<? extends Swimmer> type, Level level, int xp) {
            super(type, level, xp);
            this.setPathfindingMalus(PathType.WATER, 0);
            this.lookControl = new LookControl(this) {
                @Override
                public void tick() {
                    // steer() turns it; Vanilla's would level its nose every tick
                }
            };
        }

        @Override
        protected void registerGoals() {
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        }

        @Override
        public void travel(Vec3 input) {
            if (this.isInWater()) this.move(MoverType.SELF, this.getDeltaMovement());
            else super.travel(input);
        }

        @Override
        public boolean isNoGravity() {
            return this.isInWater() || super.isNoGravity();
        }

        @Override
        public boolean isPushedByFluid() {
            return false;
        }

        @Override
        public boolean checkSpawnRules(LevelAccessor level, EntitySpawnReason reason) {
            return true;
        }

        @Override
        public boolean checkSpawnObstruction(LevelReader level) {
            return level.isUnobstructed(this);
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }
    }

    // --- lantern jelly ---

    /**
     * Lantern jelly: a string of twelve lanterns drifting as a corkscrew. Glow ink or glowstone dust tempts it; fed, it lies round the
     * diver as a ring for {@link #GLOW_TIME} ticks and really lights the water (a light block that moves along). In the kraken's ink it goes dark.
     */
    public static class LanternJelly extends WaterAnimal implements GeoEntity {
        static final int GLOW_TIME = 4800;
        static final double TEMPT = 10, LOST = 32;
        private static final EntityDataAccessor<Integer> DIVER = SynchedEntityData.defineId(LanternJelly.class, EntityDataSerializers.INT);
        private static final EntityDataAccessor<Boolean> DARK = SynchedEntityData.defineId(LanternJelly.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), SWIM = RawAnimation.begin().thenLoop("move.walk"),
                RING = RawAnimation.begin().thenLoop("ring");
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private @Nullable UUID diver;
        private int glow, dark;
        /** Where its light block is now; kept in the save so that no light is left behind. */
        private @Nullable BlockPos lit;
        private @Nullable Vec3 drift, wet;

        public LanternJelly(EntityType<? extends LanternJelly> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 16).add(Attributes.MOVEMENT_SPEED, 0.1);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(DIVER, -1);
            builder.define(DARK, false);
        }

        static boolean food(ItemStack stack) {
            return stack.is(Items.GLOW_INK_SAC) || stack.is(Items.GLOWSTONE_DUST);
        }

        public boolean isDark() {
            return this.entityData.get(DARK);
        }

        /** The diver it lies round, null while it swims free. */
        public @Nullable Entity diver() {
            int id = this.entityData.get(DIVER);
            return id < 0 ? null : this.level().getEntity(id);
        }

        /** The kraken's ink puts it out for a while. */
        void douse(int ticks) {
            this.dark = ticks;
        }

        @Override
        protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (!food(stack) || this.diver() != null) return super.mobInteract(player, hand);
            if (this.level() instanceof ServerLevel level) {
                stack.consume(1, player);
                this.diver = player.getUUID();
                this.glow = GLOW_TIME;
                this.playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 1.5f, 1.2f);
                level.sendParticles(ParticleTypes.GLOW, this.getX(), this.getY() + 1.5, this.getZ(), 20, 0.5, 1, 0.5, 0.02);
            }
            return InteractionResult.SUCCESS;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.dark > 0) this.dark--;
            this.entityData.set(DARK, this.dark > 0);
            if (this.glow > 0) this.glow--;
            Player to = this.diver == null ? null : level.getPlayerByUUID(this.diver);
            if (this.diver != null && (this.glow == 0 || to == null && this.glow < GLOW_TIME - 200 || to != null && (!to.isAlive() || to.distanceToSqr(this) > LOST * LOST))) {
                this.diver = null;
                to = null;
            }
            boolean ring = to != null && to.isInWater() && !to.isSpectator() && (this.diver() != null || to.distanceToSqr(this) < 9);
            if (ring && this.isInWater()) this.wet = this.position();
            else if (!ring && this.diver() != null && !this.isInWater() && this.wet != null) this.setPos(this.wet); // the diver climbs out: it stays in the water
            this.entityData.set(DIVER, ring ? to.getId() : -1);
            this.shine(level, ring && this.dark == 0 ? to.blockPosition().above() : null);
            if (ring) return;
            if (to != null) { // catches up with its diver, or waits in the water for them
                if (to.isInWater()) steer(this, to.position(), 0.35, 0.2, false);
                else this.setDeltaMovement(this.getDeltaMovement().scale(0.8));
                return;
            }
            Player tempting = level.getNearestPlayer(this.getX(), this.getY(), this.getZ(), TEMPT, p -> p instanceof Player q && (food(q.getMainHandItem()) || food(q.getOffhandItem())));
            if (tempting != null) {
                if (tempting.distanceToSqr(this) > 5) steer(this, tempting.position(), 0.12, 0.1, false);
                else this.setDeltaMovement(this.getDeltaMovement().scale(0.8));
                return;
            }
            if (this.drift == null || this.random.nextInt(200) == 0 || this.position().distanceToSqr(this.drift) < 2)
                this.drift = openWater(level, this, 12, 5);
            steer(this, this.drift, 0.045, 0.05, false);
        }

        /** Moves its light to a block of open water, or puts it out (null). */
        private void shine(ServerLevel level, @Nullable BlockPos to) {
            if (to != null && !to.equals(this.lit) && !level.getBlockState(to).is(Blocks.WATER)) to = null;
            if (to != null && to.equals(this.lit) || to == null && this.lit == null) return;
            if (this.lit != null && level.getBlockState(this.lit).is(Blocks.LIGHT)) level.setBlock(this.lit, Blocks.WATER.defaultBlockState(), Block.UPDATE_CLIENTS);
            this.lit = to;
            if (to == null || !level.getFluidState(to).isSource()) {
                this.lit = null;
                return;
            }
            level.setBlock(to, Blocks.LIGHT.defaultBlockState().setValue(LightBlock.WATERLOGGED, true), Block.UPDATE_CLIENTS);
        }

        @Override
        public void remove(RemovalReason reason) {
            if (reason.shouldDestroy() && this.level() instanceof ServerLevel level) this.shine(level, null);
            super.remove(reason);
        }

        @Override
        public void tick() {
            super.tick();
            Entity round = this.diver();
            if (round != null) { // both sides: no lag behind the diver
                this.setPos(round.getX(), round.getY() + round.getBbHeight() * 0.5, round.getZ());
                this.setDeltaMovement(Vec3.ZERO);
            }
            if (this.level().isClientSide() && !this.isDark() && this.random.nextInt(6) == 0)
                this.level().addParticle(ParticleTypes.GLOW, this.getRandomX(0.9), this.getRandomY(), this.getRandomZ(0.9), 0, 0, 0);
        }

        @Override
        public boolean requiresCustomPersistence() {
            return this.glow > 0;
        }

        /** Round a diver it is out of the way: no clicks, hits or pushes land on it. */
        @Override
        public boolean isPickable() {
            return this.entityData.get(DIVER) < 0 && super.isPickable();
        }

        @Override
        public boolean isPushable() {
            return this.entityData.get(DIVER) < 0 && super.isPushable();
        }

        @Override
        protected void pushEntities() {}

        @Override
        public void travel(Vec3 input) {
            if (this.isInWater()) this.move(MoverType.SELF, this.getDeltaMovement());
            else super.travel(input);
        }

        @Override
        public boolean isNoGravity() {
            return this.isInWater() || super.isNoGravity();
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("Glow", this.glow);
            if (this.diver != null) out.store("Diver", UUIDUtil.CODEC, this.diver);
            if (this.lit != null) out.store("Lit", BlockPos.CODEC, this.lit);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.glow = in.getIntOr("Glow", 0);
            this.diver = in.read("Diver", UUIDUtil.CODEC).orElse(null);
            this.lit = in.read("Lit", BlockPos.CODEC).orElse(null);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<LanternJelly>("main", 20, test -> test.setAndContinue(test.animatable().diver() != null ? RING : test.isMoving() ? SWIM : IDLE)));
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.GLOW_SQUID_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.GLOW_SQUID_DEATH;
        }
    }

    /** A point of open water near a swimmer, for drifting. */
    static Vec3 openWater(ServerLevel level, Mob mob, int wide, int high) {
        for (int i = 0; i < 6; i++) {
            Vec3 to = mob.position().add(mob.getRandom().nextInt(2 * wide + 1) - wide, mob.getRandom().nextInt(2 * high + 1) - high, mob.getRandom().nextInt(2 * wide + 1) - wide);
            BlockPos at = BlockPos.containing(to);
            if (level.isLoaded(at) && level.getBlockState(at).is(Blocks.WATER) && level.getBlockState(at.above(3)).is(Blocks.WATER) && level.getBlockState(at.below(2)).is(Blocks.WATER)) return to;
        }
        return mob.position();
    }

    // --- vent crab ---

    /**
     * Vent crab: grazes round its chimney on the vent field. Whoever comes within {@link #NEAR} blocks gets its nozzle claw: after
     * {@link #AIM} ticks a jet of hot water along a fixed line (step aside) that burns and throws upwards. Hurt, it shuts itself behind its shield.
     */
    public static class VentCrab extends DungeonMob {
        static final double NEAR = 8, REACH = 7;
        static final int AIM = 20, JET_TIME = 20, PAUSE = 50, SHUT = 40, SHUT_ARMOUR = 12;
        static final byte FREE = 0, JET = 1, GUARD = 2;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(VentCrab.class, EntityDataSerializers.BYTE);
        private static final Identifier SHELL = Identifier.fromNamespaceAndPath(SpaceRS.MODID, "shut_shell");
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), WALK = RawAnimation.begin().thenLoop("move.walk"),
                AIMING = RawAnimation.begin().thenLoop("jet"), SHUTTING = RawAnimation.begin().thenLoop("guard");
        private int clock, pause;
        private Vec3 way = Vec3.ZERO;
        private boolean struck;

        public VentCrab(EntityType<? extends VentCrab> type, Level level) {
            super(type, level, 10);
            this.setPathfindingMalus(PathType.WATER, 0);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 30).add(Attributes.ATTACK_DAMAGE, 5).add(Attributes.ARMOR, 8)
                    .add(Attributes.MOVEMENT_SPEED, 0.16).add(Attributes.WATER_MOVEMENT_EFFICIENCY, 1).add(Attributes.STEP_HEIGHT, 1.1)
                    .add(Attributes.KNOCKBACK_RESISTANCE, 0.8).add(Attributes.FOLLOW_RANGE, 16);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, FREE);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        private void setState(byte state) {
            this.entityData.set(STATE, state);
            this.clock = 0;
            this.struck = false;
            var armour = this.getAttribute(Attributes.ARMOR);
            if (state == GUARD) armour.addOrUpdateTransientModifier(new AttributeModifier(SHELL, SHUT_ARMOUR, AttributeModifier.Operation.ADD_VALUE));
            else armour.removeModifier(SHELL);
        }

        @Override
        protected void registerGoals() {
            this.goalSelector.addGoal(6, new RandomStrollGoal(this, 0.7, 60));
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
            this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 5, true, false, (t, level) -> t.distanceToSqr(this) < NEAR * NEAR));
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            this.clock++;
            if (this.pause > 0) this.pause--;
            LivingEntity t = this.getTarget();
            switch (this.state()) {
                case GUARD -> {
                    this.getNavigation().stop();
                    if (this.clock > SHUT) this.setState(FREE);
                }
                case JET -> {
                    this.getNavigation().stop();
                    this.jet(level, t);
                }
                default -> {
                    if (t == null || !t.isAlive()) return;
                    if (t.distanceToSqr(this) > REACH * REACH || !this.hasLineOfSight(t)) {
                        if (this.tickCount % 10 == 0) this.getNavigation().moveTo(t, 1.2);
                    } else if (this.pause == 0) {
                        this.setState(JET);
                        this.playSound(SoundEvents.LAVA_AMBIENT, 1.5f, 0.6f);
                    }
                }
            }
        }

        private Vec3 nozzle() {
            Vec3 f = Vec3.directionFromRotation(0, this.yBodyRot);
            return this.position().add(f.x * 1.2 - f.z * 0.6, 1.1, f.z * 1.2 + f.x * 0.6);
        }

        private void jet(ServerLevel level, @Nullable LivingEntity t) {
            if (this.clock < AIM) {
                if (t != null) {
                    face(this, t.position().subtract(this.position()), false, 12);
                    this.way = middle(t).subtract(this.nozzle()).normalize();
                }
                Vec3 n = this.nozzle();
                if (this.clock % 3 == 0) level.sendParticles(ParticleTypes.SMOKE, n.x, n.y, n.z, 3, 0.1, 0.1, 0.1, 0.01);
                return;
            }
            if (this.clock == AIM) this.playSound(SoundEvents.BUBBLE_COLUMN_UPWARDS_INSIDE, 2, 0.7f);
            Vec3 n = this.nozzle();
            for (double d = 0; d < REACH; d += 1.4) {
                Vec3 p = n.add(this.way.scale(d + this.random.nextDouble()));
                level.sendParticles(ParticleTypes.BUBBLE, p.x, p.y, p.z, 3, 0.1 + d * 0.05, 0.1 + d * 0.05, 0.1 + d * 0.05, 0.05);
                if (this.clock % 3 == 0) level.sendParticles(ParticleTypes.CLOUD, p.x, p.y, p.z, 1, 0.1, 0.1, 0.1, 0.02);
            }
            if (!this.struck && t != null) {
                double along = middle(t).subtract(n).dot(this.way);
                if (along > -0.5 && along < REACH + 1 && middle(t).distanceTo(n.add(this.way.scale(along))) < 1.1) {
                    this.struck = true;
                    if (t.hurtServer(level, this.damageSources().mobAttack(this), (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE)))
                        drag(t, new Vec3(this.way.x * 0.5, 0.9, this.way.z * 0.5)); // the hot water rises, and the diver with it
                }
            }
            if (this.clock >= AIM + JET_TIME) {
                this.setState(FREE);
                this.pause = PAUSE;
            }
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean hurt = super.hurtServer(level, source, amount);
            if (hurt && this.isAlive() && this.state() == FREE && this.random.nextInt(3) > 0) {
                this.setState(GUARD);
                this.playSound(SoundEvents.SHIELD_BLOCK.value(), 1, 0.6f);
            }
            return hurt;
        }

        @Override
        public void tick() {
            super.tick();
            if (!this.level().isClientSide() || this.state() == GUARD || this.random.nextInt(3) != 0) return;
            this.level().addParticle(ParticleTypes.SMOKE, this.getX() + this.random.nextGaussian() * 0.12, this.getY() + 1.6, this.getZ() + this.random.nextGaussian() * 0.12, 0, 0.04, 0);
            if (this.random.nextInt(4) == 0) this.level().addParticle(ParticleTypes.BUBBLE_COLUMN_UP, this.getX(), this.getY() + 1.6, this.getZ(), 0, 0.1, 0);
        }

        @Override
        public boolean isPushedByFluid() {
            return false;
        }

        @Override
        public boolean checkSpawnObstruction(LevelReader level) {
            return level.isUnobstructed(this);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<VentCrab>("main", 6, test -> test.setAndContinue(switch (test.animatable().state()) {
                case JET -> AIMING;
                case GUARD -> SHUTTING;
                default -> test.isMoving() ? WALK : IDLE;
            })));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.TURTLE_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.DEEPSLATE_BREAK;
        }
    }

    // --- echo hunter ---

    /**
     * Echo hunter: hangs upright and blind in the deep. Every few seconds its plates open into a bowl, and {@link #CLICK} ticks later it
     * clicks: a ring of light runs through the water. A diver who moved since the click began is heard when the ring reaches them; then it folds
     * into a spear and shoots at where they were. Who holds still is not found. A hit gives the attacker away at once.
     */
    public static class EchoHunter extends Swimmer {
        static final int WAIT = 80, CLICK = 20, LISTEN = 24, AIM = 9, DASH = 28;
        /** Blocks per tick: the ring of the click, the spear. */
        static final double RING = 1.2, SPEAR_SPEED = 1.1, RANGE = RING * LISTEN, AWARE = 56;
        static final byte HANG = 0, OPEN = 1, SPEAR = 2;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(EchoHunter.class, EntityDataSerializers.BYTE);
        private static final EntityDimensions LYING = EntityDimensions.scalable(1.1f, 1.0f);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), BOWL = RawAnimation.begin().thenLoop("open"), THRUST = RawAnimation.begin().thenLoop("spear");
        private int clock;
        /** Who could hear the click, and where they were as it began. */
        private final Map<LivingEntity, Vec3> listening = new HashMap<>();
        private @Nullable Vec3 drift;
        private Vec3 way = Vec3.ZERO;

        public EchoHunter(EntityType<? extends EchoHunter> type, Level level) {
            super(type, level, 12);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 36).add(Attributes.ATTACK_DAMAGE, 7).add(Attributes.ATTACK_KNOCKBACK, 1.5)
                    .add(Attributes.FOLLOW_RANGE, 32);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, HANG);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        private void setState(byte state) {
            boolean lay = this.state() == SPEAR, lies = state == SPEAR;
            this.entityData.set(STATE, state);
            this.clock = 0;
            if (lay == lies) return; // else it turns about its middle, unless the floor is in the way
            Vec3 to = this.position().add(0, lies ? 0.75 : -0.75, 0);
            if (lies || this.level().noCollision(this, super.getDefaultDimensions(Pose.STANDING).makeBoundingBox(to))) this.setPos(to);
        }

        @Override
        public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
            super.onSyncedDataUpdated(data);
            if (data.equals(STATE)) {
                this.refreshDimensions();
                this.clock = 0;
            }
        }

        @Override
        protected EntityDimensions getDefaultDimensions(Pose pose) {
            return this.state() == SPEAR ? LYING : super.getDefaultDimensions(pose);
        }

        /** Whether a diver now at {@code now} has moved since the click {@code ticks} ago; sinking slowly does not count. */
        public static boolean heard(Vec3 then, Vec3 now, int ticks) {
            return now.subtract(then).horizontalDistance() > 0.3 || Math.abs(now.y - then.y) > 0.3 + 0.03 * ticks;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            this.clock++;
            switch (this.state()) {
                case OPEN -> {
                    this.setDeltaMovement(this.getDeltaMovement().scale(0.7));
                    if (this.clock == CLICK) {
                        this.playSound(SoundEvents.SCULK_CLICKING, 4, 0.5f);
                        this.listening.clear();
                        for (Player p : level.getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(RANGE), EntitySelector.NO_CREATIVE_OR_SPECTATOR)) this.listening.put(p, p.position());
                    }
                    if (this.clock > CLICK) this.listen();
                    if (this.state() == OPEN && this.clock > CLICK + LISTEN) this.setState(HANG);
                }
                case SPEAR -> this.dash(level);
                default -> {
                    LivingEntity hitMe = this.getTarget();
                    if (hitMe != null && this.clock > 10) {
                        this.setTarget(null);
                        this.setLastHurtByMob(null);
                        if (hitMe.isAlive() && hitMe.distanceToSqr(this) < 32 * 32) {
                            this.thrust(hitMe);
                            return;
                        }
                    }
                    if (this.clock > WAIT) {
                        if (level.getNearestPlayer(this, AWARE) != null) this.setState(OPEN);
                        else this.clock = WAIT - 40;
                    }
                    if (this.drift == null || this.random.nextInt(160) == 0 || this.position().distanceToSqr(this.drift) < 2) this.drift = openWater(level, this, 10, 3);
                    steer(this, this.drift, 0.05, 0.08, false);
                }
            }
        }

        /** The ring passes a diver: heard if they moved at all since the click. */
        private void listen() {
            int t = this.clock - CLICK;
            for (var it = this.listening.entrySet().iterator(); it.hasNext(); ) {
                var e = it.next();
                LivingEntity who = e.getKey();
                if (who.distanceTo(this) > t * RING) continue;
                it.remove();
                if (!who.isAlive() || !who.isInWater() || !heard(e.getValue(), who.position(), t)) continue;
                this.thrust(who);
                return;
            }
        }

        private void thrust(LivingEntity at) {
            this.setState(SPEAR);
            this.way = middle(at).subtract(middle(this));
            this.playSound(SoundEvents.SCULK_CLICKING, 3, 1.2f);
        }

        private void dash(ServerLevel level) {
            Vec3 dir = this.way.normalize();
            if (this.clock <= AIM) {
                this.setDeltaMovement(this.getDeltaMovement().scale(0.5).add(dir.scale(-0.03))); // draws back
                face(this, dir, true, 40);
                return;
            }
            if (this.clock == AIM + 1) this.playSound(SoundEvents.TRIDENT_RIPTIDE_1.value(), 2, 0.8f);
            this.setDeltaMovement(dir.scale(SPEAR_SPEED));
            face(this, dir, true, 40);
            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(0.5), v -> v != this && !(v instanceof EuropaMob.Swimmer) && v.isPickable() /* not the jelly round its diver */ && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(v))) {
                if (this.doHurtTarget(level, e)) drag(e, dir.scale(0.7).add(0, 0.1, 0));
                this.playSound(SoundEvents.TRIDENT_HIT, 1.5f, 0.8f);
                this.clock = AIM + DASH;
                break;
            }
            boolean past = (this.clock - AIM) * SPEAR_SPEED > this.way.length() * 1.3 + 4;
            if (past || this.clock >= AIM + DASH || this.horizontalCollision || this.verticalCollision) {
                this.setState(HANG);
                this.clock = WAIT / 2;
                this.setXRot(0);
                this.setDeltaMovement(dir.scale(0.2));
            }
        }

        @Override
        public void tick() {
            super.tick();
            if (!this.level().isClientSide()) return;
            this.clock++;
            if (this.state() == OPEN && this.clock > CLICK && this.clock <= CLICK + LISTEN) { // the ring, growing
                double r = (this.clock - CLICK) * RING, y = this.getY(0.7);
                int n = 12 + (int) (r * 2.5);
                for (int i = 0; i < n; i++) {
                    double a = 2 * Math.PI * (i + 0.5 * (this.clock % 2)) / n;
                    this.level().addParticle(i % 3 == 0 ? ParticleTypes.END_ROD : ParticleTypes.GLOW, this.getX() + r * Math.cos(a), y, this.getZ() + r * Math.sin(a), 0, 0, 0);
                }
            } else if (this.state() == SPEAR && this.clock > AIM) {
                for (int i = 0; i < 3; i++) this.level().addParticle(ParticleTypes.BUBBLE, this.getRandomX(0.6), this.getRandomY(), this.getRandomZ(0.6), 0, 0, 0);
            }
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<EchoHunter>("main", 5, test -> test.setAndContinue(switch (test.animatable().state()) {
                case OPEN -> BOWL;
                case SPEAR -> THRUST;
                default -> IDLE;
            })));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.DOLPHIN_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.DOLPHIN_DEATH;
        }

        @Override
        public float getVoicePitch() {
            return 0.5f;
        }
    }

    // --- rift eel ---

    /**
     * Rift eel: lies folded under a skin of thin ice, a dark shape with an open trap. It slides below whoever walks on the ice; standing over it
     * for {@link #PATIENCE} ticks is too long: the ice bursts, it springs up, bites and drags its prey down until the prey hits it. Hunts swimmers near its hole too.
     */
    public static class RiftEel extends Swimmer {
        static final double SEES = 16, NEAR = 9, TRAP = 2.9;
        static final int PATIENCE = 20, HOLD = 120, FLEE = 80, DOWN = 20;
        static final byte LURK = 0, SPRING = 1, GRIP = 2, SWIM = 3;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(RiftEel.class, EntityDataSerializers.BYTE);
        private static final EntityDimensions SWIMMING = EntityDimensions.scalable(1.1f, 0.9f), STRETCHED = EntityDimensions.scalable(0.9f, 3.2f);
        private static final RawAnimation FOLDED = RawAnimation.begin().thenLoop("misc.idle"), SWIMS = RawAnimation.begin().thenLoop("move.walk"),
                SPRINGS = RawAnimation.begin().thenLoop("spring"), GRIPS = RawAnimation.begin().thenLoop("grip");
        private int clock, patience, flee;
        private @Nullable BlockPos home;
        private @Nullable LivingEntity prey;

        public RiftEel(EntityType<? extends RiftEel> type, Level level) {
            super(type, level, 10);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 24).add(Attributes.ATTACK_DAMAGE, 4).add(Attributes.ATTACK_KNOCKBACK, 0)
                    .add(Attributes.KNOCKBACK_RESISTANCE, 0.5).add(Attributes.FOLLOW_RANGE, 20);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, LURK);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        private void setState(byte state) {
            this.entityData.set(STATE, state);
            this.clock = 0;
            this.patience = 0;
        }

        @Override
        public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
            super.onSyncedDataUpdated(data);
            if (data.equals(STATE)) this.refreshDimensions();
        }

        @Override
        protected EntityDimensions getDefaultDimensions(Pose pose) {
            return switch (this.state()) {
                case SWIM -> SWIMMING;
                case SPRING, GRIP -> STRETCHED;
                default -> super.getDefaultDimensions(pose);
            };
        }

        private static boolean edible(LivingEntity e) {
            return e.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(e);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.home == null) this.home = this.blockPosition();
            this.clock++;
            if (this.flee > 0) this.flee--;
            switch (this.state()) {
                case SPRING -> {
                    if (this.prey != null) this.setDeltaMovement(this.getDeltaMovement().add((this.prey.getX() - this.getX()) * 0.1, 0, (this.prey.getZ() - this.getZ()) * 0.1));
                    if (this.bite(level)) return;
                    if (this.clock > 14) this.leave();
                }
                case GRIP -> this.pull(level);
                case SWIM -> this.swim(level);
                default -> this.lurk(level);
            }
        }

        private void lurk(ServerLevel level) {
            LivingEntity walker = null, swimmer = this.getTarget() != null && this.getTarget().isInWater() ? this.getTarget() : null;
            for (Player p : level.getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(SEES, 8, SEES), RiftEel::edible)) {
                if (p.isInWater() ? p.distanceToSqr(this) < NEAR * NEAR : false) swimmer = p;
                else if (p.onGround() && Europa.thin(level, p.getOnPos())) walker = p;
            }
            if (swimmer != null && this.flee == 0) {
                this.prey = swimmer;
                this.setState(SWIM);
                return;
            }
            Vec3 to = walker != null ? new Vec3(walker.getX(), walker.getOnPos().getY() - 1.75, walker.getZ()) : Vec3.atBottomCenterOf(this.home);
            steer(this, to, walker != null ? 0.16 : 0.08, 0.15, false);
            if (walker == null || to.subtract(this.position()).horizontalDistance() > 1.1) {
                this.patience = Math.max(0, this.patience - 1);
                return;
            }
            if (this.patience++ % 10 == 0) level.playSound(null, walker.getOnPos(), SoundEvents.GLASS_HIT, SoundSource.HOSTILE, 1.5f, 0.4f); // it scrapes at the ice: get away
            if (this.patience < PATIENCE) return;
            this.prey = walker;
            this.burst(level, walker.getOnPos());
            this.setState(SPRING);
            this.setDeltaMovement(0, 0.62, 0);
        }

        /** The ice over it bursts, 3 x 3 blocks. */
        private void burst(ServerLevel level, BlockPos on) {
            for (BlockPos p : BlockPos.betweenClosed(on.offset(-1, 0, -1), on.offset(1, 0, 1))) {
                if (Europa.thin(level, p)) level.setBlockAndUpdate(p, Blocks.WATER.defaultBlockState());
            }
            level.playSound(null, on, SoundEvents.GLASS_BREAK, SoundSource.HOSTILE, 2, 0.5f);
            level.sendParticles(ParticleTypes.SPLASH, on.getX() + 0.5, on.getY() + 1.1, on.getZ() + 0.5, 60, 1.2, 0.3, 1.2, 0.2);
            level.sendParticles(ParticleTypes.SNOWFLAKE, on.getX() + 0.5, on.getY() + 1.2, on.getZ() + 0.5, 30, 1, 0.3, 1, 0.1);
        }

        private boolean bite(ServerLevel level) {
            if (this.prey == null || !this.getBoundingBox().inflate(0.4).intersects(this.prey.getBoundingBox())) return false;
            this.playSound(SoundEvents.EVOKER_FANGS_ATTACK, 1.5f, 0.7f);
            if (!this.doHurtTarget(level, this.prey)) {
                this.leave();
                return true;
            }
            Vec3 below = this.position().add(0, 0.5 - TRAP, 0); // it stands up under its prey, unless the floor is in the way
            if (this.state() == SWIM && level.noCollision(this, STRETCHED.makeBoundingBox(below))) this.setPos(below);
            this.setState(GRIP);
            return true;
        }

        /** Down into the dark with the prey in the trap. */
        private void pull(ServerLevel level) {
            if (this.prey == null || !edible(this.prey) || this.clock > HOLD || this.prey.distanceToSqr(this) > 36) {
                this.leave();
                return;
            }
            boolean sinks = this.getY() > this.home.getY() - DOWN && !this.onGround();
            this.setDeltaMovement(this.getDeltaMovement().scale(0.7).add(0, sinks ? -0.07 : 0, 0));
            Vec3 v = this.position().add(0, TRAP, 0).subtract(middle(this.prey)).scale(0.35);
            if (v.length() > 0.6) v = v.normalize().scale(0.6);
            drag(this.prey, v.add(this.getDeltaMovement()));
            if (this.clock % 5 == 0) level.sendParticles(ParticleTypes.BUBBLE, this.getX(), this.getY() + TRAP, this.getZ(), 8, 0.4, 0.4, 0.4, 0.05);
        }

        private void swim(ServerLevel level) {
            if (this.flee == 0 && this.prey != null && edible(this.prey) && this.prey.isInWater() && this.prey.distanceToSqr(this) < SEES * SEES) {
                steer(this, middle(this.prey).subtract(0, 0.4, 0), 0.3, 0.2, true);
                this.bite(level);
                return;
            }
            this.prey = null;
            Vec3 to = Vec3.atBottomCenterOf(this.home);
            if (this.flee > 40) to = to.subtract(0, DOWN, 0);
            steer(this, to, this.flee > 0 ? 0.3 : 0.15, 0.12, true);
            if (this.flee == 0 && this.position().distanceToSqr(to) < 1.5) {
                this.setXRot(0);
                this.setState(LURK);
            }
        }

        /** Lets go and makes off; it comes back to its hole later. */
        private void leave() {
            this.prey = null;
            this.setTarget(null);
            this.flee = FLEE;
            this.setState(SWIM);
        }

        /** Any hit by its prey makes it let go. */
        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean hurt = super.hurtServer(level, source, amount);
            if (hurt && this.isAlive() && this.state() == GRIP) this.leave();
            return hurt;
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            if (this.home != null) out.store("Home", BlockPos.CODEC, this.home);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.home = in.read("Home", BlockPos.CODEC).orElse(null);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<RiftEel>("main", 3, test -> test.setAndContinue(switch (test.animatable().state()) {
                case SPRING -> SPRINGS;
                case GRIP -> GRIPS;
                case SWIM -> SWIMS;
                default -> FOLDED;
            })));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.COD_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.ELDER_GUARDIAN_FLOP;
        }

        @Override
        public float getVoicePitch() {
            return 0.6f;
        }
    }

    // --- plume colony ---

    /**
     * Plume colony: a bed of pipes grown to the sea floor. Someone near makes it duck, pipe after pipe from the side they come from, and ducked it is
     * hard to hurt; whoever swims over its crown is snapped and held for {@link #HOLD} ticks or until they hit it.
     */
    public static class PlumeColony extends DungeonMob {
        static final double SHY = 5, CROWN = 1.2, HIGH = 3.2;
        static final int CALM = 60, HOLD = 60, PAUSE = 80, SHUT_ARMOUR = 14;
        /** 1 to 4: ducked from the side state - 1 (front, left, back, right). */
        static final byte OPEN = 0, SNAP = 5;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(PlumeColony.class, EntityDataSerializers.BYTE);
        private static final Identifier SHELL = Identifier.fromNamespaceAndPath(SpaceRS.MODID, "shut_shell");
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), SNAPPED = RawAnimation.begin().thenPlayAndHold("snap");
        private static final RawAnimation[] DUCK = {RawAnimation.begin().thenPlayAndHold("shrink_0"), RawAnimation.begin().thenPlayAndHold("shrink_1"),
                RawAnimation.begin().thenPlayAndHold("shrink_2"), RawAnimation.begin().thenPlayAndHold("shrink_3")};
        private int calm, clock, pause;
        private @Nullable LivingEntity held;

        public PlumeColony(EntityType<? extends PlumeColony> type, Level level) {
            super(type, level, 5);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 10).add(Attributes.ATTACK_DAMAGE, 3).add(Attributes.ATTACK_KNOCKBACK, 0)
                    .add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.MOVEMENT_SPEED, 0);
        }

        @Override
        protected void registerGoals() {
            // it is rooted: no walking, no looking round
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, OPEN);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        private void setState(byte state) {
            this.entityData.set(STATE, state);
            var armour = this.getAttribute(Attributes.ARMOR);
            if (state > OPEN && state < SNAP) armour.addOrUpdateTransientModifier(new AttributeModifier(SHELL, SHUT_ARMOUR, AttributeModifier.Operation.ADD_VALUE));
            else armour.removeModifier(SHELL);
        }

        /** Which side of a colony facing {@code yaw} the way (x, z) comes from: 0 front, 1 left, 2 back, 3 right. */
        public static int side(double x, double z, float yaw) {
            return Math.floorMod(Math.round(-Mth.wrapDegrees((float) (Mth.atan2(z, x) * Mth.RAD_TO_DEG) - 90 - yaw) / 90), 4);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.pause > 0) this.pause--;
            if (this.state() == SNAP) {
                this.hold(level);
                return;
            }
            Player near = null;
            for (Player p : level.getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(SHY), EntitySelector.NO_CREATIVE_OR_SPECTATOR)) {
                near = p;
                Vec3 d = middle(p).subtract(this.position());
                if (this.pause > 0 || d.horizontalDistance() > CROWN || d.y < 0.5 || d.y > HIGH) continue;
                this.held = p;
                this.clock = 0;
                this.setState(SNAP);
                this.playSound(SoundEvents.EVOKER_FANGS_ATTACK, 1, 1.3f);
                this.doHurtTarget(level, p);
                return;
            }
            if (near != null) {
                this.calm = 0;
                if (this.state() == OPEN) {
                    this.setState((byte) (1 + side(near.getX() - this.getX(), near.getZ() - this.getZ(), this.yBodyRot)));
                    this.playSound(SoundEvents.SHULKER_CLOSE, 1, 1.4f);
                }
            } else if (this.state() != OPEN && ++this.calm > CALM) {
                this.setState(OPEN);
            }
        }

        private void hold(ServerLevel level) {
            if (++this.clock > HOLD || this.held == null || !this.held.isAlive() || this.held.distanceToSqr(this) > 25) {
                this.letGo();
                return;
            }
            Vec3 v = this.position().add(0, 1.9, 0).subtract(middle(this.held)).scale(0.4);
            drag(this.held, v.length() > 0.4 ? v.normalize().scale(0.4) : v);
        }

        private void letGo() {
            this.held = null;
            this.pause = PAUSE;
            this.setState(OPEN);
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean hurt = super.hurtServer(level, source, amount);
            if (hurt && this.isAlive() && this.state() == SNAP) this.letGo();
            return hurt;
        }

        @Override
        public void travel(Vec3 input) {
            super.travel(Vec3.ZERO);
            this.setDeltaMovement(0, this.getDeltaMovement().y, 0);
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
        public boolean checkSpawnObstruction(LevelReader level) {
            return level.isUnobstructed(this);
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && this.state() == OPEN && this.random.nextInt(12) == 0)
                this.level().addParticle(ParticleTypes.BUBBLE, this.getRandomX(0.8), this.getY() + 1.5, this.getRandomZ(0.8), 0, 0.05, 0);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<PlumeColony>("main", 3, test -> {
                byte s = test.animatable().state();
                return test.setAndContinue(s == SNAP ? SNAPPED : s == OPEN ? IDLE : DUCK[s - 1]);
            }));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.SHULKER_HURT_CLOSED;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.SHULKER_DEATH;
        }
    }
}
