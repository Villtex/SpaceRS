package de.spacers.mob;

import java.util.List;
import java.util.UUID;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;
import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.ship.Pose;
import de.spacers.ship.Rivets;
import de.spacers.ship.Seat;
import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import de.spacers.world.DriftStationLayout;
import de.spacers.world.Neptune;
import de.spacers.world.NeptuneAir;
import de.spacers.world.NeptuneIce;
import de.spacers.world.RingDensity;
import de.spacers.world.RingTerrain;
import net.minecraft.core.BlockPos;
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
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/**
 * The life of Neptune (docs/planeten/neptun-kreaturen.md): up in the wind the front rider, which comes shortly before a shock front, and the shroud, a sheet that
 * wraps itself round one; in the drift ice the borer; in the sea the hippocamp and the siren. None breathes, and neither pressure, cold nor heat harms them
 * (tag {@code can_breathe_under_water}).
 */
public final class NeptuneMob {
    private NeptuneMob() {}

    /** Ticks between two breaths of whatever sleeps down there: forty minutes (docs/planeten/neptun-boss.md). */
    private static final int BREATH = 48_000;

    // --- spawning ---

    public static void tick(ServerLevel level) {
        if (level.dimension() != Neptune.DIMENSION) return;
        long time = level.getGameTime();
        if (time % BREATH == 0) for (ServerPlayer p : level.players()) if (p.getY() < NeptuneAir.WATER) level.playSound(null, p.getX(), p.getY() - 30, p.getZ(), Content.SEA_BREATH_SOUND.get(), SoundSource.AMBIENT, 6, 0.8f);
        if (time % 40 == 0) SeaGod.sits(level);
        if (time % 20 != 0 || !level.getGameRules().get(GameRules.SPAWN_MOBS)) return;
        boolean monsters = level.getDifficulty() != Difficulty.PEACEFUL && level.getGameRules().get(GameRules.SPAWN_MONSTERS);
        NeptuneAir.Spot spot = NeptuneAir.spot(time);
        for (ServerPlayer p : level.players()) {
            if (p.isSpectator()) continue;
            riders(level, p, time, spot);
            if (time % 100 != 0) continue;
            if (p.getY() < NeptuneAir.WATER) sea(level, p, monsters);
            else if (monsters && level.getRandom().nextInt(4) == 0 && p.getY() < NeptuneAir.TOP && spot.power() > 0.5 && Math.abs(spot.at(p.getX(), p.getZ()) - 1) < 0.2 && JupiterMob.near(level, Shroud.class, p, 80) < 2) {
                double a = level.getRandom().nextDouble() * Math.PI * 2;
                put(level, Content.SHROUD.get(), p.position().add(32 * Math.cos(a), 6, 32 * Math.sin(a)));
            }
        }
    }

    /** How long before a front the riders come, ticks, and how many blocks upwind they are first seen. */
    private static final int AHEAD = 200;
    private static final double UPWIND = 56;

    private static void riders(ServerLevel level, Player p, long time, NeptuneAir.Spot spot) {
        double front = NeptuneAir.front(p.getX(), p.getZ(), time) - AHEAD * NeptuneAir.FRONT_SPEED;
        if (front < 0 || front >= 20 * NeptuneAir.FRONT_SPEED || NeptuneAir.fronts(p.getX(), p.getZ(), p.getY(), spot) < 0.3 || JupiterMob.near(level, FrontRider.class, p, 96) > 1) return;
        RandomSource r = level.getRandom();
        double z = p.getZ() + 16 * (r.nextDouble() - 0.5);
        for (int i = 5 + r.nextInt(4); i > 0; i--) {
            Mob rider = put(level, Content.FRONT_RIDER.get(), new Vec3(p.getX() + UPWIND + 8 * r.nextDouble(), p.getY() + 2 + 6 * r.nextDouble(), z + 14 * (r.nextDouble() - 0.5)));
            if (rider != null) rider.setDeltaMovement(-1.4, 0, 0);
        }
    }

    private static void sea(ServerLevel level, Player p, boolean monsters) {
        RandomSource r = level.getRandom();
        double a = r.nextDouble() * Math.PI * 2, d = 30 + 14 * r.nextDouble();
        Vec3 at = new Vec3(p.getX() + d * Math.cos(a), Mth.clamp(p.getY() + 24 * (r.nextDouble() - 0.5), NeptuneAir.FLOOR + 20, NeptuneAir.WATER - 12), p.getZ() + d * Math.sin(a));
        if (r.nextInt(12) == 0 && JupiterMob.near(level, Hippocamp.class, p, 96) == 0)
            for (int i = 3 + r.nextInt(3); i > 0; i--) put(level, Content.HIPPOCAMP.get(), at.add(10 * (r.nextDouble() - 0.5), 6 * (r.nextDouble() - 0.5), 10 * (r.nextDouble() - 0.5)));
        else if (monsters && r.nextInt(8) == 0 && JupiterMob.near(level, Siren.class, p, 80) == 0) put(level, Content.SIREN.get(), at);
        if (r.nextInt(4) != 0) return;
        // one or two in every large berg
        long salt = RingDensity.iceSalt(level.getChunkSource().randomState());
        for (RingTerrain.Body b : NeptuneIce.bergs(p.getBlockX() - 32, p.getBlockZ() - 32, p.getBlockX() + 32, p.getBlockZ() + 32, salt)) {
            double wide = b.wide() / NeptuneIce.REACH;
            if (wide < 22 || NeptuneIce.built(b.x(), b.z()) || level.getEntitiesOfClass(IceBorer.class, new net.minecraft.world.phys.AABB(BlockPos.containing(b.x(), b.y(), b.z())).inflate(wide * 1.4)).size() >= (wide > 32 ? 2 : 1)) continue;
            for (int i = 0; i < 12; i++) {
                Vec3 in = new Vec3(b.x(), b.y(), b.z()).add(new Vec3(r.nextGaussian(), 0.6 * r.nextGaussian(), r.nextGaussian()).scale(0.3 * wide));
                if (!IceBorer.deep(in, salt) || !level.getChunkSource().hasChunk(Mth.floor(in.x) >> 4, Mth.floor(in.z) >> 4)) continue;
                IceBorer borer = Content.ICE_BORER.get().create(level, EntitySpawnReason.NATURAL);
                if (borer == null) return;
                borer.snapTo(in.x, in.y - 0.9, in.z, r.nextFloat() * 360, 0);
                level.addFreshEntity(borer);
                return;
            }
        }
    }

