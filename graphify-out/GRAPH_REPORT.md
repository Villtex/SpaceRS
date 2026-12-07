# Graph Report - SpaceRS  (2026-12-07)

## Corpus Check
- 149 files · ~81,681 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2225 nodes · 7290 edges · 86 communities (34 shown, 52 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 215 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `bd78ba6d`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.core.BlockPos
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustStormFx
- Seat
- Content.java
- LavaTube.java
- Override
- Writer
- CraterDensity.java
- Core
- SpaceSuitItem.java
- MarsMob.java
- SpaceRS.java
- Seat.java
- LivelyRenderer.java
- net.minecraft.world.level.Level
- net.minecraft.world.level.storage.ValueOutput
- Override
- .register
- net.minecraft.world.entity.EntityType
- ShieldFx.java
- Ship
- HeatShieldBlock
- GeneratorBlock
- Nav
- net.minecraft.world.level.block.Block
- net.minecraft.core.Direction
- org.joml.Vector3d
- GantryRenderer.java
- EnvironmentAttributeSystemMixin.java
- LavaTubeLayout
- MarsTerrain
- assertequals
- FuelTankBlockEntity
- ShipRenderer.java
- Colossus
- RigBlock.java
- ClientShips.java
- .SpaceRSClient
- SolarPanelBlock
- net.minecraft.world.level.levelgen.structure.BoundingBox
- Kind
- GeneratorBlockEntity.java
- ShipPhysics.java
- EngineBlock.java
- ClientChunkCacheMixin.java
- PlayerListMixin.java
- org.junit.jupiter.api.Test
- org.joml.Vector3d
- .axis
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- Temperature
- .tick
- org.spongepowered.asm.mixin.injection.Inject
- Ship
- SystemRenderer
- Worm
- .toWorld
- net.minecraft.world.entity.Entity
- GantryPreviewPayload
- Shipyard.java
- ShipHud.java
- SurveyScreen.java
- OxygenTankItem.java
- LowGravity.java
- net.minecraft.world.level.block.state.properties.BooleanProperty
- RigBlockEntity
- org.spongepowered.asm.mixin.Mixin
- HeatShieldBlockEntity
- GantryBlock
- LavaTubeLayoutTest.java
- NavComputerBlock
- CrudeOilBlock.java
- MarsCavesTest.java
- GantryStartPayload

## God Nodes (most connected - your core abstractions)
1. `Content` - 141 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 55 edges
5. `Colossus` - 47 edges
6. `Core` - 46 edges
7. `Shipyard` - 39 edges
8. `Pose` - 38 edges
9. `MarsTerrain` - 36 edges
10. `RigBlockEntity` - 31 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `GantryRenderer` --references--> `GantryBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/client/GantryRenderer.java → src/main/java/de/spacers/ship/GantryBlockEntity.java
- `Content` --references--> `GantryBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/ship/GantryBlockEntity.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (86 total, 52 thin omitted)

### Community 0 - "NavScreen"
Cohesion: 0.06
Nodes (5): NavScreen, ShipHud, Air, Heat, NavComputerBlockEntity

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (4): RigBlock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.10
Nodes (5): RigidBody, ShipPhysics, Body, Engine, RigidBodyTest

### Community 4 - "DustStormFx"
Cohesion: 0.07
Nodes (10): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+2 more)

### Community 11 - "LavaTube.java"
Cohesion: 0.08
Nodes (3): OilField, LavaTube, Piece

### Community 12 - "Override"
Cohesion: 0.08
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "Writer"
Cohesion: 0.20
Nodes (4): Writer, Fill, Room, Tube

### Community 14 - "CraterDensity.java"
Cohesion: 0.07
Nodes (12): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+4 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 20 - "Seat.java"
Cohesion: 0.13
Nodes (7): SurveyPayload, AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload, SpaceRS

### Community 23 - "net.minecraft.world.level.storage.ValueOutput"
Cohesion: 0.06
Nodes (5): OxygenGeneratorBlockEntity, BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, JumpDriveBlockEntity

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Drifter, Newt, Weaver

### Community 26 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.11
Nodes (3): OxygenCandleItem, Ember, Shard

### Community 28 - "Ship"
Cohesion: 0.21
Nodes (3): Pose, Ship, Move

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.11
Nodes (3): BatteryBlock, ElectrolyzerBlock, JumpDriveBlock

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.11
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.27
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "LavaTubeLayout"
Cohesion: 0.16
Nodes (7): LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsTerrainTest

### Community 42 - "ShipRenderer.java"
Cohesion: 0.13
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 45 - "RigBlock.java"
Cohesion: 0.08
Nodes (8): OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, Emitter, BustBlock, CoreTrophyBlock, SealBlock

### Community 46 - "ClientShips.java"
Cohesion: 0.11
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.21
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 56 - "org.junit.jupiter.api.Test"
Cohesion: 0.21
Nodes (3): ApproachTest, CratersTest, MagmaChamberTest

### Community 57 - "org.joml.Vector3d"
Cohesion: 0.11
Nodes (4): Approach, Autopilot, CelestialBody, JumpCost

### Community 61 - ".tick"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 62 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.17
Nodes (4): ChunkMapMixin, MultiPlayerGameModeMixin, PlayerMixin, ServerPlayerGameModeMixin

### Community 63 - "Ship"
Cohesion: 0.16
Nodes (3): ShipSync, ShipyardData, Space

### Community 68 - "GantryPreviewPayload"
Cohesion: 0.24
Nodes (3): GantryScreen, Cube, GantryPreviewPayload

### Community 69 - "Shipyard.java"
Cohesion: 0.14
Nodes (3): BlockItemMixin, ServerLevelMixin, Shipyard

### Community 71 - "SurveyScreen.java"
Cohesion: 0.11
Nodes (3): GeneratorBlockEntity, NavMenu, ContainerData

### Community 75 - "RigBlockEntity"
Cohesion: 0.08
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 76 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.20
Nodes (4): ContainerOpenersCounterMixin, LevelExtractorMixin, SoundEngineMixin, WorldBorderMixin

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 315 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **52 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `LavaTube.java`, `Override`, `CraterDensity.java`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `net.minecraft.world.level.Level`, `net.minecraft.world.level.storage.ValueOutput`, `Override`, `net.minecraft.world.entity.EntityType`, `net.minecraft.world.level.block.Block`, `RigBlock.java`, `ShipPhysics.java`, `Worm`, `ShipHud.java`, `SurveyScreen.java`, `HeatShieldBlockEntity`, `GantryBlock`, `CrudeOilBlock.java`?**
  _High betweenness centrality (0.103) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `NavScreen` be split into smaller, more focused modules?**
  _Cohesion score 0.06242285311232587 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.core.BlockPos`, `net.minecraft.world.entity.Entity`, `net.minecraft.server.level.ServerLevel`, `Shipyard.java`, `Seat`, `ShipRenderer.java`, `net.minecraft.server.level.ServerLevel`, `ClientShips.java`, `GeneratorBlockEntity.java`, `Seat.java`, `.register`, `org.joml.Vector3d`, `org.spongepowered.asm.mixin.injection.Inject`, `Ship`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.0578386605783866 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `list`, `LavaTube.java`, `Writer`, `LavaTubeLayoutTest.java`, `net.minecraft.world.level.levelgen.structure.BoundingBox`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.11212121212121212 - nodes in this community are weakly interconnected._