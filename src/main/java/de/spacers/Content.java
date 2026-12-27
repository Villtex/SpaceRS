package de.spacers;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;

import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;

import de.spacers.platform.FluidSpec;
import de.spacers.platform.Platform;
import de.spacers.platform.Reg;
import de.spacers.platform.Registrar;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.FlowingFluid;

import de.spacers.life.OxygenGeneratorBlock;
import de.spacers.life.OxygenGeneratorBlockEntity;
import de.spacers.life.OxygenTankItem;
import de.spacers.life.SpaceSuitItem;
import de.spacers.power.BatteryBlock;
import de.spacers.power.BatteryBlockEntity;
import de.spacers.oil.GeneratorBlock;
import de.spacers.oil.GeneratorBlockEntity;
import de.spacers.oil.CrudeOilBlock;
import de.spacers.oil.SeismicBlockEntity;
import de.spacers.oil.GeothermalBlockEntity;
import net.minecraft.resources.Identifier;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.MapDecorations;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.saveddata.maps.MapDecorationType;
import de.spacers.oil.OilField;
import de.spacers.oil.PumpjackBlockEntity;
import de.spacers.oil.RefineryBlockEntity;
import de.spacers.oil.RigBlock;
import de.spacers.oil.RigBlockEntity;
import de.spacers.power.CableBlock;
import de.spacers.power.CasingBlock;
import de.spacers.power.BlueprintItem;
import de.spacers.power.Multiblock;
import de.spacers.power.ElectrolyzerMenu;
import de.spacers.power.ElectrolyzerBlockEntity;
import de.spacers.power.PortBlock;
import de.spacers.power.SolarPanelBlock;
import de.spacers.ship.CockpitBlock;
import de.spacers.ship.EngineBlock;
import de.spacers.ship.FuelTankBlock;
import de.spacers.ship.FuelTankBlockEntity;
import de.spacers.ship.HeatShieldBlock;
import de.spacers.ship.HeatShieldBlockEntity;
import de.spacers.ship.JumpDriveBlock;
import de.spacers.ship.JumpDriveBlockEntity;
import de.spacers.ship.NavComputerBlock;
import de.spacers.ship.NavComputerBlockEntity;
import de.spacers.ship.NavMenu;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import de.spacers.ship.Seat;
import de.spacers.mob.Colossus;
import de.spacers.mob.Core;
import de.spacers.mob.AshClump;
import de.spacers.mob.Ember;
import de.spacers.mob.MercuryMob;
import de.spacers.mob.CallistoMob;
import de.spacers.mob.EuropaMob;
import de.spacers.mob.GanymedeMob;
import de.spacers.mob.IoMob;
import de.spacers.mob.JupiterMob;
import de.spacers.mob.VenusMob;
import de.spacers.mob.DungeonMob;
import de.spacers.mob.Shard;
import de.spacers.world.BustBlock;
import de.spacers.world.CoreSummonerBlock;
import de.spacers.world.MagmaAltarBlock;
import de.spacers.world.MagmaChamberFeature;
import de.spacers.world.CoreTrophyBlock;
import de.spacers.world.SeleniteBlock;
import de.spacers.world.CraterDensity;
import de.spacers.world.FreighterWreck;
import de.spacers.world.VenusProbe;
import de.spacers.world.CloudStation;
import de.spacers.world.IceStation;
import de.spacers.world.LavaTube;
import de.spacers.world.SealBlock;
import de.spacers.world.MarsDensity;
import de.spacers.world.PhobosDensity;
import de.spacers.world.NearTubeFilter;
import de.spacers.world.PolarFilter;
import de.spacers.world.DustWebBlock;
import de.spacers.mob.MarsMob;
import de.spacers.mob.PhobosMob;
import de.spacers.mob.RingMob;
import de.spacers.mob.TitanMob;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import de.spacers.life.OxygenCandleItem;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.Unit;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColoredFallingBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.levelgen.feature.Feature;

/** Blocks, items, the fuel fluid, block entities and entities of SpaceRS. */
public final class Content {
    private static final Registrar.Blocks BLOCKS = new Registrar.Blocks();
    private static final Registrar.Items ITEMS = new Registrar.Items();
    private static final Registrar<Fluid> FLUIDS = new Registrar<>(Registries.FLUID);
    private static final Registrar<BlockEntityType<?>> BLOCK_ENTITIES = new Registrar<>(Registries.BLOCK_ENTITY_TYPE);
    private static final Registrar<MenuType<?>> MENUS = new Registrar<>(Registries.MENU);
    private static final Registrar<EntityType<?>> ENTITIES = new Registrar<>(Registries.ENTITY_TYPE);
    private static final Registrar<MapCodec<? extends DensityFunction>> DENSITY_FUNCTIONS = new Registrar<>(Registries.DENSITY_FUNCTION_TYPE);
    private static final Registrar<MapCodec<? extends net.minecraft.world.level.levelgen.material.rule.MaterialRule>> MATERIAL_RULES = new Registrar<>(Registries.MATERIAL_RULE_TYPE);
    private static final Registrar<MapCodec<? extends Feature>> FEATURE_TYPES = new Registrar<>(Registries.FEATURE_TYPE);
    private static final Registrar<MapCodec<? extends PlacementModifier>> PLACEMENT_MODIFIERS = new Registrar<>(Registries.PLACEMENT_MODIFIER_TYPE);
    private static final Registrar<StructureType<?>> STRUCTURE_TYPES = new Registrar<>(Registries.STRUCTURE_TYPE);
    private static final Registrar<StructurePieceType> STRUCTURE_PIECES = new Registrar<>(Registries.STRUCTURE_PIECE);
    private static final Registrar.Components COMPONENTS = new Registrar.Components();
    private static final Registrar<ParticleType<?>> PARTICLES = new Registrar<>(Registries.PARTICLE_TYPE);
    private static final Registrar<SoundEvent> SOUNDS = new Registrar<>(Registries.SOUND_EVENT);
    private static final Registrar<MapDecorationType> MAP_DECORATIONS = new Registrar<>(Registries.MAP_DECORATION_TYPE);
    private static final Registrar<CreativeModeTab> TABS = new Registrar<>(Registries.CREATIVE_MODE_TAB);

