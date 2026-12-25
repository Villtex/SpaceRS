package de.spacers.mob;

import java.util.UUID;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;
import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.life.JetpackItem;
import de.spacers.life.Weightless;
import de.spacers.ship.Shipyard;
import de.spacers.world.DriftRock;
import de.spacers.world.RingTerrain;
import de.spacers.world.SaturnRings;
import de.spacers.world.Spokes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.UUIDUtil;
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
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.neoforged.neoforge.entity.PartEntity;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

/**
 * The life of Saturn's rings (docs/planeten/saturn-kreaturen.md): nothing here walks. The shepherd moon (a Saturn in little that brings back who
 * drifts away), the bolas (two heads on a sinew that wind round their prey), the spoke fan (lives in the spokes, its lightning climbs from rib to
 * rib) and the helmling (a hermit in a space helmet in the ice mines, thirsty for hydrogen). None breathes (tag {@code can_breathe_under_water}).
 */
public final class RingMob {
    private RingMob() {}

    // --- spawning ---

    /** Every 5 seconds round each player in the rings. There is hardly any night, so numbers keep them rare, not light; none in the bays of the ice mines or on ships. */
    public static void tick(LevelTickEvent.Post e) {
        if (!(e.getLevel() instanceof ServerLevel level) || !SaturnRings.weightless(level) || level.getGameTime() % 100 != 0 || !level.getGameRules().get(GameRules.SPAWN_MOBS)) return;
        RandomSource r = level.getRandom();
        boolean monsters = level.getDifficulty() != Difficulty.PEACEFUL && level.getGameRules().get(GameRules.SPAWN_MONSTERS);
        for (ServerPlayer p : level.players()) {
            double at = Math.hypot(p.getX(), p.getZ()), full = RingTerrain.density(at);
            if (p.isSpectator() || full < 0.2 || Math.abs(p.getY() - RingTerrain.PLANE) > 90) continue; // not in the C ring or the gaps
            if (r.nextInt(30) == 0 && JupiterMob.near(level, ShepherdMoon.class, p, 96) == 0) spawn(level, p, Content.SHEPHERD_MOON.get(), false);
            if (!monsters) continue;
            boolean peaks = at > RingTerrain.CASSINI - 400 && at < RingTerrain.CASSINI;
            if (at < RingTerrain.CASSINI && r.nextInt(peaks ? 8 : 20) == 0 && JupiterMob.near(level, Bolas.class, p, 64) < 2) spawn(level, p, Content.BOLAS.get(), false);
            if (Spokes.at(p.getX(), p.getZ(), level.getGameTime()) > 0.2 && r.nextInt(2) == 0 && JupiterMob.near(level, SpokeFan.class, p, 64) < 2) spawn(level, p, Content.SPOKE_FAN.get(), true);
        }
    }

    /** Tries a few places 24 to 44 blocks from the player, about as high as they are. */
    private static void spawn(ServerLevel level, Player player, EntityType<? extends Mob> type, boolean spoke) {
        RandomSource r = level.getRandom();
        for (int i = 0; i < 8; i++) {
            double a = r.nextDouble() * Math.PI * 2, d = 24 + 20 * r.nextDouble(), x = player.getX() + d * Math.cos(a), z = player.getZ() + d * Math.sin(a);
            double y = Mth.clamp(player.getY() + 24 * (r.nextDouble() - 0.5), RingTerrain.PLANE - 40, RingTerrain.PLANE + 40);
            if (RingTerrain.atMine(x, z) || spoke && Spokes.at(x, z, level.getGameTime()) < 0.4 || !level.getChunkSource().hasChunk(Mth.floor(x) >> 4, Mth.floor(z) >> 4)) continue;
            Mob mob = type.create(level, EntitySpawnReason.NATURAL);
            if (mob == null) return;
            mob.snapTo(x, y, z, r.nextFloat() * 360, 0);
            if (!level.noCollision(mob, mob.getBoundingBox().inflate(1)) || Shipyard.hit(level, mob.getBoundingBox().inflate(4)) != null) continue;
            level.addFreshEntity(mob);
            return;
        }
    }

    // --- shared ---

    static boolean prey(LivingEntity e) {
        return e.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(e);
    }

    /** Brings {@code mob} nearer to the speed {@code want}, by {@code force} a tick at most. */
    static void steer(Mob mob, Vec3 want, double force) {
        Vec3 v = mob.getDeltaMovement(), d = want.subtract(v);
        mob.setDeltaMovement(d.length() <= force ? want : v.add(d.normalize().scale(force)));
    }

    /** A hit without Vanilla's knockback: without weight it would send its victim off for ever, on black ice out of the grip that holds it. */
    static boolean strike(ServerLevel level, Mob by, LivingEntity e) {
        Vec3 v = e.getKnownMovement();
        if (!e.hurtServer(level, by.damageSources().mobAttack(by), (float) by.getAttributeValue(Attributes.ATTACK_DAMAGE))) return false;
        EuropaMob.drag(e, v);
        return true;
    }

