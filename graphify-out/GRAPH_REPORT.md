# Graph Report - SpaceRS  (2026-12-12)

## Corpus Check
- 224 files · ~151,690 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3701 nodes · 12277 edges · 133 communities (54 shown, 79 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 421 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `40c6cc29`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- org.spongepowered.asm.mixin.Mixin
- GantryBlockEntity
- Override
- .SpaceRSClient
- Kind
- org.spongepowered.asm.mixin.injection.Inject
- SpaceRSClient.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- Writer
- identifier
- Core
- net.minecraft.world.level.WorldGenLevel
- MercuryMob.java
- VenusVolcanoes
- TankSlots.java
- net.minecraft.network.codec.StreamCodec
- ServerTests.java
- org.junit.jupiter.api.Test
- RigidBody
- Override
- Art
- SpaceSuitItem.java
- Content.java
- org.joml.Vector3d
- Kind
- net.minecraft.world.phys.Vec3
- net.minecraft.resources.ResourceKey
- PhobosTerrain
- ShipPhysics.java
- ShieldFx
- Kind
- .postProcess
- MarsTerrain
- CleopatraGuardian
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- Art
- Override
- .speed
- Colossus
- AcidVentBlock.java
- NavScreen
- ServerTests
- net.minecraft.nbt.CompoundTag
- .smooth
- VenusTerrain
- GeneratorBlock
- ElectrolyzerBlockEntity
- net.minecraft.world.entity.player.Inventory
- ShipHud.java
- Heat.java
- net.minecraft.world.level.block.Block
- net.neoforged.neoforge.network.handling.IPayloadContext
- Nav
- SpaceRS.java
- net.minecraft.network.chat.Component
- Heat.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.server.level.ServerLevel
- AbstractArrowMixin.java
- ClientChunkCacheMixin.java
- net.minecraft.client.gui.GuiGraphicsExtractor
- net.minecraft.world.item.Item
- .toWorld
- .SpaceRS
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- org.jspecify.annotations.Nullable
- LowGravity
- ServerGamePacketListenerImplMixin.java
- net.minecraft.world.entity.EntityType
- BatteryBlock
- TankScreen.java
- GeneratorBlockEntity
- Override
- ShipRenderer.java
- net.minecraft.world.level.block.state.BlockState
- net.minecraft.client.multiplayer.ClientLevel
- ClientShips.java
- CloudStationLayout
- ShipSync.java
- net.minecraft.world.level.levelgen.structure.BoundingBox
- RefineryBlockEntity.java
- RigBlockEntity
- net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler
- MarsDensity
- .postProcess
- RigBlockEntity
- .bump
- FreighterWreckLayout
- CraterDensity
- .of
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.level.Level
- IceStationLayout
- NoiseBasedChunkGeneratorMixin.java
- .height
- PumpjackBlockEntity
- DustParticles.java
- SulfurMineLayout
- SeismicBlockEntity
- HeatShieldBlock
- CrudeOilBlock.java
- VenusProbeLayout
- DustStormFx
- org.jspecify.annotations.Nullable
- OxygenGeneratorBlockEntity
- Shard
- FuelTankBlockEntity
- JumpDriveBlockEntity
- OilSlickBlock.java
- SulfurMineLayoutTest
- Shard
- PhobosDensity
- HeatShieldBlockEntity
- .targets
- net.minecraft.core.BlockPos
- org.joml.Quaterniondc
- .newBlockEntity
- Shipyard.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 192 edges
2. `Ship` - 75 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 57 edges
5. `CleopatraGuardian` - 55 edges
6. `Kind` - 53 edges
7. `Shipyard` - 49 edges
8. `Colossus` - 47 edges
9. `Art` - 46 edges
10. `Core` - 44 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `PumpjackBlockEntity` --inherits--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/PumpjackBlockEntity.java → src/main/java/de/spacers/oil/RigBlockEntity.java
- `RefineryBlockEntity` --inherits--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RefineryBlockEntity.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (133 total, 79 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.16
Nodes (4): BlockItemMixin, LevelExtractorMixin, SkyRendererMixin, SoundEngineMixin

### Community 3 - "Override"
Cohesion: 0.03
Nodes (12): Brood, FrostEater, Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray (+4 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.14
Nodes (4): IrisMixin, MultiPlayerGameModeMixin, PlayerMixin, WorldBorderMixin

### Community 10 - "SpaceRSClient.java"
Cohesion: 0.05
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (7): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "identifier"
Cohesion: 0.13
Nodes (9): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler, Sampler, VenusDensity, Sampler, VENUS_HEIGHT (+1 more)

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.08
Nodes (10): Open, SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload (+2 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (15): Temperature, Thrust, ApproachTest, JumpTest, TemperatureTest, ThrustTest, CloudStationLayoutTest, CratersTest (+7 more)

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS, DISH (+10 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "org.joml.Vector3d"
Cohesion: 0.09
Nodes (9): SystemRenderer, Body, Approach, Autopilot, CelestialBody, Space, SphereMap, OrbitTest (+1 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.09
Nodes (6): Pose, Reentry, Ship, Ride, ShipyardData, Move

### Community 31 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.09
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 33 - "ShipPhysics.java"
Cohesion: 0.08
Nodes (3): CableBlock, Net, SealBlock

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 40 - "net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState"
Cohesion: 0.12
Nodes (3): ElectrolyzerRenderer, GantryRenderer, Frame

### Community 41 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO, DEBRIS_BARREL (+10 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (6): Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 50 - "VenusTerrain"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 53 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.12
Nodes (5): TankMenu, Slot, ElectrolyzerMenu, Slot, NavMenu

### Community 55 - "Heat.java"
Cohesion: 0.18
Nodes (3): SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 56 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (9): CasingBlock, ElectrolyzerBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock (+1 more)

### Community 57 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.13
Nodes (4): MachineScreen, SurveyScreen, MachinePayload, Bar

### Community 59 - "SpaceRS.java"
Cohesion: 0.10
Nodes (3): GantryStartPayload, RidePayload, SpaceRS

### Community 62 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.15
Nodes (3): EnvironmentAttributeSystemMixin, PlayerListMixin, ServerLevelMixin

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.12
Nodes (6): ShipPhysics, Body, Contact, Engine, Hull, Parts

### Community 65 - "AbstractArrowMixin.java"
Cohesion: 0.20
Nodes (3): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin

### Community 66 - "ClientChunkCacheMixin.java"
Cohesion: 0.12
Nodes (4): ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin

### Community 67 - "net.minecraft.client.gui.GuiGraphicsExtractor"
Cohesion: 0.17
Nodes (3): GantryScreen, Cube, ModernGui

### Community 70 - ".SpaceRS"
Cohesion: 0.08
Nodes (3): JumpCost, ShipCommands, ShipSync

### Community 72 - "org.jspecify.annotations.Nullable"
Cohesion: 0.10
Nodes (4): OxygenGeneratorBlock, NavComputerBlockEntity, Seat, Control

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.04
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (5): Entry, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.07
Nodes (3): RigBlock, GantryBlock, CoreSummonerBlock

### Community 85 - "ClientShips.java"
Cohesion: 0.16
Nodes (3): ClientShips, ItemMixin, MinecraftMixin

### Community 88 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.14
Nodes (3): Piece, Piece, Piece

### Community 92 - "net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler"
Cohesion: 0.17
Nodes (3): FluidStacksResourceHandler, EngineBlock, FluidStacksResourceHandler

### Community 93 - "MarsDensity"
Cohesion: 0.21
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 99 - "CraterDensity"
Cohesion: 0.23
Nodes (3): CraterDensity, INSTANCE, Sampler

### Community 103 - "net.minecraft.world.level.Level"
Cohesion: 0.11
Nodes (5): OxygenCandleItem, ServerPlayerGameModeMixin, PortBlock, FuelTankBlock, CleopatraAltarBlock

### Community 108 - "DustParticles.java"
Cohesion: 0.09
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 114 - "DustStormFx"
Cohesion: 0.11
Nodes (5): DustStormFx, Devil, Howl, Mars, Wind

### Community 120 - "OilSlickBlock.java"
Cohesion: 0.13
Nodes (6): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 124 - "PhobosDensity"
Cohesion: 0.28
Nodes (5): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION

### Community 127 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (3): Multiblock, DustWebBlock, MagmaAltarBlock

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 533 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **79 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `.SpaceRSClient`, `SpaceRSClient.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `identifier`, `Core`, `MercuryMob.java`, `TankSlots.java`, `ServerTests.java`, `Override`, `net.minecraft.resources.ResourceKey`, `ShipPhysics.java`, `GeneratorBlockEntity.java`, `CleopatraGuardian`, `Override`, `AcidVentBlock.java`, `net.minecraft.world.entity.player.Inventory`, `ShipHud.java`, `net.minecraft.world.level.block.Block`, `net.minecraft.network.chat.Component`, `net.minecraft.world.item.Item`, `org.jspecify.annotations.Nullable`, `SulfurMine.java`, `net.minecraft.world.entity.EntityType`, `Override`, `net.minecraft.world.level.block.state.BlockState`, `ShipSync.java`, `RefineryBlockEntity.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `RigBlockEntity`, `net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler`, `ElectrolyzerBlockEntity.java`, `net.minecraft.world.level.Level`, `DustParticles.java`, `CrudeOilBlock.java`, `OxygenGeneratorBlockEntity`, `Shard`, `net.neoforged.neoforge.registries.DeferredItem`?**
  _High betweenness centrality (0.145) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `CloudStationLayout`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.09869375907111756 - nodes in this community are weakly interconnected._
- **Why does `LavaTube` connect `net.minecraft.resources.ResourceKey` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `SulfurMine.java`, `net.minecraft.util.RandomSource`, `net.minecraft.world.entity.EntityType`?**
  _High betweenness centrality (0.020) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.02872853776231624 - nodes in this community are weakly interconnected._