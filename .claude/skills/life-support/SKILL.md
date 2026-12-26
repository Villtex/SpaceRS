---
name: life-support
description: "Lebenserhaltung: Atmen im Vakuum, breathable, Raumanzug, Sauerstofferzeuger/dichte Räume, Temperatur; Prüfen per RCON."
---

# Lebenserhaltung (Teil 11a)

Code: `src/main/java/de/spacers/life/` – `Air` (Atmen), `SpaceSuitItem` (Anzug), `OxygenGenerator*` (Räume).
Festlegungen: `docs/ENTWURF.md` 12 („Sauerstoff“), Plan `docs/superpowers/plans/2026-12-04-teil11a-sauerstoff.md`.

## Atmen

- Hook: `platform/Hooks.breathe` (auf NeoForge aus `LivingBreatheEvent`: jedes Lebewesen, jeder Tick, nur Server). `Breath.canBreathe == false` heißt: Augen
  unter Wasser – dann nichts tun, Vanilla regelt das. Sonst bei Vakuum `canBreathe = false` +
  `airLoss = 3`; Blasen-HUD von Vanilla. Bei leerem Vorrat feuert `LivingDrownEvent` (jeden Tick, Schaden
  wird durch die Unverwundbarkeitszeit gebremst): `Air.onDrown` setzt Schaden/Blasen auf 0 und verursacht denselben
  Schaden als `spacers:vacuum` (`data/spacers/damage_type/vacuum.json`, Tags `bypasses_armor`, `no_impact`,
  `no_knockback`; Meldung `death.attack.spacers.vacuum`). Prüfen: Schwein mit `CustomName` – der Server loggt
  „Named entity … died: … suffocated in the vacuum“.
- `Air.breathable(level, pos)`: Körper der Dimension (`CelestialBody.of`) mit `breathable: true` und
  `body.thickness(level, y) >= 0.5`; ohne Körper atembar, außer Systemraum; sonst dichter Raum.
- Neuer Planet mit Atemluft: `"breathable": true` in `data/spacers/spacers/celestial_body/<id>.json` (Standard false).
- Ausgenommen: `canBreatheUnderwater()` (Untote, Fische), Spieler mit `getAbilities().invulnerable`.

## Raumanzug

- Vier `SpaceSuitItem`s (`Content.SPACE_HELMET … SPACE_BOOTS`), `Item.Properties.humanoidArmor(MATERIAL, ArmorType)`.
- **Anzug über der Rüstung** (11.12.2026): Spieler tragen ihn in `life/SuitSlot` (vier Slots, Daten in `TankSlots`
  Index 2–5, `TankSlots.suitIndex(slot)`), per `mixin/InventoryMenuMixin` am `InventoryMenu`; Feld zum Aufklappen
  `client/SuitPanel`. Immer `SpaceSuitItem.piece(entity, slot)` statt `getItemBySlot` (Anzug-Slot, sonst Rüstung) und
  danach bei Spielern `TankSlots.of(p).setChanged()`. Darstellung: Render-State-Modifier (`SuitPanel.register`) +
  `mixin/GeoArmorRendererMixin` (GeckoLib liest die Rüstung vom Entity, nicht aus dem Render-State). Die Slots lesen
  das Attachment bei jedem Zugriff neu (Laden/Sync ersetzen das Objekt). Prüfen:
  `data get entity Dev neoforge:attachments`. Geprüft 11.12.2026 im Testclient (Vakuum, Neu-Einloggen, Kreativ).
  Nur der Brustteil hat die Komponente `Content.OXYGEN` (Sekunden, `persistent` + `networkSynchronized`, damit Balken
  und HUD im Client stimmen). Änderung nur einmal je Sekunde, sonst wird der Stapel jeden Tick neu geschickt.
- GeckoLib-Rüstung: Skill `geckolib-entities-263` („Geo-Rüstung“). Ein Modell für alle vier Teile:
  `assets/spacers/geckolib/models/armor/space_suit.geo.json`, Textur `textures/armor/space_suit.png` (128×128 bei
  `texture_width` 64 = doppelte Auflösung). **Modell und Textur erzeugt `tools/textures.py` aus einer Teileliste
  (`SUIT_BONES`: Würfel je Bone mit UV-Feld)** – neue Teile dort eintragen, nie das JSON von Hand ändern; UV-Felder
  dürfen sich nicht überlappen (Box-UV-Feld = 2·(Tiefe+Breite) × (Tiefe+Höhe) im 64er-Raster).