    private static @Nullable Mob put(ServerLevel level, EntityType<? extends Mob> type, Vec3 at) {
        if (!level.getChunkSource().hasChunk(Mth.floor(at.x) >> 4, Mth.floor(at.z) >> 4) || DriftStationLayout.dry(at.x, at.y, at.z)) return null;
        Mob mob = type.create(level, EntitySpawnReason.NATURAL);
        if (mob == null) return null;
        mob.snapTo(at.x, at.y, at.z, level.getRandom().nextFloat() * 360, 0);
        if (!level.noCollision(mob, mob.getBoundingBox().inflate(0.5)) || Shipyard.hit(level, mob.getBoundingBox().inflate(1)) != null) return null;
        level.addFreshEntity(mob);
        return mob;
    }

    // --- shared ---

    /** Out in the sea of Neptune, where nothing sinks. */
    static boolean sea(Entity e) {
        return e.level().dimension() == Neptune.DIMENSION && e.getY() < NeptuneAir.WATER && !DriftStationLayout.dry(e.getX(), e.getY(), e.getZ());
    }

    /** Whom the hunters here go for: not whoever is safe inside the station. */
    static boolean prey(LivingEntity e) {
        return RingMob.prey(e) && !(e.level().dimension() == Neptune.DIMENSION && DriftStationLayout.dry(e.getX(), e.getY(), e.getZ()));
    }

    /** Does as {@code Drifter} hunters do, but holds on to {@code host}: known to both sides, so that neither lags behind. */
    abstract static class Clinger extends RingMob.Drifter {
        private static final EntityDataAccessor<Integer> HOST = SynchedEntityData.defineId(Clinger.class, EntityDataSerializers.INT);
        private static final Identifier HELD = Identifier.fromNamespaceAndPath(SpaceRS.MODID, "neptune_grip");

        Clinger(EntityType<? extends Clinger> type, Level level) {
            super(type, level, 10);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(HOST, -1);
        }

        public @Nullable LivingEntity host() {
            return this.entityData.get(HOST) >= 0 && this.level().getEntity(this.entityData.get(HOST)) instanceof LivingEntity e ? e : null;
        }

        /** One at a time: another has them already. */
        boolean taken(LivingEntity t) {
            return !this.level().getEntitiesOfClass(Clinger.class, t.getBoundingBox().inflate(4), o -> o != this && o.host() == t).isEmpty();
        }

