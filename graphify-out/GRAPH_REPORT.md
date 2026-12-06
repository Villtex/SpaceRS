# Graph Report - SpaceRS  (2026-12-06)

## Corpus Check
- 135 files · ~73,307 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2017 nodes · 6530 edges · 79 communities (28 shown, 51 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 194 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `1264c81e`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.core.BlockPos
- OxygenGeneratorBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- LavaTube.java
- ShieldFx.java
- Content.java
- MarsDensity
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- CraterDensity.java
- Core
- SpaceSuitItem.java
- GeneratorBlockEntity.java
- io.netty.buffer.ByteBuf
- LivelyRenderer.java
- ShipPhysics.java
- RigBlockEntity.java
- Override
- .register
- net.minecraft.world.phys.Vec3
- LowGravity.java
- Pose
- net.minecraft.world.level.Level
- Nav
- Ship
- net.minecraft.util.RandomSource
- ShieldFx
- net.minecraft.world.entity.LivingEntity
- Entity
- OxygenTankItem
- MarsTerrain
- assertequals
- com.mojang.serialization.MapCodec
- FuelTankBlockEntity
- ShipRenderer.java
- Air.java
- Colossus
- net.minecraft.world.level.block.Block
- ClientShips.java
- .SpaceRSClient
- JumpCost
- Kind
- OilFieldFeature
- RigidBody
- ShipSync
- org.spongepowered.asm.mixin.injection.Inject
- SpaceRS.java
- org.junit.jupiter.api.Test
- net.minecraft.server.level.ServerLevel
- .axis
- org.spongepowered.asm.mixin.Mixin
- Temperature
- .tick
- .useItemOn
- com.geckolib.animatable.instance.AnimatableInstanceCache
- CoreSummonerBlock.java
- GeneratorBlock
- PlayerListMixin.java
- ShipyardData
- BatteryBlock
- Shipyard.java
- CasingBlock
- .height
- .orbit
- net.minecraft.world.level.chunk.ChunkGenerator
- SystemRenderer
- DustWebBlock.java
- net.minecraft.world.level.material.Fluid
- ShipHud.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 135 edges
2. `Ship` - 67 edges
3. `NavScreen` - 64 edges
4. `Colossus` - 47 edges
5. `Core` - 46 edges
6. `Pose` - 38 edges
7. `MarsTerrain` - 36 edges
8. `Shipyard` - 33 edges
9. `RigBlockEntity` - 31 edges
10. `LavaTubeLayout` - 29 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `RigBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/oil/RigBlock.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (79 total, 51 thin omitted)

### Community 0 - "NavScreen"
Cohesion: 0.07
Nodes (3): NavScreen, ShipHud, NavComputerBlockEntity

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.09
Nodes (4): RigBlock, Multiblock, BlockEntity, JumpDriveBlock

### Community 4 - "DustParticles.java"
Cohesion: 0.07
Nodes (8): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Wind

### Community 11 - "MarsDensity"
Cohesion: 0.20
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.21
Nodes (3): CraterDensity, INSTANCE, Sampler

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 18 - "GeneratorBlockEntity.java"
Cohesion: 0.07
Nodes (3): GeneratorBlockEntity, NavMenu, ContainerData

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.16
Nodes (5): AssistPayload, HeatShieldPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 23 - "RigBlockEntity.java"
Cohesion: 0.04
Nodes (9): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity (+1 more)

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 32 - "Ship"
Cohesion: 0.18
Nodes (3): Pose, Ship, Move

### Community 33 - "net.minecraft.util.RandomSource"
Cohesion: 0.13
Nodes (3): CableBlock, Net, SealBlock

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.12
Nodes (3): OxygenCandleItem, Ember, Shard

### Community 38 - "MarsTerrain"
Cohesion: 0.11
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 42 - "ShipRenderer.java"
Cohesion: 0.13
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 44 - "Colossus"
Cohesion: 0.10
Nodes (3): Colossus, Seat, Control

### Community 45 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (11): OxygenGeneratorBlock, ElectrolyzerBlock, SolarPanelBlock, CockpitBlock, FuelTankBlock, HeatShieldBlock, Emitter, NavComputerBlock (+3 more)

### Community 46 - "ClientShips.java"
Cohesion: 0.10
Nodes (6): ClientShips, Entry, ClientLevelMixin, LevelExtractorMixin, MinecraftMixin, ParticleMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.21
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 54 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.16
Nodes (3): ChunkMapMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin

### Community 56 - "org.junit.jupiter.api.Test"
Cohesion: 0.19
Nodes (3): ApproachTest, CratersTest, MarsTerrainTest

### Community 57 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.13
Nodes (4): Autopilot, CelestialBody, Body, Space

### Community 59 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.13
Nodes (6): BlockItemMixin, ContainerOpenersCounterMixin, PlayerMixin, ServerPlayerGameModeMixin, SoundEngineMixin, WorldBorderMixin

### Community 74 - "SystemRenderer"
Cohesion: 0.23
Nodes (3): SystemRenderer, Body, Approach

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 290 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **51 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.BlockPos`, `DustParticles.java`, `LavaTube.java`, `ShieldFx.java`, `net.minecraft.sounds.SoundEvent`, `CraterDensity.java`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `GeneratorBlockEntity.java`, `SpaceRSClient.java`, `ShipPhysics.java`, `RigBlockEntity.java`, `Override`, `net.minecraft.world.phys.Vec3`, `net.minecraft.world.level.Level`, `net.minecraft.world.entity.LivingEntity`, `Entity`, `com.mojang.serialization.MapCodec`, `FuelTankBlockEntity`, `Air.java`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.entity.EntityType`, `SpaceRS.java`, `CoreSummonerBlock.java`, `GeneratorBlock`, `CasingBlock`, `net.minecraft.world.level.material.Fluid`, `ShipHud.java`?**
  _High betweenness centrality (0.145) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `NavScreen` be split into smaller, more focused modules?**
  _Cohesion score 0.07258771929824562 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.core.BlockPos`, `ShipyardData`, `net.minecraft.server.level.ServerLevel`, `Shipyard.java`, `ShipRenderer.java`, `Colossus`, `ClientShips.java`, `io.netty.buffer.ByteBuf`, `org.spongepowered.asm.mixin.injection.Inject`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.world.phys.Vec3`, `org.spongepowered.asm.mixin.Mixin`, `.register`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.0855094726062468 - nodes in this community are weakly interconnected._
- **Why does `NavScreen` connect `NavScreen` to `GeneratorBlockEntity.java`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.07103825136612021 - nodes in this community are weakly interconnected._