- HUD (wie Galacticraft, 10.12.2026): `ShipHud.renderOxygen` oben rechts unter den Effekt-Symbolen (je Reihe guter/schlechter
  Effekte mit `showIcon()` 25 px tiefer), senkrechte Balken nur für die beiden Flaschen-Slots (kein Anzug-Balken, Nutzerwunsch) mit Item darunter, Restzeit
  und Temperatur darunter; unter 60 s blinkt „Sauerstoff knapp!“ unter dem Fadenkreuz. Text immer mit Alpha (`0xFF…`).

## Schweben und Düsenrucksack (Teil 13zn)

- `PlayerMixin.travel` (HEAD) → `life/Weightless.travel`: ersetzt im Schwerelosen Vanillas Bewegung, `life/Push.step` ist die ganze Rechnung
  (JUnit). Läuft nur beim eigenen Spieler (Client); der Server rechnet in `Weightless.tick` (Ende von `Player.tick`, `PlayerMixin`) aus
- **Schwimmen ohne Wasser** (Neptuns Meer, 13zz6): `Weightless.in(entity)` fragt jetzt nach dem Ort (Höhe zählt mit); im Meer ersetzt `swim` Hände und Rucksack. `in(level)` für die ganze Dimension: Wer nur in einer Höhe schwerelos ist, muss auch darüber als an Bord gemerkt werden, sonst wirft ihn die Grenze vom Deck (`PlayerMixin`). Schaden ohne Richtung stößt zufällig weg: neue Umgebungsschäden ins Tag `no_knockback`.
  `getLastClientInput()` und `getKnownMovement()` dieselbe Kraft nach und bucht den Wasserstoff ab, ohne eigenes Paket.
- Geschwindigkeit zählt an Bord relativ zum Schiff: beim Verlassen `drift` addieren, beim Betreten abziehen, **nicht** gleich nach einem
  Dimensionswechsel (neuer `LocalPlayer`). Neben Planeten `Space.bodyMotion` mitbewegen.
- Rucksack: `TankSlots.BACK` (Index 6), Füllstand = Komponente `Content.STORED_HYDROGEN`, Fluid-Capability `JetpackItem.Tank`. Modell am
  Rücken = Item-Modell in `client/JetpackLayer`. Flug-Kick: Schwerkraft 0 nimmt Vanilla aus, Schweben auf Monden `noBlocksAround`.
- Prüfen im Testclient: Slots lassen sich nicht per `item replace` füllen; Inventar öffnen, Helmknopf (526,220), Hotbar (496,494) →
  Rückenslot (440,370) bei 1280×720/GUI 2. Danach `data get entity Dev neoforge:attachments`.

## Dichte Räume

- `OxygenGeneratorBlockEntity.room(level, start)`: Breitensuche von den sechs Seiten durch alles, was nicht
  `seals` (volle Kollision, `BlockTags.STAIRS`, `Tags.BlockItems.GLASS_PANES.block()`) ist; > 2.000 Blöcke oder ungeladener Chunk (auch außerhalb der Bauhöhe) = undicht (leer).
  Neu jede Sekunde, sofort bei neuer BE (zusammengesetztes/umgezogenes Schiff). Blockzustand `sealed` = LED.
- Abfrage `inSealedRoom(level, worldPos)`: alle geladenen Erzeuger (statische Menge, `setLevel`/`setRemoved`);
  ein gerade geladener füllt seinen Raum bei der ersten Abfrage, weil Lebewesen vor den Block-Entities ticken; liegt der Erzeuger in der Werft (`Shipyard.shipAt`), wird die Weltposition mit
  `ship.toYard(ship.pose(), pos)` umgerechnet. Damit gilt derselbe Code für Bodenstationen und Schiffe.

## Prüfen (RCON, Skill `server-tests-263`)

