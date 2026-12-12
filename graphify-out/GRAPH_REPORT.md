# Graph Report - SpaceRS  (2026-12-12)

## Corpus Check
- 224 files · ~149,746 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3682 nodes · 12162 edges · 130 communities (47 shown, 83 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 408 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `300ee806`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- org.spongepowered.asm.mixin.Mixin
- GantryBlockEntity
- Override
- Kind
- net.minecraft.server.level.ServerPlayer
- ElectrolyzerRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- Writer
- identifier
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.level.WorldGenLevel
- MercuryMob.java
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- org.junit.jupiter.api.Test
- .useItemOn
- Override
- Art
- SpaceSuitItem.java
- Content.java
- Body
- Kind
- net.minecraft.world.phys.Vec3
- net.minecraft.resources.ResourceKey
- PhobosTerrain
- CableBlock.java
- ShieldFx
- Kind
- .postProcess
- MarsTerrain
- CleopatraGuardian
- EngineSound
- Art
- Override
- Shipyard.java
- Colossus
- NavScreen
- ServerTests
- .postProcess
- MercuryTerrain
- VenusTerrain
- Slinger
- ElectrolyzerBlockEntity
- net.minecraft.world.entity.player.Inventory
- ShipHud
- .piece
- net.minecraft.core.BlockPos
- MachinePayload
- CelestialBody
- net.minecraft.network.chat.Component
- net.minecraft.world.level.Level
- NoiseBasedChunkGeneratorMixin.java
- net.minecraft.world.phys.AABB
- net.minecraft.world.entity.Entity
- org.spongepowered.asm.mixin.injection.Inject
- GantryScreen
- FuelTankBlockEntity
- .toWorld
- .register
- GantryRenderer.java
- Seat
- LowGravity
- Lurker
- net.minecraft.world.entity.EntitySpawnReason
- EnvironmentAttributeSystemMixin.java
- SuitPanel.java
- GeneratorBlockEntity
- Override
- ShipRenderer.java
- net.minecraft.world.item.Item
- ClientLevelMixin.java
- net.minecraft.core.Direction
- CloudStationLayout
- RefineryBlockEntity
- .postProcess
- SeismicBlockEntity
- EntityMixin.java
- net.minecraft.world.level.material.Fluid
- SulfurMineLayout
- .tick
- Nav
- .bump
- ClientShips
- IrisMixin.java
- OxygenGeneratorBlockEntity
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.level.block.Block
- IceStationLayout
- RigBlockEntity
- .sampleVolume
- .speed
- DustParticles.java
- PumpjackBlockEntity
- ModernGui
- CrudeOilBlock.java
- Reentry
- VenusSkyFx
- SolarPanelBlock
- GantryBlockEntity.java
- net.minecraft.client.renderer.rendertype.RenderType
- CockpitBlock
- .SpaceRSClient
- SulfurMineLayoutTest
- Shard
- BlockItemMixin.java
- Override
- AshClump
- Jump.java
- org.joml.Quaterniondc

## God Nodes (most connected - your core abstractions)
1. `Content` - 195 edges
2. `Ship` - 75 edges
3. `NavScreen` - 64 edges
4. `CleopatraGuardian` - 55 edges
5. `Kind` - 53 edges
6. `GantryBlockEntity` - 52 edges
7. `Shipyard` - 51 edges
8. `Colossus` - 47 edges
9. `Art` - 46 edges
10. `Core` - 44 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `OxygenGeneratorBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlockEntity.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `CleopatraGuardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CleopatraGuardian.java

## Import Cycles
- None detected.

## Communities (130 total, 83 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.14
Nodes (5): MultiPlayerGameModeMixin, ServerGamePacketListenerAccessor, SkyRendererMixin, SteppedInterpolationDataAccessor, WorldBorderMixin

### Community 3 - "Override"
Cohesion: 0.04
Nodes (9): Brood, FrostEater, Jelly, WaterAvoidingRandomStrollGoal, Ray, WaterAvoidingRandomFlyingGoal, Runner, VentGoal (+1 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "ElectrolyzerRenderer.java"
Cohesion: 0.09
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (7): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (6): Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "identifier"
Cohesion: 0.07
Nodes (22): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+14 more)

### Community 19 - "TankSlots.java"
Cohesion: 0.06
Nodes (7): Air, GeoRenderProvider, SuitSlot, Container, TankSlots, GeoArmorRendererMixin, InventoryMenuMixin

### Community 20 - "SpaceRS.java"
Cohesion: 0.06
Nodes (12): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, RidePayload (+4 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (8): Temperature, Thrust, ApproachTest, JumpTest, OrbitTest, TemperatureTest, ThrustTest, MarsCavesTest

### Community 24 - "Override"
Cohesion: 0.07
Nodes (4): Crawler, Drifter, Newt, Worm

### Community 25 - "Art"
Cohesion: 0.07
Nodes (21): Piece, VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE (+13 more)

### Community 28 - "Body"
Cohesion: 0.14
Nodes (3): Approach, Autopilot, Body

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.19
Nodes (4): Pose, Ship, Ride, Move

### Community 31 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.09
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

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
Cohesion: 0.06
Nodes (6): Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 43 - "Shipyard.java"
Cohesion: 0.12
Nodes (5): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerListMixin, ServerPlayerGameModeMixin, Shipyard

### Community 47 - "ServerTests"
Cohesion: 0.16
Nodes (3): MothTests, ServerTests, Test

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 53 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.08
Nodes (7): TankMenu, Open, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 56 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (12): OilSlickBlock, RigBlock, CasingBlock, GantryRailBlock, HeatShieldBlock, Emitter, NavComputerBlock, AcidVentBlock (+4 more)

### Community 57 - "MachinePayload"
Cohesion: 0.14
Nodes (4): MachineScreen, SurveyScreen, MachinePayload, Bar

### Community 58 - "CelestialBody"
Cohesion: 0.18
Nodes (3): SystemRenderer, Body, CelestialBody

### Community 63 - "net.minecraft.world.phys.AABB"
Cohesion: 0.11
Nodes (6): RigidBody, ShipPhysics, Contact, Hull, Parts, RigidBodyTest

### Community 65 - "net.minecraft.world.entity.Entity"
Cohesion: 0.15
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.11
Nodes (6): ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin, PlayerMixin, ServerLevelMixin

### Community 75 - "Lurker"
Cohesion: 0.16
Nodes (3): Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>

### Community 76 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.10
Nodes (4): MarsMob, Weaver, PhobosMob, VenusMob

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientLevelMixin.java"
Cohesion: 0.16
Nodes (3): ClientLevelMixin, ParticleMixin, SoundEngineMixin

### Community 95 - ".tick"
Cohesion: 0.18
Nodes (3): Space, SphereMap, SphereMapTest

### Community 98 - "ClientShips"
Cohesion: 0.20
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 103 - "net.minecraft.world.level.block.Block"
Cohesion: 0.05
Nodes (11): OxygenCandleItem, OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, GantryBlock (+3 more)

### Community 108 - "DustParticles.java"
Cohesion: 0.06
Nodes (15): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+7 more)

### Community 116 - "GantryBlockEntity.java"
Cohesion: 0.05
Nodes (5): BatteryBlockEntity, HeatShieldBlockEntity, JumpDriveBlockEntity, NavComputerBlockEntity, Entity

### Community 120 - ".SpaceRSClient"
Cohesion: 0.23
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 535 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **83 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `org.joml.Vector3d`, `ElectrolyzerRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `identifier`, `net.minecraft.server.level.ServerLevel`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `Override`, `net.minecraft.resources.ResourceKey`, `GeneratorBlockEntity.java`, `CleopatraGuardian`, `Override`, `ShipSync.java`, `ServerTests`, `Slinger`, `net.minecraft.world.entity.player.Inventory`, `net.minecraft.core.BlockPos`, `net.minecraft.network.chat.Component`, `net.minecraft.world.level.Level`, `SpaceRSClient.java`, `GantryRenderer.java`, `SulfurMine.java`, `Lurker`, `net.minecraft.world.entity.EntitySpawnReason`, `Override`, `net.minecraft.world.item.Item`, `net.neoforged.neoforge.registries.DeferredHolder`, `net.minecraft.world.level.material.Fluid`, `VenusVolcanoes.java`, `OxygenGeneratorBlockEntity`, `net.minecraft.world.level.block.Block`, `DustParticles.java`, `CrudeOilBlock.java`, `GantryBlockEntity.java`, `Jump.java`?**
  _High betweenness centrality (0.102) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `.inside`, `net.minecraft.core.Direction`, `SulfurMineLayoutTest`, `VenusVolcanoes.java`, `SulfurMineLayout`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `org.spongepowered.asm.mixin.Mixin` be split into smaller, more focused modules?**
  _Cohesion score 0.13768115942028986 - nodes in this community are weakly interconnected._
- **Why does `CleopatraGuardian` connect `CleopatraGuardian` to `net.minecraft.world.level.block.Block`, `net.minecraft.util.RandomSource`, `MercuryMob.java`, `net.minecraft.core.BlockPos`, `Shard`, `Content.java`, `net.minecraft.world.level.Level`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.09551020408163265 - nodes in this community are weakly interconnected._