# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 183 files · ~113,317 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2882 nodes · 9455 edges · 116 communities (45 shown, 71 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 317 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `e80e02e5`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.world.level.block.Block
- GantryBlockEntity
- org.joml.Vector3d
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
- org.junit.jupiter.api.Test
- Nav
- Override
- PlayerListMixin.java
- SpaceSuitItem.java
- Content.java
- Pose
- Kind
- VenusTerrain
- .postProcess
- DustStormFx.java
- CableBlock.java
- org.joml.Vector3d
- Body
- NavScreen
- TankMenu.java
- MarsTerrain
- Shipyard.java
- net.minecraft.world.entity.Entity
- Art
- Override
- GantryRenderer.java
- Colossus
- .SpaceRSClient
- DustStormFx
- OxygenGeneratorBlockEntity
- Kind
- .step
- net.minecraft.world.level.storage.ValueInput
- ShipHud
- PolarFilter.java
- PhobosDensity
- ClientChunkCacheMixin.java
- net.minecraft.world.level.levelgen.structure.BoundingBox
- com.geckolib.animatable.instance.AnimatableInstanceCache
- net.minecraft.world.level.Level
- .of
- ClientShips.java
- net.minecraft.resources.ResourceKey
- .axis
- CraterDensity
- TankScreen
- VenusVolcanoes
- .jump
- .get
- ServerGamePacketListenerImplMixin.java
- GantryScreen
- LowGravity
- RigBlockEntity
- .height
- Burrower
- SurveyScreen.java
- net.minecraft.world.level.material.Fluid
- MarsDensity
- Eater
- ShipRenderer.java
- Air
- Override
- net.minecraft.world.level.WorldGenLevel
- net.minecraft.core.BlockPos
- TankMenu
- ShipyardData
- .toSphere
- net.minecraft.world.phys.shapes.VoxelShape
- Reentry
- SolarPanelBlock
- EngineSound
- Seat
- SystemRenderer
- Snail
- RigBlock
- Strider
- org.spongepowered.asm.mixin.Mixin
- OxygenTankItem
- .height
- GeneratorBlock
- HeatShieldBlock
- VenusDensity
- MagmaAltarBlock
- BatteryBlock
- mth
- GantryBlock
- MultiPlayerGameModeMixin.java
- CrudeOilBlock.java
- AssistPayload

## God Nodes (most connected - your core abstractions)
1. `Content` - 174 edges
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
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java
- `Content` --references--> `Crawler`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/MarsMob.java

## Import Cycles
- None detected.

## Communities (116 total, 71 thin omitted)

### Community 1 - "net.minecraft.world.level.block.Block"
Cohesion: 0.10
Nodes (4): OxygenGeneratorBlock, ElectrolyzerBlock, JumpDriveBlock, SeleniteBlock

### Community 4 - "DustParticles.java"
Cohesion: 0.09
Nodes (7): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain

### Community 5 - "PhobosTerrain"
Cohesion: 0.12
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.05
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 11 - "net.minecraft.world.level.WorldGenLevel"
Cohesion: 0.18
Nodes (4): AcidGeyserFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.20
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.13
Nodes (3): AshClump, Ember, Shard

### Community 18 - "Ship"
Cohesion: 0.15
Nodes (3): Pose, Ship, Move

### Community 20 - "SpaceRS.java"
Cohesion: 0.12
Nodes (9): SurveyPayload, EnginePayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload (+1 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (8): Temperature, ApproachTest, JumpTest, TemperatureTest, IceStationLayoutTest, LavaTubeLayoutTest, MarsCavesTest, MarsTerrainTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (34): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+26 more)

### Community 30 - "VenusTerrain"
Cohesion: 0.19
Nodes (4): MercuryTerrain, Spots, VenusTerrain, Spot

### Community 33 - "CableBlock.java"
Cohesion: 0.13
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Body"
Cohesion: 0.12
Nodes (3): Autopilot, ShipPhysics, Body

### Community 37 - "TankMenu.java"
Cohesion: 0.08
Nodes (3): GeneratorBlockEntity, NavMenu, ContainerData

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "Shipyard.java"
Cohesion: 0.15
Nodes (3): BlockItemMixin, ServerLevelMixin, Shipyard

