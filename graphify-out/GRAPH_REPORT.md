# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 414 files · ~376,734 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 7844 nodes · 26901 edges · 248 communities (102 shown, 146 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1696 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `c406dea4`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Kind
- net.minecraft.world.phys.Vec3
- Kind
- JupiterArt
- .at
- Kind
- net.minecraft.core.Direction
- Writer
- Kind
- Core
- net.minecraft.world.entity.Entity
- SaturnSkyFx
- Kind
- MirrorImage
- TippingSlab
- net.minecraft.server.level.ServerPlayer
- Kind
- list
- Art
- net.minecraft.core.BlockPos
- Reg
- GantryBlockEntity
- Kind
- net.minecraft.world.entity.Entity
- Organist
- Moth
- Kind
- net.minecraft.world.level.storage.ValueOutput
- org.junit.jupiter.api.Test
- IoObservatoryLayoutTest
- StationMachineBlockEntity
- .smooth
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- LowGravity
- FabricPlatform.java
- VentKraken
- CatcherLayout
- MagicIsland
- net.minecraft.world.entity.LivingEntity
- net.minecraft.sounds.SoundEvent
- SaturnAir
- VenusTerrain
- org.joml.Vector3d
- org.joml.Quaterniondc
- FluidSpec
- SpaceRS.java
- SpaceRSJei
- Plan
- VenusVolcanoes
- Pose
- .terrainSalts
- .at
- Kind
- net.minecraft.world.level.Level
- net.minecraft.client.multiplayer.ClientLevel
- SkeletonLayout
- WinchCage
- Rivetling
- SparkTrain
- net.minecraft.resources.Identifier
- net.minecraft.resources.Identifier
- .register
- list
- ServerGamePacketListenerImplMixin.java
- EngineSound
- Piece
- Hopper
- com.mojang.blaze3d.vertex.VertexConsumer
- Lurker
- SuitPanel.java
- EuropaStationLayout
- net.minecraft.world.entity.EntitySpawnReason
- ShipRenderer.java
- SpaceRSNeoForge.java
- RiftSpanner
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.world.level.material.Fluid
- HarbourLayout
- TankMenu
- org.jspecify.annotations.Nullable
- JupiterAir
- DustStormFx
- .get
- Floater
- .plating
- DuneSkiff
- CallistoBaseLayout
- Piece
- Weightless
- Shard.java
- com.mojang.serialization.MapCodec
- net.minecraft.world.phys.Vec3
- PhobosTerrain
- GantryScreen
- Eater
- .postProcess
- RefineryLayout
- GanymedeTerrain
- Shipyard
- net.minecraft.server.level.ServerPlayer
- RingTerrain
- ShipHud
- ShipyardData
- net.minecraft.network.syncher.EntityDataAccessor
- ListeningPostLayout
- .of
- SphereMap
- CanyonPiper
- RefineryItems
- Post
- CelestialBody
- Toppler
- GeothermalBlockEntity
- Piece
- .fbm
- ClientShips.java
- SuitSlot
- IoObservatoryLayout
- Arm
- CloudStationLayout
- VenusMob
- IceMineLayout
- Floater
- CraterLeaper
- GeneratorBlockEntity.java
- DiverLayout
- .get
- Kind
- org.spongepowered.asm.mixin.Mixin
- EuropaStationLayoutTest
- UranusBuildsTest
- IceStationLayout
- .at
- TitanSkyFx
- .weightless
- .SpaceRSNeoForge
- RigBlockEntity
- Piece
- Roller
- FluidStore
- Piece
- .LivelyRenderer
- JetpackLayer.java
- Part
- ShieldFx
- ListeningPostLayoutTest
- Act
- .hash
- net.minecraft.client.renderer.rendertype.RenderType
- .jump
- GantryRenderer.java
- Platform
- OrganPipeBlock
- SulfurMineLayoutTest
- ServerGamePacketListenerAccessor.java
- TankScreen
- PlumeColony
- CraterLeaper
- Nav
- Weaver
- MarsCaves
- Hoist
- Temperature
- VenusSkyFx
- OrganistArm
- UranusSkyFx
- HarbourLayoutTest
- Layer
- Tank
- .want
- Burrower
- .azimuth
- Act
- .postProcess
- .block
- NeoFluids
- Spawns
- LurkGoal
- DustWebBlock.java
- LightGoal
- Content
- .block
- Kind
- CallistoBaseLayoutTest
- PumpjackBlockEntity
- Ball
- Picture
- .inside
- net.minecraft.world.phys.AABB
- DriftRock
- .block

