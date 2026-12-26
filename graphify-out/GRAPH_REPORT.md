# Graph Report - SpaceRS  (2026-12-26)

## Corpus Check
- 426 files · ~384,178 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 8007 nodes · 27722 edges · 270 communities (104 shown, 166 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1722 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `2b9af047`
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
- TippingSlab
- net.minecraft.server.level.ServerPlayer
- Kind
- org.junit.jupiter.api.Test
- Art
- net.minecraft.world.level.block.state.BlockState
- Reg
- GantryBlockEntity
- Kind
- de.spacers.platform.BodyPart
- Organist
- LightGoal
- Kind
- LanternJelly
- ApproachTest
- net.minecraft.world.level.storage.ValueOutput
- net.minecraft.core.BlockPos
- .smooth
- CleopatraGuardian
- net.minecraft.sounds.SoundEvent
- Art
- LowGravity
- FabricPlatform.java
- VentKraken
- CatcherLayout
- MagicIsland
- NeedleWalker
- DungeonMob
- SaturnAir
- VenusTerrain
- org.joml.Vector3d
- net.minecraft.world.phys.Vec3
- com.mojang.serialization.MapCodec
- Hooks.java
- SpaceRSJei
- Plan
- FabricTests.java
- Ship
- Piece
- .at
- FabricFluids.java
- net.minecraft.world.entity.player.Player
- .get
- SkeletonLayout
- WinchCage
- Rivetling
- SparkTrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- NeptuneAir
- .register
- list
- Kind
- CallistoBaseLayout
- net.minecraft.resources.ResourceKey
- Moth
- com.mojang.blaze3d.vertex.VertexConsumer
- DrinkGoal
- TankScreen.java
- SulfurMineLayout
- .toWorld
- net.minecraft.world.entity.EntitySpawnReason
- ShipRenderer.java
- SpaceRSNeoForge.java
- RiftSpanner
- SpaceRSFabric.java
- SpaceRS.java
- .postProcess
- HarbourLayout
- .SpaceRSNeoForge
- net.minecraft.world.level.material.Fluid
- JupiterAir
- move
- .get
- Floater
- .at
- DuneSkiff
- SphereMap
- Piece
- CableBlock.java
- Samara
- Content
- CrustRaft
- PhobosTerrain
- GantryScreen
- NeptuneSkyFx
- RefineryLayout
- GanymedeTerrain
- .hash
- CinderHoop
- RingTerrain
- HarbourLight.java
- ShipPhysics
- RiftEel
- GeneratorBlockEntity.java
- .of
- IoTerrain
- CanyonPiper
- Payloads
- fabric/mixin/LivingEntityMixin.java
- CelestialBody
- Toppler
- LightKite
- JovianDensity
- .fbm
- ClientShips.java
- net.minecraft.world.phys.AABB
- UranusDensity
- EuropaStationLayout
- EmberStar
- IceMineLayout
- net.minecraft.server.level.ServerLevel
- CraterLeaper
- .submit
- DiverLayout
- Hand
- .at
- org.spongepowered.asm.mixin.Mixin
- ElectrolyzerBlockEntity.java
- Worm
- UranusBuildsTest
- .height
- .at
- MachinePayload
- SpaceRSClient.java
- SpaceRSClient
- NEPTUNE
- .postProcess
- .want
- Multiblock
- Piece
- OrganPipeBlock
- JetpackLayer.java
- Part
- ShieldFx
- NavMenu
- SATURN
- TitanAir
- AcidVentBlock
- GantryRenderer.java
- DriftRock
- MercuryTerrain
- SulfurMineLayoutTest
- ModernGui
- UranusSkyFx
- PlumeColony
- ServerPlayerMixin.java
- FoldCrane
- .useItemOn
- MarsCaves
- Temperature
- Part
- net.minecraft.world.level.Level
- OrganistArm
- HarbourLayoutTest
- Layer
- Tank
- .height
- Eater
- .azimuth
- Act
- CraneConsoleBlock
- Content.java
- VenusSkyFx
- .bump
- .toSystem
- .axis
- CallistoBaseLayoutTest
- Act
- net.minecraft.world.entity.player.Inventory
- .block
- Kind
- BlueprintItem
- IoTerrainTest
- EuropaStationLayoutTest
- IoMob
- net.minecraft.resources.Identifier
- Picture
- FilingSwarm
- Kind
- VentGoal
- .LivelyRenderer
- SurveyPayload
- LeapTest
- EnergyStore
- LavaTubeLayoutTest
- Receivers

## God Nodes (most connected - your core abstractions)
1. `Content` - 383 edges
2. `JupiterArt` - 147 edges
3. `Ship` - 119 edges
4. `Kind` - 119 edges
5. `Kind` - 92 edges
6. `Kind` - 91 edges
7. `SpaceRS` - 90 edges
8. `Kind` - 88 edges
9. `Kind` - 83 edges
10. `Kind` - 82 edges

## Surprising Connections (you probably didn't know these)
- `SpaceRSFluid` --references--> `FluidSpec`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/SpaceRSFluid.java → src/main/java/de/spacers/platform/FluidSpec.java
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `Tank` --references--> `Held`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `RefineryItems` --references--> `RefineryBlockEntity`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/RefineryItems.java → src/main/java/de/spacers/oil/RefineryBlockEntity.java
- `FabricPlatform` --references--> `TankSlots`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/life/TankSlots.java

## Import Cycles
- None detected.

## Communities (270 total, 166 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "Bolas"
Cohesion: 0.06
Nodes (7): RingMob, Bolas, Drifter, Helmling, Pilot, ShepherdMoon, SpokeFan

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
Nodes (52): Piece, IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS (+44 more)

### Community 13 - "Writer"
Cohesion: 0.11
Nodes (5): Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.03
Nodes (58): ListeningPostLayout, Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY (+50 more)

### Community 16 - ".attributes"
Cohesion: 0.02
Nodes (5): Hunter, Sinkling, Jelly, Ray, Slinger

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 21 - "TippingSlab"
Cohesion: 0.09
Nodes (4): GanymedeMob, Part, Parted, TippingSlab

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (3): FreighterWreckLayoutTest, MarsCavesTest, UranusAirTest

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (25): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock (+17 more)

### Community 27 - "Reg"
Cohesion: 0.08
Nodes (6): FabricTests, Reg, Registrar, Blocks, Components, Items

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 37 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (13): FabricStores, Move, LurkGoal, NeoStores, Stores, Holder, LightningCollectorBlock, FusionReactorBlock (+5 more)

### Community 40 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.02
Nodes (11): Satellite, AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, IceSwarmer, Drifter (+3 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "FabricPlatform.java"
Cohesion: 0.04
Nodes (8): FabricPlatform, Flowing, Source, TankSlots, NeoPlatform, FluidSpec, Platform, Holder

### Community 45 - "CatcherLayout"
Cohesion: 0.15
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 48 - "DungeonMob"
Cohesion: 0.03
Nodes (15): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Crawler, Spitter (+7 more)

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "org.joml.Vector3d"
Cohesion: 0.12
Nodes (4): SystemRenderer, Body, SkyRendererMixin, Approach

### Community 52 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.07
Nodes (6): Weightless, AbstractInterpolationHandlerMixin, EntityMixin, ServerGamePacketListenerAccessor, SteppedInterpolationDataAccessor, RidingInterpolation

### Community 53 - "com.mojang.serialization.MapCodec"
Cohesion: 0.06
Nodes (16): Piece, AcidGeyserFeature, CleopatraFeature, Piece, Piece, HoarfrostFeature, HollowSnailFeature, Piece (+8 more)

### Community 54 - "Hooks.java"
Cohesion: 0.12
Nodes (11): Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, RidePayload (+3 more)

### Community 55 - "SpaceRSJei"
Cohesion: 0.13
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.10
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 58 - "Ship"
Cohesion: 0.06
Nodes (12): JupiterHazards, Pose, Reentry, RingHazards, Rivets, Seat, Ship, ShipSync (+4 more)

### Community 60 - ".at"
Cohesion: 0.38
Nodes (3): CallistoTerrain, Crater, Point

### Community 61 - "FabricFluids.java"
Cohesion: 0.10
Nodes (7): FabricFluids, Heavy, Heavy, Heavy, ItemEntityMixin, CrudeOil, Methane

### Community 62 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.04
Nodes (12): OxygenCandleItem, OxygenTankItem, SpaceSuitItem, PortBlock, DirectionFinderBlock, Post, CALLISTO, EUROPA (+4 more)

### Community 64 - "SkeletonLayout"
Cohesion: 0.11
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 69 - "NeptuneAir"
Cohesion: 0.16
Nodes (3): NeptuneAir, Spot, NeptuneAirTest

### Community 71 - "list"
Cohesion: 0.03
Nodes (24): DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+16 more)

### Community 72 - "Kind"
Cohesion: 0.10
Nodes (11): CassiniLayout, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+3 more)

