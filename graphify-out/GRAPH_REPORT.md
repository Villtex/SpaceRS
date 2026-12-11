# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 186 files · ~118,702 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3022 nodes · 9970 edges · 111 communities (45 shown, 66 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 343 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `540ccb87`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.world.level.block.state.BlockState
- GantryBlockEntity
- Override
- DustParticles.java
- PhobosTerrain
- net.minecraft.world.entity.EntityType
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- net.minecraft.world.entity.LivingEntity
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
- Ship
- net.minecraft.client.gui.GuiGraphicsExtractor
- GeneratorBlockEntity
- MarsTerrain
- ClientChunkCacheMixin.java
- net.minecraft.world.phys.Vec3
- Art
- Override
- net.minecraft.server.level.ServerPlayer
- Colossus
- EngineSound
- Body
- net.minecraft.world.level.block.state.properties.BooleanProperty
- Shipyard.java
- MercuryTerrain
- RigidBody
- org.jspecify.annotations.Nullable
- ShipHud.java
- LivelyRenderer
- org.spongepowered.asm.mixin.injection.Inject
- .postProcess
- Nav
- net.minecraft.world.level.Level
- FuelTankBlockEntity
- ClientShips.java
- net.minecraft.resources.ResourceKey
- .axis
- .SpaceRSClient
- TankScreen.java
- SeismicBlockEntity
- RigBlockEntity
- ElectrolyzerBlock
- .register
- Slinger
- net.minecraft.network.chat.Component
- LowGravity
- OxygenGeneratorBlockEntity
- BatteryBlockEntity
- SurveyScreen.java
- .toSphere
- Override
- ShipRenderer.java
- GantryHologram.java
- JumpCost
- net.minecraft.world.level.WorldGenLevel
- SystemRenderer
- BlockItemMixin.java
- CelestialBody
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.level.block.Block
- net.minecraft.nbt.CompoundTag
- com.geckolib.animatable.instance.AnimatableInstanceCache
- TankMenu.java
- com.geckolib.renderer.base.GeoRenderState
- Seat
- Air.java
- ApproachTest
- CrudeOilBlock.java
- Piece
- net.neoforged.neoforge.network.handling.IPayloadContext
- VenusTerrain
- VenusSkyFx
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- ShipPhysics.java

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

## Communities (111 total, 66 thin omitted)

### Community 1 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.06
Nodes (5): GeneratorBlock, RigBlock, BatteryBlock, AcidVentBlock, DustWebBlock

### Community 3 - "Override"
Cohesion: 0.06
Nodes (6): Jelly, Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray, WaterAvoidingRandomStrollGoal

### Community 4 - "DustParticles.java"
Cohesion: 0.11
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 5 - "PhobosTerrain"
Cohesion: 0.12
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 6 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.13
Nodes (4): DungeonMob, MarsMob, PhobosMob, VenusMob

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.12
Nodes (6): AcidGeyserFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (8): Guardian, Mite, Shade, Wisp, Wraith, WaterAvoidingRandomStrollGoal, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.11
Nodes (4): OxygenTankItem, AshClump, Ember, Shard

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.17
Nodes (8): SurveyPayload, AssistPayload, EnginePayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload, SpaceRS

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (9): Temperature, TemperatureTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, LowGravityTest, MagmaChamberTest, MarsCavesTest (+1 more)

### Community 23 - "DustStormFx"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): Crawler, Drifter, Newt, Weaver, Worm

### Community 26 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (34): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+26 more)

### Community 31 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.08
Nodes (5): CableBlock, Net, Multiblock, MagmaAltarBlock, SealBlock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.21
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Ship"
Cohesion: 0.13
Nodes (3): Reentry, Ship, Move

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.10
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 46 - "Body"
Cohesion: 0.16
Nodes (4): ShipPhysics, Body, Engine, Parts

