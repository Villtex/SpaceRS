# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 79 files · ~32,723 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1082 nodes · 3156 edges · 48 communities (16 shown, 32 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 125 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `1d6c33cf`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ShipPhysics
- .toWorld
- ShipRenderer.java
- ShipHud.java
- org.jspecify.annotations.Nullable
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- SpaceSuitItem.java
- Content
- Ship
- DungeonMob.java
- LavaTube.java
- SealBlock.java
- PlayerListMixin.java
- org.spongepowered.asm.mixin.Mixin
- Shard.java
- SpaceRSClient.java
- io.netty.buffer.ByteBuf
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips.java
- net.minecraft.world.level.block.entity.BlockEntity
- SpaceRS.java
- Shipyard.java
- org.junit.jupiter.api.Test
- org.joml.Vector3d
- net.minecraft.world.phys.Vec3
- net.minecraft.world.item.ItemStack
- OxygenGeneratorBlockEntity.java
- net.minecraft.server.level.ServerLevel
- net.minecraft.core.Direction
- net.minecraft.world.level.block.state.BlockState
- CockpitBlock.java
- .get
- ShipyardData
- .toSphere
- net.minecraft.core.BlockPos
- .axis
- BlockItemMixin.java
- .orbit

## God Nodes (most connected - your core abstractions)
1. `Content` - 70 edges
2. `Ship` - 56 edges
3. `Pose` - 38 edges
4. `Shipyard` - 33 edges
5. `LavaTubeLayout` - 28 edges
6. `Writer` - 26 edges
7. `ShipPhysics` - 24 edges
8. `ClientShips` - 22 edges
9. `Body` - 20 edges
10. `ShipyardData` - 20 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Mite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Wisp`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Wraith`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (48 total, 32 thin omitted)

### Community 0 - "ShipPhysics"
Cohesion: 0.20
Nodes (3): ShipPhysics, Body, Engine

### Community 2 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (7): ShipRenderer, Draw, Mesh, Quad, SystemRenderer, Body, CelestialBody

### Community 4 - "org.jspecify.annotations.Nullable"
Cohesion: 0.13
Nodes (3): OxygenGeneratorBlock, BatteryBlock, SolarPanelBlock

### Community 6 - "SpaceSuitItem.java"
Cohesion: 0.05
Nodes (5): Air, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, LowGravity

### Community 11 - "Ship"
Cohesion: 0.30
Nodes (3): Pose, Ship, Move

### Community 12 - "DungeonMob.java"
Cohesion: 0.05
Nodes (7): DungeonMob, Guardian, Mite, Wisp, Wraith, Seat, Control

### Community 13 - "LavaTube.java"
Cohesion: 0.05
Nodes (13): LavaTube, Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE (+5 more)

### Community 14 - "SealBlock.java"
Cohesion: 0.07
Nodes (6): CraterDensity, INSTANCE, Sampler, Craters, PolarFilter, SealBlock

### Community 16 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.18
Nodes (5): ContainerOpenersCounterMixin, PlayerMixin, ServerLevelMixin, SoundEngineMixin, WorldBorderMixin

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.38
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 21 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.13
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, ServerGamePacketListenerImplMixin

### Community 22 - "ClientShips.java"
Cohesion: 0.14
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 23 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.11
Nodes (4): ElectrolyzerBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 27 - "org.junit.jupiter.api.Test"
Cohesion: 0.17
Nodes (3): CratersTest, LavaTubeLayoutTest, LowGravityTest

### Community 30 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.14
Nodes (5): OxygenTankItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock, FuelTankBlock

### Community 35 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.14
Nodes (3): ElectrolyzerBlock, BlockEntity, EngineBlock

## Knowledge Gaps
- **6 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+1 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 198 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **32 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `ShipPhysics`, `net.minecraft.server.level.ServerLevel`, `ShipRenderer.java`, `.get`, `.assemble`, `ShipyardData`, `net.minecraft.core.BlockPos`, `BlockItemMixin.java`, `DungeonMob.java`, `io.netty.buffer.ByteBuf`, `org.spongepowered.asm.mixin.injection.Inject`, `ClientShips.java`, `Shipyard.java`, `net.minecraft.world.phys.Vec3`, `net.minecraft.world.item.ItemStack`?**
  _High betweenness centrality (0.076) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _6 weakly-connected nodes found - possible missing edges._
- **Should `ShipRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06918238993710692 - nodes in this community are weakly interconnected._
- **Why does `Content` connect `Content` to `ShipHud.java`, `org.jspecify.annotations.Nullable`, `SpaceSuitItem.java`, `DungeonMob.java`, `LavaTube.java`, `SealBlock.java`, `de.spacers.life.SpaceSuitItem`, `.mob`, `Shard.java`, `ShipPhysics.java`, `SpaceRSClient.java`, `net.minecraft.world.level.block.entity.BlockEntity`, `Content.java`, `SpaceRS.java`, `OxygenGeneratorBlockEntity.java`?**
  _High betweenness centrality (0.066) - this node is a cross-community bridge._
- **Should `ShipHud.java` be split into smaller, more focused modules?**
  _Cohesion score 0.14624505928853754 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTube.java` to `ShipPhysics.java`?**
  _High betweenness centrality (0.061) - this node is a cross-community bridge._
- **Should `org.jspecify.annotations.Nullable` be split into smaller, more focused modules?**
  _Cohesion score 0.13109243697478992 - nodes in this community are weakly interconnected._