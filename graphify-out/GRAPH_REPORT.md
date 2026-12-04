# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 54 files · ~19,394 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 627 nodes · 1848 edges · 25 communities (7 shown, 18 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 110 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `7ecdb3e2`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- org.joml.Vector3d
- org.junit.jupiter.api.Test
- ClientShips.java
- SpaceRS.java
- ShipRenderer.java
- Shipyard.java
- Content.java
- Ship
- CockpitBlock.java
- org.spongepowered.asm.mixin.Mixin
- Seat.java
- net.minecraft.core.BlockPos
- EntityMixin.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- ShipSync.java
- CelestialBody.java
- ClientChunkCacheMixin.java
- ChunkMapMixin.java
- FuelTankBlockEntity.java
- PlayerListMixin.java
- org.spongepowered.asm.mixin.injection.Inject

## God Nodes (most connected - your core abstractions)
1. `Ship` - 56 edges
2. `Pose` - 38 edges
3. `Shipyard` - 33 edges
4. `Content` - 26 edges
5. `ShipPhysics` - 23 edges
6. `ClientShips` - 22 edges
7. `ShipyardData` - 20 edges
8. `Body` - 19 edges
9. `RigidBody` - 15 edges
10. `Move` - 14 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Entry` --references--> `Mesh`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/client/ShipRenderer.java
- `Entry` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/ship/Ship.java
- `Body` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/client/SystemRenderer.java → src/main/java/de/spacers/ship/Pose.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (25 total, 18 thin omitted)

### Community 0 - "org.joml.Vector3d"
Cohesion: 0.07
Nodes (7): CelestialBody, RigidBody, ShipPhysics, Body, Engine, Space, RigidBodyTest

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.11
Nodes (5): SphereMap, Thrust, OrbitTest, SphereMapTest, ThrustTest

### Community 2 - "ClientShips.java"
Cohesion: 0.10
Nodes (6): ClientShips, Entry, ClientLevelMixin, LevelExtractorMixin, ParticleMixin, SoundEngineMixin

### Community 3 - "SpaceRS.java"
Cohesion: 0.05
Nodes (8): ShipHud, SpaceRSClient, AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload, SpaceRS

### Community 5 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (6): ShipRenderer, Draw, Mesh, Quad, SystemRenderer, Body

### Community 11 - "Ship"
Cohesion: 0.06
Nodes (6): Pose, Ship, ShipCommands, ShipyardData, Move, PoseTest

### Community 13 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.17
Nodes (4): BlockItemMixin, ContainerOpenersCounterMixin, PlayerMixin, ServerLevelMixin

## Knowledge Gaps
- **18 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `org.joml.Vector3d`, `ClientShips.java`, `SpaceRS.java`, `ShipRenderer.java`, `Shipyard.java`, `org.spongepowered.asm.mixin.Mixin`, `Seat.java`, `net.minecraft.core.BlockPos`, `EntityMixin.java`, `org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable`?**
  _High betweenness centrality (0.146) - this node is a cross-community bridge._
- **Should `org.joml.Vector3d` be split into smaller, more focused modules?**
  _Cohesion score 0.07219548315438726 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Ship` to `org.joml.Vector3d`, `org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable`, `ShipRenderer.java`?**
  _High betweenness centrality (0.059) - this node is a cross-community bridge._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.11491935483870967 - nodes in this community are weakly interconnected._
- **Why does `Shipyard` connect `Shipyard.java` to `ClientShips.java`, `Ship`, `CockpitBlock.java`, `org.spongepowered.asm.mixin.Mixin`, `net.minecraft.core.BlockPos`, `EntityMixin.java`, `org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable`, `ClientChunkCacheMixin.java`, `ChunkMapMixin.java`, `PlayerListMixin.java`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `ClientShips.java` be split into smaller, more focused modules?**
  _Cohesion score 0.0966183574879227 - nodes in this community are weakly interconnected._
- **Should `SpaceRS.java` be split into smaller, more focused modules?**
  _Cohesion score 0.050957481337228175 - nodes in this community are weakly interconnected._