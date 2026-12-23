# Graph Report - SpaceRS  (2026-12-23)

## Corpus Check
- 304 files · ~270,053 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 5869 nodes · 19118 edges · 204 communities (82 shown, 122 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 731 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `550ce5f6`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- CallistoBase.java
- Colossus
- Override
- net.minecraft.core.component.DataComponentGetter
- Kind
- JupiterArt
- .at
- Kind
- DungeonMob
- Writer
- Kind
- Core
- net.minecraft.world.entity.Entity
- VenusVolcanoes
- TankSlots.java
- Shipyard
- org.joml.Vector3d
- net.minecraft.server.level.ServerPlayer
- Kind
- Override
- Art
- Content
- GantryBlockEntity
- Kind
- .SpaceRSClient
- Kind
- KnobLurker
- Kind
- ShieldFx
- org.junit.jupiter.api.Test
- .fbm
- net.minecraft.world.entity.player.Player
- .smooth
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- LivelyRenderer.java
- VentKraken
- ClientShips
- Override
- NeedleWalker
- OxygenGeneratorBlockEntity
- MercuryTerrain
- VenusTerrain
- LightKite
- .temperature
- net.minecraft.world.phys.Vec3
- SpaceRSJei.java
- Plan
- JovianDensity
- EmberStar
- GeothermalBlockEntity
- .at
- VenusMob
- ServerTests
- WinchCage
- IoObservatoryLayout
- ServerGamePacketListenerImplMixin.java
- net.minecraft.sounds.SoundEvent
- GanymedeTerrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- org.spongepowered.asm.mixin.Mixin
- .register
- ApproachTest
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
- GantryBlockEntity.java
- MachinePayload
- FilingSwarm
- net.minecraft.network.codec.StreamCodec
- CinderHoop
- CloudStationLayout
- IceStationLayout
- net.minecraft.world.level.Level
- JupiterAir
- .wind
- Ship
- SpaceSuitItem.java
- ElectrolyzerBlockEntity
- CallistoBaseLayout
- RigBlockEntity
- Part
- .height
- net.minecraft.core.Direction
- RiftEel
- PhobosTerrain
- GantryScreen
- GeneratorBlockEntity
- DeepEater
- RefineryLayout
- .of
- CableBlock.java
- Part
- RingTerrain
- Shipyard.java
- ShipPhysics
- net.minecraft.server.level.ServerLevel
- com.mojang.serialization.MapCodec
- GantryRenderer.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.world.entity.player.Inventory
- ListeningPostLayoutTest
- RigidBody
- SulfurMineLayoutTest
- Pose
- Post
- CelestialBody
- CraterLeaper
- Roller
- .hash
- org.joml.Quaterniondc
- TankerWreckLayout
- FuelTankBlockEntity
- Eater
- .get
- LanternJelly
- ListeningPostLayout
- net.minecraft.core.BlockPos
- SurveyScreen.java
- Burrower
- Nav
- org.spongepowered.asm.mixin.injection.Inject
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- .speed
- LookAtPlayerGoal
- .azimuth
- EchoHunter
- VentCrab
- MarsDensity
- Slinger
- Act
- Ball
- Hopper
- CelestialBody.java
- NoiseBasedChunkGeneratorMixin.java
- PhobosDensity
- EngineSound
- AssistPayload
- PumpjackBlockEntity
- EuropaMob
- IoObservatoryLayoutTest
- ElectrolyzerScreen
- Seat
- SulfurMineLayout
- .terrainSalts
- .jumpStrength
- CraneConsoleBlock.java
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- Part
- net.minecraft.world.phys.AABB
- ShipHud
- GanymedeMob
- LurkGoal
- RefineryBlockEntity.java
- net.minecraft.world.level.material.Fluid
- .axis
- ServerGamePacketListenerAccessor.java
- Strider
- AcidVentBlock.java
- .height
- ModernGui
- LightGoal
- IoMob
- Open
- MagmaAltarBlock
- .bump
- Ground
- RingTerrainTest
- Sampler
- MothTests
- GantryStartPayload
- .LivelyRenderer
- .stillValid

## God Nodes (most connected - your core abstractions)
1. `Content` - 269 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 77 edges
4. `VentKraken` - 75 edges
5. `Kind` - 74 edges
6. `Kind` - 73 edges
7. `Kind` - 68 edges
8. `NavScreen` - 64 edges
9. `Kind` - 64 edges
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

## Communities (204 total, 122 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "CallistoBase.java"
Cohesion: 0.04
Nodes (16): OilField, CallistoBase, CloudStation, EuropaStation, Piece, FreighterWreck, IceStation, IoObservatory (+8 more)

### Community 2 - "Colossus"
Cohesion: 0.06
Nodes (12): Colossus, Ember, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA (+4 more)

### Community 3 - "Override"
Cohesion: 0.04
Nodes (10): Brood, FrostEater, Jelly, Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray, Runner (+2 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - ".at"
Cohesion: 0.10
Nodes (16): Sampler, EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice (+8 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (49): Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT, BED_HEAD (+41 more)

### Community 12 - "DungeonMob"
Cohesion: 0.07
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 18 - "VenusVolcanoes"
Cohesion: 0.16
Nodes (4): IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 21 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (5): RingSky, SystemRenderer, Body, RingMap, RingMapTest

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 27 - "Content"
Cohesion: 0.02
Nodes (7): Content, CrudeOilBlock, CleopatraAltarBlock, KrakenAltarBlock, Mars, StormAltarBlock, WinchBlock

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - ".SpaceRSClient"
Cohesion: 0.13
Nodes (3): GantryHologram, Holo, VenusSkyFx

### Community 31 - "Kind"
Cohesion: 0.22
Nodes (6): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK

### Community 32 - "KnobLurker"
Cohesion: 0.12
Nodes (3): KnobLurker, Folded, GoHome

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.20
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 36 - ".fbm"
Cohesion: 0.10
Nodes (16): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+8 more)

### Community 37 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.07
Nodes (6): OxygenCandleItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock, FuelTankBlock, DirectionFinderBlock

### Community 38 - ".smooth"
Cohesion: 0.13
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 39 - "CleopatraGuardian"
Cohesion: 0.08
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.07
Nodes (17): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Gas (+9 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 43 - "LivelyRenderer.java"
Cohesion: 0.08
Nodes (6): KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, SlingerRenderer, SpannerRenderer

### Community 44 - "VentKraken"
Cohesion: 0.06
Nodes (7): VentKraken, Arm, Kind, CLAW, CLUB, LURE, SHOVEL

### Community 45 - "ClientShips"
Cohesion: 0.20
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - ".temperature"
Cohesion: 0.15
Nodes (3): Air, Heat, Temperature

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.13
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.13
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "JovianDensity"
Cohesion: 0.18
Nodes (7): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "VenusMob"
Cohesion: 0.09
Nodes (5): MarsMob, MercuryMob, PhobosMob, Leaper, VenusMob

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.14
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.05
Nodes (5): FrostTick, AuroraWraith, Floater, IceSwarmer, Sinkling

### Community 67 - "GanymedeTerrain"
Cohesion: 0.22
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 69 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.09
Nodes (10): ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, GeoArmorRendererMixin, InventoryMenuMixin, LevelExtractorMixin, LevelMixin, SkyRendererMixin, SoundEngineMixin (+2 more)

### Community 73 - "net.minecraft.util.RandomSource"
Cohesion: 0.05
Nodes (14): Piece, AcidGeyserFeature, CleopatraFeature, Frame, Piece, Piece, HoarfrostFeature, HollowSnailFeature (+6 more)

### Community 74 - "SphereMap"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 77 - "JupiterMob"
Cohesion: 0.09
Nodes (4): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "GantryBlockEntity.java"
Cohesion: 0.04
Nodes (3): SpaceRS, Europa, Jupiter

### Community 84 - "MachinePayload"
Cohesion: 0.22
Nodes (3): MachineScreen, MachinePayload, Bar

### Community 86 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.10
Nodes (8): SurveyPayload, EnginePayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, RidePayload, ShipsPayload, TransitionPayload

### Community 91 - "JupiterAir"
Cohesion: 0.11
Nodes (3): JupiterSkyFx, JupiterAir, JupiterAirTest

### Community 92 - ".wind"
Cohesion: 0.14
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - "Ship"
Cohesion: 0.10
Nodes (5): JupiterHazards, Reentry, Ship, Ride, Move

### Community 95 - "SpaceSuitItem.java"
Cohesion: 0.06
Nodes (6): OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, ItemMixin, BlueprintItem

### Community 101 - "net.minecraft.core.Direction"
Cohesion: 0.08
Nodes (6): Multiblock, HeatShieldBlockEntity, Piece, Site, BASE, OUTPOST

### Community 106 - "DeepEater"
Cohesion: 0.07
Nodes (4): DeepEater, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomFlyingGoal, Hunter

### Community 109 - "CableBlock.java"
Cohesion: 0.09
Nodes (4): BatteryBlockEntity, CableBlock, Face, Net

### Community 111 - "RingTerrain"
Cohesion: 0.13
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 113 - "ShipPhysics"
Cohesion: 0.09
Nodes (6): Jump, ShipPhysics, Body, Contact, Hull, Parts

### Community 114 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.16
Nodes (3): Flier, Hull, LightningEel

### Community 115 - "com.mojang.serialization.MapCodec"
Cohesion: 0.04
Nodes (24): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID (+16 more)

### Community 116 - "GantryRenderer.java"
Cohesion: 0.15
Nodes (3): ElectrolyzerRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>

### Community 117 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.15
Nodes (4): ClientLevelMixin, ParticleMixin, PlayerListMixin, ServerLevelMixin

### Community 118 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.12
Nodes (4): TankMenu, ElectrolyzerMenu, NavMenu, ContainerData

### Community 123 - "Post"
Cohesion: 0.20
Nodes (5): Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 124 - "CelestialBody"
Cohesion: 0.13
Nodes (4): Autopilot, CelestialBody, Look, Space

### Community 125 - "CraterLeaper"
Cohesion: 0.10
Nodes (3): CallistoMob, CraterLeaper, MirrorBeetle

### Community 128 - "org.joml.Quaterniondc"
Cohesion: 0.17
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 135 - "net.minecraft.core.BlockPos"
Cohesion: 0.02
Nodes (32): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, LightningCollectorBlock (+24 more)

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.09
Nodes (5): ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, PlayerChunkSenderMixin, PlayerMixin

### Community 144 - "LookAtPlayerGoal"
Cohesion: 0.12
Nodes (3): Aim, Flee, LookAtPlayerGoal

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 148 - "MarsDensity"
Cohesion: 0.13
Nodes (9): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+1 more)

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 156 - "PhobosDensity"
Cohesion: 0.25
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 167 - "CraneConsoleBlock.java"
Cohesion: 0.10
Nodes (4): CraneConsoleBlock, Piece, StationConsoleBlock, StationMachineBlockEntity

### Community 168 - "net.minecraft.world.level.levelgen.densityfunction.DensitySampler"
Cohesion: 0.19
Nodes (3): Sampler, Sampler, Sampler

### Community 171 - "ShipHud"
Cohesion: 0.14
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 190 - "Ground"
Cohesion: 0.25
Nodes (8): Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH, Point

## Knowledge Gaps
- **500 isolated node(s):** `RINGS_SOLID`, `RINGS_BLOCK`, `ACCENT`, `AIR`, `BARREL` (+495 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1108 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **122 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `CallistoBase.java`, `Override`, `DungeonMob`, `Core`, `.register`, `net.minecraft.world.entity.Entity`, `TankSlots.java`, `net.minecraft.server.level.ServerPlayer`, `Override`, `GantryBlockEntity`, `KnobLurker`, `net.minecraft.world.entity.player.Player`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `LivelyRenderer.java`, `VentKraken`, `Override`, `NeedleWalker`, `LightKite`, `net.minecraft.world.phys.Vec3`, `SpaceRSClient.java`, `EmberStar`, `VenusMob`, `WinchCage`, `net.minecraft.sounds.SoundEvent`, `RiftSpanner`, `net.minecraft.util.RandomSource`, `PlumeColony`, `JupiterMob`, `TippingSlab`, `GantryBlockEntity.java`, `FilingSwarm`, `CinderHoop`, `net.minecraft.world.level.Level`, `SpaceSuitItem.java`, `RiftEel`, `DeepEater`, `net.minecraft.server.level.ServerLevel`, `com.mojang.serialization.MapCodec`, `GantryRenderer.java`, `net.minecraft.world.entity.player.Inventory`, `CraterLeaper`, `Roller`, `Eater`, `LanternJelly`, `net.minecraft.core.BlockPos`, `Burrower`, `EchoHunter`, `VentCrab`, `Slinger`, `Hopper`, `ElectrolyzerScreen`, `CraneConsoleBlock.java`, `net.minecraft.world.level.material.Fluid`, `Strider`, `AcidVentBlock.java`?**
  _High betweenness centrality (0.138) - this node is a cross-community bridge._
- **What connects `RINGS_SOLID`, `RINGS_BLOCK`, `ACCENT` to the rest of the system?**
  _500 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `CallistoBase.java`, `org.junit.jupiter.api.Test`, `net.minecraft.util.RandomSource`, `.inside`, `SulfurMineLayoutTest`, `SulfurMineLayout`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `CallistoBase.java` be split into smaller, more focused modules?**
  _Cohesion score 0.03806672369546621 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `EuropaStationLayout`, `EuropaStationLayoutTest`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.061507936507936505 - nodes in this community are weakly interconnected._