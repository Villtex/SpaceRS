# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 31 files · ~8,488 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 329 nodes · 916 edges · 12 communities (7 shown, 5 thin omitted)
- Extraction: 95% EXTRACTED · 5% INFERRED · 0% AMBIGUOUS · INFERRED: 42 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `e96ba2b3`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- org.spongepowered.asm.mixin.Mixin
- .register
- ClientShips.java
- SpaceRS.java
- Shipyard.java
- ShipRenderer.java
- org.spongepowered.asm.mixin.injection.Inject
- ShipSync.java
- Ship

## God Nodes (most connected - your core abstractions)
1. `Ship` - 43 edges
2. `Shipyard` - 31 edges
3. `ClientShips` - 21 edges
4. `Pose` - 19 edges
5. `ShipyardData` - 16 edges
6. `ShipSync` - 14 edges
7. `ShipRenderer` - 11 edges
8. `SpaceRS` - 8 edges
9. `Entry` - 8 edges
10. `ShipCommands` - 8 edges

## Surprising Connections (you probably didn't know these)
- `Entry` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/ship/Ship.java
- `ShipsPayload` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipsPayload.java → src/main/java/de/spacers/ship/Ship.java
- `Shipyard` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/Shipyard.java → src/main/java/de/spacers/ship/Ship.java
- `ShipyardData` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Ship.java
- `ShipyardData` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Pose.java

## Import Cycles
- None detected.

## Communities (12 total, 5 thin omitted)

### Community 0 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.10
Nodes (8): ClientLevelMixin, ContainerOpenersCounterMixin, EntityMixin, ParticleMixin, PlayerListMixin, PlayerMixin, ServerLevelMixin, SoundEngineMixin

### Community 2 - "ClientShips.java"
Cohesion: 0.09
Nodes (4): ClientShips, ClientChunkCacheMixin, LevelExtractorMixin, MinecraftMixin

### Community 3 - "SpaceRS.java"
Cohesion: 0.07
Nodes (3): SpaceRSClient, ShipsPayload, SpaceRS

### Community 5 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (5): Entry, ShipRenderer, Draw, Mesh, Quad

### Community 6 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (4): BlockItemMixin, MultiPlayerGameModeMixin, ServerGamePacketListenerImplMixin, ServerPlayerGameModeMixin

### Community 10 - "ShipSync.java"
Cohesion: 0.12
Nodes (3): ChunkMapMixin, ShipSync, ShipyardData

### Community 11 - "Ship"
Cohesion: 0.12
Nodes (3): Pose, Ship, PoseTest

## Knowledge Gaps
- **5 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `org.spongepowered.asm.mixin.Mixin`, `.register`, `ClientShips.java`, `SpaceRS.java`, `Shipyard.java`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.injection.Inject`, `ShipSync.java`?**
  _High betweenness centrality (0.228) - this node is a cross-community bridge._
- **Should `org.spongepowered.asm.mixin.Mixin` be split into smaller, more focused modules?**
  _Cohesion score 0.09577677224736049 - nodes in this community are weakly interconnected._
- **Why does `Shipyard` connect `Shipyard.java` to `org.spongepowered.asm.mixin.Mixin`, `ClientShips.java`, `SpaceRS.java`, `org.spongepowered.asm.mixin.injection.Inject`, `ShipSync.java`, `Ship`?**
  _High betweenness centrality (0.099) - this node is a cross-community bridge._
- **Should `ClientShips.java` be split into smaller, more focused modules?**
  _Cohesion score 0.0931174089068826 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Ship` to `.register`, `ShipSync.java`, `Shipyard.java`?**
  _High betweenness centrality (0.056) - this node is a cross-community bridge._
- **Should `SpaceRS.java` be split into smaller, more focused modules?**
  _Cohesion score 0.07422402159244265 - nodes in this community are weakly interconnected._
- **Should `Shipyard.java` be split into smaller, more focused modules?**
  _Cohesion score 0.11724137931034483 - nodes in this community are weakly interconnected._