    private static BlockBehaviour.Properties metal() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3, 6).sound(SoundType.METAL).requiresCorrectToolForDrops();
    }

    public static final Reg<CockpitBlock> COCKPIT = BLOCKS.registerBlock("cockpit", CockpitBlock::new, () -> metal().noOcclusion());
    public static final Reg<NavComputerBlock> NAV_COMPUTER = BLOCKS.registerBlock("nav_computer", NavComputerBlock::new, () -> metal().noOcclusion());
    public static final Reg<JumpDriveBlock> JUMP_DRIVE = BLOCKS.registerBlock("jump_drive", JumpDriveBlock::new,
            () -> metal().noOcclusion().lightLevel(s -> s.getValue(BlockStateProperties.LIT) ? 12 : 0));
    // shipyard gantry (docs/ENTWURF.md 12, 07.12.2026); the truss is never placed, only its model is drawn as the bridge
    public static final Reg<de.spacers.ship.GantryBlock> GANTRY = BLOCKS.registerBlock("gantry", de.spacers.ship.GantryBlock::new, Content::metal);
    public static final Reg<de.spacers.ship.GantryRailBlock> GANTRY_RAIL = BLOCKS.registerBlock("gantry_rail", de.spacers.ship.GantryRailBlock::new,
            () -> metal().noOcclusion());
    public static final Reg<Block> GANTRY_TRUSS = BLOCKS.registerSimpleBlock("gantry_truss", () -> metal().noOcclusion().noLootTable());
    public static final Reg<Item> JUMP_CRYSTAL = ITEMS.registerSimpleItem("jump_crystal");
    public static final Reg<EngineBlock> ENGINE = BLOCKS.registerBlock("engine", p -> new EngineBlock(p, 200_000, 2, () -> Content.FUEL.get()), () -> metal().noOcclusion());
    public static final Reg<FuelTankBlock> FUEL_TANK = BLOCKS.registerBlock("fuel_tank", p -> new FuelTankBlock(p, 16_000), () -> metal().noOcclusion());
    // titanium tier (Teil 12c): 2.5× the thrust for 2× the fuel, 4× the tank; burns hydrogen (06.12.2026)
    public static final Reg<EngineBlock> TITANIUM_ENGINE = BLOCKS.registerBlock("titanium_engine",
            p -> new EngineBlock(p, 500_000, 4, () -> Content.HYDROGEN.get()), () -> metal().noOcclusion());
    public static final Reg<FuelTankBlock> TITANIUM_FUEL_TANK = BLOCKS.registerBlock("titanium_fuel_tank", p -> new FuelTankBlock(p, 64_000), () -> metal().noOcclusion());
    // carbon tier (Teil 13i, docs/planeten/merkur.md): 2× the titanium thrust for the same fuel
    public static final Reg<EngineBlock> CARBON_ENGINE = BLOCKS.registerBlock("carbon_engine",
            p -> new EngineBlock(p, 1_000_000, 4, () -> Content.HYDROGEN.get()), () -> metal().noOcclusion());
    // fusion tier (Teil 13zz7, docs/planeten/neptun.md): 3× the carbon thrust, burns deuterium and helium-3, a sixteenth as much
    public static final Reg<EngineBlock> FUSION_ENGINE = BLOCKS.registerBlock("fusion_engine",
            p -> new EngineBlock(p, 3_000_000, 0.25, () -> Content.FUSION_FUEL.get()), () -> metal().noOcclusion());
    // titanium building blocks (Teil 17p): ingot storage, a light hull plate (iron's strength, a quarter of its mass), an airtight door
    public static final Reg<Block> TITANIUM_BLOCK = BLOCKS.registerSimpleBlock("titanium_block",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Reg<Block> TITANIUM_HULL = BLOCKS.registerSimpleBlock("titanium_hull",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_LIGHT_GRAY));
    /** Ship block: on Jupiter it fills the ship's tanks with hydrogen while flying (ship/GasScoop, Teil 13v). */
    public static final Reg<Block> GAS_SCOOP = BLOCKS.registerSimpleBlock("gas_scoop", () -> metal());
    /** Opens by hand like a wooden door; the only door that keeps air in when closed (OxygenGeneratorBlockEntity.seals). */
    private static final BlockSetType TITANIUM = BlockSetType.register(new BlockSetType("spacers_titanium", true, false, false,
            BlockSetType.PressurePlateSensitivity.MOBS, SoundType.METAL, SoundEvents.IRON_DOOR_CLOSE, SoundEvents.IRON_DOOR_OPEN,
            SoundEvents.IRON_TRAPDOOR_CLOSE, SoundEvents.IRON_TRAPDOOR_OPEN, SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF,
            SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON));
    public static final Reg<DoorBlock> PRESSURE_DOOR = BLOCKS.registerBlock("pressure_door", p -> new DoorBlock(TITANIUM, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_DOOR).mapColor(MapColor.COLOR_LIGHT_GRAY));
    /** Ceramic tiles on a titanium frame: the body of the heat shield multiblock ({@link HeatShieldBlockEntity}). */
    public static final Reg<Block> HEAT_SHIELD = BLOCKS.registerSimpleBlock("heat_shield", () -> BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_BLACK).strength(3, 6).sound(SoundType.DEEPSLATE_TILES).requiresCorrectToolForDrops());
    public static final Reg<HeatShieldBlock> HEAT_SHIELD_CONTROLLER = BLOCKS.registerBlock("heat_shield_controller", HeatShieldBlock::new, Content::metal);
    public static final Reg<HeatShieldBlock.Emitter> HEAT_SHIELD_EMITTER = BLOCKS.registerBlock("heat_shield_emitter", HeatShieldBlock.Emitter::new,
            () -> metal().noOcclusion().lightLevel(s -> s.getValue(BlockStateProperties.LIT) ? 10 : 0));

    // moon surface (docs/planeten/mond.md)
    public static final Reg<Block> REGOLITH = BLOCKS.registerSimpleBlock("regolith",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).strength(0.5f).sound(SoundType.SAND));
    /** Dark top layer of the maria, so they look dark from above and from space (Teil 17o). */
    public static final Reg<Block> MARE_REGOLITH = BLOCKS.registerSimpleBlock("mare_regolith",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(0.5f).sound(SoundType.SAND));
    public static final Reg<Block> MOON_STONE = BLOCKS.registerSimpleBlock("moon_stone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.STONE));
    public static final Reg<Block> MARE_BASALT = BLOCKS.registerSimpleBlock("mare_basalt",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_GRAY));

    // moon resources (Teil 12c)
    public static final Reg<DropExperienceBlock> MOON_IRON_ORE = BLOCKS.registerBlock("moon_iron_ore",
            p -> new DropExperienceBlock(ConstantInt.of(0), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE));
    public static final Reg<DropExperienceBlock> ILMENITE_ORE = BLOCKS.registerBlock("ilmenite_ore",
            p -> new DropExperienceBlock(ConstantInt.of(0), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE).mapColor(MapColor.COLOR_GRAY));
    public static final Reg<DropExperienceBlock> HELIUM3_REGOLITH = BLOCKS.registerBlock("helium3_regolith",
            p -> new DropExperienceBlock(UniformInt.of(0, 2), p),
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).strength(0.6f).sound(SoundType.SAND));
    public static final Reg<Block> MOON_ICE = BLOCKS.registerSimpleBlock("moon_ice",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_ICE).strength(1.5f).requiresCorrectToolForDrops());
    // mars surface and resources (docs/planeten/mars.md, Teil 13a)
    public static final Reg<ColoredFallingBlock> MARS_SAND = BLOCKS.registerBlock("mars_sand", p -> new ColoredFallingBlock(new ColorRGBA(0xFFB5603A), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_SAND).mapColor(MapColor.TERRACOTTA_ORANGE));
    public static final Reg<ColoredFallingBlock> BASALT_SAND = BLOCKS.registerBlock("basalt_sand", p -> new ColoredFallingBlock(new ColorRGBA(0xFF3D3A3A), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.COLOR_BLACK));
    public static final Reg<Block> MARS_STONE = BLOCKS.registerSimpleBlock("mars_stone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.TERRACOTTA_RED));
    public static final Reg<Block> MARS_COBBLESTONE = BLOCKS.registerSimpleBlock("mars_cobblestone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE).mapColor(MapColor.TERRACOTTA_RED));
    public static final Reg<Block> MARS_BRICKS = BLOCKS.registerSimpleBlock("mars_bricks",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS).mapColor(MapColor.TERRACOTTA_RED));
    public static final Reg<Block> MARS_MUDSTONE = BLOCKS.registerSimpleBlock("mars_mudstone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.TERRACOTTA_YELLOW).strength(1.2f, 4));
    public static final Reg<Block> POLAR_ICE = BLOCKS.registerSimpleBlock("polar_ice",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_ICE).strength(1.5f).requiresCorrectToolForDrops());
    /** Frozen CO2: sublimates when broken (no drops), never melts. */
    public static final Reg<Block> DRY_ICE = BLOCKS.registerSimpleBlock("dry_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(0.8f).sound(SoundType.SNOW).noLootTable());
    public static final Reg<DropExperienceBlock> HEMATITE_ORE = BLOCKS.registerBlock("hematite_ore",
            p -> new DropExperienceBlock(ConstantInt.of(0), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE).mapColor(MapColor.TERRACOTTA_RED));
    public static final Reg<DropExperienceBlock> OLIVINE_ORE = BLOCKS.registerBlock("olivine_ore",
            p -> new DropExperienceBlock(UniformInt.of(2, 5), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.EMERALD_ORE).mapColor(MapColor.TERRACOTTA_RED));
    public static final Reg<DropExperienceBlock> PERCHLORATE_SAND = BLOCKS.registerBlock("perchlorate_sand",
            p -> new DropExperienceBlock(UniformInt.of(0, 1), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_SAND).mapColor(MapColor.TERRACOTTA_ORANGE));
    // phobos and deimos surface (docs/planeten/phobos.md, Teil 13d)
    public static final Reg<Block> PHOBOS_DUST = BLOCKS.registerSimpleBlock("phobos_dust",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BROWN).strength(0.5f).sound(SoundType.SAND));
    public static final Reg<Block> PHOBOS_BLUE_DUST = BLOCKS.registerSimpleBlock("phobos_blue_dust",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_CYAN).strength(0.5f).sound(SoundType.SAND));
    public static final Reg<Block> PHOBOS_STONE = BLOCKS.registerSimpleBlock("phobos_stone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BROWN));
    public static final Reg<DropExperienceBlock> CHONDRITE_ORE = BLOCKS.registerBlock("chondrite_ore",
            p -> new DropExperienceBlock(UniformInt.of(0, 2), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COAL_ORE).mapColor(MapColor.COLOR_BROWN));
    // mercury surface (docs/planeten/merkur.md, Teil 13h)
    public static final Reg<ColoredFallingBlock> MERCURY_DUST = BLOCKS.registerBlock("mercury_dust", p -> new ColoredFallingBlock(new ColorRGBA(0xFF5F5A55), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.TERRACOTTA_GRAY));
    public static final Reg<Block> MERCURY_STONE = BLOCKS.registerSimpleBlock("mercury_stone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.STONE));
    public static final Reg<Block> MERCURY_COBBLESTONE = BLOCKS.registerSimpleBlock("mercury_cobblestone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE).mapColor(MapColor.STONE));
    public static final Reg<Block> MERCURY_BRICKS = BLOCKS.registerSimpleBlock("mercury_bricks",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS).mapColor(MapColor.STONE));
    // europa: ice shell and sea floor (docs/planeten/europa.md, Teil 13zg); the ice is not slippery, the whole surface is made of it
    public static final Reg<Block> EUROPA_ICE = BLOCKS.registerSimpleBlock("europa_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(0.8f).sound(SoundType.GLASS));
    public static final Reg<Block> SALT_ICE = BLOCKS.registerSimpleBlock("salt_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_ORANGE).strength(0.8f).sound(SoundType.GLASS));
    public static final Reg<Block> SEAFLOOR_SILT = BLOCKS.registerSimpleBlock("seafloor_silt",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY).mapColor(MapColor.TERRACOTTA_GRAY));
    public static final Reg<de.spacers.world.SeafloorRockBlock> SEAFLOOR_ROCK = BLOCKS.registerBlock("seafloor_rock", de.spacers.world.SeafloorRockBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).lightLevel(s -> s.getValue(de.spacers.world.SeafloorRockBlock.VENT) ? 12 : 0));
    // callisto surface (docs/planeten/kallisto.md, Teil 13za)
    public static final Reg<ColoredFallingBlock> CALLISTO_DUST = BLOCKS.registerBlock("callisto_dust", p -> new ColoredFallingBlock(new ColorRGBA(0xFF3F3A35), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.TERRACOTTA_BLACK));
    public static final Reg<Block> ICE_ROCK = BLOCKS.registerSimpleBlock("ice_rock",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY));
    public static final Reg<Block> HOARFROST = BLOCKS.registerSimpleBlock("hoarfrost",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SNOW_BLOCK).mapColor(MapColor.SNOW));
    public static final Reg<Block> BASIN_ICE = BLOCKS.registerSimpleBlock("basin_ice",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.QUARTZ));
    // ganymede surface (docs/planeten/ganymed.md, Teil 13zd)
    public static final Reg<ColoredFallingBlock> GANYMEDE_DUST = BLOCKS.registerBlock("ganymede_dust", p -> new ColoredFallingBlock(new ColorRGBA(0xFFB4AB9C), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.WOOL));
    public static final Reg<ColoredFallingBlock> GANYMEDE_DARK_DUST = BLOCKS.registerBlock("ganymede_dark_dust", p -> new ColoredFallingBlock(new ColorRGBA(0xFF4A443D), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.TERRACOTTA_BROWN));
    public static final Reg<Block> GANYMEDE_ICE = BLOCKS.registerSimpleBlock("ganymede_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.ICE).strength(1.0f).sound(SoundType.GLASS));
    public static final Reg<Block> GANYMEDE_SMOOTH_ICE = BLOCKS.registerSimpleBlock("ganymede_smooth_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(0.8f).sound(SoundType.GLASS));
    public static final Reg<Block> GANYMEDE_ROCK = BLOCKS.registerSimpleBlock("ganymede_rock",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.TERRACOTTA_BROWN));
    // saturn's rings (docs/planeten/saturn.md, Teil 13zm); the dust does not fall: there is no down
    public static final Reg<Block> RING_ICE = BLOCKS.registerSimpleBlock("ring_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(0.8f).sound(SoundType.GLASS));
    public static final Reg<Block> DIRTY_RING_ICE = BLOCKS.registerSimpleBlock("dirty_ring_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(1.0f).sound(SoundType.GLASS));
    public static final Reg<Block> RING_DUST = BLOCKS.registerSimpleBlock("ring_dust",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(0.5f).sound(SoundType.SAND));
    // titan surface (docs/planeten/titan.md, Teil 13zq): only the sand falls
    public static final Reg<Block> TITAN_ICE_ROCK = BLOCKS.registerSimpleBlock("titan_ice_rock",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.TERRACOTTA_WHITE));
    public static final Reg<Block> TITAN_PEBBLES = BLOCKS.registerSimpleBlock("titan_pebbles",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GRAVEL).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY));
    public static final Reg<ColoredFallingBlock> ORGANIC_SAND = BLOCKS.registerBlock("organic_sand", p -> new ColoredFallingBlock(new ColorRGBA(0xFF4A2E1C), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.TERRACOTTA_BROWN));
    public static final Reg<Block> ORGANIC_SOIL = BLOCKS.registerSimpleBlock("organic_soil",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_ORANGE).strength(0.6f).sound(SoundType.PACKED_MUD));
    // triton (docs/planeten/triton.md, Teil 13zz11): warmth eats nitrogen ice, water ice and frozen lava keep
    public static final Reg<de.spacers.world.NitrogenIceBlock> NITROGEN_ICE = BLOCKS.registerBlock("nitrogen_ice", de.spacers.world.NitrogenIceBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).strength(0.6f).sound(SoundType.SNOW));
    public static final Reg<de.spacers.world.NitrogenIceBlock> CLEAR_NITROGEN_ICE = BLOCKS.registerBlock("clear_nitrogen_ice", de.spacers.world.NitrogenIceBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.ICE).strength(0.5f).friction(0.98f).sound(SoundType.GLASS).noOcclusion());
    public static final Reg<Block> TRITON_ICE = BLOCKS.registerSimpleBlock("triton_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_LIGHT_GRAY).strength(1.2f).sound(SoundType.GLASS));
    public static final Reg<Block> CRYOLAVA = BLOCKS.registerSimpleBlock("cryolava",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.ICE).strength(1.4f).sound(SoundType.GLASS));
    public static final Reg<Block> THOLIN_DUST = BLOCKS.registerSimpleBlock("tholin_dust",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLACK).strength(0.5f).sound(SoundType.SAND));
    /** In the throats of Triton's dead vents (Teil 13zz13); dim enough not to melt the ice they stand on. */
    public static final Reg<AmethystClusterBlock> JUMP_CRYSTAL_CLUSTER = BLOCKS.registerBlock("jump_crystal_cluster", p -> new AmethystClusterBlock(12, 10, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_CLUSTER).mapColor(MapColor.COLOR_BLUE).lightLevel(s -> 7));
    // uranus' core (docs/planeten/uranus.md, Teil 13zy)
    public static final Reg<de.spacers.world.BlackIceBlock> BLACK_ICE = BLOCKS.registerBlock("black_ice", de.spacers.world.BlackIceBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(2.8f).friction(0.989f).requiresCorrectToolForDrops().sound(SoundType.GLASS));
    public static final Reg<Block> CORE_ROCK = BLOCKS.registerSimpleBlock("core_rock",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).mapColor(MapColor.COLOR_BLACK));
    public static final Reg<ColoredFallingBlock> DIAMOND_GRIT = BLOCKS.registerBlock("diamond_grit", p -> new ColoredFallingBlock(new ColorRGBA(0xFFBEE6EE), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.DIAMOND));
    public static final Reg<Block> RAW_DIAMOND_CRYSTAL = BLOCKS.registerSimpleBlock("raw_diamond_crystal",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.DIAMOND).strength(4).requiresCorrectToolForDrops().sound(SoundType.AMETHYST));
    // the drift ice in Neptune's sea (docs/planeten/neptun.md, Teil 13zz6); heavy ice glimmers
    public static final Reg<Block> HOT_ICE = BLOCKS.registerSimpleBlock("hot_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.ICE).strength(1.2f).sound(SoundType.GLASS));
    public static final Reg<Block> HEAVY_ICE = BLOCKS.registerSimpleBlock("heavy_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).strength(2.5f).requiresCorrectToolForDrops().sound(SoundType.GLASS).lightLevel(s -> 7).emissiveRendering(s -> true));
    // io surface (docs/planeten/io.md, Teil 13zj): sulphur does not fall like sand, it would run into the lava lakes
    public static final Reg<Block> YELLOW_SULFUR = BLOCKS.registerSimpleBlock("yellow_sulfur",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).strength(0.5f).sound(SoundType.SAND));
    public static final Reg<Block> ORANGE_SULFUR = BLOCKS.registerSimpleBlock("orange_sulfur",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.5f).sound(SoundType.SAND));
    public static final Reg<Block> RED_SULFUR = BLOCKS.registerSimpleBlock("red_sulfur",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_RED).strength(0.5f).sound(SoundType.SAND));
    public static final Reg<Block> SULFUR_DIOXIDE_FROST = BLOCKS.registerSimpleBlock("sulfur_dioxide_frost",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SNOW_BLOCK).mapColor(MapColor.QUARTZ));
    public static final Reg<Block> IO_BASALT = BLOCKS.registerSimpleBlock("io_basalt",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).sound(SoundType.BASALT));
    public static final Reg<Block> GRAPHITE_STONE = BLOCKS.registerSimpleBlock("graphite_stone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK));
    public static final Reg<DropExperienceBlock> GRAPHITE_ORE = BLOCKS.registerBlock("graphite_ore",
            p -> new DropExperienceBlock(UniformInt.of(0, 2), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COAL_ORE).mapColor(MapColor.COLOR_BLACK));
    public static final Reg<ColoredFallingBlock> HOLLOW_DUST = BLOCKS.registerBlock("hollow_dust", p -> new ColoredFallingBlock(new ColorRGBA(0xFFC9D6E3), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.ICE));
    public static final Reg<ColoredFallingBlock> BRIGHT_ASH = BLOCKS.registerBlock("bright_ash", p -> new ColoredFallingBlock(new ColorRGBA(0xFFC9A68A), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.TERRACOTTA_WHITE));
    public static final Reg<Item> GRAPHITE = ITEMS.registerSimpleItem("graphite");
    // venus surface (docs/planeten/venus.md, Teil 13l)
    public static final Reg<ColoredFallingBlock> VENUS_DUST = BLOCKS.registerBlock("venus_dust", p -> new ColoredFallingBlock(new ColorRGBA(0xFF4A3528), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.TERRACOTTA_BROWN));
    public static final Reg<Block> VENUS_BASALT = BLOCKS.registerSimpleBlock("venus_basalt",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BROWN));
    public static final Reg<Block> VENUS_COBBLESTONE = BLOCKS.registerSimpleBlock("venus_cobblestone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE).mapColor(MapColor.COLOR_BROWN));
    public static final Reg<Block> VENUS_BRICKS = BLOCKS.registerSimpleBlock("venus_bricks",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS).mapColor(MapColor.COLOR_BROWN));
    public static final Reg<Block> SILICA_ROCK = BLOCKS.registerSimpleBlock("silica_rock",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.SAND));
    public static final Reg<Block> METAL_FROST = BLOCKS.registerSimpleBlock("metal_frost",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1.0f).sound(SoundType.CHAIN).mapColor(MapColor.METAL));
    public static final Reg<DropExperienceBlock> TELLURIUM_ORE = BLOCKS.registerBlock("tellurium_ore",
            p -> new DropExperienceBlock(UniformInt.of(1, 3), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE).mapColor(MapColor.METAL));
    public static final Reg<DropExperienceBlock> SULFUR_CRUST = BLOCKS.registerBlock("sulfur_crust",
            p -> new DropExperienceBlock(UniformInt.of(0, 1), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1.0f).mapColor(MapColor.COLOR_YELLOW));
    public static final Reg<de.spacers.world.AcidVentBlock> ACID_VENT = BLOCKS.registerBlock("acid_vent", de.spacers.world.AcidVentBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1.5f).mapColor(MapColor.COLOR_YELLOW));
    // Cleopatra crater (docs/planeten/venus-kreaturen.md, Teil 13q)
    public static final Reg<de.spacers.world.CleopatraAltarBlock> CLEOPATRA_ALTAR = BLOCKS.registerBlock("cleopatra_altar", de.spacers.world.CleopatraAltarBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.METAL).sound(SoundType.CHAIN).strength(-1, 3_600_000).noLootTable().lightLevel(s -> 10));
    public static final Reg<BustBlock> GUARDIAN_TROPHY = BLOCKS.registerBlock("guardian_trophy", BustBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.METAL).sound(SoundType.CHAIN).strength(1.5f).lightLevel(s -> 7).noOcclusion());
    public static final Reg<Item> TELLURIUM = ITEMS.registerSimpleItem("tellurium");
    // the wind organ in the skeleton on Saturn (docs/planeten/saturn-sechseck.md, Teil 13zv)
    public static final Reg<de.spacers.world.OrganPipeBlock> ORGAN_PIPE = BLOCKS.registerBlock("organ_pipe", de.spacers.world.OrganPipeBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).strength(-1, 3_600_000).noLootTable());
    public static final Reg<BustBlock> ORGANIST_TROPHY = BLOCKS.registerBlock("organist_trophy", BustBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).strength(1.5f).lightLevel(s -> 3).noOcclusion());
    // the toppler in the impact scar on Uranus (docs/planeten/uranus-boss.md, Teil 13zz4)
    public static final Reg<de.spacers.world.TopplerAltarBlock> TOPPLER_ALTAR = BLOCKS.registerBlock("toppler_altar", de.spacers.world.TopplerAltarBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK).strength(-1, 3_600_000).noLootTable().lightLevel(s -> 10));
    public static final Reg<BustBlock> TOPPLER_TROPHY = BLOCKS.registerBlock("toppler_trophy", BustBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK).strength(1.5f).lightLevel(s -> 9).noOcclusion());
    /** The crown of the god of the sea (docs/planeten/neptun-boss.md, Teil 13zz10). */
    public static final Reg<BustBlock> SEA_GOD_TROPHY = BLOCKS.registerBlock("sea_god_trophy", BustBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.GOLD).sound(SoundType.GLASS).strength(1.5f).lightLevel(s -> 11).noOcclusion());
    /** The horn of his son (docs/planeten/triton-boss.md, Teil 13zz16); a click blows it. */
    public static final Reg<de.spacers.world.SeaHornBlock> TRITON_TROPHY = BLOCKS.registerBlock("triton_trophy", de.spacers.world.SeaHornBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_PINK).sound(SoundType.BONE_BLOCK).strength(1.5f).lightLevel(s -> 7).noOcclusion());
    // storm leviathan in the Great Red Spot (docs/planeten/jupiter-kreaturen.md, Teil 13z4)
    public static final Reg<de.spacers.world.StormAltarBlock> STORM_ALTAR = BLOCKS.registerBlock("storm_altar", de.spacers.world.StormAltarBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_ORANGE).sound(SoundType.COPPER).strength(-1, 3_600_000).noLootTable().lightLevel(s -> 10));
    public static final Reg<BustBlock> LEVIATHAN_TROPHY = BLOCKS.registerBlock("leviathan_trophy", BustBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.TERRACOTTA_RED).strength(1.5f).lightLevel(s -> 7).noOcclusion());
    // vent kraken under Conamara (docs/planeten/europa-kreaturen.md, Teil 13zi2)
    public static final Reg<de.spacers.world.KrakenAltarBlock> KRAKEN_ALTAR = BLOCKS.registerBlock("kraken_altar", de.spacers.world.KrakenAltarBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).strength(-1, 3_600_000).noLootTable().lightLevel(s -> 10));
    public static final Reg<BustBlock> KRAKEN_TROPHY = BLOCKS.registerBlock("kraken_trophy", BustBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).strength(1.5f).lightLevel(s -> 7).noOcclusion());
    public static final Reg<Item> KRAKEN_LURE = ITEMS.registerSimpleItem("kraken_lure", () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final Reg<Item> SULFUR = ITEMS.registerSimpleItem("sulfur");
    public static final Reg<Item> SULFURIC_ACID = ITEMS.registerSimpleItem("sulfuric_acid", () -> new Item.Properties().stacksTo(16));
    public static final Reg<Item> OLIVINE = ITEMS.registerSimpleItem("olivine");
    public static final Reg<Item> CARBON_FIBER = ITEMS.registerSimpleItem("carbon_fiber");
    /** Smithing template: lifts a space suit to {@link #HEAT_PROTECTED} (Teil 13i). */
    public static final Reg<Item> HEAT_PROTECTION = ITEMS.registerItem("heat_protection", Item::new, p -> p.rarity(Rarity.RARE).fireResistant());
    /** Smithing template: lifts a space suit to {@link #PRESSURE_PROTECTED} (Teil 13zy). */
    public static final Reg<Item> PRESSURE_PROTECTION = ITEMS.registerItem("pressure_protection", Item::new, p -> p.rarity(Rarity.RARE));
    public static final Reg<DustWebBlock> DUST_WEB = BLOCKS.registerBlock("dust_web", DustWebBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COBWEB).mapColor(MapColor.COLOR_ORANGE).noLootTable());
    public static final Reg<Item> PERCHLORATE = ITEMS.registerSimpleItem("perchlorate");
    // Mars weather (Teil 13b): dust storm particles (client/DustStormFx) and its wind, the oxygen candle
    public static final Reg<SimpleParticleType> DUST_GRAIN = PARTICLES.register("dust_grain", () -> new SimpleParticleType(false));
    /** Clouds and whirls are big: drawn further out than vanilla's 32 blocks. */
    public static final Reg<SimpleParticleType> DUST_CLOUD = PARTICLES.register("dust_cloud", () -> new SimpleParticleType(true));
    /** Methane rain on Titan (Teil 13zq): big slow drops. */
    /** Uranus' diamond rain ({@code UranusSkyFx.Gem}). */
    public static final Reg<SimpleParticleType> DIAMOND_DROP = PARTICLES.register("diamond_drop", () -> new SimpleParticleType(false));
    public static final Reg<SimpleParticleType> METHANE_DROP = PARTICLES.register("methane_drop", () -> new SimpleParticleType(false));
    /** A drop of the helium rain deep in Saturn (client/SaturnSkyFx, Teil 13zu). */
    public static final Reg<SimpleParticleType> HELIUM_DROP = PARTICLES.register("helium_drop", () -> new SimpleParticleType(false));
    /** What moves in Neptune's sea leaves a glimmer behind (client/NeptuneSkyFx, Teil 13zz6). */
    public static final Reg<SimpleParticleType> SEA_GLIMMER = PARTICLES.register("sea_glimmer", () -> new SimpleParticleType(false));
    /** A shred of cloud in the wind of Saturn. */
    public static final Reg<SimpleParticleType> CLOUD_SHRED = PARTICLES.register("cloud_shred", () -> new SimpleParticleType(false));
    /** The dark dust of a spoke over Saturn's B ring (client/SpokeFx, Teil 13zn). */
    public static final Reg<SimpleParticleType> SPOKE_DUST = PARTICLES.register("spoke_dust", () -> new SimpleParticleType(true));
    public static final Reg<SimpleParticleType> DUST_SWIRL = PARTICLES.register("dust_swirl", () -> new SimpleParticleType(true));
    /** Venus eruptions (Teil 13m): a glowing lava blob in flight, and a fountain that throws them up for a second. */
    public static final Reg<SimpleParticleType> LAVA_BLOB = PARTICLES.register("lava_blob", () -> new SimpleParticleType(true));
    public static final Reg<SimpleParticleType> LAVA_FOUNTAIN = PARTICLES.register("lava_fountain", () -> new SimpleParticleType(true));
    /** A mushroom cloud of ash over a blast in a Venus crater. */
    public static final Reg<SimpleParticleType> ASH_PLUME = PARTICLES.register("ash_plume", () -> new SimpleParticleType(true));
    /** The umbrella of gas over an erupting vent on Io (Teil 13zj). */
    public static final Reg<SimpleParticleType> GAS_PLUME = PARTICLES.register("gas_plume", () -> new SimpleParticleType(true));
    public static final Reg<SoundEvent> DUST_STORM_SOUND = SOUNDS.register("dust_storm", SoundEvent::createVariableRangeEvent);
    // Teil 15b, made by tools/sounds.py; music.* and ambience are named in the dimension types
    public static final Reg<SoundEvent> ENGINE_SOUND = sound("engine");
    /** Gas roaring out of Triton's ice (loop, Teil 13zz12). */
    public static final Reg<SoundEvent> GEYSER_SOUND = sound("geyser");
    public static final Reg<SoundEvent> COCKPIT_ON_SOUND = sound("cockpit_on");
    public static final Reg<SoundEvent> COCKPIT_BEEP_SOUND = sound("cockpit_beep");
    public static final Reg<SoundEvent> JUMP_SOUND = sound("jump");
    /** What they recorded under the drift ice of Neptune: something enormous breathes (Teil 13zz8). */
    public static final Reg<SoundEvent> SEA_BREATH_SOUND = sound("sea_breath");
    public static final Reg<SoundEvent> JETPACK_SOUND = sound("jetpack");
    public static final Reg<SoundEvent> PUMPJACK_SOUND = sound("pumpjack");
    public static final Reg<SoundEvent> REFINERY_SOUND = sound("refinery");
    public static final Reg<SoundEvent> SEISMIC_STATION_SOUND = sound("seismic_station");
    public static final Reg<SoundEvent> GENERATOR_SOUND = sound("generator");
    public static final Reg<SoundEvent> ELECTROLYZER_SOUND = sound("electrolyzer");
    public static final Reg<SoundEvent> OXYGEN_GENERATOR_SOUND = sound("oxygen_generator");
    public static final Reg<SoundEvent> GANTRY_MOTOR_SOUND = sound("gantry_motor");
    public static final Reg<SoundEvent> WELD_SOUND = sound("weld");
    public static final Reg<SoundEvent> ORGAN_PIPE_SOUND = sound("organ_pipe");
    static {
        for (String name : new String[] {"music.moon", "music.mars", "music.space", "ambient.moon.loop", "ambient.moon.additions",
                "ambient.mars.loop", "ambient.mars.additions"}) sound(name);
    }

    private static Reg<SoundEvent> sound(String name) {
        return SOUNDS.register(name, SoundEvent::createVariableRangeEvent);
    }
    public static final Reg<OxygenCandleItem> OXYGEN_CANDLE = ITEMS.registerItem("oxygen_candle", OxygenCandleItem::new, p -> p.stacksTo(16));
    // lava tube dungeon (docs/planeten/mond-dungeon.md, Teil 12b)
    public static final Reg<SeleniteBlock> SELENITE = BLOCKS.registerBlock("selenite", SeleniteBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).strength(1.5f).sound(SoundType.AMETHYST)
                    .lightLevel(s -> s.getValue(SeleniteBlock.LIT) ? 7 : 0).requiresCorrectToolForDrops());
    public static final Reg<SealBlock> SEAL_BASALT = BLOCKS.registerBlock("seal_basalt", SealBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_GRAY).strength(-1, 3_600_000).noLootTable().lightLevel(s -> 3));
    /** Walls and floor of the core's dome: unbreakable while the core lives (Teil 12b step 3 turns them into mare basalt). */
    public static final Reg<Block> CHAMBER_BASALT = BLOCKS.registerSimpleBlock("chamber_basalt",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_GRAY).strength(-1, 3_600_000).noLootTable());
    public static final Reg<CoreSummonerBlock> CORE_SUMMONER = BLOCKS.registerBlock("core_summoner", CoreSummonerBlock::new,
            () -> BlockBehaviour.Properties.of().strength(-1, 3_600_000).noLootTable().noCollision().noOcclusion());
    public static final Reg<CoreTrophyBlock> CORE_TROPHY = BLOCKS.registerBlock("core_trophy", CoreTrophyBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(1.5f).sound(SoundType.AMETHYST).lightLevel(s -> 9).noOcclusion());
    /** Reward of the core (Teil 12b): part of the gravity generator (Entwurf 7). */
    public static final Reg<Item> MOON_CORE = ITEMS.registerItem("moon_core", Item::new, p -> p.rarity(Rarity.EPIC).fireResistant());
    // magma chamber under the big volcano (docs/planeten/mars-kreaturen.md, Teil 13c)
    /** Shell of the magma chamber: unbreakable while the colossus lives, then smooth basalt (Colossus#die). */
    public static final Reg<Block> CHAMBER_ROCK = BLOCKS.registerSimpleBlock("chamber_rock",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).strength(-1, 3_600_000).noLootTable().lightLevel(s -> 2));
    public static final Reg<MagmaAltarBlock> MAGMA_ALTAR = BLOCKS.registerBlock("magma_altar", MagmaAltarBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.NETHER).strength(-1, 3_600_000).noLootTable().lightLevel(s -> 12));
    public static final Reg<BustBlock> COLOSSUS_TROPHY = BLOCKS.registerBlock("colossus_trophy", BustBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.TERRACOTTA_RED).strength(1.5f).lightLevel(s -> 7).noOcclusion());
    /** Reward of the colossus: part of a machine with the next planet (like olivine). */
    public static final Reg<Item> MAGMA_CORE = ITEMS.registerItem("magma_core", Item::new, p -> p.rarity(Rarity.EPIC).fireResistant());
    /** Only the look of the colossus' thrown rocks (Ember). */
    public static final Reg<Item> GLOWING_ROCK = ITEMS.registerItem("glowing_rock", Item::new, p -> p.fireResistant());
    public static final Reg<Item> RAW_ILMENITE = ITEMS.registerSimpleItem("raw_ilmenite");
    /** From Uranus' diamond dunes and mountains; nine make a diamond. */
    public static final Reg<Item> DIAMOND_SPLINTER = ITEMS.registerSimpleItem("diamond_splinter");
    /** From the clusters in Triton's dead vents; four make a jump crystal. */
    public static final Reg<Item> JUMP_CRYSTAL_SPLINTER = ITEMS.registerSimpleItem("jump_crystal_splinter");
    public static final Reg<Item> TITANIUM_INGOT = ITEMS.registerSimpleItem("titanium_ingot");
    public static final Reg<Item> HELIUM3 = ITEMS.registerSimpleItem("helium3");
    /** Out of heavy ice from Neptune's sea in the electrolyzer; with helium-3 it makes {@link #FUSION_FUEL} (Teil 13zz7). */
    public static final Reg<Item> DEUTERIUM = ITEMS.registerSimpleItem("deuterium");
    /** Ammonia ice from Jupiter's clouds (gas scoop); fertilizes like bone meal. */
    public static final Reg<net.minecraft.world.item.BoneMealItem> AMMONIA = ITEMS.registerItem("ammonia", net.minecraft.world.item.BoneMealItem::new);

    // life support (docs/superpowers/plans/2026-12-04-teil11a-sauerstoff.md)
    /** Oxygen in a space suit, seconds. */
    public static final Reg<DataComponentType<Integer>> OXYGEN = COMPONENTS.registerComponentType("oxygen",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    /** On a space suit (chest): it holds up to {@link de.spacers.life.Heat#PROTECTED_MAX} °C (Teil 13i). */
    public static final Reg<DataComponentType<Unit>> HEAT_PROTECTED = COMPONENTS.registerComponentType("heat_protected",
            b -> b.persistent(Unit.CODEC).networkSynchronized(StreamCodec.unit(Unit.INSTANCE)));
    /** On a space suit's chest piece: the suit withstands the pressure deep in Uranus ({@link de.spacers.world.Uranus#withstands}, Teil 13zy). */
    public static final Reg<DataComponentType<Unit>> PRESSURE_PROTECTED = COMPONENTS.registerComponentType("pressure_protected",
            b -> b.persistent(Unit.CODEC).networkSynchronized(StreamCodec.unit(Unit.INSTANCE)));
    /** What a tank, battery or machine held when it was broken: mB of fuel and water, FE (Ponytail review, Teil 12). */
    public static final Reg<DataComponentType<Integer>> STORED_FUEL = COMPONENTS.registerComponentType("stored_fuel",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final Reg<DataComponentType<Integer>> STORED_WATER = COMPONENTS.registerComponentType("stored_water",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final Reg<DataComponentType<Integer>> STORED_ENERGY = COMPONENTS.registerComponentType("stored_energy",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final Reg<OxygenGeneratorBlock> OXYGEN_GENERATOR = BLOCKS.registerBlock("oxygen_generator", OxygenGeneratorBlock::new, Content::metal);
    public static final Reg<SpaceSuitItem> SPACE_HELMET = suit("space_helmet", ArmorType.HELMET);
    public static final Reg<SpaceSuitItem> SPACE_SUIT = ITEMS.registerItem("space_suit",
            p -> new SpaceSuitItem(p.humanoidArmor(SpaceSuitItem.MATERIAL, ArmorType.CHESTPLATE).component(OXYGEN.get(), SpaceSuitItem.CAPACITY)));
    public static final Reg<SpaceSuitItem> SPACE_LEGGINGS = suit("space_leggings", ArmorType.LEGGINGS);
    public static final Reg<SpaceSuitItem> SPACE_BOOTS = suit("space_boots", ArmorType.BOOTS);

    public static final Reg<OxygenTankItem> OXYGEN_TANK = ITEMS.registerItem("oxygen_tank",
            p -> new OxygenTankItem(p.stacksTo(1).component(OXYGEN.get(), SpaceSuitItem.CAPACITY)));

    /** On a jetpack: its brake is off, the player drifts on when no key is pressed (Teil 13zn). */
    public static final Reg<DataComponentType<Unit>> BRAKE_OFF = COMPONENTS.registerComponentType("brake_off",
            b -> b.persistent(Unit.CODEC).networkSynchronized(StreamCodec.unit(Unit.INSTANCE)));
    public static final Reg<de.spacers.life.JetpackItem> JETPACK = ITEMS.registerItem("jetpack", p -> new de.spacers.life.JetpackItem(p.stacksTo(1)));

    public static final Reg<MenuType<de.spacers.life.TankMenu>> TANK_MENU = MENUS.register("tanks",
            () -> new MenuType<>(de.spacers.life.TankMenu::new, FeatureFlags.VANILLA_SET));

    private static Reg<SpaceSuitItem> suit(String name, ArmorType type) {
        return ITEMS.registerItem(name, p -> new SpaceSuitItem(p.humanoidArmor(SpaceSuitItem.MATERIAL, type)));
    }

    // power and the fuel chain (docs/superpowers/plans/2026-12-04-teil12a-grundkette.md)
    public static final Reg<SolarPanelBlock> SOLAR_PANEL = BLOCKS.registerBlock("solar_panel", p -> new SolarPanelBlock(p, 1), () -> metal().noOcclusion());
    public static final Reg<SolarPanelBlock> ADVANCED_SOLAR_PANEL = BLOCKS.registerBlock("advanced_solar_panel", p -> new SolarPanelBlock(p, 2), () -> metal().noOcclusion());
    public static final Reg<CasingBlock> MACHINE_CASING = BLOCKS.registerBlock("machine_casing", CasingBlock::new, Content::metal);
    public static final Reg<RigBlock> ELECTROLYZER = BLOCKS.registerBlock("electrolyzer",
            p -> new RigBlock(p, ElectrolyzerBlockEntity::new, ElectrolyzerBlockEntity.SHAPE), Content::metal);
    public static final Reg<PortBlock> ENERGY_PORT = BLOCKS.registerBlock("energy_port", PortBlock::new, Content::metal);
    public static final Reg<PortBlock> WATER_PORT = BLOCKS.registerBlock("water_port", PortBlock::new, Content::metal);
    public static final Reg<PortBlock> FUEL_PORT = BLOCKS.registerBlock("fuel_port", PortBlock::new, Content::metal);
    public static final Reg<PortBlock> OXYGEN_PORT = BLOCKS.registerBlock("oxygen_port", PortBlock::new, Content::metal);
    public static final Reg<BatteryBlock> BATTERY = BLOCKS.registerBlock("battery", p -> new BatteryBlock(p, BatteryBlockEntity.CAPACITY), Content::metal);
    public static final Reg<BatteryBlock> SOLID_STATE_BATTERY = BLOCKS.registerBlock("solid_state_battery", p -> new BatteryBlock(p, BatteryBlockEntity.SOLID_STATE), Content::metal);
    public static final Reg<de.spacers.ship.RefineryBurnerBlock> REFINERY_BURNER = BLOCKS.registerBlock("refinery_burner", de.spacers.ship.RefineryBurnerBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.ship.RefineryBurnerBlock.LIT) ? 15 : 6));
    public static final Reg<de.spacers.ship.FusionReactorBlock> FUSION_REACTOR = BLOCKS.registerBlock("fusion_reactor", de.spacers.ship.FusionReactorBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.ship.FusionReactorBlock.LIT) ? 13 : 0));
    // Europa's drilling station (docs/planeten/europa-bohrstation.md, Teil 13zh)
    public static final Reg<de.spacers.world.StationConsoleBlock> STATION_CONSOLE = BLOCKS.registerBlock("station_console", de.spacers.world.StationConsoleBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.world.StationConsoleBlock.LIT) ? 7 : 0));
    public static final Reg<de.spacers.world.SonarBlock> SONAR = BLOCKS.registerBlock("sonar", de.spacers.world.SonarBlock::new, () -> metal().lightLevel(s -> 8));
    // Io's volcano observatory (docs/planeten/io-vulkanwarte.md, Teil 13zk)
    public static final Reg<de.spacers.world.CraneConsoleBlock> CRANE_CONSOLE = BLOCKS.registerBlock("crane_console", de.spacers.world.CraneConsoleBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.world.StationConsoleBlock.LIT) ? 7 : 0));
    public static final Reg<de.spacers.world.SeismographBlock> SEISMOGRAPH = BLOCKS.registerBlock("seismograph", de.spacers.world.SeismographBlock::new, Content::metal);
    // Ganymede's listening post (docs/planeten/ganymed-station.md, Teil 13ze); its dials glow on without power
    public static final Reg<de.spacers.world.DirectionFinderBlock> DIRECTION_FINDER = BLOCKS.registerBlock("direction_finder", de.spacers.world.DirectionFinderBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.world.StationConsoleBlock.LIT) ? 10 : 5));
    public static final Reg<net.minecraft.world.level.block.GlazedTerracottaBlock> RADIO_RACK = BLOCKS.registerBlock("radio_rack", net.minecraft.world.level.block.GlazedTerracottaBlock::new,
            () -> metal().noLootTable().lightLevel(s -> 7));
    public static final Reg<de.spacers.world.WinchBlock.Hoist> WINCH = BLOCKS.registerBlock("winch", de.spacers.world.WinchBlock.Hoist::new, () -> metal().strength(-1, 3_600_000).noLootTable());
    public static final Reg<de.spacers.world.WinchBlock> WINCH_CALL = BLOCKS.registerBlock("winch_call", de.spacers.world.WinchBlock::new, () -> metal().strength(-1, 3_600_000).noLootTable());
    // the harbour on Titan (docs/planeten/titan-hafen.md, Teil 13zs); its light is a bulb the console switches with the others
    public static final Reg<de.spacers.world.HarbourConsoleBlock> HARBOUR_CONSOLE = BLOCKS.registerBlock("harbour_console", de.spacers.world.HarbourConsoleBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.world.StationConsoleBlock.LIT) ? 7 : 0));
    public static final Reg<net.minecraft.world.level.block.CopperBulbBlock> HARBOUR_LIGHT = BLOCKS.registerBlock("harbour_light", net.minecraft.world.level.block.CopperBulbBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().noOcclusion().lightLevel(s -> s.getValue(net.minecraft.world.level.block.CopperBulbBlock.LIT) ? 15 : 5));
    public static final Reg<de.spacers.world.WinchBlock.Hoist> BELL_WINCH = BLOCKS.registerBlock("bell_winch", de.spacers.world.WinchBlock.Hoist::bell, () -> metal().strength(-1, 3_600_000).noLootTable());
    // the diamond catcher on Uranus' core (docs/planeten/uranus-bauwerke.md, Teil 13zz2)
    public static final Reg<de.spacers.world.CatcherConsoleBlock> CATCHER_CONSOLE = BLOCKS.registerBlock("catcher_console", de.spacers.world.CatcherConsoleBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.world.StationConsoleBlock.LIT) ? 7 : 0));
    // the station in Neptune's drift ice (docs/planeten/neptun-bauwerke.md, Teil 13zz8)
    public static final Reg<de.spacers.world.IceFurnaceBlock> ICE_FURNACE = BLOCKS.registerBlock("ice_furnace", de.spacers.world.IceFurnaceBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.world.StationConsoleBlock.LIT) ? 14 : 0));
    public static final Reg<de.spacers.world.HydrophoneBlock> HYDROPHONE = BLOCKS.registerBlock("hydrophone", de.spacers.world.HydrophoneBlock::new, () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> 6));
    public static final Reg<de.spacers.world.SeaSpeakerBlock> SEA_SPEAKER = BLOCKS.registerBlock("sea_speaker", de.spacers.world.SeaSpeakerBlock::new, () -> metal().strength(-1, 3_600_000).noLootTable());
    // the winter camp on Triton (docs/planeten/triton-winterlager.md, Teil 13zz14)
    public static final Reg<de.spacers.world.CampConsoleBlock> CAMP_CONSOLE = BLOCKS.registerBlock("camp_console", de.spacers.world.CampConsoleBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.world.StationConsoleBlock.LIT) ? 7 : 0));
    public static final Reg<de.spacers.world.CryoChamberBlock> CRYO_CHAMBER = BLOCKS.registerBlock("cryo_chamber", de.spacers.world.CryoChamberBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().noOcclusion().lightLevel(s -> 6));
    public static final Reg<de.spacers.world.GeyserWheelBlock> GEYSER_WHEEL = BLOCKS.registerBlock("geyser_wheel", de.spacers.world.GeyserWheelBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().noOcclusion());
    /** On the table of the ghost ship: half full, and still steaming. */
    public static final Reg<de.spacers.world.MugBlock> MUG = BLOCKS.registerBlock("mug", de.spacers.world.MugBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instabreak().sound(SoundType.COPPER).noOcclusion().pushReaction(net.minecraft.world.level.material.PushReaction.POPPED));
    // the ice mines in Saturn's rings (docs/planeten/saturn-eismine.md, Teil 13zo)
    public static final Reg<de.spacers.world.SawConsoleBlock> SAW_CONSOLE = BLOCKS.registerBlock("saw_console", de.spacers.world.SawConsoleBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.world.StationConsoleBlock.LIT) ? 7 : 0));
    public static final Reg<de.spacers.world.IceSawBlock> ICE_SAW = BLOCKS.registerBlock("ice_saw", de.spacers.world.IceSawBlock::new, () -> metal().noLootTable().noOcclusion());
    public static final Reg<de.spacers.power.LightningCollectorBlock> LIGHTNING_COLLECTOR = BLOCKS.registerBlock("lightning_collector", de.spacers.power.LightningCollectorBlock::new, Content::metal);
    public static final Reg<CableBlock> CABLE = BLOCKS.registerBlock("cable", CableBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.5f).sound(SoundType.COPPER).noOcclusion());

    // oil (docs/ENTWURF.md 12, 06.12.2026): oil fields and oil sand → pumpjack → refinery → kerosene; the electrolyzer
    // makes hydrogen for the titanium tier
    public static final Reg<Block> OIL_SAND = BLOCKS.registerSimpleBlock("oil_sand",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLACK).strength(0.6f).sound(SoundType.SAND));
    public static final Reg<Block> OIL_SOAKED_DIRT = BLOCKS.registerSimpleBlock("oil_soaked_dirt",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLACK).strength(0.5f).sound(SoundType.GRAVEL));
    public static final Reg<de.spacers.oil.OilSlickBlock> OIL_SLICK = BLOCKS.registerBlock("oil_slick", de.spacers.oil.OilSlickBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).noCollision().instabreak().replaceable()
                    .sound(SoundType.SLIME_BLOCK).noLootTable().pushReaction(net.minecraft.world.level.material.PushReaction.POPPED));
    public static final Reg<PortBlock> OIL_PORT = BLOCKS.registerBlock("oil_port", PortBlock::new, Content::metal);
    public static final Reg<RigBlock> PUMPJACK = BLOCKS.registerBlock("pumpjack",
            p -> new RigBlock(p, PumpjackBlockEntity::new, PumpjackBlockEntity.SHAPE), Content::metal);
    public static final Reg<RigBlock> REFINERY = BLOCKS.registerBlock("refinery",
            p -> new RigBlock(p, RefineryBlockEntity::new, RefineryBlockEntity.SHAPE), Content::metal);
    public static final Reg<RigBlock> SEISMIC_STATION = BLOCKS.registerBlock("seismic_station",
            p -> new RigBlock(p, SeismicBlockEntity::new, SeismicBlockEntity.SHAPE), Content::metal);
    public static final Reg<RigBlock> GEOTHERMAL_GENERATOR = BLOCKS.registerBlock("geothermal_generator",
            p -> new RigBlock(p, GeothermalBlockEntity::new, GeothermalBlockEntity.SHAPE), Content::metal);
    public static final Reg<GeneratorBlock> GENERATOR = BLOCKS.registerBlock("generator", GeneratorBlock::new,
            () -> metal().lightLevel(s -> s.getValue(BlockStateProperties.LIT) ? 9 : 0));
    public static final Reg<FlowingFluid> CRUDE_OIL = FLUIDS.register("crude_oil", () -> Platform.get().source(oilSpec()));
    public static final Reg<FlowingFluid> FLOWING_CRUDE_OIL = FLUIDS.register("flowing_crude_oil", () -> Platform.get().flowing(oilSpec()));
    public static final Reg<LiquidBlock> CRUDE_OIL_BLOCK = BLOCKS.registerBlock("crude_oil", p -> new CrudeOilBlock(CRUDE_OIL.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.COLOR_BLACK));
    /** Sold by cartographers: leads to the nearest oil field (data/spacers/villager_trade/cartographer/oil_field_map.json). */
    public static final Reg<MapItem> OIL_FIELD_MAP = ITEMS.registerItem("oil_field_map",
            p -> new MapItem(p.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)));
    public static final Reg<MapDecorationType> OIL_FIELD_MARKER = MAP_DECORATIONS.register("oil_field",
            () -> new MapDecorationType(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "oil_field"), true, false));
    public static final Reg<BucketItem> CRUDE_OIL_BUCKET = ITEMS.registerItem("crude_oil_bucket",
            p -> new BucketItem(CRUDE_OIL.get(), p.craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final Reg<FlowingFluid> HYDROGEN = FLUIDS.register("hydrogen", () -> Platform.get().source(hydrogenSpec()));
    public static final Reg<FlowingFluid> FLOWING_HYDROGEN = FLUIDS.register("flowing_hydrogen", () -> Platform.get().flowing(hydrogenSpec()));
    public static final Reg<LiquidBlock> HYDROGEN_BLOCK = BLOCKS.registerBlock("hydrogen", p -> new LiquidBlock(HYDROGEN.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.ICE));
    public static final Reg<BucketItem> HYDROGEN_BUCKET = ITEMS.registerItem("hydrogen_bucket",
            p -> new BucketItem(HYDROGEN.get(), p.craftRemainder(Items.BUCKET).stacksTo(1)));
    /** Deuterium and helium-3, what the fusion engine burns (Teil 13zz7). */
    public static final Reg<FlowingFluid> FUSION_FUEL = FLUIDS.register("fusion_fuel", () -> Platform.get().source(fusionFuelSpec()));
    public static final Reg<FlowingFluid> FLOWING_FUSION_FUEL = FLUIDS.register("flowing_fusion_fuel", () -> Platform.get().flowing(fusionFuelSpec()));
    public static final Reg<LiquidBlock> FUSION_FUEL_BLOCK = BLOCKS.registerBlock("fusion_fuel", p -> new LiquidBlock(FUSION_FUEL.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.COLOR_PURPLE));
    public static final Reg<BucketItem> FUSION_FUEL_BUCKET = ITEMS.registerItem("fusion_fuel_bucket",
            p -> new BucketItem(FUSION_FUEL.get(), p.craftRemainder(Items.BUCKET).stacksTo(1)));
    /** Titan's lakes and rain (Teil 13zq); carries nobody. */
    public static final Reg<FlowingFluid> METHANE = FLUIDS.register("methane", () -> Platform.get().source(methaneSpec()));
    public static final Reg<FlowingFluid> FLOWING_METHANE = FLUIDS.register("flowing_methane", () -> Platform.get().flowing(methaneSpec()));
    public static final Reg<LiquidBlock> METHANE_BLOCK = BLOCKS.registerBlock("methane", p -> new LiquidBlock(METHANE.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.COLOR_BLACK));
    /** Both forms of methane (data/spacers/tags/fluid/methane.json). */
    public static final TagKey<Fluid> METHANE_TAG = TagKey.create(Registries.FLUID, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "methane"));
    public static final Reg<BucketItem> METHANE_BUCKET = ITEMS.registerItem("methane_bucket",
            p -> new BucketItem(METHANE.get(), p.craftRemainder(Items.BUCKET).stacksTo(1)));
    /** Liquid oxygen, the electrolyzer's second product (Teil 17f); fills bottles and suits in its screen. */
    public static final Reg<FlowingFluid> LIQUID_OXYGEN = FLUIDS.register("oxygen", () -> Platform.get().source(oxygenSpec()));
    public static final Reg<FlowingFluid> FLOWING_OXYGEN = FLUIDS.register("flowing_oxygen", () -> Platform.get().flowing(oxygenSpec()));
    public static final Reg<LiquidBlock> OXYGEN_BLOCK = BLOCKS.registerBlock("oxygen", p -> new LiquidBlock(LIQUID_OXYGEN.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.COLOR_LIGHT_BLUE));
    public static final Reg<BucketItem> OXYGEN_BUCKET = ITEMS.registerItem("oxygen_bucket",
            p -> new BucketItem(LIQUID_OXYGEN.get(), p.craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final Reg<DataComponentType<Integer>> STORED_OXYGEN = COMPONENTS.registerComponentType("stored_oxygen",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final Reg<DataComponentType<Integer>> STORED_OIL = COMPONENTS.registerComponentType("stored_oil",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final Reg<DataComponentType<Integer>> STORED_METHANE = COMPONENTS.registerComponentType("stored_methane",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final Reg<DataComponentType<Integer>> STORED_FUSION_FUEL = COMPONENTS.registerComponentType("stored_fusion_fuel",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final Reg<DataComponentType<Integer>> STORED_HYDROGEN = COMPONENTS.registerComponentType("stored_hydrogen",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));

    public static final Reg<FlowingFluid> FUEL = FLUIDS.register("fuel", () -> Platform.get().source(fuelSpec()));
    public static final Reg<FlowingFluid> FLOWING_FUEL = FLUIDS.register("flowing_fuel", () -> Platform.get().flowing(fuelSpec()));
    public static final Reg<LiquidBlock> FUEL_BLOCK = BLOCKS.registerBlock("fuel", p -> new LiquidBlock(FUEL.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.COLOR_ORANGE));
    public static final Reg<BucketItem> FUEL_BUCKET = ITEMS.registerItem("fuel_bucket",
            p -> new BucketItem(FUEL.get(), p.craftRemainder(Items.BUCKET).stacksTo(1)));

    static {
        ITEMS.registerSimpleBlockItem(COCKPIT);
        ITEMS.registerSimpleBlockItem(NAV_COMPUTER);
        ITEMS.registerSimpleBlockItem(JUMP_DRIVE);
        ITEMS.registerSimpleBlockItem(GANTRY);
        ITEMS.registerSimpleBlockItem(GANTRY_RAIL);
        ITEMS.registerSimpleBlockItem(ENGINE);
        ITEMS.registerSimpleBlockItem(FUEL_TANK);
        ITEMS.registerSimpleBlockItem(REGOLITH);
        ITEMS.registerSimpleBlockItem(MARE_REGOLITH);
        ITEMS.registerSimpleBlockItem(MOON_STONE);
        ITEMS.registerSimpleBlockItem(MARE_BASALT);
        ITEMS.registerSimpleBlockItem(OXYGEN_GENERATOR);
        ITEMS.registerSimpleBlockItem(SOLAR_PANEL);
        ITEMS.registerSimpleBlockItem(ADVANCED_SOLAR_PANEL);
        ITEMS.registerSimpleBlockItem(ELECTROLYZER);
        ITEMS.registerSimpleBlockItem(MACHINE_CASING);
        ITEMS.registerSimpleBlockItem(ENERGY_PORT);
        ITEMS.registerSimpleBlockItem(WATER_PORT);
        ITEMS.registerSimpleBlockItem(FUEL_PORT);
        ITEMS.registerSimpleBlockItem(OXYGEN_PORT);
        ITEMS.registerSimpleBlockItem(OIL_PORT);
        ITEMS.registerSimpleBlockItem(OIL_SAND);
        ITEMS.registerSimpleBlockItem(OIL_SOAKED_DIRT);
        ITEMS.registerSimpleBlockItem(PUMPJACK);
        ITEMS.registerSimpleBlockItem(SEISMIC_STATION);
        ITEMS.registerSimpleBlockItem(GEOTHERMAL_GENERATOR);
        ITEMS.registerSimpleBlockItem(REFINERY);
        ITEMS.registerSimpleBlockItem(GENERATOR);
        ITEMS.registerSimpleBlockItem(TITANIUM_ENGINE);
        ITEMS.registerSimpleBlockItem(TITANIUM_FUEL_TANK);
        ITEMS.registerSimpleBlockItem(TITANIUM_BLOCK);
        ITEMS.registerSimpleBlockItem(TITANIUM_HULL);
        ITEMS.registerSimpleBlockItem(GAS_SCOOP);
        ITEMS.registerItem("pressure_door", p -> new net.minecraft.world.item.DoubleHighBlockItem(PRESSURE_DOOR.get(), p), p -> p.useBlockDescriptionPrefix());
        ITEMS.registerSimpleBlockItem(CARBON_ENGINE);
        ITEMS.registerSimpleBlockItem(FUSION_ENGINE);
        ITEMS.registerSimpleBlockItem(HEAT_SHIELD);
        ITEMS.registerSimpleBlockItem(HEAT_SHIELD_CONTROLLER);
        ITEMS.registerSimpleBlockItem(HEAT_SHIELD_EMITTER);
        ITEMS.registerSimpleBlockItem(MOON_IRON_ORE);
        ITEMS.registerSimpleBlockItem(ILMENITE_ORE);
        ITEMS.registerSimpleBlockItem(HELIUM3_REGOLITH);
        ITEMS.registerSimpleBlockItem(MOON_ICE);
        ITEMS.registerSimpleBlockItem(BATTERY);
        ITEMS.registerSimpleBlockItem(SOLID_STATE_BATTERY);
        ITEMS.registerSimpleBlockItem(LIGHTNING_COLLECTOR);
        ITEMS.registerSimpleBlockItem(SONAR);
        ITEMS.registerSimpleBlockItem(MUG);
        ITEMS.registerSimpleBlockItem(SEISMOGRAPH);
        ITEMS.registerSimpleBlockItem(CABLE);
        ITEMS.registerSimpleBlockItem(SELENITE);
        ITEMS.registerSimpleBlockItem(CORE_TROPHY, p -> p.rarity(Rarity.EPIC));
        ITEMS.registerSimpleBlockItem(SEAL_BASALT);
        ITEMS.registerSimpleBlockItem(CHAMBER_BASALT);
        ITEMS.registerSimpleBlockItem(MARS_SAND);
        ITEMS.registerSimpleBlockItem(BASALT_SAND);
        ITEMS.registerSimpleBlockItem(MARS_STONE);
        ITEMS.registerSimpleBlockItem(MARS_COBBLESTONE);
        ITEMS.registerSimpleBlockItem(MARS_BRICKS);
        ITEMS.registerSimpleBlockItem(MARS_MUDSTONE);
        ITEMS.registerSimpleBlockItem(POLAR_ICE);
        ITEMS.registerSimpleBlockItem(DRY_ICE);
        ITEMS.registerSimpleBlockItem(HEMATITE_ORE);
        ITEMS.registerSimpleBlockItem(OLIVINE_ORE);
        ITEMS.registerSimpleBlockItem(DUST_WEB);
        ITEMS.registerSimpleBlockItem(PERCHLORATE_SAND);
        ITEMS.registerSimpleBlockItem(PHOBOS_DUST);
        ITEMS.registerSimpleBlockItem(PHOBOS_BLUE_DUST);
        ITEMS.registerSimpleBlockItem(PHOBOS_STONE);
        ITEMS.registerSimpleBlockItem(CHONDRITE_ORE);
        ITEMS.registerSimpleBlockItem(MERCURY_DUST);
        ITEMS.registerSimpleBlockItem(MERCURY_STONE);
        ITEMS.registerSimpleBlockItem(MERCURY_COBBLESTONE);
        ITEMS.registerSimpleBlockItem(MERCURY_BRICKS);
        ITEMS.registerSimpleBlockItem(EUROPA_ICE);
        ITEMS.registerSimpleBlockItem(SALT_ICE);
        ITEMS.registerSimpleBlockItem(SEAFLOOR_SILT);
        ITEMS.registerSimpleBlockItem(SEAFLOOR_ROCK);
        ITEMS.registerSimpleBlockItem(CALLISTO_DUST);
        ITEMS.registerSimpleBlockItem(ICE_ROCK);
        ITEMS.registerSimpleBlockItem(HOARFROST);
        ITEMS.registerSimpleBlockItem(BASIN_ICE);
        ITEMS.registerSimpleBlockItem(GANYMEDE_DUST);
        ITEMS.registerSimpleBlockItem(GANYMEDE_DARK_DUST);
        ITEMS.registerSimpleBlockItem(GANYMEDE_ICE);
        ITEMS.registerSimpleBlockItem(GANYMEDE_SMOOTH_ICE);
        ITEMS.registerSimpleBlockItem(GANYMEDE_ROCK);
        ITEMS.registerSimpleBlockItem(RING_ICE);
        ITEMS.registerSimpleBlockItem(DIRTY_RING_ICE);
        ITEMS.registerSimpleBlockItem(RING_DUST);
        ITEMS.registerSimpleBlockItem(TITAN_ICE_ROCK);
        ITEMS.registerSimpleBlockItem(TITAN_PEBBLES);
        ITEMS.registerSimpleBlockItem(ORGANIC_SAND);
        for (Reg<? extends Block> b : List.of(BLACK_ICE, CORE_ROCK, DIAMOND_GRIT, RAW_DIAMOND_CRYSTAL, HOT_ICE, HEAVY_ICE, NITROGEN_ICE, CLEAR_NITROGEN_ICE, TRITON_ICE, CRYOLAVA, THOLIN_DUST, JUMP_CRYSTAL_CLUSTER)) ITEMS.registerSimpleBlockItem(b);
        ITEMS.registerSimpleBlockItem(ORGANIC_SOIL);
        ITEMS.registerSimpleBlockItem(YELLOW_SULFUR);
        ITEMS.registerSimpleBlockItem(ORANGE_SULFUR);
        ITEMS.registerSimpleBlockItem(RED_SULFUR);
        ITEMS.registerSimpleBlockItem(SULFUR_DIOXIDE_FROST);
        ITEMS.registerSimpleBlockItem(IO_BASALT);
        ITEMS.registerSimpleBlockItem(GRAPHITE_STONE);
        ITEMS.registerSimpleBlockItem(GRAPHITE_ORE);
        ITEMS.registerSimpleBlockItem(HOLLOW_DUST);
        ITEMS.registerSimpleBlockItem(BRIGHT_ASH);
        ITEMS.registerSimpleBlockItem(VENUS_DUST);
        ITEMS.registerSimpleBlockItem(VENUS_BASALT);
        ITEMS.registerSimpleBlockItem(VENUS_COBBLESTONE);
        ITEMS.registerSimpleBlockItem(VENUS_BRICKS);
        ITEMS.registerSimpleBlockItem(SILICA_ROCK);
        ITEMS.registerSimpleBlockItem(METAL_FROST);
        ITEMS.registerSimpleBlockItem(TELLURIUM_ORE);
        ITEMS.registerSimpleBlockItem(SULFUR_CRUST);
        ITEMS.registerSimpleBlockItem(ACID_VENT);
        ITEMS.registerSimpleBlockItem(CLEOPATRA_ALTAR);
        ITEMS.registerSimpleBlockItem(GUARDIAN_TROPHY, p -> p.rarity(Rarity.EPIC));
        ITEMS.registerSimpleBlockItem(ORGAN_PIPE);
        ITEMS.registerSimpleBlockItem(ORGANIST_TROPHY, p -> p.rarity(Rarity.EPIC));
        ITEMS.registerSimpleBlockItem(STORM_ALTAR);
        ITEMS.registerSimpleBlockItem(LEVIATHAN_TROPHY, p -> p.rarity(Rarity.EPIC));
        ITEMS.registerSimpleBlockItem(KRAKEN_ALTAR);
        ITEMS.registerSimpleBlockItem(TOPPLER_ALTAR);
        ITEMS.registerSimpleBlockItem(TOPPLER_TROPHY, p -> p.rarity(Rarity.EPIC));
        ITEMS.registerSimpleBlockItem(SEA_GOD_TROPHY, p -> p.rarity(Rarity.EPIC));
        ITEMS.registerSimpleBlockItem(TRITON_TROPHY, p -> p.rarity(Rarity.EPIC));
        ITEMS.registerSimpleBlockItem(KRAKEN_TROPHY, p -> p.rarity(Rarity.EPIC));
        ITEMS.registerSimpleBlockItem(CHAMBER_ROCK);
        ITEMS.registerSimpleBlockItem(MAGMA_ALTAR);
        ITEMS.registerSimpleBlockItem(COLOSSUS_TROPHY, p -> p.rarity(Rarity.EPIC));
    }

    public static final Reg<BlockEntityType<FuelTankBlockEntity>> FUEL_TANK_BE = BLOCK_ENTITIES.register("fuel_tank",
            () -> new BlockEntityType<>(FuelTankBlockEntity::new, Set.of(FUEL_TANK.get(), TITANIUM_FUEL_TANK.get())));

    public static final Reg<BlockEntityType<NavComputerBlockEntity>> NAV_COMPUTER_BE = BLOCK_ENTITIES.register("nav_computer",
            () -> new BlockEntityType<>(NavComputerBlockEntity::new, Set.of(NAV_COMPUTER.get())));
    public static final Reg<BlockEntityType<JumpDriveBlockEntity>> JUMP_DRIVE_BE = BLOCK_ENTITIES.register("jump_drive",
            () -> new BlockEntityType<>(JumpDriveBlockEntity::new, Set.of(JUMP_DRIVE.get())));
    public static final Reg<BlockEntityType<CockpitBlock.Entity>> COCKPIT_BE = BLOCK_ENTITIES.register("cockpit",
            () -> new BlockEntityType<>(CockpitBlock.Entity::new, Set.of(COCKPIT.get())));
    public static final Reg<MenuType<NavMenu>> NAV_MENU = MENUS.register("nav_computer",
            () -> new MenuType<>(NavMenu::new, FeatureFlags.VANILLA_SET));
    public static final Reg<BlueprintItem> ELECTROLYZER_BLUEPRINT = blueprint("electrolyzer", () -> ElectrolyzerBlockEntity.SHAPE);
    public static final Reg<BlueprintItem> PUMPJACK_BLUEPRINT = blueprint("pumpjack", () -> PumpjackBlockEntity.SHAPE);
    public static final Reg<BlueprintItem> REFINERY_BLUEPRINT = blueprint("refinery", () -> RefineryBlockEntity.SHAPE);
    public static final Reg<BlueprintItem> SEISMIC_STATION_BLUEPRINT = blueprint("seismic_station", () -> SeismicBlockEntity.SHAPE);
    public static final Reg<BlueprintItem> GEOTHERMAL_GENERATOR_BLUEPRINT = blueprint("geothermal_generator", () -> GeothermalBlockEntity.SHAPE);

    private static Reg<BlueprintItem> blueprint(String machine, java.util.function.Supplier<Multiblock> shape) {
        return ITEMS.registerItem(machine + "_blueprint", p -> new BlueprintItem(p.stacksTo(1), shape));
    }

    public static final Reg<MenuType<ElectrolyzerMenu>> ELECTROLYZER_MENU = MENUS.register("electrolyzer",
            () -> new MenuType<>(ElectrolyzerMenu::new, FeatureFlags.VANILLA_SET));

    public static final Reg<BlockEntityType<de.spacers.ship.GantryBlockEntity>> GANTRY_BE = BLOCK_ENTITIES.register("gantry",
            () -> new BlockEntityType<>(de.spacers.ship.GantryBlockEntity::new, Set.of(GANTRY.get())));

    public static final Reg<BlockEntityType<BatteryBlockEntity>> BATTERY_BE = BLOCK_ENTITIES.register("battery",
            () -> new BlockEntityType<>(BatteryBlockEntity::new, Set.of(BATTERY.get(), SOLID_STATE_BATTERY.get())));

    public static final Reg<BlockEntityType<OxygenGeneratorBlockEntity>> OXYGEN_GENERATOR_BE = BLOCK_ENTITIES.register("oxygen_generator",
            () -> new BlockEntityType<>(OxygenGeneratorBlockEntity::new, Set.of(OXYGEN_GENERATOR.get())));

    public static final Reg<BlockEntityType<de.spacers.world.StationMachineBlockEntity>> STATION_MACHINE_BE = BLOCK_ENTITIES.register("station_machine",
            () -> new BlockEntityType<>(de.spacers.world.StationMachineBlockEntity::new, Set.of(STATION_CONSOLE.get(), SONAR.get(), CRANE_CONSOLE.get(), SAW_CONSOLE.get(), SEISMOGRAPH.get(),
                    DIRECTION_FINDER.get(), WINCH.get(), HARBOUR_CONSOLE.get(), BELL_WINCH.get(), CATCHER_CONSOLE.get(), ICE_FURNACE.get(), HYDROPHONE.get(), SEA_SPEAKER.get(), CAMP_CONSOLE.get())));
    public static final Reg<BlockEntityType<de.spacers.world.GeyserWheelBlock.Entity>> GEYSER_WHEEL_BE = BLOCK_ENTITIES.register("geyser_wheel",
            () -> new BlockEntityType<>(de.spacers.world.GeyserWheelBlock.Entity::new, Set.of(GEYSER_WHEEL.get())));

    public static final Reg<BlockEntityType<BlockEntity>> SOLAR_PANEL_BE = BLOCK_ENTITIES.register("solar_panel",
            () -> new BlockEntityType<>(SolarPanelBlock::newTicker, Set.of(SOLAR_PANEL.get(), ADVANCED_SOLAR_PANEL.get())));

    public static final Reg<BlockEntityType<HeatShieldBlockEntity>> HEAT_SHIELD_BE = BLOCK_ENTITIES.register("heat_shield_controller",
            () -> new BlockEntityType<>(HeatShieldBlockEntity::new, Set.of(HEAT_SHIELD_CONTROLLER.get())));

    public static final Reg<BlockEntityType<ElectrolyzerBlockEntity>> ELECTROLYZER_BE = BLOCK_ENTITIES.register("electrolyzer",
            () -> new BlockEntityType<>(ElectrolyzerBlockEntity::new, Set.of(ELECTROLYZER.get())));

    public static final Reg<BlockEntityType<SeismicBlockEntity>> SEISMIC_STATION_BE = BLOCK_ENTITIES.register("seismic_station",
            () -> new BlockEntityType<>(SeismicBlockEntity::new, Set.of(SEISMIC_STATION.get())));
    public static final Reg<BlockEntityType<GeothermalBlockEntity>> GEOTHERMAL_GENERATOR_BE = BLOCK_ENTITIES.register("geothermal_generator",
            () -> new BlockEntityType<>(GeothermalBlockEntity::new, Set.of(GEOTHERMAL_GENERATOR.get())));
    public static final Reg<BlockEntityType<PumpjackBlockEntity>> PUMPJACK_BE = BLOCK_ENTITIES.register("pumpjack",
            () -> new BlockEntityType<>(PumpjackBlockEntity::new, Set.of(PUMPJACK.get())));
    public static final Reg<BlockEntityType<RefineryBlockEntity>> REFINERY_BE = BLOCK_ENTITIES.register("refinery",
            () -> new BlockEntityType<>(RefineryBlockEntity::new, Set.of(REFINERY.get())));
    public static final Reg<BlockEntityType<GeneratorBlockEntity>> GENERATOR_BE = BLOCK_ENTITIES.register("generator",
            () -> new BlockEntityType<>(GeneratorBlockEntity::new, Set.of(GENERATOR.get())));

    public static final Reg<BlockEntityType<CoreTrophyBlock.Entity>> CORE_TROPHY_BE = BLOCK_ENTITIES.register("core_trophy",
            () -> new BlockEntityType<>(CoreTrophyBlock.Entity::new, Set.of(CORE_TROPHY.get())));

    public static final Reg<EntityType<Seat>> SEAT = ENTITIES.register("seat",
            id -> EntityType.Builder.<Seat>of(Seat::new, MobCategory.MISC).sized(0.5f, 0.1f).noSummon()
                    .clientTrackingRange(10).updateInterval(1).build(ResourceKey.create(Registries.ENTITY_TYPE, id)));

    public static final Reg<EntityType<de.spacers.world.DriftRock>> DRIFT_ROCK = ENTITIES.register("drift_rock",
            id -> EntityType.Builder.<de.spacers.world.DriftRock>of(de.spacers.world.DriftRock::new, MobCategory.MISC).sized(3, 3).fireImmune().noSave()
                    .clientTrackingRange(8).updateInterval(2).build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<de.spacers.world.DivingBell>> DIVING_BELL = ENTITIES.register("diving_bell",
            id -> EntityType.Builder.<de.spacers.world.DivingBell>of(de.spacers.world.DivingBell::new, MobCategory.MISC).sized(2.8f, (float) de.spacers.world.WinchCage.FLOOR).fireImmune().noSummon()
                    .clientTrackingRange(10).updateInterval(1).build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<de.spacers.world.WinchCage>> WINCH_CAGE = ENTITIES.register("winch_cage",
            id -> EntityType.Builder.<de.spacers.world.WinchCage>of(de.spacers.world.WinchCage::new, MobCategory.MISC).sized(2.8f, (float) de.spacers.world.WinchCage.FLOOR).fireImmune().noSummon()
                    .clientTrackingRange(8).updateInterval(1).build(ResourceKey.create(Registries.ENTITY_TYPE, id)));

    // lava tube spawner mobs (Teil 12b), in the order of LavaTubeLayout.Room#mob
    public static final Reg<EntityType<DungeonMob.Mite>> REGOLITH_MITE = mob("regolith_mite", DungeonMob.Mite::new, 0.6f, 0.4f);
    public static final Reg<EntityType<DungeonMob.Guardian>> BASALT_GUARDIAN = mob("basalt_guardian", DungeonMob.Guardian::new, 1.4f, 2.7f);
    public static final Reg<EntityType<DungeonMob.Wisp>> SELENITE_WISP = mob("selenite_wisp", DungeonMob.Wisp::new, 0.6f, 0.9f);
    public static final Reg<EntityType<DungeonMob.Wraith>> DUST_WRAITH = mob("dust_wraith", DungeonMob.Wraith::new, 0.6f, 1.7f);
    public static final Reg<EntityType<DungeonMob.Shade>> SHADOW_SHARD = mob("shadow_shard", DungeonMob.Shade::new, 0.5f, 0.8f);
    public static final Reg<EntityType<MarsMob.Crawler>> RUST_CRAWLER = mob("rust_crawler", MarsMob.Crawler::new, 0.9f, 0.5f);
    public static final Reg<EntityType<MarsMob.Worm>> TUBE_WORM = mob("tube_worm", MarsMob.Worm::new, 0.9f, 2.2f);
    public static final Reg<EntityType<MarsMob.Weaver>> DUST_WEAVER = mob("dust_weaver", MarsMob.Weaver::new, 1.2f, 0.7f);
    public static final Reg<EntityType<MarsMob.Drifter>> RIME_DRIFTER = mob("rime_drifter", MarsMob.Drifter::new, 0.9f, 1.2f);
    public static final Reg<EntityType<MarsMob.Newt>> AIR_NEWT = ENTITIES.register("air_newt",
            id -> EntityType.Builder.of(MarsMob.Newt::new, MobCategory.CREATURE).sized(0.6f, 0.4f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<PhobosMob.Moth>> GLOW_MOTH = ENTITIES.register("glow_moth",
            id -> EntityType.Builder.of(PhobosMob.Moth::new, MobCategory.CREATURE).sized(0.9f, 0.6f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // Phobos and Deimos surface life (Teil 13f)
    public static final Reg<EntityType<PhobosMob.Roller>> BOULDER_ROLLER = mob("boulder_roller", PhobosMob.Roller::new, 1.6f, 1.4f);
    public static final Reg<EntityType<PhobosMob.Hopper>> DUST_HOPPER = mob("dust_hopper", PhobosMob.Hopper::new, 0.9f, 1.3f);
    // Mercury surface life (Teil 13j)
    public static final Reg<EntityType<MercuryMob.Burrower>> GLOW_BURROWER = ENTITIES.register("glow_burrower",
            id -> EntityType.Builder.of(MercuryMob.Burrower::new, MobCategory.MONSTER).sized(1.0f, 0.7f).fireImmune().clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<MercuryMob.Strider>> CLIFF_STRIDER = mob("cliff_strider", MercuryMob.Strider::new, 1.4f, 1.1f);
    public static final Reg<EntityType<MercuryMob.Spitter>> ASH_SPITTER = ENTITIES.register("ash_spitter",
            id -> EntityType.Builder.of(MercuryMob.Spitter::new, MobCategory.MONSTER).sized(1.3f, 1.3f).fireImmune().clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<MercuryMob.Eater>> GRAPHITE_EATER = mob("graphite_eater", MercuryMob.Eater::new, 0.9f, 0.6f);
    public static final Reg<EntityType<MercuryMob.Snail>> HOLLOW_SNAIL = ENTITIES.register("hollow_snail",
            id -> EntityType.Builder.of(MercuryMob.Snail::new, MobCategory.CREATURE).sized(0.9f, 0.9f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // Venus life (Teil 13o)
    public static final Reg<EntityType<VenusMob.Jelly>> CLOUD_JELLY = ENTITIES.register("cloud_jelly",
            id -> EntityType.Builder.of(VenusMob.Jelly::new, MobCategory.CREATURE).sized(1.4f, 1.6f).fireImmune().clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<VenusMob.Ray>> GLOW_RAY = fireproof("glow_ray", VenusMob.Ray::new, 1.6f, 0.5f);
    public static final Reg<EntityType<VenusMob.Slinger>> LAVA_SLINGER = fireproof("lava_slinger", VenusMob.Slinger::new, 1.2f, 0.9f);
    public static final Reg<EntityType<VenusMob.Lurker>> CREVICE_LURKER = fireproof("crevice_lurker", VenusMob.Lurker::new, 1.0f, 0.7f);
    // Venus life, second part (Teil 13p)
    public static final Reg<EntityType<VenusMob.Runner>> ACID_RUNNER = fireproof("acid_runner", VenusMob.Runner::new, 0.9f, 1.2f);
    public static final Reg<EntityType<VenusMob.Brood>> RIFT_BROOD = fireproof("rift_brood", VenusMob.Brood::new, 0.5f, 0.35f);
    public static final Reg<EntityType<VenusMob.FrostEater>> FROST_EATER = fireproof("frost_eater", VenusMob.FrostEater::new, 0.8f, 0.6f);
    // Jupiter life (Teil 13z1)
    public static final Reg<EntityType<JupiterMob.Floater>> FLOATER = ENTITIES.register("floater",
            id -> EntityType.Builder.of(JupiterMob.Floater::new, MobCategory.CREATURE).sized(10f, 5f).clientTrackingRange(16)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<JupiterMob.Sinkling>> SINKLING = ENTITIES.register("sinkling",
            id -> EntityType.Builder.of(JupiterMob.Sinkling::new, MobCategory.AMBIENT).sized(0.3f, 0.3f).clientTrackingRange(6)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<JupiterMob.Hunter>> CLOUD_HUNTER = ENTITIES.register("cloud_hunter",
            id -> EntityType.Builder.of(JupiterMob.Hunter::new, MobCategory.MONSTER).sized(1.0f, 0.7f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // Jupiter life, second part (Teil 13z2)
    public static final Reg<EntityType<JupiterMob.DeepEater>> DEEP_EATER = ENTITIES.register("deep_eater",
            id -> EntityType.Builder.of(JupiterMob.DeepEater::new, MobCategory.MONSTER).sized(1.4f, 0.9f).fireImmune().clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<JupiterMob.LightningEel>> LIGHTNING_EEL = ENTITIES.register("lightning_eel",
            id -> EntityType.Builder.of(JupiterMob.LightningEel::new, MobCategory.MONSTER).sized(0.8f, 0.6f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<JupiterMob.IceSwarmer>> ICE_SWARMER = ENTITIES.register("ice_swarmer",
            id -> EntityType.Builder.of(JupiterMob.IceSwarmer::new, MobCategory.MONSTER).sized(0.5f, 0.4f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<JupiterMob.AuroraWraith>> AURORA_WRAITH = ENTITIES.register("aurora_wraith",
            id -> EntityType.Builder.of(JupiterMob.AuroraWraith::new, MobCategory.MONSTER).sized(0.9f, 1.8f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<JupiterMob.GasLeech>> GAS_LEECH = ENTITIES.register("gas_leech",
            id -> EntityType.Builder.of(JupiterMob.GasLeech::new, MobCategory.MONSTER).sized(1.0f, 0.7f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // Callisto life (Teil 13zc)
    public static final Reg<EntityType<CallistoMob.KnobLurker>> KNOB_LURKER = mob("knob_lurker", CallistoMob.KnobLurker::new, 1.0f, 1.6f);
    public static final Reg<EntityType<CallistoMob.FrostTick>> FROST_TICK = mob("frost_tick", CallistoMob.FrostTick::new, 0.5f, 0.35f);
    public static final Reg<EntityType<CallistoMob.MirrorBeetle>> MIRROR_BEETLE = ENTITIES.register("mirror_beetle",
            id -> EntityType.Builder.of(CallistoMob.MirrorBeetle::new, MobCategory.CREATURE).sized(1.0f, 0.7f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<CallistoMob.CraterLeaper>> CRATER_LEAPER = ENTITIES.register("crater_leaper",
            id -> EntityType.Builder.of(CallistoMob.CraterLeaper::new, MobCategory.CREATURE).sized(1.3f, 1.6f).clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // Europa's ocean (Teil 13zi)
    public static final Reg<EntityType<EuropaMob.LanternJelly>> LANTERN_JELLY = ENTITIES.register("lantern_jelly",
            id -> EntityType.Builder.of(EuropaMob.LanternJelly::new, MobCategory.WATER_AMBIENT).sized(1.4f, 3.2f).clientTrackingRange(8).updateInterval(2)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<EuropaMob.VentCrab>> VENT_CRAB = mob("vent_crab", EuropaMob.VentCrab::new, 1.5f, 1.7f);
    public static final Reg<EntityType<EuropaMob.EchoHunter>> ECHO_HUNTER = mob("echo_hunter", EuropaMob.EchoHunter::new, 0.9f, 2.5f);
    public static final Reg<EntityType<EuropaMob.RiftEel>> RIFT_EEL = mob("rift_eel", EuropaMob.RiftEel::new, 1.0f, 1.6f);
    public static final Reg<EntityType<EuropaMob.PlumeColony>> PLUME_COLONY = mob("plume_colony", EuropaMob.PlumeColony::new, 1.4f, 1.4f);
    public static final Reg<EntityType<de.spacers.mob.VentKraken>> VENT_KRAKEN = ENTITIES.register("vent_kraken",
            id -> EntityType.Builder.of(de.spacers.mob.VentKraken::new, MobCategory.MONSTER).sized(6.5f, 11f).fireImmune().clientTrackingRange(12).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // life on Uranus (Teil 13zz3)
    public static final Reg<EntityType<de.spacers.mob.UranusMob.Rivetling>> RIVETLING = ENTITIES.register("rivetling",
            id -> EntityType.Builder.of(de.spacers.mob.UranusMob.Rivetling::new, MobCategory.AMBIENT).sized(0.7f, 0.6f).fireImmune().clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<de.spacers.mob.UranusMob.FoldCrane>> FOLD_CRANE = ENTITIES.register("fold_crane",
            id -> EntityType.Builder.of(de.spacers.mob.UranusMob.FoldCrane::new, MobCategory.MONSTER).sized(1.1f, 0.9f).fireImmune().clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<de.spacers.mob.UranusMob.MirrorImage>> MIRROR_IMAGE = ENTITIES.register("mirror_image",
            id -> EntityType.Builder.of(de.spacers.mob.UranusMob.MirrorImage::new, MobCategory.MONSTER).sized(1.2f, 0.35f).fireImmune().clientTrackingRange(4).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<de.spacers.mob.Toppler>> TOPPLER = ENTITIES.register("toppler",
            id -> EntityType.Builder.of(de.spacers.mob.Toppler::new, MobCategory.MONSTER).sized(2.2f, 2.2f).fireImmune().clientTrackingRange(12).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // life on Neptune (Teil 13zz9)
    public static final Reg<EntityType<de.spacers.mob.NeptuneMob.FrontRider>> FRONT_RIDER = ENTITIES.register("front_rider",
            id -> EntityType.Builder.of(de.spacers.mob.NeptuneMob.FrontRider::new, MobCategory.AMBIENT).sized(0.9f, 0.45f).fireImmune().clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<de.spacers.mob.NeptuneMob.Shroud>> SHROUD = ENTITIES.register("shroud",
            id -> EntityType.Builder.of(de.spacers.mob.NeptuneMob.Shroud::new, MobCategory.MONSTER).notInPeaceful().sized(1.2f, 3.4f).fireImmune().clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<de.spacers.mob.NeptuneMob.IceBorer>> ICE_BORER = ENTITIES.register("ice_borer",
            id -> EntityType.Builder.of(de.spacers.mob.NeptuneMob.IceBorer::new, MobCategory.CREATURE).sized(1.8f, 1.8f).fireImmune().clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<de.spacers.mob.NeptuneMob.Hippocamp>> HIPPOCAMP = ENTITIES.register("hippocamp",
            id -> EntityType.Builder.of(de.spacers.mob.NeptuneMob.Hippocamp::new, MobCategory.CREATURE).sized(1.4f, 2.2f).fireImmune().clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<de.spacers.mob.NeptuneMob.Siren>> SIREN = ENTITIES.register("siren",
            id -> EntityType.Builder.of(de.spacers.mob.NeptuneMob.Siren::new, MobCategory.MONSTER).notInPeaceful().sized(1.6f, 3.2f).fireImmune().clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // the god of the sea, his trident and his team (Teil 13zz10)
    public static final Reg<EntityType<de.spacers.mob.SeaGod>> SEA_GOD = ENTITIES.register("sea_god",
            id -> EntityType.Builder.of(de.spacers.mob.SeaGod::new, MobCategory.MONSTER).sized(6, 20).fireImmune().clientTrackingRange(12).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    /** His son on the far side of Triton (Teil 13zz16). */
    public static final Reg<EntityType<de.spacers.mob.SeaSon>> TRITON = ENTITIES.register("triton",
            id -> EntityType.Builder.of(de.spacers.mob.SeaSon::new, MobCategory.MONSTER).sized(5, 14).fireImmune().clientTrackingRange(12).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<de.spacers.mob.SeaTrident>> SEA_TRIDENT = ENTITIES.register("sea_trident",
            id -> EntityType.Builder.<de.spacers.mob.SeaTrident>of(de.spacers.mob.SeaTrident::new, MobCategory.MISC).sized(3.4f, 3.4f).fireImmune().noSummon().noSave().noLootTable().clientTrackingRange(12).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<de.spacers.mob.SeaSteed>> SEA_STEED = ENTITIES.register("sea_steed",
            id -> EntityType.Builder.<de.spacers.mob.SeaSteed>of(de.spacers.mob.SeaSteed::new, MobCategory.MISC).sized(1.9f, 2.6f).fireImmune().noSummon().noSave().noLootTable().clientTrackingRange(12).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // the eye of Saturn's hexagon (Teil 13zw)
    public static final Reg<EntityType<de.spacers.mob.Organist>> ORGANIST = ENTITIES.register("organist",
            id -> EntityType.Builder.of(de.spacers.mob.Organist::new, MobCategory.MONSTER).sized(2.4f, 9.5f).fireImmune().clientTrackingRange(12).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<de.spacers.mob.Organist.Hand>> ORGANIST_HAND = mob("organist_hand", de.spacers.mob.Organist.Hand::new, 1.7f, 1.1f);
    // Io (Teil 13zl): nothing there burns
    public static final Reg<EntityType<IoMob.CrustRaft>> CRUST_RAFT = ENTITIES.register("crust_raft",
            id -> EntityType.Builder.of(IoMob.CrustRaft::new, MobCategory.CREATURE).sized(2.6f, 0.36f).fireImmune().clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<IoMob.NeedleWalker>> NEEDLE_WALKER = fireproof("needle_walker", IoMob.NeedleWalker::new, 1.5f, 5.4f);
    public static final Reg<EntityType<IoMob.EmberStar>> EMBER_STAR = fireproof("ember_star", IoMob.EmberStar::new, 0.82f, 0.82f);
    public static final Reg<EntityType<IoMob.CinderHoop>> CINDER_HOOP = fireproof("cinder_hoop", IoMob.CinderHoop::new, 0.9f, 2.0f);
    // Ganymede (Teil 13zf)
    public static final Reg<EntityType<GanymedeMob.RiftSpanner>> RIFT_SPANNER = ENTITIES.register("rift_spanner",
            id -> EntityType.Builder.of(GanymedeMob.RiftSpanner::new, MobCategory.CREATURE).sized(1.4f, 0.7f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<GanymedeMob.FilingSwarm>> FILING_SWARM = mob("filing_swarm", GanymedeMob.FilingSwarm::new, 1.1f, 1.3f);
    public static final Reg<EntityType<GanymedeMob.TippingSlab>> TIPPING_SLAB = mob("tipping_slab", GanymedeMob.TippingSlab::new, 2.4f, 1.2f);
    public static final Reg<EntityType<GanymedeMob.LightKite>> LIGHT_KITE = ENTITIES.register("light_kite",
            id -> EntityType.Builder.of(GanymedeMob.LightKite::new, MobCategory.MONSTER).sized(1.1f, 1.0f).clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // Saturn's rings (Teil 13zp)
    public static final Reg<EntityType<RingMob.ShepherdMoon>> SHEPHERD_MOON = ENTITIES.register("shepherd_moon",
            id -> EntityType.Builder.of(RingMob.ShepherdMoon::new, MobCategory.CREATURE).sized(1.5f, 1.6f).clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<RingMob.Bolas>> BOLAS = adrift("bolas", RingMob.Bolas::new, 1.0f, 1.0f);
    public static final Reg<EntityType<RingMob.SpokeFan>> SPOKE_FAN = adrift("spoke_fan", RingMob.SpokeFan::new, 0.9f, 2.4f);
    public static final Reg<EntityType<RingMob.Helmling>> HELMLING = adrift("helmling", RingMob.Helmling::new, 0.9f, 1.5f);
    // Titan (Teil 13zt)
    public static final Reg<EntityType<TitanMob.DuneSkiff>> DUNE_SKIFF = ENTITIES.register("dune_skiff",
            id -> EntityType.Builder.of(TitanMob.DuneSkiff::new, MobCategory.CREATURE).sized(1.6f, 1.1f).clientTrackingRange(10).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<TitanMob.Samara>> SAMARA = adrift("samara", TitanMob.Samara::new, 0.9f, 0.9f);
    public static final Reg<EntityType<TitanMob.MagicIsland>> MAGIC_ISLAND = adrift("magic_island", TitanMob.MagicIsland::new, 2.7f, 0.9f);
    public static final Reg<EntityType<TitanMob.CanyonPiper>> CANYON_PIPER = ENTITIES.register("canyon_piper",
            id -> EntityType.Builder.of(TitanMob.CanyonPiper::new, MobCategory.CREATURE).sized(2.6f, 3f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<TitanMob.SparkTrain>> SPARK_TRAIN = adrift("spark_train", TitanMob.SparkTrain::new, 0.9f, 0.9f);
    public static final Reg<EntityType<de.spacers.mob.CleopatraGuardian>> CLEOPATRA_GUARDIAN = ENTITIES.register("cleopatra_guardian",
            id -> EntityType.Builder.of(de.spacers.mob.CleopatraGuardian::new, MobCategory.MONSTER).sized(3f, 5f).fireImmune().clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<de.spacers.mob.StormLeviathan>> STORM_LEVIATHAN = ENTITIES.register("storm_leviathan",
            id -> EntityType.Builder.of(de.spacers.mob.StormLeviathan::new, MobCategory.MONSTER).sized(10f, 2.5f).fireImmune().clientTrackingRange(16)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // Triton's water spirits (docs/planeten/triton-kreaturen.md, Teil 13zz15)
    public static final Reg<EntityType<de.spacers.mob.TritonMob.Namazu>> NAMAZU = mob("namazu", de.spacers.mob.TritonMob.Namazu::new, 2.6f, 1.5f);
    public static final Reg<EntityType<de.spacers.mob.TritonMob.Vodyanoy>> VODYANOY = mob("vodyanoy", de.spacers.mob.TritonMob.Vodyanoy::new, 1.4f, 1.9f);
    public static final Reg<EntityType<de.spacers.mob.TritonMob.Ilomba>> ILOMBA = mob("ilomba", de.spacers.mob.TritonMob.Ilomba::new, 1.3f, 2.8f);
    public static final Reg<EntityType<de.spacers.mob.Akupara>> AKUPARA = ENTITIES.register("akupara",
            id -> EntityType.Builder.of(de.spacers.mob.Akupara::new, MobCategory.CREATURE).sized(5, 2.2f).clientTrackingRange(16).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    /** The six of the winter camp on Triton, in the order of {@link de.spacers.mob.Crew#NAMES}; no eggs, there is one of each. */
    public static final List<Reg<EntityType<de.spacers.mob.Crew>>> CREW = java.util.stream.IntStream.range(0, 6).mapToObj(i -> ENTITIES.register("crew_" + de.spacers.mob.Crew.NAMES[i],
            id -> EntityType.Builder.<de.spacers.mob.Crew>of((type, level) -> new de.spacers.mob.Crew(type, level, i), MobCategory.MISC).sized(0.6f, 1.85f).eyeHeight(1.65f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)))).toList();
    public static final Reg<EntityType<Core>> CORE = ENTITIES.register("core",
            id -> EntityType.Builder.of(Core::new, MobCategory.MONSTER).sized(5f, 5f).fireImmune().clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<Core.Satellite>> SATELLITE = ENTITIES.register("satellite",
            id -> EntityType.Builder.of(Core.Satellite::new, MobCategory.MONSTER).sized(0.9f, 0.9f).fireImmune().clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<Colossus>> COLOSSUS = ENTITIES.register("colossus",
            id -> EntityType.Builder.of(Colossus::new, MobCategory.MONSTER).sized(2.6f, 5f).fireImmune().clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<Ember>> EMBER = ENTITIES.register("ember",
            id -> EntityType.Builder.<Ember>of(Ember::new, MobCategory.MISC).sized(0.5f, 0.5f).fireImmune().clientTrackingRange(6).updateInterval(5)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<Shard>> SHARD = ENTITIES.register("shard",
            id -> EntityType.Builder.<Shard>of(Shard::new, MobCategory.MISC).sized(0.25f, 0.25f).clientTrackingRange(4).updateInterval(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final Reg<EntityType<AshClump>> ASH_CLUMP = ENTITIES.register("ash_clump",
            id -> EntityType.Builder.<AshClump>of(AshClump::new, MobCategory.MISC).sized(0.4f, 0.4f).fireImmune().clientTrackingRange(6).updateInterval(5)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));

    private static <T extends Mob> Reg<EntityType<T>> mob(String name, EntityType.EntityFactory<T> factory, float w, float h) {
        return ENTITIES.register(name, id -> EntityType.Builder.of(factory, MobCategory.MONSTER).sized(w, h).clientTrackingRange(8)
                .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    }

    /** One that flies without weight: its place is sent every tick. */
    private static <T extends Mob> Reg<EntityType<T>> adrift(String name, EntityType.EntityFactory<T> factory, float w, float h) {
        return ENTITIES.register(name, id -> EntityType.Builder.of(factory, MobCategory.MONSTER).sized(w, h).clientTrackingRange(8).updateInterval(1)
                .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    }

    private static <T extends Mob> Reg<EntityType<T>> fireproof(String name, EntityType.EntityFactory<T> factory, float w, float h) {
        return ENTITIES.register(name, id -> EntityType.Builder.of(factory, MobCategory.MONSTER).sized(w, h).fireImmune().clientTrackingRange(8)
                .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    }

    static {
        egg("regolith_mite", REGOLITH_MITE);
        egg("basalt_guardian", BASALT_GUARDIAN);
        egg("selenite_wisp", SELENITE_WISP);
        egg("dust_wraith", DUST_WRAITH);
        egg("shadow_shard", SHADOW_SHARD);
        egg("rust_crawler", RUST_CRAWLER);
        egg("tube_worm", TUBE_WORM);
        egg("dust_weaver", DUST_WEAVER);
        egg("rime_drifter", RIME_DRIFTER);
        egg("air_newt", AIR_NEWT);
        egg("glow_moth", GLOW_MOTH);
        egg("boulder_roller", BOULDER_ROLLER);
        egg("dust_hopper", DUST_HOPPER);
        egg("glow_burrower", GLOW_BURROWER);
        egg("cliff_strider", CLIFF_STRIDER);
        egg("ash_spitter", ASH_SPITTER);
        egg("graphite_eater", GRAPHITE_EATER);
        egg("hollow_snail", HOLLOW_SNAIL);
        egg("cloud_jelly", CLOUD_JELLY);
        egg("glow_ray", GLOW_RAY);
        egg("lava_slinger", LAVA_SLINGER);
        egg("crevice_lurker", CREVICE_LURKER);
        egg("acid_runner", ACID_RUNNER);
        egg("rift_brood", RIFT_BROOD);
        egg("frost_eater", FROST_EATER);
        egg("floater", FLOATER);
        egg("sinkling", SINKLING);
        egg("cloud_hunter", CLOUD_HUNTER);
        egg("deep_eater", DEEP_EATER);
        egg("lightning_eel", LIGHTNING_EEL);
        egg("ice_swarmer", ICE_SWARMER);
        egg("aurora_wraith", AURORA_WRAITH);
        egg("gas_leech", GAS_LEECH);
        egg("knob_lurker", KNOB_LURKER);
        egg("mirror_beetle", MIRROR_BEETLE);
        egg("frost_tick", FROST_TICK);
        egg("crater_leaper", CRATER_LEAPER);
        egg("lantern_jelly", LANTERN_JELLY);
        egg("vent_crab", VENT_CRAB);
        egg("echo_hunter", ECHO_HUNTER);
        egg("rift_eel", RIFT_EEL);
        egg("plume_colony", PLUME_COLONY);
        egg("crust_raft", CRUST_RAFT);
        egg("needle_walker", NEEDLE_WALKER);
        egg("rift_spanner", RIFT_SPANNER);
        egg("filing_swarm", FILING_SWARM);
        egg("tipping_slab", TIPPING_SLAB);
        egg("light_kite", LIGHT_KITE);
        egg("shepherd_moon", SHEPHERD_MOON);
        egg("bolas", BOLAS);
        egg("spoke_fan", SPOKE_FAN);
        egg("dune_skiff", DUNE_SKIFF);
        egg("samara", SAMARA);
        egg("magic_island", MAGIC_ISLAND);
        egg("canyon_piper", CANYON_PIPER);
        egg("spark_train", SPARK_TRAIN);
        egg("rivetling", RIVETLING);
        egg("front_rider", FRONT_RIDER);
        egg("shroud", SHROUD);
        egg("ice_borer", ICE_BORER);
        egg("hippocamp", HIPPOCAMP);
        egg("siren", SIREN);
        egg("namazu", NAMAZU);
        egg("akupara", AKUPARA);
        egg("vodyanoy", VODYANOY);
        egg("ilomba", ILOMBA);
        egg("fold_crane", FOLD_CRANE);
        egg("mirror_image", MIRROR_IMAGE);
        egg("toppler", TOPPLER);
        egg("sea_god", SEA_GOD);
        egg("triton", TRITON);
        egg("helmling", HELMLING);
        egg("ember_star", EMBER_STAR);
        egg("cinder_hoop", CINDER_HOOP);
    }

    private static <T extends Mob> void caveSpawn(Spawns out, EntityType<T> type) {
        out.add(type, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MarsMob::caveSpawn);
    }

    private static <T extends Mob> void surfaceSpawn(Spawns out, EntityType<T> type) {
        out.add(type, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PhobosMob::surfaceSpawn);
    }

    private static <T extends Mob> void mercurySpawn(Spawns out, EntityType<T> type) {
        out.add(type, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MercuryMob::spawn);
    }

    private static void egg(String mob, Reg<? extends EntityType<?>> type) {
        ITEMS.registerItem(mob + "_spawn_egg", p -> new SpawnEggItem(p.spawnEgg(type.get())));
    }

    static {
        DENSITY_FUNCTIONS.register("craters", () -> CraterDensity.CODEC);
        DENSITY_FUNCTIONS.register("moon_pole", () -> CraterDensity.POLE_CODEC);
        DENSITY_FUNCTIONS.register("mars_height", () -> MarsDensity.HEIGHT_CODEC);
        DENSITY_FUNCTIONS.register("mars_region", () -> MarsDensity.REGION_CODEC);
        DENSITY_FUNCTIONS.register("mars_caves", () -> MarsDensity.CAVES_CODEC);
        DENSITY_FUNCTIONS.register("mars_near_tube", () -> MarsDensity.NEAR_TUBE_CODEC);
        for (PhobosDensity f : PhobosDensity.values()) DENSITY_FUNCTIONS.register(f.name().toLowerCase(java.util.Locale.ROOT), f::codec);
        for (de.spacers.world.MercuryDensity f : de.spacers.world.MercuryDensity.values()) DENSITY_FUNCTIONS.register(f.name().toLowerCase(java.util.Locale.ROOT), f::codec);
        for (de.spacers.world.VenusDensity f : de.spacers.world.VenusDensity.values()) DENSITY_FUNCTIONS.register(f.name().toLowerCase(java.util.Locale.ROOT), f::codec);
        for (de.spacers.world.CallistoDensity f : de.spacers.world.CallistoDensity.values()) DENSITY_FUNCTIONS.register(f.name().toLowerCase(java.util.Locale.ROOT), f::codec);
        for (de.spacers.world.JovianDensity f : de.spacers.world.JovianDensity.values()) DENSITY_FUNCTIONS.register(f.name().toLowerCase(java.util.Locale.ROOT), f::codec);
        for (de.spacers.world.EuropaDensity f : de.spacers.world.EuropaDensity.values()) DENSITY_FUNCTIONS.register(f.name().toLowerCase(java.util.Locale.ROOT), f::codec);
        for (de.spacers.world.RingDensity f : de.spacers.world.RingDensity.values()) DENSITY_FUNCTIONS.register(f.name().toLowerCase(java.util.Locale.ROOT), f::codec);
        for (de.spacers.world.TitanDensity f : de.spacers.world.TitanDensity.values()) DENSITY_FUNCTIONS.register(f.name().toLowerCase(java.util.Locale.ROOT), f::codec);
        for (de.spacers.world.TritonDensity f : de.spacers.world.TritonDensity.values()) DENSITY_FUNCTIONS.register(f.name().toLowerCase(java.util.Locale.ROOT), f::codec);
        for (de.spacers.world.UranusDensity f : de.spacers.world.UranusDensity.values()) DENSITY_FUNCTIONS.register(f.name().toLowerCase(java.util.Locale.ROOT), f::codec);
        MATERIAL_RULES.register("uranus", () -> de.spacers.world.UranusDensity.Rule.CODEC);
        MATERIAL_RULES.register("titan", () -> de.spacers.world.TitanDensity.Rule.CODEC);
        MATERIAL_RULES.register("triton", () -> de.spacers.world.TritonDensity.Rule.CODEC);
        MATERIAL_RULES.register("neptune", () -> de.spacers.world.RingDensity.IceRule.CODEC);
        MATERIAL_RULES.register("saturn_rings", () -> de.spacers.world.RingDensity.Rule.CODEC);
        MATERIAL_RULES.register("europa", () -> de.spacers.world.EuropaDensity.Rule.CODEC);
        MATERIAL_RULES.register("ganymede", () -> de.spacers.world.JovianDensity.GanymedeRule.CODEC);
        MATERIAL_RULES.register("io", () -> de.spacers.world.JovianDensity.IoRule.CODEC);
        FEATURE_TYPES.register("magma_chamber", () -> MagmaChamberFeature.CODEC);
        FEATURE_TYPES.register("phobos_monolith", () -> de.spacers.world.MonolithFeature.CODEC);
        FEATURE_TYPES.register("hollow_snails", () -> de.spacers.world.HollowSnailFeature.CODEC);
        FEATURE_TYPES.register("acid_geysers", () -> de.spacers.world.AcidGeyserFeature.CODEC);
        FEATURE_TYPES.register("hoarfrost", () -> de.spacers.world.HoarfrostFeature.CODEC);
        FEATURE_TYPES.register("cleopatra", () -> de.spacers.world.CleopatraFeature.CODEC);
        FEATURE_TYPES.register("kraken_altar", () -> de.spacers.world.KrakenAltarFeature.CODEC);
        FEATURE_TYPES.register("toppler_altar", () -> de.spacers.world.TopplerAltarFeature.CODEC);
        FEATURE_TYPES.register("jump_crystals", () -> de.spacers.world.JumpCrystalFeature.CODEC);
        PLACEMENT_MODIFIERS.register("polar", () -> PolarFilter.CODEC);
        PLACEMENT_MODIFIERS.register("near_lava_tube", () -> NearTubeFilter.CODEC);
        LavaTube.TYPE = STRUCTURE_TYPES.register("lava_tube", () -> () -> LavaTube.CODEC);
        LavaTube.MOBS = List.of(REGOLITH_MITE, BASALT_GUARDIAN, SELENITE_WISP, DUST_WRAITH);
        LavaTube.PIECE = STRUCTURE_PIECES.register("lava_tube", () -> (StructurePieceType.ContextlessType) LavaTube.Piece::new);
        FreighterWreck.TYPE = STRUCTURE_TYPES.register("freighter_wreck", () -> () -> FreighterWreck.CODEC);
        FreighterWreck.PIECE = STRUCTURE_PIECES.register("freighter_wreck", () -> (StructurePieceType.ContextlessType) FreighterWreck.Piece::new);
        IceStation.TYPE = STRUCTURE_TYPES.register("ice_station", () -> () -> IceStation.CODEC);
        IceStation.PIECE = STRUCTURE_PIECES.register("ice_station", () -> (StructurePieceType.ContextlessType) IceStation.Piece::new);
        VenusProbe.TYPE = STRUCTURE_TYPES.register("venus_probe", () -> () -> VenusProbe.CODEC);
        VenusProbe.PIECE = STRUCTURE_PIECES.register("venus_probe", () -> (StructurePieceType.ContextlessType) VenusProbe.Piece::new);
        de.spacers.world.SulfurMine.TYPE = STRUCTURE_TYPES.register("sulfur_mine", () -> () -> de.spacers.world.SulfurMine.CODEC);
        de.spacers.world.SulfurMine.PIECE = STRUCTURE_PIECES.register("sulfur_mine", () -> (StructurePieceType.ContextlessType) de.spacers.world.SulfurMine.Piece::new);
        CloudStation.TYPE = STRUCTURE_TYPES.register("cloud_station", () -> () -> CloudStation.CODEC);
        CloudStation.PIECE = STRUCTURE_PIECES.register("cloud_station", () -> (StructurePieceType.ContextlessType) CloudStation.Piece::new);
        de.spacers.world.JupiterBuild.TYPE = STRUCTURE_TYPES.register("jupiter_build", () -> () -> de.spacers.world.JupiterBuild.CODEC);
        de.spacers.world.JupiterBuild.PIECE = STRUCTURE_PIECES.register("jupiter_build", () -> (StructurePieceType.ContextlessType) de.spacers.world.JupiterBuild.Piece::new);
        de.spacers.world.CallistoBase.TYPE = STRUCTURE_TYPES.register("callisto_base", () -> () -> de.spacers.world.CallistoBase.CODEC);
        de.spacers.world.CallistoBase.PIECE = STRUCTURE_PIECES.register("callisto_base", () -> (StructurePieceType.ContextlessType) de.spacers.world.CallistoBase.Piece::new);
        de.spacers.world.EuropaStation.TYPE = STRUCTURE_TYPES.register("europa_station", () -> () -> de.spacers.world.EuropaStation.CODEC);
        de.spacers.world.EuropaStation.PIECE = STRUCTURE_PIECES.register("europa_station", () -> (StructurePieceType.ContextlessType) de.spacers.world.EuropaStation.Piece::new);
        de.spacers.world.IoObservatory.TYPE = STRUCTURE_TYPES.register("io_observatory", () -> () -> de.spacers.world.IoObservatory.CODEC);
        de.spacers.world.IoObservatory.PIECE = STRUCTURE_PIECES.register("io_observatory", () -> (StructurePieceType.ContextlessType) de.spacers.world.IoObservatory.Piece::new);
        de.spacers.world.WinterCamp.TYPE = STRUCTURE_TYPES.register("winter_camp", () -> () -> de.spacers.world.WinterCamp.CODEC);
        de.spacers.world.WinterCamp.PIECE = STRUCTURE_PIECES.register("winter_camp", () -> (StructurePieceType.ContextlessType) de.spacers.world.WinterCamp.Piece::new);
        de.spacers.world.Harbour.TYPE = STRUCTURE_TYPES.register("harbour", () -> () -> de.spacers.world.Harbour.CODEC);
        de.spacers.world.Harbour.PIECE = STRUCTURE_PIECES.register("harbour", () -> (StructurePieceType.ContextlessType) de.spacers.world.Harbour.Piece::new);
        de.spacers.world.HuygensProbe.TYPE = STRUCTURE_TYPES.register("huygens_probe", () -> () -> de.spacers.world.HuygensProbe.CODEC);
        de.spacers.world.HuygensProbe.PIECE = STRUCTURE_PIECES.register("huygens_probe", () -> (StructurePieceType.ContextlessType) de.spacers.world.HuygensProbe.Piece::new);
        de.spacers.world.DriftStation.TYPE = STRUCTURE_TYPES.register("drift_station", () -> () -> de.spacers.world.DriftStation.CODEC);
        de.spacers.world.DriftStation.PIECE = STRUCTURE_PIECES.register("drift_station", () -> (StructurePieceType.ContextlessType) de.spacers.world.DriftStation.Piece::new);
        de.spacers.world.ThroneHall.TYPE = STRUCTURE_TYPES.register("throne_hall", () -> () -> de.spacers.world.ThroneHall.CODEC);
        de.spacers.world.ThroneHall.PIECE = STRUCTURE_PIECES.register("throne_hall", () -> (StructurePieceType.ContextlessType) de.spacers.world.ThroneHall.Piece::new);
        de.spacers.world.ListeningPost.TYPE = STRUCTURE_TYPES.register("listening_post", () -> () -> de.spacers.world.ListeningPost.CODEC);
        de.spacers.world.ListeningPost.PIECE = STRUCTURE_PIECES.register("listening_post", () -> (StructurePieceType.ContextlessType) de.spacers.world.ListeningPost.Piece::new);
        de.spacers.world.IceMine.TYPE = STRUCTURE_TYPES.register("ice_mine", () -> () -> de.spacers.world.IceMine.CODEC);
        de.spacers.world.IceMine.PIECE = STRUCTURE_PIECES.register("ice_mine", () -> (StructurePieceType.ContextlessType) de.spacers.world.IceMine.Piece::new);
        OilField.TYPE = STRUCTURE_TYPES.register("oil_field", () -> () -> OilField.CODEC);
        OilField.PIECE = STRUCTURE_PIECES.register("oil_field", () -> (StructurePieceType.ContextlessType) OilField.Piece::new);
    }

    static {
        TABS.register("main", () -> Platform.get().tab().title(Component.translatable("itemGroup.spacers"))
                .icon(() -> new ItemStack(COCKPIT.get()))
                .displayItems((params, out) -> ITEMS.entries().forEach(r -> out.accept(r.get()))).build());
    }

    private Content() {}

    private static FluidSpec fuelSpec() {
        return new FluidSpec("fuel", () -> FUEL.get(), () -> FLOWING_FUEL.get(), () -> FUEL_BLOCK.get(), () -> FUEL_BUCKET.get(), 5, 4, 1);
    }

    private static FluidSpec oilSpec() {
        // thick: spreads slowly and not far, like lava in the Overworld
        return new FluidSpec("crude_oil", () -> CRUDE_OIL.get(), () -> FLOWING_CRUDE_OIL.get(), () -> CRUDE_OIL_BLOCK.get(), () -> CRUDE_OIL_BUCKET.get(), 30, 2, 2);
    }

    private static FluidSpec methaneSpec() {
        return new FluidSpec("methane", () -> METHANE.get(), () -> FLOWING_METHANE.get(), () -> METHANE_BLOCK.get(), () -> METHANE_BUCKET.get(), 5, 4, 1);
    }

    private static FluidSpec oxygenSpec() {
        return new FluidSpec("oxygen", () -> LIQUID_OXYGEN.get(), () -> FLOWING_OXYGEN.get(), () -> OXYGEN_BLOCK.get(), () -> OXYGEN_BUCKET.get(), 5, 4, 1);
    }

    private static FluidSpec fusionFuelSpec() {
        return new FluidSpec("fusion_fuel", () -> FUSION_FUEL.get(), () -> FLOWING_FUSION_FUEL.get(), () -> FUSION_FUEL_BLOCK.get(), () -> FUSION_FUEL_BUCKET.get(), 5, 4, 1);
    }

    private static FluidSpec hydrogenSpec() {
        return new FluidSpec("hydrogen", () -> HYDROGEN.get(), () -> FLOWING_HYDROGEN.get(), () -> HYDROGEN_BLOCK.get(), () -> HYDROGEN_BUCKET.get(), 5, 4, 1);
    }

    /** Loads the class, which notes down every entry in its {@link Registrar}; the loader creates them after that. */
    public static void init() {}

    public static void attributes(BiConsumer<EntityType<? extends LivingEntity>, AttributeSupplier> out) {
        out.accept(REGOLITH_MITE.get(), DungeonMob.Mite.attributes().build());
        out.accept(BASALT_GUARDIAN.get(), DungeonMob.Guardian.attributes().build());
        out.accept(SELENITE_WISP.get(), DungeonMob.Wisp.attributes().build());
        out.accept(DUST_WRAITH.get(), DungeonMob.Wraith.attributes().build());
        out.accept(SHADOW_SHARD.get(), DungeonMob.Shade.attributes().build());
        out.accept(NAMAZU.get(), de.spacers.mob.TritonMob.Namazu.attributes().build());
        out.accept(VODYANOY.get(), de.spacers.mob.TritonMob.Vodyanoy.attributes().build());
        out.accept(ILOMBA.get(), de.spacers.mob.TritonMob.Ilomba.attributes().build());
        out.accept(AKUPARA.get(), de.spacers.mob.Akupara.attributes().build());
        CREW.forEach(c -> out.accept(c.get(), de.spacers.mob.Crew.attributes().build()));
        out.accept(CORE.get(), Core.attributes().build());
        out.accept(SATELLITE.get(), Core.Satellite.attributes().build());
        out.accept(RUST_CRAWLER.get(), MarsMob.Crawler.attributes().build());
        out.accept(TUBE_WORM.get(), MarsMob.Worm.attributes().build());
        out.accept(DUST_WEAVER.get(), MarsMob.Weaver.attributes().build());
        out.accept(RIME_DRIFTER.get(), MarsMob.Drifter.attributes().build());
        out.accept(AIR_NEWT.get(), MarsMob.Newt.attributes().build());
        out.accept(GLOW_MOTH.get(), PhobosMob.Moth.attributes().build());
        out.accept(COLOSSUS.get(), Colossus.attributes().build());
        out.accept(CLEOPATRA_GUARDIAN.get(), de.spacers.mob.CleopatraGuardian.attributes().build());
        out.accept(STORM_LEVIATHAN.get(), de.spacers.mob.StormLeviathan.attributes().build());
        out.accept(BOULDER_ROLLER.get(), PhobosMob.Roller.attributes().build());
        out.accept(DUST_HOPPER.get(), PhobosMob.Hopper.attributes().build());
        out.accept(GLOW_BURROWER.get(), MercuryMob.Burrower.attributes().build());
        out.accept(CLIFF_STRIDER.get(), MercuryMob.Strider.attributes().build());
        out.accept(ASH_SPITTER.get(), MercuryMob.Spitter.attributes().build());
        out.accept(GRAPHITE_EATER.get(), MercuryMob.Eater.attributes().build());
        out.accept(HOLLOW_SNAIL.get(), MercuryMob.Snail.attributes().build());
        out.accept(CLOUD_JELLY.get(), VenusMob.Jelly.attributes().build());
        out.accept(GLOW_RAY.get(), VenusMob.Ray.attributes().build());
        out.accept(LAVA_SLINGER.get(), VenusMob.Slinger.attributes().build());
        out.accept(CREVICE_LURKER.get(), VenusMob.Lurker.attributes().build());
        out.accept(ACID_RUNNER.get(), VenusMob.Runner.attributes().build());
        out.accept(RIFT_BROOD.get(), VenusMob.Brood.attributes().build());
        out.accept(FROST_EATER.get(), VenusMob.FrostEater.attributes().build());
        out.accept(FLOATER.get(), JupiterMob.Floater.attributes().build());
        out.accept(SINKLING.get(), JupiterMob.Sinkling.attributes().build());
        out.accept(CLOUD_HUNTER.get(), JupiterMob.Hunter.attributes().build());
        out.accept(DEEP_EATER.get(), JupiterMob.DeepEater.attributes().build());
        out.accept(LIGHTNING_EEL.get(), JupiterMob.LightningEel.attributes().build());
        out.accept(ICE_SWARMER.get(), JupiterMob.IceSwarmer.attributes().build());
        out.accept(AURORA_WRAITH.get(), JupiterMob.AuroraWraith.attributes().build());
        out.accept(GAS_LEECH.get(), JupiterMob.GasLeech.attributes().build());
        out.accept(KNOB_LURKER.get(), CallistoMob.KnobLurker.attributes().build());
        out.accept(MIRROR_BEETLE.get(), CallistoMob.MirrorBeetle.attributes().build());
        out.accept(FROST_TICK.get(), CallistoMob.FrostTick.attributes().build());
        out.accept(CRATER_LEAPER.get(), CallistoMob.CraterLeaper.attributes().build());
        out.accept(VENT_KRAKEN.get(), de.spacers.mob.VentKraken.attributes().build());
        out.accept(RIVETLING.get(), de.spacers.mob.UranusMob.Rivetling.attributes().build());
        out.accept(FRONT_RIDER.get(), de.spacers.mob.NeptuneMob.FrontRider.attributes().build());
        out.accept(SHROUD.get(), de.spacers.mob.NeptuneMob.Shroud.attributes().build());
        out.accept(ICE_BORER.get(), de.spacers.mob.NeptuneMob.IceBorer.attributes().build());
        out.accept(HIPPOCAMP.get(), de.spacers.mob.NeptuneMob.Hippocamp.attributes().build());
        out.accept(SIREN.get(), de.spacers.mob.NeptuneMob.Siren.attributes().build());
        out.accept(FOLD_CRANE.get(), de.spacers.mob.UranusMob.FoldCrane.attributes().build());
        out.accept(MIRROR_IMAGE.get(), de.spacers.mob.UranusMob.MirrorImage.attributes().build());
        out.accept(TOPPLER.get(), de.spacers.mob.Toppler.attributes().build());
        out.accept(SEA_GOD.get(), de.spacers.mob.SeaGod.attributes().build());
        out.accept(TRITON.get(), de.spacers.mob.SeaSon.attributes().build());
        out.accept(ORGANIST.get(), de.spacers.mob.Organist.attributes().build());
        out.accept(ORGANIST_HAND.get(), de.spacers.mob.Organist.Hand.attributes().build());
        out.accept(LANTERN_JELLY.get(), EuropaMob.LanternJelly.attributes().build());
        out.accept(VENT_CRAB.get(), EuropaMob.VentCrab.attributes().build());
        out.accept(ECHO_HUNTER.get(), EuropaMob.EchoHunter.attributes().build());
        out.accept(RIFT_EEL.get(), EuropaMob.RiftEel.attributes().build());
        out.accept(PLUME_COLONY.get(), EuropaMob.PlumeColony.attributes().build());
        out.accept(CRUST_RAFT.get(), IoMob.CrustRaft.attributes().build());
        out.accept(NEEDLE_WALKER.get(), IoMob.NeedleWalker.attributes().build());
        out.accept(EMBER_STAR.get(), IoMob.EmberStar.attributes().build());
        out.accept(CINDER_HOOP.get(), IoMob.CinderHoop.attributes().build());
        out.accept(RIFT_SPANNER.get(), GanymedeMob.RiftSpanner.attributes().build());
        out.accept(FILING_SWARM.get(), GanymedeMob.FilingSwarm.attributes().build());
        out.accept(TIPPING_SLAB.get(), GanymedeMob.TippingSlab.attributes().build());
        out.accept(LIGHT_KITE.get(), GanymedeMob.LightKite.attributes().build());
        out.accept(SHEPHERD_MOON.get(), RingMob.ShepherdMoon.attributes().build());
        out.accept(BOLAS.get(), RingMob.Bolas.attributes().build());
        out.accept(SPOKE_FAN.get(), RingMob.SpokeFan.attributes().build());
        out.accept(DUNE_SKIFF.get(), TitanMob.DuneSkiff.attributes().build());
        out.accept(SAMARA.get(), TitanMob.Samara.attributes().build());
        out.accept(MAGIC_ISLAND.get(), TitanMob.MagicIsland.attributes().build());
        out.accept(CANYON_PIPER.get(), TitanMob.CanyonPiper.attributes().build());
        out.accept(SPARK_TRAIN.get(), TitanMob.SparkTrain.attributes().build());
        out.accept(HELMLING.get(), RingMob.Helmling.attributes().build());
    }

    /** The loader's registry of spawn rules; ours replace what was there. */
    public interface Spawns {
        <T extends Mob> void add(EntityType<T> type, SpawnPlacementType placement, Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate);
    }

    public static void spawns(Spawns out) {
        caveSpawn(out, RUST_CRAWLER.get());
        caveSpawn(out, TUBE_WORM.get());
        caveSpawn(out, DUST_WEAVER.get());
        caveSpawn(out, RIME_DRIFTER.get());
        caveSpawn(out, AIR_NEWT.get());
        out.add(GLOW_MOTH.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PhobosMob::mothSpawn);
        surfaceSpawn(out, BOULDER_ROLLER.get());
        surfaceSpawn(out, DUST_HOPPER.get());
        mercurySpawn(out, GLOW_BURROWER.get());
        mercurySpawn(out, CLIFF_STRIDER.get());
        mercurySpawn(out, ASH_SPITTER.get());
        mercurySpawn(out, GRAPHITE_EATER.get());
        mercurySpawn(out, KNOB_LURKER.get()); // Callisto: the same rule (night, by day rarely)
        out.add(MIRROR_BEETLE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PhobosMob::mothSpawn);
        out.add(CRATER_LEAPER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PhobosMob::mothSpawn);
        out.add(HOLLOW_SNAIL.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PhobosMob::mothSpawn);
        out.add(GLOW_RAY.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, VenusMob::spawn);
        out.add(CREVICE_LURKER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, VenusMob::spawn);
        out.add(FROST_EATER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, VenusMob::spawn);
        out.add(LAVA_SLINGER.get(), SpawnPlacementTypes.IN_LAVA, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, VenusMob::lavaSpawn);
    }
}
