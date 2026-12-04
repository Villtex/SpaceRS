# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 68 files · ~24,419 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 823 nodes · 2423 edges · 32 communities (12 shown, 20 thin omitted)
- Extraction: 95% EXTRACTED · 5% INFERRED · 0% AMBIGUOUS · INFERRED: 115 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `dc4b44ac`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.server.level.ServerLevel
- org.junit.jupiter.api.Test
- ShipRenderer.java
- ShipHud.java
- net.minecraft.world.level.block.state.BlockState
- ChunkMapMixin.java
- SpaceSuitItem.java
- Content.java
- Ship
- org.jspecify.annotations.Nullable
- ClientChunkCacheMixin.java
- CraterDensity.java
- net.minecraft.world.level.Level
- org.spongepowered.asm.mixin.Mixin
- EnvironmentAttributeSystemMixin.java
- SpaceRSClient.java
- io.netty.buffer.ByteBuf
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips.java
- ElectrolyzerBlockEntity.java
- Air.java
- SpaceRS.java
- Shipyard.java
- SolarPanelBlock.java
- net.minecraft.world.level.block.entity.BlockEntity
- MultiPlayerGameModeMixin.java
- net.minecraft.core.BlockPos

## God Nodes (most connected - your core abstractions)
1. `Ship` - 56 edges
2. `Content` - 49 edges
3. `Pose` - 38 edges
4. `Shipyard` - 33 edges
5. `ShipPhysics` - 23 edges
6. `ClientShips` - 22 edges
7. `ShipyardData` - 20 edges
8. `Body` - 19 edges
9. `OxygenGeneratorBlockEntity` - 17 edges
10. `ElectrolyzerBlockEntity` - 17 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `OxygenGeneratorBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlock.java
- `Content` --references--> `OxygenGeneratorBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlockEntity.java
- `Content` --references--> `ElectrolyzerBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/power/ElectrolyzerBlock.java
- `Content` --references--> `ElectrolyzerBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/power/ElectrolyzerBlockEntity.java

## Import Cycles
- None detected.

## Communities (32 total, 20 thin omitted)

### Community 0 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.09
Nodes (6): RigidBody, ShipPhysics, Body, Engine, Space, RigidBodyTest

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (8): SphereMap, Thrust, OrbitTest, PoseTest, SphereMapTest, ThrustTest, CratersTest, LowGravityTest

### Community 2 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (6): ShipRenderer, Draw, Mesh, Quad, SystemRenderer, Body

### Community 4 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.11
Nodes (3): OxygenGeneratorBlock, ElectrolyzerBlock, EngineBlock

### Community 6 - "SpaceSuitItem.java"
Cohesion: 0.06
Nodes (4): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, LowGravity

### Community 11 - "Ship"
Cohesion: 0.06
Nodes (6): Pose, Ship, ShipCommands, ShipSync, ShipyardData, Move

### Community 12 - "org.jspecify.annotations.Nullable"
Cohesion: 0.11
Nodes (3): FuelTankBlockEntity, Seat, Control

### Community 14 - "CraterDensity.java"
Cohesion: 0.13
Nodes (4): CraterDensity, INSTANCE, Sampler, Craters

### Community 16 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.21
Nodes (4): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerListMixin, WorldBorderMixin

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.24
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 21 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.18
Nodes (3): EntityMixin, PlayerMixin, ServerLevelMixin

### Community 22 - "ClientShips.java"
Cohesion: 0.09
Nodes (6): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin, SoundEngineMixin

## Knowledge Gaps
- **1 isolated node(s):** `INSTANCE`
  These have ≤1 connection - possible missing edges. (Counts symbols only; 158 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **20 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `ShipRenderer.java`, `ChunkMapMixin.java`, `org.jspecify.annotations.Nullable`, `net.minecraft.world.level.Level`, `io.netty.buffer.ByteBuf`, `org.spongepowered.asm.mixin.injection.Inject`, `ClientShips.java`, `Air.java`, `Shipyard.java`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.103) - this node is a cross-community bridge._
- **What connects `INSTANCE` to the rest of the system?**
  _1 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.0904283447911158 - nodes in this community are weakly interconnected._
- **Why does `Content` connect `Content.java` to `ShipHud.java`, `net.minecraft.world.level.block.state.BlockState`, `SpaceSuitItem.java`, `org.jspecify.annotations.Nullable`, `CraterDensity.java`, `ShipPhysics.java`, `SpaceRSClient.java`, `ElectrolyzerBlockEntity.java`, `SpaceRS.java`, `SolarPanelBlock.java`, `net.minecraft.world.level.block.entity.BlockEntity`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.065) - this node is a cross-community bridge._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.0786308973172988 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `org.junit.jupiter.api.Test`, `ShipRenderer.java`, `MultiPlayerGameModeMixin.java`?**
  _High betweenness centrality (0.042) - this node is a cross-community bridge._
- **Should `ShipRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.07428571428571429 - nodes in this community are weakly interconnected._