package de.spacers.life;

import java.util.ArrayDeque;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import de.spacers.Content;
import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;

/**
 * Needs {@link #USE} FE a second ({@link #energy}, filled by solar panels next to it; a full buffer lasts a whole night).
 * The room of an oxygen generator: everything reachable from its sides through blocks that do not {@link #seals seal},
 * found again every second. Bigger than {@link #MAX_ROOM} or reaching unloaded chunks = it leaks, no air.
 * On a ship the room lies in the shipyard; positions in the world are turned into the shipyard to test them.
 */
public class OxygenGeneratorBlockEntity extends BlockEntity {
    /** NeoForge and Fabric share the c: tags; no constant of either loader. */
    private static final TagKey<Block> GLASS_PANES = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("c", "glass_panes"));
    static final int MAX_ROOM = 2000, USE = 100;

    public final SimpleEnergyHandler energy = new SimpleEnergyHandler(100_000, 200, 0) {
        @Override
        protected void onEnergyChanged(int previous) {
            setChanged();
        }
    };
    /** Generators of all server levels whose chunks are loaded. */
    private static final Set<OxygenGeneratorBlockEntity> LOADED = ConcurrentHashMap.newKeySet();

    private LongOpenHashSet room = new LongOpenHashSet();
    /** Not filled yet: fill at once, so a room carried along (ship assembled or moved) has no gap without air. */
    private boolean fresh = true;

    public OxygenGeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(Content.OXYGEN_GENERATOR_BE.get(), pos, state);
    }

    @Override
    public void onLoad() {
        if (level instanceof ServerLevel) LOADED.add(this);
    }

    @Override
    public void setRemoved() {
        LOADED.remove(this);
        super.setRemoved();
    }

    @Override
    public void onChunkUnloaded() {
        LOADED.remove(this);
    }

    static void tick(Level level, BlockPos pos, BlockState state, OxygenGeneratorBlockEntity be) {
        if (!be.fresh && (level.getGameTime() + pos.hashCode()) % Air.SECOND != 0) return;
        be.fresh = false;
        int e = (int) be.energy.getAmountAsLong();
        be.room = e < USE ? new LongOpenHashSet() : room(level, pos);
        if (e >= USE) be.energy.set(e - USE);
        // runs once a second, the hiss lasts two
        if (e >= USE && (level.getGameTime() + pos.hashCode()) / Air.SECOND % 2 == 0)
            level.playSound(null, pos, Content.OXYGEN_GENERATOR_SOUND.get(), SoundSource.BLOCKS, 0.5f, 1);
        boolean sealed = !be.room.isEmpty();
        if (state.getValue(OxygenGeneratorBlock.SEALED) != sealed) level.setBlock(pos, state.setValue(OxygenGeneratorBlock.SEALED, sealed), 3);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        energy.deserialize(in);
    }

    /** Broken, it keeps its charge in the dropped item (loot copy_components). */
    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (energy.getAmountAsLong() > 0) b.set(Content.STORED_ENERGY.get(), (int) energy.getAmountAsLong());
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        energy.set(in.getOrDefault(Content.STORED_ENERGY.get(), 0));
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        energy.serialize(out);
    }

    /** The sealed room around {@code start}; empty if it leaks. */
    static LongOpenHashSet room(Level level, BlockPos start) {
        LongOpenHashSet seen = new LongOpenHashSet();
        ArrayDeque<BlockPos> open = new ArrayDeque<>();
        open.add(start);
        while (!open.isEmpty()) {
            BlockPos p = open.poll();
            for (Direction d : Direction.values()) {
                BlockPos q = p.relative(d);
                if (q.equals(start) || seen.contains(q.asLong())) continue;
                if (!level.isLoaded(q)) return new LongOpenHashSet();
                if (seals(level, q) || d == Direction.DOWN && level.getFluidState(q).is(FluidTags.WATER)) continue; // air stays above a moon pool
                seen.add(q.asLong());
                if (seen.size() > MAX_ROOM) return new LongOpenHashSet();
                open.add(q);
            }
        }
        return seen;
    }

    /** Full collision blocks keep air in, and stairs, glass panes (user's wish) and closed pressure doors (airlocks, Teil 17p), whole block positions each. */
    static boolean seals(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return state.isCollisionShapeFullBlock(level, pos) || state.is(BlockTags.STAIRS) || state.is(GLASS_PANES)
                || state.is(Content.PRESSURE_DOOR) && !state.getValue(DoorBlock.OPEN);
    }

    /** Whether {@code pos} (in the world) lies in the sealed room of a generator in {@code level}, on a ship or not. */
    public static boolean inSealedRoom(ServerLevel level, Vec3 pos) {
        for (OxygenGeneratorBlockEntity be : LOADED) {
            if (be.level != level || be.room.isEmpty()) continue;
            Ship ship = Shipyard.shipAt(level, be.worldPosition.getX() + 0.5, be.worldPosition.getZ() + 0.5);
            Vec3 p = ship == null ? pos : ship.toYard(ship.pose(), pos);
            if (be.room.contains(BlockPos.containing(p).asLong())) return true;
        }
        return false;
    }
}