### Community 47 - "net.minecraft.world.level.block.state.properties.BooleanProperty"
Cohesion: 0.08
Nodes (4): OxygenGeneratorBlock, CasingBlock, CoreSummonerBlock, SeleniteBlock

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 52 - "org.jspecify.annotations.Nullable"
Cohesion: 0.07
Nodes (7): ElectrolyzerBlock, SolarPanelBlock, BlockEntity, FuelTankBlock, HeatShieldBlock, JumpDriveBlock, NavComputerBlockEntity

### Community 55 - "LivelyRenderer"
Cohesion: 0.22
Nodes (3): LivelyRenderer, MothRenderer, SlingerRenderer

### Community 56 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.14
Nodes (3): ChunkMapMixin, IrisMixin, ServerGamePacketListenerImplMixin

### Community 59 - "net.minecraft.world.level.Level"
Cohesion: 0.12
Nodes (4): OxygenCandleItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock

### Community 61 - "ClientShips.java"
Cohesion: 0.19
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 62 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.13
Nodes (4): OilField, FreighterWreck, IceStation, LavaTube

### Community 64 - ".SpaceRSClient"
Cohesion: 0.20
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 68 - "RigBlockEntity"
Cohesion: 0.05
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 79 - ".toSphere"
Cohesion: 0.19
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, Eater, FeedGoal, Snail, Spitter, Strider, LookAtPlayerGoal

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "GantryHologram.java"
Cohesion: 0.20
Nodes (3): GantryHologram, Holo, GantryPreviewPayload

### Community 86 - "SystemRenderer"
Cohesion: 0.21
Nodes (3): SystemRenderer, Body, Mars

### Community 90 - "CelestialBody"
Cohesion: 0.17
Nodes (3): Autopilot, CelestialBody, Space

### Community 91 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.14
Nodes (6): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, SkyRendererMixin, SoundEngineMixin, WorldBorderMixin

### Community 92 - "net.minecraft.world.level.block.Block"
Cohesion: 0.09
Nodes (6): OilSlickBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 94 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.07
Nodes (4): CockpitBlock, Entity, JumpDriveBlockEntity, Entity

### Community 95 - "TankMenu.java"
Cohesion: 0.10
Nodes (5): TankMenu, Open, Slot, NavMenu, ContainerData

### Community 106 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

## Knowledge Gaps
- **75 isolated node(s):** `CAVES`, `HEIGHT`, `NEAR_TUBE`, `REGION`, `VENUS_HEIGHT` (+70 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 414 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **66 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.state.BlockState`, `GantryBlockEntity`, `Override`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `TankSlots.java`, `net.minecraft.network.codec.StreamCodec`, `MothTests.java`, `Override`, `net.minecraft.world.item.ItemStack`, `SpaceRSClient.java`, `GantryRenderer.java`, `net.minecraft.core.Direction`, `Override`, `net.minecraft.world.level.Level`, `org.jspecify.annotations.Nullable`, `net.minecraft.world.level.Level`, `net.minecraft.resources.ResourceKey`, `SpaceRS.java`, `RigBlockEntity`, `Slinger`, `net.minecraft.resources.Identifier`, `net.minecraft.sounds.SoundEvent`, `Override`, `net.minecraft.world.level.block.Block`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `TankMenu.java`, `Air.java`, `CrudeOilBlock.java`, `de.spacers.life.SpaceSuitItem`, `ShipPhysics.java`?**
  _High betweenness centrality (0.118) - this node is a cross-community bridge._
- **What connects `CAVES`, `HEIGHT`, `NEAR_TUBE` to the rest of the system?**
  _75 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.state.BlockState` be split into smaller, more focused modules?**
  _Cohesion score 0.06429070580013976 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `.postProcess`, `IceStation.java`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.09125188536953242 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `Seat`, `net.minecraft.core.Direction`, `.register`, `net.minecraft.world.phys.Vec3`, `net.minecraft.server.level.ServerPlayer`, `Body`, `Shipyard.java`, `ShipRenderer.java`, `net.minecraft.network.codec.StreamCodec`, `org.spongepowered.asm.mixin.injection.Inject`, `BlockItemMixin.java`, `CelestialBody`, `net.minecraft.world.level.Level`, `Pose`, `ClientShips.java`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.06298076923076923 - nodes in this community are weakly interconnected._