# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 81 files · ~34,354 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1151 nodes · 3378 edges · 55 communities (12 shown, 43 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 128 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `37a129c1`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- .step
- org.junit.jupiter.api.Test
- ShipRenderer.java
- ShipHud.java
- net.minecraft.world.level.block.Block
- Air.java
- SpaceSuitItem.java
- Content.java
- LavaTube.java
- Override
- LavaTubeLayout
- CraterDensity.java
- PlayerListMixin.java
- org.spongepowered.asm.mixin.Mixin
- DungeonMob.java
- SpaceRSClient.java
- io.netty.buffer.ByteBuf
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips.java
- org.jspecify.annotations.Nullable
- Core
- SpaceRS.java
- Shipyard.java
- net.minecraft.world.phys.Vec3
- Pose
- EnvironmentAttributeSystemMixin.java
- net.minecraft.world.level.Level
- net.minecraft.core.BlockPos
- net.minecraft.server.level.ServerLevel
- net.minecraft.core.Direction
- EngineBlock.java
- CoreSummonerBlock.java
- .get
- Ship
- net.minecraft.world.level.block.state.BlockState
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.sounds.SoundEvent
- BlockItemMixin.java
- CockpitBlock.java
- net.minecraft.server.level.ServerPlayer
- FuelTankBlockEntity
- Seat
- ShipyardData
- com.mojang.serialization.MapCodec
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

## Communities (55 total, 43 thin omitted)

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (9): SphereMap, Thrust, OrbitTest, PoseTest, SphereMapTest, ThrustTest, CratersTest, LavaTubeLayoutTest (+1 more)

### Community 2 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (7): ShipRenderer, Draw, Mesh, Quad, SystemRenderer, Body, CelestialBody

### Community 6 - "SpaceSuitItem.java"
Cohesion: 0.05
Nodes (5): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, Shard, LowGravity

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.13
Nodes (4): CraterDensity, INSTANCE, Sampler, Craters

### Community 16 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.21
Nodes (4): ContainerOpenersCounterMixin, LevelExtractorMixin, MultiPlayerGameModeMixin, SoundEngineMixin

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.22
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 21 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.16
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, WorldBorderMixin

### Community 22 - "ClientShips.java"
Cohesion: 0.15
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 27 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.14
Nodes (3): EntityMixin, PlayerMixin, ServerLevelMixin

### Community 32 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.17
Nodes (4): ShipPhysics, Body, Engine, Space

### Community 41 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.15
Nodes (4): BatteryBlock, BatteryBlockEntity, SolarPanelBlock, BlockEntity

## Knowledge Gaps
- **6 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+1 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 207 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **43 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `ShipHud.java`, `net.minecraft.world.level.block.Block`, `Air.java`, `SpaceSuitItem.java`, `LavaTube.java`, `Override`, `CraterDensity.java`, `DungeonMob.java`, `ShipPhysics.java`, `SpaceRSClient.java`, `org.jspecify.annotations.Nullable`, `Core`, `net.minecraft.core.BlockPos`, `CoreSummonerBlock.java`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.server.level.ServerPlayer`, `Core.java`, `com.mojang.serialization.MapCodec`, `net.minecraft.world.item.Item`, `net.minecraft.world.entity.EntityType`?**
  _High betweenness centrality (0.120) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _6 weakly-connected nodes found - possible missing edges._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.06708595387840671 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `.step`, `ShipRenderer.java`, `.get`, `BlockItemMixin.java`, `Seat`, `ShipyardData`, `io.netty.buffer.ByteBuf`, `ClientShips.java`, `Shipyard.java`, `net.minecraft.world.phys.Vec3`, `Pose`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.048) - this node is a cross-community bridge._
- **Should `ShipRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06868686868686869 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Pose` to `.step`, `org.junit.jupiter.api.Test`, `ShipRenderer.java`, `net.minecraft.server.level.ServerLevel`, `.get`, `Ship`, `org.spongepowered.asm.mixin.Mixin`, `ShipyardData`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `ShipHud.java` be split into smaller, more focused modules?**
  _Cohesion score 0.14624505928853754 - nodes in this community are weakly interconnected._