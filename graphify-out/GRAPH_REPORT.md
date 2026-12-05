# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 114 files · ~64,159 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1761 nodes · 5471 edges · 76 communities (20 shown, 56 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 153 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `27720cbc`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- OxygenGeneratorBlockEntity.java
- RigidBody
- org.junit.jupiter.api.Test
- ShipHud.java
- DustStormFx.java
- net.minecraft.world.level.Level
- Content.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- CraterDensity.java
- net.minecraft.server.level.ServerLevel
- SpaceSuitItem.java
- MarsMob.java
- NavScreen.java
- identifier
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
- ShipyardData
- CableBlock.java
- NavScreen
- SystemRenderer.java
- org.spongepowered.asm.mixin.injection.Inject
- Reentry
- MarsTerrain
- LowGravity.java
- .tick
- ShipRenderer.java
- Air.java
- Colossus
- net.minecraft.world.level.block.state.BlockState
- ClientShips
- .glowing
- net.minecraft.world.level.Level
- Worm
- Kind
- net.minecraft.util.RandomSource
- ShipPhysics
- Seat
- ClientChunkCacheMixin.java
- MarsCaves
- SpaceRS.java
- net.minecraft.resources.Identifier
- .axis
- LavaTube.java
- Temperature
- .toSphere
- OxygenTankItem.java
- MagmaChamberFeature.java
- PlayerListMixin.java
- BlockItemMixin.java
- SoundEngineMixin.java
- Mars
- .orbit
- .tick
- Space

## God Nodes (most connected - your core abstractions)
1. `Content` - 112 edges
2. `NavScreen` - 61 edges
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

## Communities (76 total, 56 thin omitted)

### Community 2 - "org.junit.jupiter.api.Test"
Cohesion: 0.09
Nodes (6): CratersTest, LavaTubeLayoutTest, LowGravityTest, MagmaChamberTest, MarsTerrainTest, WindTest

### Community 4 - "DustStormFx.java"
Cohesion: 0.06
Nodes (8): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Wind

### Community 5 - "net.minecraft.world.level.Level"
Cohesion: 0.12
Nodes (3): OxygenCandleItem, PortBlock, FuelTankBlock

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.09
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.10
Nodes (10): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+2 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 20 - "identifier"
Cohesion: 0.20
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 23 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.09
Nodes (4): ElectrolyzerBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 24 - "Override"
Cohesion: 0.08
Nodes (5): MarsMob, Crawler, Drifter, Newt, Weaver

### Community 27 - "Shipyard.java"
Cohesion: 0.12
Nodes (7): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, ServerLevelMixin, ServerPlayerGameModeMixin, WorldBorderMixin, Shipyard

### Community 29 - "Ship"
Cohesion: 0.13
Nodes (3): Pose, Ship, Move

### Community 30 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (8): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, NavComputerBlockEntity, MagmaAltarBlock, SeleniteBlock

### Community 36 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.13
Nodes (4): ChunkMapMixin, EntityMixin, MultiPlayerGameModeMixin, ServerGamePacketListenerImplMixin

### Community 42 - "ShipRenderer.java"
Cohesion: 0.14
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 44 - "Colossus"
Cohesion: 0.08
Nodes (3): Colossus, Ember, Shard

### Community 45 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.10
Nodes (5): CockpitBlock, EngineBlock, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 46 - "ClientShips"
Cohesion: 0.18
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 50 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 52 - "ShipPhysics"
Cohesion: 0.19
Nodes (3): ShipPhysics, Body, Engine

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 260 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **56 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `OxygenGeneratorBlockEntity.java`, `DustStormFx.java`, `net.minecraft.world.level.Level`, `ShipPhysics.java`, `net.minecraft.sounds.SoundEvent`, `CraterDensity.java`, `net.minecraft.server.level.ServerLevel`, `SpaceSuitItem.java`, `MarsMob.java`, `NavScreen.java`, `SpaceRSClient.java`, `ElectrolyzerBlockEntity.java`, `Override`, `net.minecraft.world.level.block.Block`, `CableBlock.java`, `Air.java`, `Colossus`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.level.Level`, `Worm`, `net.minecraft.util.RandomSource`, `SpaceRS.java`, `LavaTube.java`, `OxygenTankItem.java`, `MagmaChamberFeature.java`, `net.neoforged.neoforge.registries.DeferredHolder`?**
  _High betweenness centrality (0.079) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `OxygenGeneratorBlockEntity.java` be split into smaller, more focused modules?**
  _Cohesion score 0.09885057471264368 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `ShipyardData`, `BlockItemMixin.java`, `org.spongepowered.asm.mixin.injection.Inject`, `Reentry`, `net.minecraft.world.level.Level`, `ClientShips.java`, `.disassemble`, `ShipRenderer.java`, `ClientShips`, `ShipPhysics`, `Seat`, `identifier`, `.get`, `Shipyard.java`?**
  _High betweenness centrality (0.037) - this node is a cross-community bridge._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.08748615725359911 - nodes in this community are weakly interconnected._
- **Why does `NavScreen` connect `NavScreen` to `net.minecraft.resources.Identifier`, `NavScreen.java`, `net.minecraft.client.gui.GuiGraphicsExtractor`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `DustStormFx.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06394230769230769 - nodes in this community are weakly interconnected._