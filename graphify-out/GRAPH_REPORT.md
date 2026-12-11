# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 176 files · ~105,469 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2783 nodes · 9088 edges · 95 communities (38 shown, 57 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 294 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `8adfe8a4`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.world.level.block.Block
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- ShipPhysics.java
- net.minecraft.world.entity.EntityType
- GantryRenderer.java
- com.mojang.serialization.MapCodec
- Override
- LavaTubeLayout
- identifier
- Core
- net.minecraft.world.entity.LivingEntity
- net.minecraft.server.level.ServerPlayer
- TankSlots.java
- SpaceRS.java
- MothTests.java
- org.junit.jupiter.api.Test
- NavTest
- Override
- .register
- SpaceSuitItem.java
- Content.java
- Pose
- Kind
- DustParticles.java
- net.minecraft.world.level.WorldGenLevel
- net.minecraft.core.BlockPos
- net.minecraft.core.Direction
- org.joml.Vector3d
- .thrust
- net.minecraft.client.gui.GuiGraphicsExtractor
- net.minecraft.world.item.ItemStack
- MarsTerrain
- Shipyard.java
- Ship
- Art
- Override
- GantryRenderer.java
- Colossus
- FreighterWreckLayout
- .SpaceRSClient
- IceStationLayout
- net.minecraft.world.level.storage.ValueInput
- Kind
- ElectrolyzerBlockEntity
- ShipHud.java
- OxygenGeneratorBlockEntity
- ClientShips
- net.minecraft.world.level.block.LiquidBlock
- com.geckolib.animatable.instance.AnimatableInstanceCache
- Air.java
- JumpDriveBlockEntity
- IrisMixin.java
- HeatShieldBlockEntity
- .axis
- TankScreen.java
- TankScreen.java
- PhobosTerrain
- MagmaAltarBlock
- net.minecraft.world.level.Level
- .height
- net.minecraft.network.chat.Component
- .jumpHeight
- IceStation.java
- RigBlockEntity.java
- FuelTankBlockEntity
- SurveyScreen.java
- OxygenTankItem.java
- Override
- ShipRenderer
- SolarPanelBlock
- Reentry
- Temperature
- net.minecraft.world.level.block.state.BlockState
- MercuryTerrain
- ShieldFx.java
- EnginePayload
- Seat
- PumpjackBlockEntity.java
- mth
- IceStation
- soundsource

