# Graph Report - SpaceRS  (2026-12-23)

## Corpus Check
- 296 files · ~263,347 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 5771 nodes · 18782 edges · 204 communities (80 shown, 124 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 694 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `470a60a1`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- CallistoBase.java
- Colossus
- Override
- JumpDriveBlockEntity
- Kind
- JupiterArt
- .at
- Kind
- net.minecraft.sounds.SoundEvent
- Writer
- Kind
- Core
- .register
- VenusVolcanoes
- TankSlots.java
- ShipyardData
- net.minecraft.server.level.ServerLevel
- Kind
- Override
- Art
- Piece
- Content
- GantryBlockEntity
- Kind
- .SpaceRSClient
- Kind
- CraterLeaper
- Kind
- ShieldFx
- .at
- net.minecraft.world.level.Level
- MarsTerrain
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- GantryRenderer.java
- VentKraken
- ClientShips
- Override
- NeedleWalker
- net.minecraft.core.BlockPos
- .fbm
- VenusTerrain
- LightKite
- .temperature
- CrustRaft
- SpaceRSJei.java
- Plan
- JovianDensity
- EmberStar
- GeothermalBlockEntity
- .at
- net.minecraft.world.entity.EntityType
- ServerTests.java
- WinchCage
- IoObservatoryLayout
- ServerGamePacketListenerImplMixin.java
- net.minecraft.world.damagesource.DamageSource
- GanymedeTerrain
- NavScreen
- net.minecraft.world.entity.EquipmentSlot
- .register
- org.junit.jupiter.api.Test
- RiftSpanner
- net.minecraft.util.RandomSource
- SphereMap
- PlumeColony
- com.mojang.blaze3d.vertex.VertexConsumer
- JupiterMob
- SuitPanel.java
- EuropaStationLayout
- TippingSlab
- ShipRenderer.java
- SpaceRS.java
- MachinePayload
- FilingSwarm
- EuropaDensity
- CinderHoop
- CloudStationLayout
- IceStationLayout
- net.minecraft.world.entity.LivingEntity
- JupiterAir
- DustStormFx
- Ship
- SulfurMineLayout
- net.minecraft.world.item.Item
- ElectrolyzerBlockEntity.java
- CallistoBaseLayout
- RigBlockEntity
- Part
- .height
- Piece
- RiftEel
- PhobosTerrain
- GantryScreen
- GeneratorBlockEntity.java
- DeepEater
- RefineryLayout
- .of
- net.minecraft.core.Direction
- Part
- .postProcess
- net.minecraft.world.phys.AABB
- JovianDensity.java
- SpaceSuitItem
- Temperature
- net.minecraft.world.entity.player.Inventory
- ListeningPostLayoutTest
- net.minecraft.nbt.CompoundTag
- SulfurMineLayoutTest
- Pose
- Post
- org.joml.Vector3d
- Kind
- Roller
- .hash
- org.joml.Quaterniondc
- TankerWreckLayout
- FuelTankBlockEntity
- net.minecraft.world.level.block.state.properties.BooleanProperty
- .postProcess
- net.minecraft.world.phys.Vec3
- .postProcess
- net.minecraft.world.level.block.Block
- SurveyScreen.java
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Nav
- Shipyard.java
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- Leaper
- MercuryDensity.java
- MirrorBeetle
- .azimuth
- EchoHunter
- VentCrab
- MarsDensity
- Slinger
- Act
- Ball
- Hopper
- CelestialBody.java
- Shard
- CallistoDensity
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- EngineSound
- BatteryBlockEntity
- PumpjackBlockEntity
- EuropaMob
- IoObservatoryLayoutTest
- net.minecraft.network.chat.Component
- Seat
- Piece
- LowGravity
- org.jspecify.annotations.Nullable
- net.minecraft.world.level.levelgen.densityfunction.SamplerContext
- Part
- GantryRenderer
- ShipHud
- GanymedeMob
- net.minecraft.world.level.levelgen.structure.BoundingBox
- RefineryBlockEntity.java
- HeatShieldBlockEntity
- .axis
- ServerGamePacketListenerAccessor.java
- SolarPanelBlock
- .block
- .height
- IoMob
- LightGoal
- com.geckolib.animatable.GeoBlockEntity
- .targets
- Ground
- Kind

## God Nodes (most connected - your core abstractions)
1. `Content` - 267 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 77 edges
4. `VentKraken` - 75 edges
5. `Kind` - 74 edges
6. `Kind` - 73 edges
7. `Kind` - 68 edges
8. `Kind` - 64 edges
9. `NavScreen` - 64 edges
10. `Kind` - 58 edges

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

## Communities (204 total, 124 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "CallistoBase.java"
Cohesion: 0.13
Nodes (7): CallistoBase, CloudStation, FreighterWreck, IoObservatory, LavaTube, ListeningPost, VenusProbe

### Community 3 - "Override"
Cohesion: 0.04
Nodes (8): Brood, FrostEater, Jelly, Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, Ray, Runner, VentGoal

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

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.05
Nodes (10): Guardian, Mite, Shade, Wisp, Wraith, AuroraWraith, MeleeAttackGoal, WaterAvoidingRandomStrollGoal (+2 more)

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (57): ListeningPostLayout, Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY (+49 more)

### Community 18 - "VenusVolcanoes"
Cohesion: 0.11
Nodes (6): IoVolcanoes, Lump, SeismographBlock, Quake, Vent, VenusVolcanoes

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

### Community 30 - ".SpaceRSClient"
Cohesion: 0.10
Nodes (6): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 31 - "Kind"
Cohesion: 0.13
Nodes (8): JupiterBuild, Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 32 - "CraterLeaper"
Cohesion: 0.05
Nodes (6): CallistoMob, CraterLeaper, FrostTick, KnobLurker, Folded, GoHome

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.21
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 36 - ".at"
Cohesion: 0.10
Nodes (15): IoTerrain, Ground, BASALT, CLIFF, CRUST, FROST, HOT, LAVA (+7 more)

### Community 37 - "net.minecraft.world.level.Level"
Cohesion: 0.05
Nodes (12): OxygenCandleItem, ServerPlayerGameModeMixin, GeneratorBlock, PortBlock, FuelTankBlock, CleopatraAltarBlock, DirectionFinderBlock, KrakenAltarBlock (+4 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.14
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.08
Nodes (16): Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Gas, Plume (+8 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "GantryRenderer.java"
Cohesion: 0.07
Nodes (7): KiteRenderer, KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, NeedleRenderer, SlingerRenderer, SpannerRenderer

### Community 46 - "Override"
Cohesion: 0.05
Nodes (8): Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, LurkGoal, LookAtPlayerGoal

### Community 48 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (9): OxygenGeneratorBlockEntity, RigBlock, LightningCollectorBlock, FusionReactorBlock, RefineryBurnerBlock, AcidVentBlock, CoreSummonerBlock, DustWebBlock (+1 more)

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.13
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.17
Nodes (3): Plan, LightningStationLayout, JupiterBuildsTest

### Community 57 - "JovianDensity"
Cohesion: 0.16
Nodes (7): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION

### Community 59 - "GeothermalBlockEntity"
Cohesion: 0.12
Nodes (3): ElectrolyzerRenderer, GeothermalRenderer, GeothermalBlockEntity

### Community 60 - ".at"
Cohesion: 0.19
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.08
Nodes (5): DungeonMob, MercuryMob, Strider, PhobosMob, VenusMob

### Community 62 - "ServerTests.java"
Cohesion: 0.06
Nodes (3): MothTests, ServerTests, Test

### Community 67 - "GanymedeTerrain"
Cohesion: 0.22
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 69 - "net.minecraft.world.entity.EquipmentSlot"
Cohesion: 0.17
Nodes (3): SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 71 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (10): Impulse, LeapTest, ApproachTest, ImpulseTest, JumpTest, CratersTest, FreighterWreckLayoutTest, IceStationLayoutTest (+2 more)

### Community 73 - "net.minecraft.util.RandomSource"
Cohesion: 0.12
Nodes (7): AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, KrakenAltarFeature, MagmaChamberFeature, MonolithFeature

### Community 74 - "SphereMap"
Cohesion: 0.14
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 77 - "JupiterMob"
Cohesion: 0.10
Nodes (4): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRS.java"
Cohesion: 0.03
Nodes (16): DustParticles, SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload (+8 more)

### Community 84 - "MachinePayload"
Cohesion: 0.16
Nodes (3): MachineScreen, ModernGui, MachinePayload

### Community 86 - "EuropaDensity"
Cohesion: 0.12
Nodes (7): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler, Column

### Community 91 - "JupiterAir"
Cohesion: 0.10
Nodes (3): JupiterSkyFx, JupiterAir, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.11
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 93 - "Ship"
Cohesion: 0.09
Nodes (6): JupiterHazards, Reentry, Ship, ShipSync, Ride, Move

### Community 101 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 106 - "DeepEater"
Cohesion: 0.06
Nodes (7): DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, Hunter, LightningEel

### Community 109 - "net.minecraft.core.Direction"
Cohesion: 0.07
Nodes (5): CableBlock, Face, Net, ElectrolyzerBlock, Multiblock

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.08
Nodes (8): RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 115 - "JovianDensity.java"
Cohesion: 0.15
Nodes (5): Rule, RuleEvaluator, GanymedeRule, RuleEvaluator, IoRule

### Community 116 - "SpaceSuitItem"
Cohesion: 0.17
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 118 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.10
Nodes (6): TankMenu, Open, Slot, ElectrolyzerMenu, Slot, NavMenu

### Community 123 - "Post"
Cohesion: 0.20
Nodes (5): Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 124 - "org.joml.Vector3d"
Cohesion: 0.08
Nodes (9): SystemRenderer, Body, EnvironmentAttributeSystemMixin, SkyRendererMixin, Approach, Autopilot, CelestialBody, Look (+1 more)

### Community 125 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 130 - "FuelTankBlockEntity"
Cohesion: 0.19
Nodes (3): FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 131 - "net.minecraft.world.level.block.state.properties.BooleanProperty"
Cohesion: 0.11
Nodes (3): OxygenGeneratorBlock, SeafloorRockBlock, SeleniteBlock

### Community 135 - "net.minecraft.world.level.block.Block"
Cohesion: 0.05
Nodes (10): OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, HeatShieldBlock, Emitter, NavComputerBlock, BustBlock (+2 more)

### Community 137 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.14
Nodes (6): CraterDensity, INSTANCE, POLE, VenusDensity, VENUS_HEIGHT, VENUS_REGION

### Community 139 - "Shipyard.java"
Cohesion: 0.03
Nodes (23): AbstractArrowMixin, BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, ClientLevelMixin, ContainerOpenersCounterMixin, EntityMixin (+15 more)

### Community 143 - "MercuryDensity.java"
Cohesion: 0.19
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 144 - "MirrorBeetle"
Cohesion: 0.11
Nodes (3): MirrorBeetle, Aim, Flee

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 148 - "MarsDensity"
Cohesion: 0.22
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 155 - "CallistoDensity"
Cohesion: 0.14
Nodes (3): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION

### Community 156 - "net.minecraft.world.level.levelgen.densityfunction.DensitySampler"
Cohesion: 0.17
Nodes (7): Sampler, PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 160 - "EuropaMob"
Cohesion: 0.17
Nodes (3): EuropaMob, Swimmer, LookControl

### Community 167 - "org.jspecify.annotations.Nullable"
Cohesion: 0.07
Nodes (6): GantryBlock, JumpDriveBlock, NavComputerBlockEntity, CraneConsoleBlock, StationConsoleBlock, StationMachineBlockEntity

### Community 168 - "net.minecraft.world.level.levelgen.densityfunction.SamplerContext"
Cohesion: 0.25
Nodes (3): Sampler, Sampler, Sampler

### Community 171 - "ShipHud"
Cohesion: 0.11
Nodes (3): ShipHud, Jump, JumpCost

### Community 174 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.10
Nodes (3): Piece, SulfurMine, Piece

### Community 190 - "Ground"
Cohesion: 0.25
Nodes (8): Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH, Point

### Community 195 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

## Knowledge Gaps
- **498 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+493 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1096 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **124 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `CallistoBase.java`, `Override`, `net.minecraft.sounds.SoundEvent`, `Core`, `.register`, `net.minecraft.world.entity.Entity`, `VenusVolcanoes`, `TankSlots.java`, `VenusVolcanoes.java`, `net.minecraft.server.level.ServerLevel`, `Override`, `GantryBlockEntity`, `CraterLeaper`, `net.minecraft.world.level.Level`, `CleopatraGuardian`, `Override`, `GantryRenderer.java`, `VentKraken`, `Override`, `NeedleWalker`, `net.minecraft.core.BlockPos`, `LightKite`, `CrustRaft`, `SpaceRSClient.java`, `EmberStar`, `GeothermalBlockEntity`, `net.minecraft.world.entity.EntityType`, `ServerTests.java`, `WinchCage`, `net.minecraft.world.damagesource.DamageSource`, `RiftSpanner`, `net.minecraft.util.RandomSource`, `PlumeColony`, `JupiterMob`, `TippingSlab`, `SpaceRS.java`, `FilingSwarm`, `CinderHoop`, `net.minecraft.world.entity.LivingEntity`, `net.minecraft.world.item.Item`, `RigBlockEntity`, `RiftEel`, `GeneratorBlockEntity.java`, `DeepEater`, `net.minecraft.core.Direction`, `GantryBlockEntity.java`, `JovianDensity.java`, `net.minecraft.world.entity.player.Inventory`, `Roller`, `net.minecraft.world.level.block.state.properties.BooleanProperty`, `net.minecraft.world.phys.Vec3`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `MirrorBeetle`, `EchoHunter`, `VentCrab`, `Slinger`, `Hopper`, `net.minecraft.network.chat.Component`, `org.jspecify.annotations.Nullable`, `SolarPanelBlock`?**
  _High betweenness centrality (0.114) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _498 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `assertequals`, `CallistoBaseLayout`, `CallistoBaseLayoutTest`, `.berm`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `CallistoBase.java` be split into smaller, more focused modules?**
  _Cohesion score 0.12792792792792793 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `Piece`, `Kind`, `Plan`, `IoObservatoryLayout`, `RefineryLayout`, `.hash`, `TankerWreckLayout`, `.block`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.09435707678075855 - nodes in this community are weakly interconnected._