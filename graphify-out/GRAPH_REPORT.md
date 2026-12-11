# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 176 files · ~105,636 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2788 nodes · 9093 edges · 113 communities (37 shown, 76 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 294 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `590c2b5d`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- RigBlock.java
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- ClientShips.java
- net.minecraft.world.entity.EntityType
- GantryRenderer.java
- com.mojang.serialization.MapCodec
- Override
- LavaTubeLayout
- identifier
- Core
- net.minecraft.world.entity.LivingEntity
- MercuryMob.java
- ShipyardData
- TankSlots.java
- SpaceRS.java
- MothTests.java
- assertequals
- NavTest
- Override
- Ship
- SpaceSuitItem.java
- Content.java
- Pose
- Kind
- DustParticles.java
- net.minecraft.world.level.levelgen.structure.BoundingBox
- org.jspecify.annotations.Nullable
- net.minecraft.core.Direction
- org.joml.Vector3d
- .thrust
- net.minecraft.world.item.ItemStack
- MarsTerrain
- Shipyard.java
- net.minecraft.world.phys.Vec3
- Art
- Override
- GantryRenderer.java
- Colossus
- SpaceRS.java
- .SpaceRSClient
- IceStationLayout
- OxygenGeneratorBlockEntity.java
- Kind
- net.minecraft.world.level.Level
- ElectrolyzerBlockEntity.java
- ShipHud.java
- net.minecraft.world.level.block.Block
- ClientShips
- net.minecraft.world.level.block.LiquidBlock
- net.minecraft.nbt.CompoundTag
- CockpitBlock
- net.minecraft.resources.ResourceKey
- CelestialBody
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- HeatShieldBlockEntity
- .axis
- TankMenu.java
- TankScreen.java
- org.spongepowered.asm.mixin.injection.Inject
- ClientShips
- ChunkMapMixin.java
- net.minecraft.world.level.Level
- com.mojang.serialization.MapCodec
- net.minecraft.network.chat.Component
- LowGravity.java
- RigBlockEntity
- ApproachTest
- HeatShieldBlock
- SurveyScreen.java
- net.minecraft.world.level.material.Fluid
- Override
- ShipRenderer.java
- SkyRendererMixin.java
- Reentry
- Temperature
- net.minecraft.world.level.block.state.BlockState
- PlayerListMixin.java
- GeneratorBlock
- .toSphere
- org.junit.jupiter.api.Test
- OilSlickBlock.java
- Heat
- BatteryBlock
- ShieldFx.java
- EnginePayload
- Seat
- ElectrolyzerBlock
- GantryStartPayload.java
- GantryBlock
- mth
- DustWebBlock.java
- GantryRailBlock
- .orbit
- AssistPayload
- soundsource
- PilotPayload
- LavaTubeLayoutTest

## God Nodes (most connected - your core abstractions)
1. `Content` - 170 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 52 edges
5. `Colossus` - 47 edges
6. `Core` - 46 edges
7. `Kind` - 43 edges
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
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (113 total, 76 thin omitted)

### Community 4 - "DustParticles.java"
Cohesion: 0.12
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 6 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.13
Nodes (3): MarsMob, Weaver, PhobosMob

### Community 10 - "GantryRenderer.java"
Cohesion: 0.10
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 11 - "com.mojang.serialization.MapCodec"
Cohesion: 0.16
Nodes (4): Piece, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "Override"
Cohesion: 0.09
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "identifier"
Cohesion: 0.07
Nodes (20): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+12 more)

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.11
Nodes (4): OxygenTankItem, AshClump, Ember, Shard

### Community 17 - "MercuryMob.java"
Cohesion: 0.08
Nodes (3): DungeonMob, Entity, Entity

### Community 20 - "SpaceRS.java"
Cohesion: 0.13
Nodes (7): SurveyPayload, EnginePayload, GantryPreviewPayload, HeatShieldPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 24 - "Override"
Cohesion: 0.07
Nodes (4): Crawler, Drifter, Newt, Worm

### Community 25 - "Ship"
Cohesion: 0.10
Nodes (3): Ship, ShipCommands, Move

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "DustParticles.java"
Cohesion: 0.17
Nodes (4): DustParticles, Cloud, Grain, Swirl

### Community 32 - "org.jspecify.annotations.Nullable"
Cohesion: 0.08
Nodes (6): SolarPanelBlock, BlockEntity, FuelTankBlock, JumpDriveBlock, NavComputerBlock, NavComputerBlockEntity

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.15
Nodes (6): ShieldFx, Draw, Shade, Surface, SystemRenderer, Body

### Community 37 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.08
Nodes (3): GeneratorBlockEntity, NavMenu, ContainerData

