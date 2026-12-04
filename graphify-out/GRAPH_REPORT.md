# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 64 files · ~22,787 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 765 nodes · 2194 edges · 28 communities (11 shown, 17 thin omitted)
- Extraction: 95% EXTRACTED · 5% INFERRED · 0% AMBIGUOUS · INFERRED: 114 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `4a93f581`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ShipPhysics
- Pose
- ShipRenderer.java
- ShipHud.java
- ClientShips.java
- ChunkMapMixin.java
- SpaceSuitItem.java
- Content.java
- Ship
- net.minecraft.core.BlockPos
- org.spongepowered.asm.mixin.injection.Inject
- CraterDensity.java
- BlockItemMixin.java
- PlayerListMixin.java
- EnvironmentAttributeSystemMixin.java
- ShipPhysics.java
- SpaceRSClient.java
- io.netty.buffer.ByteBuf
- EntityMixin.java
- ClientLevelMixin.java
- Air.java
- SpaceRS.java
- Shipyard.java

## God Nodes (most connected - your core abstractions)
1. `Ship` - 56 edges
2. `Content` - 40 edges
3. `Pose` - 38 edges
4. `Shipyard` - 33 edges
5. `ShipPhysics` - 23 edges
6. `ClientShips` - 22 edges
7. `ShipyardData` - 20 edges
8. `Body` - 19 edges
9. `SpaceSuitItem` - 18 edges
10. `SpaceRS` - 16 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `OxygenGeneratorBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlockEntity.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `Content` --references--> `SpaceSuitItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/SpaceSuitItem.java
- `Shipyard` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/Shipyard.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (28 total, 17 thin omitted)

### Community 0 - "ShipPhysics"
Cohesion: 0.08
Nodes (8): RigidBody, ShipPhysics, Body, Engine, Space, SphereMap, RigidBodyTest, SphereMapTest

### Community 1 - "Pose"
Cohesion: 0.07
Nodes (7): Pose, Thrust, OrbitTest, PoseTest, ThrustTest, CratersTest, LowGravityTest

### Community 2 - "ShipRenderer.java"
Cohesion: 0.09
Nodes (6): ClientShips, Entry, ShipRenderer, Draw, Mesh, Quad

### Community 6 - "SpaceSuitItem.java"
Cohesion: 0.06
Nodes (4): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, LowGravity

### Community 10 - "Content.java"
Cohesion: 0.07
Nodes (3): Content, OxygenGeneratorBlock, FuelTankBlock

### Community 11 - "Ship"
Cohesion: 0.07
Nodes (5): Ship, ShipCommands, ShipyardData, Control, Move

### Community 12 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (7): OxygenGeneratorBlockEntity, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, CockpitBlock, EngineBlock, FuelTankBlockEntity, Seat

### Community 14 - "CraterDensity.java"
Cohesion: 0.13
Nodes (4): CraterDensity, INSTANCE, Sampler, Craters

### Community 16 - "PlayerListMixin.java"
Cohesion: 0.17
Nodes (5): ContainerOpenersCounterMixin, PlayerListMixin, PlayerMixin, SoundEngineMixin, WorldBorderMixin

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.38
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 24 - "Air.java"
Cohesion: 0.07
Nodes (4): SystemRenderer, Body, Air, CelestialBody

## Knowledge Gaps
- **1 isolated node(s):** `INSTANCE`
  These have ≤1 connection - possible missing edges. (Counts symbols only; 148 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **17 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `ShipPhysics`, `Pose`, `ShipRenderer.java`, `ClientShips.java`, `ChunkMapMixin.java`, `net.minecraft.core.BlockPos`, `org.spongepowered.asm.mixin.injection.Inject`, `BlockItemMixin.java`, `io.netty.buffer.ByteBuf`, `EntityMixin.java`, `Air.java`, `Shipyard.java`?**
  _High betweenness centrality (0.114) - this node is a cross-community bridge._
- **What connects `INSTANCE` to the rest of the system?**
  _1 weakly-connected nodes found - possible missing edges._
- **Should `ShipPhysics` be split into smaller, more focused modules?**
  _Cohesion score 0.07901668129938542 - nodes in this community are weakly interconnected._
- **Why does `Content` connect `Content.java` to `ShipHud.java`, `SpaceSuitItem.java`, `net.minecraft.core.BlockPos`, `CraterDensity.java`, `ShipPhysics.java`, `SpaceRSClient.java`, `SpaceRS.java`?**
  _High betweenness centrality (0.051) - this node is a cross-community bridge._
- **Should `Pose` be split into smaller, more focused modules?**
  _Cohesion score 0.06768905341089371 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Pose` to `ShipPhysics`, `ShipRenderer.java`, `Ship`, `net.minecraft.core.BlockPos`, `Air.java`?**
  _High betweenness centrality (0.046) - this node is a cross-community bridge._
- **Should `ShipRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.08637873754152824 - nodes in this community are weakly interconnected._