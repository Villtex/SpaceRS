# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 54 files · ~18,996 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 626 nodes · 1839 edges · 21 communities (8 shown, 13 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 109 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `b5cd4849`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- org.joml.Vector3d
- org.junit.jupiter.api.Test
- ClientShips.java
- ShipHud.java
- .register
- ShipRenderer.java
- Shipyard.java
- Content.java
- Ship
- CockpitBlock.java
- PilotPayload
- ShipPhysics.java
- SpaceRSClient.java
- SpaceRS
- ShipsPayload

## God Nodes (most connected - your core abstractions)
1. `Ship` - 54 edges
2. `Pose` - 42 edges
3. `Shipyard` - 33 edges
4. `Content` - 26 edges
5. `ClientShips` - 22 edges
6. `ShipPhysics` - 22 edges
7. `ShipyardData` - 20 edges
8. `Body` - 19 edges
9. `SpaceRS` - 15 edges
10. `RigidBody` - 15 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/client/SystemRenderer.java → src/main/java/de/spacers/ship/Pose.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `Content` --references--> `CockpitBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/ship/CockpitBlock.java
- `Content` --references--> `EngineBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/ship/EngineBlock.java

## Import Cycles
- None detected.

## Communities (21 total, 13 thin omitted)

### Community 0 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (5): RigidBody, ShipPhysics, Body, Engine, RigidBodyTest

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (6): SphereMap, Thrust, OrbitTest, PoseTest, SphereMapTest, ThrustTest

### Community 2 - "ClientShips.java"
Cohesion: 0.08
Nodes (6): ClientShips, Entry, ClientChunkCacheMixin, ClientLevelMixin, EntityMixin, SoundEngineMixin

### Community 5 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (6): ShipRenderer, Draw, Mesh, Quad, SystemRenderer, Body

### Community 6 - "Shipyard.java"
Cohesion: 0.05
Nodes (13): BlockItemMixin, ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, MinecraftMixin, MultiPlayerGameModeMixin, ParticleMixin, PlayerListMixin (+5 more)

### Community 10 - "Content.java"
Cohesion: 0.05
Nodes (4): Content, FuelTankBlock, FuelTankBlockEntity, Seat

### Community 11 - "Ship"
Cohesion: 0.09
Nodes (7): Pose, Ship, ShipSync, ShipyardData, Control, Space, Move

### Community 20 - "SpaceRS"
Cohesion: 0.39
Nodes (4): AssistPayload, SteerPayload, TransitionPayload, SpaceRS

## Knowledge Gaps
- **13 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `org.joml.Vector3d`, `ClientShips.java`, `.register`, `ShipRenderer.java`, `Shipyard.java`, `Content.java`, `ShipsPayload`?**
  _High betweenness centrality (0.135) - this node is a cross-community bridge._
- **Should `org.joml.Vector3d` be split into smaller, more focused modules?**
  _Cohesion score 0.10352941176470588 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Ship` to `org.joml.Vector3d`, `org.junit.jupiter.api.Test`, `ClientShips.java`, `ShipRenderer.java`, `Shipyard.java`?**
  _High betweenness centrality (0.070) - this node is a cross-community bridge._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.07256894049346879 - nodes in this community are weakly interconnected._
- **Why does `Seat` connect `Content.java` to `Ship`, `ShipHud.java`, `Shipyard.java`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Should `ClientShips.java` be split into smaller, more focused modules?**
  _Cohesion score 0.08 - nodes in this community are weakly interconnected._
- **Should `ShipRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.07312925170068027 - nodes in this community are weakly interconnected._