# Teil 7 – Sechs Freiheitsgrade: Detailplan

> **For agentic workers:** REQUIRED SUB-SKILL: superpowers:executing-plans (in dieser Session, Ponytail). Schritte mit `- [ ]`.

**Ziel:** Schiffe drehen sich frei um alle drei Achsen (Quaternion) in Physik, Darstellung, Klicks und Mitfahren; der
Pilot steuert Gieren, Nicken, Rollen; der Flugassistent dämpft alle Achsen. Fertig: Rollen und Nicken mit Passagieren
ohne Zittern; Bauen auf einem gekippten Schiff.

**Architektur:** `Pose` trägt statt des Gierwinkels eine Quaternion (`Quaterniond rot`, nie verändert). Alles, was
heute `yaw()` dreht, nimmt `rot`: Umrechnung Werft ⇄ Welt, Renderer (`mulPose`), Kollisionshüllen (|R|·Halbachsen),
Mitfahren (Lageänderung `to·from⁻¹`, Entities übernehmen nur den Gieranteil), Blickrichtung beim Setzen (Blickvektor in
die Werft gedreht). `Ship.spin` wird ein Vektor (Winkelgeschwindigkeit, Weltachsen, Grad/Tick, rechte Hand).
`RigidBody` rechnet Drehmoment → Winkelbeschleunigung mit dem in die Welt gedrehten Trägheitstensor. Der Kreisel
regelt je Schiffsachse (Nicken, Gieren, Rollen). Neue Tasten für Nicken/Rollen gehen per `SteerPayload` an den Sitz.

**Spec:** `docs/PLAN.md` Teil 7, `docs/ENTWURF.md` 5 (Vereinfachung 3), 7 (Steuerstand: rollen), 12.

## Festlegungen (in Entwurf 12 eintragen)

| Was | Festlegung |
|---|---|
| Lage | Quaternion; Euler (Gieren, Nicken, Rollen) nur für Anzeige und Befehl `rotate` |
| `spin` | Vektor Grad/Tick um Weltachsen, rechte Hand (Gieren im Uhrzeigersinn = −y); Befehl `spin <id> <x y z>` |
| Tasten | Pfeil hoch/runter = Nase runter/hoch, Pfeil links/rechts = rollen; frei belegbar |
| Kreisel | je Schiffsachse Ziel ±2°/Tick bei Taste, sonst mit Assistent 0; Drehmoment ≤ 200 kN·m je Achse |
| Assistent | hält auf jeder Schiffsachse die Bewegung an und trägt den Anteil des Gewichts entlang dieser Achse |
| Entities auf gekipptem Deck | Weltschwerkraft; steht ein Entity auf dem Deck, behält es seine waagerechte Bewegung und nur die Höhe folgt dem Deck (kein Rutschen, keine Waagerecht-Kollision); bis 60° Neigung, steiler rutscht es |
| Zerlegen | nur Gieren (auf Vierteldrehung gerundet), Nicken/Rollen fallen weg |
| Optische Neigung (Teil 6) | entfällt, echte Neigung ersetzt sie |
| Alte Spielstände | Lage ohne Quaternion → Gierwinkel 0 |

## Aufgaben

- [x] **1 Pose/RigidBody (JUnit):** `Pose(x,y,z,Quaterniond rot)` + `Pose(x,y,z,float yaw)`; `toWorld`, `toLocal`,
  `turnedAround(pivot, Vector3dc degPerTickWorld)`, `yaw()/pitch()/roll()`, `moved(dx,dy,dz)`, `quarterTurns()`,
  `static float yawChange(Quaterniondc turn, float yRot)`, `float[] lookToLocal(yRot,xRot)`. Tests: Drehung um x
  hebt +z an, Drehpunkt bleibt, yawChange bei reinem Gieren = Gierwinkel. `RigidBody.angularAcceleration(rot)`,
  `applyTorque(Vector3dc)`; Tests ersetzen `yawAcceleration`.
- [x] **2 Ship/Physik:** Codec (qx…qw, `turn`), `reach` mit y, `rideArea` als Würfel, `carry` mit Quaternion,
  `isJump` über Winkel; `ShipPhysics.step/thrust/worldBoxes` 3D, Kreisel je Achse, Drehung gegen Gelände: erst voll,
  sonst nur Gieranteil; `ShipyardData` (gehalten), Befehle `rotate <yaw> [pitch roll]`, `spin <vec>`, `list`.
- [x] **3 Mitfahren/Klicks:** `EntityMixin` (Quaternion, Deck-Landung), `ShipSync` (Teleport, Logout/Login),
  `Seat`, `ServerPlayerGameModeMixin`/`MultiPlayerGameModeMixin` (Blick in die Werft), `ClientShips` (Slerp, keine
  optische Neigung, `poseAt`), `ShipRenderer` (`mulPose`).
- [x] **4 Tasten:** `SteerPayload(byte keys)`, vier KeyMappings in `ShipHud`, Client schickt je Tick im Sitz,
  `Seat.keys` → `Control`.
- [x] **5 Prüfen:** Build; Server (RCON): Floß gekippt fallen lassen, landet auf der tiefsten Ecke und bleibt liegen;
  gehaltenes Schiff mit `spin` um x und Entity darauf. Client: Spieler auf rollendem/nickendem Schiff (Kamera relativ
  zum Schiff je Bild messen wie Teil 4), Pilot nickt/rollt mit Pfeiltasten, Bauen auf gekipptem Schiff (Bild).
- [x] **6 Abschluss:** Entwurf 12, TODO, PLAN/README-Status, Skills `ship-physics`/`ship-render-263`/`ship-riding`,
  `/ponytail-review`, `graphify update .`, commit, push.

## Review Focus

- Schiff rollt 90° → Spieler fallen an die Wand statt zu kleben (Weltschwerkraft).
- Ruhendes Schiff: Lage bleibt exakt gleich (kein Sync-Paket), auch gekippt.
- Gieren am Boden geht weiter (Kopplung über Deviationsmomente darf nicht in den Boden kippen).
- Sitz/Pilot: Gierwinkel bleibt beim Rollen stetig (kein 360°-Sprung).
- Alte `ShipyardData` lädt ohne Fehler (neue Felder optional).
