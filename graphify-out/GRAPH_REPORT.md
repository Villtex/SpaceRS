# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 182 files · ~112,348 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2869 nodes · 9412 edges · 110 communities (36 shown, 74 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 317 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `0738cb6f`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- .statusBar
- net.minecraft.world.level.block.Block
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- PhobosTerrain
- net.minecraft.world.entity.EntityType
- LivelyRenderer.java
- net.minecraft.world.level.WorldGenLevel
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- com.mojang.serialization.MapCodec
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.entity.LivingEntity
- Ship
- TankSlots.java
- SpaceRS.java
- MothTests.java
- assertequals
- Nav
- Override
- org.spongepowered.asm.mixin.injection.Inject
- SpaceSuitItem.java
- Content.java
- Pose
- Kind
- VenusTerrain
- .postProcess
- DustStormFx.java
- CableBlock.java
- org.joml.Vector3d
- RigidBody
- TankMenu.java
- MarsTerrain
- Shipyard.java
- net.minecraft.world.phys.Vec3
- Art
- Override
- GantryRenderer.java
- Colossus
- ShieldFx.java
- .SpaceRSClient
- DustStormFx
- OxygenGeneratorBlockEntity
- Kind
- GeneratorBlockEntity
- org.jspecify.annotations.Nullable
- ShipHud
- IrisMixin.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- net.minecraft.world.level.levelgen.structure.BoundingBox
- com.geckolib.animatable.instance.AnimatableInstanceCache
- IceStationLayout
- net.minecraft.resources.Identifier
- net.minecraft.client.multiplayer.ClientLevel
- .axis
- Roller
- TankScreen
- VenusVolcanoes
- ClientShips.java
- Hopper
- ChunkMapMixin.java
- RefineryBlockEntity
- BlockItemMixin.java
- GantryScreen
- LowGravity
- IceStation.java
- RigBlockEntity
- org.junit.jupiter.api.Test
- .height
- SurveyScreen.java
- net.minecraft.world.level.material.Fluid
- FuelTankBlockEntity
- Override
- ShipRenderer.java
- MarsTerrainTest
- JumpCost
- net.minecraft.world.level.WorldGenLevel
- Temperature
- AcidVentBlock.java
- ElectrolyzerBlockEntity
- ShipyardData
- .toSphere
- MercuryTerrain
- net.minecraft.core.BlockPos
- Reentry
- PumpjackBlockEntity
- EngineSound
- Seat
- .speed
- SeismicBlockEntity
- CasingBlock
- DustWebBlock.java
- org.spongepowered.asm.mixin.Mixin
- OxygenTankItem
- AshClump
- .SpaceRS
- LightGoal
- .orbit

## God Nodes (most connected - your core abstractions)
1. `Content` - 173 edges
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
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `PumpjackBlockEntity` --inherits--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/PumpjackBlockEntity.java → src/main/java/de/spacers/oil/RigBlockEntity.java
- `RefineryBlockEntity` --inherits--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RefineryBlockEntity.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (110 total, 74 thin omitted)

### Community 1 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (12): OxygenCandleItem, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, SolarPanelBlock, FuelTankBlock, GantryBlock (+4 more)

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.11
Nodes (5): Approach, Autopilot, ShipPhysics, Body, Engine

### Community 4 - "DustParticles.java"
Cohesion: 0.14
Nodes (4): DustParticles, Cloud, Grain, Swirl

### Community 5 - "PhobosTerrain"
Cohesion: 0.16
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 11 - "net.minecraft.world.level.WorldGenLevel"
Cohesion: 0.16
Nodes (4): AcidGeyserFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.05
Nodes (25): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+17 more)

### Community 18 - "Ship"
Cohesion: 0.09
Nodes (3): Jump, Ship, ShipCommands

### Community 20 - "SpaceRS.java"
Cohesion: 0.10
Nodes (9): Open, SurveyPayload, EnginePayload, GantryPreviewPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload (+1 more)

