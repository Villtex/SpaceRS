# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 77 files · ~31,557 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 996 nodes · 2953 edges · 46 communities (13 shown, 33 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 124 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `1ac33ab3`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.server.level.ServerLevel
- org.junit.jupiter.api.Test
- org.joml.Vector3d
- ShipHud.java
- OxygenGeneratorBlock.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- SpaceSuitItem.java
- Content.java
- Pose
- Seat.java
- Writer
- CraterDensity.java
- PlayerListMixin.java
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.item.ItemStack
- SpaceRSClient.java
- io.netty.buffer.ByteBuf
- ClientChunkCacheMixin.java
- ClientShips.java
- ElectrolyzerBlockEntity.java
- LavaTube
- SpaceRS.java
- Shipyard.java
- ServerPlayerGameModeMixin.java
- org.joml.Vector3d
- EntityMixin.java
- net.minecraft.world.level.block.Block
- OxygenGeneratorBlockEntity.java
- ShipyardData
- CableBlock.java
- net.minecraft.core.BlockPos
- SolarPanelBlock.java
- .register
- Ship
- Air.java
- LowGravity.java
- net.minecraft.world.level.Level
- CelestialBody.java
- BatteryBlock
- BlockItemMixin.java
- .getGeoArmorRenderer

## God Nodes (most connected - your core abstractions)
1. `Content` - 62 edges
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
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `Shipyard` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/Shipyard.java → src/main/java/de/spacers/ship/Ship.java
- `Body` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/client/SystemRenderer.java → src/main/java/de/spacers/ship/Pose.java

## Import Cycles
- None detected.

## Communities (46 total, 33 thin omitted)

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (9): SphereMap, Thrust, OrbitTest, PoseTest, SphereMapTest, ThrustTest, CratersTest, LavaTubeLayoutTest (+1 more)

### Community 2 - "org.joml.Vector3d"
Cohesion: 0.07
Nodes (6): ShipRenderer, Draw, Mesh, Quad, SystemRenderer, Body

### Community 13 - "Writer"
Cohesion: 0.06
Nodes (12): Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER (+4 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.10
Nodes (5): CraterDensity, INSTANCE, Sampler, Craters, PolarFilter

### Community 16 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.14
Nodes (4): ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, SoundEngineMixin

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.25
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "ClientShips.java"
Cohesion: 0.16
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 23 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.15
Nodes (3): FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 27 - "ServerPlayerGameModeMixin.java"
Cohesion: 0.21
Nodes (4): MultiPlayerGameModeMixin, PlayerMixin, ServerPlayerGameModeMixin, WorldBorderMixin

### Community 28 - "org.joml.Vector3d"
Cohesion: 0.18
Nodes (3): RigidBody, Engine, RigidBodyTest

### Community 30 - "net.minecraft.world.level.block.Block"
Cohesion: 0.16
Nodes (3): ElectrolyzerBlock, PortBlock, FuelTankBlock

### Community 32 - "ShipyardData"
Cohesion: 0.18
Nodes (3): ShipSync, ShipyardData, Space

### Community 35 - "net.minecraft.core.BlockPos"
Cohesion: 0.15
Nodes (3): BatteryBlockEntity, SolarPanelBlock, BlockEntity

## Knowledge Gaps
- **6 isolated node(s):** `SUPPLY`, `ORE`, `TIDAL`, `ICE`, `SPAWNER` (+1 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 179 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **33 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `ShipyardData`, `org.joml.Vector3d`, `net.minecraft.core.BlockPos`, `.register`, `Pose`, `BlockItemMixin.java`, `Seat.java`, `io.netty.buffer.ByteBuf`, `ClientShips.java`, `Shipyard.java`, `ServerPlayerGameModeMixin.java`, `EntityMixin.java`?**
  _High betweenness centrality (0.081) - this node is a cross-community bridge._
- **What connects `SUPPLY`, `ORE`, `TIDAL` to the rest of the system?**
  _6 weakly-connected nodes found - possible missing edges._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.051251956181533644 - nodes in this community are weakly interconnected._
- **Why does `Content` connect `Content.java` to `CableBlock.java`, `ShipHud.java`, `net.minecraft.core.BlockPos`, `OxygenGeneratorBlock.java`, `SpaceSuitItem.java`, `Air.java`, `Seat.java`, `CraterDensity.java`, `net.minecraft.world.item.ItemStack`, `ShipPhysics.java`, `SpaceRSClient.java`, `ElectrolyzerBlockEntity.java`, `LavaTube`, `SpaceRS.java`, `net.minecraft.world.level.block.Block`, `OxygenGeneratorBlockEntity.java`?**
  _High betweenness centrality (0.060) - this node is a cross-community bridge._
- **Should `org.joml.Vector3d` be split into smaller, more focused modules?**
  _Cohesion score 0.07397959183673469 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `Writer` to `ShipPhysics.java`?**
  _High betweenness centrality (0.045) - this node is a cross-community bridge._
- **Should `ShipHud.java` be split into smaller, more focused modules?**
  _Cohesion score 0.13666666666666666 - nodes in this community are weakly interconnected._