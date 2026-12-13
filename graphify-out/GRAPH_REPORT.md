# Graph Report - SpaceRS  (2026-12-13)

## Corpus Check
- 224 files · ~155,987 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3748 nodes · 12435 edges · 127 communities (50 shown, 77 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 442 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `a9518d6c`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- SpaceRS.java
- GantryBlockEntity
- net.minecraft.sounds.SoundEvent
- SystemRenderer.java
- Kind
- RigidBody
- GantryRenderer.java
- net.minecraft.util.RandomSource
- Override
- Writer
- identifier
- Core
- Lurker
- MercuryMob.java
- VenusVolcanoes
- TankSlots.java
- net.minecraft.network.codec.StreamCodec
- ServerTests.java
- org.junit.jupiter.api.Test
- RigBlockEntity
- Override
- Art
- SpaceSuitItem.java
- Content.java
- .tick
- Kind
- Pose
- net.minecraft.resources.ResourceKey
- PhobosTerrain
- CableBlock.java
- .SpaceRSClient
- org.spongepowered.asm.mixin.Mixin
- .postProcess
- Kind
- MarsTerrain
- CleopatraGuardian
- DustStormFx
- Art
- Override
- SpaceRSClient.java
- Colossus
- net.minecraft.core.BlockPos
- net.minecraft.client.gui.GuiGraphicsExtractor
- TankScreen.java
- net.minecraft.world.level.WorldGenLevel
- MercuryTerrain
- VenusTerrain
- TankMenu.java
- ElectrolyzerBlockEntity
- ElectrolyzerMenu.java
- ShipHud.java
- org.joml.Vector3d
- org.jspecify.annotations.Nullable
- net.neoforged.neoforge.network.handling.IPayloadContext
- ServerTests
- NavScreen.java
- net.minecraft.client.multiplayer.ClientLevel
- Air.java
- net.minecraft.nbt.CompoundTag
- net.minecraft.server.level.ServerLevel
- PlayerListMixin.java
- ServerGamePacketListenerImplMixin.java
- org.spongepowered.asm.mixin.injection.Inject
- GantryScreen
- .ships
- .get
- net.minecraft.core.Direction
- net.minecraft.server.level.ServerPlayer
- LowGravity
- .of
- MachinePayload
- ServerGamePacketListenerAccessor.java
- SuitPanel.java
- net.minecraft.world.item.ItemStack
- Override
- ShipRenderer.java
- ClientShips
- GeneratorBlock
- CloudStationLayout
- net.minecraft.world.level.StructureManager
- net.minecraft.world.level.levelgen.structure.BoundingBox
- EngineSound.java
- NavComputerBlock
- SulfurMineLayout
- .postProcess
- Shard
- Temperature
- .axis
- DustStormFx.java
- GantryRenderer
- net.minecraft.world.level.storage.ValueInput
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.level.Level
- IceStationLayout
- NoiseBasedChunkGeneratorMixin.java
- net.minecraft.world.phys.Vec3
- ElectrolyzerScreen.java
- ShieldFx.java
- SeismicBlockEntity
- IrisMixin.java
- CrudeOilBlock.java
- net.minecraft.world.level.block.Block
- AshClump
- Ember
- EnginePayload.java
- GantryStartPayload.java
- net.minecraft.world.phys.shapes.VoxelShape
- SulfurMineLayoutTest
- net.minecraft.world.entity.EntityType
- RigBlock
- org.joml.Quaterniondc
- Seat
- Shipyard.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 185 edges
2. `Ship` - 75 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 57 edges
5. `CleopatraGuardian` - 55 edges
6. `Kind` - 53 edges
7. `Shipyard` - 51 edges
8. `Colossus` - 47 edges
9. `Core` - 46 edges
10. `Art` - 46 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Crawler` --inherits--> `DungeonMob`  [EXTRACTED]
  src/main/java/de/spacers/mob/MarsMob.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Drifter` --inherits--> `DungeonMob`  [EXTRACTED]
  src/main/java/de/spacers/mob/MarsMob.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Worm` --inherits--> `DungeonMob`  [EXTRACTED]
  src/main/java/de/spacers/mob/MarsMob.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (127 total, 77 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (9): Brood, FrostEater, Jelly, WaterAvoidingRandomStrollGoal, Ray, Runner, VentGoal, Slinger (+1 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "GantryRenderer.java"
Cohesion: 0.08
Nodes (4): ElectrolyzerRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (8): Look, AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "Override"
Cohesion: 0.06
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "identifier"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.12
Nodes (7): SurveyPayload, AssistPayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, SteerPayload, TransitionPayload

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (10): Impulse, ApproachTest, ImpulseTest, JumpTest, MoonSkyTest, NavTest, CratersTest, IceStationLayoutTest (+2 more)

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.09
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.07
Nodes (5): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, BlueprintItem, Jump

### Community 28 - ".tick"
Cohesion: 0.19
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.11
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 32 - "PhobosTerrain"
Cohesion: 0.15
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

### Community 33 - "CableBlock.java"
Cohesion: 0.15
Nodes (3): CableBlock, Face, Net

### Community 34 - ".SpaceRSClient"
Cohesion: 0.20
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.13
Nodes (5): BlockItemMixin, ContainerOpenersCounterMixin, ServerPlayerGameModeMixin, SkyRendererMixin, SoundEngineMixin

### Community 37 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.12
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "DustStormFx"
Cohesion: 0.15
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 43 - "SpaceRSClient.java"
Cohesion: 0.07
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 45 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (6): SolarPanelBlock, BlockEntity, AcidVentBlock, CoreSummonerBlock, DustWebBlock, SealBlock

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "TankMenu.java"
Cohesion: 0.20
Nodes (3): TankMenu, Open, Slot

### Community 52 - "ElectrolyzerBlockEntity"
Cohesion: 0.07
Nodes (3): PumpjackBlockEntity, RefineryBlockEntity, ElectrolyzerBlockEntity

### Community 53 - "ElectrolyzerMenu.java"
Cohesion: 0.10
Nodes (4): ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 55 - "org.joml.Vector3d"
Cohesion: 0.08
Nodes (7): SystemRenderer, Body, EnvironmentAttributeSystemMixin, Approach, Autopilot, CelestialBody, Space

### Community 56 - "org.jspecify.annotations.Nullable"
Cohesion: 0.09
Nodes (5): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, NavComputerBlockEntity, SeleniteBlock

### Community 60 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.21
Nodes (3): ChunkGeneratorMixin, ClientLevelMixin, ParticleMixin

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.13
Nodes (6): ShipPhysics, Body, Contact, Engine, Hull, Parts

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.18
Nodes (3): ClientPacketListenerMixin, GeoArmorRendererMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (6): ChunkMapMixin, ClientChunkCacheMixin, LevelExtractorMixin, PlayerChunkSenderMixin, PlayerMixin, WorldBorderMixin

### Community 76 - "MachinePayload"
Cohesion: 0.25
Nodes (3): MachineScreen, MachinePayload, Bar

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.04
Nodes (10): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider (+2 more)

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips"
Cohesion: 0.16
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 101 - "net.minecraft.world.level.storage.ValueInput"
Cohesion: 0.06
Nodes (6): OxygenGeneratorBlockEntity, BatteryBlockEntity, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, JumpDriveBlockEntity

### Community 103 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (6): OxygenCandleItem, PortBlock, FuelTankBlock, CleopatraAltarBlock, MagmaAltarBlock, Mars

### Community 106 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.11
Nodes (5): Frame, Reentry, Ship, Ride, Move

### Community 108 - "ShieldFx.java"
Cohesion: 0.08
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 113 - "net.minecraft.world.level.block.Block"
Cohesion: 0.08
Nodes (5): EngineBlock, GantryBlock, HeatShieldBlock, Emitter, JumpDriveBlock

### Community 119 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.08
Nodes (6): OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, BustBlock, CoreTrophyBlock

### Community 131 - "Shipyard.java"
Cohesion: 0.11
Nodes (3): AbstractArrowMixin, ProjectileUtilMixin, Shipyard

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 536 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **77 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `net.minecraft.sounds.SoundEvent`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `Override`, `identifier`, `Core`, `Lurker`, `MercuryMob.java`, `TankSlots.java`, `net.minecraft.network.codec.StreamCodec`, `ServerTests.java`, `RigBlockEntity`, `Override`, `SpaceSuitItem.java`, `net.minecraft.resources.ResourceKey`, `CleopatraGuardian`, `Override`, `net.minecraft.core.BlockPos`, `TankMenu.java`, `ElectrolyzerMenu.java`, `org.jspecify.annotations.Nullable`, `NavScreen.java`, `SulfurMine.java`, `net.minecraft.world.item.ItemStack`, `Override`, `net.neoforged.neoforge.registries.DeferredHolder`, `ShipPhysics.java`, `DustStormFx.java`, `net.minecraft.world.level.storage.ValueInput`, `net.minecraft.world.level.Level`, `ElectrolyzerScreen.java`, `ShieldFx.java`, `CrudeOilBlock.java`, `net.minecraft.world.level.block.Block`, `de.spacers.life.SpaceSuitItem`, `net.minecraft.world.phys.shapes.VoxelShape`, `net.minecraft.world.entity.EntityType`?**
  _High betweenness centrality (0.119) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `SulfurMine.java`, `org.junit.jupiter.api.Test`, `net.minecraft.world.level.StructureManager`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.11563367252543941 - nodes in this community are weakly interconnected._
- **Should `net.minecraft.sounds.SoundEvent` be split into smaller, more focused modules?**
  _Cohesion score 0.033195592286501374 - nodes in this community are weakly interconnected._
- **Should `SystemRenderer.java` be split into smaller, more focused modules?**
  _Cohesion score 0.10153846153846154 - nodes in this community are weakly interconnected._