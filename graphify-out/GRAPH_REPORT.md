# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 204 files · ~138,013 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3458 nodes · 11290 edges · 124 communities (48 shown, 76 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 371 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `c662f842`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Nav
- GantryBlockEntity
- Override
- DustParticles.java
- Kind
- SpaceRS.java
- LivelyRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.server.level.ServerLevel
- .postProcess
- VenusVolcanoes
- TankSlots.java
- net.minecraft.network.codec.StreamCodec
- MothTests.java
- org.junit.jupiter.api.Test
- Override
- Art
- SpaceSuitItem.java
- Content.java
- Ship
- Kind
- ShipPhysics.java
- net.minecraft.resources.ResourceKey
- net.minecraft.world.level.levelgen.structure.BoundingBox
- net.minecraft.core.Direction
- ShieldFx
- .postProcess
- GeneratorBlockEntity.java
- MarsTerrain
- CleopatraGuardian
- .of
- Art
- Override
- net.minecraft.server.level.ServerPlayer
- Colossus
- FuelTankBlockEntity
- AcidVentBlock.java
- MercuryTerrain
- Lurker
- net.minecraft.world.phys.Vec3
- net.minecraft.world.level.block.Block
- .height
- ShipHud
- Jump.java
- net.minecraft.world.level.Level
- VenusTerrain
- net.minecraft.core.BlockPos
- com.geckolib.animatable.instance.AnimatableInstanceCache
- Shard.java
- SuitSlot
- ShipPhysics
- .SpaceRSClient
- TankScreen.java
- Shipyard.java
- net.minecraft.network.chat.Component
- RigBlockEntity
- .toWorld
- .get
- NavScreen
- LowGravity.java
- MagmaAltarBlock
- net.minecraft.world.entity.EntityType
- .postProcess
- SuitPanel.java
- .tick
- Reentry
- Override
- ShipRenderer.java
- ShipHud.java
- Slinger
- .postProcess
- VenusProbeLayout
- OxygenGeneratorBlockEntity
- GantryRenderer.java
- PhobosTerrain
- Body
- AssistPayload
- TankMenu.java
- SulfurMineLayout
- org.joml.Vector3d
- PolarFilter.java
- Seat
- ClientShips
- SolarPanelBlock
- MarsCaves
- EngineSound
- FreighterWreckLayout
- GeneratorBlock
- IceStationLayout
- DustStormFx
- BatteryBlock
- Air.java
- SurveyScreen.java
- GantryBlock
- CasingBlock
- .block
- IceStationLayoutTest
- EnginePayload.java
- OxygenTankItem
- CrudeOilBlock.java
- Entity
- SulfurMineLayoutTest

