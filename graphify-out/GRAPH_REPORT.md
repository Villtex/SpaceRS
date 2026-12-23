# Graph Report - SpaceRS  (2026-12-23)

## Corpus Check
- 286 files · ~243,185 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 5384 nodes · 17534 edges · 187 communities (81 shown, 106 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 657 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `e4039c1e`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- net.minecraft.util.RandomSource
- Colossus
- Override
- JumpDriveBlockEntity
- Kind
- JupiterArt
- .at
- Kind
- DungeonMob
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- Core
- .register
- JupiterMob.java
- VenusVolcanoes
- TankSlots.java
- NearTubeFilter.java
- SystemRenderer.java
- net.minecraft.server.level.ServerPlayer
- Kind
- Override
- Art
- IoObservatoryLayout
- Content
- GantryBlockEntity
- Kind
- org.joml.Vector3d
- Kind
- CraterLeaper
- Kind
- ShieldFx
- org.junit.jupiter.api.Test
- .at
- ElectrolyzerMenu.java
- .smooth
- net.minecraft.server.level.ServerLevel
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- LivelyRenderer.java
- VentKraken
- ClientShips.java
- Override
- NeedleWalker
- net.minecraft.world.level.Level
- MercuryTerrain
- VenusTerrain
- net.minecraft.core.BlockPos
- CelestialBody
- CrustRaft
- SpaceRSJei.java
- .block
- net.minecraft.util.Interval
- EmberStar
- GeothermalBlockEntity
- .at
- net.minecraft.world.entity.EntityType
- ServerTests
- net.minecraft.world.level.levelgen.densityfunction.SamplerContext
- Plan
- ServerGamePacketListenerImplMixin.java
- VentCrab
- GantryRenderer.java
- net.minecraft.client.gui.GuiGraphicsExtractor
- ClientChunkCacheMixin.java
- .register
- .bump
- LightningEel
- Leaper
- .tick
- PlumeColony
- com.mojang.blaze3d.vertex.VertexConsumer
- KnobLurker
- SuitPanel.java
- EuropaStationLayout
- LanternJelly
- ShipRenderer.java
- SpaceRS.java
- ModernGui
- Arm
- EuropaDensity
- CinderHoop
- CloudStationLayout
- IceStationLayout
- AshClump.java
- JupiterAir
- DustStormFx
- Ship
- StationConsoleBlock
- ElectrolyzerBlockEntity
- CallistoBaseLayout
- RigBlockEntity
- net.minecraft.world.item.Item
- MarsDensity
- Piece
- MercuryDensity.java
- PhobosTerrain
- GantryScreen
- .temperature
- net.minecraft.sounds.SoundEvent
- RefineryLayout
- Roller
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- .postProcess
- ShipSync.java
- net.minecraft.world.phys.AABB
- NoiseBasedChunkGeneratorMixin.java
- .of
- SpaceSuitItem.java
- Temperature
- .SpaceRSClient
- net.minecraft.world.level.block.state.BlockState
- at
- SulfurMineLayoutTest
- Seat
- SystemRenderer
- NavMenu
- Hopper
- net.minecraft.world.level.material.Fluid
- net.minecraft.world.phys.Vec3
- TankerWreckLayout
- FuelTankBlockEntity
- org.spongepowered.asm.mixin.Mixin
- Kind
- GasLeech
- .SpaceRS
- net.minecraft.world.entity.EquipmentSlot
- net.neoforged.neoforge.network.handling.IPayloadContext
- JovianDensity.java
- Nav.java
- Shipyard.java
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- MothTests
- EngineSound.java
- EuropaMob
- .azimuth
- JovianDensity
- LightGoal
- OxygenGeneratorBlockEntity
- Act
- Ball
- RiftEel
- CallistoDensity
- Body
- GeneratorBlockEntity
- IrisMixin.java
- Kind
- RefineryBlockEntity.java
- PumpjackBlockEntity
- JupiterMob
- IoObservatoryLayoutTest
- net.minecraft.network.chat.Component
- Piece
- SulfurMineLayout
- OxygenTankItem
- LowGravity
- EnginePayload
- ShipyardData
- BatteryBlockEntity
- Part
- .hash
- .axis
- PlayerListMixin.java
- DustWebBlock.java
- Shard
- Ember
- RidePayload
- .use

## God Nodes (most connected - your core abstractions)
1. `Content` - 251 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 77 edges
4. `VentKraken` - 75 edges
5. `Kind` - 73 edges
6. `Kind` - 68 edges
7. `Kind` - 64 edges
8. `NavScreen` - 64 edges
9. `Kind` - 58 edges
10. `GantryBlockEntity` - 57 edges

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

## Communities (187 total, 106 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "net.minecraft.util.RandomSource"
Cohesion: 0.03
Nodes (25): OilField, Piece, AcidGeyserFeature, CallistoBase, CleopatraFeature, CloudStation, EuropaStation, Piece (+17 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (10): Brood, FrostEater, Jelly, Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, Ray, WaterAvoidingRandomFlyingGoal, Runner (+2 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - ".at"
Cohesion: 0.12
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (49): Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT, BED_HEAD (+41 more)

### Community 12 - "DungeonMob"
Cohesion: 0.06
Nodes (10): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, LookAtPlayerGoal, MeleeAttackGoal (+2 more)

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensitySampler"
Cohesion: 0.18
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 18 - "VenusVolcanoes"
Cohesion: 0.16
Nodes (4): IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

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
Cohesion: 0.22
Nodes (6): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK

### Community 32 - "CraterLeaper"
Cohesion: 0.05
Nodes (6): CallistoMob, CraterLeaper, FrostTick, MirrorBeetle, Aim, Flee

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (6): LeapTest, ApproachTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MagmaChamberTest

### Community 36 - ".at"
Cohesion: 0.10
Nodes (16): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+8 more)

### Community 37 - "ElectrolyzerMenu.java"
Cohesion: 0.12
Nodes (3): Slot, ElectrolyzerMenu, Slot

### Community 38 - ".smooth"
Cohesion: 0.10
Nodes (5): MarsCaves, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.07
Nodes (17): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Gas (+9 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "LivelyRenderer.java"
Cohesion: 0.10
Nodes (5): KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, NeedleRenderer, SlingerRenderer

### Community 45 - "ClientShips.java"
Cohesion: 0.12
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, MultiPlayerGameModeMixin

### Community 46 - "Override"
Cohesion: 0.04
Nodes (9): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider (+1 more)

### Community 48 - "net.minecraft.world.level.Level"
Cohesion: 0.04
Nodes (18): OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, FusionReactorBlock, GantryBlock (+10 more)

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (8): CableBlock, Face, Net, LightningCollectorBlock, Multiblock, CoreSummonerBlock, SealBlock, Piece

### Community 52 - "CelestialBody"
Cohesion: 0.12
Nodes (4): ShipHud, EnvironmentAttributeSystemMixin, CelestialBody, Look

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 57 - "net.minecraft.util.Interval"
Cohesion: 0.14
Nodes (3): VenusDensity, VENUS_HEIGHT, VENUS_REGION

### Community 60 - ".at"
Cohesion: 0.11
Nodes (8): CallistoTerrain, Crater, Point, GanymedeTerrain, Point, Ray, CallistoTerrainTest, GanymedeTerrainTest

### Community 61 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.06
Nodes (4): Swimmer, LookControl, PhobosMob, VenusMob

### Community 63 - "net.minecraft.world.level.levelgen.densityfunction.SamplerContext"
Cohesion: 0.25
Nodes (4): Sampler, Sampler, Sampler, Sampler

### Community 64 - "Plan"
Cohesion: 0.16
Nodes (3): Plan, LightningStationLayout, JupiterBuildsTest

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.13
Nodes (5): AbstractArrowMixin, ClientPacketListenerMixin, GeoArmorRendererMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 74 - ".tick"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 77 - "KnobLurker"
Cohesion: 0.13
Nodes (3): KnobLurker, Folded, GoHome

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRS.java"
Cohesion: 0.04
Nodes (13): Air, TankMenu, Open, SurveyPayload, Bar, AssistPayload, NavComputerBlockEntity, PilotPayload (+5 more)

### Community 86 - "EuropaDensity"
Cohesion: 0.11
Nodes (6): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler

### Community 87 - "CinderHoop"
Cohesion: 0.07
Nodes (3): EchoHunter, CinderHoop, Part

### Community 91 - "JupiterAir"
Cohesion: 0.09
Nodes (3): JupiterSkyFx, JupiterAir, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.11
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 93 - "Ship"
Cohesion: 0.08
Nodes (5): JupiterHazards, Reentry, Ship, Ride, Move

### Community 95 - "StationConsoleBlock"
Cohesion: 0.16
Nodes (3): CraneConsoleBlock, StationConsoleBlock, StationMachineBlockEntity

### Community 100 - "MarsDensity"
Cohesion: 0.22
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 101 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 102 - "MercuryDensity.java"
Cohesion: 0.19
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 104 - "GantryScreen"
Cohesion: 0.20
Nodes (3): GantryScreen, Cube, GantryPreviewPayload

### Community 106 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (9): AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Floater, Hunter, IceSwarmer (+1 more)

### Community 109 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.27
Nodes (3): CraterDensity, INSTANCE, POLE

### Community 110 - "net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState"
Cohesion: 0.13
Nodes (4): ElectrolyzerRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.10
Nodes (6): RigidBody, ShipPhysics, Contact, Hull, Parts, RigidBodyTest

### Community 116 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 118 - ".SpaceRSClient"
Cohesion: 0.17
Nodes (3): GantryHologram, Holo, VenusSkyFx

### Community 119 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.05
Nodes (12): OilSlickBlock, RigBlock, CasingBlock, SolarPanelBlock, BlockEntity, CockpitBlock, GantryRailBlock, HeatShieldBlock (+4 more)

### Community 120 - "at"
Cohesion: 0.13
Nodes (4): ChunkGeneratorMixin, InventoryMenuMixin, LevelExtractorMixin, ParticleMixin

### Community 124 - "SystemRenderer"
Cohesion: 0.16
Nodes (3): SystemRenderer, Body, SkyRendererMixin

### Community 128 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.15
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 130 - "FuelTankBlockEntity"
Cohesion: 0.16
Nodes (3): FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 131 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.16
Nodes (4): ContainerOpenersCounterMixin, ServerGamePacketListenerAccessor, SoundEngineMixin, SteppedInterpolationDataAccessor

### Community 132 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 133 - "GasLeech"
Cohesion: 0.12
Nodes (3): GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 136 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.12
Nodes (4): MachineScreen, SurveyScreen, MachinePayload, GantryStartPayload

### Community 137 - "JovianDensity.java"
Cohesion: 0.20
Nodes (3): Rule, RuleEvaluator, IoRule

### Community 139 - "Shipyard.java"
Cohesion: 0.08
Nodes (7): ChunkMapMixin, ItemMixin, PlayerMixin, ServerLevelMixin, ServerPlayerGameModeMixin, WorldBorderMixin, Shipyard

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 146 - "JovianDensity"
Cohesion: 0.10
Nodes (7): JovianDensity, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION, Quake

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 153 - "CallistoDensity"
Cohesion: 0.18
Nodes (3): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION

### Community 154 - "Body"
Cohesion: 0.08
Nodes (6): Approach, Autopilot, JumpCost, Body, Engine, JumpTest

### Community 157 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 171 - "ShipyardData"
Cohesion: 0.10
Nodes (4): GasScoop, ShipsPayload, ShipSync, ShipyardData

## Knowledge Gaps
- **432 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+427 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 991 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **106 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `net.minecraft.util.RandomSource`, `Override`, `DungeonMob`, `Core`, `.register`, `JupiterMob.java`, `TankSlots.java`, `net.minecraft.server.level.ServerPlayer`, `Override`, `GantryBlockEntity`, `CraterLeaper`, `ElectrolyzerMenu.java`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `LivelyRenderer.java`, `VentKraken`, `Override`, `NeedleWalker`, `net.minecraft.world.level.Level`, `net.minecraft.core.BlockPos`, `CrustRaft`, `SpaceRSClient.java`, `EmberStar`, `net.minecraft.world.entity.EntityType`, `VentCrab`, `GantryRenderer.java`, `LightningEel`, `PlumeColony`, `KnobLurker`, `LanternJelly`, `SpaceRS.java`, `CinderHoop`, `AshClump.java`, `StationConsoleBlock`, `net.minecraft.world.item.Item`, `net.minecraft.sounds.SoundEvent`, `Roller`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `ShipSync.java`, `net.minecraft.world.level.block.state.BlockState`, `Hopper`, `net.minecraft.world.level.material.Fluid`, `GasLeech`, `JovianDensity.java`, `RiftEel`, `net.minecraft.network.chat.Component`?**
  _High betweenness centrality (0.117) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _432 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `net.minecraft.util.RandomSource`, `IoObservatoryLayout`, `.block`, `Plan`, `JupiterAir`, `RefineryLayout`, `TankerWreckLayout`, `.hash`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `net.minecraft.util.RandomSource` be split into smaller, more focused modules?**
  _Cohesion score 0.031583580939804116 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `CallistoBaseLayout`, `CallistoBaseLayoutTest`, `.berm`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.11538461538461539 - nodes in this community are weakly interconnected._