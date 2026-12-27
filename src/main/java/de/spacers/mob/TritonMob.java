package de.spacers.mob;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

import org.jspecify.annotations.Nullable;

import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.PlayState;
import com.mojang.serialization.Codec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.ship.AkuparaGarden;
import de.spacers.world.NitrogenIceBlock;
import de.spacers.world.Triton;
import de.spacers.world.TritonGeysers;
import de.spacers.world.TritonTerrain;
import de.spacers.world.WinterCampLayout;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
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
import net.minecraft.util.Prediction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * The water spirits of Triton (docs/planeten/triton-kreaturen.md, Teil 13zz15), each where the astronomers put its name or its like: the catfish Namazu under the geyser fields, the old
 * Vodyanoy at the bottom of the deep kettles, the Ilomba between the blades of the far side; the tortoise is {@link Akupara}. Cold and vacuum do nothing to them (tag
 * {@code can_breathe_under_water}).
 */
public final class TritonMob {
    private TritonMob() {}

    // --- spawning ---

    /** Where a kettle counts as deep, blocks; nothing that bites comes this near to the winter camp or the horn. */
    private static final int DEEP = 70, PEACE = 140;

    public static void tick(ServerLevel level) {
        if (level.dimension() != Triton.DIMENSION) return;
        long time = level.getGameTime();
        if (time % 40 == 0) {
            Cups.tidy(level);
            SeaSon.stands(level);
        }
        if (time % 60 != 0 || !level.getGameRules().get(GameRules.SPAWN_MOBS)) return;
        boolean monsters = level.getDifficulty() != Difficulty.PEACEFUL && level.getGameRules().get(GameRules.SPAWN_MONSTERS);
        for (ServerPlayer p : level.players()) {
            if (p.isSpectator()) continue;
            catfish(level, p);
            if (Math.hypot(p.getX() - Akupara.HOME_X, p.getZ() - Akupara.HOME_Z) < 160 && AkuparaGarden.unborn(level)) akupara(level, p);
            RandomSource r = level.getRandom();
            double a = r.nextDouble() * Math.PI * 2, d = 24 + 30 * r.nextDouble();
            BlockPos at = ground(level, p.getX() + d * Math.cos(a), p.getZ() + d * Math.sin(a));
            if (at == null) continue;
            int region = TritonTerrain.at(at.getX(), at.getZ(), 0).region();
            if (region == TritonTerrain.MELON) {
                BlockPos bottom = bottom(level, at);
                if (bottom.getY() < DEEP && JupiterMob.near(level, Vodyanoy.class, p, 96) == 0) put(level, Content.VODYANOY.get(), bottom);
            }
            if (monsters && region == TritonTerrain.UNSEEN && r.nextInt(6) == 0 && JupiterMob.near(level, Ilomba.class, p, 64) < 2) put(level, Content.ILOMBA.get(), at);
        }
    }

    private static @Nullable BlockPos ground(ServerLevel level, double x, double z) {
        int bx = Mth.floor(x), bz = Mth.floor(z);
        if (!level.getChunkSource().hasChunk(bx >> 4, bz >> 4) || Math.hypot(x - TritonTerrain.CAMP_X, z - TritonTerrain.CAMP_Z) < PEACE || Math.hypot(x - TritonTerrain.HORN_X, z - TritonTerrain.HORN_Z) < PEACE) return null;
        return new BlockPos(bx, level.getHeight(Heightmap.Types.MOTION_BLOCKING, bx, bz), bz);
    }

    /** Downhill from {@code at} as far as it goes: the middle of its kettle. */
    private static BlockPos bottom(ServerLevel level, BlockPos at) {
        for (int step = 6; step > 0; step /= 2)
            for (int i = 0; i < 12; i++) {
                BlockPos low = at;
                for (Direction d : Direction.Plane.HORIZONTAL) {
                    BlockPos next = ground(level, at.getX() + step * d.getStepX(), at.getZ() + step * d.getStepZ());
                    if (next != null && next.getY() < low.getY()) low = next;
                }
                if (low == at) break;
                at = low;
            }
        return at;
    }

