---
name: client-render-263
description: "Client-Code 26.3: Screens/GUI (Retained Mode), HUD-Ebenen, Block-Entity-/Entity-Renderer (Submit-Pipeline), Rüstungs-Assets, Partikel, durchscheinende Blöcke."
---

# Client-Darstellung in 26.3 (NeoForge 26.3.0.102)

Ergänzt den Plugin-Skill `minecraft-modding` („GUI / render cookbook“). Quellen: MCP `minecraft-dev`
(`get_minecraft_source`, 26.3, mojmap) und das NeoForge-Quell-Jar (Skill `api-263-lookup`).
Client-Fehler zeigen sich oft nur im echten Client (Skill `headless-client`).

**Seit Fabric F5 (25.12.2026) kein NeoForge-Ereignis im gemeinsamen Code:** Was unten an Ereignissen steht, erklärt den Ablauf; eingetragen wird es in
`client/SpaceRSClient` (`extract`, `submit`, `fog`, `hud`, `renderers`, …), Einzelheiten unten, „Beide Loader“.

## Client-Code sauber trennen

- Mod-Konstruktor `(IEventBus modBus, ModContainer container)`; Client-Klassen nur hinter
  `if (FMLEnvironment.getDist() == Dist.CLIENT) SpaceRSClient.register(modBus);` – oder eigene Klasse mit
  `@Mod(value = MODID, dist = Dist.CLIENT)`. Der Server darf keine `net.minecraft.client`-Klasse laden.
- Kein `ItemStack` in statischen Initialisierern von Client-Klassen („Components not bound yet“).

## GUI: Retained Mode

1. In 26.3: `GuiGraphicsExtractor` statt `GuiGraphics`, `extractRenderState` statt `render`, `extractBackground` statt
   `renderBg`, `extractLabels` statt `renderLabels`, `blit` mit `RenderPipelines.GUI_TEXTURED`, Maus-/Tasten-Records,
   2D-Pose (Tutorials/ältere Mods nutzen noch `GuiGraphics`/`render`).
2. Außerdem:
   - `setColor`/`setShaderColor` → Farbe als letztes `blit`-Argument (`ARGB.colorFromFloat`), `RenderSystem` weg.
   - **Text ohne Alpha wird nicht gezeichnet**: `g.text(font, s, x, y, 0xFF404040, false)` bzw. `ARGB.opaque(c)`.
   - Tooltips: `g.setTooltipForNextFrame(font, lines, x, y)` in **Bildschirm**koordinaten (`pose().transformPosition`), einer je Frame.
   - `Screen.extractBackground` dunkelt ab: in Container-Bildschirmen erst `super`, dann eigene Textur.
   - `g.pose()` ist `Matrix3x2fStack` (`pushMatrix/translate/scale/popMatrix`).
   - Widgets: `MouseButtonEvent`, `extractRenderState`, Buttons `extractContents`; Maustasten ab 1.
   - Shift/Strg: `Minecraft.getInstance().hasShiftDown()`, `hasControlDown()`.
   - Entities nur zur Anzeige: `setId(-1)`, sonst „entity ID before ID assignment“.
