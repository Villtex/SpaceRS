# Graph Report - SpaceRS  (2026-12-26)

## Corpus Check
- 428 files · ~387,957 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 8067 nodes · 27681 edges · 275 communities (106 shown, 169 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1734 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `37bfc131`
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
- SpaceRSFabricClient.java
- Writer
- Kind
- Core
- .attributes
- net.minecraft.world.entity.Entity
- SaturnSkyFx
- Kind
- MirrorImage
- RiftSpanner
- net.minecraft.server.level.ServerPlayer
- Kind
- Art
- net.minecraft.world.level.block.state.BlockState
- Reg
- GantryBlockEntity
- Kind
- LevelMixin
- Organist
- com.mojang.serialization.MapCodec
- Kind
- net.minecraft.client.multiplayer.ClientLevel
- org.joml.Vector3d
- net.minecraft.world.level.storage.ValueInput
- net.minecraft.core.BlockPos
- .smooth
- CleopatraGuardian
- Floater
- Art
- LowGravity
- FabricPlatform.java
- VentKraken
- CatcherLayout
- MagicIsland
- NeedleWalker
- DungeonMob
- net.minecraft.world.item.Item
- VenusTerrain
- net.minecraft.world.level.storage.ValueOutput
- EntityMixin.java
- .postProcess
- Hooks.java
- SpaceRSJei
- Plan
- CallistoBaseLayout
- net.minecraft.world.level.levelgen.structure.StructureType
- .postProcess
- .at
- FabricFluids.java
- net.minecraft.world.entity.player.Player
- Ship
- SkeletonLayout
- CrustRaft
- Rivetling
- Tank
- net.minecraft.client.gui.GuiGraphicsExtractor
- NeptuneSkyFx
- .register
- mth
- net.minecraft.resources.ResourceKey
- net.minecraft.sounds.SoundEvent
- Moth
- com.mojang.blaze3d.vertex.VertexConsumer
- UranusDensity
- TankScreen.java
- SulfurMineLayout
- .toWorld
- net.minecraft.world.entity.EntitySpawnReason
- ShipRenderer.java
- SpaceRSNeoForge.java
- ShipyardData.java
- SpaceRSFabric.java
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- SpaceRSNeoForge.java
- HarbourLayout
- Floater
- net.minecraft.world.level.material.Fluid
- JupiterAir
- move
- .get
- RefineryItems
- ListeningPostLayoutTest
- DuneSkiff
- SphereMap
- Piece
- CableBlock.java
- Samara
- EuropaDensity
- TippingSlab
- PhobosTerrain
- GantryScreen
- GeothermalBlockEntity
- IoObservatoryLayout
- RefineryLayout
- GanymedeTerrain
- ListeningPostLayout
- Weightless
- RingTerrain
- list
- ShipPhysics
- CloudStationLayout
- GeneratorBlockEntity.java
- .of
- IoTerrain
- CanyonPiper
- Payloads
- ClientShips
- CelestialBody
- Toppler
- .postProcess
- JovianDensity
- .fbm
- PlumeColony
- net.minecraft.world.phys.AABB
- .postProcess
- Act
- EuropaStationLayout
- EmberStar
- IceMineLayout
- CraterLeaper
- DriftRockRenderer.java
- DiverLayout
- IceStationLayout
- .at
- org.spongepowered.asm.mixin.Mixin
- IceMine
- Worm
- UranusBuildsTest
- Jelly
- .at
- MachinePayload
- .tick
- net.minecraft.resources.Identifier
- VenusProbe
- .postProcess
- RingDensity
- Multiblock
- Piece
- CallistoDensity
- JetpackLayer.java
- .postProcess
- ShieldFx
- org.jspecify.annotations.Nullable
- VentCrab
- TitanSkyFx
- .height
- Ball
- SpaceRSClient
- DriftRock
- MercuryTerrain
- SulfurMineLayoutTest
- org.spongepowered.asm.mixin.gen.Accessor
- BodyPart
- RiftEel
- ServerPlayerMixin.java
- WinchBlock.java
- net.minecraft.nbt.CompoundTag
- MarsDensity
- .height
- Temperature
- ShipPhysics.java
- SparkTrain
- OrganistArm
- org.junit.jupiter.api.Test
- Layer
- Tank
- CinderHoop
- Eater
- Nav
- .toSystem
- .postProcess
- CelestialBody.java
- SuitSlot
- TitanDensity
- IoObservatoryLayoutTest
- .axis
- .block
- .want
- Content
- .block
- .kind
- IceMineLayoutTest
- EuropaStationLayoutTest
- IrisMixin.java
- SpokeFx
- net.minecraft.resources.Identifier
- Part
- Picture
- net.minecraft.world.phys.Vec3
- PhobosDensity
- CallistoBaseLayoutTest
- Kind
- VentGoal
- net.minecraft.client.renderer.entity.state.EntityRenderState
- SeismicBlockEntity
- .speed
- net.minecraft.core.Direction
- .block
- Berg
- EngineSound
- OrganistRenderer
- IoMob
- .bergs

## God Nodes (most connected - your core abstractions)
1. `Content` - 385 edges
2. `JupiterArt` - 147 edges
3. `Ship` - 120 edges
4. `Kind` - 99 edges
5. `SpaceRS` - 90 edges
6. `ServerTests` - 80 edges
7. `VentKraken` - 76 edges
8. `Toppler` - 72 edges
9. `Organist` - 71 edges
10. `Kind` - 70 edges

## Surprising Connections (you probably didn't know these)
- `FabricStores` --implements--> `Stores`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/Stores.java
- `Energy` --references--> `EnergyStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/EnergyStore.java
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `RefineryItems` --references--> `RefineryBlockEntity`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/RefineryItems.java → src/main/java/de/spacers/oil/RefineryBlockEntity.java
- `SpaceRSFluid` --references--> `FluidSpec`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/SpaceRSFluid.java → src/main/java/de/spacers/platform/FluidSpec.java

## Import Cycles
- None detected.

## Communities (275 total, 169 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "Bolas"
Cohesion: 0.05
Nodes (8): RingMob, Bolas, Drifter, LookControl, Helmling, Pilot, ShepherdMoon, SpokeFan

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

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 18 - "SaturnSkyFx"
Cohesion: 0.07
Nodes (5): SaturnSkyFx, Brush, SATURN, SaturnAir, SaturnAirTest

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
Nodes (29): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock (+21 more)

### Community 27 - "Reg"
Cohesion: 0.07
Nodes (7): FabricTests, MothTests, Reg, Registrar, Blocks, Components, Items

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Organist"
Cohesion: 0.05
Nodes (9): Organist, Act, LIE, LIFT, LOST, OFF, REST, STRIKE (+1 more)

### Community 32 - "com.mojang.serialization.MapCodec"
Cohesion: 0.13
Nodes (8): AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, KrakenAltarFeature, MagmaChamberFeature, MonolithFeature, TopplerAltarFeature

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.05
Nodes (19): SpaceRSClient.Particles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+11 more)

### Community 35 - "org.joml.Vector3d"
Cohesion: 0.11
Nodes (4): SystemRenderer, Body, SkyRendererMixin, Approach

### Community 37 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (14): CallistoMob, LightningCollectorBlock, FusionReactorBlock, CatcherConsoleBlock, CraneConsoleBlock, DustWebBlock, HarbourConsoleBlock, MagmaAltarBlock (+6 more)

### Community 38 - ".smooth"
Cohesion: 0.10
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "Floater"
Cohesion: 0.03
Nodes (14): JupiterMob, AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, GasLeech, DrinkGoal (+6 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 43 - "FabricPlatform.java"
Cohesion: 0.04
Nodes (6): FabricPlatform, TankSlots, NeoPlatform, FluidSpec, Platform, Holder

### Community 44 - "VentKraken"
Cohesion: 0.04
Nodes (19): KrakenArm, Pose, VentKraken, Act, GRAB, HOLD, LIE, LIFT (+11 more)

### Community 45 - "CatcherLayout"
Cohesion: 0.14
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 48 - "DungeonMob"
Cohesion: 0.03
Nodes (17): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Crawler, Spitter (+9 more)

### Community 49 - "net.minecraft.world.item.Item"
Cohesion: 0.08
Nodes (3): SpaceSuitItem, GeoRenderProvider, BlueprintItem

### Community 52 - "EntityMixin.java"
Cohesion: 0.18
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 54 - "Hooks.java"
Cohesion: 0.08
Nodes (14): SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload (+6 more)

### Community 55 - "SpaceRSJei"
Cohesion: 0.13
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.09
Nodes (5): Plan, JupiterProbeLayout, LightningStationLayout, TankerWreckLayout, JupiterBuildsTest

### Community 58 - "net.minecraft.world.level.levelgen.structure.StructureType"
Cohesion: 0.09
Nodes (5): OilField, CloudStation, FreighterWreck, LavaTube, Piece

### Community 59 - ".postProcess"
Cohesion: 0.09
Nodes (4): Harbour, Piece, HuygensProbe, Piece

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "FabricFluids.java"
Cohesion: 0.11
Nodes (7): FabricFluids, Heavy, Heavy, Heavy, NeoFluids, Methane, CrudeOil

### Community 62 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.05
Nodes (13): OxygenCandleItem, Stores, Holder, CleopatraAltarBlock, DirectionFinderBlock, Post, CALLISTO, EUROPA (+5 more)

### Community 63 - "Ship"
Cohesion: 0.04
Nodes (14): GasScoop, Jump, JupiterHazards, RamTest, Reentry, RingHazards, Rivets, Seat (+6 more)

### Community 64 - "SkeletonLayout"
Cohesion: 0.11
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 65 - "CrustRaft"
Cohesion: 0.05
Nodes (3): CrustRaft, Ride, WinchCage

### Community 67 - "Tank"
Cohesion: 0.11
Nodes (4): Tank, JetpackTank, Tank, Held

### Community 69 - "NeptuneSkyFx"
Cohesion: 0.08
Nodes (5): NeptuneSkyFx, NEPTUNE, NeptuneAir, Spot, NeptuneAirTest

### Community 71 - "mth"
Cohesion: 0.08
Nodes (3): DustParticles, Mars, Titan

### Community 72 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.10
Nodes (12): JupiterBuild, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+4 more)

### Community 73 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (5): Satellite, Drifter, Brood, FrostEater, Runner

### Community 75 - "Moth"
Cohesion: 0.05
Nodes (7): PhobosMob, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.12
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 77 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 78 - "TankScreen.java"
Cohesion: 0.09
Nodes (5): ElectrolyzerScreen, SuitPanel, TankScreen, Tab, AbstractContainerScreenAccessor

### Community 81 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.04
Nodes (7): Spawns, AshClump, Swimmer, LookControl, MarsMob, Newt, Weaver

### Community 82 - "ShipRenderer.java"
Cohesion: 0.09
Nodes (6): GantryRenderer, Frame, ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ShipyardData.java"
Cohesion: 0.11
Nodes (4): Receivers, SurveyScreen, HarbourLight, Payload

### Community 86 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (15): CraterDensity, INSTANCE, POLE, Sampler, Sampler, MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION (+7 more)

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "move"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - ".get"
Cohesion: 0.08
Nodes (5): ServerTests, Test, RuleEvaluator, RuleEvaluator, RuleEvaluator

### Community 97 - "SphereMap"
Cohesion: 0.17
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 98 - "Piece"
Cohesion: 0.14
Nodes (5): CallistoBase, Piece, Site, BASE, OUTPOST

### Community 99 - "CableBlock.java"
Cohesion: 0.07
Nodes (6): SpaceRSFluid, Flowing, Source, CableBlock, Face, Taker

### Community 101 - "EuropaDensity"
Cohesion: 0.12
Nodes (7): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Rule, Sampler

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 108 - "GanymedeTerrain"
Cohesion: 0.09
Nodes (15): GanymedeMob, GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF (+7 more)

### Community 111 - "RingTerrain"
Cohesion: 0.12
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 113 - "ShipPhysics"
Cohesion: 0.08
Nodes (9): Autopilot, RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts (+1 more)

### Community 117 - "IoTerrain"
Cohesion: 0.11
Nodes (15): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+7 more)

### Community 119 - "Payloads"
Cohesion: 0.12
Nodes (5): Hooks.Payloads, TankMenu, Open, Slot, Payloads

### Community 120 - "ClientShips"
Cohesion: 0.07
Nodes (10): HumanoidMobRendererMixin, ItemEntityMixin, LivingEntityMixin, ProjectileUtilMixin, ClientShips, Fog, ClientPacketListenerMixin, FogRendererMixin (+2 more)

### Community 121 - "CelestialBody"
Cohesion: 0.10
Nodes (4): EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 122 - "Toppler"
Cohesion: 0.05
Nodes (6): Toppler, VenusMob, IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 124 - "JovianDensity"
Cohesion: 0.09
Nodes (10): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, GanymedeRule, IO_GROUND, IO_HEIGHT, IO_REGION (+2 more)

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 127 - "net.minecraft.world.phys.AABB"
Cohesion: 0.09
Nodes (6): BolasRenderer, KiteRenderer, NeedleRenderer, SpannerRenderer, TrainRenderer, WinchCageRenderer

### Community 129 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 134 - "CraterLeaper"
Cohesion: 0.03
Nodes (9): CraterLeaper, FrostTick, KnobLurker, Folded, GoHome, MirrorBeetle, Aim, Flee (+1 more)

### Community 138 - ".at"
Cohesion: 0.12
Nodes (13): UranusTerrain, Column, Kind, AIR, BAND, BLACK_ICE, CRYSTAL, GRIT (+5 more)

### Community 139 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.04
Nodes (23): PlayerMixin, ServerLevelMixin, AbstractArrowMixin, BaseFireBlockMixin, BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin (+15 more)

### Community 146 - ".tick"
Cohesion: 0.11
Nodes (4): GantryHologram, Holo, UranusSkyFx, VenusSkyFx

### Community 147 - "net.minecraft.resources.Identifier"
Cohesion: 0.14
Nodes (4): SpaceRSClient.HudLayers, SpaceRSClient.Receivers, Extraction, HudLayers

### Community 150 - "RingDensity"
Cohesion: 0.12
Nodes (8): RingDensity, DRIFT_ICE_BLOCK, DRIFT_ICE_SOLID, IceRule, RINGS_BLOCK, RINGS_SOLID, Rule, Sampler

### Community 153 - "CallistoDensity"
Cohesion: 0.16
Nodes (4): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler

### Community 156 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 157 - "org.jspecify.annotations.Nullable"
Cohesion: 0.09
Nodes (4): OxygenGeneratorBlockEntity, NavComputerBlockEntity, Seat, Control

### Community 159 - "TitanSkyFx"
Cohesion: 0.18
Nodes (3): TitanSkyFx, TitanAir, TitanAirTest

### Community 161 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 162 - "SpaceRSClient"
Cohesion: 0.06
Nodes (11): ElectrolyzerRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, SpaceRSClient, Fluids, GeoEntityRenderer<T, EntityRenderState>, Menus, Renderers (+3 more)

### Community 168 - "RiftEel"
Cohesion: 0.07
Nodes (4): EuropaMob, EchoHunter, RiftEel, Europa

### Community 169 - "ServerPlayerMixin.java"
Cohesion: 0.10
Nodes (5): ServerPlayerMixin, ClientLevelMixin, ParticleMixin, SoundEngineMixin, BodyPart

### Community 172 - "MarsDensity"
Cohesion: 0.17
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 175 - "ShipPhysics.java"
Cohesion: 0.10
Nodes (6): GasGiant, Neptune, SaturnRings, Spokes, Uranus, UranusAir

### Community 177 - "OrganistArm"
Cohesion: 0.14
Nodes (5): OrganistArm, Pose, Impulse, OrganistArmTest, ImpulseTest

### Community 178 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (10): ApproachTest, JumpTest, MoonSkyTest, HarbourLayoutTest, IceStationLayoutTest, IoTerrainTest, LavaTubeLayoutTest, MarsCavesTest (+2 more)

### Community 179 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 180 - "Tank"
Cohesion: 0.07
Nodes (5): Energy, JetpackTank, RefineryItems, Droplets, DropletsTest

### Community 182 - "Eater"
Cohesion: 0.05
Nodes (7): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Strider

### Community 192 - "SuitSlot"
Cohesion: 0.12
Nodes (4): DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 193 - "TitanDensity"
Cohesion: 0.18
Nodes (5): TitanDensity, Rule, TITAN_GROUND, TITAN_HEIGHT, TITAN_REGION

### Community 204 - "Content"
Cohesion: 0.03
Nodes (15): Content, OxygenTankItem, CrudeOilBlock, PumpjackBlockEntity, ElectrolyzerBlockEntity, ElectrolyzerMenu, Slot, Slot (+7 more)

### Community 229 - "net.minecraft.resources.Identifier"
Cohesion: 0.12
Nodes (4): Entry, ModernGui, ShipHud, JumpCost

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 237 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.06
Nodes (6): Air, Heat, FilingSwarm, Hooks, Breath, Methane

### Community 238 - "PhobosDensity"
Cohesion: 0.22
Nodes (5): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION

### Community 241 - "Kind"
Cohesion: 0.15
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 243 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.11
Nodes (3): IslandRenderer, KrakenRenderer, SlingerRenderer

### Community 249 - "net.minecraft.core.Direction"
Cohesion: 0.04
Nodes (13): FabricStores, Cable, Move, Ports, NeoStores, Cable, Ports, RigBlockEntity (+5 more)

## Knowledge Gaps
- **718 isolated node(s):** `REST`, `LIFT`, `STRIKE`, `LIE`, `OFF` (+713 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1651 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **169 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `Bolas`, `SpaceRSFabricClient.java`, `Core`, `.attributes`, `net.minecraft.world.entity.Entity`, `MirrorImage`, `RiftSpanner`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.world.level.block.state.BlockState`, `Reg`, `GantryBlockEntity`, `Organist`, `com.mojang.serialization.MapCodec`, `net.minecraft.client.multiplayer.ClientLevel`, `net.minecraft.world.level.storage.ValueInput`, `net.minecraft.core.BlockPos`, `CleopatraGuardian`, `Floater`, `FabricPlatform.java`, `VentKraken`, `MagicIsland`, `NeedleWalker`, `DungeonMob`, `net.minecraft.world.item.Item`, `Hooks.java`, `net.minecraft.world.level.levelgen.structure.StructureType`, `FabricFluids.java`, `net.minecraft.world.entity.player.Player`, `CrustRaft`, `Rivetling`, `Tank`, `mth`, `net.minecraft.sounds.SoundEvent`, `JupiterBuild.java`, `Moth`, `TankScreen.java`, `net.minecraft.world.entity.EntitySpawnReason`, `SpaceRSFabric.java`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `SpaceRSNeoForge.java`, `Floater`, `net.minecraft.world.level.material.Fluid`, `.get`, `RefineryItems`, `DuneSkiff`, `CableBlock.java`, `Samara`, `TippingSlab`, `GeothermalBlockEntity`, `list`, `GeneratorBlockEntity.java`, `.of`, `CanyonPiper`, `Payloads`, `ClientShips`, `Toppler`, `PlumeColony`, `net.minecraft.world.phys.AABB`, `EmberStar`, `CraterLeaper`, `DriftRockRenderer.java`, `Worm`, `Jelly`, `Multiblock`, `org.jspecify.annotations.Nullable`, `VentCrab`, `DriftRock`, `RiftEel`, `WinchBlock.java`, `ShipPhysics.java`, `SparkTrain`, `Tank`, `CinderHoop`, `Eater`, `net.minecraft.world.phys.Vec3`, `SeismicBlockEntity`, `net.minecraft.core.Direction`?**
  _High betweenness centrality (0.154) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `REST`, `LIFT`, `STRIKE` to the rest of the system?**
  _718 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `CatcherLayout`, `Plan`, `.postProcess`, `SkeletonLayout`, `net.minecraft.resources.ResourceKey`, `RefineryLayout`, `list`, `DiverLayout`, `UranusBuildsTest`, `.block`, `.block`?**
  _High betweenness centrality (0.028) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.08362369337979095 - nodes in this community are weakly interconnected._
- **Why does `ListeningPostLayout` connect `ListeningPostLayout` to `Kind`, `ListeningPostLayoutTest`, `.postProcess`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._