# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 89 files · ~41,545 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1289 nodes · 3828 edges · 53 communities (17 shown, 36 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 130 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `ba312b48`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- org.joml.Vector3d
- ShipPhysics
- Satellite
- net.minecraft.world.entity.player.Player
- Shard.java
- Air.java
- Content.java
- LavaTube.java
- Override
- LavaTubeLayout
- com.mojang.serialization.MapCodec
- Core
- net.minecraft.core.BlockPos
- SpaceRS.java
- ClientChunkCacheMixin.java
- ClientShips
- OxygenGeneratorBlockEntity.java
- Override
- .glowing
- org.spongepowered.asm.mixin.Mixin
- .tick
- BlockItemMixin.java
- net.minecraft.world.level.block.Block
- net.minecraft.world.level.Level
- net.minecraft.server.level.ServerLevel
- net.minecraft.core.Direction
- org.spongepowered.asm.mixin.injection.Inject
- SystemRenderer.java
- ShipRenderer
- org.junit.jupiter.api.Test
- net.minecraft.world.level.block.entity.BlockEntity
- EnvironmentAttributeSystemMixin.java
- ClientShips.java
- CoreTrophyBlock.java
- net.minecraft.world.level.block.state.BlockState
- PlayerListMixin.java
- CelestialBody.java
- .of
- SpaceSuitItem.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 83 edges
2. `Ship` - 59 edges
3. `Core` - 46 edges
4. `Pose` - 38 edges
5. `Shipyard` - 33 edges
6. `LavaTubeLayout` - 29 edges
7. `Writer` - 27 edges
8. `MarsTerrain` - 25 edges
9. `ShipPhysics` - 24 edges
10. `ClientShips` - 22 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Mite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Shade`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (53 total, 36 thin omitted)

### Community 1 - "ShipPhysics"
Cohesion: 0.11
Nodes (5): RigidBody, ShipPhysics, Body, Engine, RigidBodyTest

### Community 12 - "Override"
Cohesion: 0.09
Nodes (4): Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.08
Nodes (9): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, HEIGHT, REGION, Sampler (+1 more)

### Community 20 - "SpaceRS.java"
Cohesion: 0.05
Nodes (7): ShipHud, AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload, SpaceRS

### Community 22 - "ClientShips"
Cohesion: 0.19
Nodes (3): ClientShips, Entry, MultiPlayerGameModeMixin

### Community 23 - "OxygenGeneratorBlockEntity.java"
Cohesion: 0.08
Nodes (4): BatteryBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 26 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.26
Nodes (3): ContainerOpenersCounterMixin, LevelExtractorMixin, SoundEngineMixin

### Community 30 - "net.minecraft.world.level.block.Block"
Cohesion: 0.11
Nodes (3): OxygenGeneratorBlock, ElectrolyzerBlock, SeleniteBlock

### Community 32 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.05
Nodes (11): EntityMixin, Pose, Reentry, Seat, Ship, ShipCommands, ShipSync, Shipyard (+3 more)

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.13
Nodes (3): CableBlock, Net, SealBlock

### Community 34 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.16
Nodes (5): PlayerMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, ServerPlayerGameModeMixin, WorldBorderMixin

### Community 36 - "ShipRenderer"
Cohesion: 0.44
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 38 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (10): Temperature, Thrust, MarsTerrain, PoseTest, TemperatureTest, ThrustTest, CratersTest, LavaTubeLayoutTest (+2 more)

### Community 42 - "ClientShips.java"
Cohesion: 0.15
Nodes (3): ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 45 - "CoreTrophyBlock.java"
Cohesion: 0.13
Nodes (3): CockpitBlock, CoreTrophyBlock, Entity

### Community 53 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (4): OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

## Knowledge Gaps
- **8 isolated node(s):** `HEIGHT`, `REGION`, `ICE`, `ORE`, `SPAWNER` (+3 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 220 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **36 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `Satellite`, `Shard.java`, `Air.java`, `LavaTube.java`, `Override`, `com.mojang.serialization.MapCodec`, `DungeonMob.java`, `ShipPhysics.java`, `SpaceRSClient.java`, `SpaceRS.java`, `OxygenGeneratorBlockEntity.java`, `Override`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.level.block.entity.BlockEntity`, `CoreTrophyBlock.java`, `Core.java`, `SpaceSuitItem.java`, `net.minecraft.world.entity.EntityType`, `net.neoforged.bus.api.IEventBus`?**
  _High betweenness centrality (0.072) - this node is a cross-community bridge._
- **What connects `HEIGHT`, `REGION`, `ICE` to the rest of the system?**
  _8 weakly-connected nodes found - possible missing edges._
- **Should `ShipPhysics` be split into smaller, more focused modules?**
  _Cohesion score 0.11008325624421832 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `net.minecraft.server.level.ServerLevel` to `ShipPhysics`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.injection.Inject`, `ShipRenderer`, `ClientShips.java`, `net.minecraft.core.BlockPos`, `CelestialBody.java`, `SpaceRS.java`, `ClientShips`, `BlockItemMixin.java`?**
  _High betweenness centrality (0.065) - this node is a cross-community bridge._
- **Should `Satellite` be split into smaller, more focused modules?**
  _Cohesion score 0.14705882352941177 - nodes in this community are weakly interconnected._
- **Why does `Writer` connect `LavaTubeLayout` to `net.minecraft.world.level.block.state.BlockState`, `LavaTube.java`?**
  _High betweenness centrality (0.057) - this node is a cross-community bridge._
- **Should `Content.java` be split into smaller, more focused modules?**
  _Cohesion score 0.05480225988700565 - nodes in this community are weakly interconnected._