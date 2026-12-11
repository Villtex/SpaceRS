# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 184 files · ~115,045 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2904 nodes · 9518 edges · 111 communities (42 shown, 69 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 317 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `91087747`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.core.BlockPos
- GantryBlockEntity
- ApproachTest
- DustParticles.java
- PhobosTerrain
- net.minecraft.world.entity.EntityType
- GantryRenderer.java
- com.mojang.serialization.MapCodec
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.entity.LivingEntity
- net.minecraft.server.level.ServerLevel
- Air.java
- SpaceRS.java
- MothTests.java
- org.junit.jupiter.api.Test
- .SpaceRSClient
- Override
- PlayerListMixin.java
- SpaceSuitItem.java
- Content.java
- Pose
- Kind
- .postProcess
- GantryRenderer.java
- ShipPhysics.java
- org.joml.Vector3d
- net.minecraft.core.Direction
- net.minecraft.client.gui.GuiGraphicsExtractor
- GeneratorBlockEntity.java
- MarsTerrain
- ClientChunkCacheMixin.java
- EntityMixin.java
- Art
- Override
- Ship
- Colossus
- EngineSound.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- net.minecraft.util.RandomSource
- Shipyard.java
- .smooth
- Body
- Colossus.java
- .of
- .height
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.world.level.levelgen.structure.BoundingBox
- TankMenu.java
- net.minecraft.world.level.Level
- net.minecraft.world.item.Item
- ClientShips.java
- net.minecraft.resources.ResourceKey
- .axis
- .SpaceRSClient
- TankScreen
- Open
- RigBlockEntity
- .SpaceRS
- .get
- FuelTankBlockEntity
- net.minecraft.network.chat.Component
- LowGravity
- OxygenGeneratorBlockEntity
- SolarPanelBlock
- SurveyScreen.java
- .toSphere
- Space.java
- Override
- ShipRenderer.java
- ShieldFx.java
- org.joml.Vector3d
- net.minecraft.world.level.WorldGenLevel
- MultiPlayerGameModeMixin.java
- Reentry.java
- .type
- org.joml.Vector3d
- SkyRendererMixin.java
- net.minecraft.world.phys.shapes.VoxelShape
- JumpDriveBlockEntity
- .targets
- .temperature
- Seat
- ShipyardData
- VenusSkyFx
- Temperature
- mth
- net.minecraft.world.level.levelgen.structure.StructureType
- AssistPayload
- VenusTerrain
- GantryPreviewPayload
- HeatShieldPayload
- PilotPayload
- .type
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
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `ShipyardData` --references--> `Body`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/ShipPhysics.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java
- `Content` --references--> `Crawler`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/MarsMob.java

## Import Cycles
- None detected.

## Communities (111 total, 69 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (6): OilSlickBlock, RigBlock, GantryBlock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock

### Community 4 - "DustParticles.java"
Cohesion: 0.09
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 5 - "PhobosTerrain"
Cohesion: 0.14
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 10 - "GantryRenderer.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 11 - "com.mojang.serialization.MapCodec"
Cohesion: 0.17
Nodes (4): AcidGeyserFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.12
Nodes (3): AshClump, Ember, Shard

### Community 18 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.11
Nodes (3): Shipyard, Vent, VenusVolcanoes

### Community 20 - "SpaceRS.java"
Cohesion: 0.25
Nodes (5): EnginePayload, ShipsPayload, SteerPayload, TransitionPayload, SpaceRS

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (6): NavTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MagmaChamberTest, MarsCavesTest

### Community 23 - ".SpaceRSClient"
Cohesion: 0.14
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 24 - "Override"
Cohesion: 0.07
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (34): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+26 more)

### Community 33 - "ShipPhysics.java"
Cohesion: 0.07
Nodes (3): CableBlock, Net, SealBlock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "net.minecraft.core.Direction"
Cohesion: 0.15
Nodes (3): ElectrolyzerBlockEntity, FluidStacksResourceHandler, Multiblock

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.10
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 43 - "Ship"
Cohesion: 0.17
Nodes (3): Pose, Ship, Move

### Community 44 - "Colossus"
Cohesion: 0.06
Nodes (11): Colossus, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE (+3 more)

### Community 47 - "net.minecraft.util.RandomSource"
Cohesion: 0.14
Nodes (3): AcidVentBlock, NearTubeFilter, PolarFilter

### Community 48 - "Shipyard.java"
Cohesion: 0.14
Nodes (7): BlockItemMixin, ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, ServerLevelMixin, SoundEngineMixin, WorldBorderMixin

### Community 49 - ".smooth"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 51 - "Body"
Cohesion: 0.11
Nodes (6): RigidBody, ShipPhysics, Body, Engine, Parts, RigidBodyTest

### Community 52 - "Colossus.java"
Cohesion: 0.06
Nodes (5): BatteryBlockEntity, BlockEntity, Entity, HeatShieldBlockEntity, JumpDriveBlock

### Community 53 - ".of"
Cohesion: 0.13
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 56 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (4): ChunkMapMixin, IrisMixin, ServerGamePacketListenerImplMixin, ServerPlayerGameModeMixin

### Community 58 - "TankMenu.java"
Cohesion: 0.09
Nodes (4): TankMenu, NavComputerBlock, NavComputerBlockEntity, NavMenu

### Community 59 - "net.minecraft.world.level.Level"
Cohesion: 0.10
Nodes (5): OxygenCandleItem, GeneratorBlock, PortBlock, FuelTankBlock, Mars

### Community 61 - "ClientShips.java"
Cohesion: 0.17
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 64 - ".SpaceRSClient"
Cohesion: 0.20
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 68 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 79 - ".toSphere"
Cohesion: 0.22
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.14
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 90 - "org.joml.Vector3d"
Cohesion: 0.14
Nodes (3): Autopilot, CelestialBody, Jump

### Community 92 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.05
Nodes (11): OxygenGeneratorBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, CockpitBlock, GantryRailBlock, HeatShieldBlock, Emitter (+3 more)

### Community 106 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

## Knowledge Gaps
- **75 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+70 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 410 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **69 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `GantryRenderer.java`, `com.mojang.serialization.MapCodec`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `Air.java`, `SpaceRS.java`, `MothTests.java`, `Override`, `SpaceSuitItem.java`, `GantryRenderer.java`, `ShipPhysics.java`, `GeneratorBlockEntity.java`, `Override`, `net.minecraft.util.RandomSource`, `Colossus.java`, `.of`, `TankMenu.java`, `net.minecraft.world.level.Level`, `net.minecraft.resources.ResourceKey`, `NavScreen.java`, `IceStation.java`, `Override`, `ShieldFx.java`, `net.minecraft.world.phys.shapes.VoxelShape`, `.temperature`, `net.minecraft.world.level.levelgen.structure.StructureType`, `net.minecraft.world.level.material.Fluid`?**
  _High betweenness centrality (0.091) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _75 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.05128205128205128 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `IceStation.java`, `org.junit.jupiter.api.Test`, `.postProcess`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.1402116402116402 - nodes in this community are weakly interconnected._
- **Why does `MarsTerrain` connect `MarsTerrain` to `MarsCaves.java`, `.height`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.09490196078431372 - nodes in this community are weakly interconnected._