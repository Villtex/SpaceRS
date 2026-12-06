# Graph Report - SpaceRS  (2026-12-06)

## Corpus Check
- 140 files · ~75,672 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2056 nodes · 6732 edges · 91 communities (27 shown, 64 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 199 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `3622317d`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.core.BlockPos
- net.minecraft.world.item.context.BlockPlaceContext
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- Seat
- Content.java
- LavaTube.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.util.RandomSource
- Core
- SpaceSuitItem.java
- GeneratorBlockEntity.java
- Writer
- io.netty.buffer.ByteBuf
- LivelyRenderer.java
- org.jspecify.annotations.Nullable
- Override
- .register
- net.minecraft.world.phys.Vec3
- LowGravity.java
- Pose
- ShipSync.java
- net.minecraft.world.level.Level
- Nav
- net.minecraft.util.RandomSource
- ShieldFx
- net.minecraft.world.entity.LivingEntity
- OxygenTankItem
- MarsTerrain
- assertequals
- RigBlockEntity
- FuelTankBlockEntity
- ShipRenderer.java
- OxygenGeneratorBlockEntity
- Colossus
- net.minecraft.world.level.block.Block
- ClientShips.java
- .SpaceRSClient
- ShipHud
- JumpCost
- Kind
- RigidBody
- ShipPhysics.java
- org.spongepowered.asm.mixin.injection.Inject
- org.junit.jupiter.api.Test
- CelestialBody
- .axis
- Temperature
- .tick
- net.minecraft.world.level.WorldGenLevel
- Ship
- Worm
- org.spongepowered.asm.mixin.injection.Inject
- PlayerListMixin.java
- net.minecraft.server.level.ServerPlayer
- Air.java
- Shipyard.java
- CasingBlock
- SurveyPayload
- .orbit
- GeneratorBlockEntity
- SystemRenderer
- RefineryBlockEntity
- .type
- PumpjackBlockEntity
- net.minecraft.world.level.material.Fluid
- GeneratorBlock
- org.spongepowered.asm.mixin.Mixin
- MagmaChamberFeature.java
- .temperature
- SeismicBlockEntity
- Override
- AssistPayload
- CrudeOilBlock
- LavaTubeLayoutTest

## God Nodes (most connected - your core abstractions)
1. `Content` - 141 edges
2. `Ship` - 67 edges
3. `NavScreen` - 64 edges
4. `Colossus` - 49 edges
5. `Core` - 48 edges
6. `Pose` - 38 edges
7. `MarsTerrain` - 36 edges
8. `RigBlockEntity` - 33 edges
9. `Shipyard` - 33 edges
10. `LavaTubeLayout` - 29 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Piece` --references--> `LavaTubeLayout`  [EXTRACTED]
  src/main/java/de/spacers/world/LavaTube.java → src/main/java/de/spacers/world/LavaTubeLayout.java
- `Writer` --references--> `LavaTubeLayout`  [EXTRACTED]
  src/main/java/de/spacers/world/LavaTube.java → src/main/java/de/spacers/world/LavaTubeLayout.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (91 total, 64 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (4): RigBlock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock

### Community 2 - "net.minecraft.world.item.context.BlockPlaceContext"
Cohesion: 0.08
Nodes (6): OilSlickBlock, CockpitBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.15
Nodes (3): Autopilot, ShipPhysics, Body

### Community 4 - "DustParticles.java"
Cohesion: 0.06
Nodes (10): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+2 more)

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Entity

### Community 13 - "LavaTubeLayout"
Cohesion: 0.16
Nodes (7): LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL

### Community 14 - "net.minecraft.util.RandomSource"
Cohesion: 0.07
Nodes (12): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+4 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.11
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 18 - "GeneratorBlockEntity.java"
Cohesion: 0.09
Nodes (3): NavComputerBlockEntity, NavMenu, ContainerData

### Community 19 - "Writer"
Cohesion: 0.20
Nodes (4): Writer, Fill, Room, Tube

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.24
Nodes (5): PilotPayload, ShipsPayload, SteerPayload, TransitionPayload, SpaceRS

### Community 23 - "org.jspecify.annotations.Nullable"
Cohesion: 0.06
Nodes (7): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, BlockEntity, HeatShieldBlockEntity, JumpDriveBlock, JumpDriveBlockEntity

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Drifter, Newt, Weaver

### Community 28 - "Pose"
Cohesion: 0.11
Nodes (3): Pose, Move, PoseTest

### Community 33 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (4): CableBlock, Net, Multiblock, SealBlock

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (5): MarsCaves, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 42 - "ShipRenderer.java"
Cohesion: 0.13
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 45 - "net.minecraft.world.level.block.Block"
Cohesion: 0.08
Nodes (6): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, HeatShieldBlock, SeleniteBlock

### Community 46 - "ClientShips.java"
Cohesion: 0.14
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.19
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 52 - "RigidBody"
Cohesion: 0.17
Nodes (4): Approach, RigidBody, Engine, RigidBodyTest

### Community 56 - "org.junit.jupiter.api.Test"
Cohesion: 0.21
Nodes (3): ApproachTest, CratersTest, MagmaChamberTest

### Community 65 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.15
Nodes (4): MultiPlayerGameModeMixin, ServerGamePacketListenerImplMixin, ServerPlayerGameModeMixin, WorldBorderMixin

### Community 69 - "Shipyard.java"
Cohesion: 0.14
Nodes (4): ContainerOpenersCounterMixin, PlayerMixin, ServerLevelMixin, Shipyard

### Community 82 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.22
Nodes (3): EnvironmentAttributeSystemMixin, LevelExtractorMixin, SoundEngineMixin

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 297 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **64 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.BlockPos`, `net.minecraft.world.item.context.BlockPlaceContext`, `DustParticles.java`, `Seat`, `ShieldFx.java`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.util.RandomSource`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `GeneratorBlockEntity.java`, `.register`, `org.jspecify.annotations.Nullable`, `Override`, `net.minecraft.world.level.Level`, `net.minecraft.world.entity.LivingEntity`, `SpaceRSClient.java`, `OxygenTankItem`, `FuelTankBlockEntity`, `OxygenGeneratorBlockEntity`, `Colossus`, `net.minecraft.world.level.block.Block`, `GeneratorBlockEntity.java`, `ShipPhysics.java`, `org.spongepowered.asm.mixin.injection.Inject`, `Worm`, `Air.java`, `GeneratorBlockEntity`, `RefineryBlockEntity`, `PumpjackBlockEntity`, `net.minecraft.world.level.material.Fluid`, `ShipHud.java`, `GeneratorBlock`, `MagmaChamberFeature.java`, `SeismicBlockEntity`, `CrudeOilBlock`?**
  _High betweenness centrality (0.093) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.06779661016949153 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `org.spongepowered.asm.mixin.injection.Inject`, `net.minecraft.core.BlockPos`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.server.level.ServerPlayer`, `Seat`, `Shipyard.java`, `ShipRenderer.java`, `ClientShips.java`, `JumpCost`, `io.netty.buffer.ByteBuf`, `.register`, `net.minecraft.world.phys.Vec3`, `Pose`, `ShipSync.java`?**
  _High betweenness centrality (0.044) - this node is a cross-community bridge._
- **Should `net.minecraft.world.item.context.BlockPlaceContext` be split into smaller, more focused modules?**
  _Cohesion score 0.0815686274509804 - nodes in this community are weakly interconnected._
- **Why does `Core` connect `Core` to `Worm`, `net.minecraft.core.BlockPos`, `Content.java`, `net.minecraft.sounds.SoundEvent`, `MarsMob.java`?**
  _High betweenness centrality (0.039) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.14935988620199148 - nodes in this community are weakly interconnected._