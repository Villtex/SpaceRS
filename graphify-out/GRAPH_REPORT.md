# Graph Report - SpaceRS  (2026-12-18)

## Corpus Check
- 242 files · ~176,997 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 4086 nodes · 13397 edges · 142 communities (59 shown, 83 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 475 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `a0eee2be`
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
- Floater
- .SpaceRSClient
- net.minecraft.sounds.SoundEvent
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- ApproachTest
- VenusVolcanoes
- TankSlots.java
- net.minecraft.util.RandomSource
- Temperature
- Shipyard
- Override
- Art
- ServerTests.java
- GantryBlockEntity
- Kind
- net.minecraft.world.phys.Vec3
- net.minecraft.resources.ResourceKey
- PhobosTerrain
- Content
- ShieldFx
- net.minecraft.world.level.material.Fluid
- .postProcess
- list
- MarsTerrain
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- GantryRenderer.java
- Shard.java
- Kind
- SpaceSuitItem.java
- net.minecraft.world.level.block.Block
- MercuryTerrain
- VenusTerrain
- DustStormFx
- SphereMap
- net.minecraft.server.level.ServerPlayer
- ShipHud.java
- SpaceRSJei.java
- .block
- MachinePayload
- net.minecraft.world.level.block.state.BlockState
- net.minecraft.world.level.levelgen.structure.BoundingBox
- ClientShips.java
- net.minecraft.world.entity.EntityType
- CelestialBody
- net.minecraft.world.phys.AABB
- .block
- net.minecraft.world.entity.Entity
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.client.gui.GuiGraphicsExtractor
- NavScreen
- Shipyard.java
- .register
- OxygenGeneratorBlockEntity.java
- ShipyardData
- org.junit.jupiter.api.Test
- .of
- ElectrolyzerBlockEntity
- CableBlock.java
- net.minecraft.network.codec.StreamCodec
- TankScreen.java
- GeneratorBlockEntity.java
- Override
- ShipRenderer.java
- SpaceRS.java
- EngineSound.java
- Slinger
- net.minecraft.world.level.WorldGenLevel
- SystemRenderer
- CloudStationLayout
- IceStationLayout
- .hash
- JupiterAir
- net.neoforged.neoforge.network.handling.IPayloadContext
- net.minecraft.world.entity.EquipmentSlot
- SulfurMineLayout
- .postProcess
- .height
- ServerGamePacketListenerAccessor.java
- net.minecraft.nbt.CompoundTag
- org.spongepowered.asm.mixin.injection.Inject
- .postProcess
- com.geckolib.animatable.instance.AnimatableInstanceCache
- com.mojang.blaze3d.vertex.VertexConsumer
- GantryRenderer
- GantryScreen
- PlayerListMixin.java
- Reentry.java
- RefineryLayout
- .height
- net.minecraft.world.phys.shapes.VoxelShape
- .bump
- net.minecraft.server.level.ServerLevel
- NoiseBasedChunkGeneratorMixin.java
- NavScreen.java
- Seat
- Plan
- net.minecraft.world.level.Level
- SulfurMineLayoutTest
- SurveyScreen.java
- IrisMixin.java
- CrudeOilBlock.java
- net.minecraft.world.entity.player.Inventory
- VenusSkyFx
- EntityMixin.java
- TankerWreckLayout
- Open
- net.minecraft.world.item.Item
- .temperature
- EnginePayload.java
- .axis
- .tick
- SeismicBlockEntity
- net.minecraft.core.BlockPos
- Layer
- HeatShieldBlock

## God Nodes (most connected - your core abstractions)
1. `Content` - 190 edges
2. `JupiterArt` - 85 edges
3. `Ship` - 77 edges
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

## Communities (142 total, 83 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 2 - "Colossus"
Cohesion: 0.06
Nodes (12): Colossus, Ember, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA (+4 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (12): Brood, FrostEater, Jelly, Lurker, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray (+4 more)

### Community 4 - "RigBlockEntity.java"
Cohesion: 0.04
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, BatteryBlockEntity, HeatShieldBlockEntity

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (58): JupiterArt, ACCENT, AIR, BAND, BARREL, BARS, BATTERY_NEG, BATTERY_POS (+50 more)

### Community 10 - "Floater"
Cohesion: 0.04
Nodes (5): JupiterMob, Floater, Hunter, WaterAvoidingRandomFlyingGoal, Sinkling

### Community 11 - ".SpaceRSClient"
Cohesion: 0.14
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (24): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 16 - "ApproachTest"
Cohesion: 0.17
Nodes (3): Approach, ApproachTest, JumpTest

### Community 20 - "net.minecraft.util.RandomSource"
Cohesion: 0.09
Nodes (7): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "ServerTests.java"
Cohesion: 0.05
Nodes (5): MothTests, ServerTests, Test, LowGravity, LowGravityTest

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.10
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 31 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.08
Nodes (8): OilField, CloudStation, FreighterWreck, IceStation, JupiterBuild, LavaTube, SulfurMine, VenusProbe

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.13
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.11
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (7): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 43 - "GantryRenderer.java"
Cohesion: 0.10
Nodes (3): LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 46 - "Kind"
Cohesion: 0.12
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 48 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (9): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, JumpDriveBlock, NavComputerBlockEntity, SealBlock (+1 more)

### Community 49 - "MercuryTerrain"
Cohesion: 0.22
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "DustStormFx"
Cohesion: 0.15
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 52 - "SphereMap"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 53 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.16
Nodes (3): GasScoop, ShipSync, Space

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.09
Nodes (6): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 57 - "MachinePayload"
Cohesion: 0.18
Nodes (3): MachineScreen, MachinePayload, Bar

### Community 58 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.07
Nodes (5): GeneratorBlock, RigBlock, GantryBlock, AcidVentBlock, CoreSummonerBlock

### Community 60 - "ClientShips.java"
Cohesion: 0.12
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 63 - "net.minecraft.world.phys.AABB"
Cohesion: 0.11
Nodes (6): RigidBody, ShipPhysics, Contact, Hull, Parts, RigidBodyTest

### Community 65 - "net.minecraft.world.entity.Entity"
Cohesion: 0.16
Nodes (3): ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.14
Nodes (6): ContainerOpenersCounterMixin, LevelExtractorMixin, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, SkyRendererMixin, SoundEngineMixin

### Community 69 - "Shipyard.java"
Cohesion: 0.13
Nodes (4): AbstractArrowMixin, BlockItemMixin, ItemMixin, PlayerMixin

### Community 73 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (7): LeapTest, NavTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MagmaChamberTest, MarsCavesTest

### Community 76 - "CableBlock.java"
Cohesion: 0.16
Nodes (3): CableBlock, Face, Net

### Community 77 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.12
Nodes (7): AssistPayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.04
Nodes (10): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider (+2 more)

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 91 - "JupiterAir"
Cohesion: 0.11
Nodes (3): JupiterSkyFx, JupiterAir, JupiterAirTest

### Community 93 - "net.minecraft.world.entity.EquipmentSlot"
Cohesion: 0.27
Nodes (3): GeoRenderProvider, DefaultedGeoModel<>, GeoArmorRendererMixin

### Community 99 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.10
Nodes (6): ChunkGeneratorMixin, ChunkMapMixin, EnvironmentAttributeSystemMixin, InventoryMenuMixin, ServerLevelMixin, WorldBorderMixin

### Community 101 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.08
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 110 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.06
Nodes (8): OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 113 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.15
Nodes (3): Autopilot, Body, Engine

### Community 119 - "net.minecraft.world.level.Level"
Cohesion: 0.10
Nodes (5): OxygenCandleItem, PortBlock, FuelTankBlock, CleopatraAltarBlock, Mars

### Community 125 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.10
Nodes (4): ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 128 - "EntityMixin.java"
Cohesion: 0.13
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 130 - "Open"
Cohesion: 0.32
Nodes (3): TankMenu, Open, Slot

### Community 139 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (5): LightningCollectorBlock, Multiblock, RefineryBurnerBlock, DustWebBlock, MagmaAltarBlock

### Community 140 - "Layer"
Cohesion: 0.33
Nodes (6): Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER

## Knowledge Gaps
- **236 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+231 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 636 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **83 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Open`, `Mars.java`, `net.minecraft.world.item.Item`, `de.spacers.life.SpaceSuitItem`, `Override`, `RigBlockEntity.java`, `Floater`, `net.minecraft.core.BlockPos`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `net.minecraft.util.RandomSource`, `SystemRenderer.java`, `Override`, `ServerTests.java`, `Content.java`, `GantryBlockEntity`, `net.minecraft.resources.ResourceKey`, `net.minecraft.world.level.material.Fluid`, `list`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `GantryRenderer.java`, `Shard.java`, `SpaceRSClient.java`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.entity.EntityType`, `net.minecraft.client.gui.GuiGraphicsExtractor`, `OxygenGeneratorBlockEntity.java`, `net.minecraft.network.codec.StreamCodec`, `Override`, `Slinger`, `net.minecraft.world.phys.shapes.VoxelShape`, `SulfurMine.java`, `NavScreen.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `net.minecraft.world.level.Level`, `CrudeOilBlock.java`, `net.minecraft.world.entity.player.Inventory`?**
  _High betweenness centrality (0.136) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _236 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `.block`, `TankerWreckLayout`, `RefineryLayout`, `Kind`, `Plan`, `.block`, `.hash`?**
  _High betweenness centrality (0.036) - this node is a cross-community bridge._
- **Should `ShipSync.java` be split into smaller, more focused modules?**
  _Cohesion score 0.12666666666666668 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `CloudStationLayout`, `org.junit.jupiter.api.Test`, `.postProcess`, `SulfurMine.java`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.06246799795186892 - nodes in this community are weakly interconnected._