### Community 74 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.05
Nodes (21): OilField, CallistoBase, CloudStation, EuropaStation, FreighterWreck, Harbour, IceMine, Piece (+13 more)

### Community 75 - "Moth"
Cohesion: 0.06
Nodes (6): Leap, Hopper, Leaper, Moth, RestGoal, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.12
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 78 - "TankScreen.java"
Cohesion: 0.11
Nodes (4): SuitPanel, TankScreen, Tab, AbstractContainerScreenAccessor

### Community 81 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.06
Nodes (5): Spawns, MarsMob, Newt, Weaver, PhobosMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.08
Nodes (6): DriftRockRenderer, State, ShipRenderer, Draw, Mesh, Quad

### Community 86 - "SpaceRS.java"
Cohesion: 0.02
Nodes (50): Air, SpaceRS, CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE (+42 more)

### Community 87 - ".postProcess"
Cohesion: 0.14
Nodes (3): HuygensProbe, Piece, Piece

### Community 89 - ".SpaceRSNeoForge"
Cohesion: 0.11
Nodes (3): NeoFluids, Methane, StoreTests

### Community 90 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.05
Nodes (8): JetpackTank, Tank, RefineryItems, RefineryBlockEntity, FluidStore, Held, EngineBlock, FuelTankBlockEntity

