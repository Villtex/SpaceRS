# Teil 8 – Weltraumgrenze und Systemraum: Detailplan

**Ziel:** Ein Schiff fliegt in der Overworld über y 1.000 in den Systemraum, kommt dort über der passenden Stelle der
Erdkugel heraus und fliegt durch die Erd-Atmosphäre zurück in die Overworld an das passende x/z. Passagiere und
Kisteninhalt bleiben erhalten.

**Grundlage:** `docs/ENTWURF.md` 6.1, 6.2, 6.4, 6.5, 6.7, 12 (Abbildung); Steckbriefe `docs/planeten/erde.md`,
`sonne.md` (freigegeben 04.12.2026).

## Aufbau

| Datei | Inhalt |
|---|---|
| `data/spacers/dimension_type/space.json`, `data/spacers/dimension/system.json` | Systemraum: Höhe wie Overworld (−64…320, damit jede Werft-Höhe passt), schwarzer Himmel, Flachgenerator ohne Schichten (`the_void`) |
| `ship/CelestialBody` | Datapack-Registry `spacers:celestial_body` (`data/<ns>/spacers/celestial_body/<id>.json`): `dimension?`, `parent?`, `distance`, `radius`, `atmosphere` (Radius der Atmosphärenkugel), `gravity`, `air_density`, `space_boundary?`, `circumference?`. Lage im Systemraum = Elternkörper + `distance` auf +x (Umlauf ab Teil 9). `of(level)`, `center(registry)` |
| `ship/SphereMap` | reine Mathematik (JUnit): x/z ↔ Richtung auf der Kugel, abstandstreue Zylinderabbildung, Norden = −z = +y |
| `ship/Space` | je Tick nach der Physik: Schiff über der Weltraumgrenze → Systemraum; Schiff in einer Atmosphärenkugel → Dimension des Körpers; Umzug: Ziel-Chunks laden, `Shipyard.transfer`, Passagiere teleportieren (Pilot wieder auf den Sitz), Übergangseffekt |
| `Shipyard.transfer` | Werftinhalt in einen freien Platz der Zieldimension (ganzer Kasten `min..max`, auch Luft, damit dort liegendes Gelände verschwindet) |
| `ShipPhysics` | Schwerkraft und Luftdichte je Dimension aus dem Körper (Systemraum: 0/0); über der Bauhöhe linear dünner bis zur Grenze |
| `ChunkMapMixin` | leere Chunks im Systemraum außerhalb der Werft nicht speichern |
| `TransitionPayload`, `ShipHud` | weißes Ausblenden (1 s) beim Wechsel |

## Schritte

1. Datapack (Dimension, Typ, Sonne, Erde) + `CelestialBody`-Registry; Serverstart zeigt Dimension und Körper.
2. `SphereMap` mit JUnit (Hin- und Rückweg, Umlauf von x, Abschneiden von z).
3. Physik je Dimension.
4. `Shipyard.transfer` + `Space` + Effekt; Mixin Speichern.
5. Prüfen am Server (RCON: Floß mit Kiste per `move` über die Grenze, Kisteninhalt, Plätze), im Client (Pilot fliegt
   hoch → All → zurück, Mitspieler auf dem Deck).
6. Status, Skill `space-dimensions`, TODO, Review, graphify, Commit, Push.

## Festlegungen (→ Entwurf 12)

- Lage im Systemraum behält die Ausrichtung (Welt-oben bleibt oben, Spieler stehen weiter auf dem Deck); Geschwindigkeit
  bleibt. Austritt 30 Blöcke außerhalb der Atmosphärenkugel, Rückkehr 30 Blöcke unter der Weltraumgrenze (kein Pendeln).
- Schiffs-ID wechselt mit dem Umzug (Platz der Zieldimension).