## God Nodes (most connected - your core abstractions)
1. `Content` - 383 edges
2. `JupiterArt` - 147 edges
3. `Ship` - 117 edges
4. `Kind` - 99 edges
5. `SpaceRS` - 90 edges
6. `ServerTests` - 78 edges
7. `VentKraken` - 76 edges
8. `Toppler` - 72 edges
9. `Organist` - 71 edges
10. `Kind` - 70 edges

## Surprising Connections (you probably didn't know these)
- `FabricPlatform` --implements--> `Platform`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/platform/Platform.java
- `FabricStores` --implements--> `Stores`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/Stores.java
- `FabricTests` --references--> `Registrar`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricTests.java → src/main/java/de/spacers/platform/Registrar.java
- `RefineryItems` --references--> `RefineryBlockEntity`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/RefineryItems.java → src/main/java/de/spacers/oil/RefineryBlockEntity.java
- `SpaceRSFluid` --references--> `FluidSpec`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/SpaceRSFluid.java → src/main/java/de/spacers/platform/FluidSpec.java

## Import Cycles
- None detected.

## Communities (248 total, 146 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 2 - "Colossus"
Cohesion: 0.06
Nodes (11): Colossus, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE (+3 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.04
Nodes (10): RingMob, Bolas, Drifter, LookControl, Helmling, Pilot, ShepherdMoon, SpokeFan (+2 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (96): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+88 more)

### Community 10 - ".at"
Cohesion: 0.07
Nodes (21): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler, EuropaTerrain, Bed (+13 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (49): Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT, BED_HEAD (+41 more)

### Community 12 - "net.minecraft.core.Direction"
Cohesion: 0.08
Nodes (5): CableBlock, Face, Taker, Multiblock, HeatShieldBlockEntity

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 17 - "net.minecraft.world.entity.Entity"
Cohesion: 0.08
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 21 - "TippingSlab"
Cohesion: 0.04
Nodes (4): FilingSwarm, LightKite, TippingSlab, Methane

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (12): GeneratorBlock, OilSlickBlock, RigBlock, CasingBlock, CockpitBlock, GantryRailBlock, HeatShieldBlock, Emitter (+4 more)

### Community 27 - "Reg"
Cohesion: 0.10
Nodes (5): Reg, Registrar, Blocks, Components, Items

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "net.minecraft.world.entity.Entity"
Cohesion: 0.06
Nodes (7): LevelMixin, PlayerMixin, ServerPlayerMixin, PartLevel, BodyPart, ContainerOpenersCounterMixin, BodyPart

### Community 31 - "Organist"
Cohesion: 0.04
Nodes (10): Organist, Act, LIE, LIFT, LOST, OFF, REST, STRIKE (+2 more)

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.03
Nodes (16): Impulse, Thrust, KrakenArmTest, DropletsTest, ApproachTest, ImpulseTest, JumpTest, ThrustTest (+8 more)

### Community 37 - "StationMachineBlockEntity"
Cohesion: 0.06
Nodes (7): LightningCollectorBlock, FusionReactorBlock, CatcherConsoleBlock, CraneConsoleBlock, HarbourConsoleBlock, StationConsoleBlock, StationMachineBlockEntity

### Community 38 - ".smooth"
Cohesion: 0.06
Nodes (20): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+12 more)

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.07
Nodes (14): DustParticles, Cloud, Grain, Spoke, LavaParticles, Blob, Fountain, Gas (+6 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "LowGravity"
Cohesion: 0.09
Nodes (6): Leap, LowGravity, TitanAir, LeapTest, LowGravityTest, TitanAirTest

### Community 43 - "FabricPlatform.java"
Cohesion: 0.05
Nodes (3): FabricPlatform, TankSlots, NeoPlatform

### Community 45 - "CatcherLayout"
Cohesion: 0.13
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 47 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.05
Nodes (4): IoMob, CinderHoop, NeedleWalker, Part

### Community 48 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.02
Nodes (18): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, AuroraWraith, IceSwarmer (+10 more)

### Community 49 - "SaturnAir"
Cohesion: 0.12
Nodes (3): SATURN, SaturnAir, SaturnAirTest

### Community 50 - "VenusTerrain"
Cohesion: 0.11
Nodes (5): Craters, VenusTerrain, Spot, CratersTest, VenusTerrainTest

### Community 51 - "org.joml.Vector3d"
Cohesion: 0.09
Nodes (5): SystemRenderer, Body, SkyRendererMixin, RingMap, RingMapTest

### Community 52 - "org.joml.Quaterniondc"
Cohesion: 0.20
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 53 - "FluidSpec"
Cohesion: 0.15
Nodes (3): Flowing, CrudeOilBlock, FluidSpec

### Community 54 - "SpaceRS.java"
Cohesion: 0.06
Nodes (18): Air, SurveyPayload, MachinePayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload (+10 more)

### Community 55 - "SpaceRSJei"
Cohesion: 0.15
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.09
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "VenusVolcanoes"
Cohesion: 0.14
Nodes (4): IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 58 - "Pose"
Cohesion: 0.06
Nodes (11): JupiterHazards, Pose, Reentry, RingHazards, Rivets, Seat, Ship, Ride (+3 more)

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "Kind"
Cohesion: 0.09
Nodes (12): JupiterBuild, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+4 more)

### Community 62 - "net.minecraft.world.level.Level"
Cohesion: 0.07
Nodes (6): Stores, Holder, PortBlock, SawConsoleBlock, SonarBlock, TopplerAltarBlock

### Community 63 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.16
Nodes (3): Shred, Swirl, move()

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 65 - "WinchCage"
Cohesion: 0.09
Nodes (3): WinchCageRenderer, DivingBell, WinchCage

### Community 67 - "SparkTrain"
Cohesion: 0.05
Nodes (4): Part, Parted, SparkTrain, Multipart

### Community 69 - "net.minecraft.resources.Identifier"
Cohesion: 0.05
Nodes (8): ElectrolyzerScreen, ModernGui, BlueprintItem, ElectrolyzerMenu, Slot, NavComputerBlockEntity, NavMenu, ContainerData

### Community 71 - "list"
Cohesion: 0.05
Nodes (11): MachineScreen, SurveyScreen, Net, GasGiant, Mars, Saturn, SaturnRings, Spokes (+3 more)

### Community 72 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.09
Nodes (6): ItemEntityMixin, LivingEntityMixin, AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.14
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 77 - "Lurker"
Cohesion: 0.03
Nodes (13): FrostTick, DrinkGoal, NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, net.minecraft.world.entity.ai.goal.MeleeAttackGoal, Jelly, Lurker, LookAtPlayerGoal (+5 more)

### Community 78 - "SuitPanel.java"
Cohesion: 0.14
Nodes (3): SuitPanel, AvatarRenderStateModifier, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (6): DriftRockRenderer, State, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRSNeoForge.java"
Cohesion: 0.04
Nodes (3): SpaceRSFabric, MercuryMob, FuelTankBlockEntity

### Community 86 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.03
Nodes (48): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+40 more)