        void grab(LivingEntity e, byte state) {
            this.entityData.set(HOST, e.getId());
            if (e.getAttribute(Attributes.JUMP_STRENGTH) != null)
                e.getAttribute(Attributes.JUMP_STRENGTH).addOrUpdateTransientModifier(new AttributeModifier(HELD, -1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
            this.setState(state);
        }

        void release() {
            LivingEntity e = this.host();
            if (e != null && e.getAttribute(Attributes.JUMP_STRENGTH) != null) e.getAttribute(Attributes.JUMP_STRENGTH).removeModifier(HELD);
            this.entityData.set(HOST, -1);
        }

        @Override
        public void remove(RemovalReason reason) {
            if (!this.level().isClientSide()) this.release();
            super.remove(reason);
        }

        @Override
        public void die(DamageSource source) {
            this.release();
            super.die(source);
        }

        /** Whoever is inside it cannot strike it. */
        @Override
        public boolean skipAttackInteraction(Entity attacker) {
            return attacker == this.host() || super.skipAttackInteraction(attacker);
        }

        @Override
        protected void pushEntities() {}
    }

    // --- front rider ---

    /**
     * Front rider: a school of them shoots through the clouds ten seconds before a shock front, plays round whoever it meets and is off with the wave. Fed with
     * helium-3 one sits down on the bow of the ship, points to where the next front will come from, and stands its fin up when that is near.
     */
    public static class FrontRider extends HullSitter {
        /** Blocks to a front from which they ride it; seconds before it one on a ship gives warning; how far it notices helium-3 and ships. */
        static final double RIDES = 110, SEES = 24;
        static final int WARNS = 15;
        private static final EntityDataAccessor<Boolean> ALERT = SynchedEntityData.defineId(FrontRider.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation SURF = RawAnimation.begin().thenLoop("misc.idle"), SIT = RawAnimation.begin().thenLoop("sit"), WARN = RawAnimation.begin().thenLoop("alert");
        private int gone;

        public FrontRider(EntityType<? extends FrontRider> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(ALERT, false);
        }

        public boolean isAlert() {
            return this.entityData.get(ALERT);
        }

        static boolean isFood(ItemStack stack) {
            return stack.is(Content.HELIUM3.get());
        }

        @Override
        protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (!isFood(stack) || this.sits()) return super.mobInteract(player, hand);
            if (!(this.level() instanceof ServerLevel level)) return InteractionResult.SUCCESS;
            stack.consume(1, player);
            this.playSound(SoundEvents.DOLPHIN_EAT, 1, 1.4f);
            level.sendParticles(ParticleTypes.HEART, this.getX(), this.getY() + 0.6, this.getZ(), 4, 0.3, 0.2, 0.3, 0);
            for (Ship ship : Shipyard.ships(level)) {
                if (!ship.rideArea(ship.pose()).inflate(SEES).contains(this.position())) continue;
                BlockPos bow = Rivets.bow(level, ship);
                if (bow == null) continue;
                this.seek(ship, bow, net.minecraft.core.Direction.UP);
                break;
            }
            return InteractionResult.SUCCESS_SERVER;
        }

        /** Flat on the deck, its nose to the east, where every front comes from. */
        @Override
        void sitAt(Vec3 at, Pose pose) {
            this.setPos(at.x, at.y, at.z);
            this.setYRot(-90);
            this.setXRot(0);
        }

        /** Blocks a front still has to go to here, or endless if none comes by. */
        private double front(ServerLevel level) {
            if (level.dimension() != Neptune.DIMENSION) return Double.MAX_VALUE;
            double time = level.getGameTime();
            return NeptuneAir.fronts(this.getX(), this.getZ(), this.getY(), NeptuneAir.spot(time)) < 0.1 ? Double.MAX_VALUE : NeptuneAir.front(this.getX(), this.getZ(), time);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            double front = this.front(level);
            if (this.sits()) {
                boolean near = front > 0 && front < 20 * WARNS * NeptuneAir.FRONT_SPEED;
                if (near && this.tickCount % 20 == 0) this.playSound(SoundEvents.DOLPHIN_AMBIENT, 1.6f, 1.5f);
                if (near != this.isAlert()) this.entityData.set(ALERT, near);
                return;
            }
            Ship ship = this.plot() < 0 ? null : this.ship();
            if (ship != null) {
                Vec3 d = Rivets.place(ship, ship.pose(), this.seat(), this.face()).subtract(this.position());
                if (d.length() < 0.8) {
                    this.settle(ship);
                    this.playSound(SoundEvents.DOLPHIN_SPLASH, 1, 1.2f);
                } else if (d.length() > 4 * SEES) this.letGo(null);
                else {
                    RingMob.steer(this, d.scale(Math.min(0.7, 0.25 * d.length() + 0.05) / d.length()).add(ship.drift()), 0.15);
                    EuropaMob.face(this, d, true, 25);
                }
                return;
            }
            if (this.plot() >= 0) this.letGo(null);
            if (Math.abs(front) < RIDES) { // up on the wave and away with it
                RingMob.steer(this, new Vec3(-NeptuneAir.FRONT_SPEED - 0.2, 0.25 * Math.sin(0.2 * this.tickCount + this.getId()), 0), 0.12);
                EuropaMob.face(this, this.getDeltaMovement(), true, 20);
                if (++this.gone > 60 && level.getNearestPlayer(this, 90) == null) this.discard();
                return;
            }
            Player p = level.getNearestPlayer(this, 72);
            Vec3 want;
            if (p != null && this.distanceTo(p) < SEES && (isFood(p.getMainHandItem()) || isFood(p.getOffhandItem()))
                    && level.getEntitiesOfClass(FrontRider.class, p.getBoundingBox().inflate(SEES), o -> !o.sits() && o.distanceToSqr(p) < this.distanceToSqr(p)).isEmpty()) {
                want = p.getEyePosition().add(p.getLookAngle().multiply(1, 0, 1).normalize().scale(1.9)).subtract(0, 0.5, 0).subtract(this.position()); // one of them comes for it
                RingMob.steer(this, want.scale(Math.min(0.6, 0.2 * want.length()) / Math.max(0.01, want.length())).add(p.getKnownMovement()), 0.16);
                EuropaMob.face(this, p.getEyePosition().subtract(this.position()), true, 20);
                return;
            }
            double a = 0.055 * this.tickCount + this.getId() * 1.3;
            Vec3 round = new Vec3(Math.cos(a) * (9 + this.getId() % 4), 3 + 2.5 * Math.sin(0.09 * this.tickCount + this.getId()), Math.sin(a) * (9 + this.getId() % 4));
            want = p == null ? this.getLookAngle().scale(4).add(0, Math.sin(0.03 * this.tickCount), 0) : p.position().add(round).subtract(this.position());
            RingMob.steer(this, want.scale(Math.min(p == null ? 0.2 : 0.95, 0.2 * want.length()) / Math.max(0.01, want.length())), 0.07);
            if (this.getDeltaMovement().lengthSqr() > 1e-3) EuropaMob.face(this, this.getDeltaMovement(), true, 14);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<FrontRider>("main", 6, test -> test.setAndContinue(!test.animatable().sits() ? SURF : test.animatable().isAlert() ? WARN : SIT)));
        }

        @Override
        protected @Nullable SoundEvent getAmbientSound() {
            return SoundEvents.DOLPHIN_AMBIENT_WATER;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.DOLPHIN_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.DOLPHIN_DEATH;
        }
    }

    // --- shroud ---

    /**
     * Shroud: hangs still among the sails of the ghost ship until someone is near, or comes drifting out of the wall of the storm. It wraps itself round its prey:
     * dark, no jumping, tighter and tighter. Turning round fast shakes it off, or somebody else strikes it down. Over a pilot it only lays itself before the eyes.
     */
    public static class Shroud extends Clinger {
        static final double SEES = 40, WAKES = 11, SPEED = 0.26;
        /** Ticks between two squeezes, and how long it keeps off once shaken off; how far one has to turn to do that, degrees, and what it forgets of that each tick. */
        static final int SQUEEZE = 20, PAUSE = 100, STALE = 400;
        static final float SHAKEN = 700, FORGETS = 6;
        /** So much damage makes it let go. */
        static final float LOOSENS = 5;
        public static final byte DRIFTS = 0, HANGS = 1, WRAPS = 2, COVERS = 3;
        private static final RawAnimation HANG = RawAnimation.begin().thenLoop("hang"), FLY = RawAnimation.begin().thenLoop("misc.idle"), WRAP = RawAnimation.begin().thenLoop("wrap");
        private float turned, last, beaten;
        private int alone;

        public Shroud(EntityType<? extends Shroud> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 20).add(Attributes.ATTACK_DAMAGE, 3);
        }

