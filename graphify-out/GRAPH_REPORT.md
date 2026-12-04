# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 81 files · ~34,408 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1156 nodes · 3382 edges · 45 communities (14 shown, 31 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 128 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `ad680697`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- .step
- org.junit.jupiter.api.Test
- ShipRenderer.java
- ShipHud.java
- net.minecraft.world.level.block.Block
- Shard.java
- SpaceSuitItem.java
- Content.java
- Override
- LavaTubeLayout
- CraterDensity.java
- SpaceRSClient.java
- io.netty.buffer.ByteBuf
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips.java
- org.jspecify.annotations.Nullable
- Core
- SpaceRS.java
- Shipyard.java
- .shipAt
- .toWorld
- net.minecraft.world.phys.Vec3
- net.minecraft.world.level.Level
- net.minecraft.core.BlockPos
- net.minecraft.server.level.ServerLevel
- net.minecraft.core.Direction
- CoreSummonerBlock.java
- .register
- Ship
- Satellite
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.sounds.SoundEvent
- ServerGamePacketListenerImplMixin.java
- CockpitBlock.java
- Seat
- net.minecraft.world.item.Item

## God Nodes (most connected - your core abstractions)
1. `Content` - 77 edges
2. `Ship` - 56 edges
3. `Core` - 38 edges
4. `Pose` - 38 edges
5. `Shipyard` - 33 edges
6. `LavaTubeLayout` - 28 edges
7. `Writer` - 27 edges
8. `ShipPhysics` - 24 edges
9. `ClientShips` - 22 edges
10. `Satellite` - 21 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `Core`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Mite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (45 total, 31 thin omitted)

### Community 0 - ".step"
Cohesion: 0.10
Nodes (5): RigidBody, ShipPhysics, Body, Engine, RigidBodyTest

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.09
Nodes (8): SphereMap, Thrust, OrbitTest, SphereMapTest, ThrustTest, CratersTest, LavaTubeLayoutTest, LowGravityTest

### Community 2 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (7): ShipRenderer, Draw, Mesh, Quad, SystemRenderer, Body, CelestialBody

### Community 4 - "net.minecraft.world.level.block.Block"
Cohesion: 0.09
Nodes (5): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, EngineBlock, FuelTankBlock

### Community 6 - "SpaceSuitItem.java"
Cohesion: 0.06
Nodes (5): Air, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, LowGravity

### Community 13 - "LavaTubeLayout"
Cohesion: 0.05
Nodes (13): LavaTube, Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE (+5 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.10
Nodes (5): CraterDensity, INSTANCE, Sampler, Craters, PolarFilter

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.31
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "ClientShips.java"
Cohesion: 0.15
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 23 - "org.jspecify.annotations.Nullable"
Cohesion: 0.09
Nodes (6): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, BlockEntity, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 26 - "Shipyard.java"
Cohesion: 0.09
Nodes (6): BlockItemMixin, ContainerOpenersCounterMixin, LevelExtractorMixin, SoundEngineMixin, WorldBorderMixin, Shipyard

### Community 30 - "net.minecraft.world.level.Level"
Cohesion: 0.15
Nodes (4): MultiPlayerGameModeMixin, PlayerListMixin, ServerPlayerGameModeMixin, PortBlock

### Community 32 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.17
Nodes (3): ShipSync, ShipyardData, Space

### Community 38 - "Ship"
Cohesion: 0.19
Nodes (3): Pose, Ship, Move

## Knowledge Gaps
- **6 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+1 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 209 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **31 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `ShipHud.java`, `net.minecraft.world.level.block.Block`, `Shard.java`, `SpaceSuitItem.java`, `Override`, `LavaTubeLayout`, `CraterDensity.java`, `DungeonMob.java`, `ShipPhysics.java`, `SpaceRSClient.java`, `org.jspecify.annotations.Nullable`, `Core`, `SpaceRS.java`, `net.minecraft.core.BlockPos`, `CoreSummonerBlock.java`, `Satellite`, `net.minecraft.sounds.SoundEvent`, `Core.java`, `net.minecraft.world.entity.EntityType`?**
  _High betweenness centrality (0.095) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _6 weakly-connected nodes found - possible missing edges._
- **Should `.step` be split into smaller, more focused modules?**
  _Cohesion score 0.09959183673469388 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `.step`, `net.minecraft.server.level.ServerLevel`, `ShipRenderer.java`, `.register`, `.assemble`, `ServerGamePacketListenerImplMixin.java`, `Seat`, `io.netty.buffer.ByteBuf`, `ClientShips.java`, `org.jspecify.annotations.Nullable`, `Shipyard.java`, `.shipAt`, `net.minecraft.world.phys.Vec3`, `net.minecraft.world.level.Level`?**
  _High betweenness centrality (0.067) - this node is a cross-community bridge._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.08748615725359911 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `ShipPhysics.java`?**
  _High betweenness centrality (0.066) - this node is a cross-community bridge._
- **Should `ShipRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06948051948051948 - nodes in this community are weakly interconnected._