# Graph Report - SpaceRS  (2026-12-07)

## Corpus Check
- 145 files · ~79,018 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2179 nodes · 7125 edges · 82 communities (26 shown, 56 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 212 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `3ca3f04d`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.world.level.block.state.BlockState
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- Seat
- ShipPhysics.java
- LavaTube.java
- Override
- LavaTubeLayout
- CraterDensity.java
- Core
- SpaceSuitItem.java
- SpaceRS.java
- SpaceRS.java
- LivelyRenderer.java
- net.minecraft.core.BlockPos
- net.minecraft.world.level.storage.ValueOutput
- Override
- ShipCommands.java
- net.minecraft.world.entity.EntityType
- mth
- Pose
- Content
- GeneratorBlock
- Nav
- net.minecraft.world.level.block.Block
- net.minecraft.core.Direction
- org.joml.Vector3d
- GantryRenderer.java
- net.minecraft.world.phys.Vec3
- MarsTerrain
- org.junit.jupiter.api.Test
- .of
- FuelTankBlockEntity
- ShipRenderer.java
- OxygenGeneratorBlockEntity
- Colossus
- RigBlock.java
- ClientShips.java
- .SpaceRSClient
- SolarPanelBlock
- net.minecraft.nbt.CompoundTag
- Kind
- GeneratorBlockEntity.java
- .step
- net.minecraft.world.level.material.Fluid
- org.spongepowered.asm.mixin.injection.Inject
- ApproachTest
- org.joml.Vector3d
- .axis
- PumpjackBlockEntity
- Temperature
- .tick
- Ship
- GeneratorBlockEntity
- BlockItemMixin.java
- .height
- net.minecraft.resources.Identifier
- Shipyard.java
- ShipHud.java
- SurveyScreen.java
- OxygenTankItem.java
- Override
- RefineryBlockEntity
- CrudeOilBlock.java
- .register
- MarsCaves

## God Nodes (most connected - your core abstractions)
1. `Content` - 144 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 47 edges
5. `Colossus` - 47 edges
6. `Core` - 46 edges
7. `Shipyard` - 39 edges
8. `Pose` - 38 edges
9. `MarsTerrain` - 36 edges
10. `RigBlockEntity` - 31 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Mite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Wisp`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (82 total, 56 thin omitted)

### Community 1 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.08
Nodes (5): RigBlock, RigBlockEntity, CasingBlock, GantryBlock, CoreSummonerBlock

### Community 4 - "DustParticles.java"
Cohesion: 0.06
Nodes (9): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+1 more)

### Community 11 - "LavaTube.java"
Cohesion: 0.05
Nodes (7): OilField, Piece, LavaTube, Piece, MagmaChamberFeature, NearTubeFilter, PolarFilter

### Community 12 - "Override"
Cohesion: 0.06
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.10
Nodes (10): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+2 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 20 - "SpaceRS.java"
Cohesion: 0.05
Nodes (11): Air, SurveyPayload, AssistPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload (+3 more)

### Community 22 - "net.minecraft.core.BlockPos"
Cohesion: 0.08
Nodes (5): Multiblock, PortBlock, FuelTankBlock, DustWebBlock, MagmaAltarBlock

### Community 23 - "net.minecraft.world.level.storage.ValueOutput"
Cohesion: 0.06
Nodes (5): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, JumpDriveBlockEntity

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 26 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.09
Nodes (3): OxygenCandleItem, Ember, Shard

### Community 28 - "Pose"
Cohesion: 0.10
Nodes (3): Pose, Ship, Move

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.08
Nodes (6): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, HeatShieldBlock, JumpDriveBlock, SeleniteBlock

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.12
Nodes (3): CableBlock, Net, SealBlock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 39 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (8): JumpTest, OrbitTest, PoseTest, SphereMapTest, TemperatureTest, CratersTest, LavaTubeLayoutTest, WindTest

### Community 42 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 45 - "RigBlock.java"
Cohesion: 0.07
Nodes (8): OilSlickBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock, Entity

### Community 46 - "ClientShips.java"
Cohesion: 0.16
Nodes (3): ClientShips, Entry, MultiPlayerGameModeMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.18
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 54 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.10
Nodes (4): ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, ServerGamePacketListenerImplMixin

### Community 57 - "org.joml.Vector3d"
Cohesion: 0.12
Nodes (6): SystemRenderer, Body, Approach, Autopilot, CelestialBody, Engine

### Community 69 - "Shipyard.java"
Cohesion: 0.11
Nodes (8): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerListMixin, PlayerMixin, ServerLevelMixin, ServerPlayerGameModeMixin, WorldBorderMixin, Shipyard

### Community 82 - ".register"
Cohesion: 0.20
Nodes (3): ClientLevelMixin, MinecraftMixin, ParticleMixin

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 307 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **56 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `net.minecraft.world.level.block.state.BlockState`, `GantryBlockEntity`, `DustParticles.java`, `ShipPhysics.java`, `Content.java`, `LavaTube.java`, `Override`, `CraterDensity.java`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `GantryBlockEntity`, `SpaceRS.java`, `net.minecraft.core.BlockPos`, `net.minecraft.world.level.storage.ValueOutput`, `Override`, `net.minecraft.world.entity.EntityType`, `net.minecraft.world.level.block.Block`, `GantryRenderer.java`, `RigBlock.java`, `net.minecraft.world.level.material.Fluid`, `GeneratorBlockEntity.java`, `ShipHud.java`, `SurveyScreen.java`, `OxygenTankItem.java`, `CrudeOilBlock.java`, `.suit`, `net.neoforged.neoforge.registries.DeferredHolder`, `.caveSpawn`?**
  _High betweenness centrality (0.109) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.state.BlockState` be split into smaller, more focused modules?**
  _Cohesion score 0.08383838383838384 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Pose` to `BlockItemMixin.java`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.world.phys.Vec3`, `Shipyard.java`, `ShipPhysics.java`, `Seat`, `ShipRenderer.java`, `ClientShips.java`, `GeneratorBlockEntity.java`, `SpaceRS.java`, `org.spongepowered.asm.mixin.injection.Inject`, `CelestialBody.java`, `net.minecraft.core.BlockPos`, `org.joml.Vector3d`, `ShipCommands.java`, `Ship`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.12802275960170698 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `LavaTube.java`, `ShipPhysics.java`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.1492063492063492 - nodes in this community are weakly interconnected._