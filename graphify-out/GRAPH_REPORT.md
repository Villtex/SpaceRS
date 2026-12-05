# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 114 files · ~64,207 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1764 nodes · 5482 edges · 65 communities (23 shown, 42 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 153 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `f5f1a629`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.core.BlockPos
- org.junit.jupiter.api.Test
- ShipHud.java
- DustStormFx.java
- net.minecraft.world.entity.player.Player
- Content.java
- net.minecraft.client.gui.GuiGraphicsExtractor
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- CraterDensity.java
- net.minecraft.server.level.ServerLevel
- SpaceSuitItem.java
- NavScreen.java
- SpaceRS.java
- LivelyRenderer.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- ElectrolyzerBlockEntity.java
- Override
- .get
- at
- Shipyard.java
- .toWorld
- Ship
- net.minecraft.world.level.block.Block
- Nav
- net.minecraft.server.level.ServerLevel
- CableBlock.java
- SystemRenderer.java
- .spacers$collideWithShips
- MarsTerrain
- LowGravity.java
- net.minecraft.util.RandomSource
- Air.java
- Colossus
- net.minecraft.world.level.block.state.BlockState
- ClientShips
- .glowing
- net.minecraft.world.level.Level
- Worm
- Kind
- .height
- ShipPhysics
- Seat
- org.spongepowered.asm.mixin.injection.Inject
- ShipRenderer
- org.joml.Vector3d
- .axis
- Temperature
- .toSphere
- PlayerListMixin.java
- Shipyard
- SystemRenderer.java
- .orbit

## God Nodes (most connected - your core abstractions)
1. `Content` - 112 edges
2. `NavScreen` - 64 edges
3. `Ship` - 60 edges
4. `Colossus` - 47 edges
5. `Core` - 46 edges
6. `Pose` - 38 edges
7. `MarsTerrain` - 36 edges
8. `Shipyard` - 33 edges
9. `LavaTubeLayout` - 29 edges
10. `Writer` - 27 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `Content` --references--> `Entity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/world/CoreTrophyBlock.java
- `Content` --references--> `Crawler`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/MarsMob.java

## Import Cycles
- None detected.

## Communities (65 total, 42 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.10
Nodes (3): ElectrolyzerBlockEntity, FluidStacksResourceHandler, MagmaAltarBlock

### Community 2 - "org.junit.jupiter.api.Test"
Cohesion: 0.16
Nodes (4): CratersTest, LavaTubeLayoutTest, MagmaChamberTest, WindTest

### Community 4 - "DustStormFx.java"
Cohesion: 0.06
Nodes (8): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Wind

### Community 5 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.17
Nodes (3): MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.10
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.05
Nodes (14): LavaTube, Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE (+6 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.07
Nodes (12): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+4 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 20 - "SpaceRS.java"
Cohesion: 0.06
Nodes (7): AssistPayload, PilotPayload, Reentry, ShipsPayload, SteerPayload, TransitionPayload, SpaceRS

### Community 23 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.10
Nodes (4): BatteryBlockEntity, FuelTankBlockEntity, FluidStacksResourceHandler, NavComputerBlockEntity

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Drifter, Newt, Weaver

### Community 27 - "Shipyard.java"
Cohesion: 0.09
Nodes (8): BlockItemMixin, ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, SoundEngineMixin, WorldBorderMixin

### Community 29 - "Ship"
Cohesion: 0.16
Nodes (3): Pose, Ship, Move

### Community 30 - "net.minecraft.world.level.block.Block"
Cohesion: 0.08
Nodes (6): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, EngineBlock, FuelTankBlock, SeleniteBlock

### Community 32 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.14
Nodes (5): Body, Engine, ShipSync, ShipyardData, Space

### Community 38 - "MarsTerrain"
Cohesion: 0.12
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 41 - "net.minecraft.util.RandomSource"
Cohesion: 0.09
Nodes (3): CoreSummonerBlock, DustWebBlock, SealBlock

### Community 45 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.08
Nodes (7): SolarPanelBlock, BlockEntity, CockpitBlock, NavComputerBlock, BustBlock, CoreTrophyBlock, Entity

### Community 46 - "ClientShips"
Cohesion: 0.15
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 48 - "net.minecraft.world.level.Level"
Cohesion: 0.06
Nodes (5): OxygenCandleItem, OxygenGeneratorBlockEntity, OxygenTankItem, Ember, Shard

### Community 50 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 52 - "ShipPhysics"
Cohesion: 0.14
Nodes (3): RigidBody, ShipPhysics, RigidBodyTest

### Community 55 - "ShipRenderer"
Cohesion: 0.44
Nodes (4): ShipRenderer, Draw, Mesh, Quad

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 260 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **42 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `DustStormFx.java`, `ShipPhysics.java`, `net.minecraft.sounds.SoundEvent`, `LavaTubeLayout`, `CraterDensity.java`, `net.minecraft.server.level.ServerLevel`, `SpaceSuitItem.java`, `MarsMob.java`, `NavScreen.java`, `SpaceRSClient.java`, `ElectrolyzerBlockEntity.java`, `Override`, `net.minecraft.world.level.block.Block`, `CableBlock.java`, `net.minecraft.util.RandomSource`, `Air.java`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.level.Level`, `Worm`?**
  _High betweenness centrality (0.097) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.storage.ValueInput` be split into smaller, more focused modules?**
  _Cohesion score 0.14285714285714285 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `net.minecraft.core.BlockPos`, `net.minecraft.world.entity.player.Player`, `Shipyard`, `ShipRenderer.java`, `ClientShips`, `ShipPhysics`, `Seat`, `SpaceRS.java`, `ShipRenderer`, `org.joml.Vector3d`, `Shipyard.java`, `.get`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.09841269841269841 - nodes in this community are weakly interconnected._
- **Why does `MagmaChamber` connect `Kind` to `MarsMob.java`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `ShipHud.java` be split into smaller, more focused modules?**
  _Cohesion score 0.11494252873563218 - nodes in this community are weakly interconnected._