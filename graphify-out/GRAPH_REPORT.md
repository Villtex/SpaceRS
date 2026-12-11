# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 176 files · ~105,005 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2773 nodes · 9074 edges · 111 communities (39 shown, 72 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 294 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `78867a84`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.world.level.block.Block
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- ShipPhysics.java
- GantryRenderer.java
- com.mojang.serialization.MapCodec
- Override
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- LowGravity.java
- MercuryMob.java
- net.minecraft.server.level.ServerPlayer
- Air.java
- SpaceRS.java
- MothTests.java
- NavTest
- Override
- .register
- SpaceSuitItem.java
- Content.java
- Pose
- Kind
- NavMenu.java
- OilField.java
- net.minecraft.core.BlockPos
- net.minecraft.core.Direction
- ShieldFx
- .thrust
- net.minecraft.client.gui.GuiGraphicsExtractor
- net.minecraft.world.item.ItemStack
- MarsTerrain
- org.spongepowered.asm.mixin.injection.Inject
- Ship
- Art
- Override
- GantryRenderer.java
- Colossus
- CelestialBody
- ShipHud.java
- .SpaceRSClient
- net.minecraft.core.Registry
- net.minecraft.world.level.block.entity.BlockEntity
- Kind
- net.minecraft.world.level.material.Fluid
- ShipHud.java
- OxygenGeneratorBlockEntity
- net.minecraft.client.multiplayer.ClientLevel
- net.minecraft.world.level.block.LiquidBlock
- Entity
- RefineryBlockEntity
- Shipyard.java
- PlayerListMixin.java
- .toSphere
- .axis
- TankScreen.java
- TankScreen.java
- CraterDensity
- ClientChunkCacheMixin.java
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.entity.Entity
- net.minecraft.world.level.WorldGenLevel
- net.minecraft.network.chat.Component
- PhobosDensity
- RigBlockEntity
- FuelTankBlockEntity
- ApproachTest
- SurveyScreen.java
- MarsDensity
- net.minecraft.world.item.Item
- Override
- ShipRenderer.java
- SolarPanelBlock
- ClientShips.java
- Reentry
- Temperature
- net.minecraft.world.level.block.state.BlockState
- LavaTube.java
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- .postProcess
- org.junit.jupiter.api.Test
- PumpjackBlockEntity
- OilSlickBlock.java
- ShieldFx.java
- EnginePayload
- Seat
- SeismicBlockEntity
- .SpaceRS
- JumpCost
- Piece
- mth
- Shard
- .orbit
- .place
- .tick
- LavaTubeLayoutTest