```
execute in spacers:moon run forceload add -16 -16 48 16
execute in spacers:moon run fill 0 200 0 6 205 6 minecraft:glass outline   # NICHT hollow: leert das Innere
execute in spacers:moon run setblock 3 201 3 spacers:oxygen_generator
execute in spacers:moon run summon pig 1.5 201 1.5 {Tags:[room],PersistenceRequired:1b,NoAI:1b}
item replace entity @e[tag=suit] armor.chest with spacers:space_suit[spacers:oxygen=2]   # fast leerer Anzug
data get entity @e[tag=room,limit=1] Air          # 300 = atmet; negativ = erstickt
execute in spacers:moon run execute if block 3 201 3 spacers:oxygen_generator[sealed=true]
```
- `item replace` in einer Bash-Schleife: Ausgaben prüfen, ein stiller Fehler sieht aus wie „Anzug schützt nicht“.
- Raum als Schiff: `spacers ship assemble <ecke>`; Erzeuger liegt dann in der Werft (Anker in `ship list`).
- Im Client: Helm ab per `item replace entity Dev armor.head with minecraft:air`, Blasen und Schaden sehen.

## Sauerstoffflasche (Teil 12c)

- `life/OxygenTankItem` mit Komponente `spacers:oxygen` (600, stapelt 1). `Air.onBreathe`: ist der Anzug leer, wird die
  erste Flasche mit Inhalt in den **Flaschen-Slots** (`life/TankSlots`) verbraucht; in Luft füllt sich erst der Anzug,
  dann eine Flasche (+10/s). Nur Spieler. Anzeige (`ShipHud.renderOxygen`) zählt Anzug + Flaschen-Slots.
- Flaschen-Slots (08.12.2026): Spieler-Anhang hinter `Platform.tanks` (NeoForge: `spacers:tanks` in `NeoPlatform`) = `TankSlots`,
  `copyOnDeath`, synchronisiert; `setChanged()` ruft `Platform.syncTanks` – nach jeder Änderung an einem
  Flaschen-Stack (Komponente setzen) `TankSlots.of(p).setChanged()` aufrufen, sonst stimmt das HUD nicht. Tod:
  `TankSlots.takeDrops` gibt die Flaschen als Drops (leer bei `keepInventory`). GUI: `life/TankMenu` (Öffnen per
  Payload `TankMenu.Open` nur aus dem leeren Inventar), `client/TankScreen` im Vanilla-Stil (Sprites `container/slot`, `container/creative_inventory/tab_top_(un)selected_N`; nicht gewählter Reiter nur 26×28 aus dem 26×32-Sprite, damit er hinter der Fläche zu enden scheint) mit Reitern (auch in `InventoryScreen`
  über `ScreenEvent.Init.Post`; Lage je Bild aus `getLeftPos()`, weil das Rezeptbuch das Panel verschiebt).
  Geprüft 08.12.2026 im Testclient: Shift-Klick in die Slots, Verbrauch im Vakuum, Nachfüllen in Luft, Drop beim Tod (`data get entity Dev neoforge:attachments`).
- Prüfen per RCON mit Spieler im Client: `item replace entity Dev armor.chest with spacers:space_suit[spacers:oxygen=0]`,
  `give Dev spacers:oxygen_tank`, `data get entity Dev Inventory` zweimal im Abstand.

## Mobs im Vakuum (Teil 12b)

- `Air.onBreathe` überspringt alles mit `canBreatheUnderwater()`, und das liest in 26.3 nur den Tag
  `minecraft:can_breathe_under_water`: eigene Vakuum-Gegner dort eintragen (`data/minecraft/tags/entity_type/`), kein Code.
- Sauerstoff abziehen (Staubgeist): Komponente `Content.OXYGEN` am Brustteil (`EquipmentSlot.CHEST`) verringern;
  prüfen per RCON `data get entity Dev equipment.chest.components`.

## Temperatur und Wiedereintritt (Teil 11b)

- `life/Heat`: `temperature(level, pos)` – Körper mit `temperature: {day, night}` (Datapack) nach
  `level.getSkyDarken()` (0 Mittag … 11 Nacht, auch am Mond richtig); ohne freien Himmel Mittel, mit Tiefe unter der
  Höhenkarte bis 32 Blöcke linear zu 20 °C (`Temperature.underground`, 17q); Hitzeschutz-Anzug (13i) bis 500 °C; Systemraum `CelestialBody.Temperature.space(d)`;
  sonst `null` (keine Wirkung, keine Anzeige). Grenzen `BARE_*`/`SUIT_*`, dichter Raum schützt.
- Wirkung im selben `Hooks.breathe` (nach `Air`): Kälte über `setTicksFrozen` (Vanilla taut 2/Tick ab und
  schadet alle 40 Ticks erst bei `>= getTicksRequiredToFreeze()` → +3/Tick, Deckel +2 darüber); Hitze `igniteForSeconds`.
