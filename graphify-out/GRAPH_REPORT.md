# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 373 files · ~366,749 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 7353 nodes · 24698 edges · 234 communities (95 shown, 139 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 1020 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `1dcc539a`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- ServerTests.java
- Colossus
- Kind
- Bolas
- Kind
- JupiterArt
- .at
- Kind
- .rivetlings
- Writer
- Kind
- Core
- SaturnSkyFx
- Kind
- MirrorImage
- TippingSlab
- StormLeviathan
- Kind
- Worm
- Art
- net.minecraft.world.level.block.state.BlockState
- net.minecraft.world.level.Level
- net.minecraft.server.level.ServerPlayer
- Kind
- MagicIsland
- Organist
- CraterLeaper
- Kind
- ShieldFx
- org.junit.jupiter.api.Test
- IoTerrain
- net.minecraft.core.BlockPos
- .smooth
- CleopatraGuardian
- net.minecraft.core.particles.SimpleParticleType
- Art
- LanternJelly
- net.minecraft.client.renderer.entity.state.EntityRenderState
- VentKraken
- CatcherLayout
- DriftRock
- NeedleWalker
- net.minecraft.sounds.SoundEvent
- MercuryTerrain
- VenusTerrain
- LightKite
- Floater
- CrustRaft
- SpaceRSJei.java
- Plan
- GasGiant
- Ship
- ElectrolyzerBlockEntity
- .at
- Kind
- net.neoforged.neoforge.registries.DeferredHolder
- com.geckolib.animatable.instance.AnimatableInstanceCache
- SkeletonLayout
- WinchCage
- Rivetling
- SparkTrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- com.llamalad7.mixinextras.injector.wrapoperation.Operation
- .register
- SystemRenderer.java
- ServerGamePacketListenerAccessor.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- CallistoBase.java
- Moth
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.sounds.SoundEvent
- SuitPanel.java
- SulfurMineLayout
- EuropaStationLayout
- net.minecraft.world.entity.EntitySpawnReason
- ShipRenderer.java
- net.minecraft.network.codec.StreamCodec
- RiftSpanner
- FilingSwarm
- SpaceRS
- CinderHoop
- HarbourLayout
- Kind
- DuneSkiff
- JupiterAir
- Swirl
- ServerTests
- LowGravity
- PumpjackBlockEntity
- UranusAir
- CallistoBaseLayout
- Piece
- .of
- Shipyard.java
- net.minecraft.core.Direction
- net.minecraft.network.syncher.EntityDataAccessor
- .at
- NavScreen.java
- Eater
- VenusVolcanoes
- RefineryLayout
- GanymedeTerrain
- CloudStationLayout
- Reentry
- RingTerrain
- Part
- ShipPhysics
- RigidBody
- GeothermalBlockEntity
- .of
- Floater
- LightGoal
- net.neoforged.neoforge.transfer.fluid.FluidResource
- OxygenGeneratorBlockEntity
- org.joml.Vector3d
- net.minecraft.server.level.ServerLevel
- UranusDensity
- CelestialBody
- .fbm
- GanymedeMob
- SphereMap
- ClientShips
- TankerWreckLayout
- .terrainSalts
- Samara
- IceMineLayout
- PlumeColony
- ClientLevelMixin.java
- DiverLayout
- RigBlockEntity
- .at
- org.spongepowered.asm.mixin.Mixin
- EuropaStationLayoutTest
- NoiseBasedChunkGeneratorMixin.java
- UranusBuildsTest
- Jelly
- .at
- .azimuth
- SpokeFx
- UranusSkyFx
- Slinger
- OrganistArm
- Act
- RefineryBlockEntity
- Piece
- VenusSkyFx
- JetpackLayer.java
- .postProcess
- Act
- PolarFilter.java
- MarsCaves
- .height
- SurveyPayload
- PlayerListMixin.java
- .SpaceRSClient
- TitanSkyFx
- HarbourLight.java
- SulfurMineLayoutTest
- .want
- net.minecraft.resources.Identifier
- Act
- FuelTankBlockEntity
- ShipHud
- .height
- ElectrolyzerScreen
- Temperature
- .block
- .toSystem
- .block
- HarbourLayoutTest
- Piece
- org.joml.Quaterniondc
- Burrower
- .bump
- DivingBell
- MachinePayload
- .axis
- .block
- AcidVentBlock
- .kind
- net.minecraft.server.level.ServerPlayer
- .state
- Open
- Content
- ContainerData
- net.neoforged.neoforge.network.handling.IPayloadContext
- CallistoBaseLayoutTest
- ElectrolyzerScreen
- .registerGoals
- Ball
- Nav
- Picture