### Community 22 - "assertequals"
Cohesion: 0.11
Nodes (3): JumpTest, FreighterWreckLayoutTest, LavaTubeLayoutTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.19
Nodes (3): LevelExtractorMixin, PlayerListMixin, ServerLevelMixin

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "Pose"
Cohesion: 0.12
Nodes (3): Pose, Move, PoseTest

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "VenusTerrain"
Cohesion: 0.19
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 33 - "CableBlock.java"
Cohesion: 0.12
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.18
Nodes (5): ShieldFx, Draw, Shade, Surface, HeatShieldPayload

### Community 37 - "TankMenu.java"
Cohesion: 0.11
Nodes (4): TankMenu, Slot, NavMenu, ContainerData

### Community 38 - "MarsTerrain"
Cohesion: 0.17
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "Shipyard.java"
Cohesion: 0.14
Nodes (3): PlayerMixin, ServerPlayerGameModeMixin, Shipyard

### Community 41 - "Art"
Cohesion: 0.09
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 45 - "ShieldFx.java"
Cohesion: 0.11
Nodes (4): GantryHologram, Holo, SystemRenderer, Body

### Community 47 - ".SpaceRSClient"
Cohesion: 0.16
Nodes (4): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, AssistPayload

### Community 48 - "DustStormFx"
Cohesion: 0.10
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 50 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 52 - "org.jspecify.annotations.Nullable"
Cohesion: 0.05
Nodes (4): BatteryBlockEntity, HeatShieldBlockEntity, NavComputerBlockEntity, SealBlock

### Community 67 - "ClientShips.java"
Cohesion: 0.14
Nodes (3): ClientShips, MinecraftMixin, MultiPlayerGameModeMixin

### Community 74 - "IceStation.java"
Cohesion: 0.09
Nodes (4): OilField, FreighterWreck, IceStation, LavaTube

### Community 76 - "org.junit.jupiter.api.Test"
Cohesion: 0.13
Nodes (5): ApproachTest, NavTest, CratersTest, MagmaChamberTest, MarsCavesTest

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.14
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 92 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (11): OilSlickBlock, RigBlock, BlockEntity, CockpitBlock, GantryRailBlock, NavComputerBlock, BustBlock, CoreSummonerBlock (+3 more)

### Community 102 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.17
Nodes (4): ContainerOpenersCounterMixin, SkyRendererMixin, SoundEngineMixin, WorldBorderMixin

## Knowledge Gaps
- **75 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+70 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 411 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **74 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.Block`, `GantryBlockEntity`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `LivelyRenderer.java`, `net.minecraft.world.level.WorldGenLevel`, `net.minecraft.sounds.SoundEvent`, `com.mojang.serialization.MapCodec`, `net.minecraft.server.level.ServerLevel`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `Override`, `SpaceSuitItem.java`, `DustStormFx.java`, `TankMenu.java`, `Override`, `GantryRenderer.java`, `GeneratorBlockEntity`, `org.jspecify.annotations.Nullable`, `SpaceRSClient.java`, `Roller`, `Hopper`, `BlockItemMixin.java`, `IceStation.java`, `net.minecraft.world.level.material.Fluid`, `Override`, `AcidVentBlock.java`, `net.minecraft.core.BlockPos`, `ShipHud.java`?**
  _High betweenness centrality (0.110) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _75 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.Block` be split into smaller, more focused modules?**
  _Cohesion score 0.05511346890657236 - nodes in this community are weakly interconnected._
- **Why does `GantryBlockEntity` connect `GantryBlockEntity` to `ShieldFx.java`, `MercuryMob.java`, `org.jspecify.annotations.Nullable`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Content.java`, `net.minecraft.core.BlockPos`, `ShipHud.java`?**
  _High betweenness centrality (0.040) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10460992907801418 - nodes in this community are weakly interconnected._
- **Why does `NavScreen` connect `.statusBar` to `TankScreen`, `NavScreen`, `TankMenu.java`, `net.minecraft.resources.Identifier`, `ShipHud.java`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.10745098039215686 - nodes in this community are weakly interconnected._