    private static void put(ServerLevel level, EntityType<? extends Mob> type, BlockPos at) {
        Mob mob = type.create(level, EntitySpawnReason.NATURAL);
        if (mob == null) return;
        mob.snapTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5, level.getRandom().nextFloat() * 360, 0);
        if (level.noCollision(mob)) level.addFreshEntity(mob);
    }

    /** One catfish lies in the middle of every field of small geysers. */
    private static void catfish(ServerLevel level, Player p) {
        for (int[] f : TritonGeysers.fields()) {
            if (Math.hypot(f[0] - p.getX(), f[1] - p.getZ()) > 80) continue;
            BlockPos at = new BlockPos(f[0], level.getHeight(Heightmap.Types.MOTION_BLOCKING, f[0], f[1]), f[1]);
            if (!level.isPositionEntityTicking(at) || !level.getEntitiesOfClass(Namazu.class, new AABB(at).inflate(24)).isEmpty()) continue;
            Namazu n = Content.NAMAZU.get().create(level, EntitySpawnReason.NATURAL);
            if (n == null) return;
            n.lie(at, level.getRandom().nextFloat() * 360);
            level.addFreshEntity(n);
        }
    }

    private static void akupara(ServerLevel level, Player p) {
        int x = Akupara.HOME_X, z = Akupara.HOME_Z;
        if (level.isPositionEntityTicking(new BlockPos(x, 80, z))) Akupara.place(level, new Vec3(x + 0.5, level.getHeight(Heightmap.Types.MOTION_BLOCKING, x, z), z + 0.5), level.getRandom().nextFloat() * 360);
    }

    // --- the catfish ---

    /**
     * Namazu: lies in the ice so that only its two barbels stand out of it. They quiver ten seconds before a geyser near by starts. Who treads on them wakes it: it heaves itself up,
     * lashes about, the ground quakes, and a geyser breaks out under whoever it was. A heavy stone on its head keeps it quiet, as in the legend.
     */
    public static class Namazu extends DungeonMob {
        static final int AWAKE = 200, LASH = 32, BEFORE = 200;
        static final double DEPTH = 1.45, REACH = 4.6, TREAD = 1.7, HEAVES = 1.1;
        private enum Act { BURIED, TWITCH, CALM, THRASH }
        private static final EntityDataAccessor<Byte> ACT = SynchedEntityData.defineId(Namazu.class, EntityDataSerializers.BYTE);
        private static final RawAnimation[] SHOWN = {RawAnimation.begin().thenLoop("buried"), RawAnimation.begin().thenLoop("twitch"), RawAnimation.begin().thenLoop("calm"), RawAnimation.begin().thenLoop("thrash")};
        /** The first air over it, and ticks it still lashes about. */
        private @Nullable BlockPos home;
        private int awake;

        public Namazu(EntityType<? extends Namazu> type, Level level) {
            super(type, level, 8);
            this.noPhysics = true;
            this.setPersistenceRequired();
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 60).add(Attributes.ATTACK_DAMAGE, 7).add(Attributes.KNOCKBACK_RESISTANCE, 1);
        }

        @Override
        protected void registerGoals() {}

        /** Lies down under {@code at}, the first air over the ice. */
        public void lie(BlockPos at, float yaw) {
            this.home = at;
            this.snapTo(at.getX() + 0.5, at.getY() - DEPTH, at.getZ() + 0.5, yaw, 0);
            this.setYBodyRot(yaw);
            this.setYHeadRot(yaw);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(ACT, (byte) 0);
        }

        public boolean twitches() {
            return this.entityData.get(ACT) == Act.TWITCH.ordinal();
        }

        public boolean lashes() {
            return this.entityData.get(ACT) == Act.THRASH.ordinal();
        }

        /** Where its barbels come out of the ice. */
        private Vec3 barbels() {
            return new Vec3(this.home.getX() + 0.5, this.home.getY(), this.home.getZ() + 0.5).add(Vec3.directionFromRotation(0, this.getYRot()).scale(1.6));
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.home == null) this.lie(this.blockPosition(), this.getYRot());
            double up = this.home.getY() - DEPTH + (this.awake > 0 ? HEAVES : 0);
            this.setDeltaMovement(Vec3.ZERO);
            this.setPos(this.home.getX() + 0.5, Mth.approach((float) this.getY(), (float) up, 0.12f), this.home.getZ() + 0.5);
            if (this.awake > 0) {
                if (--this.awake % LASH == LASH / 2) this.lash(level);
                if (this.awake == 0) this.setTarget(null);
                return;
            }
            boolean held = this.held(level);
            if (this.tickCount % 10 == 0) this.entityData.set(ACT, (byte) (held ? Act.CALM : this.soon(level) ? Act.TWITCH : Act.BURIED).ordinal());
            if (held || this.tickCount % 4 != 0) return;
            Vec3 at = this.barbels();
            for (Player p : level.players()) if (!p.isSpectator() && !p.isCreative() && p.onGround() && Math.abs(p.getY() - at.y) < 1.5 && p.position().subtract(at).horizontalDistance() < TREAD) {
                this.wake(level, p);
                return;
            }
        }

        /** Whether a heavy stone lies on its head. */
        private boolean held(ServerLevel level) {
            BlockPos head = BlockPos.containing(this.barbels().subtract(Vec3.directionFromRotation(0, this.getYRot()).scale(0.6)));
            for (BlockPos p : BlockPos.betweenClosed(head.offset(-1, 0, -1), head.offset(1, 0, 1))) {
                BlockState s = level.getBlockState(p);
                if (!s.isAir() && s.getBlock().defaultDestroyTime() >= 1.5f && s.isCollisionShapeFullBlock(level, p) && !(s.getBlock() instanceof NitrogenIceBlock)) return true;
            }
            return false;
        }

        /** Whether one of the small geysers round here is about to start. */
        private boolean soon(ServerLevel level) {
            double day = de.spacers.life.Heat.daylight(level);
            long now = level.getGameTime();
            for (TritonGeysers.Vent v : TritonGeysers.alive(this.getX(), this.getZ(), 44)) if (!v.great() && v.strength(day, now) <= 0 && v.strength(day, now + BEFORE) > 0) return true;
            return false;
        }

        /** Somebody trod on its barbels: the ground breaks open under them. */
        void wake(ServerLevel level, LivingEntity by) {
            this.awake = AWAKE;
            this.entityData.set(ACT, (byte) Act.THRASH.ordinal());
            this.setTarget(by);
            this.quake(level);
            Triton.burst(level, by.blockPosition().below(2));
        }

        private void quake(ServerLevel level) {
            level.playSound(null, this.blockPosition(), SoundEvents.WARDEN_ROAR, SoundSource.HOSTILE, 1.4f, 0.55f);
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.NITROGEN_ICE.get().defaultBlockState()), this.getX(), this.home.getY() + 0.3, this.getZ(), 90, 2.4, 0.2, 2.4, 0.3);
            for (Player p : level.players()) if (p.onGround() && p.distanceTo(this) < 14) {
                p.push(0, 0.3, 0);
                p.syncVelocity = true;
            }
        }

        private void lash(ServerLevel level) {
            this.swingForAttack(InteractionHand.MAIN_HAND);
            level.playSound(null, this.blockPosition(), SoundEvents.ENDER_DRAGON_FLAP, SoundSource.HOSTILE, 1.2f, 0.7f);
            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(REACH, 1.5, REACH), e -> e != this && !(e instanceof Namazu) && e.isAlive()))
                if (e.distanceTo(this) < REACH + 1) this.doHurtTarget(level, e);
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (source.is(DamageTypes.IN_WALL) || !super.hurtServer(level, source, amount)) return false;
            if (this.home != null && this.isAlive()) {
                if (this.awake == 0) this.quake(level);
                this.awake = AWAKE;
                this.entityData.set(ACT, (byte) Act.THRASH.ordinal());
            }
            return true;
        }

        @Override
        public boolean isNoGravity() {
            return true;
        }

        @Override
        public boolean isPushable() {
            return false;
        }

        @Override
        protected void pushEntities() {}

        @Override
        public boolean canSpawnSprintParticle() {
            return false;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.GUARDIAN_HURT_LAND;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.ELDER_GUARDIAN_DEATH_LAND;
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            if (this.home != null) out.store("home", BlockPos.CODEC, this.home);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.home = in.read("home", BlockPos.CODEC).orElse(null);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<Namazu>("main", 6, test -> test.setAndContinue(SHOWN[this.entityData.get(ACT)])));
        }
    }

    // --- the old man of the water ---

    /** What the Vodyanoy keeps in his cups: whatever was left lying about on Triton, all of them the same. */
    public static final class Cups extends SavedData {
        private static final SavedDataType<Cups> TYPE = new SavedDataType<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "vodyanoy_cups"), () -> new Cups(List.of()),
                ItemStack.CODEC.listOf().fieldOf("items").codec().xmap(Cups::new, c -> c.items), null);
        /** Things lie this long before he comes for them, ticks (they would be gone after 6,000). */
        static final int LEFT = 3_600;
        // shortcut: what goes in beyond this pushes the oldest out; a save file with every item of a farm would grow without end
        private static final int MOST = 400;
        private final List<ItemStack> items;

        private Cups(List<ItemStack> items) {
            this.items = new ArrayList<>(items);
        }

        public static Cups of(ServerLevel level) {
            return level.getDataStorage().computeIfAbsent(TYPE);
        }

        /** Takes everything that has been lying about for long. */
        static void tidy(ServerLevel level) {
            for (Entity e : level.getAllEntities()) if (e instanceof ItemEntity i && i.isAlive() && i.getAge() >= LEFT) of(level).take(i);
        }

        void take(ItemEntity i) {
            ItemStack stack = i.getItem().copy();
            for (ItemStack s : this.items) {
                if (stack.isEmpty() || !ItemStack.isSameItemSameComponents(s, stack)) continue;
                int n = Math.min(stack.getCount(), s.getMaxStackSize() - s.getCount());
                s.grow(n);
                stack.shrink(n);
            }
            if (!stack.isEmpty()) this.items.add(stack);
            while (this.items.size() > MOST) this.items.removeFirst();
            i.discard();
            this.setDirty();
        }

        public int size() {
            return this.items.size();
        }

        /** Takes the first {@code n} stacks out. */
        List<ItemStack> give(int n) {
            List<ItemStack> first = this.items.subList(0, Math.min(n, this.items.size())), out = List.copyOf(first);
            first.clear();
            this.setDirty();
            return out;
        }
    }

    /**
     * Vodyanoy, the old man of the water: sits at the bottom of a deep kettle and puts what lies about into the cups on his back. Nothing is ever lost on Triton: for a bucket of water he
     * gives it all back. Who hits him breaks a cup, and he is furious for a while.
     */
    public static class Vodyanoy extends DungeonMob {
        static final int RAGE = 600;
        private static final double SEES = 14;
        private static final EntityDataAccessor<Integer> CUPS = SynchedEntityData.defineId(Vodyanoy.class, EntityDataSerializers.INT);
        private static final RawAnimation[] FULL = new RawAnimation[7];
        private int rage;

        static {
            for (int i = 0; i < FULL.length; i++) FULL[i] = RawAnimation.begin().thenLoop("cups_" + i);
        }

        public Vodyanoy(EntityType<? extends Vodyanoy> type, Level level) {
            super(type, level, 10);
            this.setPersistenceRequired();
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 70).add(Attributes.ATTACK_DAMAGE, 9).add(Attributes.MOVEMENT_SPEED, 0.21).add(Attributes.KNOCKBACK_RESISTANCE, 0.7).add(Attributes.STEP_HEIGHT, 1.1);
        }

        @Override
        protected void registerGoals() {
            this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.5, true));
            this.goalSelector.addGoal(2, new Tidies());
            this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.7, 0.002f));
            this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 10));
            this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        }

        /** Goes to things that lie about and puts them away. */
        private class Tidies extends Goal {
            private @Nullable ItemEntity thing;

            Tidies() {
                this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
            }

            @Override
            public boolean canUse() {
                if (Vodyanoy.this.random.nextInt(5) != 0 || Vodyanoy.this.getTarget() != null) return false;
                List<ItemEntity> all = Vodyanoy.this.level().getEntitiesOfClass(ItemEntity.class, Vodyanoy.this.getBoundingBox().inflate(SEES), i -> i.getAge() > 200); // what somebody just dropped is theirs
                this.thing = all.isEmpty() ? null : all.getFirst();
                return this.thing != null;
            }

            @Override
            public boolean canContinueToUse() {
                return this.thing != null && this.thing.isAlive() && Vodyanoy.this.getTarget() == null && this.thing.distanceTo(Vodyanoy.this) < 2 * SEES;
            }

            @Override
            public void tick() {
                Vodyanoy.this.getLookControl().setLookAt(this.thing);
                if (this.thing.distanceTo(Vodyanoy.this) > 2.2) {
                    if (Vodyanoy.this.getNavigation().isDone()) Vodyanoy.this.getNavigation().moveTo(this.thing, 1);
                    return;
                }
                if (Vodyanoy.this.level() instanceof ServerLevel level) {
                    Cups.of(level).take(this.thing);
                    Vodyanoy.this.swingForAttack(InteractionHand.MAIN_HAND);
                    level.playSound(null, Vodyanoy.this.blockPosition(), SoundEvents.DECORATED_POT_INSERT, SoundSource.NEUTRAL, 1, 0.8f);
                }
                this.thing = null;
            }
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(CUPS, 0);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.tickCount % 20 == 0) this.entityData.set(CUPS, Math.min(6, (Cups.of(level).size() + 1) / 2));
            if (this.rage > 0 && --this.rage == 0) {
                this.setTarget(null);
                this.setLastHurtByMob(null);
            }
        }

        @Override
        protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            if (hand != InteractionHand.MAIN_HAND || this.getTarget() != null) return InteractionResult.PASS;
            if (!(this.level() instanceof ServerLevel level)) return InteractionResult.SUCCESS;
            Cups cups = Cups.of(level);
            ItemStack held = player.getItemInHand(hand);
            String says = cups.size() == 0 ? "empty" : held.is(Items.WATER_BUCKET) ? "gives" : "full";
            player.sendOverlayMessage(Component.translatable("entity.spacers.vodyanoy." + says, cups.size()));
            level.playSound(null, this.blockPosition(), SoundEvents.FROG_AMBIENT, SoundSource.NEUTRAL, 1, 0.5f);
            if (!says.equals("gives")) return InteractionResult.SUCCESS;
            if (!player.hasInfiniteMaterials()) player.setItemInHand(hand, new ItemStack(Items.BUCKET));
            for (ItemStack s : cups.give(Integer.MAX_VALUE)) player.getInventory().placeItemBackInInventory(s, Prediction.SERVER_ONLY);
            level.playSound(null, this.blockPosition(), SoundEvents.GENERIC_DRINK.value(), SoundSource.NEUTRAL, 1, 0.7f);
            level.sendParticles(ParticleTypes.SPLASH, this.getX(), this.getY() + 1.4, this.getZ(), 20, 0.5, 0.3, 0.5, 0);
            return InteractionResult.SUCCESS;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!super.hurtServer(level, source, amount)) return false;
            if (source.getEntity() instanceof LivingEntity && this.isAlive()) {
                this.rage = RAGE;
                int n = Cups.of(level).size();
                if (n > 0) this.spill(level, Math.max(1, n / 6));
            }
            return true;
        }

        /** Cups break, and what was in them lies about. */
        private void spill(ServerLevel level, int n) {
            for (ItemStack s : Cups.of(level).give(n)) this.spawnAtLocation(level, s);
            level.playSound(null, this.blockPosition(), SoundEvents.DECORATED_POT_SHATTER, SoundSource.NEUTRAL, 1, 1.2f);
        }

        @Override
        public void die(DamageSource source) {
            if (this.level() instanceof ServerLevel level) this.spill(level, Integer.MAX_VALUE);
            super.die(source);
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.FROG_AMBIENT;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.FROG_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.FROG_DEATH;
        }

        @Override
        public float getVoicePitch() {
            return 0.45f;
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            super.registerControllers(controllers);
            controllers.add(new AnimationController<Vodyanoy>("cups", 0, test -> test.setAndContinue(FULL[Mth.clamp(this.entityData.get(CUPS), 0, 6)])));
        }
    }

    // --- the snake with one's own face ---

    /**
     * Ilomba: a snake of ice that stands between the blades like somebody waiting, and wears the face of whoever comes near. As long as it does, half of what is done to it is done to them.
     * Warmth melts the face away: then it is only a snake, but a quick one.
     */
    public static class Ilomba extends DungeonMob {
        static final double WAITS = 11, FEELS = 48;
        /** Block light that melts its face, as it does nitrogen ice. */
        static final int WARM = 12;
        private static final EntityDataAccessor<Integer> FACE = SynchedEntityData.defineId(Ilomba.class, EntityDataSerializers.INT);
        private static final EntityDataAccessor<Boolean> MELTED = SynchedEntityData.defineId(Ilomba.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation WORN = RawAnimation.begin().thenLoop("worn"), SNAKE = RawAnimation.begin().thenLoop("melted"), BITE = RawAnimation.begin().thenPlay("bite");

        public Ilomba(EntityType<? extends Ilomba> type, Level level) {
            super(type, level, 12);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 40).add(Attributes.ATTACK_DAMAGE, 6).add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.FOLLOW_RANGE, WAITS).add(Attributes.STEP_HEIGHT, 1.1);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1, false));
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(FACE, -1).define(MELTED, false);
        }

        public boolean melted() {
            return this.entityData.get(MELTED);
        }

        /** Whose face it wears; {@code null} if it wears none, or that one is not here. */
        public @Nullable Player face() {
            return !this.melted() && this.level().getEntity(this.entityData.get(FACE)) instanceof Player p ? p : null;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.melted() || this.tickCount % 10 != 0) return;
            if (this.face() == null) {
                Player p = level.getNearestPlayer(this, FEELS);
                if (p != null) this.entityData.set(FACE, p.getId());
            }
            if (this.isOnFire() || level.getBrightness(LightLayer.BLOCK, this.blockPosition().above(2)) >= WARM || level.getBrightness(LightLayer.BLOCK, this.blockPosition()) >= WARM) this.melt(level);
        }

        private void melt(ServerLevel level) {
            this.entityData.set(MELTED, true);
            this.quicken();
            level.sendParticles(ParticleTypes.DRIPPING_WATER, this.getX(), this.getY() + 2.6, this.getZ(), 30, 0.3, 0.3, 0.3, 0);
            level.sendParticles(ParticleTypes.CLOUD, this.getX(), this.getY() + 2.6, this.getZ(), 12, 0.3, 0.3, 0.3, 0.02);
            level.playSound(null, this.blockPosition(), SoundEvents.FIRE_EXTINGUISH, SoundSource.HOSTILE, 1, 0.6f);
            level.playSound(null, this.blockPosition(), SoundEvents.CAT_HISS_BABY.value(), SoundSource.HOSTILE, 1.5f, 0.5f);
        }

        private void quicken() {
            this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.33);
            this.getAttribute(Attributes.FOLLOW_RANGE).setBaseValue(28);
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            float before = this.getHealth();
            if (!super.hurtServer(level, source, amount)) return false;
            Player p = this.face();
            float lost = before - Math.max(0, this.getHealth());
            if (p != null && lost > 0 && p.distanceTo(this) < FEELS) { // it is worn by them, and they feel it
                p.hurtServer(level, this.damageSources().thorns(this), lost / 2);
                if (p instanceof ServerPlayer s) s.sendOverlayMessage(Component.translatable("entity.spacers.ilomba.feels"));
            }
            return true;
        }

        @Override
        public boolean doHurtTarget(ServerLevel level, Entity target) {
            this.triggerAnim("bite", "bite");
            return super.doHurtTarget(level, target);
        }

        @Override
        protected @Nullable SoundEvent getAmbientSound() {
            return this.melted() ? SoundEvents.CAT_HISS_BABY.value() : null; // as long as it plays somebody it says nothing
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
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putBoolean("melted", this.melted());
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.entityData.set(MELTED, in.getBooleanOr("melted", false));
            if (this.melted()) this.quicken();
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            super.registerControllers(controllers);
            controllers.add(new AnimationController<Ilomba>("head", 0, test -> test.setAndContinue(this.melted() ? SNAKE : WORN)));
            controllers.add(new AnimationController<Ilomba>("bite", 2, test -> PlayState.STOP).triggerableAnim("bite", BITE));
        }
    }
}
