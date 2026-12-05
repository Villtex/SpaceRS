# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 86 files · ~37,487 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1220 nodes · 3640 edges · 50 communities (16 shown, 34 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 130 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `ba07277d`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- org.joml.Vector3d
- org.junit.jupiter.api.Test
- ShipRenderer.java
- ShipHud.java
- net.minecraft.world.entity.EntityType
- Air.java
- Content.java
- Override
- LavaTube.java
- CraterDensity.java
- net.minecraft.server.level.ServerLevel
- Core.java
- SpaceRSClient.java
- identifier
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips.java
- net.minecraft.core.BlockPos
- Override
- SpaceRS.java
- org.spongepowered.asm.mixin.Mixin
- Shipyard.java
- net.minecraft.world.level.Level
- Ship
- net.minecraft.world.level.block.Block
- OxygenGeneratorBlockEntity.java
- net.minecraft.server.level.ServerPlayer
- CableBlock.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- SystemRenderer
- CoreSummonerBlock.java
- .register
- Pose
- BlockItemMixin.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- LowGravity.java
- .tick
- net.minecraft.core.Direction
- Ship
- Core.java
- PlayerListMixin.java
- Heat
- SpaceSuitItem.java
- .orbit

## God Nodes (most connected - your core abstractions)
1. `Content` - 81 edges
2. `Ship` - 59 edges
3. `Core` - 48 edges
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
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `Content` --references--> `CoreTrophyBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/world/CoreTrophyBlock.java

## Import Cycles
- None detected.

## Communities (50 total, 34 thin omitted)

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (11): Temperature, RigidBody, ShipPhysics, Body, Thrust, RigidBodyTest, TemperatureTest, ThrustTest (+3 more)

### Community 2 - "ShipRenderer.java"
Cohesion: 0.12
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 12 - "Override"
Cohesion: 0.09
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTube.java"
Cohesion: 0.05
Nodes (13): LavaTube, Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE (+5 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.10
Nodes (5): CraterDensity, INSTANCE, Sampler, Craters, PolarFilter

### Community 20 - "identifier"
Cohesion: 0.25
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "ClientShips.java"
Cohesion: 0.20
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 23 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (6): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, BlockEntity, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 26 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.13
Nodes (6): ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, PlayerMixin, SoundEngineMixin, WorldBorderMixin

### Community 27 - "Shipyard.java"
Cohesion: 0.10
Nodes (4): EntityMixin, ServerLevelMixin, Seat, Shipyard

### Community 30 - "net.minecraft.world.level.block.Block"
Cohesion: 0.08
Nodes (7): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, EngineBlock, Engine, SeleniteBlock

### Community 32 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.16
Nodes (3): ShipSync, ShipyardData, Control

### Community 33 - "CableBlock.java"
Cohesion: 0.12
Nodes (3): CableBlock, Net, SealBlock

### Community 34 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable"
Cohesion: 0.18
Nodes (3): ChunkMapMixin, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin

### Community 44 - ".tick"
Cohesion: 0.20
Nodes (3): Space, SphereMap, SphereMapTest

### Community 53 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (4): OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

## Knowledge Gaps
- **6 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+1 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 215 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **34 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `org.junit.jupiter.api.Test`, `ShipHud.java`, `net.minecraft.world.entity.EntityType`, `Air.java`, `Override`, `LavaTube.java`, `CraterDensity.java`, `net.minecraft.server.level.ServerLevel`, `Core.java`, `SpaceRSClient.java`, `net.minecraft.core.BlockPos`, `Override`, `net.minecraft.world.level.block.Block`, `OxygenGeneratorBlockEntity.java`, `net.minecraft.server.level.ServerPlayer`, `CoreSummonerBlock.java`, `net.minecraft.core.Direction`, `Core.java`, `SpaceSuitItem.java`, `net.minecraft.world.entity.EntityType`?**
  _High betweenness centrality (0.109) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _6 weakly-connected nodes found - possible missing edges._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.05126050420168067 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `org.joml.Vector3d`, `org.junit.jupiter.api.Test`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable`, `net.minecraft.server.level.ServerPlayer`, `.register`, `BlockItemMixin.java`, `.transfer`, `Ship`, `ClientShips.java`, `identifier`, `ClientShips.java`, `net.minecraft.core.BlockPos`, `Shipyard.java`?**
  _High betweenness centrality (0.051) - this node is a cross-community bridge._
- **Should `ShipRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.12307692307692308 - nodes in this community are weakly interconnected._
- **Why does `Pose` connect `Ship` to `net.minecraft.server.level.ServerPlayer`, `org.junit.jupiter.api.Test`, `ShipRenderer.java`, `SystemRenderer`, `org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable`, `.register`, `Pose`, `org.joml.Vector3d`, `.transfer`, `Ship`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `Content.java` be split into smaller, more focused modules?**
  _Cohesion score 0.05480225988700565 - nodes in this community are weakly interconnected._