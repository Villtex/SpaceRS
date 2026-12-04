# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 60 files · ~21,157 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 690 nodes · 1989 edges · 14 communities (9 shown, 5 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 110 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `e82e6d06`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.server.level.ServerLevel
- org.junit.jupiter.api.Test
- ClientShips.java
- SpaceRS.java
- Shipyard.java
- org.joml.Vector3d
- Content.java
- Ship
- CockpitBlock.java
- org.spongepowered.asm.mixin.injection.Inject
- ShipPhysics.java

## God Nodes (most connected - your core abstractions)
1. `Ship` - 56 edges
2. `Pose` - 38 edges
3. `Shipyard` - 33 edges
4. `Content` - 30 edges
5. `ShipPhysics` - 23 edges
6. `ClientShips` - 22 edges
7. `ShipyardData` - 20 edges
8. `Body` - 19 edges
9. `CelestialBody` - 15 edges
10. `Move` - 15 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/client/SystemRenderer.java → src/main/java/de/spacers/ship/Pose.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `Shipyard` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/Shipyard.java → src/main/java/de/spacers/ship/Ship.java
- `Entry` --references--> `Mesh`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/client/ShipRenderer.java

## Import Cycles
- None detected.

## Communities (14 total, 5 thin omitted)

### Community 0 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.09
Nodes (6): RigidBody, ShipPhysics, Body, Engine, Space, RigidBodyTest

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (9): SphereMap, Thrust, Craters, LowGravity, OrbitTest, SphereMapTest, ThrustTest, CratersTest (+1 more)

### Community 2 - "ClientShips.java"
Cohesion: 0.07
Nodes (6): ClientShips, Entry, EntityMixin, EnvironmentAttributeSystemMixin, MinecraftMixin, SoundEngineMixin

### Community 3 - "SpaceRS.java"
Cohesion: 0.05
Nodes (8): ShipHud, SpaceRSClient, AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload, SpaceRS

### Community 4 - "Shipyard.java"
Cohesion: 0.05
Nodes (4): FuelTankBlockEntity, Seat, Shipyard, Control

### Community 5 - "org.joml.Vector3d"
Cohesion: 0.06
Nodes (7): ShipRenderer, Draw, Mesh, Quad, SystemRenderer, Body, CelestialBody

### Community 10 - "Content.java"
Cohesion: 0.07
Nodes (4): Content, CraterDensity, INSTANCE, Sampler

### Community 11 - "Ship"
Cohesion: 0.07
Nodes (7): Pose, Ship, ShipCommands, ShipSync, ShipyardData, Move, PoseTest

### Community 13 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.06
Nodes (14): ChunkMapMixin, ClientChunkCacheMixin, ClientLevelMixin, ContainerOpenersCounterMixin, LevelExtractorMixin, MultiPlayerGameModeMixin, ParticleMixin, PlayerListMixin (+6 more)

## Knowledge Gaps
- **1 isolated node(s):** `INSTANCE`
  These have ≤1 connection - possible missing edges. (Counts symbols only; 132 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **5 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `ClientShips.java`, `SpaceRS.java`, `Shipyard.java`, `org.joml.Vector3d`, `org.spongepowered.asm.mixin.injection.Inject`, `ShipPhysics.java`?**
  _High betweenness centrality (0.125) - this node is a cross-community bridge._
- **What connects `INSTANCE` to the rest of the system?**
  _1 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.09117475160724722 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `org.spongepowered.asm.mixin.injection.Inject`, `ClientShips.java`, `org.joml.Vector3d`?**
  _High betweenness centrality (0.053) - this node is a cross-community bridge._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.05792349726775956 - nodes in this community are weakly interconnected._
- **Why does `Content` connect `Content.java` to `ShipPhysics.java`, `SpaceRS.java`, `Shipyard.java`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `ClientShips.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06918238993710692 - nodes in this community are weakly interconnected._