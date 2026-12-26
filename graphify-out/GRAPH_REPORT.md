# Graph Report - SpaceRS  (2026-12-26)

## Corpus Check
- 440 files · ~408,841 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 7 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .log 1)

## Summary
- 8460 nodes · 29406 edges · 268 communities (108 shown, 160 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1812 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `cf37d83b`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Kind
- Bolas
- Kind
- JupiterArt
- .at
- Kind
- SpaceRSClient.java
- Writer
- Kind
- Core
- com.geckolib.animatable.instance.AnimatableInstanceCache
- Submission
- Kind
- MirrorImage
- RiftSpanner
- StormLeviathan
- Kind
- org.junit.jupiter.api.Test
- Art
- net.minecraft.world.level.block.state.BlockState
- Kind
- net.minecraft.server.level.ServerPlayer
- Kind
- net.minecraft.world.level.storage.ValueOutput
- Organist
- net.minecraft.world.level.levelgen.feature.Feature
- Kind
- mth
- org.joml.Vector3d
- LanternJelly
- Newt
- .smooth
- CleopatraGuardian
- Floater
- Art
- Kind
- SpaceRSFabric.java
- VentKraken
- CatcherLayout
- MagicIsland
- NeedleWalker
- DungeonMob
- net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext
- VenusTerrain
- Ship
- .postProcess
- Hooks.java
- SpaceRSJei
- Plan
- set
- net.minecraft.world.level.levelgen.structure.StructureType
- .at
- net.minecraft.world.level.material.Fluid
- net.minecraft.world.level.Level
- .get
- SkeletonLayout
- WinchCage
- ElectrolyzerMenu
- Siren
- net.minecraft.client.gui.GuiGraphicsExtractor
- NeptuneSkyFx
- ShipyardData
- Kind
- net.minecraft.sounds.SoundEvent
- net.minecraft.util.RandomSource
- Moth
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.level.storage.ValueInput
- TankScreen.java
- SulfurMineLayout
- .toWorld
- net.minecraft.world.entity.EntityType
- ShipRenderer.java
- Eater
- Tank
- SpaceRSNeoForgeClient.java
- com.mojang.serialization.MapCodec
- HarbourLayout
- SaturnSkyFx
- FluidStore
- JupiterAir
- move
- .get
- RefineryBlockEntity
- GasGiant
- DuneSkiff
- SphereMap
- .hash
- SpaceRSFluid
- Samara
- .register
- TippingSlab
- PhobosTerrain
- GantryScreen
- GeothermalBlockEntity
- net.minecraft.server.level.ServerLevel
- RefineryLayout
- GanymedeTerrain
- GhostShip
- Weightless
- RingTerrain
- RigBlockEntity
- ShipPhysics
- ElectrolyzerBlockEntity
- Jelly
- .of
- IoTerrain
- .drag
- MarsCaves
- CelestialBody
- net.minecraft.world.entity.LivingEntity
- .fbm
- GeneratorBlockEntity.java
- net.minecraft.world.phys.AABB
- .postProcess
- Act
- EuropaStationLayout
- EmberStar
- IceMineLayout
- PolarFilter.java
- CraterLeaper
- OrganPipeBlock
- DiverLayout
- SATURN
- .at
- net.minecraft.world.entity.Entity
- RiftEel
- Worm
- UranusBuildsTest
- Slinger
- .at
- SurveyScreen
- Fog
- net.minecraft.resources.Identifier
- Shard
- .postProcess
- Hoist
- MagmaAltarBlock
- CloudStation
- net.minecraft.core.BlockPos
- JetpackLayer.java
- Arm
- Arm
- PlumeColony
- TitanAir
- Ball
- GantryRenderer.java
- DriftRock
- MercuryTerrain
- SulfurMineLayoutTest
- VoyagerLayout
- FluidSpec
- Temperature
- net.minecraft.resources.ResourceKey
- SparkTrain
- OrganistArm
- HarbourLayoutTest
- Layer
- Tank
- net.minecraft.world.phys.Vec3
- FoldCrane
- SpaceSuitItem.java
- MachineScreen.java
- .bump
- .block
- Content
- .block
- DriftStationLayout
- EuropaStationLayoutTest
- .tick
- ShipHud.java
- FilingSwarm
- Hand
- UranusSkyFx
- VentGoal
- .amount
- CrustRaft
- net.minecraft.world.level.block.Block
- .azimuth
- NeptuneIce
- Act
- LurkGoal
- Act
- Glimmer
- Kind
- .LivelyRenderer

## God Nodes (most connected - your core abstractions)
1. `Content` - 400 edges
2. `JupiterArt` - 154 edges
3. `Ship` - 132 edges
4. `Kind` - 122 edges
5. `Kind` - 95 edges
6. `Kind` - 94 edges
7. `SpaceRS` - 92 edges
8. `Kind` - 91 edges
9. `Kind` - 88 edges
10. `ServerTests` - 87 edges

## Surprising Connections (you probably didn't know these)
- `Energy` --references--> `EnergyStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/EnergyStore.java
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `Tank` --references--> `Held`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `FabricTests` --references--> `Registrar`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricTests.java → src/main/java/de/spacers/platform/Registrar.java
- `SpaceRSFluid` --references--> `FluidSpec`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/SpaceRSFluid.java → src/main/java/de/spacers/platform/FluidSpec.java

## Import Cycles
- None detected.

## Communities (268 total, 160 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "Bolas"
Cohesion: 0.04
Nodes (9): HullSitter, RingMob, Bolas, Drifter, LookControl, Helmling, Pilot, SpokeFan (+1 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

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

### Community 17 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.09
Nodes (5): BodyPart, Multipart, Ride, Entity, Entity

### Community 18 - "Submission"
Cohesion: 0.16
Nodes (3): HarbourLightFx, Brush, Submission

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "org.junit.jupiter.api.Test"
Cohesion: 0.04
Nodes (12): LeapTest, ApproachTest, MoonSkyTest, NavTest, OrbitTest, FreighterWreckLayoutTest, IoTerrainTest, LavaTubeLayoutTest (+4 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.02
Nodes (16): OilSlickBlock, RigBlock, CasingBlock, CockpitBlock, FusionReactorBlock, GantryRailBlock, Emitter, NavComputerBlock (+8 more)

### Community 27 - "Kind"
Cohesion: 0.03
Nodes (61): Kind, AIR, ANVIL, AZALEA, BARREL, BATTERY, BED_FOOT, BED_HEAD (+53 more)

### Community 28 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.07
Nodes (4): GantryRenderer, Frame, SeismicBlockEntity, GantryBlockEntity

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 30 - "net.minecraft.world.level.storage.ValueOutput"
Cohesion: 0.05
Nodes (4): BodyPart, Part, Part, Part

### Community 32 - "net.minecraft.world.level.levelgen.feature.Feature"
Cohesion: 0.10
Nodes (8): AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, KrakenAltarFeature, MagmaChamberFeature, MonolithFeature, TopplerAltarFeature

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (52): CallistoBaseLayout, Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY (+44 more)

### Community 34 - "mth"
Cohesion: 0.05
Nodes (18): SpaceRSClient.Particles, DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles (+10 more)

### Community 35 - "org.joml.Vector3d"
Cohesion: 0.08
Nodes (6): SystemRenderer, Body, SkyRendererMixin, Approach, RingMap, RingMapTest

### Community 38 - ".smooth"
Cohesion: 0.13
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "Floater"
Cohesion: 0.03
Nodes (8): DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Floater, Hunter, LightningEel, Sinkling

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Kind"
Cohesion: 0.04
Nodes (47): GhostShipLayout, Kind, AIR, BARREL, BED_FOOT, BED_HEAD, CARPET, CASE (+39 more)

### Community 43 - "SpaceRSFabric.java"
Cohesion: 0.02
Nodes (11): FabricPlatform, FabricTests, SpaceRSFabric, Hooks.Payloads, Content.Spawns, TankSlots, MothTests, NeoPlatform (+3 more)

### Community 45 - "CatcherLayout"
Cohesion: 0.14
Nodes (3): CatcherLayout, Cell, Cup

### Community 48 - "DungeonMob"
Cohesion: 0.03
Nodes (14): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, DrinkGoal, NearestAttackableTargetGoal<> (+6 more)

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "Ship"
Cohesion: 0.06
Nodes (10): Draw, Mesh, AbstractInterpolationHandlerMixin, Pose, RidingInterpolation, Seat, Ship, ShipSync (+2 more)

### Community 54 - "Hooks.java"
Cohesion: 0.08
Nodes (16): TankMenu, Open, SurveyPayload, Hooks, Payloads, MachinePayload, Bar, AssistPayload (+8 more)

### Community 55 - "SpaceRSJei"
Cohesion: 0.13
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.10
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "set"
Cohesion: 0.09
Nodes (19): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+11 more)

### Community 58 - "net.minecraft.world.level.levelgen.structure.StructureType"
Cohesion: 0.03
Nodes (18): OilField, CallistoBase, Piece, Site, BASE, OUTPOST, DriftStation, EuropaStation (+10 more)

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.08
Nodes (6): FabricFluids, Heavy, OxygenGeneratorBlockEntity, ServerGamePacketListenerAccessor, EngineBlock, Engine

### Community 62 - "net.minecraft.world.level.Level"
Cohesion: 0.05
Nodes (14): OxygenCandleItem, BlackIceBlock, CleopatraAltarBlock, DirectionFinderBlock, Post, CALLISTO, EUROPA, GANYMEDE (+6 more)

### Community 63 - ".get"
Cohesion: 0.08
Nodes (7): JupiterHazards, RamTest, Reentry, RingHazards, Rivets, Seat, UranusHazards

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 65 - "WinchCage"
Cohesion: 0.07
Nodes (3): WinchCageRenderer, DivingBell, WinchCage

### Community 66 - "ElectrolyzerMenu"
Cohesion: 0.07
Nodes (8): ElectrolyzerScreen, Slot, ElectrolyzerMenu, Slot, Slot, Slot, NavMenu, ContainerData

### Community 67 - "Siren"
Cohesion: 0.06
Nodes (3): Clinger, Shroud, Siren

### Community 69 - "NeptuneSkyFx"
Cohesion: 0.08
Nodes (5): NeptuneSkyFx, NEPTUNE, NeptuneAir, Spot, NeptuneAirTest

### Community 70 - "ShipyardData"
Cohesion: 0.10
Nodes (4): GasScoop, Jump, ShipyardData, Control

### Community 72 - "Kind"
Cohesion: 0.10
Nodes (13): JupiterBuild, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+5 more)

### Community 73 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (9): Satellite, AuroraWraith, IceSwarmer, MarsMob, Crawler, Drifter, FrontRider, Brood (+1 more)

### Community 74 - "net.minecraft.util.RandomSource"
Cohesion: 0.06
Nodes (18): VenusMob, BatteryBlock, Piece, Piece, Harbour, Piece, Piece, Piece (+10 more)

### Community 75 - "Moth"
Cohesion: 0.05
Nodes (7): PhobosMob, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.10
Nodes (6): RingSky, ShieldFx, Draw, Shade, Surface, LiquidCapture

### Community 78 - "TankScreen.java"
Cohesion: 0.06
Nodes (6): SuitPanel, TankScreen, Tab, SuitSlot, AbstractContainerScreenAccessor, SteppedInterpolationDataAccessor

### Community 81 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.06
Nodes (4): Spawns, AshClump, Ember, Weaver

### Community 82 - "ShipRenderer.java"
Cohesion: 0.08
Nodes (4): DriftRockRenderer, State, ShipRenderer, Quad

### Community 83 - "Eater"
Cohesion: 0.06
Nodes (5): Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, FrostEater

### Community 84 - "Tank"
Cohesion: 0.13
Nodes (3): JetpackTank, Tank, Held

### Community 86 - "com.mojang.serialization.MapCodec"
Cohesion: 0.02
Nodes (65): SpaceRS, CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE (+57 more)

### Community 89 - "SaturnSkyFx"
Cohesion: 0.12
Nodes (3): SaturnSkyFx, SaturnAir, SaturnAirTest

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "move"
Cohesion: 0.12
Nodes (6): DustStormFx, Devil, Howl, move(), Wind, WindTest

### Community 93 - ".get"
Cohesion: 0.09
Nodes (5): ServerTests, Test, RuleEvaluator, RuleEvaluator, RuleEvaluator

### Community 94 - "RefineryBlockEntity"
Cohesion: 0.11
Nodes (3): RefineryItems, RefineryItems, RefineryBlockEntity

### Community 99 - "SpaceRSFluid"
Cohesion: 0.11
Nodes (3): SpaceRSFluid, Flowing, Source

### Community 102 - "TippingSlab"
Cohesion: 0.05
Nodes (4): GanymedeMob, LightKite, Parted, TippingSlab

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 106 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.04
Nodes (10): JupiterMob, GasLeech, Hull, NeptuneMob, UranusMob, HarbourLight, Payload, Lump (+2 more)

### Community 108 - "GanymedeTerrain"
Cohesion: 0.09
Nodes (15): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+7 more)

### Community 110 - "Weightless"
Cohesion: 0.10
Nodes (5): Push, Weightless, LowGravity, PushTest, LowGravityTest

### Community 111 - "RingTerrain"
Cohesion: 0.12
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 113 - "ShipPhysics"
Cohesion: 0.10
Nodes (7): RigidBody, ShipPhysics, Body, Contact, Hull, Parts, RigidBodyTest

### Community 115 - "Jelly"
Cohesion: 0.08
Nodes (3): Jelly, Ray, WaterAvoidingRandomFlyingGoal

### Community 117 - "IoTerrain"
Cohesion: 0.10
Nodes (17): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+9 more)

### Community 121 - "CelestialBody"
Cohesion: 0.09
Nodes (5): EnvironmentAttributeSystemMixin, Autopilot, CelestialBody, Look, Space

### Community 122 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.06
Nodes (5): HumanoidMobRendererMixin, LivingEntityMixin, Air, Toppler, Breath

### Community 125 - ".fbm"
Cohesion: 0.09
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 127 - "net.minecraft.world.phys.AABB"
Cohesion: 0.08
Nodes (10): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, OrganistRenderer, SlingerRenderer (+2 more)

### Community 129 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 132 - "IceMineLayout"
Cohesion: 0.15
Nodes (5): IceMineLayout, Picture, BENT, FLOWER, NET

### Community 134 - "CraterLeaper"
Cohesion: 0.04
Nodes (9): CallistoMob, CraterLeaper, FrostTick, KnobLurker, Folded, GoHome, MirrorBeetle, Aim (+1 more)

### Community 138 - ".at"
Cohesion: 0.14
Nodes (5): Sampler, UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "net.minecraft.world.entity.Entity"
Cohesion: 0.02
Nodes (39): ItemEntityMixin, LevelMixin, PlayerMixin, ProjectileUtilMixin, ServerLevelMixin, ServerPlayerMixin, ClientShips, Entry (+31 more)

### Community 140 - "RiftEel"
Cohesion: 0.06
Nodes (6): EuropaMob, EchoHunter, RiftEel, Swimmer, LookControl, Europa

### Community 144 - ".at"
Cohesion: 0.16
Nodes (3): Spokes, IceMineLayoutTest, SpokesTest

### Community 146 - "Fog"
Cohesion: 0.15
Nodes (4): Fog, SpokeFx, TitanSkyFx, FogRendererMixin

### Community 147 - "net.minecraft.resources.Identifier"
Cohesion: 0.07
Nodes (8): PartLevel, SpaceRSClient.HudLayers, SpaceRSClient.Receivers, EngineSound, Extraction, HudLayers, Receivers, NavComputerBlockEntity

### Community 152 - "CloudStation"
Cohesion: 0.17
Nodes (3): CloudStation, Frame, Piece

### Community 153 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (16): FabricStores, Cable, NeoStores, Cable, Stores, Holder, CableBlock, Face (+8 more)

### Community 161 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 162 - "GantryRenderer.java"
Cohesion: 0.09
Nodes (8): ElectrolyzerRenderer, SpaceRSClient, Fluids, GeoEntityRenderer<T, EntityRenderState>, Menus, Renderers, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 175 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.07
Nodes (9): AcidVentBlock, Jupiter, Mars, Neptune, Saturn, SaturnRings, Titan, Uranus (+1 more)

### Community 177 - "OrganistArm"
Cohesion: 0.36
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 179 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 180 - "Tank"
Cohesion: 0.08
Nodes (5): Move, Tank, JetpackTank, Droplets, DropletsTest

### Community 182 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.04
Nodes (6): Heavy, Heavy, Leap, Strider, Hippocamp, IceBorer

### Community 192 - "SpaceSuitItem.java"
Cohesion: 0.08
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 199 - ".bump"
Cohesion: 0.15
Nodes (4): Impulse, Thrust, ImpulseTest, ThrustTest

### Community 204 - "Content"
Cohesion: 0.03
Nodes (17): Content, OxygenTankItem, MercuryMob, CrudeOilBlock, Reg, Registrar, Blocks, Components (+9 more)

### Community 223 - "DriftStationLayout"
Cohesion: 0.14
Nodes (3): DriftStationLayout, Cell, MagmaChamberTest

### Community 228 - ".tick"
Cohesion: 0.20
Nodes (3): GantryHologram, Holo, VenusSkyFx

### Community 229 - "ShipHud.java"
Cohesion: 0.08
Nodes (5): ShipHud, JumpCost, Nav, PilotPayload, JumpTest

### Community 237 - "FilingSwarm"
Cohesion: 0.09
Nodes (5): FilingSwarm, NeoFluids, Methane, CrudeOil, Methane

### Community 249 - "net.minecraft.world.level.block.Block"
Cohesion: 0.04
Nodes (16): Ports, OxygenGeneratorBlock, Ports, GeneratorBlock, EnergyStore, Net, Ports, BatteryBlockEntity (+8 more)

### Community 250 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 258 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 276 - "Act"
Cohesion: 0.29
Nodes (7): Act, LIE, LIFT, LOST, OFF, REST, STRIKE

### Community 280 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

## Knowledge Gaps
- **825 isolated node(s):** `NONE`, `OUT`, `AIR`, `ICE`, `PANE` (+820 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1785 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **160 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `Bolas`, `SpaceRSClient.java`, `Core`, `.attributes`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `MirrorImage`, `RiftSpanner`, `StormLeviathan`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.world.level.storage.ValueOutput`, `Organist`, `net.minecraft.world.level.levelgen.feature.Feature`, `mth`, `LanternJelly`, `Newt`, `CleopatraGuardian`, `Floater`, `SpaceRSFabric.java`, `VentKraken`, `MagicIsland`, `NeedleWalker`, `DungeonMob`, `Ship`, `Hooks.java`, `net.minecraft.world.level.levelgen.structure.StructureType`, `net.minecraft.world.level.material.Fluid`, `net.minecraft.world.level.Level`, `.get`, `WinchCage`, `ElectrolyzerMenu`, `Siren`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.util.RandomSource`, `Moth`, `net.minecraft.world.level.storage.ValueInput`, `TankScreen.java`, `net.minecraft.world.entity.EntityType`, `ShipRenderer.java`, `Eater`, `Tank`, `com.mojang.serialization.MapCodec`, `ServerTests.java`, `FluidStore`, `.get`, `RefineryBlockEntity`, `DuneSkiff`, `Samara`, `TippingSlab`, `GeothermalBlockEntity`, `net.minecraft.server.level.ServerLevel`, `ElectrolyzerBlockEntity`, `Jelly`, `.of`, `IoTerrain`, `.drag`, `net.minecraft.world.entity.LivingEntity`, `GeneratorBlockEntity.java`, `net.minecraft.world.phys.AABB`, `EmberStar`, `CraterLeaper`, `OrganPipeBlock`, `net.minecraft.world.entity.Entity`, `RiftEel`, `Worm`, `Slinger`, `net.minecraft.resources.Identifier`, `Shard`, `Hoist`, `MagmaAltarBlock`, `net.minecraft.core.BlockPos`, `PlumeColony`, `GantryRenderer.java`, `DriftRock`, `FluidSpec`, `net.minecraft.resources.ResourceKey`, `SparkTrain`, `Tank`, `net.minecraft.world.phys.Vec3`, `FoldCrane`, `SpaceSuitItem.java`, `ShipHud.java`, `FilingSwarm`, `Hand`, `.amount`, `CrustRaft`, `net.minecraft.world.level.block.Block`?**
  _High betweenness centrality (0.166) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `NONE`, `OUT`, `AIR` to the rest of the system?**
  _825 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `RingTerrain.java`, `CatcherLayout`, `Plan`, `SkeletonLayout`, `Kind`, `.hash`, `RefineryLayout`, `net.minecraft.world.level.levelgen.RandomState`, `DiverLayout`, `UranusBuildsTest`, `VoyagerLayout`, `.block`, `net.minecraft.world.level.block.Block`?**
  _High betweenness centrality (0.036) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.11904761904761904 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `set`, `net.minecraft.util.RandomSource`, `DriftStationLayout`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._