    /** The first solid thing between two points, a ship's hull too (Vanilla's line of sight looks through it: its blocks are in the shipyard). */
    private static BlockHitResult first(Entity e, Vec3 from, Vec3 to) {
        ClipContext ctx = new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, e);
        return Shipyard.clip(e.level(), ctx, e.level().clip(ctx), CollisionContext.of(e));
    }

    private static boolean open(Entity e, Vec3 from, Vec3 to) {
        return first(e, from, to).getType() == HitResult.Type.MISS;
    }

    /** Whether {@code e} has {@code other} in sight. */
    public static boolean sees(Entity e, Entity other) {
        return open(e, EuropaMob.middle(e), EuropaMob.middle(other));
    }

    private static Vec3 anywhere(RandomSource r) {
        double y = 2 * r.nextDouble() - 1, a = 2 * Math.PI * r.nextDouble(), flat = Math.sqrt(1 - y * y);
        return new Vec3(flat * Math.cos(a), y, flat * Math.sin(a));
    }

    /** Finds a way round the rocks: straight on, or for a moment to whichever side is free. */
    private static final class Pilot {
        private Vec3 round = Vec3.ZERO;
        private int left;

        Vec3 way(Mob mob, Vec3 to) {
            Vec3 at = EuropaMob.middle(mob), d = to.subtract(at);
            if (d.lengthSqr() < 1e-4) return Vec3.ZERO;
            Vec3 dir = d.normalize();
            if (this.left > 0) {
                this.left--;
                return this.round;
            }
            double look = Math.min(d.length(), 4);
            if (!mob.horizontalCollision && !mob.verticalCollision && open(mob, at, at.add(dir.scale(look)))) return dir;
            for (int i = 0; i < 10; i++) {
                Vec3 side = anywhere(mob.getRandom()).add(dir.scale(0.6)).normalize();
                if (side.dot(dir) < 0 || !open(mob, at, at.add(side.scale(4)))) continue;
                this.round = side;
                this.left = 12;
                return side;
            }
            return dir;
        }
    }

    /** A hunter without weight: own steering, no drag, no paths. Its state and the ticks since it changed are known on both sides. */
    abstract static class Drifter extends DungeonMob {
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(Drifter.class, EntityDataSerializers.BYTE);
        final Pilot pilot = new Pilot();
        int clock, pause;
        private Vec3 idle = Vec3.ZERO;

        Drifter(EntityType<? extends Drifter> type, Level level, int xp) {
            super(type, level, xp);
            this.lookControl = new LookControl(this) {
                @Override
                public void tick() {
                    // EuropaMob.face turns it; Vanilla's would level it every tick
                }
            };
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, (byte) 0);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        void setState(byte state) {
            this.entityData.set(STATE, state);
            this.clock = 0;
        }

        @Override
        public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
            super.onSyncedDataUpdated(data);
            if (data.equals(STATE)) this.clock = 0;
        }

        @Override
        protected void registerGoals() {}

        /** Whom it hunts: whoever hurt it, else the nearest player it sees within {@code range}. */
        @Nullable LivingEntity hunt(ServerLevel level, double range) {
            LivingEntity t = this.getTarget();
            if (t != null && (!prey(t) || t.distanceToSqr(this) > 4 * range * range)) this.setTarget(t = null);
            if (t == null && this.tickCount % 10 == 0) {
                t = level.getNearestPlayer(this.getX(), this.getY(), this.getZ(), range, e -> e instanceof Player p && prey(p) && sees(this, p));
                if (t != null) this.setTarget(t);
            }
            return t;
        }

        /** Nothing to do: drifts along slowly, now and then another way. */
        void idle(double speed) {
            if (this.idle == Vec3.ZERO || this.random.nextInt(120) == 0 || this.horizontalCollision || this.verticalCollision) this.idle = anywhere(this.random).multiply(1, 0.4, 1).scale(speed);
            steer(this, this.idle, 0.01);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.pause > 0) this.pause--;
        }

        @Override
        public void tick() {
            super.tick();
            this.clock++;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!super.hurtServer(level, source, amount)) return false;
            if (source.getEntity() instanceof LivingEntity by && prey(by)) this.setTarget(by);
            return true;
        }

        @Override
        public void travel(Vec3 input) {
            this.move(MoverType.SELF, this.getDeltaMovement());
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
        public boolean checkSpawnRules(LevelAccessor level, EntitySpawnReason reason) {
            return true;
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }
    }

    // --- shepherd moon ---

    /**
     * Shepherd moon: a little moon with a ring of its own. Who drifts away without a pack it takes in tow to the nearest rock. Fed with snowballs it goes with
     * its friend for {@link #FED} ticks each, and its ring catches drifting rocks and shots on their way to them. It never defends itself.
     */
    public static class ShepherdMoon extends PathfinderMob implements GeoEntity {
        /** A snowball lasts so long, and it eats up to so many ahead. */
        static final int FED = 12_000, MOST = 3 * FED;
        /** Looks for the lost this far off, once they have drifted for so many ticks; looks for rocks this far from them; tows at this speed, blocks/tick, for so long at most. */
        static final double SEES = 48, ROCKS = 40, TOWS = 0.3;
        static final int LOST = 60, LONGEST = 600;
        /** Its ring catches rocks and shots this near to its friend. */
        static final double CATCHES = 5, SHOTS = 3.5;
        public static final byte IDLE = 0, FOLLOW = 1, TOW = 2;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(ShepherdMoon.class, EntityDataSerializers.BYTE);
        private static final RawAnimation IDLES = RawAnimation.begin().thenLoop("misc.idle"), FOLLOWS = RawAnimation.begin().thenLoop("follow"), PULLS = RawAnimation.begin().thenLoop("tow");
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private final Pilot pilot = new Pilot();
        private @Nullable UUID friend;
        private int fed, lost, towed;
        private @Nullable Player adrift;
        private @Nullable Vec3 rock;
        private Vec3 idle = Vec3.ZERO;

        public ShepherdMoon(EntityType<? extends ShepherdMoon> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 40).add(Attributes.KNOCKBACK_RESISTANCE, 0.8);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, IDLE);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        @Override
        protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (!stack.is(Items.SNOWBALL) || this.fed > MOST - FED) return super.mobInteract(player, hand);
            if (!(this.level() instanceof ServerLevel level)) return InteractionResult.SUCCESS;
            stack.consume(1, player);
            this.friend = player.getUUID();
            this.fed += FED;
            this.playSound(SoundEvents.GENERIC_EAT.value(), 1, 0.7f);
            level.sendParticles(ParticleTypes.HEART, this.getX(), this.getY() + 1.8, this.getZ(), 5, 0.5, 0.2, 0.5, 0);
            return InteractionResult.SUCCESS_SERVER;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.fed > 0 && --this.fed == 0) this.friend = null;
            Player near = this.friend != null && level.getEntity(this.friend) instanceof Player p && p.isAlive() ? p : null; // none while they are in another dimension
            this.search(level);
            this.entityData.set(STATE, this.rock != null ? TOW : near != null ? FOLLOW : IDLE);
            if (this.rock != null) this.tow(level);
            else if (near != null) this.follow(level, near);
            else {
                if (this.idle == Vec3.ZERO || this.random.nextInt(160) == 0 || this.horizontalCollision || this.verticalCollision) this.idle = anywhere(this.random).multiply(1, 0.3, 1).scale(0.04);
                steer(this, this.idle, 0.01);
                EuropaMob.face(this, this.idle, false, 2);
            }
        }

        /** Keeps an eye on whoever has lost their hold; after a while it looks for the nearest rock to bring them to. */
        private void search(ServerLevel level) {
            if (this.rock != null) return;
            if (this.adrift != null && (!this.adrift.isAlive() || this.adrift.level() != level || !Weightless.adrift(this.adrift))) this.adrift = null;
            if (this.adrift == null) {
                this.lost = 0;
                if (this.tickCount % 10 == 0) this.adrift = level.getNearestPlayer(this.getX(), this.getY(), this.getZ(), SEES, e -> e instanceof Player p && Weightless.adrift(p));
                return;
            }
            if (++this.lost < LOST || this.lost % 20 != 0) return;
            Vec3 at = EuropaMob.middle(this.adrift);
            for (int i = 0; i < 60; i++) {
                BlockHitResult hit = level.clip(new ClipContext(at, at.add(anywhere(this.random).scale(ROCKS)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
                if (hit.getType() != HitResult.Type.MISS && (this.rock == null || hit.getLocation().distanceToSqr(at) < this.rock.distanceToSqr(at))) this.rock = hit.getLocation();
            }
            this.towed = 0;
        }

        /** Flies up to them, then ahead of them to the rock; they follow as if they fell towards it. */
        private void tow(ServerLevel level) {
            Player p = this.adrift;
            if (p == null || !p.isAlive() || p.level() != level || !Weightless.adrift(p) || ++this.towed > LONGEST) {
                if (p != null && p.isAlive() && p.level() == level) {
                    EuropaMob.drag(p, Vec3.ZERO);
                    this.playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 2, 0.8f);
                    level.sendParticles(ParticleTypes.SNOWFLAKE, p.getX(), p.getY() + 1, p.getZ(), 30, 0.6, 0.8, 0.6, 0.02);
                }
                this.rock = null;
                this.adrift = null;
                return;
            }
            Vec3 at = EuropaMob.middle(p), way = this.rock.subtract(at), dir = way.normalize();
            boolean here = this.distanceToSqr(p) < 36;
            Vec3 to = here ? at.add(dir.yRot(0.9f).scale(2.6)) : at, off = to.subtract(EuropaMob.middle(this));
            steer(this, (here ? off.normalize() : this.pilot.way(this, to)).scale(Math.min(0.6, 0.15 * off.length())), 0.06);
            EuropaMob.face(this, at.subtract(EuropaMob.middle(this)), false, 12);
            if (!here) return;
            Vec3 v = p.getKnownMovement(), want = dir.scale(Math.min(TOWS, 0.08 + 0.1 * way.length()));
            EuropaMob.drag(p, v.add(want.subtract(v).scale(0.2)));
            if (this.towed % 4 == 0) level.sendParticles(ParticleTypes.SNOWFLAKE, at.x, at.y, at.z, 2, 0.5, 0.7, 0.5, 0.01);
            if (this.towed % 30 == 0) this.playSound(SoundEvents.AMETHYST_BLOCK_RESONATE, 1.5f, 0.6f);
        }

        /** Beside its friend, a little above, and between them and what comes flying. */
        private void follow(ServerLevel level, Player p) {
            double a = this.tickCount * 0.012;
            Vec3 mid = EuropaMob.middle(p), to = mid.add(3.4 * Math.cos(a), 1.6, 3.4 * Math.sin(a)), off = to.subtract(EuropaMob.middle(this));
            steer(this, off.length() < 0.4 ? p.getKnownMovement() : this.pilot.way(this, to).scale(Math.min(0.8, 0.1 * off.length())).add(p.getKnownMovement().scale(0.8)), 0.08);
            EuropaMob.face(this, mid.subtract(EuropaMob.middle(this)), false, 8);
            if (off.length() > 12) return;
            for (DriftRock r : level.getEntitiesOfClass(DriftRock.class, p.getBoundingBox().inflate(CATCHES))) {
                r.hurtServer(level, this.damageSources().mobAttack(this), 1);
                this.caught(level, r.position());
            }
            for (Projectile s : level.getEntitiesOfClass(Projectile.class, p.getBoundingBox().inflate(SHOTS), s -> s.getOwner() != p && s.getDeltaMovement().dot(mid.subtract(s.position())) > 0)) {
                this.caught(level, s.position());
                s.discard();
            }
        }

        private void caught(ServerLevel level, Vec3 at) {
            this.swingForAttack(InteractionHand.MAIN_HAND);
            this.playSound(SoundEvents.GLASS_HIT, 2, 0.6f);
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.RING_ICE.get().defaultBlockState()), at.x, at.y, at.z, 20, 0.3, 0.3, 0.3, 0.1);
        }

        @Override
        public void travel(Vec3 input) {
            this.move(MoverType.SELF, this.getDeltaMovement());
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

        /** It goes with the rock it haunts, but not while someone feeds it. */
        @Override
        public boolean removeWhenFarAway(double distanceSqr) {
            return this.fed == 0 && distanceSqr > 110 * 110;
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("fed", this.fed);
            out.storeNullable("friend", UUIDUtil.CODEC, this.friend);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.fed = in.getIntOr("fed", 0);
            this.friend = in.read("friend", UUIDUtil.CODEC).orElse(null);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<ShepherdMoon>("main", 12, test -> test.setAndContinue(switch (test.animatable().state()) {
                case FOLLOW -> FOLLOWS;
                case TOW -> PULLS;
                default -> IDLES;
            })));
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
            return SoundEvents.GLASS_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.GLASS_BREAK;
        }

        @Override
        public float getVoicePitch() {
            return 0.5f;
        }
    }

    // --- bolas ---

    /**
     * Bolas: two heads of ice whirling round the middle of the sinew between them. It whirls itself up, flies straight at where its prey will be and winds round
     * them ({@link #BINDS} ticks slowed, the pack at half thrust). If it misses it winds round the rock behind and hangs there. A blow on the sinew tears it: for
     * {@link #TORN_FOR} ticks the heads hang apart and take double.
     */
    public static class Bolas extends Drifter implements GanymedeMob.Parted {
        static final double SEES = 26, NEAR = 14, SPEED = 0.75;
        static final int WHIRLS = 25, FLIES = 45, BINDS = 60, HANGS = 50, TORN_FOR = 60;
        /** From the middle to a head, blocks; wound round someone the heads are nearer. */
        static final double ARM = 1.5, CLOSE = 0.95;
        public static final byte DRIFT = 0, WHIRL = 1, FLY = 2, WRAP = 3, STUCK = 4, TORN = 5;
        private static final EntityDataAccessor<Integer> HELD = SynchedEntityData.defineId(Bolas.class, EntityDataSerializers.INT);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), WHIRLING = RawAnimation.begin().thenLoop("whirl"), WRAPS = RawAnimation.begin().thenLoop("wrap"),
                HANGING = RawAnimation.begin().thenLoop("stuck"), LOOSE = RawAnimation.begin().thenLoop("torn");
        /** The small head and the great one. */
        private final GanymedeMob.Part[] parts = GanymedeMob.Part.of(this, 2);
        private float turn, turnO;
        private Vec3 way = Vec3.ZERO;

        public Bolas(EntityType<? extends Bolas> type, Level level) {
            super(type, level, 10);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 28).add(Attributes.ATTACK_DAMAGE, 5).add(Attributes.KNOCKBACK_RESISTANCE, 0.6);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(HELD, -1);
        }

        /** How far the heads have turned round the middle, radians from +x towards +z (the great head). */
        public float turned(float part) {
            return Mth.lerp(part, this.turnO, this.turn);
        }

        /** Whom it is wound round. */
        public @Nullable Entity held() {
            return this.entityData.get(HELD) < 0 ? null : this.level().getEntity(this.entityData.get(HELD));
        }

        private void let() {
            this.entityData.set(HELD, -1);
            this.pause = 60;
            this.setDeltaMovement(anywhere(this.random).scale(0.3));
            this.setState(DRIFT);
        }

        @Override
        public void tick() {
            super.tick();
            this.turnO = this.turn;
            this.turn += switch (this.state()) {
                case WHIRL -> 0.08f + 0.62f * Math.min(1, this.clock / (float) WHIRLS);
                case FLY -> 0.7f;
                case WRAP -> 0.35f;
                case STUCK -> 0;
                case TORN -> 0.03f;
                default -> 0.08f;
            };
            Entity e = this.held();
            this.noPhysics = this.state() == WRAP;
            if (this.state() == WRAP && e != null) this.setPos(EuropaMob.middle(e).subtract(0, 0.5, 0)); // on both sides, so that it stays on them
            double arm = this.state() == WRAP ? CLOSE : this.state() == TORN ? ARM + 0.3 : ARM;
            for (GanymedeMob.Part p : this.parts) {
                double s = p.index == 0 ? -arm : arm;
                p.place(this.position().add(s * Math.cos(this.turn), p.index == 0 ? 0.15 : 0, s * Math.sin(this.turn)), p.index == 0 ? 0.75 : 0.95, p.index == 0 ? 0.75 : 1.1);
            }
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity t = this.hunt(level, SEES);
            switch (this.state()) {
                case WHIRL -> {
                    steer(this, Vec3.ZERO, 0.03);
                    if (t == null) this.setState(DRIFT);
                    else if (this.clock % 5 == 0) this.playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 0.8f, 0.5f + this.clock * 0.03f);
                    if (t == null || this.clock < WHIRLS) return;
                    Vec3 at = EuropaMob.middle(this), to = EuropaMob.middle(t);
                    this.way = to.add(t.getKnownMovement().scale(to.distanceTo(at) / SPEED)).subtract(at).normalize();
                    this.playSound(SoundEvents.TRIDENT_THROW.value(), 1.5f, 0.5f);
                    this.setState(FLY);
                }
                case FLY -> this.fly(level);
                case WRAP -> this.bind();
                case STUCK -> {
                    this.setDeltaMovement(Vec3.ZERO);
                    if (this.clock > HANGS) this.setState(DRIFT);
                }
                case TORN -> {
                    steer(this, Vec3.ZERO, 0.02);
                    if (this.clock <= TORN_FOR) return;
                    this.playSound(SoundEvents.SLIME_ATTACK, 1.5f, 0.6f);
                    this.pause = 20;
                    this.setState(DRIFT);
                }
                default -> {
                    if (t == null) {
                        this.idle(0.05);
                        return;
                    }
                    double far = t.distanceTo(this);
                    boolean sees = sees(this, t);
                    Vec3 dir = this.pilot.way(this, EuropaMob.middle(t));
                    steer(this, far > NEAR || !sees ? dir.scale(0.22) : far < 6 ? dir.scale(-0.12) : dir.yRot(1.4f).scale(0.1), 0.02); // circles at a throw's distance
                    if (this.pause == 0 && sees && far < NEAR) this.setState(WHIRL);
                }
            }
        }

        private void fly(ServerLevel level) {
            if (this.clock > 1 && (this.horizontalCollision || this.verticalCollision)) {
                this.playSound(SoundEvents.LEAD_TIED, 3, 0.6f);
                level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.RING_ICE.get().defaultBlockState()), this.getX(), this.getY() + 0.5, this.getZ(), 40, 0.8, 0.5, 0.8, 0.1);
                this.setDeltaMovement(Vec3.ZERO);
                this.pause = 20;
                this.setState(STUCK);
                return;
            }
            if (this.clock > FLIES) {
                this.pause = 40;
                this.setState(DRIFT);
                return;
            }
            this.setDeltaMovement(this.way.scale(SPEED));
            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(0.6).expandTowards(this.way.scale(SPEED)), e -> !(e instanceof Bolas) && prey(e) && sees(this, e))) {
                if (!strike(level, this, e)) continue;
                this.playSound(SoundEvents.LEAD_TIED, 3, 0.8f);
                this.entityData.set(HELD, e.getId());
                this.setDeltaMovement(Vec3.ZERO);
                this.setState(WRAP);
                return;
            }
        }

        /** Wound round someone: slow they are, and slower their pack ({@link Weightless}). */
        private void bind() {
            this.setDeltaMovement(Vec3.ZERO);
            if (this.clock > BINDS || !(this.held() instanceof LivingEntity e) || !prey(e)) {
                this.let();
                return;
            }
            if (this.clock % 5 == 1) e.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 12, 3, false, false, true), this);
            if (this.clock % 20 == 10) this.playSound(SoundEvents.SLIME_SQUISH, 1, 0.6f);
        }

        /** Its middle is the sinew: hit there it tears, except round someone, where any blow makes it let go. */
        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            return this.struck(level, source, amount, true);
        }

        @Override
        public boolean hurtPart(ServerLevel level, GanymedeMob.Part part, DamageSource source, float amount) {
            return this.struck(level, source, amount, false);
        }

        private boolean struck(ServerLevel level, DamageSource source, float amount, boolean sinew) {
            if (!super.hurtServer(level, source, this.state() == TORN ? 2 * amount : amount)) return false;
            if (!this.isAlive() || source.getEntity() == null) return true;
            if (this.state() == WRAP) this.let();
            else if (sinew && this.state() != TORN) {
                this.playSound(SoundEvents.LEAD_BREAK, 3, 0.5f);
                level.sendParticles(ParticleTypes.CRIT, this.getX(), this.getY() + 0.5, this.getZ(), 25, 0.2, 0.2, 0.2, 0.4);
                this.setState(TORN);
            }
            return true;
        }

        @Override
        public boolean pickable(GanymedeMob.Part part) {
            return true;
        }

        @Override
        public boolean solid(GanymedeMob.Part part) {
            return false;
        }

        /** Round someone only its heads can be hit, else it would be in the way of all they do. */
        @Override
        public boolean isPickable() {
            return super.isPickable() && this.state() != WRAP;
        }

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
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<Bolas>("main", 3, test -> test.setAndContinue(switch (test.animatable().state()) {
                case WHIRL, FLY -> WHIRLING;
                case WRAP -> WRAPS;
                case STUCK -> HANGING;
                case TORN -> LOOSE;
                default -> IDLE;
            })));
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

    // --- spoke fan ---

    /**
     * Spoke fan: drifts folded through a spoke. Seeing prey it opens, and a spark climbs from rib to rib; when it has reached the last ({@link #CHARGE} ticks) the
     * bolt strikes, unless a rock is in between by then. A blow while it charges makes it snap shut. Spent it tumbles, dark and helpless, for {@link #SPENDS}
     * ticks. It fades when its spoke has gone.
     */
    public static class SpokeFan extends Drifter {
        static final double SEES = 22, NEAR = 14;
        /** Its spark needs {@link #RIB} ticks from rib to rib (tools/textures.py, charge). */
        static final int CHARGE = 50, RIB = 5, SPENDS = 80, FADES = 200;
        public static final byte FOLDED = 0, CHARGES = 1, SPENT = 2;
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), OPENS = RawAnimation.begin().thenPlayAndHold("charge"), LIMP = RawAnimation.begin().thenLoop("spent");
        private int alone;

        public SpokeFan(EntityType<? extends SpokeFan> type, Level level) {
            super(type, level, 12);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 24).add(Attributes.ATTACK_DAMAGE, 8).add(Attributes.KNOCKBACK_RESISTANCE, 0.5);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            this.alone = SaturnRings.weightless(level) && Spokes.at(this.getX(), this.getZ(), level.getGameTime()) < 0.1 && !this.isPersistenceRequired() ? this.alone + 1 : 0;
            if (this.alone > FADES) {
                level.sendParticles(ParticleTypes.LARGE_SMOKE, this.getX(), this.getY() + 1, this.getZ(), 20, 0.2, 0.8, 0.2, 0.01);
                this.discard();
                return;
            }
            LivingEntity t = this.hunt(level, SEES);
            switch (this.state()) {
                case CHARGES -> this.charge(level, t);
                case SPENT -> {
                    steer(this, Vec3.ZERO, 0.004);
                    if (this.clock < SPENDS) return;
                    this.pause = 40;
                    this.setState(FOLDED);
                }
                default -> {
                    if (t == null) {
                        this.idle(0.06);
                        EuropaMob.face(this, this.getDeltaMovement(), false, 3);
                        return;
                    }
                    double far = t.distanceTo(this);
                    boolean sees = sees(this, t);
                    Vec3 dir = this.pilot.way(this, EuropaMob.middle(t));
                    steer(this, dir.scale(far > NEAR || !sees ? 0.2 : far < 7 ? -0.15 : 0), 0.02);
                    EuropaMob.face(this, t.position().subtract(this.position()), false, 10);
                    if (this.pause > 0 || !sees || far > NEAR + 2) return;
                    this.playSound(SoundEvents.ENDER_DRAGON_FLAP, 1.5f, 1.4f);
                    this.setState(CHARGES);
                }
            }
        }

        private Vec3 tips() {
            return this.position().add(0, 2.2, 0);
        }

        private void charge(ServerLevel level, @Nullable LivingEntity t) {
            steer(this, Vec3.ZERO, 0.03);
            if (t == null) {
                this.setState(FOLDED);
                return;
            }
            EuropaMob.face(this, t.position().subtract(this.position()), false, 12);
            if (this.clock % RIB == 0 && this.clock < CHARGE) this.playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 2.5f, 0.5f + 0.15f * this.clock / RIB);
            if (this.clock < CHARGE) return;
            Vec3 from = this.tips(), to = EuropaMob.middle(t);
            BlockHitResult hit = first(this, from, to);
            boolean free = hit.getType() == HitResult.Type.MISS && from.distanceTo(to) < SEES + 4;
            bolt(level, from, free ? to : hit.getLocation());
            if (free) strike(level, this, t);
            this.playSound(SoundEvents.LIGHTNING_BOLT_IMPACT, 2, 1.5f);
            this.setState(SPENT);
        }

        /** A jagged line of sparks. */
        private static void bolt(ServerLevel level, Vec3 from, Vec3 to) {
            RandomSource r = level.getRandom();
            int legs = Math.max(2, (int) from.distanceTo(to) / 2);
            Vec3 a = from;
            for (int i = 1; i <= legs; i++) {
                Vec3 b = from.lerp(to, i / (double) legs).add(i == legs ? Vec3.ZERO : anywhere(r).scale(0.7));
                int n = (int) (a.distanceTo(b) * 5) + 1;
                for (int k = 0; k < n; k++) {
                    Vec3 at = a.lerp(b, k / (double) n);
                    level.sendParticles(k % 3 == 0 ? ParticleTypes.END_ROD : ParticleTypes.ELECTRIC_SPARK, true, true, at.x, at.y, at.z, 1, 0, 0, 0, 0);
                }
                a = b;
            }
            level.sendParticles(ParticleTypes.ELECTRIC_SPARK, to.x, to.y, to.z, 40, 0.3, 0.5, 0.3, 0.6);
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!super.hurtServer(level, source, amount)) return false;
            if (this.state() == CHARGES && this.isAlive()) {
                this.playSound(SoundEvents.ENDER_DRAGON_FLAP, 1.5f, 1.9f);
                level.sendParticles(ParticleTypes.ELECTRIC_SPARK, this.getX(), this.getY() + 1.6, this.getZ(), 30, 0.8, 0.6, 0.8, 0.3);
                Vec3 from = source.getSourcePosition();
                this.setDeltaMovement(from == null ? Vec3.ZERO : this.position().subtract(from).normalize().scale(0.15));
                this.setState(SPENT);
            }
            return true;
        }

        /** Lightning feeds it. */
        @Override
        public void thunderHit(ServerLevel level, net.minecraft.world.entity.LightningBolt bolt) {
            this.heal(6);
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && this.state() != SPENT && this.random.nextInt(this.state() == CHARGES ? 2 : 12) == 0)
                this.level().addParticle(ParticleTypes.ELECTRIC_SPARK, this.getRandomX(1), this.getY() + 1 + 1.6 * this.random.nextDouble(), this.getRandomZ(1), 0, 0, 0);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<SpokeFan>("main", 3, test -> test.setAndContinue(switch (test.animatable().state()) {
                case CHARGES -> OPENS;
                case SPENT -> LIMP;
                default -> IDLE;
            })));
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

    // --- helmling ---

    /**
     * Helmling: a hermit in a space helmet, at home in the ice mines (their spawner). It rows to its prey's back, bites and, if there is a jetpack, sucks
     * {@link #GULPS} times {@link #GULP} mB of hydrogen out of it. Full it flees; struck then it whizzes off like a balloon let loose, bounces from wall to wall
     * and hangs there dazed.
     */
    public static class Helmling extends Drifter {
        static final double SEES = 16;
        static final int GULP = 20, GULPS = 5, EVERY = 6, FLEES = 300, WHIZZES = 45, DAZES = 70;
        public static final byte ROW = 0, SIP = 1, FULL = 2, BALLOON = 3, DAZED = 4;
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), SIPS = RawAnimation.begin().thenLoop("sip"), BULGES = RawAnimation.begin().thenLoop("full"),
                WHIZZ = RawAnimation.begin().thenLoop("balloon"), STARS = RawAnimation.begin().thenLoop("dazed");
        private int gulps;

        public Helmling(EntityType<? extends Helmling> type, Level level) {
            super(type, level, 6);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 16).add(Attributes.ATTACK_DAMAGE, 3);
        }

        /** On its prey's back, where the pack is. */
        private static Vec3 back(LivingEntity t) {
            return t.position().add(Vec3.directionFromRotation(0, t.yBodyRot).scale(-0.55)).add(0, 0.55 * t.getBbHeight() - 0.35, 0);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity t = this.hunt(level, SEES);
            switch (this.state()) {
                case SIP -> this.sip(t);
                case FULL -> {
                    if (t == null || this.clock > FLEES) {
                        if (this.clock > FLEES) this.setState(ROW); // digested
                        this.idle(0.05);
                        return;
                    }
                    Vec3 away = this.position().subtract(t.position());
                    steer(this, away.length() > 14 ? Vec3.ZERO : this.pilot.way(this, EuropaMob.middle(this).add(away.normalize().scale(6))).scale(0.2), 0.03);
                    EuropaMob.face(this, away.scale(-1), true, 10);
                }
                case BALLOON -> this.whizz(level);
                case DAZED -> {
                    steer(this, Vec3.ZERO, 0.02);
                    if (this.clock > DAZES) this.setState(ROW);
                }
                default -> {
                    if (t == null) {
                        this.idle(0.05);
                        EuropaMob.face(this, this.getDeltaMovement(), true, 6);
                        return;
                    }
                    Vec3 to = back(t), off = to.subtract(this.position());
                    // rows in strokes; after a bite it backs off first
                    double stroke = 0.12 + 0.16 * Math.max(0, Math.sin(this.tickCount * 0.31));
                    steer(this, this.pause > 0 ? off.normalize().scale(-0.12) : (off.length() < 2 ? off.normalize() : this.pilot.way(this, to)).scale(Math.min(stroke + 0.1, off.length())), 0.05);
                    EuropaMob.face(this, EuropaMob.middle(t).subtract(EuropaMob.middle(this)), true, 20);
                    if (this.pause > 0 || !this.getBoundingBox().inflate(0.25).intersects(t.getBoundingBox())) return;
                    this.pause = 35;
                    this.swingForAttack(InteractionHand.MAIN_HAND);
                    if (!strike(level, this, t)) return;
                    if (t instanceof Player p && !JetpackItem.ready(p).isEmpty()) {
                        this.gulps = 0;
                        this.setState(SIP);
                    }
                }
            }
        }

        /** Hangs on their back and sucks. */
        private void sip(@Nullable LivingEntity t) {
            if (!(t instanceof Player p) || p.distanceToSqr(this) > 9) {
                this.setState(this.gulps > 0 ? FULL : ROW);
                return;
            }
            this.setDeltaMovement(back(p).subtract(this.position()).scale(0.6).add(p.getKnownMovement()));
            EuropaMob.face(this, EuropaMob.middle(p).subtract(EuropaMob.middle(this)), false, 30);
            if (this.clock % EVERY != 0) return;
            if (JetpackItem.drain(p, GULP) == 0 || ++this.gulps == GULPS) this.setState(this.gulps > 0 ? FULL : ROW);
            this.playSound(SoundEvents.HONEY_DRINK.value(), 1, 1.2f + 0.1f * this.gulps);
        }

        /** The gas shoots out behind: straight on with a wobble, off every wall. */
        private void whizz(ServerLevel level) {
            Vec3 v = this.getDeltaMovement();
            if (this.clock > WHIZZES) {
                this.setDeltaMovement(v.scale(0.2));
                this.setState(DAZED);
                return;
            }
            if (this.horizontalCollision || this.verticalCollision || v.lengthSqr() < 0.01) {
                v = anywhere(this.random).subtract(v.normalize().scale(0.6)).normalize().scale(0.5);
                this.playSound(SoundEvents.COPPER_HIT, 1, 1.4f);
            }
            this.setDeltaMovement(v.add(anywhere(this.random).scale(0.14)).normalize().scale(0.6 - 0.3 * this.clock / WHIZZES));
            EuropaMob.face(this, this.getDeltaMovement(), true, 60);
            Vec3 out = this.getDeltaMovement().scale(-0.5);
            level.sendParticles(ParticleTypes.CLOUD, this.getX(), this.getY() + 0.4, this.getZ(), 0, out.x, out.y, out.z, 1);
            if (this.clock % 3 == 1) this.playSound(Content.JETPACK_SOUND.get(), 0.8f, 2 - this.clock / (float) WHIZZES);
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean gas = this.state() == FULL || this.state() == SIP && this.gulps > 0;
            if (!super.hurtServer(level, source, amount)) return false;
            if (!gas || !this.isAlive()) return true;
            Vec3 from = source.getSourcePosition();
            this.setDeltaMovement((from == null ? anywhere(this.random) : EuropaMob.middle(this).subtract(from)).normalize().scale(0.6));
            this.setState(BALLOON);
            return true;
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<Helmling>("main", 4, test -> test.setAndContinue(switch (test.animatable().state()) {
                case SIP -> SIPS;
                case FULL -> BULGES;
                case BALLOON -> WHIZZ;
                case DAZED -> STARS;
                default -> IDLE;
            })));
        }

        @Override
        protected SoundEvent getAmbientSound() {
            return SoundEvents.AXOLOTL_IDLE_AIR;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.COPPER_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.GLASS_BREAK;
        }
    }
}
