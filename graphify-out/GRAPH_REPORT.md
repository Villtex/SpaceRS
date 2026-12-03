# Graph Report - SpaceRS  (2026-12-03)

## Corpus Check
- 18 files · ~4,958 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 205 nodes · 451 edges · 11 communities (4 shown, 7 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 25 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `0a1a8506`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Ship
- ClientChunkCacheMixin.java
- SpaceRS.java
- Shipyard.java
- ShipRenderer.java
- ShipSync.java
- ClientShips.java

## God Nodes (most connected - your core abstractions)
1. `Ship` - 19 edges
2. `Shipyard` - 16 edges
3. `ShipyardData` - 15 edges
4. `Pose` - 13 edges
5. `ShipsPayload` - 12 edges
6. `ShipSync` - 11 edges
7. `ClientShips` - 10 edges
8. `ShipRenderer` - 10 edges
9. `SpaceRS` - 8 edges
10. `ClientChunkCacheMixin` - 8 edges

## Surprising Connections (you probably didn't know these)
- `Entry` --references--> `Mesh`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/client/ShipRenderer.java
- `ShipsPayload` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipsPayload.java → src/main/java/de/spacers/ship/Ship.java
- `ShipyardData` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Ship.java
- `Ship` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/ship/Ship.java → src/main/java/de/spacers/ship/Pose.java

## Import Cycles
- None detected.

## Communities (11 total, 7 thin omitted)

### Community 1 - "Ship"
Cohesion: 0.10
Nodes (5): Pose, Ship, ShipCommands, ShipyardData, PoseTest

### Community 2 - "ClientChunkCacheMixin.java"
Cohesion: 0.16
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, LevelExtractorMixin

### Community 3 - "SpaceRS.java"
Cohesion: 0.10
Nodes (3): SpaceRSClient, ShipsPayload, SpaceRS

### Community 5 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

## Knowledge Gaps
- **7 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Shipyard` connect `Shipyard.java` to `Ship`, `ClientChunkCacheMixin.java`, `SpaceRS.java`?**
  _High betweenness centrality (0.106) - this node is a cross-community bridge._
- **Are the 7 inferred relationships involving `Pose` (e.g. with `.register()` and `.assemble()`) actually correct?**
  _`Pose` has 7 INFERRED edges - model-reasoned connections that need verification._
- **Should `Ship` be split into smaller, more focused modules?**
  _Cohesion score 0.10119047619047619 - nodes in this community are weakly interconnected._
- **Why does `ShipsPayload` connect `SpaceRS.java` to `Ship`, `ClientShips.java`, `ShipSync.java`?**
  _High betweenness centrality (0.103) - this node is a cross-community bridge._
- **Should `SpaceRS.java` be split into smaller, more focused modules?**
  _Cohesion score 0.0989247311827957 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `SpaceRS.java`?**
  _High betweenness centrality (0.095) - this node is a cross-community bridge._
- **Should `Shipyard.java` be split into smaller, more focused modules?**
  _Cohesion score 0.1286549707602339 - nodes in this community are weakly interconnected._