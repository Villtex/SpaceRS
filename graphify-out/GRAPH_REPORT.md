# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 370 files · ~361,810 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 7274 nodes · 24156 edges · 232 communities (93 shown, 139 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 1014 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `0f767206`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Kind
- Bolas
- Kind
- JupiterArt
- .at
- Kind
- ShipyardData
- Writer
- Kind
- Core
- .register
- SaturnSkyFx
- Kind
- MirrorImage
- TippingSlab
- StormLeviathan
- Kind
- Worm
- Art
- net.minecraft.world.level.block.state.BlockState
- net.minecraft.world.entity.LivingEntity
- net.minecraft.server.level.ServerPlayer
- Kind
- MagicIsland
- Organist
- CraterLeaper
- Kind
- ShieldFx
- org.junit.jupiter.api.Test
- IoTerrain
- net.minecraft.world.entity.player.Player
- .smooth
- CleopatraGuardian
- net.minecraft.core.particles.SimpleParticleType
- Art
- net.minecraft.world.level.storage.ValueInput
- net.minecraft.client.renderer.entity.state.EntityRenderState
- VentKraken
- CatcherLayout
- DriftRockRenderer.java
- NeedleWalker
- net.minecraft.sounds.SoundEvent
- MercuryTerrain
- VenusTerrain
- LightKite
- Floater
- CrustRaft
- SpaceRSJei.java
- Plan
- SaturnAir
- Pose
- GantryRenderer.java
- .at
- ClientShips
- .SpaceRS
- org.jspecify.annotations.Nullable
- SkeletonLayout
- WinchCage
- Rivetling
- SparkTrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- com.llamalad7.mixinextras.injector.wrapoperation.Operation
- .register
- mth
- ServerGamePacketListenerAccessor.java
- IceStationLayout
- CallistoBase.java
- Moth
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.sounds.SoundEvent
- SuitPanel.java
- SulfurMineLayout
- EuropaStationLayout
- net.minecraft.world.entity.EntitySpawnReason
- ShipRenderer.java
- SpaceRS.java
- RiftSpanner
- .face
- SpaceRS
- CinderHoop
- HarbourLayout
- Kind
- DuneSkiff
- JupiterAir
- Swirl
- ServerTests
- LowGravity
- IoObservatoryLayout
- ListeningPostLayout
- CallistoBaseLayout
- Piece
- .of
- Seat.java
- CableBlock.java
- net.minecraft.network.syncher.EntityDataAccessor
- .at
- NavScreen.java
- Eater
- VenusVolcanoes
- RefineryLayout
- GanymedeTerrain
- CloudStationLayout
- .postProcess
- RingTerrain
- Part
- ShipPhysics
- net.minecraft.core.Direction
- TankSlots.java
- net.minecraft.core.BlockPos
- LightGoal
- net.minecraft.world.phys.Vec3
- OxygenGeneratorBlockEntity
- org.joml.Vector3d
- CanyonPiper
- UranusDensity
- CelestialBody
- .fbm
- Part
- SphereMap
- ClientPacketListenerMixin.java
- TankerWreckLayout
- Samara
- IceMineLayout
- PlumeColony
- .toWorld
- DiverLayout
- RigBlockEntity
- .at
- Shipyard.java
- EuropaStationLayoutTest
- net.minecraft.world.entity.EquipmentSlot
- UranusBuildsTest
- net.minecraft.world.level.storage.ValueOutput
- org.junit.jupiter.api.Test
- .azimuth
- SpokeFx
- UranusSkyFx
- .postProcess
- OrganistArm
- Act
- IoObservatoryLayoutTest
- net.minecraft.util.RandomSource
- VenusSkyFx
- JetpackLayer.java
- JupiterBuild
- Arm
- Lurker
- MarsCaves
- Hand
- Piece
- .SpaceRSClient
- TitanSkyFx
- ListeningPostLayoutTest
- SulfurMineLayoutTest
- TitanAir
- LurkGoal
- net.minecraft.network.chat.Component
- Act
- .terrainSalts
- ShipHud
- Kind
- ElectrolyzerScreen
- Temperature
- .toSystem
- .block
- Piece
- org.joml.Quaterniondc
- Body
- Burrower
- Air
- net.minecraft.server.level.ServerLevel
- Piece
- .block
- OrganPipeBlock
- net.minecraft.server.level.ServerPlayer
- Content
- EngineSound
- CallistoBaseLayoutTest
- ElectrolyzerScreen
- Ball
- NavMenu
- Picture
- net.minecraft.world.phys.AABB

