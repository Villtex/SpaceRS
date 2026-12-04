# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 68 files · ~24,483 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 824 nodes · 2438 edges · 31 communities (10 shown, 21 thin omitted)
- Extraction: 95% EXTRACTED · 5% INFERRED · 0% AMBIGUOUS · INFERRED: 115 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `61ce1f36`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.server.level.ServerLevel
- org.junit.jupiter.api.Test
- ShipRenderer.java
- ShipHud.java
- net.minecraft.core.BlockPos
- ClientLevelMixin.java
- SpaceSuitItem.java
- Content.java
- Ship
- Seat.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- CraterDensity.java
- PlayerListMixin.java
- org.spongepowered.asm.mixin.Mixin
- EnvironmentAttributeSystemMixin.java
- ShipPhysics.java
- SpaceRSClient.java
- io.netty.buffer.ByteBuf
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips.java
- ElectrolyzerBlockEntity.java
- Air.java
- SpaceRS.java
- Shipyard.java
- net.minecraft.world.phys.Vec3
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.core.BlockPos

## God Nodes (most connected - your core abstractions)
1. `Ship` - 56 edges
2. `Content` - 48 edges
3. `Pose` - 38 edges
4. `Shipyard` - 33 edges
5. `ShipPhysics` - 23 edges
6. `ClientShips` - 22 edges
7. `ShipyardData` - 20 edges
8. `Body` - 19 edges
9. `SolarPanelBlock` - 17 edges
10. `OxygenGeneratorBlockEntity` - 17 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `SolarPanelBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/power/SolarPanelBlock.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `Content` --references--> `OxygenGeneratorBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlock.java
- `Content` --references--> `OxygenGeneratorBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlockEntity.java

## Import Cycles
- None detected.

## Communities (31 total, 21 thin omitted)

### Community 0 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.07
Nodes (7): CelestialBody, RigidBody, ShipPhysics, Body, Engine, Space, RigidBodyTest

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.10
Nodes (6): SphereMap, Thrust, OrbitTest, SphereMapTest, ThrustTest, CratersTest

### Community 2 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (6): ShipRenderer, Draw, Mesh, Quad, SystemRenderer, Body

### Community 4 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (11): OxygenGeneratorBlock, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, ElectrolyzerBlock, ElectrolyzerBlockEntity, SolarPanelBlock, BlockEntity, CockpitBlock (+3 more)

### Community 6 - "SpaceSuitItem.java"
Cohesion: 0.06
Nodes (5): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, LowGravity, LowGravityTest

### Community 11 - "Ship"
Cohesion: 0.05
Nodes (6): Pose, Ship, ShipCommands, ShipyardData, Move, PoseTest

### Community 14 - "CraterDensity.java"
Cohesion: 0.13
Nodes (4): CraterDensity, INSTANCE, Sampler, Craters

### Community 16 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.22
Nodes (4): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, WorldBorderMixin

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.23
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 21 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.14
Nodes (3): BlockItemMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin

## Knowledge Gaps
- **1 isolated node(s):** `INSTANCE`
  These have ≤1 connection - possible missing edges. (Counts symbols only; 157 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **21 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `ShipRenderer.java`, `net.minecraft.core.BlockPos`, `Seat.java`, `io.netty.buffer.ByteBuf`, `org.spongepowered.asm.mixin.injection.Inject`, `ClientShips.java`, `Shipyard.java`, `net.minecraft.world.phys.Vec3`?**
  _High betweenness centrality (0.100) - this node is a cross-community bridge._
- **What connects `INSTANCE` to the rest of the system?**
  _1 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.07108478341355054 - nodes in this community are weakly interconnected._
- **Why does `Content` connect `Content.java` to `net.minecraft.server.level.ServerLevel`, `ShipHud.java`, `net.minecraft.core.BlockPos`, `SpaceSuitItem.java`, `Seat.java`, `CraterDensity.java`, `SpaceRSClient.java`, `ElectrolyzerBlockEntity.java`, `SpaceRS.java`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.063) - this node is a cross-community bridge._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.1021021021021021 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `ShipRenderer.java`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.042) - this node is a cross-community bridge._
- **Should `ShipRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.07482993197278912 - nodes in this community are weakly interconnected._