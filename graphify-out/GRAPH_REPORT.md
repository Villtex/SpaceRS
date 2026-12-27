# Graph Report - SpaceRS  (2026-12-27)

## Corpus Check
- 468 files · ~442,976 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 9121 nodes · 31896 edges · 295 communities (138 shown, 157 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1948 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `f8c971d7`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Kind
- .middle
- Kind
- JupiterArt
- .at
- Kind
- SpaceRSFabricClient.java
- Writer
- Kind
- Core
- HullSitter
- Content.java
- Reg
- Kind
- MirrorImage
- RiftSpanner
- net.minecraft.server.level.ServerLevel
- Kind
- org.junit.jupiter.api.Test
- Art
- Content
- Kind
- net.minecraft.server.level.ServerPlayer
- Kind
- net.minecraft.world.phys.Vec3
- Organist
- Kind
- net.minecraft.client.multiplayer.ClientLevel
- CelestialBody
- Eater
- MarsTerrain
- CleopatraGuardian
- Floater
- Art
- Kind
- FabricPlatform.java
- VentKraken
- CatcherLayout
- MagicIsland
- NeedleWalker
- Lurker
- .smooth
- VenusTerrain
- ThroneHallLayout
- SeaTrident
- LightKite
- Kind
- SpaceRSJei.java
- Plan
- Crew
- net.minecraft.world.level.levelgen.structure.BoundingBox
- org.spongepowered.asm.mixin.Mixin
- .at
- net.minecraft.world.level.material.Fluid
- net.minecraft.world.level.Level
- SaturnSkyFx.java
- SkeletonLayout
- Bolas
- ElectrolyzerMenu
- Siren
- net.minecraft.client.gui.GuiGraphicsExtractor
- NeptuneAir
- org.joml.Vector3d
- Kind
- Kind
- net.minecraft.sounds.SoundEvent
- GhostShip.java
- net.minecraft.world.phys.AABB
- com.mojang.blaze3d.vertex.VertexConsumer
- TritonGeysers
- SuitPanel.java
- TritonSkyFx
- Ship
- net.minecraft.world.entity.EntityType
- ShipRenderer.java
- CrustRaft
- NeoStores.java
- SpaceRSNeoForge.java
- com.mojang.serialization.MapCodec
- ClientShips.java
- Eater
- SaturnSkyFx
- net.minecraft.world.level.material.Fluid
- JupiterAir
- move
- .get
- net.minecraft.world.level.storage.ValueOutput
- UranusDensity
- TitanSkyFx
- Moth
- .hash
- SpaceRSFluid
- IceBorer
- .register
- TippingSlab
- PhobosTerrain
- GantryScreen
- net.minecraft.world.level.levelgen.material.MaterialRuleContext
- GasLeech
- RefineryLayout
- GanymedeTerrain
- Hurled
- Weightless
- RingTerrain
- GeothermalBlockEntity
- net.minecraft.world.phys.AABB
- HarbourLayoutTest
- Jelly
- .of
- IoTerrain
- DuneSkiff
- EngineSound
- MarsDensity
- Layer
- Toppler
- StationMachineBlockEntity
- net.minecraft.nbt.CompoundTag
- .fbm
- Content.java
- net.minecraft.client.renderer.entity.state.EntityRenderState
- EntityMixin.java
- .terrainSalts
- EuropaStationLayout
- net.minecraft.world.entity.EntityDimensions
- IceMineLayout
- HarbourLayout
- CraterLeaper
- ShieldFx
- DiverLayout
- Triton
- .at
- org.spongepowered.asm.mixin.injection.Inject
- RiftEel
- Part
- UranusBuildsTest
- Part
- .at
- net.minecraft.resources.ResourceKey
- Fog
- SpaceRSClient
- net.minecraft.world.entity.LivingEntity
- Act
- LowGravity
- Act
- .postProcess
- net.minecraft.core.BlockPos
- JetpackLayer.java
- Kind
- NeptuneSkyFx
- NavMenu
- PlumeColony
- CanyonPiper
- NoiseBasedChunkGeneratorMixin.java
- Ball
- DriftRock
- MercuryTerrain
- com.geckolib.animatable.instance.AnimatableInstanceCache
- RingDensity
- VenusDensity
- EuropaDensity
- Shipyard.java
- .postProcess
- .postProcess
- SeaGod
- Temperature
- SpaceRS.java
- SparkTrain
- OrganistArm
- .azimuth
- FabricStores.java
- Samara
- AbstractInterpolationHandlerMixin.java
- CallistoDensity
- .toSystem
- .postProcess
- EchoHunter
- SuitSlot
- .extractBackground
- MachinePayload
- WinterCamp
- TitanDensity
- TritonDensity
- SpaceRSFabric.java
- .block
- DriftStationLayout
- SystemRenderer.java
- fabric/mixin/LevelMixin.java
- EuropaStationLayoutTest
- .rings
- ShipHud
- CraterDensity
- PhobosDensity
- FilingSwarm
- MercuryDensity
- Act
- GanymedeMob
- .postProcess
- .postProcess
- PlayerListMixin.java
- WinchCage
- EnergyStore
- DriftRockRenderer.java
- .submit
- NeptuneIce
- CampShip
- ThroneHallLayoutTest
- net.minecraft.world.level.block.state.BlockState
- TankMenu
- SaturnAir
- VoyagerLayout
- SpokeFx
- .block
- NEPTUNE
- .height
- OrganPipeBlock
- WinterCampLayoutTest
- .bump
- .axis
- HydrophoneBlock
- .height
- SpannerRenderer
- DivingBell

## God Nodes (most connected - your core abstractions)
1. `Content` - 425 edges
2. `JupiterArt` - 156 edges
3. `Ship` - 135 edges
4. `Kind` - 128 edges
5. `Kind` - 101 edges
6. `SpaceRS` - 100 edges
7. `Kind` - 100 edges
8. `Kind` - 99 edges
9. `SeaGod` - 98 edges
10. `Kind` - 97 edges

## Surprising Connections (you probably didn't know these)
- `Energy` --references--> `EnergyStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/EnergyStore.java
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `RefineryItems` --references--> `RefineryBlockEntity`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/RefineryItems.java → src/main/java/de/spacers/oil/RefineryBlockEntity.java
- `SpaceRSFluid` --references--> `FluidSpec`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/SpaceRSFluid.java → src/main/java/de/spacers/platform/FluidSpec.java
- `FabricPlatform` --references--> `TankSlots`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/life/TankSlots.java

## Import Cycles
- None detected.

## Communities (295 total, 157 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 5 - "Kind"
Cohesion: 0.04
Nodes (42): SulfurMineLayout, Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG (+34 more)

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (99): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+91 more)

### Community 10 - ".at"
Cohesion: 0.12
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (51): IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT (+43 more)

### Community 13 - "Writer"
Cohesion: 0.11
Nodes (5): Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.03
Nodes (58): ListeningPostLayout, Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY (+50 more)

### Community 16 - "HullSitter"
Cohesion: 0.10
Nodes (3): HullSitter, FrontRider, Rivetling

### Community 18 - "Reg"
Cohesion: 0.08
Nodes (7): FabricTests, MothTests, Reg, Registrar, Blocks, Components, Items

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 22 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.03
Nodes (8): NeptuneMob, StormLeviathan, UranusMob, GhostShip.Plan, Plan, IoVolcanoes, Lump, VenusVolcanoes

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (8): ApproachTest, JumpTest, MoonSkyTest, FreighterWreckLayoutTest, IoTerrainTest, LavaTubeLayoutTest, NeptuneIceTest, UranusAirTest

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "Content"
Cohesion: 0.03
Nodes (23): Content, OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, CockpitBlock (+15 more)

### Community 27 - "Kind"
Cohesion: 0.03
Nodes (61): Kind, AIR, ANVIL, AZALEA, BARREL, BATTERY, BED_FOOT, BED_HEAD (+53 more)

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 30 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.06
Nodes (4): RingMob, Pilot, ShepherdMoon, SpokeFan

### Community 31 - "Organist"
Cohesion: 0.04
Nodes (12): Organist, Act, LIE, LIFT, LOST, OFF, REST, STRIKE (+4 more)

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (52): CallistoBaseLayout, Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY (+44 more)

### Community 34 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.05
Nodes (19): SpaceRSClient.Particles, DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles (+11 more)

### Community 35 - "CelestialBody"
Cohesion: 0.11
Nodes (4): EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 37 - "Eater"
Cohesion: 0.06
Nodes (6): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Snail, Strider, LurkGoal

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (5): MarsCaves, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 40 - "Floater"
Cohesion: 0.03
Nodes (12): JupiterMob, AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Floater, Hull (+4 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Kind"
Cohesion: 0.04
Nodes (47): GhostShipLayout, Kind, AIR, BARREL, BED_FOOT, BED_HEAD, CARPET, CASE (+39 more)

### Community 43 - "FabricPlatform.java"
Cohesion: 0.04
Nodes (9): FabricPlatform, TankSlots, NeoFluids, Methane, NeoPlatform, StoreTests, FluidSpec, Platform (+1 more)

### Community 44 - "VentKraken"
Cohesion: 0.07
Nodes (7): VentKraken, Arm, Kind, CLAW, CLUB, LURE, SHOVEL

### Community 45 - "CatcherLayout"
Cohesion: 0.14
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 47 - "NeedleWalker"
Cohesion: 0.05
Nodes (4): IoMob, EmberStar, NeedleWalker, Part

### Community 49 - ".smooth"
Cohesion: 0.19
Nodes (10): TritonTerrain, Column, Ground, CLEAR, DUSTED, ICE, LAVA, NITROGEN (+2 more)

### Community 50 - "VenusTerrain"
Cohesion: 0.17
Nodes (4): VenusTerrain, Spot, Vent, VenusTerrainTest

### Community 52 - "SeaTrident"
Cohesion: 0.09
Nodes (8): Trident, SeaTrident, State, FLIES, HELD, RETURNS, STICKS, THROWN

### Community 54 - "Kind"
Cohesion: 0.03
Nodes (65): WinterCampLayout, Doing, SIT, SLEEP, STAND, WORK, Kind, AIR (+57 more)

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.13
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.10
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "Crew"
Cohesion: 0.06
Nodes (11): Crew, Act, FROZEN, SIT, SLEEP, STAND, WAKE, WORK (+3 more)

### Community 58 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.07
Nodes (7): Piece, Site, BASE, OUTPOST, Piece, Piece, Piece

### Community 59 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.11
Nodes (9): HumanoidMobRendererMixin, ItemEntityMixin, ProjectileUtilMixin, AbstractArrowMixin, BlockItemMixin, LivingEntityMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin (+1 more)

### Community 60 - ".at"
Cohesion: 0.38
Nodes (3): CallistoTerrain, Crater, Point

### Community 61 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.15
Nodes (5): FabricFluids, Heavy, Heavy, Heavy, CrudeOil

### Community 62 - "net.minecraft.world.level.Level"
Cohesion: 0.04
Nodes (14): OxygenCandleItem, OxygenTankItem, PortBlock, CleopatraAltarBlock, DirectionFinderBlock, Post, CALLISTO, EUROPA (+6 more)

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 65 - "Bolas"
Cohesion: 0.08
Nodes (3): Bolas, Drifter, LookControl

### Community 66 - "ElectrolyzerMenu"
Cohesion: 0.12
Nodes (4): ElectrolyzerMenu, Slot, Slot, Slot

### Community 67 - "Siren"
Cohesion: 0.07
Nodes (3): Clinger, Shroud, Siren

### Community 69 - "NeptuneAir"
Cohesion: 0.15
Nodes (3): NeptuneAir, Spot, NeptuneAirTest

### Community 70 - "org.joml.Vector3d"
Cohesion: 0.07
Nodes (6): SystemRenderer, Body, Approach, SphereMap, OrbitTest, SphereMapTest

### Community 71 - "Kind"
Cohesion: 0.06
Nodes (29): CampShipLayout, Kind, AIR, BAND, BARREL, BED_FOOT, BED_HEAD, CHEST (+21 more)

### Community 72 - "Kind"
Cohesion: 0.09
Nodes (13): JupiterBuild, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+5 more)

### Community 73 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.02
Nodes (18): Satellite, DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Crawler (+10 more)

### Community 74 - "GhostShip.java"
Cohesion: 0.10
Nodes (23): Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL, Kind, AIR (+15 more)

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.09
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 77 - "TritonGeysers"
Cohesion: 0.14
Nodes (5): TritonGeysers, Fan, Vent, TritonGeysersTest, TritonTerrainTest

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (5): ElectrolyzerScreen, SuitPanel, TankScreen, Tab, AbstractContainerScreenAccessor

### Community 79 - "TritonSkyFx"
Cohesion: 0.19
Nodes (3): TritonSkyFx, Knot, Roar

### Community 80 - "Ship"
Cohesion: 0.04
Nodes (16): GhostShip, Plan, JupiterHazards, Pose, RamTest, Reentry, RingHazards, Rivets (+8 more)

### Community 81 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.05
Nodes (7): Content.Spawns, Spawns, PhobosMob, Leaper, Moth, Roller, VenusMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "NeoStores.java"
Cohesion: 0.06
Nodes (5): JetpackTank, NeoStores, Cable, Tank, RefineryItems

### Community 86 - "com.mojang.serialization.MapCodec"
Cohesion: 0.09
Nodes (12): Piece, AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, JumpCrystalFeature, KrakenAltarFeature, MagmaChamberFeature (+4 more)

### Community 87 - "ClientShips.java"
Cohesion: 0.11
Nodes (5): ClientShips, Entry, ClientPacketListenerMixin, MinecraftMixin, SoundEngineMixin

### Community 88 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 90 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.06
Nodes (7): RefineryBlockEntity, RigBlockEntity, FluidStore, ElectrolyzerBlockEntity, EngineBlock, FuelTankBlockEntity, Engine

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "move"
Cohesion: 0.15
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 95 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 96 - "TitanSkyFx"
Cohesion: 0.19
Nodes (3): TitanSkyFx, TitanAir, TitanAirTest

### Community 99 - "SpaceRSFluid"
Cohesion: 0.12
Nodes (3): SpaceRSFluid, Flowing, Source

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 105 - "net.minecraft.world.level.levelgen.material.MaterialRuleContext"
Cohesion: 0.12
Nodes (6): RuleEvaluator, GanymedeRule, RuleEvaluator, IoRule, RuleEvaluator, RuleEvaluator

### Community 106 - "GasLeech"
Cohesion: 0.13
Nodes (3): GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 108 - "GanymedeTerrain"
Cohesion: 0.20
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 109 - "Hurled"
Cohesion: 0.10
Nodes (5): DefaultedEntityGeoModel<T>, SeaGodRenderer, Hurled, DefaultedEntityGeoModel<T>, Steed

### Community 110 - "Weightless"
Cohesion: 0.11
Nodes (3): Push, Weightless, PushTest

### Community 111 - "RingTerrain"
Cohesion: 0.13
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 112 - "GeothermalBlockEntity"
Cohesion: 0.07
Nodes (6): ElectrolyzerRenderer, GantryRenderer, Frame, GeothermalRenderer, GeoBlockRenderer<T, BlockEntityRenderState>, GeothermalBlockEntity

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.07
Nodes (9): Autopilot, Jump, RigidBody, ShipPhysics, Body, Contact, Hull, Parts (+1 more)

### Community 115 - "Jelly"
Cohesion: 0.06
Nodes (3): Jelly, Ray, WaterAvoidingRandomFlyingGoal

### Community 117 - "IoTerrain"
Cohesion: 0.11
Nodes (15): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+7 more)

### Community 120 - "MarsDensity"
Cohesion: 0.16
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 121 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 123 - "StationMachineBlockEntity"
Cohesion: 0.07
Nodes (8): CampConsoleBlock, CatcherConsoleBlock, CraneConsoleBlock, HarbourConsoleBlock, IceFurnaceBlock, SawConsoleBlock, StationConsoleBlock, StationMachineBlockEntity

### Community 125 - ".fbm"
Cohesion: 0.15
Nodes (10): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+2 more)

### Community 126 - "Content.java"
Cohesion: 0.04
Nodes (4): SpaceSuitItem, CrudeOilBlock, PumpjackBlockEntity, BlueprintItem

### Community 127 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.06
Nodes (10): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, OrganistRenderer, SlingerRenderer, GeoEntityRenderer<T, EntityRenderState> (+2 more)

### Community 129 - ".terrainSalts"
Cohesion: 0.11
Nodes (8): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION, Quake

### Community 132 - "IceMineLayout"
Cohesion: 0.15
Nodes (5): IceMineLayout, Picture, BENT, FLOWER, NET

### Community 134 - "CraterLeaper"
Cohesion: 0.04
Nodes (9): CallistoMob, CraterLeaper, FrostTick, KnobLurker, Folded, GoHome, MirrorBeetle, Aim (+1 more)

### Community 135 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 137 - "Triton"
Cohesion: 0.24
Nodes (3): Triton, Blow, Jet

### Community 138 - ".at"
Cohesion: 0.18
Nodes (4): UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.07
Nodes (11): BaseFireBlockMixin, ClientLevelMixin, IrisMixin, ItemMixin, LevelMixin, MultiPlayerGameModeMixin, ParticleMixin, PlayerMixin (+3 more)

### Community 140 - "RiftEel"
Cohesion: 0.10
Nodes (4): EuropaMob, RiftEel, Swimmer, LookControl

### Community 143 - "Part"
Cohesion: 0.10
Nodes (3): GanymedeMob, Part, Parted

### Community 145 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.07
Nodes (8): OilField, CallistoBase, FreighterWreck, IceMine, IceStation, LavaTube, VenusProbe, Piece

### Community 146 - "Fog"
Cohesion: 0.09
Nodes (4): Fog, UranusSkyFx, VenusSkyFx, FogRendererMixin

### Community 147 - "SpaceRSClient"
Cohesion: 0.08
Nodes (11): SpaceRSClient.Receivers, GantryHologram, Holo, SpaceRSClient, Extraction, Fluids, HudLayers, Menus (+3 more)

### Community 148 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.05
Nodes (5): AshClump, Ember, Hopper, Shard, Slinger

### Community 149 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 150 - "LowGravity"
Cohesion: 0.15
Nodes (4): Leap, LowGravity, LeapTest, LowGravityTest

### Community 151 - "Act"
Cohesion: 0.15
Nodes (12): Act, AIM, CALL, HOME, QUAKE, REST, SLEEP, STRUCK (+4 more)

### Community 152 - ".postProcess"
Cohesion: 0.17
Nodes (3): CloudStation, Frame, Piece

### Community 153 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (9): CableBlock, Face, Taker, LightningCollectorBlock, Multiblock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock (+1 more)

### Community 155 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 157 - "NavMenu"
Cohesion: 0.09
Nodes (5): Nav, NavComputerBlockEntity, NavMenu, ContainerData, NavTest

### Community 161 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 165 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.03
Nodes (7): LanternJelly, MarsMob, Newt, Weaver, Hippocamp, SeaSteed, LookAtPlayerGoal

### Community 166 - "RingDensity"
Cohesion: 0.12
Nodes (8): RingDensity, DRIFT_ICE_BLOCK, DRIFT_ICE_SOLID, IceRule, RINGS_BLOCK, RINGS_SOLID, Rule, Sampler

### Community 167 - "VenusDensity"
Cohesion: 0.20
Nodes (4): VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

### Community 168 - "EuropaDensity"
Cohesion: 0.12
Nodes (7): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Rule, Sampler

### Community 169 - "Shipyard.java"
Cohesion: 0.08
Nodes (5): ChunkMapMixin, ClientChunkCacheMixin, LevelExtractorMixin, PlayerChunkSenderMixin, Shipyard

### Community 171 - ".postProcess"
Cohesion: 0.05
Nodes (7): DriftStation, Piece, Harbour, Piece, HuygensProbe, Piece, Piece

### Community 175 - "SpaceRS.java"
Cohesion: 0.06
Nodes (21): Air, Heat, SurveyPayload, Net, Bar, AssistPayload, EnginePayload, GantryPreviewPayload (+13 more)

### Community 177 - "OrganistArm"
Cohesion: 0.36
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 179 - ".azimuth"
Cohesion: 0.29
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 180 - "FabricStores.java"
Cohesion: 0.04
Nodes (13): FabricStores, Cable, Energy, Move, Ports, Tank, JetpackTank, RefineryItems (+5 more)

### Community 182 - "AbstractInterpolationHandlerMixin.java"
Cohesion: 0.14
Nodes (4): AbstractInterpolationHandlerMixin, ServerGamePacketListenerAccessor, SteppedInterpolationDataAccessor, RidingInterpolation

### Community 183 - "CallistoDensity"
Cohesion: 0.13
Nodes (5): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, Sampler

### Community 192 - "SuitSlot"
Cohesion: 0.12
Nodes (5): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 198 - "MachinePayload"
Cohesion: 0.18
Nodes (3): MachineScreen, SurveyScreen, MachinePayload

### Community 200 - "TitanDensity"
Cohesion: 0.14
Nodes (6): TitanDensity, Rule, Sampler, TITAN_GROUND, TITAN_HEIGHT, TITAN_REGION

### Community 201 - "TritonDensity"
Cohesion: 0.14
Nodes (6): TritonDensity, Rule, Sampler, TRITON_GROUND, TRITON_HEIGHT, TRITON_REGION

### Community 204 - "SpaceRSFabric.java"
Cohesion: 0.05
Nodes (5): SpaceRSFabric, Hooks.Payloads, Hooks, Breath, Payloads

### Community 223 - "DriftStationLayout"
Cohesion: 0.13
Nodes (3): DriftStationLayout, Cell, MagmaChamberTest

### Community 224 - "SystemRenderer.java"
Cohesion: 0.08
Nodes (8): SkyRendererMixin, GasGiant, Mars, Neptune, SaturnRings, Titan, Uranus, UranusAir

### Community 225 - "fabric/mixin/LevelMixin.java"
Cohesion: 0.09
Nodes (8): LevelMixin, PlayerMixin, ServerLevelMixin, ServerPlayerMixin, PartLevel, BodyPart, ContainerOpenersCounterMixin, BodyPart

### Community 230 - "CraterDensity"
Cohesion: 0.20
Nodes (4): CraterDensity, INSTANCE, POLE, Sampler

### Community 232 - "PhobosDensity"
Cohesion: 0.16
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 238 - "MercuryDensity"
Cohesion: 0.20
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 240 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 241 - "GanymedeMob"
Cohesion: 0.15
Nodes (9): Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH, Point (+1 more)

### Community 249 - "EnergyStore"
Cohesion: 0.04
Nodes (9): OxygenGeneratorBlockEntity, Energy, Ports, GeneratorBlockEntity, EnergyStore, Ports, BatteryBlockEntity, HeatShieldBlockEntity (+1 more)

### Community 258 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (15): OilSlickBlock, RigBlock, CasingBlock, FusionReactorBlock, GantryRailBlock, Emitter, RefineryBurnerBlock, AcidVentBlock (+7 more)

### Community 259 - "TankMenu"
Cohesion: 0.22
Nodes (3): TankMenu, Open, Slot

### Community 273 - "SaturnAir"
Cohesion: 0.11
Nodes (3): SATURN, SaturnAir, SaturnAirTest

## Knowledge Gaps
- **951 isolated node(s):** `FROZEN`, `WAKE`, `STAND`, `WORK`, `SIT` (+946 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1988 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **157 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `ServerTests.java`, `Colossus`, `.middle`, `Core`, `HullSitter`, `Content.java`, `Reg`, `MirrorImage`, `RiftSpanner`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.world.phys.Vec3`, `Organist`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.client.multiplayer.ClientLevel`, `Eater`, `CleopatraGuardian`, `Floater`, `FabricPlatform.java`, `VentKraken`, `MagicIsland`, `NeedleWalker`, `Lurker`, `SeaTrident`, `LightKite`, `Crew`, `org.spongepowered.asm.mixin.Mixin`, `net.minecraft.world.level.material.Fluid`, `net.minecraft.world.level.Level`, `SaturnSkyFx.java`, `Bolas`, `ElectrolyzerMenu`, `Siren`, `net.minecraft.sounds.SoundEvent`, `GhostShip.java`, `net.minecraft.world.phys.AABB`, `SuitPanel.java`, `net.minecraft.world.entity.EntityType`, `CrustRaft`, `NeoStores.java`, `SpaceRSNeoForge.java`, `com.mojang.serialization.MapCodec`, `Eater`, `net.minecraft.world.level.material.Fluid`, `.get`, `net.minecraft.world.level.storage.ValueOutput`, `IceBorer`, `TippingSlab`, `GasLeech`, `GeothermalBlockEntity`, `Jelly`, `.of`, `DuneSkiff`, `Toppler`, `StationMachineBlockEntity`, `net.minecraft.nbt.CompoundTag`, `Content.java`, `net.minecraft.world.entity.EntityDimensions`, `CraterLeaper`, `RiftEel`, `net.minecraft.resources.ResourceKey`, `Fog`, `SpaceRSClient`, `net.minecraft.world.entity.LivingEntity`, `net.minecraft.core.BlockPos`, `NavMenu`, `PlumeColony`, `CanyonPiper`, `.attributes`, `DriftRock`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `SeaGod`, `SpaceRS.java`, `SparkTrain`, `FabricStores.java`, `Samara`, `EchoHunter`, `SpaceRSFabric.java`, `SystemRenderer.java`, `FilingSwarm`, `WinchCage`, `EnergyStore`, `DriftRockRenderer.java`, `net.minecraft.world.level.block.state.BlockState`, `TankMenu`, `OrganPipeBlock`, `HydrophoneBlock`, `DivingBell`?**
  _High betweenness centrality (0.173) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `FROZEN`, `WAKE`, `STAND` to the rest of the system?**
  _951 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `Toppler` connect `Toppler` to `Content.java`, `Content`, `net.minecraft.world.phys.Vec3`, `net.minecraft.world.level.Level`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.client.renderer.entity.state.EntityRenderState`, `Part`, `net.minecraft.core.BlockPos`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `de.spacers.platform.BodyPart`, `Act`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `ServerTests.java` be split into smaller, more focused modules?**
  _Cohesion score 0.11320754716981132 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `Plan`, `Kind`, `GhostShip.java`, `net.minecraft.nbt.CompoundTag`, `.postProcess`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._