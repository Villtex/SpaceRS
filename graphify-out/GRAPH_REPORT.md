# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 28 files · ~6,887 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 293 nodes · 763 edges · 12 communities (6 shown, 6 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 32 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `b3021ada`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- PlayerListMixin.java
- Ship
- ClientShips.java
- SpaceRS.java
- Shipyard.java
- ShipRenderer.java
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips.java
- Pose

## God Nodes (most connected - your core abstractions)
1. `Ship` - 27 edges
2. `Shipyard` - 25 edges
3. `ClientShips` - 20 edges
4. `ShipyardData` - 15 edges
5. `Pose` - 15 edges
6. `ShipRenderer` - 11 edges
7. `ShipSync` - 11 edges
8. `ShipsPayload` - 9 edges
9. `ClientChunkCacheMixin` - 8 edges
10. `Entry` - 7 edges

## Surprising Connections (you probably didn't know these)
- `Entry` --references--> `Mesh`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/client/ShipRenderer.java
- `ShipsPayload` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipsPayload.java → src/main/java/de/spacers/ship/Ship.java
- `Ship` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/ship/Ship.java → src/main/java/de/spacers/ship/Pose.java
- `ShipyardData` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (12 total, 6 thin omitted)

### Community 1 - "Ship"
Cohesion: 0.15
Nodes (3): Ship, ShipCommands, ShipyardData

### Community 2 - "ClientShips.java"
Cohesion: 0.10
Nodes (4): ClientShips, Entry, MinecraftMixin, SoundEngineMixin

### Community 3 - "SpaceRS.java"
Cohesion: 0.06
Nodes (4): SpaceRSClient, ShipsPayload, ShipSync, SpaceRS

### Community 5 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 6 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.16
Nodes (6): ChunkMapMixin, LevelExtractorMixin, MultiPlayerGameModeMixin, PlayerMixin, ServerLevelMixin, ServerPlayerGameModeMixin

### Community 10 - "ClientShips.java"
Cohesion: 0.13
Nodes (3): ClientChunkCacheMixin, ClientLevelMixin, ParticleMixin

## Knowledge Gaps
- **6 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `ClientShips.java`, `SpaceRS.java`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.injection.Inject`, `Pose`?**
  _High betweenness centrality (0.149) - this node is a cross-community bridge._
- **Should `Ship` be split into smaller, more focused modules?**
  _Cohesion score 0.14616755793226383 - nodes in this community are weakly interconnected._
- **Why does `Shipyard` connect `Shipyard.java` to `PlayerListMixin.java`, `Ship`, `ClientShips.java`, `SpaceRS.java`, `org.spongepowered.asm.mixin.injection.Inject`, `ClientShips.java`?**
  _High betweenness centrality (0.089) - this node is a cross-community bridge._
- **Should `ClientShips.java` be split into smaller, more focused modules?**
  _Cohesion score 0.0990990990990991 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Pose` to `Ship`?**
  _High betweenness centrality (0.057) - this node is a cross-community bridge._
- **Should `SpaceRS.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06009783368273934 - nodes in this community are weakly interconnected._
- **Should `Shipyard.java` be split into smaller, more focused modules?**
  _Cohesion score 0.09230769230769231 - nodes in this community are weakly interconnected._