        /** Hangs itself up here, looking to {@code yaw}. */
        public void hang(float yaw) {
            this.setYRot(yaw);
            this.yBodyRot = this.yHeadRot = yaw;
            this.noPhysics = true;
            this.setState(HANGS);
        }


        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity host = this.host();
            switch (this.state()) {
                case HANGS -> {
                    this.setDeltaMovement(Vec3.ZERO);
                    Player p = level.getNearestPlayer(this.getX(), this.getY(), this.getZ(), WAKES, e -> e instanceof LivingEntity l && prey(l));
                    boolean lost = this.tickCount % 200 == 199 && Shipyard.aboard(level, this.position()) == null; // its ship has gone without it
                    if (p != null && this.clock > 40 && this.random.nextInt(30) == 0 || lost) this.unhook(p);
                }
                case WRAPS, COVERS -> this.holds(level, host);
                default -> this.drifts(level);
            }
        }

        private void unhook(@Nullable LivingEntity prey) {
            if (prey != null) this.setTarget(prey);
            this.playSound(SoundEvents.PHANTOM_FLAP, 1.6f, 0.5f);
            this.setState(DRIFTS);
        }

        private void drifts(ServerLevel level) {
            LivingEntity t = this.hunt(level, SEES);
            if (t != null && !prey(t)) this.setTarget(t = null);
            this.alone = t == null ? this.alone + 1 : 0;
            if (t == null) {
                this.idle(0.08);
                if (this.alone > STALE && !this.isPersistenceRequired()) this.discard();
                if (this.getDeltaMovement().lengthSqr() > 1e-3) EuropaMob.face(this, this.getDeltaMovement(), false, 4);
                return;
            }
            Vec3 d = EuropaMob.middle(t).subtract(EuropaMob.middle(this)), way = this.pause > 0 || d.length() < 7 && this.taken(t) ? d.normalize().scale(-0.7) : this.pilot.way(this, EuropaMob.middle(t));
            double sway = 0.09 * Math.sin(0.12 * this.tickCount);
            RingMob.steer(this, way.scale(SPEED).add(-way.z * sway, 0.03 * Math.sin(0.17 * this.tickCount), way.x * sway), 0.035);
            EuropaMob.face(this, d, false, 12);
            if (this.pause > 0 || !this.getBoundingBox().inflate(0.35).intersects(t.getBoundingBox()) || this.taken(t)) return;
            this.turned = this.beaten = 0;
            this.last = t.getYRot();
            boolean pilot = t.getVehicle() instanceof Seat;
            this.playSound(SoundEvents.ARMOR_EQUIP_LEATHER.value(), 2, 0.5f);
            this.grab(t, pilot ? COVERS : WRAPS);
            if (t instanceof ServerPlayer p) p.sendOverlayMessage(Component.translatable("entity.spacers.shroud." + (pilot ? "covers" : "wraps")));
        }

