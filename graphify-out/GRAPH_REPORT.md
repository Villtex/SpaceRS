# Graph Report - SpaceRS  (2026-12-18)

## Corpus Check
- 248 files · ~186,360 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 4274 nodes · 14029 edges · 156 communities (50 shown, 106 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 496 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `1a1471e2`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Override
- net.minecraft.world.level.storage.ValueInput
- Kind
- JupiterArt
- com.geckolib.animatable.instance.AnimatableInstanceCache
- .SpaceRSClient
- net.minecraft.sounds.SoundEvent
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- Temperature
- VenusVolcanoes
- TankSlots.java
- net.minecraft.util.RandomSource
- SystemRenderer.java
- net.minecraft.server.level.ServerLevel
- ApproachTest
- Override
- Art
- ServerTests.java
- Content
- GantryBlockEntity
- Kind
- Ship
- Kind
- PhobosTerrain
- .registerGoals
- ShieldFx
- Strider
- .postProcess
- ShipPhysics.java
- MarsTerrain
- CleopatraGuardian
- LavaParticles
- Art
- Override
- GantryRenderer.java
- Shard.java
- Lurker
- Kind
- SpaceSuitItem.java
- net.minecraft.core.BlockPos
- MercuryTerrain
- VenusTerrain
- net.minecraft.core.Direction
- SphereMap
- Eater
- CelestialBody
- SpaceRSJei.java
- .block
- net.neoforged.neoforge.network.handling.IPayloadContext
- AcidVentBlock.java
- net.minecraft.world.level.levelgen.structure.BoundingBox
- .at
- net.minecraft.world.entity.EntityType
- ServerTests
- .block
- com.llamalad7.mixinextras.injector.wrapoperation.Operation
- Shipyard.java
- net.minecraft.network.chat.Component
- net.minecraft.client.gui.GuiGraphicsExtractor
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- .register
- net.minecraft.world.item.Item
- ShipyardData
- org.junit.jupiter.api.Test
- .of
- CelestialBody.java
- OxygenGeneratorBlockEntity.java
- DustParticles.java
- TankScreen.java
- Runner
- Burrower
- ShipRenderer.java
- SpaceRS.java
- JupiterSkyFx
- Slinger
- .postProcess
- DeepEater
- CloudStationLayout
- IceStationLayout
- .hash
- JupiterAir
- DustStormFx
- net.minecraft.world.entity.EquipmentSlot
- SulfurMineLayout
- .postProcess
- Ray
- org.joml.Vector3d
- Override
- IrisMixin.java
- .postProcess
- .x
- com.mojang.blaze3d.vertex.VertexConsumer
- FrostEater
- GantryScreen
- ShipHud.java
- DrinkGoal
- RefineryLayout
- .postProcess
- net.minecraft.world.phys.shapes.VoxelShape
- .bump
- net.minecraft.world.phys.AABB
- NoiseBasedChunkGeneratorMixin.java
- OxygenGeneratorBlockEntity
- Roller
- net.minecraft.server.level.ServerPlayer
- Plan
- net.minecraft.world.level.Level
- net.minecraft.core.particles.SimpleParticleType
- SulfurMineLayoutTest
- Nav
- Seat
- ElectrolyzerRenderer
- net.minecraft.world.entity.player.Inventory
- LowGravity
- Snail
- net.minecraft.world.phys.Vec3
- TankerWreckLayout
- Body
- ServerGamePacketListenerAccessor.java
- SeismicBlockEntity
- .toSphere
- .piece
- Hopper
- Leaper
- .axis
- Brood
- MagmaAltarBlock
- .onBreathe
- HeatShieldBlock
- .tick
- Layer
- net.minecraft.world.level.material.Fluid
- .registerGoals
- SkyRendererMixin.java
- CrudeOilBlock.java
- LightGoal
- .registerGoals
- net.minecraft.resources.ResourceKey

## God Nodes (most connected - your core abstractions)
1. `Content` - 203 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 77 edges
4. `NavScreen` - 64 edges
5. `Kind` - 58 edges
6. `GantryBlockEntity` - 57 edges
7. `StormLeviathan` - 57 edges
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

## Communities (156 total, 106 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 4 - "net.minecraft.world.level.storage.ValueInput"
Cohesion: 0.03
Nodes (7): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, BatteryBlockEntity, ElectrolyzerBlockEntity, HeatShieldBlockEntity

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.05
Nodes (5): Floater, Sinkling, Entity, JumpDriveBlockEntity, Entity

### Community 11 - ".SpaceRSClient"
Cohesion: 0.17
Nodes (4): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.04
Nodes (9): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, AuroraWraith, Flier (+1 more)

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.05
Nodes (28): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+20 more)

### Community 20 - "net.minecraft.util.RandomSource"
Cohesion: 0.13
Nodes (6): AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 23 - "ApproachTest"
Cohesion: 0.12
Nodes (4): Approach, JumpCost, ApproachTest, JumpTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "Ship"
Cohesion: 0.08
Nodes (7): JupiterHazards, Pose, Reentry, Ship, Ride, Move, PoseTest

