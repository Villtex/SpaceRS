# Graph Report - SpaceRS  (2026-12-17)

## Corpus Check
- 231 files · ~163,914 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3854 nodes · 12767 edges · 124 communities (50 shown, 74 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 453 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `72a72cea`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- ShipSync.java
- GantryBlockEntity
- Override
- SpaceRS.java
- Kind
- RigidBody
- LivelyRenderer
- .SpaceRSClient
- Override
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- VenusVolcanoes.java
- VenusVolcanoes
- TankSlots.java
- ElectrolyzerBlockEntity
- SystemRenderer.java
- Temperature
- .SpaceRSClient
- net.minecraft.sounds.SoundEvent
- Art
- BlueprintItem
- Content.java
- CelestialBody
- Kind
- net.minecraft.world.phys.Vec3
- net.minecraft.util.RandomSource
- PhobosTerrain
- net.minecraft.core.Direction
- ShieldFx
- CelestialBody.java
- .postProcess
- Kind
- MarsTerrain
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- Colossus
- SuitSlot
- NavScreen
- SpaceSuitItem
- FreighterWreckLayout
- MercuryTerrain
- VenusTerrain
- ElectrolyzerScreen.java
- org.joml.Vector3d
- ElectrolyzerMenu.java
- ShipHud
- ServerTests.java
- VenusProbeLayout
- net.neoforged.neoforge.network.handling.IPayloadContext
- net.minecraft.server.level.ServerPlayer
- Nav
- ClientLevelMixin.java
- net.minecraft.world.entity.EntityType
- Open
- net.minecraft.world.phys.AABB
- SpaceRSJei.java
- ServerGamePacketListenerImplMixin.java
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.client.gui.GuiGraphicsExtractor
- Shipyard.java
- .register
- OxygenGeneratorBlockEntity
- Ship
- LowGravity
- EnvironmentAttributeSystemMixin.java
- RigBlockEntity
- HeatShieldBlockEntity
- SuitPanel.java
- net.minecraft.world.item.ItemStack
- Override
- ShipRenderer.java
- EntityMixin.java
- ClientShips
- .LivelyRenderer
- CloudStationLayout
- .toSphere
- .glowing
- JupiterSkyFx.java
- .amount
- JupiterAir
- FuelTankBlockEntity
- .temperature
- .plan
- .postProcess
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- BatteryBlockEntity
- com.geckolib.animatable.instance.AnimatableInstanceCache
- com.mojang.blaze3d.vertex.VertexConsumer
- IceStationLayout
- NoiseBasedChunkGeneratorMixin.java
- .tick
- DustStormFx
- net.minecraft.core.BlockPos
- .bump
- .of
- Seat
- net.minecraft.world.level.Level
- GantryRenderer
- SulfurMineLayoutTest
- net.minecraft.world.entity.player.Inventory
- EntityMixin.java
- .height
- Shipyard.java
- RefineryBlockEntity.java
- SeismicBlockEntity
- GantryStartPayload
- .axis

## God Nodes (most connected - your core abstractions)
1. `Content` - 181 edges
2. `Ship` - 77 edges
3. `NavScreen` - 64 edges
4. `Kind` - 58 edges
5. `GantryBlockEntity` - 57 edges
6. `CleopatraGuardian` - 55 edges
7. `Shipyard` - 50 edges
8. `Art` - 48 edges
9. `Colossus` - 47 edges
10. `Kind` - 45 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `SulfurMine` --references--> `Kind`  [EXTRACTED]
  src/main/java/de/spacers/world/SulfurMine.java → src/main/java/de/spacers/world/SulfurMineLayout.java
- `PumpjackBlockEntity` --inherits--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/PumpjackBlockEntity.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (124 total, 74 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (11): Brood, FrostEater, Jelly, Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray, Runner (+3 more)

### Community 4 - "SpaceRS.java"
Cohesion: 0.04
Nodes (12): SurveyPayload, Bar, EnginePayload, GantryPreviewPayload, PilotPayload, RidePayload, ShipsPayload, SteerPayload (+4 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 11 - ".SpaceRSClient"
Cohesion: 0.12
Nodes (4): GantryHologram, Holo, VenusSkyFx, AssistPayload

### Community 12 - "Override"
Cohesion: 0.06
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.08
Nodes (12): Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER (+4 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (24): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 16 - "VenusVolcanoes.java"
Cohesion: 0.07
Nodes (6): ApproachTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MagmaChamberTest, MarsCavesTest

### Community 24 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS, DISH (+10 more)

### Community 28 - "CelestialBody"
Cohesion: 0.17
Nodes (4): Approach, Autopilot, CelestialBody, Look

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "net.minecraft.util.RandomSource"
Cohesion: 0.03
Nodes (16): OilField, Piece, AcidGeyserFeature, CleopatraFeature, CloudStation, FreighterWreck, Piece, HollowSnailFeature (+8 more)

### Community 32 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.09
Nodes (4): CableBlock, Face, Net, Multiblock

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "Kind"
Cohesion: 0.15
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.13
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.10
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO, DEBRIS_BARREL (+10 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 47 - "SpaceSuitItem"
Cohesion: 0.17
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 49 - "MercuryTerrain"
Cohesion: 0.22
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "org.joml.Vector3d"
Cohesion: 0.12
Nodes (5): SystemRenderer, Body, SphereMap, MoonSkyTest, OrbitTest

### Community 54 - "ShipHud"
Cohesion: 0.13
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 55 - "ServerTests.java"
Cohesion: 0.09
Nodes (3): MothTests, ServerTests, Test

### Community 57 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.14
Nodes (3): MachineScreen, SurveyScreen, MachinePayload

### Community 58 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.09
Nodes (4): ShipSync, Ride, Space, Move

### Community 61 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.05
Nodes (5): AshClump, Ember, PhobosMob, Shard, VenusMob

### Community 62 - "Open"
Cohesion: 0.27
Nodes (3): TankMenu, Open, Slot

### Community 63 - "net.minecraft.world.phys.AABB"
Cohesion: 0.09
Nodes (8): EngineBlock, GasScoop, ShipPhysics, Body, Contact, Engine, Hull, Parts

### Community 64 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.12
Nodes (5): AbstractArrowMixin, ClientPacketListenerMixin, GeoArmorRendererMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.08
Nodes (5): ClientChunkCacheMixin, IrisMixin, ItemMixin, PlayerMixin, ServerLevelMixin

### Community 67 - "net.minecraft.client.gui.GuiGraphicsExtractor"
Cohesion: 0.15
Nodes (3): GantryScreen, Cube, ModernGui

### Community 69 - "Shipyard.java"
Cohesion: 0.11
Nodes (4): BlockItemMixin, PlayerListMixin, ServerPlayerGameModeMixin, Shipyard

### Community 72 - "Ship"
Cohesion: 0.10
Nodes (3): Jump, Ship, ShipyardData

### Community 78 - "SuitPanel.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.04
Nodes (10): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider (+2 more)

### Community 82 - "ShipRenderer.java"
Cohesion: 0.09
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips"
Cohesion: 0.11
Nodes (5): ClientShips, Entry, LevelExtractorMixin, MinecraftMixin, MultiPlayerGameModeMixin

### Community 91 - "JupiterAir"
Cohesion: 0.10
Nodes (9): JupiterSkyFx, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER (+1 more)

### Community 101 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.15
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 108 - "DustStormFx"
Cohesion: 0.09
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 110 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (14): OilSlickBlock, RigBlock, CasingBlock, SolarPanelBlock, BlockEntity, CockpitBlock, GantryRailBlock, NavComputerBlock (+6 more)

### Community 119 - "net.minecraft.world.level.Level"
Cohesion: 0.04
Nodes (13): OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, GantryBlock, HeatShieldBlock (+5 more)

### Community 128 - "EntityMixin.java"
Cohesion: 0.18
Nodes (3): Frame, AbstractInterpolationHandlerMixin, RidingInterpolation

### Community 131 - "Shipyard.java"
Cohesion: 0.11
Nodes (7): ChunkGeneratorMixin, ContainerOpenersCounterMixin, ServerGamePacketListenerAccessor, SkyRendererMixin, SoundEngineMixin, SteppedInterpolationDataAccessor, WorldBorderMixin

## Knowledge Gaps
- **174 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+169 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 552 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **74 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `SpaceRS.java`, `Override`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `net.minecraft.sounds.SoundEvent`, `BlueprintItem`, `net.minecraft.util.RandomSource`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `ServerTests.java`, `net.minecraft.world.entity.EntityType`, `Open`, `net.minecraft.world.phys.AABB`, `Override`, `net.minecraft.core.BlockPos`, `net.minecraft.world.level.Level`, `net.minecraft.world.entity.player.Inventory`?**
  _High betweenness centrality (0.117) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _174 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `IceStationLayout`, `VenusVolcanoes.java`, `net.minecraft.util.RandomSource`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.08959899749373433 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `VenusVolcanoes.java`, `CloudStationLayout`, `net.minecraft.util.RandomSource`?**
  _High betweenness centrality (0.022) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.03387076615423072 - nodes in this community are weakly interconnected._