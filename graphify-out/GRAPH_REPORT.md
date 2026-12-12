# Graph Report - SpaceRS  (2026-12-12)

## Corpus Check
- 224 files · ~148,753 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3672 nodes · 12131 edges · 121 communities (52 shown, 69 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 407 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `d3693c52`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- org.spongepowered.asm.mixin.Mixin
- GantryBlockEntity
- Override
- Kind
- net.minecraft.world.phys.Vec3
- ElectrolyzerRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- net.minecraft.nbt.CompoundTag
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- org.junit.jupiter.api.Test
- HeatShieldBlock
- net.minecraft.world.damagesource.DamageSource
- Art
- SpaceSuitItem.java
- Content.java
- net.minecraft.server.level.ServerPlayer
- Kind
- RigidBody
- PhobosTerrain
- net.minecraft.world.level.Level
- ShieldFx
- Kind
- Piece
- GeneratorBlockEntity.java
- MarsTerrain
- CleopatraGuardian
- Ray
- Art
- Override
- Shipyard.java
- Colossus
- ShipSync.java
- NavScreen
- ServerTests
- .postProcess
- MercuryTerrain
- VenusTerrain
- Slinger
- ElectrolyzerBlockEntity
- net.minecraft.world.entity.player.Inventory
- ShipHud.java
- .piece
- net.minecraft.world.level.block.Block
- MachinePayload
- VenusMob
- org.jspecify.annotations.Nullable
- net.minecraft.world.entity.LivingEntity
- NoiseBasedChunkGeneratorMixin.java
- net.minecraft.world.phys.AABB
- net.minecraft.world.entity.Entity
- ClientChunkCacheMixin.java
- GantryScreen
- FuelTankBlockEntity
- .toWorld
- .register
- AcidVentBlock.java
- Seat
- LowGravity
- SulfurMine.java
- Lurker
- net.minecraft.world.entity.EntityType
- CelestialBody.java
- TankScreen.java
- GeneratorBlock
- Override
- ShipRenderer.java
- Piece
- PlayerListMixin.java
- .postProcess
- CloudStationLayout
- com.geckolib.animatable.instance.AnimatableInstanceCache
- OxygenTankItem.java
- IceStationLayoutTest
- org.spongepowered.asm.mixin.injection.Inject
- CableBlock.java
- .toSphere
- FrostEater
- ClientShips.java
- OxygenGeneratorBlockEntity
- EngineSound
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.item.ItemStack
- IceStationLayout
- net.minecraft.network.chat.Component
- DustParticles.java
- SulfurMineLayout
- Nav
- ModernGui
- CrudeOilBlock.java
- GantryRenderer.java
- RigBlockEntity.java
- .SpaceRS
- net.minecraft.core.BlockPos
- .SpaceRSClient
- SulfurMineLayoutTest
- VenusVolcanoes.java
- org.joml.Vector3d
- ShipPhysics.java
- BatteryBlockEntity
- net.minecraft.server.level.ServerLevel

## God Nodes (most connected - your core abstractions)
1. `Content` - 187 edges
2. `Ship` - 75 edges
3. `NavScreen` - 64 edges
4. `Kind` - 55 edges
5. `CleopatraGuardian` - 55 edges
6. `GantryBlockEntity` - 52 edges
7. `Shipyard` - 51 edges
8. `Art` - 49 edges
9. `Colossus` - 47 edges
10. `Core` - 44 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Entry` --references--> `Mesh`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/client/ShipRenderer.java
- `Entry` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/ship/Ship.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `ShipsPayload` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipsPayload.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (121 total, 69 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.09
Nodes (8): ContainerOpenersCounterMixin, GeoArmorRendererMixin, InventoryMenuMixin, LevelExtractorMixin, ServerGamePacketListenerAccessor, SkyRendererMixin, SoundEngineMixin, SteppedInterpolationDataAccessor

### Community 3 - "Override"
Cohesion: 0.07
Nodes (6): Jelly, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, Runner, VentGoal, WaterAvoidingRandomStrollGoal

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.18
Nodes (4): Pose, Ship, Ride, Move

### Community 10 - "ElectrolyzerRenderer.java"
Cohesion: 0.09
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.08
Nodes (8): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter, Piece

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (6): Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal

### Community 13 - "LavaTubeLayout"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 19 - "TankSlots.java"
Cohesion: 0.09
Nodes (3): SuitSlot, Container, TankSlots

### Community 20 - "SpaceRS.java"
Cohesion: 0.06
Nodes (13): SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload (+5 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (11): Temperature, Impulse, Thrust, ApproachTest, ImpulseTest, JumpTest, TemperatureTest, ThrustTest (+3 more)

### Community 24 - "net.minecraft.world.damagesource.DamageSource"
Cohesion: 0.05
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.09
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.09
Nodes (4): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, BlueprintItem

### Community 28 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.13
Nodes (3): ShipSync, ShipyardData, Space

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 32 - "PhobosTerrain"
Cohesion: 0.14
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 47 - "ServerTests"
Cohesion: 0.16
Nodes (3): MothTests, ServerTests, Test

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "ElectrolyzerBlockEntity"
Cohesion: 0.06
Nodes (4): PumpjackBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, ElectrolyzerBlockEntity

### Community 53 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.09
Nodes (6): TankMenu, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 56 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (9): OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock (+1 more)

### Community 57 - "MachinePayload"
Cohesion: 0.18
Nodes (3): MachineScreen, SurveyScreen, MachinePayload

### Community 60 - "org.jspecify.annotations.Nullable"
Cohesion: 0.07
Nodes (8): OxygenGeneratorBlock, BatteryBlock, SolarPanelBlock, BlockEntity, FuelTankBlock, GantryBlock, JumpDriveBlock, NavComputerBlockEntity

### Community 61 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.10
Nodes (3): AshClump, Ember, Shard

### Community 63 - "net.minecraft.world.phys.AABB"
Cohesion: 0.14
Nodes (4): ShipPhysics, Contact, Hull, Parts

### Community 65 - "net.minecraft.world.entity.Entity"
Cohesion: 0.14
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "ClientChunkCacheMixin.java"
Cohesion: 0.14
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin

### Community 74 - "SulfurMine.java"
Cohesion: 0.08
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 75 - "Lurker"
Cohesion: 0.13
Nodes (3): Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 87 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.12
Nodes (4): DungeonMob, Entity, JumpDriveBlockEntity, Entity

### Community 91 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.10
Nodes (6): EntityMixin, IrisMixin, ItemMixin, PlayerMixin, ServerLevelMixin, WorldBorderMixin

### Community 95 - ".toSphere"
Cohesion: 0.18
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 98 - "ClientShips.java"
Cohesion: 0.13
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 103 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.09
Nodes (5): OxygenCandleItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock, CleopatraAltarBlock

### Community 108 - "DustParticles.java"
Cohesion: 0.05
Nodes (14): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+6 more)

### Community 114 - "GantryRenderer.java"
Cohesion: 0.11
Nodes (3): ElectrolyzerRenderer, GantryRenderer, Frame

### Community 116 - "RigBlockEntity.java"
Cohesion: 0.06
Nodes (5): RefineryBlockEntity, RigBlockEntity, ElectrolyzerBlock, EngineBlock, HeatShieldBlockEntity

### Community 119 - "net.minecraft.core.BlockPos"
Cohesion: 0.09
Nodes (3): RigBlock, CoreSummonerBlock, MagmaAltarBlock

### Community 120 - ".SpaceRSClient"
Cohesion: 0.12
Nodes (6): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 126 - "org.joml.Vector3d"
Cohesion: 0.12
Nodes (7): SystemRenderer, Body, Approach, Autopilot, CelestialBody, Body, Engine

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 533 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **69 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `list`, `ElectrolyzerRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `net.minecraft.world.damagesource.DamageSource`, `SpaceSuitItem.java`, `GeneratorBlockEntity.java`, `CleopatraGuardian`, `Ray`, `Override`, `ShipSync.java`, `ServerTests`, `Slinger`, `net.minecraft.world.entity.player.Inventory`, `net.minecraft.world.level.block.Block`, `Mars.java`, `VenusMob`, `org.jspecify.annotations.Nullable`, `net.minecraft.world.entity.LivingEntity`, `SpaceRSClient.java`, `AcidVentBlock.java`, `SulfurMine.java`, `Lurker`, `net.minecraft.world.entity.EntityType`, `Override`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `OxygenTankItem.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `FrostEater`, `net.minecraft.world.item.ItemStack`, `net.minecraft.network.chat.Component`, `DustParticles.java`, `CrudeOilBlock.java`, `GantryRenderer.java`, `RigBlockEntity.java`, `net.minecraft.core.BlockPos`, `VenusVolcanoes.java`?**
  _High betweenness centrality (0.103) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `IceStationLayout`, `SulfurMine.java`, `.postProcess`, `IceStationLayoutTest`, `VenusVolcanoes.java`?**
  _High betweenness centrality (0.051) - this node is a cross-community bridge._
- **Should `org.spongepowered.asm.mixin.Mixin` be split into smaller, more focused modules?**
  _Cohesion score 0.08558558558558559 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `SulfurMine.java`, `SulfurMineLayout`, `.postProcess`, `SulfurMineLayoutTest`, `VenusVolcanoes.java`?**
  _High betweenness centrality (0.037) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.1111111111111111 - nodes in this community are weakly interconnected._