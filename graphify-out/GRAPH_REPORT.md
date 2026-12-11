# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 184 files · ~114,726 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2902 nodes · 9511 edges · 117 communities (42 shown, 75 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 317 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `b6a5f549`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.core.BlockPos
- GantryBlockEntity
- org.junit.jupiter.api.Test
- DustParticles.java
- PhobosTerrain
- net.minecraft.world.entity.EntityType
- GantryRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.entity.LivingEntity
- net.minecraft.server.level.ServerLevel
- Air.java
- SpaceRS.java
- MothTests.java
- assertequals
- IceStationLayout
- Override
- PlayerListMixin.java
- SpaceSuitItem.java
- Content.java
- Pose
- Kind
- .postProcess
- BlockItemMixin.java
- CableBlock.java
- org.joml.Vector3d
- RigidBody
- net.minecraft.client.gui.GuiGraphicsExtractor
- GeneratorBlockEntity.java
- MarsTerrain
- Shipyard.java
- MultiPlayerGameModeMixin.java
- Art
- Override
- Ship
- Colossus
- ShipPhysics.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- com.mojang.serialization.MapCodec
- org.spongepowered.asm.mixin.Mixin
- .smooth
- Kind
- Body
- Colossus.java
- .of
- .height
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.world.level.levelgen.structure.BoundingBox
- NavMenu.java
- net.minecraft.world.level.Level
- net.minecraft.world.item.Item
- ClientShips.java
- net.minecraft.resources.ResourceKey
- .axis
- .SpaceRSClient
- TankScreen
- TankMenu.java
- Hopper
- RigBlockEntity
- Air.java
- .get
- MarsDensity
- net.minecraft.network.chat.Component
- LowGravity
- OxygenGeneratorBlockEntity
- .height
- net.minecraft.resources.Identifier
- SurveyScreen.java
- .orbit
- Roller
- Override
- ShipRenderer.java
- ShieldFx.java
- org.joml.Vector3d
- net.minecraft.world.level.WorldGenLevel
- MercuryDensity
- Reentry.java
- ShipyardData
- org.joml.Vector3d
- VenusDensity
- net.minecraft.world.phys.shapes.VoxelShape
- IrisMixin.java
- JumpDriveBlockEntity
- Nav
- .temperature
- Seat
- ShipyardData
- .speed
- VenusSkyFx
- Temperature
- mth
- net.minecraft.nbt.CompoundTag
- AssistPayload
- VenusTerrain
- LightGoal
- net.minecraft.client.multiplayer.ClientLevel
- net.minecraft.world.level.material.Fluid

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
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `ShipyardData` --references--> `Body`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/ShipPhysics.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (117 total, 75 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (7): RigBlock, Multiblock, CockpitBlock, GantryBlock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock

### Community 2 - "GantryBlockEntity"
Cohesion: 0.08
Nodes (3): GantryRenderer, Frame, GantryBlockEntity

### Community 3 - "org.junit.jupiter.api.Test"
Cohesion: 0.16
Nodes (4): ApproachTest, CratersTest, MagmaChamberTest, MarsCavesTest

### Community 4 - "DustParticles.java"
Cohesion: 0.05
Nodes (15): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+7 more)

### Community 5 - "PhobosTerrain"
Cohesion: 0.16
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

### Community 10 - "GantryRenderer.java"
Cohesion: 0.09
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.06
Nodes (7): CrudeOilBlock, AcidGeyserFeature, AcidVentBlock, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, SealBlock

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.17
Nodes (4): CraterDensity, INSTANCE, Sampler, Sampler

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.12
Nodes (3): AshClump, Ember, Shard

### Community 20 - "SpaceRS.java"
Cohesion: 0.12
Nodes (10): SurveyPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload (+2 more)

### Community 22 - "assertequals"
Cohesion: 0.11
Nodes (3): JumpTest, FreighterWreckLayoutTest, LavaTubeLayoutTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.17
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.10
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "Ship"
Cohesion: 0.12
Nodes (3): Pose, Ship, Move

### Community 47 - "com.mojang.serialization.MapCodec"
Cohesion: 0.15
Nodes (7): NearTubeFilter, PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, PolarFilter

### Community 48 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.18
Nodes (5): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, ServerPlayerGameModeMixin, SkyRendererMixin

### Community 50 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 51 - "Body"
Cohesion: 0.13
Nodes (4): Autopilot, ShipPhysics, Body, Parts

### Community 52 - "Colossus.java"
Cohesion: 0.05
Nodes (8): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, BlockEntity, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, JumpDriveBlock

### Community 56 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.11
Nodes (4): ChunkMapMixin, ClientChunkCacheMixin, ServerGamePacketListenerImplMixin, WorldBorderMixin

### Community 59 - "net.minecraft.world.level.Level"
Cohesion: 0.07
Nodes (7): OxygenCandleItem, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, HeatShieldBlock

### Community 61 - "ClientShips.java"
Cohesion: 0.14
Nodes (3): ClientShips, Entry, SoundEngineMixin

### Community 62 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.12
Nodes (4): OilField, FreighterWreck, IceStation, LavaTube

### Community 64 - ".SpaceRSClient"
Cohesion: 0.24
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 66 - "TankMenu.java"
Cohesion: 0.24
Nodes (3): TankMenu, Open, Slot

### Community 68 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 70 - ".get"
Cohesion: 0.11
Nodes (3): Jump, JumpCost, ShipCommands

### Community 71 - "MarsDensity"
Cohesion: 0.21
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.13
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 86 - "MercuryDensity"
Cohesion: 0.23
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 90 - "org.joml.Vector3d"
Cohesion: 0.11
Nodes (6): Approach, CelestialBody, Engine, Space, SphereMap, SphereMapTest

### Community 91 - "VenusDensity"
Cohesion: 0.27
Nodes (4): VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

### Community 92 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.05
Nodes (10): OxygenGeneratorBlock, OilSlickBlock, CasingBlock, SolarPanelBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock (+2 more)

### Community 106 - "VenusTerrain"
Cohesion: 0.19
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 113 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.19
Nodes (3): ClientLevelMixin, MinecraftMixin, ParticleMixin

## Knowledge Gaps
- **75 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+70 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 410 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **75 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `Air.java`, `SpaceRS.java`, `MothTests.java`, `Override`, `SpaceSuitItem.java`, `GeneratorBlockEntity.java`, `Override`, `ShipPhysics.java`, `com.mojang.serialization.MapCodec`, `Colossus.java`, `NavMenu.java`, `net.minecraft.world.level.Level`, `net.minecraft.resources.ResourceKey`, `TankMenu.java`, `Hopper`, `Air.java`, `net.minecraft.resources.Identifier`, `Roller`, `Override`, `net.minecraft.world.phys.shapes.VoxelShape`, `net.minecraft.world.level.material.Fluid`?**
  _High betweenness centrality (0.094) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _75 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.06034801925212884 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `IceStation.java`, `assertequals`, `IceStationLayout`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.08106473079249849 - nodes in this community are weakly interconnected._
- **Why does `Writer` connect `LavaTubeLayout` to `net.minecraft.core.BlockPos`, `net.minecraft.nbt.CompoundTag`, `IceStation.java`, `net.minecraft.world.level.WorldGenLevel`, `net.minecraft.world.level.levelgen.structure.BoundingBox`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.05280437756497948 - nodes in this community are weakly interconnected._