- **JUnit lädt keine Minecraft-Klassen:** Rechnungen, die getestet werden, in Klassen/Records ohne MC-Typen in
  Signaturen und ohne Codec im statischen Init (sonst `NoClassDefFoundError` Level/`App`). Darum liegt der Codec von
  `Temperature` in `CelestialBody`, nicht im Record.
- `ship/Reentry`: Zähler `ShipyardData.reentry` (Plot → Ticks), gesetzt in `Space.move` beim Wechsel System → Körper
  mit Luft; je Tick vorderster Block jeder Spalte (`frontBlocks`) brennt mit Chance, außer ein geladener
  Hitzeschild-Multiblock auf dem Schiff zahlt (`HeatShieldBlockEntity.shield` → Anteil 0–1, 20 FE je Spalte, Tick und
  Luftdichte; fehlende Zellen/Strom = Teilschutz, 17q); Restticks in `shipyard.dat` gespeichert; dann
  `HeatShieldPayload` an alle in der Dimension → `client/ShieldFx` (Schildblase + Plasma, Skill `render-api-263`).
  Konfig `reentryDamage` über `Platform.reentryDamage()` (NeoForge: `NeoPlatform`, `STARTUP`). Client: `TransitionPayload(glow, reentry)` →
  `ShipHud.renderFade` zeichnet Bänder am Rand für `Reentry.TICKS`.
- Prüfen per RCON: zwei Wände bauen/`assemble`, `hold`, `move` auf y 995, `drift 0 1 0` → Systemraum; dort
  `drift <id> -1 0 0` (Erdmitte bei −x) → Overworld. **Ids ändern sich beim Dimensionswechsel** (`ship list` je
  Dimension). Danach Werftblöcke zählen: `fill <anker ±4> spruce_planks replace oak_planks` gibt die Zahl zurück.
  Temperatur: Schweine mit `NoGravity`; `item replace` erst in einem **zweiten** RCON-Aufruf nach `summon` (sonst
  „No entity was found“); `data get entity … TicksFrozen` / `Fire`.
- **RCON-Zeit läuft weiter:** zwischen zwei `rcon.py`-Aufrufen tickt der Server mit 20/s – für den Wiedereintritt
  (100 Ticks) erst `tick freeze`, dann `tick step n`, alles in einer Sitzung (Skript mit `from rcon import packet`).
  Zurück in die Erde: im Systemraum `ship move` auf die Erdmitte, gerechnet aus `time query gametime`
  (`50000·cos a, 0, −50000·sin a`, `a = 2π·(t mod 864000)/864000`); mit `drift` kam das Schiff im Test 17q kaum voran. Ein Schiff in ungeladenen
  Chunks der Overworld bewegt sich nicht (`forceload` um seine Lage). Werft-Lage des Controllers suchen statt raten.
- Venus ohne Atemluft: Testschweine brauchen den vollen Anzug, sonst ersticken sie vor der Hitze. Ebenso Mars: Schweine
  ohne Anzug leben ≈ 15 s, Frost nach 60–100 Ticks ablesen. **Zombies frieren nie** (`canBreatheUnderwater` = true,
  `Heat` lässt sie aus).
- Polkappen (17l): `temperature: {…, "polar": -120, "polar_z": 15000}` gilt unter offenem Himmel jenseits von |z|.
- Client: Spieler im Systemraum fällt durch ein Schiff, wenn er per `tp` direkt aufs Deck kommt, bevor die Werft-Chunks
  da sind, und stirbt unter y −128: vorher `effect give Dev slow_falling`, dann `tp` 2 Blöcke über das Deck.

## Atmen und Ertrinken auf Fabric

- **Atmen:** `LivingEntityMixin` rechnet vor `isEyeInFluid` in `baseTick` und lenkt nur bei Widerspruch um. Fabric API hängt mit `@ModifyExpressionValue` an
  derselben Stelle (eigene Flüssigkeiten); auf die Reihenfolge der beiden nicht verlassen, sondern dahinter ansetzen.
- **Flüssigkeiten:** Bewegung und Ertrinken je Tag in `FabricFluids`, neue Flüssigkeit dort und in `fabric/src/main/resources/data/spacers/tags/fluid/` eintragen.
  `getFluidHeight(tag)` geht auch ohne `FluidBehavior`. Items: `ItemEntityMixin`.
