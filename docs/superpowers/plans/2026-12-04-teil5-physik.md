# Teil 5 – Physik: Detailplan

> Ausführung: direkt in der Session (executing-plans), wie Teil 1–4.

**Ziel:** Ein losgelassenes Schiff fällt, landet und bleibt liegen, ohne durch den Boden zu rutschen.

**Architektur:** Reine Mathematik in `RigidBody` (JOML, JUnit): Masse, Schwerpunkt, Trägheitstensor aus Blöcken,
Kräfte an Positionen → Beschleunigung und Gier-Beschleunigung. `ShipPhysics` (Minecraft) baut den Körper aus den
Werft-Blöcken (Dichte je `SoundType`) samt Kollisionskästen der Außenblöcke und rechnet je Tick Geschwindigkeit,
Drehung um den Schwerpunkt und Kollision gegen Gelände (Vanilla `Shapes.collide` je Achse, Kästen gedreht als AABB).
`Ship.drift`/`spin` sind die Geschwindigkeiten; `held` = Schiff wird nur per Befehl bewegt (altes Verhalten).

**Spec:** `docs/PLAN.md` Teil 5, `docs/ENTWURF.md` 5 (Vereinfachungen 2 und 3, Flugmodell).

## Global Constraints

- Einheiten: 1 Block = 1 m, 1 Tick = 0,05 s, Masse kg; `drift` Blöcke/Tick, `spin` °/Tick (positiv = im Uhrzeigersinn).
- Schwerkraft 9,81 m/s² (Overworld); nur Gieren, Neigung erst mit Schub (Teil 6).
- Keine MC-Importe in `RigidBody` (JUnit sieht nur JOML).

## Review Focus

- Schiff über ungeladenen Chunks: darf nicht durchfallen → steht still, bis geladen.
- Schiff ohne Blöcke (alles abgebaut): Masse 0 → keine Physik, kein Absturz.
- Ruhendes Schiff: Lage bleibt exakt gleich → keine Sync-Pakete, kein Zittern.
- Block am Schiff gesetzt/abgebaut: Körper wird neu gebaut (Mixin auf `updatePOIOnBlockStateChange`).
- Mitfahrer beim Fallen: Endgeschwindigkeit (Luftwiderstand) unter der Sprunggrenze von `Ship.isJump` (2 Blöcke/Tick).

---

### Task 1: RigidBody

**Files:** Create `src/main/java/de/spacers/ship/RigidBody.java`, Test `src/test/java/de/spacers/ship/RigidBodyTest.java`

**Interfaces (Produces):** `void addBlock(double x, double y, double z, double mass)`; `double mass()`;
`Vector3dc centreOfMass()`; `Matrix3dc inertia()` (um den Schwerpunkt, Würfel je Block); `void applyForce(Vector3dc f,
Vector3dc at)` (at = Abstand zum Schwerpunkt, Weltachsen); `Vector3d acceleration()` (m/s²);
`double yawAcceleration()` (rad/s², im Uhrzeigersinn positiv); `void clearForces()`.

- [ ] Tests: zwei Blöcke 1 kg bei x=0 und x=2 → Schwerpunkt (1,0,0), I_yy = 2·1 + 2/6; Kraft (1,0,0) bei (0,0,1) →
  yawAcceleration < 0 (gegen den Uhrzeigersinn); Schwerkraft m·g im Schwerpunkt → acceleration (0,-9,81,0),
  yawAcceleration 0.
- [ ] Implementieren, `./gradlew test` grün, commit.

### Task 2: ShipPhysics + Ship.held + Befehle

**Files:** Create `src/main/java/de/spacers/ship/ShipPhysics.java`; Modify `Ship.java` (Feld `held`, Codec optional
false), `ShipyardData.java` (`bodies`-Cache, `tickMotion(ServerLevel)`), `Shipyard.java` (assemble), `ShipCommands.java`
(`hold <id>`, `release <id>`), `mixin/ServerLevelMixin.java` (Körper verwerfen bei Blockänderung in der Werft).

- [ ] `ShipPhysics.step(ServerLevel, Ship, Body) -> Ship`: Schwerkraft über `RigidBody`, Luftwiderstand ×0,98/Tick,
  Drehung um den Schwerpunkt (abgebrochen bei Überschneidung), Verschiebung Y, X, Z mit `Shapes.collide`,
  Bodenreibung ×0,5, Werte < 1e-4 → 0, ungeladene Chunks → keine Bewegung.
- [ ] Build grün, commit (work in progress).

### Task 3: Prüfen am Server (RCON) und Doku

- [ ] Floß bauen, `assemble`, `hold`, `move` 30 hoch, `release`: Lage per `list` über die Zeit, landet auf Bodenhöhe,
  bleibt exakt liegen (Lage 100 Ticks unverändert); auf Stufe/Halbstufe; drehend loslassen; Tick-Zeit messen.
- [ ] Im Client: Spieler auf fallendem Floß (Screenshot).
- [ ] Status in `docs/PLAN.md`, `README.md`, Entwurf 12, `docs/TODO.md`, Skill, `/ponytail-review`, graphify, push.
