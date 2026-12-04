# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 79 files · ~32,755 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1085 nodes · 3159 edges · 42 communities (17 shown, 25 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 125 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `eec96d87`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ShipPhysics
- org.junit.jupiter.api.Test
- ShipHud.java
- net.minecraft.core.Direction
- Air.java
- SpaceSuitItem.java
- Content.java
- ShipRenderer
- Override
- LavaTube.java
- SealBlock.java
- PlayerListMixin.java
- org.spongepowered.asm.mixin.Mixin
- DungeonMob.java
- ShipPhysics.java
- SpaceRSClient.java
- io.netty.buffer.ByteBuf
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips.java
- net.minecraft.world.level.block.entity.BlockEntity
- Wisp
- SpaceRS.java
- Shipyard.java
- org.joml.Vector3d
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.world.item.ItemStack
- OxygenGeneratorBlockEntity.java
- CelestialBody
- net.minecraft.core.Direction
- EngineBlock.java
- Ship
- net.minecraft.core.BlockPos

## God Nodes (most connected - your core abstractions)
1. `Content` - 71 edges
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

## Communities (42 total, 25 thin omitted)

### Community 0 - "ShipPhysics"
Cohesion: 0.12
Nodes (5): RigidBody, ShipPhysics, Body, Engine, RigidBodyTest

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (10): SphereMap, Thrust, LowGravity, OrbitTest, PoseTest, SphereMapTest, ThrustTest, CratersTest (+2 more)

### Community 4 - "net.minecraft.core.Direction"
Cohesion: 0.07
Nodes (6): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, CockpitBlock, FuelTankBlock

### Community 6 - "SpaceSuitItem.java"
Cohesion: 0.11
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 11 - "ShipRenderer"
Cohesion: 0.44
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 12 - "Override"
Cohesion: 0.17
Nodes (3): Guardian, Mite, Wraith

### Community 13 - "LavaTube.java"
Cohesion: 0.05
Nodes (13): LavaTube, Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE (+5 more)

### Community 14 - "SealBlock.java"
Cohesion: 0.10
Nodes (5): CraterDensity, INSTANCE, Sampler, Craters, PolarFilter

### Community 16 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.20
Nodes (5): ContainerOpenersCounterMixin, PlayerMixin, ServerLevelMixin, SoundEngineMixin, WorldBorderMixin

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.22
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 21 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, ServerGamePacketListenerImplMixin

### Community 22 - "ClientShips.java"
Cohesion: 0.12
Nodes (4): ClientShips, Entry, ClientLevelMixin, ParticleMixin

### Community 29 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.16
Nodes (3): EnvironmentAttributeSystemMixin, LevelExtractorMixin, MinecraftMixin

### Community 30 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.08
Nodes (5): OxygenTankItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, Shard, PortBlock

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.11
Nodes (3): CableBlock, Net, SealBlock

### Community 37 - "Ship"
Cohesion: 0.05
Nodes (8): Pose, Seat, Ship, ShipCommands, ShipSync, ShipyardData, Control, Move

### Community 41 - "net.minecraft.core.BlockPos"
Cohesion: 0.17
Nodes (4): BatteryBlockEntity, ElectrolyzerBlockEntity, BlockEntity, FuelTankBlockEntity

## Knowledge Gaps
- **6 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+1 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 199 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **25 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `ShipPhysics`, `ShipRenderer.java`, `net.minecraft.core.BlockPos`, `ShipRenderer`, `ShipPhysics.java`, `io.netty.buffer.ByteBuf`, `org.spongepowered.asm.mixin.injection.Inject`, `ClientShips.java`, `Shipyard.java`, `net.minecraft.world.item.ItemStack`?**
  _High betweenness centrality (0.098) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _6 weakly-connected nodes found - possible missing edges._
- **Should `ShipPhysics` be split into smaller, more focused modules?**
  _Cohesion score 0.1184939091915836 - nodes in this community are weakly interconnected._
- **Why does `Content` connect `Content.java` to `ShipHud.java`, `net.minecraft.core.Direction`, `Air.java`, `SpaceSuitItem.java`, `net.minecraft.core.BlockPos`, `Override`, `LavaTube.java`, `SealBlock.java`, `DungeonMob.java`, `SpaceRSClient.java`, `net.minecraft.world.level.block.entity.BlockEntity`, `Wisp`, `SpaceRS.java`, `net.minecraft.world.item.ItemStack`, `OxygenGeneratorBlockEntity.java`?**
  _High betweenness centrality (0.088) - this node is a cross-community bridge._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.054987212276214836 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTube.java` to `ShipPhysics.java`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._
- **Should `ShipRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.1323529411764706 - nodes in this community are weakly interconnected._