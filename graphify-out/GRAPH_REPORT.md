# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 114 files · ~61,714 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1736 nodes · 5354 edges · 68 communities (23 shown, 45 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 153 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `ab5d462d`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Shard.java
- RigidBody
- assertequals
- ShipHud.java
- DustStormFx.java
- net.minecraft.world.level.Level
- Content.java
- NavScreen
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- CraterDensity.java
- net.minecraft.server.level.ServerLevel
- SpaceSuitItem.java
- NavScreen.java
- identifier
- LivelyRenderer.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.core.BlockPos
- Override
- .get
- org.spongepowered.asm.mixin.Mixin
- Shipyard.java
- .toWorld
- Ship
- net.minecraft.world.level.block.Block
- org.junit.jupiter.api.Test
- ShipyardData
- CableBlock.java
- .spacers$collideWithShips
- SystemRenderer
- org.spongepowered.asm.mixin.injection.Inject
- Reentry
- MarsTerrain
- LowGravity.java
- .tick
- Air.java
- Colossus
- net.minecraft.world.level.block.state.BlockState
- ClientShips
- .glowing
- DustWebBlock.java
- MagmaAltarBlock
- Kind
- Nav
- ShipPhysics
- Seat
- ShipRenderer
- SpaceRS.java
- org.joml.Vector3d
- .axis
- LavaTube.java
- Temperature
- .toSphere
- OxygenTankItem.java
- LavaTubeLayoutTest
- .height
- .orbit

## God Nodes (most connected - your core abstractions)
1. `Content` - 113 edges
2. `Ship` - 60 edges
3. `Colossus` - 47 edges
4. `Core` - 46 edges
5. `NavScreen` - 40 edges
6. `Pose` - 38 edges
7. `MarsTerrain` - 36 edges
8. `Shipyard` - 33 edges
9. `LavaTubeLayout` - 29 edges
10. `Writer` - 27 edges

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

## Communities (68 total, 45 thin omitted)

### Community 4 - "DustStormFx.java"
Cohesion: 0.06
Nodes (9): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+1 more)

### Community 5 - "net.minecraft.world.level.Level"
Cohesion: 0.13
Nodes (4): OxygenCandleItem, PlayerListMixin, ServerPlayerGameModeMixin, PortBlock

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.07
Nodes (12): Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER (+4 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.10
Nodes (10): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+2 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 20 - "identifier"
Cohesion: 0.22
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.18
Nodes (3): ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 23 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (9): OxygenGeneratorBlockEntity, BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, BlockEntity, FuelTankBlock, FuelTankBlockEntity, FluidStacksResourceHandler (+1 more)

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 26 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.18
Nodes (4): EnvironmentAttributeSystemMixin, LevelExtractorMixin, SoundEngineMixin, WorldBorderMixin

### Community 27 - "Shipyard.java"
Cohesion: 0.09
Nodes (4): BlockItemMixin, ContainerOpenersCounterMixin, PlayerMixin, Shipyard

### Community 29 - "Ship"
Cohesion: 0.21
Nodes (3): Pose, Ship, Move

### Community 30 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (7): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, EngineBlock, Engine, SeleniteBlock

### Community 31 - "org.junit.jupiter.api.Test"
Cohesion: 0.19
Nodes (3): NavTest, CratersTest, MagmaChamberTest

### Community 33 - "CableBlock.java"
Cohesion: 0.12
Nodes (3): CableBlock, Net, SealBlock

### Community 36 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (4): ChunkMapMixin, ClientChunkCacheMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin

### Community 38 - "MarsTerrain"
Cohesion: 0.12
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 45 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.10
Nodes (5): CockpitBlock, NavComputerBlock, BustBlock, CoreTrophyBlock, Entity

### Community 46 - "ClientShips"
Cohesion: 0.18
Nodes (3): ClientShips, Entry, MultiPlayerGameModeMixin

### Community 50 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 55 - "ShipRenderer"
Cohesion: 0.44
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 59 - "LavaTube.java"
Cohesion: 0.08
Nodes (4): LavaTube, MagmaChamberFeature, NearTubeFilter, PolarFilter

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 260 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **45 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `Shard.java`, `ShipHud.java`, `DustStormFx.java`, `net.minecraft.world.level.Level`, `ShipPhysics.java`, `net.minecraft.sounds.SoundEvent`, `CraterDensity.java`, `net.minecraft.server.level.ServerLevel`, `SpaceSuitItem.java`, `MarsMob.java`, `NavScreen.java`, `SpaceRSClient.java`, `net.minecraft.core.BlockPos`, `Override`, `net.minecraft.world.level.block.Block`, `Air.java`, `net.minecraft.world.level.block.state.BlockState`, `SpaceRS.java`, `LavaTube.java`, `OxygenTankItem.java`?**
  _High betweenness centrality (0.115) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `Shard.java` be split into smaller, more focused modules?**
  _Cohesion score 0.13846153846153847 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `ShipyardData`, `org.spongepowered.asm.mixin.injection.Inject`, `net.minecraft.world.level.Level`, `Reentry`, `ShipRenderer.java`, `ClientShips`, `net.minecraft.core.BlockPos`, `Seat`, `ShipPhysics`, `ShipRenderer`, `identifier`, `.get`, `Shipyard.java`?**
  _High betweenness centrality (0.040) - this node is a cross-community bridge._
- **Should `DustStormFx.java` be split into smaller, more focused modules?**
  _Cohesion score 0.057511737089201875 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `SystemRenderer.java`, `LavaTubeLayoutTest`?**
  _High betweenness centrality (0.021) - this node is a cross-community bridge._
- **Should `net.minecraft.world.level.Level` be split into smaller, more focused modules?**
  _Cohesion score 0.12846068660022147 - nodes in this community are weakly interconnected._