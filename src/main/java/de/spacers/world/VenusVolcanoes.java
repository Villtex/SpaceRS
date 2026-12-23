package de.spacers.world;

import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.unit;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.mob.IoMob;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

/**
 * Eruptions of the Venus volcanoes (docs/planeten/venus.md, Entscheidung 4B). Nothing is stored: from the game time
 * each vent of {@link VenusTerrain#vents} knows its cycle and whether it erupts in it. An eruption: 30 s of a growing
 * smoke column, rumbling and ash; a blast; then 90 s of an ash column with volcanic lightning, a lava fountain, lava
 * welling up at points on the rim (and in the crater of the small cones) and running down the flanks, and burning
 * magma bombs that burst where they land; afterwards the new lava solidifies into Venus basalt. Only vents near a
 * player act.
 */
public final class VenusVolcanoes {
    public static final ResourceKey<Level> VENUS = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "venus"));
    /** Cycle length, share of cycles with an eruption (every ≈ 2 h per volcano), phase ends in ticks. */
    static final long CYCLE = 36_000, WARN = 600, END = 2_400;
    static final double CHANCE = 0.25;
    static final int RANGE = 400, MAX_SOLID = 3_000;

    private VenusVolcanoes() {}

    /** Where in its cycle a vent is at {@code time}, and whether that cycle erupts: {tick in cycle, 1 = erupts}. */
    static long[] phase(VenusTerrain.Vent v, long time) {
        long t = time + (long) (unit(v.seed()) * CYCLE), cycle = Math.floorDiv(t, CYCLE);
        return new long[] {Math.floorMod(t, CYCLE), erupts(v, cycle) ? 1 : 0, cycle};
    }

    static boolean erupts(VenusTerrain.Vent v, long cycle) {
        return unit(hash(v.seed(), cycle, 5)) < CHANCE;
    }

    /** Ticks until a vent erupts next, 0 while it does (for the {@link SeismographBlock}). */
    static long next(VenusTerrain.Vent v, long time) {
        return IoTerrain.next(v.seed(), time, CYCLE, END, CHANCE);
    }

    /** Lava sources per eruption: one more spill point on the rim every {@code (END − WARN) / count} ticks. */
    static int spills(VenusTerrain.Vent v) {
        return v.r() > 500 ? 10 : 4;
    }

    /** Spill point {@code k} on the rim; {@code k == spills(v)} is the middle of the crater (cones fill and overflow). */
    static BlockPos spill(ServerLevel level, VenusTerrain.Vent v, long cycle, int k) {
        double a = unit(hash(v.seed(), cycle, 100 + k)) * 2 * Math.PI, d = k == spills(v) ? 0 : v.crater() * 1.2 + 2;
        int x = (int) Math.floor(v.x() + d * Math.cos(a)), z = (int) Math.floor(v.z() + d * Math.sin(a));
        BlockPos at = new BlockPos(x, level.getMinY(), z);
        return level.isLoaded(at) ? at.atY(level.getHeight(Heightmap.Types.MOTION_BLOCKING, x, z)) : at; // never load a chunk for it
    }

    /** Bombs in flight; where one lands it bursts (see {@link #bursts}). */
    private static final List<FallingBlockEntity> BOMBS = new ArrayList<>();

    public static void tick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level) || level.dimension() != VENUS) return;
        bursts(level);
        if (level.getGameTime() % 20 != 0) return;
        long salt = VenusDensity.salt(level.getChunkSource().randomState());
        Set<VenusTerrain.Vent> near = new HashSet<>();
        for (ServerPlayer p : level.players()) {
            for (VenusTerrain.Vent v : VenusTerrain.vents(p.getBlockX(), p.getBlockZ(), salt)) {
                if (Math.hypot(v.x() - p.getX(), v.z() - p.getZ()) < v.r() + RANGE) near.add(v);
            }
        }
        for (VenusTerrain.Vent v : near) act(level, v, level.getGameTime());
    }

    static void act(ServerLevel level, VenusTerrain.Vent v, long time) {
        long[] ph = phase(v, time);
        long t = ph[0], cycle = ph[2];
        BlockPos centre = new BlockPos((int) Math.floor(v.x()), 0, (int) Math.floor(v.z()));
        if (!level.isLoaded(centre)) return;
        centre = centre.atY(level.getHeight(Heightmap.Types.MOTION_BLOCKING, centre.getX(), centre.getZ()));
        int n = spills(v), last = v.lava() ? n - 1 : n;
        // lava of earlier eruptions that nobody was near to see set (its chunks unloaded before the end)
        // shortcut: looks back 8 cycles (4 h); lava of older eruptions stays, look further back if that shows up
        for (long c = cycle - 8; c < cycle; c++) {
            if (erupts(v, c)) for (int k = 0; k <= last; k++) solidify(level, spill(level, v, c, k));
        }
        if (t >= END) {
            // after the eruption, checked until the next cycle: wherever a spill source is still there, it and its flow turn to basalt
            if (ph[1] == 1) for (int k = 0; k <= last; k++) solidify(level, spill(level, v, cycle, k));
            return;
        }
        if (ph[1] == 0) return;
        Vec3 c = Vec3.atBottomCenterOf(centre);
        double w = v.crater() / 3, big = v.r() > 500 ? 1 : 0.5;
        RandomSource r = level.getRandom();
        if (t < WARN) {
            // a smoke column that grows, rumbling that gets louder, the first ash
            double rise = t / (double) WARN;
            level.sendParticles(ParticleTypes.CAMPFIRE_SIGNAL_SMOKE, true, true, c.x, c.y + 2, c.z, (int) (6 + 30 * rise), w, 2 + 10 * rise, w, 0.02);
            ash(level, c, ParticleTypes.ASH, (int) (20 * rise));
            if (t % 100 == 0) level.playSound(null, centre, SoundEvents.AMBIENT_BASALT_DELTAS_MOOD.value(), SoundSource.BLOCKS, (float) (10 + 20 * rise), 0.5f);
            return;
        }
        if (t < WARN + 20) {
            // the blast that opens the eruption: hurts and throws back, breaks no blocks
            for (int i = 0; i < 6; i++) {
                level.explode(null, c.x + (r.nextDouble() - 0.5) * w * 2, c.y + 2, c.z + (r.nextDouble() - 0.5) * w * 2, (float) (4 + 3 * big), Level.ExplosionInteraction.NONE);
            }
            level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, true, true, c.x, c.y + 6, c.z, 12, w * 1.5, 8, w * 1.5, 0);
            level.sendParticles(Content.ASH_PLUME.get(), true, true, c.x, c.y + 2, c.z, 0, 60 + 40 * big, 25 + 15 * big, 0, 1);
            level.sendParticles(Content.LAVA_FOUNTAIN.get(), true, true, c.x, c.y + 1, c.z, 0, w * 1.5, 2.2 + 1.2 * big, 0, 1);
            level.playSound(null, centre, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS, 40, 0.4f);
            if (!v.lava()) setLava(level, spill(level, v, cycle, n));
        }
        // ash column, lava fountain (count 0: the offset is the speed, here radius and power), glowing ash and lava rain
        level.sendParticles(ParticleTypes.CAMPFIRE_SIGNAL_SMOKE, true, true, c.x, c.y + 8, c.z, 50, w * 1.5, 14, w * 1.5, 0.04);
        level.sendParticles(ParticleTypes.LARGE_SMOKE, true, true, c.x, c.y + 4, c.z, 40, w, 6, w, 0.08);
        level.sendParticles(Content.LAVA_FOUNTAIN.get(), true, true, c.x, c.y + 1, c.z, 0, w, 1.2 + big, 0, 1);
        if (r.nextFloat() < 0.5) level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, true, true, c.x, c.y + 12 + 10 * big, c.z, 2, w, 6, w, 0);
        if (r.nextFloat() < 0.35) {
            // every few seconds a gas pocket blows in the crater: a blast, a surge of the fountain, a volley of bombs
            Vec3 at = c.add((r.nextDouble() - 0.5) * w * 3, 1, (r.nextDouble() - 0.5) * w * 3);
            level.explode(null, at.x, at.y, at.z, (float) (3 + 3 * big), Level.ExplosionInteraction.NONE);
            level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, true, true, at.x, at.y + 3, at.z, 4, 3, 3, 3, 0);
            if (r.nextBoolean()) level.sendParticles(Content.ASH_PLUME.get(), true, true, at.x, at.y + 1, at.z, 0, 30 + 15 * big, 12 + 8 * big, 0, 1);
            level.sendParticles(Content.LAVA_FOUNTAIN.get(), true, true, at.x, at.y, at.z, 0, w, 1.8 + 1.2 * big, 0, 1);
            level.playSound(null, BlockPos.containing(at), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS, 30, 0.5f + r.nextFloat() * 0.3f);
            for (int i = 0; i < 4; i++) bomb(level, at.add(0, 2, 0), 1.2 + big);
        }
        level.sendParticles(ParticleTypes.FALLING_LAVA, true, true, c.x, c.y + 20, c.z, 30, v.crater() * 1.5, 6, v.crater() * 1.5, 0);
        ash(level, c, ParticleTypes.ASH, 40);
        if (t % 60 == 0) level.playSound(null, centre, SoundEvents.LAVA_POP, SoundSource.BLOCKS, 20, 0.5f);
        if (t % 100 == 0) level.playSound(null, centre, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS, 20, 0.3f + r.nextFloat() * 0.3f);
        // volcanic lightning in the ash cloud: only light and thunder, it strikes nothing
        if (r.nextFloat() < 0.4) {
            LightningBolt bolt = net.minecraft.world.entity.EntityTypes.LIGHTNING_BOLT.create(level, EntitySpawnReason.EVENT);
            if (bolt != null) {
                bolt.setVisualOnly(true);
                bolt.snapTo(c.x + (r.nextDouble() - 0.5) * 60, c.y + 20 + r.nextDouble() * 40, c.z + (r.nextDouble() - 0.5) * 60);
                level.addFreshEntity(bolt);
            }
        }
        long step = (END - WARN) / n;
        if ((t - WARN) % step < 20) setLava(level, spill(level, v, cycle, (int) ((t - WARN) / step)));
        // now and then a lava slinger rides the new spill down the flank (venus-kreaturen.md)
        if ((t - WARN) % step == 0 && r.nextInt(3) == 0) {
            BlockPos p = spill(level, v, cycle, (int) ((t - WARN) / step));
            if (level.isLoaded(p)) de.spacers.mob.VenusMob.Slinger.comeWithLava(level, p);
        }
        // lava welling up where it spills over the rim
        for (int k = 0; k <= Math.min(n - 1, (t - WARN) / step); k++) {
            BlockPos p = spill(level, v, cycle, k);
            if (!level.isLoaded(p)) continue;
            Vec3 at = Vec3.atBottomCenterOf(p);
            level.sendParticles(Content.LAVA_FOUNTAIN.get(), true, true, at.x, at.y + 0.5, at.z, 0, 0.6, 0.55, 0, 1);
        }
        for (int i = 0; i < (int) (3 + 4 * big); i++) bomb(level, c.add(0, 3, 0), 1 + big);
    }

    private static void setLava(ServerLevel level, BlockPos at) {
        if (level.isLoaded(at)) level.setBlock(at, Blocks.LAVA.defaultBlockState(), Block.UPDATE_ALL);
    }

    /** Ash falling around the players near an eruption. */
    static void ash(ServerLevel level, Vec3 c, SimpleParticleType flake, int count) {
        for (ServerPlayer p : level.players()) {
            if (count > 0 && p.position().distanceTo(c) < 200) level.sendParticles(p, flake, true, false, p.getX(), p.getY() + 4, p.getZ(), count, 10, 4, 10, 0);
        }
    }

    /** A glowing magma bomb: a burning falling magma block thrown out of the crater; it hurts whom it hits. */
    static void bomb(ServerLevel level, Vec3 from, double speed) {
        BlockPos at = BlockPos.containing(from);
        if (!level.isPositionEntityTicking(at) || !level.getBlockState(at).isAir()) return; // fall() replaces the block it starts in
        RandomSource r = level.getRandom();
        Vec3 v = new Vec3((r.nextDouble() - 0.5) * 1.6 * speed, (0.9 + r.nextDouble() * 0.9) * speed, (r.nextDouble() - 0.5) * 1.6 * speed);
        if (level.dimension() == IoVolcanoes.IO && r.nextInt(20) == 0 && IoMob.EmberStar.thrown(level, from, v)) return;
        FallingBlockEntity rock = FallingBlockEntity.fall(level, at, Blocks.MAGMA_BLOCK.defaultBlockState());
        rock.setDeltaMovement(v);
        rock.setHurtsEntities(2, 20);
        rock.disableDrop();
        rock.setRemainingFireTicks(4_000);
        BOMBS.add(rock);
    }

    /**
     * Bombs that landed burst: a small explosion (hurts, breaks no blocks), whoever is close catches fire; three in
     * four crumble, the rest stay lying as a magma block (on Io, where vents erupt far more often, one in three for a few minutes). In flight they trail flame and smoke.
     */
    static void bursts(ServerLevel level) {
        for (Iterator<FallingBlockEntity> it = BOMBS.iterator(); it.hasNext(); ) {
            FallingBlockEntity b = it.next();
            if (b.level() != level) { // on Io or Venus, or in a world left with bombs in flight
                if (b.level().getServer() != level.getServer()) it.remove();
                continue;
            }
            if (!b.isRemoved()) {
                if (!level.isPositionEntityTicking(b.blockPosition())) { // flown out of the simulated chunks: it would hang in the air
                    b.discard();
                    it.remove();
                    continue;
                }
                level.sendParticles(ParticleTypes.FLAME, true, true, b.getX(), b.getY() + 0.5, b.getZ(), 3, 0.2, 0.2, 0.2, 0.01);
                level.sendParticles(ParticleTypes.LARGE_SMOKE, true, true, b.getX(), b.getY() + 0.5, b.getZ(), 1, 0.1, 0.1, 0.1, 0);
                continue;
            }
            it.remove();
            BlockPos at = b.blockPosition();
            if (!level.isLoaded(at)) continue;
            level.explode(null, b.getX(), b.getY() + 0.5, b.getZ(), 2.2f, Level.ExplosionInteraction.NONE);
            level.sendParticles(ParticleTypes.EXPLOSION, true, true, b.getX(), b.getY() + 0.5, b.getZ(), 3, 0.8, 0.5, 0.8, 0);
            level.sendParticles(ParticleTypes.LAVA, true, true, b.getX(), b.getY() + 0.5, b.getZ(), 12, 0.5, 0.3, 0.5, 0);
            for (LivingEntity l : level.getEntitiesOfClass(LivingEntity.class, new AABB(at).inflate(3))) l.igniteForSeconds(5);
            // the lump itself never becomes a block (disableDrop): set those that stay
            boolean io = level.dimension() == IoVolcanoes.IO;
            if (level.getRandom().nextInt(io ? 3 : 4) != 0 || !level.getBlockState(at).isAir() || !level.getBlockState(at.below()).isSolidRender()) continue;
            level.setBlockAndUpdate(at, Blocks.MAGMA_BLOCK.defaultBlockState());
            if (io) IoVolcanoes.leave(level, at);
        }
    }

    /** The spill source at {@code from} and the flowing lava running from it turn into Venus basalt; a lava lake stays. */
    static void solidify(ServerLevel level, BlockPos top) {
        if (!level.isLoaded(top)) return;
        BlockPos from = null;
        for (int dy = 0; dy >= -2 && from == null; dy--) {
            FluidState f = level.getFluidState(top.above(dy));
            if (f.is(FluidTags.LAVA) && f.isSource()) from = top.above(dy); // the heightmap now stands on the lava itself
        }
        if (from == null) return;
        Set<BlockPos> seen = new HashSet<>();
        ArrayDeque<BlockPos> todo = new ArrayDeque<>();
        todo.add(from);
        seen.add(from);
        while (!todo.isEmpty() && seen.size() < MAX_SOLID) {
            BlockPos at = todo.poll();
            level.setBlock(at, Content.VENUS_BASALT.get().defaultBlockState(), Block.UPDATE_CLIENTS);
            for (Direction d : Direction.values()) {
                BlockPos next = at.relative(d);
                FluidState f = level.isLoaded(next) ? level.getFluidState(next) : null;
                if (f != null && f.is(FluidTags.LAVA) && !f.isSource() && seen.add(next)) todo.add(next);
            }
        }
    }
}
