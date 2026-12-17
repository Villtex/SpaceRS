# Graph Report - SpaceRS  (2026-12-17)

## Corpus Check
- 231 files · ~163,869 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3853 nodes · 12764 edges · 146 communities (46 shown, 100 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 453 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `73404457`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- ShipSync.java
- GantryBlockEntity
- Override
- GantryBlockEntity.java
- Kind
- GeneratorBlock
- GantryRenderer.java
- JupiterSkyFx
- Override
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- VenusVolcanoes.java
- VenusVolcanoes
- TankSlots.java
- net.minecraft.network.codec.StreamCodec
- SystemRenderer.java
- Temperature
- .SpaceRSClient
- net.minecraft.sounds.SoundEvent
- Art
- BlueprintItem
- Content.java
- CelestialBody
- Kind
- net.minecraft.world.phys.Vec3
- net.minecraft.util.RandomSource
- PhobosTerrain
- CableBlock.java
- ShieldFx
- ServerGamePacketListenerAccessor.java
- .postProcess
- Kind
- MarsTerrain
- CleopatraGuardian
- net.minecraft.client.particle.SpriteSet
- Art
- Override
- Colossus
- net.minecraft.resources.Identifier
- SpaceSuitItem
- Snail
- MercuryTerrain
- VenusTerrain
- ElectrolyzerScreen.java
- org.joml.Vector3d
- ElectrolyzerMenu.java
- ShipHud
- ServerTests.java
- ApproachTest
- MachinePayload
- net.minecraft.server.level.ServerPlayer
- Nav
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.world.entity.LivingEntity
- .mix
- net.minecraft.world.phys.AABB
- SpaceRSJei.java
- ServerGamePacketListenerImplMixin.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.client.gui.GuiGraphicsExtractor
- NavScreen
- Shipyard
- .register
- OxygenGeneratorBlockEntity
- ShipyardData
- LowGravity
- TankScreen
- RigBlockEntity
- Slinger
- Override
- SuitPanel.java
- net.minecraft.world.item.ItemStack
- Eater
- ShipRenderer.java
- JupiterSkyFx.java
- ClientShips
- net.minecraft.core.particles.SimpleParticleType
- CloudStationLayout
- SphereMap
- .postProcess
- EngineSound
- .amount
- JupiterAir
- FuelTankBlockEntity
- .temperature
- .plan
- .postProcess
- ElectrolyzerBlockEntity
- SurveyScreen.java
- Burrower
- MagmaAltarBlock
- JumpDriveBlockEntity
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.level.Level
- IceStationLayout
- NoiseBasedChunkGeneratorMixin.java
- .tick
- Strider
- DustStormFx
- net.minecraft.core.BlockPos
- IrisMixin.java
- .bump
- FeedGoal
- .of
- .storm
- VenusTerrainTest
- Seat
- io.netty.buffer.ByteBuf
- net.minecraft.world.level.block.Block
- GantryRenderer
- SulfurMineLayoutTest
- net.minecraft.world.entity.EntityType
- NavMenu
- ModernGui
- EntityMixin.java
- PlayerListMixin.java
- .height
- Shipyard.java
- RefineryBlockEntity.java
- net.minecraft.world.level.material.Fluid
- SeismicBlockEntity
- net.neoforged.neoforge.network.handling.IPayloadContext
- .axis
- .height
- EnginePayload.java
- AssistPayload
- RidePayload.java
- ShipsPayload.java
- .orbit
- SurveyPayload
- LavaTubeLayoutTest

## God Nodes (most connected - your core abstractions)
1. `Content` - 181 edges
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
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `SulfurMine` --references--> `Kind`  [EXTRACTED]
  src/main/java/de/spacers/world/SulfurMine.java → src/main/java/de/spacers/world/SulfurMineLayout.java
- `PumpjackBlockEntity` --inherits--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/PumpjackBlockEntity.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (146 total, 100 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (12): VenusMob, Brood, FrostEater, Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal (+4 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "GantryRenderer.java"
Cohesion: 0.09
Nodes (3): LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 12 - "Override"
Cohesion: 0.06
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.08
Nodes (12): Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER (+4 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (24): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.19
Nodes (3): GantryPreviewPayload, HeatShieldPayload, PilotPayload

### Community 23 - ".SpaceRSClient"
Cohesion: 0.15
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 24 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.09
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 27 - "Content.java"
Cohesion: 0.03
Nodes (3): Content, CrudeOilBlock, CleopatraAltarBlock

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.10
Nodes (6): Frame, Pose, Ship, Ride, Move, PoseTest

### Community 31 - "net.minecraft.util.RandomSource"
Cohesion: 0.03
Nodes (17): OilField, AcidGeyserFeature, CleopatraFeature, CloudStation, FreighterWreck, Piece, HollowSnailFeature, IceStation (+9 more)

### Community 32 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 33 - "CableBlock.java"
Cohesion: 0.16
Nodes (3): CableBlock, Face, Net

### Community 34 - "ShieldFx"
Cohesion: 0.21
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "Kind"
Cohesion: 0.11
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 40 - "net.minecraft.client.particle.SpriteSet"
Cohesion: 0.16
Nodes (4): Blob, Fountain, Plume, Puff

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 47 - "SpaceSuitItem"
Cohesion: 0.16
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 55 - "ServerTests.java"
Cohesion: 0.08
Nodes (3): MothTests, ServerTests, Test

### Community 56 - "ApproachTest"
Cohesion: 0.12
Nodes (4): Approach, JumpCost, ApproachTest, JumpTest

### Community 57 - "MachinePayload"
Cohesion: 0.21
Nodes (3): MachineScreen, MachinePayload, Bar

### Community 58 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.12
Nodes (3): GasScoop, ShipSync, Space

### Community 60 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.11
Nodes (5): ClientLevelMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, ParticleMixin, ServerLevelMixin

### Community 61 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.07
Nodes (5): AshClump, Ember, Shard, SpaceRS, Jupiter

### Community 63 - "net.minecraft.world.phys.AABB"
Cohesion: 0.08
Nodes (9): Autopilot, RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts (+1 more)

### Community 64 - "SpaceRSJei.java"
Cohesion: 0.13
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.13
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.13
Nodes (4): ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin, PlayerMixin

### Community 78 - "SuitPanel.java"
Cohesion: 0.10
Nodes (4): SuitPanel, AvatarRenderStateModifier, SuitSlot, GeoArmorRendererMixin

### Community 80 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.10
Nodes (3): OxygenTankItem, Slot, GeneratorBlockEntity

### Community 82 - "ShipRenderer.java"
Cohesion: 0.12
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips"
Cohesion: 0.15
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 85 - "net.minecraft.core.particles.SimpleParticleType"
Cohesion: 0.21
Nodes (3): Cloud, Grain, Swirl

### Community 87 - "SphereMap"
Cohesion: 0.20
Nodes (3): SphereMap, MoonSkyTest, SphereMapTest

### Community 91 - "JupiterAir"
Cohesion: 0.12
Nodes (8): JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER, JupiterAirTest

### Community 103 - "net.minecraft.world.level.Level"
Cohesion: 0.13
Nodes (3): OxygenCandleItem, ServerPlayerGameModeMixin, PortBlock

### Community 108 - "DustStormFx"
Cohesion: 0.15
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 110 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (9): RigBlock, BatteryBlockEntity, Multiblock, BlockEntity, HeatShieldBlockEntity, AcidVentBlock, CoreSummonerBlock, DustWebBlock (+1 more)

### Community 119 - "net.minecraft.world.level.block.Block"
Cohesion: 0.03
Nodes (19): OxygenGeneratorBlock, OilSlickBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock, CockpitBlock, Entity (+11 more)

### Community 128 - "EntityMixin.java"
Cohesion: 0.16
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 131 - "Shipyard.java"
Cohesion: 0.12
Nodes (6): ContainerOpenersCounterMixin, InventoryMenuMixin, ItemMixin, SkyRendererMixin, SoundEngineMixin, WorldBorderMixin

## Knowledge Gaps
- **174 isolated node(s):** `HAZE`, `AMMONIA`, `BROWN`, `WATER`, `FLOOR` (+169 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 552 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **100 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `GantryBlockEntity.java`, `net.minecraft.world.level.material.Fluid`, `net.neoforged.neoforge.network.handling.IPayloadContext`, `GantryRenderer.java`, `Override`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.util.RandomSource`, `CleopatraGuardian`, `Override`, `Snail`, `ServerTests.java`, `net.minecraft.world.entity.LivingEntity`, `Slinger`, `Override`, `Eater`, `net.minecraft.core.particles.SimpleParticleType`, `Burrower`, `net.minecraft.world.level.Level`, `Strider`, `net.minecraft.core.BlockPos`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.entity.EntityType`?**
  _High betweenness centrality (0.136) - this node is a cross-community bridge._
- **What connects `HAZE`, `AMMONIA`, `BROWN` to the rest of the system?**
  _174 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `net.minecraft.world.phys.Vec3` to `EntityMixin.java`, `ShipSync.java`, `ServerGamePacketListenerImplMixin.java`, `Shipyard.java`, `GantryBlockEntity`, `Shipyard`, `.register`, `ShipyardData`, `.tick`, `net.minecraft.core.BlockPos`, `ShipsPayload.java`, `Seat`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.world.phys.AABB`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `ShipSync.java` be split into smaller, more focused modules?**
  _Cohesion score 0.11578947368421053 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `SulfurMineLayout`, `VenusVolcanoes.java`, `SulfurMineLayoutTest`, `.findGenerationPoint`, `net.minecraft.util.RandomSource`, `.plan`, `.postProcess`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.09643605870020965 - nodes in this community are weakly interconnected._