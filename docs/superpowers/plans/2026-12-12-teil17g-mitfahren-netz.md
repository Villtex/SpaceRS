# Teil 17g – Mitfahren und Netz, Mehrspieler-sicher – Plan

**Goal:** Der Server prüft Spieler auf Schiffen wie überall (Kollision, „moved too quickly“), ohne dass Mitfahrer
ruckeln oder zurückbleiben; Werft-Chunks kommen nach dem Login zuerst; niemand steht in der Werft.

**Spec:** `docs/PLAN.md` Teil 17 → 17g; `docs/TODO.md` Teil 2, 4, 8, 9, 11b; Skill `ship-riding`.

**Kern:** Bewegungspakete gelten relativ zur Schiffslage, die der Client gerade hat. `ShipsPayload` trägt die
Spielzeit `tick`; der Client meldet nach jedem `ClientShips.tick` mit `RidePayload(tick)`, in welcher Lage seine
nächsten Pakete gemeint sind. Der Server merkt sich die gesendeten Lagen der letzten 5 s je Level und rechnet die
Position im Bewegungspaket aus dieser Lage in die aktuelle um (Werft-Koordinaten bleiben gleich). Damit sind Server-
und Client-Bild dieselbe Stelle auf dem Schiff.

## Tasks

1. **Lage-Stempel** (`ShipsPayload.tick`, neues `RidePayload`, `ShipSync` Verlauf `Map<Long, Map<Integer, Pose>>`,
   `ServerGamePacketListenerImplMixin` auf `handleMovePlayer`): Paket-Position (und Gierwinkel) aus der Lage des
   Stempels in die aktuelle Lage umrechnen, nur auf dem Server-Thread, nur für Punkte in `Ship.carries`. Unbekannter
   Stempel → Paket unverändert.
2. **Server führt Spieler mit** (`ShipSync.carry`): Spieler jeden Tick wie andere Entities mitnehmen, dazu Vanillas
   `firstGood*`/`lastGood*` gleich verschieben (Accessor) – sonst zählt die Schiffsbewegung als eigener Weg. Ausnahme
   „moved too quickly“ entfällt. Sprünge weiter per Teleport.
3. **Kollision auch am Server** (`EntityMixin`): `ServerPlayer` nicht mehr überspringen. Korrektur-Teleports des
   Servers kommen im Client in der neuesten empfangenen Lage an → Client rechnet absolute Spieler-Teleports in seine
   Lage `cur` um (Client-Mixin auf den Positions-Paket-Handler). Nebenbei: Server-`onGround` auf dem Deck → Sprünge
   zählen (17d-Fund).
4. **Fremde Entities ohne Tick-Versatz** (Client): erst messen; Positionen vom Server sind in der neuesten Lage, der
   Client führt sie im `Post`-Tick noch einmal mit → beim Empfang in `cur` umrechnen.
5. **Werft-Chunks zuerst** (Mixin auf den Chunk-Sender): Werft-Chunks vor allen anderen senden.
6. **Niemand in der Werft** (`ShipSync.tick`): Spieler in einem Werft-Chunk → an dieselbe Stelle des Schiffs in der
   Welt (gibt es das Schiff nicht: Welt-Spawn).
7. **Prüfen am Testclient** (Flachwelt-Szene aus `ship-riding`): Wand bei Drift 0/1/3, stehender Spieler bei Drift 3
   durch den Wechsel Erde → Systemraum → Erde, sitzender Pilot bei 20 Blöcken/Tick, Sprung-Statistik, Login auf dem
   Schiff (Wartezeit), `tp` in die Werft. Was nicht klappt → `docs/TODO.md`.

Abschluss: Doku (PLAN-Status, README, TODO, Skill `ship-riding`, Entwurf 12), Review, `graphify update .`, Commit, Push.
