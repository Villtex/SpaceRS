# Graph Report - SpaceRS  (2026-12-07)

## Corpus Check
- 149 files · ~82,278 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2226 nodes · 7295 edges · 85 communities (28 shown, 57 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 216 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `a80ebde4`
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
- LavaTubeLayout
- CraterDensity.java
- Core
- SpaceSuitItem.java
- SpaceRS.java
- SpaceRSClient.java
- Seat.java
- OxygenGeneratorBlockEntity
- net.minecraft.world.level.Level
- net.minecraft.world.level.storage.ValueOutput
- Override
- .register
- net.minecraft.world.entity.EntityType
- ShieldFx.java
- Ship
- RigidBody
- BatteryBlock
- Nav
- net.minecraft.world.level.block.Block
- net.minecraft.core.Direction
- org.joml.Vector3d
- net.minecraft.client.multiplayer.ClientLevel
- DustParticles.java
- net.minecraft.util.RandomSource
- MarsTerrain
- assertequals
- Entity
- .postProcess
- ShipRenderer.java
- Ship
- Colossus
- RigBlock.java
- ClientShips.java
- .SpaceRSClient
- MagmaChamberFeature.java
- net.minecraft.world.level.levelgen.structure.BoundingBox
- Kind
- ShipPhysics.java
- .tick
- ClientChunkCacheMixin.java
- PlayerListMixin.java
- org.junit.jupiter.api.Test
- org.joml.Vector3d
- .axis
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- Temperature
- DustWebBlock.java
- MultiPlayerGameModeMixin.java
- net.minecraft.server.level.ServerPlayer
- SystemRenderer
- JumpCost
- PoseTest
- net.minecraft.world.entity.Entity
- GantryPreviewPayload
- Shipyard.java
- ShipHud.java
- GeneratorBlockEntity
- OxygenTankItem.java
- LowGravity.java
- RigBlockEntity
- org.spongepowered.asm.mixin.Mixin
- LavaTubeLayoutTest.java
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
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (85 total, 57 thin omitted)

### Community 0 - "NavScreen"
Cohesion: 0.05
Nodes (6): NavScreen, ShipHud, Heat, NavComputerBlockEntity, NavMenu, ContainerData

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (4): RigBlock, SolarPanelBlock, BlockEntity, MagmaAltarBlock

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.18
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "DustStormFx"
Cohesion: 0.10
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 12 - "Override"
Cohesion: 0.07
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.09
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.10
Nodes (10): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+2 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 20 - "Seat.java"
Cohesion: 0.22
Nodes (8): SurveyPayload, AssistPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload, SpaceRS

### Community 22 - "net.minecraft.world.level.Level"
Cohesion: 0.14
Nodes (3): OxygenCandleItem, PortBlock, FuelTankBlock

### Community 23 - "net.minecraft.world.level.storage.ValueOutput"
Cohesion: 0.06
Nodes (4): ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, JumpDriveBlockEntity

### Community 24 - "Override"
Cohesion: 0.05
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (7): OxygenGeneratorBlock, GeneratorBlock, ElectrolyzerBlock, GantryBlock, HeatShieldBlock, JumpDriveBlock, SeleniteBlock

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.11
Nodes (4): CableBlock, Net, Multiblock, SealBlock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 36 - "DustParticles.java"
Cohesion: 0.14
Nodes (4): DustParticles, Cloud, Grain, Swirl

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsTerrainTest

### Community 42 - "ShipRenderer.java"
Cohesion: 0.12
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 45 - "RigBlock.java"
Cohesion: 0.07
Nodes (7): OilSlickBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 46 - "ClientShips.java"
Cohesion: 0.15
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.14
Nodes (4): GantryRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 57 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (7): Approach, Autopilot, CelestialBody, Space, SphereMap, OrbitTest, SphereMapTest

### Community 67 - "net.minecraft.world.entity.Entity"
Cohesion: 0.13
Nodes (3): BlockItemMixin, EntityMixin, ServerGamePacketListenerImplMixin

### Community 68 - "GantryPreviewPayload"
Cohesion: 0.20
Nodes (3): GantryScreen, Cube, GantryPreviewPayload

### Community 69 - "Shipyard.java"
Cohesion: 0.15
Nodes (4): PlayerMixin, ServerLevelMixin, ServerPlayerGameModeMixin, Shipyard

### Community 75 - "RigBlockEntity"
Cohesion: 0.05
Nodes (8): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, EngineBlock, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 76 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.13
Nodes (5): ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, SoundEngineMixin, WorldBorderMixin

## Knowledge Gaps
- **18 isolated node(s):** `INSTANCE`, `CAVES`, `HEIGHT`, `NEAR_TUBE`, `REGION` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 314 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **57 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `NavScreen`, `GantryBlockEntity`, `SpaceRS.java`, `LavaTube.java`, `Override`, `CraterDensity.java`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `net.minecraft.world.level.Level`, `net.minecraft.world.level.storage.ValueOutput`, `Override`, `net.minecraft.world.entity.EntityType`, `ShieldFx.java`, `net.minecraft.world.level.block.Block`, `DustParticles.java`, `net.minecraft.util.RandomSource`, `Entity`, `RigBlock.java`, `MagmaChamberFeature.java`, `ShipPhysics.java`, `ShipHud.java`, `RigBlockEntity`?**
  _High betweenness centrality (0.105) - this node is a cross-community bridge._
- **What connects `INSTANCE`, `CAVES`, `HEIGHT` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `NavScreen` be split into smaller, more focused modules?**
  _Cohesion score 0.05096774193548387 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `net.minecraft.world.entity.Entity`, `net.minecraft.server.level.ServerLevel`, `Shipyard.java`, `Seat`, `ShipRenderer.java`, `ClientShips.java`, `ShipPhysics.java`, `Seat.java`, `org.joml.Vector3d`, `Ship`, `.register`, `net.minecraft.server.level.ServerPlayer`?**
  _High betweenness centrality (0.056) - this node is a cross-community bridge._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.07474747474747474 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `LavaTubeLayoutTest.java`, `.postProcess`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.08583959899749373 - nodes in this community are weakly interconnected._