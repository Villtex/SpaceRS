# Graph Report - SpaceRS  (2026-12-06)

## Corpus Check
- 140 files · ~75,734 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2057 nodes · 6736 edges · 82 communities (32 shown, 50 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 199 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `474256cc`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.core.BlockPos
- net.minecraft.world.item.context.BlockPlaceContext
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- Seat
- ShieldFx.java
- Content.java
- LavaTube.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.util.RandomSource
- Core
- SpaceSuitItem.java
- NavComputerBlockEntity
- Writer
- io.netty.buffer.ByteBuf
- SpaceRSClient.java
- HeatShieldBlockEntity
- OxygenGeneratorBlockEntity.java
- Override
- .register
- EntityMixin.java
- org.spongepowered.asm.mixin.Mixin
- Pose
- BlockItemMixin.java
- net.minecraft.world.level.Level
- Nav
- org.jspecify.annotations.Nullable
- net.minecraft.util.RandomSource
- ShieldFx
- net.minecraft.world.entity.LivingEntity
- ElectrolyzerBlockEntity
- net.minecraft.world.item.Item
- MarsTerrain
- assertequals
- SolarPanelBlock
- FuelTankBlockEntity
- ShipRenderer.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- Colossus
- net.minecraft.world.level.block.Block
- ClientShips.java
- .SpaceRSClient
- Reentry
- OxygenGeneratorBlock
- Kind
- JumpDriveBlockEntity
- RigidBody
- org.spongepowered.asm.mixin.injection.Inject
- SpaceRS.java
- org.junit.jupiter.api.Test
- org.joml.Vector3d
- .axis
- Temperature
- .tick
- net.minecraft.world.level.WorldGenLevel
- Ship
- org.spongepowered.asm.mixin.injection.Inject
- PlayerListMixin.java
- net.minecraft.server.level.ServerPlayer
- Air.java
- Shipyard.java
- net.minecraft.world.level.block.Block
- Reentry.java
- .orbit
- GeneratorBlockEntity
- SystemRenderer
- RigBlockEntity.java
- GeneratorBlock
- net.minecraft.client.multiplayer.ClientLevel
- org.junit.jupiter.api.Test

## God Nodes (most connected - your core abstractions)
1. `Content` - 139 edges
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
- `Content` --references--> `OilSlickBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/oil/OilSlickBlock.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java
- `SeismicBlockEntity` --inherits--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/SeismicBlockEntity.java → src/main/java/de/spacers/oil/RigBlockEntity.java
- `Content` --references--> `SeismicBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/oil/SeismicBlockEntity.java

## Import Cycles
- None detected.

## Communities (82 total, 50 thin omitted)

### Community 0 - "NavScreen"
Cohesion: 0.05
Nodes (5): NavScreen, ShipHud, Heat, NavMenu, ContainerData

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (3): RigBlock, DustWebBlock, MagmaAltarBlock

### Community 2 - "net.minecraft.world.item.context.BlockPlaceContext"
Cohesion: 0.09
Nodes (5): OilSlickBlock, CockpitBlock, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.13
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "DustParticles.java"
Cohesion: 0.07
Nodes (9): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Wind (+1 more)

### Community 10 - "Content.java"
Cohesion: 0.05
Nodes (3): Content, CoreSummonerBlock, MagmaChamberFeature

### Community 11 - "LavaTube.java"
Cohesion: 0.08
Nodes (3): OilField, LavaTube, Piece

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.16
Nodes (7): LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL

### Community 14 - "net.minecraft.util.RandomSource"
Cohesion: 0.07
Nodes (12): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+4 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 19 - "Writer"
Cohesion: 0.20
Nodes (4): Writer, Fill, Room, Tube

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.24
Nodes (7): SurveyPayload, AssistPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 27 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.19
Nodes (5): ContainerOpenersCounterMixin, PlayerMixin, ServerPlayerGameModeMixin, SoundEngineMixin, WorldBorderMixin

### Community 28 - "Pose"
Cohesion: 0.11
Nodes (3): Pose, Move, PoseTest

### Community 33 - "net.minecraft.util.RandomSource"
Cohesion: 0.13
Nodes (3): CableBlock, Net, SealBlock

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.09
Nodes (4): Ember, Shard, LowGravity, LowGravityTest

### Community 37 - "net.minecraft.world.item.Item"
Cohesion: 0.12
Nodes (4): OxygenCandleItem, OxygenTankItem, CrudeOilBlock, Jump

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsTerrainTest

### Community 41 - "FuelTankBlockEntity"
Cohesion: 0.13
Nodes (3): FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 42 - "ShipRenderer.java"
Cohesion: 0.14
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 45 - "net.minecraft.world.level.block.Block"
Cohesion: 0.11
Nodes (3): BatteryBlock, ElectrolyzerBlock, SeleniteBlock

### Community 46 - "ClientShips.java"
Cohesion: 0.22
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.21
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 57 - "org.joml.Vector3d"
Cohesion: 0.15
Nodes (3): Autopilot, CelestialBody, Space

### Community 70 - "net.minecraft.world.level.block.Block"
Cohesion: 0.09
Nodes (5): CasingBlock, EngineBlock, HeatShieldBlock, Emitter, JumpDriveBlock

### Community 75 - "RigBlockEntity.java"
Cohesion: 0.11
Nodes (3): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity

### Community 82 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.17
Nodes (3): ClientLevelMixin, EnvironmentAttributeSystemMixin, ParticleMixin

### Community 89 - "org.junit.jupiter.api.Test"
Cohesion: 0.16
Nodes (4): CratersTest, LavaTubeLayoutTest, MagmaChamberTest, MarsCavesTest

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 298 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **50 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `NavScreen`, `net.minecraft.core.BlockPos`, `net.minecraft.world.item.context.BlockPlaceContext`, `Seat`, `ShieldFx.java`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.util.RandomSource`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `NavComputerBlockEntity`, `SpaceRSClient.java`, `HeatShieldBlockEntity`, `OxygenGeneratorBlockEntity.java`, `Override`, `net.minecraft.world.level.Level`, `net.minecraft.world.entity.LivingEntity`, `ElectrolyzerBlockEntity`, `net.minecraft.world.item.Item`, `SolarPanelBlock`, `FuelTankBlockEntity`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Colossus`, `net.minecraft.world.level.block.Block`, `OxygenGeneratorBlock`, `JumpDriveBlockEntity`, `ShipPhysics.java`, `SpaceRS.java`, `Air.java`, `net.minecraft.world.level.block.Block`, `Reentry.java`, `GeneratorBlockEntity`, `RigBlockEntity.java`, `GeneratorBlock`?**
  _High betweenness centrality (0.115) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `NavScreen` be split into smaller, more focused modules?**
  _Cohesion score 0.053361344537815124 - nodes in this community are weakly interconnected._
- **Why does `Writer` connect `Writer` to `net.minecraft.core.BlockPos`, `LavaTube.java`, `LavaTubeLayout`, `net.minecraft.world.level.WorldGenLevel`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.06321334503950835 - nodes in this community are weakly interconnected._
- **Why does `Colossus` connect `Colossus` to `net.minecraft.core.BlockPos`, `Content.java`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.sounds.SoundEvent`, `MarsMob.java`, `Override`, `net.minecraft.world.level.Level`?**
  _High betweenness centrality (0.028) - this node is a cross-community bridge._
- **Should `net.minecraft.world.item.context.BlockPlaceContext` be split into smaller, more focused modules?**
  _Cohesion score 0.09178743961352658 - nodes in this community are weakly interconnected._