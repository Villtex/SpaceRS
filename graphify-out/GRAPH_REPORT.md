# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 89 files · ~43,073 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1296 nodes · 3865 edges · 52 communities (18 shown, 34 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 130 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `f479b3d7`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- MarsTerrain
- ShipPhysics
- .register
- ShipHud.java
- Ship
- net.minecraft.world.level.Level
- Air.java
- Content.java
- LavaTube.java
- Override
- LavaTubeLayout
- com.mojang.serialization.MapCodec
- Core
- ShipPhysics.java
- DungeonMob.java
- SpaceRSClient.java
- Override
- ClientChunkCacheMixin.java
- ClientShips.java
- OxygenGeneratorBlockEntity.java
- Override
- org.spongepowered.asm.mixin.Mixin
- Shipyard.java
- Pose
- BlockItemMixin.java
- net.minecraft.world.level.block.Block
- net.minecraft.world.level.Level
- ShipyardData
- net.minecraft.core.Direction
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- ShipRenderer.java
- net.minecraft.server.level.ServerPlayer
- Reentry.java
- org.junit.jupiter.api.Test
- Heat
- EnvironmentAttributeSystemMixin.java
- ClientShips.java
- LowGravity.java
- CoreTrophyBlock.java
- EngineBlock.java
- PlayerListMixin.java
- CelestialBody.java
- net.minecraft.server.level.ServerLevel
- SpaceSuitItem.java
- SpaceRS.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 83 edges
2. `Ship` - 59 edges
3. `Core` - 46 edges
4. `Pose` - 38 edges
5. `Shipyard` - 33 edges
6. `MarsTerrain` - 31 edges
7. `LavaTubeLayout` - 29 edges
8. `Writer` - 27 edges
9. `ShipPhysics` - 24 edges
10. `ClientShips` - 22 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `Content` --references--> `Entity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/world/CoreTrophyBlock.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (52 total, 34 thin omitted)

### Community 1 - "ShipPhysics"
Cohesion: 0.17
Nodes (3): RigidBody, Engine, RigidBodyTest

### Community 5 - "net.minecraft.world.level.Level"
Cohesion: 0.08
Nodes (6): OxygenTankItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, Shard, PortBlock, FuelTankBlock

### Community 11 - "LavaTube.java"
Cohesion: 0.07
Nodes (4): Seat, Control, LavaTube, Piece

### Community 12 - "Override"
Cohesion: 0.08
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.08
Nodes (9): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, HEIGHT, REGION, Sampler (+1 more)

### Community 16 - "ShipPhysics.java"
Cohesion: 0.08
Nodes (3): FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 20 - "Override"
Cohesion: 0.24
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "ClientShips.java"
Cohesion: 0.15
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 23 - "OxygenGeneratorBlockEntity.java"
Cohesion: 0.09
Nodes (3): BatteryBlockEntity, ElectrolyzerBlockEntity, BlockEntity

### Community 26 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.20
Nodes (4): ContainerOpenersCounterMixin, PlayerMixin, SoundEngineMixin, WorldBorderMixin

### Community 30 - "net.minecraft.world.level.block.Block"
Cohesion: 0.09
Nodes (5): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, SeleniteBlock

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.10
Nodes (3): CableBlock, Net, SealBlock

### Community 35 - "ShipRenderer.java"
Cohesion: 0.08
Nodes (6): ShipRenderer, Draw, Mesh, Quad, SystemRenderer, Body

### Community 38 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (11): Temperature, SphereMap, Thrust, OrbitTest, PoseTest, SphereMapTest, TemperatureTest, ThrustTest (+3 more)

### Community 45 - "CoreTrophyBlock.java"
Cohesion: 0.11
Nodes (4): CockpitBlock, CoreSummonerBlock, CoreTrophyBlock, Entity

### Community 52 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.17
Nodes (3): ShipPhysics, Body, Space

### Community 53 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

## Knowledge Gaps
- **8 isolated node(s):** `HEIGHT`, `REGION`, `ICE`, `ORE`, `SPAWNER` (+3 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 220 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **34 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.Direction`, `ShipHud.java`, `net.minecraft.world.level.Level`, `Air.java`, `LavaTube.java`, `Override`, `CoreTrophyBlock.java`, `com.mojang.serialization.MapCodec`, `Core.java`, `ShipPhysics.java`, `DungeonMob.java`, `SpaceRSClient.java`, `SpaceSuitItem.java`, `OxygenGeneratorBlockEntity.java`, `SpaceRS.java`, `Override`, `net.minecraft.world.level.block.Block`?**
  _High betweenness centrality (0.100) - this node is a cross-community bridge._
- **What connects `HEIGHT`, `REGION`, `ICE` to the rest of the system?**
  _8 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.Level` be split into smaller, more focused modules?**
  _Cohesion score 0.0803633822501747 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `ShipyardData`, `ShipPhysics`, `org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable`, `ShipRenderer.java`, `net.minecraft.server.level.ServerPlayer`, `Reentry.java`, `.register`, `LavaTube.java`, `net.minecraft.server.level.ServerLevel`, `Override`, `ClientShips.java`, `OxygenGeneratorBlockEntity.java`, `.assemble`, `org.spongepowered.asm.mixin.Mixin`, `Shipyard.java`, `Pose`, `BlockItemMixin.java`?**
  _High betweenness centrality (0.057) - this node is a cross-community bridge._
- **Should `Content.java` be split into smaller, more focused modules?**
  _Cohesion score 0.049019607843137254 - nodes in this community are weakly interconnected._
- **Why does `Core` connect `Core` to `Content.java`, `LavaTube.java`, `Override`, `CoreTrophyBlock.java`, `Core.java`, `DungeonMob.java`, `OxygenGeneratorBlockEntity.java`, `Override`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `LavaTube.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06547619047619048 - nodes in this community are weakly interconnected._