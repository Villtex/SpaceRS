package de.spacers.ship;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

import com.geckolib.animatable.GeoBlockEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.PlayState;
import com.geckolib.util.GeckoLibUtil;
import com.mojang.brigadier.exceptions.CommandSyntaxException;

import de.spacers.Content;
import de.spacers.power.ElectrolyzerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;

/**
 * Shipyard gantry (docs/ENTWURF.md 12, 07.12.2026): two parallel rows of rails behind the controller; the ship built
 * between them is assembled by a bridge that travels along the rails slice by slice, its trolley welding across each
 * slice, for {@link #COST} FE per block. At the end the ship moves into the shipyard in one tick ({@link Shipyard}).
 * Phases: idle (bridge parked over the first rail), raise (legs extend over the ship, bridge to the first slice),
 * weld, return. The client gets every phase and slice change and runs the ticks in between itself.
 * <p>
 * A ship landed upright between the rails is taken apart the other way round (17r, Nutzer 12.12.2026): held from the
 * start, the bridge cuts from the last slice back to the first for {@link #CUT_COST} FE per block, and at the end the
 * ship is put back as blocks in one tick ({@link Shipyard#disassemble}). Or its hull is strengthened with titanium against pressure
 * ({@link UranusHazards}, Teil 13zy), welding over it as over a new ship, for one ingot per {@link #PER_INGOT} outer blocks.
 */
public class GantryBlockEntity extends BlockEntity implements GeoBlockEntity {
    /** Power per block welded, FE. */
    public static final int COST = 25;
    /** Power per block cut when taking a ship apart, FE (half of welding, Nutzer). */
    public static final int CUT_COST = COST / 2;
    /** Outer blocks one titanium ingot strengthens. */
    public static final int PER_INGOT = 8;
    /** Upright enough to take apart: the ship's up at most 15° off vertical. */
    private static final double UPRIGHT = Math.cos(Math.toRadians(15));
    /** At rest: drift below this, blocks/tick (spin likewise, rad/tick). */
    private static final double AT_REST = 0.05;
    static final int MAX_SPAN = 2 * Shipyard.MAX_REACH + 1;
    static final int IDLE_HEIGHT = 4;
    static final int MOVE_TICKS = 60;
    static final int IDLE = 0, RAISE = 1, WELD = 2, RETURN = 3;
    private static final RawAnimation RUN = RawAnimation.begin().thenLoop("run");

    final SimpleEnergyHandler energy = new SimpleEnergyHandler(100_000, 2_000, 0) {
        @Override
        protected void onEnergyChanged(int previous) {
            setChanged();
        }
    };
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    /** Second rail row: this many blocks to the controller's right (counter-clockwise of its facing), negative = left; 0 = no rails. */
    int span;
    /** Rails in both rows, from the block behind the controller. */
    int length;
    /** Beam above the rail blocks while welding, blocks. */
    int height = IDLE_HEIGHT;
    int phase = IDLE;
    /** Slice being welded (0 = the slice of the first rail), the first and last slice with blocks. */
    int slice, firstSlice, lastSlice;
    int ticks, sliceTicks = 1, sliceBlocks;
    boolean powered = true;
    /** Taking a ship apart (slices run backwards) rather than welding one; the ship's plot. */
    boolean cutting;
    int plot;
    /** Strengthening the docked ship's hull ({@code cutting} is false then), with this much titanium in the works; handed back if it comes to nothing. */
    boolean plating;
    private int titanium;
    /** Blocks of the ship in each slice (server). */
    private int[] counts = new int[0];
    private @Nullable UUID starter;
    /** Who checked the ship last: only they can start from the check screen (not saved). */
    private @Nullable UUID checkedBy;
    /** How far the torch is pushed out below its rest position, blocks, this and the last tick (client). */
    private float reach, prevReach;

    public GantryBlockEntity(BlockPos pos, BlockState state) {
        super(Content.GANTRY_BE.get(), pos, state);
    }

    Direction back() {
        return getBlockState().getValue(ElectrolyzerBlock.FACING).getOpposite();
    }

    /** Right of the controller seen from the front. */
    Direction side() {
        return getBlockState().getValue(ElectrolyzerBlock.FACING).getCounterClockWise();
    }

    /** The first rail of the controller's row. */
    BlockPos first() {
        return worldPosition.relative(back());
    }