### Community 91 - "JupiterAir"
Cohesion: 0.08
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "move"
Cohesion: 0.11
Nodes (6): DustStormFx, Devil, Howl, move(), Wind, WindTest

### Community 93 - ".get"
Cohesion: 0.09
Nodes (5): ServerTests, Test, RuleEvaluator, RuleEvaluator, RuleEvaluator

### Community 95 - ".at"
Cohesion: 0.15
Nodes (9): Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH, Point (+1 more)

### Community 97 - "SphereMap"
Cohesion: 0.14
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 98 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 99 - "CableBlock.java"
Cohesion: 0.07
Nodes (4): SpaceRSFluid, CableBlock, Face, Taker

### Community 101 - "Content"
Cohesion: 0.04
Nodes (13): Content, CrudeOilBlock, BlackIceBlock, CleopatraAltarBlock, CoreSummonerBlock, DustWebBlock, KrakenAltarBlock, SealBlock (+5 more)

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 108 - "GanymedeTerrain"
Cohesion: 0.20
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 111 - "RingTerrain"
Cohesion: 0.13
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 112 - "HarbourLight.java"
Cohesion: 0.20
Nodes (3): Net, HarbourLight, Payload

### Community 113 - "ShipPhysics"
Cohesion: 0.06
Nodes (12): Autopilot, GasScoop, Jump, RigidBody, ShipPhysics, Body, Contact, Engine (+4 more)

### Community 114 - "RiftEel"
Cohesion: 0.08
Nodes (4): EuropaMob, EchoHunter, RiftEel, Swimmer

