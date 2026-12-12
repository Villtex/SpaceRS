# Graph Report - SpaceRS  (2026-12-12)

## Corpus Check
- 213 files · ~145,050 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3581 nodes · 11777 edges · 124 communities (45 shown, 79 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 395 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `c3c4fdbb`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- net.minecraft.world.phys.Vec3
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
- .postProcess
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
- net.minecraft.nbt.CompoundTag
- net.minecraft.core.Direction
- ShieldFx
- Kind
- .postProcess
- GeneratorBlockEntity
- MarsTerrain
- CleopatraGuardian
- .of
- Art
- Override
- Ship
- Colossus
- RigidBody
- NavScreen
- ServerTests
- net.minecraft.world.level.levelgen.structure.BoundingBox
- MercuryTerrain
- TankScreen
- Slinger
- net.minecraft.world.level.storage.ValueInput
- ElectrolyzerMenu
- ShipHud.java
- net.minecraft.world.item.Item
- net.minecraft.world.level.block.Block
- VenusTerrain
- Mars.java
- net.minecraft.world.level.block.state.BlockState
- BatteryBlock
- net.minecraft.world.item.Item
- net.minecraft.world.entity.EquipmentSlot
- net.minecraft.server.level.ServerLevel
- Entity
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.client.gui.GuiGraphicsExtractor
- EnginePayload.java
- Pose
- .get
- GantryStartPayload
- LowGravity
- SulfurMine.java
- Open
- net.minecraft.world.entity.EntityType
- .postProcess
- SuitPanel.java
- .tick
- .onBreathe
- Override
- ShipRenderer.java
- net.minecraft.core.Direction
- CloudStationLayout
- net.minecraft.world.level.block.entity.BlockEntity
- net.minecraft.world.level.WorldGenLevel
- PhobosTerrain
- DustParticles.java
- IrisMixin.java
- SolarPanelBlock
- SulfurMineLayout
- org.joml.Vector3d
- .height
- Seat
- ClientShips.java
- PlayerListMixin.java
- EngineSound
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.level.Level
- IceStationLayout
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.network.chat.Component
- .SpaceRSClient
- .getBlockLightLevel
- net.neoforged.neoforge.network.handling.IPayloadContext
- CrudeOilBlock.java
- net.minecraft.world.level.material.Fluid
- Nav
- SkyRendererMixin.java
- GantryRenderer.java
- SulfurMineLayoutTest
- Shipyard.java
- SpaceRS.java
- .axis
- org.joml.Vector3d

## God Nodes (most connected - your core abstractions)
1. `Content` - 187 edges
2. `Ship` - 70 edges
3. `NavScreen` - 64 edges
4. `Kind` - 55 edges
5. `CleopatraGuardian` - 55 edges
6. `GantryBlockEntity` - 52 edges
7. `Art` - 49 edges
8. `Colossus` - 47 edges
9. `Shipyard` - 46 edges
10. `Core` - 44 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `CleopatraGuardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CleopatraGuardian.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java

## Import Cycles
- None detected.

## Communities (124 total, 79 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (12): Brood, FrostEater, Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray (+4 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.09
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (7): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 20 - "SpaceRS.java"
Cohesion: 0.10
Nodes (8): SurveyPayload, AssistPayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (11): Temperature, SphereMap, ApproachTest, JumpTest, OrbitTest, SphereMapTest, TemperatureTest, IceStationLayoutTest (+3 more)

### Community 24 - "net.minecraft.world.damagesource.DamageSource"
Cohesion: 0.05
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.09
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.08
Nodes (4): CableBlock, Net, Multiblock, DustWebBlock

### Community 34 - "ShieldFx"
Cohesion: 0.20
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Kind"
Cohesion: 0.12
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

### Community 43 - "Ship"
Cohesion: 0.10
Nodes (3): Reentry, Ship, Move

### Community 47 - "ServerTests"
Cohesion: 0.17
Nodes (3): MothTests, ServerTests, Test

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 52 - "net.minecraft.world.level.storage.ValueInput"
Cohesion: 0.05
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, ElectrolyzerBlockEntity

### Community 53 - "ElectrolyzerMenu"
Cohesion: 0.09
Nodes (6): TankMenu, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 56 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (9): OxygenGeneratorBlock, OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, NavComputerBlock, BustBlock, CoreTrophyBlock (+1 more)

### Community 57 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 59 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.07
Nodes (5): GeneratorBlock, RigBlock, GantryBlock, AcidVentBlock, CoreSummonerBlock

### Community 61 - "net.minecraft.world.item.Item"
Cohesion: 0.08
Nodes (3): AshClump, Ember, Shard

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.13
Nodes (4): Autopilot, ShipPhysics, Body, Parts

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.09
Nodes (6): ChunkMapMixin, ClientChunkCacheMixin, NoiseBasedChunkGeneratorMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, WorldBorderMixin

### Community 74 - "SulfurMine.java"
Cohesion: 0.14
Nodes (4): CloudStation, FreighterWreck, LavaTube, VenusProbe

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 87 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.04
Nodes (9): OxygenGeneratorBlockEntity, BatteryBlockEntity, ElectrolyzerBlock, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, JumpDriveBlockEntity, NavComputerBlockEntity (+1 more)

### Community 89 - "PhobosTerrain"
Cohesion: 0.14
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 90 - "DustParticles.java"
Cohesion: 0.05
Nodes (15): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+7 more)

### Community 98 - "ClientShips.java"
Cohesion: 0.15
Nodes (4): ClientShips, Entry, ItemMixin, MinecraftMixin

### Community 103 - "net.minecraft.world.level.Level"
Cohesion: 0.08
Nodes (7): OxygenCandleItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock, FuelTankBlock, CleopatraAltarBlock, MagmaAltarBlock

### Community 105 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.13
Nodes (3): ClientLevelMixin, InventoryMenuMixin, ParticleMixin

### Community 107 - ".SpaceRSClient"
Cohesion: 0.22
Nodes (3): GantryHologram, Holo, VenusSkyFx

### Community 111 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.16
Nodes (4): MachineScreen, SurveyScreen, MachinePayload, Bar

### Community 120 - "GantryRenderer.java"
Cohesion: 0.11
Nodes (4): ElectrolyzerRenderer, GantryRenderer, Frame, SpaceRSClient

### Community 122 - "Shipyard.java"
Cohesion: 0.10
Nodes (7): BlockItemMixin, ChunkGeneratorMixin, ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, SoundEngineMixin, Shipyard

### Community 126 - "org.joml.Vector3d"
Cohesion: 0.14
Nodes (5): Approach, CelestialBody, JumpCost, Engine, Space

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 525 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **79 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `HeatShieldBlock`, `net.minecraft.world.damagesource.DamageSource`, `list`, `GeneratorBlockEntity`, `CleopatraGuardian`, `Override`, `Slinger`, `net.minecraft.world.level.storage.ValueInput`, `ElectrolyzerMenu`, `net.minecraft.world.item.Item`, `net.minecraft.world.level.block.Block`, `Mars.java`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.item.Item`, `SpaceRSClient.java`, `SulfurMine.java`, `net.minecraft.world.entity.EntityType`, `Override`, `net.minecraft.world.level.block.entity.BlockEntity`, `DustParticles.java`, `net.minecraft.world.level.Level`, `net.minecraft.network.chat.Component`, `CrudeOilBlock.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `net.minecraft.world.level.material.Fluid`, `GantryRenderer.java`, `Shipyard.java`?**
  _High betweenness centrality (0.113) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `IceStationLayout`, `SulfurMine.java`, `net.minecraft.world.level.levelgen.structure.BoundingBox`, `VenusVolcanoes`, `org.junit.jupiter.api.Test`, `assertequals`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10628019323671498 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `assertequals`, `SulfurMine.java`, `.postProcess`, `CloudStationLayout`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.0341055341055341 - nodes in this community are weakly interconnected._