### Community 38 - "MarsTerrain"
Cohesion: 0.07
Nodes (8): MarsCaves, MarsTerrain, Volcano, MercuryTerrain, Spots, PhobosTerrain, MarsTerrainTest, PhobosTerrainTest

### Community 39 - "Shipyard.java"
Cohesion: 0.14
Nodes (6): BlockItemMixin, ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, WorldBorderMixin, Shipyard

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 47 - ".SpaceRSClient"
Cohesion: 0.24
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 49 - "OxygenGeneratorBlockEntity.java"
Cohesion: 0.08
Nodes (3): OxygenGeneratorBlockEntity, BatteryBlockEntity, JumpDriveBlockEntity

### Community 50 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 52 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.09
Nodes (3): ElectrolyzerBlockEntity, FluidStacksResourceHandler, Multiblock

### Community 53 - "ShipHud.java"
Cohesion: 0.12
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 54 - "net.minecraft.world.level.block.Block"
Cohesion: 0.12
Nodes (3): OxygenGeneratorBlock, CasingBlock, SeleniteBlock

### Community 59 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.13
Nodes (5): Air, OilField, FreighterWreck, IceStation, LavaTube

### Community 60 - "CelestialBody"
Cohesion: 0.16
Nodes (3): Autopilot, CelestialBody, Space

### Community 64 - "TankMenu.java"
Cohesion: 0.17
Nodes (3): TankMenu, Open, Slot

### Community 67 - "ClientShips"
Cohesion: 0.21
Nodes (3): ClientShips, Entry, MultiPlayerGameModeMixin

### Community 70 - "net.minecraft.world.level.Level"
Cohesion: 0.11
Nodes (4): OxygenCandleItem, ServerPlayerGameModeMixin, PortBlock, MagmaAltarBlock

### Community 75 - "RigBlockEntity"
Cohesion: 0.05
Nodes (7): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 81 - "Override"
Cohesion: 0.05
Nodes (7): Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 91 - "org.junit.jupiter.api.Test"
Cohesion: 0.12
Nodes (5): NavTest, CratersTest, MagmaChamberTest, MarsCavesTest, MercuryTerrainTest

## Knowledge Gaps
- **73 isolated node(s):** `NONE`, `AIR`, `HULL`, `FLOOR`, `GLASS` (+68 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 404 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **76 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `RigBlock.java`, `GantryBlockEntity`, `ClientShips.java`, `net.minecraft.world.entity.EntityType`, `GantryRenderer.java`, `com.mojang.serialization.MapCodec`, `Override`, `identifier`, `Core`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `TankSlots.java`, `MothTests.java`, `Override`, `SpaceSuitItem.java`, `DustParticles.java`, `org.jspecify.annotations.Nullable`, `net.minecraft.world.item.ItemStack`, `Override`, `GantryRenderer.java`, `net.minecraft.network.chat.Component`, `SpaceRS.java`, `OxygenGeneratorBlockEntity.java`, `net.minecraft.world.level.Level`, `ElectrolyzerBlockEntity.java`, `ShipHud.java`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.level.block.LiquidBlock`, `net.minecraft.resources.ResourceKey`, `TankMenu.java`, `SpaceRSClient.java`, `ChunkMapMixin.java`, `net.minecraft.world.level.Level`, `com.mojang.serialization.MapCodec`, `HeatShieldBlock`, `SurveyScreen.java`, `net.minecraft.world.level.material.Fluid`, `Override`, `OilSlickBlock.java`, `ShieldFx.java`, `ShipPhysics.java`, `GantryBlock`, `GantryRailBlock`, `de.spacers.life.SpaceSuitItem`, `soundsource`?**
  _High betweenness centrality (0.119) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `HULL` to the rest of the system?**
  _73 weakly-connected nodes found - possible missing edges._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.11724137931034483 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `Seat`, `ClientShips`, `net.minecraft.server.level.ServerLevel`, `ClientShips.java`, `net.minecraft.world.level.Level`, `Shipyard.java`, `net.minecraft.world.phys.Vec3`, `Pose`, `ShipRenderer.java`, `ShipyardData`, `SpaceRS.java`, `Reentry`, `CelestialBody`, `org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable`, `HeatShieldBlockEntity`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._
- **Should `net.minecraft.world.entity.EntityType` be split into smaller, more focused modules?**
  _Cohesion score 0.13405797101449277 - nodes in this community are weakly interconnected._
- **Why does `GantryBlockEntity` connect `GantryBlockEntity` to `org.jspecify.annotations.Nullable`, `net.minecraft.server.level.ServerLevel`, `GantryBlock`, `GantryRenderer.java`, `net.minecraft.network.chat.Component`, `.torch`, `MercuryMob.java`, `OxygenGeneratorBlockEntity.java`, `Override`, `Content.java`, `ShieldFx.java`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._
- **Should `GantryRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.10227272727272728 - nodes in this community are weakly interconnected._