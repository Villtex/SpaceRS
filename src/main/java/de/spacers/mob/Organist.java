package de.spacers.mob;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.world.OrganPipeBlock;
import net.minecraft.core.BlockPos;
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
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.entity.PartEntity;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

/**
 * The organist, boss in the eye of Saturn's hexagon (docs/planeten/saturn-boss.md, Teil 13zw): a hooded shape with nothing in it but a pale eye and
 * six arms far too long, called with the wind organ ({@link OrganPipeBlock}) into the chest of the skeleton.
 * <ol>
 * <li>With its arms: it turns, and its forearms sweep over the skin like the hands of a clock, to walk along with or to jump over; then it stops
 * and strikes its hands down on whoever is near, and turns the other way. Its body turns every hit; only the arms can be hurt.</li>
 * <li>An arm hacked off crawls back as a {@link Hand}. If it gets there the arm is whole again; killed on the way it is lost, and so is a tenth of
 * the organist's life. The fewer arms, the more unsteadily it turns.</li>
 * <li>Without arms the robe opens and it gets dark: it vanishes and stands somewhere else, draws everyone in and screams. Now it can be hurt.</li>
 * </ol>
 * The arms are posed from where their hands are ({@link OrganistArm}), which the server moves and the clients draw. Only hits from inside the arena
 * count, at most {@link #MAX_HIT} a hit; it heals with nobody near and leaves after a minute alone.
 */
public class Organist extends Monster implements GeoEntity, GanymedeMob.Parted {
    static final float HEALTH = 300, MAX_HIT = 20, ARM_HEALTH = 20, ARM_COST = 30;
    /** Arena round home (the middle of the skin): this wide, from under it up to the spine. */
    public static final double ARENA_R = 34, ARENA_UP = 34;
    /** Its foot over the skin, how far out its hands lie as it turns, and what of a forearm sweeps: from, to, half as wide, up to this high. */
    static final double HOVER = 0.6, SWEEP = 17.5, SWEEP_FROM = 5, SWEEP_TO = 19.5, SWEEP_WIDE = 0.45, SWEEP_HIGH = 0.6;
    /** Degrees it turns per tick. */
    static final double TURN = 1.4;
    static final int COME = 70, HEAL_AFTER = 100, LEAVE_AFTER = 1200, SPIN = 260, HALT = 36, SLAMS = 4, SLAM_EVERY = 34, LIFT = 20, STRIKE = 14, LIE = 26;
    static final float SWEEP_DAMAGE = 6, SLAM_DAMAGE = 8, SCREAM_DAMAGE = 5;
    static final double SLAM_R = 2.2, SCREAM_R = 7;
    /** In the dark: gone, watching, drawing in, screaming, spent; ticks each. */
    static final int GONE = 28, WATCH = 24, INHALE = 54, SCREAM = 16, SPENT = 46;
    /** So much of its life in one appearance, and it is gone again. */
    static final float ENOUGH = 30;