    private boolean rail(BlockPos pos) {
        if (!level.isLoaded(pos)) return false; // the search must not load or generate chunks
        BlockState s = level.getBlockState(pos);
        return s.is(Content.GANTRY_RAIL.get()) && s.getValue(BlockStateProperties.HORIZONTAL_AXIS) == back().getAxis();
    }

    private int run(BlockPos start) {
        int n = 0;
        while (n < MAX_SPAN && rail(start.relative(back(), n))) n++;
        return n;
    }

    /** Finds the rails again; whether the layout changed. */
    private boolean detect() {
        int s = 0, l = 0, a = run(first());
        for (int d = 2; a > 0 && s == 0 && d <= MAX_SPAN; d++) {
            for (int sign : new int[] {1, -1}) {
                BlockPos b = first().relative(side(), sign * d);
                if (rail(b)) {
                    s = sign * d;
                    l = Math.min(a, run(b));
                    break;
                }
            }
        }
        boolean changed = s != span || l != length;
        span = s;
        length = l;
        return changed;
    }

    /** Columns strictly between the rows, every height: only blocks in here go on the ship. */
    private BoundingBox area() {
        BlockPos a = first().relative(side(), Integer.signum(span));
        BlockPos b = first().relative(back(), length - 1).relative(side(), span - Integer.signum(span));
        BoundingBox box = BoundingBox.fromCorners(a, b);
        return new BoundingBox(box.minX(), level.getMinY(), box.minZ(), box.maxX(), level.getMaxY(), box.maxZ());
    }

    private int sliceOf(BlockPos p) {
        BlockPos f = first();
        return (p.getX() - f.getX()) * back().getStepX() + (p.getZ() - f.getZ()) * back().getStepZ();
    }

