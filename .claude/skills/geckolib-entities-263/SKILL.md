---
name: geckolib-entities-263
description: Beim Schreiben von GeckoLib-Code (GeckoLib 5.5.x für 26.3, Pflicht-Abhängigkeit von SpaceRS) und von Entities (Drohnen, Geschosse, Mobs) für 26.3 benutzen – Paketnamen com.geckolib, Klassen, Render-States in GeoBlockRenderer/GeoEntityRenderer (Triebwerke, Schiffsmodelle), Geo-Rüstung (Raumanzug), Entity-Registrierung, Attribute, Synch-Daten, Speichern mit ValueInput/ValueOutput.
---

# GeckoLib 5 und Entities in 26.3

## GeckoLib 5 (geprüft mit 5.5.7, Modrinth-Version `2s1O42FX`)

**Das Paket heißt `com.geckolib`** (GeckoLib 4 in Tutorials/älteren Mods: `software.bernie.geckolib`). Wichtige Klassen:

| In 26.3 | Tutorials/ältere Mods (GeckoLib 4) |
|---|---|
| `com.geckolib.animatable.GeoBlockEntity` | `software.bernie.geckolib.animatable.GeoBlockEntity` |
| `com.geckolib.animatable.instance.AnimatableInstanceCache` | `…animatable.instance.AnimatableInstanceCache` |
| `com.geckolib.animatable.manager.AnimatableManager` | `…animation.AnimatableManager` |
| `com.geckolib.animation.state.AnimationTest` | `…animation.AnimationState` (Handler-Argument) |
| `com.geckolib.animation.*` (gleich) | `…animation.AnimationController`, `RawAnimation` |
| `com.geckolib.cache.model.*` | `…cache.object.BakedGeoModel`, `GeoBone`, `GeoQuad`, `GeoVertex` |
| `com.geckolib.cache.model.cuboid.GeoCube` | `…cache.object.GeoCube` |
| `com.geckolib.renderer.base.GeoRenderer` | `…renderer.GeoRenderer` |
| `com.geckolib.renderer.layer.GeoRenderLayer` (Typparameter `<T, O, R>`) | `…renderer.layer.GeoRenderLayer` |
| `com.geckolib.util.*` | `…util.GeckoLibUtil`, `RenderUtil` |

Was nicht passt, zeigt javac.
Signaturen: `javap -cp $(find /root/.gradle -name 'geckolib-2s1O42FX.jar'):$J com.geckolib.<Klasse>`.
Quelltext/Wiki: https://github.com/bernie-g/geckolib (Zweig für 26.3), Wiki „GeckoLib 5“ (über den Subagent `web-fetch`).

### Renderer arbeiten mit Render-States

- `GeoBlockRenderer<T extends BlockEntity & GeoAnimatable, R extends BlockEntityRenderState>` und
  `GeoEntityRenderer<T extends Entity & GeoAnimatable, R extends EntityRenderState>`: Konstruktor
  `(context, GeoModel<T>)` oder `(context, type)` mit Standardpfaden.
- Was der Renderer aus der Block-Entity braucht (Schub, Drehzahl, Glühen), wird beim Extract in den State
  geschrieben (`captureDefaultRenderState(T, Void, R, partialTick)` überschreiben bzw. Render-Data am State), nicht
  während des Zeichnens aus der BE gelesen.
- Zeichnen läuft über die Submit-Pipeline: `preRenderPass(RenderPassInfo<R>, SubmitNodeCollector)`; eigene Ebenen
  (Glüh-Ebenen) als `GeoRenderLayer` über `withRenderLayer(...)`.
- Eigene Quads/Würfel (Glüh-Würfel, vorgebackene Blöcke): Würfel liegen unter `cache.model.cuboid`; Vertex-Ausgabe über
  `submitCustomGeometry` (Skill `client-render-263`).
- Items/Rüstung mit Geo-Modell: `GeoItem` + `GeoRenderProvider` (`getGeoItemRenderer`, `getGeoArmorRenderer(stack, slot)`).
- **Asset-Pfade** (im Client gefunden – kompiliert und GameTests laufen trotzdem, nur alles unsichtbar):
  GeckoLib 5 lädt nur `assets/<ns>/geckolib/models/*.geo.json` und `assets/<ns>/geckolib/animations/*.animation.json`.
  Die Bezeichner sind **nackt**: `getModelResource`/`getAnimationResource` → `<ns>:<name>` (ohne `geo/`, `.geo.json`,
  `animations/`, `.animation.json`). Falsch → Log voller `Superfluous prefix or suffix` / `Unable to find model`.
  Eigenes Lesen der Dateien (Ressourcen/Klassenpfad) liest aus diesem Ordner. Pfade nur klein.

