# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 95 files · ~46,881 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1374 nodes · 4130 edges · 48 communities (20 shown, 28 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 135 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `d939796c`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Shard.java
- org.joml.Vector3d
- ShipHud.java
- BatteryBlockEntity.java
- SpaceSuitItem.java
- Mars.java
- Content.java
- LavaTube.java
- Override
- LavaTubeLayout
- com.mojang.serialization.MapCodec
- Core
- Core.java
- BlockItemMixin.java
- SpaceRSClient.java
- identifier
- ClientChunkCacheMixin.java
- ClientShips.java
- org.jspecify.annotations.Nullable
- Satellite
- Ship
- org.spongepowered.asm.mixin.Mixin
- Shipyard.java
- Pose
- net.minecraft.world.level.block.Block
- net.minecraft.core.BlockPos
- net.minecraft.server.level.ServerLevel
- net.minecraft.core.Direction
- net.minecraft.world.phys.Vec3
- ShipRenderer.java
- org.spongepowered.asm.mixin.injection.Inject
- Reentry
- org.junit.jupiter.api.Test
- DustParticles.java
- net.minecraft.client.multiplayer.ClientLevel
- net.minecraft.world.level.Level
- CoreTrophyBlock.java
- net.minecraft.world.level.block.state.BlockState
- PlayerListMixin.java
- ShipPhysics
- SpaceRS.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 90 edges
2. `Ship` - 60 edges
3. `Core` - 46 edges
4. `Pose` - 38 edges
5. `Shipyard` - 33 edges
6. `MarsTerrain` - 31 edges
7. `LavaTubeLayout` - 29 edges
8. `Writer` - 27 edges
9. `ShipPhysics` - 25 edges
10. `ClientShips` - 22 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `OxygenCandleItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenCandleItem.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Mite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (48 total, 28 thin omitted)

### Community 5 - "SpaceSuitItem.java"
Cohesion: 0.05
Nodes (10): OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock, FuelTankBlock (+2 more)

### Community 12 - "Override"
Cohesion: 0.09
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.07
Nodes (12): Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER (+4 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.08
Nodes (9): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, HEIGHT, REGION, Sampler (+1 more)

### Community 20 - "identifier"
Cohesion: 0.22
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "ClientShips.java"
Cohesion: 0.17
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 23 - "org.jspecify.annotations.Nullable"
Cohesion: 0.08
Nodes (4): ElectrolyzerBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 26 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.20
Nodes (5): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, ServerLevelMixin, SoundEngineMixin

### Community 28 - "Pose"
Cohesion: 0.11
Nodes (3): Pose, Move, PoseTest

### Community 30 - "net.minecraft.world.level.block.Block"
Cohesion: 0.11
Nodes (4): OxygenGeneratorBlock, ElectrolyzerBlock, SolarPanelBlock, SeleniteBlock

### Community 32 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.15
Nodes (3): ShipSync, ShipyardData, Space

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.12
Nodes (3): CableBlock, Net, SealBlock

### Community 35 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (6): ShipRenderer, Draw, Mesh, Quad, SystemRenderer, Body

### Community 36 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.15
Nodes (3): ChunkMapMixin, ServerGamePacketListenerImplMixin, WorldBorderMixin

### Community 38 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (12): Temperature, SphereMap, Thrust, MarsTerrain, OrbitTest, SphereMapTest, TemperatureTest, ThrustTest (+4 more)

### Community 41 - "DustParticles.java"
Cohesion: 0.07
Nodes (8): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Wind

### Community 43 - "net.minecraft.world.level.Level"
Cohesion: 0.06
Nodes (6): Air, Heat, CelestialBody, LowGravity, Mars, LowGravityTest

### Community 45 - "CoreTrophyBlock.java"
Cohesion: 0.13
Nodes (3): CockpitBlock, CoreTrophyBlock, Entity

### Community 49 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.13
Nodes (3): BatteryBlock, EngineBlock, CoreSummonerBlock

### Community 52 - "ShipPhysics"
Cohesion: 0.22
Nodes (3): ShipPhysics, Body, Engine

## Knowledge Gaps
- **8 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+3 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 226 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **28 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `Shard.java`, `ShipHud.java`, `BatteryBlockEntity.java`, `SpaceSuitItem.java`, `Mars.java`, `LavaTube.java`, `Override`, `com.mojang.serialization.MapCodec`, `ShipPhysics.java`, `Core.java`, `SpaceRSClient.java`, `org.jspecify.annotations.Nullable`, `Satellite`, `net.minecraft.world.entity.EntityType`, `net.minecraft.world.level.block.Block`, `net.minecraft.core.BlockPos`, `DustParticles.java`, `net.minecraft.world.level.Level`, `CoreTrophyBlock.java`, `SpaceRS.java`?**
  _High betweenness centrality (0.108) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _8 weakly-connected nodes found - possible missing edges._
- **Should `SpaceSuitItem.java` be split into smaller, more focused modules?**
  _Cohesion score 0.05257312106627175 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `net.minecraft.world.phys.Vec3`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.injection.Inject`, `Reentry`, `SpaceSuitItem.java`, `net.minecraft.world.level.Level`, `BlockItemMixin.java`, `ShipPhysics`, `identifier`, `ClientShips.java`, `org.spongepowered.asm.mixin.Mixin`, `Shipyard.java`, `Pose`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.067) - this node is a cross-community bridge._
- **Should `Mars.java` be split into smaller, more focused modules?**
  _Cohesion score 0.14736842105263157 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `ShipPhysics.java`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.049) - this node is a cross-community bridge._
- **Should `Content.java` be split into smaller, more focused modules?**
  _Cohesion score 0.05909090909090909 - nodes in this community are weakly interconnected._