## God Nodes (most connected - your core abstractions)
1. `Content` - 355 edges
2. `JupiterArt` - 147 edges
3. `Kind` - 119 edges
4. `Ship` - 117 edges
5. `Kind` - 92 edges
6. `Kind` - 91 edges
7. `Kind` - 88 edges
8. `Kind` - 83 edges
9. `SpaceRS` - 82 edges
10. `Kind` - 82 edges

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

## Communities (234 total, 139 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "Bolas"
Cohesion: 0.05
Nodes (7): RingMob, Bolas, Drifter, Helmling, Pilot, ShepherdMoon, SpokeFan

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (96): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+88 more)

### Community 10 - ".at"
Cohesion: 0.07
Nodes (21): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler, EuropaTerrain, Bed (+13 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (51): IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT (+43 more)

### Community 12 - ".rivetlings"
Cohesion: 0.09
Nodes (4): JupiterHazards, RamTest, RingHazards, UranusHazards

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (6): Piece, Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.03
Nodes (58): ListeningPostLayout, Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY (+50 more)

### Community 18 - "SaturnSkyFx"
Cohesion: 0.07
Nodes (4): SaturnSkyFx, Brush, SaturnAir, SaturnAirTest

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 21 - "TippingSlab"
Cohesion: 0.07
Nodes (3): Part, Parted, TippingSlab

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.02
Nodes (27): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, BatteryBlockEntity, CasingBlock, ElectrolyzerBlock (+19 more)

### Community 27 - "net.minecraft.world.level.Level"
Cohesion: 0.04
Nodes (6): AshClump, Ember, LookControl, LookControl, Shard, Seat

### Community 28 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.09
Nodes (3): GantryRenderer, Frame, GantryBlockEntity

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 31 - "Organist"
Cohesion: 0.05
Nodes (4): OrganistRenderer, Organist, Arm, Hand

### Community 32 - "CraterLeaper"
Cohesion: 0.04
Nodes (8): CallistoMob, FrostTick, KnobLurker, Folded, GoHome, MirrorBeetle, Aim, Flee

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (5): ApproachTest, JumpTest, MoonSkyTest, IoTerrainTest, LavaTubeLayoutTest

### Community 36 - "IoTerrain"
Cohesion: 0.09
Nodes (16): IoMob, IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST (+8 more)

### Community 37 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (23): OxygenCandleItem, LightningCollectorBlock, PortBlock, FusionReactorBlock, RefineryBurnerBlock, BlackIceBlock, CatcherConsoleBlock, CleopatraAltarBlock (+15 more)

### Community 38 - ".smooth"
Cohesion: 0.13
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "net.minecraft.core.particles.SimpleParticleType"
Cohesion: 0.06
Nodes (16): DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+8 more)

### Community 41 - "Art"
Cohesion: 0.08
Nodes (21): Piece, FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN (+13 more)

### Community 43 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.08
Nodes (6): BolasRenderer, IslandRenderer, KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 45 - "CatcherLayout"
Cohesion: 0.14
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 47 - "NeedleWalker"
Cohesion: 0.05
Nodes (4): NeedleRenderer, EmberStar, NeedleWalker, Part

### Community 48 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (7): Wisp, Wraith, AuroraWraith, IceSwarmer, Drifter, Spitter, Brood

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "Floater"
Cohesion: 0.04
Nodes (11): JupiterMob, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, GasLeech, DrinkGoal, NearestAttackableTargetGoal<> (+3 more)

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.12
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.10
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "GasGiant"
Cohesion: 0.11
Nodes (3): Heat, GasGiant, SATURN

### Community 58 - "Ship"
Cohesion: 0.09
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "Kind"
Cohesion: 0.07
Nodes (25): Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE, REFINERY (+17 more)

### Community 63 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.03
Nodes (9): CraterLeaper, Satellite, Sinkling, MarsMob, Newt, Weaver, CanyonPiper, Entity (+1 more)

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 69 - "com.llamalad7.mixinextras.injector.wrapoperation.Operation"
Cohesion: 0.19
Nodes (3): AbstractArrowMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 73 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.10
Nodes (5): BaseFireBlockMixin, ChunkGeneratorMixin, ClientChunkCacheMixin, InventoryMenuMixin, Titan

