# Graph Report - SpaceRS  (2026-12-12)

## Corpus Check
- 217 files · ~146,594 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3616 nodes · 11934 edges · 143 communities (48 shown, 95 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 401 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `ee5a06b0`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- org.spongepowered.asm.mixin.Mixin
- GantryBlockEntity
- Override
- TankScreen.java
- Kind
- .newBlockEntity
- LivelyRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- net.minecraft.world.level.levelgen.structure.BoundingBox
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- org.junit.jupiter.api.Test
- HeatShieldBlock
- Override
- Art
- SpaceSuitItem.java
- Content.java
- net.minecraft.server.level.ServerPlayer
- Kind
- ShieldFx.java
- net.minecraft.resources.ResourceKey
- net.minecraft.core.BlockPos
- .SpaceRSClient
- Kind
- .postProcess
- GeneratorBlockEntity
- MarsTerrain
- CleopatraGuardian
- .of
- Art
- Override
- Colossus
- RigidBody
- NavScreen
- ServerTests
- .postProcess
- MercuryTerrain
- TankScreen
- Slinger
- RigBlockEntity
- net.minecraft.world.entity.player.Inventory
- ShipHud.java
- net.minecraft.world.item.Item
- net.minecraft.world.level.block.Block
- VenusTerrain
- GeneratorBlock
- BatteryBlock
- AshClump.java
- net.minecraft.server.level.ServerLevel
- ServerGamePacketListenerImplMixin.java
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.network.chat.Component
- EnginePayload
- Ship
- .register
- DustStormFx
- LowGravity.java
- Lurker
- net.minecraft.world.entity.EntityType
- .postProcess
- SuitPanel.java
- .tick
- .piece
- Override
- ShipRenderer.java
- .registerGoals
- Ray
- net.minecraft.core.Direction
- CloudStationLayout
- GantryBlockEntity.java
- net.minecraft.world.level.WorldGenLevel
- PhobosTerrain
- net.minecraft.core.particles.SimpleParticleType
- IrisMixin.java
- CableBlock.java
- org.jspecify.annotations.Nullable
- .toSphere
- FrostEater
- DustParticles.java
- ClientShips.java
- Runner
- OxygenGeneratorBlockEntity
- EngineSound
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.level.Level
- IceStationLayout
- net.minecraft.client.multiplayer.ClientLevel
- NavScreen.java
- ServerPlayerGameModeMixin.java
- .x
- SulfurMineLayout
- net.neoforged.neoforge.network.handling.IPayloadContext
- net.minecraft.world.level.block.LiquidBlock
- GantryRenderer
- Swirl
- Nav
- AssistPayload
- AcidVentBlock.java
- GantryRenderer.java
- SulfurMineLayoutTest
- Shipyard.java
- .SpaceRS
- .axis
- org.joml.Vector3d
- FuelTankBlockEntity
- ShipSync.java
- .jump
- Reentry
- ModernGui
- GantryBlock
- Brood
- IceStationLayoutTest
- RidePayload
- SurveyPayload
- GantryPreviewPayload
- HeatShieldPayload
- ShipsPayload

## God Nodes (most connected - your core abstractions)
1. `Content` - 187 edges
2. `Ship` - 71 edges
3. `NavScreen` - 64 edges
4. `Kind` - 55 edges
5. `CleopatraGuardian` - 55 edges
6. `GantryBlockEntity` - 52 edges
7. `Art` - 49 edges
8. `Colossus` - 47 edges
9. `Core` - 44 edges
10. `Kind` - 43 edges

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

## Communities (143 total, 95 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.11
Nodes (7): EnvironmentAttributeSystemMixin, GeoArmorRendererMixin, InventoryMenuMixin, LevelExtractorMixin, MultiPlayerGameModeMixin, SkyRendererMixin, WorldBorderMixin

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.10
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (7): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (8): Temperature, ApproachTest, JumpTest, TemperatureTest, LavaTubeLayoutTest, MarsCavesTest, MarsTerrainTest, VenusTerrainTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.07
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.11
Nodes (4): Seat, ShipSync, ShipyardData, Control

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 32 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.11
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 33 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (5): RigBlock, Multiblock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock

### Community 34 - ".SpaceRSClient"
Cohesion: 0.15
Nodes (5): ShieldFx, Draw, Shade, Surface, VenusSkyFx

### Community 35 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (9): Leap, PhobosMob, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller (+1 more)

### Community 47 - "ServerTests"
Cohesion: 0.16
Nodes (3): MothTests, ServerTests, Test

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 52 - "RigBlockEntity"
Cohesion: 0.05
Nodes (7): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, ElectrolyzerBlockEntity, EngineBlock

### Community 53 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.09
Nodes (6): TankMenu, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 56 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (8): OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, Emitter, BustBlock, CoreTrophyBlock, SeleniteBlock

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.10
Nodes (5): Autopilot, ShipPhysics, Body, Engine, Parts

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.11
Nodes (5): ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, NoiseBasedChunkGeneratorMixin, PlayerChunkSenderMixin

### Community 69 - "Ship"
Cohesion: 0.12
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 71 - "DustStormFx"
Cohesion: 0.13
Nodes (4): DustStormFx, Devil, Howl, Mars

### Community 78 - "SuitPanel.java"
Cohesion: 0.13
Nodes (3): SuitPanel, AvatarRenderStateModifier, Tab

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - ".registerGoals"
Cohesion: 0.15
Nodes (5): LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomStrollGoal

### Community 87 - "GantryBlockEntity.java"
Cohesion: 0.08
Nodes (4): Entity, HeatShieldBlockEntity, JumpDriveBlockEntity, Entity

### Community 89 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 90 - "net.minecraft.core.particles.SimpleParticleType"
Cohesion: 0.15
Nodes (6): Cloud, LavaParticles, Blob, Fountain, Plume, Puff

### Community 93 - "org.jspecify.annotations.Nullable"
Cohesion: 0.08
Nodes (6): OxygenGeneratorBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, NavComputerBlock, NavComputerBlockEntity

### Community 95 - ".toSphere"
Cohesion: 0.18
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 98 - "ClientShips.java"
Cohesion: 0.12
Nodes (5): ClientShips, Entry, ItemMixin, MinecraftMixin, SoundEngineMixin

### Community 103 - "net.minecraft.world.level.Level"
Cohesion: 0.11
Nodes (4): OxygenCandleItem, PortBlock, FuelTankBlock, CleopatraAltarBlock

### Community 105 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.20
Nodes (3): ClientLevelMixin, ParticleMixin, ServerLevelMixin

### Community 111 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.14
Nodes (4): MachineScreen, SurveyScreen, MachinePayload, Bar

### Community 118 - "AssistPayload"
Cohesion: 0.19
Nodes (3): AssistPayload, SteerPayload, TransitionPayload

### Community 120 - "GantryRenderer.java"
Cohesion: 0.11
Nodes (4): ElectrolyzerRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 122 - "Shipyard.java"
Cohesion: 0.07
Nodes (6): BlockItemMixin, ContainerOpenersCounterMixin, PlayerListMixin, PlayerMixin, Jump, Shipyard

### Community 126 - "org.joml.Vector3d"
Cohesion: 0.11
Nodes (5): SystemRenderer, Body, Approach, CelestialBody, Space

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 529 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **95 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `ShipSync.java`, `GeneratorBlockEntity.java`, `Override`, `GantryBlockEntity`, `GantryBlock`, `Brood`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `net.minecraft.world.phys.Vec3`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `Override`, `ShieldFx.java`, `net.minecraft.resources.ResourceKey`, `net.minecraft.core.BlockPos`, `CleopatraGuardian`, `Override`, `ServerTests`, `Slinger`, `RigBlockEntity`, `net.minecraft.world.entity.player.Inventory`, `net.minecraft.world.item.Item`, `net.minecraft.world.level.block.Block`, `Mars.java`, `AshClump.java`, `SpaceRSClient.java`, `SulfurMine.java`, `Lurker`, `net.minecraft.world.entity.EntityType`, `Override`, `Ray`, `GantryBlockEntity.java`, `net.minecraft.core.particles.SimpleParticleType`, `org.jspecify.annotations.Nullable`, `FrostEater`, `Runner`, `net.minecraft.world.level.Level`, `NavScreen.java`, `net.minecraft.world.level.block.LiquidBlock`, `net.neoforged.neoforge.registries.DeferredHolder`, `AcidVentBlock.java`, `GantryRenderer.java`, `Shipyard.java`?**
  _High betweenness centrality (0.112) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `net.minecraft.world.phys.Vec3`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._
- **Should `org.spongepowered.asm.mixin.Mixin` be split into smaller, more focused modules?**
  _Cohesion score 0.11182795698924732 - nodes in this community are weakly interconnected._
- **Why does `Colossus` connect `Colossus` to `net.minecraft.world.phys.Vec3`, `net.minecraft.core.BlockPos`, `net.minecraft.world.level.Level`, `GantryBlockEntity.java`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10106382978723404 - nodes in this community are weakly interconnected._