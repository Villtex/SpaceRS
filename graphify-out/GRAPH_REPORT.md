# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 86 files · ~37,408 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1224 nodes · 3642 edges · 60 communities (16 shown, 44 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 130 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `23308dfc`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- .step
- org.junit.jupiter.api.Test
- ShipRenderer.java
- ShipHud.java
- net.minecraft.world.level.block.Block
- Shard.java
- Air.java
- Content.java
- .assemble
- Override
- LavaTubeLayout
- CraterDensity.java
- SolarPanelBlock
- RigidBody
- DungeonMob.java
- SpaceRSClient.java
- io.netty.buffer.ByteBuf
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips.java
- org.jspecify.annotations.Nullable
- Core
- SpaceRS.java
- Shipyard.java
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.level.block.state.BlockState
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.world.level.Level
- net.minecraft.core.BlockPos
- SpaceSuitItem
- net.minecraft.core.Direction
- org.joml.Vector3d
- CelestialBody
- net.minecraft.core.BlockPos
- .register
- Ship
- LowGravity.java
- Override
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- EnvironmentAttributeSystemMixin.java
- ChunkMapMixin.java
- CockpitBlock.java
- Reentry.java
- Seat
- ElectrolyzerBlock
- .toSphere
- PlayerListMixin.java
- net.minecraft.world.item.Item
- Heat
- BatteryBlockEntity
- .orbit

## God Nodes (most connected - your core abstractions)
1. `Content` - 82 edges
2. `Ship` - 59 edges
3. `Core` - 48 edges
4. `Pose` - 38 edges
5. `Shipyard` - 33 edges
6. `LavaTubeLayout` - 28 edges
7. `Writer` - 27 edges
8. `ShipPhysics` - 24 edges
9. `ClientShips` - 22 edges
10. `Satellite` - 21 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `Core`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Mite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (60 total, 44 thin omitted)

### Community 0 - ".step"
Cohesion: 0.12
Nodes (5): ShipPhysics, Body, Engine, ShipyardData, Space

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (8): Temperature, Thrust, PoseTest, TemperatureTest, ThrustTest, CratersTest, LavaTubeLayoutTest, LowGravityTest

### Community 2 - "ShipRenderer.java"
Cohesion: 0.13
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 4 - "net.minecraft.world.level.block.Block"
Cohesion: 0.12
Nodes (5): OxygenGeneratorBlock, FuelTankBlock, FuelTankBlockEntity, CoreTrophyBlock, SeleniteBlock

### Community 12 - "Override"
Cohesion: 0.08
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.05
Nodes (13): LavaTube, Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE (+5 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.10
Nodes (5): CraterDensity, INSTANCE, Sampler, Craters, PolarFilter

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.20
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "ClientShips.java"
Cohesion: 0.15
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 23 - "org.jspecify.annotations.Nullable"
Cohesion: 0.11
Nodes (3): ElectrolyzerBlockEntity, FluidStacksResourceHandler, FluidStacksResourceHandler

### Community 27 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.19
Nodes (3): ContainerOpenersCounterMixin, PlayerMixin, SoundEngineMixin

### Community 29 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.18
Nodes (4): EntityMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, WorldBorderMixin

### Community 30 - "net.minecraft.world.level.Level"
Cohesion: 0.18
Nodes (3): MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock

### Community 32 - "SpaceSuitItem"
Cohesion: 0.19
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.10
Nodes (3): CableBlock, Net, SealBlock

### Community 38 - "Ship"
Cohesion: 0.16
Nodes (3): Pose, Ship, Move

## Knowledge Gaps
- **6 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+1 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 218 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **44 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `ShipHud.java`, `net.minecraft.world.level.block.Block`, `Shard.java`, `Air.java`, `Override`, `LavaTubeLayout`, `CraterDensity.java`, `DungeonMob.java`, `ShipPhysics.java`, `SpaceRSClient.java`, `org.jspecify.annotations.Nullable`, `Core`, `SpaceRS.java`, `net.minecraft.core.BlockPos`, `net.minecraft.core.Direction`, `net.minecraft.core.BlockPos`, `Override`, `Core.java`, `SpaceSuitItem.java`, `net.minecraft.world.item.Item`, `net.minecraft.world.entity.EntityType`, `de.spacers.life.SpaceSuitItem`, `net.neoforged.neoforge.registries.DeferredHolder`?**
  _High betweenness centrality (0.088) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _6 weakly-connected nodes found - possible missing edges._
- **Should `.step` be split into smaller, more focused modules?**
  _Cohesion score 0.12156448202959831 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `.step`, `ShipRenderer.java`, `org.joml.Vector3d`, `net.minecraft.core.BlockPos`, `.register`, `.assemble`, `Reentry.java`, `Seat`, `io.netty.buffer.ByteBuf`, `ClientShips.java`, `Shipyard.java`, `org.spongepowered.asm.mixin.injection.Inject`, `net.minecraft.world.level.Level`?**
  _High betweenness centrality (0.086) - this node is a cross-community bridge._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.06801346801346801 - nodes in this community are weakly interconnected._
- **Why does `Core` connect `Core` to `net.minecraft.core.Direction`, `net.minecraft.core.BlockPos`, `Override`, `Content.java`, `Override`, `Core.java`, `DungeonMob.java`, `net.minecraft.world.entity.EntityType`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._
- **Should `ShipRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.13333333333333333 - nodes in this community are weakly interconnected._