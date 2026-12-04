# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 73 files · ~25,991 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 888 nodes · 2665 edges · 47 communities (12 shown, 35 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 117 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `83240569`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ShipPhysics
- org.junit.jupiter.api.Test
- org.joml.Vector3d
- ShipHud.java
- org.jspecify.annotations.Nullable
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- SpaceSuitItem.java
- Content.java
- Ship
- Seat
- ClientChunkCacheMixin.java
- CraterDensity.java
- PlayerListMixin.java
- org.spongepowered.asm.mixin.Mixin
- EnvironmentAttributeSystemMixin.java
- SpaceRSClient.java
- io.netty.buffer.ByteBuf
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips.java
- FuelTankBlockEntity.java
- Air.java
- SpaceRS.java
- ShipyardData
- .register
- net.minecraft.server.level.ServerLevel
- net.minecraft.core.BlockPos
- OxygenGeneratorBlockEntity.java
- net.minecraft.world.level.block.state.BlockState
- net.minecraft.core.Direction
- Seat.java
- CockpitBlock.java
- BlockItemMixin.java
- ElectrolyzerBlock
- SolarPanelBlock
- ChunkMapMixin.java
- OxygenTankItem

## God Nodes (most connected - your core abstractions)
1. `Content` - 59 edges
2. `Ship` - 56 edges
3. `Pose` - 38 edges
4. `Shipyard` - 33 edges
5. `ShipPhysics` - 24 edges
6. `ClientShips` - 22 edges
7. `Body` - 20 edges
8. `ShipyardData` - 20 edges
9. `OxygenGeneratorBlockEntity` - 15 edges
10. `Move` - 15 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `OxygenTankItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenTankItem.java
- `Content` --references--> `BatteryBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/power/BatteryBlock.java
- `Content` --references--> `BatteryBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/power/BatteryBlockEntity.java
- `Content` --references--> `CableBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/power/CableBlock.java

## Import Cycles
- None detected.

## Communities (47 total, 35 thin omitted)

### Community 0 - "ShipPhysics"
Cohesion: 0.15
Nodes (3): ShipPhysics, Body, Engine

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (9): RigidBody, SphereMap, Thrust, OrbitTest, PoseTest, RigidBodyTest, SphereMapTest, ThrustTest (+1 more)

### Community 2 - "org.joml.Vector3d"
Cohesion: 0.06
Nodes (8): Entry, ShipRenderer, Draw, Mesh, Quad, SystemRenderer, Body, CelestialBody

### Community 6 - "SpaceSuitItem.java"
Cohesion: 0.07
Nodes (6): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock

### Community 11 - "Ship"
Cohesion: 0.24
Nodes (3): Pose, Ship, Move

### Community 14 - "CraterDensity.java"
Cohesion: 0.10
Nodes (5): CraterDensity, INSTANCE, Sampler, Craters, PolarFilter

### Community 16 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.21
Nodes (5): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, SoundEngineMixin, WorldBorderMixin

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.38
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 21 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.17
Nodes (3): EntityMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin

### Community 23 - "FuelTankBlockEntity.java"
Cohesion: 0.18
Nodes (3): FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 24 - "Air.java"
Cohesion: 0.10
Nodes (3): Air, LowGravity, LowGravityTest

### Community 27 - "ShipyardData"
Cohesion: 0.13
Nodes (3): ShipSync, ShipyardData, Space

## Knowledge Gaps
- **1 isolated node(s):** `INSTANCE`
  These have ≤1 connection - possible missing edges. (Counts symbols only; 163 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **35 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `ShipPhysics`, `org.joml.Vector3d`, `BlockItemMixin.java`, `SpaceSuitItem.java`, `Seat`, `io.netty.buffer.ByteBuf`, `org.spongepowered.asm.mixin.injection.Inject`, `ClientShips.java`, `ShipyardData`, `.register`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.094) - this node is a cross-community bridge._
- **What connects `INSTANCE` to the rest of the system?**
  _1 weakly-connected nodes found - possible missing edges._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.06153846153846154 - nodes in this community are weakly interconnected._
- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.core.Direction`, `ShipHud.java`, `org.jspecify.annotations.Nullable`, `Seat.java`, `SpaceSuitItem.java`, `ShipPhysics.java`, `OxygenTankItem`, `de.spacers.life.SpaceSuitItem`, `CraterDensity.java`, `SpaceRSClient.java`, `FuelTankBlockEntity.java`, `Air.java`, `net.minecraft.core.BlockPos`, `OxygenGeneratorBlockEntity.java`?**
  _High betweenness centrality (0.071) - this node is a cross-community bridge._
- **Should `org.joml.Vector3d` be split into smaller, more focused modules?**
  _Cohesion score 0.05750658472344162 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Ship` to `ShipPhysics`, `org.junit.jupiter.api.Test`, `org.joml.Vector3d`, `SpaceSuitItem.java`, `.toWorld`, `ShipyardData`, `.register`, `net.minecraft.server.level.ServerLevel`?**
  _High betweenness centrality (0.038) - this node is a cross-community bridge._
- **Should `ShipHud.java` be split into smaller, more focused modules?**
  _Cohesion score 0.13768115942028986 - nodes in this community are weakly interconnected._