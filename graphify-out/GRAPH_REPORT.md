# Graph Report - SpaceRS  (2026-12-17)

## Corpus Check
- 238 files · ~169,453 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3967 nodes · 13046 edges · 138 communities (48 shown, 90 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 466 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `3621379f`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- org.spongepowered.asm.mixin.injection.Inject
- GantryBlockEntity
- Override
- net.minecraft.world.level.storage.ValueInput
- Kind
- JupiterArt
- net.minecraft.world.level.block.state.BlockState
- .SpaceRSClient
- Override
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- org.junit.jupiter.api.Test
- MercuryMob.java
- VenusVolcanoes
- TankSlots.java
- net.minecraft.util.RandomSource
- SystemRenderer.java
- Temperature
- Slinger
- net.minecraft.sounds.SoundEvent
- Art
- net.minecraft.resources.ResourceKey
- Content.java
- org.joml.Vector3d
- Kind
- Pose
- PhobosTerrain
- Lurker
- ShieldFx
- .postProcess
- Kind
- MarsTerrain
- CleopatraGuardian
- ShieldFx.java
- Art
- Override
- GantryRenderer.java
- net.minecraft.world.entity.EntityType
- Kind
- SpaceSuitItem.java
- FrostEater
- .smooth
- VenusTerrain
- ElectrolyzerScreen.java
- SphereMap
- net.minecraft.server.level.ServerLevel
- ShipHud.java
- ServerTests.java
- Plan
- MachinePayload
- CockpitBlock
- Nav
- ClientShips.java
- VenusMob
- .SpaceRS
- net.minecraft.world.phys.AABB
- .block
- net.minecraft.world.entity.Entity
- IrisMixin.java
- GantryScreen
- net.minecraft.client.gui.GuiGraphicsExtractor
- Shipyard.java
- .register
- OxygenGeneratorBlockEntity
- Ship
- LowGravity.java
- VenusTerrainTest
- net.minecraft.world.level.material.Fluid
- net.minecraft.core.Direction
- net.minecraft.network.codec.StreamCodec
- TankScreen.java
- GeneratorBlockEntity
- Eater
- ShipRenderer.java
- Override
- EngineSound.java
- Heat.java
- Shard
- SpaceRS.java
- ApproachTest
- AcidVentBlock.java
- .block
- JupiterAir
- FuelTankBlockEntity
- .temperature
- SulfurMineLayout
- .postProcess
- Burrower
- net.minecraft.world.level.WorldGenLevel
- AssistPayload
- Strider
- Snail
- JumpDriveBlockEntity
- com.mojang.blaze3d.vertex.VertexConsumer
- .height
- MarsCaves
- .height
- .tick
- Air.java
- DustStormFx
- net.minecraft.world.level.block.Block
- net.minecraft.world.level.levelgen.structure.BoundingBox
- .bump
- JumpCost
- ModernGui
- Seat
- .registerGoals
- net.minecraft.world.level.Level
- GantryStartPayload
- SulfurMineLayoutTest
- SurveyScreen.java
- net.minecraft.world.level.block.LiquidBlock
- net.minecraft.world.entity.player.Inventory
- Jump.java
- CoreSummonerBlock
- net.minecraft.world.phys.Vec3
- GantryPreviewPayload
- .height
- org.spongepowered.asm.mixin.Mixin
- Mars.java
- Layer
- net.minecraft.resources.Identifier
- net.neoforged.neoforge.network.handling.IPayloadContext
- .axis
- net.minecraft.core.BlockPos

## God Nodes (most connected - your core abstractions)
1. `Content` - 184 edges
2. `Ship` - 77 edges
3. `JupiterArt` - 64 edges
4. `NavScreen` - 64 edges
5. `Kind` - 58 edges
6. `GantryBlockEntity` - 57 edges
7. `CleopatraGuardian` - 55 edges
8. `Shipyard` - 50 edges
9. `Art` - 48 edges
10. `Colossus` - 47 edges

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

## Communities (138 total, 90 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 1 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.07
Nodes (8): AbstractArrowMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, NoiseBasedChunkGeneratorMixin, PlayerChunkSenderMixin, PlayerMixin, ServerLevelMixin

### Community 3 - "Override"
Cohesion: 0.05
Nodes (8): Brood, Jelly, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Runner, VentGoal, WaterAvoidingRandomStrollGoal

### Community 4 - "net.minecraft.world.level.storage.ValueInput"
Cohesion: 0.03
Nodes (7): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, BatteryBlockEntity, ElectrolyzerBlockEntity

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.04
Nodes (50): JupiterArt, ACCENT, AIR, BAND, BARREL, BARS, BATTERY_NEG, BATTERY_POS (+42 more)

### Community 10 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.05
Nodes (11): OxygenGeneratorBlock, GeneratorBlock, RigBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, GantryBlock (+3 more)

### Community 11 - ".SpaceRSClient"
Cohesion: 0.18
Nodes (4): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 12 - "Override"
Cohesion: 0.06
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (24): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 16 - "org.junit.jupiter.api.Test"
Cohesion: 0.10
Nodes (5): JumpTest, MoonSkyTest, FreighterWreckLayoutTest, LavaTubeLayoutTest, MarsCavesTest

### Community 19 - "TankSlots.java"
Cohesion: 0.07
Nodes (5): SuitSlot, Container, TankSlots, GeoArmorRendererMixin, InventoryMenuMixin

### Community 20 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (7): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 24 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.09
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.10
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, JupiterBuild, LavaTube, VenusProbe

### Community 28 - "org.joml.Vector3d"
Cohesion: 0.09
Nodes (7): SystemRenderer, Body, EnvironmentAttributeSystemMixin, Approach, CelestialBody, Look, Space

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 30 - "Pose"
Cohesion: 0.11
Nodes (4): Pose, Ride, Move, PoseTest

### Community 34 - "ShieldFx"
Cohesion: 0.20
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 40 - "ShieldFx.java"
Cohesion: 0.09
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 43 - "GantryRenderer.java"
Cohesion: 0.07
Nodes (5): ElectrolyzerRenderer, GantryRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 46 - "Kind"
Cohesion: 0.15
Nodes (5): Kind, LIGHTNING, OBSERVATORY, PROBE, Piece

### Community 47 - "SpaceSuitItem.java"
Cohesion: 0.11
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 52 - "SphereMap"
Cohesion: 0.22
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 53 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.12
Nodes (4): Autopilot, GasScoop, Body, ShipSync

### Community 55 - "ServerTests.java"
Cohesion: 0.05
Nodes (7): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step, MothTests, ServerTests, Test

### Community 57 - "MachinePayload"
Cohesion: 0.22
Nodes (3): MachineScreen, MachinePayload, Bar

### Community 60 - "ClientShips.java"
Cohesion: 0.09
Nodes (6): ClientShips, Entry, ClientLevelMixin, EntityMixin, MinecraftMixin, ParticleMixin

### Community 63 - "net.minecraft.world.phys.AABB"
Cohesion: 0.11
Nodes (7): RigidBody, ShipPhysics, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 65 - "net.minecraft.world.entity.Entity"
Cohesion: 0.16
Nodes (3): ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 76 - "net.minecraft.core.Direction"
Cohesion: 0.07
Nodes (5): CableBlock, Face, Net, Multiblock, HeatShieldBlockEntity

### Community 77 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.14
Nodes (6): SurveyPayload, EnginePayload, HeatShieldPayload, PilotPayload, SteerPayload, TransitionPayload

### Community 78 - "TankScreen.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.09
Nodes (5): Frame, ShipRenderer, Draw, Mesh, Quad

### Community 91 - "JupiterAir"
Cohesion: 0.12
Nodes (3): JupiterSkyFx, JupiterAir, JupiterAirTest

### Community 108 - "DustStormFx"
Cohesion: 0.10
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 110 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (8): OilSlickBlock, CasingBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock, Entity

### Community 111 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.08
Nodes (4): Piece, Piece, Piece, Piece

### Community 119 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (7): OxygenCandleItem, ItemMixin, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock, FuelTankBlock, CleopatraAltarBlock

### Community 125 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.09
Nodes (6): TankMenu, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 131 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.10
Nodes (7): ContainerOpenersCounterMixin, LevelExtractorMixin, ServerGamePacketListenerAccessor, SkyRendererMixin, SoundEngineMixin, SteppedInterpolationDataAccessor, WorldBorderMixin

### Community 133 - "Layer"
Cohesion: 0.33
Nodes (6): Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER

### Community 139 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (4): PhobosMob, LightningCollectorBlock, DustWebBlock, MagmaAltarBlock

## Knowledge Gaps
- **226 isolated node(s):** `NONE`, `AIR`, `HULL`, `FLOOR`, `GLASS` (+221 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 612 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **90 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `Mars.java`, `net.minecraft.world.level.storage.ValueInput`, `net.minecraft.resources.Identifier`, `net.neoforged.neoforge.network.handling.IPayloadContext`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.core.BlockPos`, `Override`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `net.minecraft.util.RandomSource`, `SystemRenderer.java`, `Slinger`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.resources.ResourceKey`, `SulfurMine.java`, `Lurker`, `CleopatraGuardian`, `ShieldFx.java`, `Override`, `GantryRenderer.java`, `net.minecraft.world.entity.EntityType`, `SpaceRSClient.java`, `FrostEater`, `ElectrolyzerScreen.java`, `ServerTests.java`, `VenusMob`, `net.minecraft.world.level.material.Fluid`, `net.minecraft.core.Direction`, `Eater`, `Override`, `AcidVentBlock.java`, `Burrower`, `Strider`, `Snail`, `net.minecraft.world.level.block.Block`, `de.spacers.life.SpaceSuitItem`, `net.neoforged.neoforge.registries.DeferredHolder`, `net.minecraft.world.level.Level`, `net.minecraft.world.level.block.LiquidBlock`, `net.minecraft.world.entity.player.Inventory`, `Jump.java`?**
  _High betweenness centrality (0.079) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `HULL` to the rest of the system?**
  _226 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `Plan`, `.block`, `.block`, `Kind`?**
  _High betweenness centrality (0.055) - this node is a cross-community bridge._
- **Should `org.spongepowered.asm.mixin.injection.Inject` be split into smaller, more focused modules?**
  _Cohesion score 0.06971153846153846 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `net.minecraft.world.level.levelgen.structure.BoundingBox`, `SulfurMine.java`?**
  _High betweenness centrality (0.022) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.0509020618556701 - nodes in this community are weakly interconnected._