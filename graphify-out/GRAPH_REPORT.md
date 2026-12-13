# Graph Report - SpaceRS  (2026-12-13)

## Corpus Check
- 225 files · ~154,389 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3726 nodes · 12364 edges · 125 communities (51 shown, 74 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 433 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `be4c4621`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- ShipSync.java
- GantryBlockEntity
- Override
- SystemRenderer.java
- Kind
- RigidBody
- SpaceRSClient.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- Writer
- identifier
- Core
- .SpaceRSClient
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- ServerTests.java
- org.junit.jupiter.api.Test
- .postProcess
- Override
- Art
- SpaceSuitItem.java
- Content.java
- org.joml.Vector3d
- Kind
- Ship
- net.minecraft.resources.ResourceKey
- PhobosTerrain
- CableBlock.java
- ShieldFx
- FreighterWreckLayout
- net.minecraft.world.level.levelgen.structure.BoundingBox
- AssistPayload
- MarsTerrain
- CleopatraGuardian
- Art
- Override
- Eater
- Colossus
- MarsCaves
- net.minecraft.client.gui.GuiGraphicsExtractor
- VenusProbeLayout
- net.minecraft.world.level.WorldGenLevel
- MercuryTerrain
- VenusTerrain
- Open
- RigBlockEntity
- NavMenu.java
- ShipHud.java
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.level.block.Block
- net.neoforged.neoforge.network.handling.IPayloadContext
- Nav
- GantryStartPayload
- .height
- Air.java
- Shipyard.java
- net.minecraft.server.level.ServerLevel
- Strider
- net.minecraft.world.entity.Entity
- org.spongepowered.asm.mixin.injection.Inject
- GantryScreen
- net.minecraft.world.item.Item
- Burrower
- .register
- BatteryBlock
- net.minecraft.server.level.ServerPlayer
- LowGravity.java
- .speed
- net.minecraft.world.entity.EntityType
- ServerGamePacketListenerAccessor.java
- TankScreen.java
- GeneratorBlockEntity.java
- Override
- ShipRenderer.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- ClientShips
- CloudStationLayout
- Entity
- net.minecraft.nbt.CompoundTag
- DustStormFx.java
- SurveyPayload
- SulfurMineLayout
- .postProcess
- PilotPayload
- WaterAvoidingRandomStrollGoal
- RidePayload
- ShipsPayload
- net.minecraft.world.phys.Vec3
- net.minecraft.world.level.block.entity.BlockEntity
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.level.Level
- IceStationLayout
- NoiseBasedChunkGeneratorMixin.java
- Reentry
- net.minecraft.network.chat.Component
- ShieldFx.java
- CrudeOilBlock.java
- MagmaAltarBlock
- DustStormFx
- SolarPanelBlock
- OxygenGeneratorBlockEntity
- Entity
- SulfurMineLayoutTest
- Shard.java
- net.minecraft.world.level.block.state.BlockState
- EntityMixin.java
- net.minecraft.core.BlockPos
- Shipyard
- EnginePayload
- GantryPreviewPayload
- HeatShieldPayload

## God Nodes (most connected - your core abstractions)
1. `Content` - 190 edges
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
- `Body` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/client/SystemRenderer.java → src/main/java/de/spacers/ship/Pose.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (125 total, 74 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (11): Brood, FrostEater, Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray (+3 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "SpaceRSClient.java"
Cohesion: 0.05
Nodes (5): ElectrolyzerRenderer, LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (7): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "identifier"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 16 - ".SpaceRSClient"
Cohesion: 0.17
Nodes (4): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 19 - "TankSlots.java"
Cohesion: 0.09
Nodes (3): SuitSlot, Container, TankSlots

### Community 21 - "ServerTests.java"
Cohesion: 0.07
Nodes (3): MothTests, ServerTests, Test

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.04
Nodes (14): Approach, Temperature, Impulse, Jump, Thrust, ApproachTest, ImpulseTest, MoonSkyTest (+6 more)

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS, DISH (+10 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "org.joml.Vector3d"
Cohesion: 0.07
Nodes (9): SystemRenderer, Body, EnvironmentAttributeSystemMixin, CelestialBody, Look, Space, SphereMap, OrbitTest (+1 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "Ship"
Cohesion: 0.11
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 31 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.11
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 32 - "PhobosTerrain"
Cohesion: 0.16
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "AssistPayload"
Cohesion: 0.19
Nodes (3): AssistPayload, SteerPayload, TransitionPayload

### Community 41 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO, DEBRIS_BARREL (+10 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (6): Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 44 - "Colossus"
Cohesion: 0.07
Nodes (11): Colossus, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE (+3 more)

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "Open"
Cohesion: 0.27
Nodes (3): TankMenu, Open, Slot

### Community 52 - "RigBlockEntity"
Cohesion: 0.04
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, ElectrolyzerBlockEntity

### Community 53 - "NavMenu.java"
Cohesion: 0.12
Nodes (4): ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 54 - "ShipHud.java"
Cohesion: 0.11
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 55 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.16
Nodes (5): ContainerOpenersCounterMixin, ServerPlayerGameModeMixin, SkyRendererMixin, SoundEngineMixin, WorldBorderMixin

### Community 56 - "net.minecraft.world.level.block.Block"
Cohesion: 0.05
Nodes (12): OilSlickBlock, CasingBlock, CockpitBlock, FuelTankBlock, GantryRailBlock, HeatShieldBlock, Emitter, JumpDriveBlock (+4 more)

### Community 57 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.14
Nodes (4): MachineScreen, SurveyScreen, MachinePayload, Bar

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.11
Nodes (7): Autopilot, ShipPhysics, Body, Contact, Engine, Hull, Parts

### Community 65 - "net.minecraft.world.entity.Entity"
Cohesion: 0.13
Nodes (5): AbstractArrowMixin, ClientPacketListenerMixin, GeoArmorRendererMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.10
Nodes (5): ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, PlayerChunkSenderMixin, PlayerMixin

### Community 76 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.08
Nodes (3): PhobosMob, VenusMob, Slinger

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.09
Nodes (6): ChunkGeneratorMixin, ClientLevelMixin, InventoryMenuMixin, ParticleMixin, PlayerListMixin, ServerLevelMixin

### Community 85 - "ClientShips"
Cohesion: 0.16
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 88 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.09
Nodes (3): Piece, Piece, Piece

### Community 101 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.06
Nodes (7): BatteryBlockEntity, ElectrolyzerBlock, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, JumpDriveBlockEntity, NavComputerBlockEntity

### Community 103 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (4): OxygenCandleItem, GeneratorBlock, PortBlock, CleopatraAltarBlock

### Community 108 - "ShieldFx.java"
Cohesion: 0.10
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 114 - "DustStormFx"
Cohesion: 0.09
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 122 - "Shard.java"
Cohesion: 0.13
Nodes (3): AshClump, Ember, Shard

### Community 127 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.06
Nodes (6): RigBlock, EngineBlock, GantryBlock, AcidVentBlock, CoreSummonerBlock, DustWebBlock

### Community 128 - "EntityMixin.java"
Cohesion: 0.16
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 129 - "net.minecraft.core.BlockPos"
Cohesion: 0.10
Nodes (4): Multiblock, Seat, Control, SealBlock

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 536 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **74 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `ShipSync.java`, `GantryBlockEntity`, `Override`, `SpaceRSClient.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `identifier`, `Core`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `org.junit.jupiter.api.Test`, `Override`, `net.minecraft.resources.ResourceKey`, `CleopatraGuardian`, `Override`, `Eater`, `Open`, `RigBlockEntity`, `NavMenu.java`, `net.minecraft.world.level.block.Block`, `Strider`, `net.minecraft.world.item.Item`, `Burrower`, `SulfurMine.java`, `net.minecraft.world.entity.EntityType`, `GeneratorBlockEntity.java`, `Override`, `DustStormFx.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `ShipPhysics.java`, `net.minecraft.world.level.block.entity.BlockEntity`, `net.minecraft.world.level.Level`, `net.minecraft.network.chat.Component`, `ShieldFx.java`, `CrudeOilBlock.java`, `OxygenGeneratorBlockEntity`, `Shard.java`, `net.minecraft.world.level.block.state.BlockState`?**
  _High betweenness centrality (0.123) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `IceStationLayout`, `VenusVolcanoes`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.039) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.0936408106219427 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `.inside`, `org.junit.jupiter.api.Test`, `SulfurMineLayoutTest`, `SulfurMineLayout`, `.postProcess`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.033906633906633905 - nodes in this community are weakly interconnected._