### Community 116 - ".of"
Cohesion: 0.08
Nodes (4): JetpackItem, Container, Hooks, Breath

### Community 117 - "IoTerrain"
Cohesion: 0.11
Nodes (15): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+7 more)

### Community 120 - "fabric/mixin/LivingEntityMixin.java"
Cohesion: 0.06
Nodes (11): HumanoidMobRendererMixin, LivingEntityMixin, ProjectileUtilMixin, GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin (+3 more)

### Community 121 - "CelestialBody"
Cohesion: 0.08
Nodes (5): Heat, EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 122 - "Toppler"
Cohesion: 0.06
Nodes (13): Toppler, Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST (+5 more)

### Community 124 - "JovianDensity"
Cohesion: 0.05
Nodes (8): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION, IoRule

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 126 - "ClientShips.java"
Cohesion: 0.08
Nodes (7): ClientShips, Entry, ClientLevelMixin, ClientPacketListenerMixin, MinecraftMixin, MultiPlayerGameModeMixin, ParticleMixin

### Community 127 - "net.minecraft.world.phys.AABB"
Cohesion: 0.06
Nodes (11): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, OrganistRenderer, SlingerRenderer (+3 more)

### Community 128 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 130 - "EuropaStationLayout"
Cohesion: 0.12
Nodes (7): EuropaStationLayout, Ball, CREW, DOME, LOCK, POD, WRECK

### Community 133 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.06
Nodes (9): JupiterMob, GasLeech, Hull, LightningEel, UranusMob, IoVolcanoes, Lump, Vent (+1 more)

### Community 134 - "CraterLeaper"
Cohesion: 0.04
Nodes (9): CallistoMob, CraterLeaper, FrostTick, KnobLurker, Folded, GoHome, MirrorBeetle, Aim (+1 more)

### Community 138 - ".at"
Cohesion: 0.17
Nodes (4): UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.04
Nodes (20): LevelMixin, ServerLevelMixin, AbstractArrowMixin, BaseFireBlockMixin, BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin (+12 more)

### Community 140 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.06
Nodes (3): Ports, BatteryBlockEntity, ElectrolyzerBlockEntity

### Community 146 - "SpaceRSClient.java"
Cohesion: 0.07
Nodes (5): Fog, Menus, SpokeFx, TitanSkyFx, FogRendererMixin

### Community 147 - "SpaceRSClient"
Cohesion: 0.08
Nodes (10): SpaceRSClient.Particles, SpaceRSClient.Receivers, SpaceRSClient, Extraction, Fluids, GeoEntityRenderer<T, EntityRenderState>, Particles, Renderers (+2 more)

### Community 151 - "Multiblock"
Cohesion: 0.05
Nodes (6): GeothermalBlockEntity, PumpjackBlockEntity, SeismicBlockEntity, Multiblock, HeatShieldBlockEntity, JumpDriveBlockEntity

### Community 156 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 157 - "NavMenu"
Cohesion: 0.11
Nodes (4): Nav, NavMenu, ContainerData, NavTest

### Community 162 - "GantryRenderer.java"
Cohesion: 0.10
Nodes (5): ElectrolyzerRenderer, GantryRenderer, Frame, GeothermalRenderer, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 164 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 169 - "ServerPlayerMixin.java"
Cohesion: 0.09
Nodes (6): PlayerMixin, ServerPlayerMixin, BodyPart, PlayerListMixin, SoundEngineMixin, BodyPart

### Community 176 - "net.minecraft.world.level.Level"
Cohesion: 0.03
Nodes (5): AshClump, Ember, LookControl, LookControl, Shard

### Community 177 - "OrganistArm"
Cohesion: 0.36
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 179 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 180 - "Tank"
Cohesion: 0.08
Nodes (4): Tank, JetpackTank, RefineryItems, DropletsTest

### Community 182 - "Eater"
Cohesion: 0.05
Nodes (7): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Strider

### Community 183 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 185 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 191 - "Content.java"
Cohesion: 0.07
Nodes (3): VenusMob, NearTubeFilter, PolarFilter

