package de.spacers.mob;

import java.util.List;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;
import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.ship.Pose;
import de.spacers.ship.Rivets;
import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import de.spacers.world.Uranus;
import de.spacers.world.UranusAir;
import de.spacers.world.UranusDensity;
import de.spacers.world.UranusTerrain;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

/**
 * The life of Uranus (docs/planeten/uranus-kreaturen.md), each known by one sign: the rivetling (a click on the hull; it holds plates the shipyard forgot), the
 * fold crane (a glint in the diamond rain that does not fall) and the mirror image (a reflection in the black ice that stops going along). None breathes, and
 * neither pressure, cold nor heat harms them (tag {@code can_breathe_under_water}).
 */
public final class UranusMob {
    private UranusMob() {}

    // --- spawning ---

    /** Every 5 seconds round each player: by the layer of the air, on the core by the land. Nothing in the scar, where the boss lives. */
    public static void tick(LevelTickEvent.Post e) {
        if (!(e.getLevel() instanceof ServerLevel level) || level.dimension() != Uranus.DIMENSION || level.getGameTime() % 100 != 0 || !level.getGameRules().get(GameRules.SPAWN_MOBS)) return;
        RandomSource r = level.getRandom();
        boolean monsters = level.getDifficulty() != Difficulty.PEACEFUL && level.getGameRules().get(GameRules.SPAWN_MONSTERS);
        for (ServerPlayer p : level.players()) {
            if (p.isSpectator()) continue;
            switch (UranusAir.layer(p.getY())) {
                case METHANE, SULFIDE -> {
                    List<Rivetling> near = level.getEntitiesOfClass(Rivetling.class, p.getBoundingBox().inflate(96));
                    // while a hull has places left that none of the free ones will take, more come
                    if (near.size() < 4 && r.nextInt(3) == 0 || near.size() < MOST_RIVETS && near.stream().filter(o -> o.plot() < 0).count() < Rivets.wanted(level, p)) school(level, p);
                }
                case DIAMONDS -> {
                    if (monsters && r.nextInt(5) == 0 && JupiterMob.near(level, FoldCrane.class, p, 80) < 2) for (int i = 1 + r.nextInt(2); i > 0; i--) crane(level, p);
                }
                case CORE -> {
                    if (!monsters || Math.hypot(p.getX() - UranusTerrain.SCAR_X, p.getZ() - UranusTerrain.SCAR_Z) < UranusTerrain.SCAR_R) continue;
                    if (RingMob.prey(p) && r.nextInt(5) == 0 && MirrorImage.surface(level, p.position()) != null && JupiterMob.near(level, MirrorImage.class, p, 48) == 0) mirror(level, p);
                    long salt = UranusDensity.salt(level.getChunkSource().randomState());
                    if (r.nextInt(10) == 0 && level.canSeeSky(p.blockPosition()) && UranusTerrain.at(p.getBlockX(), p.getBlockZ(), salt).region() == UranusTerrain.DUNES
                            && JupiterMob.near(level, FoldCrane.class, p, 80) == 0) crane(level, p);
                }
                default -> {}
            }
        }
    }

    /** No more rivetlings than this round one player, however large the ship. */
    private static final int MOST_RIVETS = 64;

    private static @Nullable Mob put(ServerLevel level, EntityType<? extends Mob> type, double x, double y, double z) {
        if (!level.getChunkSource().hasChunk(Mth.floor(x) >> 4, Mth.floor(z) >> 4)) return null;
        Mob mob = type.create(level, EntitySpawnReason.NATURAL);
        if (mob == null) return null;
        mob.snapTo(x, y, z, level.getRandom().nextFloat() * 360, 0);
        if (!level.noCollision(mob) || Shipyard.hit(level, mob.getBoundingBox().inflate(1)) != null) return null;
        level.addFreshEntity(mob);
        return mob;
    }

