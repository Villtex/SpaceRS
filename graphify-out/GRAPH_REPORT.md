# Graph Report - SpaceRS  (2026-12-23)

## Corpus Check
- 277 files · ~227,620 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 5051 nodes · 16468 edges · 160 communities (67 shown, 93 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 629 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `61db7734`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- CallistoBase.java
- Colossus
- Override
- net.minecraft.sounds.SoundEvent
- Kind
- JupiterArt
- EuropaTerrain
- .SpaceRSClient
- DungeonMob
- Writer
- identifier
- Core
- .register
- JupiterMob.java
- VenusVolcanoes
- TankSlots.java
- CelestialBody.java
- SystemRenderer.java
- net.minecraft.server.level.ServerPlayer
- Kind
- Override
- Art
- Content
- GantryBlockEntity
- Kind
- Ship
- Kind
- net.minecraft.core.BlockPos
- Kind
- ShieldFx
- org.junit.jupiter.api.Test
- .fbm
- GeneratorBlockEntity.java
- .smooth
- CleopatraGuardian
- net.minecraft.core.particles.SimpleParticleType
- Art
- Override
- GantryRenderer.java
- VentKraken
- ClientShips.java
- Kind
- VenusVolcanoes.java
- net.minecraft.world.level.Level
- MercuryTerrain
- VenusTerrain
- CableBlock.java
- org.joml.Vector3d
- Override
- SpaceRSClient.java
- SpaceRSJei.java
- .block
- OxygenGeneratorBlockEntity.java
- .tick
- net.minecraft.world.level.levelgen.structure.BoundingBox
- .at
- net.minecraft.world.entity.EntityType
- ServerTests
- .height
- Plan
- ServerGamePacketListenerImplMixin.java
- VentCrab
- .height
- net.minecraft.client.gui.GuiGraphicsExtractor
- org.spongepowered.asm.mixin.injection.Inject
- .register
- .bump
- .temperature
- Leaper
- .toSphere
- PlumeColony
- com.mojang.blaze3d.vertex.VertexConsumer
- KnobLurker
- TankScreen.java
- EuropaStationLayout
- Part
- ShipRenderer.java
- SpaceRS.java
- net.minecraft.network.chat.Component
- .postProcess
- ShipSync.java
- EchoHunter
- CloudStationLayout
- IceStationLayout
- .hash
- JupiterAir
- DustStormFx
- net.minecraft.server.level.ServerLevel
- SulfurMineLayout
- .postProcess
- ElectrolyzerBlockEntity.java
- CallistoBaseLayout
- HeatShieldBlockEntity.java
- net.minecraft.world.item.Item
- MachinePayload
- net.minecraft.core.Direction
- GantryHologram.java
- PhobosTerrain
- GantryScreen
- ShipHud.java
- DeepEater
- RefineryLayout
- Roller
- net.minecraft.world.level.block.state.BlockState
- .postProcess
- Shipyard.java
- net.minecraft.world.phys.AABB
- NoiseBasedChunkGeneratorMixin.java
- BatteryBlock
- SpaceSuitItem.java
- Temperature
- ApproachTest
- net.minecraft.world.level.block.Block
- PlayerListMixin.java
- SulfurMineLayoutTest
- Nav
- Seat
- LowGravity.java
- net.minecraft.world.entity.player.Inventory
- Hopper
- RigBlockEntity.java
- net.minecraft.world.phys.Vec3
- TankerWreckLayout
- .height
- org.spongepowered.asm.mixin.Mixin
- .height
- JumpDriveBlockEntity
- .SpaceRS
- TankMenu
- SurveyScreen.java
- net.minecraft.util.RandomSource
- .axis
- MultiPlayerGameModeMixin.java
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- net.neoforged.neoforge.registries.DeferredHolder
- EngineSound
- EuropaMob
- .azimuth
- Shard
- LightGoal
- Swimmer
- Act
- Ball
- RiftEel
- EnvironmentAttributeSystemMixin.java
- SonarBlock
- Kind
- net.minecraft.world.level.block.LiquidBlock
- Piece

## God Nodes (most connected - your core abstractions)
1. `Content` - 237 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 77 edges
4. `Kind` - 75 edges
5. `VentKraken` - 75 edges
6. `Kind` - 68 edges
7. `NavScreen` - 64 edges
8. `Kind` - 58 edges
9. `GantryBlockEntity` - 57 edges
10. `StormLeviathan` - 57 edges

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

## Communities (160 total, 93 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "CallistoBase.java"
Cohesion: 0.08
Nodes (9): OilField, CallistoBase, CloudStation, FreighterWreck, IceStation, JupiterBuild, LavaTube, SulfurMine (+1 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (12): VenusMob, Brood, FrostEater, Jelly, Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray (+4 more)

### Community 4 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (5): CraterLeaper, AuroraWraith, Floater, IceSwarmer, Sinkling

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - "EuropaTerrain"
Cohesion: 0.11
Nodes (14): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+6 more)

### Community 12 - "DungeonMob"
Cohesion: 0.07
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "identifier"
Cohesion: 0.04
Nodes (42): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+34 more)