### Community 74 - "CallistoBase.java"
Cohesion: 0.03
Nodes (28): OilField, Piece, AcidGeyserFeature, CallistoBase, CleopatraFeature, CloudStation, EuropaStation, Piece (+20 more)

### Community 75 - "Moth"
Cohesion: 0.07
Nodes (4): Hopper, Leaper, Moth, Roller

### Community 77 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (14): DungeonMob, Guardian, Mite, Shade, Crawler, Lurker, LookAtPlayerGoal, MeleeAttackGoal (+6 more)

### Community 78 - "SuitPanel.java"
Cohesion: 0.10
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (6): DriftRockRenderer, State, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.11
Nodes (8): AssistPayload, EnginePayload, HeatShieldPayload, PilotPayload, RidePayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 86 - "SpaceRS"
Cohesion: 0.02
Nodes (56): MercuryMob, SpaceRS, CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE (+48 more)

### Community 89 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "Swirl"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 94 - "LowGravity"
Cohesion: 0.13
Nodes (4): Leap, LowGravity, LeapTest, LowGravityTest

### Community 96 - "UranusAir"
Cohesion: 0.12
Nodes (9): UranusAir, Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER (+1 more)

### Community 98 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 100 - "Shipyard.java"
Cohesion: 0.08
Nodes (5): BlockItemMixin, ContainerOpenersCounterMixin, LevelExtractorMixin, SoundEngineMixin, Shipyard

### Community 101 - "net.minecraft.core.Direction"
Cohesion: 0.08
Nodes (5): CableBlock, Face, Net, Piece, Piece

### Community 102 - "net.minecraft.network.syncher.EntityDataAccessor"
Cohesion: 0.07
Nodes (5): EuropaMob, EchoHunter, RiftEel, Swimmer, Europa

### Community 104 - "NavScreen.java"
Cohesion: 0.23
Nodes (3): GantryScreen, Cube, GantryPreviewPayload

### Community 105 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 106 - "VenusVolcanoes"
Cohesion: 0.10
Nodes (9): Post, CALLISTO, EUROPA, GANYMEDE, IO, IoVolcanoes, Lump, Vent (+1 more)

### Community 108 - "GanymedeTerrain"
Cohesion: 0.13
Nodes (13): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+5 more)

### Community 110 - "Reentry"
Cohesion: 0.16
Nodes (3): Reentry, Rivets, Seat

### Community 111 - "RingTerrain"
Cohesion: 0.12
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 113 - "ShipPhysics"
Cohesion: 0.07
Nodes (11): GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>, Autopilot, Jump, ShipPhysics, Body, Contact, Engine (+3 more)

### Community 116 - ".of"
Cohesion: 0.07
Nodes (5): GeoRenderProvider, DefaultedGeoModel<>, Container, TankSlots, GeoArmorRendererMixin

### Community 119 - "net.neoforged.neoforge.transfer.fluid.FluidResource"
Cohesion: 0.17
Nodes (3): Tank, FluidStacksResourceHandler, FluidStacksResourceHandler

### Community 121 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (5): RingSky, SystemRenderer, Body, SkyRendererMixin, Approach

### Community 123 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 124 - "CelestialBody"
Cohesion: 0.11
Nodes (4): EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 125 - ".fbm"
Cohesion: 0.11
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 127 - "SphereMap"
Cohesion: 0.14
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 128 - "ClientShips"
Cohesion: 0.14
Nodes (4): ClientShips, Entry, ClientPacketListenerMixin, MinecraftMixin

### Community 138 - ".at"
Cohesion: 0.17
Nodes (4): UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.08
Nodes (10): ChunkMapMixin, IrisMixin, ItemMixin, LevelMixin, MultiPlayerGameModeMixin, PlayerChunkSenderMixin, PlayerMixin, ServerLevelMixin (+2 more)

### Community 145 - ".azimuth"
Cohesion: 0.19
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 149 - "OrganistArm"
Cohesion: 0.31
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 150 - "Act"
Cohesion: 0.13
Nodes (14): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+6 more)

