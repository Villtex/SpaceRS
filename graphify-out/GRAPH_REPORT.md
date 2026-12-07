# Graph Report - SpaceRS  (2026-12-07)

## Corpus Check
- 140 files · ~75,925 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2059 nodes · 6752 edges · 75 communities (32 shown, 43 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 199 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `7c55d3f4`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.world.level.block.state.BlockState
- OilSlickBlock.java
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
- Writer
- identifier
- SpaceRSClient.java
- OxygenGeneratorBlockEntity
- net.minecraft.world.level.block.entity.BlockEntity
- Override
- .register
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.phys.Vec3
- BlockItemMixin.java
- net.minecraft.core.BlockPos
- Nav
- HeatShieldBlock
- net.minecraft.util.RandomSource
- ShieldFx
- LowGravity.java
- mth
- .postProcess
- MarsTerrain
- assertequals
- ChunkMapMixin.java
- FuelTankBlockEntity
- ShipRenderer.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- Colossus
- net.minecraft.world.level.block.Block
- ClientShips
- .SpaceRSClient
- LavaTubeLayoutTest
- Kind
- RigidBody
- ClientShips.java
- SpaceRS.java
- org.junit.jupiter.api.Test
- net.minecraft.core.Registry
- .axis
- Temperature
- .toSphere
- net.minecraft.world.level.WorldGenLevel
- net.minecraft.server.level.ServerLevel
- org.spongepowered.asm.mixin.injection.Inject
- PlayerListMixin.java
- net.minecraft.server.level.ServerPlayer
- Air.java
- Shipyard.java
- net.minecraft.world.level.material.Fluid
- GeneratorBlockEntity
- .orbit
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
- `Shipyard` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/Shipyard.java → src/main/java/de/spacers/ship/Ship.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (75 total, 43 thin omitted)

### Community 0 - "NavScreen"
Cohesion: 0.07
Nodes (3): NavScreen, NavMenu, ContainerData

### Community 1 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.09
Nodes (5): GeneratorBlock, RigBlock, CasingBlock, SolarPanelBlock, BlockEntity

### Community 3 - "net.minecraft.core.Direction"
Cohesion: 0.16
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "DustParticles.java"
Cohesion: 0.06
Nodes (9): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+1 more)

### Community 10 - "Content.java"
Cohesion: 0.04
Nodes (5): Content, OxygenCandleItem, OxygenTankItem, CrudeOilBlock, MagmaChamberFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.16
Nodes (7): LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.07
Nodes (12): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+4 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 19 - "Writer"
Cohesion: 0.20
Nodes (4): Writer, Fill, Room, Tube

### Community 20 - "identifier"
Cohesion: 0.16
Nodes (7): SurveyPayload, AssistPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 23 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.05
Nodes (6): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, JumpDriveBlockEntity, NavComputerBlockEntity

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 27 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.19
Nodes (5): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, SoundEngineMixin, WorldBorderMixin

### Community 28 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.11
Nodes (3): Pose, Move, PoseTest

### Community 30 - "net.minecraft.core.BlockPos"
Cohesion: 0.09
Nodes (6): MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, Multiblock, PortBlock, FuelTankBlock, MagmaAltarBlock

### Community 33 - "net.minecraft.util.RandomSource"
Cohesion: 0.07
Nodes (5): CableBlock, Net, CoreSummonerBlock, DustWebBlock, SealBlock

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsTerrainTest

### Community 42 - "ShipRenderer.java"
Cohesion: 0.13
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 44 - "Colossus"
Cohesion: 0.07
Nodes (3): Colossus, Ember, Shard

### Community 45 - "net.minecraft.world.level.block.Block"
Cohesion: 0.05
Nodes (10): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, CockpitBlock, Emitter, JumpDriveBlock, NavComputerBlock, BustBlock (+2 more)

### Community 46 - "ClientShips"
Cohesion: 0.20
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.21
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 56 - "org.junit.jupiter.api.Test"
Cohesion: 0.20
Nodes (3): ApproachTest, JumpTest, MagmaChamberTest

### Community 57 - "net.minecraft.core.Registry"
Cohesion: 0.20
Nodes (3): Autopilot, CelestialBody, Space

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.10
Nodes (3): Reentry, Ship, ShipyardData

### Community 65 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.16
Nodes (3): EntityMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin

### Community 71 - "GeneratorBlockEntity"
Cohesion: 0.08
Nodes (3): SurveyScreen, GeneratorBlockEntity, SeismicBlockEntity

### Community 74 - "org.joml.Vector3d"
Cohesion: 0.23
Nodes (3): SystemRenderer, Body, Approach

### Community 75 - "RigBlockEntity"
Cohesion: 0.09
Nodes (4): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 298 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **43 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `NavScreen`, `net.minecraft.world.level.block.state.BlockState`, `OilSlickBlock.java`, `DustParticles.java`, `Seat`, `ShieldFx.java`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `com.mojang.serialization.MapCodec`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `ShipHud.java`, `SpaceRSClient.java`, `OxygenGeneratorBlockEntity`, `net.minecraft.world.level.block.entity.BlockEntity`, `Override`, `net.minecraft.world.entity.EntityType`, `BlockItemMixin.java`, `net.minecraft.core.BlockPos`, `HeatShieldBlock`, `net.minecraft.util.RandomSource`, `FuelTankBlockEntity`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Colossus`, `net.minecraft.world.level.block.Block`, `ShipPhysics.java`, `Air.java`, `net.minecraft.world.level.material.Fluid`, `GeneratorBlockEntity`, `RigBlockEntity`?**
  _High betweenness centrality (0.109) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `NavScreen` be split into smaller, more focused modules?**
  _Cohesion score 0.07310081223124701 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `net.minecraft.server.level.ServerLevel` to `org.spongepowered.asm.mixin.injection.Inject`, `net.minecraft.core.Direction`, `net.minecraft.server.level.ServerPlayer`, `Seat`, `Shipyard.java`, `ShipRenderer.java`, `ClientShips`, `identifier`, `ClientShips.java`, `.register`, `net.minecraft.core.Registry`, `net.minecraft.world.phys.Vec3`, `BlockItemMixin.java`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `net.minecraft.world.level.block.state.BlockState` be split into smaller, more focused modules?**
  _Cohesion score 0.09390243902439024 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `LavaTubeLayoutTest`, `Writer`, `.postProcess`, `ShieldFx.java`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.060153776571687016 - nodes in this community are weakly interconnected._