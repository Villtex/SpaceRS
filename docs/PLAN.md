# Plan: SpaceRS

Ziel: der Mod aus [`ENTWURF.md`](ENTWURF.md) – Schiffe aus echten Blöcken (Schiffswerft, Ansatz B), mit denen man ohne
Menü vom Boden ins All und zu den Himmelskörpern unseres Sonnensystems fliegt. Minecraft 26.3, NeoForge.

Ein Teil ist so geschnitten, dass er in eine Session passt. Wird ein Teil zu groß, wird er beim Start in a/b geteilt
und das hier eingetragen. Meilensteine (M0–M8) wie im Entwurf, Abschnitt 9.

## Ausgangslage (Stand 03.12.2026)

- Im Repo liegt nur Doku. Gerüst, Skills, Agent und Werkzeuge kommen in Teil 0 aus SQ-Nuclear-263 (gleiche
  26.3-Versionen, `docs/WERKZEUGE.md`).
- Entwurf am 03.12.2026 freigegeben. Entschieden: Entwurf, Abschnitt 10 (darunter Schiffsgröße bis ~20.000 Blöcke,
  Sodium ab Teil 2, kurze Pause beim Dimensionswechsel erlaubt). Festlegungen des Umsetzers: Abschnitt 12.
- Größte Risiken (Entwurf, Abschnitt 8) werden zuerst angegangen: Darstellung und Chunk-Übertragung (Teil 2),
  Klicks auf dem Schiff (Teil 3), Mitfahren ohne Zittern (Teil 4), Dimensionswechsel (Teil 8), Chunk-Last im All
  (Teil 9).

### Abhängigkeiten