## God Nodes (most connected - your core abstractions)
1. `Content` - 350 edges
2. `JupiterArt` - 147 edges
3. `Ship` - 117 edges
4. `Kind` - 99 edges
5. `SpaceRS` - 82 edges
6. `VentKraken` - 75 edges
7. `Organist` - 71 edges
8. `Kind` - 70 edges
9. `Kind` - 68 edges
10. `ServerTests` - 67 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `JetpackItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/JetpackItem.java
- `Content` --references--> `OxygenCandleItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenCandleItem.java
- `Content` --references--> `OxygenGeneratorBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlock.java
- `Content` --references--> `OxygenGeneratorBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlockEntity.java

## Import Cycles
- None detected.

## Communities (232 total, 139 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "Bolas"
Cohesion: 0.06
Nodes (5): Bolas, Drifter, LookControl, Helmling, SpokeFan

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (96): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+88 more)

### Community 10 - ".at"
Cohesion: 0.12
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (49): Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT, BED_HEAD (+41 more)

### Community 12 - "ShipyardData"
Cohesion: 0.05
Nodes (9): JupiterHazards, RamTest, Reentry, RingHazards, Rivets, Seat, Ship, ShipyardData (+1 more)

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (19): OilSlickBlock, RigBlock, CasingBlock, CockpitBlock, GantryRailBlock, HeatShieldBlock, Emitter, RefineryBurnerBlock (+11 more)

### Community 27 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.05
Nodes (4): AshClump, Ember, FilingSwarm, Slinger

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 32 - "CraterLeaper"
Cohesion: 0.04
Nodes (8): CallistoMob, CraterLeaper, FrostTick, KnobLurker, Folded, GoHome, MirrorBeetle, Flee

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (10): Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE, REFINERY (+2 more)

### Community 36 - "IoTerrain"
Cohesion: 0.09
Nodes (16): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+8 more)

### Community 37 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.05
Nodes (11): OxygenCandleItem, Slot, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock, CleopatraAltarBlock, DirectionFinderBlock, KrakenAltarBlock (+3 more)

### Community 40 - "net.minecraft.core.particles.SimpleParticleType"
Cohesion: 0.06
Nodes (16): DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+8 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 43 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.08
Nodes (7): BolasRenderer, IslandRenderer, KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, NeedleRenderer, TrainRenderer

### Community 45 - "CatcherLayout"
Cohesion: 0.14
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 46 - "DriftRockRenderer.java"
Cohesion: 0.15
Nodes (3): DriftRockRenderer, State, DriftRock

### Community 47 - "NeedleWalker"
Cohesion: 0.05
Nodes (4): IoMob, EmberStar, NeedleWalker, Part

### Community 48 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (5): Satellite, AuroraWraith, IceSwarmer, Drifter, Brood

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "Floater"
Cohesion: 0.02
Nodes (12): JupiterMob, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Floater, GasLeech, DrinkGoal (+4 more)

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.08
Nodes (7): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step, Tank, FluidStacksResourceHandler, FluidStacksResourceHandler

### Community 56 - "Plan"
Cohesion: 0.11
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "SaturnAir"
Cohesion: 0.11
Nodes (3): SATURN, SaturnAir, SaturnAirTest

### Community 59 - "GantryRenderer.java"
Cohesion: 0.12
Nodes (3): ElectrolyzerRenderer, GantryRenderer, GeothermalRenderer

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 62 - ".SpaceRS"
Cohesion: 0.07
Nodes (6): MothTests, Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 63 - "org.jspecify.annotations.Nullable"
Cohesion: 0.05
Nodes (14): OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, Entity, GantryBlock (+6 more)

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 71 - "mth"
Cohesion: 0.06
Nodes (10): GasGiant, Jupiter, Mars, Saturn, SaturnRings, Spokes, Titan, Uranus (+2 more)

### Community 74 - "CallistoBase.java"
Cohesion: 0.04
Nodes (17): OilField, CallistoBase, CloudStation, Europa, EuropaStation, FreighterWreck, Harbour, HuygensProbe (+9 more)

### Community 75 - "Moth"
Cohesion: 0.07
Nodes (4): Hopper, Leaper, Moth, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.12
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 77 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.02
Nodes (18): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Crawler, WaterAvoidingRandomStrollGoal (+10 more)

