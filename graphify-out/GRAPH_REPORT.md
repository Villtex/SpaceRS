# Graph Report - SpaceRS  (2026-12-12)

## Corpus Check
- 224 files · ~153,224 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3712 nodes · 12316 edges · 144 communities (55 shown, 89 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 426 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `7b275c77`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Shipyard.java
- GantryBlockEntity
- Override
- Kind
- org.spongepowered.asm.mixin.injection.Inject
- GantryRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- SpaceRSClient.java
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- ServerTests.java
- org.junit.jupiter.api.Test
- Lurker
- net.minecraft.world.damagesource.DamageSource
- Art
- SpaceSuitItem.java
- Content.java
- org.joml.Vector3d
- Kind
- net.minecraft.world.phys.Vec3
- com.mojang.serialization.MapCodec
- PhobosTerrain
- BatteryBlockEntity.java
- ShieldFx
- Kind
- .postProcess
- Slinger
- MarsTerrain
- CleopatraGuardian
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- Art
- Override
- Eater
- Colossus
- AcidVentBlock
- net.minecraft.client.gui.GuiGraphicsExtractor
- ServerTests
- net.minecraft.nbt.CompoundTag
- MercuryTerrain
- VenusTerrain
- GeneratorBlock
- RigBlockEntity
- net.minecraft.world.entity.player.Inventory
- .SpaceRSClient
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.level.block.Block
- net.neoforged.neoforge.network.handling.IPayloadContext
- Nav
- .SpaceRS
- ElectrolyzerScreen
- Air.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.server.level.ServerLevel
- Strider
- ServerGamePacketListenerImplMixin.java
- ShipSync.java
- net.minecraft.network.chat.Component
- net.minecraft.world.item.Item
- Burrower
- .register
- BatteryBlock
- net.minecraft.server.level.ServerPlayer
- LowGravity
- FrostEater
- net.minecraft.world.entity.EntityType
- ServerGamePacketListenerAccessor.java
- TankScreen.java
- GeneratorBlockEntity.java
- Override
- ShipRenderer.java
- GantryBlock
- ClientLevelMixin.java
- ClientShips.java
- CloudStationLayout
- net.minecraft.world.level.levelgen.structure.BoundingBox
- OilSlickBlock.java
- ShipPhysics.java
- MarsDensity
- net.minecraft.core.Direction
- PolarFilter.java
- FeedGoal
- .toSphere
- MercuryDensity
- GantryRenderer
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.level.Level
- IceStationLayout
- NoiseBasedChunkGeneratorMixin.java
- Reentry
- ModernGui
- LavaParticles.java
- SulfurMineLayout
- JumpCost
- HeatShieldBlock
- net.minecraft.world.level.block.LiquidBlock
- MagmaAltarBlock
- DustStormFx
- SolarPanelBlock
- OxygenGeneratorBlockEntity
- Temperature
- FuelTankBlockEntity
- com.geckolib.animatable.instance.AnimatableInstanceCache
- VenusSkyFx
- SulfurMineLayoutTest
- net.minecraft.world.entity.LivingEntity
- .axis
- HeatShieldBlockEntity
- NavMenu
- net.minecraft.core.BlockPos
- EntityMixin.java
- org.jspecify.annotations.Nullable
- GantryHologram
- Shipyard
- IrisMixin.java
- EngineSound
- OxygenTankItem.java
- DustWebBlock.java
- EnginePayload
- .tick

## God Nodes (most connected - your core abstractions)
1. `Content` - 191 edges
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
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java
- `Content` --references--> `Brood`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/VenusMob.java

## Import Cycles
- None detected.

## Communities (144 total, 89 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "Shipyard.java"
Cohesion: 0.09
Nodes (3): BlockItemMixin, PlayerListMixin, Jump

### Community 3 - "Override"
Cohesion: 0.05
Nodes (5): Jelly, Ray, WaterAvoidingRandomFlyingGoal, Runner, VentGoal

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.14
Nodes (3): AbstractArrowMixin, PlayerMixin, ServerLevelMixin

### Community 10 - "GantryRenderer.java"
Cohesion: 0.08
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.11
Nodes (6): Piece, AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (7): Guardian, Mite, Shade, Wisp, Wraith, Brood, MeleeAttackGoal

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.15
Nodes (7): CraterDensity, INSTANCE, Sampler, VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

### Community 16 - "SpaceRSClient.java"
Cohesion: 0.07
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 19 - "TankSlots.java"
Cohesion: 0.09
Nodes (3): SuitSlot, Container, TankSlots

### Community 20 - "SpaceRS.java"
Cohesion: 0.12
Nodes (8): SurveyPayload, AssistPayload, GantryPreviewPayload, HeatShieldPayload, ShipsPayload, SteerPayload, TransitionPayload, SpaceRS

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (9): Impulse, ApproachTest, ImpulseTest, OrbitTest, IceStationLayoutTest, LavaTubeLayoutTest, MagmaChamberTest, MarsCavesTest (+1 more)

### Community 23 - "Lurker"
Cohesion: 0.12
Nodes (4): Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal

### Community 24 - "net.minecraft.world.damagesource.DamageSource"
Cohesion: 0.06
Nodes (5): Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.07
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (4): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, GeoArmorRendererMixin

### Community 28 - "org.joml.Vector3d"
Cohesion: 0.09
Nodes (7): SystemRenderer, Body, Approach, Autopilot, CelestialBody, Look, Space

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.09
Nodes (6): Frame, Pose, Ship, Ride, Move, PoseTest

### Community 31 - "com.mojang.serialization.MapCodec"
Cohesion: 0.09
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 32 - "PhobosTerrain"
Cohesion: 0.14
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 33 - "BatteryBlockEntity.java"
Cohesion: 0.11
Nodes (3): BatteryBlockEntity, CableBlock, Net

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "RigBlockEntity"
Cohesion: 0.06
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, ElectrolyzerBlockEntity

### Community 53 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.11
Nodes (4): TankMenu, Slot, ElectrolyzerMenu, Slot

### Community 55 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.20
Nodes (4): ContainerOpenersCounterMixin, InventoryMenuMixin, SkyRendererMixin, WorldBorderMixin

### Community 56 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (8): OxygenGeneratorBlock, ElectrolyzerBlock, CockpitBlock, GantryRailBlock, JumpDriveBlock, BustBlock, CoreTrophyBlock, SeleniteBlock

### Community 57 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.12
Nodes (5): MachineScreen, SurveyScreen, Open, MachinePayload, Bar

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.10
Nodes (8): RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.17
Nodes (3): ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "ShipSync.java"
Cohesion: 0.12
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin

### Community 72 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.10
Nodes (4): Seat, ShipSync, ShipyardData, Control

### Community 76 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.09
Nodes (4): DungeonMob, MarsMob, PhobosMob, VenusMob

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (5): Entry, ShipRenderer, Draw, Mesh, Quad

### Community 85 - "ClientShips.java"
Cohesion: 0.19
Nodes (3): ClientShips, MinecraftMixin, SoundEngineMixin

### Community 88 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.13
Nodes (3): Piece, Piece, Piece

### Community 93 - "MarsDensity"
Cohesion: 0.11
Nodes (12): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler, PhobosDensity, DEIMOS_HEIGHT (+4 more)

### Community 99 - "MercuryDensity"
Cohesion: 0.29
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 103 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (7): OxygenCandleItem, ItemMixin, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock, FuelTankBlock, CleopatraAltarBlock

### Community 108 - "LavaParticles.java"
Cohesion: 0.13
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 114 - "DustStormFx"
Cohesion: 0.12
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 115 - "SolarPanelBlock"
Cohesion: 0.19
Nodes (3): SolarPanelBlock, BlockEntity, Mars

### Community 119 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.15
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 122 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.08
Nodes (3): AshClump, Ember, Shard

### Community 127 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (3): RigBlock, Multiblock, CoreSummonerBlock

### Community 128 - "EntityMixin.java"
Cohesion: 0.20
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 535 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **89 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `Shipyard.java`, `GantryBlockEntity`, `Override`, `org.jspecify.annotations.Nullable`, `OxygenTankItem.java`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `Lurker`, `net.minecraft.world.damagesource.DamageSource`, `com.mojang.serialization.MapCodec`, `BatteryBlockEntity.java`, `Slinger`, `CleopatraGuardian`, `Override`, `Eater`, `AcidVentBlock`, `net.minecraft.world.entity.player.Inventory`, `.SpaceRSClient`, `net.minecraft.world.level.block.Block`, `Strider`, `ShipSync.java`, `net.minecraft.network.chat.Component`, `net.minecraft.world.item.Item`, `Burrower`, `SulfurMine.java`, `FrostEater`, `net.minecraft.world.entity.EntityType`, `GeneratorBlockEntity.java`, `Override`, `GantryBlock`, `VenusVolcanoes.java`, `DustStormFx.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `OilSlickBlock.java`, `ShipPhysics.java`, `GantryBlockEntity.java`, `net.minecraft.world.level.Level`, `LavaParticles.java`, `HeatShieldBlock`, `net.minecraft.world.level.block.LiquidBlock`, `OxygenGeneratorBlockEntity`, `net.minecraft.world.entity.LivingEntity`, `de.spacers.life.SpaceSuitItem`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.104) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `SulfurMineLayoutTest`, `SulfurMineLayout`, `VenusVolcanoes.java`?**
  _High betweenness centrality (0.042) - this node is a cross-community bridge._
- **Should `Shipyard.java` be split into smaller, more focused modules?**
  _Cohesion score 0.09259259259259259 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `IceStationLayout`, `VenusVolcanoes`, `org.junit.jupiter.api.Test`, `VenusVolcanoes.java`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10256410256410256 - nodes in this community are weakly interconnected._