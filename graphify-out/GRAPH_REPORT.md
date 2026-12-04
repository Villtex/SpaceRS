# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 34 files · ~10,487 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 370 nodes · 1063 edges · 11 communities (6 shown, 5 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 69 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `466055cc`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.server.level.ServerLevel
- Pose
- ClientShips.java
- SpaceRS.java
- Shipyard.java
- ShipRenderer.java
- org.spongepowered.asm.mixin.injection.Inject
- Ship

## God Nodes (most connected - your core abstractions)
1. `Ship` - 47 edges
2. `Shipyard` - 32 edges
3. `Pose` - 23 edges
4. `ClientShips` - 21 edges
5. `ShipyardData` - 17 edges
6. `Body` - 14 edges
7. `ShipSync` - 14 edges
8. `RigidBody` - 13 edges
9. `ShipPhysics` - 12 edges
10. `ShipRenderer` - 11 edges

## Surprising Connections (you probably didn't know these)
- `Ship` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/ship/Ship.java → src/main/java/de/spacers/ship/Pose.java
- `ShipyardData` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Pose.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Entry` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/ship/Ship.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (11 total, 5 thin omitted)

### Community 1 - "Pose"
Cohesion: 0.13
Nodes (4): Pose, RigidBody, PoseTest, RigidBodyTest

### Community 2 - "ClientShips.java"
Cohesion: 0.07
Nodes (6): ClientShips, ClientChunkCacheMixin, ClientLevelMixin, LevelExtractorMixin, MinecraftMixin, ParticleMixin

### Community 3 - "SpaceRS.java"
Cohesion: 0.06
Nodes (5): SpaceRSClient, ChunkMapMixin, ShipsPayload, ShipSync, SpaceRS

### Community 5 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (5): Entry, ShipRenderer, Draw, Mesh, Quad

### Community 6 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.07
Nodes (9): BlockItemMixin, ContainerOpenersCounterMixin, EntityMixin, MultiPlayerGameModeMixin, PlayerListMixin, PlayerMixin, ServerGamePacketListenerImplMixin, ServerPlayerGameModeMixin (+1 more)

### Community 11 - "Ship"
Cohesion: 0.07
Nodes (3): Ship, ShipCommands, ShipyardData

## Knowledge Gaps
- **5 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `Pose`, `ClientShips.java`, `SpaceRS.java`, `Shipyard.java`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.injection.Inject`?**
  _High betweenness centrality (0.243) - this node is a cross-community bridge._
- **Should `Pose` be split into smaller, more focused modules?**
  _Cohesion score 0.13333333333333333 - nodes in this community are weakly interconnected._
- **Why does `Shipyard` connect `Shipyard.java` to `Ship`, `ClientShips.java`, `SpaceRS.java`, `org.spongepowered.asm.mixin.injection.Inject`?**
  _High betweenness centrality (0.090) - this node is a cross-community bridge._
- **Should `ClientShips.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06939890710382514 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Pose` to `net.minecraft.server.level.ServerLevel`, `ClientShips.java`, `Ship`?**
  _High betweenness centrality (0.045) - this node is a cross-community bridge._
- **Should `SpaceRS.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06168831168831169 - nodes in this community are weakly interconnected._
- **Should `Shipyard.java` be split into smaller, more focused modules?**
  _Cohesion score 0.12962962962962962 - nodes in this community are weakly interconnected._