### Community 31 - "Kind"
Cohesion: 0.16
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 32 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 33 - ".registerGoals"
Cohesion: 0.12
Nodes (6): LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomStrollGoal

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.14
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "LavaParticles"
Cohesion: 0.16
Nodes (5): LavaParticles, Blob, Fountain, Plume, Puff

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 43 - "GantryRenderer.java"
Cohesion: 0.10
Nodes (3): LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 46 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 48 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (8): GeneratorBlock, RigBlock, LightningCollectorBlock, SolarPanelBlock, BlockEntity, JumpDriveBlock, NavComputerBlockEntity, DustWebBlock

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "SphereMap"
Cohesion: 0.21
Nodes (3): SphereMap, MoonSkyTest, OrbitTest

### Community 54 - "CelestialBody"
Cohesion: 0.17
Nodes (3): EnvironmentAttributeSystemMixin, CelestialBody, Look

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.06
Nodes (7): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step, GeneratorBlockEntity, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 57 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.11
Nodes (4): EngineSound, MachineScreen, SurveyScreen, MachinePayload

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 66 - "Shipyard.java"
Cohesion: 0.04
Nodes (24): ClientShips, AbstractArrowMixin, BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, ClientLevelMixin, ContainerOpenersCounterMixin (+16 more)

### Community 73 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (4): LeapTest, IceStationLayoutTest, LavaTubeLayoutTest, MarsTerrainTest

### Community 76 - "OxygenGeneratorBlockEntity.java"
Cohesion: 0.09
Nodes (3): CableBlock, Face, Net

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (5): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab, SuitSlot

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRS.java"
Cohesion: 0.06
Nodes (13): SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload (+5 more)

### Community 87 - "DeepEater"
Cohesion: 0.05
Nodes (5): JupiterMob, DeepEater, GasLeech, Hunter, LightningEel

### Community 92 - "DustStormFx"
Cohesion: 0.13
Nodes (4): DustStormFx, Devil, Howl, Mars

### Community 93 - "net.minecraft.world.entity.EquipmentSlot"
Cohesion: 0.27
Nodes (3): GeoRenderProvider, DefaultedGeoModel<>, GeoArmorRendererMixin

### Community 110 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.07
Nodes (7): OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.10
Nodes (7): RigidBody, ShipPhysics, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 117 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.11
Nodes (3): GasScoop, ShipSync, Space

### Community 119 - "net.minecraft.world.level.Level"
Cohesion: 0.06
Nodes (11): OxygenCandleItem, OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, GantryBlock, RefineryBurnerBlock (+3 more)

### Community 120 - "net.minecraft.core.particles.SimpleParticleType"
Cohesion: 0.33
Nodes (3): Cloud, Grain, Swirl

### Community 125 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.08
Nodes (7): TankMenu, Open, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 145 - "Layer"
Cohesion: 0.33
Nodes (6): Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER

### Community 154 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.11
Nodes (8): OilField, CloudStation, FreighterWreck, IceStation, JupiterBuild, LavaTube, SulfurMine, VenusProbe

## Knowledge Gaps
- **239 isolated node(s):** `CALLISTO_HEIGHT`, `CALLISTO_REGION`, `ACCENT`, `AIR`, `BARREL` (+234 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 666 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **106 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Heat.java`, `Override`, `net.minecraft.world.level.storage.ValueInput`, `Hopper`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Brood`, `net.minecraft.sounds.SoundEvent`, `HeatShieldBlock`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `de.spacers.life.SpaceSuitItem`, `net.neoforged.neoforge.registries.DeferredHolder`, `JupiterMob.java`, `net.minecraft.world.level.material.Fluid`, `TankSlots.java`, `net.minecraft.util.RandomSource`, `SystemRenderer.java`, `CrudeOilBlock.java`, `Core`, `Override`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.resources.ResourceKey`, `ServerTests.java`, `GantryBlockEntity`, `Strider`, `ShipPhysics.java`, `CleopatraGuardian`, `Override`, `GantryRenderer.java`, `Shard.java`, `Lurker`, `net.minecraft.core.BlockPos`, `Eater`, `AcidVentBlock.java`, `net.minecraft.world.entity.EntityType`, `SpaceRSClient.java`, `net.minecraft.network.chat.Component`, `net.minecraft.world.item.Item`, `OxygenGeneratorBlockEntity.java`, `Runner`, `Burrower`, `SpaceRS.java`, `Slinger`, `DeepEater`, `Ray`, `Override`, `FrostEater`, `net.minecraft.world.phys.shapes.VoxelShape`, `SulfurMine.java`, `Roller`, `net.minecraft.world.level.Level`, `net.minecraft.core.particles.SimpleParticleType`, `net.minecraft.world.entity.player.Inventory`, `Snail`?**
  _High betweenness centrality (0.115) - this node is a cross-community bridge._
- **What connects `CALLISTO_HEIGHT`, `CALLISTO_REGION`, `ACCENT` to the rest of the system?**
  _239 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `.block`, `TankerWreckLayout`, `RefineryLayout`, `Plan`, `.block`, `.hash`, `JupiterAir`, `Kind`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._
- **Should `Heat.java` be split into smaller, more focused modules?**
  _Cohesion score 0.14705882352941177 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `CloudStationLayout`, `org.junit.jupiter.api.Test`, `.postProcess`, `SulfurMine.java`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.11875843454790823 - nodes in this community are weakly interconnected._