### Community 18 - "VenusVolcanoes"
Cohesion: 0.16
Nodes (3): IoVolcanoes, Vent, VenusVolcanoes

### Community 19 - "TankSlots.java"
Cohesion: 0.07
Nodes (4): Air, SuitSlot, Container, TankSlots

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "Override"
Cohesion: 0.07
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "Ship"
Cohesion: 0.09
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 31 - "Kind"
Cohesion: 0.16
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 32 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (6): LightningCollectorBlock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock, SealBlock, StationConsoleBlock

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.21
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (6): LeapTest, JumpTest, MoonSkyTest, GanymedeTerrainTest, IoTerrainTest, LavaTubeLayoutTest

### Community 36 - ".fbm"
Cohesion: 0.14
Nodes (15): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+7 more)

### Community 37 - "GeneratorBlockEntity.java"
Cohesion: 0.07
Nodes (3): GeneratorBlockEntity, BatteryBlockEntity, StationMachineBlockEntity

### Community 38 - ".smooth"
Cohesion: 0.14
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 40 - "net.minecraft.core.particles.SimpleParticleType"
Cohesion: 0.07
Nodes (16): Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Gas, Plume (+8 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 43 - "GantryRenderer.java"
Cohesion: 0.08
Nodes (4): KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 45 - "ClientShips.java"
Cohesion: 0.10
Nodes (6): ClientShips, Entry, ClientLevelMixin, InventoryMenuMixin, MinecraftMixin, ParticleMixin

### Community 46 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 47 - "VenusVolcanoes.java"
Cohesion: 0.08
Nodes (3): Europa, Jupiter, Mars

### Community 48 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (5): OxygenCandleItem, PortBlock, CleopatraAltarBlock, KrakenAltarBlock, StormAltarBlock

### Community 50 - "VenusTerrain"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "CableBlock.java"
Cohesion: 0.12
Nodes (3): CableBlock, Face, Net

### Community 52 - "org.joml.Vector3d"
Cohesion: 0.06
Nodes (9): SystemRenderer, Body, Approach, Autopilot, CelestialBody, Look, Space, SphereMap (+1 more)

### Community 53 - "Override"
Cohesion: 0.04
Nodes (10): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider (+2 more)

### Community 54 - "SpaceRSClient.java"
Cohesion: 0.05
Nodes (4): ElectrolyzerRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.13
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 59 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.09
Nodes (3): Piece, Piece, Piece

### Community 60 - ".at"
Cohesion: 0.18
Nodes (6): CallistoTerrain, Crater, Point, GanymedeTerrain, Point, Ray

### Community 61 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.09
Nodes (3): AshClump, Ember, PhobosMob

### Community 64 - "Plan"
Cohesion: 0.17
Nodes (3): Plan, LightningStationLayout, JupiterBuildsTest

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.18
Nodes (3): ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 69 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.09
Nodes (5): ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, PlayerChunkSenderMixin, PlayerMixin

### Community 77 - "KnobLurker"
Cohesion: 0.05
Nodes (8): CallistoMob, FrostTick, KnobLurker, Folded, GoHome, MirrorBeetle, Aim, Flee

### Community 78 - "TankScreen.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.09
Nodes (6): GantryRenderer, Frame, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRS.java"
Cohesion: 0.07
Nodes (13): Open, SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload (+5 more)

### Community 92 - "DustStormFx"
Cohesion: 0.14
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.10
Nodes (3): GasScoop, ShipSync, ShipyardData

### Community 96 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.03
Nodes (8): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, ElectrolyzerBlockEntity, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 101 - "net.minecraft.core.Direction"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 106 - "DeepEater"
Cohesion: 0.04
Nodes (11): JupiterMob, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, GasLeech, DrinkGoal, NearestAttackableTargetGoal<> (+3 more)

### Community 110 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.06
Nodes (8): GeneratorBlock, RigBlock, CasingBlock, SolarPanelBlock, BlockEntity, FusionReactorBlock, RefineryBurnerBlock, AcidVentBlock

### Community 112 - "Shipyard.java"
Cohesion: 0.10
Nodes (3): ItemMixin, ServerLevelMixin, Shipyard

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.09
Nodes (8): RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 116 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (4): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, Jump

### Community 119 - "net.minecraft.world.level.block.Block"
Cohesion: 0.05
Nodes (12): OxygenGeneratorBlock, CockpitBlock, FuelTankBlock, GantryBlock, GantryRailBlock, HeatShieldBlock, Emitter, JumpDriveBlock (+4 more)

### Community 125 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.11
Nodes (4): ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 127 - "RigBlockEntity.java"
Cohesion: 0.10
Nodes (4): ElectrolyzerBlock, EngineBlock, SeafloorRockBlock, SeleniteBlock

### Community 128 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.12
Nodes (5): AbstractInterpolationHandlerMixin, EntityMixin, ServerGamePacketListenerAccessor, SteppedInterpolationDataAccessor, RidingInterpolation

### Community 131 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.12
Nodes (8): AbstractArrowMixin, ContainerOpenersCounterMixin, GeoArmorRendererMixin, LevelExtractorMixin, ServerPlayerGameModeMixin, SkyRendererMixin, SoundEngineMixin, WorldBorderMixin

### Community 137 - "net.minecraft.util.RandomSource"
Cohesion: 0.09
Nodes (10): Piece, AcidGeyserFeature, CleopatraFeature, Rule, HoarfrostFeature, HollowSnailFeature, IoRule, KrakenAltarFeature (+2 more)

### Community 145 - ".azimuth"
Cohesion: 0.23
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 157 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

## Knowledge Gaps
- **384 isolated node(s):** `YELLOW`, `ORANGE`, `RED`, `FROST`, `CRUST` (+379 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 893 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **93 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `CallistoBase.java`, `Override`, `net.minecraft.sounds.SoundEvent`, `DungeonMob`, `identifier`, `Core`, `.register`, `JupiterMob.java`, `TankSlots.java`, `SystemRenderer.java`, `net.minecraft.server.level.ServerPlayer`, `Override`, `ServerTests.java`, `GantryBlockEntity`, `net.minecraft.core.BlockPos`, `GeneratorBlockEntity.java`, `CleopatraGuardian`, `net.minecraft.core.particles.SimpleParticleType`, `Override`, `GantryRenderer.java`, `VentKraken`, `VenusVolcanoes.java`, `net.minecraft.world.level.Level`, `org.joml.Vector3d`, `Override`, `SpaceRSClient.java`, `OxygenGeneratorBlockEntity.java`, `net.minecraft.world.entity.EntityType`, `VentCrab`, `PlumeColony`, `KnobLurker`, `SpaceRS.java`, `net.minecraft.network.chat.Component`, `EchoHunter`, `ElectrolyzerBlockEntity.java`, `net.minecraft.world.item.Item`, `DeepEater`, `Roller`, `net.minecraft.world.level.block.state.BlockState`, `SpaceSuitItem.java`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.entity.player.Inventory`, `Hopper`, `RigBlockEntity.java`, `TankMenu`, `net.minecraft.util.RandomSource`, `net.neoforged.neoforge.registries.DeferredHolder`, `RiftEel`, `SonarBlock`, `net.minecraft.world.level.block.LiquidBlock`?**
  _High betweenness centrality (0.150) - this node is a cross-community bridge._
- **What connects `YELLOW`, `ORANGE`, `RED` to the rest of the system?**
  _384 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `Kind`, `.block`, `Plan`, `.hash`, `JupiterAir`, `RefineryLayout`, `TankerWreckLayout`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `CallistoBase.java` be split into smaller, more focused modules?**
  _Cohesion score 0.0800438596491228 - nodes in this community are weakly interconnected._
- **Why does `Writer` connect `Writer` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.util.RandomSource`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.10409745293466224 - nodes in this community are weakly interconnected._