### Community 78 - "SuitPanel.java"
Cohesion: 0.10
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.06
Nodes (5): MarsMob, Newt, Weaver, PhobosMob, VenusMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.12
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRS.java"
Cohesion: 0.05
Nodes (19): MachineScreen, SurveyScreen, Heat, SurveyPayload, MachinePayload, Bar, AssistPayload, EnginePayload (+11 more)

### Community 86 - "SpaceRS"
Cohesion: 0.02
Nodes (55): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+47 more)

### Community 89 - "Kind"
Cohesion: 0.16
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 91 - "JupiterAir"
Cohesion: 0.06
Nodes (17): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+9 more)

### Community 92 - "Swirl"
Cohesion: 0.12
Nodes (4): DustStormFx, Devil, Howl, WindTest

### Community 94 - "LowGravity"
Cohesion: 0.13
Nodes (4): Leap, LowGravity, LeapTest, LowGravityTest

### Community 98 - "Piece"
Cohesion: 0.18
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 99 - ".of"
Cohesion: 0.11
Nodes (3): JetpackItem, Container, Weightless

### Community 101 - "CableBlock.java"
Cohesion: 0.05
Nodes (5): GeneratorBlockEntity, BatteryBlockEntity, CableBlock, Face, Net

### Community 102 - "net.minecraft.network.syncher.EntityDataAccessor"
Cohesion: 0.08
Nodes (5): EuropaMob, EchoHunter, RiftEel, Swimmer, LookControl

### Community 103 - ".at"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 105 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 106 - "VenusVolcanoes"
Cohesion: 0.18
Nodes (4): IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 108 - "GanymedeTerrain"
Cohesion: 0.08
Nodes (16): GanymedeMob, GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF (+8 more)

### Community 111 - "RingTerrain"
Cohesion: 0.17
Nodes (3): RingTerrain, Moon, Rock

### Community 113 - "ShipPhysics"
Cohesion: 0.07
Nodes (10): Autopilot, Jump, RigidBody, ShipPhysics, Body, Contact, Engine, Hull (+2 more)

### Community 115 - "net.minecraft.core.Direction"
Cohesion: 0.09
Nodes (3): GeothermalBlockEntity, Multiblock, HeatShieldBlockEntity

### Community 117 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (10): LightningCollectorBlock, FusionReactorBlock, CatcherConsoleBlock, CraneConsoleBlock, DustWebBlock, HarbourConsoleBlock, SawConsoleBlock, StationConsoleBlock (+2 more)

### Community 119 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.08
Nodes (4): Frame, RingMob, Pilot, ShepherdMoon

### Community 121 - "org.joml.Vector3d"
Cohesion: 0.07
Nodes (5): SystemRenderer, Body, Push, PushTest, OrbitTest

### Community 123 - "UranusDensity"
Cohesion: 0.13
Nodes (6): UranusDensity, Rule, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 124 - "CelestialBody"
Cohesion: 0.10
Nodes (4): EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 125 - ".fbm"
Cohesion: 0.08
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 127 - "SphereMap"
Cohesion: 0.19
Nodes (3): SphereMap, MoonSkyTest, SphereMapTest

### Community 137 - "RigBlockEntity"
Cohesion: 0.03
Nodes (10): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, SimpleEnergyHandler, SeismicBlockEntity, ElectrolyzerBlockEntity, ElectrolyzerMenu, Slot (+2 more)

### Community 138 - ".at"
Cohesion: 0.11
Nodes (14): Sampler, UranusTerrain, Column, Kind, AIR, BAND, BLACK_ICE, CRYSTAL (+6 more)

### Community 139 - "Shipyard.java"
Cohesion: 0.04
Nodes (22): AbstractArrowMixin, BaseFireBlockMixin, BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, ContainerOpenersCounterMixin, GeoArmorRendererMixin (+14 more)

### Community 144 - "org.junit.jupiter.api.Test"
Cohesion: 0.04
Nodes (12): Approach, Impulse, Thrust, ApproachTest, ImpulseTest, ThrustTest, HarbourLayoutTest, IceMineLayoutTest (+4 more)

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 149 - "OrganistArm"
Cohesion: 0.27
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 152 - "net.minecraft.util.RandomSource"
Cohesion: 0.04
Nodes (16): Piece, AcidGeyserFeature, CleopatraFeature, Frame, Piece, Piece, Piece, HoarfrostFeature (+8 more)

