# Graph Report - SpaceRS  (2026-12-22)

## Corpus Check
- 261 files · ~203,210 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 4601 nodes · 15019 edges · 133 communities (62 shown, 71 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 579 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `b327e43b`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- net.minecraft.util.RandomSource
- Colossus
- Override
- net.minecraft.server.level.ServerLevel
- Kind
- JupiterArt
- .at
- .SpaceRSClient
- net.minecraft.sounds.SoundEvent
- Writer
- identifier
- Core
- .register
- JupiterMob.java
- VenusVolcanoes
- TankSlots.java
- NearTubeFilter.java
- SystemRenderer.java
- net.minecraft.server.level.ServerLevel
- Override
- Art
- ServerTests.java
- Content
- GantryBlockEntity
- Kind
- .toWorld
- Plan
- PhobosTerrain
- Kind
- ShieldFx
- RigidBody
- Slinger
- ElectrolyzerBlockEntity.java
- .smooth
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- GantryRenderer.java
- AshClump
- ClientShips.java
- Kind
- net.minecraft.world.item.Item
- KnobLurker
- MercuryTerrain
- .fbm
- net.minecraft.core.BlockPos
- SphereMap
- Override
- .tick
- SpaceRSJei.java
- .block
- SolarPanelBlock
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- .postProcess
- .at
- net.minecraft.world.level.Level
- ServerTests
- FuelTankBlockEntity
- .block
- ServerGamePacketListenerImplMixin.java
- org.spongepowered.asm.mixin.injection.Inject
- .height
- net.minecraft.client.gui.GuiGraphicsExtractor
- Ship
- .register
- .bump
- ShipyardData
- ShipPhysics.java
- .toSphere
- Piece
- CableBlock.java
- MirrorBeetle
- TankScreen.java
- Rule
- identifier
- ShipRenderer.java
- net.minecraft.network.codec.StreamCodec
- ModernGui
- net.minecraft.sounds.SoundEvent
- CloudStationLayout
- IceStationLayout
- .hash
- JupiterAir
- DustStormFx
- Shipyard.java
- SulfurMineLayout
- Slinger
- CallistoBaseLayout
- Piece
- com.mojang.blaze3d.vertex.VertexConsumer
- .height
- GantryScreen
- ApproachTest
- JupiterMob
- RefineryLayout
- CockpitBlock
- PlayerListMixin.java
- net.minecraft.world.phys.AABB
- NoiseBasedChunkGeneratorMixin.java
- net.minecraft.world.level.Level
- SpaceSuitItem
- Hopper
- MachinePayload
- net.minecraft.world.level.block.Block
- SulfurMineLayoutTest
- Nav
- Seat
- net.minecraft.resources.Identifier
- LowGravity
- net.minecraft.world.phys.Vec3
- TankerWreckLayout
- ShipSync.java
- SeismicBlockEntity
- Temperature
- .SpaceRS
- org.junit.jupiter.api.Test
- net.neoforged.neoforge.network.handling.IPayloadContext
- CallistoBaseLayoutTest
- MercuryDensity
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- CraterDensity

## God Nodes (most connected - your core abstractions)
1. `Content` - 216 edges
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

## Communities (133 total, 71 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "net.minecraft.util.RandomSource"
Cohesion: 0.06
Nodes (10): AcidGeyserFeature, CleopatraFeature, Frame, Piece, HoarfrostFeature, HollowSnailFeature, Piece, MagmaChamberFeature (+2 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (10): VenusMob, Brood, FrostEater, Jelly, Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, Ray, WaterAvoidingRandomFlyingGoal (+2 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - ".at"
Cohesion: 0.12
Nodes (14): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+6 more)

### Community 11 - ".SpaceRSClient"
Cohesion: 0.12
Nodes (5): JupiterSkyFx, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (10): Guardian, Mite, Shade, Wisp, Wraith, NearestAttackableTargetGoal<>, LookAtPlayerGoal, MeleeAttackGoal (+2 more)

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "identifier"
Cohesion: 0.04
Nodes (38): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+30 more)

### Community 19 - "TankSlots.java"
Cohesion: 0.09
Nodes (3): SuitSlot, Container, TankSlots

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.09
Nodes (19): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+11 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Plan"
Cohesion: 0.16
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.04
Nodes (7): GeneratorBlockEntity, PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, EngineBlock, Engine

### Community 38 - ".smooth"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.09
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.07
Nodes (5): Hopper, Moth, LightGoal, RestGoal, Roller

### Community 43 - "GantryRenderer.java"
Cohesion: 0.07
Nodes (4): ElectrolyzerRenderer, GantryRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>

### Community 45 - "ClientShips.java"
Cohesion: 0.08
Nodes (7): ClientShips, ClientChunkCacheMixin, ClientLevelMixin, LevelExtractorMixin, MinecraftMixin, ParticleMixin, SoundEngineMixin

### Community 46 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 48 - "KnobLurker"
Cohesion: 0.12
Nodes (3): KnobLurker, Folded, GoHome

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - ".fbm"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (14): OilSlickBlock, RigBlock, BatteryBlockEntity, LightningCollectorBlock, Multiblock, GantryBlock, GantryRailBlock, HeatShieldBlockEntity (+6 more)

### Community 52 - "SphereMap"
Cohesion: 0.06
Nodes (10): SystemRenderer, Body, SkyRendererMixin, Approach, Autopilot, CelestialBody, Look, Space (+2 more)

### Community 53 - "Override"
Cohesion: 0.05
Nodes (7): Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, LurkGoal

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 58 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.16
Nodes (3): EnvironmentAttributeSystemMixin, InventoryMenuMixin, ServerLevelMixin

### Community 60 - ".at"
Cohesion: 0.11
Nodes (8): CallistoTerrain, Crater, Point, GanymedeTerrain, Point, Ray, CallistoTerrainTest, GanymedeTerrainTest

### Community 61 - "net.minecraft.world.level.Level"
Cohesion: 0.04
Nodes (3): PhobosMob, Leaper, CrudeOilBlock

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.14
Nodes (5): AbstractArrowMixin, ClientPacketListenerMixin, GeoArmorRendererMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.09
Nodes (6): ChunkMapMixin, IrisMixin, ItemMixin, MultiPlayerGameModeMixin, PlayerMixin, WorldBorderMixin

### Community 69 - "Ship"
Cohesion: 0.16
Nodes (4): Pose, Ship, Ride, Move

### Community 72 - "ShipyardData"
Cohesion: 0.07
Nodes (4): GasScoop, Jump, ShipSync, ShipyardData

### Community 76 - "CableBlock.java"
Cohesion: 0.17
Nodes (3): CableBlock, Face, Net

### Community 77 - "MirrorBeetle"
Cohesion: 0.08
Nodes (4): CallistoMob, MirrorBeetle, Aim, Flee

### Community 78 - "TankScreen.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.08
Nodes (6): Entry, Frame, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.06
Nodes (14): Open, SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload (+6 more)

### Community 87 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (10): CraterLeaper, AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Floater, Hunter (+2 more)

### Community 91 - "JupiterAir"
Cohesion: 0.10
Nodes (8): JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.13
Nodes (4): DustStormFx, Devil, Howl, Wind

### Community 93 - "Shipyard.java"
Cohesion: 0.08
Nodes (4): BlockItemMixin, ContainerOpenersCounterMixin, ServerPlayerGameModeMixin, Shipyard

### Community 101 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 106 - "JupiterMob"
Cohesion: 0.12
Nodes (3): JupiterMob, GasLeech, DrinkGoal

### Community 110 - "CockpitBlock"
Cohesion: 0.12
Nodes (4): CockpitBlock, Entity, CoreTrophyBlock, Entity

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.13
Nodes (5): ShipPhysics, Body, Contact, Hull, Parts

### Community 116 - "SpaceSuitItem"
Cohesion: 0.17
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 119 - "net.minecraft.world.level.block.Block"
Cohesion: 0.04
Nodes (17): OxygenCandleItem, OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock (+9 more)

### Community 125 - "net.minecraft.resources.Identifier"
Cohesion: 0.05
Nodes (8): ElectrolyzerScreen, TankMenu, Slot, ElectrolyzerMenu, Slot, NavComputerBlockEntity, NavMenu, ContainerData

### Community 126 - "LowGravity"
Cohesion: 0.17
Nodes (3): Leap, LeapTest, LowGravityTest

### Community 128 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.16
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 134 - ".SpaceRS"
Cohesion: 0.07
Nodes (3): Air, Heat, Europa

### Community 135 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (13): Thrust, ApproachTest, JumpTest, MoonSkyTest, ThrustTest, CloudStationLayoutTest, FreighterWreckLayoutTest, IceStationLayoutTest (+5 more)

### Community 136 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.15
Nodes (3): MachineScreen, SurveyScreen, MachinePayload

### Community 154 - "CraterDensity"
Cohesion: 0.08
Nodes (10): OilField, CallistoBase, CloudStation, FreighterWreck, IceStation, JupiterBuild, LavaTube, Mars (+2 more)

## Knowledge Gaps
- **303 isolated node(s):** `EUROPA_HEIGHT`, `EUROPA_REGION`, `EUROPA_SOLID`, `EUROPA_SURFACE`, `CLEAR` (+298 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 762 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **71 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `net.minecraft.util.RandomSource`, `Override`, `net.minecraft.sounds.SoundEvent`, `identifier`, `Core`, `.register`, `JupiterMob.java`, `TankSlots.java`, `SystemRenderer.java`, `net.minecraft.server.level.ServerLevel`, `SpaceRSClient.java`, `Override`, `ServerTests.java`, `GantryBlockEntity`, `Slinger`, `ElectrolyzerBlockEntity.java`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `GantryRenderer.java`, `net.minecraft.world.item.Item`, `KnobLurker`, `net.minecraft.core.BlockPos`, `Override`, `SolarPanelBlock`, `net.minecraft.world.level.Level`, `ShipPhysics.java`, `MirrorBeetle`, `identifier`, `net.minecraft.network.codec.StreamCodec`, `net.minecraft.sounds.SoundEvent`, `JupiterMob`, `net.minecraft.util.RandomSource`, `net.minecraft.world.level.Level`, `net.minecraft.world.level.block.Block`, `net.minecraft.resources.Identifier`, `MarsCaves`, `CraterDensity`?**
  _High betweenness centrality (0.121) - this node is a cross-community bridge._
- **What connects `EUROPA_HEIGHT`, `EUROPA_REGION`, `EUROPA_SOLID` to the rest of the system?**
  _303 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `JupiterMob.java`, `CallistoBaseLayout`, `CallistoBaseLayoutTest`, `BatteryBlockEntity`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._
- **Should `net.minecraft.util.RandomSource` be split into smaller, more focused modules?**
  _Cohesion score 0.0645045045045045 - nodes in this community are weakly interconnected._
- **Why does `StormLeviathan` connect `net.minecraft.server.level.ServerLevel` to `JupiterMob.java`, `Content`, `net.minecraft.core.BlockPos`, `net.minecraft.world.level.Level`, `ShipyardData`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.phys.Vec3`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.09758454106280193 - nodes in this community are weakly interconnected._