### Community 156 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 158 - "MarsCaves"
Cohesion: 0.21
Nodes (3): MarsCaves, Sampler, MarsCavesTest

### Community 162 - ".SpaceRSClient"
Cohesion: 0.14
Nodes (4): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>

### Community 163 - "TitanSkyFx"
Cohesion: 0.13
Nodes (3): TitanSkyFx, TitanAir, TitanAirTest

### Community 168 - "net.minecraft.resources.Identifier"
Cohesion: 0.03
Nodes (10): SpaceSuitItem, SuitSlot, TankMenu, Slot, BlueprintItem, ElectrolyzerMenu, Slot, NavComputerBlockEntity (+2 more)

### Community 169 - "Act"
Cohesion: 0.29
Nodes (7): Act, LIE, LIFT, LOST, OFF, REST, STRIKE

### Community 171 - "ShipHud"
Cohesion: 0.10
Nodes (3): ShipHud, Air, JumpCost

### Community 180 - "org.joml.Quaterniondc"
Cohesion: 0.17
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 182 - "Burrower"
Cohesion: 0.05
Nodes (5): Burrower, WaterAvoidingRandomStrollGoal, Snail, Strider, LurkGoal

### Community 188 - "MachinePayload"
Cohesion: 0.23
Nodes (3): MachineScreen, MachinePayload, Bar

### Community 199 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.09
Nodes (3): GasScoop, ShipSync, Control

### Community 204 - "Content"
Cohesion: 0.03
Nodes (8): Content, OxygenTankItem, CrudeOilBlock, GeneratorBlockEntity, EngineBlock, CoreSummonerBlock, DustWebBlock, SealBlock

### Community 230 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

## Knowledge Gaps
- **716 isolated node(s):** `RISE`, `REST`, `SCRAPE`, `CHARGE`, `STUCK` (+711 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1550 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **139 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `ServerTests.java`, `Colossus`, `Bolas`, `Core`, `.register`, `net.minecraft.world.entity.Entity`, `MirrorImage`, `TippingSlab`, `StormLeviathan`, `Worm`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.level.Level`, `net.minecraft.server.level.ServerPlayer`, `MagicIsland`, `Organist`, `CraterLeaper`, `net.minecraft.core.BlockPos`, `CleopatraGuardian`, `net.minecraft.core.particles.SimpleParticleType`, `LanternJelly`, `VentKraken`, `DriftRock`, `NeedleWalker`, `net.minecraft.sounds.SoundEvent`, `LightKite`, `Floater`, `CrustRaft`, `SpaceRSClient.java`, `ElectrolyzerBlockEntity`, `net.neoforged.neoforge.registries.DeferredHolder`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `WinchCage`, `Rivetling`, `SparkTrain`, `SystemRenderer.java`, `CallistoBase.java`, `Moth`, `net.minecraft.sounds.SoundEvent`, `SuitPanel.java`, `net.minecraft.world.entity.EntitySpawnReason`, `ShipRenderer.java`, `net.minecraft.network.codec.StreamCodec`, `RiftSpanner`, `FilingSwarm`, `SpaceRS`, `CinderHoop`, `DuneSkiff`, `PumpjackBlockEntity`, `.of`, `net.minecraft.core.Direction`, `net.minecraft.network.syncher.EntityDataAccessor`, `Eater`, `GeothermalBlockEntity`, `.of`, `Floater`, `OxygenGeneratorBlockEntity`, `net.minecraft.server.level.ServerLevel`, `Samara`, `PlumeColony`, `Jelly`, `Slinger`, `RefineryBlockEntity`, `net.minecraft.resources.Identifier`, `FuelTankBlockEntity`, `Burrower`, `DivingBell`, `AcidVentBlock`, `net.minecraft.world.phys.AABB`?**
  _High betweenness centrality (0.179) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Content` (e.g. with `.newTicker()` and `.bell()`) actually correct?**
  _`Content` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `RISE`, `REST`, `SCRAPE` to the rest of the system?**
  _716 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `ServerTests.java`, `CatcherLayout`, `Plan`, `SkeletonLayout`, `RefineryLayout`, `TankerWreckLayout`, `.terrainSalts`, `DiverLayout`, `UranusBuildsTest`, `.postProcess`, `.block`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.09672830725462304 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `net.minecraft.core.BlockPos`, `Plan`, `Kind`, `CallistoBase.java`, `Kind`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._