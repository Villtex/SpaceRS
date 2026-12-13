# Graph Report - SpaceRS  (2026-12-13)

## Corpus Check
- 225 files · ~155,192 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3738 nodes · 12415 edges · 127 communities (51 shown, 76 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 435 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `b1d55cb5`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- GantryBlockEntity
- Override
- Kind
- RigidBody
- LivelyRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- Writer
- identifier
- Core
- .SpaceRSClient
- net.minecraft.world.phys.Vec3
- VenusVolcanoes
- net.minecraft.world.item.ItemStack
- net.minecraft.resources.Identifier
- ServerTests.java
- org.junit.jupiter.api.Test
- .postProcess
- Override
- Art
- SpaceSuitItem.java
- Content.java
- .tick
- Kind
- org.joml.Vector3d
- com.mojang.serialization.MapCodec
- PhobosTerrain
- net.minecraft.core.BlockPos
- ShieldFx
- FreighterWreckLayout
- .postProcess
- Kind
- MarsTerrain
- CleopatraGuardian
- Art
- Override
- Colossus
- AcidVentBlock.java
- net.minecraft.client.gui.GuiGraphicsExtractor
- VenusProbeLayout
- net.minecraft.world.level.WorldGenLevel
- MercuryTerrain
- VenusTerrain
- TankMenu
- RigBlockEntity
- net.minecraft.world.entity.player.Inventory
- ShipHud
- CelestialBody
- net.minecraft.world.level.block.entity.BlockEntity
- .SpaceRS
- ServerTests
- .jump
- PolarFilter.java
- .piece
- ApproachTest
- net.minecraft.world.phys.AABB
- FuelTankBlockEntity
- net.minecraft.world.phys.BlockHitResult
- org.spongepowered.asm.mixin.injection.Inject
- GantryScreen
- net.minecraft.world.item.Item
- Air.java
- .register
- BatteryBlock
- net.minecraft.server.level.ServerLevel
- LowGravity.java
- .speed
- .bump
- org.spongepowered.asm.mixin.Mixin
- SuitPanel.java
- GeneratorBlockEntity.java
- Override
- ShipRenderer.java
- ModernGui
- ClientShips.java
- GeneratorBlock
- CloudStationLayout
- HeatShieldBlockEntity
- net.minecraft.world.level.levelgen.structure.BoundingBox
- EngineSound
- org.jspecify.annotations.Nullable
- NavComputerBlock
- CoreSummonerBlock.java
- Temperature
- .axis
- VenusSkyFx
- GantryRenderer.java
- net.minecraft.world.level.storage.ValueInput
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.entity.player.Player
- IceStationLayout
- NoiseBasedChunkGeneratorMixin.java
- Ship
- net.minecraft.network.chat.Component
- net.minecraft.client.multiplayer.ClientLevel
- SulfurMineLayout
- OilSlickBlock.java
- DustWebBlock.java
- CrudeOilBlock.java
- net.minecraft.world.level.block.Block
- OxygenTankItem.java
- SolarPanelBlock
- OxygenGeneratorBlockEntity
- .newBlockEntity
- CockpitBlock
- SulfurMineLayoutTest
- net.minecraft.world.level.Level
- net.minecraft.world.level.block.state.BlockState
- EntityMixin.java
- Seat
- Shipyard.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 190 edges
2. `Ship` - 75 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 57 edges
5. `CleopatraGuardian` - 55 edges
6. `Kind` - 53 edges
7. `Shipyard` - 51 edges
8. `Colossus` - 47 edges
9. `Art` - 46 edges
10. `Core` - 44 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Entry` --references--> `Mesh`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/client/ShipRenderer.java
- `Shipyard` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/Shipyard.java → src/main/java/de/spacers/ship/Ship.java
- `ShipyardData` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Pose.java
- `ShipyardData` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (127 total, 76 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (11): FrostEater, Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray, Runner (+3 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.10
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.09
Nodes (6): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, SealBlock

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (9): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Brood, MeleeAttackGoal (+1 more)

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "identifier"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 16 - ".SpaceRSClient"
Cohesion: 0.14
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 19 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.07
Nodes (6): SuitSlot, Container, TankSlots, GeoArmorRendererMixin, InventoryMenuMixin, Slot

### Community 20 - "net.minecraft.resources.Identifier"
Cohesion: 0.07
Nodes (12): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, RidePayload (+4 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (7): NavTest, CratersTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MarsCavesTest, MarsTerrainTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS, DISH (+10 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - ".tick"
Cohesion: 0.16
Nodes (4): Space, SphereMap, OrbitTest, SphereMapTest

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (4): SystemRenderer, Body, Pose, PoseTest

### Community 31 - "com.mojang.serialization.MapCodec"
Cohesion: 0.12
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 32 - "PhobosTerrain"
Cohesion: 0.15
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

### Community 33 - "net.minecraft.core.BlockPos"
Cohesion: 0.11
Nodes (4): CableBlock, Face, Net, Multiblock

### Community 34 - "ShieldFx"
Cohesion: 0.21
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.13
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO, DEBRIS_BARREL (+10 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (7): PhobosMob, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 49 - "MercuryTerrain"
Cohesion: 0.18
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "RigBlockEntity"
Cohesion: 0.05
Nodes (7): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, ElectrolyzerBlockEntity, EngineBlock

### Community 53 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.13
Nodes (3): ElectrolyzerMenu, NavMenu, ContainerData

### Community 55 - "CelestialBody"
Cohesion: 0.11
Nodes (5): SkyRendererMixin, Autopilot, CelestialBody, Look, MoonSkyTest

### Community 56 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.11
Nodes (4): ElectrolyzerBlock, GantryRailBlock, BustBlock, CoreTrophyBlock

### Community 57 - ".SpaceRS"
Cohesion: 0.09
Nodes (5): MachineScreen, SurveyScreen, Open, MachinePayload, Bar

### Community 63 - "net.minecraft.world.phys.AABB"
Cohesion: 0.12
Nodes (6): ShipPhysics, Body, Contact, Engine, Hull, Parts

### Community 65 - "net.minecraft.world.phys.BlockHitResult"
Cohesion: 0.14
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.08
Nodes (5): ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, PlayerChunkSenderMixin, PlayerMixin

### Community 72 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.09
Nodes (3): Jump, ShipSync, ShipyardData

### Community 77 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.10
Nodes (8): ChunkGeneratorMixin, EnvironmentAttributeSystemMixin, ItemMixin, ServerGamePacketListenerAccessor, ServerPlayerGameModeMixin, SoundEngineMixin, SteppedInterpolationDataAccessor, WorldBorderMixin

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips.java"
Cohesion: 0.10
Nodes (7): ClientShips, Entry, ClientLevelMixin, LevelExtractorMixin, MinecraftMixin, ParticleMixin, ServerLevelMixin

### Community 88 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.08
Nodes (4): Piece, Piece, Piece, Piece

### Community 100 - "GantryRenderer.java"
Cohesion: 0.10
Nodes (3): ElectrolyzerRenderer, GantryRenderer, Frame

### Community 103 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.10
Nodes (4): OxygenCandleItem, MultiPlayerGameModeMixin, PortBlock, CleopatraAltarBlock

### Community 106 - "Ship"
Cohesion: 0.15
Nodes (4): Reentry, Ship, Ride, Move

### Community 108 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.05
Nodes (15): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+7 more)

### Community 113 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (5): OxygenGeneratorBlock, HeatShieldBlock, Emitter, MagmaAltarBlock, SeleniteBlock

### Community 122 - "net.minecraft.world.level.Level"
Cohesion: 0.05
Nodes (4): AshClump, Ember, Shard, VenusMob

### Community 128 - "EntityMixin.java"
Cohesion: 0.15
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 131 - "Shipyard.java"
Cohesion: 0.09
Nodes (4): BlockItemMixin, ContainerOpenersCounterMixin, PlayerListMixin, Shipyard

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 535 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **76 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `SpaceRS.java`, `GantryBlockEntity`, `Override`, `ShipHud.java`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `identifier`, `Core`, `net.minecraft.world.phys.Vec3`, `net.minecraft.world.item.ItemStack`, `net.minecraft.resources.Identifier`, `ServerTests.java`, `Override`, `com.mojang.serialization.MapCodec`, `CleopatraGuardian`, `Override`, `AcidVentBlock.java`, `TankMenu`, `RigBlockEntity`, `net.minecraft.world.entity.player.Inventory`, `net.minecraft.world.level.block.entity.BlockEntity`, `net.minecraft.world.item.Item`, `net.minecraft.server.level.ServerLevel`, `SulfurMine.java`, `GeneratorBlockEntity.java`, `Override`, `net.neoforged.neoforge.registries.DeferredHolder`, `org.jspecify.annotations.Nullable`, `CoreSummonerBlock.java`, `GantryRenderer.java`, `net.minecraft.world.level.storage.ValueInput`, `net.minecraft.world.entity.player.Player`, `net.minecraft.network.chat.Component`, `net.minecraft.client.multiplayer.ClientLevel`, `OilSlickBlock.java`, `CrudeOilBlock.java`, `net.minecraft.world.level.block.Block`, `OxygenTankItem.java`, `OxygenGeneratorBlockEntity`, `net.neoforged.neoforge.registries.DeferredItem`, `net.minecraft.world.level.Level`, `net.minecraft.world.level.block.state.BlockState`?**
  _High betweenness centrality (0.125) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `SulfurMineLayoutTest`, `SulfurMineLayout`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `SpaceRS.java` be split into smaller, more focused modules?**
  _Cohesion score 0.12554112554112554 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `CloudStationLayout`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.0965166908563135 - nodes in this community are weakly interconnected._