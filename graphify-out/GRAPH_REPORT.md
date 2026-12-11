# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 186 files · ~118,584 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3019 nodes · 9938 edges · 101 communities (42 shown, 59 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 321 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `e6fa96cd`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.core.BlockPos
- GantryBlockEntity
- Override
- DustParticles.java
- PhobosTerrain
- net.minecraft.world.entity.EntityType
- LivelyRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- net.minecraft.world.entity.LivingEntity
- net.minecraft.server.level.ServerLevel
- TankSlots.java
- SpaceRS.java
- MothTests.java
- org.junit.jupiter.api.Test
- DustStormFx
- Override
- BlockItemMixin.java
- net.minecraft.world.item.ItemStack
- Content.java
- Pose
- Kind
- Kind
- GantryRenderer.java
- net.minecraft.core.Direction
- org.joml.Vector3d
- BatteryBlock
- GeneratorBlockEntity.java
- MarsTerrain
- ClientChunkCacheMixin.java
- net.minecraft.world.phys.Vec3
- Art
- Override
- Ship
- Colossus
- EngineSound
- Satellite
- AcidVentBlock.java
- Shipyard.java
- MercuryTerrain
- ShipPhysics
- org.jspecify.annotations.Nullable
- ShipHud.java
- HeatShieldBlock
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.world.level.levelgen.structure.BoundingBox
- Nav
- net.minecraft.world.level.Level
- OilSlickBlock.java
- ClientShips.java
- net.minecraft.resources.ResourceKey
- .axis
- .SpaceRSClient
- TankScreen.java
- GantryBlock
- RigBlockEntity
- CasingBlock
- .register
- FuelTankBlockEntity
- net.minecraft.network.chat.Component
- LowGravity
- OxygenGeneratorBlockEntity
- SolarPanelBlock
- SurveyScreen.java
- .toSphere
- com.geckolib.renderer.base.GeoRenderState
- Override
- ShipRenderer.java
- CrudeOilBlock.java
- net.minecraft.world.level.WorldGenLevel
- .use
- Reentry
- ChunkMapMixin.java
- Body
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.level.block.Block
- com.geckolib.animatable.instance.AnimatableInstanceCache
- NavMenu
- .temperature
- Seat
- .SpaceRS
- VenusTerrain
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.world.level.material.Fluid

## God Nodes (most connected - your core abstractions)
1. `Content` - 179 edges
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

## Communities (101 total, 59 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (7): RigBlock, CockpitBlock, CoreSummonerBlock, CoreTrophyBlock, DustWebBlock, MagmaAltarBlock, SealBlock

### Community 3 - "Override"
Cohesion: 0.04
Nodes (11): Enemy, Jelly, Lurker, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray (+3 more)

### Community 4 - "DustParticles.java"
Cohesion: 0.10
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, MothRenderer, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.11
Nodes (6): AcidGeyserFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (24): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.09
Nodes (3): AshClump, Ember, Shard

### Community 20 - "SpaceRS.java"
Cohesion: 0.05
Nodes (14): TankMenu, Open, Slot, SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload (+6 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (11): Approach, Temperature, ApproachTest, TemperatureTest, CratersTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest (+3 more)

### Community 23 - "DustStormFx"
Cohesion: 0.09
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 26 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.09
Nodes (4): OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "Pose"
Cohesion: 0.12
Nodes (3): Pose, Move, PoseTest

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (34): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+26 more)

### Community 31 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.11
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.16
Nodes (6): ShieldFx, Draw, Shade, Surface, SystemRenderer, Body

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.09
Nodes (20): Piece, FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN (+12 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 43 - "Ship"
Cohesion: 0.12
Nodes (3): Jump, Ship, ShipyardData

### Community 48 - "Shipyard.java"
Cohesion: 0.11
Nodes (4): ContainerOpenersCounterMixin, PlayerMixin, ServerPlayerGameModeMixin, Shipyard

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 51 - "ShipPhysics"
Cohesion: 0.11
Nodes (4): RigidBody, ShipPhysics, Parts, RigidBodyTest

### Community 52 - "org.jspecify.annotations.Nullable"
Cohesion: 0.07
Nodes (5): ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, JumpDriveBlock, NavComputerBlockEntity

### Community 53 - "ShipHud.java"
Cohesion: 0.11
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 56 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.16
Nodes (4): IrisMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, WorldBorderMixin

### Community 59 - "net.minecraft.world.level.Level"
Cohesion: 0.13
Nodes (3): GeneratorBlock, PortBlock, FuelTankBlock

### Community 61 - "ClientShips.java"
Cohesion: 0.16
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 62 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.12
Nodes (4): OilField, FreighterWreck, IceStation, LavaTube

### Community 64 - ".SpaceRSClient"
Cohesion: 0.12
Nodes (6): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 68 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 79 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.14
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 90 - "Body"
Cohesion: 0.17
Nodes (4): Autopilot, CelestialBody, Body, Space

### Community 91 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.27
Nodes (3): LevelExtractorMixin, SkyRendererMixin, SoundEngineMixin

### Community 92 - "net.minecraft.world.level.block.Block"
Cohesion: 0.08
Nodes (6): OxygenGeneratorBlock, ElectrolyzerBlock, GantryRailBlock, NavComputerBlock, BustBlock, SeleniteBlock

### Community 94 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.14
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 106 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

## Knowledge Gaps
- **75 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+70 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 412 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **59 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `Override`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `MothTests.java`, `Override`, `BlockItemMixin.java`, `net.minecraft.world.item.ItemStack`, `SpaceRSClient.java`, `GantryRenderer.java`, `GeneratorBlockEntity.java`, `Override`, `Satellite`, `AcidVentBlock.java`, `org.jspecify.annotations.Nullable`, `ShipHud.java`, `HeatShieldBlock`, `net.minecraft.world.level.Level`, `OilSlickBlock.java`, `net.minecraft.resources.ResourceKey`, `GantryBlock`, `Mars.java`, `net.minecraft.network.chat.Component`, `IceStation.java`, `SolarPanelBlock`, `net.minecraft.resources.Identifier`, `Override`, `ShipPhysics.java`, `CrudeOilBlock.java`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.level.material.Fluid`?**
  _High betweenness centrality (0.115) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _75 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.04968383017163505 - nodes in this community are weakly interconnected._
- **Why does `Writer` connect `LavaTubeLayout` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `IceStation.java`, `net.minecraft.world.level.WorldGenLevel`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.14039408866995073 - nodes in this community are weakly interconnected._
- **Why does `NavScreen` connect `NavScreen` to `TankScreen.java`, `net.minecraft.client.gui.GuiGraphicsExtractor`, `net.minecraft.network.chat.Component`, `net.minecraft.resources.Identifier`, `ShipPhysics.java`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.0425531914893617 - nodes in this community are weakly interconnected._