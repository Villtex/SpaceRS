# Teil 14a – Navigationscomputer (Detailplan, 05.12.2026)

Auswahl des Nutzers für Teil 14 (05.12.2026): Navigationscomputer → Autopilot → Sprungantrieb; keine
CC:Tweaked-Anbindung. Sprungantrieb ohne Rezept, springt überallhin, Strom-/Itemkosten je Entfernung.

Ziel von 14a: Ein Block auf dem Schiff, an dem man einen Himmelskörper als Ziel wählt; der Pilot sieht im HUD Ziel,
Entfernung, Ankunftszeit und im Systemraum einen Kursmarker. Grundlage für Autopilot (14b) und Sprungantrieb (14c).

## Festlegungen

- Ziel liegt im Block (Block-Entity `NavComputerBlockEntity`, Feld `target`, gespeichert), nicht im `Ship`: Abbauen
  löscht das Ziel, Autopilot/Sprung lesen es später vom selben Block. Mehrere Computer: der erste mit Ziel gilt.
- Zielwahl über ein Vanilla-Menü ohne Slots (`NavMenu`): Knöpfe → `clickMenuButton(id)` (0 = kein Ziel, i+1 = Körper
  i), aktuelles Ziel über einen `ContainerData`-Slot. Keine eigenen Pakete; `stillValid` reicht dank `PlayerMixin` auch
  auf Schiffen.
- Reihenfolge der Ziele (`Nav.targets`): Sonne, dann Planeten nach Abstand, jeder gefolgt von seinen Monden nach Abstand.
- Entfernung im Systemraum: bis zur Atmosphärenkugel (ohne Atmosphäre: Oberfläche), nicht unter 0. Ankunftszeit =
  Entfernung / Annäherungsgeschwindigkeit, „–“ bei ≤ 0,1 m/s. In einer Planetendimension: Ziel = dieser Körper →
  „angekommen“; sonst Entfernung bis zur Weltraumgrenze („Aufstieg“), Zeit aus der Steiggeschwindigkeit.
- Kursmarker nur im Systemraum: Raute an der Bildschirmstelle des Zielmittelpunkts, außerhalb des Blickfelds ein Pfeil
  am Rand. Projektion aus Kameralage und FOV (javap prüfen).

## Schritte

1. **Rechnung `ship/Nav`:** `targets(Map<Identifier, CelestialBody>) → List<Identifier>`, `distance(Vector3d ship,
   Vector3d centre, CelestialBody) → double`, `eta(double distance, double closing) → double` (Sekunden, NaN = keine).
   JUnit `NavTest` (Reihenfolge Sonne/Erde/Mond/Mars/Phobos, Entfernung außen/innen, ETA mit 0 und negativer
   Annäherung).
2. **Block, Block-Entity, Menü:** `NavComputerBlock` (wie Konsole, `FACING`), `NavComputerBlockEntity`, `NavMenu`,
   Registrierung in `Content` (Block, Item, BE, MenuType), Rezept, Textur/Modell im Modern-Stil (`tools/textures.py`),
   Sprachen en/de inkl. Körpernamen `body.spacers.<id>`.
3. **Server → HUD:** `ShipPhysics.Body` sammelt Nav-Computer; `PilotPayload` bekommt `Optional<Identifier> target`.
4. **Client:** `NavScreen` (Liste der Ziele als Knöpfe, aktuelles grün, „Kein Ziel“), Zeilen Ziel/Entfernung/Ankunft im
   Piloten-HUD, Kursmarker.
5. **Prüfen:** JUnit; Server (Block setzen, Ziel per FakePlayer-Menüklick oder Client, Neustart behält Ziel); Client-
   Screenshots: Zielwahl, HUD mit Marker im Systemraum auf dem Weg zum Mond, HUD auf der Erde („Aufstieg“).
6. Doku (PLAN, README, ENTWURF 12, TODO), Skill-Prüfung, `/ponytail-review`, `graphify update .`, Push.
