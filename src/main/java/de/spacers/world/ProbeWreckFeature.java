package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.storage.loot.LootTable;

/** Feature {@code spacers:probe_wreck}: a crashed probe on Phobos or Deimos with a chest of spare parts. Stays within 8 blocks of the origin. */
public record ProbeWreckFeature() implements Feature {
    public static final MapCodec<ProbeWreckFeature> CODEC = MapCodec.unit(new ProbeWreckFeature());
    static final ResourceKey<LootTable> LOOT = ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/probe_wreck"));

    @Override
    public MapCodec<ProbeWreckFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        int ox = origin.getX(), oz = origin.getZ();
        int ground = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, ox, oz);
        BlockState casing = Content.MACHINE_CASING.get().defaultBlockState(), glass = Blocks.STAINED_GLASS.blue().defaultBlockState();
        BlockState bars = Blocks.IRON_BARS.defaultBlockState(), air = Blocks.AIR.defaultBlockState();
        BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();

        // hull 3 x 3 x 4 (x 3, y 3, z 4), the east side sunk one block deeper
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 4; z++) {
                int base = ground - (x == 2 ? 1 : 0);
                for (int y = 0; y < 3; y++) {
                    boolean inner = x == 1 && y == 1 && z == 1; // chest cell
                    if (!inner && random.nextInt(4) == 0) continue;
                    level.setBlock(at.set(ox + x, base + y, oz + z), casing, 2);
                }
            }
        }
        at.set(ox + 1, ground + 1, oz + 1);
        level.setBlock(at, Blocks.CHEST.defaultBlockState(), 2);
        RandomizableContainer.setBlockEntityLootTable(level, random, at, LOOT);

        // solar wing on the west side, standing up; the other one broke off and lies flat in the dust
        for (int z = 0; z < 5; z++) {
            for (int y = 0; y < 2; y++) {
                if (random.nextInt(5) != 0) level.setBlock(at.set(ox - 1, ground + y, oz - 1 + z), glass, 2);
            }
        }
        int fx = ox + 5 + random.nextInt(3);
        for (int x = 0; x < 2; x++) {
            for (int z = 0; z < 5; z++) {
                if (random.nextInt(5) != 0) level.setBlock(at.set(fx + x, ground, oz + z), glass, 2);
            }
        }

        // antenna mast on top of the hull, bent over at the end
        for (int y = 0; y < 3; y++) level.setBlock(at.set(ox + 1, ground + 3 + y, oz + 2), bars, 2);
        level.setBlock(at.set(ox + 1, ground + 6, oz + 2), Blocks.LIGHTNING_ROD.weathering().unaffected().defaultBlockState(), 2);

        // drag mark behind the hull: 2 wide, 1 deep, 6 to 8 long
        int len = 6 + random.nextInt(3); // 8 blocks is the reach limit
        for (int z = 1; z <= len; z++) {
            for (int x = 0; x < 2; x++) {
                int zz = oz - z;
                int top = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, ox + 1 + x, zz) - 1;
                level.setBlock(at.set(ox + 1 + x, top, zz), air, 2);
            }
        }
        return true;
    }
}
