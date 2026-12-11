# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 186 files · ~118,705 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3023 nodes · 9965 edges · 117 communities (50 shown, 67 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 337 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `a0513211`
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
- MercuryMob.java
- net.minecraft.server.level.ServerLevel
- TankSlots.java
- net.minecraft.network.codec.StreamCodec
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
- Body
- AcidVentBlock.java
- Shipyard.java
- MercuryTerrain
- Lurker
- RigidBody
- org.jspecify.annotations.Nullable
- ShipHud.java
- org.jspecify.annotations.Nullable
- org.spongepowered.asm.mixin.injection.Inject
- .postProcess
- Nav
- net.minecraft.world.level.Level
- OilSlickBlock.java
- ClientShips.java
- net.minecraft.resources.ResourceKey
- .axis
- .SpaceRSClient
- TankScreen.java
- GantryBlock
- SpaceRS.java
- RigBlockEntity
- ElectrolyzerBlock
- .register
- Slinger
- net.minecraft.network.chat.Component
- LowGravity
- OxygenGeneratorBlockEntity
- SolarPanelBlock
- SurveyScreen.java
- .toSphere
- Override
- ShipRenderer.java
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- net.minecraft.world.level.WorldGenLevel
- SystemRenderer
- PhobosDensity
- net.minecraft.world.entity.Entity
- BlockItemMixin.java
- CelestialBody
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.level.block.Block
- net.minecraft.world.level.levelgen.structure.BoundingBox
- com.geckolib.animatable.instance.AnimatableInstanceCache
- NavMenu
- net.minecraft.resources.Identifier
- Seat
- .SpaceRS
- ApproachTest
- MarsDensity
- list
- VenusDensity
- net.neoforged.neoforge.network.handling.IPayloadContext
- net.minecraft.world.entity.player.Inventory
- VenusTerrain
- net.minecraft.world.item.ItemStack
- .height
- VenusSkyFx
- EnginePayload.java
- AssistPayload
- .place
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- Temperature
- net.minecraft.world.level.material.Fluid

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
- `Crawler` --inherits--> `DungeonMob`  [EXTRACTED]
  src/main/java/de/spacers/mob/MarsMob.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Drifter` --inherits--> `DungeonMob`  [EXTRACTED]
  src/main/java/de/spacers/mob/MarsMob.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Worm` --inherits--> `DungeonMob`  [EXTRACTED]
  src/main/java/de/spacers/mob/MarsMob.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Burrower` --inherits--> `DungeonMob`  [EXTRACTED]
  src/main/java/de/spacers/mob/MercuryMob.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (117 total, 67 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (6): RigBlock, CasingBlock, CockpitBlock, CoreSummonerBlock, DustWebBlock, SealBlock

### Community 4 - "DustParticles.java"
Cohesion: 0.11
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 5 - "PhobosTerrain"
Cohesion: 0.14
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.09
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.14
Nodes (4): AcidGeyserFeature, MagmaChamberFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (7): Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.20
Nodes (3): CraterDensity, INSTANCE, Sampler

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.11
Nodes (3): AshClump, Ember, Shard

### Community 18 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.14
Nodes (3): Reentry, Vent, VenusVolcanoes

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.13
Nodes (7): SurveyPayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.09
Nodes (6): TemperatureTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, LowGravityTest, MarsCavesTest

### Community 23 - "DustStormFx"
Cohesion: 0.11
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): Crawler, Drifter, Newt, Weaver, Worm

### Community 26 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "Pose"
Cohesion: 0.12
Nodes (3): Pose, Move, PoseTest

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (34): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+26 more)

### Community 31 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.12
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.10
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (9): Leap, PhobosMob, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller (+1 more)

### Community 43 - "Ship"
Cohesion: 0.12
Nodes (3): Ship, ShipSync, ShipyardData

### Community 46 - "Body"
Cohesion: 0.13
Nodes (5): Autopilot, ShipPhysics, Body, Engine, Parts

### Community 48 - "Shipyard.java"
Cohesion: 0.14
Nodes (3): PlayerMixin, ServerPlayerGameModeMixin, Shipyard

### Community 49 - "MercuryTerrain"
Cohesion: 0.21
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "Lurker"
Cohesion: 0.13
Nodes (3): Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal

### Community 52 - "org.jspecify.annotations.Nullable"
Cohesion: 0.07
Nodes (4): BatteryBlockEntity, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 53 - "ShipHud.java"
Cohesion: 0.12
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 56 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.15
Nodes (4): IrisMixin, MultiPlayerGameModeMixin, ServerGamePacketListenerImplMixin, WorldBorderMixin

### Community 59 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (5): OxygenCandleItem, GeneratorBlock, PortBlock, FuelTankBlock, MagmaAltarBlock

### Community 61 - "ClientShips.java"
Cohesion: 0.20
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 62 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.18
Nodes (4): OilField, FreighterWreck, IceStation, LavaTube

### Community 64 - ".SpaceRSClient"
Cohesion: 0.15
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 68 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 69 - "ElectrolyzerBlock"
Cohesion: 0.12
Nodes (3): ElectrolyzerBlock, ElectrolyzerBlockEntity, FluidStacksResourceHandler

### Community 79 - ".toSphere"
Cohesion: 0.22
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, LookAtPlayerGoal

### Community 82 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "net.minecraft.world.level.levelgen.densityfunction.DensitySampler"
Cohesion: 0.21
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 86 - "SystemRenderer"
Cohesion: 0.20
Nodes (3): SystemRenderer, Body, Mars

### Community 87 - "PhobosDensity"
Cohesion: 0.18
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 91 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.17
Nodes (4): ContainerOpenersCounterMixin, LevelExtractorMixin, SkyRendererMixin, SoundEngineMixin

### Community 92 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (8): OxygenGeneratorBlock, GantryRailBlock, HeatShieldBlock, Emitter, JumpDriveBlock, BustBlock, CoreTrophyBlock, SeleniteBlock

### Community 94 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.08
Nodes (4): CrudeOilBlock, Entity, JumpDriveBlockEntity, Entity

### Community 100 - "MarsDensity"
Cohesion: 0.26
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 102 - "VenusDensity"
Cohesion: 0.25
Nodes (4): VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

### Community 106 - "VenusTerrain"
Cohesion: 0.19
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 113 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.20
Nodes (3): ClientLevelMixin, ParticleMixin, ServerLevelMixin

## Knowledge Gaps
- **75 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+70 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 415 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **67 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `Override`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `TankSlots.java`, `MothTests.java`, `Override`, `BlockItemMixin.java`, `net.minecraft.world.item.ItemStack`, `SpaceRSClient.java`, `GantryRenderer.java`, `GeneratorBlockEntity.java`, `Override`, `AcidVentBlock.java`, `Lurker`, `org.jspecify.annotations.Nullable`, `org.jspecify.annotations.Nullable`, `net.minecraft.world.level.Level`, `OilSlickBlock.java`, `net.minecraft.resources.ResourceKey`, `GantryBlock`, `SpaceRS.java`, `Slinger`, `net.minecraft.network.chat.Component`, `SolarPanelBlock`, `net.minecraft.sounds.SoundEvent`, `Override`, `net.minecraft.world.entity.Entity`, `net.minecraft.world.level.block.Block`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `NavMenu`, `net.minecraft.resources.Identifier`, `list`, `net.minecraft.world.entity.player.Inventory`, `net.minecraft.world.item.ItemStack`, `net.minecraft.world.level.material.Fluid`?**
  _High betweenness centrality (0.114) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _75 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.05261261261261261 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `Seat`, `net.minecraft.core.BlockPos`, `.register`, `net.minecraft.world.phys.Vec3`, `Body`, `Shipyard.java`, `ShipRenderer.java`, `net.minecraft.server.level.ServerLevel`, `org.jspecify.annotations.Nullable`, `net.minecraft.network.codec.StreamCodec`, `org.spongepowered.asm.mixin.injection.Inject`, `BlockItemMixin.java`, `CelestialBody`, `Pose`, `ClientShips.java`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10460992907801418 - nodes in this community are weakly interconnected._
- **Why does `Writer` connect `LavaTubeLayout` to `net.minecraft.core.BlockPos`, `IceStation.java`, `net.minecraft.world.level.WorldGenLevel`, `net.minecraft.world.level.levelgen.structure.BoundingBox`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.08974358974358974 - nodes in this community are weakly interconnected._