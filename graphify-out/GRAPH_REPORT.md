# Graph Report - SpaceRS  (2026-12-06)

## Corpus Check
- 135 files · ~73,327 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2017 nodes · 6528 edges · 79 communities (30 shown, 49 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 194 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `cdaca604`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.core.BlockPos
- net.minecraft.world.item.context.BlockPlaceContext
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- org.jspecify.annotations.Nullable
- Content.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.util.RandomSource
- Core
- SpaceSuitItem.java
- GeneratorBlockEntity.java
- SolarPanelBlock
- io.netty.buffer.ByteBuf
- LivelyRenderer.java
- HeatShieldBlockEntity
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
- com.geckolib.animatable.instance.AnimatableInstanceCache
- OxygenTankItem
- MarsTerrain
- assertequals
- RigBlock
- FuelTankBlockEntity
- ShipRenderer.java
- Air.java
- Colossus
- net.minecraft.world.level.block.Block
- ClientShips.java
- .SpaceRSClient
- JumpCost
- Kind
- RigidBody
- ShipSync
- org.spongepowered.asm.mixin.injection.Inject
- SpaceRS.java
- org.junit.jupiter.api.Test
- CelestialBody
- .axis
- org.spongepowered.asm.mixin.Mixin
- Temperature
- .tick
- ElectrolyzerBlockEntity
- Reentry
- HeatShieldBlock
- ServerGamePacketListenerImplMixin.java
- PlayerListMixin.java
- ShipyardData
- BatteryBlock
- Shipyard.java
- CoreSummonerBlock.java
- BatteryBlockEntity
- .orbit
- JumpDriveBlockEntity
- SystemRenderer
- DustWebBlock.java
- net.minecraft.world.level.material.Fluid
- ShipHud.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 133 edges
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
- `Content` --references--> `ElectrolyzerBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/power/ElectrolyzerBlockEntity.java
- `ElectrolyzerBlockEntity` --references--> `Multiblock`  [EXTRACTED]
  src/main/java/de/spacers/power/ElectrolyzerBlockEntity.java → src/main/java/de/spacers/power/Multiblock.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (79 total, 49 thin omitted)

### Community 0 - "NavScreen"
Cohesion: 0.07
Nodes (3): NavScreen, ShipHud, NavComputerBlockEntity

### Community 2 - "net.minecraft.world.item.context.BlockPlaceContext"
Cohesion: 0.10
Nodes (5): CockpitBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 4 - "DustParticles.java"
Cohesion: 0.07
Nodes (8): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Wind

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.05
Nodes (14): LavaTube, Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE (+6 more)

### Community 14 - "net.minecraft.util.RandomSource"
Cohesion: 0.06
Nodes (14): OilFieldFeature, CraterDensity, INSTANCE, Sampler, Craters, MagmaChamberFeature, MarsDensity, CAVES (+6 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (4): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, Jump

### Community 18 - "GeneratorBlockEntity.java"
Cohesion: 0.11
Nodes (3): GeneratorBlockEntity, NavMenu, ContainerData

### Community 19 - "SolarPanelBlock"
Cohesion: 0.17
Nodes (3): SolarPanelBlock, BlockEntity, Mars

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.19
Nodes (5): AssistPayload, HeatShieldPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 23 - "RigBlockEntity.java"
Cohesion: 0.08
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, Multiblock

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 30 - "net.minecraft.world.level.Level"
Cohesion: 0.13
Nodes (3): MultiPlayerGameModeMixin, PlayerMixin, ServerPlayerGameModeMixin

### Community 32 - "Ship"
Cohesion: 0.21
Nodes (3): Pose, Ship, Move

### Community 33 - "net.minecraft.util.RandomSource"
Cohesion: 0.13
Nodes (3): CableBlock, Net, SealBlock

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.13
Nodes (3): OxygenCandleItem, Ember, Shard

### Community 38 - "MarsTerrain"
Cohesion: 0.11
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 42 - "ShipRenderer.java"
Cohesion: 0.14
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 43 - "Air.java"
Cohesion: 0.12
Nodes (3): Air, Heat, OxygenGeneratorBlockEntity

### Community 45 - "net.minecraft.world.level.block.Block"
Cohesion: 0.09
Nodes (6): OxygenGeneratorBlock, GeneratorBlock, ElectrolyzerBlock, FuelTankBlock, JumpDriveBlock, SeleniteBlock

### Community 46 - "ClientShips.java"
Cohesion: 0.22
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.21
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 56 - "org.junit.jupiter.api.Test"
Cohesion: 0.19
Nodes (3): ApproachTest, CratersTest, MarsTerrainTest

### Community 57 - "CelestialBody"
Cohesion: 0.22
Nodes (3): Autopilot, CelestialBody, Space

### Community 59 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.13
Nodes (4): BlockItemMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, WorldBorderMixin

### Community 69 - "Shipyard.java"
Cohesion: 0.13
Nodes (3): ContainerOpenersCounterMixin, ServerLevelMixin, Shipyard

### Community 70 - "CoreSummonerBlock.java"
Cohesion: 0.16
Nodes (3): CasingBlock, PortBlock, CoreSummonerBlock

### Community 74 - "SystemRenderer"
Cohesion: 0.23
Nodes (3): SystemRenderer, Body, Approach

## Knowledge Gaps
- **18 isolated node(s):** `CAVES`, `HEIGHT`, `NEAR_TUBE`, `REGION`, `ICE` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 289 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **49 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.item.context.BlockPlaceContext`, `DustParticles.java`, `net.minecraft.sounds.SoundEvent`, `LavaTubeLayout`, `net.minecraft.util.RandomSource`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `GeneratorBlockEntity.java`, `LivelyRenderer.java`, `HeatShieldBlockEntity`, `RigBlockEntity.java`, `Override`, `net.minecraft.world.level.Level`, `net.minecraft.world.entity.LivingEntity`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `RigBlock`, `FuelTankBlockEntity`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.entity.EntityType`, `GeneratorBlockEntity.java`, `SpaceRS.java`, `ElectrolyzerBlockEntity`, `CoreSummonerBlock.java`, `net.minecraft.world.level.material.Fluid`, `ShipHud.java`?**
  _High betweenness centrality (0.107) - this node is a cross-community bridge._
- **What connects `CAVES`, `HEIGHT`, `NEAR_TUBE` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `NavScreen` be split into smaller, more focused modules?**
  _Cohesion score 0.07258771929824562 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `ServerGamePacketListenerImplMixin.java`, `net.minecraft.core.BlockPos`, `net.minecraft.server.level.ServerLevel`, `ShipyardData`, `Shipyard.java`, `org.jspecify.annotations.Nullable`, `ShipRenderer.java`, `ClientShips.java`, `io.netty.buffer.ByteBuf`, `.register`, `CelestialBody`, `net.minecraft.world.phys.Vec3`, `org.spongepowered.asm.mixin.Mixin`, `net.minecraft.world.level.Level`, `Reentry`?**
  _High betweenness centrality (0.037) - this node is a cross-community bridge._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.07993966817496229 - nodes in this community are weakly interconnected._
- **Why does `MagmaChamber` connect `Kind` to `MarsMob.java`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Should `net.minecraft.world.item.context.BlockPlaceContext` be split into smaller, more focused modules?**
  _Cohesion score 0.0951219512195122 - nodes in this community are weakly interconnected._