    private static void school(ServerLevel level, Player p) {
        RandomSource r = level.getRandom();
        double a = r.nextDouble() * Math.PI * 2, d = 26 + 14 * r.nextDouble();
        double x = p.getX() + d * Math.cos(a), y = Mth.clamp(p.getY() + 16 * (r.nextDouble() - 0.5), UranusAir.SULFIDE + 8, UranusAir.HAZE - 8), z = p.getZ() + d * Math.sin(a);
        for (int i = 6 + r.nextInt(5); i > 0; i--) put(level, Content.RIVETLING.get(), x + 6 * (r.nextDouble() - 0.5), y + 4 * (r.nextDouble() - 0.5), z + 6 * (r.nextDouble() - 0.5));
    }

    /** Folded, high over the player: it comes down with the rain. */
    private static void crane(ServerLevel level, Player p) {
        RandomSource r = level.getRandom();
        double a = r.nextDouble() * Math.PI * 2, d = 7 + 10 * r.nextDouble();
        put(level, Content.FOLD_CRANE.get(), p.getX() + d * Math.cos(a), Math.min(p.getY() + 28 + 6 * r.nextDouble(), UranusAir.WATER), p.getZ() + d * Math.sin(a));
    }

    private static void mirror(ServerLevel level, Player p) {
        MirrorImage image = Content.MIRROR_IMAGE.get().create(level, EntitySpawnReason.NATURAL);
        if (image == null) return;
        image.snapTo(p.getX(), p.getY(), p.getZ(), p.getYRot(), 0);
        image.echo(p);
        level.addFreshEntity(image);
    }

    // --- rivetling ---

    /** Rivetling: swims in schools through the clouds and settles on bare hulls ({@link Rivets}). It never defends itself. */
    public static class Rivetling extends PathfinderMob implements GeoEntity {
        /** Stays off hulls for so long once hurt or let go, ticks. */
        static final int SHY = 200;
        private static final EntityDataAccessor<Integer> PLOT = SynchedEntityData.defineId(Rivetling.class, EntityDataSerializers.INT);
        private static final EntityDataAccessor<BlockPos> SEAT = SynchedEntityData.defineId(Rivetling.class, EntityDataSerializers.BLOCK_POS);
        private static final EntityDataAccessor<Direction> FACE = SynchedEntityData.defineId(Rivetling.class, EntityDataSerializers.DIRECTION);
        private static final EntityDataAccessor<Boolean> SITS = SynchedEntityData.defineId(Rivetling.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), SIT = RawAnimation.begin().thenLoop("sit");
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private Vec3 way = Vec3.ZERO;
        private int shy;

        public Rivetling(EntityType<? extends Rivetling> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 6);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(PLOT, -1).define(SEAT, BlockPos.ZERO).define(FACE, Direction.UP).define(SITS, false);
        }

        /** The ship it sits on or makes for, -1 without. */
        public int plot() {
            return this.entityData.get(PLOT);
        }

        public BlockPos seat() {
            return this.entityData.get(SEAT);
        }

        public Direction face() {
            return this.entityData.get(FACE);
        }

        public boolean sits() {
            return this.entityData.get(SITS);
        }

        public boolean isFree() {
            return this.isAlive() && this.plot() < 0 && this.shy == 0;
        }

        /** Makes for that place on the ship. */
        public void seek(Ship ship, BlockPos block, Direction face) {
            this.entityData.set(SEAT, block);
            this.entityData.set(FACE, face);
            this.entityData.set(PLOT, ship.plot());
        }

        public void letGo(@Nullable Ship ship) {
            if (this.sits()) {
                this.setDeltaMovement(this.getLookAngle().scale(0.4).add(ship == null ? Vec3.ZERO : ship.drift()));
                this.playSound(SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, 1, 1.2f);
            }
            this.shy = SHY;
            this.entityData.set(SITS, false);
            this.entityData.set(PLOT, -1);
        }

