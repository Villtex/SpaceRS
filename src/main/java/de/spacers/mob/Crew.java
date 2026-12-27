package de.spacers.mob;

import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import org.jspecify.annotations.Nullable;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.world.CampConsoleBlock;
import de.spacers.world.CampPlaces;
import de.spacers.world.WinterCampLayout;
import de.spacers.world.WinterCampLayout.Doing;
import de.spacers.world.WinterCampLayout.Spot;
import net.minecraft.ChatFormatting;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * One of the six of the winter camp on Triton (docs/planeten/triton-winterlager.md, "Die Sechs"), an entity type each. Asleep in the chamber until woken; then they go about their day
 * ({@link WinterCampLayout#spot}), tell stories, know what one has been through, and each helps with one thing. Nothing hurts them.
 */
public class Crew extends PathfinderMob implements GeoEntity {
    public static final String[] NAMES = {"jana", "aurel", "ines", "kofi", "noor", "pavel"};
    /** What each says to whoever has been through this: advancement ids under {@code main/}; the lines are {@code crew.spacers.<name>.saw.<id>}. */
    static final String[][] SEEN = {{"organist", "sea_god", "jump_drive"}, {"kraken", "space_suit"}, {"triton", "toppler", "eruption"}, {"fusion", "titanium"}, {"triton", "sea_god", "organist"}, {"leviathan", "cleopatra"}};
    /** Stories each tells in turn: {@code crew.spacers.<name>.1} and on. */
    static final int STORIES = 6;
    /** A part of their day, ticks; how long one of them stands still for a talk; between two favours that take work; after so long on the way they are just there. */
    static final int PART = 3_000, TALKS = 120, RESTS = 600, LOST = 500;
    private static final double HEARS = 100;

    private enum Act { FROZEN, WAKE, STAND, WORK, SIT, SLEEP }

    private static final EntityDataAccessor<Byte> ACT = SynchedEntityData.defineId(Crew.class, EntityDataSerializers.BYTE);
    private static final RawAnimation[] SHOWN = {loop("frozen"), RawAnimation.begin().thenPlay("wake").thenLoop("misc.idle"), loop("misc.idle"), loop("work"), loop("sit"), loop("sleep")};
    private static final RawAnimation WALK = loop("move.walk"), NOD = RawAnimation.begin().thenPlay("talk");

    public final int who;
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private @Nullable BlockPos camp;
    /** When it opens its eyes, 0 while frozen for good; until when it listens to somebody, and to whom; when it can do the next favour. */
    private long opens, talksUntil, restsUntil;
    private boolean last;
    private @Nullable UUID listener;
    private int part = -1, onTheWay;
    /** How far it got with its stories, and what it has already said, for each player; starts again when the camp is loaded again. */
    private final Map<UUID, Integer> told = new HashMap<>();
    private final Set<String> said = new HashSet<>();

    public Crew(EntityType<? extends Crew> type, Level level, int who) {
        super(type, level);
        this.who = who;
        this.setPersistenceRequired();
        this.getNavigation().setCanOpenDoors(true);
    }

    private static RawAnimation loop(String name) {
        return RawAnimation.begin().thenLoop(name);
    }

    public static AttributeSupplier.Builder attributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 20).add(Attributes.MOVEMENT_SPEED, 0.24).add(Attributes.STEP_HEIGHT, 1).add(Attributes.GRAVITY, 0.08);
    }

    /** Puts number {@code who} into the camp: asleep in the chamber, or awake where it belongs now. */
    public static void place(ServerLevel level, BlockPos camp, int who, boolean awake) {
        Crew c = Content.CREW.get(who).get().create(level, EntitySpawnReason.STRUCTURE);
        if (c == null) return;
        c.camp = camp;
        if (awake) {
            c.act(Act.STAND);
            Spot s = WinterCampLayout.spot(who, part(level));
            c.snapTo(camp.getX() + s.x(), camp.getY() + s.y(), camp.getZ() + s.z(), s.yaw(), 0);
        } else c.freeze();
        level.addFreshEntity(c);
    }

    private static int part(ServerLevel level) {
        return (int) (level.getGameTime() / PART % 4);
    }

    private void freeze() {
        int[] at = WinterCampLayout.CHAMBERS[who];
        this.act(Act.FROZEN);
        this.snapTo(camp.getX() + at[0] + 0.45, camp.getY() + WinterCampLayout.FEET, camp.getZ() + at[1] + 0.5, 90, 0);
        this.setYBodyRot(90);
        this.setYHeadRot(90);
    }

    /** Its chamber opens at game time {@code at}; {@code last}: then all six are awake. */
    public void wake(long at, boolean last) {
        this.opens = at;
        this.last = last;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ACT, (byte) Act.STAND.ordinal());
    }

    private Act act() {
        return Act.values()[this.entityData.get(ACT)];
    }

    private void act(Act act) {
        this.entityData.set(ACT, (byte) act.ordinal());
        this.noPhysics = act == Act.FROZEN || act == Act.SIT || act == Act.SLEEP;
        this.setNoGravity(this.noPhysics);
    }

    /** For the renderer: its eyes are shut. */
    public boolean sleeps() {
        return this.act() == Act.FROZEN || this.act() == Act.SLEEP;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new OpenDoorGoal(this, true));
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (this.camp == null) return;
        long now = level.getGameTime();
        if (this.act() == Act.FROZEN) {
            this.setDeltaMovement(Vec3.ZERO);
            if (this.opens == 0 || now < this.opens) return;
            this.act(Act.WAKE);
            this.setPos(this.getX() - 1.1, this.getY(), this.getZ());
            this.talksUntil = now + 110;
            this.opens = now;
            return;
        }
        if (this.act() == Act.WAKE) {
            if (now == this.opens + 70) this.all(level, "wakes");
            if (now < this.talksUntil) return;
            this.act(Act.STAND);
            if (this.last) {
                CampConsoleBlock.notTooLate(level, this.position());
                level.playSound(null, this.blockPosition(), SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, SoundSource.NEUTRAL, 1, 1);
            }
            return;
        }
        this.day(level, now);
    }

    /** Goes where it belongs at this time of its day and does what is done there, unless somebody talks to it. */
    private void day(ServerLevel level, long now) {
        Player to = this.listener == null || now >= this.talksUntil ? null : level.getPlayerByUUID(this.listener);
        int now4 = part(level);
        if (to != null && to.distanceTo(this) < 8 && this.act() != Act.SLEEP) {
            this.getNavigation().stop();
            this.getLookControl().setLookAt(to, 30, 30);
            if (this.act() == Act.WORK) { // turns round to whoever talks to it, and goes back to it afterwards
                this.act(Act.STAND);
                this.onTheWay = 0;
            }
            if (this.act() == Act.STAND) this.setYBodyRot(this.getYHeadRot());
            return;
        }
        if (now4 != this.part) {
            this.part = now4;
            this.onTheWay = 0;
            this.act(Act.STAND);
        }
        Spot s = WinterCampLayout.spot(this.who, now4);
        Vec3 at = new Vec3(this.camp.getX() + s.x(), this.camp.getY() + s.y(), this.camp.getZ() + s.z());
        if (this.noPhysics) { // nothing holds it in its chair but this
            this.setDeltaMovement(Vec3.ZERO);
            this.setPos(at);
        }
        if (this.act() != Act.STAND) return;
        double off = this.position().subtract(at).horizontalDistance();
        boolean lies = s.doing() == Doing.SIT || s.doing() == Doing.SLEEP;
        if (off < (lies ? 1.6 : 0.7) || ++this.onTheWay > LOST) {
            this.getNavigation().stop();
            if (lies || off > 2) this.snapTo(at.x, at.y, at.z, s.yaw(), 0);
            this.setYRot(s.yaw());
            this.setYBodyRot(s.yaw());
            this.setYHeadRot(s.yaw());
            if (s.doing() != Doing.STAND) this.act(Act.valueOf(s.doing().name()));
            else this.look(level);
        } else if (this.onTheWay % 20 == 1) this.getNavigation().moveTo(this.getNavigation().createPath(BlockPos.containing(at), 0), 1);
    }

    /** Out of the window, or at whoever comes close. */
    private void look(ServerLevel level) {
        Player p = level.getNearestPlayer(this, 4);
        if (p != null) this.getLookControl().setLookAt(p, 20, 20);
    }

    // ---- talk and favours ------------------------------------------------------------------------------------------

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND || this.act() == Act.FROZEN || this.act() == Act.WAKE) return InteractionResult.PASS;
        if (!(this.level() instanceof ServerLevel level) || !(player instanceof ServerPlayer p)) return InteractionResult.SUCCESS;
        this.listener = p.getUUID();
        this.talksUntil = level.getGameTime() + TALKS;
        if (this.act() != Act.SLEEP) this.triggerAnim("talk", "talk");
        level.playSound(null, this.blockPosition(), SoundEvents.VILLAGER_AMBIENT, SoundSource.NEUTRAL, 0.5f, 0.7f + 0.13f * this.who);
        if (this.act() == Act.SLEEP) say(p, "sleeps");
        else if (player.isSecondaryUseActive() || this.sees(p)) this.help(level, p);
        else this.talk(level, p);
        return InteractionResult.SUCCESS;
    }

    /** Aurel sees that one is hurt, Kofi that something is worn, Pavel that one is hungry. */
    private boolean sees(Player p) {
        return switch (this.who) {
            case 1 -> p.getHealth() < p.getMaxHealth() - 4;
            case 3 -> p.getMainHandItem().isDamaged();
            case 5 -> p.getFoodData().getFoodLevel() < 14;
            default -> false;
        };
    }

    private void talk(ServerLevel level, ServerPlayer p) {
        if (this.who == 5 && CampPlaces.robbed(level, this.camp) && this.said.add(p.getUUID() + "robbed")) {
            say(p, "robbed");
            return;
        }
        for (String id : SEEN[this.who]) {
            AdvancementHolder a = level.getServer().getAdvancements().get(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "main/" + id));
            if (a == null || !p.getAdvancements().getOrStartProgress(a).isDone() || !this.said.add(p.getUUID() + id)) continue;
            say(p, "saw." + id);
            return;
        }
        int n = this.told.merge(p.getUUID(), 1, Integer::sum);
        say(p, String.valueOf((n - 1) % STORIES + 1));
        p.sendOverlayMessage(Component.translatable("crew.spacers." + NAMES[this.who] + ".offers"));
    }

    private void help(ServerLevel level, ServerPlayer p) {
        if (level.getGameTime() < this.restsUntil) {
            say(p, "later");
            return;
        }
        boolean done = switch (this.who) {
            case 0 -> CampPlaces.chart(level, p, this::says);
            case 1 -> {
                p.heal(p.getMaxHealth());
                p.setTicksFrozen(0);
                p.clearFire();
                List.copyOf(p.getActiveEffects()).stream().filter(e -> !e.getEffect().value().isBeneficial()).forEach(e -> p.removeEffect(e.getEffect()));
                level.sendParticles(ParticleTypes.HEART, p.getX(), p.getY() + 1.6, p.getZ(), 5, 0.4, 0.3, 0.4, 0);
                yield true;
            }
            case 2 -> CampPlaces.vent(level, p, this::says);
            case 3 -> {
                ItemStack held = p.getMainHandItem();
                if (held.isDamaged()) {
                    held.setDamageValue(0);
                    level.playSound(null, this.blockPosition(), SoundEvents.ANVIL_USE, SoundSource.NEUTRAL, 0.6f, 1.2f);
                    yield true;
                }
                say(p, "nothing");
                yield false;
            }
            case 4 -> this.listens(level, p);
            default -> {
                p.getFoodData().eat(20, 1);
                p.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 0));
                level.playSound(null, p.blockPosition(), SoundEvents.PLAYER_BURP, SoundSource.PLAYERS, 0.5f, 1);
                yield true;
            }
        };
        if (!done) return;
        this.restsUntil = level.getGameTime() + (this.who == 1 || this.who == 4 || this.who == 5 ? 100 : RESTS);
        if (this.who == 1 || this.who == 3 || this.who == 5) say(p, "helps");
    }

    /** Noor names what lives outside and where. */
    private boolean listens(ServerLevel level, ServerPlayer p) {
        List<LivingEntity> all = level.getEntitiesOfClass(LivingEntity.class, new AABB(this.blockPosition()).inflate(HEARS), e -> e.isAlive() && !(e instanceof Player) && !(e instanceof Crew));
        all.sort(Comparator.comparingDouble(this::distanceToSqr));
        if (all.isEmpty()) say(p, "nothing");
        for (LivingEntity e : all.subList(0, Math.min(4, all.size()))) {
            Vec3 d = e.position().subtract(this.position());
            p.sendSystemMessage(this.says("hears", e.getType().getDescription(), (int) d.length(), CampPlaces.direction(d.x, d.z)));
        }
        return true;
    }

    private MutableComponent says(String line, Object... with) {
        return Component.translatable("chat.type.text", this.getDisplayName().copy().withStyle(ChatFormatting.GOLD), Component.translatable("crew.spacers." + NAMES[this.who] + "." + line, with));
    }

    private void say(ServerPlayer p, String line) {
        p.sendSystemMessage(this.says(line));
    }

    private void all(ServerLevel level, String line) {
        for (ServerPlayer p : level.getPlayers(p -> p.distanceTo(this) < 32)) this.say(p, line);
    }

    // ---- nothing hurts, nothing moves them ---------------------------------------------------------------------------

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        return source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) && super.hurtServer(level, source, amount);
    }

    @Override
    public boolean canBreatheUnderwater() {
        return true;
    }

    @Override
    public boolean isPickable() {
        return this.act() != Act.FROZEN && super.isPickable(); // the chamber is what one clicks
    }

    @Override
    public boolean isPushable() {
        return !this.noPhysics && super.isPushable();
    }

    @Override
    protected void pushEntities() {
        if (!this.noPhysics) super.pushEntities();
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        if (this.camp != null) out.store("camp", BlockPos.CODEC, this.camp);
        out.putBoolean("frozen", this.act() == Act.FROZEN);
        out.putLong("opens", this.opens);
        out.putBoolean("last", this.last);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        this.camp = in.read("camp", BlockPos.CODEC).orElse(null);
        this.opens = in.getLongOr("opens", 0);
        this.last = in.getBooleanOr("last", false);
        this.act(in.getBooleanOr("frozen", false) ? Act.FROZEN : Act.STAND);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<Crew>("main", 8, test -> test.setAndContinue(this.act() == Act.STAND && test.isMoving() ? WALK : SHOWN[this.act().ordinal()])));
        controllers.add(new AnimationController<Crew>("talk", 4, test -> com.geckolib.animation.object.PlayState.STOP).triggerableAnim("talk", NOD));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
