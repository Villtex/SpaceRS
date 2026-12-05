# Teil 14b – Autopilot (Entwurf, kurz)

## Absicht

Wunsch des Nutzers (05.12.2026): Im Systemraum lässt sich ein Autopilot optional einschalten. Er fliegt das Schiff zum
am Navigationscomputer gewählten Körper, bis in die Nähe, aber nicht in die Atmosphäre. Eintritt und Landung fliegt
der Spieler selbst. Zweck: lange Strecken im Systemraum abnehmen, ohne das Fliegen zu ersetzen.

## Ziele, Nicht-Ziele

- Ziel: Taste im Steuerstand schaltet ein; das Schiff dreht sich zum Ziel, beschleunigt, bremst und steht kurz vor der
  Atmosphäre still, mit dem Körper mitgeführt.
- Nicht-Ziel: Aufstieg vom Boden, Eintritt, Landung, Wegsuche um Körper herum, Ausweichen.
- Anti-Ziel: Schummeln an der Physik. Der Autopilot nutzt dieselben Triebwerke, denselben Treibstoff, denselben Kreisel
  und Reiseantrieb wie ein Pilot; ein schlechtes Schiff fliegt auch mit Autopilot schlecht.

## Ansätze

- **A – fliegt wie ein Pilot (gewählt vom Nutzer):** Jeden Tick statt der Tasten eine Soll-Geschwindigkeit und eine
  Soll-Ausrichtung; die vorhandene Schub- und Kreiselrechnung (`ShipPhysics.thrust`, `Thrust.axis`) setzt sie mit den
  echten Triebwerken um.
- B – Geschwindigkeit direkt setzen: einfacher, aber ohne Treibstoff und Physik; nähme dem Sprungantrieb (14c) den Sinn.
  Verworfen.

## Festgelegt

- Nur im Systemraum und nur mit Ziel am Navigationscomputer einschaltbar.
- Halt bei etwa 100 Blöcken außerhalb der Atmosphärenkugel (`NavMenu.reach`), weit genug vor dem Eintritt.
- Zielpunkt mit Vorhalt: wo der Körper auf seiner Bahn bei der Ankunft steht.
- Reiseantrieb wird zugeschaltet, solange er wirkt (`ShipPhysics.travelling`).
- Bremsen so früh, dass die Geschwindigkeit am Haltepunkt null ist (Bremsweg aus der Bremskraft der Triebwerke).
- Ende: Ziel erreicht, Flugtaste des Piloten, Treibstoff leer, Ziel gelöscht oder Navigationscomputer weg.
- HUD: Zeile „Autopilot“ mit Zustand; Ankunftszeit wie in 14a.

## Dem Umsetzer überlassen (eigene Festlegungen, im Entwurf 12 eintragen)

- Der Autopilot fliegt weiter, wenn der Pilot aufsteht (Umhergehen auf dem Schiff); Vorwärts dann aus der Blickrichtung
  des Steuerstands.
- Steuerung der Drehung (Nase zum Ziel über Nicken/Gieren, Rollen aufrecht halten) und der Geschwindigkeit
  (Soll-Geschwindigkeit entlang der Ziellinie, Querfahrt wegbremsen), Rechnung als reines Java mit JUnit.
- Prüfung: JUnit für Bremsweg/Sollgeschwindigkeit; am Testclient ein Flug Erde → Mond im Systemraum bis zum Halt.
