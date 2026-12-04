# Graph Report - SpaceRS  (2026-12-04)

## Corpus Check
- 77 files · ~29,928 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 981 nodes · 2901 edges · 38 communities (13 shown, 25 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 127 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `4a505b8b`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ShipPhysics
- org.junit.jupiter.api.Test
- org.joml.Vector3d
- ShipHud.java
- net.minecraft.core.Direction
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- SpaceSuitItem.java
- Content.java
- Ship
- Seat.java
- Writer
- CraterDensity.java
- PlayerListMixin.java
- org.spongepowered.asm.mixin.Mixin
- EnvironmentAttributeSystemMixin.java
- ShipPhysics.java
- SpaceRSClient.java
- io.netty.buffer.ByteBuf
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips.java
- ElectrolyzerBlockEntity.java
- LavaTube.java
- SpaceRS.java
- ServerPlayerGameModeMixin.java
- com.mojang.serialization.MapCodec
- EntityMixin.java
- net.minecraft.core.BlockPos
- OxygenGeneratorBlockEntity.java
- EngineBlock.java
- CableBlock.java
- net.minecraft.world.level.block.state.BlockState
- CockpitBlock.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 63 edges
2. `Ship` - 56 edges
3. `Pose` - 38 edges
4. `Shipyard` - 33 edges
5. `Writer` - 27 edges
6. `ShipPhysics` - 24 edges
7. `ClientShips` - 22 edges
8. `Body` - 20 edges
9. `ShipyardData` - 20 edges
10. `LavaTubeLayout` - 15 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `SealBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/world/SealBlock.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `Body` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/client/SystemRenderer.java → src/main/java/de/spacers/ship/Pose.java
- `Entry` --references--> `Mesh`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/client/ShipRenderer.java

## Import Cycles
- None detected.

## Communities (38 total, 25 thin omitted)

### Community 0 - "ShipPhysics"
Cohesion: 0.11
Nodes (5): RigidBody, ShipPhysics, Body, Engine, RigidBodyTest

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (10): SphereMap, Thrust, Craters, OrbitTest, PoseTest, SphereMapTest, ThrustTest, CratersTest (+2 more)

### Community 2 - "org.joml.Vector3d"
Cohesion: 0.06
Nodes (7): ShipRenderer, Draw, Mesh, Quad, SystemRenderer, Body, CelestialBody

### Community 4 - "net.minecraft.core.Direction"
Cohesion: 0.11
Nodes (5): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, SolarPanelBlock

### Community 6 - "SpaceSuitItem.java"
Cohesion: 0.05
Nodes (6): Air, OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, LowGravity

### Community 11 - "Ship"
Cohesion: 0.05
Nodes (9): Pose, Ship, ShipCommands, ShipSync, Shipyard, ShipyardData, Control, Space (+1 more)

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (10): Piece, Writer, Fill, LavaTubeLayout, Chamber, Kind, ICE, ORE (+2 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.18
Nodes (3): CraterDensity, INSTANCE, Sampler

### Community 16 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.19
Nodes (5): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, SoundEngineMixin, WorldBorderMixin

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.38
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 21 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (4): ChunkMapMixin, ClientChunkCacheMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin

### Community 22 - "ClientShips.java"
Cohesion: 0.15
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 23 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.12
Nodes (3): FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

## Knowledge Gaps
- **5 isolated node(s):** `SUPPLY`, `ORE`, `TIDAL`, `ICE`, `INSTANCE`
  These have ≤1 connection - possible missing edges. (Counts symbols only; 179 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **25 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Ship` connect `Ship` to `ShipPhysics`, `org.joml.Vector3d`, `Seat.java`, `ShipPhysics.java`, `io.netty.buffer.ByteBuf`, `org.spongepowered.asm.mixin.injection.Inject`, `ClientShips.java`, `ServerPlayerGameModeMixin.java`, `EntityMixin.java`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.083) - this node is a cross-community bridge._
- **What connects `SUPPLY`, `ORE`, `TIDAL` to the rest of the system?**
  _5 weakly-connected nodes found - possible missing edges._
- **Should `ShipPhysics` be split into smaller, more focused modules?**
  _Cohesion score 0.11014492753623188 - nodes in this community are weakly interconnected._
- **Why does `Content` connect `Content.java` to `ShipHud.java`, `net.minecraft.core.Direction`, `net.minecraft.world.level.block.state.BlockState`, `SpaceSuitItem.java`, `CraterDensity.java`, `ShipPhysics.java`, `SpaceRSClient.java`, `ElectrolyzerBlockEntity.java`, `LavaTube.java`, `SpaceRS.java`, `com.mojang.serialization.MapCodec`, `OxygenGeneratorBlockEntity.java`?**
  _High betweenness centrality (0.065) - this node is a cross-community bridge._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.056189640035118525 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Ship` to `ShipPhysics`, `org.junit.jupiter.api.Test`, `org.joml.Vector3d`, `ServerPlayerGameModeMixin.java`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._
- **Should `org.joml.Vector3d` be split into smaller, more focused modules?**
  _Cohesion score 0.06229508196721312 - nodes in this community are weakly interconnected._