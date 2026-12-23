# Graph Report - SpaceRS  (2026-12-23)

## Corpus Check
- 323 files · ~291,092 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 6257 nodes · 20562 edges · 207 communities (98 shown, 109 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 786 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `85da7391`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Override
- Bolas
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
- Kind
- net.minecraft.world.phys.AABB
- SphereMap
- net.minecraft.server.level.ServerPlayer
- Kind
- net.minecraft.sounds.SoundEvent
- Art
- .postProcess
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
- net.minecraft.world.entity.player.Player
- .fbm
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- net.minecraft.client.renderer.entity.state.EntityRenderState
- VentKraken
- org.spongepowered.asm.mixin.injection.Inject
- Override
- NeedleWalker
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- MercuryTerrain
- VenusTerrain
- LightKite
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- net.minecraft.world.phys.Vec3
- SpaceRSJei.java
- Plan
- JovianDensity
- EmberStar
- GeothermalBlockEntity
- .at
- net.minecraft.world.level.Level
- ServerTests.java
- WinchCage
- IoObservatoryLayout
- Shipyard.java
- Floater
- GanymedeTerrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- org.spongepowered.asm.mixin.Mixin
- .register
- .registerGoals
- RiftSpanner
- net.minecraft.util.RandomSource
- com.mojang.serialization.MapCodec
- PlumeColony
- com.mojang.blaze3d.vertex.VertexConsumer
- JupiterMob
- TankScreen.java
- ClientShips
- EuropaStationLayout
- net.minecraft.world.damagesource.DamageSource
- ShipRenderer.java
- org.jspecify.annotations.Nullable
- .get
- FilingSwarm
- SpaceRS.java
- CinderHoop
- CloudStationLayout
- IceStationLayout
- AshClump
- JupiterAir
- DustStormFx
- Seat
- SulfurMineLayout
- net.minecraft.network.chat.Component
- net.minecraft.world.level.storage.ValueInput
- CallistoBaseLayout
- net.minecraft.world.level.levelgen.structure.BoundingBox
- .of
- .postProcess
- net.minecraft.core.Direction
- RiftEel
- PhobosTerrain
- GantryScreen
- Eater
- DeepEater
- RefineryLayout
- EuropaDensity
- CableBlock.java
- Part
- RingTerrain
- net.minecraft.server.level.ServerLevel
- org.joml.Vector3d
- RingHazards.java
- identifier
- GantryRenderer.java
- PlayerListMixin.java
- net.minecraft.resources.Identifier
- ListeningPostLayoutTest
- IceMineLayout
- SulfurMineLayoutTest
- Ship
- .postProcess
- CelestialBody
- Runner
- Roller
- .hash
- EntityMixin.java
- TankerWreckLayout
- FuelTankBlockEntity
- SystemRenderer.java
- RingDensity
- LanternJelly
- ListeningPostLayout
- net.minecraft.core.BlockPos
- DriftRockRenderer.java
- VenusMob
- FrostEater
- ClientChunkCacheMixin.java
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- .speed
- Slinger
- MirrorBeetle
- .azimuth
- net.minecraft.network.syncher.EntityDataAccessor
- VentCrab
- MarsDensity
- Part
- Act
- Ball
- Hopper
- NearTubeFilter.java
- NoiseBasedChunkGeneratorMixin.java
- .SpaceRS
- HeatShieldBlock
- EngineSound
- CallistoDensity
- SurveyScreen.java
- TankMenu.java
- IoObservatoryLayoutTest
- ElectrolyzerScreen.java
- .weightless
- Post
- LowGravity
- StationMachineBlockEntity
- .toSystem
- .block
- .drag
- ShipHud
- GanymedeMob
- Temperature
- net.minecraft.nbt.CompoundTag
- MultiPlayerGameModeMixin.java
- .axis
- ShipSync.java
- DrinkGoal
- .newBlockEntity
- ModernGui
- LightGoal
- com.geckolib.renderer.base.GeoRenderState
- Picture
- .bump
- Ground
- .want
- .at
- .block
- SystemRenderer
- OxygenTankItem
- IoMob
- Kind

## God Nodes (most connected - your core abstractions)
1. `Content` - 291 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 80 edges
4. `Kind` - 74 edges
5. `Kind` - 73 edges
6. `VentKraken` - 71 edges
7. `Kind` - 68 edges
8. `Kind` - 67 edges
9. `Kind` - 64 edges
10. `NavScreen` - 64 edges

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

## Communities (207 total, 109 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 2 - "Colossus"
Cohesion: 0.06
Nodes (12): Colossus, Ember, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA (+4 more)

### Community 3 - "Override"
Cohesion: 0.07
Nodes (4): Jelly, Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, Ray

### Community 4 - "Bolas"
Cohesion: 0.06
Nodes (7): RingMob, Bolas, Drifter, Helmling, Pilot, ShepherdMoon, SpokeFan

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
Cohesion: 0.09
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 17 - "net.minecraft.world.entity.Entity"
Cohesion: 0.06
Nodes (3): MercuryMob, Strider, Europa

### Community 18 - "VenusVolcanoes"
Cohesion: 0.15
Nodes (4): IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 21 - "SphereMap"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (5): Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - ".SpaceRSClient"
Cohesion: 0.16
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, VenusSkyFx

### Community 31 - "Kind"
Cohesion: 0.13
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 32 - "CraterLeaper"
Cohesion: 0.06
Nodes (6): CallistoMob, CraterLeaper, FrostTick, KnobLurker, Folded, GoHome

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.21
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (8): LeapTest, ApproachTest, JumpTest, NavTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MagmaChamberTest

### Community 36 - ".at"
Cohesion: 0.09
Nodes (18): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+10 more)