### GeoBlockRenderer in der Praxis (javap-geprüft)

- Render-State: `class State extends BlockEntityRenderState implements GeoRenderState {}` – die Interface-Injection
  wirkt im Compile-Classpath nicht; alle Methoden sind default, zur Laufzeit liefert sie das Mixin. Licht: `state.lightCoords`.
- `GeoModel`: `getModelResource(GeoRenderState)`, `getTextureResource(GeoRenderState)`,
  `addAdditionalStateData(T, Object, GeoRenderState)`; eigene Daten über `DataTicket.create(id, Class)`.
- Renderer: `getBlockStateDirection(T)`, `shouldRenderOffScreen()`/`getViewDistance()` ohne Argument,
  Ebenen `GeoRenderLayer<T, Void, R>#submitRenderTask`.
- `CuboidGeoBone` ist final, `renderCube`/`renderRecursively` gibt es nicht mehr: eingreifen über
  `submitRenderTasks(RenderPassInfo, OrderedSubmitNodeCollector, RenderType)` mit `info.renderPosed(..)`; gefiltert
  zeichnen = Bones selbst durchgehen.
- Eigene Bone-Bewegungen im Extract vorbereiten, in `adjustModelBonesForRender` anwenden. `BoneSnapshot`-Drehungen
  werden zur Grunddrehung **addiert** (GeckoLib 4 `setRotX` setzte sie, Tutorials nutzen das noch) → `v - bone.baseRotX()`; Translation wie 4
  (`-X`); `setHidden(h)` → `skipRender(h).skipChildrenRender(h)`.
- **Lebendige Mobs** (Vorlage `de.spacers.client.LivelyRenderer`): Kopf folgt dem Blick, Zuschnappen, Treffer-Zucken
  ohne Animationsdatei. Snapshots werden je Render-Durchgang neu angelegt (`compileBoneUpdates`), auf die Werte der
  Keyframe-Animation addieren (`b.setRotY(b.getRotY() + ..)`) häuft sich also nicht an.
  - Override mit rohem Typ: `adjustModelBonesForRender(RenderPassInfo info, BoneSnapshots bones)` (R muss
    `GeoRenderState` sein, `EntityRenderState` passt nicht in die Schranke).
  - Blick: `LivingEntityRenderState.yRot` ist schon Kopf minus Körper (Grad), `xRot` die Neigung (negativ = oben).
    Kopf-Bone: `rotY += yRot`, `rotX -= xRot` (positives `rotX` hebt die Nase; per Screenshot geprüft).
  - Schwung/Treffer im Extract als eigene Daten: `DataTickets.create("id", Float.class)`,
    `entity.getSwingAnimation(pt)` (0..1), `entity.hurtTime`. Server: `swingForAttack(InteractionHand.MAIN_HAND)`
    vor `doHurtTarget`, wenn der Mob nicht über `MeleeAttackGoal` angreift.
  - Leuchten: `AutoGlowingGeoLayer` braucht `<id>_glowmask.png`; Molang `query.head_y_rotation` ist absolut, nicht relativ.
  - Laufstaub ohne eigenes Partikel: clientseitig in `tick()` `spawnSprintParticle()` wenn `walkAnimation.isMoving()`.
- `ClientUtil.getCurrentTick()` (GeckoLib 4: `RenderUtil.getCurrentTick()`).
- Modelle ohne Renderer lesen (z. B. Vorschau im Bauplan): `GeckoLibResources.getBakedModels().cache()` (Schlüssel ggf.
  `GeckoLibResources.stripPrefixAndSuffix(id)`), `isMissingno()`; Bone: `name()`, `children()`, `pivotX()`,
  `baseRotX()` (keine Ausgangs-Schnappschüsse/Skalierung mehr), Würfel nur an `CuboidGeoBone.cubes`,
  `GeoVertex.posX()/texU()`.

### Einfacher GeckoLib-Block (Kern-Trophäe, Teil 12b)