## God Nodes (most connected - your core abstractions)
1. `Content` - 171 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 52 edges
5. `Colossus` - 47 edges
6. `Core` - 46 edges
7. `Shipyard` - 39 edges
8. `Pose` - 38 edges
9. `MarsTerrain` - 36 edges
10. `Kind` - 34 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `OxygenGeneratorBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlockEntity.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java

## Import Cycles
- None detected.

## Communities (111 total, 72 thin omitted)

### Community 1 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (10): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, CockpitBlock, FuelTankBlock, GantryRailBlock, BustBlock (+2 more)

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.14
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "DustParticles.java"
Cohesion: 0.07
Nodes (10): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+2 more)

### Community 10 - "GantryRenderer.java"
Cohesion: 0.10
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 11 - "com.mojang.serialization.MapCodec"
Cohesion: 0.16
Nodes (4): HollowSnailFeature, MagmaChamberFeature, NearTubeFilter, PolarFilter

### Community 12 - "Override"
Cohesion: 0.07
Nodes (6): Guardian, Mite, Shade, Wisp, Wraith, Crawler

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.23
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 17 - "MercuryMob.java"
Cohesion: 0.06
Nodes (5): DungeonMob, MercuryMob, Strider, PhobosMob, Entity

### Community 18 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.12
Nodes (3): ShipSync, ShipyardData, Control

### Community 19 - "Air.java"
Cohesion: 0.07
Nodes (4): Air, OxygenCandleItem, TankSlots, FluidStacksResourceHandler

### Community 20 - "SpaceRS.java"
Cohesion: 0.08
Nodes (10): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload (+2 more)

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): MarsMob, Drifter, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Kind"
Cohesion: 0.08
Nodes (25): IceStationLayout, Kind, AIR, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG, BUTTON_POS (+17 more)

### Community 30 - "NavMenu.java"
Cohesion: 0.15
Nodes (3): NavComputerBlockEntity, NavMenu, ContainerData

### Community 32 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (4): Multiblock, NavComputerBlock, DustWebBlock, MagmaAltarBlock

### Community 34 - "ShieldFx"
Cohesion: 0.13
Nodes (6): ShieldFx, Draw, Shade, Surface, SystemRenderer, Body

### Community 38 - "MarsTerrain"
Cohesion: 0.06
Nodes (8): MarsCaves, MarsTerrain, Volcano, MercuryTerrain, Spots, PhobosTerrain, MarsTerrainTest, PhobosTerrainTest

### Community 39 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.13
Nodes (3): ChunkMapMixin, IrisMixin, ServerGamePacketListenerImplMixin

### Community 40 - "Ship"
Cohesion: 0.19
Nodes (3): Pose, Ship, Move

### Community 41 - "Art"
Cohesion: 0.08
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 45 - "CelestialBody"
Cohesion: 0.15
Nodes (3): Autopilot, CelestialBody, Space

### Community 47 - ".SpaceRSClient"
Cohesion: 0.26
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 49 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.05
Nodes (6): BatteryBlockEntity, ElectrolyzerBlockEntity, BlockEntity, HeatShieldBlockEntity, JumpDriveBlock, JumpDriveBlockEntity

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 60 - "Shipyard.java"
Cohesion: 0.16
Nodes (3): BlockItemMixin, ServerLevelMixin, Shipyard

### Community 64 - "TankScreen.java"
Cohesion: 0.13
Nodes (3): TankMenu, Open, Slot

### Community 66 - "CraterDensity"
Cohesion: 0.21
Nodes (3): CraterDensity, INSTANCE, Craters

### Community 69 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.14
Nodes (6): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, SkyRendererMixin, SoundEngineMixin, WorldBorderMixin

### Community 73 - "PhobosDensity"
Cohesion: 0.18
Nodes (5): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION

### Community 79 - "MarsDensity"
Cohesion: 0.26
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 81 - "Override"
Cohesion: 0.06
Nodes (6): Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter

### Community 82 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips.java"
Cohesion: 0.14
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 87 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.05
Nodes (7): GeneratorBlock, RigBlock, CasingBlock, GantryBlock, HeatShieldBlock, Emitter, CoreSummonerBlock

### Community 88 - "LavaTube.java"
Cohesion: 0.16
Nodes (4): OilField, FreighterWreck, IceStation, LavaTube

### Community 91 - "org.junit.jupiter.api.Test"
Cohesion: 0.14
Nodes (4): CratersTest, IceStationLayoutTest, MarsCavesTest, MercuryTerrainTest

## Knowledge Gaps
- **64 isolated node(s):** `NONE`, `AIR`, `HULL`, `EDGE`, `FLOOR` (+59 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 391 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **72 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.Block`, `GantryBlockEntity`, `DustParticles.java`, `ShipPhysics.java`, `net.minecraft.world.level.Level`, `GantryRenderer.java`, `com.mojang.serialization.MapCodec`, `Override`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `Air.java`, `SpaceRS.java`, `MothTests.java`, `Override`, `SpaceSuitItem.java`, `NavMenu.java`, `net.minecraft.world.item.ItemStack`, `Override`, `GantryRenderer.java`, `ShipHud.java`, `net.minecraft.world.level.block.entity.BlockEntity`, `net.minecraft.world.level.material.Fluid`, `OxygenGeneratorBlockEntity`, `net.minecraft.world.level.block.LiquidBlock`, `TankScreen.java`, `SpaceRSClient.java`, `IceStation.java`, `net.minecraft.world.item.Item`, `Override`, `ClientShips.java`, `net.minecraft.world.level.block.state.BlockState`, `LavaTube.java`, `OilSlickBlock.java`, `net.minecraft.network.chat.Component`, `ShieldFx.java`, `MagmaChamberFeature.java`, `de.spacers.life.SpaceSuitItem`?**
  _High betweenness centrality (0.126) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `HULL` to the rest of the system?**
  _64 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.Block` be split into smaller, more focused modules?**
  _Cohesion score 0.06040152301834545 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `IceStation.java`, `org.junit.jupiter.api.Test`, `.postProcess`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.1111111111111111 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `Art`, `Piece`, `LavaTubeLayoutTest`, `OilField.java`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.14114114114114115 - nodes in this community are weakly interconnected._