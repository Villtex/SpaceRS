# Graph Report - SpaceRS  (2026-12-07)

## Corpus Check
- 141 files · ~76,145 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2068 nodes · 6779 edges · 77 communities (31 shown, 46 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 199 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `274904c9`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.world.level.block.state.BlockState
- .toWorld
- net.minecraft.core.Direction
- DustParticles.java
- Seat
- Content.java
- LavaTube.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- com.mojang.serialization.MapCodec
- Core
- SpaceSuitItem.java
- ShipHud.java
- identifier
- LivelyRenderer.java
- net.minecraft.core.BlockPos
- net.minecraft.world.level.block.entity.BlockEntity
- Override
- .register
- org.spongepowered.asm.mixin.Mixin
- Ship
- .x
- net.minecraft.core.BlockPos
- Nav
- net.minecraft.world.level.block.Block
- CableBlock.java
- ShieldFx
- LowGravity.java
- net.minecraft.world.entity.Entity
- DustStormFx
- MarsTerrain
- Shard
- FuelTankBlockEntity
- ShipRenderer.java
- CoreTrophyBlock.java
- Colossus
- net.minecraft.world.phys.shapes.VoxelShape
- ClientShips
- .SpaceRSClient
- LavaTubeLayoutTest
- SeismicBlockEntity.java
- Kind
- Reentry.java
- RigidBody
- ShipPhysics.java
- ClientShips.java
- SpaceRS.java
- org.junit.jupiter.api.Test
- org.joml.Vector3d
- .axis
- Temperature
- ElectrolyzerBlockEntity
- IrisMixin.java
- ShipyardData
- org.spongepowered.asm.mixin.injection.Inject
- PlayerListMixin.java
- ChunkMapMixin.java
- Air.java
- Shipyard.java
- JumpCost
- GeneratorBlockEntity
- org.joml.Vector3d
- RigBlockEntity
- ClientLevelMixin.java
- MarsCavesTest.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 139 edges
2. `Ship` - 68 edges
3. `NavScreen` - 64 edges
4. `Colossus` - 49 edges
5. `Core` - 48 edges
6. `Pose` - 38 edges
7. `Shipyard` - 36 edges
8. `MarsTerrain` - 36 edges
9. `RigBlockEntity` - 33 edges
10. `LavaTubeLayout` - 29 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java
- `SeismicBlockEntity` --inherits--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/SeismicBlockEntity.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (77 total, 46 thin omitted)

### Community 1 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.10
Nodes (3): RigBlock, BatteryBlock, SolarPanelBlock

### Community 3 - "net.minecraft.core.Direction"
Cohesion: 0.16
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "DustParticles.java"
Cohesion: 0.22
Nodes (4): DustParticles, Cloud, Grain, Swirl

### Community 10 - "Content.java"
Cohesion: 0.04
Nodes (6): Content, OxygenCandleItem, OxygenTankItem, Ember, CrudeOilBlock, MagmaChamberFeature

### Community 11 - "LavaTube.java"
Cohesion: 0.05
Nodes (7): OilField, Piece, LavaTube, Piece, NearTubeFilter, PolarFilter, SealBlock

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.10
Nodes (10): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+2 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 20 - "identifier"
Cohesion: 0.16
Nodes (7): SurveyPayload, AssistPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "net.minecraft.core.BlockPos"
Cohesion: 0.08
Nodes (4): Multiblock, DustWebBlock, MagmaAltarBlock, Mars

### Community 23 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.05
Nodes (7): OxygenGeneratorBlockEntity, BatteryBlockEntity, BlockEntity, HeatShieldBlockEntity, JumpDriveBlock, JumpDriveBlockEntity, NavComputerBlockEntity

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 27 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.18
Nodes (3): ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, SoundEngineMixin

### Community 28 - "Ship"
Cohesion: 0.11
Nodes (3): Pose, Ship, Move

### Community 30 - "net.minecraft.core.BlockPos"
Cohesion: 0.08
Nodes (5): MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, GeneratorBlock, PortBlock, FuelTankBlock

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.08
Nodes (5): OxygenGeneratorBlock, CasingBlock, ElectrolyzerBlock, HeatShieldBlock, SeleniteBlock

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "DustStormFx"
Cohesion: 0.17
Nodes (3): DustStormFx, Devil, Howl

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsTerrainTest

### Community 42 - "ShipRenderer.java"
Cohesion: 0.12
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 43 - "CoreTrophyBlock.java"
Cohesion: 0.12
Nodes (3): CoreSummonerBlock, CoreTrophyBlock, Entity

### Community 45 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.09
Nodes (5): OilSlickBlock, CockpitBlock, Emitter, NavComputerBlock, BustBlock

### Community 46 - "ClientShips"
Cohesion: 0.20
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.21
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 56 - "org.junit.jupiter.api.Test"
Cohesion: 0.19
Nodes (3): ApproachTest, CratersTest, MagmaChamberTest

### Community 57 - "org.joml.Vector3d"
Cohesion: 0.09
Nodes (7): Approach, Autopilot, CelestialBody, Space, SphereMap, OrbitTest, SphereMapTest

### Community 65 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.13
Nodes (5): BlockItemMixin, PlayerMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, WorldBorderMixin

### Community 71 - "GeneratorBlockEntity"
Cohesion: 0.11
Nodes (3): GeneratorBlockEntity, NavMenu, ContainerData

### Community 75 - "RigBlockEntity"
Cohesion: 0.09
Nodes (4): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 298 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **46 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.state.BlockState`, `DustParticles.java`, `Seat`, `ShieldFx.java`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `com.mojang.serialization.MapCodec`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `ShipHud.java`, `SpaceRSClient.java`, `net.minecraft.core.BlockPos`, `net.minecraft.world.level.block.entity.BlockEntity`, `Override`, `net.minecraft.world.entity.EntityType`, `net.minecraft.core.BlockPos`, `net.minecraft.world.level.block.Block`, `Shard`, `FuelTankBlockEntity`, `CoreTrophyBlock.java`, `Colossus`, `net.minecraft.world.phys.shapes.VoxelShape`, `SeismicBlockEntity.java`, `ShipPhysics.java`, `ElectrolyzerBlockEntity`, `Air.java`, `GeneratorBlockEntity`, `RigBlockEntity`?**
  _High betweenness centrality (0.106) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `NavScreen` be split into smaller, more focused modules?**
  _Cohesion score 0.07784011220196353 - nodes in this community are weakly interconnected._
- **Why does `Colossus` connect `Colossus` to `Content.java`, `MarsMob.java`, `net.minecraft.core.BlockPos`, `Override`, `net.minecraft.world.entity.EntityType`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.040) - this node is a cross-community bridge._
- **Should `net.minecraft.world.level.block.state.BlockState` be split into smaller, more focused modules?**
  _Cohesion score 0.10476190476190476 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `org.spongepowered.asm.mixin.injection.Inject`, `net.minecraft.core.Direction`, `net.minecraft.world.entity.Entity`, `Seat`, `Shipyard.java`, `ShipRenderer.java`, `ClientShips`, `Reentry.java`, `identifier`, `net.minecraft.core.BlockPos`, `org.joml.Vector3d`, `org.spongepowered.asm.mixin.Mixin`, `.register`, `ShipyardData`?**
  _High betweenness centrality (0.037) - this node is a cross-community bridge._
- **Should `.toWorld` be split into smaller, more focused modules?**
  _Cohesion score 0.14624505928853754 - nodes in this community are weakly interconnected._