    /** 1 with its arms, 3 without. */
    private static final EntityDataAccessor<Byte> MOOD = SynchedEntityData.defineId(Organist.class, EntityDataSerializers.BYTE);
    /** One bit per arm: gone, raised. */
    private static final EntityDataAccessor<Byte> OFF = SynchedEntityData.defineId(Organist.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Byte> UP = SynchedEntityData.defineId(Organist.class, EntityDataSerializers.BYTE);
    /** Where each hand is, from its foot, in the world's axes. */
    private static final List<EntityDataAccessor<Vector3fc>> TIPS = new ArrayList<>();

    static {
        for (int i = 0; i < OrganistArm.ARMS; i++) TIPS.add(SynchedEntityData.defineId(Organist.class, EntityDataSerializers.VECTOR3));
    }

    /** What the client shows: the robe shut, open, streaming in, blown out. */
    private static final byte SHUT = 0, OPEN = 1, DRAWING = 2, SCREAMING = 3;
    private static final RawAnimation[] SHOWN = {RawAnimation.begin().thenLoop("misc.idle"), RawAnimation.begin().thenLoop("open"), RawAnimation.begin().thenLoop("inhale"), RawAnimation.begin().thenLoop("scream")};

    enum Act { REST, LIFT, STRIKE, LIE, OFF, LOST }

    /** One arm: what it does since when, where its hand wants to be. Tip and raised also live on the client. */
    static final class Arm {
        final int i;
        float health = ARM_HEALTH;
        Act act = Act.REST;
        int time;
        Vec3 tip, tipO, goal = Vec3.ZERO;
        double raised = 1, raisedO = 1;
        @Nullable ServerPlayer prey;
        /** Hacked off, on its way back. */
        @Nullable Hand hand;

        Arm(int i) {
            this.i = i;
            double a = OrganistArm.azimuth(i);
            this.tip = this.tipO = new Vec3(5 * Math.sin(a), 2, -5 * Math.cos(a));
        }
    }

    /** Parts: along each forearm without a gap, the last on the hand; then the body. */
    private static final double[] ALONG = {0.1, 0.3, 0.5, 0.7, 0.9, 1.08};
    private static final int BODY = OrganistArm.ARMS * ALONG.length;
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bar = new ServerBossEvent(UUID.randomUUID(), this.getDisplayName(), BossEvent.BossBarColor.WHITE, BossEvent.BossBarOverlay.NOTCHED_10);
    final Arm[] arms = new Arm[OrganistArm.ARMS];
    private final GanymedeMob.Part[] parts = new GanymedeMob.Part[BODY + 1];
    /** The middle of the skin, the first air over it. */
    @Nullable BlockPos home;
    private int come, lonely, time, note;
    private boolean halted;
    private double way = 1, speed;
    private float struck;

    public Organist(EntityType<? extends Organist> type, Level level) {
        super(type, level);
        this.xpReward = 250;
        this.noPhysics = true;
        for (int i = 0; i < arms.length; i++) arms[i] = new Arm(i);
        for (int i = 0; i < parts.length; i++) parts[i] = new GanymedeMob.Part(this, i);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, HEALTH).add(Attributes.ATTACK_DAMAGE, SLAM_DAMAGE).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.FOLLOW_RANGE, ARENA_R);
    }

    /** The organ's answer: it comes down out of the dark between the ribs. Not while one is there, not on peaceful. */
    public static boolean call(ServerLevel level, BlockPos home) {
        if (level.getDifficulty() == net.minecraft.world.Difficulty.PEACEFUL || !level.getEntitiesOfClass(Organist.class, new net.minecraft.world.phys.AABB(home).inflate(ARENA_R * 2)).isEmpty()) return false;
        Organist o = Content.ORGANIST.get().create(level, EntitySpawnReason.TRIGGERED);
        if (o == null) return false;
        o.home = home.immutable();
        o.come = COME;
        o.snapTo(home.getX() + 0.5, home.getY() + HOVER + 22, home.getZ() + 0.5, 0, 0);
        return level.addFreshEntity(o);
    }

    @Override
    protected void registerGoals() {
        // it does everything in customServerAiStep
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(MOOD, SHUT);
        builder.define(OFF, (byte) 0);
        builder.define(UP, (byte) 63);
        for (var tip : TIPS) builder.define(tip, new Vector3f());
    }

    public boolean isOff(int arm) {
        return (this.entityData.get(OFF) >> arm & 1) != 0;
    }

    private void bit(EntityDataAccessor<Byte> data, int arm, boolean on) {
        int bits = this.entityData.get(data);
        this.entityData.set(data, (byte) (on ? bits | 1 << arm : bits & ~(1 << arm)));
    }

    /** Whether all its arms are lost for good. */
    public boolean isOpen() {
        for (Arm arm : arms) if (arm.act != Act.LOST) return false;
        return true;
    }

    // --- shape ---

    /** The pose of arm i at the body yaw {@code yaw}, {@code part} of the way from the last tick to this one. */
    public OrganistArm.Pose pose(int i, float yaw, float part) {
        Arm arm = arms[i];
        Vec3 t = arm.tipO.lerp(arm.tip, part);
        double a = Math.toRadians(180 - yaw), c = Math.cos(a), s = Math.sin(a), up = Mth.lerp(part, arm.raisedO, arm.raised);
        return OrganistArm.pose(i, t.x * c - t.z * s, t.y, t.x * s + t.z * c, up * up * (3 - 2 * up));
    }

    private void placeParts() {
        for (int i = 0; i < arms.length; i++) {
            OrganistArm.Pose pose = this.pose(i, this.yBodyRot, 1);
            for (int k = 0; k < ALONG.length; k++) {
                double[] m = OrganistArm.point(i, pose, ALONG[k]);
                parts[i * ALONG.length + k].place(this.position().add(VentKraken.toWorld(m[0], m[1] - 0.5, m[2], this.yBodyRot)), 2.2, 1);
            }
        }
        parts[BODY].place(this.position().add(0, 0.5, 0), 2.4, 9);
    }

    @Override
    public boolean pickable(GanymedeMob.Part part) {
        return !this.isInvisible() && (part.index == BODY || !this.isOff(part.index / ALONG.length));
    }

    @Override
    public boolean solid(GanymedeMob.Part part) {
        return false;
    }

    /** The client numbers the parts as the server's counter did, right after the organist itself (like Vanilla's dragon). */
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
    public void tick() {
        super.tick();
        for (Arm arm : arms) {
            arm.tipO = arm.tip;
            arm.raisedO = arm.raised;
            if (this.level().isClientSide()) arm.tip = new Vec3(this.entityData.get(TIPS.get(arm.i)));
            else if (!this.isNoAi() && this.isAlive()) this.reach(arm);
            arm.raised += Mth.clamp((this.entityData.get(UP) >> arm.i & 1) - arm.raised, -0.06, 0.1);
        }
        this.placeParts();
        if (this.level().isClientSide() && this.isAlive() && !this.isInvisible()) // the hem of its robe crumbles away
            for (int i = 0; i < 2; i++) this.level().addParticle(ParticleTypes.SMOKE, this.getX() + this.random.nextGaussian() * 0.8, this.getY() + 1 + this.random.nextDouble(), this.getZ() + this.random.nextGaussian() * 0.8, 0, -0.03, 0);
    }

    // --- fight ---

    boolean inArena(Entity e) {
        return this.home == null || e.getY() > this.home.getY() - 4 && e.getY() < this.home.getY() + ARENA_UP
                && Math.hypot(e.getX() - this.home.getX() - 0.5, e.getZ() - this.home.getZ() - 0.5) < ARENA_R;
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (this.home == null) this.home = this.blockPosition();
        List<ServerPlayer> players = level.getPlayers(p -> p.isAlive() && !p.isSpectator() && this.inArena(p));
        if (this.tickCount % 10 == 0) {
            for (ServerPlayer p : new ArrayList<>(this.bar.getPlayers())) if (!players.contains(p)) this.bar.removePlayer(p);
            for (ServerPlayer p : players) this.bar.addPlayer(p);
        }
        this.bar.setProgress(this.getHealth() / this.getMaxHealth());
        this.lonely = players.isEmpty() ? this.lonely + 1 : 0;
        if (this.lonely > LEAVE_AFTER) { // the organ calls it again
            this.discard();
            return;
        }
        if (this.lonely > HEAL_AFTER && this.tickCount % 20 == 0) this.heal(4);
        this.time++;
        if (this.come > 0) {
            this.come--;
            this.setPos(this.getX(), this.home.getY() + HOVER + 22.0 * Math.pow((double) this.come / COME, 2), this.getZ());
            if (this.come == 0) this.play(level, 0.5f);
            this.time = 0;
            return;
        }
        List<ServerPlayer> prey = players.stream().filter(p -> !p.isCreative()).toList();
        if (this.isOpen()) {
            this.dark(level, players, prey);
            return;
        }
        this.setPos(this.home.getX() + 0.5, this.home.getY() + HOVER + 0.25 * Math.sin(this.tickCount * 0.06), this.home.getZ() + 0.5);
        this.turn(level, prey);
        for (Arm arm : arms) // a hand that is gone and neither killed nor home: it is just an arm again
            if (arm.act == Act.OFF && arm.time > 40 && (arm.hand == null || arm.hand.isRemoved())) this.regrow(arm.i);
    }

    /** It turns, its forearms sweeping; stops with all hands lifted, strikes with them, and turns the other way. */
    private void turn(ServerLevel level, List<ServerPlayer> prey) {
        int missing = Integer.bitCount(this.entityData.get(OFF) & 63), stop = this.halted ? HALT + SLAMS * SLAM_EVERY : SPIN;
        double want = this.halted ? 0 : this.way * TURN * (1 + 0.07 * missing + 0.13 * missing * Math.sin(this.time * 0.09) * Math.sin(this.time * 0.031));
        for (Arm arm : arms) if (arm.act == Act.REST) this.bit(UP, arm.i, this.halted);
        this.speed += Mth.clamp(want - this.speed, -0.06, 0.06);
        this.setYRot(Mth.wrapDegrees(this.getYRot() + (float) this.speed));
        this.yBodyRot = this.getYRot();
        if (!prey.isEmpty()) { // whatever its body does, the eye is on somebody
            Vec3 to = prey.get(this.tickCount / 160 % prey.size()).position().subtract(this.position());
            this.yHeadRot = Mth.approachDegrees(this.yHeadRot, (float) (Mth.atan2(to.z, to.x) * Mth.RAD_TO_DEG) - 90, 8);
        }
        if (!this.halted) {
            if (this.time % 24 == 0 && Math.abs(this.speed) > 0.5) level.playSound(null, this.blockPosition(), SoundEvents.BREEZE_WHIRL, SoundSource.HOSTILE, 3, 0.5f);
            for (Arm arm : arms) if (arm.act == Act.REST && arm.raised < 0.35) this.sweep(level, arm, prey);
        } else if (this.time > HALT && (this.time - HALT) % SLAM_EVERY == 1 && !prey.isEmpty()) {
            this.slam(level, prey.get(this.random.nextInt(prey.size())));
        }
        if (this.time < stop) return;
        this.time = 0;
        this.halted = !this.halted;
        if (!this.halted) this.way = -this.way;
        this.play(level, 1);
    }

    /** The next note of its song. */
    private void play(ServerLevel level, float pitch) {
        level.playSound(null, this.blockPosition(), Content.ORGAN_PIPE_SOUND.get(), SoundSource.HOSTILE, 5, pitch * OrganPipeBlock.sung(this.note++));
    }

    /** Whoever a forearm runs into: struck and carried a little along, never outwards. Who jumps lets it pass. */
    private void sweep(ServerLevel level, Arm arm, List<ServerPlayer> prey) {
        double angle = Math.atan2(arm.tip.z, arm.tip.x);
        for (ServerPlayer p : prey) {
            Vec3 d = p.position().subtract(this.position());
            double r = d.horizontalDistance(), along = d.x * Math.cos(angle) + d.z * Math.sin(angle), beside = d.z * Math.cos(angle) - d.x * Math.sin(angle);
            if (r < SWEEP_FROM || r > SWEEP_TO || along < 0 || Math.abs(beside) > SWEEP_WIDE || p.getY() > this.home.getY() + SWEEP_HIGH || p.getY() < this.home.getY() - 1) continue;
            if (!p.hurtServer(level, this.damageSources().mobAttack(this), SWEEP_DAMAGE)) continue;
            double push = Math.signum(this.speed) * 0.4;
            EuropaMob.drag(p, new Vec3(-Math.sin(angle) * push - 0.12 * Math.cos(angle), 0.25, Math.cos(angle) * push - 0.12 * Math.sin(angle)));
        }
    }

    /** Sends the arm that lies best over somebody. */
    private void slam(ServerLevel level, ServerPlayer p) {
        Vec3 to = p.position().subtract(this.position());
        Arm best = null;
        double least = Math.toRadians(95);
        for (Arm arm : arms) {
            if (arm.act != Act.REST) continue;
            double off = Math.abs(Mth.wrapDegrees(Math.toDegrees(Math.atan2(to.z, to.x) - Math.atan2(arm.tip.z, arm.tip.x)))) * Mth.DEG_TO_RAD;
            if (off < least) {
                least = off;
                best = arm;
            }
        }
        if (best == null) return;
        best.prey = p;
        this.set(best, Act.LIFT);
        level.playSound(null, BlockPos.containing(this.position().add(best.tip)), SoundEvents.WARDEN_TENDRIL_CLICKS, SoundSource.HOSTILE, 4, 0.5f);
    }

    private void set(Arm arm, Act act) {
        arm.act = act;
        arm.time = 0;
        if (act != Act.LIFT) arm.prey = null;
        this.bit(OFF, arm.i, act == Act.OFF || act == Act.LOST);
        this.bit(UP, arm.i, act != Act.REST || this.halted);
    }

    /** One tick of an arm: chooses where its hand goes and how fast. */
    private void reach(Arm arm) {
        if (!(this.level() instanceof ServerLevel level) || this.home == null) return;
        arm.time++;
        if (arm.prey != null && (!arm.prey.isAlive() || !this.inArena(arm.prey) || arm.prey.isCreative() || arm.prey.isSpectator())) this.set(arm, Act.REST);
        double floor = this.home.getY() - this.getY(), move = 1.1, a = OrganistArm.azimuth(arm.i);
        switch (arm.act) {
            case REST, OFF, LOST -> { // raised: over the ground, the fingers playing; else on it
                double out = this.come > 0 ? 6 : arm.raised > 0.5 ? 13.5 : SWEEP, up = this.come > 0 ? 2 : this.halted ? 2.6 + 0.8 * Math.sin(this.tickCount * 0.21 + arm.i * 1.9) : 0.5;
                arm.goal = VentKraken.toWorld(out * Math.sin(a), floor + up, -out * Math.cos(a), this.yBodyRot);
            }
            case LIFT -> { // over its prey, then down on where they are at the end of it
                Vec3 prey = arm.prey == null ? arm.tip : arm.prey.position().subtract(this.position());
                double far = Math.max(4, Math.min(prey.horizontalDistance(), 17));
                Vec3 at = prey.multiply(1, 0, 1).lengthSqr() < 1e-3 ? new Vec3(far, 0, 0) : prey.multiply(1, 0, 1).normalize().scale(far);
                arm.goal = at.scale(0.92).add(0, floor + 8.5, 0);
                if (arm.time >= LIFT) {
                    this.set(arm, Act.STRIKE);
                    arm.goal = at.add(0, floor + 0.5, 0);
                }
            }
            case STRIKE -> {
                move = 1.7;
                if (arm.tip.distanceTo(arm.goal) < 0.5 || arm.time > STRIKE) {
                    this.impact(level, arm);
                    this.set(arm, Act.LIE);
                }
            }
            case LIE -> {
                move = 0;
                if (arm.time > LIE) this.set(arm, Act.REST);
            }
        }
        Vec3 way = arm.goal.subtract(arm.tip);
        arm.tip = arm.tip.add(way.length() > move ? way.normalize().scale(move) : way);
        this.entityData.set(TIPS.get(arm.i), arm.tip.toVector3f());
    }

    /** A hand comes down flat. */
    private void impact(ServerLevel level, Arm arm) {
        Vec3 at = this.position().add(arm.tip);
        level.playSound(null, BlockPos.containing(at), SoundEvents.WARDEN_ATTACK_IMPACT, SoundSource.HOSTILE, 4, 0.6f);
        level.sendParticles(ParticleTypes.SQUID_INK, at.x, at.y, at.z, 24, SLAM_R / 2, 0.1, SLAM_R / 2, 0.05);
        for (ServerPlayer p : level.getPlayers(p -> !p.isCreative() && !p.isSpectator() && EuropaMob.middle(p).distanceTo(at) < SLAM_R + 0.6)) p.hurtServer(level, this.damageSources().mobAttack(this), SLAM_DAMAGE);
    }

    // --- in the dark ---

    /** No arms left: gone, somewhere else, breath in, scream, spent. */
    private void dark(ServerLevel level, List<ServerPlayer> players, List<ServerPlayer> prey) {
        if (this.tickCount % 40 == 0) for (ServerPlayer p : players) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 110, 0, false, false), this);
        int t = this.time % (GONE + WATCH + INHALE + SCREAM + SPENT);
        ServerPlayer near = prey.stream().min((a, b) -> Double.compare(a.distanceToSqr(this), b.distanceToSqr(this))).orElse(null);
        if (near != null && t >= GONE && t < GONE + WATCH + INHALE) {
            Vec3 to = near.position().subtract(this.position());
            this.setYRot(Mth.approachDegrees(this.getYRot(), (float) (Mth.atan2(to.z, to.x) * Mth.RAD_TO_DEG) - 90, 5));
            this.yBodyRot = this.yHeadRot = this.getYRot();
        }
        if (t == 1) {
            this.struck = 0;
            this.entityData.set(MOOD, OPEN);
            level.sendParticles(ParticleTypes.SQUID_INK, this.getX(), this.getY() + 5, this.getZ(), 80, 0.8, 3, 0.8, 0.05);
            this.setInvisible(true);
        } else if (t == GONE) {
            this.stand(prey);
            this.setInvisible(false);
            this.entityData.set(MOOD, OPEN);
            this.play(level, 1);
        } else if (t == GONE + WATCH) {
            this.entityData.set(MOOD, DRAWING);
            level.playSound(null, this.blockPosition(), SoundEvents.WARDEN_SONIC_CHARGE, SoundSource.HOSTILE, 5, 0.6f);
        } else if (t == GONE + WATCH + INHALE) {
            this.entityData.set(MOOD, SCREAMING);
            this.scream(level, prey);
        } else if (t == GONE + WATCH + INHALE + SCREAM) {
            this.entityData.set(MOOD, OPEN);
        }
        if (this.entityData.get(MOOD) != DRAWING) return;
        for (ServerPlayer p : prey) {
            Vec3 to = this.position().subtract(p.position()).multiply(1, 0, 1);
            if (to.length() > 2) EuropaMob.drag(p, p.getDeltaMovement().multiply(0.92, 1, 0.92).add(to.normalize().scale(0.05)));
        }
        if (t % 2 == 0) for (int i = 0; i < 5; i++) { // shreds of the dark stream into the robe
            double a = this.random.nextDouble() * Math.PI * 2, r = 4 + 8 * this.random.nextDouble(), x = Math.cos(a) * r, y = 1 + 5 * this.random.nextDouble(), z = Math.sin(a) * r;
            level.sendParticles(ParticleTypes.SMOKE, this.getX() + x, this.getY() + y, this.getZ() + z, 0, -x, 4 - y, -z, 0.09);
        }
    }

    /** One of six places round the skin, close to nobody. */
    private void stand(List<ServerPlayer> prey) {
        int start = this.random.nextInt(6);
        for (int k = 0; k < 6; k++) {
            double a = Math.PI / 3 * (start + k), x = this.home.getX() + 0.5 + 13 * Math.cos(a), z = this.home.getZ() + 0.5 + 11 * Math.sin(a);
            if (k < 5 && prey.stream().anyMatch(p -> p.distanceToSqr(x, p.getY(), z) < 36)) continue;
            this.snapTo(x, this.home.getY() + HOVER, z, this.getYRot(), 0);
            return;
        }
    }

    private void scream(ServerLevel level, List<ServerPlayer> prey) {
        level.playSound(null, this.blockPosition(), SoundEvents.WARDEN_SONIC_BOOM, SoundSource.HOSTILE, 5, 0.6f);
        level.playSound(null, this.blockPosition(), SoundEvents.GHAST_SCREAM, SoundSource.HOSTILE, 5, 0.5f);
        level.sendParticles(ParticleTypes.SCULK_SOUL, this.getX(), this.getY() + 4, this.getZ(), 70, 2, 2, 2, 0.12);
        for (ServerPlayer p : prey) {
            if (p.distanceTo(this) > SCREAM_R || !p.hurtServer(level, this.damageSources().mobAttack(this), SCREAM_DAMAGE)) continue;
            p.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1), this);
            Vec3 in = Vec3.atBottomCenterOf(this.home).subtract(p.position()).multiply(1, 0, 1); // towards the middle, not over the edge
            EuropaMob.drag(p, in.lengthSqr() < 1 ? new Vec3(0, 0.3, 0) : in.normalize().scale(0.5).add(0, 0.3, 0));
        }
    }

    // --- hurt ---

    @Override
    public boolean hurtPart(ServerLevel level, GanymedeMob.Part part, DamageSource source, float amount) {
        Entity attacker = source.getEntity();
        if (attacker == this || attacker == null || !this.inArena(attacker) || this.come > 0 || !this.isAlive() || this.isInvisible()) return false;
        amount = Math.min(amount, MAX_HIT);
        if (part.index == BODY) {
            if (this.isOpen()) {
                boolean hurt = super.hurtServer(level, source, amount);
                if (hurt && (this.struck += amount) >= ENOUGH) this.time = 0; // the dark takes it back
                return hurt;
            }
            level.playSound(null, part.blockPosition(), SoundEvents.WOOL_HIT, SoundSource.HOSTILE, 1.5f, 0.5f); // only cloth
            return false;
        }
        Arm arm = arms[part.index / ALONG.length];
        if (arm.act == Act.OFF || arm.act == Act.LOST) return false;
        arm.health -= amount;
        level.playSound(null, part.blockPosition(), SoundEvents.SKELETON_HURT, SoundSource.HOSTILE, 2, 0.5f);
        level.sendParticles(ParticleTypes.SQUID_INK, part.getX(), part.getY() + 0.5, part.getZ(), 6, 0.3, 0.3, 0.3, 0.05);
        if (arm.health <= 0) this.tear(level, arm);
        return true;
    }

    /** An arm comes off, and its hand starts back by itself. */
    private void tear(ServerLevel level, Arm arm) {
        Vec3 at = this.position().add(arm.tip);
        this.set(arm, Act.OFF);
        level.playSound(null, BlockPos.containing(at), SoundEvents.WARDEN_HURT, SoundSource.HOSTILE, 5, 0.5f);
        level.sendParticles(ParticleTypes.SQUID_INK, at.x, at.y + 0.5, at.z, 40, 0.8, 0.4, 0.8, 0.08);
        arm.hand = Content.ORGANIST_HAND.get().create(level, EntitySpawnReason.TRIGGERED);
        if (arm.hand == null) return;
        Vec3 in = arm.tip.multiply(1, 0, 1), from = in.length() > 15 ? in.normalize().scale(15) : in; // well inside the rim
        arm.hand.owner = this;
        arm.hand.arm = arm.i;
        arm.hand.snapTo(this.getX() + from.x, this.home.getY() + 0.1, this.getZ() + from.z, this.random.nextFloat() * 360, 0);
        level.addFreshEntity(arm.hand);
    }

    /** Its hand is back. */
    void regrow(int i) {
        arms[i].health = ARM_HEALTH;
        arms[i].hand = null;
        this.set(arms[i], Act.REST);
        this.level().playSound(null, this.blockPosition(), SoundEvents.WARDEN_AGITATED, SoundSource.HOSTILE, 4, 0.5f);
    }

    /** Its hand was killed: a tenth of its life. */
    void lose(ServerLevel level, int i, DamageSource source) {
        if (arms[i].act != Act.OFF) return;
        arms[i].hand = null;
        this.set(arms[i], Act.LOST);
        this.damageCooldownTime = 0;
        super.hurtServer(level, source, Math.min(ARM_COST, this.getHealth() - 1));
        this.damageCooldownTime = 0;
        if (this.isOpen()) this.time = 0;
    }

    /** Straight at the entity: commands and the void, never a player's hit (those meet its parts). */
    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        return source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) && super.hurtServer(level, source, amount);
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (this.level() instanceof ServerLevel level) {
            level.sendParticles(ParticleTypes.SQUID_INK, this.getX(), this.getY() + 4, this.getZ(), 250, 1.5, 4, 1.5, 0.15);
            level.sendParticles(ParticleTypes.SCULK_SOUL, this.getX(), this.getY() + 4, this.getZ(), 60, 1, 3, 1, 0.1);
            for (ServerPlayer p : this.bar.getPlayers()) p.removeEffect(MobEffects.DARKNESS);
        }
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
        int lost = 0;
        for (Arm arm : arms) if (arm.act == Act.LOST) lost |= 1 << arm.i;
        out.putInt("lost", lost);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        this.home = in.read("home", BlockPos.CODEC).orElse(null);
        int lost = in.getIntOr("lost", 0);
        for (Arm arm : arms) if ((lost >> arm.i & 1) != 0) this.set(arm, Act.LOST);
        if (this.hasCustomName()) this.bar.setName(this.getDisplayName());
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<Organist>("main", 6, test -> test.setAndContinue(SHOWN[test.animatable().entityData.get(MOOD)])));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.WARDEN_HEARTBEAT;
    }

    @Override
    public int getAmbientSoundInterval() {
        return 90;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.WARDEN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.WARDEN_DEATH;
    }

    @Override
    protected float getSoundVolume() {
        return 4;
    }

    @Override
    public float getVoicePitch() {
        return 0.5f;
    }

    /** A hand hacked off: writhes a moment, then crawls back to the organist on its fingers; whoever stands close by is clawed. One without an organist hunts. */
    public static class Hand extends DungeonMob {
        static final int WRITHE = 30;
        @Nullable Organist owner;
        int arm;
        private boolean bound;

        public Hand(EntityType<? extends Hand> type, Level level) {
            super(type, level, 5);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 10).add(Attributes.ATTACK_DAMAGE, 3).add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.STEP_HEIGHT, 1.1);
        }

        @Override
        protected void registerGoals() {
            super.registerGoals();
            this.goalSelector.addGoal(2, new net.minecraft.world.entity.ai.goal.MeleeAttackGoal(this, 1, false) {
                @Override
                public boolean canUse() {
                    return Hand.this.owner == null && !Hand.this.bound && super.canUse();
                }
            });
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            if (this.owner == null) {
                if (this.bound) this.discard(); // left over from a fight before the world was closed: the arm is whole again
                return;
            }
            this.bound = true;
            if (!this.owner.isAlive()) {
                this.kill(level);
                return;
            }
            if (this.tickCount < WRITHE) return;
            if (this.tickCount % 5 == 0) this.getNavigation().moveTo(this.owner.getX(), this.getY(), this.owner.getZ(), 1);
            if (this.tickCount % 14 == 0) level.playSound(null, this.blockPosition(), SoundEvents.SKELETON_STEP, SoundSource.HOSTILE, 1, 0.7f);
            if (this.tickCount % 20 == 0)
                for (ServerPlayer p : level.getPlayers(p -> !p.isCreative() && !p.isSpectator() && p.distanceTo(this) < 1.9)) p.hurtServer(level, this.damageSources().mobAttack(this), 3);
            if (this.position().subtract(this.owner.position()).horizontalDistance() < 2.6) {
                this.owner.regrow(this.arm);
                this.discard();
            }
        }

        @Override
        public void die(DamageSource source) {
            super.die(source);
            if (this.owner != null && this.level() instanceof ServerLevel level) this.owner.lose(level, this.arm, source);
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putBoolean("bound", this.bound);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.bound = in.getBooleanOr("bound", false);
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.SKELETON_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.SKELETON_DEATH;
        }

        @Override
        public float getVoicePitch() {
            return 0.6f;
        }
    }
}
