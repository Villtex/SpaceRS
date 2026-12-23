# Graph Report - SpaceRS  (2026-12-23)

## Corpus Check
- 316 files · ~276,746 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 6002 nodes · 19674 edges · 216 communities (84 shown, 132 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 757 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `dce69200`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Override
- net.minecraft.core.BlockPos
- Kind
- JupiterArt
- .at
- Kind
- Override
- Writer
- Kind
- Core
- net.minecraft.server.level.ServerLevel
- TankSlots
- Ship
- org.joml.Vector3d
- net.minecraft.server.level.ServerPlayer
- Kind
- Override
- Art
- Piece
- Content
- GantryBlockEntity
- Kind
- .SpaceRSClient
- Kind
- KnobLurker
- Kind
- ShieldFx
- org.junit.jupiter.api.Test
- Ground
- net.minecraft.world.level.Level
- .fbm
- CleopatraGuardian
- Layer
- Art
- Override
- net.minecraft.client.renderer.entity.state.EntityRenderState
- VentKraken
- ClientShips
- net.minecraft.sounds.SoundEvent
- NeedleWalker
- OxygenGeneratorBlockEntity
- MercuryTerrain
- VenusTerrain
- LightKite
- .renderOxygen
- net.minecraft.world.phys.Vec3
- SpaceRSJei.java
- Plan
- JovianDensity
- EmberStar
- GeothermalBlockEntity
- .at
- net.minecraft.world.entity.EntityType
- ServerTests
- WinchCage
- IoObservatoryLayout
- ServerGamePacketListenerImplMixin.java
- Floater
- GanymedeTerrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- org.spongepowered.asm.mixin.Mixin
- .get
- ApproachTest
- RiftSpanner
- net.minecraft.util.RandomSource
- com.mojang.serialization.MapCodec
- PlumeColony
- com.mojang.blaze3d.vertex.VertexConsumer
- GasLeech
- SuitPanel.java
- EuropaStationLayout
- net.minecraft.world.damagesource.DamageSource
- ShipRenderer.java
- list
- MachinePayload
- FilingSwarm
- net.minecraft.network.codec.StreamCodec
- CinderHoop
- CloudStationLayout
- IceStationLayout
- net.minecraft.world.entity.LivingEntity
- JupiterAir
- DustStormFx
- .toWorld
- SulfurMineLayout
- SpaceSuitItem.java
- RigBlockEntity.java
- CallistoBaseLayout
- net.minecraft.world.level.levelgen.structure.BoundingBox
- .travel
- Kind
- Piece
- RiftEel
- PhobosTerrain
- GantryScreen
- GeneratorBlockEntity.java
- DeepEater
- RefineryLayout
- SuitSlot
- CableBlock.java
- Part
- RingTerrain
- Shipyard.java
- net.minecraft.world.phys.AABB
- .struck
- SpaceRS.java
- GantryRenderer.java
- PlayerListMixin.java
- net.minecraft.resources.Identifier
- ListeningPostLayoutTest
- net.minecraft.world.level.block.state.properties.BooleanProperty
- SulfurMineLayoutTest
- Pose
- .postProcess
- CelestialBody
- BatteryBlockEntity
- Roller
- .hash
- org.joml.Quaterniondc
- TankerWreckLayout
- FuelTankBlockEntity
- DustParticles.java
- net.minecraft.network.chat.Component
- com.geckolib.animatable.instance.AnimatableInstanceCache
- ListeningPostLayout
- net.minecraft.world.level.block.Block
- DriftRockRenderer.java
- Burrower
- Nav
- org.spongepowered.asm.mixin.injection.Inject
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- Leaper
- Swimmer
- MirrorBeetle
- .azimuth
- EchoHunter
- VentCrab
- MarsDensity
- JetpackLayer.java
- Act
- Ball
- Hopper
- CelestialBody.java
- NoiseBasedChunkGeneratorMixin.java
- HeatShieldBlock
- EngineSound
- .of
- de.spacers.power.Multiblock
- EuropaMob
- IoObservatoryLayoutTest
- ElectrolyzerScreen
- SpokeFx
- TankScreen
- LowGravity
- StationConsoleBlock
- net.minecraft.client.multiplayer.ClientLevel
- SolarPanelBlock
- GantryRenderer
- ShipHud
- GanymedeMob
- Temperature
- .postProcess
- net.neoforged.neoforge.transfer.fluid.FluidResource
- .axis
- ShipSync.java
- net.minecraft.client.particle.SpriteSet
- AcidVentBlock
- .height
- ModernGui
- LightGoal
- WinchBlock.java
- MagmaAltarBlock
- .bump
- Ground
- .want
- GeneratorBlock
- Shard
- GantryBlock
- .at
- .block
- SkyRendererMixin.java
- Cloud
- Blob
- OxygenTankItem
- IoMob
- IoTerrainTest
- CrudeOilBlock.java
- Kind

## God Nodes (most connected - your core abstractions)
1. `Content` - 279 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 80 edges
4. `Kind` - 74 edges
5. `Kind` - 73 edges
6. `VentKraken` - 71 edges
7. `Kind` - 68 edges
8. `Kind` - 64 edges
9. `NavScreen` - 64 edges
10. `Kind` - 58 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `JetpackItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/JetpackItem.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `CraterLeaper`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CallistoMob.java

## Import Cycles
- None detected.

## Communities (216 total, 132 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (12): Brood, FrostEater, Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray (+4 more)

### Community 4 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (7): RigBlock, LightningCollectorBlock, Multiblock, BlockEntity, CoreSummonerBlock, DustWebBlock, SealBlock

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

### Community 12 - "Override"
Cohesion: 0.06
Nodes (7): Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 18 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.11
Nodes (5): GasScoop, IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 20 - "Ship"
Cohesion: 0.10
Nodes (3): Jump, Ship, ShipyardData

### Community 21 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (6): SystemRenderer, Body, RingMap, SphereMap, OrbitTest, SphereMapTest

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "Override"
Cohesion: 0.07
Nodes (4): Crawler, Drifter, Newt, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "Piece"
Cohesion: 0.07
Nodes (3): Piece, Piece, Piece

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - ".SpaceRSClient"
Cohesion: 0.10
Nodes (6): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 31 - "Kind"
Cohesion: 0.13
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 32 - "KnobLurker"
Cohesion: 0.08
Nodes (4): FrostTick, KnobLurker, Folded, GoHome

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (8): LeapTest, JumpTest, MoonSkyTest, RingMapTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MarsCavesTest

### Community 36 - "Ground"
Cohesion: 0.18
Nodes (11): Ground, BASALT, CLIFF, CRUST, FROST, HOT, LAVA, ORANGE (+3 more)

### Community 37 - "net.minecraft.world.level.Level"
Cohesion: 0.06
Nodes (8): OxygenCandleItem, Slot, Slot, PortBlock, FuelTankBlock, CleopatraAltarBlock, KrakenAltarBlock, StormAltarBlock

### Community 38 - ".fbm"
Cohesion: 0.09
Nodes (7): IoTerrain, Column, Mountain, Patera, MarsCaves, MarsTerrain, Volcano

### Community 40 - "Layer"
Cohesion: 0.12
Nodes (10): LavaParticles, Fountain, Gas, Puff, Layer, AMMONIA, BROWN, FLOOR (+2 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.10
Nodes (6): KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, SlingerRenderer, SpannerRenderer

### Community 44 - "VentKraken"
Cohesion: 0.06
Nodes (3): VentKraken, Arm, Part

### Community 45 - "ClientShips"
Cohesion: 0.11
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 46 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.05
Nodes (7): WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider, LurkGoal

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.15
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.17
Nodes (3): Plan, LightningStationLayout, JupiterBuildsTest

### Community 57 - "JovianDensity"
Cohesion: 0.14
Nodes (7): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.10
Nodes (3): DungeonMob, PhobosMob, VenusMob

### Community 62 - "ServerTests"
Cohesion: 0.11
Nodes (3): MothTests, ServerTests, Test

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.10
Nodes (7): GeoRenderProvider, DefaultedGeoModel<>, AbstractArrowMixin, ClientPacketListenerMixin, GeoArmorRendererMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 67 - "GanymedeTerrain"
Cohesion: 0.22
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 69 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.09
Nodes (8): ContainerOpenersCounterMixin, InventoryMenuMixin, IrisMixin, LevelExtractorMixin, LevelMixin, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, SoundEngineMixin

### Community 73 - "net.minecraft.util.RandomSource"
Cohesion: 0.08
Nodes (8): Piece, AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, KrakenAltarFeature, MagmaChamberFeature, MonolithFeature

### Community 74 - "com.mojang.serialization.MapCodec"
Cohesion: 0.06
Nodes (17): OilField, CallistoBase, CloudStation, Rule, EuropaStation, FreighterWreck, IceStation, IoObservatory (+9 more)

### Community 77 - "GasLeech"
Cohesion: 0.11
Nodes (3): GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 78 - "SuitPanel.java"
Cohesion: 0.12
Nodes (3): SuitPanel, AvatarRenderStateModifier, Tab

### Community 81 - "net.minecraft.world.damagesource.DamageSource"
Cohesion: 0.09
Nodes (3): Part, Parted, TippingSlab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "list"
Cohesion: 0.05
Nodes (4): SpaceRS, Europa, SaturnRings, Spokes

### Community 86 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.07
Nodes (12): Open, SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload (+4 more)

### Community 91 - "JupiterAir"
Cohesion: 0.10
Nodes (3): JupiterSkyFx, JupiterAir, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.16
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - ".toWorld"
Cohesion: 0.09
Nodes (5): Seat, ShipSync, Ride, Control, Move

### Community 96 - "RigBlockEntity.java"
Cohesion: 0.04
Nodes (6): RefineryBlockEntity, RigBlockEntity, SimpleEnergyHandler, ElectrolyzerBlockEntity, Bar, HeatShieldBlockEntity

### Community 98 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.07
Nodes (4): Piece, Piece, Piece, Piece

### Community 100 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 101 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 106 - "DeepEater"
Cohesion: 0.04
Nodes (10): JupiterMob, AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, Hunter (+2 more)

### Community 109 - "CableBlock.java"
Cohesion: 0.12
Nodes (3): CableBlock, Face, Net

### Community 111 - "RingTerrain"
Cohesion: 0.07
Nodes (6): DriftRock, RingTerrain, Body, Moon, Rock, RingTerrainTest

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.08
Nodes (9): Autopilot, RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts (+1 more)

### Community 114 - ".struck"
Cohesion: 0.13
Nodes (3): JupiterHazards, Reentry, RingHazards

### Community 115 - "SpaceRS.java"
Cohesion: 0.03
Nodes (35): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+27 more)

### Community 118 - "net.minecraft.resources.Identifier"
Cohesion: 0.10
Nodes (5): TankMenu, ElectrolyzerMenu, NavComputerBlockEntity, NavMenu, ContainerData

### Community 120 - "net.minecraft.world.level.block.state.properties.BooleanProperty"
Cohesion: 0.10
Nodes (4): ElectrolyzerBlock, FusionReactorBlock, SeafloorRockBlock, SeleniteBlock

### Community 124 - "CelestialBody"
Cohesion: 0.11
Nodes (5): Heat, EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 131 - "DustParticles.java"
Cohesion: 0.22
Nodes (3): DustParticles, Grain, Spoke

### Community 133 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.04
Nodes (7): CraterLeaper, LanternJelly, MarsMob, Weaver, Entity, JumpDriveBlockEntity, Entity

### Community 135 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (8): OilSlickBlock, CockpitBlock, GantryRailBlock, JumpDriveBlock, NavComputerBlock, BustBlock, CoreTrophyBlock, SonarBlock

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.09
Nodes (8): ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, ItemMixin, PlayerChunkSenderMixin, PlayerMixin, ServerLevelMixin, WorldBorderMixin

### Community 144 - "MirrorBeetle"
Cohesion: 0.09
Nodes (4): CallistoMob, MirrorBeetle, Aim, Flee

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 148 - "MarsDensity"
Cohesion: 0.23
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 159 - "de.spacers.power.Multiblock"
Cohesion: 0.09
Nodes (3): SurveyScreen, PumpjackBlockEntity, SeismicBlockEntity

### Community 167 - "StationConsoleBlock"
Cohesion: 0.06
Nodes (11): CraneConsoleBlock, DirectionFinderBlock, Post, CALLISTO, EUROPA, GANYMEDE, IO, SeismographBlock (+3 more)

### Community 176 - "net.neoforged.neoforge.transfer.fluid.FluidResource"
Cohesion: 0.14
Nodes (3): Tank, FluidStacksResourceHandler, EngineBlock

### Community 180 - "AcidVentBlock"
Cohesion: 0.10
Nodes (3): CasingBlock, RefineryBurnerBlock, AcidVentBlock

### Community 190 - "Ground"
Cohesion: 0.25
Nodes (8): Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH, Point

### Community 209 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

## Knowledge Gaps
- **500 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+495 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1129 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **132 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `net.minecraft.core.Direction`, `Override`, `net.minecraft.core.BlockPos`, `Override`, `Core`, `.register`, `JupiterMob.java`, `TankSlots`, `net.minecraft.server.level.ServerPlayer`, `Override`, `GantryBlockEntity`, `KnobLurker`, `net.minecraft.world.level.Level`, `CleopatraGuardian`, `Override`, `net.minecraft.client.renderer.entity.state.EntityRenderState`, `VentKraken`, `net.minecraft.sounds.SoundEvent`, `NeedleWalker`, `LightKite`, `net.minecraft.world.phys.Vec3`, `SpaceRSClient.java`, `EmberStar`, `net.minecraft.world.entity.EntityType`, `WinchCage`, `Floater`, `.get`, `RiftSpanner`, `net.minecraft.util.RandomSource`, `com.mojang.serialization.MapCodec`, `PlumeColony`, `GasLeech`, `SuitPanel.java`, `net.minecraft.world.damagesource.DamageSource`, `list`, `FilingSwarm`, `CinderHoop`, `net.minecraft.world.entity.LivingEntity`, `SpaceSuitItem.java`, `RigBlockEntity.java`, `RiftEel`, `GeneratorBlockEntity.java`, `DeepEater`, `RingTerrain`, `SpaceRS.java`, `GantryRenderer.java`, `net.minecraft.resources.Identifier`, `net.minecraft.world.level.block.state.properties.BooleanProperty`, `Roller`, `DustParticles.java`, `net.minecraft.network.chat.Component`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.world.level.block.Block`, `DriftRockRenderer.java`, `Burrower`, `MirrorBeetle`, `EchoHunter`, `VentCrab`, `Hopper`, `HeatShieldBlock`, `de.spacers.power.Multiblock`, `StationConsoleBlock`, `net.neoforged.neoforge.transfer.fluid.FluidResource`, `AcidVentBlock`, `WinchBlock.java`, `GantryBlock`, `CrudeOilBlock.java`?**
  _High betweenness centrality (0.150) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _500 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `StormLeviathan` connect `net.minecraft.server.level.ServerPlayer` to `net.minecraft.core.BlockPos`, `JupiterMob.java`, `Content`, `net.minecraft.world.level.Level`, `net.minecraft.world.phys.Vec3`, `com.geckolib.animatable.instance.AnimatableInstanceCache`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `net.minecraft.core.Direction` be split into smaller, more focused modules?**
  _Cohesion score 0.14172494172494174 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `Piece`, `Kind`, `Plan`, `IoObservatoryLayout`, `RefineryLayout`, `.hash`, `TankerWreckLayout`, `.block`?**
  _High betweenness centrality (0.023) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.10409745293466224 - nodes in this community are weakly interconnected._