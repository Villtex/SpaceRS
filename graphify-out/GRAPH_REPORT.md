# Graph Report - SpaceRS  (2026-12-19)

## Corpus Check
- 253 files · ~196,628 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 4497 nodes · 14694 edges · 150 communities (62 shown, 88 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 543 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `4cf8f350`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Jump.java
- Colossus
- Override
- ElectrolyzerBlockEntity
- Kind
- JupiterArt
- NavComputerBlockEntity
- .SpaceRSClient
- Override
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- JupiterMob.java
- VenusVolcanoes
- TankSlots.java
- NearTubeFilter.java
- list
- net.minecraft.server.level.ServerLevel
- Override
- Art
- ServerTests.java
- Content
- GantryBlockEntity
- Kind
- org.joml.Vector3d
- Kind
- PhobosTerrain
- Kind
- ShieldFx
- .postProcess
- net.minecraft.world.level.storage.ValueInput
- MarsTerrain
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- GantryRenderer.java
- AshClump.java
- ClientShips.java
- Kind
- SpaceSuitItem.java
- KnobLurker
- MercuryTerrain
- VenusTerrain
- DustWebBlock.java
- SphereMap
- Eater
- CelestialBody
- SpaceRSJei.java
- .block
- Heat.java
- org.spongepowered.asm.mixin.injection.Inject
- .postProcess
- .at
- net.minecraft.world.entity.EntitySpawnReason
- ServerTests
- VenusMob
- .block
- net.minecraft.world.entity.Entity
- Shipyard.java
- ModernGui
- net.minecraft.client.gui.GuiGraphicsExtractor
- Ship
- .register
- net.minecraft.world.item.Item
- ShipyardData
- ShipPhysics.java
- .of
- DeepEater
- CableBlock.java
- MirrorBeetle
- TankScreen.java
- EnvironmentAttributeSystemMixin.java
- Burrower
- ShipRenderer.java
- SpaceRS.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- GeneratorBlockEntity
- net.minecraft.nbt.CompoundTag
- net.minecraft.sounds.SoundEvent
- CloudStationLayout
- IceStationLayout
- .hash
- JupiterAir
- Mars.java
- org.spongepowered.asm.mixin.Mixin
- SulfurMineLayout
- .postProcess
- CraterLeaper
- CallistoBaseLayout
- Override
- IrisMixin.java
- .tick
- net.minecraft.core.Direction
- com.mojang.blaze3d.vertex.VertexConsumer
- .height
- GantryScreen
- ShipHud
- JupiterMob
- RefineryLayout
- GantryRenderer
- net.minecraft.core.BlockPos
- net.minecraft.util.RandomSource
- .bump
- net.minecraft.world.phys.AABB
- NoiseBasedChunkGeneratorMixin.java
- OxygenGeneratorBlockEntity
- net.minecraft.world.entity.EquipmentSlot
- FrostTick
- Plan
- net.minecraft.world.item.ItemStack
- SolarPanelBlock
- SulfurMineLayoutTest
- Nav
- Seat
- .SpaceRS
- net.minecraft.world.entity.player.Inventory
- .speed
- Snail
- net.minecraft.world.phys.Vec3
- TankerWreckLayout
- PumpjackBlockEntity.java
- ShipSync.java
- SeismicBlockEntity
- CoreTrophyBlock
- .piece
- org.junit.jupiter.api.Test
- net.neoforged.neoforge.network.handling.IPayloadContext
- .onBreathe
- net.minecraft.network.chat.Component
- Shard
- CallistoBaseLayoutTest
- net.minecraft.world.level.block.LiquidBlock
- .registerGoals
- net.minecraft.resources.ResourceKey

## God Nodes (most connected - your core abstractions)
1. `Content` - 212 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 77 edges
4. `Kind` - 68 edges
5. `NavScreen` - 64 edges
6. `Kind` - 58 edges
7. `GantryBlockEntity` - 57 edges
8. `StormLeviathan` - 57 edges
9. `CleopatraGuardian` - 55 edges
10. `Shipyard` - 50 edges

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

## Communities (150 total, 88 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.04
Nodes (11): Brood, FrostEater, Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Runner (+3 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 11 - ".SpaceRSClient"
Cohesion: 0.14
Nodes (4): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 12 - "Override"
Cohesion: 0.07
Nodes (7): Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.05
Nodes (28): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+20 more)

### Community 17 - "JupiterMob.java"
Cohesion: 0.09
Nodes (3): DungeonMob, Entity, Entity

### Community 24 - "Override"
Cohesion: 0.07
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (4): SystemRenderer, Body, Pose, PoseTest

### Community 31 - "Kind"
Cohesion: 0.17
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "net.minecraft.world.level.storage.ValueInput"
Cohesion: 0.04
Nodes (9): RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, BatteryBlockEntity, EngineBlock, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity (+1 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.09
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.07
Nodes (6): Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 43 - "GantryRenderer.java"
Cohesion: 0.09
Nodes (3): LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 45 - "ClientShips.java"
Cohesion: 0.12
Nodes (4): ClientShips, MinecraftMixin, MultiPlayerGameModeMixin, SoundEngineMixin

### Community 46 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 48 - "KnobLurker"
Cohesion: 0.12
Nodes (3): KnobLurker, Folded, GoHome

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "SphereMap"
Cohesion: 0.14
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 54 - "CelestialBody"
Cohesion: 0.15
Nodes (4): Approach, Autopilot, CelestialBody, Look

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 58 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.10
Nodes (4): ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin, PlayerMixin

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.10
Nodes (3): MercuryMob, Strider, PhobosMob

### Community 65 - "net.minecraft.world.entity.Entity"
Cohesion: 0.15
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "Shipyard.java"
Cohesion: 0.08
Nodes (5): BlockItemMixin, ContainerOpenersCounterMixin, PlayerListMixin, ServerPlayerGameModeMixin, Shipyard

### Community 69 - "Ship"
Cohesion: 0.10
Nodes (3): Ship, Ride, Move

### Community 75 - "DeepEater"
Cohesion: 0.08
Nodes (6): DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, LightningEel

### Community 76 - "CableBlock.java"
Cohesion: 0.15
Nodes (3): CableBlock, Face, Net

### Community 77 - "MirrorBeetle"
Cohesion: 0.11
Nodes (3): MirrorBeetle, Aim, Flee

### Community 78 - "TankScreen.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.09
Nodes (5): Entry, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRS.java"
Cohesion: 0.06
Nodes (14): SurveyPayload, MachinePayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload (+6 more)

### Community 84 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.19
Nodes (3): ClientLevelMixin, ParticleMixin, ServerLevelMixin

### Community 86 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.08
Nodes (4): Piece, Piece, Piece, Piece

### Community 87 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.05
Nodes (5): AuroraWraith, Floater, Hunter, IceSwarmer, Sinkling

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (9): JupiterSkyFx, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER (+1 more)

### Community 92 - "Mars.java"
Cohesion: 0.09
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 93 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.15
Nodes (6): ChunkGeneratorMixin, InventoryMenuMixin, ItemMixin, LevelExtractorMixin, SkyRendererMixin, WorldBorderMixin

### Community 101 - "net.minecraft.core.Direction"
Cohesion: 0.11
Nodes (5): Multiblock, Piece, Site, BASE, OUTPOST

### Community 105 - "ShipHud"
Cohesion: 0.13
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 106 - "JupiterMob"
Cohesion: 0.10
Nodes (4): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 110 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (15): OilSlickBlock, RigBlock, CasingBlock, LightningCollectorBlock, CockpitBlock, FusionReactorBlock, GantryRailBlock, Emitter (+7 more)

### Community 111 - "net.minecraft.util.RandomSource"
Cohesion: 0.08
Nodes (6): AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.08
Nodes (8): RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 116 - "net.minecraft.world.entity.EquipmentSlot"
Cohesion: 0.27
Nodes (3): GeoRenderProvider, DefaultedGeoModel<>, GeoArmorRendererMixin

### Community 119 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.05
Nodes (12): OxygenCandleItem, OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, GantryBlock (+4 more)

### Community 125 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.08
Nodes (7): TankMenu, Open, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 126 - ".speed"
Cohesion: 0.19
Nodes (3): Leap, LeapTest, LowGravityTest

### Community 128 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.20
Nodes (4): Frame, AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 135 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (8): Temperature, Thrust, ApproachTest, TemperatureTest, ThrustTest, MagmaChamberTest, MarsCavesTest, MarsTerrainTest

### Community 136 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.12
Nodes (3): EngineSound, MachineScreen, SurveyScreen

### Community 154 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.07
Nodes (9): OilField, CallistoBase, CloudStation, FreighterWreck, IceStation, JupiterBuild, LavaTube, SulfurMine (+1 more)

## Knowledge Gaps
- **290 isolated node(s):** `BASE`, `OUTPOST`, `ACCENT`, `AIR`, `BARREL` (+285 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 741 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **88 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Jump.java`, `Override`, `Override`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `.register`, `JupiterMob.java`, `TankSlots.java`, `list`, `net.minecraft.server.level.ServerLevel`, `SpaceRSClient.java`, `Override`, `ServerTests.java`, `GantryBlockEntity`, `net.minecraft.world.level.Level`, `net.minecraft.world.level.storage.ValueInput`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `GantryRenderer.java`, `AshClump.java`, `KnobLurker`, `Eater`, `Heat.java`, `net.minecraft.world.entity.EntitySpawnReason`, `VenusMob`, `net.minecraft.world.item.Item`, `ShipPhysics.java`, `DeepEater`, `MirrorBeetle`, `Burrower`, `SpaceRS.java`, `net.minecraft.sounds.SoundEvent`, `Mars.java`, `CraterLeaper`, `Override`, `JupiterMob`, `net.minecraft.core.BlockPos`, `net.minecraft.util.RandomSource`, `FrostTick`, `net.minecraft.world.item.ItemStack`, `SolarPanelBlock`, `net.minecraft.world.entity.player.Inventory`, `Snail`, `net.minecraft.network.chat.Component`, `de.spacers.life.SpaceSuitItem`, `net.neoforged.neoforge.registries.DeferredHolder`, `de.spacers.ship.NavMenu`, `net.minecraft.world.level.block.LiquidBlock`, `net.minecraft.resources.ResourceKey`?**
  _High betweenness centrality (0.137) - this node is a cross-community bridge._
- **What connects `BASE`, `OUTPOST`, `ACCENT` to the rest of the system?**
  _290 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `ShipPhysics.java`, `net.minecraft.nbt.CompoundTag`, `CloudStationLayout`, `net.minecraft.util.RandomSource`?**
  _High betweenness centrality (0.047) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.12010796221322537 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `ShipPhysics.java`, `SulfurMineLayout`, `.postProcess`, `.inside`, `net.minecraft.util.RandomSource`, `SulfurMineLayoutTest`, `net.minecraft.resources.ResourceKey`?**
  _High betweenness centrality (0.042) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.039191919191919194 - nodes in this community are weakly interconnected._