### Community 41 - "Art"
Cohesion: 0.09
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 47 - ".SpaceRSClient"
Cohesion: 0.14
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 48 - "DustStormFx"
Cohesion: 0.14
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 52 - "net.minecraft.world.level.storage.ValueInput"
Cohesion: 0.07
Nodes (6): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 55 - "PhobosDensity"
Cohesion: 0.21
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 56 - "ClientChunkCacheMixin.java"
Cohesion: 0.11
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, IrisMixin

### Community 58 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.10
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 59 - "net.minecraft.world.level.Level"
Cohesion: 0.15
Nodes (3): OxygenCandleItem, PortBlock, FuelTankBlock

### Community 61 - "ClientShips.java"
Cohesion: 0.14
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 62 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.16
Nodes (4): OilField, FreighterWreck, IceStation, LavaTube

### Community 64 - "CraterDensity"
Cohesion: 0.24
Nodes (3): CraterDensity, INSTANCE, Sampler

### Community 75 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 80 - "MarsDensity"
Cohesion: 0.24
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 82 - "ShipRenderer.java"
Cohesion: 0.16
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 87 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (5): NavComputerBlockEntity, AcidVentBlock, CoreSummonerBlock, DustWebBlock, SealBlock

### Community 88 - "TankMenu"
Cohesion: 0.14
Nodes (4): TankMenu, Open, Slot, GantryStartPayload

### Community 89 - "ShipyardData"
Cohesion: 0.09
Nodes (3): ShipSync, ShipyardData, Space

### Community 90 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 92 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.09
Nodes (7): OilSlickBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 102 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.15
Nodes (6): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, SkyRendererMixin, SoundEngineMixin, WorldBorderMixin

### Community 110 - "VenusDensity"
Cohesion: 0.24
Nodes (4): VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

## Knowledge Gaps
- **75 isolated node(s):** `VENUS_HEIGHT`, `VENUS_REGION`, `ICE`, `ORE`, `SPAWNER` (+70 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 412 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **71 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.Block`, `GantryBlockEntity`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `LivelyRenderer.java`, `net.minecraft.world.level.WorldGenLevel`, `net.minecraft.sounds.SoundEvent`, `com.mojang.serialization.MapCodec`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `MothTests.java`, `Override`, `SpaceSuitItem.java`, `DustStormFx.java`, `NavScreen`, `TankMenu.java`, `Override`, `GantryRenderer.java`, `ShipPhysics.java`, `net.minecraft.world.level.storage.ValueInput`, `ShipHud`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.world.level.Level`, `net.minecraft.resources.ResourceKey`, `SeismicBlockEntity.java`, `IceStation.java`, `RigBlockEntity`, `Burrower`, `Eater`, `Override`, `net.minecraft.core.BlockPos`, `TankMenu`, `net.minecraft.world.phys.shapes.VoxelShape`, `net.minecraft.network.chat.Component`, `Snail`, `Strider`, `OxygenTankItem`, `GantryBlock`, `CrudeOilBlock.java`, `de.spacers.life.SpaceSuitItem`?**
  _High betweenness centrality (0.093) - this node is a cross-community bridge._
- **What connects `VENUS_HEIGHT`, `VENUS_REGION`, `ICE` to the rest of the system?**
  _75 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.Block` be split into smaller, more focused modules?**
  _Cohesion score 0.1037037037037037 - nodes in this community are weakly interconnected._
- **Why does `GantryBlockEntity` connect `GantryBlockEntity` to `net.minecraft.world.level.block.Block`, `Body`, `ShipPhysics.java`, `MercuryMob.java`, `GantryBlock`, `net.minecraft.world.level.storage.ValueInput`, `net.minecraft.core.BlockPos`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Content.java`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10730804810360776 - nodes in this community are weakly interconnected._
- **Why does `MarsTerrain` connect `MarsTerrain` to `org.junit.jupiter.api.Test`, `MarsCaves.java`, `VenusTerrain`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.09485815602836879 - nodes in this community are weakly interconnected._