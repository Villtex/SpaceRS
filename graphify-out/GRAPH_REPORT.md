# Graph Report - SpaceRS  (2026-12-03)

## Corpus Check
- 10 files · ~3,086 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 103 nodes · 206 edges · 10 communities (0 shown, 10 thin omitted)
- Extraction: 89% EXTRACTED · 11% INFERRED · 0% AMBIGUOUS · INFERRED: 23 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `f781a4c5`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- .register
- Ship
- Pose
- SpaceRS.java
- Shipyard

## God Nodes (most connected - your core abstractions)
1. `Ship` - 18 edges
2. `ShipyardData` - 14 edges
3. `Pose` - 13 edges
4. `Shipyard` - 12 edges
5. `ShipCommands` - 8 edges
6. `SpaceRS` - 5 edges
7. `PoseTest` - 4 edges

## Surprising Connections (you probably didn't know these)
- `Ship` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/ship/Ship.java → src/main/java/de/spacers/ship/Pose.java
- `ShipyardData` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (10 total, 10 thin omitted)

## Knowledge Gaps
- **10 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Pose` connect `Pose` to `.register`, `Ship`, `.assemble`?**
  _High betweenness centrality (0.128) - this node is a cross-community bridge._
- **Are the 7 inferred relationships involving `Pose` (e.g. with `.register()` and `.assemble()`) actually correct?**
  _`Pose` has 7 INFERRED edges - model-reasoned connections that need verification._
- **Why does `Ship` connect `Ship` to `.register`, `Pose`, `.assemble`?**
  _High betweenness centrality (0.102) - this node is a cross-community bridge._
- **Why does `Shipyard` connect `Shipyard` to `SpaceRS.java`, `Shipyard.java`, `.assemble`?**
  _High betweenness centrality (0.095) - this node is a cross-community bridge._