| Mod | 26.3 | Rolle |
|---|---|---|
| NeoForge | 26.3.0.119 (oder neuer) | Loader |
| GeckoLib | 5.5.7 (Paket `com.geckolib`) | Pflicht; eingebunden in Teil 11a (Raumanzug) |
| JEI | 31.24.0.132 | optional, Teil 12 |
| Jade | 26.3.5 | optional, Teil 12 |
| CC:Tweaked | 1.122.0 | optional, Teil 14 (Schiffscomputer) |
| Sodium | mc26.3-0.9.4-beta.2 | nur als Testmod, ab Teil 2 mitprüfen (Entwurf 10, #8) |
| Iris, Distant Horizons (3.3.4-26.3) | prüfen | nur als Testmod, Teil 15 |

Verfügbarkeit neu prüfen: Modrinth-API `project/<slug>/version?loaders=["neoforge"]&game_versions=["26.3"]`.

## Regeln für jeden Teil

1. Zu Beginn: `git fetch origin && git switch -C main origin/main`.
2. Diesen Abschnitt und den Abschnitt des Teils lesen, dazu die genannten Stellen im Entwurf. Hat der Teil mehr als eine
   Handvoll Schritte, zuerst einen kurzen Detailplan mit dem Skill `superpowers:writing-plans` schreiben.
3. Skills je nach Thema (`client-render-263`, `render-api-263`, `menu-gui-263`, `transfer-capabilities-263`,
   `geckolib-entities-263`, `data-263`, `server-tests-263`, `headless-client`); jede unklare 26.3-Signatur mit
   `api-263-lookup` nachschlagen, nicht raten.
4. Nur das Thema des Teils anfassen. Was auffällt, aber nicht dazugehört, kommt nach `docs/TODO.md`.
5. Einfachste Lösung, die das Kriterium des Teils erfüllt (Ponytail). Zahlen als Konstanten; Konfigurationswerte erst,
   wenn ein Teil sie wirklich braucht.
6. Prüfen: reine Rechnungen (Lage-Umrechnung, Physik, Koordinaten-Abbildung) mit JUnit; Server-Verhalten mit GameTests
   oder RCON (`server-tests-263`); Darstellung mit Screenshots vom Testclient (`headless-client`). „Fertig“ heißt: das
   Kriterium des Teils ist im laufenden Spiel gezeigt, nicht nur kompiliert.
7. Zwischenstände committen, sobald sie bauen (`CI=true ./gradlew build`), mit „work in progress“ im Titel.
8. Planeten: kein Inhalt für einen Himmelskörper ohne freigegebenen Steckbrief (`docs/planeten/<name>.md`). Ein Teil,
   der einen Planeten baut, beginnt mit dem Steckbrief und wartet auf die Freigabe des Nutzers.
9. Zeigt sich, dass etwas anders gebaut werden muss als im Entwurf: Ändert es, was gebaut wird → Nutzer fragen;
   sonst selbst festlegen und im Entwurf, Abschnitt 12, mit Datum eintragen.
10. Am Ende: Status hier beim Teil und in `README.md` eintragen (was geht, Messwerte, was offen ist), `/ponytail-review`
    über die Änderungen des Teils, Skill-Prüfung (Pflicht: Was hat lange gedauert oder wird ein späterer Teil wieder
    brauchen? In einen vorhandenen Skill eintragen oder einen neuen anlegen und im Abschlussbericht nennen),
    `graphify update .`, committen, pushen.

## Teil 0 – Gerüst und Werkzeuge (M0)

- Gradle-Gerüst aus SQ-Nuclear-263 ohne Port-Teile (kein `wip`, kein `-Pwip`, keine Original-Quelle, keine optionalen
  Abhängigkeiten): `build.gradle`, `settings.gradle`, `gradle.properties` (`mod_id=spacers`, `mod_group_id=de.spacers`,
  NeoForge 26.3.0.119, Lizenz All Rights Reserved), Gradle-Wrapper, `neoforge.mods.toml`-Vorlage, Hauptklasse
  `de.spacers.SpaceRS`, `en_us`/`de_de`. JUnit für reine Rechnungen einrichten.
- `LICENSE` (All Rights Reserved), `NOTICE.md`, `docs/TODO.md`, `.gitignore`.
- Aus SQ übernehmen und auf SpaceRS anpassen (Port-Bezüge entfernen, Beispiele auf SpaceRS umschreiben): Skills
  `api-263-lookup`, `client-render-263`, `render-api-263`, `geckolib-entities-263`, `menu-gui-263`,
  `transfer-capabilities-263`, `data-263`, `headless-client`, `server-tests-263`, `graphify`; Agent `log-reader`;
  `tools/rcon.py`; `.mcp.json` (minecraft-dev-mcp); graphify-Hooks und Berechtigungen in `.claude/settings.json`
  (mit dem Ponytail-Eintrag zusammenführen); `.graphifyignore`.
- **Fertig:** `CI=true ./gradlew build` grün, `runServer` bis „Done“, `runClient` im Container bis zum Titelbild
  (Screenshot), README mit „Bauen und Starten“ und „Aufbau“ (Skills aufgelistet).

## Teil 1 – Werft und Schiffsdaten (M1, Server)

Entwurf 5 (Entscheidung B), 12 (Werft-Lage).
- Werftbereich je Dimension mit festen Plätzen je Schiff. Schiffsliste als gespeicherte Weltdaten: Platz, Ausdehnung,
  Lage (Position + Gierwinkel), Drehgeschwindigkeit.
- Lage-Umrechnung Werft ⇄ Welt als kleine Klasse mit JUnit-Tests.
- `/spacers ship assemble <pos>`: zusammenhängende Blöcke ab einem Startblock (mit Obergrenze) samt Block-Entities in
  die Werft kopieren und aus der Welt entfernen; `/spacers ship disassemble` setzt sie an der aktuellen Lage zurück.
- Werft-Chunks bleiben geladen und ticken, solange das Schiff existiert.
- `/spacers ship move|rotate|spin` setzen Lage und Drehung (noch keine Physik).
- **Fertig:** per RCON zusammensetzen; ein Ofen in der Werft brennt weiter; nach Serverneustart sind Schiff und
  Kisteninhalt da; Zerlegen stellt die Blöcke wieder her (GameTest oder RCON-Prüfung).

## Teil 2 – Darstellung und Übertragung (M1, Client)

Entwurf 5 (Vereinfachung 1), Risiken 1 und 4.
- Lage-Sync an die Clients (Payload); Werft-Chunks an Spieler **in der Nähe des Schiffs** senden, nicht nach Nähe
  zur Werft.
- Eigener Schiffs-Renderer: Mesh aus den Werft-Blöcken (neu bauen nur bei Blockänderung), mit der Lage zeichnen
  (Submit-Pipeline 26.3); Block-Entity-Renderer mit der Lage aufrufen; Werft-Chunks im normalen Weltrenderer
  ausblenden.
- Mit Sodium prüfen: läuft und sieht richtig aus (Entwurf 10, #8).
- **Fertig:** Screenshots: Floß (~1.000 Blöcke) an seiner Weltposition, gedreht, dreht sich per `spin` flüssig; Kiste
  und Ofen sichtbar; Bildzeit des Renderers gemessen und eingetragen.

## Teil 3 – Klicks und Bauen auf dem Schiff (M1)

Risiko 2.
- Client: Blickstrahl gegen Schiffe in Schiffskoordinaten, Umrandung, Abbauen, Setzen, Benutzen.
- Server: Reichweitenprüfungen und `stillValid` von Menüs mit Schiffslage; Sounds und Partikel an der Weltposition.
- **Fertig:** am drehenden Floß Blöcke setzen und abbauen, Kiste öffnen und befüllen; ein zweiter Spieler sieht es
  (zweiter Client oder FakePlayer).

## Teil 4 – Mitfahren, Kollision, Machbarkeitsentscheidung (M1)

Risiko 3.
- Kollision von Spielern und Mobs mit Schiffsblöcken, Mitbewegen und Mitdrehen auf dem Schiff, Bewegungsprüfung des
  Servers („moved wrongly“), Position auf dem Schiff beim Aus- und Einloggen.
- **Fertig = M1-Kriterien** (Entwurf 12): stehen, mitfahren, bauen, Kiste, Mehrspieler – mit Messwerten.
- **Danach Machbarkeitsentscheidung mit dem Nutzer** (B weiter oder Rückfall auf A), bevor Teil 5 beginnt.

## Teil 5 – Physik (M2)

Entwurf 5 (Vereinfachungen 2 und 3, Flugmodell).
- Starrkörper: Masse und Schwerpunkt aus einer Dichtetabelle der Blöcke, Trägheitstensor, Kräfte an Positionen,
  Schwerkraft; Gieren plus optische Neigung. Rechnungen mit JUnit.
- Kollision Schiff gegen Gelände (Voxel); das Schiff liegt ruhig auf dem Boden.
- **Fertig:** ein losgelassenes Schiff fällt, landet und bleibt liegen, ohne durch den Boden zu rutschen.

## Teil 6 – Steuerung (M2)

- Blöcke Steuerstand, Triebwerk, Tank (Treibstoff als Flüssigkeit, Transfer-API); am Steuerstand sitzen, Eingaben als
  Payload, Schub; Flugassistent (an/aus); einfaches HUD (Geschwindigkeit, Höhe, Treibstoff, Schub/Gewicht).
  Harte Regeln 1 und 2. Platzhalter-Texturen, Rezepte kommen in Teil 12.
- **Fertig (M2):** in der Overworld starten, fliegen, landen; leerer Tank = kein Schub; Speichern/Laden mitten im Flug.

## Teil 7 – Sechs Freiheitsgrade (M3)

- Volle Drehung (Quaternion) in Physik, Darstellung, Klicks und Mitfahren; Steuerung um alle Achsen; Flugassistent
  für alle Achsen.
- **Fertig:** Rollen und Nicken mit Passagieren ohne Zittern; Bauen auf einem gekippten Schiff.

## Teil 8 – Weltraumgrenze und Systemraum (M3)

Entwurf 6.1, 6.2, 6.4, 6.5; Risiko 5.
- Systemraum-Dimension (leerer Generator, leere Chunks nicht speichern); Datapack-Format für Himmelskörper (6.7),
  zunächst mit Sonne und Erde.
- Weltraumgrenze (Overworld y ≈ 1000), Wechsel mit Schiff (Werftinhalt in die Werft der Zieldimension umziehen) und
  Passagieren, Ziel-Chunks vorladen, Übergang hinter einem Effekt; Rückweg in die Erd-Atmosphäre → Overworld an der
  passenden x/z-Stelle (Abbildung: Entwurf 12).
- **Fertig:** Overworld → All → zurück ohne Menü; Passagiere und Kisteninhalt bleiben erhalten.

## Teil 9 – Sonnensystem sichtbar, Reisen (M3)

Entwurf 6.3, 6.5; Risiko 6.
- Sonne, Planeten und Monde als Kugeln (Platzhalter-Texturen, Maßstab nach Entwurf 6.3), Umläufe, Sternenhimmel;
  Himmel der Overworld oberhalb der Bauhöhe wird dunkel.
- Reiseantrieb und Geschwindigkeitsgrenzen nach Messung der Chunk-Last (TPS, geladene Chunks).
- **Fertig (M3):** jeder Körper ist sichtbar und anfliegbar; Messwerte im Status.

## Teil 10 – Mond (M4)

Entwurf 6.6. **Beginnt mit dem Steckbrief `docs/planeten/mond.md` und wartet auf Freigabe.**
- Mond-Dimension nach Steckbrief: Gelände, Schwerkraft (Attribut `gravity` und Schiffsphysik), Himmel, Wiedereintritt,
  Landung am Zielpunkt.
- **Fertig (M4):** Overworld → Mond → Overworld.

## Teil 11 – Überleben (M5)

Entwurf 7. Beim Start geteilt (04.12.2026): **11a** Sauerstoff, Raumanzug, Luft in Räumen (erfüllt M5);
**11b** Temperatur, Hitzeschild beim Wiedereintritt, Plasma-Effekt.
- Sauerstoff (Spielerdaten), Raumanzug (GeckoLib einbinden), Luft in geschlossenen Räumen an Bord oder auf Stationen,
  Temperatur, Hitzeschild beim Wiedereintritt (harte Regel 3).
- **Fertig (M5):** auf dem Mond ohne Anzug tödlich, mit Anzug oder Station machbar.

## Teil 12 – Fortschritt (M6)

Entwurf 7. Beim Start geteilt (04.12.2026): **12a Grundkette** – Strom (Solarpanel), Treibstoff (Elektrolyseur als
Multiblock, Nutzerwunsch), Sauerstofferzeuger mit Strom, Rezepte für alles bis zum Mondflug, Fortschritte (erfüllt
„Fertig“); **12c Mondrohstoffe** (vor 12b, das Titan und Helium-3 braucht) – Erze auf dem Mond (Eisen, Ilmenit, Mondeis,
Helium-3), Titan-Stufe (bessere Triebwerke/Tanks), Sauerstoffflaschen, Mondeis → Wasser, Akku/Kabel, JEI und Jade prüfen.
- Rohstoffe und Erze (nur auf freigegebenen Himmelskörpern), Rezepte und Fortschritt, Treibstoffkette, Energie;
  JEI und Jade optional.
- **Fertig:** vom Neustart bis zum Mondflug ohne Befehle spielbar.

## Teil 12b – Monddungeon und Kern (M6)

Entwurf `docs/planeten/mond-dungeon.md` (freigegeben 04.12.2026). Braucht Raumanzug (Teil 11) sowie Titan und
Helium-3 (Teil 12). In drei Schritten, je mit Prüfung am Server/Client:
1. **Struktur** `spacers:lava_tube` ohne Boss: Einsturzloch, Röhre mit Spalten für den Mondsprung, Seitenkammern,
   Siegelwand, Kuppel; nur im Mare, `random_spread` etwa einer je 2.500 × 2.500 Blöcke, der erste nahe am Nullpunkt,
   keiner in den Polgebieten; Selenit, Siegel- und Kammerbasalt; Beutetabellen; `/locate` geht.
2. **Kern mit Phase 1:** schwebender Boss (GeckoLib-Ikosaeder, 300 Leben, Bossleiste), Beschwörer-Block wie in
   Twilight Forest, Heimbereich und Regeln gegen Ausnutzen, Trabanten mit Regolith-Geschossen.
2a. **Röhrennetz und Gegner (Nutzerwunsch 04.12.2026):** Abzweigungen, 6–12 Räume, 3–5 mit Spawner; vier Gegner
   (Regolith-Milbe, Basaltwächter, Selenit-Irrlicht, Staubgeist, `docs/planeten/mond-dungeon.md`); eine Bosskuppel.
3. **Phasen 2 und 3, Belohnung:** Gezeitensog, Schwerkraft-Umkehr, Finsternis mit Schattensplittern; Mondkern als
   Bauteil des Schwerkraftgenerators, Trophäe, Erfolg „Finsternis“; Kammer nach dem Sieg abbaubar.
- **Fertig:** Dungeon finden, durchqueren, den Kern besiegen und den Mondkern mitnehmen – im Spiel gezeigt.

## Teil 13 – Weitere Himmelskörper (M6, wiederholt)

- Je Himmelskörper ein eigener Teil (13a, 13b …) in einer mit dem Nutzer abgesprochenen Reihenfolge; jeder beginnt
  mit seinem Steckbrief. Asteroidengürtel als eigener Teil.
- **Mars** (Steckbrief `docs/planeten/mars.md`, freigegeben 05.12.2026) in drei Teilen:
  - **13a Mars-Gelände:** Dimension, Himmel (Farbe, Tag/Nacht), Landung, Schwerkraft, neue Blöcke, Gelände nach der
    Recherche (Dichotomie, Tafelberge, Krater mit Wallauswurf, Schluchten mit Stufenwänden, Schildvulkane mit Calderen
    und Grubenketten, Dünen, Polkappen, mittlere Breiten), Höhlen, Erze (Hämatit, Olivin, Perchlorat, Eis).
  - **13b Mars-Wetter und -Himmel:** Staubsturm (Sicht, Strom, Seitenwind), Phobos und Deimos am Himmel, bläulicher
    Sonnenuntergang, Wasser gefriert, Sauerstoffkerze aus Perchlorat.
  - **13c Mars-Kreaturen:** Entwurf `docs/planeten/mars-kreaturen.md` (mehrere Höhlenarten, Lavaröhren unter den
    Grubenketten) freigeben lassen, dann bauen.
- **Fertig (M6):** durchspielbar bis zum zweiten Planeten.

## Teil 14 – Optionales (M7)

- Navigationscomputer, Autopilot, Sprungantrieb, CC:Tweaked-Anbindung – Auswahl und Reihenfolge mit dem Nutzer.

## Teil 15 – Feinschliff, Kompatibilität, Release (M8)

- Modelle, Texturen, Sounds, Balance; Prüfung mit Sodium, Iris und Distant Horizons; Release-Jar mit `LICENSE` und
  `NOTICE.md`, `CHANGELOG.md`, Spieler-Teil im README (Englisch).

## Status

| Teil | Stand |
|---|---|
| Planung | erledigt: Recherche, Entwurf (freigegeben), Werkzeuge, dieser Plan (03.12.2026) |
| 0 Gerüst und Werkzeuge | erledigt (03.12.2026): Build grün (JUnit läuft), `runServer` bis „Done“ (3,2 s), `runClient` bis zum Titelbild ([Screenshot](bilder/teil0-titel.png)); Skills, Agent, `rcon.py`, `.mcp.json` übernommen. graphify-Hooks und Berechtigungen in `.claude/settings.json`; Lizenz erlaubt Modpacks |
| 1 Werft und Schiffsdaten | erledigt (03.12.2026): `/spacers ship` (assemble, disassemble, move, rotate, spin, list); per RCON geprüft: Floß (25 Planken, Kiste, Ofen, Treppe, Fackel) zusammengesetzt ohne herausfallende Items, Ofen schmilzt in der Werft weiter (auch nach Neustart), Schiff und Kisteninhalt nach Neustart da, Drehung läuft über den Neustart weiter, Zerlegen bei Gierwinkel 93° setzt alles um 90° gedreht an die neue Lage; Abbruch bei > 20.000 Blöcken (Gelände) und bei Zielen außerhalb der Welt ohne Änderung. `Pose` mit JUnit. Detailplan `docs/superpowers/plans/2026-12-03-teil1-werft.md`; Lücken in `docs/TODO.md` |
| 2 Darstellung und Übertragung | erledigt bis auf Sodium (03.12.2026): Lage-Sync per Payload (jeden Tick, solange sich ein Schiff bewegt; Client mittelt zwischen zwei Ticks), Werft-Chunks gehen per Mixin an Spieler in Schiffsnähe (Sichtweite + Schiffsradius) und werden beim Entfernen abgemeldet; eigener Renderer mit Mesh aus den Werft-Blöcken (Culling, AO, Licht der Werft; neu nur bei Block-/Lichtänderung) und Block-Entity-Renderern in Schiffslage; Vanilla zeichnet die Werft nicht. Im Client über echten Server geprüft: Floß 30×30 (≈ 1.000 Blöcke) um 30° gedreht an seiner Weltposition ([Bild](bilder/teil2-floss-30grad.png)), `spin` 1,5°/Tick ([Bildserie](bilder/teil2-spin.png)), Kiste und Ofen sichtbar ([nah](bilder/teil2-nah.png)), `setblock` in der Werft erscheint sofort ([Bild](bilder/teil2-blockaenderung.png)), weg teleportieren und zurück lädt neu. Bildzeit (llvmpipe, 2.700 Quads): je Bild ≈ 0,3 ms Quads + 0,04 ms Extract, Mesh-Neubau 3–6 ms. **Offen:** Prüfung mit Sodium (Jar in `run/client/mods` legen wurde von der Rechteprüfung der Session abgelehnt, braucht Freigabe des Nutzers); Flüssigkeit der Drehung nur auf Bildserie gesehen (Software-Renderer ≈ 18 fps). Lücken in `docs/TODO.md` |
| 3 Klicks und Bauen | erledigt (04.12.2026): Blickstrahl gegen jedes Schiff in Werft-Koordinaten (`Minecraft.pick`-Mixin), Treffer bleibt in Werft-Koordinaten → Abbauen, Setzen, Benutzen, Block-Auswahl schicken die echte Werft-Position; Umrandung in Schiffslage (`ExtractBlockOutlineRenderStateEvent`). Server: Reichweite (`Player.isWithinBlockInteractionRange`, deckt Klicks, Abbauen und `stillValid` der Menüs) mit dem Auge in Werft-Koordinaten; Sounds/Level-Events gehen an Spieler nahe am Schiff (`PlayerList.broadcast`), Client spielt Sounds und Partikel an der Schiffslage; Drops/XP erscheinen am Schiff; Kistendeckel zählen Spieler am Schiff; ausgerichtete Blöcke (Ofen, Treppe) zeigen relativ zum Schiff richtig. Im Spiel geprüft (echter Server, zwei Clients): Abbauen und Setzen am stehenden ([Bild](bilder/teil3-abbauen-setzen.png)) und am drehenden Floß (0,5°/Tick, [Bild](bilder/teil3-drehend.png)), Kiste öffnen und befüllen (64 Stein per RCON bestätigt), Menü bleibt bei Drehung offen und schließt, wenn das Schiff 20 Blöcke wegfährt, Deckel auf/zu ([Bild](bilder/teil3-kiste.png)); zweiter Spieler sieht Setzen/Abbauen live ([Bild](bilder/teil3-zwei-spieler.png)); Abbau-Partikel am Schiff ([Bild](bilder/teil3-partikel.png)); Ofen bei 90° Gierwinkel mit Front zum Spieler ([Bild](bilder/teil3-ofen-90grad.png)). Sounds nur im Code (kein Audiogerät). Nachtrag: schwarze Außenflächen an Werft-Chunk-Grenzen (Fehler aus Teil 2) behoben, Nachbar-Chunk wird mitgeladen und -geschickt ([vorher/nachher](bilder/teil3-raender-vorher-nachher.png)); Fackelflammen, Rauch und Funken auf dem Schiff (`animateTick` je Schiff, Partikel vor der 32-Block-Prüfung umgeleitet, [vorher/nachher](bilder/teil3-fackeln-vorher-nachher.png)). Lücken in `docs/TODO.md` |
| 4 Mitfahren, Kollision, Machbarkeit | erledigt (04.12.2026): Spieler, Mobs und Items kollidieren mit Schiffsblöcken (Vanilla-Kollision in Werft-Koordinaten: Wand, Treppe, Halbstufe, Landen, Springen) und fahren mit (Server: Nicht-Spieler; Client: eigener Spieler und fremde Entities; Sprünge per Teleport); kein „moved wrongly“, kein Flug-Kick (`allow-flight=false`), kein Fallschaden auf dem Deck; Setzen in die eigene Position wird abgelehnt; Position auf dem Schiff übersteht Aus-/Einloggen auch beim Drehen. Im Spiel geprüft (echter Server, zwei Clients, Floß 30×30 ≈ 1.000 Blöcke): Kamera relativ zum Schiff je Bild über 300 Bilder ≤ 1,5 mm bei 1°/Tick (Rand ≈ 4 m/s, Gehgeschwindigkeit), ≤ 3 mm bei 2°/Tick, ≤ 1 mm bei Drehung + Gleiten 3 m/s, Höhe exakt konstant, immer „auf dem Boden“; an der Wand Mitte bei 97,300 (Fläche 97,0 + halbe Breite); Sprunghöhe 1,25; zweiter Spieler sieht den Mitfahrenden ruhig stehen ([vorher/nachher](bilder/teil4-zweiter-spieler-vorher-nachher.png), [Bildserie](bilder/teil4-zweiter-spieler.png)); Setzen ([Bild](bilder/teil4-setzen-fahrt.png)), Abbauen und Kiste ([Bild](bilder/teil4-kiste-fahrt.png)) während der Fahrt. Detailplan `docs/superpowers/plans/2026-12-04-teil4-mitfahren.md`, Skill `ship-riding`; Lücken in `docs/TODO.md` (u. a. Server prüft Spieler nicht gegen Schiffsblöcke). **Machbarkeitsentscheidung (Nutzer, 04.12.2026): B weiter.** |
| 5 Physik | erledigt (04.12.2026): `RigidBody` (Masse, Schwerpunkt, Trägheitstensor aus Blöcken, Kräfte an Positionen → Beschleunigung und Gier-Beschleunigung, JUnit), Dichte je `SoundType` (Holz 600 kg, Stein 2.500, Metall 7.800 …); `ShipPhysics`: Schwerkraft 9,81 m/s², Luftwiderstand ×0,98/Tick (Endgeschwindigkeit ≈ 1,2 Blöcke/Tick), Drehung um den Schwerpunkt, Kollision der Außenblöcke gegen Gelände (Vanilla `Shapes.collide` je Achse, Kästen gedreht als AABB), Bodenreibung, ungeladene Chunks → Stillstand; Körper neu bei Blockänderung in der Werft (Mixin `updatePOIOnBlockStateChange`); `/spacers ship hold|release` (festgehalten = altes Befehlsverhalten), Schiffe stehen bei `/tick freeze`. Am Server geprüft (Flachwelt): Floß 5×5 fällt 30 Blöcke in 60 Ticks (Schritte wachsen gleichmäßig um 0,0245), landet exakt auf Bodenhöhe (Lage −59,500) und bleibt unverändert liegen; landet auf Stein eine Stufe höher bzw. auf einer Halbstufe (−59,0); drehend losgelassen klingt die Drehung ab und steht bei der Landung; Boden weggenommen → fällt wieder; Werft-Block über der Halbstufe abgebaut → sinkt auf den Boden; 30×30 und 60×60×2 (7.200 Blöcke) fallen und landen. Kosten ruhend ≈ 0,2 ms/Tick je 1.000 Blöcke (7.200 Blöcke ≈ 1,7 ms). Im Client: Spieler (Überleben) auf dem 30×30-Floß fällt 15 und 25 Blöcke mit, steht danach auf dem Deck (y −59,0), kein Schaden ([Bildserie](bilder/teil5-fall.png)). Optische Neigung auf Teil 6 verschoben (Entwurf 12). Detailplan `docs/superpowers/plans/2026-12-04-teil5-physik.md`, Skill `ship-physics`; Lücken in `docs/TODO.md` |
| 6 Steuerung | erledigt (04.12.2026), **M2**: Blöcke Steuerstand (Sitz + Kreisel 200 kN·m), Raketentriebwerk (200 kN entgegen der Düse, 2 mB/Tick bei vollem Schub), Treibstofftank (16.000 mB, Transfer-API, Eimer), Flüssigkeit Raketentreibstoff; Texturen und HUD im „Modern“-Stil von SQ-Nuclear (Nutzerwunsch, `tools/textures.py`, [Texturen](bilder/teil6-texturen.png)). Sitz-Entity fährt mit, Eingabe = Vanillas Eingabepaket (W/S, A/D, Springen/Sprinten, Shift aussteigen) + Payload für V (Flugassistent), HUD per Payload; optische Neigung bis 4° (nur Darstellung). Im Spiel geprüft (echter Server + Client, 3×3-Deck mit 4 Triebwerken nach unten, Tank, Steuerstand ≈ 52 t, S/G 1,49): Hinsetzen, HUD ([Bild](bilder/teil6-sitzen-hud.png)), Steigen 30 Blöcke in 4 s, Loslassen → Höhe exakt gehalten (−29,002), Vorwärtsflug mit Heck-Triebwerk 6 m/s ([Bilder](bilder/teil6-steigen-vorwaerts.png)), A dreht 2°/Tick und stoppt, Strg → Landung exakt auf dem Boden, Pilot sitzt weiter ([außen](bilder/teil6-flug-aussen.png)); V schaltet den Assistenten ([HUD](bilder/teil6-hud-assistent-aus.png), leer: [HUD](bilder/teil6-hud-kein-treibstoff.png)), Shift steigt aus, Steuerstand abbauen wirft den Piloten ab. Am Server (RCON): Schweben verbraucht Treibstoff, leerer Tank → fällt und landet exakt (−58,500); am Boden mit Assistent kein Verbrauch; Neustart mitten im Schweben (auch mit Pilot) → gleiche Höhe, Drift und Tankinhalt, Pilot steht danach im Steuerstand. JUnit `ThrustTest`. Detailplan `docs/superpowers/plans/2026-12-04-teil6-steuerung.md`, Skills `ship-physics` (Steuerung), `spacers-style`; Lücken in `docs/TODO.md` |
| 7 Sechs Freiheitsgrade | erledigt (04.12.2026): Lage als Quaternion in Physik (Trägheitstensor in Weltlage, Drehung um den Schwerpunkt, Kollisionshüllen gedreht), Darstellung, Umrandung, Klicks, Mitfahren, Sync und Speichern; Nicken/Rollen per Pfeiltasten (`SteerPayload`), Kreisel und Flugassistent auf allen drei Achsen (richtet zur Waagerechten auf, gleicht Triebwerks-Drehmoment aus); optische Neigung aus Teil 6 entfällt. Am Server (RCON): 5×5-Floß mit 20° Rollen fällt und landet exakt auf der tiefsten Ecke (−58,675) und bleibt liegen; gehaltenes Floß rollt 1°/Tick, Rüstungsständer bleiben bis 58° exakt auf ihrem Deckpunkt, ab 60° rutschen sie; Schiff mit Triebwerken und schiefem Schwerpunkt schwebt exakt waagerecht, nach einem Stoß (3°/Tick nicken, 2° rollen) in ≈ 5 s wieder waagerecht. Im Spiel (echter Server + Client): Spieler auf rollendem/nickendem Floß 9×9 (1°/Tick, bis 37°): Füße je Bild ≤ 0,3 mm am Deckpunkt, immer auf dem Boden, über 315 Bilder ([Bild](bilder/teil7-rollen.png)); Gehen auf 15° Neigung hangauf/-ab/quer mit normaler Geschwindigkeit, kein „moved wrongly“; Bauen auf dem gekippten Schiff (Gieren 30°, Nicken 15°, Rollen 10°): Treppe, Ofen (Front zum Spieler), Glas setzen ([Bild](bilder/teil7-bauen-gekippt.png)) und abbauen ([Bild](bilder/teil7-abbauen-gekippt.png)); Pilot fliegt, nickt (bis 35°) und rollt (bis 42°) mit den Pfeiltasten, Assistent richtet nach dem Loslassen in ≈ 3 s auf; Pilot je Bild ±0,3 mm am Sitz ([Bild](bilder/teil7-pilot-rollen.png)); gekippte Lage übersteht Neustart. JUnit `PoseTest`, `RigidBodyTest`. Detailplan `docs/superpowers/plans/2026-12-04-teil7-sechs-freiheitsgrade.md`; Lücken in `docs/TODO.md` (u. a. kein Kippen über Kanten) |
| 8 Weltraumgrenze, Systemraum | erledigt (04.12.2026): Steckbriefe Erde und Sonne (freigegeben); Systemraum `spacers:system` (leerer Flachgenerator, schwarzer Himmel, Höhe wie Overworld; leere Chunks außerhalb der Werft werden nicht gespeichert); Datapack-Registry `spacers:celestial_body` (Dimension, Elternkörper + Abstand, Radius, Atmosphärenkugel, Schwerkraft, Luftdichte, Weltraumgrenze, Umfang); Schwerkraft und Luft für Schiffe je Dimension (über y 320 dünner bis zur Grenze, im All keine); Abbildung x/z ↔ Kugel (JUnit `SphereMapTest`); Umzug mit Schiff: Ziel-Chunks vorladen, Werftinhalt (ganzer Kasten) in einen freien Platz der Zieldimension, Mitfahrer teleportieren, Pilot wieder auf den Sitz, weißes Ausblenden 1,5 s. Am Server (RCON): Floß mit Kiste und Schwein/Rüstungsständer steigt mit 1 Block/Tick über y 1.000 → im Systemraum bei (52.230, 0) über der Erde, beide auf dem Deck, Kiste mit 5 Diamanten; zurück in die Atmosphäre (3° N) → Overworld bei z −869, y 970. Im Spiel (echter Server + Client, 5×5-Schiff mit 4 Triebwerken): Pilot steigt mit der Leertaste über die Grenze, sitzt im Systemraum weiter, HUD zeigt S/G ∞; Rückflug mit Passagier (Rüstungsständer) → Overworld bei z −7.978 (28,7° N), Pilot sitzt, Passagier auf dem Deck, Kiste mit 7 Diamanten und 3 Äpfeln ([Bilder](bilder/teil8-hin-zurueck.png), [Übergang](bilder/teil8-uebergang.png)); kein Ladebildschirm zu sehen. Detailplan `docs/superpowers/plans/2026-12-04-teil8-weltraumgrenze.md`, Skill `space-dimensions`; Lücken in `docs/TODO.md` (u. a. zweiter Spieler als Passagier nicht geprüft, im All nur mit Triebwerken in Flugrichtung bremsbar) |
| 9 Sonnensystem, Reisen | erledigt (04.12.2026), geteilt in 9a (Körper, Darstellung) und 9b (Reisen, Messung): 16 neue Steckbriefe „nur sichtbar“ (Merkur bis Triton, freigegeben), 18 Körper im Datapack mit Umlauf (`period`, `phase`), Farbe und Saturnring; Umlauf als reine Funktion der Spielzeit (JUnit `OrbitTest`), Registry geht an den Client; Schiffe nahe einem Körper (2 × Atmosphäre) werden mitgenommen (RCON: Floß bei der Erde hält über 558 Ticks den Abstand). Darstellung im Systemraum: Kugeln mit Sonnenlicht, Saturnring, 1.500 Sterne, schwarzer Himmel ([Bilder](bilder/teil9-systemraum.png)); Overworld-Himmel wird über y 320 bis zur Grenze schwarz ([Bilder](bilder/teil9-overworld-himmel.png)). Reiseantrieb (Taste B, HUD „TRAVEL“): im freien Systemraum Schub und Kreisel × 10 bei gleichem Verbrauch, höchstens 10 Blöcke/Tick. **Messwerte** (Testserver + Software-Client auf 4 Kernen, Sichtweite 8): Systemraum in Ruhe mit Spieler ≈ 3.445 geladene Chunks, 2,4–3,5 ms/Tick; Mitfahrer auf einem Floß mit 0,8/1,5/3 Blöcken/Tick ≈ 3.445–3.482 Chunks, Median 3,5 ms, max. 6,4 ms; Reiseflug mit Pilot: 10 Blöcke/Tick nach ≈ 8 s, ≈ 5.070 Chunks, 6,5–10,4 ms/Tick (20 TPS), keine „moved too quickly“-Meldung, Pilot bleibt sitzen. Bei 20/50 Blöcken/Tick (per Befehl) bleibt der Pilot zurück → Grenze 10. Dafür: Sprung-Erkennung nach Schiffsgeschwindigkeit, Mitfahrer bei > 1 Block/Tick von der Bewegungsprüfung ausgenommen. Detailplan `docs/superpowers/plans/2026-12-04-teil9-sonnensystem.md`; Lücken in `docs/TODO.md` (Platzhalter-Kugeln, ferne Schiffe ohne Tiefe hinter Planeten, aus der Overworld keine Körper sichtbar, Pilot über 10 Blöcke/Tick) |
| 10 Mond | erledigt (04.12.2026), **M4**: Steckbrief `docs/planeten/mond.md` (freigegeben, Lebewesen-Schwerkraft Variante B). Dimension `spacers:moon` (−64…320) mit Vanilla-Rauschgenerator: Hochland y 64–92 mit Hügeln, Mare (dunkler Basalt unter Regolith, `continents` < −0,15), Krater aus eigener Dichtefunktion `spacers:craters` (drei Zellraster, 3–150 Blöcke Radius, Rand und flacher Boden, vom Seed abhängig; JUnit `CratersTest`), oben 3 Blöcke Regolith; neue Blöcke Regolith, Mondgestein, Mare-Basalt. Schiffe: 1,62 m/s², keine Luft; Grenze y 600, Anflugkugel 660, Umfang 30.000, Weltgrenze 30.000 (Werft per Mixin ausgenommen); Ausblenden schwarz. Lebewesen (Attribut-Modifikatoren beim Betreten, JUnit `LowGravityTest`): Schwerkraft ×1/6, Sprung 2 Blöcke, Fallschaden wie aus 1/6 der Höhe. Himmel schwarz mit Sternen auch am Tag, Sonne von Vanilla, Erde als feste Kugel 55° über Süd mit Phasen ([Bilder](bilder/teil10-mond.png), [Erdphasen Mittag/Mitternacht](bilder/teil10-erdphasen.png)). Am Server (RCON): Floß fliegt vom Systemraum in die Mondkugel (Äquator, +x) → Mond bei x 0, z −3,6, y 570, fällt mit genau 1,62 m/s² (Zuwachs 26 Blöcke je 80 Ticks) und landet auf dem Gelände, Kiste mit 5 Diamanten an Bord; über y 600 → Systemraum 690 Blöcke von der Mondmitte; Schwein im Mond: Schwerkraft 0,0132, Sprungkraft 0,247, sichere Fallhöhe 18,2, Fallschaden ×0,165; Weltgrenze Mond 30.000, Overworld unverändert. Im Spiel (echter Server + Client): **Overworld → Systemraum → Mond → Systemraum → Mond → Overworld** mit Pilot auf dem Sitz, Kiste mit 7 Diamanten am Ende noch da; Ankunft von +z bei x 7.372 (Länge 88°), von −z bei x −7.502 (−90°); Landung mit Strg; Sprung im Überleben 2,00 Blöcke, ≈ 1,7 s in der Luft; Fall aus 40 Blöcken 3 Schaden. Dabei gefunden und behoben: Schiffe fuhren in Chunks, deren Entities noch nicht ticken – Sitz und Mitfahrer blieben zurück; jetzt wartet das Schiff (danach 627 Blöcke Seitwärtsflug durch frische Chunks mit Pilot). Detailplan `docs/superpowers/plans/2026-12-04-teil10-mond.md`, Skill `planet-datapack`; Lücken in `docs/TODO.md` (u. a. Mare an der Oberfläche nicht dunkler) |
| 11a Sauerstoff, Anzug | erledigt (04.12.2026), **M5**: GeckoLib 5.5.7 eingebunden (Pflicht). Atembar nach Körper (`breathable`, Erde) und Luftdichte; im Vakuum ertrinken Lebewesen in ≈ 5 s Luft + Vanilla-Ertrinkungsschaden. Raumanzug (Helm, Anzug, Hose, Stiefel) als GeckoLib-Rüstung, 600 s Sauerstoff im Anzug, Balken am Item, HUD rechts neben der Hotbar (Zeit bzw. „OFFEN“); füllt sich in Luft. Sauerstofferzeuger füllt geschlossene Räume (≤ 2.000 Blöcke, LED grün/rot), auch auf Schiffen. Am Server (RCON, Mond): Schwein ohne Anzug, mit halbem Anzug und mit leerem Anzug ertrinkt; mit vollem Anzug Luft 300, Sauerstoff 600 → 599 nach einer Sekunde; im dichten Glasraum Luft 300, Raum geöffnet → Schwein erstickt, Leck geschlossen → LED grün, Schwein atmet; Raum als Schiff zusammengesetzt, 30° gedreht und fallend: Schwein atmet weiter. Im Spiel (echter Server + Client): Anzug am Spieler ([Bild](bilder/teil11a-anzug-raum.png) links), Helm ab → Blasen weg, Schaden, Tod („drowned“, [Bild](bilder/teil11a-ohne-helm.png)); im Glasraum mit Erzeuger ohne Helm Luft 300, Anzug füllt nach (100 → 180 s in 8 s, [Bild](bilder/teil11a-anzug-raum.png) rechts). Alle Texturen auf 32×32 umgestellt (Nutzerwunsch). Nachträglich (Nutzerwunsch): Tod im Vakuum mit eigener Meldung „suffocated in the vacuum“ (Schadenstyp `spacers:vacuum`), Treppen und Glasscheiben halten Luft, Halbstufen nicht (RCON: Raum mit Treppe und zwei Scheiben in der Wand dicht, Halbstufe statt Treppe undicht). Anzug nachträglich detailreicher (Nutzerwunsch): Visier, Helmlampe, Antenne, Rucksack mit Anzeigen und zwei Flaschen, Brust-Bedienteil, Schulterpolster, Handschuhe, Knieschoner, Gürteltaschen, Sohlen, Missionsband und Abzeichen ([Bild](bilder/teil11a-anzug-detail.png)). Detailplan `docs/superpowers/plans/2026-12-04-teil11a-sauerstoff.md`, Skill `life-support`; Lücken in `docs/TODO.md` |
| 11b Temperatur, Hitzeschild | erledigt (05.12.2026): Temperatur je Körper (Datapack `temperature`, Mond +120/−170 °C nach Tageszeit) und im Systemraum nach Sonnenabstand (JUnit `TemperatureTest`); ohne Anzug −20…+50 °C, Anzug −200…+150 °C, dichter Raum schützt; zu kalt Vanilla-Frost, zu heiß Feuer; HUD „T“ über O₂. Wiedereintritt aus dem Systemraum in Luft: 5 s Flammen, vorderste Blöcke verbrennen (1 %/Tick × Luftdichte × Konfig `reentryDamage`), Hitzeschild (3 Ziegel + 3 Titan → 4, Tag `spacers:heat_shield`) schützt; Glühen am Bildrand. Am Server (RCON): Wand 3×3×2 Planken ohne Schild verliert beim Einflug in die Erde 8 von 18 Blöcken, gleiche Wand mit Schild-Front 0 (9 Planken, 9 Schilde heil); Mond nachts Schwein ohne Anzug TicksFrozen +1/Tick, mit Anzug 0; mittags ohne Anzug brennt; Systemraum mit Anzug bei 15.000 Blöcken von der Sonne brennt, bei 35.000 nicht. Im Spiel (Server + Client): Anzeige −170 °C, ohne Helm Frost am Bildrand und blaue Anzeige ([Bild](bilder/teil11b-temperatur.png)); Einflug vom Systemraum mit Spieler auf dem Floß: orangefarbenes Glühen ([Bild](bilder/teil11b-wiedereintritt.png)). Lücken in `docs/TODO.md` |
| 12a Grundkette | erledigt (04.12.2026): Rezepte für Steuerstand, Triebwerk, Tank, Sauerstofferzeuger, Raumanzug (4 Teile), Solarpanel, Maschinengehäuse (8 Stück), Anschlüsse (Energie, Wasser, Treibstoff), Elektrolyseur-Steuerung – nur Vanilla-Material (Eisen, Kupfer, Redstone, Glas, Lapis, Hochofen, Kompass, Wolle, Laub). Solarpanel: stehendes Modell (Fußplatte, Mast mit Anschlusskasten, Zellenfeld 20×18 px auf 1,5 Blöcken Höhe, 22,5° zum Setzenden geneigt, Nutzerwunsch, [Bild](bilder/teil12a-solarpanels.png)), bis 20 FE/Tick bei Tag, gibt den Strom direkt an angrenzende Maschinen (kein Speicher, keine Kabel). Elektrolyseur = 3×3×3-Multiblock wie in SQ-Nuclear (Nutzerwunsch): Steuerung vorn unten, Gehäuse, Glas, Energieanschluss, Wasseranschluss oben, Treibstoffanschluss; prüft jede Sekunde den Aufbau (LED grün/rot, Klick zeigt Inhalt oder fehlende Blöcke); 1 mB Wasser + 40 FE → 1 mB Treibstoff je Tick (zwei Panels), Tanks je 8.000 mB; Anschlüsse über Block-Capabilities (Eimer, Rohre anderer Mods). Sauerstofferzeuger braucht 100 FE/s (Puffer 100.000 = eine Nacht). Fortschritte: Eisen (schaltet alle Rezepte frei) → Solarpanel → Volltanken → Schiffsbauer → Abheben → Ein kleiner Schritt → Heimkehr, dazu Angezogen. Am Server (RCON): Aufbau geformt, 100 mB in 5 s, nachts kein Treibstoff, Gehäuse weg → steht, wieder da → läuft; Erzeuger ohne Strom undicht, mit Panel dicht; Crafter: Gehäuse ×8, Steuerstand (beliebige Wolle), Helm, Sauerstofferzeuger, Anschlüsse. Im Spiel (Überleben): Eisen → Rezepte freigeschaltet, Wassereimer am Wasseranschluss +1.000 mB, leerer Eimer am Treibstoffanschluss → Treibstoffeimer („Volltanken“), Statusanzeige ([Bild](bilder/teil12a-elektrolyseur.png); Energieanschluss seither rot). Der Mondflug selbst ist seit Teil 10 gezeigt; Treibstoffbedarf grob 8–10 Eimer hin und zurück (ein Tank 16). Detailplan `docs/superpowers/plans/2026-12-04-teil12a-grundkette.md`, Skill `spacers-machines`; Lücken in `docs/TODO.md` |
| 12c Mondrohstoffe, Titan | erledigt (04.12.2026): Mond-Erze per Biom-Modifier – Mond-Eisenerz im Mondgestein (≈ 64 Blöcke/Chunk im Hochland, gibt Roheisen), Ilmenit im Mare-Basalt (Roh-Ilmenit → Titanbarren im Ofen/Hochofen), Helium-3-Regolith (Schaufel, Helium-3-Proben für 12b), Mondeis nur im Polgebiet (|z| > 7.500, eigener Platzierungsfilter `spacers:polar`; ≈ 260 Blöcke/Chunk dort, keins bei z 2.000); Mondeis + Eimer → Wassereimer. Titan-Stufe: Titan-Triebwerk 500 kN bei 4 mB/Tick, Titan-Tank 64.000 mB, Sauerstoffflasche 600 s (springt ein, wenn der Anzug leer ist; füllt sich in Luft; Anzeige zählt Anzug + Flaschen); Akku 200.000 FE (vorn Ausgang), Stromkabel ohne Speicher (verteilt im Netz ≤ 512 Kabel); Fortschritt „Leichter, stärker“ (Titan) schaltet die Titan-Rezepte frei. **Gefunden:** 26.3 baut die Höhenkarte `OCEAN_FLOOR_WG` aus dem Tag `minecraft:blocks_motion_in_heightmap`; ohne Mondblöcke darin lag sie auf dem Grundgestein und Vanillas Erz-Feature setzte still nichts – jetzt stehen alle festen SpaceRS-Blöcke im Tag. Am Server (RCON): Beute aller Erze, Hochofen (4 Roh-Ilmenit → 4 Titan), Crafter für alle neuen Rezepte; Panel → 10 Kabel → Akku → 3 Kabel → Sauerstofferzeuger: Erzeuger bekommt 20 FE/Tick, Akku lädt bei vollem Erzeuger (3.620 FE in 10 s) und gibt nachts alles ab; Kabelschleife vom Ausgang zurück an den Akku: Erzeuger bleibt versorgt (Fehler gefunden und behoben). Im Spiel (echter Server + Client): Schiff ≈ 100 t mit drei Titan-Triebwerken S/G 1,40, steigt 20 Blöcke in 4 s, 12 mB/Tick, Tankanzeige von 64.000; auf dem Mond Anzug leer → Flasche 600 → 593 in 7 s, Luft 300, kein Schaden; Flasche füllt sich in Luft (+10/s); Tankinhalt und Akkuladung überstehen einen sauberen Neustart. JEI (mit `mezz_config`) zeigt Items und Rezepte, Jade die Akkuladung – beide nur, wenn sie auch auf dem Server liegen ([Bild](bilder/teil12c-titan-jei-jade.png)). Detailplan `docs/superpowers/plans/2026-12-04-teil12c-mondrohstoffe.md`; Skills `planet-datapack` (Erze, Höhenkarten-Tag), `data-263`, `spacers-machines`, `life-support`; Lücken in `docs/TODO.md` |
| 12b Monddungeon und Kern | erledigt (05.12.2026), **M6-Dungeon**: **Schritt 1 erledigt** (04.12.2026): Struktur `spacers:lava_tube` – Einsturzloch (Ø 13, 30–40 tief, Regolith-Schutthügel), gewundene Röhre aus Mare-Basalt (120–180 Blöcke, 9 breit, 7 hoch, Basalt-Rippen, Selenit-Nischen), 2–3 Spalten nur mit Mondsprung, 2–4 Seitenkammern (Vorrat, Ilmenit-Ader, Gezeitenrätsel, Eisgrotte nahe am Pol), Siegelwand, Kuppel Ø 31 × 21 aus Kammerbasalt mit Selenit-Ringen; neue Blöcke Selenit (Licht 7), Siegelbasalt, Kammerbasalt; Beutetabelle `spacers:chests/lava_tube`. Am Server: `/locate` findet den ersten 780 Blöcke vom Nullpunkt, weitere nur bei \|z\| ≤ 6.000; Region-Dateien gelesen ([Draufsicht](bilder/teil12b-karte.png)); Kiste mit Beutetabelle; Item auf der Druckplatte → Tür offen, weg → zu. Im Spiel (echter Server + Client, Überleben mit Anzug): Loch und Röhre ([Bilder](bilder/teil12b-lavaroehre.png)), Anlauf und Sprung über die 6-Block-Spalte gelingt mit Mondschwerkraft (Landung dahinter, kein Schaden), mit Erdschwerkraft fällt Dev hinein; Siegelwand bleibt aus 12 Blöcken zu und fällt, sobald Dev davor steht ([vorher/nachher](bilder/teil12b-siegelwand.png)). JUnit `LavaTubeLayoutTest`. **Nachtrag (Nutzerwunsch, 04.12.2026):** Lavaröhre ist jetzt ein Röhrennetz – Röhren wachsen als Baum vom Loch (Zufallsweg mit wechselnden Bögen, große und kleine Röhren), Verbindungsröhren laufen in andere Röhren (Kreuzungen, Schleifen); die Bosskuppel liegt am Ende einer weit entfernten Röhre in beliebiger Richtung, die Spalten auf dem Weg dorthin; 6–12 Räume als Durchgangshallen und an Röhrenenden, 3–5 davon Spawner-Hallen (11×11) mit Kiste. JUnit: 300 Seeds gültig, Kuppel in allen 8 Richtungen, Hallen und Verbindungsröhren in über der Hälfte. **Schritt 2a erledigt** (04.12.2026): vier Gegner als GeckoLib-Entities mit Lauf-/Ruhe-Animation (`de.spacers.mob.DungeonMob`, Modelle/Texturen/Animationen aus `tools/textures.py`): Regolith-Milbe (6 Leben, 2 Schaden, Gruppen), Basaltwächter (60/8, Rückstoß 3, selbst kein Rückstoß; Nutzerwunsch: detailreiches Modell in Ebenen mit Schulter-, Brust- und Knieplatten, Selenit-Kristallen und Leucht-Ebene für Augen, Adern und Herz), Selenit-Irrlicht (16, schwebt, schießt Lichtsplitter: 3 Schaden + 2 s Blindheit), Staubgeist (20/1, halb durchsichtig, alle 8 s 3 s unsichtbar, nimmt je Treffer 30 s Anzug-Sauerstoff); atmen nicht (Tag `can_breathe_under_water`), Beutetabellen laut Entwurf, Spawner der Hallen gefüllt. Spawn-Eier für alle vier (Nutzerwunsch, je eigene Textur wie Vanilla 26.3; im Spiel: jedes Ei erzeugt seinen Gegner, [Bild](bilder/teil12b-spawn-eier.png)). Am Server (RCON): Spawner in einem frischen Dungeon tragen die Gegner, alle vier nach 10 s im Vakuum mit Luft 300 und Mondschwerkraft. Im Spiel (echter Server + Client, Überleben mit Anzug): Spawner erzeugt Milben, sobald Dev nahe ist ([Bild](bilder/teil12b-gegner.png)); Staubgeist: Sauerstoff 598 → 566 → 534 …; Irrlicht schwebt 4–5 Blöcke über dem Boden, Splitter treffen mit Blindheit; Wächter wirft Dev 4 Blöcke hoch und tötet ihn in drei Schlägen („slain by Basalt Guardian“); Wächter im Hellen und Dunkeln ([Bild](bilder/teil12b-basaltwaechter.png)); Netz mit Loch, Röhren, Hallen und Kuppel aus den Region-Dateien bestätigt. **Schritt 2 erledigt** (04.12.2026): Kern `spacers:core` (`de.spacers.mob.Core`, GeckoLib-Ikosaeder ≈ 5,5 Blöcke aus 20 gestuften Platten mit leuchtenden Fugen, Selenit-Stacheln an den Ecken, Kometen auf drei unsichtbaren Umlaufbahnen, lila Herz; beim Öffnen fahren Platten und Stacheln aus (Nutzerwunsch: größer, plastischer, lila Innerstes); 300 Leben, weiße Bossleiste nur für Spieler in der Kuppel), unsichtbarer Kern-Beschwörer in der Kuppelmitte (`CoreSummonerBlock`, geplanter Tick wie die Siegelwand), Trabanten `spacers:satellite` (Oktaeder, 20 Leben) kreisen in Radius 7 und schießen langsame Regolith-Splitter (Blindheit); Phase 1: Trabanten schützen den Kern, alle weg → offen 8 s, sinkt in Schwertreichweite, dann neue Trabanten (4, 4, 3, 2). Gegen Ausnutzen: Treffer nur von innerhalb der Kuppel, höchstens 20 je Treffer, kein Fall-/Wand-/Feuerschaden, atmet nicht, ohne Spieler Heilung 1/s. Am Server (RCON): 4 Trabanten bei Runde 1, `/damage` geschlossen „invulnerable“, offen 50 → 20 abgezogen, Runden 4/4/3/2, Angreifer außerhalb der Kuppel zählt nicht, innen schon (300 → 290), Heilung bis 300, Tod nimmt die Trabanten mit. Im Spiel (echter Server + Client, Überleben mit Anzug): Betreten der Kuppel ruft den Kern, Bossleiste „The Core“, Splitter treffen (Blindheit, Rückstoß), Schwert trifft Trabanten (20 → 12), offener Kern sinkt ab und nimmt Schwertschaden (300 → 284), neue Trabanten in Runde 2, Verlassen der Kuppel heilt (284 → 291), Leiste verschwindet beim Tod ([Bild](bilder/teil12b-kern.png): zu mit Trabanten, offen). **Schritt 3 erledigt** (05.12.2026): Phase 2 „Gezeiten“ (ab 60 % Leben): keine Trabanten mehr, der Kern kreist offen in Radius 6; alle 10 s 2 s Sog zur Mitte (schrumpfender Partikelring), wer näher als 4,5 Blöcke kommt, wird weggestoßen; Schwerkraft-Umkehr nach 11 s und 41 s: Glocke, die Selenit-Ringe glimmen 2 s, dann 3 s Schwebe. Phase 3 „Finsternis“ (ab 25 %): Selenit-Ringe erlöschen (Selenit mit Zustand `lit`), Dunkelheit für alle in der Kuppel, alle 15 s 3–4 Schattensplitter `spacers:shadow_shard` (6 Leben, 3 Schaden, höchstens 6 gleichzeitig), der Kern folgt dem nächsten Spieler (höchstens 9 Blöcke von der Mitte), Platten fast geschlossen, Treffer zählen doppelt. Sieg: Mondkern, Kern-Trophäe (GeckoLib-Block, dreht sich, leuchtet), 4–8 Selenit; Fortschritt „Finsternis“ (Herausforderung); Ringe leuchten wieder, der unzerstörbare Kammerbasalt wird zu abbaubarem Mare-Basalt, Trabanten und Splitter verschwinden. Am Server/Client (echter Server + Client, Überleben mit Anzug, Phasenwechsel per `data merge … {Health:…}`): Phase 2 Trabanten weg, Sog zieht Dev zur Mitte und stößt ihn nahe am Kern weg, Schwebe nach 11 s; Phase 3 Ringe `lit=false`, Dunkelheit, Splitter, Kern dicht bei Dev; zwei Treffer `damage … by Dev` (30 → 60 abgezogen) besiegen ihn, Beute, „Dev has completed the challenge [Eclipse]“, Boden Mare-Basalt, Ringe an ([Trophäe](bilder/teil12b-trophaee.png)). **Gefunden:** `Entity.push` erreicht Spieler nur mit `syncVelocity = true` (sonst bewegt nur der Client sie); `data merge entity` ruft `readAdditionalSaveData` (Phase wird deshalb beim Laden neu betreten). Der Mondkern ist bis zum Schwerkraftgenerator (Teil 14) nur Trophäe. Detailplan `docs/superpowers/plans/2026-12-04-teil12b-monddungeon.md` |
| 13 Weitere Himmelskörper | **13a Mars-Gelände erledigt (05.12.2026).** Steckbrief freigegeben (Dichte 0,02, Höhlenkreaturen C, Staubsturm mit Wind, Vulkan bis Bauhöhe, Olivin erst abbaubar); Gelände nach Recherche zum echten Mars als Höhenfeld in Java (`world/MarsTerrain`, JUnit) über zwei Dichtefunktionen `spacers:mars_height`/`mars_region` (Höhe und Biom). Am Server: Vulkangipfel y 283, Caldera y 270, Flanke bis y ≈ 100, Tiefland y 60, Hochland y 89, Schluchtboden y 12–19; Schwerkraft Schwein 0,0303 (0,38 g); Erze je Chunk: Hämatit ≈ 63, Olivin ≈ 32 (Vulkan), Bodeneis ≈ 170 (|z| > 10.000), Perchlorat 26–38 (an der Oberfläche). Am Client: Himmel, Schluchtwände mit Marston-Bändern, Caldera mit Felswand, Basaltdünen, Nordkappe ([Karte](bilder/teil13a-karte.png), [Vulkan](bilder/teil13a-vulkan-karte.png), [Schlucht](bilder/teil13a-schlucht.png), [von oben](bilder/teil13a-schlucht-oben.png), [Caldera](bilder/teil13a-caldera.png), [Dünen](bilder/teil13a-duenen.png), [Nordkappe](bilder/teil13a-nordkappe.png)). Nachtrag (Wunsch des Nutzers): Chaos-Gelände mit Abflusskanälen und Stromlinien-Inseln, Windrücken (Yardangs), Schuttfächer um Tafelberge in mittleren Breiten (Bruchstein über Polareis, ≈ 34.000/12.000 Blöcke in 200 × 200), Chasma Boreale; Biome `mars_yardangs`, `mars_debris_aprons` ([Windrücken](bilder/teil13a-windruecken.png), [Abflusskanal](bilder/teil13a-abflusskanal.png), [Chaos](bilder/teil13a-chaos-karte.png), [Schuttfächer](bilder/teil13a-schuttfaecher-karte.png), [Chasma Boreale](bilder/teil13a-chasma-boreale.png), [Karte](bilder/teil13a-boreale-karte.png)). Nicht geprüft: Anflug mit Schiff (gleicher Weg wie der Mond). **13b Mars-Wetter und -Himmel erledigt (05.12.2026):** Sturm = Vanilla-Regen in `spacers:mars` (`world/Mars.storm`), Wind als reine Rechnung aus der Spielzeit (`world/Wind`, JUnit). Am Server: Solar Erde 20,2 FE/t, Mars klar 10,0, Sturm 3,0 bei Faktor 0,4 gemessen (Regen dunkelt das Himmelslicht zusätzlich um ¼), danach Faktor auf 1/3 gesenkt → ≈ 2,5 = ¼ (nicht neu gemessen); Floß aus y 250 treibt im Sturm in 5 s 10,6 Blöcke nach −x, am Boden nicht; Wassereimer → Eis (`water_evaporates` gegen Schmelzwasser); Sauerstoffkerze füllt eine leere Flasche, ohne nicht volle Flasche nichts. Am Client: Nebel 32 Blöcke rostbraun, Körner (Schlieren perspektivisch ausgerichtet), Staubwolken mit eigener Partikel-Pipeline (weicher Rand), Staubteufel, Visier-Schleier, Windton; Phobos/Deimos mit Phasen, blauer Sonnenuntergang ([Sturm](bilder/teil13b-staubsturm.png), [Rückenwind](bilder/teil13b-staubsturm-rueckenwind.png), [Phobos](bilder/teil13b-phobos.png), [Sonnenuntergang](bilder/teil13b-sonnenuntergang.png)). Nicht geprüft: Windton hörbar (kein Audiogerät im Container, nur Laden und Spektrum offline). **13c Mars-Kreaturen erledigt (05.12.2026):** Lavaröhren unter den Grubenketten mit Seitenkammern und Olivin an den Wänden, Eishöhlen in der Nordkappe (`world/MarsCaves`, JUnit); Rostkriecher, Röhrenwurm, Staubweber (Staubnetz), Reifschweber, Luftmolch mit gemalten Texturen, Leuchtmasken, Partikeln und `LivelyRenderer` (Kopf folgt, Zuschnappen, Zucken). Magmakammer unter der ersten Caldera des großen Vulkans (`world/MagmaChamber`, JUnit: Hülle dicht, Säulen mit Mars-Sprung erreichbar, Rampe bis zur Caldera) mit Wendelrampe im Schlot; Magmakammer-Koloss (`mob/Colossus`, 300 Leben, rote Bossleiste) mit drei Phasen. Am Server/Client: Altar bei y 169 (Caldera y 269), Koloss erscheint beim Betreten, Glutbrocken, Stampfen mit Rückstoß, Lava steigt auf y 169 und 170 und sinkt in Phase 3 wieder, Fontänen und Magma von der Decke, Sieg gibt Magmakern, Trophäe, Olivin und den Erfolg „Ausbruch“, Kammergestein → Glatter Basalt, Olivin am Altar ruft ihn erneut ([Kammer](bilder/teil13c-magmakammer.png), [Koloss](bilder/teil13c-koloss.png), [Altar](bilder/teil13c-altar.png)). Nicht geprüft: ganzer Kampf im Überleben ohne Befehle (Phasen per `data merge` gesetzt), Verhalten der vier Feinde und des Luftmolchs mit Spieler (nur Überleben und Spawnen am Server geprüft). Offen: siehe `docs/TODO.md`, „Mars-Kreaturen“. |
| 14 Optionales | offen |
| 15 Feinschliff, Release | offen |
