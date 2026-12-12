# Graph Report - SpaceRS  (2026-12-12)

## Corpus Check
- 224 files · ~151,105 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3690 nodes · 12232 edges · 121 communities (52 shown, 69 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 420 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `88c23765`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- org.spongepowered.asm.mixin.Mixin
- GantryBlockEntity
- Override
- ShieldFx.java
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
- ServerTests.java
- org.junit.jupiter.api.Test
- RigidBody
- net.minecraft.sounds.SoundEvent
- Art
- SpaceSuitItem.java
- Content.java
- org.joml.Vector3d
- Kind
- net.minecraft.world.phys.Vec3
- net.minecraft.resources.ResourceKey
- .fbm
- CableBlock.java
- .SpaceRSClient
- Kind
- .postProcess
- MarsTerrain
- CleopatraGuardian
- VenusSkyFx
- Art
- Override
- .speed
- Colossus
- AcidVentBlock.java
- net.minecraft.client.gui.GuiGraphicsExtractor
- ServerTests
- .smooth
- VenusTerrain
- GeneratorBlock
- RigBlockEntity
- ElectrolyzerMenu.java
- ShipHud.java
- SuitSlot
- net.minecraft.world.phys.shapes.VoxelShape
- net.neoforged.neoforge.network.handling.IPayloadContext
- Nav
- net.minecraft.world.level.block.state.properties.BooleanProperty
- net.minecraft.core.Direction
- PlayerListMixin.java
- net.minecraft.server.level.ServerLevel
- Shipyard.java
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.network.chat.Component
- NavComputerBlock
- Pose
- Ship
- BatteryBlock
- Seat
- LowGravity
- ShipyardData
- ServerGamePacketListenerAccessor.java
- TankScreen.java
- GeneratorBlockEntity
- Override
- ShipRenderer.java
- GantryBlock
- ClientShips
- .postProcess
- CloudStationLayout
- net.minecraft.world.level.levelgen.structure.BoundingBox
- .height
- OilSlickBlock.java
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
- SolarPanelBlock
- OxygenGeneratorBlockEntity
- .profile
- ElectrolyzerBlockEntity.java
- .SpaceRSClient
- SulfurMineLayoutTest
- net.minecraft.world.entity.LivingEntity
- net.minecraft.core.BlockPos
- org.joml.Quaterniondc
- Shipyard

## God Nodes (most connected - your core abstractions)
1. `Content` - 192 edges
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
- `Leaper` --inherits--> `DungeonMob`  [EXTRACTED]
  src/main/java/de/spacers/mob/PhobosMob.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Roller`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/PhobosMob.java
- `Content` --references--> `Hopper`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/PhobosMob.java
- `MothRenderer` --references--> `Moth`  [EXTRACTED]
  src/main/java/de/spacers/client/MothRenderer.java → src/main/java/de/spacers/mob/PhobosMob.java

## Import Cycles
- None detected.

## Communities (121 total, 69 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.08
Nodes (8): BlockItemMixin, ContainerOpenersCounterMixin, EntityMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, SkyRendererMixin, SoundEngineMixin, WorldBorderMixin

### Community 3 - "Override"
Cohesion: 0.03
Nodes (13): Brood, FrostEater, Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray (+5 more)

### Community 4 - "ShieldFx.java"
Cohesion: 0.08
Nodes (3): EngineSound, GantryHologram, Holo

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "GantryRenderer.java"
Cohesion: 0.09
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.11
Nodes (6): AcidGeyserFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "DungeonMob"
Cohesion: 0.06
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter, MeleeAttackGoal

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 19 - "TankSlots.java"
Cohesion: 0.10
Nodes (3): Air, Container, TankSlots

### Community 20 - "SpaceRS.java"
Cohesion: 0.05
Nodes (14): SurveyPayload, MachinePayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload (+6 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.10
Nodes (6): ApproachTest, CratersTest, IceStationLayoutTest, LavaTubeLayoutTest, MagmaChamberTest, MarsCavesTest

### Community 24 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.07
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.07
Nodes (6): OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, ItemMixin, BlueprintItem

### Community 28 - "org.joml.Vector3d"
Cohesion: 0.12
Nodes (7): SystemRenderer, Body, Approach, Autopilot, CelestialBody, JumpCost, Space

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.21
Nodes (4): Pose, Ship, Ride, Move

### Community 31 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.10
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 34 - ".SpaceRSClient"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.16
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (6): Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "RigBlockEntity"
Cohesion: 0.06
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, ElectrolyzerBlockEntity

### Community 53 - "ElectrolyzerMenu.java"
Cohesion: 0.06
Nodes (8): ElectrolyzerScreen, TankMenu, Open, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 54 - "ShipHud.java"
Cohesion: 0.09
Nodes (3): ShipHud, Heat, Jump

### Community 55 - "SuitSlot"
Cohesion: 0.20
Nodes (3): SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 56 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.12
Nodes (4): CasingBlock, CockpitBlock, BustBlock, CoreTrophyBlock

### Community 57 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.12
Nodes (3): MachineScreen, ModernGui, SurveyScreen

### Community 59 - "net.minecraft.world.level.block.state.properties.BooleanProperty"
Cohesion: 0.13
Nodes (3): OxygenGeneratorBlock, ElectrolyzerBlock, SeleniteBlock

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.11
Nodes (6): ShipPhysics, Body, Contact, Engine, Hull, Parts

### Community 65 - "Shipyard.java"
Cohesion: 0.15
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.07
Nodes (8): ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, NoiseBasedChunkGeneratorMixin, PlayerChunkSenderMixin, PlayerMixin, ServerLevelMixin

### Community 78 - "TankScreen.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (6): GantryRenderer, Frame, ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips"
Cohesion: 0.13
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 88 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.11
Nodes (4): Piece, Piece, Piece, Piece

### Community 95 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 103 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.10
Nodes (5): OxygenCandleItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock, CleopatraAltarBlock

### Community 108 - "ShieldFx.java"
Cohesion: 0.09
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 111 - "net.minecraft.world.level.block.Block"
Cohesion: 0.10
Nodes (5): GantryRailBlock, HeatShieldBlock, Emitter, JumpDriveBlock, SealBlock

### Community 114 - "DustStormFx"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 115 - "SolarPanelBlock"
Cohesion: 0.19
Nodes (3): SolarPanelBlock, BlockEntity, Mars

### Community 119 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.06
Nodes (6): Entity, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, JumpDriveBlockEntity, Entity

### Community 120 - ".SpaceRSClient"
Cohesion: 0.14
Nodes (4): ElectrolyzerRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 122 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.10
Nodes (3): AshClump, Ember, VenusMob

### Community 127 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (4): RigBlock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 530 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **69 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `ShieldFx.java`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `DungeonMob`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `net.minecraft.sounds.SoundEvent`, `SpaceSuitItem.java`, `net.minecraft.resources.ResourceKey`, `ShipPhysics.java`, `CleopatraGuardian`, `Override`, `AcidVentBlock.java`, `ElectrolyzerMenu.java`, `ShipHud.java`, `net.minecraft.world.phys.shapes.VoxelShape`, `SpaceRSClient.java`, `NavComputerBlock`, `SulfurMine.java`, `.register`, `Override`, `GantryBlock`, `ShipSync.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `OilSlickBlock.java`, `net.minecraft.world.level.material.Fluid`, `Mars.java`, `net.minecraft.world.item.ItemStack`, `ShieldFx.java`, `net.minecraft.world.level.block.Block`, `CrudeOilBlock.java`, `OxygenGeneratorBlockEntity`, `ElectrolyzerBlockEntity.java`, `net.minecraft.world.entity.LivingEntity`, `net.neoforged.neoforge.registries.DeferredItem`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.140) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Writer` connect `Writer` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `net.minecraft.world.level.WorldGenLevel`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.019) - this node is a cross-community bridge._
- **Should `org.spongepowered.asm.mixin.Mixin` be split into smaller, more focused modules?**
  _Cohesion score 0.07764705882352942 - nodes in this community are weakly interconnected._
- **Why does `SulfurMineLayout` connect `SulfurMineLayout` to `Kind`, `.inside`, `MercuryMob.java`, `.postProcess`, `SulfurMineLayoutTest`?**
  _High betweenness centrality (0.017) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.09877551020408164 - nodes in this community are weakly interconnected._