### Community 87 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.09
Nodes (3): SpaceRSFluid, Source, EngineBlock

### Community 89 - "TankMenu"
Cohesion: 0.12
Nodes (5): Hooks.Payloads, TankMenu, Open, Slot, Payloads

### Community 90 - "org.jspecify.annotations.Nullable"
Cohesion: 0.05
Nodes (6): OxygenGeneratorBlockEntity, BatteryBlockEntity, SolarPanelBlock, BlockEntity, FuelTankBlock, GantryBlock

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "DustStormFx"
Cohesion: 0.14
Nodes (4): DustStormFx, Devil, Howl, Wind

### Community 98 - "Piece"
Cohesion: 0.18
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 100 - "Shard.java"
Cohesion: 0.09
Nodes (3): AshClump, Ember, Shard

### Community 101 - "com.mojang.serialization.MapCodec"
Cohesion: 0.03
Nodes (30): OilField, Piece, BatteryBlock, AcidGeyserFeature, CallistoBase, CleopatraFeature, CloudStation, Europa (+22 more)

### Community 102 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.04
Nodes (6): Frame, EchoHunter, Swimmer, LookControl, CrustRaft, EmberStar

### Community 105 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 108 - "GanymedeTerrain"
Cohesion: 0.08
Nodes (15): GanymedeMob, GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF (+7 more)