### Community 201 - "Act"
Cohesion: 0.29
Nodes (7): Act, LIE, LIFT, LOST, OFF, REST, STRIKE

### Community 204 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.09
Nodes (5): TankMenu, Open, Slot, ElectrolyzerMenu, Slot

### Community 223 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 229 - "net.minecraft.resources.Identifier"
Cohesion: 0.11
Nodes (6): SpaceRSClient.HudLayers, ShipHud, HudLayers, JumpCost, NavComputerBlockEntity, JumpTest

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 241 - "Kind"
Cohesion: 0.07
Nodes (21): Piece, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE (+13 more)

### Community 249 - "EnergyStore"
Cohesion: 0.04
Nodes (8): Cable, Energy, Ports, Cable, Energy, Ports, RigBlockEntity, EnergyStore

### Community 251 - "Receivers"
Cohesion: 0.15
Nodes (4): EngineSound, GantryHologram, Holo, Receivers

## Knowledge Gaps
- **716 isolated node(s):** `HAZE`, `AMMONIA`, `BROWN`, `WATER`, `FLOOR` (+711 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1643 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **166 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `Bolas`, `Core`, `.attributes`, `net.minecraft.world.entity.Entity`, `MirrorImage`, `TippingSlab`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.world.level.block.state.BlockState`, `Reg`, `GantryBlockEntity`, `Organist`, `LanternJelly`, `net.minecraft.world.level.storage.ValueOutput`, `net.minecraft.core.BlockPos`, `CleopatraGuardian`, `net.minecraft.sounds.SoundEvent`, `FabricPlatform.java`, `VentKraken`, `MagicIsland`, `NeedleWalker`, `DungeonMob`, `com.mojang.serialization.MapCodec`, `Hooks.java`, `FabricTests.java`, `FabricFluids.java`, `net.minecraft.world.entity.player.Player`, `.get`, `WinchCage`, `Rivetling`, `SparkTrain`, `list`, `net.minecraft.resources.ResourceKey`, `Moth`, `TankScreen.java`, `net.minecraft.world.entity.EntitySpawnReason`, `ShipRenderer.java`, `SpaceRSNeoForge.java`, `RiftSpanner`, `SpaceRSFabric.java`, `SpaceRS.java`, `.SpaceRSNeoForge`, `net.minecraft.world.level.material.Fluid`, `.get`, `Floater`, `DuneSkiff`, `CableBlock.java`, `Samara`, `CrustRaft`, `CinderHoop`, `RiftEel`, `GeneratorBlockEntity.java`, `.of`, `CanyonPiper`, `Toppler`, `LightKite`, `net.minecraft.world.phys.AABB`, `EmberStar`, `net.minecraft.server.level.ServerLevel`, `CraterLeaper`, `Hand`, `org.spongepowered.asm.mixin.Mixin`, `ElectrolyzerBlockEntity.java`, `Worm`, `SpaceRSClient.java`, `SpaceRSClient`, `Multiblock`, `OrganPipeBlock`, `NavMenu`, `AcidVentBlock`, `GantryRenderer.java`, `DriftRock`, `PlumeColony`, `FoldCrane`, `.useItemOn`, `net.minecraft.world.level.Level`, `Tank`, `Eater`, `CraneConsoleBlock`, `Content.java`, `net.minecraft.world.entity.player.Inventory`, `BlueprintItem`, `net.minecraft.resources.Identifier`, `FilingSwarm`, `EnergyStore`?**
  _High betweenness centrality (0.171) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `HAZE`, `AMMONIA`, `BROWN` to the rest of the system?**
  _716 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `Piece`, `net.minecraft.resources.ResourceKey`, `HarbourLayout`, `HarbourLayoutTest`, `Kind`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.10588235294117647 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `net.minecraft.resources.ResourceKey`, `IceMineLayout`, `.at`, `.state`, `Kind`?**
  _High betweenness centrality (0.028) - this node is a cross-community bridge._