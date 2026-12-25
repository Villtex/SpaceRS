package de.spacers;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;

import java.util.List;
import java.util.function.Supplier;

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
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.util.ColorRGBA;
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
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

/** Blocks, items, the fuel fluid, block entities and entities of SpaceRS. */
public final class Content {
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SpaceRS.MODID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SpaceRS.MODID);
    private static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, SpaceRS.MODID);
    private static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, SpaceRS.MODID);
    private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, SpaceRS.MODID);
    private static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, SpaceRS.MODID);
    private static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, SpaceRS.MODID);
    private static final DeferredRegister<MapCodec<? extends DensityFunction>> DENSITY_FUNCTIONS = DeferredRegister.create(Registries.DENSITY_FUNCTION_TYPE, SpaceRS.MODID);
    private static final DeferredRegister<MapCodec<? extends net.minecraft.world.level.levelgen.material.rule.MaterialRule>> MATERIAL_RULES =
            DeferredRegister.create(Registries.MATERIAL_RULE_TYPE, SpaceRS.MODID);
    private static final DeferredRegister<MapCodec<? extends Feature>> FEATURE_TYPES = DeferredRegister.create(Registries.FEATURE_TYPE, SpaceRS.MODID);
    private static final DeferredRegister<MapCodec<? extends PlacementModifier>> PLACEMENT_MODIFIERS = DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, SpaceRS.MODID);
    private static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES = DeferredRegister.create(Registries.STRUCTURE_TYPE, SpaceRS.MODID);
    private static final DeferredRegister<StructurePieceType> STRUCTURE_PIECES = DeferredRegister.create(Registries.STRUCTURE_PIECE, SpaceRS.MODID);
    private static final DeferredRegister<AttachmentType<?>> ATTACHMENTS = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, SpaceRS.MODID);
    private static final DeferredRegister.DataComponents COMPONENTS = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, SpaceRS.MODID);
    private static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(Registries.PARTICLE_TYPE, SpaceRS.MODID);
    private static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, SpaceRS.MODID);
    private static final DeferredRegister<MapDecorationType> MAP_DECORATIONS = DeferredRegister.create(Registries.MAP_DECORATION_TYPE, SpaceRS.MODID);
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SpaceRS.MODID);

    private static BlockBehaviour.Properties metal() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(3, 6).sound(SoundType.METAL).requiresCorrectToolForDrops();
    }

    public static final DeferredBlock<CockpitBlock> COCKPIT = BLOCKS.registerBlock("cockpit", CockpitBlock::new, () -> metal().noOcclusion());
    public static final DeferredBlock<NavComputerBlock> NAV_COMPUTER = BLOCKS.registerBlock("nav_computer", NavComputerBlock::new, () -> metal().noOcclusion());
    public static final DeferredBlock<JumpDriveBlock> JUMP_DRIVE = BLOCKS.registerBlock("jump_drive", JumpDriveBlock::new,
            () -> metal().noOcclusion().lightLevel(s -> s.getValue(BlockStateProperties.LIT) ? 12 : 0));
    // shipyard gantry (docs/ENTWURF.md 12, 07.12.2026); the truss is never placed, only its model is drawn as the bridge
    public static final DeferredBlock<de.spacers.ship.GantryBlock> GANTRY = BLOCKS.registerBlock("gantry", de.spacers.ship.GantryBlock::new, Content::metal);
    public static final DeferredBlock<de.spacers.ship.GantryRailBlock> GANTRY_RAIL = BLOCKS.registerBlock("gantry_rail", de.spacers.ship.GantryRailBlock::new,
            () -> metal().noOcclusion());
    public static final DeferredBlock<Block> GANTRY_TRUSS = BLOCKS.registerSimpleBlock("gantry_truss", () -> metal().noOcclusion().noLootTable());
    // shortcut: no recipe yet, like the drive (Teil 14c); creative and commands only
    public static final DeferredItem<Item> JUMP_CRYSTAL = ITEMS.registerSimpleItem("jump_crystal");
    public static final DeferredBlock<EngineBlock> ENGINE = BLOCKS.registerBlock("engine", p -> new EngineBlock(p, 200_000, 2, () -> Content.FUEL.get()), () -> metal().noOcclusion());
    public static final DeferredBlock<FuelTankBlock> FUEL_TANK = BLOCKS.registerBlock("fuel_tank", p -> new FuelTankBlock(p, 16_000), () -> metal().noOcclusion());
    // titanium tier (Teil 12c): 2.5× the thrust for 2× the fuel, 4× the tank; burns hydrogen (06.12.2026)
    public static final DeferredBlock<EngineBlock> TITANIUM_ENGINE = BLOCKS.registerBlock("titanium_engine",
            p -> new EngineBlock(p, 500_000, 4, () -> Content.HYDROGEN.get()), () -> metal().noOcclusion());
    public static final DeferredBlock<FuelTankBlock> TITANIUM_FUEL_TANK = BLOCKS.registerBlock("titanium_fuel_tank", p -> new FuelTankBlock(p, 64_000), () -> metal().noOcclusion());
    // carbon tier (Teil 13i, docs/planeten/merkur.md): 2× the titanium thrust for the same fuel
    public static final DeferredBlock<EngineBlock> CARBON_ENGINE = BLOCKS.registerBlock("carbon_engine",
            p -> new EngineBlock(p, 1_000_000, 4, () -> Content.HYDROGEN.get()), () -> metal().noOcclusion());
    // titanium building blocks (Teil 17p): ingot storage, a light hull plate (iron's strength, a quarter of its mass), an airtight door
    public static final DeferredBlock<Block> TITANIUM_BLOCK = BLOCKS.registerSimpleBlock("titanium_block",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final DeferredBlock<Block> TITANIUM_HULL = BLOCKS.registerSimpleBlock("titanium_hull",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.COLOR_LIGHT_GRAY));
    /** Ship block: on Jupiter it fills the ship's tanks with hydrogen while flying (ship/GasScoop, Teil 13v). */
    public static final DeferredBlock<Block> GAS_SCOOP = BLOCKS.registerSimpleBlock("gas_scoop", () -> metal());
    /** Opens by hand like a wooden door; the only door that keeps air in when closed (OxygenGeneratorBlockEntity.seals). */
    private static final BlockSetType TITANIUM = BlockSetType.register(new BlockSetType("spacers_titanium", true, false, false,
            BlockSetType.PressurePlateSensitivity.MOBS, SoundType.METAL, SoundEvents.IRON_DOOR_CLOSE, SoundEvents.IRON_DOOR_OPEN,
            SoundEvents.IRON_TRAPDOOR_CLOSE, SoundEvents.IRON_TRAPDOOR_OPEN, SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF,
            SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON, SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON));
    public static final DeferredBlock<DoorBlock> PRESSURE_DOOR = BLOCKS.registerBlock("pressure_door", p -> new DoorBlock(TITANIUM, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_DOOR).mapColor(MapColor.COLOR_LIGHT_GRAY));
    /** Ceramic tiles on a titanium frame: the body of the heat shield multiblock ({@link HeatShieldBlockEntity}). */
    public static final DeferredBlock<Block> HEAT_SHIELD = BLOCKS.registerSimpleBlock("heat_shield", () -> BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_BLACK).strength(3, 6).sound(SoundType.DEEPSLATE_TILES).requiresCorrectToolForDrops());
    public static final DeferredBlock<HeatShieldBlock> HEAT_SHIELD_CONTROLLER = BLOCKS.registerBlock("heat_shield_controller", HeatShieldBlock::new, Content::metal);
    public static final DeferredBlock<HeatShieldBlock.Emitter> HEAT_SHIELD_EMITTER = BLOCKS.registerBlock("heat_shield_emitter", HeatShieldBlock.Emitter::new,
            () -> metal().noOcclusion().lightLevel(s -> s.getValue(BlockStateProperties.LIT) ? 10 : 0));

    // moon surface (docs/planeten/mond.md)
    public static final DeferredBlock<Block> REGOLITH = BLOCKS.registerSimpleBlock("regolith",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).strength(0.5f).sound(SoundType.SAND));
    /** Dark top layer of the maria, so they look dark from above and from space (Teil 17o). */
    public static final DeferredBlock<Block> MARE_REGOLITH = BLOCKS.registerSimpleBlock("mare_regolith",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(0.5f).sound(SoundType.SAND));
    public static final DeferredBlock<Block> MOON_STONE = BLOCKS.registerSimpleBlock("moon_stone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MARE_BASALT = BLOCKS.registerSimpleBlock("mare_basalt",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_GRAY));

    // moon resources (Teil 12c)
    public static final DeferredBlock<DropExperienceBlock> MOON_IRON_ORE = BLOCKS.registerBlock("moon_iron_ore",
            p -> new DropExperienceBlock(ConstantInt.of(0), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE));
    public static final DeferredBlock<DropExperienceBlock> ILMENITE_ORE = BLOCKS.registerBlock("ilmenite_ore",
            p -> new DropExperienceBlock(ConstantInt.of(0), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE).mapColor(MapColor.COLOR_GRAY));
    public static final DeferredBlock<DropExperienceBlock> HELIUM3_REGOLITH = BLOCKS.registerBlock("helium3_regolith",
            p -> new DropExperienceBlock(UniformInt.of(0, 2), p),
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).strength(0.6f).sound(SoundType.SAND));
    public static final DeferredBlock<Block> MOON_ICE = BLOCKS.registerSimpleBlock("moon_ice",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_ICE).strength(1.5f).requiresCorrectToolForDrops());
    // mars surface and resources (docs/planeten/mars.md, Teil 13a)
    public static final DeferredBlock<ColoredFallingBlock> MARS_SAND = BLOCKS.registerBlock("mars_sand", p -> new ColoredFallingBlock(new ColorRGBA(0xFFB5603A), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_SAND).mapColor(MapColor.TERRACOTTA_ORANGE));
    public static final DeferredBlock<ColoredFallingBlock> BASALT_SAND = BLOCKS.registerBlock("basalt_sand", p -> new ColoredFallingBlock(new ColorRGBA(0xFF3D3A3A), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.COLOR_BLACK));
    public static final DeferredBlock<Block> MARS_STONE = BLOCKS.registerSimpleBlock("mars_stone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.TERRACOTTA_RED));
    public static final DeferredBlock<Block> MARS_COBBLESTONE = BLOCKS.registerSimpleBlock("mars_cobblestone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE).mapColor(MapColor.TERRACOTTA_RED));
    public static final DeferredBlock<Block> MARS_BRICKS = BLOCKS.registerSimpleBlock("mars_bricks",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS).mapColor(MapColor.TERRACOTTA_RED));
    public static final DeferredBlock<Block> MARS_MUDSTONE = BLOCKS.registerSimpleBlock("mars_mudstone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.TERRACOTTA_YELLOW).strength(1.2f, 4));
    public static final DeferredBlock<Block> POLAR_ICE = BLOCKS.registerSimpleBlock("polar_ice",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_ICE).strength(1.5f).requiresCorrectToolForDrops());
    /** Frozen CO2: sublimates when broken (no drops), never melts. */
    public static final DeferredBlock<Block> DRY_ICE = BLOCKS.registerSimpleBlock("dry_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(0.8f).sound(SoundType.SNOW).noLootTable());
    public static final DeferredBlock<DropExperienceBlock> HEMATITE_ORE = BLOCKS.registerBlock("hematite_ore",
            p -> new DropExperienceBlock(ConstantInt.of(0), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE).mapColor(MapColor.TERRACOTTA_RED));
    public static final DeferredBlock<DropExperienceBlock> OLIVINE_ORE = BLOCKS.registerBlock("olivine_ore",
            p -> new DropExperienceBlock(UniformInt.of(2, 5), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.EMERALD_ORE).mapColor(MapColor.TERRACOTTA_RED));
    public static final DeferredBlock<DropExperienceBlock> PERCHLORATE_SAND = BLOCKS.registerBlock("perchlorate_sand",
            p -> new DropExperienceBlock(UniformInt.of(0, 1), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_SAND).mapColor(MapColor.TERRACOTTA_ORANGE));
    // phobos and deimos surface (docs/planeten/phobos.md, Teil 13d)
    public static final DeferredBlock<Block> PHOBOS_DUST = BLOCKS.registerSimpleBlock("phobos_dust",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BROWN).strength(0.5f).sound(SoundType.SAND));
    public static final DeferredBlock<Block> PHOBOS_BLUE_DUST = BLOCKS.registerSimpleBlock("phobos_blue_dust",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_CYAN).strength(0.5f).sound(SoundType.SAND));
    public static final DeferredBlock<Block> PHOBOS_STONE = BLOCKS.registerSimpleBlock("phobos_stone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BROWN));
    public static final DeferredBlock<DropExperienceBlock> CHONDRITE_ORE = BLOCKS.registerBlock("chondrite_ore",
            p -> new DropExperienceBlock(UniformInt.of(0, 2), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COAL_ORE).mapColor(MapColor.COLOR_BROWN));
    // mercury surface (docs/planeten/merkur.md, Teil 13h)
    public static final DeferredBlock<ColoredFallingBlock> MERCURY_DUST = BLOCKS.registerBlock("mercury_dust", p -> new ColoredFallingBlock(new ColorRGBA(0xFF5F5A55), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.TERRACOTTA_GRAY));
    public static final DeferredBlock<Block> MERCURY_STONE = BLOCKS.registerSimpleBlock("mercury_stone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MERCURY_COBBLESTONE = BLOCKS.registerSimpleBlock("mercury_cobblestone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE).mapColor(MapColor.STONE));
    public static final DeferredBlock<Block> MERCURY_BRICKS = BLOCKS.registerSimpleBlock("mercury_bricks",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS).mapColor(MapColor.STONE));
    // europa: ice shell and sea floor (docs/planeten/europa.md, Teil 13zg); the ice is not slippery, the whole surface is made of it
    public static final DeferredBlock<Block> EUROPA_ICE = BLOCKS.registerSimpleBlock("europa_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(0.8f).sound(SoundType.GLASS));
    public static final DeferredBlock<Block> SALT_ICE = BLOCKS.registerSimpleBlock("salt_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_ORANGE).strength(0.8f).sound(SoundType.GLASS));
    public static final DeferredBlock<Block> SEAFLOOR_SILT = BLOCKS.registerSimpleBlock("seafloor_silt",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY).mapColor(MapColor.TERRACOTTA_GRAY));
    public static final DeferredBlock<de.spacers.world.SeafloorRockBlock> SEAFLOOR_ROCK = BLOCKS.registerBlock("seafloor_rock", de.spacers.world.SeafloorRockBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).lightLevel(s -> s.getValue(de.spacers.world.SeafloorRockBlock.VENT) ? 12 : 0));
    // callisto surface (docs/planeten/kallisto.md, Teil 13za)
    public static final DeferredBlock<ColoredFallingBlock> CALLISTO_DUST = BLOCKS.registerBlock("callisto_dust", p -> new ColoredFallingBlock(new ColorRGBA(0xFF3F3A35), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.TERRACOTTA_BLACK));
    public static final DeferredBlock<Block> ICE_ROCK = BLOCKS.registerSimpleBlock("ice_rock",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY));
    public static final DeferredBlock<Block> HOARFROST = BLOCKS.registerSimpleBlock("hoarfrost",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SNOW_BLOCK).mapColor(MapColor.SNOW));
    public static final DeferredBlock<Block> BASIN_ICE = BLOCKS.registerSimpleBlock("basin_ice",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.QUARTZ));
    // ganymede surface (docs/planeten/ganymed.md, Teil 13zd)
    public static final DeferredBlock<ColoredFallingBlock> GANYMEDE_DUST = BLOCKS.registerBlock("ganymede_dust", p -> new ColoredFallingBlock(new ColorRGBA(0xFFB4AB9C), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.WOOL));
    public static final DeferredBlock<ColoredFallingBlock> GANYMEDE_DARK_DUST = BLOCKS.registerBlock("ganymede_dark_dust", p -> new ColoredFallingBlock(new ColorRGBA(0xFF4A443D), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.TERRACOTTA_BROWN));
    public static final DeferredBlock<Block> GANYMEDE_ICE = BLOCKS.registerSimpleBlock("ganymede_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.ICE).strength(1.0f).sound(SoundType.GLASS));
    public static final DeferredBlock<Block> GANYMEDE_SMOOTH_ICE = BLOCKS.registerSimpleBlock("ganymede_smooth_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(0.8f).sound(SoundType.GLASS));
    public static final DeferredBlock<Block> GANYMEDE_ROCK = BLOCKS.registerSimpleBlock("ganymede_rock",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.TERRACOTTA_BROWN));
    // saturn's rings (docs/planeten/saturn.md, Teil 13zm); the dust does not fall: there is no down
    public static final DeferredBlock<Block> RING_ICE = BLOCKS.registerSimpleBlock("ring_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(0.8f).sound(SoundType.GLASS));
    public static final DeferredBlock<Block> DIRTY_RING_ICE = BLOCKS.registerSimpleBlock("dirty_ring_ice",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(1.0f).sound(SoundType.GLASS));
    public static final DeferredBlock<Block> RING_DUST = BLOCKS.registerSimpleBlock("ring_dust",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(0.5f).sound(SoundType.SAND));
    // titan surface (docs/planeten/titan.md, Teil 13zq): only the sand falls
    public static final DeferredBlock<Block> TITAN_ICE_ROCK = BLOCKS.registerSimpleBlock("titan_ice_rock",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.TERRACOTTA_WHITE));
    public static final DeferredBlock<Block> TITAN_PEBBLES = BLOCKS.registerSimpleBlock("titan_pebbles",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GRAVEL).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY));
    public static final DeferredBlock<ColoredFallingBlock> ORGANIC_SAND = BLOCKS.registerBlock("organic_sand", p -> new ColoredFallingBlock(new ColorRGBA(0xFF4A2E1C), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.TERRACOTTA_BROWN));
    public static final DeferredBlock<Block> ORGANIC_SOIL = BLOCKS.registerSimpleBlock("organic_soil",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_ORANGE).strength(0.6f).sound(SoundType.PACKED_MUD));
    // uranus' core (docs/planeten/uranus.md, Teil 13zy)
    public static final DeferredBlock<de.spacers.world.BlackIceBlock> BLACK_ICE = BLOCKS.registerBlock("black_ice", de.spacers.world.BlackIceBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(2.8f).friction(0.989f).requiresCorrectToolForDrops().sound(SoundType.GLASS));
    public static final DeferredBlock<Block> CORE_ROCK = BLOCKS.registerSimpleBlock("core_rock",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).mapColor(MapColor.COLOR_BLACK));
    public static final DeferredBlock<ColoredFallingBlock> DIAMOND_GRIT = BLOCKS.registerBlock("diamond_grit", p -> new ColoredFallingBlock(new ColorRGBA(0xFFBEE6EE), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.DIAMOND));
    public static final DeferredBlock<Block> RAW_DIAMOND_CRYSTAL = BLOCKS.registerSimpleBlock("raw_diamond_crystal",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.DIAMOND).strength(4).requiresCorrectToolForDrops().sound(SoundType.AMETHYST));
    // io surface (docs/planeten/io.md, Teil 13zj): sulphur does not fall like sand, it would run into the lava lakes
    public static final DeferredBlock<Block> YELLOW_SULFUR = BLOCKS.registerSimpleBlock("yellow_sulfur",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).strength(0.5f).sound(SoundType.SAND));
    public static final DeferredBlock<Block> ORANGE_SULFUR = BLOCKS.registerSimpleBlock("orange_sulfur",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.5f).sound(SoundType.SAND));
    public static final DeferredBlock<Block> RED_SULFUR = BLOCKS.registerSimpleBlock("red_sulfur",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_RED).strength(0.5f).sound(SoundType.SAND));
    public static final DeferredBlock<Block> SULFUR_DIOXIDE_FROST = BLOCKS.registerSimpleBlock("sulfur_dioxide_frost",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SNOW_BLOCK).mapColor(MapColor.QUARTZ));
    public static final DeferredBlock<Block> IO_BASALT = BLOCKS.registerSimpleBlock("io_basalt",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).sound(SoundType.BASALT));
    public static final DeferredBlock<Block> GRAPHITE_STONE = BLOCKS.registerSimpleBlock("graphite_stone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK));
    public static final DeferredBlock<DropExperienceBlock> GRAPHITE_ORE = BLOCKS.registerBlock("graphite_ore",
            p -> new DropExperienceBlock(UniformInt.of(0, 2), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COAL_ORE).mapColor(MapColor.COLOR_BLACK));
    public static final DeferredBlock<ColoredFallingBlock> HOLLOW_DUST = BLOCKS.registerBlock("hollow_dust", p -> new ColoredFallingBlock(new ColorRGBA(0xFFC9D6E3), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.ICE));
    public static final DeferredBlock<ColoredFallingBlock> BRIGHT_ASH = BLOCKS.registerBlock("bright_ash", p -> new ColoredFallingBlock(new ColorRGBA(0xFFC9A68A), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.TERRACOTTA_WHITE));
    public static final DeferredItem<Item> GRAPHITE = ITEMS.registerSimpleItem("graphite");
    // venus surface (docs/planeten/venus.md, Teil 13l)
    public static final DeferredBlock<ColoredFallingBlock> VENUS_DUST = BLOCKS.registerBlock("venus_dust", p -> new ColoredFallingBlock(new ColorRGBA(0xFF4A3528), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.TERRACOTTA_BROWN));
    public static final DeferredBlock<Block> VENUS_BASALT = BLOCKS.registerSimpleBlock("venus_basalt",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BROWN));
    public static final DeferredBlock<Block> VENUS_COBBLESTONE = BLOCKS.registerSimpleBlock("venus_cobblestone",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE).mapColor(MapColor.COLOR_BROWN));
    public static final DeferredBlock<Block> VENUS_BRICKS = BLOCKS.registerSimpleBlock("venus_bricks",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS).mapColor(MapColor.COLOR_BROWN));
    public static final DeferredBlock<Block> SILICA_ROCK = BLOCKS.registerSimpleBlock("silica_rock",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.SAND));
    public static final DeferredBlock<Block> METAL_FROST = BLOCKS.registerSimpleBlock("metal_frost",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1.0f).sound(SoundType.CHAIN).mapColor(MapColor.METAL));
    public static final DeferredBlock<DropExperienceBlock> TELLURIUM_ORE = BLOCKS.registerBlock("tellurium_ore",
            p -> new DropExperienceBlock(UniformInt.of(1, 3), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE).mapColor(MapColor.METAL));
    public static final DeferredBlock<DropExperienceBlock> SULFUR_CRUST = BLOCKS.registerBlock("sulfur_crust",
            p -> new DropExperienceBlock(UniformInt.of(0, 1), p), () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1.0f).mapColor(MapColor.COLOR_YELLOW));
    public static final DeferredBlock<de.spacers.world.AcidVentBlock> ACID_VENT = BLOCKS.registerBlock("acid_vent", de.spacers.world.AcidVentBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1.5f).mapColor(MapColor.COLOR_YELLOW));
    // Cleopatra crater (docs/planeten/venus-kreaturen.md, Teil 13q)
    public static final DeferredBlock<de.spacers.world.CleopatraAltarBlock> CLEOPATRA_ALTAR = BLOCKS.registerBlock("cleopatra_altar", de.spacers.world.CleopatraAltarBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.METAL).sound(SoundType.CHAIN).strength(-1, 3_600_000).noLootTable().lightLevel(s -> 10));
    public static final DeferredBlock<BustBlock> GUARDIAN_TROPHY = BLOCKS.registerBlock("guardian_trophy", BustBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.METAL).sound(SoundType.CHAIN).strength(1.5f).lightLevel(s -> 7).noOcclusion());
    public static final DeferredItem<Item> TELLURIUM = ITEMS.registerSimpleItem("tellurium");
    // the wind organ in the skeleton on Saturn (docs/planeten/saturn-sechseck.md, Teil 13zv)
    public static final DeferredBlock<de.spacers.world.OrganPipeBlock> ORGAN_PIPE = BLOCKS.registerBlock("organ_pipe", de.spacers.world.OrganPipeBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BONE_BLOCK).strength(-1, 3_600_000).noLootTable());
    public static final DeferredBlock<BustBlock> ORGANIST_TROPHY = BLOCKS.registerBlock("organist_trophy", BustBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).strength(1.5f).lightLevel(s -> 3).noOcclusion());
    // the toppler in the impact scar on Uranus (docs/planeten/uranus-boss.md, Teil 13zz4)
    public static final DeferredBlock<de.spacers.world.TopplerAltarBlock> TOPPLER_ALTAR = BLOCKS.registerBlock("toppler_altar", de.spacers.world.TopplerAltarBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK).strength(-1, 3_600_000).noLootTable().lightLevel(s -> 10));
    public static final DeferredBlock<BustBlock> TOPPLER_TROPHY = BLOCKS.registerBlock("toppler_trophy", BustBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK).strength(1.5f).lightLevel(s -> 9).noOcclusion());
    // storm leviathan in the Great Red Spot (docs/planeten/jupiter-kreaturen.md, Teil 13z4)
    public static final DeferredBlock<de.spacers.world.StormAltarBlock> STORM_ALTAR = BLOCKS.registerBlock("storm_altar", de.spacers.world.StormAltarBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_ORANGE).sound(SoundType.COPPER).strength(-1, 3_600_000).noLootTable().lightLevel(s -> 10));
    public static final DeferredBlock<BustBlock> LEVIATHAN_TROPHY = BLOCKS.registerBlock("leviathan_trophy", BustBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.TERRACOTTA_RED).strength(1.5f).lightLevel(s -> 7).noOcclusion());
    // vent kraken under Conamara (docs/planeten/europa-kreaturen.md, Teil 13zi2)
    public static final DeferredBlock<de.spacers.world.KrakenAltarBlock> KRAKEN_ALTAR = BLOCKS.registerBlock("kraken_altar", de.spacers.world.KrakenAltarBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).strength(-1, 3_600_000).noLootTable().lightLevel(s -> 10));
    public static final DeferredBlock<BustBlock> KRAKEN_TROPHY = BLOCKS.registerBlock("kraken_trophy", BustBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).strength(1.5f).lightLevel(s -> 7).noOcclusion());
    public static final DeferredItem<Item> KRAKEN_LURE = ITEMS.registerSimpleItem("kraken_lure", () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final DeferredItem<Item> SULFUR = ITEMS.registerSimpleItem("sulfur");
    public static final DeferredItem<Item> SULFURIC_ACID = ITEMS.registerSimpleItem("sulfuric_acid", () -> new Item.Properties().stacksTo(16));
    public static final DeferredItem<Item> OLIVINE = ITEMS.registerSimpleItem("olivine");
    public static final DeferredItem<Item> CARBON_FIBER = ITEMS.registerSimpleItem("carbon_fiber");
    /** Smithing template: lifts a space suit to {@link #HEAT_PROTECTED} (Teil 13i). */
    public static final DeferredItem<Item> HEAT_PROTECTION = ITEMS.registerItem("heat_protection", Item::new, p -> p.rarity(Rarity.RARE).fireResistant());
    /** Smithing template: lifts a space suit to {@link #PRESSURE_PROTECTED} (Teil 13zy). */
    public static final DeferredItem<Item> PRESSURE_PROTECTION = ITEMS.registerItem("pressure_protection", Item::new, p -> p.rarity(Rarity.RARE));
    public static final DeferredBlock<DustWebBlock> DUST_WEB = BLOCKS.registerBlock("dust_web", DustWebBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COBWEB).mapColor(MapColor.COLOR_ORANGE).noLootTable());
    public static final DeferredItem<Item> PERCHLORATE = ITEMS.registerSimpleItem("perchlorate");
    // Mars weather (Teil 13b): dust storm particles (client/DustStormFx) and its wind, the oxygen candle
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> DUST_GRAIN = PARTICLES.register("dust_grain", () -> new SimpleParticleType(false));
    /** Clouds and whirls are big: drawn further out than vanilla's 32 blocks. */
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> DUST_CLOUD = PARTICLES.register("dust_cloud", () -> new SimpleParticleType(true));
    /** Methane rain on Titan (Teil 13zq): big slow drops. */
    /** Uranus' diamond rain ({@code UranusSkyFx.Gem}). */
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> DIAMOND_DROP = PARTICLES.register("diamond_drop", () -> new SimpleParticleType(false));
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> METHANE_DROP = PARTICLES.register("methane_drop", () -> new SimpleParticleType(false));
    /** A drop of the helium rain deep in Saturn (client/SaturnSkyFx, Teil 13zu). */
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> HELIUM_DROP = PARTICLES.register("helium_drop", () -> new SimpleParticleType(false));
    /** A shred of cloud in the wind of Saturn. */
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> CLOUD_SHRED = PARTICLES.register("cloud_shred", () -> new SimpleParticleType(false));
    /** The dark dust of a spoke over Saturn's B ring (client/SpokeFx, Teil 13zn). */
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> SPOKE_DUST = PARTICLES.register("spoke_dust", () -> new SimpleParticleType(true));
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> DUST_SWIRL = PARTICLES.register("dust_swirl", () -> new SimpleParticleType(true));
    /** Venus eruptions (Teil 13m): a glowing lava blob in flight, and a fountain that throws them up for a second. */
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> LAVA_BLOB = PARTICLES.register("lava_blob", () -> new SimpleParticleType(true));
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> LAVA_FOUNTAIN = PARTICLES.register("lava_fountain", () -> new SimpleParticleType(true));
    /** A mushroom cloud of ash over a blast in a Venus crater. */
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> ASH_PLUME = PARTICLES.register("ash_plume", () -> new SimpleParticleType(true));
    /** The umbrella of gas over an erupting vent on Io (Teil 13zj). */
    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> GAS_PLUME = PARTICLES.register("gas_plume", () -> new SimpleParticleType(true));
    public static final DeferredHolder<SoundEvent, SoundEvent> DUST_STORM_SOUND = SOUNDS.register("dust_storm", SoundEvent::createVariableRangeEvent);
    // Teil 15b, made by tools/sounds.py; music.* and ambience are named in the dimension types
    public static final DeferredHolder<SoundEvent, SoundEvent> ENGINE_SOUND = sound("engine");
    public static final DeferredHolder<SoundEvent, SoundEvent> COCKPIT_ON_SOUND = sound("cockpit_on");
    public static final DeferredHolder<SoundEvent, SoundEvent> COCKPIT_BEEP_SOUND = sound("cockpit_beep");
    public static final DeferredHolder<SoundEvent, SoundEvent> JUMP_SOUND = sound("jump");
    public static final DeferredHolder<SoundEvent, SoundEvent> JETPACK_SOUND = sound("jetpack");
    public static final DeferredHolder<SoundEvent, SoundEvent> PUMPJACK_SOUND = sound("pumpjack");
    public static final DeferredHolder<SoundEvent, SoundEvent> REFINERY_SOUND = sound("refinery");
    public static final DeferredHolder<SoundEvent, SoundEvent> SEISMIC_STATION_SOUND = sound("seismic_station");
    public static final DeferredHolder<SoundEvent, SoundEvent> GENERATOR_SOUND = sound("generator");
    public static final DeferredHolder<SoundEvent, SoundEvent> ELECTROLYZER_SOUND = sound("electrolyzer");
    public static final DeferredHolder<SoundEvent, SoundEvent> OXYGEN_GENERATOR_SOUND = sound("oxygen_generator");
    public static final DeferredHolder<SoundEvent, SoundEvent> GANTRY_MOTOR_SOUND = sound("gantry_motor");
    public static final DeferredHolder<SoundEvent, SoundEvent> WELD_SOUND = sound("weld");
    public static final DeferredHolder<SoundEvent, SoundEvent> ORGAN_PIPE_SOUND = sound("organ_pipe");
    static {
        for (String name : new String[] {"music.moon", "music.mars", "music.space", "ambient.moon.loop", "ambient.moon.additions",
                "ambient.mars.loop", "ambient.mars.additions"}) sound(name);
    }

    private static DeferredHolder<SoundEvent, SoundEvent> sound(String name) {
        return SOUNDS.register(name, SoundEvent::createVariableRangeEvent);
    }
    public static final DeferredItem<OxygenCandleItem> OXYGEN_CANDLE = ITEMS.registerItem("oxygen_candle", OxygenCandleItem::new, p -> p.stacksTo(16));
    // lava tube dungeon (docs/planeten/mond-dungeon.md, Teil 12b)
    public static final DeferredBlock<SeleniteBlock> SELENITE = BLOCKS.registerBlock("selenite", SeleniteBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).strength(1.5f).sound(SoundType.AMETHYST)
                    .lightLevel(s -> s.getValue(SeleniteBlock.LIT) ? 7 : 0).requiresCorrectToolForDrops());
    public static final DeferredBlock<SealBlock> SEAL_BASALT = BLOCKS.registerBlock("seal_basalt", SealBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_GRAY).strength(-1, 3_600_000).noLootTable().lightLevel(s -> 3));
    /** Walls and floor of the core's dome: unbreakable while the core lives (Teil 12b step 3 turns them into mare basalt). */
    public static final DeferredBlock<Block> CHAMBER_BASALT = BLOCKS.registerSimpleBlock("chamber_basalt",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_GRAY).strength(-1, 3_600_000).noLootTable());
    public static final DeferredBlock<CoreSummonerBlock> CORE_SUMMONER = BLOCKS.registerBlock("core_summoner", CoreSummonerBlock::new,
            () -> BlockBehaviour.Properties.of().strength(-1, 3_600_000).noLootTable().noCollision().noOcclusion());
    public static final DeferredBlock<CoreTrophyBlock> CORE_TROPHY = BLOCKS.registerBlock("core_trophy", CoreTrophyBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(1.5f).sound(SoundType.AMETHYST).lightLevel(s -> 9).noOcclusion());
    /** Reward of the core (Teil 12b): part of the gravity generator (Entwurf 7). */
    public static final DeferredItem<Item> MOON_CORE = ITEMS.registerItem("moon_core", Item::new, p -> p.rarity(Rarity.EPIC).fireResistant());
    // magma chamber under the big volcano (docs/planeten/mars-kreaturen.md, Teil 13c)
    /** Shell of the magma chamber: unbreakable while the colossus lives, then smooth basalt (Colossus#die). */
    public static final DeferredBlock<Block> CHAMBER_ROCK = BLOCKS.registerSimpleBlock("chamber_rock",
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.COLOR_BLACK).strength(-1, 3_600_000).noLootTable().lightLevel(s -> 2));
    public static final DeferredBlock<MagmaAltarBlock> MAGMA_ALTAR = BLOCKS.registerBlock("magma_altar", MagmaAltarBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.NETHER).strength(-1, 3_600_000).noLootTable().lightLevel(s -> 12));
    public static final DeferredBlock<BustBlock> COLOSSUS_TROPHY = BLOCKS.registerBlock("colossus_trophy", BustBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).mapColor(MapColor.TERRACOTTA_RED).strength(1.5f).lightLevel(s -> 7).noOcclusion());
    /** Reward of the colossus: part of a machine with the next planet (like olivine). */
    public static final DeferredItem<Item> MAGMA_CORE = ITEMS.registerItem("magma_core", Item::new, p -> p.rarity(Rarity.EPIC).fireResistant());
    /** Only the look of the colossus' thrown rocks (Ember). */
    public static final DeferredItem<Item> GLOWING_ROCK = ITEMS.registerItem("glowing_rock", Item::new, p -> p.fireResistant());
    public static final DeferredItem<Item> RAW_ILMENITE = ITEMS.registerSimpleItem("raw_ilmenite");
    /** From Uranus' diamond dunes and mountains; nine make a diamond. */
    public static final DeferredItem<Item> DIAMOND_SPLINTER = ITEMS.registerSimpleItem("diamond_splinter");
    public static final DeferredItem<Item> TITANIUM_INGOT = ITEMS.registerSimpleItem("titanium_ingot");
    public static final DeferredItem<Item> HELIUM3 = ITEMS.registerSimpleItem("helium3");
    /** Ammonia ice from Jupiter's clouds (gas scoop); fertilizes like bone meal. */
    public static final DeferredItem<net.minecraft.world.item.BoneMealItem> AMMONIA = ITEMS.registerItem("ammonia", net.minecraft.world.item.BoneMealItem::new);

    // life support (docs/superpowers/plans/2026-12-04-teil11a-sauerstoff.md)
    /** Oxygen in a space suit, seconds. */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> OXYGEN = COMPONENTS.registerComponentType("oxygen",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    /** On a space suit (chest): it holds up to {@link de.spacers.life.Heat#PROTECTED_MAX} °C (Teil 13i). */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Unit>> HEAT_PROTECTED = COMPONENTS.registerComponentType("heat_protected",
            b -> b.persistent(Unit.CODEC).networkSynchronized(StreamCodec.unit(Unit.INSTANCE)));
    /** On a space suit's chest piece: the suit withstands the pressure deep in Uranus ({@link de.spacers.world.Uranus#withstands}, Teil 13zy). */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Unit>> PRESSURE_PROTECTED = COMPONENTS.registerComponentType("pressure_protected",
            b -> b.persistent(Unit.CODEC).networkSynchronized(StreamCodec.unit(Unit.INSTANCE)));
    /** What a tank, battery or machine held when it was broken: mB of fuel and water, FE (Ponytail review, Teil 12). */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> STORED_FUEL = COMPONENTS.registerComponentType("stored_fuel",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> STORED_WATER = COMPONENTS.registerComponentType("stored_water",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> STORED_ENERGY = COMPONENTS.registerComponentType("stored_energy",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final DeferredBlock<OxygenGeneratorBlock> OXYGEN_GENERATOR = BLOCKS.registerBlock("oxygen_generator", OxygenGeneratorBlock::new, Content::metal);
    public static final DeferredItem<SpaceSuitItem> SPACE_HELMET = suit("space_helmet", ArmorType.HELMET);
    public static final DeferredItem<SpaceSuitItem> SPACE_SUIT = ITEMS.registerItem("space_suit",
            p -> new SpaceSuitItem(p.humanoidArmor(SpaceSuitItem.MATERIAL, ArmorType.CHESTPLATE).component(OXYGEN.get(), SpaceSuitItem.CAPACITY)));
    public static final DeferredItem<SpaceSuitItem> SPACE_LEGGINGS = suit("space_leggings", ArmorType.LEGGINGS);
    public static final DeferredItem<SpaceSuitItem> SPACE_BOOTS = suit("space_boots", ArmorType.BOOTS);

    public static final DeferredItem<OxygenTankItem> OXYGEN_TANK = ITEMS.registerItem("oxygen_tank",
            p -> new OxygenTankItem(p.stacksTo(1).component(OXYGEN.get(), SpaceSuitItem.CAPACITY)));

    /** On a jetpack: its brake is off, the player drifts on when no key is pressed (Teil 13zn). */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Unit>> BRAKE_OFF = COMPONENTS.registerComponentType("brake_off",
            b -> b.persistent(Unit.CODEC).networkSynchronized(StreamCodec.unit(Unit.INSTANCE)));
    public static final DeferredItem<de.spacers.life.JetpackItem> JETPACK = ITEMS.registerItem("jetpack", p -> new de.spacers.life.JetpackItem(p.stacksTo(1)));

    /** The player's oxygen bottle slots (inventory tab, {@link de.spacers.life.TankMenu}). */
    public static final Supplier<AttachmentType<de.spacers.life.TankSlots>> TANKS = ATTACHMENTS.register("tanks",
            () -> AttachmentType.builder(de.spacers.life.TankSlots::new).serialize(de.spacers.life.TankSlots.SERIALIZER)
                    .copyOnDeath().sync(de.spacers.life.TankSlots.STREAM_CODEC).build());
    public static final DeferredHolder<MenuType<?>, MenuType<de.spacers.life.TankMenu>> TANK_MENU = MENUS.register("tanks",
            () -> new MenuType<>(de.spacers.life.TankMenu::new, FeatureFlags.VANILLA_SET));

    private static DeferredItem<SpaceSuitItem> suit(String name, ArmorType type) {
        return ITEMS.registerItem(name, p -> new SpaceSuitItem(p.humanoidArmor(SpaceSuitItem.MATERIAL, type)));
    }

    // power and the fuel chain (docs/superpowers/plans/2026-12-04-teil12a-grundkette.md)
    public static final DeferredBlock<SolarPanelBlock> SOLAR_PANEL = BLOCKS.registerBlock("solar_panel", p -> new SolarPanelBlock(p, 1), () -> metal().noOcclusion());
    public static final DeferredBlock<SolarPanelBlock> ADVANCED_SOLAR_PANEL = BLOCKS.registerBlock("advanced_solar_panel", p -> new SolarPanelBlock(p, 2), () -> metal().noOcclusion());
    public static final DeferredBlock<CasingBlock> MACHINE_CASING = BLOCKS.registerBlock("machine_casing", CasingBlock::new, Content::metal);
    public static final DeferredBlock<RigBlock> ELECTROLYZER = BLOCKS.registerBlock("electrolyzer",
            p -> new RigBlock(p, ElectrolyzerBlockEntity::new, ElectrolyzerBlockEntity.SHAPE), Content::metal);
    public static final DeferredBlock<PortBlock> ENERGY_PORT = BLOCKS.registerBlock("energy_port", PortBlock::new, Content::metal);
    public static final DeferredBlock<PortBlock> WATER_PORT = BLOCKS.registerBlock("water_port", PortBlock::new, Content::metal);
    public static final DeferredBlock<PortBlock> FUEL_PORT = BLOCKS.registerBlock("fuel_port", PortBlock::new, Content::metal);
    public static final DeferredBlock<PortBlock> OXYGEN_PORT = BLOCKS.registerBlock("oxygen_port", PortBlock::new, Content::metal);
    public static final DeferredBlock<BatteryBlock> BATTERY = BLOCKS.registerBlock("battery", p -> new BatteryBlock(p, BatteryBlockEntity.CAPACITY), Content::metal);
    public static final DeferredBlock<BatteryBlock> SOLID_STATE_BATTERY = BLOCKS.registerBlock("solid_state_battery", p -> new BatteryBlock(p, BatteryBlockEntity.SOLID_STATE), Content::metal);
    public static final DeferredBlock<de.spacers.ship.RefineryBurnerBlock> REFINERY_BURNER = BLOCKS.registerBlock("refinery_burner", de.spacers.ship.RefineryBurnerBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.ship.RefineryBurnerBlock.LIT) ? 15 : 6));
    public static final DeferredBlock<de.spacers.ship.FusionReactorBlock> FUSION_REACTOR = BLOCKS.registerBlock("fusion_reactor", de.spacers.ship.FusionReactorBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.ship.FusionReactorBlock.LIT) ? 13 : 0));
    // Europa's drilling station (docs/planeten/europa-bohrstation.md, Teil 13zh)
    public static final DeferredBlock<de.spacers.world.StationConsoleBlock> STATION_CONSOLE = BLOCKS.registerBlock("station_console", de.spacers.world.StationConsoleBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.world.StationConsoleBlock.LIT) ? 7 : 0));
    public static final DeferredBlock<de.spacers.world.SonarBlock> SONAR = BLOCKS.registerBlock("sonar", de.spacers.world.SonarBlock::new, () -> metal().lightLevel(s -> 8));
    // Io's volcano observatory (docs/planeten/io-vulkanwarte.md, Teil 13zk)
    public static final DeferredBlock<de.spacers.world.CraneConsoleBlock> CRANE_CONSOLE = BLOCKS.registerBlock("crane_console", de.spacers.world.CraneConsoleBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.world.StationConsoleBlock.LIT) ? 7 : 0));
    public static final DeferredBlock<de.spacers.world.SeismographBlock> SEISMOGRAPH = BLOCKS.registerBlock("seismograph", de.spacers.world.SeismographBlock::new, Content::metal);
    // Ganymede's listening post (docs/planeten/ganymed-station.md, Teil 13ze); its dials glow on without power
    public static final DeferredBlock<de.spacers.world.DirectionFinderBlock> DIRECTION_FINDER = BLOCKS.registerBlock("direction_finder", de.spacers.world.DirectionFinderBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.world.StationConsoleBlock.LIT) ? 10 : 5));
    public static final DeferredBlock<net.minecraft.world.level.block.GlazedTerracottaBlock> RADIO_RACK = BLOCKS.registerBlock("radio_rack", net.minecraft.world.level.block.GlazedTerracottaBlock::new,
            () -> metal().noLootTable().lightLevel(s -> 7));
    public static final DeferredBlock<de.spacers.world.WinchBlock.Hoist> WINCH = BLOCKS.registerBlock("winch", de.spacers.world.WinchBlock.Hoist::new, () -> metal().strength(-1, 3_600_000).noLootTable());
    public static final DeferredBlock<de.spacers.world.WinchBlock> WINCH_CALL = BLOCKS.registerBlock("winch_call", de.spacers.world.WinchBlock::new, () -> metal().strength(-1, 3_600_000).noLootTable());
    // the harbour on Titan (docs/planeten/titan-hafen.md, Teil 13zs); its light is a bulb the console switches with the others
    public static final DeferredBlock<de.spacers.world.HarbourConsoleBlock> HARBOUR_CONSOLE = BLOCKS.registerBlock("harbour_console", de.spacers.world.HarbourConsoleBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.world.StationConsoleBlock.LIT) ? 7 : 0));
    public static final DeferredBlock<net.minecraft.world.level.block.CopperBulbBlock> HARBOUR_LIGHT = BLOCKS.registerBlock("harbour_light", net.minecraft.world.level.block.CopperBulbBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().noOcclusion().lightLevel(s -> s.getValue(net.minecraft.world.level.block.CopperBulbBlock.LIT) ? 15 : 5));
    public static final DeferredBlock<de.spacers.world.WinchBlock.Hoist> BELL_WINCH = BLOCKS.registerBlock("bell_winch", de.spacers.world.WinchBlock.Hoist::bell, () -> metal().strength(-1, 3_600_000).noLootTable());
    // the diamond catcher on Uranus' core (docs/planeten/uranus-bauwerke.md, Teil 13zz2)
    public static final DeferredBlock<de.spacers.world.CatcherConsoleBlock> CATCHER_CONSOLE = BLOCKS.registerBlock("catcher_console", de.spacers.world.CatcherConsoleBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.world.StationConsoleBlock.LIT) ? 7 : 0));
    // the ice mines in Saturn's rings (docs/planeten/saturn-eismine.md, Teil 13zo)
    public static final DeferredBlock<de.spacers.world.SawConsoleBlock> SAW_CONSOLE = BLOCKS.registerBlock("saw_console", de.spacers.world.SawConsoleBlock::new,
            () -> metal().strength(-1, 3_600_000).noLootTable().lightLevel(s -> s.getValue(de.spacers.world.StationConsoleBlock.LIT) ? 7 : 0));
    public static final DeferredBlock<de.spacers.world.IceSawBlock> ICE_SAW = BLOCKS.registerBlock("ice_saw", de.spacers.world.IceSawBlock::new, () -> metal().noLootTable().noOcclusion());
    public static final DeferredBlock<de.spacers.power.LightningCollectorBlock> LIGHTNING_COLLECTOR = BLOCKS.registerBlock("lightning_collector", de.spacers.power.LightningCollectorBlock::new, Content::metal);
    public static final DeferredBlock<CableBlock> CABLE = BLOCKS.registerBlock("cable", CableBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.5f).sound(SoundType.COPPER).noOcclusion());

    // oil (docs/ENTWURF.md 12, 06.12.2026): oil fields and oil sand → pumpjack → refinery → kerosene; the electrolyzer
    // makes hydrogen for the titanium tier
    public static final DeferredBlock<Block> OIL_SAND = BLOCKS.registerSimpleBlock("oil_sand",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLACK).strength(0.6f).sound(SoundType.SAND));
    public static final DeferredBlock<Block> OIL_SOAKED_DIRT = BLOCKS.registerSimpleBlock("oil_soaked_dirt",
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLACK).strength(0.5f).sound(SoundType.GRAVEL));
    public static final DeferredBlock<de.spacers.oil.OilSlickBlock> OIL_SLICK = BLOCKS.registerBlock("oil_slick", de.spacers.oil.OilSlickBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).noCollision().instabreak().replaceable()
                    .sound(SoundType.SLIME_BLOCK).noLootTable().pushReaction(net.minecraft.world.level.material.PushReaction.POPPED));
    public static final DeferredBlock<PortBlock> OIL_PORT = BLOCKS.registerBlock("oil_port", PortBlock::new, Content::metal);
    public static final DeferredBlock<RigBlock> PUMPJACK = BLOCKS.registerBlock("pumpjack",
            p -> new RigBlock(p, PumpjackBlockEntity::new, PumpjackBlockEntity.SHAPE), Content::metal);
    public static final DeferredBlock<RigBlock> REFINERY = BLOCKS.registerBlock("refinery",
            p -> new RigBlock(p, RefineryBlockEntity::new, RefineryBlockEntity.SHAPE), Content::metal);
    public static final DeferredBlock<RigBlock> SEISMIC_STATION = BLOCKS.registerBlock("seismic_station",
            p -> new RigBlock(p, SeismicBlockEntity::new, SeismicBlockEntity.SHAPE), Content::metal);
    public static final DeferredBlock<RigBlock> GEOTHERMAL_GENERATOR = BLOCKS.registerBlock("geothermal_generator",
            p -> new RigBlock(p, GeothermalBlockEntity::new, GeothermalBlockEntity.SHAPE), Content::metal);
    public static final DeferredBlock<GeneratorBlock> GENERATOR = BLOCKS.registerBlock("generator", GeneratorBlock::new,
            () -> metal().lightLevel(s -> s.getValue(BlockStateProperties.LIT) ? 9 : 0));
    public static final DeferredHolder<FluidType, FluidType> CRUDE_OIL_TYPE = FLUID_TYPES.register("crude_oil",
            () -> new FluidType(FluidType.Properties.create().density(900).viscosity(6000).canSwim(false).supportsBoating(false)));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> CRUDE_OIL = FLUIDS.register("crude_oil", () -> new BaseFlowingFluid.Source(oilProperties()));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_CRUDE_OIL = FLUIDS.register("flowing_crude_oil", () -> new BaseFlowingFluid.Flowing(oilProperties()));
    public static final DeferredBlock<LiquidBlock> CRUDE_OIL_BLOCK = BLOCKS.registerBlock("crude_oil", p -> new CrudeOilBlock(CRUDE_OIL.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.COLOR_BLACK));
    /** Sold by cartographers: leads to the nearest oil field (data/spacers/villager_trade/cartographer/oil_field_map.json). */
    public static final DeferredItem<MapItem> OIL_FIELD_MAP = ITEMS.registerItem("oil_field_map",
            p -> new MapItem(p.component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)));
    public static final DeferredHolder<MapDecorationType, MapDecorationType> OIL_FIELD_MARKER = MAP_DECORATIONS.register("oil_field",
            () -> new MapDecorationType(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "oil_field"), true, false));
    public static final DeferredItem<BucketItem> CRUDE_OIL_BUCKET = ITEMS.registerItem("crude_oil_bucket",
            p -> new BucketItem(CRUDE_OIL.get(), p.craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final DeferredHolder<FluidType, FluidType> HYDROGEN_TYPE = FLUID_TYPES.register("hydrogen",
            () -> new FluidType(FluidType.Properties.create().density(70).viscosity(100).temperature(20).isWaterLike(true)));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> HYDROGEN = FLUIDS.register("hydrogen", () -> new BaseFlowingFluid.Source(hydrogenProperties()));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_HYDROGEN = FLUIDS.register("flowing_hydrogen", () -> new BaseFlowingFluid.Flowing(hydrogenProperties()));
    public static final DeferredBlock<LiquidBlock> HYDROGEN_BLOCK = BLOCKS.registerBlock("hydrogen", p -> new LiquidBlock(HYDROGEN.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.ICE));
    public static final DeferredItem<BucketItem> HYDROGEN_BUCKET = ITEMS.registerItem("hydrogen_bucket",
            p -> new BucketItem(HYDROGEN.get(), p.craftRemainder(Items.BUCKET).stacksTo(1)));
    /** Titan's lakes and rain (Teil 13zq); carries nobody ({@link de.spacers.world.Titan.Methane}). */
    public static final DeferredHolder<FluidType, de.spacers.world.Titan.Methane> METHANE_TYPE = FLUID_TYPES.register("methane",
            () -> new de.spacers.world.Titan.Methane(FluidType.Properties.create().density(450).viscosity(200).temperature(94).canSwim(false).canExtinguish(true).fallDistanceModifier(0)));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> METHANE = FLUIDS.register("methane", () -> new BaseFlowingFluid.Source(methaneProperties()));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_METHANE = FLUIDS.register("flowing_methane", () -> new BaseFlowingFluid.Flowing(methaneProperties()));
    public static final DeferredBlock<LiquidBlock> METHANE_BLOCK = BLOCKS.registerBlock("methane", p -> new LiquidBlock(METHANE.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.COLOR_BLACK));
    public static final DeferredItem<BucketItem> METHANE_BUCKET = ITEMS.registerItem("methane_bucket",
            p -> new BucketItem(METHANE.get(), p.craftRemainder(Items.BUCKET).stacksTo(1)));
    /** Liquid oxygen, the electrolyzer's second product (Teil 17f); fills bottles and suits in its screen. */
    public static final DeferredHolder<FluidType, FluidType> OXYGEN_TYPE = FLUID_TYPES.register("oxygen",
            () -> new FluidType(FluidType.Properties.create().density(1140).viscosity(200).temperature(90).isWaterLike(true)));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> LIQUID_OXYGEN = FLUIDS.register("oxygen", () -> new BaseFlowingFluid.Source(oxygenProperties()));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_OXYGEN = FLUIDS.register("flowing_oxygen", () -> new BaseFlowingFluid.Flowing(oxygenProperties()));
    public static final DeferredBlock<LiquidBlock> OXYGEN_BLOCK = BLOCKS.registerBlock("oxygen", p -> new LiquidBlock(LIQUID_OXYGEN.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.COLOR_LIGHT_BLUE));
    public static final DeferredItem<BucketItem> OXYGEN_BUCKET = ITEMS.registerItem("oxygen_bucket",
            p -> new BucketItem(LIQUID_OXYGEN.get(), p.craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> STORED_OXYGEN = COMPONENTS.registerComponentType("stored_oxygen",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> STORED_OIL = COMPONENTS.registerComponentType("stored_oil",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> STORED_METHANE = COMPONENTS.registerComponentType("stored_methane",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> STORED_HYDROGEN = COMPONENTS.registerComponentType("stored_hydrogen",
            b -> b.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));

    public static final DeferredHolder<FluidType, FluidType> FUEL_TYPE = FLUID_TYPES.register("fuel",
            () -> new FluidType(FluidType.Properties.create().density(800).viscosity(1200).isWaterLike(true)));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> FUEL = FLUIDS.register("fuel", () -> new BaseFlowingFluid.Source(fuelProperties()));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_FUEL = FLUIDS.register("flowing_fuel", () -> new BaseFlowingFluid.Flowing(fuelProperties()));
    public static final DeferredBlock<LiquidBlock> FUEL_BLOCK = BLOCKS.registerBlock("fuel", p -> new LiquidBlock(FUEL.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.COLOR_ORANGE));
    public static final DeferredItem<BucketItem> FUEL_BUCKET = ITEMS.registerItem("fuel_bucket",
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
        for (DeferredBlock<?> b : List.of(BLACK_ICE, CORE_ROCK, DIAMOND_GRIT, RAW_DIAMOND_CRYSTAL)) ITEMS.registerSimpleBlockItem(b);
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
        ITEMS.registerSimpleBlockItem(KRAKEN_TROPHY, p -> p.rarity(Rarity.EPIC));
        ITEMS.registerSimpleBlockItem(CHAMBER_ROCK);
        ITEMS.registerSimpleBlockItem(MAGMA_ALTAR);
        ITEMS.registerSimpleBlockItem(COLOSSUS_TROPHY, p -> p.rarity(Rarity.EPIC));
    }

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FuelTankBlockEntity>> FUEL_TANK_BE = BLOCK_ENTITIES.register("fuel_tank",
            () -> new BlockEntityType<>(FuelTankBlockEntity::new, FUEL_TANK.get(), TITANIUM_FUEL_TANK.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<NavComputerBlockEntity>> NAV_COMPUTER_BE = BLOCK_ENTITIES.register("nav_computer",
            () -> new BlockEntityType<>(NavComputerBlockEntity::new, NAV_COMPUTER.get()));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<JumpDriveBlockEntity>> JUMP_DRIVE_BE = BLOCK_ENTITIES.register("jump_drive",
            () -> new BlockEntityType<>(JumpDriveBlockEntity::new, JUMP_DRIVE.get()));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CockpitBlock.Entity>> COCKPIT_BE = BLOCK_ENTITIES.register("cockpit",
            () -> new BlockEntityType<>(CockpitBlock.Entity::new, COCKPIT.get()));
    public static final DeferredHolder<MenuType<?>, MenuType<NavMenu>> NAV_MENU = MENUS.register("nav_computer",
            () -> new MenuType<>(NavMenu::new, FeatureFlags.VANILLA_SET));
    public static final DeferredItem<BlueprintItem> ELECTROLYZER_BLUEPRINT = blueprint("electrolyzer", () -> ElectrolyzerBlockEntity.SHAPE);
    public static final DeferredItem<BlueprintItem> PUMPJACK_BLUEPRINT = blueprint("pumpjack", () -> PumpjackBlockEntity.SHAPE);
    public static final DeferredItem<BlueprintItem> REFINERY_BLUEPRINT = blueprint("refinery", () -> RefineryBlockEntity.SHAPE);
    public static final DeferredItem<BlueprintItem> SEISMIC_STATION_BLUEPRINT = blueprint("seismic_station", () -> SeismicBlockEntity.SHAPE);
    public static final DeferredItem<BlueprintItem> GEOTHERMAL_GENERATOR_BLUEPRINT = blueprint("geothermal_generator", () -> GeothermalBlockEntity.SHAPE);

    private static DeferredItem<BlueprintItem> blueprint(String machine, java.util.function.Supplier<Multiblock> shape) {
        return ITEMS.registerItem(machine + "_blueprint", p -> new BlueprintItem(p.stacksTo(1), shape));
    }

    public static final DeferredHolder<MenuType<?>, MenuType<ElectrolyzerMenu>> ELECTROLYZER_MENU = MENUS.register("electrolyzer",
            () -> new MenuType<>(ElectrolyzerMenu::new, FeatureFlags.VANILLA_SET));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<de.spacers.ship.GantryBlockEntity>> GANTRY_BE = BLOCK_ENTITIES.register("gantry",
            () -> new BlockEntityType<>(de.spacers.ship.GantryBlockEntity::new, GANTRY.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BatteryBlockEntity>> BATTERY_BE = BLOCK_ENTITIES.register("battery",
            () -> new BlockEntityType<>(BatteryBlockEntity::new, BATTERY.get(), SOLID_STATE_BATTERY.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OxygenGeneratorBlockEntity>> OXYGEN_GENERATOR_BE = BLOCK_ENTITIES.register("oxygen_generator",
            () -> new BlockEntityType<>(OxygenGeneratorBlockEntity::new, OXYGEN_GENERATOR.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<de.spacers.world.StationMachineBlockEntity>> STATION_MACHINE_BE = BLOCK_ENTITIES.register("station_machine",
            () -> new BlockEntityType<>(de.spacers.world.StationMachineBlockEntity::new, STATION_CONSOLE.get(), SONAR.get(), CRANE_CONSOLE.get(), SAW_CONSOLE.get(), SEISMOGRAPH.get(),
                    DIRECTION_FINDER.get(), WINCH.get(), HARBOUR_CONSOLE.get(), BELL_WINCH.get(), CATCHER_CONSOLE.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BlockEntity>> SOLAR_PANEL_BE = BLOCK_ENTITIES.register("solar_panel",
            () -> new BlockEntityType<>(SolarPanelBlock::newTicker, SOLAR_PANEL.get(), ADVANCED_SOLAR_PANEL.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<HeatShieldBlockEntity>> HEAT_SHIELD_BE = BLOCK_ENTITIES.register("heat_shield_controller",
            () -> new BlockEntityType<>(HeatShieldBlockEntity::new, HEAT_SHIELD_CONTROLLER.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ElectrolyzerBlockEntity>> ELECTROLYZER_BE = BLOCK_ENTITIES.register("electrolyzer",
            () -> new BlockEntityType<>(ElectrolyzerBlockEntity::new, ELECTROLYZER.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SeismicBlockEntity>> SEISMIC_STATION_BE = BLOCK_ENTITIES.register("seismic_station",
            () -> new BlockEntityType<>(SeismicBlockEntity::new, SEISMIC_STATION.get()));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GeothermalBlockEntity>> GEOTHERMAL_GENERATOR_BE = BLOCK_ENTITIES.register("geothermal_generator",
            () -> new BlockEntityType<>(GeothermalBlockEntity::new, GEOTHERMAL_GENERATOR.get()));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PumpjackBlockEntity>> PUMPJACK_BE = BLOCK_ENTITIES.register("pumpjack",
            () -> new BlockEntityType<>(PumpjackBlockEntity::new, PUMPJACK.get()));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RefineryBlockEntity>> REFINERY_BE = BLOCK_ENTITIES.register("refinery",
            () -> new BlockEntityType<>(RefineryBlockEntity::new, REFINERY.get()));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GeneratorBlockEntity>> GENERATOR_BE = BLOCK_ENTITIES.register("generator",
            () -> new BlockEntityType<>(GeneratorBlockEntity::new, GENERATOR.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CoreTrophyBlock.Entity>> CORE_TROPHY_BE = BLOCK_ENTITIES.register("core_trophy",
            () -> new BlockEntityType<>(CoreTrophyBlock.Entity::new, CORE_TROPHY.get()));

    public static final DeferredHolder<EntityType<?>, EntityType<Seat>> SEAT = ENTITIES.register("seat",
            id -> EntityType.Builder.<Seat>of(Seat::new, MobCategory.MISC).sized(0.5f, 0.1f).noSummon()
                    .clientTrackingRange(10).updateInterval(1).build(ResourceKey.create(Registries.ENTITY_TYPE, id)));

    public static final DeferredHolder<EntityType<?>, EntityType<de.spacers.world.DriftRock>> DRIFT_ROCK = ENTITIES.register("drift_rock",
            id -> EntityType.Builder.<de.spacers.world.DriftRock>of(de.spacers.world.DriftRock::new, MobCategory.MISC).sized(3, 3).fireImmune().noSave()
                    .clientTrackingRange(8).updateInterval(2).build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<de.spacers.world.DivingBell>> DIVING_BELL = ENTITIES.register("diving_bell",
            id -> EntityType.Builder.<de.spacers.world.DivingBell>of(de.spacers.world.DivingBell::new, MobCategory.MISC).sized(2.8f, (float) de.spacers.world.WinchCage.FLOOR).fireImmune().noSummon()
                    .clientTrackingRange(10).updateInterval(1).build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<de.spacers.world.WinchCage>> WINCH_CAGE = ENTITIES.register("winch_cage",
            id -> EntityType.Builder.<de.spacers.world.WinchCage>of(de.spacers.world.WinchCage::new, MobCategory.MISC).sized(2.8f, (float) de.spacers.world.WinchCage.FLOOR).fireImmune().noSummon()
                    .clientTrackingRange(8).updateInterval(1).build(ResourceKey.create(Registries.ENTITY_TYPE, id)));

    // lava tube spawner mobs (Teil 12b), in the order of LavaTubeLayout.Room#mob
    public static final DeferredHolder<EntityType<?>, EntityType<DungeonMob.Mite>> REGOLITH_MITE = mob("regolith_mite", DungeonMob.Mite::new, 0.6f, 0.4f);
    public static final DeferredHolder<EntityType<?>, EntityType<DungeonMob.Guardian>> BASALT_GUARDIAN = mob("basalt_guardian", DungeonMob.Guardian::new, 1.4f, 2.7f);
    public static final DeferredHolder<EntityType<?>, EntityType<DungeonMob.Wisp>> SELENITE_WISP = mob("selenite_wisp", DungeonMob.Wisp::new, 0.6f, 0.9f);
    public static final DeferredHolder<EntityType<?>, EntityType<DungeonMob.Wraith>> DUST_WRAITH = mob("dust_wraith", DungeonMob.Wraith::new, 0.6f, 1.7f);
    public static final DeferredHolder<EntityType<?>, EntityType<DungeonMob.Shade>> SHADOW_SHARD = mob("shadow_shard", DungeonMob.Shade::new, 0.5f, 0.8f);
    public static final DeferredHolder<EntityType<?>, EntityType<MarsMob.Crawler>> RUST_CRAWLER = mob("rust_crawler", MarsMob.Crawler::new, 0.9f, 0.5f);
    public static final DeferredHolder<EntityType<?>, EntityType<MarsMob.Worm>> TUBE_WORM = mob("tube_worm", MarsMob.Worm::new, 0.9f, 2.2f);
    public static final DeferredHolder<EntityType<?>, EntityType<MarsMob.Weaver>> DUST_WEAVER = mob("dust_weaver", MarsMob.Weaver::new, 1.2f, 0.7f);
    public static final DeferredHolder<EntityType<?>, EntityType<MarsMob.Drifter>> RIME_DRIFTER = mob("rime_drifter", MarsMob.Drifter::new, 0.9f, 1.2f);
    public static final DeferredHolder<EntityType<?>, EntityType<MarsMob.Newt>> AIR_NEWT = ENTITIES.register("air_newt",
            id -> EntityType.Builder.of(MarsMob.Newt::new, MobCategory.CREATURE).sized(0.6f, 0.4f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<PhobosMob.Moth>> GLOW_MOTH = ENTITIES.register("glow_moth",
            id -> EntityType.Builder.of(PhobosMob.Moth::new, MobCategory.CREATURE).sized(0.9f, 0.6f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // Phobos and Deimos surface life (Teil 13f)
    public static final DeferredHolder<EntityType<?>, EntityType<PhobosMob.Roller>> BOULDER_ROLLER = mob("boulder_roller", PhobosMob.Roller::new, 1.6f, 1.4f);
    public static final DeferredHolder<EntityType<?>, EntityType<PhobosMob.Hopper>> DUST_HOPPER = mob("dust_hopper", PhobosMob.Hopper::new, 0.9f, 1.3f);
    // Mercury surface life (Teil 13j)
    public static final DeferredHolder<EntityType<?>, EntityType<MercuryMob.Burrower>> GLOW_BURROWER = ENTITIES.register("glow_burrower",
            id -> EntityType.Builder.of(MercuryMob.Burrower::new, MobCategory.MONSTER).sized(1.0f, 0.7f).fireImmune().clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<MercuryMob.Strider>> CLIFF_STRIDER = mob("cliff_strider", MercuryMob.Strider::new, 1.4f, 1.1f);
    public static final DeferredHolder<EntityType<?>, EntityType<MercuryMob.Spitter>> ASH_SPITTER = ENTITIES.register("ash_spitter",
            id -> EntityType.Builder.of(MercuryMob.Spitter::new, MobCategory.MONSTER).sized(1.3f, 1.3f).fireImmune().clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<MercuryMob.Eater>> GRAPHITE_EATER = mob("graphite_eater", MercuryMob.Eater::new, 0.9f, 0.6f);
    public static final DeferredHolder<EntityType<?>, EntityType<MercuryMob.Snail>> HOLLOW_SNAIL = ENTITIES.register("hollow_snail",
            id -> EntityType.Builder.of(MercuryMob.Snail::new, MobCategory.CREATURE).sized(0.9f, 0.9f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // Venus life (Teil 13o)
    public static final DeferredHolder<EntityType<?>, EntityType<VenusMob.Jelly>> CLOUD_JELLY = ENTITIES.register("cloud_jelly",
            id -> EntityType.Builder.of(VenusMob.Jelly::new, MobCategory.CREATURE).sized(1.4f, 1.6f).fireImmune().clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<VenusMob.Ray>> GLOW_RAY = fireproof("glow_ray", VenusMob.Ray::new, 1.6f, 0.5f);
    public static final DeferredHolder<EntityType<?>, EntityType<VenusMob.Slinger>> LAVA_SLINGER = fireproof("lava_slinger", VenusMob.Slinger::new, 1.2f, 0.9f);
    public static final DeferredHolder<EntityType<?>, EntityType<VenusMob.Lurker>> CREVICE_LURKER = fireproof("crevice_lurker", VenusMob.Lurker::new, 1.0f, 0.7f);
    // Venus life, second part (Teil 13p)
    public static final DeferredHolder<EntityType<?>, EntityType<VenusMob.Runner>> ACID_RUNNER = fireproof("acid_runner", VenusMob.Runner::new, 0.9f, 1.2f);
    public static final DeferredHolder<EntityType<?>, EntityType<VenusMob.Brood>> RIFT_BROOD = fireproof("rift_brood", VenusMob.Brood::new, 0.5f, 0.35f);
    public static final DeferredHolder<EntityType<?>, EntityType<VenusMob.FrostEater>> FROST_EATER = fireproof("frost_eater", VenusMob.FrostEater::new, 0.8f, 0.6f);
    // Jupiter life (Teil 13z1)
    public static final DeferredHolder<EntityType<?>, EntityType<JupiterMob.Floater>> FLOATER = ENTITIES.register("floater",
            id -> EntityType.Builder.of(JupiterMob.Floater::new, MobCategory.CREATURE).sized(10f, 5f).clientTrackingRange(16)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<JupiterMob.Sinkling>> SINKLING = ENTITIES.register("sinkling",
            id -> EntityType.Builder.of(JupiterMob.Sinkling::new, MobCategory.AMBIENT).sized(0.3f, 0.3f).clientTrackingRange(6)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<JupiterMob.Hunter>> CLOUD_HUNTER = ENTITIES.register("cloud_hunter",
            id -> EntityType.Builder.of(JupiterMob.Hunter::new, MobCategory.MONSTER).sized(1.0f, 0.7f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // Jupiter life, second part (Teil 13z2)
    public static final DeferredHolder<EntityType<?>, EntityType<JupiterMob.DeepEater>> DEEP_EATER = ENTITIES.register("deep_eater",
            id -> EntityType.Builder.of(JupiterMob.DeepEater::new, MobCategory.MONSTER).sized(1.4f, 0.9f).fireImmune().clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<JupiterMob.LightningEel>> LIGHTNING_EEL = ENTITIES.register("lightning_eel",
            id -> EntityType.Builder.of(JupiterMob.LightningEel::new, MobCategory.MONSTER).sized(0.8f, 0.6f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<JupiterMob.IceSwarmer>> ICE_SWARMER = ENTITIES.register("ice_swarmer",
            id -> EntityType.Builder.of(JupiterMob.IceSwarmer::new, MobCategory.MONSTER).sized(0.5f, 0.4f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<JupiterMob.AuroraWraith>> AURORA_WRAITH = ENTITIES.register("aurora_wraith",
            id -> EntityType.Builder.of(JupiterMob.AuroraWraith::new, MobCategory.MONSTER).sized(0.9f, 1.8f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<JupiterMob.GasLeech>> GAS_LEECH = ENTITIES.register("gas_leech",
            id -> EntityType.Builder.of(JupiterMob.GasLeech::new, MobCategory.MONSTER).sized(1.0f, 0.7f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // Callisto life (Teil 13zc)
    public static final DeferredHolder<EntityType<?>, EntityType<CallistoMob.KnobLurker>> KNOB_LURKER = mob("knob_lurker", CallistoMob.KnobLurker::new, 1.0f, 1.6f);
    public static final DeferredHolder<EntityType<?>, EntityType<CallistoMob.FrostTick>> FROST_TICK = mob("frost_tick", CallistoMob.FrostTick::new, 0.5f, 0.35f);
    public static final DeferredHolder<EntityType<?>, EntityType<CallistoMob.MirrorBeetle>> MIRROR_BEETLE = ENTITIES.register("mirror_beetle",
            id -> EntityType.Builder.of(CallistoMob.MirrorBeetle::new, MobCategory.CREATURE).sized(1.0f, 0.7f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<CallistoMob.CraterLeaper>> CRATER_LEAPER = ENTITIES.register("crater_leaper",
            id -> EntityType.Builder.of(CallistoMob.CraterLeaper::new, MobCategory.CREATURE).sized(1.3f, 1.6f).clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // Europa's ocean (Teil 13zi)
    public static final DeferredHolder<EntityType<?>, EntityType<EuropaMob.LanternJelly>> LANTERN_JELLY = ENTITIES.register("lantern_jelly",
            id -> EntityType.Builder.of(EuropaMob.LanternJelly::new, MobCategory.WATER_AMBIENT).sized(1.4f, 3.2f).clientTrackingRange(8).updateInterval(2)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<EuropaMob.VentCrab>> VENT_CRAB = mob("vent_crab", EuropaMob.VentCrab::new, 1.5f, 1.7f);
    public static final DeferredHolder<EntityType<?>, EntityType<EuropaMob.EchoHunter>> ECHO_HUNTER = mob("echo_hunter", EuropaMob.EchoHunter::new, 0.9f, 2.5f);
    public static final DeferredHolder<EntityType<?>, EntityType<EuropaMob.RiftEel>> RIFT_EEL = mob("rift_eel", EuropaMob.RiftEel::new, 1.0f, 1.6f);
    public static final DeferredHolder<EntityType<?>, EntityType<EuropaMob.PlumeColony>> PLUME_COLONY = mob("plume_colony", EuropaMob.PlumeColony::new, 1.4f, 1.4f);
    public static final DeferredHolder<EntityType<?>, EntityType<de.spacers.mob.VentKraken>> VENT_KRAKEN = ENTITIES.register("vent_kraken",
            id -> EntityType.Builder.of(de.spacers.mob.VentKraken::new, MobCategory.MONSTER).sized(6.5f, 11f).fireImmune().clientTrackingRange(12).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // life on Uranus (Teil 13zz3)
    public static final DeferredHolder<EntityType<?>, EntityType<de.spacers.mob.UranusMob.Rivetling>> RIVETLING = ENTITIES.register("rivetling",
            id -> EntityType.Builder.of(de.spacers.mob.UranusMob.Rivetling::new, MobCategory.AMBIENT).sized(0.7f, 0.6f).fireImmune().clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<de.spacers.mob.UranusMob.FoldCrane>> FOLD_CRANE = ENTITIES.register("fold_crane",
            id -> EntityType.Builder.of(de.spacers.mob.UranusMob.FoldCrane::new, MobCategory.MONSTER).sized(1.1f, 0.9f).fireImmune().clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<de.spacers.mob.UranusMob.MirrorImage>> MIRROR_IMAGE = ENTITIES.register("mirror_image",
            id -> EntityType.Builder.of(de.spacers.mob.UranusMob.MirrorImage::new, MobCategory.MONSTER).sized(1.2f, 0.35f).fireImmune().clientTrackingRange(4).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<de.spacers.mob.Toppler>> TOPPLER = ENTITIES.register("toppler",
            id -> EntityType.Builder.of(de.spacers.mob.Toppler::new, MobCategory.MONSTER).sized(2.2f, 2.2f).fireImmune().clientTrackingRange(12).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // the eye of Saturn's hexagon (Teil 13zw)
    public static final DeferredHolder<EntityType<?>, EntityType<de.spacers.mob.Organist>> ORGANIST = ENTITIES.register("organist",
            id -> EntityType.Builder.of(de.spacers.mob.Organist::new, MobCategory.MONSTER).sized(2.4f, 9.5f).fireImmune().clientTrackingRange(12).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<de.spacers.mob.Organist.Hand>> ORGANIST_HAND = mob("organist_hand", de.spacers.mob.Organist.Hand::new, 1.7f, 1.1f);
    // Io (Teil 13zl): nothing there burns
    public static final DeferredHolder<EntityType<?>, EntityType<IoMob.CrustRaft>> CRUST_RAFT = ENTITIES.register("crust_raft",
            id -> EntityType.Builder.of(IoMob.CrustRaft::new, MobCategory.CREATURE).sized(2.6f, 0.36f).fireImmune().clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<IoMob.NeedleWalker>> NEEDLE_WALKER = fireproof("needle_walker", IoMob.NeedleWalker::new, 1.5f, 5.4f);
    public static final DeferredHolder<EntityType<?>, EntityType<IoMob.EmberStar>> EMBER_STAR = fireproof("ember_star", IoMob.EmberStar::new, 0.82f, 0.82f);
    public static final DeferredHolder<EntityType<?>, EntityType<IoMob.CinderHoop>> CINDER_HOOP = fireproof("cinder_hoop", IoMob.CinderHoop::new, 0.9f, 2.0f);
    // Ganymede (Teil 13zf)
    public static final DeferredHolder<EntityType<?>, EntityType<GanymedeMob.RiftSpanner>> RIFT_SPANNER = ENTITIES.register("rift_spanner",
            id -> EntityType.Builder.of(GanymedeMob.RiftSpanner::new, MobCategory.CREATURE).sized(1.4f, 0.7f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<GanymedeMob.FilingSwarm>> FILING_SWARM = mob("filing_swarm", GanymedeMob.FilingSwarm::new, 1.1f, 1.3f);
    public static final DeferredHolder<EntityType<?>, EntityType<GanymedeMob.TippingSlab>> TIPPING_SLAB = mob("tipping_slab", GanymedeMob.TippingSlab::new, 2.4f, 1.2f);
    public static final DeferredHolder<EntityType<?>, EntityType<GanymedeMob.LightKite>> LIGHT_KITE = ENTITIES.register("light_kite",
            id -> EntityType.Builder.of(GanymedeMob.LightKite::new, MobCategory.MONSTER).sized(1.1f, 1.0f).clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    // Saturn's rings (Teil 13zp)
    public static final DeferredHolder<EntityType<?>, EntityType<RingMob.ShepherdMoon>> SHEPHERD_MOON = ENTITIES.register("shepherd_moon",
            id -> EntityType.Builder.of(RingMob.ShepherdMoon::new, MobCategory.CREATURE).sized(1.5f, 1.6f).clientTrackingRange(8).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<RingMob.Bolas>> BOLAS = adrift("bolas", RingMob.Bolas::new, 1.0f, 1.0f);
    public static final DeferredHolder<EntityType<?>, EntityType<RingMob.SpokeFan>> SPOKE_FAN = adrift("spoke_fan", RingMob.SpokeFan::new, 0.9f, 2.4f);
    public static final DeferredHolder<EntityType<?>, EntityType<RingMob.Helmling>> HELMLING = adrift("helmling", RingMob.Helmling::new, 0.9f, 1.5f);
    // Titan (Teil 13zt)
    public static final DeferredHolder<EntityType<?>, EntityType<TitanMob.DuneSkiff>> DUNE_SKIFF = ENTITIES.register("dune_skiff",
            id -> EntityType.Builder.of(TitanMob.DuneSkiff::new, MobCategory.CREATURE).sized(1.6f, 1.1f).clientTrackingRange(10).updateInterval(1)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<TitanMob.Samara>> SAMARA = adrift("samara", TitanMob.Samara::new, 0.9f, 0.9f);
    public static final DeferredHolder<EntityType<?>, EntityType<TitanMob.MagicIsland>> MAGIC_ISLAND = adrift("magic_island", TitanMob.MagicIsland::new, 2.7f, 0.9f);
    public static final DeferredHolder<EntityType<?>, EntityType<TitanMob.CanyonPiper>> CANYON_PIPER = ENTITIES.register("canyon_piper",
            id -> EntityType.Builder.of(TitanMob.CanyonPiper::new, MobCategory.CREATURE).sized(2.6f, 3f).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<TitanMob.SparkTrain>> SPARK_TRAIN = adrift("spark_train", TitanMob.SparkTrain::new, 0.9f, 0.9f);
    public static final DeferredHolder<EntityType<?>, EntityType<de.spacers.mob.CleopatraGuardian>> CLEOPATRA_GUARDIAN = ENTITIES.register("cleopatra_guardian",
            id -> EntityType.Builder.of(de.spacers.mob.CleopatraGuardian::new, MobCategory.MONSTER).sized(3f, 5f).fireImmune().clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<de.spacers.mob.StormLeviathan>> STORM_LEVIATHAN = ENTITIES.register("storm_leviathan",
            id -> EntityType.Builder.of(de.spacers.mob.StormLeviathan::new, MobCategory.MONSTER).sized(10f, 2.5f).fireImmune().clientTrackingRange(16)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<Core>> CORE = ENTITIES.register("core",
            id -> EntityType.Builder.of(Core::new, MobCategory.MONSTER).sized(5f, 5f).fireImmune().clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<Core.Satellite>> SATELLITE = ENTITIES.register("satellite",
            id -> EntityType.Builder.of(Core.Satellite::new, MobCategory.MONSTER).sized(0.9f, 0.9f).fireImmune().clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<Colossus>> COLOSSUS = ENTITIES.register("colossus",
            id -> EntityType.Builder.of(Colossus::new, MobCategory.MONSTER).sized(2.6f, 5f).fireImmune().clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<Ember>> EMBER = ENTITIES.register("ember",
            id -> EntityType.Builder.<Ember>of(Ember::new, MobCategory.MISC).sized(0.5f, 0.5f).fireImmune().clientTrackingRange(6).updateInterval(5)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<Shard>> SHARD = ENTITIES.register("shard",
            id -> EntityType.Builder.<Shard>of(Shard::new, MobCategory.MISC).sized(0.25f, 0.25f).clientTrackingRange(4).updateInterval(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<AshClump>> ASH_CLUMP = ENTITIES.register("ash_clump",
            id -> EntityType.Builder.<AshClump>of(AshClump::new, MobCategory.MISC).sized(0.4f, 0.4f).fireImmune().clientTrackingRange(6).updateInterval(5)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));

    private static <T extends Mob> DeferredHolder<EntityType<?>, EntityType<T>> mob(String name, EntityType.EntityFactory<T> factory, float w, float h) {
        return ENTITIES.register(name, id -> EntityType.Builder.of(factory, MobCategory.MONSTER).sized(w, h).clientTrackingRange(8)
                .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    }

    /** One that flies without weight: its place is sent every tick. */
    private static <T extends Mob> DeferredHolder<EntityType<?>, EntityType<T>> adrift(String name, EntityType.EntityFactory<T> factory, float w, float h) {
        return ENTITIES.register(name, id -> EntityType.Builder.of(factory, MobCategory.MONSTER).sized(w, h).clientTrackingRange(8).updateInterval(1)
                .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    }

    private static <T extends Mob> DeferredHolder<EntityType<?>, EntityType<T>> fireproof(String name, EntityType.EntityFactory<T> factory, float w, float h) {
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
        egg("fold_crane", FOLD_CRANE);
        egg("mirror_image", MIRROR_IMAGE);
        egg("toppler", TOPPLER);
        egg("helmling", HELMLING);
        egg("ember_star", EMBER_STAR);
        egg("cinder_hoop", CINDER_HOOP);
    }

    private static <T extends Mob> void caveSpawn(RegisterSpawnPlacementsEvent e, EntityType<T> type) {
        e.register(type, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MarsMob::caveSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }

    private static <T extends Mob> void surfaceSpawn(RegisterSpawnPlacementsEvent e, EntityType<T> type) {
        e.register(type, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PhobosMob::surfaceSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }

    private static <T extends Mob> void mercurySpawn(RegisterSpawnPlacementsEvent e, EntityType<T> type) {
        e.register(type, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, MercuryMob::spawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }

    private static void egg(String mob, DeferredHolder<EntityType<?>, ? extends EntityType<?>> type) {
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
        for (de.spacers.world.UranusDensity f : de.spacers.world.UranusDensity.values()) DENSITY_FUNCTIONS.register(f.name().toLowerCase(java.util.Locale.ROOT), f::codec);
        MATERIAL_RULES.register("uranus", () -> de.spacers.world.UranusDensity.Rule.CODEC);
        MATERIAL_RULES.register("titan", () -> de.spacers.world.TitanDensity.Rule.CODEC);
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
        de.spacers.world.Harbour.TYPE = STRUCTURE_TYPES.register("harbour", () -> () -> de.spacers.world.Harbour.CODEC);
        de.spacers.world.Harbour.PIECE = STRUCTURE_PIECES.register("harbour", () -> (StructurePieceType.ContextlessType) de.spacers.world.Harbour.Piece::new);
        de.spacers.world.HuygensProbe.TYPE = STRUCTURE_TYPES.register("huygens_probe", () -> () -> de.spacers.world.HuygensProbe.CODEC);
        de.spacers.world.HuygensProbe.PIECE = STRUCTURE_PIECES.register("huygens_probe", () -> (StructurePieceType.ContextlessType) de.spacers.world.HuygensProbe.Piece::new);
        de.spacers.world.ListeningPost.TYPE = STRUCTURE_TYPES.register("listening_post", () -> () -> de.spacers.world.ListeningPost.CODEC);
        de.spacers.world.ListeningPost.PIECE = STRUCTURE_PIECES.register("listening_post", () -> (StructurePieceType.ContextlessType) de.spacers.world.ListeningPost.Piece::new);
        de.spacers.world.IceMine.TYPE = STRUCTURE_TYPES.register("ice_mine", () -> () -> de.spacers.world.IceMine.CODEC);
        de.spacers.world.IceMine.PIECE = STRUCTURE_PIECES.register("ice_mine", () -> (StructurePieceType.ContextlessType) de.spacers.world.IceMine.Piece::new);
        OilField.TYPE = STRUCTURE_TYPES.register("oil_field", () -> () -> OilField.CODEC);
        OilField.PIECE = STRUCTURE_PIECES.register("oil_field", () -> (StructurePieceType.ContextlessType) OilField.Piece::new);
    }

    static {
        TABS.register("main", () -> CreativeModeTab.builder().title(Component.translatable("itemGroup.spacers"))
                .icon(() -> COCKPIT.toStack()).displayItems(ITEMS.getEntries()).build());
    }

    private Content() {}

    private static BaseFlowingFluid.Properties fuelProperties() {
        return new BaseFlowingFluid.Properties(FUEL_TYPE, FUEL, FLOWING_FUEL).block(FUEL_BLOCK).bucket(FUEL_BUCKET);
    }

    private static BaseFlowingFluid.Properties oilProperties() {
        // thick: spreads slowly and not far, like lava in the Overworld
        return new BaseFlowingFluid.Properties(CRUDE_OIL_TYPE, CRUDE_OIL, FLOWING_CRUDE_OIL).block(CRUDE_OIL_BLOCK).bucket(CRUDE_OIL_BUCKET)
                .tickRate(30).slopeFindDistance(2).levelDecreasePerBlock(2);
    }

    private static BaseFlowingFluid.Properties methaneProperties() {
        return new BaseFlowingFluid.Properties(METHANE_TYPE, METHANE, FLOWING_METHANE).block(METHANE_BLOCK).bucket(METHANE_BUCKET);
    }

    private static BaseFlowingFluid.Properties oxygenProperties() {
        return new BaseFlowingFluid.Properties(OXYGEN_TYPE, LIQUID_OXYGEN, FLOWING_OXYGEN).block(OXYGEN_BLOCK).bucket(OXYGEN_BUCKET);
    }

    private static BaseFlowingFluid.Properties hydrogenProperties() {
        return new BaseFlowingFluid.Properties(HYDROGEN_TYPE, HYDROGEN, FLOWING_HYDROGEN).block(HYDROGEN_BLOCK).bucket(HYDROGEN_BUCKET);
    }

    public static void register(IEventBus modBus) {
        BLOCKS.register(modBus);
        MAP_DECORATIONS.register(modBus);
        ITEMS.register(modBus);
        FLUID_TYPES.register(modBus);
        FLUIDS.register(modBus);
        BLOCK_ENTITIES.register(modBus);
        MENUS.register(modBus);
        ATTACHMENTS.register(modBus);
        ENTITIES.register(modBus);
        DENSITY_FUNCTIONS.register(modBus);
        MATERIAL_RULES.register(modBus);
        FEATURE_TYPES.register(modBus);
        PLACEMENT_MODIFIERS.register(modBus);
        STRUCTURE_TYPES.register(modBus);
        STRUCTURE_PIECES.register(modBus);
        COMPONENTS.register(modBus);
        PARTICLES.register(modBus);
        SOUNDS.register(modBus);
        TABS.register(modBus);
        modBus.addListener((EntityAttributeCreationEvent e) -> {
            e.put(REGOLITH_MITE.get(), DungeonMob.Mite.attributes().build());
            e.put(BASALT_GUARDIAN.get(), DungeonMob.Guardian.attributes().build());
            e.put(SELENITE_WISP.get(), DungeonMob.Wisp.attributes().build());
            e.put(DUST_WRAITH.get(), DungeonMob.Wraith.attributes().build());
            e.put(SHADOW_SHARD.get(), DungeonMob.Shade.attributes().build());
            e.put(CORE.get(), Core.attributes().build());
            e.put(SATELLITE.get(), Core.Satellite.attributes().build());
            e.put(RUST_CRAWLER.get(), MarsMob.Crawler.attributes().build());
            e.put(TUBE_WORM.get(), MarsMob.Worm.attributes().build());
            e.put(DUST_WEAVER.get(), MarsMob.Weaver.attributes().build());
            e.put(RIME_DRIFTER.get(), MarsMob.Drifter.attributes().build());
            e.put(AIR_NEWT.get(), MarsMob.Newt.attributes().build());
            e.put(GLOW_MOTH.get(), PhobosMob.Moth.attributes().build());
            e.put(COLOSSUS.get(), Colossus.attributes().build());
            e.put(CLEOPATRA_GUARDIAN.get(), de.spacers.mob.CleopatraGuardian.attributes().build());
            e.put(STORM_LEVIATHAN.get(), de.spacers.mob.StormLeviathan.attributes().build());
            e.put(BOULDER_ROLLER.get(), PhobosMob.Roller.attributes().build());
            e.put(DUST_HOPPER.get(), PhobosMob.Hopper.attributes().build());
            e.put(GLOW_BURROWER.get(), MercuryMob.Burrower.attributes().build());
            e.put(CLIFF_STRIDER.get(), MercuryMob.Strider.attributes().build());
            e.put(ASH_SPITTER.get(), MercuryMob.Spitter.attributes().build());
            e.put(GRAPHITE_EATER.get(), MercuryMob.Eater.attributes().build());
            e.put(HOLLOW_SNAIL.get(), MercuryMob.Snail.attributes().build());
            e.put(CLOUD_JELLY.get(), VenusMob.Jelly.attributes().build());
            e.put(GLOW_RAY.get(), VenusMob.Ray.attributes().build());
            e.put(LAVA_SLINGER.get(), VenusMob.Slinger.attributes().build());
            e.put(CREVICE_LURKER.get(), VenusMob.Lurker.attributes().build());
            e.put(ACID_RUNNER.get(), VenusMob.Runner.attributes().build());
            e.put(RIFT_BROOD.get(), VenusMob.Brood.attributes().build());
            e.put(FROST_EATER.get(), VenusMob.FrostEater.attributes().build());
            e.put(FLOATER.get(), JupiterMob.Floater.attributes().build());
            e.put(SINKLING.get(), JupiterMob.Sinkling.attributes().build());
            e.put(CLOUD_HUNTER.get(), JupiterMob.Hunter.attributes().build());
            e.put(DEEP_EATER.get(), JupiterMob.DeepEater.attributes().build());
            e.put(LIGHTNING_EEL.get(), JupiterMob.LightningEel.attributes().build());
            e.put(ICE_SWARMER.get(), JupiterMob.IceSwarmer.attributes().build());
            e.put(AURORA_WRAITH.get(), JupiterMob.AuroraWraith.attributes().build());
            e.put(GAS_LEECH.get(), JupiterMob.GasLeech.attributes().build());
            e.put(KNOB_LURKER.get(), CallistoMob.KnobLurker.attributes().build());
            e.put(MIRROR_BEETLE.get(), CallistoMob.MirrorBeetle.attributes().build());
            e.put(FROST_TICK.get(), CallistoMob.FrostTick.attributes().build());
            e.put(CRATER_LEAPER.get(), CallistoMob.CraterLeaper.attributes().build());
            e.put(VENT_KRAKEN.get(), de.spacers.mob.VentKraken.attributes().build());
            e.put(RIVETLING.get(), de.spacers.mob.UranusMob.Rivetling.attributes().build());
            e.put(FOLD_CRANE.get(), de.spacers.mob.UranusMob.FoldCrane.attributes().build());
            e.put(MIRROR_IMAGE.get(), de.spacers.mob.UranusMob.MirrorImage.attributes().build());
            e.put(TOPPLER.get(), de.spacers.mob.Toppler.attributes().build());
            e.put(ORGANIST.get(), de.spacers.mob.Organist.attributes().build());
            e.put(ORGANIST_HAND.get(), de.spacers.mob.Organist.Hand.attributes().build());
            e.put(LANTERN_JELLY.get(), EuropaMob.LanternJelly.attributes().build());
            e.put(VENT_CRAB.get(), EuropaMob.VentCrab.attributes().build());
            e.put(ECHO_HUNTER.get(), EuropaMob.EchoHunter.attributes().build());
            e.put(RIFT_EEL.get(), EuropaMob.RiftEel.attributes().build());
            e.put(PLUME_COLONY.get(), EuropaMob.PlumeColony.attributes().build());
            e.put(CRUST_RAFT.get(), IoMob.CrustRaft.attributes().build());
            e.put(NEEDLE_WALKER.get(), IoMob.NeedleWalker.attributes().build());
            e.put(EMBER_STAR.get(), IoMob.EmberStar.attributes().build());
            e.put(CINDER_HOOP.get(), IoMob.CinderHoop.attributes().build());
            e.put(RIFT_SPANNER.get(), GanymedeMob.RiftSpanner.attributes().build());
            e.put(FILING_SWARM.get(), GanymedeMob.FilingSwarm.attributes().build());
            e.put(TIPPING_SLAB.get(), GanymedeMob.TippingSlab.attributes().build());
            e.put(LIGHT_KITE.get(), GanymedeMob.LightKite.attributes().build());
            e.put(SHEPHERD_MOON.get(), RingMob.ShepherdMoon.attributes().build());
            e.put(BOLAS.get(), RingMob.Bolas.attributes().build());
            e.put(SPOKE_FAN.get(), RingMob.SpokeFan.attributes().build());
            e.put(DUNE_SKIFF.get(), TitanMob.DuneSkiff.attributes().build());
            e.put(SAMARA.get(), TitanMob.Samara.attributes().build());
            e.put(MAGIC_ISLAND.get(), TitanMob.MagicIsland.attributes().build());
            e.put(CANYON_PIPER.get(), TitanMob.CanyonPiper.attributes().build());
            e.put(SPARK_TRAIN.get(), TitanMob.SparkTrain.attributes().build());
            e.put(HELMLING.get(), RingMob.Helmling.attributes().build());
        });
        modBus.addListener((RegisterSpawnPlacementsEvent e) -> {
            caveSpawn(e, RUST_CRAWLER.get());
            caveSpawn(e, TUBE_WORM.get());
            caveSpawn(e, DUST_WEAVER.get());
            caveSpawn(e, RIME_DRIFTER.get());
            caveSpawn(e, AIR_NEWT.get());
            e.register(GLOW_MOTH.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PhobosMob::mothSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
            surfaceSpawn(e, BOULDER_ROLLER.get());
            surfaceSpawn(e, DUST_HOPPER.get());
            mercurySpawn(e, GLOW_BURROWER.get());
            mercurySpawn(e, CLIFF_STRIDER.get());
            mercurySpawn(e, ASH_SPITTER.get());
            mercurySpawn(e, GRAPHITE_EATER.get());
            mercurySpawn(e, KNOB_LURKER.get()); // Callisto: the same rule (night, by day rarely)
            e.register(MIRROR_BEETLE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PhobosMob::mothSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
            e.register(CRATER_LEAPER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PhobosMob::mothSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
            e.register(HOLLOW_SNAIL.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, PhobosMob::mothSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
            e.register(GLOW_RAY.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, VenusMob::spawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
            e.register(CREVICE_LURKER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, VenusMob::spawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
            e.register(FROST_EATER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, VenusMob::spawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
            e.register(LAVA_SLINGER.get(), SpawnPlacementTypes.IN_LAVA, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, VenusMob::lavaSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        });
        modBus.addListener((RegisterCapabilitiesEvent e) -> {
            e.registerBlockEntity(Capabilities.Fluid.BLOCK, FUEL_TANK_BE.get(), (be, side) -> be.tank);
            e.registerItem(Capabilities.Fluid.ITEM, (stack, access) -> new de.spacers.life.JetpackItem.Tank(access), JETPACK.get());
            e.registerBlockEntity(Capabilities.Energy.BLOCK, OXYGEN_GENERATOR_BE.get(), (be, side) -> be.energy);
            e.registerBlockEntity(Capabilities.Energy.BLOCK, STATION_MACHINE_BE.get(), (be, side) -> be.energy);
            e.registerBlockEntity(Capabilities.Energy.BLOCK, JUMP_DRIVE_BE.get(), (be, side) -> be.energy);
            e.registerBlockEntity(Capabilities.Energy.BLOCK, GANTRY_BE.get(), (be, side) -> be.energy());
            ElectrolyzerBlockEntity.registerPorts(e);
            RigBlockEntity.registerPorts(e);
            e.registerBlockEntity(Capabilities.Energy.BLOCK, GENERATOR_BE.get(), (be, side) -> be.energy);
            e.registerBlockEntity(Capabilities.Fluid.BLOCK, GENERATOR_BE.get(), (be, side) -> be.oil);
            HeatShieldBlockEntity.registerPort(e);
            e.registerBlockEntity(Capabilities.Energy.BLOCK, BATTERY_BE.get(), BatteryBlockEntity::handler);
            e.registerBlock(Capabilities.Energy.BLOCK, (level, pos, state, be, side) -> CableBlock.net(level, pos), CABLE.get());
        });
    }
}