3. Menü/Payload-Seite: Skill `menu-gui-263`.
4. Eingabe und Widgets:
   - Eingabe ist SDL3: Maustasten `InputConstants.MOUSE_BUTTON_LEFT/RIGHT/MIDDLE` (1/3/2; ältere Mods vergleichen noch `button == 0/1/2`), Tasten
     `KEY_RETURN`, `KEY_NUMPADENTER`, `KEY_PAGEUP`, `KEY_LALT`, `KEY_GRAVE`; `GLFW_MOD_CONTROL/PRESS` → `InputConstants.*`;
     `isKeyDown(key)` ohne Fenster; Maus-Zustand `SDLMouse.SDL_GetMouseState((FloatBuffer) null, null) & (1 << (b - 1))`.
   - Widgets bekommen das Ereignis: `box.keyPressed(event)`, `box.mouseClicked(event, doubleClick)`,
     `keyMapping.matches(event)`/`matchesMouse(event)`; `resize(w, h)`, `init(w, h)` ohne Minecraft.
   - `KeyMapping.Category` ist ein Record: `client/KeyCategories.MAIN`, im `RegisterKeyMappingsEvent#registerCategory`.
   - `EditBox.setFilter` gibt es nicht mehr (Eingabe selbst prüfen, z. B. `EditBox` ableiten); `setFormatter` → `addFormatter` (erster Treffer gilt).
   - `imageHeight` final, Höhe dynamisch: eigenes Feld, `getImageHeight()` und `hasClickedOutside` überschreiben, in
     `init()` `topPos` neu (nur diese drei lesen das Feld im Basis-Screen).
   - Freies Viereck/schräge Linie: eigener `GuiElementRenderState`, abgegeben über `submitGuiElementRenderState`.
   - **Hochauflösend zeichnen (Bildschirmpixel statt GUI-Pixel)**, ohne eigene Render-States (Vorlage `client/NavScreen.java`):
     `s = minecraft.getWindow().getGuiScale()`, `pose().pushMatrix(); pose().scale(1/s, 1/s)`, dann in Koordinaten ×s;
     schräge Linie = `translate`, `rotate(atan2)`, `scale(länge, breite)`, `fill(0, 0, 1, 1, c)`; Kreis/Scheibe aus Linien bzw.
     Zeilen-`fill`; Bild (z. B. 64×64) über `translate` + `scale(größe/64)` + `blit(..., 64, 64, 64, 64)`.
     `enableScissor(x0, y0, x1, y1)` nimmt die aktuelle Pose mit: **vor** dem `scale` in GUI-Koordinaten setzen.
     Vorhanden: `fillGradient` (senkrecht), `outline`, `centeredText`; Text doppelt groß über `pose().scale(2, 2)`.
   - Bilder: `new DynamicTexture(() -> name, img)`, Filter über `sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)`.
   - Item-Eigenschaften (`ItemProperties.register`) → `RegisterConditionalItemModelPropertyEvent` /
     `RegisterRangeSelectItemModelPropertyEvent` (Record + `MapCodec.unit`), Farben `RegisterColorHandlersEvent.ItemTintSources`.

## HUD-Ebenen (Sauerstoff, Treibstoff, Schiffsanzeigen)

```java
modBus.addListener(RegisterGuiLayersEvent.class, e -> e.registerAbove(VanillaGuiLayers.HOTBAR, id, MyHud::render));
static void render(GuiGraphicsExtractor g, DeltaTracker delta) { ... }
```
`g.guiWidth()/guiHeight()`, Item zeichnen `g.fakeItem(stack, x, y)`, Effektsymbol
`g.blitSprite(RenderPipelines.GUI_TEXTURED, Hud.getMobEffectSprite(effect), x, y, 18, 18)`.
26.3 schickt dem Client nur die **eigenen** Mob-Effekte; Werte anderer Lebewesen per eigener Payload.
`mc.gui.hud.leftHeight/rightHeight`, `mc.gui.overlay()`, `levelExtractor.allChanged()` (früher `levelRenderer`),
Stufen-Ereignisse als Unterklassen (`RenderLevelStageEvent.AfterSky`). Text/Flächen auf Blockseiten (Panels):
`collector.submitText(pose, x, y, seq, shadow, mode, light, argb, bg, outline)`,
`collector.submitTextBackground(pose, x0, y0, x1, y1, argb, Font.DisplayMode.NORMAL, light)`.

## Block-Entity-Renderer (Submit-Pipeline)

- `BlockEntityRenderer<T, S extends BlockEntityRenderState>`: `createRenderState()`, `extractRenderState(be, state,
  partialTick, cameraPos, crumbling)` kopiert **alles** aus der Block-Entity in den State, `submit(state, pose,
  SubmitNodeCollector collector, cameraState)` zeichnet nur aus dem State. Registrieren:
  `EntityRenderersEvent.RegisterRenderers#registerBlockEntityRenderer`.
- Items im Extract auflösen: `context.itemModelResolver().updateForTopItem(new ItemStackRenderState(), stack,
  ItemDisplayContext.GROUND, level, null, seed)`, im Submit `itemState.submit(pose, collector, light, OverlayTexture.NO_OVERLAY, 0)`.
- Modellteile: `collector.submitModelPart(part, pose, RenderTypes.entityCutout(tex), light, OverlayTexture.NO_OVERLAY, null)`.
  **Posen nie an einer geteilten `ModelPart` setzen und dann submitten** (gezeichnet wird verzögert, alle zeigen die
  letzte Pose): eigenes `Model<S>` mit `setupAnim`, `collector.submitModel(model, state, …)`.
- Eigene Geometrie (Strahlen, Flammen, Bildschirm-Pixel): `collector.submitCustomGeometry(pose, renderType, (p, vc) -> …)`.
  Vertex-Kette: `addVertex(...).setColor(...).setUv(...).setLight(...).setNormal(...)` (ohne `endVertex`).
- Text in der Welt (Konsolen, Anzeigen): `collector.submitText(pose, x, y, FormattedCharSequence, shadow,
  Font.DisplayMode.POLYGON_OFFSET, light, 0xFF000000|rgb, 0, 0)`, Font aus `context.font()`.
