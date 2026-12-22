# Graph Report - SpaceRS  (2026-12-22)

## Corpus Check
- 256 files · ~198,669 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 4527 nodes · 14798 edges · 153 communities (74 shown, 79 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 559 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `7fd866a3`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- net.minecraft.util.RandomSource
- Colossus
- Override
- RigBlockEntity
- Kind
- JupiterArt
- Content
- .SpaceRSClient
- net.minecraft.sounds.SoundEvent
- Writer
- Core
- .register
- VenusVolcanoes
- TankSlots.java
- NearTubeFilter.java
- list
- net.minecraft.server.level.ServerLevel
- Override
- Art
- ServerTests.java
- GantryBlockEntity
- Kind
- Pose
- Kind
- PhobosTerrain
- Kind
- ShieldFx
- net.minecraft.world.damagesource.DamageSource
- .postProcess
- ElectrolyzerBlockEntity.java
- MarsTerrain
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- GantryRenderer.java
- net.minecraft.world.entity.LivingEntity
- ClientShips
- Kind
- SpaceSuitItem.java
- CraterLeaper
- MercuryTerrain
- VenusTerrain
- net.minecraft.core.BlockPos
- org.joml.Vector3d
- Override
- .jump
- SpaceRSJei.java
- .block
- net.minecraft.core.Direction
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.world.level.levelgen.structure.BoundingBox
- .at
- net.minecraft.world.entity.EntityType
- ServerTests
- .block
- ServerGamePacketListenerImplMixin.java
- Shipyard.java
- NavScreen
- Ship
- .get
- OxygenTankItem.java
- .all
- .of
- Floater
- CableBlock.java
- MirrorBeetle
- SuitPanel.java
- .at
- Strider
- ShipRenderer.java
- SpaceRS.java
- Roller
- Hopper
- DeepEater
- CloudStationLayout
- IceStationLayout
- .hash
- JupiterAir
- net.minecraft.world.level.Level
- BlockItemMixin.java
- .postProcess
- MarsDensity
- CallistoBaseLayout
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- IrisMixin.java
- PhobosDensity
- Piece
- com.mojang.blaze3d.vertex.VertexConsumer
- .height
- net.minecraft.client.gui.GuiGraphicsExtractor
- ShipHud
- JupiterMob
- RefineryLayout
- GantryRenderer
- SulfurMineLayout
- net.minecraft.world.level.block.state.BlockState
- ShipSync.java
- net.minecraft.world.phys.AABB
- NoiseBasedChunkGeneratorMixin.java
- OxygenGeneratorBlockEntity
- net.minecraft.world.entity.EquipmentSlot
- Temperature
- Plan
- net.minecraft.world.level.block.Block
- HeatShieldBlock
- SulfurMineLayoutTest
- Nav
- Seat
- CraterDensity
- net.minecraft.world.entity.player.Inventory
- .speed
- VenusDensity
- EntityMixin.java
- TankerWreckLayout
- JovianDensity
- org.spongepowered.asm.mixin.Mixin
- SeismicBlockEntity
- JumpDriveBlockEntity
- Air.java
- org.junit.jupiter.api.Test
- MachinePayload
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- ElectrolyzerScreen
- CallistoDensity
- CallistoBaseLayoutTest
- .postProcess
- EngineSound
- MercuryDensity
- LightGoal
- CrudeOilBlock.java
- net.minecraft.resources.ResourceKey

## God Nodes (most connected - your core abstractions)
1. `Content` - 212 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 77 edges
4. `Kind` - 68 edges
5. `NavScreen` - 64 edges
6. `Kind` - 58 edges
7. `GantryBlockEntity` - 57 edges
8. `StormLeviathan` - 57 edges
9. `CleopatraGuardian` - 55 edges
10. `Shipyard` - 50 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `CraterLeaper`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CallistoMob.java
- `Content` --references--> `FrostTick`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CallistoMob.java

## Import Cycles
- None detected.

## Communities (153 total, 79 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "net.minecraft.util.RandomSource"
Cohesion: 0.14
Nodes (6): AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 3 - "Override"
Cohesion: 0.03
Nodes (11): Brood, Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray, Runner (+3 more)

### Community 4 - "RigBlockEntity"
Cohesion: 0.04
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlock, RigBlockEntity, ElectrolyzerBlockEntity

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 11 - ".SpaceRSClient"
Cohesion: 0.17
Nodes (4): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (8): Guardian, Mite, Shade, Wisp, Wraith, Spitter, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 22 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.06
Nodes (3): Hull, StormLeviathan, ShipSync

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Kind"
Cohesion: 0.12
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "net.minecraft.world.damagesource.DamageSource"
Cohesion: 0.07
Nodes (4): AuroraWraith, Flier, IceSwarmer, FrostEater

### Community 36 - ".postProcess"
Cohesion: 0.16
Nodes (3): CloudStation, Frame, Piece

### Community 37 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.05
Nodes (6): GeneratorBlockEntity, FluidStacksResourceHandler, EngineBlock, FuelTankBlockEntity, FluidStacksResourceHandler, Engine

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.06
Nodes (14): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+6 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 43 - "GantryRenderer.java"
Cohesion: 0.10
Nodes (3): LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 44 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.09
Nodes (4): AshClump, Ember, LowGravity, LowGravityTest

### Community 45 - "ClientShips"
Cohesion: 0.11
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 46 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 48 - "CraterLeaper"
Cohesion: 0.05
Nodes (6): CallistoMob, CraterLeaper, FrostTick, KnobLurker, Folded, GoHome

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (7): LightningCollectorBlock, FusionReactorBlock, RefineryBurnerBlock, AcidVentBlock, DustWebBlock, MagmaAltarBlock, SealBlock

### Community 52 - "org.joml.Vector3d"
Cohesion: 0.07
Nodes (10): SystemRenderer, Body, EnvironmentAttributeSystemMixin, CelestialBody, Look, Space, SphereMap, MoonSkyTest (+2 more)

### Community 53 - "Override"
Cohesion: 0.06
Nodes (6): Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, LurkGoal

### Community 54 - ".jump"
Cohesion: 0.13
Nodes (4): Autopilot, Jump, JumpCost, JumpTest

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 58 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.11
Nodes (6): ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, LevelExtractorMixin, ServerLevelMixin, WorldBorderMixin

### Community 59 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.14
Nodes (4): Piece, Piece, Piece, Piece

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.12
Nodes (4): DungeonMob, MarsMob, PhobosMob, VenusMob

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.15
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "Shipyard.java"
Cohesion: 0.11
Nodes (3): ItemMixin, PlayerMixin, Shipyard

### Community 69 - "Ship"
Cohesion: 0.07
Nodes (6): JupiterHazards, Reentry, Ship, Ride, ShipyardData, Move

### Community 76 - "CableBlock.java"
Cohesion: 0.07
Nodes (4): BatteryBlockEntity, CableBlock, Face, Net

### Community 77 - "MirrorBeetle"
Cohesion: 0.10
Nodes (3): MirrorBeetle, Aim, Flee

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 80 - ".at"
Cohesion: 0.22
Nodes (4): GanymedeTerrain, Point, Ray, GanymedeTerrainTest

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRS.java"
Cohesion: 0.06
Nodes (14): Open, SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload (+6 more)

### Community 87 - "DeepEater"
Cohesion: 0.05
Nodes (5): DeepEater, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomFlyingGoal, Hunter, Sinkling

### Community 91 - "JupiterAir"
Cohesion: 0.09
Nodes (9): JupiterSkyFx, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER (+1 more)

### Community 92 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (5): OxygenCandleItem, PortBlock, CleopatraAltarBlock, Mars, StormAltarBlock

### Community 96 - "MarsDensity"
Cohesion: 0.24
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 98 - "net.minecraft.world.level.levelgen.densityfunction.DensitySampler"
Cohesion: 0.26
Nodes (3): Sampler, Sampler, Sampler

### Community 100 - "PhobosDensity"
Cohesion: 0.24
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 101 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 104 - "net.minecraft.client.gui.GuiGraphicsExtractor"
Cohesion: 0.16
Nodes (3): GantryScreen, Cube, ModernGui

### Community 106 - "JupiterMob"
Cohesion: 0.09
Nodes (4): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 110 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.06
Nodes (8): OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, NavComputerBlock, BustBlock, CoreSummonerBlock, CoreTrophyBlock

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.10
Nodes (7): RigidBody, ShipPhysics, Body, Contact, Hull, Parts, RigidBodyTest

### Community 116 - "net.minecraft.world.entity.EquipmentSlot"
Cohesion: 0.14
Nodes (5): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 119 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (10): OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, FuelTankBlock, GantryBlock (+2 more)

### Community 124 - "CraterDensity"
Cohesion: 0.29
Nodes (4): CraterDensity, INSTANCE, POLE, Sampler

### Community 125 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.07
Nodes (7): TankMenu, Slot, ElectrolyzerMenu, Slot, NavComputerBlockEntity, NavMenu, ContainerData

### Community 127 - "VenusDensity"
Cohesion: 0.29
Nodes (4): VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

### Community 128 - "EntityMixin.java"
Cohesion: 0.16
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 130 - "JovianDensity"
Cohesion: 0.20
Nodes (3): JovianDensity, GANYMEDE_HEIGHT, GANYMEDE_REGION

### Community 131 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.10
Nodes (7): ContainerOpenersCounterMixin, MultiPlayerGameModeMixin, ServerGamePacketListenerAccessor, ServerPlayerGameModeMixin, SkyRendererMixin, SoundEngineMixin, SteppedInterpolationDataAccessor

### Community 133 - "JumpDriveBlockEntity"
Cohesion: 0.13
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 134 - "Air.java"
Cohesion: 0.14
Nodes (3): Air, Heat, Jupiter

### Community 135 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (9): Approach, Impulse, Thrust, ApproachTest, ImpulseTest, ThrustTest, MagmaChamberTest, MarsCavesTest (+1 more)

### Community 136 - "MachinePayload"
Cohesion: 0.17
Nodes (3): MachineScreen, SurveyScreen, MachinePayload

### Community 139 - "CallistoDensity"
Cohesion: 0.20
Nodes (3): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION

### Community 145 - "MercuryDensity"
Cohesion: 0.36
Nodes (3): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION

### Community 154 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.07
Nodes (7): OilField, CallistoBase, FreighterWreck, IceStation, JupiterBuild, LavaTube, VenusProbe

## Knowledge Gaps
- **292 isolated node(s):** `GANYMEDE_HEIGHT`, `GANYMEDE_REGION`, `ACCENT`, `AIR`, `BARREL` (+287 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 742 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **79 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `net.minecraft.util.RandomSource`, `Override`, `RigBlockEntity`, `net.minecraft.sounds.SoundEvent`, `identifier`, `Core`, `.register`, `net.minecraft.world.phys.Vec3`, `TankSlots.java`, `list`, `net.minecraft.server.level.ServerLevel`, `SpaceRSClient.java`, `Override`, `ServerTests.java`, `Content.java`, `GantryBlockEntity`, `net.minecraft.world.damagesource.DamageSource`, `ElectrolyzerBlockEntity.java`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `GantryRenderer.java`, `net.minecraft.world.entity.LivingEntity`, `SpaceSuitItem.java`, `CraterLeaper`, `net.minecraft.core.BlockPos`, `Override`, `net.minecraft.world.entity.EntityType`, `OxygenTankItem.java`, `GantryBlockEntity.java`, `Floater`, `CableBlock.java`, `MirrorBeetle`, `Strider`, `SpaceRS.java`, `Roller`, `Hopper`, `DeepEater`, `net.minecraft.world.level.Level`, `JupiterMob`, `net.minecraft.world.level.block.state.BlockState`, `CallistoBase.java`, `net.minecraft.world.level.block.Block`, `HeatShieldBlock`, `net.minecraft.world.entity.player.Inventory`, `Air.java`, `ElectrolyzerScreen`, `net.neoforged.neoforge.registries.DeferredItem`, `net.neoforged.neoforge.registries.DeferredHolder`, `GasScoop.java`, `CrudeOilBlock.java`, `net.minecraft.resources.ResourceKey`?**
  _High betweenness centrality (0.114) - this node is a cross-community bridge._
- **What connects `GANYMEDE_HEIGHT`, `GANYMEDE_REGION`, `ACCENT` to the rest of the system?**
  _292 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `GantryBlockEntity.java`, `CloudStationLayout`, `CallistoBase.java`?**
  _High betweenness centrality (0.052) - this node is a cross-community bridge._
- **Should `net.minecraft.util.RandomSource` be split into smaller, more focused modules?**
  _Cohesion score 0.14102564102564102 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `GantryBlockEntity.java`, `.postProcess`, `SulfurMineLayout`, `CallistoBase.java`, `SulfurMineLayoutTest`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.11219512195121951 - nodes in this community are weakly interconnected._