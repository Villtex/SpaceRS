# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 28 files · ~6,714 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 286 nodes · 750 edges · 10 communities (6 shown, 4 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 32 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `24d71719`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- PlayerListMixin.java
- Ship
- SpaceRS.java
- Shipyard.java
- ShipRenderer.java
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips.java

## God Nodes (most connected - your core abstractions)
1. `Ship` - 29 edges
2. `Shipyard` - 26 edges
3. `ClientShips` - 19 edges
4. `ShipyardData` - 15 edges
5. `Pose` - 15 edges
6. `ShipSync` - 11 edges
7. `ShipRenderer` - 11 edges
8. `ShipsPayload` - 9 edges
9. `ClientChunkCacheMixin` - 8 edges
10. `ShipCommands` - 7 edges

## Surprising Connections (you probably didn't know these)
- `Entry` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/ship/Ship.java
- `ShipsPayload` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipsPayload.java → src/main/java/de/spacers/ship/Ship.java
- `Ship` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/ship/Ship.java → src/main/java/de/spacers/ship/Pose.java
- `ShipyardData` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Ship.java
- `Entry` --references--> `Mesh`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/client/ShipRenderer.java

## Import Cycles
- None detected.

## Communities (10 total, 4 thin omitted)

### Community 0 - "PlayerListMixin.java"
Cohesion: 0.16
Nodes (3): ContainerOpenersCounterMixin, PlayerListMixin, SoundEngineMixin

### Community 1 - "Ship"
Cohesion: 0.08
Nodes (5): Pose, Ship, ShipCommands, ShipyardData, PoseTest

### Community 3 - "SpaceRS.java"
Cohesion: 0.08
Nodes (4): ChunkMapMixin, ShipsPayload, ShipSync, SpaceRS

### Community 5 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (6): Entry, ShipRenderer, Draw, Mesh, Quad, SpaceRSClient

### Community 6 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.23
Nodes (3): MultiPlayerGameModeMixin, ServerLevelMixin, ServerPlayerGameModeMixin

### Community 10 - "ClientShips.java"
Cohesion: 0.09
Nodes (7): ClientShips, ClientChunkCacheMixin, ClientLevelMixin, LevelExtractorMixin, MinecraftMixin, ParticleMixin, PlayerMixin

## Knowledge Gaps
- **4 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `SpaceRS.java`, `Shipyard.java`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.injection.Inject`, `ClientShips.java`?**
  _High betweenness centrality (0.192) - this node is a cross-community bridge._
- **Should `Ship` be split into smaller, more focused modules?**
  _Cohesion score 0.08196721311475409 - nodes in this community are weakly interconnected._
- **Why does `Shipyard` connect `Shipyard.java` to `PlayerListMixin.java`, `Ship`, `SpaceRS.java`, `org.spongepowered.asm.mixin.injection.Inject`, `ClientShips.java`?**
  _High betweenness centrality (0.095) - this node is a cross-community bridge._
- **Should `SpaceRS.java` be split into smaller, more focused modules?**
  _Cohesion score 0.0782051282051282 - nodes in this community are weakly interconnected._
- **Should `Shipyard.java` be split into smaller, more focused modules?**
  _Cohesion score 0.0846774193548387 - nodes in this community are weakly interconnected._
- **Should `ShipRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.07342995169082125 - nodes in this community are weakly interconnected._
- **Should `ClientShips.java` be split into smaller, more focused modules?**
  _Cohesion score 0.08646616541353383 - nodes in this community are weakly interconnected._