    private @Nullable BlockPos findCockpit(BoundingBox area) {
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        for (int x = area.minX(); x <= area.maxX(); x++) {
            for (int z = area.minZ(); z <= area.maxZ(); z++) {
                int top = level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);
                for (int y = Math.max(level.getMinY(), first().getY() - 16); y < top; y++)
                    if (level.getBlockState(p.set(x, y, z)).getBlock() instanceof CockpitBlock) return p.immutable();
            }
        }
        return null;
    }

    /**
     * Used with an empty hand: checks the ship between the rails and opens the check screen (hologram and figures, start
     * button: {@link #start}); while running it tells how far it is.
     */
    void use(ServerPlayer player) {
        if (phase != IDLE) {
            int done = 100 * (cutting ? lastSlice - slice : slice - firstSlice) / Math.max(1, lastSlice - firstSlice + 1);
            String key = !powered ? "no_power" : cutting ? "cutting" : plating ? "plating" : "working";
            player.sendOverlayMessage(Component.translatable("message.spacers.gantry." + key, done, energy.getAmountAsLong()));
            return;
        }
        detect();
        Ship docked = docked();
        if (docked != null) {
            List<BlockPos[]> moves = placement(player, docked);
            if (moves == null) return;
            double mass = 0;
            List<BlockPos> in = new ArrayList<>(), out = new ArrayList<>();
            for (BlockPos[] m : moves) {
                mass += ShipPhysics.density(level.getBlockState(m[0]));
                (area().isInside(m[1]) ? in : out).add(m[1]);
            }
            PacketDistributor.sendToPlayer(player, new GantryPreviewPayload(worldPosition, in, List.of(), out, (float) mass, 0, 0, 0,
                    (int) energy.getAmountAsLong(), false, true, bare(docked)));
            checkedBy = player.getUUID();
            return;
        }
        Set<BlockPos> blocks = ship(player);
        if (blocks == null) return;
        preview(player, blocks, area());
        checkedBy = player.getUUID();
    }

    /** Outer blocks of the docked ship that lack titanium. */
    private int bare(Ship ship) {
        return Math.max(0, Reentry.hull((ServerLevel) level, ship).size() - ship.plated());
    }

    /**
     * Start buttons of the check screen: welds the ship as it stands now, or takes the docked one apart or ({@code plate}) strengthens
     * its hull, if this player checked it last.
     */
    public void start(ServerPlayer player, boolean plate) {
        if (phase != IDLE) return;
        if (!player.getUUID().equals(checkedBy)) { // someone checked after them: what they saw may be out of date
            player.sendOverlayMessage(Component.translatable("message.spacers.gantry.check_again"));
            return;
        }
        detect();
        Ship docked = docked();
        if (docked != null) {
            List<BlockPos[]> moves = placement(player, docked);
            if (moves == null) return;
            if (moves.stream().anyMatch(m -> !area().isInside(m[1]))) {
                player.sendOverlayMessage(Component.translatable("message.spacers.gantry.ship_outside"));
                return;
            }
            if (plate && !payTitanium(player, docked)) return;
            // held from now on: no pilot can fly it off while it is worked on
            ShipyardData.get((ServerLevel) level).put(docked.withHeld(true).withMotion(docked.pose(), Vec3.ZERO, Vec3.ZERO));
            plot = docked.plot();
            if (plate) {
                Set<BlockPos> hull = Reentry.hull((ServerLevel) level, docked);
                run(player, false, moves.stream().filter(m -> hull.contains(m[0])).map(m -> m[1]).limit(titanium * PER_INGOT).toList());
                plating = true;
                player.sendOverlayMessage(Component.translatable("message.spacers.gantry.plate_started", titanium));
            } else run(player, true, moves.stream().map(m -> m[1]).toList());
            return;
        }
        Set<BlockPos> blocks = plate ? null : ship(player);
        if (blocks == null) return;
        run(player, false, blocks);
    }

    /** Takes the titanium the bare part of the hull needs from {@code player}; whether they had it (and any was needed). */
    private boolean payTitanium(ServerPlayer player, Ship ship) {
        int need = Mth.positiveCeilDiv(bare(ship), PER_INGOT);
        if (need == 0) {
            player.sendOverlayMessage(Component.translatable("message.spacers.gantry.plated"));
            return false;
        }
        if (!player.hasInfiniteMaterials()) {
            if (player.getInventory().countItem(Content.TITANIUM_INGOT.get()) < need) {
                player.sendOverlayMessage(Component.translatable("message.spacers.gantry.no_titanium", need));
                return false;
            }
            player.getInventory().clearOrCountMatchingItems(i -> i.is(Content.TITANIUM_INGOT.get()), false, need, player.inventoryMenu.getCraftSlots());
        }
        titanium = need;
        return true;
    }

    /** The titanium of a job that came to nothing falls out at the controller. */
    private void handBack() {
        if (plating && titanium > 0) for (int left = titanium; left > 0; left -= 64)
            Block.popResource(level, worldPosition, new ItemStack(Content.TITANIUM_INGOT.get(), Math.min(64, left)));
        titanium = 0;
    }

    /** Starts the bridge over {@code blocks} (world spots): welding them into a ship, or cutting the held ship apart. */
    private void run(ServerPlayer player, boolean cut, Collection<BlockPos> blocks) {
        checkedBy = null;
        cutting = cut;
        plating = false;
        counts = new int[length];
        int top = first().getY();
        for (BlockPos p : blocks) {
            counts[sliceOf(p)]++;
            top = Math.max(top, p.getY());
        }
        firstSlice = 0;
        while (counts[firstSlice] == 0) firstSlice++;
        lastSlice = length - 1;
        while (counts[lastSlice] == 0) lastSlice--;
        height = Math.max(IDLE_HEIGHT, top - first().getY() + 2);
        starter = player.getUUID();
        phase = RAISE;
        ticks = 0;
        enter(cut ? lastSlice : firstSlice);
        player.sendOverlayMessage(Component.translatable(cut ? "message.spacers.gantry.cut_started" : "message.spacers.gantry.started", blocks.size(),
                blocks.size() * (cut ? CUT_COST : COST)));
    }

    /** A ship standing between the rails (its pose's centre is), if any; call {@link #detect} first. */
    private @Nullable Ship docked() {
        if (span == 0) return null;
        BoundingBox area = area();
        for (Ship s : ShipyardData.get((ServerLevel) level).all())
            if (area.isInside(BlockPos.containing(s.pose().x(), s.pose().y(), s.pose().z()))) return s;
        return null;
    }

    /** Where the docked ship's blocks go ({@link Shipyard#placement}), or null after telling the player why it cannot be taken apart. */
    private @Nullable List<BlockPos[]> placement(ServerPlayer player, Ship ship) {
        if (ship.drift().length() > AT_REST || ship.spin().length() > AT_REST) {
            player.sendOverlayMessage(Component.translatable("message.spacers.gantry.ship_moving"));
            return null;
        }
        if (ship.pose().rot().transform(new Vector3d(0, 1, 0)).y < UPRIGHT) {
            player.sendOverlayMessage(Component.translatable("message.spacers.gantry.ship_tilted"));
            return null;
        }
        try {
            List<BlockPos[]> moves = Shipyard.placement((ServerLevel) level, ship);
            Set<BlockPos> spots = new HashSet<>();
            for (BlockPos[] m : moves) spots.add(m[1]);
            // landed: some block stands on something solid (a hovering ship has no drift either)
            if (spots.stream().noneMatch(p -> !spots.contains(p.below()) && !level.getBlockState(p.below()).canBeReplaced())) {
                player.sendOverlayMessage(Component.translatable("message.spacers.gantry.ship_moving"));
                return null;
            }
            return moves;
        } catch (CommandSyntaxException e) {
            player.sendOverlayMessage(Component.translatable("message.spacers.ship_not_disassembled", ComponentUtils.fromMessage(e.getRawMessage())));
            return null;
        }
    }

    /** Broken while at work on a docked ship: it goes free again. */
    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        super.preRemoveSideEffects(pos, state);
        if (!cutting && !plating || phase == IDLE || phase == RETURN || !(level instanceof ServerLevel server)) return;
        handBack();
        ShipyardData data = ShipyardData.get(server);
        Ship ship = data.get(plot);
        if (ship != null) data.put(ship.withHeld(false));
    }

    /** The ship between the rails as it stands, or null after telling the player why there is none. */
    private @Nullable Set<BlockPos> ship(ServerPlayer player) {
        detect();
        if (span == 0) {
            player.sendOverlayMessage(Component.translatable("message.spacers.gantry.no_rails"));
            return null;
        }
        BoundingBox area = area();
        BlockPos cockpit = findCockpit(area);
        if (cockpit == null) {
            player.sendOverlayMessage(Component.translatable("message.spacers.gantry.no_cockpit"));
            return null;
        }
        try {
            return Shipyard.collect((ServerLevel) level, cockpit, player, area);
        } catch (CommandSyntaxException e) {
            player.sendOverlayMessage(Component.translatable("message.spacers.ship_not_assembled", ComponentUtils.fromMessage(e.getRawMessage())));
            return null;
        }
    }

    /**
     * Sends the player the hologram and the ship's figures for the check screen: mass, upward thrust and weight in this
     * world, fuel for its engines, power stored.
     */
    private void preview(ServerPlayer player, Set<BlockPos> blocks, BoundingBox area) {
        Set<BlockPos> ground = new HashSet<>(), cut = new HashSet<>();
        double mass = 0, lift = 0;
        int fuel = 0;
        Set<Fluid> burnt = new HashSet<>();
        for (BlockPos p : blocks) {
            BlockState state = level.getBlockState(p);
            mass += ShipPhysics.density(state);
            if (state.getBlock() instanceof EngineBlock e) {
                burnt.add(e.fuel.get());
                if (state.getValue(EngineBlock.FACING) == Direction.DOWN) lift += e.thrust; // nozzle down pushes up
            }
            for (Direction d : Direction.values()) {
                BlockPos n = p.relative(d);
                BlockState ns = level.getBlockState(n);
                if (blocks.contains(n) || ns.isAir() || ns.getBlock() instanceof LiquidBlock || ns.is(Content.GANTRY_RAIL.get()) || ns.is(Content.GANTRY.get())) continue;
                if (!area.isInside(n)) cut.add(n.immutable());
                else if (ns.is(Shipyard.TERRAIN)) ground.add(n.immutable());
            }
        }
        for (BlockPos p : blocks)
            if (level.getBlockEntity(p) instanceof FuelTankBlockEntity t && burnt.contains(t.tank.getResource(0).getFluid())) fuel += t.fuel();
        PacketDistributor.sendToPlayer(player, new GantryPreviewPayload(worldPosition, List.copyOf(blocks), List.copyOf(ground), List.copyOf(cut),
                (float) mass, (float) lift, (float) (mass * ShipPhysics.gravity(level)), fuel, (int) energy.getAmountAsLong(), !burnt.isEmpty(), false, 0));
    }

    private void enter(int s) {
        slice = s;
        sliceBlocks = counts[s];
        sliceTicks = sliceBlocks == 0 ? 5 : cutting ? 10 + sliceBlocks / 8 : 20 + sliceBlocks / 4;
        sync();
    }

    private void sync() {
        setChanged();
        level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
    }

    static void serverTick(Level level, BlockPos pos, BlockState state, GantryBlockEntity be) {
        switch (be.phase) {
            case IDLE -> {
                if ((level.getGameTime() + pos.hashCode()) % 20 == 0 && be.detect()) be.sync();
            }
            case RAISE -> {
                be.motor(level);
                if (++be.ticks >= MOVE_TICKS) {
                    be.phase = WELD;
                    be.ticks = 0;
                    be.sync();
                }
            }
            case WELD -> be.weld((ServerLevel) level);
            default -> {
                be.motor(level);
                if (++be.ticks >= MOVE_TICKS) {
                    be.phase = IDLE;
                    be.ticks = 0;
                    be.sync();
                }
            }
        }
    }

    /** The bridge drives (raising, returning): its motor, a one-second clip played again each second. */
    private void motor(Level level) {
        Vec3 t = torch(0);
        if (ticks % 20 == 0) level.playSound(null, t.x, t.y, t.z, Content.GANTRY_MOTOR_SOUND.get(), SoundSource.BLOCKS, 0.7f, 1);
    }

    private void weld(ServerLevel level) {
        int cost = Mth.positiveCeilDiv(sliceBlocks * (cutting ? CUT_COST : COST), sliceTicks);
        int stored = (int) energy.getAmountAsLong();
        boolean on = stored >= cost;
        if (on) energy.set(stored - cost);
        if (on != powered) {
            powered = on;
            sync();
        }
        if (!on) return;
        if (sliceBlocks > 0 && ticks % 6 == 0) {
            Vec3 t = torch(0);
            level.playSound(null, t.x, t.y, t.z, Content.WELD_SOUND.get(), SoundSource.BLOCKS, 0.5f, 0.9f + level.getRandom().nextFloat() * 0.2f);
        }
        if (++ticks < sliceTicks) return;
        ticks = 0;
        if (slice != (cutting ? firstSlice : lastSlice)) {
            enter(cutting ? slice - 1 : slice + 1);
            return;
        }
        if (cutting) cut(level);
        else if (plating) plate(level);
        else finish(level);
    }

    /** Welding done: moves the ship (as it stands now) into the shipyard and sends the bridge back. */
    private void finish(ServerLevel level) {
        ServerPlayer player = starter == null ? null : level.getServer().getPlayerList().getPlayer(starter);
        Component message;
        detect();
        BlockPos cockpit = span == 0 ? null : findCockpit(area());
        if (cockpit == null) {
            message = Component.translatable(span == 0 ? "message.spacers.gantry.no_rails" : "message.spacers.gantry.no_cockpit");
        } else {
            try {
                Ship ship = Shipyard.assemble(level, Shipyard.collect(level, cockpit, player, area()));
                message = Component.translatable("message.spacers.ship_assembled", ship.plot());
                level.playSound(null, worldPosition, SoundEvents.ANVIL_USE, SoundSource.BLOCKS, 0.6f, 0.8f);
            } catch (CommandSyntaxException e) {
                message = Component.translatable("message.spacers.ship_not_assembled", ComponentUtils.fromMessage(e.getRawMessage()));
            }
        }
        if (player != null) player.sendOverlayMessage(message);
        phase = RETURN;
        ticks = 0;
        sync();
    }

    /** Cutting done: puts the held ship back as blocks and sends the bridge back. */
    private void cut(ServerLevel level) {
        ServerPlayer player = starter == null ? null : level.getServer().getPlayerList().getPlayer(starter);
        ShipyardData data = ShipyardData.get(level);
        Ship ship = data.get(plot);
        Component message;
        if (ship == null) message = Component.translatable("message.spacers.gantry.ship_gone");
        else {
            try {
                Shipyard.disassemble(level, ship);
                message = Component.translatable("message.spacers.gantry.cut_done");
                level.playSound(null, worldPosition, SoundEvents.ANVIL_USE, SoundSource.BLOCKS, 0.6f, 0.8f);
            } catch (CommandSyntaxException e) { // something landed in the way meanwhile
                data.put(ship.withHeld(false));
                message = Component.translatable("message.spacers.ship_not_disassembled", ComponentUtils.fromMessage(e.getRawMessage()));
            }
        }
        if (player != null) player.sendOverlayMessage(message);
        phase = RETURN;
        ticks = 0;
        sync();
    }

    /** Strengthened all over: every outer block it has now counts. */
    private void plate(ServerLevel level) {
        ServerPlayer player = starter == null ? null : level.getServer().getPlayerList().getPlayer(starter);
        ShipyardData data = ShipyardData.get(level);
        Ship ship = data.get(plot);
        if (ship == null) handBack();
        else {
            data.put(ship.withHeld(false).withPlated(Math.min(Reentry.hull(level, ship).size(), ship.plated() + titanium * PER_INGOT)));
            level.playSound(null, worldPosition, SoundEvents.ANVIL_USE, SoundSource.BLOCKS, 0.6f, 0.8f);
        }
        if (player != null) player.sendOverlayMessage(Component.translatable(ship == null ? "message.spacers.gantry.ship_gone" : "message.spacers.gantry.plated"));
        titanium = 0;
        phase = RETURN;
        ticks = 0;
        sync();
    }

    static void clientTick(Level level, BlockPos pos, BlockState state, GantryBlockEntity be) {
        if (be.phase == IDLE || be.phase == WELD && !be.powered) return;
        be.ticks++; // runs on between the server's updates
        be.prevReach = be.reach;
        be.reach += (be.welding() ? be.reachTarget(level) - be.reach : -be.reach) * 0.3f;
        if (be.welding()) {
            Vec3 t = be.torch(0);
            for (int i = 0; i < 3; i++)
                level.addParticle(ParticleTypes.ELECTRIC_SPARK, t.x, t.y, t.z, level.getRandom().nextGaussian() * 0.15, 0.1 + level.getRandom().nextFloat() * 0.15,
                        level.getRandom().nextGaussian() * 0.15);
            if (level.getRandom().nextInt(3) == 0) level.addParticle(ParticleTypes.SMALL_FLAME, t.x, t.y, t.z, 0, 0.02, 0);
        }
    }

    /** Reach that puts the torch tip just above the highest block under it, at most down to the rails' bottom. */
    private float reachTarget(Level level) {
        Vec3 tip = at(along(0), across(0), beam(0) + 1 - 51 / 16.0);
        double top = first().getY();
        for (BlockPos.MutableBlockPos p = BlockPos.containing(tip).mutable(); p.getY() >= top; p.move(0, -1, 0)) {
            VoxelShape shape = level.getBlockState(p).getShape(level, p);
            if (!shape.isEmpty() && p.getY() + shape.max(Direction.Axis.Y) <= tip.y) {
                top = p.getY() + shape.max(Direction.Axis.Y);
                break;
            }
        }
        // a ship between the rails is drawn from the shipyard: its top counts too
        Vec3 bottom = new Vec3(tip.x, first().getY(), tip.z);
        BlockHitResult ship = Shipyard.clip(level, new ClipContext(tip, bottom, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, CollisionContext.empty()),
                BlockHitResult.miss(bottom, Direction.UP, BlockPos.containing(bottom)), CollisionContext.empty());
        if (ship.getType() != HitResult.Type.MISS) top = Math.max(top, ship.getLocation().y);
        float max = beam(0) + 1 - 51 / 16f; // tip may come down to the rails' bottom
        return Mth.clamp((float) (tip.y - top) - 0.15f, 0, max);
    }

    /** Not parked: raising, welding or on the way back. */
    public boolean running() {
        return phase != IDLE;
    }

    boolean welding() {
        return phase == WELD && powered && sliceBlocks > 0;
    }

    private float eased(float partialTick) {
        float t = Mth.clamp((ticks + partialTick) / MOVE_TICKS, 0, 1);
        return t * t * (3 - 2 * t);
    }

    private float sliceProgress(float partialTick) {
        return Mth.clamp((ticks + (welding() ? partialTick : 0)) / sliceTicks, 0, 1);
    }

    /** Bridge centre along the rails, blocks behind the centre of the first rail. */
    public float along(float partialTick) {
        return switch (phase) {
            case RAISE -> Mth.lerp(eased(partialTick), 0, cutting ? lastSlice + 0.5f : firstSlice - 0.5f);
            case WELD -> cutting ? slice + 0.5f - sliceProgress(partialTick) : slice - 0.5f + sliceProgress(partialTick);
            case RETURN -> Mth.lerp(eased(partialTick), cutting ? firstSlice - 0.5f : lastSlice + 0.5f, 0);
            default -> 0;
        };
    }

    /** Bottom of the beam above the bottom of the rail blocks, blocks. */
    public float beam(float partialTick) {
        return switch (phase) {
            case RAISE -> Mth.lerp(eased(partialTick), IDLE_HEIGHT, height);
            case WELD -> height;
            case RETURN -> Mth.lerp(eased(partialTick), height, IDLE_HEIGHT);
            default -> IDLE_HEIGHT;
        };
    }

    /** Trolley position from the controller's rail towards the other, blocks (signed like {@link #span}). */
    public float across(float partialTick) {
        if (phase != WELD) return span / 2f;
        float f = sliceProgress(partialTick);
        float pingPong = f < 0.5f ? 2 * f : 2 - 2 * f;
        return Integer.signum(span) * (1 + (Math.abs(span) - 2) * pingPong);
    }

    public SimpleEnergyHandler energy() {
        return energy;
    }

    public int span() {
        return span;
    }

    public int length() {
        return length;
    }

    /** World point at a place on the gantry: {@code along} rails, {@code across} towards the other row, {@code up} from the rail blocks' bottom. */
    public Vec3 at(double along, double across, double up) {
        Vec3 f = Vec3.atBottomCenterOf(first());
        return f.add(Vec3.atLowerCornerOf(back().getUnitVec3i()).scale(along)).add(Vec3.atLowerCornerOf(side().getUnitVec3i()).scale(across)).add(0, up, 0);
    }

    /** Tip of the welding torch: 51 px below the top of the beam (model gantry, bones arm and torch), pushed out by {@link #reach}. */
    Vec3 torch(float partialTick) {
        return at(along(partialTick), across(partialTick), beam(partialTick) + 1 - 51 / 16.0 - reach(partialTick));
    }

    /** How far the telescopic arm is pushed out, blocks (client). */
    public float reach(float partialTick) {
        return Mth.lerp(partialTick, prevReach, reach);
    }

    /** Everything the gantry may draw: rails, legs and beam at full height. */
    public AABB renderBox() {
        if (span == 0) return new AABB(worldPosition);
        return new AABB(Vec3.atLowerCornerOf(worldPosition), at(length, span, Math.max(height, IDLE_HEIGHT) + 2)).inflate(1);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<GantryBlockEntity>("run", 5, test -> welding() ? test.setAndContinue(RUN) : PlayState.STOP));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        energy.deserialize(in.childOrEmpty("energy"));
        span = in.getIntOr("span", 0);
        length = in.getIntOr("length", 0);
        height = in.getIntOr("height", IDLE_HEIGHT);
        phase = in.getIntOr("phase", IDLE);
        slice = in.getIntOr("slice", 0);
        firstSlice = in.getIntOr("first_slice", 0);
        lastSlice = in.getIntOr("last_slice", 0);
        ticks = in.getIntOr("ticks", 0);
        sliceTicks = Math.max(1, in.getIntOr("slice_ticks", 1));
        sliceBlocks = in.getIntOr("slice_blocks", 0);
        powered = in.getBooleanOr("powered", true);
        cutting = in.getBooleanOr("cutting", false);
        plot = in.getIntOr("plot", 0);
        plating = in.getBooleanOr("plating", false);
        titanium = in.getIntOr("titanium", 0);
        counts = in.getIntArray("counts").orElse(new int[0]);
        starter = in.read("starter", UUIDUtil.CODEC).orElse(null);
        // a run saved without its counts (should not happen) is dropped
        if (phase != IDLE && counts.length != length) phase = IDLE;
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        energy.serialize(out.child("energy"));
        out.putInt("span", span);
        out.putInt("length", length);
        out.putInt("height", height);
        out.putInt("phase", phase);
        out.putInt("slice", slice);
        out.putInt("first_slice", firstSlice);
        out.putInt("last_slice", lastSlice);
        out.putInt("ticks", ticks);
        out.putInt("slice_ticks", sliceTicks);
        out.putInt("slice_blocks", sliceBlocks);
        out.putBoolean("powered", powered);
        out.putBoolean("cutting", cutting);
        out.putInt("plot", plot);
        out.putBoolean("plating", plating);
        out.putInt("titanium", titanium);
        out.putIntArray("counts", counts);
        out.storeNullable("starter", UUIDUtil.CODEC, starter);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveCustomOnly(registries);
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
