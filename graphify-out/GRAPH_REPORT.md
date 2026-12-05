# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 86 files · ~37,408 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1223 nodes · 3641 edges · 59 communities (14 shown, 45 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 130 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `34a3d726`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.server.level.ServerLevel
- org.junit.jupiter.api.Test
- ShipHud.java
- net.minecraft.world.entity.EntityType
- Air.java
- Content.java
- Override
- LavaTube.java
- CraterDensity.java
- net.minecraft.server.level.ServerLevel
- org.joml.Vector3d
- Core.java
- ShipPhysics.java
- identifier
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips.java
- net.minecraft.core.BlockPos
- Override
- SpaceRS.java
- org.spongepowered.asm.mixin.Mixin
- Shipyard.java
- net.minecraft.world.level.Level
- net.minecraft.world.phys.Vec3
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
- .glowing
- ShipRenderer
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- .tick
- net.minecraft.core.Direction
- Ship
- Seat.java
- EnvironmentAttributeSystemMixin.java
- net.minecraft.world.item.ItemStack
- PlayerListMixin.java
- Heat
- LowGravity
- SpaceSuitItem.java
- .getGeoArmorRenderer
- .orbit
- EngineBlock

## God Nodes (most connected - your core abstractions)
1. `Content` - 82 edges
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
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Mite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (59 total, 45 thin omitted)

### Community 0 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.18
Nodes (3): ShipPhysics, Body, Engine

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.11
Nodes (6): Temperature, Thrust, TemperatureTest, ThrustTest, CratersTest, LavaTubeLayoutTest

### Community 6 - "Air.java"
Cohesion: 0.10
Nodes (3): Air, CelestialBody, Space

### Community 12 - "Override"
Cohesion: 0.08
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTube.java"
Cohesion: 0.05
Nodes (13): LavaTube, Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE (+5 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.10
Nodes (5): CraterDensity, INSTANCE, Sampler, Craters, PolarFilter

### Community 20 - "identifier"
Cohesion: 0.21
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "ClientShips.java"
Cohesion: 0.15
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 23 - "net.minecraft.core.BlockPos"
Cohesion: 0.13
Nodes (4): BatteryBlockEntity, ElectrolyzerBlockEntity, BlockEntity, FuelTankBlockEntity

### Community 26 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.16
Nodes (5): ChunkMapMixin, LevelExtractorMixin, ServerGamePacketListenerImplMixin, SoundEngineMixin, WorldBorderMixin

### Community 27 - "Shipyard.java"
Cohesion: 0.15
Nodes (3): ContainerOpenersCounterMixin, ServerLevelMixin, Shipyard

### Community 30 - "net.minecraft.world.level.block.Block"
Cohesion: 0.09
Nodes (5): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, SeleniteBlock

### Community 41 - "ShipRenderer"
Cohesion: 0.44
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 45 - "net.minecraft.core.Direction"
Cohesion: 0.14
Nodes (3): CockpitBlock, CoreTrophyBlock, Entity

## Knowledge Gaps
- **6 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+1 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 217 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **45 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `ShipHud.java`, `net.minecraft.world.entity.EntityType`, `Air.java`, `Override`, `LavaTube.java`, `CraterDensity.java`, `net.minecraft.server.level.ServerLevel`, `Core.java`, `ShipPhysics.java`, `SpaceRSClient.java`, `net.minecraft.core.BlockPos`, `Override`, `net.minecraft.world.level.block.Block`, `OxygenGeneratorBlockEntity.java`, `CableBlock.java`, `CoreSummonerBlock.java`, `net.minecraft.core.Direction`, `net.minecraft.world.item.ItemStack`, `SpaceSuitItem.java`, `net.minecraft.world.entity.EntityType`?**
  _High betweenness centrality (0.097) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _6 weakly-connected nodes found - possible missing edges._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.10606060606060606 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `net.minecraft.server.level.ServerPlayer`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable`, `.register`, `Pose`, `BlockItemMixin.java`, `ShipRenderer`, `Ship`, `Seat.java`, `identifier`, `ClientShips.java`, `net.minecraft.core.BlockPos`, `org.spongepowered.asm.mixin.Mixin`, `Shipyard.java`, `net.minecraft.world.phys.Vec3`?**
  _High betweenness centrality (0.072) - this node is a cross-community bridge._
- **Should `Air.java` be split into smaller, more focused modules?**
  _Cohesion score 0.10483870967741936 - nodes in this community are weakly interconnected._
- **Why does `Core` connect `net.minecraft.server.level.ServerLevel` to `CoreSummonerBlock.java`, `Content.java`, `Override`, `Seat.java`, `Core.java`, `net.minecraft.world.entity.EntityType`, `net.minecraft.core.BlockPos`, `Override`?**
  _High betweenness centrality (0.047) - this node is a cross-community bridge._
- **Should `Content.java` be split into smaller, more focused modules?**
  _Cohesion score 0.05480225988700565 - nodes in this community are weakly interconnected._