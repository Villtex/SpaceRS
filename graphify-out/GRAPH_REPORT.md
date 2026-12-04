# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 45 files · ~13,986 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 507 nodes · 1460 edges · 13 communities (9 shown, 4 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 84 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `9d2771d2`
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
- Content.java
- Ship
- net.minecraft.core.BlockPos

## God Nodes (most connected - your core abstractions)
1. `Ship` - 51 edges
2. `Shipyard` - 32 edges
3. `Content` - 29 edges
4. `Pose` - 23 edges
5. `ClientShips` - 22 edges
6. `Body` - 21 edges
7. `ShipyardData` - 19 edges
8. `ShipPhysics` - 17 edges
9. `RigidBody` - 14 edges
10. `Seat` - 14 edges

## Surprising Connections (you probably didn't know these)
- `Content` --references--> `CockpitBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/ship/CockpitBlock.java
- `Content` --references--> `EngineBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/ship/EngineBlock.java
- `Entry` --references--> `Mesh`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/client/ShipRenderer.java
- `Entry` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/ship/Ship.java
- `Ship` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/ship/Ship.java → src/main/java/de/spacers/ship/Pose.java

## Import Cycles
- None detected.

## Communities (13 total, 4 thin omitted)

### Community 0 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.14
Nodes (5): RigidBody, ShipPhysics, Body, Engine, RigidBodyTest

### Community 1 - "Pose"
Cohesion: 0.11
Nodes (4): Pose, Thrust, PoseTest, ThrustTest

### Community 2 - "ClientShips.java"
Cohesion: 0.07
Nodes (7): ClientShips, Entry, ClientChunkCacheMixin, ClientLevelMixin, LevelExtractorMixin, MinecraftMixin, ParticleMixin

### Community 3 - "SpaceRS.java"
Cohesion: 0.06
Nodes (6): ShipHud, SpaceRSClient, AssistPayload, PilotPayload, ShipsPayload, SpaceRS

### Community 5 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 6 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.08
Nodes (10): ChunkMapMixin, ContainerOpenersCounterMixin, EntityMixin, MultiPlayerGameModeMixin, PlayerListMixin, PlayerMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin (+2 more)

### Community 10 - "Content.java"
Cohesion: 0.05
Nodes (5): Content, FuelTankBlock, FuelTankBlockEntity, Seat, Control

### Community 11 - "Ship"
Cohesion: 0.07
Nodes (4): Ship, ShipCommands, ShipSync, ShipyardData

### Community 12 - "net.minecraft.core.BlockPos"
Cohesion: 0.08
Nodes (3): BlockItemMixin, CockpitBlock, EngineBlock

## Knowledge Gaps
- **4 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `Pose`, `ClientShips.java`, `SpaceRS.java`, `Shipyard.java`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.injection.Inject`, `Content.java`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.176) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.13765182186234817 - nodes in this community are weakly interconnected._
- **Why does `Content` connect `Content.java` to `Ship`, `SpaceRS.java`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.055) - this node is a cross-community bridge._
- **Should `Pose` be split into smaller, more focused modules?**
  _Cohesion score 0.1111111111111111 - nodes in this community are weakly interconnected._
- **Why does `Shipyard` connect `Shipyard.java` to `ClientShips.java`, `SpaceRS.java`, `org.spongepowered.asm.mixin.injection.Inject`, `Ship`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.053) - this node is a cross-community bridge._
- **Should `ClientShips.java` be split into smaller, more focused modules?**
  _Cohesion score 0.07288135593220339 - nodes in this community are weakly interconnected._
- **Should `SpaceRS.java` be split into smaller, more focused modules?**
  _Cohesion score 0.061581920903954805 - nodes in this community are weakly interconnected._