# Graph Report - SpaceRS  (2026-12-06)

## Corpus Check
- 135 files · ~73,251 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2016 nodes · 6528 edges · 82 communities (28 shown, 54 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 194 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `5a6af8f7`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.core.BlockPos
- OxygenGeneratorBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- LavaTube.java
- Content.java
- NavScreen
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- CraterDensity.java
- Core
- SpaceSuitItem.java
- MarsMob.java
- NavMenu
- io.netty.buffer.ByteBuf
- LivelyRenderer.java
- net.minecraft.client.multiplayer.ClientLevel
- RigBlockEntity.java
- Override
- .register
- net.minecraft.world.phys.Vec3
- DustStormFx
- Pose
- net.minecraft.server.level.ServerPlayer
- net.minecraft.world.level.Level
- Nav
- Ship
- net.minecraft.util.RandomSource
- ShieldFx
- net.minecraft.world.entity.LivingEntity
- com.geckolib.animatable.instance.AnimatableInstanceCache
- Mars.java
- MarsTerrain
- com.mojang.serialization.MapCodec
- ElectrolyzerBlock
- ShipRenderer.java
- Air.java
- Colossus
- net.minecraft.world.level.block.Block
- ClientShips.java
- .SpaceRSClient
- ShipHud.java
- Kind
- OilFieldFeature.java
- RigidBody
- Seat
- org.spongepowered.asm.mixin.injection.Inject
- SpaceRS.java
- ApproachTest
- org.joml.Vector3d
- .axis
- org.spongepowered.asm.mixin.Mixin
- Temperature
- .tick
- .useItemOn
- net.minecraft.world.level.block.state.BlockState
- .of
- PlayerListMixin.java
- Reentry.java
- GeneratorBlockEntity
- Shipyard.java
- org.junit.jupiter.api.Test
- .orbit
- RefineryBlockEntity
- SystemRenderer
- PumpjackBlockEntity
- HeatShieldPayload
- Override
- net.minecraft.world.level.material.Fluid

## God Nodes (most connected - your core abstractions)
1. `Content` - 136 edges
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

## Communities (82 total, 54 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.09
Nodes (4): ElectrolyzerBlockEntity, Multiblock, BlockEntity, NavComputerBlockEntity

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.15
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "DustParticles.java"
Cohesion: 0.12
Nodes (4): DustParticles, Cloud, Grain, Swirl

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.10
Nodes (10): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+2 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.21
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.22
Nodes (3): ClientLevelMixin, ParticleMixin, ServerLevelMixin

### Community 23 - "RigBlockEntity.java"
Cohesion: 0.05
Nodes (7): RigBlockEntity, BatteryBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, JumpDriveBlockEntity

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 27 - "DustStormFx"
Cohesion: 0.11
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 28 - "Pose"
Cohesion: 0.13
Nodes (3): Pose, Move, PoseTest

### Community 30 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (4): GeneratorBlock, BatteryBlock, PortBlock, FuelTankBlock

### Community 33 - "net.minecraft.util.RandomSource"
Cohesion: 0.09
Nodes (4): CableBlock, Net, DustWebBlock, SealBlock

### Community 34 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.09
Nodes (4): Ember, Shard, LowGravity, LowGravityTest

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (5): MarsCaves, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 42 - "ShipRenderer.java"
Cohesion: 0.13
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 45 - "net.minecraft.world.level.block.Block"
Cohesion: 0.10
Nodes (7): SolarPanelBlock, CockpitBlock, Emitter, JumpDriveBlock, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 46 - "ClientShips.java"
Cohesion: 0.15
Nodes (4): ClientShips, Entry, MinecraftMixin, SoundEngineMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.21
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 57 - "org.joml.Vector3d"
Cohesion: 0.25
Nodes (3): Autopilot, CelestialBody, Space

### Community 59 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.18
Nodes (4): BlockItemMixin, LevelExtractorMixin, ServerGamePacketListenerImplMixin, WorldBorderMixin

### Community 64 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.08
Nodes (4): RigBlock, CasingBlock, HeatShieldBlock, CoreSummonerBlock

### Community 69 - "Shipyard.java"
Cohesion: 0.12
Nodes (4): ContainerOpenersCounterMixin, PlayerMixin, ServerPlayerGameModeMixin, Shipyard

### Community 71 - "org.junit.jupiter.api.Test"
Cohesion: 0.22
Nodes (3): CratersTest, LavaTubeLayoutTest, MagmaChamberTest

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 290 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **54 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.BlockPos`, `DustParticles.java`, `LavaTube.java`, `ShieldFx.java`, `net.minecraft.sounds.SoundEvent`, `CraterDensity.java`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `SpaceRSClient.java`, `RigBlockEntity.java`, `Override`, `net.minecraft.world.level.Level`, `net.minecraft.util.RandomSource`, `net.minecraft.world.entity.LivingEntity`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Mars.java`, `com.mojang.serialization.MapCodec`, `Air.java`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.entity.EntityType`, `ShipHud.java`, `OilFieldFeature.java`, `SpaceRS.java`, `net.minecraft.world.level.block.state.BlockState`, `GeneratorBlockEntity`, `net.neoforged.neoforge.registries.DeferredHolder`, `RefineryBlockEntity`, `PumpjackBlockEntity`, `GeneratorBlockEntity.java`, `net.minecraft.world.level.material.Fluid`?**
  _High betweenness centrality (0.098) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.09098039215686274 - nodes in this community are weakly interconnected._
- **Why does `Core` connect `Core` to `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.core.BlockPos`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.entity.EntityType`, `MarsMob.java`, `Override`?**
  _High betweenness centrality (0.036) - this node is a cross-community bridge._
- **Should `OxygenGeneratorBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.14285714285714285 - nodes in this community are weakly interconnected._
- **Why does `NavScreen` connect `NavScreen` to `net.minecraft.client.gui.GuiGraphicsExtractor`, `ShipHud.java`, `.of`, `net.minecraft.resources.Identifier`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.14709851551956815 - nodes in this community are weakly interconnected._