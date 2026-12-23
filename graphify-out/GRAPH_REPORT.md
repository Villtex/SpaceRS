# Graph Report - SpaceRS  (2026-12-23)

## Corpus Check
- 293 files · ~255,396 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 5589 nodes · 18131 edges · 167 communities (80 shown, 87 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 677 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `3263fa73`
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
- net.minecraft.sounds.SoundEvent
- Writer
- Kind
- Core
- .register
- VenusVolcanoes
- TankSlots.java
- ShipyardData
- net.minecraft.server.level.ServerLevel
- Kind
- Override
- Art
- StationConsoleBlock
- Content
- GantryBlockEntity
- Kind
- Pose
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
- GantryRenderer.java
- VentKraken
- ClientShips
- Override
- NeedleWalker
- net.minecraft.world.level.block.state.BlockState
- .fbm
- VenusTerrain
- ShipHud
- net.minecraft.world.phys.Vec3
- SpaceRSClient.java
- SpaceRSJei.java
- Plan
- .terrainSalts
- EmberStar
- GeothermalBlockEntity
- CallistoTerrain
- net.minecraft.world.entity.EntityType
- ServerTests
- WinchCage
- IoObservatoryLayout
- ServerGamePacketListenerImplMixin.java
- Floater
- GanymedeTerrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- net.minecraft.world.entity.EquipmentSlot
- .register
- .bump
- SkyRendererMixin.java
- ListeningPostLayout
- SphereMap
- PlumeColony
- com.mojang.blaze3d.vertex.VertexConsumer
- OxygenGeneratorBlockEntity.java
- SuitPanel.java
- EuropaStationLayout
- AcidVentBlock.java
- ShipRenderer.java
- SpaceRS.java
- ModernGui
- Arm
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
- Hunter
- MarsDensity
- Piece
- DeepEater
- PhobosTerrain
- GantryScreen
- GeneratorBlockEntity
- Flier
- RefineryLayout
- .of
- Builder
- net.minecraft.core.BlockPos
- net.minecraft.world.phys.AABB
- Shipyard.java
- LightningEel
- SpaceSuitItem.java
- Temperature
- NavMenu
- ListeningPostLayoutTest
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- SulfurMineLayoutTest
- NoiseBasedChunkGeneratorMixin.java
- Post
- CelestialBody
- org.joml.Vector3d
- .hash
- EntityMixin.java
- TankerWreckLayout
- FuelTankBlockEntity
- org.spongepowered.asm.mixin.Mixin
- GantryRenderer
- LanternJelly
- IoVolcanoes
- .postProcess
- net.neoforged.neoforge.network.handling.IPayloadContext
- com.mojang.serialization.MapCodec
- Nav
- org.spongepowered.asm.mixin.injection.Inject
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- NavComputerBlockEntity
- .orbit
- Piece
- .azimuth
- .height
- Act
- Ball
- JumpCost
- Kind
- RefineryBlockEntity.java
- SeismicBlockEntity
- IoObservatoryLayoutTest
- net.minecraft.network.chat.Component
- OxygenTankItem
- LowGravity.java
- PumpjackBlockEntity
- Part
- .SpaceRS
- .at
- .axis

## God Nodes (most connected - your core abstractions)
1. `Content` - 260 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 77 edges
4. `Kind` - 76 edges
5. `VentKraken` - 75 edges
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

## Communities (167 total, 87 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "CallistoBase.java"
Cohesion: 0.04
Nodes (15): OilField, CallistoBase, CloudStation, EuropaStation, Piece, FreighterWreck, Piece, IceStation (+7 more)

### Community 2 - "Colossus"
Cohesion: 0.06
Nodes (12): Colossus, Ember, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA (+4 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (14): Brood, FrostEater, Jelly, Lurker, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal (+6 more)

### Community 4 - "JumpDriveBlockEntity"
Cohesion: 0.13
Nodes (3): Entity, JumpDriveBlockEntity, Entity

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

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.04
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, IceSwarmer, Sinkling

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "Override"
Cohesion: 0.07
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "StationConsoleBlock"
Cohesion: 0.13
Nodes (4): CraneConsoleBlock, Piece, StationConsoleBlock, StationMachineBlockEntity

### Community 27 - "Content"
Cohesion: 0.03
Nodes (3): Content, MothTests, CrudeOilBlock

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Kind"
Cohesion: 0.22
Nodes (6): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK

### Community 32 - "CraterLeaper"
Cohesion: 0.04
Nodes (8): CallistoMob, CraterLeaper, KnobLurker, Folded, GoHome, MirrorBeetle, Aim, Flee

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (3): ApproachTest, LavaTubeLayoutTest, MagmaChamberTest

### Community 36 - ".at"
Cohesion: 0.10
Nodes (16): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+8 more)

### Community 37 - "net.minecraft.world.level.Level"
Cohesion: 0.03
Nodes (17): OxygenCandleItem, TankMenu, Slot, ElectrolyzerMenu, Slot, PortBlock, FuelTankBlock, CleopatraAltarBlock (+9 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.14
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

### Community 42 - "Override"
Cohesion: 0.05
Nodes (7): EngineSound, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 43 - "GantryRenderer.java"
Cohesion: 0.08
Nodes (5): KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, NeedleRenderer, SlingerRenderer

### Community 45 - "ClientShips"
Cohesion: 0.15
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 46 - "Override"
Cohesion: 0.04
Nodes (9): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider (+1 more)

### Community 47 - "NeedleWalker"
Cohesion: 0.09
Nodes (3): IoMob, NeedleWalker, Part

### Community 48 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (23): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock (+15 more)

### Community 49 - ".fbm"
Cohesion: 0.17
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 54 - "SpaceRSClient.java"
Cohesion: 0.06
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.13
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 59 - "GeothermalBlockEntity"
Cohesion: 0.12
Nodes (3): ElectrolyzerRenderer, GeothermalRenderer, GeothermalBlockEntity

### Community 60 - "CallistoTerrain"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.14
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 67 - "GanymedeTerrain"
Cohesion: 0.23
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 69 - "net.minecraft.world.entity.EquipmentSlot"
Cohesion: 0.17
Nodes (3): SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 74 - "SphereMap"
Cohesion: 0.20
Nodes (3): SphereMap, MoonSkyTest, SphereMapTest

### Community 75 - "PlumeColony"
Cohesion: 0.05
Nodes (4): PlumeColony, Swimmer, LookControl, VentCrab

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRS.java"
Cohesion: 0.06
Nodes (13): SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload (+5 more)

### Community 86 - "EuropaDensity"
Cohesion: 0.11
Nodes (6): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler

### Community 91 - "JupiterAir"
Cohesion: 0.11
Nodes (3): JupiterSkyFx, JupiterAir, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.09
Nodes (7): DustStormFx, Devil, Howl, VenusSkyFx, Mars, Wind, WindTest

### Community 93 - "Ship"
Cohesion: 0.08
Nodes (7): JupiterHazards, Reentry, Seat, Ship, Ride, Control, Move

### Community 95 - "net.minecraft.core.Direction"
Cohesion: 0.06
Nodes (6): BatteryBlockEntity, CableBlock, Face, Net, Multiblock, Frame

### Community 100 - "MarsDensity"
Cohesion: 0.09
Nodes (14): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+6 more)

### Community 101 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 111 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (15): Piece, LightningCollectorBlock, AcidGeyserFeature, CleopatraFeature, Piece, CoreSummonerBlock, HoarfrostFeature, HollowSnailFeature (+7 more)

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.08
Nodes (9): EngineBlock, RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts (+1 more)

### Community 114 - "Shipyard.java"
Cohesion: 0.11
Nodes (3): BlockItemMixin, ServerPlayerGameModeMixin, Shipyard

### Community 116 - "SpaceSuitItem.java"
Cohesion: 0.09
Nodes (4): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, BlueprintItem

### Community 120 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.14
Nodes (4): ClientLevelMixin, ParticleMixin, PlayerListMixin, ServerLevelMixin

### Community 123 - "Post"
Cohesion: 0.20
Nodes (5): Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 124 - "CelestialBody"
Cohesion: 0.16
Nodes (4): EnvironmentAttributeSystemMixin, Autopilot, CelestialBody, Look

### Community 125 - "org.joml.Vector3d"
Cohesion: 0.16
Nodes (3): SystemRenderer, Body, Approach

### Community 128 - "EntityMixin.java"
Cohesion: 0.17
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 130 - "FuelTankBlockEntity"
Cohesion: 0.17
Nodes (3): FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 131 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.11
Nodes (7): ChunkGeneratorMixin, ContainerOpenersCounterMixin, LevelExtractorMixin, ServerGamePacketListenerAccessor, SoundEngineMixin, SteppedInterpolationDataAccessor, WorldBorderMixin

### Community 133 - "LanternJelly"
Cohesion: 0.04
Nodes (7): EuropaMob, LanternJelly, RiftEel, JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 136 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.14
Nodes (4): MachineScreen, SurveyScreen, Open, MachinePayload

### Community 137 - "com.mojang.serialization.MapCodec"
Cohesion: 0.04
Nodes (29): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, Rule, RuleEvaluator, JovianDensity, GANYMEDE_GROUND (+21 more)

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.08
Nodes (6): ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, ItemMixin, PlayerChunkSenderMixin, PlayerMixin

### Community 145 - ".azimuth"
Cohesion: 0.33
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

### Community 166 - "LowGravity.java"
Cohesion: 0.12
Nodes (4): Leap, LowGravity, LeapTest, LowGravityTest

### Community 171 - ".SpaceRS"
Cohesion: 0.07
Nodes (4): Air, GasScoop, ShipSync, Space

### Community 172 - ".at"
Cohesion: 0.13
Nodes (9): Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH, Point (+1 more)

## Knowledge Gaps
- **498 isolated node(s):** `CALLISTO`, `EUROPA`, `IO`, `GANYMEDE`, `DARK` (+493 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1076 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **87 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `CallistoBase.java`, `Override`, `net.minecraft.sounds.SoundEvent`, `Core`, `.register`, `JupiterMob.java`, `TankSlots.java`, `mth`, `net.minecraft.server.level.ServerLevel`, `Override`, `StationConsoleBlock`, `GantryBlockEntity`, `CraterLeaper`, `net.minecraft.world.level.Level`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `GantryRenderer.java`, `VentKraken`, `Override`, `NeedleWalker`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.phys.Vec3`, `SpaceRSClient.java`, `EmberStar`, `net.minecraft.world.entity.EntityType`, `WinchCage`, `Floater`, `PlumeColony`, `OxygenGeneratorBlockEntity.java`, `AcidVentBlock.java`, `SpaceRS.java`, `CinderHoop`, `Hunter`, `DeepEater`, `Builder`, `net.minecraft.core.BlockPos`, `GantryBlockEntity.java`, `net.minecraft.world.phys.AABB`, `LightningEel`, `SpaceSuitItem.java`, `LanternJelly`, `com.mojang.serialization.MapCodec`, `net.minecraft.network.chat.Component`?**
  _High betweenness centrality (0.137) - this node is a cross-community bridge._
- **What connects `CALLISTO`, `EUROPA`, `IO` to the rest of the system?**
  _498 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `VentKraken` connect `VentKraken` to `net.minecraft.sounds.SoundEvent`, `JupiterMob.java`, `net.minecraft.server.level.ServerLevel`, `Content`, `net.minecraft.world.level.Level`, `GantryRenderer.java`, `SpaceRS.java`, `Arm`, `net.minecraft.core.BlockPos`, `Act`, `Kind`, `Part`, `.toolWay`?**
  _High betweenness centrality (0.054) - this node is a cross-community bridge._
- **Should `CallistoBase.java` be split into smaller, more focused modules?**
  _Cohesion score 0.03789799943646097 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `CallistoBase.java`, `org.junit.jupiter.api.Test`, `IoObservatoryLayout`, `ListeningPostLayout`, `ListeningPostLayoutTest`, `Piece`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.05920745920745921 - nodes in this community are weakly interconnected._