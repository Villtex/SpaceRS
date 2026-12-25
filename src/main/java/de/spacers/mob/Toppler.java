package de.spacers.mob;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;
import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.world.UranusTerrain;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.entity.PartEntity;

/**
 * The toppler (docs/planeten/uranus-boss.md, Teil 13zz4): a ram hammered together from the iron of the planet that struck here and knocked Uranus over, called at
 * the altar in the middle of the scar ({@code world/TopplerAltarBlock}). Its heart glows between its ribs and can only be hurt, from the flank, while these stand
 * open: whenever it is spent. It rams, and its horns stick in the ice; from two thirds of its life on it also stamps the ground out of level, so that all slide
 * away from it over the ice until a rock holds them, and rolls after them curled up; from the last third on it leaps out of sight and crashes down again as that
 * planet did. At most {@link #MAX_HIT} a hit; it heals with nobody near and leaves after a minute alone.
 */
public class Toppler extends Monster implements GeoEntity, GanymedeMob.Parted {
    static final float HEALTH = 300, MAX_HIT = 20, DAMAGE = 7;
    /** Arena round home: players within count, and it stays this near itself. */
    public static final double ARENA_R = 60, ARENA_UP = 50, STAYS = 46;
    static final int HEAL_AFTER = 100, LEAVE_AFTER = 1200;
    /** Ticks: coming together, between two attacks, pawing (the first time, again); it knows its way {@link #AIMED} ticks before it runs; running at most, stuck. */
    static final int RISE = 80, REST = 45, SCRAPE = 30, AGAIN = 20, AIMED = 9, CHARGE = 46, STUCK = 85;
    /** Ticks: rearing up, the last of these everybody slides already; rolling at most, on its side (tools/textures.py, "stomp"). */
    static final int STOMP = 48, SLIDES = 18, ROLL = 120, FALLEN = 80;
    /** Ticks: leaping, the first of these gathering itself, the last with the shadow fixed; falling; flat on its belly (tools/textures.py, "leap"). */
    static final int LEAP = 74, GATHERS = 15, FIXED = 24, DROP = 9, CRATER = 120;
    static final double KEEPS = 13, WALKS_SPEED = 0.17, CHARGE_SPEED = 0.92, PAST = 9, WHEEL = 2.5, WHEEL_SPEED = 0.58, SLIDE = 0.05, UP = 42, UNDER_R = 4.5, WAVE = 0.9, WAVE_R = 14;
    /** Whoever it falls on keeps so much of their life. */
    static final float SPARES = 2;

    private static RawAnimation loop(String name) {
        return RawAnimation.begin().thenLoop(name);
    }

    /** What it does, and how that looks; {@code open}: its ribs stand open. */
    public enum Act {
        RISE("rise", false), REST("misc.idle", false), SCRAPE("scrape", false), CHARGE("charge", false), STUCK("stuck", true), STOMP("stomp", false), ROLL("roll", false), FALLEN("fallen", true),
        LEAP("leap", false), DROP("drop", false), CRATER("crater", true);

        final RawAnimation shown;
        final boolean open;

        Act(String name, boolean open) {
            this.shown = loop(name);
            this.open = open;
        }
    }

    private static final Act[] ACTS = Act.values();
    private static final RawAnimation WALKS = loop("move.walk");
    private static final EntityDataAccessor<Byte> ACT = SynchedEntityData.defineId(Toppler.class, EntityDataSerializers.BYTE);
    /** The parts: heart, chest, rump, head. Middle in blocks (x to its left, y up, z to its tail), width, height. */
    private static final int HEART = 0;
    private static final double[][] BODY = {{0, 3.25, 0.25, 3.7, 2.6}, {0, 3.3, -1.7, 3.1, 3.2}, {0, 3.2, 2, 3.1, 3.2}, {0, 4.4, -4.7, 2.6, 2.8}};

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bar = new ServerBossEvent(UUID.randomUUID(), this.getDisplayName(), BossEvent.BossBarColor.YELLOW, BossEvent.BossBarOverlay.NOTCHED_12);
    private final GanymedeMob.Part[] parts = new GanymedeMob.Part[BODY.length];
    /** The middle of the arena, the first air over the ice. */
    private @Nullable BlockPos home;
    /** Where it runs to or comes down, and which way it tips the ground. */
    private Vec3 aim = Vec3.ZERO, way = new Vec3(0, 0, 1);
    private int clock, lonely, attacks, blows;
    private double run;
    /** How far it has rolled on the client, radians, now and a tick ago. */
    private float spin, spinO;
    private final Set<Entity> struck = new HashSet<>();