### Community 110 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.07
Nodes (5): GasScoop, Seat, ShipSync, ShipyardData, Control

### Community 111 - "RingTerrain"
Cohesion: 0.12
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 112 - "ShipHud"
Cohesion: 0.17
Nodes (3): Entry, ShipHud, JumpCost

### Community 113 - "ShipyardData"
Cohesion: 0.08
Nodes (8): RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 117 - "SphereMap"
Cohesion: 0.14
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 120 - "Post"
Cohesion: 0.13
Nodes (6): DirectionFinderBlock, Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 121 - "CelestialBody"
Cohesion: 0.09
Nodes (5): Heat, EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 122 - "Toppler"
Cohesion: 0.05
Nodes (8): FabricFluids, Heavy, Heavy, Heavy, Toppler, Hooks, Breath, CrudeOil

### Community 125 - ".fbm"
Cohesion: 0.11
Nodes (10): TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND, SOIL (+2 more)

### Community 126 - "ClientShips.java"
Cohesion: 0.14
Nodes (4): ClientShips, ClientLevelMixin, MinecraftMixin, SoundEngineMixin

### Community 127 - "SuitSlot"
Cohesion: 0.10
Nodes (5): OxygenTankItem, GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin

### Community 133 - "Floater"
Cohesion: 0.03
Nodes (12): EuropaMob, JupiterMob, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, GasLeech, Hull (+4 more)

### Community 134 - "CraterLeaper"
Cohesion: 0.05
Nodes (6): KnobLurker, Folded, GoHome, MirrorBeetle, Aim, Flee

### Community 137 - ".get"
Cohesion: 0.06
Nodes (5): VentGoal, StoreTests, RuleEvaluator, RuleEvaluator, RuleEvaluator

### Community 138 - "Kind"
Cohesion: 0.06
Nodes (21): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID (+13 more)

### Community 139 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.04
Nodes (20): ServerLevelMixin, BaseFireBlockMixin, BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, InventoryMenuMixin, IrisMixin (+12 more)

### Community 147 - ".SpaceRSNeoForge"
Cohesion: 0.10
Nodes (4): Content.Spawns, MothTests, SpaceRSNeoForge, SpaceRSNeoForgeClient

### Community 148 - "RigBlockEntity"
Cohesion: 0.06
Nodes (3): RefineryBlockEntity, RigBlockEntity, ElectrolyzerBlockEntity

### Community 151 - "FluidStore"
Cohesion: 0.03
Nodes (15): FabricStores, Cable, Energy, Move, Ports, Tank, NeoStores, Cable (+7 more)

### Community 156 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 158 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 161 - ".jump"
Cohesion: 0.15
Nodes (3): Approach, Autopilot, Jump