## God Nodes (most connected - your core abstractions)
1. `Content` - 182 edges
2. `Ship` - 71 edges
3. `NavScreen` - 64 edges
4. `Kind` - 55 edges
5. `CleopatraGuardian` - 55 edges
6. `GantryBlockEntity` - 52 edges
7. `Art` - 49 edges
8. `Colossus` - 47 edges
9. `Core` - 46 edges
10. `Shipyard` - 45 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `ShipyardData` --references--> `Body`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/ShipPhysics.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (124 total, 76 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 3 - "Override"
Cohesion: 0.04
Nodes (7): Brood, FrostEater, Jelly, Ray, WaterAvoidingRandomFlyingGoal, Runner, VentGoal

### Community 4 - "DustParticles.java"
Cohesion: 0.10
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.08
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.12
Nodes (6): Piece, AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.17
Nodes (4): SurveyPayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (7): Temperature, Thrust, ApproachTest, TemperatureTest, ThrustTest, CratersTest, MagmaChamberTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS, DISH (+10 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.11
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "Ship"
Cohesion: 0.14
Nodes (3): Pose, Ship, Move

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.11
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.14
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "GeneratorBlockEntity.java"
Cohesion: 0.08
Nodes (3): GeneratorBlockEntity, NavMenu, ContainerData

### Community 41 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO, DEBRIS_BARREL (+10 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (5): Hopper, Moth, LightGoal, RestGoal, Roller

### Community 43 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.08
Nodes (3): ChunkMapMixin, ShipSync, ShipyardData

### Community 44 - "Colossus"
Cohesion: 0.07
Nodes (11): Colossus, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE (+3 more)

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "Lurker"
Cohesion: 0.08
Nodes (6): Lurker, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomStrollGoal

### Community 51 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.12
Nodes (4): Leap, Strider, Leaper, LeapTest

### Community 52 - "net.minecraft.world.level.block.Block"
Cohesion: 0.05
Nodes (11): OxygenGeneratorBlock, OilSlickBlock, ElectrolyzerBlock, CockpitBlock, GantryRailBlock, HeatShieldBlock, Emitter, JumpDriveBlock (+3 more)

### Community 54 - "ShipHud"
Cohesion: 0.15
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 56 - "net.minecraft.world.level.Level"
Cohesion: 0.10
Nodes (6): OxygenCandleItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock, FuelTankBlock, CleopatraAltarBlock

### Community 57 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 59 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (6): RigBlock, NavComputerBlock, NavComputerBlockEntity, CoreSummonerBlock, DustWebBlock, SealBlock

### Community 60 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.07
Nodes (6): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, Entity, HeatShieldBlockEntity, JumpDriveBlockEntity

### Community 61 - "Shard.java"
Cohesion: 0.11
Nodes (3): AshClump, Ember, Shard

### Community 63 - "ShipPhysics"
Cohesion: 0.12
Nodes (4): RigidBody, ShipPhysics, Parts, RigidBodyTest

### Community 64 - ".SpaceRSClient"
Cohesion: 0.17
Nodes (4): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 66 - "Shipyard.java"
Cohesion: 0.04
Nodes (18): BlockItemMixin, ChunkGeneratorMixin, ClientChunkCacheMixin, ClientLevelMixin, ContainerOpenersCounterMixin, EntityMixin, EnvironmentAttributeSystemMixin, InventoryMenuMixin (+10 more)

### Community 68 - "RigBlockEntity"
Cohesion: 0.06
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, EngineBlock

### Community 76 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.09
Nodes (4): DungeonMob, MarsMob, PhobosMob, VenusMob

### Community 81 - "Override"
Cohesion: 0.05
Nodes (7): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter

### Community 82 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 89 - "PhobosTerrain"
Cohesion: 0.16
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

### Community 90 - "Body"
Cohesion: 0.14
Nodes (3): Autopilot, Body, Engine

### Community 91 - "AssistPayload"
Cohesion: 0.17
Nodes (4): AssistPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 92 - "TankMenu.java"
Cohesion: 0.20
Nodes (3): TankMenu, Open, Slot

### Community 95 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (7): SystemRenderer, Body, SkyRendererMixin, Approach, CelestialBody, SphereMap, OrbitTest

### Community 98 - "ClientShips"
Cohesion: 0.17
Nodes (4): ClientShips, Entry, MinecraftMixin, SoundEngineMixin

### Community 106 - "DustStormFx"
Cohesion: 0.09
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 530 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **76 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `DustParticles.java`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.server.level.ServerLevel`, `MercuryMob.java`, `TankSlots.java`, `MothTests.java`, `Override`, `ShipPhysics.java`, `net.minecraft.resources.ResourceKey`, `VenusVolcanoes.java`, `GeneratorBlockEntity.java`, `CleopatraGuardian`, `Override`, `GantryBlockEntity.java`, `AcidVentBlock.java`, `Lurker`, `net.minecraft.world.phys.Vec3`, `net.minecraft.world.level.block.Block`, `Jump.java`, `net.minecraft.world.level.Level`, `net.minecraft.core.BlockPos`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Shard.java`, `net.minecraft.network.chat.Component`, `RigBlockEntity`, `SulfurMine.java`, `net.minecraft.world.entity.EntityType`, `Override`, `ShipHud.java`, `Slinger`, `GantryRenderer.java`, `TankMenu.java`, `.register`, `GantryBlock`, `net.neoforged.neoforge.registries.DeferredHolder`, `CrudeOilBlock.java`, `de.spacers.life.SpaceSuitItem`?**
  _High betweenness centrality (0.092) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `SulfurMine.java`, `.inside`, `.postProcess`, `org.junit.jupiter.api.Test`, `SulfurMineLayoutTest`, `SulfurMineLayout`?**
  _High betweenness centrality (0.039) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.04305931948208371 - nodes in this community are weakly interconnected._
- **Why does `CleopatraGuardian` connect `CleopatraGuardian` to `net.minecraft.core.BlockPos`, `net.minecraft.util.RandomSource`, `net.minecraft.world.entity.EntityType`, `MercuryMob.java`, `net.minecraft.world.level.Level`, `Content.java`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Shard.java`?**
  _High betweenness centrality (0.038) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.10106382978723404 - nodes in this community are weakly interconnected._