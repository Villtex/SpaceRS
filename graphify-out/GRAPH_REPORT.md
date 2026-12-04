# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 46 files · ~15,643 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 543 nodes · 1582 edges · 18 communities (7 shown, 11 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 95 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `5c03478b`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.server.level.ServerLevel
- org.junit.jupiter.api.Test
- ClientShips.java
- SpaceRS.java
- Shipyard.java
- ShipRenderer.java
- org.spongepowered.asm.mixin.injection.Inject
- Content.java
- Ship
- net.minecraft.core.BlockPos
- Seat.java
- ShipSync.java
- FuelTankBlockEntity.java
- EngineBlock
- FuelTankBlock

## God Nodes (most connected - your core abstractions)
1. `Ship` - 52 edges
2. `Pose` - 36 edges
3. `Shipyard` - 32 edges
4. `Content` - 26 edges
5. `ClientShips` - 22 edges
6. `Body` - 21 edges
7. `ShipPhysics` - 20 edges
8. `ShipyardData` - 19 edges
9. `RigidBody` - 15 edges
10. `Seat` - 14 edges

## Surprising Connections (you probably didn't know these)
- `Entry` --references--> `Mesh`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/client/ShipRenderer.java
- `Entry` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/ship/Pose.java
- `Entry` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/ship/Ship.java
- `Draw` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/client/ShipRenderer.java → src/main/java/de/spacers/ship/Pose.java
- `ShipyardData` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Pose.java

## Import Cycles
- None detected.

## Communities (18 total, 11 thin omitted)

### Community 0 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.08
Nodes (6): RigidBody, ShipPhysics, Body, Engine, ShipyardData, RigidBodyTest

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.11
Nodes (3): Thrust, PoseTest, ThrustTest

### Community 2 - "ClientShips.java"
Cohesion: 0.07
Nodes (7): ClientShips, Entry, ClientChunkCacheMixin, ClientLevelMixin, LevelExtractorMixin, ParticleMixin, SoundEngineMixin

### Community 3 - "SpaceRS.java"
Cohesion: 0.05
Nodes (7): ShipHud, SpaceRSClient, AssistPayload, PilotPayload, ShipsPayload, SteerPayload, SpaceRS

### Community 5 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 6 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.07
Nodes (11): BlockItemMixin, ChunkMapMixin, ContainerOpenersCounterMixin, EntityMixin, MinecraftMixin, MultiPlayerGameModeMixin, PlayerListMixin, PlayerMixin (+3 more)

### Community 11 - "Ship"
Cohesion: 0.08
Nodes (3): Pose, Ship, ShipCommands

## Knowledge Gaps
- **11 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `ClientShips.java`, `SpaceRS.java`, `Shipyard.java`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.injection.Inject`, `net.minecraft.core.BlockPos`, `Seat.java`?**
  _High betweenness centrality (0.156) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.07914970601537766 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `org.junit.jupiter.api.Test`, `ClientShips.java`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.injection.Inject`?**
  _High betweenness centrality (0.069) - this node is a cross-community bridge._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.11363636363636363 - nodes in this community are weakly interconnected._
- **Why does `Shipyard` connect `Shipyard.java` to `ClientShips.java`, `SpaceRS.java`, `org.spongepowered.asm.mixin.injection.Inject`, `Ship`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.047) - this node is a cross-community bridge._
- **Should `ClientShips.java` be split into smaller, more focused modules?**
  _Cohesion score 0.07268170426065163 - nodes in this community are weakly interconnected._
- **Should `SpaceRS.java` be split into smaller, more focused modules?**
  _Cohesion score 0.0518326545723806 - nodes in this community are weakly interconnected._