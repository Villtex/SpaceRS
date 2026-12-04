# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 54 files · ~19,417 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 628 nodes · 1846 edges · 19 communities (9 shown, 10 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 110 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `e8aeebff`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- org.joml.Vector3d
- org.junit.jupiter.api.Test
- ClientShips.java
- ShipHud.java
- ShipRenderer.java
- SpaceRSClient.java
- Content.java
- Ship
- net.minecraft.core.BlockPos
- org.spongepowered.asm.mixin.injection.Inject
- io.netty.buffer.ByteBuf
- PilotPayload
- ShipSync.java
- SpaceRS.java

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
- `ShipHud` --references--> `PilotPayload`  [EXTRACTED]
  src/main/java/de/spacers/client/ShipHud.java → src/main/java/de/spacers/ship/PilotPayload.java
- `Body` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/client/SystemRenderer.java → src/main/java/de/spacers/ship/Pose.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `Content` --references--> `CockpitBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/ship/CockpitBlock.java

## Import Cycles
- None detected.

## Communities (19 total, 10 thin omitted)

### Community 0 - "org.joml.Vector3d"
Cohesion: 0.07
Nodes (7): CelestialBody, RigidBody, ShipPhysics, Body, Engine, Space, RigidBodyTest

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (6): SphereMap, Thrust, OrbitTest, PoseTest, SphereMapTest, ThrustTest

### Community 2 - "ClientShips.java"
Cohesion: 0.08
Nodes (4): ClientShips, Entry, SoundEngineMixin, Shipyard

### Community 5 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (6): ShipRenderer, Draw, Mesh, Quad, SystemRenderer, Body

### Community 10 - "Content.java"
Cohesion: 0.06
Nodes (4): Content, EngineBlock, FuelTankBlockEntity, Seat

### Community 11 - "Ship"
Cohesion: 0.08
Nodes (5): Pose, Ship, ShipCommands, ShipyardData, Move

### Community 12 - "net.minecraft.core.BlockPos"
Cohesion: 0.09
Nodes (5): ContainerOpenersCounterMixin, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, CockpitBlock, FuelTankBlock

### Community 13 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.05
Nodes (13): BlockItemMixin, ChunkMapMixin, ClientChunkCacheMixin, ClientLevelMixin, EntityMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, MinecraftMixin (+5 more)

### Community 14 - "io.netty.buffer.ByteBuf"
Cohesion: 0.39
Nodes (4): AssistPayload, ShipsPayload, SteerPayload, TransitionPayload

## Knowledge Gaps
- **10 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `org.joml.Vector3d`, `ClientShips.java`, `ShipRenderer.java`, `Content.java`, `net.minecraft.core.BlockPos`, `org.spongepowered.asm.mixin.injection.Inject`, `io.netty.buffer.ByteBuf`?**
  _High betweenness centrality (0.146) - this node is a cross-community bridge._
- **Should `org.joml.Vector3d` be split into smaller, more focused modules?**
  _Cohesion score 0.07256571640133284 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Ship` to `org.joml.Vector3d`, `org.junit.jupiter.api.Test`, `net.minecraft.core.BlockPos`, `ShipRenderer.java`?**
  _High betweenness centrality (0.059) - this node is a cross-community bridge._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.07755102040816327 - nodes in this community are weakly interconnected._
- **Why does `Shipyard` connect `ClientShips.java` to `Ship`, `net.minecraft.core.BlockPos`, `org.spongepowered.asm.mixin.injection.Inject`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `ClientShips.java` be split into smaller, more focused modules?**
  _Cohesion score 0.07624113475177305 - nodes in this community are weakly interconnected._
- **Should `ShipRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.07183673469387755 - nodes in this community are weakly interconnected._