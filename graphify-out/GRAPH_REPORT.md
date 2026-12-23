# Graph Report - SpaceRS  (2026-12-23)

## Corpus Check
- 296 files · ~263,255 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 5773 nodes · 18783 edges · 190 communities (80 shown, 110 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 694 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `13e3f94e`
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
- com.geckolib.animatable.instance.AnimatableInstanceCache
- Writer
- Kind
- Core
- JupiterMob.java
- VenusVolcanoes
- TankSlots.java
- ShipyardData
- mth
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
- org.junit.jupiter.api.Test
- .at
- net.minecraft.world.level.Level
- MarsTerrain
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- net.minecraft.client.renderer.entity.state.EntityRenderState
- VentKraken
- ClientShips.java
- Override
- NeedleWalker
- net.minecraft.world.level.block.state.BlockState
- .fbm
- VenusTerrain
- LightKite
- .temperature
- net.minecraft.world.phys.Vec3
- SpaceRSJei.java
- Plan
- JovianDensity
- EmberStar
- GeothermalBlockEntity
- CallistoTerrain
- net.minecraft.world.entity.EntityType
- ServerTests
- WinchCage
- IoObservatoryLayout
- ServerGamePacketListenerImplMixin.java
- net.minecraft.sounds.SoundEvent
- GanymedeTerrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- net.minecraft.world.entity.EquipmentSlot
- .register
- .bump
- RiftSpanner
- ListeningPostLayout
- SphereMap
- PlumeColony
- com.mojang.blaze3d.vertex.VertexConsumer
- KnobLurker
- SuitPanel.java
- EuropaStationLayout
- TippingSlab
- ShipRenderer.java
- net.minecraft.network.codec.StreamCodec
- ModernGui
- FilingSwarm
- EuropaDensity
- CinderHoop
- CloudStationLayout
- IceStationLayout
- AshClump
- JupiterAir
- DustStormFx
- Ship
- SulfurMineLayout
- net.minecraft.core.Direction
- ElectrolyzerBlockEntity
- CallistoBaseLayout
- RigBlockEntity
- Part
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- Piece
- RiftEel
- PhobosTerrain
- GantryScreen
- ServerTests.java
- DeepEater
- RefineryLayout
- .of
- CableBlock
- net.minecraft.world.entity.EntityDimensions
- .postProcess
- ShipSync.java
- net.minecraft.world.phys.AABB
- Shipyard.java
- Rule
- SpaceSuitItem.java
- Temperature
- net.minecraft.resources.Identifier
- ListeningPostLayoutTest
- EntityMixin.java
- SulfurMineLayoutTest
- NoiseBasedChunkGeneratorMixin.java
- Post
- ShipHud.java
- org.joml.Vector3d
- Roller
- .hash
- EntityMixin.java
- TankerWreckLayout
- FuelTankBlockEntity
- ClientChunkCacheMixin.java
- .postProcess
- LanternJelly
- .postProcess
- net.minecraft.world.level.material.Fluid
- net.neoforged.neoforge.network.handling.IPayloadContext
- Nav
- org.spongepowered.asm.mixin.injection.Inject
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- PhobosMob
- MercuryDensity
- Piece
- .azimuth
- EchoHunter
- VentCrab
- MarsDensity
- Open
- Act
- Ball
- Hopper
- net.minecraft.world.level.levelgen.placement.PlacementFilter
- Shard
- CallistoDensity
- PhobosDensity
- EngineSound.java
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- SeismicBlockEntity
- Swimmer
- IoObservatoryLayoutTest
- ElectrolyzerScreen
- Seat
- OxygenTankItem
- LowGravity
- PumpjackBlockEntity
- VenusDensity
- Part
- JupiterAirTest
- net.minecraft.server.level.ServerLevel
- GanymedeMob
- Net
- HeatShieldBlockEntity
- .axis
- EuropaMob
- MothTests
- .block
- IoMob
- LightGoal
- GantryStartPayload
- GantryPreviewPayload
- ShipsPayload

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

## Communities (190 total, 110 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "CallistoBase.java"
Cohesion: 0.04
Nodes (17): OilField, CallistoBase, CloudStation, EuropaStation, Piece, FreighterWreck, Piece, IceStation (+9 more)

### Community 2 - "Colossus"
Cohesion: 0.06
Nodes (12): Colossus, Ember, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA (+4 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (9): FrostEater, Jelly, Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, Ray, WaterAvoidingRandomFlyingGoal, Runner, VentGoal (+1 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - ".at"
Cohesion: 0.11
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (49): Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT, BED_HEAD (+41 more)

### Community 12 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.05
Nodes (11): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, NearestAttackableTargetGoal<>, LookAtPlayerGoal (+3 more)

### Community 13 - "Writer"
Cohesion: 0.08
Nodes (12): Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER (+4 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 17 - "JupiterMob.java"
Cohesion: 0.05
Nodes (4): SpaceRS, AcidVentBlock, Europa, Jupiter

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

### Community 27 - "Content"
Cohesion: 0.03
Nodes (9): Content, CrudeOilBlock, AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, KrakenAltarFeature, MagmaChamberFeature (+1 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - ".SpaceRSClient"
Cohesion: 0.11
Nodes (6): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 31 - "Kind"
Cohesion: 0.13
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 32 - "CraterLeaper"
Cohesion: 0.04
Nodes (6): CallistoMob, CraterLeaper, FrostTick, MirrorBeetle, Aim, Flee

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (7): LeapTest, ApproachTest, JumpTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MagmaChamberTest

### Community 36 - ".at"
Cohesion: 0.08
Nodes (17): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+9 more)

### Community 37 - "net.minecraft.world.level.Level"
Cohesion: 0.04
Nodes (22): OxygenCandleItem, OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, GantryBlock (+14 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (5): MarsCaves, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.07
Nodes (16): Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Gas, Plume (+8 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.08
Nodes (5): KiteRenderer, KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 44 - "VentKraken"
Cohesion: 0.06
Nodes (7): VentKraken, Arm, Kind, CLAW, CLUB, LURE, SHOVEL

### Community 45 - "ClientShips.java"
Cohesion: 0.11
Nodes (6): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin, SoundEngineMixin

### Community 46 - "Override"
Cohesion: 0.04
Nodes (9): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider (+1 more)

### Community 48 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.02
Nodes (22): OxygenGeneratorBlockEntity, OilSlickBlock, RigBlock, CasingBlock, LightningCollectorBlock, SolarPanelBlock, BlockEntity, CockpitBlock (+14 more)

### Community 49 - ".fbm"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.16
Nodes (3): Plan, LightningStationLayout, JupiterBuildsTest

### Community 57 - "JovianDensity"
Cohesion: 0.12
Nodes (8): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION, Sampler

### Community 60 - "CallistoTerrain"
Cohesion: 0.21
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.14
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (8): JupiterMob, AuroraWraith, Floater, GasLeech, Hunter, IceSwarmer, Sinkling, Brood

### Community 67 - "GanymedeTerrain"
Cohesion: 0.13
Nodes (13): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+5 more)

### Community 69 - "net.minecraft.world.entity.EquipmentSlot"
Cohesion: 0.10
Nodes (5): SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin, ServerGamePacketListenerAccessor, SteppedInterpolationDataAccessor

### Community 70 - ".register"
Cohesion: 0.11
Nodes (3): Jump, JumpCost, ShipCommands

### Community 74 - "SphereMap"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 77 - "KnobLurker"
Cohesion: 0.09
Nodes (4): KnobLurker, Folded, GoHome, DrinkGoal

### Community 78 - "SuitPanel.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.09
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.10
Nodes (8): SurveyPayload, AssistPayload, EnginePayload, HeatShieldPayload, PilotPayload, RidePayload, SteerPayload, TransitionPayload

### Community 86 - "EuropaDensity"
Cohesion: 0.16
Nodes (6): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler

### Community 92 - "DustStormFx"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - "Ship"
Cohesion: 0.07
Nodes (7): JupiterHazards, Pose, Reentry, Ship, Ride, Move, PoseTest

### Community 95 - "net.minecraft.core.Direction"
Cohesion: 0.09
Nodes (3): TankMenu, BlueprintItem, Multiblock

### Community 100 - "net.minecraft.world.level.levelgen.densityfunction.DensitySampler"
Cohesion: 0.22
Nodes (4): CraterDensity, INSTANCE, POLE, Sampler

### Community 101 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 106 - "DeepEater"
Cohesion: 0.06
Nodes (6): DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, LightningEel

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.10
Nodes (7): RigidBody, ShipPhysics, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 114 - "Shipyard.java"
Cohesion: 0.09
Nodes (3): ContainerOpenersCounterMixin, LevelExtractorMixin, Shipyard

### Community 115 - "Rule"
Cohesion: 0.16
Nodes (5): Rule, RuleEvaluator, GanymedeRule, RuleEvaluator, IoRule

### Community 116 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 118 - "net.minecraft.resources.Identifier"
Cohesion: 0.07
Nodes (5): ElectrolyzerMenu, Slot, NavComputerBlockEntity, NavMenu, ContainerData

### Community 123 - "Post"
Cohesion: 0.20
Nodes (5): Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 124 - "ShipHud.java"
Cohesion: 0.10
Nodes (4): ShipHud, EnvironmentAttributeSystemMixin, CelestialBody, Look

### Community 125 - "org.joml.Vector3d"
Cohesion: 0.16
Nodes (3): SystemRenderer, Body, SkyRendererMixin

### Community 128 - "EntityMixin.java"
Cohesion: 0.12
Nodes (3): Frame, AbstractInterpolationHandlerMixin, RidingInterpolation

### Community 131 - "ClientChunkCacheMixin.java"
Cohesion: 0.13
Nodes (4): ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin

### Community 136 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.14
Nodes (4): MachineScreen, SurveyScreen, MachinePayload, Bar

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.09
Nodes (7): IrisMixin, ItemMixin, MultiPlayerGameModeMixin, PlayerMixin, ServerLevelMixin, ServerPlayerGameModeMixin, WorldBorderMixin

### Community 142 - "PhobosMob"
Cohesion: 0.14
Nodes (3): Leap, PhobosMob, Leaper

### Community 143 - "MercuryDensity"
Cohesion: 0.22
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 148 - "MarsDensity"
Cohesion: 0.26
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 155 - "CallistoDensity"
Cohesion: 0.20
Nodes (4): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler

### Community 156 - "PhobosDensity"
Cohesion: 0.25
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 168 - "VenusDensity"
Cohesion: 0.22
Nodes (4): VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

### Community 171 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.10
Nodes (5): Approach, Autopilot, GasScoop, Body, Space

## Knowledge Gaps
- **498 isolated node(s):** `DARK`, `BRIGHT`, `FROST`, `SMOOTH`, `RIFT` (+493 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1099 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **110 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `CallistoBase.java`, `Override`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Core`, `.register`, `JupiterMob.java`, `TankSlots.java`, `mth`, `net.minecraft.server.level.ServerLevel`, `Override`, `GantryBlockEntity`, `CraterLeaper`, `net.minecraft.world.level.Level`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `VentKraken`, `Override`, `NeedleWalker`, `net.minecraft.world.level.block.state.BlockState`, `LightKite`, `net.minecraft.world.phys.Vec3`, `SpaceRSClient.java`, `EmberStar`, `net.minecraft.world.entity.EntityType`, `WinchCage`, `net.minecraft.sounds.SoundEvent`, `RiftSpanner`, `PlumeColony`, `KnobLurker`, `TippingSlab`, `FilingSwarm`, `CinderHoop`, `net.minecraft.core.Direction`, `RiftEel`, `ServerTests.java`, `DeepEater`, `net.minecraft.resources.Identifier`, `Roller`, `LanternJelly`, `net.minecraft.world.level.material.Fluid`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `EchoHunter`, `VentCrab`, `Hopper`?**
  _High betweenness centrality (0.149) - this node is a cross-community bridge._
- **What connects `DARK`, `BRIGHT`, `FROST` to the rest of the system?**
  _498 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `Piece`, `Kind`, `Plan`, `IoObservatoryLayout`, `RefineryLayout`, `.hash`, `TankerWreckLayout`, `.block`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._
- **Should `CallistoBase.java` be split into smaller, more focused modules?**
  _Cohesion score 0.03959424083769633 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `CallistoBaseLayout`, `CallistoBaseLayoutTest`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.05789235639981909 - nodes in this community are weakly interconnected._