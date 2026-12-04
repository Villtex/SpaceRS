# Offene Punkte

Nach Thema; erledigte Punkte löschen.

## Gerüst

- GeckoLib (Pflicht) wird erst in dem Teil eingebunden, der es zuerst braucht (`docs/PLAN.md`, Abhängigkeiten).

## Werft und Schiffe (Teil 1)

- Zusammensetzen/Zerlegen ohne Nachbar- und Form-Updates (`Shipyard.FLAGS`): Wasser fließt nicht von selbst in die
  Lücke, Zäune/Mauern am Rand verbinden sich nicht neu, geplante Ticks (Repeater, Beobachter) gehen verloren.
- Schiffs-ID = Platznummer je Dimension; frei gewordene Nummern werden wiederverwendet. Beim Dimensionswechsel
  (Teil 8) neu überlegen.
- Flood-Fill nimmt alles Zusammenhängende außer Luft, Flüssigkeiten und Unzerstörbarem: ein Floß auf dem Boden
  zieht Gelände mit (bricht bei 20.000 Blöcken ab). Später Bauregel (z. B. Rumpf-Block, Werkzeug) überlegen.

## Darstellung und Übertragung (Teil 2)

- Sodium-Prüfung steht aus (Entwurf 10, #8): `sodium-neoforge-0.9.4-beta.2+mc26.3.jar` von Modrinth in
  `run/client/mods`, Floß-Szene aus Skill `ship-render-263`.
- Kein Sichtbarkeits-Culling der Schiffe (Frustum, Entfernung): jedes Schiff mit geladenen Werft-Chunks wird gezeichnet.
- Flüssigkeiten auf dem Schiff werden nicht gezeichnet (nur Blockmodelle); Licht kommt nur aus der Werft (kein Licht
  der Umgebung aufs Schiff, Entwurf 12).
- Mesh wird bei jeder Änderung für das ganze Schiff neu gebaut (Floß 3–6 ms); bei großen Schiffen je Abschnitt bauen.
- Lage-Payload nutzt den NBT-Codec von `Ship` und geht jeden Tick an alle Spieler der Dimension, solange sich ein
  Schiff bewegt; bei vielen Schiffen auf Nähe beschränken und kompakter kodieren.
- Die Werft liegt in der Overworld innerhalb der Vanilla-Weltgrenze (27 Mio.): Ein Spieler, der dorthin teleportiert,
  sieht die Werft-Chunks nicht normal (sie landen in der Schiffs-Ablage). Weltgrenze bzw. Sperre überlegen.
- Werft-Chunks kommen nach dem Login als letzte (der Chunk-Sender sortiert nach Nähe zum Spieler); ein Spieler auf
  dem Schiff wartet so lange in der Luft (Teil 4, `EntityMixin`).
- Werft-Blöcke außerhalb von `min..max` eines Schiffs werden nicht gezeichnet, verdecken aber die Außenflächen des
  Schiffs und sind anklickbar (im Test durch ein zu weites `fill` passiert). Bei normaler Nutzung kommt dort nichts hin;
  mit Bauen über den Rand hinaus (Schiff wächst) in Teil 4/5 `min/max` mitwachsen lassen.
- Zu prüfen: Nach `disassemble` + `assemble` im selben Tick ohne Spieler (Chunks nur per `forceload`, gleich wieder
  entladen) blieb am alten Ort ein Licht-„Schatten“ auf dem Boden. Vermutlich gespeichert, bevor das Licht fertig war;
  mit Spieler in der Nähe nachstellen.

## Klicks und Bauen (Teil 3)

- Kein Abbau-Riss (Zerstörungsfortschritt) auf Schiffsblöcken: Vanilla zeichnet ihn in der Werft. Im Schiffs-Renderer
  mit `crumbling`-Rendertyp nachziehen.
- Partikel aus der Werft werden nur verschoben, ihre Geschwindigkeit nicht mitgedreht (bei gerichteten Partikeln wie
  Triebwerksflammen nachziehen).
- Sounds im Spiel nicht gehört (Container ohne Audio), nur der Code-Pfad.
- Blickrichtung beim Setzen: Client nimmt die Lage des letzten Ticks, Server die aktuelle; bei schneller Drehung nahe
  45° kann die Vorhersage kurz anders ausgerichtet sein, der Server korrigiert.

## Mitfahren und Kollision (Teil 4)

- Der Server prüft Spieler nicht gegen Schiffsblöcke (`EntityMixin` überspringt `ServerPlayer`): ein veränderter
  Client könnte durch Schiffswände laufen. Grund: die Schiffslage des Servers ist der des Clients um die Latenz voraus,
  die Vanilla-Prüfung gäbe an Wänden „moved wrongly“. Lösung später: Bewegungspakete mit Position relativ zum Schiff.
- Mitfahren gilt für alles im Kasten des Schiffs plus 3 Blöcke darüber (`Ship.carries`), nicht für den Rumpf: wer in
  einem U-förmigen Schiff auf dem Boden steht, fährt mit.
- Blockeigenschaften unter den Füßen kommen aus der Welt, nicht vom Schiff: Reibung (Eis), Tempo (Seelensand),
  Schrittgeräusche, Schleim-Abprall, Fallschaden-Dämpfung (Heuballen), Schleichen an der Kante (`maybeBackOffFromEdge`),
  Ersticken in Schiffsblöcken. Bei Bedarf einzeln über `Entity.getOnPos…`/`getBlockPosBelowThatAffectsMyMovement`.
- Geschosse (Pfeile, Schneebälle, Dreizack) fliegen durch Schiffe (eigener `clip`, nicht `collide`).
- Mobs an Bord: Kollision und Mitfahren gehen, Wegfindung kennt das Schiff nicht (Entwurf 12: später).
- Fremde Entities auf dem Schiff erscheinen im Client um die Verzögerung der Lage (≈ 1 Tick) versetzt, ruhig, ohne
  Zittern; bei schnellen Schiffen (Teil 6) messen.
- Server-Lage und Fallhöhe des Spielers auf dem Schiff kommen vom Client (`OnGround` liest der Server als 0b, der
  Fallschaden stimmt trotzdem). Statistik „Sprünge“ und Erschöpfung beim Springen auf dem Schiff prüfen.
- Einmal ist ein Item (Diamant, per `summon` auf das Floß direkt nach `ship move` zurück) durchgefallen; dreimal
  nachgestellt ohne Fehler. Beobachten.
- Sprung-Erkennung (`Ship.isJump`: > 2 Blöcke oder > 10° je Tick) teleportiert Spieler; schnellere Schiffe (Teil 6)
  brauchen eine andere Grenze.

## Physik (Teil 5)

- Ein ruhendes Schiff prüft jeden Tick alle Außenblöcke gegen den Boden (≈ 0,2 ms je 1.000 Blöcke; 10 Schiffe à
  5.000 ≈ 10 ms). Bei Bedarf schlafen lassen: liegt still → nur alle N Ticks oder bei Blockänderung daneben prüfen.
- Schiffe kollidieren nicht mit Entities (ein landendes Schiff schließt Mobs/Spieler unter sich ein) und nicht mit
  anderen Schiffen (fliegen durcheinander).
- Masse je Block = volle Blockmasse (Halbstufe, Fackel wiegen wie ein Block); Dichte über `SoundType` grob.
- Kein Drehmoment aus Bodenkontakt: ein Schiff, das halb über einer Kante liegt, kippt nicht, es liegt auf dem
  höchsten Punkt; ein gekippt aufgesetztes Schiff bleibt gekippt liegen (Kontaktpunkte + Impuls, wenn es stört).
- Blöcke außerhalb `min..max` (siehe Teil 2) zählen weder für Masse noch für Kollision: unter das Schiff gebaute Blöcke
  hängen durch den Boden. Mit „min/max mitwachsen lassen“ zusammen lösen.
- Ein Schiff, das in den Abgrund fällt, fällt endlos (Lage wird beliebig klein). Unter der Welt anhalten oder entfernen.
- Schiffe über ungeladenen Chunks stehen still; ein Schiff hält die Welt-Chunks unter sich nicht selbst geladen
  (wichtig für Flüge ohne Spieler in der Nähe, Teil 9).

## Steuerung (Teil 6)

- Masse des Treibstoffs zählt nicht (ein voller Tank wiegt wie ein leerer); Werte (Schub, Verbrauch, Kreisel) sind
  Platzhalter, Balance in Teil 12. Verbrauch in ganzen mB je Tick (aufgerundet).
- Ohne Triebwerke nach unten heißt „runter“ freier Fall (mit Luftwiderstand); bei Hitzeschild/Schaden (Teil 11)
  Sinkflug begrenzen. Seitlich ohne Seitentriebwerke bremst nur der Luftwiderstand.
- Die Bodenprobe des Assistenten läuft auch beim Schweben jeden Tick (ein Kollisions-Durchlauf zusätzlich); bei
  großen Schiffen nur nach einer Landung prüfen.
- Sitzposition und Haltung des Piloten sind Vanilla (Platzhalter); Pilot sitzt über der Sitzfläche.
- Ein Sitz wird mit dem Spieler beim Ausloggen gespeichert (Vanilla), aber ohne Steuerstand: nach dem Einloggen steht
  der Pilot im Steuerstand und muss sich neu setzen.
- Zwei Steuerstände auf einem Schiff mit zwei Piloten: beide schreiben die Steuerung, der zuletzt getickte gewinnt.
- Blöcke außerhalb `min..max` (z. B. ein ans Heck gebautes Triebwerk) zählen nicht (siehe Physik): ein Schiff
  vergrößern geht erst mit „min/max mitwachsen lassen“.

## Sechs Freiheitsgrade (Teil 7)

- Kein Kreiselterm (ω × Iω) in der Drehung: lange Schiffe, die schnell um eine schräge Achse drehen, taumeln nicht
  echt. Achsen sind über die Deviationsmomente gekoppelt (Gieren nickt ein Schiff mit schiefem Schwerpunkt etwas).
- Kreisel je Achse über das Diagonal-Trägheitsmoment der Achse (Deviationsmomente nicht ausgeglichen); der Assistent
  richtet nur zur Weltwaagerechten auf – im Systemraum (Teil 8) ohne „unten“ abschalten oder Lage halten.
- Pilot: drei Bilder Versatz (bis 22 cm) beim harten Aufsetzen mit Neigung, danach wieder exakt; sonst ±0,3 mm.
  Ursache nicht gesucht (vermutlich Server-Position des Sitzes gegen Client-Mitnahme beim abrupten Stopp).
- Entities auf gekipptem Deck: Hitbox steht in der Werft auf den Füßen (aufrecht zum Deck), in der Welt aufrecht
  zur Welt – an Wänden eines stark gekippten Schiffs ragt die Hitbox etwas hinein bzw. bleibt etwas weg.
- Steiler als 60° rutschen Entities ab; Vanilla meldet dabei waagerechte Kollision (Sprinten bricht ab).
- `rideArea` ist ein Würfel um das Schiff (Radius √3·(Reichweite + 1) + 3): bei großen Schiffen viele Entities
  geprüft. Bei Bedarf genauer (gedrehte Hülle).
- Spielerposition beim Ausloggen: nur der Gieranteil des Blicks wird relativ zum Schiff gemerkt.
- Zerlegen eines gekippten Schiffs stellt es aufrecht (Blöcke drehen nur um y; Treppen kopfüber o. ä. bräuchten
  eigene Zustandsdrehung).
- Der Client des Piloten sendet `SteerPayload` jeden Tick (1 Byte); bei Bedarf nur bei Änderung senden.

