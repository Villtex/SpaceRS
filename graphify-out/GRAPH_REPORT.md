# Graph Report - SpaceRS  (2026-12-12)

## Corpus Check
- 224 files · ~151,105 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3690 nodes · 12233 edges · 116 communities (49 shown, 67 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 420 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `61af71c1`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- org.spongepowered.asm.mixin.Mixin
- GantryBlockEntity
- Override
- GantryHologram.java
- Kind
- net.minecraft.server.level.ServerPlayer
- GantryRenderer.java
- net.minecraft.util.RandomSource
- DungeonMob
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- net.minecraft.world.level.WorldGenLevel
- MercuryMob.java
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- org.junit.jupiter.api.Test
- RigidBody
- net.minecraft.sounds.SoundEvent
- Art
- SpaceSuitItem.java
- Content.java
- org.joml.Vector3d
- Kind
- ModernGui
- net.minecraft.resources.ResourceKey
- .fbm
- CableBlock.java
- .SpaceRSClient
- Kind
- .postProcess
- MarsTerrain
- CleopatraGuardian
- VenusSkyFx.java
- Art
- Override
- .speed
- Colossus
- AcidVentBlock.java
- net.minecraft.client.gui.GuiGraphicsExtractor
- ServerTests
- net.minecraft.nbt.CompoundTag
- .smooth
- VenusTerrain
- GeneratorBlock
- RigBlockEntity
- ElectrolyzerMenu.java
- ShipHud.java
- Heat.java
- net.minecraft.world.phys.shapes.VoxelShape
- net.neoforged.neoforge.network.handling.IPayloadContext
- Nav
- ElectrolyzerScreen
- CockpitBlock
- net.minecraft.core.Direction
- PlayerListMixin.java
- net.minecraft.server.level.ServerLevel
- Shipyard.java
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.network.chat.Component
- NavComputerBlock
- Pose
- Ship
- Seat
- LowGravity
- LavaTubeLayoutTest
- net.minecraft.world.entity.EntityType
- TankScreen.java
- GeneratorBlockEntity
- Override
- ShipRenderer.java
- GantryBlock
- ClientShips
- .postProcess
- CloudStationLayout
- net.minecraft.world.level.levelgen.structure.BoundingBox
- net.minecraft.world.level.material.Fluid
- assertequals
- SulfurMineLayout
- .toSphere
- Temperature
- .bump
- .axis
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.item.ItemStack
- IceStationLayout
- .height
- ShieldFx.java
- net.minecraft.world.level.block.Block
- CrudeOilBlock.java
- Reentry.java
- DustStormFx
- net.minecraft.world.level.Level
- OxygenGeneratorBlockEntity
- .profile
- ElectrolyzerBlockEntity.java
- .getBlockLightLevel
- SulfurMineLayoutTest
- net.minecraft.world.entity.LivingEntity
- net.minecraft.core.BlockPos
- net.minecraft.world.phys.Vec3
- Shipyard

## God Nodes (most connected - your core abstractions)
1. `Content` - 193 edges
2. `Ship` - 77 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 57 edges
5. `CleopatraGuardian` - 55 edges
6. `Kind` - 53 edges
7. `Shipyard` - 51 edges
8. `Colossus` - 47 edges
9. `Art` - 46 edges
10. `Core` - 44 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `GantryScreen` --references--> `GantryPreviewPayload`  [EXTRACTED]
  src/main/java/de/spacers/client/GantryScreen.java → src/main/java/de/spacers/ship/GantryPreviewPayload.java
- `Content` --references--> `GantryBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/ship/GantryBlockEntity.java
- `Shipyard` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/Shipyard.java → src/main/java/de/spacers/ship/Ship.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java

## Import Cycles
- None detected.

## Communities (116 total, 67 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.07
Nodes (9): BlockItemMixin, ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, ServerGamePacketListenerAccessor, SkyRendererMixin, SoundEngineMixin, SteppedInterpolationDataAccessor (+1 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (12): Brood, FrostEater, Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray (+4 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "GantryRenderer.java"
Cohesion: 0.06
Nodes (7): ElectrolyzerRenderer, GantryRenderer, LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer, SpaceRSClient

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (7): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "DungeonMob"
Cohesion: 0.07
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 15 - "Core"
Cohesion: 0.07
Nodes (4): Core, Satellite, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 19 - "TankSlots.java"
Cohesion: 0.07
Nodes (6): GeoRenderProvider, SuitSlot, Container, TankSlots, GeoArmorRendererMixin, InventoryMenuMixin

### Community 20 - "SpaceRS.java"
Cohesion: 0.06
Nodes (12): SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, RidePayload (+4 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.11
Nodes (5): ApproachTest, CratersTest, IceStationLayoutTest, MarsCavesTest, MercuryTerrainTest

### Community 24 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.05
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.07
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.07
Nodes (4): OxygenTankItem, SpaceSuitItem, DefaultedGeoModel<>, BlueprintItem

### Community 28 - "org.joml.Vector3d"
Cohesion: 0.09
Nodes (7): SystemRenderer, Body, Approach, Autopilot, CelestialBody, JumpCost, Space

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.11
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 34 - ".SpaceRSClient"
Cohesion: 0.18
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.16
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (6): Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 47 - "ServerTests"
Cohesion: 0.15
Nodes (3): MothTests, ServerTests, Test

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "RigBlockEntity"
Cohesion: 0.06
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, ElectrolyzerBlockEntity

### Community 53 - "ElectrolyzerMenu.java"
Cohesion: 0.08
Nodes (7): TankMenu, Open, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 56 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.10
Nodes (3): OilSlickBlock, GantryRailBlock, BustBlock

### Community 57 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.12
Nodes (4): MachineScreen, SurveyScreen, MachinePayload, GantryStartPayload

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.14
Nodes (6): ShipPhysics, Body, Contact, Engine, Hull, Parts

### Community 65 - "Shipyard.java"
Cohesion: 0.08
Nodes (6): AbstractArrowMixin, ClientPacketListenerMixin, EntityMixin, ItemMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.06
Nodes (8): ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, NoiseBasedChunkGeneratorMixin, PlayerChunkSenderMixin, PlayerMixin, ServerLevelMixin

### Community 67 - "net.minecraft.network.chat.Component"
Cohesion: 0.11
Nodes (3): GantryScreen, Cube, Jump

### Community 69 - "Pose"
Cohesion: 0.12
Nodes (4): Pose, Ride, Move, PoseTest

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.04
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (5): Frame, ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips"
Cohesion: 0.14
Nodes (4): ClientShips, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 88 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.18
Nodes (3): Piece, Piece, Piece

### Community 95 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 103 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.11
Nodes (5): OxygenCandleItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock, CleopatraAltarBlock

### Community 108 - "ShieldFx.java"
Cohesion: 0.09
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 111 - "net.minecraft.world.level.block.Block"
Cohesion: 0.08
Nodes (6): ElectrolyzerBlock, HeatShieldBlock, Emitter, JumpDriveBlock, SealBlock, SeleniteBlock

### Community 114 - "DustStormFx"
Cohesion: 0.11
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 115 - "net.minecraft.world.level.Level"
Cohesion: 0.08
Nodes (6): OxygenGeneratorBlock, BatteryBlock, SolarPanelBlock, BlockEntity, FuelTankBlock, Mars

### Community 119 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.07
Nodes (3): BatteryBlockEntity, HeatShieldBlockEntity, JumpDriveBlockEntity

### Community 122 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.10
Nodes (3): AshClump, Ember, Shard

### Community 127 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (6): RigBlock, NavComputerBlockEntity, CoreSummonerBlock, CoreTrophyBlock, DustWebBlock, MagmaAltarBlock

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 531 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **67 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.phys.Vec3`, `GantryBlockEntity`, `Override`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `DungeonMob`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `net.minecraft.sounds.SoundEvent`, `SpaceSuitItem.java`, `net.minecraft.resources.ResourceKey`, `ShipPhysics.java`, `CleopatraGuardian`, `Override`, `AcidVentBlock.java`, `ServerTests`, `ElectrolyzerMenu.java`, `ShipHud.java`, `net.minecraft.world.phys.shapes.VoxelShape`, `ElectrolyzerScreen`, `SpaceRSClient.java`, `net.minecraft.network.chat.Component`, `SulfurMine.java`, `net.minecraft.world.entity.EntityType`, `Override`, `GantryBlock`, `net.neoforged.neoforge.registries.DeferredHolder`, `net.minecraft.world.level.material.Fluid`, `net.minecraft.world.item.ItemStack`, `ShieldFx.java`, `net.minecraft.world.level.block.Block`, `CrudeOilBlock.java`, `net.minecraft.world.level.Level`, `OxygenGeneratorBlockEntity`, `ElectrolyzerBlockEntity.java`, `net.minecraft.world.entity.LivingEntity`, `net.neoforged.neoforge.registries.DeferredItem`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.118) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `IceStationLayout`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.039) - this node is a cross-community bridge._
- **Should `org.spongepowered.asm.mixin.Mixin` be split into smaller, more focused modules?**
  _Cohesion score 0.0730804810360777 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `assertequals`, `CloudStationLayout`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.09877551020408164 - nodes in this community are weakly interconnected._