- `Block implements EntityBlock` (`RenderShape.INVISIBLE`), BE `implements GeoBlockEntity` mit einem Loop-Controller;
  Renderer `new GeoBlockRenderer<>(ctx, BE_TYPE.get())` ohne eigenen State, Glühen wie bei Mobs per `AutoGlowingGeoLayer`
  (roher Cast). Pfade: `geckolib/models/block/<id>`, `geckolib/animations/block/<id>`, `textures/block/<id>.png`.
  Blockstate-Modell nur mit `particle`-Textur. Vorlage `de.spacers.world.CoreTrophyBlock`.

### Geo-Rüstung (geprüft mit 5.5.7, Raumanzug in Teil 11a)

- Item: `extends Item implements GeoItem`, Properties `p.humanoidArmor(ArmorMaterial, ArmorType)`; `ArmorMaterial` ist
  ein Record `(durability, Map<ArmorType,Integer> defense, enchantValue, Holder<SoundEvent>, toughness, knockbackRes,
  TagKey<Item> repair, ResourceKey.create(EquipmentAssets.ROOT_ID, id))` – ein Equipment-Asset-JSON braucht es nicht.
- Renderer: `createGeoRenderer(Consumer<GeoRenderProvider>)` überschreiben (aus `SingletonGeoAnimatable`), darin
  `getGeoArmorRenderer(stack, slot)` mit einem einmal angelegten `new GeoArmorRenderer<>(model)`. Ohne Client-Klassen-
  Probleme am Server (anonyme Klasse wird nur im Client geladen). `new GeoArmorRenderer<>(item)` nimmt die Item-ID;
  für ein Modell aller Teile: `new DefaultedGeoModel<>(id) { protected String subtype() { return "armor"; } }`.
- Pfade: `geckolib/models/armor/<id>.geo.json`, `textures/armor/<id>.png`. **Keine leere Animationsdatei**
  (`"animations": {}` → „No animation definitions found“); ohne Controller geht es ganz ohne Datei.
- Bone-Namen (javap `getBoneNameForSegment`): `armorHead`, `armorBody`, `armorLeftArm`, `armorRightArm`,
  `armorLeftLeg`, `armorRightLeg`, `armorLeftBoot`, `armorRightBoot`. Pivots wie Bedrock-Humanoid (Kopf/Körper
  `[0,24,0]`, rechter Arm `[-5,22,0]`, rechtes Bein `[-1.9,12,0]`); Würfel mit `inflate` über den Körper legen.
  Vorlage: `assets/spacers/geckolib/models/armor/space_suit.geo.json`.

### GeckoLib-Mobs (geprüft mit 5.5.7, Monddungeon-Gegner in Teil 12b, `de.spacers.mob.DungeonMob`)

- Entity: `extends Monster implements GeoEntity`, Cache-Feld + `registerControllers` mit
  `DefaultAnimations.genericWalkIdleController()` – spielt die Animationen **`move.walk`** und **`misc.idle`**.
- Renderer ohne eigene Klasse: `new GeoEntityRenderer<>(ctx, TYPE.get())` lädt
  `geckolib/models/entity/<id>.geo.json`, `geckolib/animations/entity/<id>.animation.json`, `textures/entity/<id>.png`.
- Render-State zur Laufzeit: `LivingEntityRenderState` (für Lebewesen), sonst `EntityRenderState`.
- Render-Typ pro Mob: anonyme Unterklasse mit `getRenderType(R state, Identifier tex)` →
  `RenderTypes.entityTranslucent(tex)` (halb durchsichtig, Alpha in der Textur) oder `entityTranslucentEmissive(tex)` (leuchtet ganz).
- **Nur Teile leuchten lassen:** `renderer.withRenderLayer(new AutoGlowingGeoLayer(renderer))`
  (`com.geckolib.renderer.layer.builtin`), Maske `textures/entity/<id>_glowmask.png` (gleiche Größe, nur die
  leuchtenden Pixel deckend). Der Layer will `R extends GeoRenderState`, das sieht javac nicht (Mixin) → roh casten:
  `r.withRenderLayer((GeoRenderLayer) new AutoGlowingGeoLayer(r))` mit `@SuppressWarnings({"unchecked","rawtypes"})`.
- Würfel drehen im Geo-JSON: am Würfel `"rotation": [x,y,z]` und `"pivot"` (Mitte des Würfels) – Box-UV bleibt.
- Modelle, Texturen, Glowmask und Animationen erzeugt `tools/textures.py` (`MOBS`, `MOB_ANIMS`, `mobs()`) aus einer
  Würfelliste je Knochen; UVs werden automatisch gepackt. Neue Gegner dort eintragen statt JSON von Hand.
