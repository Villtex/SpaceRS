# Teil 11a – Sauerstoff, Raumanzug, Luft in Räumen

Teil 11 ist geteilt: **11a** (dieser Plan) Sauerstoff, Raumanzug, Luft in geschlossenen Räumen – erfüllt das
M5-Kriterium „auf dem Mond ohne Anzug tödlich, mit Anzug oder Station machbar“. **11b** Temperatur und Hitzeschild
beim Wiedereintritt (harte Regel 3).

## Festlegungen

- Atembar ist ein Ort, wenn sein Körper `breathable` ist (neues Datapack-Feld, Erde `true`) und die Luft dort noch
  mindestens halb so dicht ist wie am Boden (Overworld bis y ≈ 660), oder wenn er in einem abgeschlossenen Raum mit
  Sauerstofferzeuger liegt. Dimensionen ohne Körper (Nether, End, andere Mods) bleiben atembar, der Systemraum nicht.
- Ersticken über Vanillas Luftvorrat (NeoForge `LivingBreatheEvent`): im Vakuum 3 Luft je Tick weniger (Blasen leer
  nach 5 s, danach Vanilla-Ertrinkungsschaden). Gilt für alle Lebewesen außer denen, die unter Wasser atmen können,
  und Spielern im Kreativ-/Zuschauermodus.
- Raumanzug: Helm, Anzug, Hose, Stiefel (GeckoLib-Rüstung, ein Modell). Nur alle vier zusammen schützen. Der Anzug
  (Brustteil) trägt den Sauerstoff als Daten-Komponente `spacers:oxygen` in Sekunden, 600 s voll; im Vakuum −1 je
  Sekunde, in atembarer Luft +10 je Sekunde. Balken am Item und Anzeige im HUD.
- Sauerstofferzeuger (Block mit Block-Entity): füllt jede Sekunde den Raum an seinen Seiten (Flood-Fill durch alles,
  was kein voller Kollisionsblock ist), höchstens 2.000 Blöcke; mehr oder ungeladene Chunks = undicht. LED grün/rot
  (Blockzustand `sealed`). Ohne Eingang (Energie/Wasser kommt mit Teil 12). Auf Schiffen: Raum in der Werft, die
  Augenposition wird in die Werft umgerechnet.

## Schritte

1. GeckoLib einbinden (gradle, mods.toml).
2. `CelestialBody.breathable` + `Air.breathable(level, pos)`; `LivingBreatheEvent`.
3. Anzug-Items, Komponente, GeckoLib-Renderer, Modell/Textur, HUD.
4. Sauerstofferzeuger (Block, BE, Flood-Fill, Texturen, Rezept folgt in Teil 12).
5. Prüfen am Server (RCON: Schwein/Spieler im Mond, Raum dicht/undicht, Schiff) und im Client (Anzug sichtbar, HUD).
