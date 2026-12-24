# Graph Report - SpaceRS  (2026-12-24)

## Corpus Check
- 331 files · ~301,642 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 6264 nodes · 20788 edges · 219 communities (94 shown, 125 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 835 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `77429a2e`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- VentGoal
- net.minecraft.world.phys.Vec3
- Kind
- JupiterArt
- EuropaTerrain
- Kind
- DungeonMob
- Writer
- Kind
- Core
- .register
- VenusVolcanoes
- Kind
- org.junit.jupiter.api.Test
- SphereMap
- StormLeviathan
- Kind
- Worm
- Art
- net.neoforged.neoforge.registries.DeferredHolder
- GantryBlockEntity
- Kind
- VenusSkyFx
- TankSlots.java
- KnobLurker
- Kind
- ShieldFx
- assertequals
- IoTerrain
- net.minecraft.core.BlockPos
- .smooth
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- net.minecraft.world.phys.AABB
- VentKraken
- ClientShips.java
- Roller
- NeedleWalker
- MarsDensity
- MercuryTerrain
- VenusTerrain
- net.minecraft.world.entity.Entity
- IrisMixin.java
- CrustRaft
- SpaceRSJei.java
- Plan
- JovianDensity
- ElectrolyzerBlockEntity
- GeothermalBlockEntity
- CallistoTerrain
- DriftRockRenderer.java
- ServerTests
- RefineryBlockEntity
- .postProcess
- Shipyard.java
- PumpjackBlockEntity
- GanymedeTerrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- ServerGamePacketListenerAccessor.java
- .register
- .registerGoals
- RiftSpanner
- Frame
- com.mojang.serialization.MapCodec
- Hopper
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.sounds.SoundEvent
- TankScreen.java
- ServerGamePacketListenerImplMixin.java
- EuropaStationLayout
- GanymedeMob
- ShipRenderer.java
- mth
- net.minecraft.server.level.ServerPlayer
- net.minecraft.world.entity.LivingEntity
- SpaceRS.java
- CinderHoop
- CloudStationLayout
- IceStationLayout
- SeismicBlockEntity
- JupiterAir
- DustStormFx
- Seat
- SpaceSuitItem.java
- RigBlockEntity
- CallistoBaseLayout
- Piece
- net.minecraft.world.item.ItemStack
- CelestialBody.java
- RiftEel
- PhobosTerrain
- GantryScreen
- Eater
- net.minecraft.server.level.ServerLevel
- RefineryLayout
- EuropaDensity
- net.minecraft.core.Direction
- .height
- RingTerrain
- .toWorld
- ShipPhysics
- .struck
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- GantryRenderer.java
- GeneratorBlockEntity
- ElectrolyzerMenu
- ListeningPostLayoutTest
- IceMineLayout
- SulfurMineLayoutTest
- Ship
- Leaper
- CelestialBody
- .fbm
- Kind
- .hash
- org.joml.Quaterniondc
- TankerWreckLayout
- hashmap
- .height
- RingDensity
- com.geckolib.animatable.instance.AnimatableInstanceCache
- ListeningPostLayout
- net.minecraft.world.level.block.state.BlockState
- JetpackLayer.java
- FrostEater
- org.spongepowered.asm.mixin.Mixin
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- DustParticles.java
- Slinger
- MirrorBeetle
- .azimuth
- EchoHunter
- PlumeColony
- ServerTests.java
- Part
- Act
- Ball
- net.minecraft.world.entity.EntityType
- JovianDensity.java
- NoiseBasedChunkGeneratorMixin.java
- GantryHologram
- DustWebBlock.java
- Lurker
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- ShipHud.java
- .registerGoals
- IoObservatoryLayoutTest
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- .SpaceRSClient
- SulfurMineLayout
- LowGravity
- LightGoal
- Flee
- .block
- .getGeoArmorRenderer
- ShipHud
- TitanSkyFx
- Temperature
- Burrower
- .SpaceRS
- .axis
- DrinkGoal
- Arm
- Content
- ModernGui
- TitanDensity
- Picture
- .bump
- Ground
- OxygenGeneratorBlockEntity
- .want
- .at
- .crosses
- org.joml.Vector3d
- Weightless
- LurkGoal
- net.minecraft.network.chat.Component
- .height
- Kind

## God Nodes (most connected - your core abstractions)
1. `Content` - 316 edges
2. `Ship` - 99 edges
3. `JupiterArt` - 86 edges
4. `SpaceRS` - 75 edges
5. `VentKraken` - 75 edges
6. `Kind` - 74 edges
7. `Kind` - 73 edges
8. `Kind` - 68 edges
9. `Kind` - 65 edges
10. `NavScreen` - 64 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `JetpackItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/JetpackItem.java
- `Content` --references--> `OxygenGeneratorBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlockEntity.java
- `Content` --references--> `OxygenTankItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenTankItem.java
- `Content` --references--> `SpaceSuitItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/SpaceSuitItem.java

## Import Cycles
- None detected.

## Communities (219 total, 125 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 4 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.05
Nodes (8): EuropaMob, RingMob, Bolas, Drifter, Helmling, Pilot, ShepherdMoon, SpokeFan

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - "EuropaTerrain"
Cohesion: 0.11
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (50): IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT (+42 more)

### Community 12 - "DungeonMob"
Cohesion: 0.07
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 18 - "VenusVolcanoes"
Cohesion: 0.14
Nodes (6): IoVolcanoes, Lump, SeismographBlock, Quake, Vent, VenusVolcanoes

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 20 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (8): LeapTest, ApproachTest, NavTest, FreighterWreckLayoutTest, GanymedeTerrainTest, IceStationLayoutTest, IoTerrainTest, MagmaChamberTest

### Community 21 - "SphereMap"
Cohesion: 0.18
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 32 - "KnobLurker"
Cohesion: 0.13
Nodes (3): KnobLurker, Folded, GoHome

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "assertequals"
Cohesion: 0.07
Nodes (4): JumpTest, MoonSkyTest, RingMapTest, LavaTubeLayoutTest

### Community 36 - "IoTerrain"
Cohesion: 0.12
Nodes (15): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+7 more)

