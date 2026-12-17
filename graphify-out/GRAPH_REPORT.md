# Graph Report - SpaceRS  (2026-12-17)

## Corpus Check
- 231 files · ~162,381 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3845 nodes · 12733 edges · 133 communities (57 shown, 76 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 453 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `1419fb73`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- OxygenTankItem
- GantryBlockEntity
- Override
- Kind
- net.minecraft.world.level.block.entity.BlockEntityType
- GantryRenderer.java
- net.minecraft.util.RandomSource
- Override
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- org.junit.jupiter.api.Test
- .SpaceRSClient
- net.minecraft.sounds.SoundEvent
- Art
- SpaceSuitItem.java
- Content.java
- org.joml.Vector3d
- Kind
- .toWorld
- SulfurMine.java
- PhobosTerrain
- CableBlock.java
- ShieldFx
- org.spongepowered.asm.mixin.Mixin
- .postProcess
- Kind
- MarsTerrain
- CleopatraGuardian
- Lurker
- Art
- Override
- Colossus
- org.jspecify.annotations.Nullable
- SuitSlot
- net.minecraft.server.level.ServerLevel
- MercuryTerrain
- VenusTerrain
- ElectrolyzerScreen.java
- RigidBody
- ElectrolyzerMenu.java
- ShipHud
- ServerTests
- JumpCost
- MachinePayload
- net.minecraft.server.level.ServerPlayer
- Nav
- ClientLevelMixin.java
- net.minecraft.world.phys.Vec3
- net.minecraft.world.phys.AABB
- SpaceRSJei.java
- ServerGamePacketListenerImplMixin.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.client.gui.GuiGraphicsExtractor
- NavScreen
- net.minecraft.core.BlockPos
- .register
- OxygenGeneratorBlockEntity
- ShipyardData
- LowGravity
- Hopper
- RigBlockEntity
- Slinger
- Satellite
- SuitPanel.java
- GeneratorBlockEntity.java
- Override
- ShipRenderer.java
- Roller
- ClientShips
- CelestialBody.java
- CloudStationLayout
- SphereMap
- net.minecraft.world.level.WorldGenLevel
- EngineSound
- ElectrolyzerBlockEntity
- JupiterAir
- FuelTankBlockEntity
- .temperature
- .postProcess
- SurveyScreen.java
- .postProcess
- BatteryBlockEntity
- MagmaAltarBlock
- JumpDriveBlockEntity
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.level.Level
- IceStationLayout
- NoiseBasedChunkGeneratorMixin.java
- Ship
- Leaper
- net.minecraft.client.multiplayer.ClientLevel
- SulfurMineLayout
- net.minecraft.world.level.block.state.BlockState
- org.spongepowered.asm.mixin.injection.Inject
- .bump
- EnvironmentAttributeSystemMixin.java
- .of
- SolarPanelBlock
- LightGoal
- Seat
- Shard
- net.minecraft.world.level.block.Block
- GantryRenderer
- SulfurMineLayoutTest
- CrudeOilBlock.java
- .tick
- NavMenu
- EntityMixin.java
- PlayerListMixin.java
- Shipyard.java
- net.neoforged.neoforge.registries.DeferredHolder
- Open

## God Nodes (most connected - your core abstractions)
1. `Content` - 182 edges
2. `Ship` - 78 edges
3. `NavScreen` - 64 edges
4. `Kind` - 58 edges
5. `GantryBlockEntity` - 57 edges
6. `CleopatraGuardian` - 55 edges
7. `Shipyard` - 51 edges
8. `Art` - 48 edges
9. `Colossus` - 47 edges
10. `Kind` - 45 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/client/SystemRenderer.java → src/main/java/de/spacers/ship/Pose.java
- `Engine` --references--> `EngineBlock`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/EngineBlock.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (133 total, 76 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.04
Nodes (6): Brood, FrostEater, Jelly, Ray, Runner, VentGoal

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "net.minecraft.world.level.block.entity.BlockEntityType"
Cohesion: 0.08
Nodes (3): GeneratorBlock, BatteryBlock, GantryBlock

### Community 10 - "GantryRenderer.java"
Cohesion: 0.10
Nodes (3): LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.14
Nodes (5): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "Override"
Cohesion: 0.06
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (24): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 20 - "SpaceRS.java"
Cohesion: 0.06
Nodes (13): SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload (+5 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (9): Temperature, Thrust, LeapTest, ApproachTest, TemperatureTest, ThrustTest, LavaTubeLayoutTest, MarsCavesTest (+1 more)

### Community 23 - ".SpaceRSClient"
Cohesion: 0.12
Nodes (5): ElectrolyzerRenderer, GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>

### Community 24 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.09
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.08
Nodes (3): SpaceSuitItem, AshClump, BlueprintItem

### Community 28 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (7): SystemRenderer, Body, Approach, CelestialBody, Look, Space, OrbitTest

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "SulfurMine.java"
Cohesion: 0.08
Nodes (6): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, VenusProbe

### Community 32 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 33 - "CableBlock.java"
Cohesion: 0.16
Nodes (3): CableBlock, Face, Net

### Community 34 - "ShieldFx"
Cohesion: 0.17
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.14
Nodes (5): LevelExtractorMixin, ServerGamePacketListenerAccessor, SkyRendererMixin, SoundEngineMixin, SteppedInterpolationDataAccessor

### Community 37 - "Kind"
Cohesion: 0.11
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 40 - "Lurker"
Cohesion: 0.11
Nodes (4): Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 45 - "org.jspecify.annotations.Nullable"
Cohesion: 0.10
Nodes (3): OxygenGeneratorBlock, FuelTankBlock, NavComputerBlockEntity

### Community 47 - "SuitSlot"
Cohesion: 0.12
Nodes (5): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 57 - "MachinePayload"
Cohesion: 0.16
Nodes (3): MachineScreen, ModernGui, MachinePayload

### Community 61 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.09
Nodes (3): MercuryMob, Strider, Jupiter

### Community 63 - "net.minecraft.world.phys.AABB"
Cohesion: 0.11
Nodes (8): GeoBlockRenderer<T, BlockEntityRenderState>, Autopilot, ShipPhysics, Body, Contact, Engine, Hull, Parts

### Community 64 - "SpaceRSJei.java"
Cohesion: 0.13
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.17
Nodes (3): ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.14
Nodes (3): ChunkGeneratorMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin

### Community 69 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (3): Multiblock, HeatShieldBlockEntity, DustWebBlock

### Community 75 - "RigBlockEntity"
Cohesion: 0.04
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, EngineBlock

### Community 76 - "Slinger"
Cohesion: 0.10
Nodes (3): VenusMob, Slinger, WaterAvoidingRandomStrollGoal

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.05
Nodes (7): Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, LurkGoal

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips"
Cohesion: 0.26
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 87 - "SphereMap"
Cohesion: 0.20
Nodes (3): SphereMap, MoonSkyTest, SphereMapTest

### Community 88 - "net.minecraft.world.level.WorldGenLevel"
Cohesion: 0.15
Nodes (4): Piece, Piece, Piece, Piece

### Community 91 - "JupiterAir"
Cohesion: 0.10
Nodes (9): JupiterSkyFx, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER (+1 more)

### Community 101 - "JumpDriveBlockEntity"
Cohesion: 0.13
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 103 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (4): OxygenCandleItem, MultiPlayerGameModeMixin, PortBlock, CleopatraAltarBlock

### Community 106 - "Ship"
Cohesion: 0.10
Nodes (6): JupiterHazards, Pose, Reentry, Ship, Ride, Move

### Community 108 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.05
Nodes (15): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+7 more)

### Community 110 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.07
Nodes (4): RigBlock, CockpitBlock, AcidVentBlock, CoreSummonerBlock

### Community 111 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.10
Nodes (7): AbstractArrowMixin, ChunkMapMixin, IrisMixin, ItemMixin, PlayerMixin, ServerLevelMixin, WorldBorderMixin

### Community 115 - "SolarPanelBlock"
Cohesion: 0.18
Nodes (3): SolarPanelBlock, BlockEntity, Mars

### Community 119 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (11): OilSlickBlock, CasingBlock, ElectrolyzerBlock, GantryRailBlock, HeatShieldBlock, Emitter, JumpDriveBlock, NavComputerBlock (+3 more)

### Community 128 - "EntityMixin.java"
Cohesion: 0.18
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 131 - "Shipyard.java"
Cohesion: 0.08
Nodes (4): BlockItemMixin, ContainerOpenersCounterMixin, ServerPlayerGameModeMixin, Shipyard

### Community 135 - "Open"
Cohesion: 0.27
Nodes (3): TankMenu, Open, Slot

## Knowledge Gaps
- **174 isolated node(s):** `HAZE`, `AMMONIA`, `BROWN`, `WATER`, `FLOOR` (+169 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 552 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **76 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `de.spacers.life.SpaceSuitItem`, `Override`, `GantryBlockEntity.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `net.minecraft.world.level.block.entity.BlockEntityType`, `Open`, `GantryBlockEntity`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `Override`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `VenusVolcanoes.java`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `net.minecraft.sounds.SoundEvent`, `SpaceSuitItem.java`, `SulfurMine.java`, `CleopatraGuardian`, `Lurker`, `Override`, `SpaceRSClient.java`, `org.jspecify.annotations.Nullable`, `ElectrolyzerScreen.java`, `ElectrolyzerMenu.java`, `net.minecraft.world.phys.Vec3`, `Hopper`, `RigBlockEntity`, `Slinger`, `Satellite`, `Override`, `Roller`, `net.minecraft.world.level.Level`, `net.minecraft.client.multiplayer.ClientLevel`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.entity.EntityType`, `CrudeOilBlock.java`?**
  _High betweenness centrality (0.098) - this node is a cross-community bridge._
- **What connects `HAZE`, `AMMONIA`, `BROWN` to the rest of the system?**
  _174 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `net.minecraft.world.level.WorldGenLevel`, `VenusVolcanoes.java`, `IceStationLayout`, `SulfurMine.java`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10196078431372549 - nodes in this community are weakly interconnected._
- **Why does `SulfurMineLayout` connect `SulfurMineLayout` to `SulfurMineLayoutTest`, `GantryBlockEntity.java`, `Kind`, `.plan`, `.mirrored`, `.postProcess`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.04186046511627907 - nodes in this community are weakly interconnected._