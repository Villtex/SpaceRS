# Teil 13b – Mars-Wetter und -Himmel (Detailplan, 05.12.2026)

Steckbrief `docs/planeten/mars.md` (freigegeben). Nutzerwunsch dazu: „bei den Staubstürmen geile schöne Animationen“.

Grundlage (javap/Vineflower geprüft): Das Wetter ist in 26.3 serverweit (`MinecraftServer.getWeatherData`), jede
Dimension mit Himmelslicht und ohne Decke rechnet daraus ihr eigenes `rainLevel` und schickt es an ihre Spieler. Auf
dem Mars heißt Regen = Staubsturm (`level.getRainLevel`), die Biome haben `has_precipitation: false` (kein Regen
gezeichnet). Vanilla dunkelt bei Regen Himmel, Sonne und Licht schon ab (`WeatherAttributes.RAIN`).

## Schritte

1. **Gemeinsam `world/DustStorm`:** `storm(level)` (0..1, nur `spacers:mars`), `wind(time)` (Ostwind −x mit Böen aus
   Sinus-Überlagerung der Spielzeit, gleich auf Server und Client). JUnit für `wind`.
2. **Server:** Solarpanel ×(1 − ¾·Sturm) und Abstand zur Sonne (alte Abkürzung in `SolarPanelBlock.output`); Schiffe:
   Windkraft `wind · Sturm · Masse`, nur in der Luft (nicht am Boden liegend); Wasser wird auf dem Mars zu Eis
   (`BlockEvent.NeighborNotifyEvent`).
3. **Client, Sturm-Animationen (`client/DustStormFx`):**
   - Nebel: Sicht auf 32 Blöcke (`ViewportEvent.RenderFog`, auch `skyEnd`/`cloudEnd`), Nebelfarbe rostbraun
     (`ComputeFogColor`), weich über `rainLevel` ein- und ausgeblendet.
   - Partikel (eigene Typen, eigene Texturen): feine Körner, die mit dem Wind waagrecht vorbeischießen und flattern;
     große, weiche Staubwolken, die sich langsam drehen, wachsen und verwehen; Sandfahnen dicht über dem Boden;
     Staubwirbel (Spiralen, die aufsteigen und mitwandern).
   - Bildschirm: rostiger Schleier am Rand, mit Böen pulsierend.
   - Ton: eigenes Windheulen (mit ffmpeg erzeugt), Lautstärke folgt Sturm und Böen.
   - Bei klarem Wetter gelegentlich ein einzelner Staubteufel in der Ferne (echter Mars).
4. **Himmel:** Phobos und Deimos als beleuchtete Scheiben (`SystemRenderer`), bewegt nach Umlaufzeit gegen den
   Tageslauf, im Sturm ausgeblendet. Blauer Sonnenuntergang ist seit 13a in `timeline/mars_day.json` – prüfen.
5. **Sauerstoffkerze:** Item `oxygen_candle` (4 Perchlorat + Eisenbarren), Rechtsklick füllt eine Flasche im Inventar
   voll (zischt, Rauch); ohne nicht volle Flasche nichts. Textur, Rezept, Sprachen.
6. **Prüfen:** Server (RCON: Wetter, Solar-FE, Wasser → Eis, Kerze per FakePlayer oder Client), Client-Screenshots vom
   Sturm, von Phobos/Deimos und Sonnenuntergang. Doku, Skill, Review, Push.