- Fliegende Mobs: `moveControl = new FlyingMoveControl(this, 20, true)`, `createNavigation` → `FlyingPathNavigation`,
  `setNoGravity(true)`; zum Schweben über dem Boden in `customServerAiStep` leicht anheben, solange darunter kein Luftblock ist.
- Mobs ohne Atem im Vakuum: Typ in `data/minecraft/tags/entity_type/can_breathe_under_water.json` (Skill `life-support`).
- Geschoss mit Item-Aussehen: `extends ThrowableItemProjectile`, `getDefaultGravity()` → 0 für gerade Bahn,
  Renderer `ThrownItemRenderer::new`; Schaden `damageSources().mobProjectile(this, owner)`.

### Boss und Polyeder (geprüft mit 5.5.7, Kern in Teil 12b, `de.spacers.mob.Core`)

- Bossleiste: `new ServerBossEvent(UUID, Component, BossBarColor, BossBarOverlay)`, `addPlayer`/`removePlayer`
  (ServerPlayer), `setProgress`; Spieler selbst pflegen (z. B. nur in der Arena) und in `stopSeenByPlayer` entfernen,
  dann verschwindet sie auch beim Tod.
- Platten in beliebiger Richtung (Ikosaeder, Oktaeder): je Fläche ein Knochen `f<i>` mit `"rotation": [acos(ny),
  atan2(nx, nz), 0]` (Grad) um die Mitte, die Platte als Würfel auf der lokalen +y-Achse im Kind-Knochen `p<i>`.
  „Öffnen“ = Animation `position [0, d, 0]` am Kind – schiebt entlang der Flächennormale, egal wie GeckoLib die
  Vorzeichen der Drehung deutet (die Normalenmengen sind symmetrisch). `tools/textures.py` `_poly()`.
- Selbstleuchtend (ganze Entity hell wie die Lohe, Platten mit Schattierung auch im Dunkeln): im `GeoEntityRenderer`
  `getBlockLightLevel(T, BlockPos)` → 15. Nur Teile leuchten: Glowmask (oben).
- Mehr Tiefe: je Fläche gestufte Würfel (Grundplatte, erhöhte Platte, Knopf) im selben Kind-Knochen; Stacheln an den
  Ecken mit derselben Drehung; Ringe = geneigter Knochen mit Kind, dessen y-Drehung animiert wird. Ein Ring aus
  gleichen Perlen wirkt beim Drehen wie ein Standbild: stattdessen Kometen (heller Kopf, kleiner werdender Schweif), jedes
  Stück ein eigener Knochen mit fester y-Drehung (bleibt tangential, egal welches Vorzeichen). Schweif gegen die
  Drehrichtung legen, im Client mit 2–3 Bildern im Abstand von 0,3 s prüfen. Gleiche Würfel teilen
  in `tools/textures.py` ein UV-Rechteck (Details `core_*`). Nach Modelländerung im Client `F3+T` statt Neustart.
- Zwei Controller auf getrennten Knochen (Drehen am Körper, Öffnen an den Platten) laufen unabhängig.
- Kinder einer Entity finden ohne Liste: Kind speichert die UUID (`UUIDUtil.CODEC`), Eltern zählen per
  `getEntitiesOfClass(..., s -> uuid.equals(s.core))`, Kind holt die Eltern mit `level.getEntity(UUID)` und
  verschwindet, wenn sie fehlen. Bewegung auf fester Bahn: `setDeltaMovement(ziel - position)` in `customServerAiStep`.
- Beschwörer-Block wie Twilight Forest: unsichtbar (`RenderShape.INVISIBLE`, `noCollision`, Härte −1), geplanter
  Tick beim Generieren und in `onPlace`, prüft Spieler, ruft den Boss, wird Luft (`de.spacers.world.CoreSummonerBlock`).

### Animationen

`registerControllers(AnimatableManager.ControllerRegistrar)` und `getAnimatableInstanceCache()` (mit
`GeckoLibUtil.createInstanceCache(this)`) bleiben; Controller `new AnimationController<>("name", transitionTicks,
test -> …)`, Rückgabe `PlayState`. Vorgefertigt: `com.geckolib.constant.DefaultAnimations`.

### Ausgelöste Animationen und Drehrichtung (Teil 13c, am Testclient gesehen)

