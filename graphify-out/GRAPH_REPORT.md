# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 51 files · ~17,329 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 594 nodes · 1741 edges · 27 communities (6 shown, 21 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 107 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `e7a2f44f`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.server.level.ServerLevel
- org.junit.jupiter.api.Test
- ClientChunkCacheMixin.java
- ShipHud.java
- ShipRenderer.java
- org.spongepowered.asm.mixin.injection.Inject
- Content.java
- Ship
- net.minecraft.world.level.block.state.BlockState
- net.minecraft.core.BlockPos
- FuelTankBlockEntity.java
- FuelTankBlock.java
- ShipyardData
- net.minecraft.world.level.Level
- SpaceRSClient.java
- SpaceRS
- Shipyard
- TransitionPayload
- Space.java
- ChunkMapMixin.java
- AssistPayload

## God Nodes (most connected - your core abstractions)
1. `Ship` - 54 edges
2. `Pose` - 38 edges
3. `Shipyard` - 34 edges
4. `Content` - 26 edges
5. `ShipPhysics` - 22 edges
6. `ClientShips` - 22 edges
7. `Body` - 21 edges
8. `ShipyardData` - 20 edges
9. `SpaceRS` - 15 edges
10. `Seat` - 15 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `Seat`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/ship/Seat.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `ShipyardData` --references--> `Body`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/ShipPhysics.java
- `Shipyard` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/Shipyard.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (27 total, 21 thin omitted)

### Community 0 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.10
Nodes (5): RigidBody, ShipPhysics, Body, Engine, RigidBodyTest

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.10
Nodes (5): SphereMap, Thrust, PoseTest, SphereMapTest, ThrustTest

### Community 5 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 6 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.05
Nodes (15): ClientShips, Entry, BlockItemMixin, ClientLevelMixin, ContainerOpenersCounterMixin, EntityMixin, LevelExtractorMixin, MinecraftMixin (+7 more)

### Community 11 - "Ship"
Cohesion: 0.08
Nodes (4): Pose, Ship, ShipCommands, Move

### Community 20 - "SpaceRS"
Cohesion: 0.33
Nodes (3): PilotPayload, ShipsPayload, SpaceRS

## Knowledge Gaps
- **21 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `ClientChunkCacheMixin.java`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.injection.Inject`, `net.minecraft.core.BlockPos`, `ShipyardData`, `SpaceRS`, `Shipyard`?**
  _High betweenness centrality (0.143) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.09713487071977638 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `org.junit.jupiter.api.Test`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.injection.Inject`, `ShipyardData`, `Shipyard`?**
  _High betweenness centrality (0.065) - this node is a cross-community bridge._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.09915966386554621 - nodes in this community are weakly interconnected._
- **Why does `Shipyard` connect `Shipyard` to `ClientChunkCacheMixin.java`, `Shipyard.java`, `org.spongepowered.asm.mixin.injection.Inject`, `Ship`, `ShipyardData`, `net.minecraft.world.level.Level`, `SpaceRS.java`, `ChunkMapMixin.java`?**
  _High betweenness centrality (0.043) - this node is a cross-community bridge._
- **Should `ShipRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.10037878787878787 - nodes in this community are weakly interconnected._
- **Should `org.spongepowered.asm.mixin.injection.Inject` be split into smaller, more focused modules?**
  _Cohesion score 0.05088495575221239 - nodes in this community are weakly interconnected._