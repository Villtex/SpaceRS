# Graph Report - SpaceRS  (2026-12-27)

## Corpus Check
- 476 files · ~454,707 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 9391 nodes · 32945 edges · 312 communities (129 shown, 183 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 2010 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `cc87c7d5`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Kind
- FoldCrane
- .registerGoals
- JupiterArt
- .at
- Kind
- Tank
- Writer
- Kind
- Core
- HullSitter
- Content.java
- SeaSon
- Kind
- MirrorImage
- RiftSpanner
- org.spongepowered.asm.mixin.injection.Inject
- Kind
- org.junit.jupiter.api.Test
- Art
- net.minecraft.core.BlockPos
- Kind
- net.minecraft.server.level.ServerPlayer
- Kind
- Reg
- Organist
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Kind
- net.minecraft.client.multiplayer.ClientLevel
- .SpaceRSNeoForge
- SpaceRSFabricClient.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- MarsTerrain
- CleopatraGuardian
- Hunter
- Art
- Kind
- NeoPlatform.java
- VentKraken
- CatcherLayout
- MagicIsland
- NeedleWalker
- Lurker
- .smooth
- VenusTerrain
- ThroneHallLayout
- SeaTrident
- Kind
- SpaceRSJei.java
- Plan
- Crew
- LightningEel
- Content
- .at
- EnergyStore
- net.minecraft.world.level.Level
- org.jspecify.annotations.Nullable
- SkeletonLayout
- .middle
- FabricPlatform.java
- Siren
- net.minecraft.client.gui.GuiGraphicsExtractor
- NeptuneAir
- CelestialBody
- LightKite
- Kind
- net.minecraft.sounds.SoundEvent
- GhostShip.java
- net.minecraft.world.phys.AABB
- org.joml.Vector3d
- TritonGeysers
- TankScreen.java
- SpaceRSNeoForgeClient.java
- Ship
- Roller
- ShipRenderer.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- NeoStores.java
- FabricTests.java
- EmberStar
- ElectrolyzerMenu
- Eater
- SaturnSkyFx
- .amount
- JupiterAir
- move
- .get
- UranusDensity
- TitanSkyFx
- org.spongepowered.asm.mixin.Mixin
- .hash
- net.minecraft.world.level.material.Fluid
- IceBorer
- CallistoBaseLayout
- TippingSlab
- PhobosTerrain
- net.minecraft.network.chat.Component
- KnobLurker
- DrinkGoal
- RefineryLayout
- GanymedeTerrain
- Hurled
- Weightless
- RingTerrain
- GeothermalBlockEntity
- net.minecraft.world.phys.AABB
- LivelyRenderer
- SpaceRSFabric.java
- .of
- IoTerrain
- DuneSkiff
- .terrainSalts
- Tidies
- Layer
- Toppler
- net.minecraft.core.BlockPos
- EntityMixin.java
- .fbm
- Content.java
- CinderHoop
- fabric/mixin/LivingEntityMixin.java
- Ilomba
- Worm
- Part
- LookAtPlayerGoal
- net.minecraft.server.level.ServerLevel
- DiverLayout
- Triton
- .at
- Shipyard.java
- RiftEel
- EuropaStationLayout
- UranusBuildsTest
- Kind
- .at
- IceMineLayout
- Fog
- .postProcess
- com.mojang.blaze3d.vertex.VertexConsumer
- Act
- LowGravity
- Act
- .postProcess
- net.minecraft.core.Direction
- JetpackLayer.java
- Kind
- FluidSpec
- Nav
- PlumeColony
- CanyonPiper
- com.mojang.serialization.MapCodec
- .spacers$space
- .attributes
- ElectrolyzerBlockEntity
- MercuryTerrain
- LanternJelly
- Slinger
- SpaceRSClient.java
- WornFace.java
- Floater
- net.minecraft.util.RandomSource
- WinterCamp
- IceBorer
- SeaGod
- Temperature
- Receivers
- SparkTrain
- OrganistArm
- net.minecraft.server.level.ServerPlayer
- .azimuth
- RefineryItems
- Samara
- RigBlockEntity
- net.minecraft.tags.TagKey
- .tick
- Wraith
- at
- .useItemOn
- GanymedeMob
- VentGoal
- Piece
- GeothermalBlockEntity
- LightGoal
- FluidStore
- DriftStationLayout
- SpaceRS.java
- Act
- .rings
- net.minecraft.resources.Identifier
- Part
- VentCrab
- FilingSwarm
- Act
- Arm
- .postProcess
- net.minecraft.world.entity.item.ItemEntity
- BodyPart
- net.minecraft.world.entity.Entity
- .amount
- DriftRockRenderer.java
- .block
- NeptuneIce
- CampShip
- ShipHud
- Ship
- Fog
- VoyagerLayout
- Part
- .block
- UranusSkyFx
- NEPTUNE
- .speed
- .axis
- WinterCampLayoutTest
- .bump
- Ground
- OrganPipeBlock
- net.minecraft.world.entity.EntitySpawnReason
- GoHome
- .registerGoals
- LurkGoal
- Act
- DriftRock
- Ball
- IoMob
- .state
- CallistoBaseLayoutTest
- ThroneHallLayoutTest
- .charged
- Glimmer
- Kind
- Piece
- SeismographBlock

## God Nodes (most connected - your core abstractions)
1. `Content` - 435 edges
2. `JupiterArt` - 157 edges
3. `Ship` - 138 edges
4. `Kind` - 130 edges
5. `Kind` - 103 edges
6. `SpaceRS` - 102 edges
7. `Kind` - 102 edges
8. `Kind` - 101 edges
9. `Kind` - 99 edges
10. `SeaGod` - 98 edges

## Surprising Connections (you probably didn't know these)
- `FabricPlatform` --implements--> `Platform`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/platform/Platform.java
- `Energy` --references--> `EnergyStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/EnergyStore.java
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `Tank` --references--> `Held`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `FabricTests` --references--> `Registrar`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricTests.java → src/main/java/de/spacers/platform/Registrar.java

## Import Cycles
- None detected.

## Communities (312 total, 183 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (85): HarbourLayout, Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS (+77 more)

### Community 5 - ".registerGoals"
Cohesion: 0.09
Nodes (6): Guardian, Mite, net.minecraft.world.entity.ai.goal.MeleeAttackGoal, MeleeAttackGoal, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomStrollGoal

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (99): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+91 more)

### Community 10 - ".at"
Cohesion: 0.12
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (51): IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT (+43 more)

### Community 12 - "Tank"
Cohesion: 0.16
Nodes (3): JetpackTank, Tank, Held

### Community 13 - "Writer"
Cohesion: 0.11
Nodes (5): Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.03
Nodes (58): ListeningPostLayout, Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY (+50 more)

### Community 16 - "HullSitter"
Cohesion: 0.06
Nodes (6): Akupara, HullSitter, FrontRider, Rivetling, Rivets, Seat

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 22 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.09
Nodes (8): BlockItemMixin, IrisMixin, ItemMixin, LevelMixin, MultiPlayerGameModeMixin, PlayerMixin, ServerLevelMixin, WorldBorderMixin

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "org.junit.jupiter.api.Test"
Cohesion: 0.04
Nodes (10): ApproachTest, JumpTest, MoonSkyTest, OrbitTest, RingMapTest, CallistoTerrainTest, IoTerrainTest, LavaTubeLayoutTest (+2 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.core.BlockPos"
Cohesion: 0.02
Nodes (25): OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, SolarPanelBlock, CockpitBlock, Entity, GantryRailBlock (+17 more)

### Community 27 - "Kind"
Cohesion: 0.03
Nodes (61): Kind, AIR, ANVIL, AZALEA, BARREL, BATTERY, BED_FOOT, BED_HEAD (+53 more)

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 30 - "Reg"
Cohesion: 0.09
Nodes (5): Reg, Registrar, Blocks, Components, Items

### Community 31 - "Organist"
Cohesion: 0.06
Nodes (3): Organist, Arm, Hand

### Community 32 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.03
Nodes (45): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+37 more)

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.06
Nodes (18): SpaceRSClient.Particles, DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles (+10 more)

### Community 35 - ".SpaceRSNeoForge"
Cohesion: 0.12
Nodes (3): NeoFluids, Methane, StoreTests

### Community 37 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.02
Nodes (13): MirrorBeetle, Aim, Flee, Sinkling, MarsMob, Newt, Weaver, MercuryMob (+5 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.09
Nodes (6): MarsCaves, Sampler, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Kind"
Cohesion: 0.04
Nodes (47): GhostShipLayout, Kind, AIR, BARREL, BED_FOOT, BED_HEAD, CARPET, CASE (+39 more)

### Community 45 - "CatcherLayout"
Cohesion: 0.14
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 49 - ".smooth"
Cohesion: 0.18
Nodes (10): TritonTerrain, Column, Ground, CLEAR, DUSTED, ICE, LAVA, NITROGEN (+2 more)

### Community 50 - "VenusTerrain"
Cohesion: 0.17
Nodes (4): VenusTerrain, Spot, Vent, VenusTerrainTest

### Community 52 - "SeaTrident"
Cohesion: 0.08
Nodes (7): SeaTrident, State, FLIES, HELD, RETURNS, STICKS, THROWN

### Community 54 - "Kind"
Cohesion: 0.03
Nodes (65): WinterCampLayout, Doing, SIT, SLEEP, STAND, WORK, Kind, AIR (+57 more)

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.15
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.10
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "Crew"
Cohesion: 0.06
Nodes (11): Crew, Act, FROZEN, SIT, SLEEP, STAND, WAKE, WORK (+3 more)

### Community 58 - "LightningEel"
Cohesion: 0.07
Nodes (5): AuroraWraith, DeepEater, Flier, Hull, LightningEel

### Community 59 - "Content"
Cohesion: 0.05
Nodes (12): Content, OxygenGeneratorBlock, GeneratorBlock, ElectrolyzerBlock, BlockEntity, FuelTankBlock, GantryBlock, RefineryBurnerBlock (+4 more)

### Community 60 - ".at"
Cohesion: 0.35
Nodes (3): CallistoTerrain, Crater, Point

### Community 61 - "EnergyStore"
Cohesion: 0.04
Nodes (8): OxygenGeneratorBlockEntity, Ports, GeneratorBlockEntity, EnergyStore, Ports, BatteryBlockEntity, HeatShieldBlockEntity, JumpDriveBlockEntity

### Community 62 - "net.minecraft.world.level.Level"
Cohesion: 0.04
Nodes (11): OxygenCandleItem, OxygenTankItem, ContainerOpenersCounterMixin, ServerPlayerGameModeMixin, PortBlock, CleopatraAltarBlock, KrakenAltarBlock, SeaHornBlock (+3 more)

### Community 64 - "SkeletonLayout"
Cohesion: 0.11
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 65 - ".middle"
Cohesion: 0.04
Nodes (8): RingMob, Bolas, Drifter, LookControl, Helmling, Pilot, ShepherdMoon, SpokeFan

### Community 67 - "Siren"
Cohesion: 0.07
Nodes (3): Clinger, Shroud, Siren

### Community 69 - "NeptuneAir"
Cohesion: 0.08
Nodes (5): NeptuneSkyFx, Brush, NeptuneAir, Spot, NeptuneAirTest

### Community 70 - "CelestialBody"
Cohesion: 0.12
Nodes (4): EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 72 - "Kind"
Cohesion: 0.09
Nodes (13): JupiterBuild, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+5 more)

### Community 73 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.02
Nodes (11): Satellite, DungeonMob, Wisp, Crawler, Drifter, Spitter, Vodyanoy, Brood (+3 more)

### Community 74 - "GhostShip.java"
Cohesion: 0.07
Nodes (26): CallistoBase, Piece, Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL (+18 more)

### Community 75 - "net.minecraft.world.phys.AABB"
Cohesion: 0.10
Nodes (7): BolasRenderer, IslandRenderer, KiteRenderer, NeedleRenderer, SlingerRenderer, TrainRenderer, WinchCageRenderer

### Community 76 - "org.joml.Vector3d"
Cohesion: 0.06
Nodes (7): SystemRenderer, Body, SkyRendererMixin, Approach, RingMap, SphereMap, SphereMapTest

### Community 77 - "TritonGeysers"
Cohesion: 0.14
Nodes (5): TritonGeysers, Fan, Vent, TritonGeysersTest, TritonTerrainTest

### Community 78 - "TankScreen.java"
Cohesion: 0.06
Nodes (6): SuitPanel, TankScreen, Tab, Heat, SuitSlot, AbstractContainerScreenAccessor

### Community 80 - "Ship"
Cohesion: 0.11
Nodes (4): Pose, Ride, Move, PoseTest

### Community 81 - "Roller"
Cohesion: 0.09
Nodes (3): Hopper, Leaper, Roller

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.11
Nodes (6): ClientShips, Entry, ClientLevelMixin, InventoryMenuMixin, MinecraftMixin, ParticleMixin

### Community 84 - "NeoStores.java"
Cohesion: 0.08
Nodes (3): RefineryItems, RefineryItems, RefineryBlockEntity

### Community 87 - "ElectrolyzerMenu"
Cohesion: 0.07
Nodes (9): TankMenu, Open, Slot, ElectrolyzerMenu, Slot, Slot, Slot, NavMenu (+1 more)

### Community 88 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 89 - "SaturnSkyFx"
Cohesion: 0.08
Nodes (4): SaturnSkyFx, SATURN, SaturnAir, SaturnAirTest

### Community 91 - "JupiterAir"
Cohesion: 0.08
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "move"
Cohesion: 0.12
Nodes (6): DustStormFx, Devil, Howl, move(), Wind, WindTest

### Community 93 - ".get"
Cohesion: 0.07
Nodes (7): FabricTests, ServerTests, Test, RuleEvaluator, RuleEvaluator, RuleEvaluator, RuleEvaluator

### Community 95 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 96 - "TitanSkyFx"
Cohesion: 0.19
Nodes (3): TitanSkyFx, TitanAir, TitanAirTest

### Community 97 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.11
Nodes (7): PlayerMixin, ServerPlayerMixin, BaseFireBlockMixin, ServerGamePacketListenerAccessor, SoundEngineMixin, SteppedInterpolationDataAccessor, BodyPart

### Community 99 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.05
Nodes (8): SpaceRSFluid, Flowing, Source, CableBlock, Face, Taker, EngineBlock, NitrogenIceBlock

### Community 100 - "IceBorer"
Cohesion: 0.08
Nodes (5): HarbourLightFx, Submission, TritonSkyFx, Knot, Roar

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 104 - "net.minecraft.network.chat.Component"
Cohesion: 0.10
Nodes (4): ElectrolyzerScreen, GantryScreen, Cube, ModernGui

### Community 105 - "KnobLurker"
Cohesion: 0.07
Nodes (5): CallistoMob, CraterLeaper, FrostTick, KnobLurker, Folded

### Community 108 - "GanymedeTerrain"
Cohesion: 0.20
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 109 - "Hurled"
Cohesion: 0.12
Nodes (5): SeaGodRenderer, Hurled, DefaultedEntityGeoModel<T>, Steed, Trident

### Community 110 - "Weightless"
Cohesion: 0.15
Nodes (3): Push, Weightless, PushTest

### Community 111 - "RingTerrain"
Cohesion: 0.12
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 112 - "GeothermalBlockEntity"
Cohesion: 0.11
Nodes (4): ElectrolyzerRenderer, GantryRenderer, Frame, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.07
Nodes (9): Autopilot, RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts (+1 more)

### Community 114 - "LivelyRenderer"
Cohesion: 0.08
Nodes (7): KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, OrganistRenderer, GeoEntityRenderer<T, EntityRenderState>, Renderers, LivelyRenderer<T>

### Community 117 - "IoTerrain"
Cohesion: 0.11
Nodes (15): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+7 more)

### Community 119 - ".terrainSalts"
Cohesion: 0.07
Nodes (9): Piece, JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION (+1 more)

### Community 121 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 123 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (12): FusionReactorBlock, CampConsoleBlock, CatcherConsoleBlock, CraneConsoleBlock, DustWebBlock, HarbourConsoleBlock, IceFurnaceBlock, MagmaAltarBlock (+4 more)

### Community 124 - "EntityMixin.java"
Cohesion: 0.16
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 125 - ".fbm"
Cohesion: 0.12
Nodes (10): TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND, SOIL (+2 more)

### Community 126 - "Content.java"
Cohesion: 0.04
Nodes (6): SpaceSuitItem, AshClump, Ember, Shard, CrudeOilBlock, BlueprintItem

### Community 128 - "fabric/mixin/LivingEntityMixin.java"
Cohesion: 0.08
Nodes (5): HumanoidMobRendererMixin, LivingEntityMixin, Air, Breath, DivingBell

### Community 134 - "LookAtPlayerGoal"
Cohesion: 0.13
Nodes (3): WaterAvoidingRandomStrollGoal, LookAtPlayerGoal, WaterAvoidingRandomFlyingGoal

### Community 135 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.04
Nodes (15): JupiterMob, GasLeech, NeptuneMob, TritonMob, Cups, Namazu, Act, BURIED (+7 more)

### Community 137 - "Triton"
Cohesion: 0.18
Nodes (3): Triton, Blow, Jet

### Community 138 - ".at"
Cohesion: 0.17
Nodes (4): UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "Shipyard.java"
Cohesion: 0.06
Nodes (8): ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, LevelExtractorMixin, NoiseBasedChunkGeneratorMixin, PlayerChunkSenderMixin, PlayerListMixin, Shipyard

### Community 140 - "RiftEel"
Cohesion: 0.06
Nodes (5): EuropaMob, EchoHunter, RiftEel, Swimmer, LookControl

### Community 143 - "Kind"
Cohesion: 0.04
Nodes (42): SulfurMineLayout, Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG (+34 more)

### Community 144 - ".at"
Cohesion: 0.16
Nodes (3): Spokes, IceMineLayoutTest, SpokesTest

### Community 145 - "IceMineLayout"
Cohesion: 0.15
Nodes (5): IceMineLayout, Picture, BENT, FLOWER, NET

### Community 146 - "Fog"
Cohesion: 0.13
Nodes (4): GantryHologram, Holo, SpokeFx, VenusSkyFx

### Community 148 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.09
Nodes (6): RingSky, ShieldFx, Draw, Shade, Surface, LiquidCapture

### Community 149 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Act"
Cohesion: 0.15
Nodes (12): Act, AIM, CALL, HOME, QUAKE, REST, SLEEP, STRUCK (+4 more)

### Community 152 - ".postProcess"
Cohesion: 0.18
Nodes (3): CloudStation, Frame, Piece

### Community 153 - "net.minecraft.core.Direction"
Cohesion: 0.06
Nodes (10): FabricStores, Cable, Move, Ports, NeoStores, Cable, Stores, Holder (+2 more)

### Community 155 - "Kind"
Cohesion: 0.04
Nodes (61): AkuparaLayout, Kind, AIR, BLOSSOM, CLAY, DIRT, FARMLAND, FLOWER (+53 more)

### Community 160 - "com.mojang.serialization.MapCodec"
Cohesion: 0.03
Nodes (24): OilField, Rule, FreighterWreck, Harbour, HuygensProbe, IoObservatory, GanymedeRule, IoRule (+16 more)

### Community 170 - "net.minecraft.util.RandomSource"
Cohesion: 0.07
Nodes (13): Piece, AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, Piece, JumpCrystalFeature, KrakenAltarFeature (+5 more)

### Community 171 - "WinterCamp"
Cohesion: 0.04
Nodes (8): DriftStation, Piece, Piece, IceMine, Piece, Piece, ThroneHall, Piece

### Community 175 - "Receivers"
Cohesion: 0.10
Nodes (4): EngineSound, MachineScreen, Receivers, SurveyScreen

### Community 177 - "OrganistArm"
Cohesion: 0.27
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 179 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 180 - "RefineryItems"
Cohesion: 0.14
Nodes (4): Tank, JetpackTank, Droplets, DropletsTest

### Community 183 - "net.minecraft.tags.TagKey"
Cohesion: 0.15
Nodes (5): FabricFluids, Heavy, Heavy, Heavy, CrudeOil

### Community 185 - ".tick"
Cohesion: 0.11
Nodes (4): Platform, Holder, GasScoop, ShipSync

### Community 192 - "at"
Cohesion: 0.09
Nodes (9): ProjectileUtilMixin, GeoRenderProvider, DefaultedGeoModel<>, AbstractArrowMixin, ClientPacketListenerMixin, GeoArmorRendererMixin, LivingEntityMixin, ProjectileUtilMixin (+1 more)

### Community 193 - ".useItemOn"
Cohesion: 0.18
Nodes (6): DirectionFinderBlock, Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 200 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 223 - "DriftStationLayout"
Cohesion: 0.13
Nodes (3): DriftStationLayout, Cell, MagmaChamberTest

### Community 224 - "SpaceRS.java"
Cohesion: 0.04
Nodes (29): Hooks.Payloads, SurveyPayload, Hooks, Payloads, Net, MachinePayload, Bar, AssistPayload (+21 more)

### Community 226 - "Act"
Cohesion: 0.15
Nodes (12): Act, ANSWER, CALL, LISTEN, PLUNGE, PUFF, REST, RIDE (+4 more)

### Community 229 - "net.minecraft.resources.Identifier"
Cohesion: 0.10
Nodes (8): PartLevel, SpaceRSClient.HudLayers, SpaceRSClient.Receivers, SpaceRSClient, Extraction, Fluids, HudLayers, NavComputerBlockEntity

### Community 240 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 244 - "BodyPart"
Cohesion: 0.13
Nodes (3): LevelMixin, ServerLevelMixin, BodyPart

### Community 248 - "net.minecraft.world.entity.Entity"
Cohesion: 0.04
Nodes (3): CrustRaft, Ride, WinchCage

### Community 255 - "NeptuneIce"
Cohesion: 0.15
Nodes (3): NeptuneIce, Berg, NeptuneIceTest

### Community 258 - "Ship"
Cohesion: 0.04
Nodes (14): AkuparaGarden, GhostShip, Plan, Plan, Jump, JupiterHazards, RamTest, Reentry (+6 more)

### Community 283 - "Ground"
Cohesion: 0.25
Nodes (8): Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH, Point

### Community 285 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.10
Nodes (4): Spawns, PhobosMob, TitanMob, VenusMob

### Community 289 - "Act"
Cohesion: 0.29
Nodes (7): Act, LIE, LIFT, LOST, OFF, REST, STRIKE

### Community 295 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 306 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

## Knowledge Gaps
- **985 isolated node(s):** `NONE`, `AIR`, `HULL`, `BAND`, `WHITE` (+980 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 2055 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **183 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `FoldCrane`, `.registerGoals`, `Tank`, `Core`, `HullSitter`, `Content.java`, `SeaSon`, `MirrorImage`, `RiftSpanner`, `net.minecraft.core.BlockPos`, `net.minecraft.server.level.ServerPlayer`, `Reg`, `Organist`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.client.multiplayer.ClientLevel`, `.SpaceRSNeoForge`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `CleopatraGuardian`, `Hunter`, `NeoPlatform.java`, `VentKraken`, `MagicIsland`, `NeedleWalker`, `Lurker`, `SeaTrident`, `NeptuneSkyFx.java`, `SpaceRSJei.java`, `Crew`, `LightningEel`, `EnergyStore`, `net.minecraft.world.level.Level`, `org.jspecify.annotations.Nullable`, `.middle`, `FabricPlatform.java`, `Siren`, `LightKite`, `net.minecraft.sounds.SoundEvent`, `GhostShip.java`, `net.minecraft.world.phys.AABB`, `TankScreen.java`, `Roller`, `NeoStores.java`, `FabricTests.java`, `EmberStar`, `ElectrolyzerMenu`, `Eater`, `.amount`, `.get`, `net.minecraft.world.level.material.Fluid`, `TippingSlab`, `net.minecraft.network.chat.Component`, `KnobLurker`, `GeothermalBlockEntity`, `SpaceRSFabric.java`, `.of`, `DuneSkiff`, `Toppler`, `net.minecraft.core.BlockPos`, `Content.java`, `CinderHoop`, `fabric/mixin/LivingEntityMixin.java`, `Ilomba`, `Worm`, `SpaceRSNeoForge.java`, `net.minecraft.server.level.ServerLevel`, `RiftEel`, `net.minecraft.core.Direction`, `FluidSpec`, `PlumeColony`, `CanyonPiper`, `com.mojang.serialization.MapCodec`, `.attributes`, `ElectrolyzerBlockEntity`, `LanternJelly`, `Slinger`, `SpaceRSClient.java`, `Floater`, `net.minecraft.util.RandomSource`, `IceBorer`, `SeaGod`, `SparkTrain`, `net.minecraft.server.level.ServerPlayer`, `RefineryItems`, `Samara`, `RigBlockEntity`, `net.minecraft.tags.TagKey`, `Wraith`, `.useItemOn`, `GeothermalBlockEntity`, `SpaceRS.java`, `net.minecraft.resources.Identifier`, `VentCrab`, `FilingSwarm`, `net.minecraft.world.entity.item.ItemEntity`, `net.minecraft.world.entity.Entity`, `DriftRockRenderer.java`, `OrganPipeBlock`, `net.minecraft.world.entity.EntitySpawnReason`, `DriftRock`, `.charged`, `SeismographBlock`?**
  _High betweenness centrality (0.181) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `NONE`, `AIR`, `HULL` to the rest of the system?**
  _985 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `Kind`, `Plan`, `GhostShip.java`, `Kind`, `SpaceRS.java`?**
  _High betweenness centrality (0.046) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.08974358974358974 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `Kind`, `GhostShip.java`, `Kind`, `SpaceRS.java`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._