## God Nodes (most connected - your core abstractions)
1. `Content` - 170 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 52 edges
5. `Colossus` - 47 edges
6. `Core` - 46 edges
7. `Kind` - 40 edges
8. `Shipyard` - 39 edges
9. `Pose` - 38 edges
10. `MarsTerrain` - 36 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Piece` --references--> `IceStationLayout`  [EXTRACTED]
  src/main/java/de/spacers/world/IceStation.java → src/main/java/de/spacers/world/IceStationLayout.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `PumpjackBlockEntity` --inherits--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/PumpjackBlockEntity.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (95 total, 57 thin omitted)

### Community 1 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (11): OxygenGeneratorBlock, OilSlickBlock, ElectrolyzerBlock, CockpitBlock, GantryBlock, GantryRailBlock, Emitter, NavComputerBlock (+3 more)

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.13
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "DustParticles.java"
Cohesion: 0.12
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 10 - "GantryRenderer.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 11 - "com.mojang.serialization.MapCodec"
Cohesion: 0.14
Nodes (5): HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "Override"
Cohesion: 0.07
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "identifier"
Cohesion: 0.08
Nodes (19): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+11 more)

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.09
Nodes (4): AshClump, Ember, Shard, LowGravity

### Community 18 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.10
Nodes (3): ShipSync, ShipyardData, Control

### Community 20 - "SpaceRS.java"
Cohesion: 0.11
Nodes (10): SurveyPayload, AssistPayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload (+2 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (6): ApproachTest, JumpTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MarsCavesTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Kind"
Cohesion: 0.07
Nodes (30): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+22 more)

### Community 30 - "DustParticles.java"
Cohesion: 0.17
Nodes (4): DustParticles, Cloud, Grain, Swirl

### Community 31 - "net.minecraft.world.level.WorldGenLevel"
Cohesion: 0.15
Nodes (4): Piece, Piece, Piece, Piece

### Community 32 - "net.minecraft.core.BlockPos"
Cohesion: 0.10
Nodes (4): Multiblock, BlockEntity, JumpDriveBlock, NavComputerBlockEntity

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.06
Nodes (13): ShieldFx, Draw, Shade, Surface, SystemRenderer, Body, Approach, Autopilot (+5 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "Shipyard.java"
Cohesion: 0.06
Nodes (15): BlockItemMixin, ChunkMapMixin, ClientChunkCacheMixin, ContainerOpenersCounterMixin, EntityMixin, LevelExtractorMixin, MinecraftMixin, MultiPlayerGameModeMixin (+7 more)

### Community 40 - "Ship"
Cohesion: 0.19
Nodes (3): Pose, Ship, Move

### Community 41 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO, DEBRIS_BARREL (+10 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 47 - ".SpaceRSClient"
Cohesion: 0.20
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 53 - "ShipHud.java"
Cohesion: 0.10
Nodes (3): ShipHud, Heat, JumpCost

### Community 55 - "ClientShips"
Cohesion: 0.14
Nodes (4): ClientShips, Entry, ClientLevelMixin, ParticleMixin

### Community 64 - "TankScreen.java"
Cohesion: 0.11
Nodes (5): TankMenu, Open, Slot, NavMenu, ContainerData

### Community 66 - "PhobosTerrain"
Cohesion: 0.14
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 70 - "net.minecraft.world.level.Level"
Cohesion: 0.11
Nodes (5): OxygenCandleItem, ServerPlayerGameModeMixin, GeneratorBlock, PortBlock, FuelTankBlock

### Community 74 - "IceStation.java"
Cohesion: 0.09
Nodes (3): OilField, FreighterWreck, LavaTube

### Community 75 - "RigBlockEntity.java"
Cohesion: 0.11
Nodes (3): RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer"
Cohesion: 0.38
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SolarPanelBlock"
Cohesion: 0.15
Nodes (3): SkyRendererMixin, SolarPanelBlock, Mars

### Community 87 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.04
Nodes (7): RigBlock, BatteryBlock, CasingBlock, EngineBlock, HeatShieldBlock, CoreSummonerBlock, DustWebBlock

### Community 91 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

## Knowledge Gaps
- **70 isolated node(s):** `NONE`, `AIR`, `HULL`, `FLOOR`, `GLASS` (+65 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 399 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **57 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.Block`, `GantryBlockEntity`, `ShipPhysics.java`, `net.minecraft.world.entity.EntityType`, `GantryRenderer.java`, `com.mojang.serialization.MapCodec`, `Override`, `identifier`, `Core`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `MothTests.java`, `Override`, `SpaceSuitItem.java`, `DustParticles.java`, `net.minecraft.core.BlockPos`, `net.minecraft.core.Direction`, `net.minecraft.world.item.ItemStack`, `Shipyard.java`, `Override`, `GantryRenderer.java`, `net.minecraft.world.level.storage.ValueInput`, `ShipHud.java`, `OxygenGeneratorBlockEntity`, `net.minecraft.world.level.block.LiquidBlock`, `Air.java`, `TankScreen.java`, `SpaceRSClient.java`, `net.minecraft.world.level.Level`, `net.minecraft.network.chat.Component`, `IceStation.java`, `RigBlockEntity.java`, `OxygenTankItem.java`, `Override`, `net.minecraft.world.level.block.state.BlockState`, `ShieldFx.java`, `PumpjackBlockEntity.java`, `de.spacers.life.SpaceSuitItem`, `soundsource`?**
  _High betweenness centrality (0.130) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `HULL` to the rest of the system?**
  _70 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.Block` be split into smaller, more focused modules?**
  _Cohesion score 0.055643564356435644 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.core.BlockPos`, `Seat`, `org.joml.Vector3d`, `net.minecraft.server.level.ServerLevel`, `GantryBlockEntity`, `net.minecraft.world.level.Level`, `Shipyard.java`, `ShipRenderer`, `.transfer`, `net.minecraft.server.level.ServerPlayer`, `Reentry`, `SpaceRS.java`, `ClientShips`, `.register`, `ShieldFx.java`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.09143686502177069 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `IceStationLayout`, `IceStation.java`, `org.junit.jupiter.api.Test`, `net.minecraft.world.level.WorldGenLevel`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.13277310924369748 - nodes in this community are weakly interconnected._