- Dynamische Bilder (Kartenanzeige): `DynamicTexture` + `TextureManager.register`; Upload nur auf dem Render-Thread.
- „Spieler schaut auf diesen Block“: im Extract `Minecraft.getInstance().hitResult` prüfen.
- Große Renderer, die außerhalb ihres Blocks zeichnen (große Triebwerke, Antennen, Strahlen): `getViewDistance()` und
  `shouldRenderOffScreen()` überschreiben, Sichtbarkeits-AABB mit `getRenderBoundingBox(be)` (NeoForge, am Renderer).

## Welt-Overlays ohne Block/Entity (früher `RenderLevelStageEvent` + `MultiBufferSource`/`Tesselator`)

`RenderLevelStageEvent` gibt in 26.3 keinen Buffer mehr her (nur `RenderPass`). Stattdessen (NeoForge-Bus, Client):
1. `ExtractLevelRenderStateEvent`: Daten aus Welt/Spieler lesen (`e.getLevel()`, `e.getCamera()`,
   `e.getDeltaTracker()`, `e.getFrustum()`) und in den State legen:
   `e.getRenderState().setRenderData(KEY, daten)` mit `static final ContextKey<T> KEY = new ContextKey<>(id)`.
2. `SubmitCustomGeometryEvent`: `var st = e.getLevelRenderState(); T d = st.getRenderData(KEY);`
   Kamera `st.cameraRenderState.pos` (Vec3, früher `camera.getPosition()`), `.orientation` (Quaternionf),
   Teil-Tick `st.worldPartialTicks`, Spielzeit `st.gameTime`. Zeichnen:
   `PoseStack ps = e.getPoseStack(); ps.pushPose(); ps.translate(-cam.x, -cam.y, -cam.z);`
   `e.getSubmitNodeCollector().submitCustomGeometry(ps, RenderTypes.lines(), (pose, vc) -> …)`, danach `popPose`.
- `RenderStateShard`/`CompositeState` gibt es nicht mehr: eigener Render-Typ
  `RenderType.create(name, RenderSetup.builder(pipeline)…build())` (Paket `client.renderer.rendertype`), Pipelines aus
  `RenderPipelines.*`; Vanilla-Typen in `RenderTypes` (`lines()`, `entityTranslucent(tex)`, …).
- Kein `RenderSystem.enableBlend/depthMask/…`, kein `Tesselator`/`BufferUploader`: Zustand steckt in der Pipeline.

## Entity-Renderer

`EntityRenderer<T, S extends EntityRenderState>` mit `createRenderState`, `extractRenderState(entity, state, partial)`,
`submit(state, pose, collector, cameraState)`. Lebewesen: `MobRenderer`/`LivingEntityRenderer` mit `EntityModel<S>`.
Items an Entities: `ItemModelResolver.updateForNonLiving` + `ItemStackRenderState.submit`. GeckoLib: Skill `geckolib-entities-263`.

## Ebene am Spielermodell (Raumanzug, Jetpack)

1. Daten per `RegisterRenderStateModifiersEvent#registerAvatarEntityModifier` in den State (`state.setRenderData(KEY, …)`,
   `ContextKey<T> KEY = new ContextKey<>(id)`).
2. `EntityRenderersEvent.AddLayers` → für jedes `event.getSkins()` `event.getPlayerRenderer(skin).addLayer(new MyLayer(r))`,
   `MyLayer extends RenderLayer<AvatarRenderState, PlayerModel>`, `submit(pose, collector, light, state, yRot, xRot)`.
3. `getParentModel().body.translateAndRotate(pose)` folgt Schleichen/Schwimmen; drehen mit `pose.rotateDegrees(Axis.XP, a)`.

Beispiel: `client/JetpackLayer` (Item-Modell am Rücken: `ItemModelResolver.updateForLiving` beim Extrahieren, `pose.scale(-1, -1, 1)`, weil der
Modellraum auf dem Kopf steht). Dunst, der auch Brocken verdeckt: `client/SpokeFx` (Gitter um die Kamera, waagerechte und senkrechte
durchscheinende Flächen mit `SystemRenderer.SKY`, dazu Partikel und Nebel).

## Rüstung

- In 26.3 gibt es kein `ArmorItem` mehr: Rüstung ist ein normales Item mit `props.humanoidArmor(..)` (Komponente
  `EQUIPPABLE`) und einem Ausrüstungs-Asset (Raumanzug-Teile, z. B. `spacesuit_helmet`).
