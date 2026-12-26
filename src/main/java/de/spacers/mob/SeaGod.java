package de.spacers.mob;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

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
import de.spacers.world.Neptune;
import de.spacers.world.NeptuneIce;
import de.spacers.world.ThroneHall;
import de.spacers.world.ThroneHallLayout;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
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
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Neptune, the god of the sea (docs/planeten/neptun-boss.md, Teil 13zz10). He sits asleep on the throne of his hall ({@link ThroneHallLayout}) until somebody plays his own breath
 * to him ({@code world/SeaSpeakerBlock}) and comes there. Weapons only scratch him; what hurts is his own trident ({@link SeaTrident}), pulled out where it stuck and thrown back.
 * From 200 of his 300 life on he stands and strikes rings of pressure out of the floor ({@link SeaRings}) and ice from the ceiling, from 100 on he stands in the middle of the
 * hall, the sea turns round him, and his team races through it ({@link SeaSteed}). He does not die: beaten he takes off his crown, sits down again and breathes on.
 * All of him looks and is placed as his hall lies: from {@link #home}, where his feet are, the hall runs south.
 */
public class SeaGod extends Monster implements GeoEntity, GanymedeMob.Parted {
    static final float HEALTH = 300, SCRATCH = 1, PIERCE = 40, DAMAGE = 8, RING = 5, STANDS = 200, STRIDES = 100;
    static final int HEAL_AFTER = 100, LEAVE_AFTER = 1200, CALLED = 24_000, AIMED = 12, TIRED = 34, FROM_HIS_SEAT = 60;
    /** Ticks into an act: lets go, strikes the floor, his hand is on whoever is close, the first of the team and from one to the next, takes off his crown, lets it go; has turned round before his throne. */
    static final int LETS_GO = 3, STRIKES = 29, SWEEPS = 11, TEAM = 14, TEAM_NEXT = 14, UNCROWNED = 26, GIVES = 66, TURNS_ROUND = 30;
    static final double SWEEP = 7.5, WALKS = 0.16, FALLS = 0.95;
    /** How far before his throne the middle of the hall is, where he stands at last. */
    public static final double MIDDLE = 31;
    /** The sea round him then: how fast it turns and draws in, blocks a tick, and how near to him it ends. */
    static final double TURNS = 0.07, DRAWS = 0.055, EYE = 3;

    /** What he does and how long. */
    public enum Act {
        SLEEP("sleep", 0), WAKE("wake", 80), REST("misc.idle", TIRED), AIM("aim", 44), THROW("throw", 24), QUAKE("quake", 60), CALL("call", 60), SWAT("swat", 28), STRUCK("struck", 48),
        YIELD("yield", 120), HOME("misc.idle", 0);

        final RawAnimation shown;
        final int ticks;

        Act(String name, int ticks) {
            this.shown = RawAnimation.begin().thenLoop(name);
            this.ticks = ticks;
        }
    }

    private static final Act[] ACTS = Act.values();
    private static final RawAnimation SIT = RawAnimation.begin().thenLoop("sit"), STAND = RawAnimation.begin().thenLoop("stand"), WALK = RawAnimation.begin().thenLoop("walk"), FLOW = RawAnimation.begin().thenLoop("flow");
    private static final EntityDataAccessor<Byte> ACT = SynchedEntityData.defineId(SeaGod.class, EntityDataSerializers.BYTE);
    /** He stands; he has his trident; he wears his crown. */
    private static final EntityDataAccessor<Boolean> UP = SynchedEntityData.defineId(SeaGod.class, EntityDataSerializers.BOOLEAN), ARMED = SynchedEntityData.defineId(SeaGod.class, EntityDataSerializers.BOOLEAN),
            CROWNED = SynchedEntityData.defineId(SeaGod.class, EntityDataSerializers.BOOLEAN);
    /** Where he will throw. */
    private static final EntityDataAccessor<Vector3fc> AIM = SynchedEntityData.defineId(SeaGod.class, EntityDataSerializers.VECTOR3);
    /** When the last blow into the floor was (game time), and which rings came of it. */
    private static final EntityDataAccessor<Long> BLOW = SynchedEntityData.defineId(SeaGod.class, EntityDataSerializers.LONG);
    private static final EntityDataAccessor<Integer> RINGS = SynchedEntityData.defineId(SeaGod.class, EntityDataSerializers.INT);
    /** Legs, trunk, head, sitting and standing: middle in blocks (x to his left, y up, z behind him), width, height. */
    private static final double[][] SITS = {{0, 3, 2, 6.4, 6}, {0, 9.4, 4.8, 6.6, 7.4}, {0, 15.2, 4.2, 4.4, 5.6}}, STOOD = {{0, 5.2, 0, 6, 10.4}, {0, 14.2, 0, 7, 8.4}, {0, 20.6, 0, 4.4, 6}};
    /** When somebody last played his breath to him: he wakes for whoever comes within {@link #CALLED} ticks. Lost with the server; then one plays it again. */
    private static final Map<ServerLevel, Long> CALLS = new WeakHashMap<>();

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bar = new ServerBossEvent(UUID.randomUUID(), this.getDisplayName(), BossEvent.BossBarColor.BLUE, BossEvent.BossBarOverlay.NOTCHED_6);
    private final GanymedeMob.Part[] parts = new GanymedeMob.Part[SITS.length];
    private @Nullable BlockPos home;
    private @Nullable SeaTrident trident;
    private boolean again;
    private int clock, lonely, attacks, crumbles;
    /** The blocks of his pillars he broke; they freeze again once he sleeps. */
    private final List<BlockPos> broken = new ArrayList<>();

    public SeaGod(EntityType<? extends SeaGod> type, Level level) {
        super(type, level);
        this.xpReward = 400;
        this.noPhysics = true;
        for (int i = 0; i < this.parts.length; i++) this.parts[i] = new GanymedeMob.Part(this, i);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, HEALTH).add(Attributes.ATTACK_DAMAGE, DAMAGE).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.FOLLOW_RANGE, 64);
    }

    // --- asleep in his hall ---

    private static final BlockPos THRONE = new BlockPos(NeptuneIce.HALL_X, ThroneHallLayout.LEVEL + ThroneHallLayout.FEET_Y, NeptuneIce.HALL_Z + ThroneHallLayout.FEET_Z);

    /** Every two seconds on Neptune: whoever comes near his hall finds him there. */
    static void sits(ServerLevel level) {
        if (level.getPlayers(p -> p.blockPosition().closerThan(THRONE, 160)).isEmpty() || !level.isPositionEntityTicking(THRONE) || !level.areEntitiesLoaded(ChunkPos.containing(THRONE).pack())
                || !level.getEntitiesOfClass(SeaGod.class, new AABB(THRONE).inflate(80)).isEmpty()) return;
        SeaGod god = Content.SEA_GOD.get().create(level, EntitySpawnReason.TRIGGERED);
        if (god == null) return;
        god.home = THRONE;
        god.snapTo(THRONE.getX() + 0.5, THRONE.getY(), THRONE.getZ() + 0.5, 0, 0);
        level.addFreshEntity(god);
    }

    /** Somebody plays his breath to him. Returns which way his throne lies from {@code from}. */
    public static Vec3 call(ServerLevel level, BlockPos from) {
        CALLS.put(level, level.getGameTime());
        return Vec3.atCenterOf(THRONE).subtract(Vec3.atCenterOf(from));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ACT, (byte) 0).define(UP, false).define(ARMED, true).define(CROWNED, true).define(AIM, new Vector3f()).define(BLOW, -10_000L).define(RINGS, 0);
    }

    public Act act() {
        return ACTS[this.entityData.get(ACT)];
    }

    void set(Act act) {
        this.entityData.set(ACT, (byte) act.ordinal());
        this.clock = 0;
    }

    public boolean stands() {
        return this.entityData.get(UP);
    }

    public boolean isArmed() {
        return this.entityData.get(ARMED);
    }

    public boolean isCrowned() {
        return this.entityData.get(CROWNED);
    }

    /** Suffix of his texture: dark asleep; while he moves light runs out along his veins. */
    public String light() {
        return switch (this.act()) {
            case SLEEP -> "_dim";
            case REST, HOME -> "";
            default -> "_run" + this.tickCount / 3 % 4;
        };
    }

    /** Ticks since his last blow into the floor. */
    public double rung(float part) {
        return this.level().getGameTime() - this.entityData.get(BLOW) + part;
    }

    /** Which rings came of it ({@link SeaRings}). */
    public int rings() {
        return this.entityData.get(RINGS);
    }

    // --- shape ---

    private void placeParts() {
        for (int i = 0; i < this.parts.length; i++) {
            double[] b = (this.stands() ? STOOD : SITS)[i];
            this.parts[i].place(this.position().add(VentKraken.toWorld(b[0], b[1] - b[4] / 2, b[2], this.yBodyRot)), b[3], b[4]);
        }
    }

    private Vec3 trunk() {
        return EuropaMob.middle(this.parts[1]);
    }

    /** Where he holds his trident. */
    Vec3 grip() {
        return this.position().add(VentKraken.toWorld(-5, this.stands() ? 13 : 8.5, -2, this.yBodyRot));
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.isAlive()) return;
        this.clock++;
        this.placeParts();
        if (this.level().isClientSide()) this.shimmer();
    }

    /** Client: the light on his throw's way, the sea turning round him. */
    private void shimmer() {
        Level level = this.level();
        if (this.act() == Act.AIM) {
            Vec3 from = this.parts[2].position(), way = new Vec3(this.entityData.get(AIM)).subtract(from).normalize();
            double far = level.clip(new ClipContext(from, from.add(way.scale(90)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this)).getLocation().distanceTo(from);
            for (int i = 0; i < 26; i++) {
                Vec3 p = from.add(way.scale(3 + (far - 3) * this.random.nextDouble()));
                level.addAlwaysVisibleParticle(this.clock % 2 == 0 ? ParticleTypes.GLOW : ParticleTypes.END_ROD, true, p.x, p.y, p.z, 0, 0, 0);
            }
        }
        if (!this.whirls()) return;
        for (int i = 0; i < 8; i++) {
            double a = 2 * Math.PI * this.random.nextDouble(), r = EYE + 17 * this.random.nextDouble();
            Vec3 p = this.position().add(r * Math.cos(a), 24 * this.random.nextDouble(), r * Math.sin(a)), v = this.stream(p).scale(2.5);
            level.addAlwaysVisibleParticle(ParticleTypes.END_ROD, true, p.x, p.y, p.z, v.x, v.y, v.z);
        }
    }

    // --- the sea round him ---

    private boolean whirls() {
        return this.stands() && this.getHealth() <= STRIDES && this.act() != Act.HOME && this.act() != Act.YIELD && this.isAlive();
    }

    private Vec3 stream(Vec3 at) {
        Vec3 d = at.subtract(this.position()).multiply(1, 0, 1);
        double r = d.length();
        if (r < EYE || r > 45 || Math.abs(at.y - this.getY() - 14) > 24) return Vec3.ZERO;
        d = d.scale(1 / r);
        return new Vec3(-d.z * TURNS - d.x * DRAWS, 0, d.x * TURNS - d.z * DRAWS);
    }

    /** How the sea carries {@code e} along, blocks a tick: round the god and towards him while he stands in the middle of his hall. */
    public static Vec3 current(Entity e) {
        Vec3 sum = Vec3.ZERO;
        for (SeaGod god : e.level().getEntitiesOfClass(SeaGod.class, e.getBoundingBox().inflate(45))) if (god.whirls()) sum = sum.add(god.stream(e.position()));
        return sum;
    }

    /** Awake and near: the hippocamps know their old master. */
    static @Nullable SeaGod master(Entity e) {
        for (SeaGod god : e.level().getEntitiesOfClass(SeaGod.class, e.getBoundingBox().inflate(48))) if (god.act() != Act.SLEEP && god.act() != Act.HOME) return god;
        return null;
    }

    // --- fight ---

    static boolean prey(LivingEntity e) {
        return NeptuneMob.prey(e) && !(e instanceof SeaGod);
    }

    private Vec3 feet() {
        return Vec3.atBottomCenterOf(this.home == null ? this.blockPosition() : this.home);
    }

    /** From his feet before the throne: x east, y up, z south. */
    boolean inArena(Entity e) {
        Vec3 d = e.position().subtract(this.feet());
        return Math.abs(d.x) < 24 && d.y > -5 && d.y < 38 && d.z > -16 && d.z < 64;
    }

    private List<LivingEntity> victims(ServerLevel level) {
        List<LivingEntity> prey = new ArrayList<>(level.getPlayers(p -> prey(p) && this.inArena(p)));
        if (this.getTarget() != null && !(this.getTarget() instanceof ServerPlayer) && this.getTarget().isAlive()) prey.add(this.getTarget());
        return prey;
    }

    private int phase() {
        return this.getHealth() > STANDS ? 1 : this.getHealth() > STRIDES ? 2 : 3;
    }

    void tell(Component text) {
        for (ServerPlayer p : this.bar.getPlayers()) p.sendOverlayMessage(text);
    }

    private void sound(ServerLevel level, SoundEvent sound, float loud, float pitch) {
        level.playSound(null, BlockPos.containing(this.trunk()), sound, SoundSource.HOSTILE, loud, pitch);
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (this.home == null) this.home = this.blockPosition(); // summoned by command
        List<LivingEntity> prey = this.victims(level);
        if (this.act() == Act.SLEEP) {
            this.sleep(level, prey);
            return;
        }
        List<ServerPlayer> players = level.getPlayers(p -> p.isAlive() && !p.isSpectator() && this.inArena(p));
        if (this.tickCount % 10 == 0) {
            for (ServerPlayer p : new ArrayList<>(this.bar.getPlayers())) if (!players.contains(p)) this.bar.removePlayer(p);
            if (this.act() != Act.HOME) for (ServerPlayer p : players) this.bar.addPlayer(p);
        }
        this.bar.setProgress(this.getHealth() / this.getMaxHealth());
        this.entityData.set(ARMED, this.trident == null || this.trident.isRemoved());
        this.lonely = players.isEmpty() && prey.isEmpty() ? this.lonely + 1 : 0;
        if (this.lonely > HEAL_AFTER && this.tickCount % 20 == 0) this.heal(4);
        if (this.lonely > LEAVE_AFTER && this.act() != Act.HOME) this.set(Act.HOME);
        LivingEntity near = prey.stream().min((a, b) -> Double.compare(a.distanceToSqr(this), b.distanceToSqr(this))).orElse(null);
        this.look(near);
        this.rings(level, prey);
        if (this.crumbles > 0 && --this.crumbles % 11 == 0 && !prey.isEmpty()) this.icefall(level, prey.get(this.random.nextInt(prey.size())));
        switch (this.act()) {
            case WAKE -> {
                if (this.clock % 9 == 1) this.lights(level, this.clock / 9, ThroneHall.BRIGHT);
                if (this.clock == 56) this.sound(level, SoundEvents.WARDEN_ROAR, 6, 0.5f);
            }
            case REST -> this.rest(level, near);
            case AIM -> {
                if (near == null) this.set(Act.REST);
                else if (this.clock <= Act.AIM.ticks - AIMED) this.entityData.set(AIM, EuropaMob.middle(near).add(near.getKnownMovement().scale(4)).toVector3f());
            }
            case THROW -> {
                if (this.clock == LETS_GO) this.hurl(level);
            }
            case QUAKE -> {
                if (this.clock == STRIKES) this.strike(level);
            }
            case CALL -> {
                int n = this.clock - TEAM;
                if (near != null && n >= 0 && n % TEAM_NEXT == 0) this.team(level, prey.get(this.random.nextInt(prey.size())), n / TEAM_NEXT);
            }
            case SWAT -> {
                if (this.clock == SWEEPS) {
                    this.sound(level, SoundEvents.PLAYER_ATTACK_SWEEP, 4, 0.4f);
                    for (LivingEntity e : prey) if (this.close(e)) this.blow(level, e, e.position().subtract(this.trunk()).multiply(1, 0.2, 1), 1.3);
                }
            }
            case YIELD -> this.yields(level);
            case HOME -> {
                if (!this.stride(level, this.feet().z)) return;
                if (this.clock == TURNS_ROUND) this.entityData.set(UP, false);
                if (this.clock > TURNS_ROUND + 45) this.fallAsleep(level);
            }
            default -> {}
        }
        if (this.act().ticks > 0 && this.clock >= this.act().ticks && this.act() != Act.REST) this.set(switch (this.act()) {
            case AIM -> Act.THROW;
            case YIELD -> Act.HOME;
            default -> Act.REST;
        });
    }

    /** Only his breath, until somebody he was told of comes into the hall. */
    private void sleep(ServerLevel level, List<LivingEntity> prey) {
        if (this.tickCount % 200 == 0) this.sound(level, SoundEvents.CONDUIT_AMBIENT, 4, 0.5f);
        if (this.tickCount % 20 != 0 || prey.isEmpty() || level.getDifficulty() == Difficulty.PEACEFUL) return;
        Long called = CALLS.get(level);
        boolean hall = level.dimension() == Neptune.DIMENSION && this.home.equals(THRONE); // summoned anywhere else he wakes for whoever is there
        if (!hall || called != null && level.getGameTime() - called < CALLED) this.wake(level);
    }

    void wake(ServerLevel level) {
        CALLS.remove(level);
        this.entityData.set(CROWNED, true);
        this.setHealth(HEALTH);
        this.lonely = this.attacks = 0;
        this.set(Act.WAKE);
        this.sound(level, Content.SEA_BREATH_SOUND.get(), 8, 0.7f);
    }

    /** He sits as he always sat, his hall is dark, and what he broke freezes again. */
    private void fallAsleep(ServerLevel level) {
        CALLS.remove(level); // whoever called him while he fought has to call again
        this.set(Act.SLEEP);
        this.setTarget(null);
        this.setHealth(HEALTH);
        this.bar.removeAllPlayers();
        this.snapTo(this.feet().x, this.feet().y, this.feet().z, 0, 0);
        for (int i = 0; i < ThroneHallLayout.LIGHTS; i++) this.lights(level, i, ThroneHall.DIM);
        BlockPos hall = this.hall();
        for (BlockPos p : this.broken) if (level.getBlockState(p).isAir()) level.setBlockAndUpdate(p, ThroneHall.state(ThroneHallLayout.pillar(p.getX() - hall.getX(), p.getY() - hall.getY(), p.getZ() - hall.getZ())));
        this.broken.clear();
    }

    /** The middle of his hall's floor, from where {@link ThroneHallLayout} counts. */
    private BlockPos hall() {
        return this.home.offset(0, -ThroneHallLayout.FEET_Y, -ThroneHallLayout.FEET_Z);
    }

    private void lights(ServerLevel level, int row, int bright) {
        if (row >= ThroneHallLayout.LIGHTS) return;
        for (int[] at : ThroneHallLayout.LAMPS) {
            BlockPos p = this.hall().offset(at[0], at[1], ThroneHallLayout.lightZ(row));
            if (level.getBlockState(p).is(Blocks.LIGHT)) level.setBlock(p, ThroneHall.light(bright), Block.UPDATE_ALL);
        }
    }

    private void look(@Nullable LivingEntity near) {
        Act act = this.act();
        float body = 0;
        if (act == Act.HOME) body = Math.abs(this.getZ() - this.feet().z) > 0.1 ? 180 : 0;
        else if (near != null && this.stands()) {
            Vec3 d = near.position().subtract(this.position());
            body = d.horizontalDistance() < 1 ? this.getYRot() : (float) (Mth.atan2(d.z, d.x) * Mth.RAD_TO_DEG) - 90;
        }
        if (act != Act.THROW && act != Act.SWAT) this.setYRot(Mth.approachDegrees(this.getYRot(), body, act == Act.HOME ? 6 : 2.5f));
        this.yBodyRot = this.getYRot();
        if (near == null || act == Act.HOME) {
            this.yHeadRot = Mth.approachDegrees(this.yHeadRot, this.yBodyRot, 5);
            this.setXRot(0);
            return;
        }
        Vec3 d = near.getEyePosition().subtract(this.parts[2].position());
        this.yHeadRot = Mth.approachDegrees(this.yHeadRot, (float) (Mth.atan2(d.z, d.x) * Mth.RAD_TO_DEG) - 90, 7);
        this.setXRot(Mth.approachDegrees(this.getXRot(), (float) (-Mth.atan2(d.y, d.horizontalDistance()) * Mth.RAD_TO_DEG), 5));
    }

    /** Along the middle line of his hall. Returns whether he is there. */
    private boolean stride(ServerLevel level, double z) {
        double d = z - this.getZ();
        if (Math.abs(d) < 0.01) return true;
        this.setPos(this.getX(), this.getY(), this.getZ() + Mth.clamp(d, -WALKS, WALKS));
        this.clock = Math.min(this.clock, 0);
        if (this.tickCount % 24 == 0) {
            level.playSound(null, this.blockPosition(), SoundEvents.WARDEN_STEP, SoundSource.HOSTILE, 6, 0.4f);
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.HOT_ICE.get().defaultBlockState()), this.getX(), this.getY() + 0.2, this.getZ(), 40, 2, 0.1, 2, 0.1);
        }
        return false;
    }

    private boolean close(LivingEntity e) {
        Vec3 d = e.position().subtract(this.trunk());
        return d.horizontalDistance() < SWEEP && e.getY() < this.parts[2].getY() + 6;
    }

    private void rest(ServerLevel level, @Nullable LivingEntity near) {
        int phase = this.phase();
        if (phase > 1 && !this.stands()) { // the shaker of the earth stands up
            this.entityData.set(UP, true);
            this.sound(level, SoundEvents.WARDEN_ROAR, 7, 0.4f);
            this.crumbles = 40;
            this.clock = TIRED - FROM_HIS_SEAT;
            this.attacks = 1;
            return;
        }
        if (phase == 3 && this.rung(0) > SeaRings.lasts() && !this.stride(level, this.feet().z + MIDDLE)) return;
        if (near == null || this.clock < (phase == 3 ? TIRED * 2 / 3 : TIRED)) return;
        if (this.close(near) && this.clock < 3 * TIRED) {
            this.set(Act.SWAT);
            this.clock = 0;
            return;
        }
        // while his trident is out there he calls his team, or waits
        int next = this.attacks % phase;
        Act attack = next == 0 ? Act.AIM : phase == 3 && next == 1 ? Act.CALL : Act.QUAKE;
        if (attack != Act.CALL && !this.isArmed() || attack == Act.AIM && this.rung(0) < SeaRings.COUNT * SeaRings.NEXT) return; // nor does he throw before the last ring is on its way
        if (attack == Act.AIM) {
            this.again = phase == 3 && !this.again; // the first of two throws comes back at once
            this.sound(level, SoundEvents.TRIDENT_RIPTIDE_3.value(), 4, 0.5f);
        }
        if (attack != Act.AIM || !this.again) this.attacks++;
        this.set(attack);
    }

    private void hurl(ServerLevel level) {
        Vec3 from = this.position().add(VentKraken.toWorld(-3, this.stands() ? 17 : 12.5, -3, this.yBodyRot));
        this.trident = SeaTrident.hurl(level, this, from, new Vec3(this.entityData.get(AIM)), this.again);
        this.sound(level, SoundEvents.TRIDENT_THROW.value(), 7, 0.4f);
    }

    /** A hit without Vanilla's knockback, and off they go. */
    void blow(ServerLevel level, LivingEntity e, Vec3 way, double throwing) {
        if (e.hurtServer(level, this.damageSources().mobAttack(this), DAMAGE)) EuropaMob.drag(e, way.normalize().scale(throwing));
    }

    private void strike(ServerLevel level) {
        this.entityData.set(RINGS, this.random.nextInt());
        this.entityData.set(BLOW, level.getGameTime());
        this.struckBy.clear();
        this.crumbles = 70;
        this.sound(level, SoundEvents.GENERIC_EXPLODE.value(), 8, 0.4f);
        this.sound(level, SoundEvents.CONDUIT_ACTIVATE, 8, 0.5f);
        Vec3 butt = this.grip();
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.HEAVY_ICE.get().defaultBlockState()), true, true, butt.x, this.getY() + 0.3, butt.z, 200, 2, 0.4, 2, 0.4);
    }

    /** Which rings have struck whom: ring i of the last blow as bit i. */
    private final Map<Entity, Integer> struckBy = new WeakHashMap<>();

    /** The rings run away from him along the hall, on both sides of him, and strike whoever is not in their gap. */
    private void rings(ServerLevel level, List<LivingEntity> prey) {
        double age = this.rung(0);
        if (age > SeaRings.lasts()) return;
        for (int i = 0; i < SeaRings.COUNT; i++) {
            double at = SeaRings.at(i, age);
            if (at == 0) this.sound(level, SoundEvents.WARDEN_SONIC_BOOM, 6, 0.5f);
            if (at <= 0 || at > SeaRings.FAR) continue;
            for (LivingEntity e : prey) {
                Vec3 d = EuropaMob.middle(e).subtract(this.position());
                if (Math.abs(Math.abs(d.z) - at) > SeaRings.SPEED + 0.3 || (this.struckBy.getOrDefault(e, 0) >> i & 1) != 0 || !SeaRings.strikes(this.rings(), i, d.x, d.y)) continue;
                this.struckBy.merge(e, 1 << i, (a, b) -> a | b);
                if (e.hurtServer(level, this.damageSources().sonicBoom(this), RING)) EuropaMob.drag(e, new Vec3(0, 0, 0.8 * Math.signum(d.z)));
            }
        }
    }

    /** A lump of ice breaks from the ceiling over somebody. */
    private void icefall(ServerLevel level, LivingEntity e) {
        BlockPos.MutableBlockPos top = BlockPos.containing(e.getX() + 5 * this.random.nextGaussian(), e.getY() + 3, e.getZ() + 5 * this.random.nextGaussian()).mutable();
        while (top.getY() < this.home.getY() + ThroneHallLayout.HIGH && level.getBlockState(top.above()).isAir()) top.move(0, 1, 0);
        level.playSound(null, top, SoundEvents.GLASS_BREAK, SoundSource.HOSTILE, 4, 0.4f);
        for (BlockPos p : BlockPos.betweenClosed(top.offset(-1, -3, -1), top.offset(1, 0, 1))) {
            int out = Math.abs(p.getX() - top.getX()) + Math.abs(p.getZ() - top.getZ()), down = top.getY() - p.getY();
            if (out + down < 4 && out + down / 2 < 3) this.falls(level, p.immutable());
        }
    }

    private void falls(ServerLevel level, BlockPos p) {
        if (!level.getBlockState(p).isAir()) return;
        FallingBlockEntity ice = FallingBlockEntity.fall(level, p, Content.HOT_ICE.get().defaultBlockState());
        ice.setDeltaMovement(0, -FALLS, 0); // nothing sinks in the sea: it is torn down
        ice.setHurtsEntities(1.5f, (int) RING);
        ice.disableDrop();
        ice.dropItem = false;
    }

    /** The team races through the hall, along whoever it is after: from the end of the hall that is further from them, every other one from the other. */
    private void team(ServerLevel level, LivingEntity e, int i) {
        Vec3 at = EuropaMob.middle(e).add(0, -1, 0), feet = this.feet();
        double south = feet.z + 60, north = feet.z - 4, side = (at.z - north > south - at.z) == (i % 2 == 0) ? north : south;
        SeaSteed.send(level, this, new Vec3(Mth.lerp(0.5, feet.x, at.x), Math.max(feet.y + 2, at.y), side), at);
    }

    /** A pillar somebody struck breaks: a piece of it comes down. {@code at} is a block of it. */
    public void shatter(ServerLevel level, BlockPos at) {
        BlockPos hall = this.hall(), d = at.subtract(hall);
        int c = ThroneHallLayout.column(d.getX(), d.getZ());
        if (c < 0) return;
        int low = d.getY() < 18 ? d.getY() + 2 : d.getY() - 8;
        double x = c % 2 == 0 ? -ThroneHallLayout.ROW : ThroneHallLayout.ROW;
        for (BlockPos p : BlockPos.betweenClosed(BlockPos.containing(hall.getX() + x - 6, hall.getY() + Math.max(0, low), at.getZ() - 8), BlockPos.containing(hall.getX() + x + 6, hall.getY() + low + 6, at.getZ() + 8))) {
            ThroneHallLayout.Kind k = ThroneHallLayout.column(p.getX() - hall.getX(), p.getZ() - hall.getZ()) == c ? ThroneHallLayout.pillar(p.getX() - hall.getX(), p.getY() - hall.getY(), p.getZ() - hall.getZ()) : ThroneHallLayout.Kind.NONE;
            if (k == ThroneHallLayout.Kind.NONE || !level.getBlockState(p).is(ThroneHall.state(k).getBlock())) continue;
            BlockPos block = p.immutable();
            level.setBlock(block, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
            this.broken.add(block);
            if (this.random.nextInt(9) == 0) this.falls(level, block);
            else if (this.random.nextInt(3) == 0) level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, ThroneHall.state(k)), true, true, p.getX() + 0.5, p.getY() + 0.5, p.getZ() + 0.5, 8, 0.4, 0.4, 0.4, 0.2);
        }
        level.playSound(null, at, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.HOSTILE, 5, 0.7f);
    }

    // --- hurt ---

    /** Whether his own trident, thrown back, goes into him between two places; then it hurts him as nothing else does. */
    boolean pierced(ServerLevel level, SeaTrident trident, Vec3 from, Vec3 to) {
        Entity by = trident.thrower();
        for (GanymedeMob.Part part : this.parts) {
            AABB box = part.getBoundingBox().inflate(0.8);
            if (!box.contains(from) && box.clip(from, to).isEmpty()) continue;
            trident.discard();
            Vec3 in = EuropaMob.middle(part);
            level.sendParticles(ParticleTypes.END_ROD, true, true, in.x, in.y, in.z, 90, 1.5, 1.5, 1.5, 0.35);
            this.sound(level, SoundEvents.TRIDENT_THUNDER.value(), 6, 0.7f);
            if (this.act() == Act.SLEEP || this.act() == Act.YIELD || this.act() == Act.HOME) return true;
            this.sound(level, SoundEvents.WARDEN_HURT, 7, 0.4f);
            if (this.wound(level, this.damageSources().trident(trident, by), PIERCE)) this.set(Act.STRUCK);
            return true;
        }
        return false;
    }

    /** Returns whether he fights on. */
    private boolean wound(ServerLevel level, DamageSource source, float amount) {
        if (amount > SCRATCH) this.setInvulnerableTime(0);
        if (amount < this.getHealth()) {
            super.hurtServer(level, source, amount);
            return true;
        }
        this.setHealth(1);
        this.crumbles = 0;
        this.entityData.set(BLOW, -10_000L); // no ring runs on
        if (this.trident != null) this.trident.discard();
        this.set(Act.YIELD);
        this.sound(level, Content.SEA_BREATH_SOUND.get(), 8, 0.9f);
        for (ServerPlayer p : level.getPlayers(p -> !p.isSpectator() && this.inArena(p))) CriteriaTriggers.PLAYER_KILLED_ENTITY.trigger(p, this, source);
        this.last = source;
        return false;
    }

    private @Nullable DamageSource last;

    /** He does not die. He takes off his crown, looks at whoever beat him, and leaves it to them. */
    private void yields(ServerLevel level) {
        if (this.clock == UNCROWNED) this.entityData.set(CROWNED, false);
        if (this.clock != GIVES || this.last == null) return;
        this.dropFromLootTable(level, this.last, true);
        Vec3 before = this.position().add(VentKraken.toWorld(0, 2, -6, this.yBodyRot));
        ExperienceOrb.award(level, before, this.xpReward);
        level.sendParticles(ParticleTypes.END_ROD, true, true, before.x, before.y, before.z, 60, 1, 1, 1, 0.08);
        this.sound(level, SoundEvents.CONDUIT_DEACTIVATE, 8, 0.5f);
        this.last = null;
    }

    @Override
    public boolean hurtPart(ServerLevel level, GanymedeMob.Part part, DamageSource source, float amount) {
        Entity attacker = source.getEntity();
        if (attacker == null || attacker == this || !this.inArena(attacker) || !this.isAlive() || this.act() == Act.SLEEP || this.act() == Act.HOME || this.act() == Act.YIELD) return false;
        level.playSound(null, part.blockPosition(), SoundEvents.DEEPSLATE_HIT, SoundSource.HOSTILE, 1.5f, 0.6f);
        return this.wound(level, source, Math.min(amount, SCRATCH));
    }

    /** Straight at the entity: commands and the void, never a player's hit (those meet his parts). */
    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        return source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) && super.hurtServer(level, source, amount);
    }

    @Override
    public boolean pickable(GanymedeMob.Part part) {
        return true;
    }

    @Override
    public boolean solid(GanymedeMob.Part part) {
        return false;
    }

    /** The client numbers the parts as the server's counter did, right after the god himself (like Vanilla's dragon). */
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
    public BodyPart<?>[] getParts() {
        return this.parts;
    }

    @Override
    protected void registerGoals() {
        // he does everything in customServerAiStep
    }

    @Override
    public void travel(Vec3 input) {
        // he moves himself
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

    /** Hits and clicks go to his parts. */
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
        out.store("broken", BlockPos.CODEC.listOf(), this.broken);
        out.putBoolean("awake", this.act() != Act.SLEEP);
        out.putBoolean("stands", this.stands());
        out.putInt("attacks", this.attacks);
    }

    /** Whatever he was doing, he rests again; with nobody there he soon goes back to sleep. */
    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        this.home = in.read("home", BlockPos.CODEC).orElse(null);
        this.broken.clear();
        in.read("broken", BlockPos.CODEC.listOf()).ifPresent(this.broken::addAll);
        this.set(!in.getBooleanOr("awake", false) ? Act.SLEEP : this.getHealth() > 1 ? Act.REST : Act.HOME); // beaten he does not fight on
        this.entityData.set(UP, in.getBooleanOr("stands", false));
        this.attacks = in.getIntOr("attacks", 0);
        if (this.hasCustomName()) this.bar.setName(this.getDisplayName());
    }

    /** Three at once: his legs (getting up and sitting down is the change from one to the other), what the rest of him does, beard and hair in the current. */
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<SeaGod>("legs", 40, test -> {
            SeaGod god = test.animatable();
            return test.setAndContinue(!god.stands() ? SIT : Math.abs(god.getZ() - god.zo) > 0.02 ? WALK : STAND);
        }), new AnimationController<SeaGod>("main", 6, test -> test.setAndContinue(test.animatable().act().shown)), new AnimationController<SeaGod>("flow", 0, test -> test.setAndContinue(FLOW)));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource source) {
        return null; // stone; his trident sounds for itself
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.WARDEN_DEATH;
    }
}