### Community 162 - ".SpaceRSClient"
Cohesion: 0.11
Nodes (6): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 168 - "net.minecraft.network.chat.Component"
Cohesion: 0.06
Nodes (4): SuitSlot, TankMenu, Open, InventoryMenuMixin

### Community 169 - "Act"
Cohesion: 0.29
Nodes (7): Act, LIE, LIFT, LOST, OFF, REST, STRIKE

### Community 171 - "ShipHud"
Cohesion: 0.12
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 172 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 180 - "org.joml.Quaterniondc"
Cohesion: 0.18
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 182 - "Burrower"
Cohesion: 0.05
Nodes (5): Aim, MercuryMob, Burrower, Snail, Strider

### Community 199 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.11
Nodes (5): GasScoop, ShipSync, Ride, Control, Move

### Community 204 - "Content"
Cohesion: 0.03
Nodes (9): Content, OxygenTankItem, SpaceSuitItem, CrudeOilBlock, BlueprintItem, FuelTankBlock, CoreSummonerBlock, SealBlock (+1 more)

### Community 230 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 231 - "NavMenu"
Cohesion: 0.11
Nodes (4): Nav, NavMenu, ContainerData, NavTest

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 243 - "net.minecraft.world.phys.AABB"
Cohesion: 0.11
Nodes (3): OrganistRenderer, SlingerRenderer, SpannerRenderer

## Knowledge Gaps
- **705 isolated node(s):** `REST`, `LIFT`, `STRIKE`, `LIE`, `OFF` (+700 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1527 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **139 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `ServerTests.java`, `Colossus`, `Bolas`, `Core`, `.register`, `net.minecraft.world.entity.Entity`, `MirrorImage`, `TippingSlab`, `StormLeviathan`, `Worm`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.entity.LivingEntity`, `net.minecraft.server.level.ServerPlayer`, `MagicIsland`, `Organist`, `CraterLeaper`, `org.junit.jupiter.api.Test`, `net.minecraft.world.entity.player.Player`, `CleopatraGuardian`, `net.minecraft.core.particles.SimpleParticleType`, `net.minecraft.world.level.storage.ValueInput`, `VentKraken`, `DriftRockRenderer.java`, `NeedleWalker`, `net.minecraft.sounds.SoundEvent`, `LightKite`, `Floater`, `CrustRaft`, `SpaceRSClient.java`, `SpaceRSJei.java`, `GantryRenderer.java`, `org.jspecify.annotations.Nullable`, `WinchCage`, `Rivetling`, `SparkTrain`, `mth`, `CallistoBase.java`, `Moth`, `net.minecraft.sounds.SoundEvent`, `SuitPanel.java`, `net.minecraft.world.entity.EntitySpawnReason`, `SpaceRS.java`, `RiftSpanner`, `.face`, `SpaceRS`, `CinderHoop`, `DuneSkiff`, `.of`, `Seat.java`, `CableBlock.java`, `net.minecraft.network.syncher.EntityDataAccessor`, `Eater`, `net.minecraft.core.Direction`, `TankSlots.java`, `net.minecraft.core.BlockPos`, `net.minecraft.world.phys.Vec3`, `OxygenGeneratorBlockEntity`, `CanyonPiper`, `Samara`, `PlumeColony`, `RigBlockEntity`, `net.minecraft.world.level.storage.ValueOutput`, `net.minecraft.util.RandomSource`, `Lurker`, `Hand`, `net.minecraft.network.chat.Component`, `Burrower`, `Air`, `OrganPipeBlock`, `NavMenu`, `net.minecraft.world.phys.AABB`?**
  _High betweenness centrality (0.187) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Content` (e.g. with `.newTicker()` and `.bell()`) actually correct?**
  _`Content` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `REST`, `LIFT`, `STRIKE` to the rest of the system?**
  _705 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `org.junit.jupiter.api.Test`, `CatcherLayout`, `Plan`, `SkeletonLayout`, `CallistoBase.java`, `RefineryLayout`, `TankerWreckLayout`, `.fixedChunk`, `DiverLayout`, `UranusBuildsTest`, `JupiterBuild`, `.block`?**
  _High betweenness centrality (0.049) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.10507246376811594 - nodes in this community are weakly interconnected._
- **Why does `HarbourLayout` connect `HarbourLayout` to `Kind`, `org.junit.jupiter.api.Test`, `Piece`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._