- Werte: `new ArmorMaterial(durability, defense-map, enchantability, equipSound, toughness, knockback, repairTag, assetKey)`,
  Item mit `props.humanoidArmor(material, ArmorType.CHEST)`; **eigene `new Item.Properties()` je Teil**.
- Textur über Ausrüstungs-Asset `assets/<ns>/equipment/<name>.json`
  (`{"layers":{"humanoid":[{"texture":"<ns>:<name>"}],"humanoid_leggings":[...]}}`), Texturen unter
  `textures/entity/equipment/humanoid/<name>.png`. Leere `layers` lehnt 26.3 ab.
- Eigenes Modell: `RegisterClientExtensionsEvent` → `IClientItemExtensions.getHumanoidArmorModel(...)`.
- Verzauberbar nur über Tags `#minecraft:enchantable/chest_armor` usw.

## Blöcke und Item-Modelle

- Modell-Elemente dürfen beliebig gedreht sein (`"rotation": {"origin": [...], "axis": "x", "angle": -15}`, nicht nur
  22,5er-Schritte) und einzeln leuchten (`"light_emission": 15` am Element), z. B. ein Bildschirm (Vorlage `models/block/nav_computer.json`).
- Durchscheinend: im Modell-JSON `"textures": {"x": {"sprite": "...", "force_translucent": true}}`, Alpha je Fläche
  `"neoforge_data": {"color": "AARRGGBB"}`.
- Item mit eigenem Renderer (früher BEWLR/`IClientItemExtensions.getCustomRenderer`): Item-JSON
  `{"model":{"type":"minecraft:special","base":"<ns>:item/x","model":{"type":"<ns>:x"}}}` + eigener
  `SpecialModelRenderer.Unbaked` (MapCodec) über `RegisterSpecialModelRendererEvent`.
- Block, der Modell/Textur aus der BE zeigt (Tarnung, Rahmen): `ModelData` + `DynamicBlockStateModel`
  (`ModelEvent.ModifyBakingResult`), Vorlage HeroMC `mods/secretrooms/client/CamoModel`.
- Tönung: `RegisterColorHandlersEvent.BlockTintSources` / Item-Modell `tints`.
- Neu zeichnen ohne Blockänderung: `clientLevel.setSectionRangeDirty(...)`.

## Partikel und Sounds

- Partikel: `RegisterParticleProvidersEvent`; eigene `ParticleOptions` mit `MapCodec` + `StreamCodec`;
  `assets/<ns>/particles/<id>.json` bleibt.
- Sounds: `sounds.json` bleibt; nur Ogg. Schleifende Maschinen-Sounds: `AbstractTickableSoundInstance`.

## Sodium

Wenn das Pack Sodium nutzt: bei Vanilla-Render-Typen, `DynamicBlockStateModel` mit ModelData und der Submit-Pipeline
bleiben, keine Mixins in den Renderer – dann sieht es mit Sodium genauso aus (in HeroMC geprüft mit Sodium 0.9.3).

## Beide Loader (Fabric F5)

- Neues am Client in `client/SpaceRSClient` eintragen (`renderers`, `menus`, `keys`, `hud`, `pipelines`, `particles`, `fluids`, `receivers`, `tick`, `fog`, `extract`,
  `submit`, `tooltip`, `screen`), nie in den Einstiegsklassen. Pakete zum Server: `SpaceRSClient.send`.
- **Nebel:** `FogRendererMixin` am Ende von `setupFog`, Farbe und Reichweite zusammen (`Fog.data`, `Fog.color()`); auf NeoForge liegt dort auch das Ereignis.
- **Render-State:** eigene Daten mit GeckoLib (`((GeoRenderState) state).addGeckolibData(ticket, wert)`), geht auf beiden. Der State wird wiederverwendet: jedes Mal setzen, auch `null`.
- **Sichtbox** (`getRenderBoundingBox`): ohne `@Override` stehen lassen. Nur NeoForge schneidet danach weg, Vanilla zeichnet alles aus sichtbaren Abschnitten.
- **`shouldRiderSit`:** `platform/Ride`. **`canRiderInteract`:** nur das Krustenfloß, `ProjectileUtilMixin` (Fabric).
- `OitPipelineSet.builder` nimmt in Vanilla nur einen `String` (Namensraum `minecraft`): Namen mit `spacers_` beginnen. `BlockStateModel.collectParts(random, teile)` und
  `hasMaterialFlag(flag)` gibt es auf beiden, die Fassungen mit Level und Position nicht. `leftPos`/`topPos`: `AbstractContainerScreenAccessor`.
- `Camera.getCullFrustum()` ersetzt `getFrustum()` des NeoForge-Ereignisses.