        private void holds(ServerLevel level, @Nullable LivingEntity e) {
            this.setDeltaMovement(Vec3.ZERO);
            boolean pilot = e != null && e.getVehicle() instanceof Seat;
            if (e != null) {
                this.turned = Math.max(0, this.turned + Math.abs(Mth.wrapDegrees(e.getYRot() - this.last)) - FORGETS);
                this.last = e.getYRot();
            }
            if (e == null || !prey(e) || this.turned > SHAKEN || this.beaten >= LOOSENS || pilot != (this.state() == COVERS)) {
                this.release();
                this.pause = PAUSE;
                this.playSound(SoundEvents.PHANTOM_FLAP, 2, 0.7f);
                this.setDeltaMovement(this.random.nextGaussian() * 0.15, 0.35, this.random.nextGaussian() * 0.15);
                this.setState(DRIFTS);
                return;
            }
            if (pilot) return;
            if (this.clock % 20 == 1) e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 30, 0, false, false));
            if (this.clock % SQUEEZE != 0) return;
            RingMob.strike(level, this, e);
            this.playSound(SoundEvents.WOOL_BREAK, 1.5f, 0.5f);
        }

        @Override
        public void tick() {
            this.noPhysics = this.state() != DRIFTS; // hanging it touches the sails, and a ship pushes whatever is stuck in it up on top of itself
            super.tick();
            LivingEntity e = this.host();
            if (e == null || this.state() < WRAPS) return;
            if (this.state() == WRAPS) {
                this.setPos(e.getX(), e.getY() - 0.7, e.getZ()); // it is longer than anybody
                return;
            }
            Vec3 ahead = Vec3.directionFromRotation(0, e.getVehicle() == null ? e.getYRot() : e.getVehicle().getYRot());
            this.setPos(e.getX() + 1.5 * ahead.x, e.getEyeY() - 2.4, e.getZ() + 1.5 * ahead.z);
            this.setYRot((float) (Mth.atan2(-ahead.z, -ahead.x) * Mth.RAD_TO_DEG) - 90);
            this.yBodyRot = this.yHeadRot = this.getYRot();
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!super.hurtServer(level, source, amount)) return false;
            this.beaten += amount;
            if (this.state() == HANGS) this.unhook(null);
            return true;
        }

        @Override
        public void travel(Vec3 input) {
            if (this.state() != WRAPS && this.state() != COVERS) super.travel(input);
        }

        @Override
        public boolean requiresCustomPersistence() {
            return super.requiresCustomPersistence() || this.state() == HANGS;
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putBoolean("hangs", this.state() == HANGS);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.setState(in.getBooleanOr("hangs", false) ? HANGS : DRIFTS);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<Shroud>("main", 8, test -> test.setAndContinue(switch (test.animatable().state()) {
                case WRAPS -> WRAP;
                case DRIFTS -> FLY;
                default -> HANG;
            })));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.WOOL_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.WOOL_BREAK;
        }
    }

    // --- ice borer ---

    /**
     * Ice borer: turns slowly through a berg and leaves real tunnels, but only in the hot ice that grew there ({@link NeptuneIce}); it leaves the heavy ice alone, makes
     * for one vein after the other and drops a crumb there. Struck it comes straight at one through the ice.
     */
    public static class IceBorer extends DungeonMob {
        static final double BORES = 0.045, WHIRLS = 0.42, LEAPS = 0.85, NEAR = 5, FAR = 36, WIDE = 1.35;
        /** Ticks from crumb to crumb, that its anger lasts, of one leap, and between two. */
        static final int CRUMB = 1_200, ANGRY = 400, LEAP = 16, REST = 30;
        public static final byte CALM = 0, HUNTS = 1, LEAPING = 2;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(IceBorer.class, EntityDataSerializers.BYTE);
        private static final RawAnimation TURNS = RawAnimation.begin().thenLoop("misc.idle"), WHIRL = RawAnimation.begin().thenLoop("bore");
        private Vec3 way = Vec3.ZERO;
        private @Nullable BlockPos vein;
        private @Nullable Vec3 home;
        private int clock, crumb, anger, rest;
        private boolean hit;

        public IceBorer(EntityType<? extends IceBorer> type, Level level) {
            super(type, level, 8);
            this.noPhysics = true;
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 50).add(Attributes.ATTACK_DAMAGE, 8).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.ARMOR, 6);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, CALM);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        private void setState(byte state) {
            this.entityData.set(STATE, state);
            this.clock = 0;
        }

        @Override
        protected void registerGoals() {}

        private static boolean ice(double x, double y, double z, long salt) {
            return !NeptuneIce.built(x, z) && NeptuneIce.block(Mth.floor(x), Mth.floor(y), Mth.floor(z), salt) != NeptuneIce.NONE;
        }

        /** Whether there is ice for some blocks to all sides, as it grew. */
        static boolean deep(Vec3 at, long salt) {
            for (int[] d : new int[][] {{0, 0, 0}, {4, 0, 0}, {-4, 0, 0}, {0, 4, 0}, {0, -4, 0}, {0, 0, 4}, {0, 0, -4}}) if (!ice(at.x + d[0], at.y + d[1], at.z + d[2], salt)) return false;
            return true;
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            this.clock++;
            if (this.crumb > 0) this.crumb--;
            if (this.rest > 0) this.rest--;
            // elsewhere no ice grows, so there is nothing for it to bore
            long salt = level.dimension() == Neptune.DIMENSION ? RingDensity.iceSalt(level.getChunkSource().randomState()) : 0;
            Vec3 at = EuropaMob.middle(this);
            boolean in = level.dimension() == Neptune.DIMENSION && ice(at.x, at.y, at.z, salt);
            LivingEntity t = this.getTarget();
            if (t != null && (!RingMob.prey(t) || --this.anger <= 0 || t.distanceToSqr(this) > FAR * FAR)) this.setTarget(t = null);
            if (this.state() == LEAPING) this.leaps(level, t);
            else if (t != null) this.hunts(t, at);
            else {
                if (this.state() != CALM) this.setState(CALM);
                this.bores(level, at, in, salt);
            }
            if (in && level.getGameRules().get(GameRules.MOB_GRIEFING)) this.carve(level, at, salt);
            if (in) this.home = at;
        }

        private void bores(ServerLevel level, Vec3 at, boolean in, long salt) {
            if (!in) { // back into the ice it came from
                Vec3 d = this.home == null ? Vec3.ZERO : this.home.subtract(at);
                RingMob.steer(this, d.length() < 0.5 ? Vec3.ZERO : d.normalize().scale(0.2), 0.02);
                if (d.length() > 0.5) EuropaMob.face(this, d, true, 6);
                return;
            }
            if (this.tickCount % 100 == 0) this.vein = this.vein(level, at);
            if (this.vein != null && at.distanceToSqr(Vec3.atCenterOf(this.vein)) < 9) {
                if (this.crumb == 0) {
                    Vec3 tail = at.subtract(this.getLookAngle().scale(1.6));
                    level.addFreshEntity(new ItemEntity(level, tail.x, tail.y, tail.z, new ItemStack(Content.HEAVY_ICE.get()), 0, 0, 0));
                    this.crumb = CRUMB;
                }
                this.vein = null;
            }
            if (this.tickCount % 20 == 0 || this.way == Vec3.ZERO) this.way = this.wander(at, salt);
            RingMob.steer(this, this.way.scale(BORES), 0.004);
            EuropaMob.face(this, this.way, true, 2);
            if (this.tickCount % 30 == 0) this.playSound(SoundEvents.GRINDSTONE_USE, 0.5f, 0.5f);
        }

        /** On, a little to one side, to the vein it knows; never out of the berg. */
        private Vec3 wander(Vec3 at, long salt) {
            Vec3 best = this.way.scale(-1), to = this.vein == null ? Vec3.ZERO : Vec3.atCenterOf(this.vein).subtract(at).normalize();
            double most = -9;
            for (int i = 0; i < 16; i++) {
                Vec3 d = new Vec3(this.random.nextGaussian(), 0.6 * this.random.nextGaussian(), this.random.nextGaussian()).scale(i < 8 ? 0.35 : 1.2).add(this.way).normalize();
                int free = 0;
                for (int k = 1; k <= 6; k++) if (ice(at.x + k * d.x, at.y + k * d.y, at.z + k * d.z, salt)) free++;
                double worth = free + 1.5 * d.dot(this.way) + 2 * d.dot(to);
                if (worth <= most) continue;
                most = worth;
                best = d;
            }
            return best;
        }

        private @Nullable BlockPos vein(ServerLevel level, Vec3 at) {
            BlockPos best = null;
            for (int i = 0; i < 80; i++) {
                BlockPos p = BlockPos.containing(at.add(this.random.nextGaussian() * 6, this.random.nextGaussian() * 6, this.random.nextGaussian() * 6));
                if (p.distToCenterSqr(at) > 12 && level.isLoaded(p) && level.getBlockState(p).is(Content.HEAVY_ICE.get()) && (best == null || p.distToCenterSqr(at) < best.distToCenterSqr(at))) best = p;
            }
            return best;
        }

        /** Grinds away what hot ice is left round it, but none that somebody built. */
        private void carve(ServerLevel level, Vec3 at, long salt) {
            if (this.tickCount % 2 != 0) return;
            for (BlockPos p : BlockPos.betweenClosed(BlockPos.containing(at.subtract(WIDE, WIDE, WIDE)), BlockPos.containing(at.add(WIDE, WIDE, WIDE)))) {
                if (p.distToCenterSqr(at) > WIDE * WIDE + 0.4 || !level.getBlockState(p).is(Content.HOT_ICE.get()) || NeptuneIce.block(p.getX(), p.getY(), p.getZ(), salt) != NeptuneIce.HOT) continue;
                level.setBlock(p, Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS);
                level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.HOT_ICE.get().defaultBlockState()), p.getX() + 0.5, p.getY() + 0.5, p.getZ() + 0.5, 4, 0.3, 0.3, 0.3, 0.02);
            }
        }

        private void hunts(LivingEntity t, Vec3 at) {
            if (this.state() != HUNTS) this.setState(HUNTS);
            Vec3 d = EuropaMob.middle(t).subtract(at);
            boolean away = this.rest > 0;
            RingMob.steer(this, away ? d.normalize().scale(-0.12) : d.normalize().scale(WHIRLS), 0.03);
            EuropaMob.face(this, away ? d : this.getDeltaMovement(), true, 14);
            if (this.tickCount % 12 == 0) this.playSound(SoundEvents.GRINDSTONE_USE, 1.6f, 0.7f);
            if (away || d.length() > NEAR) return;
            this.hit = false;
            this.setDeltaMovement(d.normalize().scale(LEAPS));
            this.playSound(SoundEvents.GLASS_BREAK, 2, 0.6f);
            this.setState(LEAPING);
        }

        private void leaps(ServerLevel level, @Nullable LivingEntity t) {
            EuropaMob.face(this, this.getDeltaMovement(), true, 40);
            if (t != null && !this.hit && this.getBoundingBox().inflate(0.4).intersects(t.getBoundingBox())) {
                this.hit = true;
                Vec3 push = this.getDeltaMovement().multiply(0.5, 0, 0.5).add(0, 0.45, 0);
                if (t.hurtServer(level, this.damageSources().mobAttack(this), (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE))) EuropaMob.drag(t, push);
            }
            if (this.clock < LEAP) return;
            this.rest = REST;
            this.setState(HUNTS);
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!super.hurtServer(level, source, amount)) return false;
            if (source.getEntity() instanceof LivingEntity by && RingMob.prey(by)) {
                this.setTarget(by);
                this.anger = ANGRY;
            }
            return true;
        }

        @Override
        public void tick() {
            this.noPhysics = true; // the ice is no obstacle to it, and it is gone before it gets there
            super.tick();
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

        @Override
        public boolean isInWall() {
            return false;
        }

        @Override
        public boolean checkSpawnRules(LevelAccessor level, EntitySpawnReason reason) {
            return true;
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<IceBorer>("main", 6, test -> test.setAndContinue(test.animatable().state() == CALM ? TURNS : WHIRL)));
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

    // --- hippocamp ---

    /** Hippocamp: the sea horse of the sagas, in small herds in the open sea. Tamed with glow ink it carries one three times as fast as one swims, up and down as one looks. */
    public static class Hippocamp extends PathfinderMob implements GeoEntity {
        static final double RIDE = 0.45, BACK = 0.1, ROAMS = 0.09, TEMPT = 20, FRIEND = 40;
        /** One in so many meals tames it; ticks it makes off once hurt. */
        static final int WILD = 3, FLIGHT = 80;
        private static final EntityDataAccessor<Boolean> TAME = SynchedEntityData.defineId(Hippocamp.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation FLOATS = RawAnimation.begin().thenLoop("misc.idle"), GALLOPS = RawAnimation.begin().thenLoop("move.walk");
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private @Nullable UUID friend;
        private Vec3 way = Vec3.ZERO;
        private int flees;

        public Hippocamp(EntityType<? extends Hippocamp> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 30);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(TAME, false);
        }

        public boolean isTame() {
            return this.entityData.get(TAME);
        }

        static boolean isFood(ItemStack stack) {
            return stack.is(Items.GLOW_INK_SAC);
        }

        @Override
        protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (isFood(stack) && (!this.isTame() || this.getHealth() < this.getMaxHealth())) {
                if (!(this.level() instanceof ServerLevel level)) return InteractionResult.SUCCESS;
                stack.consume(1, player);
                this.heal(6);
                this.playSound(SoundEvents.HORSE_EAT, 1, 1.1f);
                boolean now = !this.isTame() && this.random.nextInt(WILD) == 0;
                if (now) {
                    this.entityData.set(TAME, true);
                    this.friend = player.getUUID();
                }
                level.sendParticles(this.isTame() ? ParticleTypes.HEART : ParticleTypes.SMOKE, this.getX(), this.getY() + 1.8, this.getZ(), 7, 0.5, 0.4, 0.5, 0.02);
                return InteractionResult.SUCCESS_SERVER;
            }
            if (!this.isTame() || this.isVehicle() || hand != InteractionHand.MAIN_HAND || player.isSecondaryUseActive()) return super.mobInteract(player, hand);
            if (!this.level().isClientSide() && SeaGod.master(this) == null) player.startRiding(this);
            return InteractionResult.SUCCESS;
        }

        /** In the sea of its planet, or in any water. */
        private boolean afloat() {
            return sea(this) || this.isInWater();
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.isVehicle() || !this.afloat()) return;
            if (this.tickCount % 20 == 0 && SeaGod.master(this) instanceof SeaGod god) { // to its old master
                this.way = god.position().add(0, 6, 0).subtract(this.position());
                this.flees = this.way.length() > 12 ? 20 : 0;
            }
            Player to = level.getNearestPlayer(this.getX(), this.getY(), this.getZ(), TEMPT, p -> p instanceof Player q && (isFood(q.getMainHandItem()) || isFood(q.getOffhandItem())));
            if (to == null && this.friend != null && level.getPlayerByUUID(this.friend) instanceof Player f && f.distanceToSqr(this) < FRIEND * FRIEND && f.distanceToSqr(this) > 36 && sea(f)) to = f;
            if (this.flees > 0) {
                this.flees--;
                RingMob.steer(this, this.way.normalize().scale(0.34), 0.05);
            } else if (to != null) {
                Vec3 d = to.position().subtract(this.position());
                RingMob.steer(this, d.length() < 3 ? Vec3.ZERO : d.normalize().scale(0.2), 0.02);
                EuropaMob.face(this, d, true, 6);
                return;
            } else {
                if (this.tickCount % 20 == 0) this.roam(level);
                RingMob.steer(this, this.way, 0.006);
            }
            if (this.getDeltaMovement().lengthSqr() > 4e-4) EuropaMob.face(this, this.getDeltaMovement(), true, 4);
        }

        /** Its old master wakes: it throws its rider off (in {@code tick}, for {@code customServerAiStep} does not run while a player rides). */
        @Override
        public void tick() {
            super.tick();
            if (this.tickCount % 10 == 0 && this.isVehicle() && !this.level().isClientSide() && SeaGod.master(this) != null) {
                this.ejectPassengers();
                this.playSound(SoundEvents.HORSE_ANGRY, 2, 0.8f);
            }
        }

        /** Along with the herd, not too close, out of the way of the ice, and never up out of the sea or down to where it crushes. */
        private void roam(ServerLevel level) {
            Vec3 want = this.way.scale(0.8).add(new Vec3(this.random.nextGaussian(), 0.35 * this.random.nextGaussian(), this.random.nextGaussian()).scale(0.03));
            List<Hippocamp> herd = level.getEntitiesOfClass(Hippocamp.class, this.getBoundingBox().inflate(24), o -> o != this && !o.isVehicle());
            for (Hippocamp o : herd) {
                Vec3 d = o.position().subtract(this.position());
                want = want.add(d.scale((d.length() < 5 ? -0.02 : 0.0025) / herd.size())).add(o.way.scale(0.25 / herd.size()));
            }
            if (level.dimension() == Neptune.DIMENSION) {
                if (this.getY() > NeptuneAir.WATER - 14) want = want.add(0, -0.06, 0);
                if (this.getY() < NeptuneAir.FLOOR + 25) want = want.add(0, 0.06, 0);
            }
            Vec3 at = EuropaMob.middle(this);
            for (int i = 0; i < 6 && want.lengthSqr() > 1e-4 && !RingMob.open(this, at, at.add(want.normalize().scale(7))); i++) want = new Vec3(this.random.nextGaussian(), 0.4 * this.random.nextGaussian(), this.random.nextGaussian()).scale(0.08);
            this.way = want.lengthSqr() < 1e-6 ? want : want.normalize().scale(Mth.clamp(want.length(), 0.03, ROAMS));
        }

        @Override
        public void travel(Vec3 input) {
            if (!this.afloat()) {
                super.travel(input);
                return;
            }
            this.move(MoverType.SELF, this.getDeltaMovement());
        }

        @Override
        public boolean isNoGravity() {
            return this.afloat();
        }

        // riding: runs on the rider's client

        @Override
        public @Nullable LivingEntity getControllingPassenger() {
            return this.getFirstPassenger() instanceof Player p ? p : null;
        }

        @Override
        protected Vec3 getRiddenInput(Player rider, Vec3 input) {
            return new Vec3(0, rider.isJumping() ? 1 : 0, Math.signum(rider.zza));
        }

        @Override
        protected void tickRidden(Player rider, Vec3 input) {
            super.tickRidden(rider, input);
            this.setYRot(Mth.wrapDegrees(Mth.approachDegrees(this.getYRot(), rider.getYRot(), 9)));
            this.yBodyRot = this.yHeadRot = this.getYRot();
            this.setXRot(Mth.approachDegrees(this.getXRot(), input.z > 0 ? 0.8f * rider.getXRot() : 0, 5));
            if (!this.afloat()) return;
            Vec3 want = input.z > 0 ? Vec3.directionFromRotation(rider.getXRot(), this.getYRot()).scale(RIDE) : input.z < 0 ? Vec3.directionFromRotation(0, this.getYRot()).scale(-BACK) : Vec3.ZERO;
            RingMob.steer(this, want.add(0, 0.2 * input.y, 0), 0.03);
        }

        @Override
        protected Vec3 getPassengerAttachmentPoint(Entity passenger, EntityDimensions size, float scale) {
            return new Vec3(0, 1.7, -0.15).yRot(-this.getYRot() * Mth.DEG_TO_RAD);
        }

        /** So that a rider can feed it. Only NeoForge has this, so no {@code @Override}; on Fabric {@code ProjectileUtilMixin}. */
        public boolean canRiderInteract() {
            return true;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!super.hurtServer(level, source, amount)) return false;
            if (source.getEntity() != null) {
                this.way = this.position().subtract(source.getEntity().position()).add(0, 0.01, 0);
                this.flees = FLIGHT;
            }
            return true;
        }

        @Override
        public boolean requiresCustomPersistence() {
            return super.requiresCustomPersistence() || this.isTame() || this.isVehicle();
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putBoolean("tame", this.isTame());
            out.storeNullable("friend", net.minecraft.core.UUIDUtil.CODEC, this.friend);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.entityData.set(TAME, in.getBooleanOr("tame", false));
            this.friend = in.read("friend", net.minecraft.core.UUIDUtil.CODEC).orElse(null);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<Hippocamp>("main", 10, test -> {
                Hippocamp h = test.animatable();
                return test.setAndContinue(new Vec3(h.getX() - h.xo, h.getY() - h.yo, h.getZ() - h.zo).length() > 0.05 ? GALLOPS : FLOATS);
            }));
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }

        @Override
        protected @Nullable SoundEvent getAmbientSound() {
            return SoundEvents.DOLPHIN_AMBIENT_WATER;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.HORSE_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.HORSE_DEATH;
        }

        @Override
        public float getVoicePitch() {
            return 0.8f;
        }
    }

    // --- siren ---

    /**
     * Siren: hangs in the dark with a lamp like those of the station and sounds like steps, a door, an engine. Whoever comes close it takes into its hair and draws down
     * towards the pressure; blows make it let go.
     */
    public static class Siren extends Clinger {
        static final double SEES = 48, REACHES = 4.5, LUNGE = 0.4, SINKS = 0.17;
        static final int BITE = 40, HOLDS = 200, SULKS = 160, CHASES = 160;
        static final float LOOSENS = 9;
        public static final byte LURES = 0, HUNTS = 1, GRABS = 2;
        private static final RawAnimation FAN = RawAnimation.begin().thenLoop("misc.idle"), STREAM = RawAnimation.begin().thenLoop("hunt"), CLOSE = RawAnimation.begin().thenLoop("grab");
        private int next = 60, steps;
        private SoundEvent voice = SoundEvents.WOOD_STEP;
        private float beaten;

        public Siren(EntityType<? extends Siren> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 35).add(Attributes.ATTACK_DAMAGE, 5).add(Attributes.KNOCKBACK_RESISTANCE, 0.6);
        }

        /** Its lamp burns: not while it has someone. */
        public boolean lit() {
            return this.state() != GRABS && this.isAlive();
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity t = this.hunt(level, SEES);
            if (t != null && !prey(t)) this.setTarget(t = null);
            switch (this.state()) {
                case GRABS -> this.holds(level, this.host());
                case HUNTS -> this.chases(t);
                default -> this.lures(t);
            }
        }

        private void lures(@Nullable LivingEntity t) {
            this.idle(this.pause > 0 ? 0.1 : 0.012);
            if (this.pause > 0) {
                if (this.pause > SULKS / 2) RingMob.steer(this, new Vec3(0, 0.12, 0).add(this.getLookAngle().scale(-0.1)), 0.02);
                return;
            }
            if (t != null) EuropaMob.face(this, t.position().subtract(this.position()), false, 3);
            this.sing();
            if (t == null || this.distanceTo(t) > REACHES || !RingMob.sees(this, t) || this.taken(t)) return;
            this.playSound(SoundEvents.ELDER_GUARDIAN_AMBIENT, 1.5f, 0.6f);
            this.setState(HUNTS);
        }

        /** What it has heard: someone walking, a door, an engine. */
        private void sing() {
            if (--this.next > 0) return;
            if (this.steps > 0) {
                this.steps--;
                this.playSound(this.voice, 2.4f, 0.9f + 0.1f * this.random.nextFloat());
                this.next = 9 + this.random.nextInt(3);
                return;
            }
            this.next = 80 + this.random.nextInt(140);
            switch (this.random.nextInt(4)) {
                case 0 -> this.playSound(SoundEvents.IRON_DOOR_OPEN, 2.4f, 0.9f);
                case 1 -> this.playSound(Content.ENGINE_SOUND.get(), 1.6f, 0.8f);
                default -> {
                    this.voice = this.random.nextBoolean() ? SoundEvents.WOOD_STEP : SoundEvents.METAL_STEP;
                    this.steps = 4 + this.random.nextInt(5);
                    this.next = 5;
                }
            }
        }

        private void chases(@Nullable LivingEntity t) {
            if (t == null || this.clock > CHASES || this.taken(t)) {
                this.setState(LURES);
                return;
            }
            Vec3 way = this.pilot.way(this, EuropaMob.middle(t));
            RingMob.steer(this, way.scale(this.clock < 20 ? LUNGE : 0.2), 0.05);
            EuropaMob.face(this, way, false, 20);
            if (!this.getBoundingBox().inflate(0.4).intersects(t.getBoundingBox())) return;
            this.beaten = 0;
            this.playSound(SoundEvents.WARDEN_TENDRIL_CLICKS, 2, 0.6f);
            this.grab(t, GRABS);
        }

        private void holds(ServerLevel level, @Nullable LivingEntity e) {
            this.setDeltaMovement(Vec3.ZERO);
            boolean deep = level.dimension() == Neptune.DIMENSION && this.getY() < NeptuneAir.FLOOR + 6;
            if (e == null || !prey(e) || this.clock > HOLDS || this.beaten >= LOOSENS || deep) {
                this.release();
                this.pause = SULKS;
                this.setState(LURES);
                return;
            }
            EuropaMob.drag(e, new Vec3(0, -SINKS, 0));
            if (this.clock % 20 == 1) e.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 50, 0, false, false));
            if (this.clock % BITE != 0) return;
            RingMob.strike(level, this, e);
            EuropaMob.drag(e, new Vec3(0, -SINKS, 0));
            this.playSound(SoundEvents.ELDER_GUARDIAN_FLOP, 1, 0.7f);
        }

        @Override
        public void tick() {
            super.tick();
            LivingEntity e = this.host();
            if (e != null && this.state() == GRABS) this.setPos(e.getX(), e.getY() - 1.6, e.getZ());
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!super.hurtServer(level, source, amount)) return false;
            this.beaten += amount;
            if (this.state() == LURES && this.getTarget() != null) {
                this.pause = 0;
                this.setState(HUNTS);
            }
            return true;
        }

        /** Its hair is no cage: whoever is in it can strike it, that is the way out. */
        @Override
        public boolean skipAttackInteraction(Entity attacker) {
            return false;
        }

        @Override
        public void travel(Vec3 input) {
            if (this.state() != GRABS) super.travel(input);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<Siren>("main", 10, test -> test.setAndContinue(switch (test.animatable().state()) {
                case GRABS -> CLOSE;
                case HUNTS -> STREAM;
                default -> FAN;
            })));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.GUARDIAN_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.ELDER_GUARDIAN_DEATH;
        }

        @Override
        public float getVoicePitch() {
            return 0.6f;
        }
    }
}
