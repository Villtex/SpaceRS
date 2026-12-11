# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 182 files · ~111,704 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2863 nodes · 9393 edges · 97 communities (37 shown, 60 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 317 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `8f089000`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.world.level.block.Block
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- PhobosTerrain
- net.minecraft.world.entity.EntityType
- LivelyRenderer.java
- net.minecraft.world.level.WorldGenLevel
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- com.mojang.serialization.MapCodec
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.entity.LivingEntity
- Ship
- TankSlots.java
- SpaceRS.java
- MothTests.java
- Nav
- Override
- .get
- SpaceSuitItem.java
- Content.java
- Pose
- Kind
- VenusTerrain
- .postProcess
- VenusVolcanoes.java
- CableBlock.java
- org.joml.Vector3d
- RigidBody
- NavScreen
- NavMenu.java
- MarsTerrain
- Shipyard.java
- net.minecraft.world.phys.Vec3
- Art
- Override
- GantryRenderer.java
- Colossus
- .SpaceRSClient
- DustStormFx
- OxygenGeneratorBlockEntity
- Kind
- GeneratorBlockEntity
- RigBlockEntity.java
- ShipHud
- IrisMixin.java
- CrudeOilBlock.java
- net.minecraft.world.level.levelgen.structure.BoundingBox
- com.geckolib.animatable.instance.AnimatableInstanceCache
- IceStationLayout
- org.joml.Vector3d
- TankMenu
- HeatShieldBlock
- .axis
- MarsCaves
- TankScreen
- VenusVolcanoes
- org.spongepowered.asm.mixin.injection.Inject
- SolarPanelBlock
- .height
- net.minecraft.world.level.Level
- BatteryBlockEntity
- GantryScreen
- LowGravity
- IceStation.java
- RigBlockEntity
- org.junit.jupiter.api.Test
- .height
- SurveyScreen.java
- net.minecraft.world.level.material.Fluid
- GantryHologram
- Override
- ShipRenderer
- MarsTerrainTest
- JumpCost
- Temperature
- net.minecraft.world.level.block.state.BlockState
- .use
- .toSphere
- MercuryTerrain
- net.minecraft.world.phys.shapes.VoxelShape
- EngineSound
- Seat
- SkyRendererMixin.java
- .SpaceRS

## God Nodes (most connected - your core abstractions)
1. `Content` - 174 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 52 edges
5. `Colossus` - 47 edges
6. `Core` - 46 edges
7. `Kind` - 43 edges
8. `Shipyard` - 39 edges
9. `Pose` - 38 edges
10. `MarsTerrain` - 36 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (97 total, 60 thin omitted)

### Community 1 - "net.minecraft.world.level.block.Block"
Cohesion: 0.08
Nodes (7): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, GantryBlock, JumpDriveBlock, NavComputerBlockEntity, SeleniteBlock

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.08
Nodes (7): Autopilot, ShipPhysics, Body, Engine, ShipSync, ShipyardData, Space

### Community 4 - "DustParticles.java"
Cohesion: 0.12
Nodes (4): DustParticles, Cloud, Grain, Swirl

### Community 5 - "PhobosTerrain"
Cohesion: 0.16
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 11 - "net.minecraft.world.level.WorldGenLevel"
Cohesion: 0.10
Nodes (5): Piece, AcidGeyserFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.06
Nodes (25): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+17 more)

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.12
Nodes (3): AshClump, Ember, Shard

### Community 20 - "SpaceRS.java"
Cohesion: 0.07
Nodes (11): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, ShipsPayload (+3 more)

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.09
Nodes (4): OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "Pose"
Cohesion: 0.13
Nodes (3): Pose, Move, PoseTest

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 33 - "CableBlock.java"
Cohesion: 0.11
Nodes (4): CableBlock, Net, Multiblock, SealBlock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.20
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 39 - "Shipyard.java"
Cohesion: 0.06
Nodes (12): BlockItemMixin, ChunkMapMixin, ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerListMixin, PlayerMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin (+4 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 47 - ".SpaceRSClient"
Cohesion: 0.22
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 48 - "DustStormFx"
Cohesion: 0.14
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 52 - "RigBlockEntity.java"
Cohesion: 0.06
Nodes (5): ElectrolyzerBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 58 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.16
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 60 - "org.joml.Vector3d"
Cohesion: 0.18
Nodes (4): SystemRenderer, Body, Approach, CelestialBody

### Community 61 - "TankMenu"
Cohesion: 0.24
Nodes (3): TankMenu, Open, Slot

### Community 67 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.06
Nodes (8): ClientShips, Entry, ClientChunkCacheMixin, ClientLevelMixin, EnvironmentAttributeSystemMixin, MinecraftMixin, MultiPlayerGameModeMixin, ParticleMixin

### Community 70 - "net.minecraft.world.level.Level"
Cohesion: 0.10
Nodes (4): GeneratorBlock, PortBlock, FuelTankBlock, MagmaAltarBlock

### Community 74 - "IceStation.java"
Cohesion: 0.08
Nodes (4): OilField, FreighterWreck, IceStation, LavaTube

### Community 75 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 76 - "org.junit.jupiter.api.Test"
Cohesion: 0.13
Nodes (5): ApproachTest, CratersTest, FreighterWreckLayoutTest, LavaTubeLayoutTest, MarsCavesTest

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer"
Cohesion: 0.38
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 87 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.06
Nodes (4): RigBlock, CasingBlock, CoreSummonerBlock, DustWebBlock

### Community 90 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 92 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.09
Nodes (6): OilSlickBlock, CockpitBlock, GantryRailBlock, NavComputerBlock, BustBlock, CoreTrophyBlock

## Knowledge Gaps
- **75 isolated node(s):** `VENUS_HEIGHT`, `VENUS_REGION`, `ICE`, `ORE`, `SPAWNER` (+70 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 409 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **60 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.Block`, `GantryBlockEntity`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `LivelyRenderer.java`, `net.minecraft.world.level.WorldGenLevel`, `net.minecraft.sounds.SoundEvent`, `com.mojang.serialization.MapCodec`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `MothTests.java`, `Override`, `SpaceSuitItem.java`, `VenusVolcanoes.java`, `NavMenu.java`, `Shipyard.java`, `Override`, `GantryRenderer.java`, `ShipPhysics.java`, `GeneratorBlockEntity`, `RigBlockEntity.java`, `SpaceRSClient.java`, `CrudeOilBlock.java`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `TankMenu`, `HeatShieldBlock`, `net.minecraft.world.level.Level`, `IceStation.java`, `net.minecraft.world.level.material.Fluid`, `Override`, `.register`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.phys.shapes.VoxelShape`, `ShipHud.java`, `.SpaceRS`?**
  _High betweenness centrality (0.117) - this node is a cross-community bridge._
- **What connects `VENUS_HEIGHT`, `VENUS_REGION`, `ICE` to the rest of the system?**
  _75 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.Block` be split into smaller, more focused modules?**
  _Cohesion score 0.07783783783783783 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `org.junit.jupiter.api.Test`, `ShipPhysics.java`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10460992907801418 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `IceStation.java`, `IceStationLayout`, `assertequals`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.07668231611893583 - nodes in this community are weakly interconnected._