### Community 37 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.03
Nodes (18): OxygenCandleItem, OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, GantryBlock (+10 more)

### Community 38 - ".fbm"
Cohesion: 0.11
Nodes (5): MarsCaves, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 39 - "CleopatraGuardian"
Cohesion: 0.08
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.07
Nodes (18): DustParticles, Cloud, Grain, Spoke, Swirl, LavaParticles, Blob, Fountain (+10 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.08
Nodes (8): BolasRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, SlingerRenderer, SpannerRenderer, WinchCageRenderer

### Community 45 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (6): ChunkGeneratorMixin, ClientLevelMixin, LevelMixin, MinecraftMixin, ParticleMixin, ServerLevelMixin

### Community 46 - "Override"
Cohesion: 0.06
Nodes (5): Burrower, WaterAvoidingRandomStrollGoal, Snail, Spitter, LurkGoal

### Community 48 - "net.minecraft.world.level.levelgen.densityfunction.DensitySampler"
Cohesion: 0.09
Nodes (14): CraterDensity, INSTANCE, POLE, Sampler, MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler (+6 more)

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable"
Cohesion: 0.09
Nodes (5): BlockItemMixin, IrisMixin, ItemMixin, PlayerMixin, WorldBorderMixin

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.05
Nodes (7): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step, PumpjackBlockEntity, SeismicBlockEntity, ElectrolyzerBlockEntity

### Community 56 - "Plan"
Cohesion: 0.17
Nodes (3): Plan, LightningStationLayout, JupiterBuildsTest

### Community 57 - "JovianDensity"
Cohesion: 0.09
Nodes (10): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, GanymedeRule, IO_GROUND, IO_HEIGHT, IO_REGION (+2 more)

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "net.minecraft.world.level.Level"
Cohesion: 0.03
Nodes (5): LookControl, MarsMob, LookControl, Multiblock, Mars

### Community 62 - "ServerTests.java"
Cohesion: 0.06
Nodes (3): MothTests, ServerTests, Test

### Community 65 - "Shipyard.java"
Cohesion: 0.15
Nodes (3): AbstractArrowMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 67 - "GanymedeTerrain"
Cohesion: 0.20
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 69 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.17
Nodes (5): ContainerOpenersCounterMixin, InventoryMenuMixin, LevelExtractorMixin, ServerPlayerGameModeMixin, SoundEngineMixin

### Community 71 - ".registerGoals"
Cohesion: 0.13
Nodes (6): NearestAttackableTargetGoal<>, LookAtPlayerGoal, MeleeAttackGoal, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomStrollGoal

### Community 73 - "net.minecraft.util.RandomSource"
Cohesion: 0.08
Nodes (9): Piece, AcidGeyserFeature, CleopatraFeature, Piece, HoarfrostFeature, HollowSnailFeature, KrakenAltarFeature, MagmaChamberFeature (+1 more)

### Community 74 - "com.mojang.serialization.MapCodec"
Cohesion: 0.08
Nodes (13): OilField, CallistoBase, CloudStation, EuropaStation, FreighterWreck, IceMine, IceStation, IoObservatory (+5 more)

### Community 77 - "JupiterMob"
Cohesion: 0.11
Nodes (3): JupiterMob, GasLeech, Sinkling

### Community 78 - "TankScreen.java"
Cohesion: 0.05
Nodes (9): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab, GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, TankSlots (+1 more)

### Community 79 - "ClientShips"
Cohesion: 0.16
Nodes (3): ClientShips, Entry, ClientPacketListenerMixin

### Community 81 - "net.minecraft.world.damagesource.DamageSource"
Cohesion: 0.07
Nodes (3): Part, Parted, TippingSlab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 86 - "SpaceRS.java"
Cohesion: 0.06
Nodes (12): SurveyPayload, MachinePayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload (+4 more)

### Community 91 - "JupiterAir"
Cohesion: 0.10
Nodes (3): JupiterSkyFx, JupiterAir, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 95 - "net.minecraft.network.chat.Component"
Cohesion: 0.07
Nodes (4): Tank, SpaceSuitItem, FluidStacksResourceHandler, BlueprintItem

### Community 96 - "net.minecraft.world.level.storage.ValueInput"
Cohesion: 0.03
Nodes (9): OxygenGeneratorBlockEntity, GeneratorBlockEntity, RefineryBlockEntity, RigBlockEntity, SimpleEnergyHandler, BatteryBlockEntity, EngineBlock, HeatShieldBlockEntity (+1 more)

### Community 98 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.09
Nodes (3): Piece, Piece, Piece

### Community 99 - ".of"
Cohesion: 0.09
Nodes (4): Air, JetpackItem, Container, Weightless

### Community 101 - "net.minecraft.core.Direction"
Cohesion: 0.11
Nodes (5): Piece, Site, BASE, OUTPOST, Piece

### Community 102 - "RiftEel"
Cohesion: 0.11
Nodes (3): EuropaMob, RiftEel, Swimmer

### Community 103 - "PhobosTerrain"
Cohesion: 0.12
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 106 - "DeepEater"
Cohesion: 0.04
Nodes (9): AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, Hunter, IceSwarmer (+1 more)

### Community 108 - "EuropaDensity"
Cohesion: 0.13
Nodes (7): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Rule, Sampler

### Community 109 - "CableBlock.java"
Cohesion: 0.12
Nodes (3): CableBlock, Face, Net

### Community 111 - "RingTerrain"
Cohesion: 0.12
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 112 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.08
Nodes (3): RamTest, Shipyard, DriftRock

### Community 113 - "org.joml.Vector3d"
Cohesion: 0.06
Nodes (10): Approach, Autopilot, JumpCost, RigidBody, ShipPhysics, Body, Contact, Engine (+2 more)

### Community 114 - "RingHazards.java"
Cohesion: 0.14
Nodes (3): JupiterHazards, Reentry, RingHazards

### Community 115 - "identifier"
Cohesion: 0.10
Nodes (6): RuleEvaluator, RuleEvaluator, VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

### Community 116 - "GantryRenderer.java"
Cohesion: 0.11
Nodes (3): ElectrolyzerRenderer, GantryRenderer, Frame

### Community 118 - "net.minecraft.resources.Identifier"
Cohesion: 0.08
Nodes (5): ElectrolyzerMenu, Slot, NavComputerBlockEntity, NavMenu, ContainerData

### Community 122 - "Ship"
Cohesion: 0.09
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 124 - "CelestialBody"
Cohesion: 0.11
Nodes (4): EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 128 - "EntityMixin.java"
Cohesion: 0.15
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 132 - "RingDensity"
Cohesion: 0.16
Nodes (5): RingDensity, RINGS_BLOCK, RINGS_SOLID, Rule, Sampler

### Community 135 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (22): CrudeOilBlock, OilSlickBlock, RigBlock, CasingBlock, LightningCollectorBlock, SolarPanelBlock, BlockEntity, CockpitBlock (+14 more)

### Community 136 - "DriftRockRenderer.java"
Cohesion: 0.12
Nodes (3): DriftRockRenderer, State, JetpackLayer

### Community 139 - "ClientChunkCacheMixin.java"
Cohesion: 0.14
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin

### Community 144 - "MirrorBeetle"
Cohesion: 0.10
Nodes (3): MirrorBeetle, Aim, Flee

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 148 - "MarsDensity"
Cohesion: 0.24
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 152 - "Hopper"
Cohesion: 0.20
Nodes (3): PhobosMob, Hopper, Leaper

### Community 158 - "CallistoDensity"
Cohesion: 0.16
Nodes (4): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler

### Community 160 - "TankMenu.java"
Cohesion: 0.23
Nodes (3): TankMenu, Open, Slot

### Community 165 - "Post"
Cohesion: 0.18
Nodes (5): Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 167 - "StationMachineBlockEntity"
Cohesion: 0.11
Nodes (4): CraneConsoleBlock, StationMachineBlockEntity, WinchBlock, Hoist

### Community 171 - "ShipHud"
Cohesion: 0.10
Nodes (3): ShipHud, Heat, Nav

### Community 188 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 190 - "Ground"
Cohesion: 0.25
Nodes (8): Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH, Point

### Community 198 - ".at"
Cohesion: 0.16
Nodes (3): Spokes, IceMineLayoutTest, SpokesTest

### Community 200 - "SystemRenderer"
Cohesion: 0.13
Nodes (4): RingSky, SystemRenderer, Body, SkyRendererMixin

### Community 209 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

## Knowledge Gaps
- **550 isolated node(s):** `NONE`, `AIR`, `ICE`, `DIRTY`, `DUST` (+545 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1204 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **109 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `CallistoBase.java`, `Override`, `Bolas`, `DungeonMob`, `Core`, `.register`, `net.minecraft.world.entity.Entity`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.sounds.SoundEvent`, `GantryBlockEntity`, `CraterLeaper`, `.at`, `net.minecraft.world.entity.player.Player`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `net.minecraft.client.renderer.entity.state.EntityRenderState`, `VentKraken`, `Override`, `NeedleWalker`, `LightKite`, `net.minecraft.world.phys.Vec3`, `SpaceRSClient.java`, `EmberStar`, `net.minecraft.world.level.Level`, `ServerTests.java`, `WinchCage`, `Floater`, `RiftSpanner`, `net.minecraft.util.RandomSource`, `com.mojang.serialization.MapCodec`, `PlumeColony`, `JupiterMob`, `TankScreen.java`, `net.minecraft.world.damagesource.DamageSource`, `org.jspecify.annotations.Nullable`, `FilingSwarm`, `SpaceRS.java`, `CinderHoop`, `net.minecraft.network.chat.Component`, `net.minecraft.world.level.storage.ValueInput`, `.of`, `RiftEel`, `Eater`, `DeepEater`, `CableBlock.java`, `net.minecraft.server.level.ServerLevel`, `RingHazards.java`, `identifier`, `GantryRenderer.java`, `Runner`, `Roller`, `SystemRenderer.java`, `LanternJelly`, `net.minecraft.core.BlockPos`, `DriftRockRenderer.java`, `VenusMob`, `FrostEater`, `Slinger`, `MirrorBeetle`, `net.minecraft.network.syncher.EntityDataAccessor`, `VentCrab`, `Hopper`, `TankMenu.java`, `ElectrolyzerScreen.java`, `StationMachineBlockEntity`?**
  _High betweenness centrality (0.141) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `ICE` to the rest of the system?**
  _550 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `CallistoBase.java`, `org.junit.jupiter.api.Test`, `com.mojang.serialization.MapCodec`, `SulfurMineLayout`, `.postProcess`, `SulfurMineLayoutTest`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.062003968253968256 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `EuropaStationLayout`, `EuropaStationLayoutTest`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.0671602326811211 - nodes in this community are weakly interconnected._