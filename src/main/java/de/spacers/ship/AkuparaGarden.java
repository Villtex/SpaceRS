package de.spacers.ship;

import java.util.List;

import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

import com.mojang.serialization.Codec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.world.AkuparaLayout;
import de.spacers.world.AkuparaLayout.Kind;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.phys.Vec3;

/**
 * The garden on the back of the tortoise Akupara on Triton (docs/planeten/triton-kreaturen.md, Teil 13zz15): its shell and all that grows on it are the blocks of a ship that only goes
 * where she goes ({@code mob/Akupara}), so that one can stand, plant and build there while she walks. There is one in a world.
 */
public final class AkuparaGarden extends SavedData {
    private static final SavedDataType<AkuparaGarden> TYPE = new SavedDataType<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "akupara"), () -> new AkuparaGarden(-1),
            Codec.INT.fieldOf("plot").codec().xmap(AkuparaGarden::new, g -> g.plot), null);

    /** Its plot, -1 while there is none yet, -2 when it is gone for good. */
    private int plot;

    private AkuparaGarden(int plot) {
        this.plot = plot;
    }

    /** Whether she has never been seen in this world. */
    public static boolean unborn(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(TYPE).plot == -1;
    }

    /** Lays the garden out over the ice at {@code feet}; its plot. */
    public static int create(ServerLevel level, Vec3 feet, float yaw) {
        Ship ship = GhostShip.raise(level, ShipyardData.get(level), new Pose(feet.x, feet.y + AkuparaLayout.LEGS, feet.z, yaw), new Vec3i(-AkuparaLayout.SIDE, -AkuparaLayout.DOWN, -AkuparaLayout.AFT),
                new Vec3i(AkuparaLayout.SIDE, AkuparaLayout.UP, AkuparaLayout.FORE), new GhostShip.Plan() {
                    @Override
                    public BlockState state(int u, int y, int w) {
                        return AkuparaGarden.state(AkuparaLayout.kind(u, y, w));
                    }

                    @Override
                    public void fit(ServerLevel level, BlockPos p, int u, int y, int w) {}

                    @Override
                    public int[] trim(double u, double y, double w) {
                        return new int[0];
                    }
                }, List.of(), 0, 0);
        AkuparaGarden g = level.getDataStorage().computeIfAbsent(TYPE);
        if (g.plot == -1) g.plot = ship.plot();
        g.setDirty();
        return ship.plot();
    }

    public static @Nullable Ship get(ServerLevel level, int plot) {
        return ShipyardData.get(level).get(plot);
    }

    /** Walks on for a tick: {@code ahead} the way her head points and {@code up}, blocks, turning by {@code turn} degrees, clockwise. */
    public static void walk(ServerLevel level, Ship ship, double ahead, double up, double turn) {
        Vector3d f = ship.pose().rot().transform(new Vector3d(0, 0, ahead));
        Vec3 drift = new Vec3(f.x, up, f.z), spin = new Vec3(0, -turn, 0);
        if (!ship.drift().equals(drift) || !ship.spin().equals(spin)) ShipyardData.get(level).put(ship.withMotion(ship.pose(), spin, drift));
    }

    /** She is dead: the shell comes down and lies there. */
    public static void drop(ServerLevel level, int plot) {
        ShipyardData data = ShipyardData.get(level);
        Ship ship = data.get(plot);
        if (ship != null) data.put(ship.withMotion(ship.pose(), Vec3.ZERO, Vec3.ZERO).withHeld(false));
    }

    /** Whether there is warm air at {@code pos}: under the dome, whoever took a block out of it. */
    public static boolean shelters(ServerLevel level, Vec3 pos) {
        AkuparaGarden g = level.getDataStorage().get(TYPE);
        Ship ship = g == null || g.plot < 0 ? null : ShipyardData.get(level).get(g.plot);
        if (ship == null || pos.distanceToSqr(ship.pose().x(), ship.pose().y(), ship.pose().z()) > 100) return false;
        Vector3d p = ship.pose().toLocal(new Vector3d(pos.x, pos.y, pos.z));
        return AkuparaLayout.shelters(p.x, p.y, p.z);
    }

    private static BlockState state(Kind k) {
        return switch (k) {
            case NONE, AIR -> Blocks.AIR.defaultBlockState();
            case PLATE -> Blocks.DYED_TERRACOTTA.green().defaultBlockState();
            case SEAM -> Blocks.DYED_TERRACOTTA.brown().defaultBlockState();
            case MOSSY -> Blocks.MOSS_BLOCK.defaultBlockState();
            case DIRT -> Blocks.ROOTED_DIRT.defaultBlockState();
            case GRASS -> Blocks.GRASS_BLOCK.defaultBlockState();
            case FARMLAND -> Blocks.FARMLAND.defaultBlockState().setValue(FarmlandBlock.MOISTURE, 7);
            case WHEAT -> Blocks.WHEAT.defaultBlockState().setValue(CropBlock.AGE, 7);
            case WATER -> Blocks.WATER.defaultBlockState();
            case CLAY -> Blocks.CLAY.defaultBlockState();
            case ICE -> Content.CLEAR_NITROGEN_ICE.get().defaultBlockState();
            case LOG -> Blocks.OAK_LOG.defaultBlockState();
            case LEAVES -> Blocks.AZALEA_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true);
            case BLOSSOM -> Blocks.FLOWERING_AZALEA_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true);
            case LANTERN -> Blocks.SOUL_LANTERN.defaultBlockState().setValue(LanternBlock.HANGING, true); // light 10: the dome does not stand more
            case SHORT_GRASS -> Blocks.SHORT_GRASS.defaultBlockState();
            case FLOWER -> Blocks.OXEYE_DAISY.defaultBlockState();
            case REED -> Blocks.SUGAR_CANE.defaultBlockState();
        };
    }
}
