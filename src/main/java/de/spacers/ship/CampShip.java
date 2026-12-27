package de.spacers.ship;

import org.joml.Quaterniond;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.world.CampShipLayout;
import de.spacers.world.CampShipLayout.Kind;
import de.spacers.world.GhostShipLayout;
import de.spacers.world.WinterCampLayout;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.Vec3;

/**
 * The ship the six came to Triton with (docs/planeten/triton-winterlager.md, "Das Schiff freitauen"): a real ship, held where it sank, its bow out of the ice. Once all six are awake
 * and {@link #FIRES} warm things burn on the ice over it, the ice goes, the gas lifts it out and lays it down on new ice: from then on it is whose helm it is. The camp's console
 * looks after it ({@code world/CampConsoleBlock}); between the seconds it moves by itself.
 */
public final class CampShip extends SavedData {
    private static final int NEW = 0, SUNK = 1, RISES = 2, FREE = 3;
    private static final SavedDataType<CampShip> TYPE = new SavedDataType<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "camp_ship"), () -> new CampShip(-1, NEW, 0),
            RecordCodecBuilder.create(i -> i.group(Codec.INT.fieldOf("plot").forGetter(c -> c.plot), Codec.INT.fieldOf("state").forGetter(c -> c.state), Codec.INT.fieldOf("risen").forGetter(c -> c.risen)).apply(i, CampShip::new)), null);
    /** Warm things it takes; ticks until it is out. */
    public static final int FIRES = 8, RISE = 900;
    /** How it lies in the ice: degrees its bow points up, how deep its middle is. */
    private static final double TILT = 47, DEEP = 2.2;

    /** Its plot while it is the camp's, else -1; what has become of it; ticks it has been rising. */
    private int plot, state, risen;
    /** Warm things on the ice when somebody last counted; not saved. */
    private int fires;

    private CampShip(int plot, int state, int risen) {
        this.plot = plot;
        this.state = state;
        this.risen = risen;
    }

    private static CampShip of(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(TYPE);
    }

    /** Once a second from the console of the camp at {@code camp}; {@code awake}: all six. */
    public static void look(ServerLevel level, BlockPos camp, boolean awake) {
        CampShip c = of(level);
        ShipyardData data = ShipyardData.get(level);
        if (c.state == NEW) {
            if (!level.getBlockState(camp.offset(WinterCampLayout.PIT_X, -1, WinterCampLayout.PIT_Z)).is(Content.CLEAR_NITROGEN_ICE.get())) return; // a console without a camp
            c.plot = build(level, data, pose(camp, 0)).plot();
            c.state = SUNK;
            c.setDirty();
        }
        if (c.state == SUNK && awake) {
            c.fires = 0;
            for (BlockPos p : pit(camp, -3, 2)) if (level.getBlockState(p).getLightEmission() >= 12) c.fires++;
            if (c.fires < FIRES) return;
            c.state = RISES;
            c.setDirty();
            level.playSound(null, camp.offset(WinterCampLayout.PIT_X, 0, WinterCampLayout.PIT_Z), SoundEvents.GLASS_BREAK, SoundSource.BLOCKS, 4, 0.4f);
        }
        if (c.state == RISES) c.melt(level, camp);
    }

    private static Iterable<BlockPos> pit(BlockPos camp, int from, int to) {
        BlockPos mid = camp.offset(WinterCampLayout.PIT_X, 0, WinterCampLayout.PIT_Z);
        return BlockPos.betweenClosed(mid.offset(-15, from, -10), mid.offset(15, to, 10));
    }

    /** A second's worth of the ice goes off as gas; the last of it freezes again under the ship. */
    private void melt(ServerLevel level, BlockPos camp) {
        double from = (this.risen - 20) / (0.8 * RISE), to = this.risen >= RISE - 20 ? 2 : this.risen / (0.8 * RISE);
        for (BlockPos p : pit(camp, -16, -1)) {
            if (WinterCampLayout.kind(p.getX() - camp.getX(), p.getY() - camp.getY(), p.getZ() - camp.getZ()) != WinterCampLayout.Kind.CLEAR) continue;
            double when = WinterCampLayout.goes(p.getX() - camp.getX(), p.getY() - camp.getY(), p.getZ() - camp.getZ());
            if (to == 2) level.setBlock(p, Content.TRITON_ICE.get().defaultBlockState(), Block.UPDATE_ALL);
            else if (when >= from && when < to && level.getBlockState(p).is(Content.CLEAR_NITROGEN_ICE.get())) {
                level.setBlock(p, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
                if (level.getRandom().nextInt(6) == 0) level.sendParticles(ParticleTypes.CLOUD, true, true, p.getX() + 0.5, camp.getY() + 0.5, p.getZ() + 0.5, 3, 0.4, 0.3, 0.4, 0.12);
            }
        }
        BlockPos mid = camp.offset(WinterCampLayout.PIT_X, 0, WinterCampLayout.PIT_Z);
        level.playSound(null, mid, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 2, 0.5f);
    }

    /** Every tick, on every level: moves it while it rises. */
    static void tick(ServerLevel level, ShipyardData data) {
        CampShip c = level.getDataStorage().get(TYPE);
        if (c == null || c.plot < 0) return;
        Ship ship = data.get(c.plot);
        if (ship == null || c.state == FREE && data.controls.containsKey(c.plot)) { // taken, or taken apart: from now on a ship like any other
            if (ship != null) data.put(ship.withHeld(false));
            c.state = FREE;
            c.plot = -1;
            c.setDirty();
        } else if (c.state == RISES && level.isLoaded(BlockPos.containing(ship.pose().x(), ship.pose().y(), ship.pose().z()))) {
            BlockPos camp = BlockPos.containing(ship.pose().x(), 0, ship.pose().z()).offset(-WinterCampLayout.PIT_X, 0, -WinterCampLayout.PIT_Z);
            double y = ship.pose().y() - up(c.risen);
            c.risen++;
            data.put(ship.withPose(new Pose(ship.pose().x(), y + up(c.risen), ship.pose().z(), lie(c.risen))));
            c.setDirty();
            if (c.risen >= RISE + 20) {
                c.state = FREE;
                level.playSound(null, camp.getX() + WinterCampLayout.PIT_X, ship.pose().y(), camp.getZ() + WinterCampLayout.PIT_Z, SoundEvents.IRON_GOLEM_REPAIR, SoundSource.BLOCKS, 3, 0.6f);
            }
        }
    }

    /** How far it has come out after so many ticks, 0 to 1: slow at first and slow at the end. */
    private static double share(int risen) {
        double t = Math.clamp((risen - 0.15 * RISE) / (0.85 * RISE), 0, 1);
        return t * t * (3 - 2 * t);
    }

    /** Height of its middle over the ice: at last its skids stand on it. */
    private static double up(int risen) {
        double t = share(risen);
        return -DEEP + (DEEP + CampShipLayout.DOWN + 0.5) * t + 3 * Math.sin(Math.PI * t);
    }

    /** Its bow to the west, at the house, and up out of the ice. */
    private static Quaterniond lie(int risen) {
        return new Quaterniond().rotationY(Math.PI).rotateZ(Math.toRadians(TILT * (1 - share(risen))));
    }

    private static Pose pose(BlockPos camp, int risen) {
        return new Pose(camp.getX() + WinterCampLayout.PIT_X + 0.5, camp.getY() + up(risen), camp.getZ() + WinterCampLayout.PIT_Z + 0.5, lie(risen));
    }

    /** What the console says about it once everybody is awake. */
    public static Component report(ServerLevel level) {
        CampShip c = of(level);
        return Component.translatable("block.spacers.camp_console.ship." + (c.state == RISES ? "rises" : c.state == FREE ? c.plot < 0 ? "gone" : "free" : "sunk"), c.fires, FIRES, Math.min(100, 100 * c.risen / RISE));
    }

    static Ship build(ServerLevel level, ShipyardData data, Pose pose) {
        return GhostShip.raise(level, data, pose, new Vec3i(CampShipLayout.AFT, -CampShipLayout.DOWN, -CampShipLayout.SIDE), new Vec3i(CampShipLayout.FORE, CampShipLayout.UP, CampShipLayout.SIDE), new GhostShip.Plan() {
            @Override
            public BlockState state(int u, int y, int w) {
                return CampShip.state(CampShipLayout.kind(u, y, w), w);
            }

            @Override
            public void fit(ServerLevel level, BlockPos p, int u, int y, int w) {
                if (CampShipLayout.kind(u, y, w) != Kind.CHEST) return;
                ResourceKey<LootTable> loot = ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/camp_ship"));
                RandomizableContainer.setBlockEntityLootTable(level, level.getRandom(), p.immutable(), loot);
            }

            @Override
            public int[] trim(double u, double y, double w) {
                return GhostShipLayout.trim(CampShipLayout.BALLAST, CampShipLayout.LIFT_AT, CampShipLayout.PUSH_AT, u, y, w);
            }
        }, CampShipLayout.BALLAST, CampShipLayout.LIFT_AT, CampShipLayout.PUSH_AT);
    }

    private static BlockState state(Kind k, int w) {
        return switch (k) {
            case NONE, AIR -> Blocks.AIR.defaultBlockState();
            case HULL -> Content.TITANIUM_HULL.get().defaultBlockState();
            case BAND -> Blocks.CONCRETE.red().defaultBlockState();
            case WHITE -> Blocks.CONCRETE.white().defaultBlockState();
            case DARK -> Blocks.CONCRETE.gray().defaultBlockState();
            case GLASS -> Blocks.GLASS.defaultBlockState();
            case FLOOR -> Blocks.SPRUCE_PLANKS.defaultBlockState();
            case SKID -> Blocks.STRIPPED_DARK_OAK_WOOD.defaultBlockState();
            case HELM, WHEEL -> Content.COCKPIT.get().defaultBlockState().setValue(CockpitBlock.FACING, Direction.EAST);
            case NAV -> Content.NAV_COMPUTER.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.WEST);
            case SEAT -> Blocks.DARK_OAK_STAIRS.defaultBlockState().setValue(StairBlock.FACING, Direction.WEST);
            case BED_FOOT, BED_HEAD -> Blocks.BED.cyan().defaultBlockState().setValue(BedBlock.FACING, Direction.EAST).setValue(BedBlock.PART, k == Kind.BED_FOOT ? BedPart.FOOT : BedPart.HEAD);
            case BARREL -> Blocks.BARREL.defaultBlockState().setValue(BlockStateProperties.FACING, Direction.UP);
            case CHEST -> Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, Direction.SOUTH);
            case POT -> Blocks.DECORATED_POT.defaultBlockState();
            case LIGHT -> Blocks.OCHRE_FROGLIGHT.defaultBlockState();
            case TANK -> Content.TITANIUM_FUEL_TANK.get().defaultBlockState();
            case DOOR_LOWER, DOOR_UPPER -> Content.PRESSURE_DOOR.get().defaultBlockState().setValue(DoorBlock.FACING, Direction.NORTH).setValue(DoorBlock.HALF, k == Kind.DOOR_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
            case ENGINE_DOWN -> engine(Direction.DOWN);
            case ENGINE_AFT -> engine(Direction.WEST);
            case ENGINE_FORE -> engine(Direction.EAST);
            case ENGINE_PORT -> engine(Direction.NORTH);
            case ENGINE_STARBOARD -> engine(Direction.SOUTH);
        };
    }

    /** Its nozzle points to {@code nozzle}. */
    private static BlockState engine(Direction nozzle) {
        return Content.CARBON_ENGINE.get().defaultBlockState().setValue(EngineBlock.FACING, nozzle);
    }
}