### Community 37 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (14): LightningCollectorBlock, PortBlock, FusionReactorBlock, CleopatraAltarBlock, CraneConsoleBlock, DirectionFinderBlock, Piece, KrakenAltarBlock (+6 more)

### Community 38 - ".smooth"
Cohesion: 0.14
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.07
Nodes (18): Cloud, Grain, Spoke, Swirl, LavaParticles, Blob, Fountain, Gas (+10 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "net.minecraft.world.phys.AABB"
Cohesion: 0.07
Nodes (9): BolasRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, NeedleRenderer, SlingerRenderer, SpannerRenderer (+1 more)

### Community 45 - "ClientShips.java"
Cohesion: 0.13
Nodes (5): ClientShips, Entry, LevelExtractorMixin, MinecraftMixin, MultiPlayerGameModeMixin

### Community 47 - "NeedleWalker"
Cohesion: 0.05
Nodes (3): EmberStar, NeedleWalker, Part

### Community 48 - "MarsDensity"
Cohesion: 0.16
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.12
Nodes (5): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step, FluidStacksResourceHandler

### Community 56 - "Plan"
Cohesion: 0.14
Nodes (3): Plan, LightningStationLayout, JupiterBuildsTest

### Community 57 - "JovianDensity"
Cohesion: 0.13
Nodes (7): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION

### Community 60 - "CallistoTerrain"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "DriftRockRenderer.java"
Cohesion: 0.12
Nodes (3): DriftRockRenderer, State, DriftRock

### Community 62 - "ServerTests"
Cohesion: 0.09
Nodes (3): ServerTests, Test, RamTest

### Community 67 - "GanymedeTerrain"
Cohesion: 0.20
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 71 - ".registerGoals"
Cohesion: 0.08
Nodes (7): WaterAvoidingRandomStrollGoal, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomStrollGoal

### Community 72 - "RiftSpanner"
Cohesion: 0.04
Nodes (4): Part, Parted, RiftSpanner, TippingSlab

### Community 74 - "com.mojang.serialization.MapCodec"
Cohesion: 0.03
Nodes (33): OilField, AcidGeyserFeature, CallistoBase, CleopatraFeature, CloudStation, Piece, EuropaStation, Piece (+25 more)

### Community 77 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.02
Nodes (15): CraterLeaper, Satellite, AuroraWraith, DeepEater, Floater, IceSwarmer, Sinkling, MarsMob (+7 more)

### Community 78 - "TankScreen.java"
Cohesion: 0.07
Nodes (6): SuitPanel, AvatarRenderStateModifier, SuitSlot, TankMenu, Open, Slot

### Community 79 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.11
Nodes (5): AbstractArrowMixin, ClientPacketListenerMixin, GeoArmorRendererMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 82 - "ShipRenderer.java"
Cohesion: 0.08
Nodes (6): GantryRenderer, Frame, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "mth"
Cohesion: 0.10
Nodes (4): Jupiter, SaturnRings, Spokes, Titan

### Community 84 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.10
Nodes (3): GasScoop, ShipSync, ShipyardData

### Community 85 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.08
Nodes (3): AshClump, FilingSwarm, Shard

### Community 86 - "SpaceRS.java"
Cohesion: 0.09
Nodes (10): Air, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload (+2 more)

### Community 91 - "JupiterAir"
Cohesion: 0.10
Nodes (3): JupiterSkyFx, JupiterAir, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 95 - "SpaceSuitItem.java"
Cohesion: 0.07
Nodes (3): Tank, SpaceSuitItem, BlueprintItem

### Community 96 - "RigBlockEntity"
Cohesion: 0.11
Nodes (3): RigBlockEntity, SimpleEnergyHandler, FluidStacksResourceHandler

### Community 99 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.09
Nodes (3): JetpackItem, OxygenTankItem, Container

### Community 101 - "CelestialBody.java"
Cohesion: 0.09
Nodes (6): Piece, Site, BASE, OUTPOST, NearTubeFilter, PolarFilter

### Community 106 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.11
Nodes (3): Flier, Hull, LightningEel

### Community 108 - "EuropaDensity"
Cohesion: 0.13
Nodes (6): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler

### Community 109 - "net.minecraft.core.Direction"
Cohesion: 0.05
Nodes (7): CableBlock, Face, Net, Multiblock, HeatShieldBlockEntity, Piece, Piece

### Community 111 - "RingTerrain"
Cohesion: 0.14
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 112 - ".toWorld"
Cohesion: 0.19
Nodes (3): ContainerOpenersCounterMixin, ServerLevelMixin, SoundEngineMixin

### Community 113 - "ShipPhysics"
Cohesion: 0.09
Nodes (8): RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 114 - ".struck"
Cohesion: 0.16
Nodes (3): JupiterHazards, Reentry, RingHazards

### Community 115 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (14): CraterDensity, INSTANCE, POLE, MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, PhobosDensity, DEIMOS_HEIGHT (+6 more)

### Community 118 - "ElectrolyzerMenu"
Cohesion: 0.10
Nodes (4): ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 122 - "Ship"
Cohesion: 0.08
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 124 - "CelestialBody"
Cohesion: 0.12
Nodes (5): EnvironmentAttributeSystemMixin, Autopilot, CelestialBody, Look, Space

### Community 125 - ".fbm"
Cohesion: 0.12
Nodes (10): TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND, SOIL (+2 more)

### Community 126 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 128 - "org.joml.Quaterniondc"
Cohesion: 0.18
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 132 - "RingDensity"
Cohesion: 0.17
Nodes (4): RingDensity, RINGS_BLOCK, RINGS_SOLID, Sampler

### Community 133 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.04
Nodes (5): LanternJelly, Newt, Weaver, Entity, Entity

### Community 135 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (16): OilSlickBlock, RigBlock, CasingBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, RefineryBurnerBlock (+8 more)

### Community 139 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.08
Nodes (11): BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, ItemMixin, LevelMixin, PlayerChunkSenderMixin, PlayerListMixin (+3 more)

### Community 144 - "MirrorBeetle"
Cohesion: 0.09
Nodes (4): CallistoMob, FrostTick, MirrorBeetle, Aim

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 147 - "PlumeColony"
Cohesion: 0.05
Nodes (4): PlumeColony, Swimmer, LookControl, VentCrab

### Community 148 - "ServerTests.java"
Cohesion: 0.11
Nodes (3): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 152 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.07
Nodes (6): IoMob, JupiterMob, GasLeech, PhobosMob, LookControl, VenusMob

### Community 153 - "JovianDensity.java"
Cohesion: 0.11
Nodes (8): Rule, RuleEvaluator, GanymedeRule, RuleEvaluator, IoRule, Rule, Rule, RuleEvaluator

### Community 158 - "net.minecraft.world.level.levelgen.densityfunction.DensitySampler"
Cohesion: 0.12
Nodes (7): Sampler, Sampler, Sampler, Sampler, Sampler, Sampler, Sampler

### Community 159 - "ShipHud.java"
Cohesion: 0.09
Nodes (6): MachineScreen, SurveyScreen, SurveyPayload, MachinePayload, GantryStartPayload, TransitionPayload

### Community 162 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.15
Nodes (4): BaseFireBlockMixin, ClientLevelMixin, InventoryMenuMixin, ParticleMixin

### Community 163 - ".SpaceRSClient"
Cohesion: 0.11
Nodes (4): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, SpokeFx

### Community 173 - "TitanSkyFx"
Cohesion: 0.17
Nodes (3): TitanSkyFx, TitanAir, TitanAirTest

### Community 175 - "Burrower"
Cohesion: 0.07
Nodes (4): MercuryMob, Burrower, Snail, Strider

### Community 176 - ".SpaceRS"
Cohesion: 0.06
Nodes (8): Heat, RidePayload, Post, CALLISTO, EUROPA, GANYMEDE, IO, Europa

### Community 181 - "Content"
Cohesion: 0.02
Nodes (22): Content, OxygenCandleItem, OxygenGeneratorBlock, CrudeOilBlock, GeneratorBlock, BatteryBlock, BatteryBlockEntity, ElectrolyzerBlock (+14 more)

### Community 183 - "TitanDensity"
Cohesion: 0.17
Nodes (4): TitanDensity, TITAN_GROUND, TITAN_HEIGHT, TITAN_REGION

### Community 188 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 190 - "Ground"
Cohesion: 0.29
Nodes (7): Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH

### Community 200 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (5): SystemRenderer, Body, SkyRendererMixin, Approach, RingMap

### Community 204 - "net.minecraft.network.chat.Component"
Cohesion: 0.09
Nodes (4): ElectrolyzerScreen, TankScreen, Tab, Nav

### Community 209 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

## Knowledge Gaps
- **558 isolated node(s):** `CLAW`, `CLUB`, `SHOVEL`, `LURE`, `REST` (+553 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1265 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **125 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `net.minecraft.world.phys.Vec3`, `DungeonMob`, `Core`, `.register`, `JupiterMob.java`, `VenusVolcanoes`, `StormLeviathan`, `Worm`, `net.neoforged.neoforge.registries.DeferredHolder`, `GantryBlockEntity`, `TankSlots.java`, `KnobLurker`, `net.minecraft.core.BlockPos`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `net.minecraft.world.phys.AABB`, `VentKraken`, `Roller`, `NeedleWalker`, `net.minecraft.world.entity.Entity`, `CrustRaft`, `SpaceRSClient.java`, `SpaceRSJei.java`, `ElectrolyzerBlockEntity`, `GeothermalBlockEntity`, `DriftRockRenderer.java`, `RefineryBlockEntity`, `Shipyard.java`, `PumpjackBlockEntity`, `RiftSpanner`, `com.mojang.serialization.MapCodec`, `Hopper`, `net.minecraft.sounds.SoundEvent`, `TankScreen.java`, `mth`, `net.minecraft.world.entity.LivingEntity`, `SpaceRS.java`, `CinderHoop`, `SeismicBlockEntity`, `Seat`, `SpaceSuitItem.java`, `net.minecraft.world.item.ItemStack`, `RiftEel`, `Eater`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.core.Direction`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `GantryRenderer.java`, `GeneratorBlockEntity`, `ElectrolyzerMenu`, `hashmap`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.world.level.block.state.BlockState`, `FrostEater`, `DustParticles.java`, `Slinger`, `MirrorBeetle`, `EchoHunter`, `PlumeColony`, `ServerTests.java`, `net.minecraft.world.entity.EntityType`, `JovianDensity.java`, `DustWebBlock.java`, `Lurker`, `ShipHud.java`, `Burrower`, `OxygenGeneratorBlockEntity`, `net.minecraft.network.chat.Component`?**
  _High betweenness centrality (0.155) - this node is a cross-community bridge._
- **What connects `CLAW`, `CLUB`, `SHOVEL` to the rest of the system?**
  _558 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `VentKraken` connect `VentKraken` to `JupiterMob.java`, `net.minecraft.core.BlockPos`, `net.minecraft.world.phys.AABB`, `RiftSpanner`, `SpaceRS.java`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Part`, `Act`, `Arm`, `Content`, `Kind`, `.registerControllers`?**
  _High betweenness centrality (0.028) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.08084163898117387 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `.findGenerationPoint`, `Plan`, `com.mojang.serialization.MapCodec`, `RefineryLayout`, `.hash`, `TankerWreckLayout`, `.crosses`?**
  _High betweenness centrality (0.022) - this node is a cross-community bridge._
- **Should `net.minecraft.world.phys.Vec3` be split into smaller, more focused modules?**
  _Cohesion score 0.05343993267410057 - nodes in this community are weakly interconnected._