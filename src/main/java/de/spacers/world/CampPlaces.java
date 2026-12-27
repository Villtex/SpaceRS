package de.spacers.world;

import java.util.List;

import de.spacers.SpaceRS;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.saveddata.maps.MapDecorationTypes;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;

/** What the six of the winter camp know of the world outside ({@code mob/Crew}): their old stations nobody has been to, the next vent with jump crystals. */
public final class CampPlaces {
    /** What somebody of the six says: a line and what goes into it. */
    @FunctionalInterface
    public interface Voice {
        Component says(String line, Object... with);
    }

    /** One of their stations, by its structure's name; where it stands. */
    private record Place(String id, String body, int x, int z) {}

    /** In the order they left them. */
    private static final List<Place> STATIONS = List.of(new Place("jupiter_refinery", "jupiter", 0, 9_200), new Place("europa_station", "europa", EuropaTerrain.STATION_X, EuropaTerrain.STATION_Z),
            new Place("io_observatory", "io", IoTerrain.WARD_X, IoTerrain.WARD_Z), new Place("listening_post", "ganymede", GanymedeTerrain.POST_X, GanymedeTerrain.POST_Z),
            new Place("harbour", "titan", TitanTerrain.HARBOUR_X, TitanTerrain.HARBOUR_Z), new Place("saturn_skeleton", "saturn", (int) SaturnAir.HEX_X, (int) SaturnAir.HEX_Z),
            new Place("drift_station", "neptune", NeptuneIce.STATION_X, NeptuneIce.STATION_Z));
    /** Vents are looked for this far round, blocks. */
    private static final double VENTS = 6_000;

    private CampPlaces() {}

    public static Component direction(double dx, double dz) {
        return Component.translatable("direction.spacers." + SonarBlock.octant(dx, dz));
    }

    /** Whether anybody has ever been there: its chunk exists. */
    private static boolean visited(ServerLevel level, int x, int z) {
        ChunkPos at = ChunkPos.containing(new BlockPos(x, 0, z));
        return level.getChunkSource().getChunkNow(at.x(), at.z()) != null || level.getChunkSource().chunkMap.read(at).join().isPresent();
    }

    /** Jana draws the first of their stations that nobody has been to into a map. */
    public static boolean chart(ServerLevel level, ServerPlayer p, Voice jana) {
        for (Place s : STATIONS) {
            ServerLevel there = level.getServer().getLevel(ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, s.body)));
            if (there == null || visited(there, s.x, s.z)) continue;
            Component name = Component.translatable("place.spacers." + s.id);
            ItemStack map = MapItem.create(there, s.x, s.z, (byte) 2, true, true);
            MapItemSavedData.addTargetDecoration(map, new BlockPos(s.x, 0, s.z), "+", MapDecorationTypes.RED_X);
            map.set(DataComponents.ITEM_NAME, Component.translatable("item.spacers.camp_map", name));
            p.sendSystemMessage(jana.says("chart", name, Component.translatable("body.spacers." + s.body), s.x, s.z));
            p.getInventory().placeItemBackInInventory(map, net.minecraft.util.Prediction.SERVER_ONLY);
            return true;
        }
        p.sendSystemMessage(jana.says("nothing"));
        return false;
    }

    /** Ines names the nearest vent with jump crystals nobody has been to. */
    public static boolean vent(ServerLevel level, ServerPlayer p, Voice ines) {
        for (TritonGeysers.Vent v : TritonGeysers.dead(p.getX(), p.getZ(), VENTS)) {
            if (visited(level, (int) v.x(), (int) v.z()) && !holds(level, v)) continue;
            double dx = v.x() - p.getX(), dz = v.z() - p.getZ();
            p.sendSystemMessage(ines.says("vent", (int) Math.hypot(dx, dz), direction(dx, dz), (int) v.x(), (int) v.z()));
            return true;
        }
        p.sendSystemMessage(ines.says("nothing"));
        return false;
    }

    /** Whether crystals still stand in a vent that is loaded; one that is not and where somebody has been counts as empty. */
    private static boolean holds(ServerLevel level, TritonGeysers.Vent v) {
        BlockPos at = BlockPos.containing(v.x(), TritonGeysers.GROUND, v.z());
        if (!level.isLoaded(at)) return false;
        for (BlockPos p : BlockPos.betweenClosed(at.offset(-8, -16, -8), at.offset(8, 0, 8))) if (level.isLoaded(p) && level.getBlockState(p).is(de.spacers.Content.JUMP_CRYSTAL_CLUSTER.get())) return true;
        return false;
    }

    /** Whether somebody helped themselves to Pavel's stores before he woke. */
    public static boolean robbed(ServerLevel level, BlockPos camp) {
        return level.getBlockEntity(camp.offset(2, WinterCampLayout.FEET, -24)) instanceof RandomizableContainer chest && chest.getLootTable() == null;
    }
}