- Einmal-Animationen vom Server (Angriff, Brüllen): eigener Controller
  `new AnimationController<>("action", 2, test -> PlayState.STOP).triggerableAnim("stamp", RawAnimation.begin().thenPlay("attack.stamp"))`
  (`com.geckolib.animation.object.PlayState`), am Server `triggerAnim("action", "stamp")`; der Walk/Idle-Controller
  läuft daneben weiter. Beispiel `mob/Colossus`.
- **z-Drehung an seitlichen Bones:** Ein Bone auf der −x-Seite des Modells (Name `arm_r` im Generator) breitet den
  Arm mit **−z** aus, der auf +x mit **+z**. Mit vertauschtem Vorzeichen klappen die Arme vor dem Bauch zusammen.
  +x schwingt einen hängenden Arm/Bein nach vorn (und hebt eine nach −z zeigende Nase).

## Entities (Drohnen, Mobs, Geschosse)

- `DeferredRegister.createEntities(MODID)`, `ENTITIES.registerEntityType(name, Klasse::new, MobCategory, b -> b.sized(w, h))`.
- Attribute: `EntityAttributeCreationEvent` → `event.put(TYPE.get(), Klasse.createAttributes().build())`.
- Synch-Daten: `defineSynchedData(SynchedEntityData.Builder)`; Speichern `addAdditionalSaveData(ValueOutput)` /
  `readAdditionalSaveData(ValueInput)`.
- Schaden: `hurtServer(ServerLevel, DamageSource, float)` überschreiben; `hurt` ist final/void.
- **Spieler schieben** (Sog, Stoß, javap-geprüft): `player.push(vec)` setzt nur `needsSync`; Spieler bewegt der Client,
  erst `player.syncVelocity = true` (alt `hurtMarked`) schickt die Bewegung hin. Mobs brauchen das nicht.
- Nie `move()` auf dem Client (Absturz „Attempted to move entity on a logical side not permitted“).
- `registerGoals` läuft im `Mob`-Konstruktor vor den eigenen Feldern – Ziele, die Felder brauchen, im eigenen
  Konstruktor nach `super(...)` anlegen.
- Zähmbare Tiere: `TamableAnimal`, Besitzer als `EntityReference<LivingEntity>`.
- Spawn-Eier: `new Item.Properties().spawnEgg(TYPE.get())`, Item-Modell selbst anlegen.
- Mehrteilige Entities: NeoForge `PartEntity`.
- Geschosse: `Projectile`/`ThrowableItemProjectile`, `getDefaultItem()`; Treffer `onHitEntity` nur am Server werten.
- In 26.3 anders als in Tutorials/älteren Mods (geprüft mit javap):
  `protected void tick()` in Entity/Mob/Goal → `public`; `spawnAtLocation(stack)` → `(ServerLevel, stack)`;
  `type.create(level)` → `create(level, EntitySpawnReason.X)` (`MobSpawnType` → `EntitySpawnReason`,
  `SPAWN_EGG` → `SPAWN_ITEM_USE`); `moveTo(x,y,z,yr,xr)` → `snapTo`; `setInvulnerable` → `setPermanentlyInvulnerable`;
  `player.drop(s, b)` → `drop(s, b, Prediction.SERVER_ONLY)`; `getArmorSlots()` → `getItemBySlot` über
  `EquipmentSlot.Type.HUMANOID_ARMOR`; `inv.offhand` → `getItem(Inventory.SLOT_OFFHAND)`;
  `getCooldowns().addCooldown(item, t)` → `(stack, t)`; `state.blocksMotion()` weg (früher: nicht Spinnennetz/
  Bambussetzling und `isSolid()`); `HoeItem` weg → `ItemTags.HOES`; `ItemEntity`-„Owner“ → `getTarget()`;
  Tier-Klänge `CAT_PURR`/`WOLF_PANT` … liegen in 26.3 in den Sound-Varianten `CAT_SOUNDS`/`WOLF_SOUNDS` („classic“).
- Renderer: Skill `client-render-263` (EntityRenderer mit State) bzw. GeckoLib oben.

## Prüfen

- `/summon spacers:<id> x y z`, `data get entity @e[type=spacers:<id>,limit=1]` (Skill `server-tests-263`).
- Animationen und Glüh-Ebenen nur im Client (Skill `headless-client`), Szene per RCON bauen und Screenshot.
