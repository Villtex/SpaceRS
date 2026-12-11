# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 183 files · ~114,182 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2892 nodes · 9477 edges · 114 communities (43 shown, 71 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 315 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `32e370e7`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- .statusBar
- net.minecraft.core.BlockPos
- GantryBlockEntity
- ApproachTest
- DustParticles.java
- PhobosTerrain
- LivelyRenderer.java
- net.minecraft.world.level.WorldGenLevel
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.entity.LivingEntity
- net.minecraft.server.level.ServerLevel
- Air.java
- net.minecraft.network.codec.StreamCodec
- MothTests.java
- org.junit.jupiter.api.Test
- DustStormFx
- Override
- PlayerListMixin.java
- SpaceSuitItem.java
- Content.java
- Pose
- Kind
- .postProcess
- Mars.java
- CableBlock.java
- org.joml.Vector3d
- .jump
- GeneratorBlockEntity.java
- MarsTerrain
- Shipyard.java
- .spacers$collideWithShips
- Art
- Override
- Ship
- Colossus
- com.geckolib.animatable.instance.AnimatableInstanceCache
- GantryRenderer.java
- org.spongepowered.asm.mixin.Mixin
- AcidVentBlock.java
- Kind
- Body
- Colossus.java
- .of
- .height
- ClientChunkCacheMixin.java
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
- RigBlockEntity
- .SpaceRS
- .get
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.network.chat.Component
- LowGravity
- CrudeOilBlock.java
- .height
- SurveyScreen.java
- .orbit
- Override
- ShipRenderer.java
- GantryHologram.java
- org.joml.Vector3d
- net.minecraft.world.level.WorldGenLevel
- org.jspecify.annotations.Nullable
- ShipHud.java
- ShipyardData
- .toSphere
- GeneratorBlock
- net.minecraft.world.phys.shapes.VoxelShape
- IrisMixin.java
- SolarPanelBlock
- EngineSound
- Seat
- BatteryBlock
- .speed
- .height
- Temperature
- mth
- EnginePayload
- AssistPayload
- VenusTerrain
- GantryPreviewPayload
- HeatShieldPayload
- PilotPayload
- MagmaAltarBlock
- net.minecraft.client.multiplayer.ClientLevel
- net.minecraft.world.level.block.Block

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

## Communities (114 total, 71 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (5): RigBlock, BatteryBlockEntity, CockpitBlock, CoreSummonerBlock, DustWebBlock

### Community 3 - "ApproachTest"
Cohesion: 0.12
Nodes (4): Approach, JumpCost, ApproachTest, JumpTest

### Community 4 - "DustParticles.java"
Cohesion: 0.09
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 5 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.14
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 11 - "net.minecraft.world.level.WorldGenLevel"
Cohesion: 0.12
Nodes (6): AcidGeyserFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.13
Nodes (3): AshClump, Ember, Shard

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.26
Nodes (5): SurveyPayload, ShipsPayload, SteerPayload, TransitionPayload, SpaceRS

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (7): Nav, NavTest, IceStationLayoutTest, LavaTubeLayoutTest, LowGravityTest, MagmaChamberTest, WindTest

### Community 23 - "DustStormFx"
Cohesion: 0.10
Nodes (4): DustStormFx, Devil, Howl, Wind

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "Pose"
Cohesion: 0.12
Nodes (3): Pose, Move, PoseTest

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (34): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+26 more)

### Community 33 - "CableBlock.java"
Cohesion: 0.10
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.14
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 39 - "Shipyard.java"
Cohesion: 0.13
Nodes (4): BlockItemMixin, ContainerOpenersCounterMixin, ServerPlayerGameModeMixin, Shipyard

### Community 41 - "Art"
Cohesion: 0.09
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (7): PhobosMob, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 43 - "Ship"
Cohesion: 0.10
Nodes (3): Reentry, Ship, ShipyardData

### Community 46 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.14
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 48 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.21
Nodes (3): LevelExtractorMixin, SkyRendererMixin, SoundEngineMixin

### Community 50 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 51 - "Body"
Cohesion: 0.10
Nodes (6): RigidBody, ShipPhysics, Body, Engine, Parts, RigidBodyTest

### Community 52 - "Colossus.java"
Cohesion: 0.05
Nodes (6): OxygenGeneratorBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 59 - "net.minecraft.world.level.Level"
Cohesion: 0.11
Nodes (4): OxygenCandleItem, ElectrolyzerBlock, PortBlock, FuelTankBlock

### Community 61 - "ClientShips.java"
Cohesion: 0.22
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 62 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.17
Nodes (4): OilField, FreighterWreck, IceStation, LavaTube

### Community 64 - ".SpaceRSClient"
Cohesion: 0.24
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 66 - "TankMenu.java"
Cohesion: 0.17
Nodes (3): TankMenu, Open, Slot

### Community 68 - "RigBlockEntity"
Cohesion: 0.07
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, EngineBlock

### Community 71 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.16
Nodes (5): MultiPlayerGameModeMixin, PlayerMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, WorldBorderMixin

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 87 - "org.jspecify.annotations.Nullable"
Cohesion: 0.12
Nodes (4): OxygenGeneratorBlock, BlockEntity, JumpDriveBlock, NavComputerBlockEntity

### Community 90 - ".toSphere"
Cohesion: 0.22
Nodes (3): Space, SphereMap, SphereMapTest

### Community 92 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.08
Nodes (6): OilSlickBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 106 - "VenusTerrain"
Cohesion: 0.19
Nodes (4): MercuryTerrain, Spots, VenusTerrain, Spot

### Community 115 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (5): CasingBlock, GantryBlock, HeatShieldBlock, SealBlock, SeleniteBlock

## Knowledge Gaps
- **75 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+70 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 413 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **71 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `net.minecraft.world.level.WorldGenLevel`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `Air.java`, `net.minecraft.network.codec.StreamCodec`, `MothTests.java`, `Override`, `SpaceSuitItem.java`, `SpaceRSClient.java`, `Mars.java`, `CableBlock.java`, `GeneratorBlockEntity.java`, `Override`, `ShipPhysics.java`, `GantryRenderer.java`, `AcidVentBlock.java`, `Colossus.java`, `NavMenu.java`, `net.minecraft.world.level.Level`, `net.minecraft.world.item.Item`, `net.minecraft.resources.ResourceKey`, `TankMenu.java`, `RigBlockEntity`, `IceStation.java`, `CrudeOilBlock.java`, `net.minecraft.resources.Identifier`, `de.spacers.life.SpaceSuitItem`, `Override`, `org.jspecify.annotations.Nullable`, `ShipHud.java`, `net.minecraft.world.phys.shapes.VoxelShape`, `net.minecraft.world.level.block.Block`?**
  _High betweenness centrality (0.083) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _75 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.05985915492957746 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `IceStation.java`, `org.junit.jupiter.api.Test`, `.postProcess`?**
  _High betweenness centrality (0.040) - this node is a cross-community bridge._
- **Should `ApproachTest` be split into smaller, more focused modules?**
  _Cohesion score 0.11857707509881422 - nodes in this community are weakly interconnected._
- **Why does `Core` connect `net.minecraft.server.level.ServerLevel` to `MercuryMob.java`, `net.minecraft.world.entity.EntityType`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.021) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.09276018099547512 - nodes in this community are weakly interconnected._