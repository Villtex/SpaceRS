# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 179 files · ~109,560 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2826 nodes · 9239 edges · 101 communities (40 shown, 61 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 316 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `7e41cf39`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.world.level.block.Block
- GantryBlockEntity
- Body
- DustParticles.java
- PhobosTerrain
- net.minecraft.world.entity.EntityType
- SpaceRSClient.java
- net.minecraft.world.level.WorldGenLevel
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- com.mojang.serialization.MapCodec
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.entity.LivingEntity
- ShipyardData
- TankSlots.java
- SpaceRS.java
- MothTests.java
- org.junit.jupiter.api.Test
- Nav
- Override
- .get
- SpaceSuitItem.java
- Content.java
- .toWorld
- Kind
- VenusTerrain
- net.minecraft.world.level.levelgen.structure.BoundingBox
- net.minecraft.core.BlockPos
- CableBlock.java
- org.joml.Vector3d
- RigidBody
- NavScreen
- net.minecraft.network.chat.Component
- MarsTerrain
- Shipyard.java
- EntityMixin.java
- Art
- Override
- RefineryBlockEntity
- Colossus
- .SpaceRSClient
- PumpjackBlockEntity
- OxygenGeneratorBlockEntity
- Kind
- GeneratorBlockEntity
- RigBlockEntity.java
- ShipHud
- IrisMixin.java
- net.minecraft.client.multiplayer.ClientLevel
- CrudeOilBlock.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- MagmaAltarBlock
- CelestialBody
- org.spongepowered.asm.mixin.injection.Inject
- Ship
- .axis
- SeismicBlockEntity
- TankScreen
- ClientChunkCacheMixin.java
- ClientShips
- SolarPanelBlock
- net.minecraft.server.level.ServerPlayer
- net.minecraft.world.level.Level
- BlockItemMixin.java
- GantryScreen
- LowGravity
- IceStation.java
- RigBlockEntity
- ApproachTest
- net.minecraft.world.item.Item
- SurveyScreen.java
- net.minecraft.world.level.material.Fluid
- Override
- ShipRenderer.java
- MarsTerrainTest
- Reentry
- Temperature
- net.minecraft.world.level.block.state.BlockState
- .toSphere
- MercuryTerrain
- OilSlickBlock.java
- ShipHud.java
- net.minecraft.core.Direction
- EngineSound
- Seat
- GantryBlock
- org.spongepowered.asm.mixin.Mixin
- Air
- .tick

## God Nodes (most connected - your core abstractions)
1. `Content` - 171 edges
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
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (101 total, 61 thin omitted)

### Community 1 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (9): OxygenGeneratorBlock, ElectrolyzerBlock, GantryRailBlock, HeatShieldBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock (+1 more)

### Community 3 - "Body"
Cohesion: 0.16
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "DustParticles.java"
Cohesion: 0.06
Nodes (10): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+2 more)

### Community 5 - "PhobosTerrain"
Cohesion: 0.14
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 10 - "SpaceRSClient.java"
Cohesion: 0.04
Nodes (5): GantryRenderer, Frame, LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 11 - "net.minecraft.world.level.WorldGenLevel"
Cohesion: 0.16
Nodes (4): Piece, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.09
Nodes (12): Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER (+4 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.06
Nodes (25): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+17 more)

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.13
Nodes (3): AshClump, Ember, Shard

### Community 20 - "SpaceRS.java"
Cohesion: 0.07
Nodes (11): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, ShipsPayload (+3 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (6): LeapTest, TemperatureTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MarsCavesTest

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
Cohesion: 0.25
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 32 - "net.minecraft.core.BlockPos"
Cohesion: 0.10
Nodes (4): BlockEntity, FuelTankBlock, JumpDriveBlock, NavComputerBlockEntity

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.15
Nodes (6): ShieldFx, Draw, Shade, Surface, SystemRenderer, Body

### Community 37 - "net.minecraft.network.chat.Component"
Cohesion: 0.08
Nodes (5): TankMenu, Open, Slot, NavMenu, ContainerData

### Community 38 - "MarsTerrain"
Cohesion: 0.14
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "Shipyard.java"
Cohesion: 0.16
Nodes (4): ContainerOpenersCounterMixin, PlayerListMixin, ServerPlayerGameModeMixin, Shipyard

### Community 41 - "Art"
Cohesion: 0.10
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (7): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 47 - ".SpaceRSClient"
Cohesion: 0.15
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 52 - "RigBlockEntity.java"
Cohesion: 0.04
Nodes (6): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 53 - "ShipHud"
Cohesion: 0.13
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 58 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.14
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 60 - "CelestialBody"
Cohesion: 0.16
Nodes (3): Autopilot, CelestialBody, Space

### Community 61 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.16
Nodes (5): MultiPlayerGameModeMixin, PlayerMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, WorldBorderMixin

### Community 62 - "Ship"
Cohesion: 0.16
Nodes (3): Pose, Ship, Move

### Community 67 - "ClientShips"
Cohesion: 0.21
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 70 - "net.minecraft.world.level.Level"
Cohesion: 0.10
Nodes (3): OxygenCandleItem, GeneratorBlock, PortBlock

### Community 74 - "IceStation.java"
Cohesion: 0.09
Nodes (4): OilField, FreighterWreck, IceStation, LavaTube

### Community 81 - "Override"
Cohesion: 0.05
Nodes (7): Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 87 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.06
Nodes (5): RigBlock, CasingBlock, CockpitBlock, CoreSummonerBlock, DustWebBlock

### Community 90 - ".toSphere"
Cohesion: 0.22
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 91 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 102 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.14
Nodes (4): EnvironmentAttributeSystemMixin, LevelExtractorMixin, SkyRendererMixin, SoundEngineMixin

## Knowledge Gaps
- **75 isolated node(s):** `VENUS_HEIGHT`, `VENUS_REGION`, `ICE`, `ORE`, `SPAWNER` (+70 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 407 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **61 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.Block`, `GantryBlockEntity`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `SpaceRSClient.java`, `net.minecraft.sounds.SoundEvent`, `com.mojang.serialization.MapCodec`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `MothTests.java`, `Override`, `SpaceSuitItem.java`, `net.minecraft.core.BlockPos`, `net.minecraft.network.chat.Component`, `Override`, `ShipPhysics.java`, `RigBlockEntity.java`, `CrudeOilBlock.java`, `SolarPanelBlock`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.world.level.Level`, `IceStation.java`, `net.minecraft.world.item.Item`, `net.minecraft.world.level.material.Fluid`, `Override`, `OilSlickBlock.java`, `ShipHud.java`, `GantryBlock`, `de.spacers.life.SpaceSuitItem`?**
  _High betweenness centrality (0.139) - this node is a cross-community bridge._
- **What connects `VENUS_HEIGHT`, `VENUS_REGION`, `ICE` to the rest of the system?**
  _75 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.Block` be split into smaller, more focused modules?**
  _Cohesion score 0.061872909698996656 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `ShipPhysics.java`, `org.junit.jupiter.api.Test`, `net.minecraft.world.level.levelgen.structure.BoundingBox`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.11839323467230443 - nodes in this community are weakly interconnected._
- **Why does `GantryBlockEntity` connect `GantryBlockEntity` to `net.minecraft.core.BlockPos`, `net.minecraft.world.level.Level`, `ShipPhysics.java`, `MercuryMob.java`, `RigBlockEntity.java`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.nbt.CompoundTag`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Content.java`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06298076923076923 - nodes in this community are weakly interconnected._