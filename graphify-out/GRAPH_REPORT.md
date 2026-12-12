# Graph Report - SpaceRS  (2026-12-12)

## Corpus Check
- 206 files · ~140,048 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3491 nodes · 11449 edges · 133 communities (54 shown, 79 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 385 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `f2678cb6`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- org.spongepowered.asm.mixin.injection.Inject
- GantryBlockEntity
- Override
- DustParticles.java
- Kind
- GantryRenderer.java
- SlingerRenderer.java
- PolarFilter.java
- DungeonMob
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- .postProcess
- VenusVolcanoes
- TankSlots.java
- identifier
- ServerTests.java
- org.junit.jupiter.api.Test
- net.minecraft.world.level.block.state.BlockState
- net.minecraft.world.damagesource.DamageSource
- Art
- SpaceSuitItem.java
- Content.java
- Kind
- com.mojang.serialization.MapCodec
- net.minecraft.world.level.levelgen.structure.BoundingBox
- net.minecraft.core.Direction
- ShieldFx
- Kind
- .postProcess
- net.minecraft.world.item.ItemStack
- MarsTerrain
- CleopatraGuardian
- .of
- Art
- Override
- net.minecraft.server.level.ServerPlayer
- Colossus
- PhobosDensity
- net.minecraft.world.level.block.Block
- MercuryTerrain
- Lurker
- BatteryBlock
- org.jspecify.annotations.Nullable
- NavMenu.java
- ShipHud.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- net.minecraft.world.level.Level
- VenusTerrain
- BlockItemMixin.java
- net.minecraft.core.BlockPos
- FuelTankBlockEntity
- net.minecraft.world.entity.LivingEntity
- SuitSlot
- net.minecraft.server.level.ServerLevel
- ShipPhysics.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.network.chat.Component
- RigBlockEntity
- Ship
- .register
- NavScreen
- LowGravity
- MarsDensity
- net.minecraft.world.entity.EntityType
- net.minecraft.nbt.CompoundTag
- TankScreen.java
- .toSphere
- Reentry.java
- Override
- ShipRenderer.java
- NoiseBasedChunkGeneratorMixin.java
- Slinger
- .postProcess
- CloudStationLayout
- OxygenGeneratorBlockEntity.java
- net.minecraft.world.level.WorldGenLevel
- PhobosTerrain
- EnvironmentAttributeSystemMixin.java
- IrisMixin.java
- net.neoforged.neoforge.network.handling.IPayloadContext
- Runner
- SulfurMineLayout
- org.joml.Vector3d
- net.minecraft.world.phys.Vec3
- Seat
- ClientShips
- net.minecraft.sounds.SoundEvent
- EngineSound
- com.mojang.blaze3d.vertex.VertexConsumer
- GeneratorBlock
- IceStationLayout
- ClientLevelMixin.java
- DustStormFx
- .SpaceRSClient
- SpaceRSClient
- .piece
- SurveyScreen.java
- CrudeOilBlock.java
- RigBlock
- .registerGoals
- Nav
- SystemRenderer
- Shipyard.java
- GantryRenderer
- SulfurMineLayoutTest
- Shipyard
- VenusMob
- .axis
- net.minecraft.world.entity.player.Inventory
- IceStationLayoutTest
- .use
- .place
- .place

## God Nodes (most connected - your core abstractions)
1. `Content` - 181 edges
2. `Ship` - 70 edges
3. `NavScreen` - 64 edges
4. `Kind` - 55 edges
5. `CleopatraGuardian` - 55 edges
6. `GantryBlockEntity` - 52 edges
7. `Art` - 49 edges
8. `Colossus` - 47 edges
9. `Core` - 46 edges
10. `Shipyard` - 46 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `CleopatraGuardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CleopatraGuardian.java
- `Content` --references--> `Core`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java

## Import Cycles
- None detected.

## Communities (133 total, 79 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.13
Nodes (5): ItemMixin, MultiPlayerGameModeMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, WorldBorderMixin

### Community 4 - "DustParticles.java"
Cohesion: 0.10
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "SlingerRenderer.java"
Cohesion: 0.14
Nodes (3): LivelyRenderer, MothRenderer, SlingerRenderer

### Community 12 - "DungeonMob"
Cohesion: 0.07
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.13
Nodes (9): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler, Sampler, VenusDensity, Sampler, VENUS_HEIGHT (+1 more)

### Community 20 - "identifier"
Cohesion: 0.12
Nodes (10): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload (+2 more)

### Community 21 - "ServerTests.java"
Cohesion: 0.08
Nodes (3): MothTests, ServerTests, Test

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (8): Temperature, ApproachTest, JumpTest, TemperatureTest, LavaTubeLayoutTest, MagmaChamberTest, MarsCavesTest, MarsTerrainTest

### Community 23 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.06
Nodes (10): OilSlickBlock, CasingBlock, CockpitBlock, Entity, GantryRailBlock, Emitter, NavComputerBlock, BustBlock (+2 more)

### Community 24 - "net.minecraft.world.damagesource.DamageSource"
Cohesion: 0.05
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.09
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.11
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 27 - "Content.java"
Cohesion: 0.04
Nodes (3): Content, CoreSummonerBlock, HollowSnailFeature

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "com.mojang.serialization.MapCodec"
Cohesion: 0.12
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 34 - "ShieldFx"
Cohesion: 0.20
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 43 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.09
Nodes (3): ChunkMapMixin, ShipSync, ShipyardData

### Community 47 - "PhobosDensity"
Cohesion: 0.13
Nodes (8): CraterDensity, INSTANCE, Sampler, PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION

### Community 48 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (5): GantryBlock, HeatShieldBlock, AcidVentBlock, SealBlock, SeleniteBlock

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "Lurker"
Cohesion: 0.15
Nodes (3): Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>

### Community 52 - "org.jspecify.annotations.Nullable"
Cohesion: 0.07
Nodes (6): OxygenGeneratorBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, JumpDriveBlock, NavComputerBlockEntity

### Community 54 - "ShipHud.java"
Cohesion: 0.11
Nodes (3): ShipHud, Heat, JumpCost

### Community 56 - "net.minecraft.world.level.Level"
Cohesion: 0.14
Nodes (3): PortBlock, FuelTankBlock, CleopatraAltarBlock

### Community 57 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 58 - "BlockItemMixin.java"
Cohesion: 0.14
Nodes (3): BlockItemMixin, PlayerListMixin, Jump

### Community 59 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (4): Multiblock, HeatShieldBlockEntity, DustWebBlock, MagmaAltarBlock

### Community 61 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.09
Nodes (3): AshClump, Ember, Shard

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.11
Nodes (6): RigidBody, ShipPhysics, Body, Engine, Parts, RigidBodyTest

### Community 65 - "ShipPhysics.java"
Cohesion: 0.07
Nodes (3): ElectrolyzerBlockEntity, FluidStacksResourceHandler, EngineBlock

### Community 68 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 69 - "Ship"
Cohesion: 0.10
Nodes (4): Pose, Ship, Move, PoseTest

### Community 75 - "MarsDensity"
Cohesion: 0.20
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 79 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 81 - "Override"
Cohesion: 0.05
Nodes (7): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter

### Community 82 - "ShipRenderer.java"
Cohesion: 0.12
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 88 - "net.minecraft.world.level.WorldGenLevel"
Cohesion: 0.18
Nodes (3): Piece, AcidGeyserFeature, CleopatraFeature

### Community 89 - "PhobosTerrain"
Cohesion: 0.14
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 92 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.13
Nodes (4): TankMenu, Open, Slot, GantryStartPayload

### Community 95 - "org.joml.Vector3d"
Cohesion: 0.12
Nodes (4): Approach, Autopilot, CelestialBody, Space

### Community 98 - "ClientShips"
Cohesion: 0.21
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 106 - "DustStormFx"
Cohesion: 0.10
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 107 - ".SpaceRSClient"
Cohesion: 0.23
Nodes (3): GantryHologram, Holo, VenusSkyFx

### Community 108 - "SpaceRSClient"
Cohesion: 0.20
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 115 - ".registerGoals"
Cohesion: 0.15
Nodes (3): WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomStrollGoal

### Community 119 - "Shipyard.java"
Cohesion: 0.09
Nodes (5): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, SkyRendererMixin, SoundEngineMixin

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 526 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **79 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `DustParticles.java`, `GantryRenderer.java`, `SlingerRenderer.java`, `DungeonMob`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `identifier`, `ServerTests.java`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.damagesource.DamageSource`, `list`, `com.mojang.serialization.MapCodec`, `net.minecraft.world.item.ItemStack`, `CleopatraGuardian`, `Override`, `net.minecraft.world.level.block.Block`, `Lurker`, `org.jspecify.annotations.Nullable`, `NavMenu.java`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.world.level.Level`, `BlockItemMixin.java`, `net.minecraft.core.BlockPos`, `net.minecraft.world.entity.LivingEntity`, `ShipPhysics.java`, `SulfurMine.java`, `net.minecraft.world.entity.EntityType`, `Override`, `Slinger`, `OxygenGeneratorBlockEntity.java`, `net.minecraft.world.level.WorldGenLevel`, `net.neoforged.neoforge.network.handling.IPayloadContext`, `Runner`, `net.minecraft.sounds.SoundEvent`, `CrudeOilBlock.java`, `VenusVolcanoes.java`?**
  _High betweenness centrality (0.112) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `SulfurMine.java`, `.inside`, `VenusVolcanoes.java`, `.postProcess`, `SulfurMineLayoutTest`, `SulfurMineLayout`?**
  _High betweenness centrality (0.045) - this node is a cross-community bridge._
- **Should `org.spongepowered.asm.mixin.injection.Inject` be split into smaller, more focused modules?**
  _Cohesion score 0.12873563218390804 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `SulfurMine.java`, `.postProcess`, `CloudStationLayout`, `VenusVolcanoes.java`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.08906882591093117 - nodes in this community are weakly interconnected._