    public Toppler(EntityType<? extends Toppler> type, Level level) {
        super(type, level);
        this.xpReward = 300;
        this.noPhysics = true;
        for (int i = 0; i < this.parts.length; i++) this.parts[i] = new GanymedeMob.Part(this, i);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, HEALTH).add(Attributes.ATTACK_DAMAGE, DAMAGE).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.FOLLOW_RANGE, ARENA_R);
    }

    /** It comes together behind the altar; {@code home} is the first block of air over the ice there. Not while one is there, not on peaceful. */
    public static boolean call(ServerLevel level, BlockPos home) {
        if (level.getDifficulty() == Difficulty.PEACEFUL || !level.getEntitiesOfClass(Toppler.class, new AABB(home).inflate(ARENA_R * 2)).isEmpty()) return false;
        Toppler t = Content.TOPPLER.get().create(level, EntitySpawnReason.TRIGGERED);
        if (t == null) return false;
        t.home = home.immutable();
        t.set(Act.RISE);
        t.snapTo(home.getX() + 0.5, home.getY(), home.getZ() - 10, 0, 0);
        return level.addFreshEntity(t);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ACT, (byte) Act.REST.ordinal());
    }

    public Act act() {
        return ACTS[this.entityData.get(ACT)];
    }

    void set(Act act) {
        this.entityData.set(ACT, (byte) act.ordinal());
        this.clock = 0;
        this.struck.clear();
    }

    private boolean walks() {
        return Math.hypot(this.getX() - this.xo, this.getZ() - this.zo) > 0.02;
    }

    /** How far it has turned as a wheel, radians. */
    public float spin(float part) {
        return Mth.lerp(part, this.spinO, this.spin);
    }

    // --- shape ---

    private void placeParts() {
        Act act = this.act();
        double low = switch (act) {
            case STUCK -> -1.1;
            case FALLEN, CRATER -> -1.5;
            default -> 0;
        };
        for (int i = 0; i < this.parts.length; i++) {
            double[] b = BODY[i];
            if (act == Act.ROLL) { // one ball, the heart inside
                this.parts[i].place(this.position().add(0, i == HEART ? WHEEL - 0.5 : 0.1, 0), i == HEART ? 1 : 4.6, i == HEART ? 1 : 4.6);
                continue;
            }
            double y = b[1] + low - (i == 3 && (act == Act.STUCK || act == Act.SCRAPE || act == Act.CHARGE) ? 1.8 : 0);
            this.parts[i].place(this.position().add(VentKraken.toWorld(b[0], y - b[4] / 2, b[2], this.yBodyRot)), b[3], b[4]);
        }
    }

    @Override
    public void tick() {
        Vec3 was = this.position();
        super.tick();
        if (!this.isAlive()) return;
        this.clock++;
        this.placeParts();
        if (!this.level().isClientSide()) return;
        this.spinO = this.spin;
        if (this.act() == Act.ROLL) this.spin += (float) (this.position().subtract(was).horizontalDistance() / WHEEL);
        else this.spin = this.spinO = 0;
        Vec3 heart = this.position().add(0, 3.2, 0);
        if (this.random.nextInt(this.act().open ? 1 : 4) == 0) this.level().addParticle(ParticleTypes.LAVA, heart.x + this.random.nextGaussian(), heart.y, heart.z + this.random.nextGaussian(), 0, 0, 0);
        if (this.act() == Act.SCRAPE || this.act() == Act.CHARGE) { // it snorts embers
            Vec3 nose = this.position().add(VentKraken.toWorld(0, 2.2, -6, this.yBodyRot));
            this.level().addParticle(ParticleTypes.FLAME, nose.x, nose.y, nose.z, 0.05 * this.random.nextGaussian(), 0.02, 0.05 * this.random.nextGaussian());
            this.level().addParticle(ParticleTypes.LARGE_SMOKE, nose.x, nose.y, nose.z, 0, 0.05, 0);
        }
    }

    // --- fight ---

    private Vec3 middle() {
        return Vec3.atBottomCenterOf(this.home == null ? this.blockPosition() : this.home);
    }

    private double floor() {
        return this.home == null ? this.getY() : this.home.getY();
    }

    boolean inArena(Entity e) {
        return Math.abs(e.getY() - this.floor()) < ARENA_UP && e.position().subtract(this.middle()).horizontalDistance() < ARENA_R;
    }

    /** Whom it fights: every player in the arena, and any other creature it was set on. */
    private List<LivingEntity> prey(ServerLevel level) {
        List<LivingEntity> prey = new ArrayList<>(level.getPlayers(p -> RingMob.prey(p) && this.inArena(p)));
        if (this.getTarget() != null && !(this.getTarget() instanceof ServerPlayer) && this.getTarget().isAlive()) prey.add(this.getTarget());
        return prey;
    }

    private int phase() {
        return this.getHealth() > HEALTH * 2 / 3 ? 1 : this.getHealth() > HEALTH / 3 ? 2 : 3;
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (this.home == null) this.home = this.blockPosition(); // summoned by command
        List<ServerPlayer> players = level.getPlayers(p -> p.isAlive() && !p.isSpectator() && this.inArena(p));
        if (this.tickCount % 10 == 0) {
            for (ServerPlayer p : new ArrayList<>(this.bar.getPlayers())) if (!players.contains(p)) this.bar.removePlayer(p);
            for (ServerPlayer p : players) this.bar.addPlayer(p);
        }
        this.bar.setProgress(this.getHealth() / this.getMaxHealth());
        List<LivingEntity> prey = this.prey(level);
        this.lonely = players.isEmpty() && prey.isEmpty() ? this.lonely + 1 : 0;
        if (this.lonely > LEAVE_AFTER) { // the altar calls it again
            this.discard();
            return;
        }
        if (this.lonely > HEAL_AFTER && this.tickCount % 20 == 0) this.heal(4);
        if (this.clock % (this.act().open ? 14 : 40) == 0) level.playSound(null, this.blockPosition(), SoundEvents.WARDEN_HEARTBEAT, SoundSource.HOSTILE, 4, this.act().open ? 1.4f : 0.6f);
        LivingEntity near = prey.stream().min((a, b) -> Double.compare(a.distanceToSqr(this), b.distanceToSqr(this))).orElse(null);
        this.yHeadRot = this.getYRot();
        switch (this.act()) {
            case RISE -> {
                if (this.clock % 7 == 0) level.playSound(null, this.blockPosition(), SoundEvents.ANVIL_PLACE, SoundSource.HOSTILE, 2.5f, 0.5f + 0.004f * this.clock);
                if (this.clock < RISE) return;
                this.roar(level);
                this.set(Act.REST);
            }
            case REST -> this.rest(level, near);
            case SCRAPE -> this.scrape(level, near);
            case CHARGE -> this.charge(level, prey);
            case STUCK -> this.lie(level, STUCK);
            case STOMP -> this.stomp(level, prey);
            case ROLL -> this.roll(level, prey, near);
            case FALLEN -> this.lie(level, FALLEN);
            case LEAP -> this.leap(level, near);
            case DROP -> {
                this.setPos(this.aim.x, Mth.lerp((double) Math.min(this.clock, DROP) / DROP, this.floor() + UP, this.floor()), this.aim.z);
                if (this.clock >= DROP) this.crash(level, prey);
            }
            case CRATER -> {
                this.wave(level, prey);
                this.lie(level, CRATER);
            }
        }
    }

    private void roar(ServerLevel level) {
        level.playSound(null, this.blockPosition(), SoundEvents.RAVAGER_ROAR, SoundSource.HOSTILE, 5, 0.5f);
    }

    /** Top of whatever stands at x/z: it climbs over rocks as rams do. */
    private double ground(ServerLevel level, double x, double z) {
        return Mth.clamp(level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mth.floor(x), Mth.floor(z)), this.floor(), this.floor() + 7);
    }

    /** A step over the ground, never out of the arena. */
    private void step(ServerLevel level, Vec3 by) {
        Vec3 to = this.position().add(by), off = to.subtract(this.middle()).multiply(1, 0, 1);
        if (off.length() > STAYS + 8) to = this.middle().add(off.normalize().scale(STAYS + 8));
        this.setPos(to.x, Mth.approach((float) this.getY(), (float) this.ground(level, to.x, to.z), 0.45f), to.z);
    }

    private void face(Vec3 d, float most) {
        this.setYRot(Mth.approachDegrees(this.getYRot(), (float) (Mth.atan2(d.z, d.x) * Mth.RAD_TO_DEG) - 90, most));
        this.yBodyRot = this.getYRot();
    }

    private void lie(ServerLevel level, int ticks) {
        this.step(level, Vec3.ZERO);
        if (this.clock > ticks) this.set(Act.REST);
    }

    /** Walks round them at some distance, its eyes on the nearest, then attacks. */
    private void rest(ServerLevel level, @Nullable LivingEntity near) {
        if (near == null) {
            this.step(level, Vec3.ZERO);
            return;
        }
        Vec3 d = near.position().subtract(this.position()).multiply(1, 0, 1);
        double far = d.length();
        Vec3 to = far < 0.1 ? this.way : d.scale(1 / far);
        this.face(to, 5);
        this.yHeadRot = (float) (Mth.atan2(d.z, d.x) * Mth.RAD_TO_DEG) - 90;
        this.step(level, far > KEEPS + 2 ? to.scale(WALKS_SPEED * 1.6) : far < KEEPS - 3 ? to.scale(-WALKS_SPEED) : Vec3.ZERO);
        if (this.clock % 12 == 0 && Math.abs(far - KEEPS) > 2) level.playSound(null, this.blockPosition(), SoundEvents.IRON_GOLEM_STEP, SoundSource.HOSTILE, 2.5f, 0.5f);
        if (this.clock < (this.phase() == 3 ? REST * 2 / 3 : REST)) return;
        int attack = this.attacks++ % this.phase();
        if (attack == 1) { // away from itself
            double a = UranusTerrain.slide(near.getX() - UranusTerrain.SCAR_X, near.getZ() - UranusTerrain.SCAR_Z, Math.atan2(to.z, to.x));
            this.way = new Vec3(Math.cos(a), 0, Math.sin(a));
            this.roar(level);
            this.set(Act.STOMP);
        } else if (attack == 2) {
            level.playSound(null, this.blockPosition(), SoundEvents.WARDEN_SONIC_CHARGE, SoundSource.HOSTILE, 6, 0.5f);
            this.set(Act.LEAP);
        } else {
            this.blows = Math.min(2, this.phase());
            this.set(Act.SCRAPE);
        }
    }

    /** Paws the ice, horns down; two lines of embers show where it will run. */
    private void scrape(ServerLevel level, @Nullable LivingEntity near) {
        int ticks = this.blows == Math.min(2, this.phase()) ? SCRAPE : AGAIN;
        this.step(level, Vec3.ZERO);
        if (near != null && this.clock <= ticks - AIMED) {
            Vec3 d = near.position().subtract(this.position()).multiply(1, 0, 1);
            if (d.lengthSqr() > 1) this.way = d.normalize();
            this.run = d.length() + PAST;
        }
        this.face(this.way, 14);
        if (this.clock % 14 == 4) level.playSound(null, this.blockPosition(), SoundEvents.GRINDSTONE_USE, SoundSource.HOSTILE, 3, 0.5f);
        for (int i = 0; i < 10; i++) {
            Vec3 p = this.position().add(this.way.scale(this.run * this.random.nextDouble())).add(-this.way.z * (i % 2 * 4 - 2), 0, this.way.x * (i % 2 * 4 - 2));
            level.sendParticles(ParticleTypes.FLAME, true, true, p.x, this.floor() + 0.1, p.z, 1, 0, 0, 0, 0);
        }
        if (this.clock < ticks) return;
        this.roar(level);
        this.set(Act.CHARGE);
    }

    /** Straight on, past whoever it was after; a rock in its way stops it at once. */
    private void charge(ServerLevel level, List<LivingEntity> prey) {
        this.face(this.way, 30);
        Vec3 horns = this.position().add(this.way.scale(5.5));
        boolean rock = this.ground(level, horns.x, horns.z) > this.getY() + 1.5;
        if (!rock) this.step(level, this.way.scale(CHARGE_SPEED));
        this.run -= CHARGE_SPEED;
        if (this.clock % 5 == 0) level.playSound(null, this.blockPosition(), SoundEvents.IRON_GOLEM_STEP, SoundSource.HOSTILE, 5, 0.5f);
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.BLACK_ICE.get().defaultBlockState()), this.getX(), this.floor() + 0.2, this.getZ(), 10, 1.2, 0.1, 1.2, 0.2);
        Vec3 side = new Vec3(-this.way.z, 0, this.way.x);
        for (LivingEntity e : prey) {
            Vec3 d = e.position().subtract(this.position());
            double along = d.dot(this.way), beside = d.dot(side);
            if (along < -3 || along > 6.2 || Math.abs(beside) > 2.3 || e.getY() > this.getY() + 5 || !this.struck.add(e)) continue;
            this.hit(level, e, this.way.add(side.scale(0.6 * Math.signum(beside))), 1.1);
        }
        if (!rock && this.run > 0 && this.clock < CHARGE) return;
        if (!rock && --this.blows > 0) {
            this.set(Act.SCRAPE);
            return;
        }
        level.playSound(null, this.blockPosition(), SoundEvents.ANVIL_LAND, SoundSource.HOSTILE, 4, 0.4f);
        level.playSound(null, this.blockPosition(), SoundEvents.GLASS_BREAK, SoundSource.HOSTILE, 4, 0.5f);
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.BLACK_ICE.get().defaultBlockState()), horns.x, this.floor() + 0.5, horns.z, 140, 1.4, 0.4, 1.4, 0.4);
        this.set(Act.STUCK);
    }

    /** A blow, and off they fly. */
    private void hit(ServerLevel level, LivingEntity e, Vec3 off, double throwing) {
        if (!e.hurtServer(level, this.damageSources().mobAttack(this), DAMAGE)) return;
        Vec3 flat = off.multiply(1, 0, 1);
        EuropaMob.drag(e, (flat.lengthSqr() < 0.01 ? this.way : flat.normalize()).scale(throwing).add(0, 0.35, 0));
    }

    /** Rears up; lines in the ice show which way all will slide once its hooves come down. */
    private void stomp(ServerLevel level, List<LivingEntity> prey) {
        this.step(level, Vec3.ZERO);
        this.face(this.way, 8);
        for (LivingEntity e : prey)
            for (int k = 0; k < 18; k++) { // three of them, running on, so that one sees them wherever one looks
                double d = (this.clock * 0.9 + k / 3 * 6) % 36 - 8, beside = (k % 3 - 1) * 4;
                Vec3 p = e.position().add(this.way.scale(d)).add(-this.way.z * beside, 0, this.way.x * beside);
                level.sendParticles(ParticleTypes.END_ROD, true, true, p.x, this.floor() + 0.15, p.z, 3, 0.3 * Math.abs(this.way.x), 0, 0.3 * Math.abs(this.way.z), 0);
            }
        if (this.clock == STOMP - SLIDES) {
            Vec3 hooves = this.position().add(this.way.scale(2.5));
            level.playSound(null, this.blockPosition(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.HOSTILE, 5, 0.6f);
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.BLACK_ICE.get().defaultBlockState()), hooves.x, this.floor() + 0.3, hooves.z, 160, 2, 0.3, 2, 0.4);
        }
        if (this.clock > STOMP - SLIDES) this.slide(prey);
        if (this.clock < STOMP) return;
        this.set(Act.ROLL);
    }

    /** Down is to the side. */
    private void slide(List<LivingEntity> prey) {
        for (LivingEntity e : prey) {
            Vec3 v = e.getKnownMovement().scale(0.97).add(this.way.scale(SLIDE));
            EuropaMob.drag(e, new Vec3(v.x, e.getDeltaMovement().y, v.z));
        }
    }

    /** Curled up it rolls after those who slide. A rock between it and them stops it from reaching them. */
    private void roll(ServerLevel level, List<LivingEntity> prey, @Nullable LivingEntity near) {
        Vec3 side = new Vec3(-this.way.z, 0, this.way.x);
        double steer = near == null ? 0 : Mth.clamp(near.position().subtract(this.position()).dot(side), -0.09, 0.09);
        this.face(this.way, 30);
        this.step(level, this.way.scale(WHEEL_SPEED).add(side.scale(steer)));
        if (this.clock % 6 == 0) level.playSound(null, this.blockPosition(), SoundEvents.ANVIL_STEP, SoundSource.HOSTILE, 5, 0.4f);
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.BLACK_ICE.get().defaultBlockState()), this.getX(), this.getY() + 0.2, this.getZ(), 8, 0.5, 0.1, 0.5, 0.1);
        this.slide(prey);
        boolean past = true;
        for (LivingEntity e : prey) {
            Vec3 d = e.position().subtract(this.position());
            double along = d.dot(this.way), beside = d.dot(side);
            past &= along < -6;
            if (Math.abs(along) > 2.9 || Math.abs(beside) > 2.1 || Math.abs(d.y) > 5 || this.struck.contains(e) || !this.reaches(level, e)) continue;
            this.struck.add(e);
            this.hit(level, e, this.way.add(side.scale(Math.signum(beside))), 0.8);
        }
        if (!past && this.clock < ROLL && this.position().subtract(this.middle()).horizontalDistance() < STAYS + 6) return;
        level.playSound(null, this.blockPosition(), SoundEvents.ANVIL_LAND, SoundSource.HOSTILE, 4, 0.5f);
        this.set(Act.FALLEN);
    }

    private boolean reaches(ServerLevel level, LivingEntity e) {
        Vec3 from = this.position().subtract(this.way.scale(2)).add(0, 1, 0);
        return level.clip(new ClipContext(from, EuropaMob.middle(e), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this)).getType() == HitResult.Type.MISS;
    }

    /** Gathers itself and leaps out of sight; a shadow of embers shows where it will come down, drawing in. */
    private void leap(ServerLevel level, @Nullable LivingEntity near) {
        if (this.clock == GATHERS) level.playSound(null, this.blockPosition(), SoundEvents.RAVAGER_ATTACK, SoundSource.HOSTILE, 5, 0.4f);
        if (this.clock > GATHERS) this.setPos(this.getX(), Math.min(this.floor() + UP, this.getY() + 0.14 * (this.clock - GATHERS)), this.getZ());
        if (near != null && this.clock < LEAP - FIXED) this.aim = near.position().with(Direction.Axis.Y, this.floor());
        double left = Math.max(0, 1 - this.clock / (double) (LEAP - FIXED));
        this.ring(level, UNDER_R + 6 * left, 22);
        if (this.clock > LEAP - FIXED) this.ring(level, UNDER_R * this.random.nextDouble(), 10);
        if (this.clock % 10 == 0) level.playSound(null, BlockPos.containing(this.aim), SoundEvents.NOTE_BLOCK_BASEDRUM.value(), SoundSource.HOSTILE, 4, 0.5f + 0.01f * this.clock);
        if (this.clock >= LEAP) this.set(Act.DROP);
    }

    /** Embers on the ice round where it will come down. */
    private void ring(ServerLevel level, double r, int count) {
        for (int i = 0; i < count; i++) {
            double a = 2 * Math.PI * (i + this.random.nextDouble()) / count;
            level.sendParticles(ParticleTypes.FLAME, true, true, this.aim.x + r * Math.cos(a), this.aim.y + 0.1, this.aim.z + r * Math.sin(a), 1, 0, 0, 0, 0);
        }
    }

    private void crash(ServerLevel level, List<LivingEntity> prey) {
        level.playSound(null, this.blockPosition(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.HOSTILE, 8, 0.4f);
        level.playSound(null, this.blockPosition(), SoundEvents.ANVIL_LAND, SoundSource.HOSTILE, 6, 0.3f);
        level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, true, true, this.aim.x, this.aim.y + 1, this.aim.z, 1, 0, 0, 0, 0);
        level.sendParticles(ParticleTypes.LAVA, true, true, this.aim.x, this.aim.y + 1, this.aim.z, 80, 2, 0.5, 2, 0);
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.BLACK_ICE.get().defaultBlockState()), this.aim.x, this.aim.y + 0.3, this.aim.z, 250, 4, 0.4, 4, 0.6);
        this.set(Act.CRATER);
        for (LivingEntity e : prey) {
            Vec3 off = e.position().subtract(this.aim);
            if (off.horizontalDistance() > UNDER_R || off.y > 4) continue;
            this.struck.add(e);
            float health = e.getHealth();
            this.hit(level, e, off, 0.9);
            if (e.isAlive() && health > SPARES && e.getHealth() > SPARES) e.setHealth(SPARES); // through any armour, but never to death
        }
    }

    /** Runs out over the ice from where it struck; who jumps lets it pass. */
    private void wave(ServerLevel level, List<LivingEntity> prey) {
        double r = UNDER_R - 1 + WAVE * this.clock;
        if (r > WAVE_R) return;
        for (int i = 0; i < 40; i++) {
            double a = 2 * Math.PI * i / 40;
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.MAGMA_BLOCK.defaultBlockState()), true, true, this.aim.x + r * Math.cos(a), this.aim.y + 0.2, this.aim.z + r * Math.sin(a), 2, 0.1, 0.2, 0.1, 0.1);
        }
        for (LivingEntity e : prey) {
            Vec3 off = e.position().subtract(this.aim);
            if (Math.abs(off.horizontalDistance() - r) > 1 || e.getY() > this.floor() + 0.5 || !this.struck.add(e)) continue;
            this.hit(level, e, off, 1.1);
        }
    }

    // --- hurt ---

    @Override
    public boolean hurtPart(ServerLevel level, GanymedeMob.Part part, DamageSource source, float amount) {
        Entity attacker = source.getEntity();
        if (attacker == null || attacker == this || !this.inArena(attacker) || !this.isAlive()) return false;
        if (part.index != HEART || !this.act().open) {
            level.playSound(null, part.blockPosition(), SoundEvents.ANVIL_PLACE, SoundSource.HOSTILE, 0.8f, 1.6f);
            level.sendParticles(ParticleTypes.CRIT, part.getX(), part.getY() + 1.2, part.getZ(), 8, 0.8, 0.8, 0.8, 0.2);
            return false;
        }
        level.sendParticles(ParticleTypes.LAVA, part.getX(), part.getY() + 1, part.getZ(), 5, 0.4, 0.4, 0.4, 0);
        return super.hurtServer(level, source, Math.min(amount, MAX_HIT));
    }

    /** Straight at the entity: commands and the void, never a player's hit (those meet its parts). */
    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        return source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) && super.hurtServer(level, source, amount);
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (!(this.level() instanceof ServerLevel level)) return;
        level.playSound(null, this.blockPosition(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.HOSTILE, 6, 0.6f);
        level.sendParticles(ParticleTypes.LAVA, true, true, this.getX(), this.getY() + 1, this.getZ(), 120, 1, 1, 1, 0);
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.RAW_IRON_BLOCK.defaultBlockState()), true, true, this.getX(), this.getY() + 2.5, this.getZ(), 400, 1.8, 1.4, 1.8, 0.1);
    }

    @Override
    public boolean pickable(GanymedeMob.Part part) {
        return true;
    }

    @Override
    public boolean solid(GanymedeMob.Part part) {
        return false;
    }

    /** The client numbers the parts as the server's counter did, right after the toppler itself (like Vanilla's dragon). */
    @Override
    public void recreateFromPacket(ClientboundAddEntityPacket packet) {
        super.recreateFromPacket(packet);
        for (int i = 0; i < this.parts.length; i++) this.parts[i].setId(packet.getId() + i + 1);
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
    protected void registerGoals() {
        // it does everything in customServerAiStep
    }

    @Override
    public void travel(Vec3 input) {
        // it moves itself
    }

    @Override
    public boolean requiresCustomPersistence() {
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

    /** Hits and clicks go to its parts. */
    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bar.removePlayer(player);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        if (this.home != null) out.store("home", BlockPos.CODEC, this.home);
        out.putInt("attacks", this.attacks);
    }

    /** Whatever it was doing, it stands there again. */
    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        this.home = in.read("home", BlockPos.CODEC).orElse(null);
        this.attacks = in.getIntOr("attacks", 0);
        if (this.hasCustomName()) this.bar.setName(this.getDisplayName());
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<Toppler>("main", 5, test -> test.setAndContinue(test.animatable().act() == Act.REST && test.animatable().walks() ? WALKS : test.animatable().act().shown)));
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
        return SoundEvents.IRON_GOLEM_DEATH;
    }

    @Override
    protected float getSoundVolume() {
        return 4;
    }

    @Override
    public float getVoicePitch() {
        return 0.5f;
    }
}
