# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 64 files · ~22,651 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 758 nodes · 2182 edges · 35 communities (11 shown, 24 thin omitted)
- Extraction: 95% EXTRACTED · 5% INFERRED · 0% AMBIGUOUS · INFERRED: 114 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `1064e9e9`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ShipPhysics
- Pose
- ClientShips.java
- ShipHud.java
- Seat.java
- CelestialBody.java
- Content.java
- Ship
- net.minecraft.core.BlockPos
- org.spongepowered.asm.mixin.injection.Inject
- CraterDensity.java
- org.spongepowered.asm.mixin.Mixin
- PlayerListMixin.java
- net.minecraft.world.phys.Vec3
- SpaceRSClient.java
- io.netty.buffer.ByteBuf
- ClientLevelMixin.java
- SpaceSuitItem
- SpaceRS.java
- ShipRenderer
- Air.java
- .getGeoArmorRenderer

## God Nodes (most connected - your core abstractions)
1. `Ship` - 56 edges
2. `Content` - 42 edges
3. `Pose` - 38 edges
4. `Shipyard` - 33 edges
5. `ShipPhysics` - 23 edges
6. `ClientShips` - 22 edges
7. `ShipyardData` - 20 edges
8. `Body` - 19 edges
9. `SpaceSuitItem` - 18 edges
10. `CelestialBody` - 17 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `OxygenGeneratorBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlock.java
- `Content` --references--> `OxygenGeneratorBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlockEntity.java
- `Content` --references--> `SpaceSuitItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/SpaceSuitItem.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (35 total, 24 thin omitted)

### Community 0 - "ShipPhysics"
Cohesion: 0.12
Nodes (5): RigidBody, ShipPhysics, Body, Engine, RigidBodyTest

### Community 1 - "Pose"
Cohesion: 0.06
Nodes (11): SystemRenderer, Body, Pose, SphereMap, Thrust, OrbitTest, PoseTest, SphereMapTest (+3 more)

### Community 2 - "ClientShips.java"
Cohesion: 0.15
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 11 - "Ship"
Cohesion: 0.07
Nodes (7): Ship, ShipCommands, ShipSync, Shipyard, ShipyardData, Space, Move

### Community 12 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (8): OxygenGeneratorBlock, OxygenGeneratorBlockEntity, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, CockpitBlock, EngineBlock, FuelTankBlock, FuelTankBlockEntity

### Community 13 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.13
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, ServerLevelMixin

### Community 14 - "CraterDensity.java"
Cohesion: 0.13
Nodes (4): CraterDensity, INSTANCE, Sampler, Craters

### Community 15 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.14
Nodes (5): BlockItemMixin, LevelExtractorMixin, ServerGamePacketListenerImplMixin, SoundEngineMixin, WorldBorderMixin

### Community 16 - "PlayerListMixin.java"
Cohesion: 0.17
Nodes (3): ContainerOpenersCounterMixin, PlayerListMixin, PlayerMixin

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.38
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 29 - "ShipRenderer"
Cohesion: 0.44
Nodes (4): ShipRenderer, Draw, Mesh, Quad

## Knowledge Gaps
- **1 isolated node(s):** `INSTANCE`
  These have ≤1 connection - possible missing edges. (Counts symbols only; 146 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **24 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `ShipPhysics`, `Pose`, `ClientShips.java`, `Seat.java`, `ShipRenderer.java`, `CelestialBody.java`, `net.minecraft.core.BlockPos`, `org.spongepowered.asm.mixin.injection.Inject`, `org.spongepowered.asm.mixin.Mixin`, `net.minecraft.world.phys.Vec3`, `io.netty.buffer.ByteBuf`, `ShipRenderer`?**
  _High betweenness centrality (0.115) - this node is a cross-community bridge._
- **What connects `INSTANCE` to the rest of the system?**
  _1 weakly-connected nodes found - possible missing edges._
- **Should `ShipPhysics` be split into smaller, more focused modules?**
  _Cohesion score 0.11616161616161616 - nodes in this community are weakly interconnected._
- **Why does `Content` connect `Content.java` to `.suit`, `ShipHud.java`, `Seat.java`, `Ship`, `net.minecraft.core.BlockPos`, `CraterDensity.java`, `SpaceRSClient.java`, `ShipPhysics.java`, `SpaceSuitItem`, `SpaceSuitItem.java`, `Air.java`?**
  _High betweenness centrality (0.058) - this node is a cross-community bridge._
- **Should `Pose` be split into smaller, more focused modules?**
  _Cohesion score 0.05809979494190021 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Pose` to `ShipPhysics`, `ShipRenderer.java`, `Ship`, `net.minecraft.core.BlockPos`, `net.minecraft.world.phys.Vec3`, `ShipRenderer`?**
  _High betweenness centrality (0.046) - this node is a cross-community bridge._
- **Should `Seat.java` be split into smaller, more focused modules?**
  _Cohesion score 0.1341991341991342 - nodes in this community are weakly interconnected._