### Community 162 - "GantryRenderer.java"
Cohesion: 0.09
Nodes (6): ElectrolyzerRenderer, GantryRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 163 - "Platform"
Cohesion: 0.21
Nodes (3): FabricTests, Platform, Holder

### Community 176 - "OrganistArm"
Cohesion: 0.36
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 179 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 180 - "Tank"
Cohesion: 0.09
Nodes (3): JetpackTank, RefineryItems, Droplets

### Community 185 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 204 - "Content"
Cohesion: 0.03
Nodes (19): Content, OxygenCandleItem, OxygenGeneratorBlock, SpaceSuitItem, CallistoMob, JumpDriveBlock, RefineryBurnerBlock, AcidVentBlock (+11 more)

### Community 223 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 230 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 243 - "net.minecraft.world.phys.AABB"
Cohesion: 0.07
Nodes (10): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, OrganistRenderer, SlingerRenderer (+2 more)

## Knowledge Gaps
- **716 isolated node(s):** `REST`, `LIFT`, `STRIKE`, `LIE`, `OFF` (+711 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1608 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **146 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `net.minecraft.world.phys.Vec3`, `net.minecraft.core.Direction`, `Core`, `.attributes`, `net.minecraft.world.entity.Entity`, `MirrorImage`, `TippingSlab`, `net.minecraft.server.level.ServerPlayer`, `list`, `net.minecraft.core.BlockPos`, `Reg`, `GantryBlockEntity`, `Organist`, `Moth`, `net.minecraft.world.level.storage.ValueOutput`, `StationMachineBlockEntity`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `FabricPlatform.java`, `VentKraken`, `MagicIsland`, `net.minecraft.world.entity.LivingEntity`, `net.minecraft.sounds.SoundEvent`, `FluidSpec`, `SpaceRS.java`, `SpaceRSJei`, `.terrainSalts`, `net.minecraft.world.level.Level`, `WinchCage`, `Rivetling`, `SparkTrain`, `net.minecraft.resources.Identifier`, `list`, `ServerGamePacketListenerImplMixin.java`, `Hopper`, `Lurker`, `SuitPanel.java`, `ShipRenderer.java`, `SpaceRSNeoForge.java`, `RiftSpanner`, `SpaceRSClient.java`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.world.level.material.Fluid`, `TankMenu`, `org.jspecify.annotations.Nullable`, `Floater`, `DuneSkiff`, `Weightless`, `Shard.java`, `com.mojang.serialization.MapCodec`, `net.minecraft.world.phys.Vec3`, `Eater`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.network.syncher.EntityDataAccessor`, `CanyonPiper`, `RefineryItems`, `Post`, `Toppler`, `GeothermalBlockEntity`, `SuitSlot`, `Floater`, `CraterLeaper`, `GeneratorBlockEntity.java`, `.get`, `.SpaceRSNeoForge`, `RigBlockEntity`, `Roller`, `FluidStore`, `GantryRenderer.java`, `Platform`, `OrganPipeBlock`, `PlumeColony`, `CraterLeaper`, `Weaver`, `Hoist`, `Tank`, `Burrower`, `Spawns`, `DustWebBlock.java`, `PumpjackBlockEntity`, `net.minecraft.world.phys.AABB`, `DriftRock`?**
  _High betweenness centrality (0.145) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `REST`, `LIFT`, `STRIKE` to the rest of the system?**
  _716 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `ServerTests.java`, `CatcherLayout`, `Plan`, `.terrainSalts`, `Kind`, `SkeletonLayout`, `RefineryLayout`, `DiverLayout`, `UranusBuildsTest`, `.hash`, `.block`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.058001397624039136 - nodes in this community are weakly interconnected._
- **Why does `ListeningPostLayout` connect `ListeningPostLayout` to `Kind`, `Plan`, `Piece`, `ListeningPostLayoutTest`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._