        /** Sits still on the ship at {@code pose} (on both sides, whenever the ship moves: {@link Ship#carry}); whether it sits on this one. */
        public boolean ride(Ship ship, Pose pose) {
            if (!this.sits() || this.plot() != ship.plot()) return false;
            Vec3 at = Rivets.place(ship, pose, this.seat(), this.face());
            Direction f = this.face();
            Vector3d out = pose.rot().transform(new Vector3d(f.getStepX(), f.getStepY(), f.getStepZ()));
            this.setPos(at.x, at.y - this.getBbHeight() / 2, at.z);
            if (Math.abs(out.y) < 0.999) this.setYRot((float) (Mth.atan2(out.z, out.x) * Mth.RAD_TO_DEG) - 90);
            this.yBodyRot = this.yHeadRot = this.getYRot();
            this.setXRot((float) -(Math.asin(Mth.clamp(out.y, -1, 1)) * Mth.RAD_TO_DEG));
            this.setDeltaMovement(Vec3.ZERO);
            return true;
        }

        private @Nullable Ship ship() {
            for (Ship ship : Shipyard.ships(this.level())) if (ship.plot() == this.plot()) return ship;
            return null;
        }

        @Override
        public void tick() {
            this.noPhysics = this.sits();
            super.tick();
            if (!this.sits()) return;
            Ship ship = this.ship();
            if (ship != null) this.ride(ship, ship.pose());
            else if (!this.level().isClientSide()) this.letGo(null);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.shy > 0) this.shy--;
            if (this.sits()) return;
            Ship ship = this.plot() < 0 ? null : this.ship();
            if (this.plot() >= 0 && ship == null) this.letGo(null);
            if (ship == null) {
                if (this.tickCount % 10 == 0) this.school(level);
                RingMob.steer(this, this.way, 0.012);
                if (this.getDeltaMovement().lengthSqr() > 1e-4) EuropaMob.face(this, this.getDeltaMovement(), true, 8);
                return;
            }
            Vec3 d = Rivets.place(ship, ship.pose(), this.seat(), this.face()).subtract(EuropaMob.middle(this));
            double far = d.length();
            if (far > 2 * Rivets.SEES) {
                this.letGo(null);
                return;
            }
            if (far < 0.7) {
                this.entityData.set(SITS, true);
                this.ride(ship, ship.pose());
                this.playSound(SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, 1.5f, 0.7f + 0.2f * this.random.nextFloat());
                return;
            }
            RingMob.steer(this, d.scale(Math.min(0.5, 0.2 * far + 0.05) / far).add(ship.drift()), 0.12);
            EuropaMob.face(this, d, true, 25);
        }

        /** With the others: their way, towards their middle, not too close, and never out of the clouds. */
        private void school(ServerLevel level) {
            Vec3 middle = Vec3.ZERO, along = Vec3.ZERO, off = Vec3.ZERO;
            List<Rivetling> others = level.getEntitiesOfClass(Rivetling.class, this.getBoundingBox().inflate(12), o -> o != this && !o.sits());
            for (Rivetling o : others) {
                Vec3 d = o.position().subtract(this.position());
                middle = middle.add(d);
                along = along.add(o.getDeltaMovement());
                if (d.lengthSqr() < 2.5) off = off.subtract(d);
            }
            int n = Math.max(1, others.size());
            Vec3 whim = new Vec3(this.random.nextGaussian(), 0.4 * this.random.nextGaussian(), this.random.nextGaussian()).scale(0.03);
            Vec3 want = this.way.scale(0.7).add(along.scale(0.6 / n)).add(middle.scale(0.02 / n)).add(off.scale(0.06)).add(whim);
            double y = this.getY();
            if (y < UranusAir.SULFIDE + 6) want = want.add(0, 0.08, 0);
            if (y > UranusAir.HAZE - 6) want = want.add(0, -0.08, 0);
            this.way = want.lengthSqr() < 1e-6 ? want : want.normalize().scale(Mth.clamp(want.length(), 0.05, 0.16));
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!super.hurtServer(level, source, amount)) return false;
            this.letGo(this.ship());
            return true;
        }

        @Override
        public void travel(Vec3 input) {
            if (!this.sits()) this.move(MoverType.SELF, this.getDeltaMovement());
        }

        @Override
        public boolean isNoGravity() {
            return true;
        }

        @Override
        public boolean isPushable() {
            return !this.sits() && super.isPushable();
        }

        @Override
        protected void pushEntities() {
            if (!this.sits()) super.pushEntities();
        }

        @Override
        public boolean requiresCustomPersistence() {
            return super.requiresCustomPersistence() || this.sits();
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putInt("plot", this.plot());
            out.store("seat", BlockPos.CODEC, this.seat());
            out.store("face", Direction.CODEC, this.face());
            out.putBoolean("sits", this.sits());
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.entityData.set(PLOT, in.getIntOr("plot", -1));
            this.entityData.set(SEAT, in.read("seat", BlockPos.CODEC).orElse(BlockPos.ZERO));
            this.entityData.set(FACE, in.read("face", Direction.CODEC).orElse(Direction.UP));
            this.entityData.set(SITS, in.getBooleanOr("sits", false));
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<Rivetling>("main", 4, test -> test.setAndContinue(test.animatable().sits() ? SIT : IDLE)));
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.IRON_GOLEM_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.ITEM_BREAK.value();
        }

        @Override
        public float getVoicePitch() {
            return 1.8f;
        }
    }

    // --- fold crane ---

    /**
     * Fold crane: folded it is a diamond among those that rain, and nothing harms it. Over its prey it stops falling: the one glint that hangs still. Then it unfolds,
     * circles, stoops (from {@link #COMMITS} blocks on it cannot turn any more), climbs and folds up again.
     */
    public static class FoldCrane extends RingMob.Drifter {
        static final double SEES = 40, OVER = 9, ROUND = 9, COMMITS = 5, FALLS = 0.65, STOOP = 0.95;
        static final int HANGS = 60, UNFOLDS = 14, CIRCLES = 45, CLIMBS = 24, LONGEST = 40;
        public static final byte FOLDED = 0, FLIES = 1, STOOPS = 2;
        private static final RawAnimation GEM = RawAnimation.begin().thenLoop("folded"), FLY = RawAnimation.begin().thenLoop("misc.idle"), DIVE = RawAnimation.begin().thenLoop("dive");
        private int hung, alone;
        private boolean spent, hit;
        private Vec3 aim = Vec3.ZERO;

        public FoldCrane(EntityType<? extends FoldCrane> type, Level level) {
            super(type, level, 10);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 24).add(Attributes.ATTACK_DAMAGE, 7).add(Attributes.KNOCKBACK_RESISTANCE, 0.4);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity t = this.hunt(level, SEES);
            this.alone = t == null ? this.alone + 1 : 0;
            switch (this.state()) {
                case FLIES -> this.fly(t);
                case STOOPS -> this.stoop(level, t);
                default -> this.hang(t);
            }
        }

        /** Falls with the rain to well over its prey, or to the ground, and hangs there. */
        private void hang(@Nullable LivingEntity t) {
            boolean falls = !this.verticalCollisionBelow && (t == null ? this.hung == 0 : this.getY() > t.getEyeY() + OVER + 1);
            this.setDeltaMovement(0, falls ? -FALLS : 0, 0);
            if (falls || t == null) return;
            if (++this.hung < HANGS || !RingMob.sees(this, t)) return;
            this.hung = 0;
            this.spent = false;
            this.playSound(SoundEvents.BOOK_PAGE_TURN, 2.5f, 0.6f);
            this.setState(FLIES);
        }

        private void fly(@Nullable LivingEntity t) {
            if (this.clock < UNFOLDS && !this.spent) {
                RingMob.steer(this, Vec3.ZERO, 0.1);
                return;
            }
            if (this.spent && this.clock > CLIMBS || this.alone > 80) {
                this.playSound(SoundEvents.BOOK_PAGE_TURN, 2, 0.9f);
                this.hung = 1;
                this.setState(FOLDED);
                return;
            }
            if (this.spent || t == null) {
                RingMob.steer(this, this.getLookAngle().multiply(0.25, 0, 0.25).add(0, 0.35, 0), 0.06);
                EuropaMob.face(this, this.getDeltaMovement(), true, 10);
                return;
            }
            Vec3 d = this.position().subtract(t.position());
            double turn = Math.atan2(d.z, d.x) + 0.5; // the next point on its round
            Vec3 want = t.position().add(ROUND * Math.cos(turn), t.getBbHeight() + 6, ROUND * Math.sin(turn)).subtract(this.position());
            RingMob.steer(this, want.scale(0.36 / Math.max(1, want.length())), 0.05);
            EuropaMob.face(this, this.getDeltaMovement(), true, 12);
            if (this.clock < UNFOLDS + CIRCLES || d.length() > 16 || !RingMob.sees(this, t)) return;
            this.hit = false;
            this.playSound(SoundEvents.PHANTOM_SWOOP, 1.6f, 1.7f);
            this.setState(STOOPS);
        }

        private void stoop(ServerLevel level, @Nullable LivingEntity t) {
            if (t != null && this.clock < 3 || t != null && this.distanceTo(t) > COMMITS && !this.hit) this.aim = EuropaMob.middle(t).subtract(EuropaMob.middle(this)).normalize();
            RingMob.steer(this, this.aim.scale(STOOP), 0.18);
            EuropaMob.face(this, this.aim, true, 40);
            if (t != null && !this.hit && this.getBoundingBox().inflate(0.45).intersects(t.getBoundingBox())) {
                this.hit = true;
                this.doHurtTarget(level, t);
                this.playSound(SoundEvents.SHEARS_SNIP, 2, 0.8f);
            }
            boolean past = t == null || this.aim.dot(EuropaMob.middle(t).subtract(EuropaMob.middle(this))) < -2.5;
            if (!past && this.clock < LONGEST && !this.horizontalCollision && !this.verticalCollision) return;
            this.spent = true;
            this.setState(FLIES);
        }

        /** Folded up nothing gets at it, not even while it unfolds. */
        private boolean shut() {
            return this.state() == FOLDED;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!this.shut() || source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return super.hurtServer(level, source, amount);
            if (source.getEntity() != null) this.playSound(SoundEvents.AMETHYST_BLOCK_HIT, 1.5f, 1.6f);
            return false;
        }

        @Override
        public ProjectileDeflection deflection(Projectile projectile) {
            return this.shut() ? ProjectileDeflection.REVERSE : super.deflection(projectile);
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && this.shut() && this.getDeltaMovement().y > -0.1 && this.random.nextInt(8) == 0)
                this.level().addParticle(ParticleTypes.END_ROD, this.getRandomX(0.3), this.getRandomY(), this.getRandomZ(0.3), 0, 0, 0);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<FoldCrane>("main", 10, test -> test.setAndContinue(switch (test.animatable().state()) {
                case FLIES -> FLY;
                case STOOPS -> DIVE;
                default -> GEM;
            })));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.AMETHYST_BLOCK_BREAK;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.AMETHYST_CLUSTER_BREAK;
        }
    }

    // --- mirror image ---

    /**
     * Mirror image: lies in the black ice under someone's feet and does what they do, until it does not any more. Then it only follows; but whoever stands still for
     * {@link #STILL} ticks it takes by the ankles, and sends its current through the ice. In there nothing harms it. Its hands can be beaten off; broken out of
     * the ice, or slid out over the edge, it flaps about like a fish on dry land.
     */
    public static class MirrorImage extends DungeonMob {
        static final int LOYAL = 160, STILL = 60, SHOCK = 20, HOLD = 160, PAUSE = 60, DRY = 100, FORGETS = 600;
        /** Blocks a tick: following, reaching for who stands still, and what it takes to slide out over the edge. */
        static final double FOLLOWS = 0.17, REACHES = 0.42, SLIPS = 0.13, GRIP = 2.6;
        /** So much damage to its hands makes it let go. */
        static final float LOOSENS = 6;
        public static final byte ECHO = 0, HUNTS = 1, GRABS = 2, STRANDED = 3;
        private static final Identifier HELD = Identifier.fromNamespaceAndPath(SpaceRS.MODID, "mirror_grip");
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(MirrorImage.class, EntityDataSerializers.BYTE);
        private static final EntityDataAccessor<Integer> HOST = SynchedEntityData.defineId(MirrorImage.class, EntityDataSerializers.INT);
        private static final RawAnimation STANDS = RawAnimation.begin().thenLoop("misc.idle"), WALKS = RawAnimation.begin().thenLoop("move.walk"), SWIMS = RawAnimation.begin().thenLoop("hunt"),
                HOLDS = RawAnimation.begin().thenLoop("grab"), FLAPS = RawAnimation.begin().thenLoop("stranded");
        private int clock, still, lost;
        private float beaten;

        public MirrorImage(EntityType<? extends MirrorImage> type, Level level) {
            super(type, level, 10);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 30).add(Attributes.ATTACK_DAMAGE, 4).add(Attributes.KNOCKBACK_RESISTANCE, 1);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, HUNTS).define(HOST, -1);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        private void setState(byte state) {
            this.entityData.set(STATE, state);
            this.clock = 0;
        }

        private @Nullable LivingEntity host() {
            return this.entityData.get(HOST) >= 0 && this.level().getEntity(this.entityData.get(HOST)) instanceof LivingEntity e ? e : null;
        }

        /** Starts as the reflection of {@code e}. */
        public void echo(LivingEntity e) {
            this.entityData.set(HOST, e.getId());
            this.setState(ECHO);
        }

        /** Top of the black ice that someone at {@code at} stands on or is a jump above, or null. */
        static @Nullable Double surface(Level level, Vec3 at) {
            BlockPos.MutableBlockPos p = BlockPos.containing(at.x, at.y + 0.1, at.z).mutable();
            for (int i = 0; i < 4; i++, p.move(Direction.DOWN)) {
                if (level.getBlockState(p).is(Content.BLACK_ICE)) return p.getY() + 1.0;
                if (!level.getBlockState(p).getCollisionShape(level, p).isEmpty()) return null;
            }
            return null;
        }

        /** Whether the ice it lies in is still there at x/z. */
        private boolean iced(double x, double z) {
            return this.level().getBlockState(BlockPos.containing(x, this.getY() - 0.5, z)).is(Content.BLACK_ICE);
        }

        /** Where the reflection of the host is: under its feet, turned as it is. */
        private void mirror(LivingEntity e) {
            Double y = surface(this.level(), e.position());
            if (y == null) return;
            this.setPos(e.getX(), y + 0.01, e.getZ());
            this.setYRot(e.getYRot());
            this.yBodyRot = this.yHeadRot = this.getYRot();
        }

        @Override
        protected void registerGoals() {}

        @Override
        public void tick() {
            super.tick();
            this.clock++;
            LivingEntity e = this.host();
            if (this.state() == ECHO && e != null) this.mirror(e);
            if (this.level().isClientSide() && this.state() != ECHO && this.random.nextInt(this.state() == GRABS ? 1 : 6) == 0) {
                Vec3 at = this.position().add(this.state() == HUNTS ? this.getLookAngle().scale(2 * this.random.nextDouble()) : Vec3.ZERO);
                this.level().addParticle(ParticleTypes.ELECTRIC_SPARK, at.x + 0.6 * (this.random.nextDouble() - 0.5), at.y + 0.1, at.z + 0.6 * (this.random.nextDouble() - 0.5), 0, 0.1, 0);
            }
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity e = this.host();
            if (e != null && !RingMob.prey(e) || e != null && e.distanceToSqr(this) > 48 * 48) this.entityData.set(HOST, -1);
            e = this.host();
            switch (this.state()) {
                case ECHO -> this.echoes(level, e);
                case GRABS -> this.holds(level, e);
                case STRANDED -> this.flaps(level);
                default -> this.hunts(level, e);
            }
        }

        private void echoes(ServerLevel level, @Nullable LivingEntity e) {
            this.setDeltaMovement(Vec3.ZERO);
            if (e == null) {
                this.setState(HUNTS);
                return;
            }
            this.lost = surface(level, e.position()) == null ? this.lost + 1 : 0;
            if (!this.iced(this.getX(), this.getZ())) this.strand(Vec3.ZERO);
            // it stays behind while the other walks on: only then can one notice
            else if (this.lost > 10 || this.clock > LOYAL + this.getId() % LOYAL && e.getKnownMovement().horizontalDistance() > 0.08) this.setState(HUNTS);
        }

        private void hunts(ServerLevel level, @Nullable LivingEntity e) {
            if (!this.iced(this.getX(), this.getZ())) {
                this.strand(Vec3.ZERO);
                return;
            }
            if (e == null) {
                Player p = level.getNearestPlayer(this.getX(), this.getY(), this.getZ(), 24, o -> o instanceof LivingEntity l && RingMob.prey(l));
                if (p != null) this.entityData.set(HOST, p.getId());
                else if (++this.lost > FORGETS && !this.isPersistenceRequired()) this.discard();
                this.setDeltaMovement(Vec3.ZERO);
                return;
            }
            this.lost = 0;
            Double under = surface(level, e.position());
            this.still = under != null && e.getKnownMovement().horizontalDistance() < 0.04 ? this.still + 1 : Math.min(0, this.still);
            Vec3 d = e.position().subtract(this.position()).multiply(1, 0, 1);
            double far = d.length();
            boolean reaches = this.still > STILL;
            Vec3 want = far < (reaches ? 0.5 : 3) ? Vec3.ZERO : d.scale((reaches ? REACHES : FOLLOWS) / far);
            Vec3 v = this.getDeltaMovement().multiply(1, 0, 1).lerp(want, 0.09); // the ice is slippery for it too
            Vec3 to = this.position().add(v);
            if (this.iced(to.x, to.z)) {
                this.setPos(to);
                this.setDeltaMovement(v);
            } else if (v.length() > SLIPS && far < 6) {
                this.strand(v);
                return;
            } else this.setDeltaMovement(Vec3.ZERO);
            if (far > 0.2) EuropaMob.face(this, d, false, 14);
            if (!reaches || far > GRIP || Math.abs(under - this.getY()) > 0.6) return;
            this.beaten = 0;
            this.setPos(e.getX(), under + 0.01, e.getZ());
            for (var a : List.of(Attributes.MOVEMENT_SPEED, Attributes.JUMP_STRENGTH))
                if (e.getAttribute(a) != null) e.getAttribute(a).addOrUpdateTransientModifier(new AttributeModifier(HELD, -1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
            EuropaMob.drag(e, new Vec3(0, Math.min(0, e.getDeltaMovement().y), 0));
            this.playSound(SoundEvents.CONDUIT_ATTACK_TARGET, 1.5f, 0.6f);
            this.setState(GRABS);
        }

        private void holds(ServerLevel level, @Nullable LivingEntity e) {
            this.setDeltaMovement(Vec3.ZERO);
            if (!this.iced(this.getX(), this.getZ())) {
                this.strand(Vec3.ZERO);
                return;
            }
            if (e == null || this.clock > HOLD || e.position().distanceToSqr(this.position()) > 2.5 || this.beaten >= LOOSENS) {
                this.still = -PAUSE;
                this.release();
                this.setState(HUNTS);
                return;
            }
            if (this.clock % SHOCK != 0) return;
            RingMob.strike(level, this, e);
            level.sendParticles(ParticleTypes.ELECTRIC_SPARK, e.getX(), e.getY() + 0.1, e.getZ(), 30, 0.7, 0.1, 0.7, 0.4);
            this.playSound(SoundEvents.LIGHTNING_BOLT_IMPACT, 0.7f, 1.8f);
        }

        /** Out of the ice: at everyone's mercy until it is back in. */
        private void strand(Vec3 v) {
            this.release();
            this.setPos(this.getX(), this.getY() + 0.2, this.getZ());
            this.setDeltaMovement(v.add(0, 0.32, 0));
            this.playSound(SoundEvents.GLASS_BREAK, 1.2f, 0.7f);
            this.setState(STRANDED);
        }

        private void flaps(ServerLevel level) {
            boolean back = this.onGround() && surface(level, this.position()) instanceof Double y && Math.abs(y - this.getY()) < 0.1;
            if (this.clock > DRY && back) {
                this.still = -PAUSE;
                this.setDeltaMovement(Vec3.ZERO);
                this.setState(HUNTS);
                return;
            }
            if (!back && this.clock % 20 == 0) this.hurtServer(level, this.damageSources().dryOut(), 1);
            if (!this.onGround() || this.clock % 14 != 0) return;
            Vec3 to = this.nearestIce();
            Vec3 hop = to == null || this.clock < DRY / 2 ? new Vec3(this.random.nextGaussian(), 0, this.random.nextGaussian()).scale(0.06) : to.subtract(this.position()).multiply(1, 0, 1).normalize().scale(0.22);
            this.setDeltaMovement(hop.x, 0.3, hop.z);
            this.playSound(SoundEvents.COD_FLOP, 1.2f, 0.6f);
        }

        private @Nullable Vec3 nearestIce() {
            BlockPos at = this.blockPosition();
            for (BlockPos p : BlockPos.withinManhattan(at, 6))
                if (this.level().getBlockState(p).is(Content.BLACK_ICE) && this.level().getBlockState(p.above()).getCollisionShape(this.level(), p.above()).isEmpty()) return Vec3.atBottomCenterOf(p.above());
            return null;
        }

        private void release() {
            LivingEntity e = this.host();
            if (e == null) return;
            for (var a : List.of(Attributes.MOVEMENT_SPEED, Attributes.JUMP_STRENGTH)) if (e.getAttribute(a) != null) e.getAttribute(a).removeModifier(HELD);
        }

        @Override
        public void remove(RemovalReason reason) {
            if (!this.level().isClientSide()) this.release();
            super.remove(reason);
        }

        /** In the ice there is nothing to hit: only its hands, or all of it once it is out. */
        private boolean open() {
            return this.state() == GRABS || this.state() == STRANDED;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (!this.open() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) || !super.hurtServer(level, source, amount)) return false;
            this.beaten += amount;
            if (!this.isAlive()) this.release();
            return true;
        }

        @Override
        public void travel(Vec3 input) {
            if (this.state() == STRANDED) super.travel(Vec3.ZERO);
        }

        @Override
        public boolean isNoGravity() {
            return this.state() != STRANDED;
        }

        @Override
        public boolean isPickable() {
            return this.open() && super.isPickable();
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
        public boolean checkSpawnRules(LevelAccessor level, EntitySpawnReason reason) {
            return true;
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<MirrorImage>("main", 3, test -> test.setAndContinue(switch (test.animatable().state()) {
                case HUNTS -> SWIMS;
                case GRABS -> HOLDS;
                case STRANDED -> FLAPS;
                default -> test.animatable().host() instanceof LivingEntity e && e.walkAnimation.isMoving() ? WALKS : STANDS;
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
    }
}
