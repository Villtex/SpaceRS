package de.spacers.world;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.ship.RingHazards;
import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * A rock on an orbit a little askew: it drifts slowly through the plane of Saturn's rings (docs/planeten/saturn.md, Teil 13zn) and rams
 * players and ships in its way. It breaks on the first thing it hits, or at a player's blow. Its shape follows from its UUID.
 */
public class DriftRock extends Entity {
    private static final ResourceKey<DamageType> RAMMED = ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "rammed"));
    /** Comes from this far away, blocks, at this speed, blocks/tick, and is gone after this many ticks. */
    private static final double FROM = 44, SLOW = 0.12, FAST = 0.25;
    private static final int LIFE = 800;
    /** Chance a second in a full ring; most pass by, this far off (standard deviation, blocks); not more than this many around a player. */
    private static final double CHANCE = 1 / 12.0, MISS = 4;
    private static final int MOST = 4;
    private static final float DAMAGE = 5;

    public DriftRock(EntityType<? extends DriftRock> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    /** Once a second for each player near the ring: now and then a rock sets out towards them, the more the denser the ring is. */
    public static void maybe(ServerLevel level, Player p) {
        RandomSource r = level.getRandom();
        if (Math.abs(p.getY() - RingTerrain.PLANE) > FROM || r.nextDouble() >= CHANCE * RingTerrain.density(Math.hypot(p.getX(), p.getZ()))
                || level.getEntitiesOfClass(DriftRock.class, p.getBoundingBox().inflate(2 * FROM)).size() >= MOST) return;
        double up = (0.4 + 0.5 * r.nextDouble()) * (p.getY() >= RingTerrain.PLANE ? 1 : -1), a = 2 * Math.PI * r.nextDouble(), flat = Math.sqrt(1 - up * up);
        Vec3 to = p.position().add(MISS * r.nextGaussian(), MISS * r.nextGaussian(), MISS * r.nextGaussian());
        Vec3 way = new Vec3(flat * Math.cos(a), up, flat * Math.sin(a)), from = to.add(way.scale(FROM));
        if (level.clip(new ClipContext(from, to.add(way.scale(4)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, p)).getType() != HitResult.Type.MISS) return;
        DriftRock rock = new DriftRock(Content.DRIFT_ROCK.get(), level);
        rock.setPos(from);
        rock.setDeltaMovement(way.scale(-SLOW - (FAST - SLOW) * r.nextDouble()));
        level.addFreshEntity(rock);
    }

    /** Its blocks, around its middle. */
    public RingTerrain.Body shape() {
        return RingTerrain.drifting(getUUID().getLeastSignificantBits());
    }

    @Override
    public void tick() {
        super.tick();
        if (!(level() instanceof ServerLevel level)) return; // the client follows the server's steps
        Vec3 v = getDeltaMovement();
        setPos(position().add(v));
        AABB box = getBoundingBox().deflate(0.4);
        boolean hit = false;
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, box, EntitySelector.LIVING_ENTITY_STILL_ALIVE.and(EntitySelector.NO_CREATIVE_OR_SPECTATOR))) {
            e.hurtServer(level, new DamageSource(level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(RAMMED), this), DAMAGE);
            e.setDeltaMovement(e.getKnownMovement().add(v.scale(1.5))); // carried off
            e.syncVelocity = true;
            hit = true;
        }
        Ship ship = Shipyard.hit(level, box);
        if (ship != null) RingHazards.struck(level, ship, getBoundingBox(), v);
        if (hit || ship != null || level.getBlockCollisions(this, box).iterator().hasNext()) shatter(level);
        else if (this.tickCount > LIFE) discard();
    }

    private void shatter(ServerLevel level) {
        Vec3 c = getBoundingBox().getCenter();
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.RING_ICE.get().defaultBlockState()), c.x, c.y, c.z, 60, 0.9, 0.9, 0.9, 0.1);
        level.playSound(null, c.x, c.y, c.z, SoundEvents.GLASS_BREAK, SoundSource.HOSTILE, 1.5f, 0.6f);
        discard();
    }

    /** A blow breaks it. */
    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (isRemoved()) return false;
        spawnAtLocation(level, new ItemStack(Content.RING_ICE.get(), 1 + level.getRandom().nextInt(3)));
        shatter(level);
        return true;
    }

    @Override
    public boolean isPickable() {
        return !isRemoved();
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {}

    @Override
    protected void readAdditionalSaveData(ValueInput in) {}

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {}
}
