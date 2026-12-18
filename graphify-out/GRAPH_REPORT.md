# Graph Report - SpaceRS  (2026-12-18)

## Corpus Check
- 244 files · ~183,666 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 4232 nodes · 13899 edges · 155 communities (56 shown, 99 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 488 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `520953a8`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- ShipSync.java
- Colossus
- Override
- RigBlockEntity.java
- Kind
- JupiterArt
- net.minecraft.sounds.SoundEvent
- .SpaceRSClient
- Override
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- org.junit.jupiter.api.Test
- JupiterMob.java
- VenusVolcanoes
- TankSlots.java
- net.minecraft.util.RandomSource
- net.minecraft.server.level.ServerLevel
- Ship
- Override
- Art
- Content
- GantryBlockEntity
- Kind
- Pose
- Kind
- PhobosTerrain
- .registerGoals
- ShieldFx
- Strider
- net.minecraft.nbt.CompoundTag
- Heat.java
- MarsTerrain
- CleopatraGuardian
- DustParticles.java
- Art
- Override
- GantryRenderer.java
- net.minecraft.world.entity.LivingEntity
- Lurker
- Kind
- net.minecraft.world.item.Item
- org.jspecify.annotations.Nullable
- MercuryTerrain
- VenusTerrain
- net.minecraft.core.BlockPos
- SphereMap
- Eater
- org.joml.Vector3d
- SpaceRSJei.java
- .block
- SurveyScreen
- net.minecraft.world.level.block.state.BlockState
- net.minecraft.world.level.levelgen.structure.BoundingBox
- ClientShips.java
- ServerTests
- .block
- net.minecraft.world.entity.Entity
- Shipyard.java
- NavScreen.java
- NavScreen
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- .register
- LightningEel
- ShipyardData
- .of
- Hunter
- CableBlock.java
- ElectrolyzerBlockEntity
- SuitPanel.java
- GeneratorBlockEntity
- Burrower
- ShipRenderer.java
- SpaceRS.java
- EngineSound
- Slinger
- .postProcess
- DeepEater
- CloudStationLayout
- IceStationLayout
- .hash
- JupiterAir
- SuitSlot
- .postProcess
- VenusMob
- Flier
- Override
- org.spongepowered.asm.mixin.injection.Inject
- .postProcess
- JumpDriveBlockEntity
- com.mojang.blaze3d.vertex.VertexConsumer
- BatteryBlockEntity
- net.minecraft.client.gui.GuiGraphicsExtractor
- ShipHud
- GasLeech
- RefineryLayout
- Piece
- SulfurMineLayout
- net.minecraft.world.phys.shapes.VoxelShape
- SulfurMine.java
- .bump
- net.minecraft.world.phys.AABB
- NoiseBasedChunkGeneratorMixin.java
- OxygenGeneratorBlockEntity
- Roller
- net.minecraft.server.level.ServerPlayer
- Plan
- net.minecraft.world.level.Level
- SulfurMineLayoutTest
- ModernGui
- .toWorld
- NavMenu.java
- LowGravity
- Snail
- net.minecraft.world.phys.Vec3
- TankerWreckLayout
- .jump
- ServerGamePacketListenerAccessor.java
- net.minecraft.world.level.storage.ValueInput
- Open
- .piece
- Hopper
- .speed
- AuroraWraith
- IceSwarmer
- net.minecraft.world.level.block.Block
- .onBreathe
- HeatShieldBlock
- JupiterMob
- VenusSkyFx
- EnvironmentAttributeSystemMixin.java
- net.minecraft.world.level.material.Fluid
- .registerGoals
- PhobosMob
- LightGoal
- .registerGoals
- MothTests

## God Nodes (most connected - your core abstractions)
1. `Content` - 202 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 77 edges
4. `NavScreen` - 64 edges
5. `Kind` - 58 edges
6. `StormLeviathan` - 57 edges
7. `GantryBlockEntity` - 57 edges
8. `CleopatraGuardian` - 55 edges
9. `Shipyard` - 50 edges
10. `Art` - 48 edges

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

## Communities (155 total, 99 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.06
Nodes (5): Brood, FrostEater, Jelly, Runner, VentGoal

### Community 4 - "RigBlockEntity.java"
Cohesion: 0.05
Nodes (6): RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, ElectrolyzerBlock, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 11 - ".SpaceRSClient"
Cohesion: 0.15
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 12 - "Override"
Cohesion: 0.08
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (24): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 16 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (10): Temperature, Nav, Thrust, ApproachTest, NavTest, TemperatureTest, ThrustTest, MagmaChamberTest (+2 more)

### Community 20 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (7): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 23 - "Ship"
Cohesion: 0.12
Nodes (3): JupiterHazards, Reentry, Ship

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Kind"
Cohesion: 0.12
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 32 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 33 - ".registerGoals"
Cohesion: 0.12
Nodes (6): LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomStrollGoal

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "DustParticles.java"
Cohesion: 0.06
Nodes (14): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+6 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 43 - "GantryRenderer.java"
Cohesion: 0.10
Nodes (3): LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 46 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 47 - "net.minecraft.world.item.Item"
Cohesion: 0.08
Nodes (5): OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, BlueprintItem

### Community 48 - "org.jspecify.annotations.Nullable"
Cohesion: 0.08
Nodes (6): SolarPanelBlock, BlockEntity, GantryBlock, JumpDriveBlock, NavComputerBlockEntity, Mars

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "SphereMap"
Cohesion: 0.14
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 54 - "org.joml.Vector3d"
Cohesion: 0.08
Nodes (7): SystemRenderer, Body, Approach, Autopilot, CelestialBody, Look, Space

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 58 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.10
Nodes (4): RigBlock, LightningCollectorBlock, AcidVentBlock, DustWebBlock

### Community 60 - "ClientShips.java"
Cohesion: 0.11
Nodes (5): ClientShips, ClientLevelMixin, MinecraftMixin, ParticleMixin, ServerLevelMixin

### Community 65 - "net.minecraft.world.entity.Entity"
Cohesion: 0.16
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "Shipyard.java"
Cohesion: 0.09
Nodes (9): BlockItemMixin, ChunkGeneratorMixin, ContainerOpenersCounterMixin, ItemMixin, LevelExtractorMixin, ServerPlayerGameModeMixin, SkyRendererMixin, WorldBorderMixin (+1 more)

### Community 69 - "net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState"
Cohesion: 0.12
Nodes (3): ElectrolyzerRenderer, GantryRenderer, Frame

### Community 76 - "CableBlock.java"
Cohesion: 0.15
Nodes (3): CableBlock, Face, Net

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (5): Entry, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRS.java"
Cohesion: 0.06
Nodes (15): MachineScreen, SurveyPayload, MachinePayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload (+7 more)

### Community 91 - "JupiterAir"
Cohesion: 0.09
Nodes (9): JupiterSkyFx, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER (+1 more)

### Community 93 - "SuitSlot"
Cohesion: 0.19
Nodes (3): SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 99 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.08
Nodes (5): ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, MultiPlayerGameModeMixin, PlayerMixin

### Community 101 - "JumpDriveBlockEntity"
Cohesion: 0.13
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 106 - "GasLeech"
Cohesion: 0.13
Nodes (3): GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 110 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.06
Nodes (7): OilSlickBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 111 - "SulfurMine.java"
Cohesion: 0.09
Nodes (8): OilField, CloudStation, FreighterWreck, IceStation, JupiterBuild, LavaTube, SulfurMine, VenusProbe

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.10
Nodes (8): RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 117 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.12
Nodes (5): Seat, ShipSync, Ride, Control, Move

### Community 119 - "net.minecraft.world.level.Level"
Cohesion: 0.08
Nodes (6): OxygenCandleItem, GeneratorBlock, PortBlock, FuelTankBlock, CleopatraAltarBlock, StormAltarBlock

### Community 125 - "NavMenu.java"
Cohesion: 0.11
Nodes (4): ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 128 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.13
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 130 - ".jump"
Cohesion: 0.14
Nodes (3): Jump, JumpCost, JumpTest

### Community 133 - "Open"
Cohesion: 0.27
Nodes (3): TankMenu, Open, Slot

### Community 139 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (7): OxygenGeneratorBlock, CasingBlock, RefineryBurnerBlock, CoreSummonerBlock, MagmaAltarBlock, SealBlock, SeleniteBlock

## Knowledge Gaps
- **237 isolated node(s):** `NONE`, `AIR`, `HULL`, `FLOOR`, `GLASS` (+232 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 663 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **99 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `net.minecraft.world.phys.Vec3`, `Override`, `RigBlockEntity.java`, `Open`, `net.minecraft.world.level.storage.ValueInput`, `Hopper`, `AuroraWraith`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.block.Block`, `Override`, `IceSwarmer`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `JupiterMob.java`, `net.minecraft.world.level.material.Fluid`, `TankSlots.java`, `net.minecraft.util.RandomSource`, `GantryBlockEntity.java`, `net.minecraft.server.level.ServerLevel`, `Override`, `ServerTests.java`, `GantryBlockEntity`, `Strider`, `Heat.java`, `CleopatraGuardian`, `DustParticles.java`, `Override`, `GantryRenderer.java`, `net.minecraft.world.entity.LivingEntity`, `Lurker`, `net.minecraft.world.item.Item`, `org.jspecify.annotations.Nullable`, `Eater`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.entity.EntityType`, `SpaceRSClient.java`, `NavScreen.java`, `LightningEel`, `ShipyardData`, `VenusVolcanoes.java`, `Hunter`, `Burrower`, `SpaceRS.java`, `Slinger`, `DeepEater`, `VenusMob`, `Override`, `GasLeech`, `net.minecraft.world.phys.shapes.VoxelShape`, `SulfurMine.java`, `Roller`, `net.minecraft.world.level.Level`, `NavMenu.java`, `Snail`?**
  _High betweenness centrality (0.094) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `HULL` to the rest of the system?**
  _237 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `CleopatraGuardian` connect `CleopatraGuardian` to `JupiterMob.java`, `net.minecraft.core.BlockPos`, `net.minecraft.util.RandomSource`, `net.minecraft.world.level.Level`, `Content`, `net.minecraft.world.entity.EntityType`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.09435707678075855 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `VenusVolcanoes.java`, `SulfurMineLayout`, `SulfurMine.java`, `SulfurMineLayoutTest`, `.postProcess`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.05536723163841808 - nodes in this community are weakly interconnected._