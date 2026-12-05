# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 86 files · ~37,866 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1235 nodes · 3677 edges · 57 communities (17 shown, 40 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 130 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `ae760d7a`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- CelestialBody
- org.junit.jupiter.api.Test
- ShipRenderer.java
- ShipHud.java
- net.minecraft.world.entity.EntityType
- Air.java
- Content.java
- LavaTube.java
- Override
- LavaTube.java
- CraterDensity.java
- net.minecraft.server.level.ServerLevel
- org.jspecify.annotations.Nullable
- Core.java
- Shipyard.java
- SpaceRSClient.java
- identifier
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips.java
- OxygenGeneratorBlockEntity.java
- Override
- SpaceRS.java
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.server.level.ServerLevel
- .postProcess
- Ship
- net.minecraft.world.level.block.Block
- net.minecraft.core.BlockPos
- net.minecraft.server.level.ServerPlayer
- CableBlock.java
- org.spongepowered.asm.mixin.injection.Inject
- org.joml.Vector3d
- .register
- org.junit.jupiter.api.Test
- ChunkMapMixin.java
- net.minecraft.world.level.block.entity.BlockEntity
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.world.item.ItemStack
- net.minecraft.core.Direction
- Ship
- Seat
- EngineBlock.java
- PlayerListMixin.java
- Heat
- LowGravity
- SpaceSuitItem

## God Nodes (most connected - your core abstractions)
1. `Content` - 82 edges
2. `Ship` - 59 edges
3. `Core` - 48 edges
4. `Pose` - 38 edges
5. `Shipyard` - 33 edges
6. `LavaTubeLayout` - 29 edges
7. `Writer` - 27 edges
8. `ShipPhysics` - 24 edges
9. `ClientShips` - 22 edges
10. `Satellite` - 21 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `OxygenGeneratorBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlockEntity.java
- `Content` --references--> `Core`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (57 total, 40 thin omitted)

### Community 1 - "org.junit.jupiter.api.Test"
Cohesion: 0.11
Nodes (5): RigidBody, ShipPhysics, Body, Engine, RigidBodyTest

### Community 2 - "ShipRenderer.java"
Cohesion: 0.13
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 12 - "Override"
Cohesion: 0.09
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTube.java"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.10
Nodes (5): CraterDensity, INSTANCE, Sampler, Craters, PolarFilter

### Community 20 - "identifier"
Cohesion: 0.24
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "ClientShips.java"
Cohesion: 0.19
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 23 - "OxygenGeneratorBlockEntity.java"
Cohesion: 0.07
Nodes (4): BatteryBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 26 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.18
Nodes (4): EnvironmentAttributeSystemMixin, LevelExtractorMixin, SoundEngineMixin, WorldBorderMixin

### Community 30 - "net.minecraft.world.level.block.Block"
Cohesion: 0.09
Nodes (6): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, SeleniteBlock

### Community 32 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.22
Nodes (3): ShipSync, ShipyardData, Control

### Community 33 - "CableBlock.java"
Cohesion: 0.11
Nodes (3): CableBlock, Net, SealBlock

### Community 34 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (5): BlockItemMixin, MultiPlayerGameModeMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, ServerPlayerGameModeMixin

### Community 38 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (10): Temperature, SphereMap, Thrust, OrbitTest, PoseTest, SphereMapTest, TemperatureTest, ThrustTest (+2 more)

### Community 45 - "net.minecraft.core.Direction"
Cohesion: 0.12
Nodes (3): CockpitBlock, CoreTrophyBlock, Entity

### Community 50 - "PlayerListMixin.java"
Cohesion: 0.21
Nodes (3): ContainerOpenersCounterMixin, PlayerListMixin, PlayerMixin

### Community 53 - "SpaceSuitItem"
Cohesion: 0.21
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

## Knowledge Gaps
- **6 isolated node(s):** `SUPPLY`, `ORE`, `TIDAL`, `ICE`, `SPAWNER` (+1 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 217 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **40 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `ShipHud.java`, `net.minecraft.world.entity.EntityType`, `Air.java`, `LavaTube.java`, `Override`, `CraterDensity.java`, `net.minecraft.server.level.ServerLevel`, `org.jspecify.annotations.Nullable`, `Core.java`, `Shipyard.java`, `SpaceRSClient.java`, `OxygenGeneratorBlockEntity.java`, `Override`, `net.minecraft.world.level.block.Block`, `net.minecraft.core.BlockPos`, `SpaceSuitItem.java`, `net.minecraft.world.level.block.entity.BlockEntity`, `net.minecraft.world.item.ItemStack`, `net.minecraft.core.Direction`, `Core.java`, `net.minecraft.world.entity.EntityType`, `de.spacers.life.SpaceSuitItem`, `net.neoforged.bus.api.IEventBus`?**
  _High betweenness centrality (0.091) - this node is a cross-community bridge._
- **What connects `SUPPLY`, `ORE`, `TIDAL` to the rest of the system?**
  _6 weakly-connected nodes found - possible missing edges._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.1091581868640148 - nodes in this community are weakly interconnected._
- **Why does `Writer` connect `LavaTube.java` to `.postProcess`, `net.minecraft.world.level.block.Block`?**
  _High betweenness centrality (0.053) - this node is a cross-community bridge._
- **Should `ShipRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.12615384615384614 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerPlayer`, `org.junit.jupiter.api.Test`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.injection.Inject`, `.register`, `Air.java`, `Ship`, `Seat`, `Shipyard.java`, `identifier`, `ClientShips.java`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.047) - this node is a cross-community bridge._
- **Should `Air.java` be split into smaller, more focused modules?**
  _Cohesion score 0.14285714285714285 - nodes in this community are weakly interconnected._