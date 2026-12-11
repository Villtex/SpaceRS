# Offene Punkte

Nach Thema; erledigte Punkte löschen.

## Gerüst

- GeckoLib (Pflicht) wird erst in dem Teil eingebunden, der es zuerst braucht (`docs/PLAN.md`, Abhängigkeiten).

## Werft und Schiffe (Teil 1)

- Zusammensetzen/Zerlegen ohne Nachbar- und Form-Updates (`Shipyard.FLAGS`): Wasser fließt nicht von selbst in die
  Lücke, Zäune/Mauern am Rand verbinden sich nicht neu, geplante Ticks (Repeater, Beobachter) gehen verloren.
- Schiffs-ID = Platznummer je Dimension; frei gewordene Nummern werden wiederverwendet, beim Dimensionswechsel
  bekommt das Schiff die Nummer seines neuen Platzes.
- Die Werft der Overworld hat normales Gelände: `assemble` legt das Schiff in einen Platz, in dem auf seiner Höhe
  Gelände liegen kann (gehört dann zum Kasten des Schiffs). Beim Dimensionswechsel wird der ganze Kasten kopiert
  (Gelände verschwindet), beim Zusammensetzen noch nicht. Werft-Chunks leer erzeugen oder Kasten vorher leeren.
- Flood-Fill nimmt alles Zusammenhängende außer Luft, Flüssigkeiten und Unzerstörbarem: ein Floß auf dem Boden
  zieht Gelände mit (bricht bei 20.000 Blöcken ab). Später Bauregel (z. B. Rumpf-Block, Werkzeug) überlegen.

## Darstellung und Übertragung (Teil 2)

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
  richtet nur zur Weltwaagerechten auf, auch im Systemraum (dort bleiben Spieler so aufrecht auf dem Deck).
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


## Weltraumgrenze und Systemraum (Teil 8)

- Im All ohne Schwerkraft bremst nur Schub gegen die Flugrichtung: ein Schiff nur mit Hubtriebwerken steigt nach dem
  Loslassen weiter (der Assistent kann nicht bremsen). Im Test die Geschwindigkeit per `/spacers ship drift` gesetzt.
- Höchstgeschwindigkeit bleibt 1,5 Blöcke/Tick, auch im All; Reiseantrieb in Teil 9.
- Ein zweiter Spieler als Passagier ist nicht im Spiel geprüft (nur Pilot + Rüstungsständer/Schwein). Code-Pfad ist
  derselbe wie für den Piloten ohne Sitz.
- Fremde Entities auf schnellen Schiffen (≈ 30 m/s) erscheinen im Client sichtbar neben dem Deck (≈ 1 Tick Verzug,
  siehe Teil 4); am Server stehen sie richtig.
- `/spacers ship move` (Sprung) über die Grenze: Mobs auf dem Deck fallen einen Tick und stecken danach im Deck
  (fallen durch). Gilt für jeden Sprung, nicht nur hier; im Flug tritt es nicht auf.
- Schiffe ohne Spieler im Systemraum halten ihre Chunks nicht geladen (siehe Physik); nach dem Wechsel hält ein
  Portal-Ticket die Ankunft ≈ 15 s.
- Leere Chunks des Systemraums außerhalb der Werft werden nie gespeichert: ein von Hand geleerter Chunk behält seine
  zuletzt gespeicherten Blöcke (wichtig ab Asteroiden, Teil 12).
- Elternkörper im Kreis (A → B → A): `CelestialBody.centre` bricht nach 8 Stufen ab (Teil 9), meldet es aber nicht.
- Der Übergangseffekt ist ein weißes Ausblenden im HUD (beim Wiedereintritt orange mit Glühen, Teil 11b); keine Wolken.
- Lage und Geschwindigkeit bleiben beim Wechsel unverändert (Welt-oben bleibt oben): wer am Äquator aufsteigt, fliegt
  im Systemraum tangential zur Kugel weiter.

## Sonnensystem und Reisen (Teil 9)

- Körper sind einfarbige Kugeln mit Sonnenlicht (Platzhalter); echte Texturen (aus Biomkarte oder von Hand) später.
  Keine Eigendrehung, keine Atmosphären-Leuchtkante, kein Sonnen-Glühen; Ringe ohne Schatten.
- Körper werden ohne Tiefe gezeichnet: ein Schiff weit hinter einem nahen Planeten (weiter weg als dessen verkleinerte
  Oberfläche, ≈ 100–600 Blöcke) wird von ihm verdeckt, obwohl es davor sein müsste. Erst wichtig bei vielen Schiffen.
- Aus der Overworld sieht man die anderen Körper nicht (nur Sterne über der Bauhöhe); Sonne/Mond von Vanilla bleiben.
- Mitnahme durch einen Körper: verlässt ein Schiff dessen Bereich (2 × Atmosphäre), fällt die Bahngeschwindigkeit
  (≤ 0,6 Blöcke/Tick) ohne Ausgleich weg; ein festgehaltenes Schiff (`hold`) wird nicht mitgenommen.
- Reiseantrieb verzehnfacht Schub der vorhandenen Triebwerke und des Kreisels bei gleichem Verbrauch (kein eigener Block);
  am Rand eines Mitnahme-Bereichs wird die Geschwindigkeit sofort auf 1,5 Blöcke/Tick gekappt. Eigener Block,
  Anzeige der Flugziele und Autopilot gehören zu Navigation (Entwurf 7).
- Spieler auf einem fahrenden Schiff (> 1 Block/Tick) sind von Vanillas „moved too quickly“ ausgenommen (sonst setzt
  der Server einen ruckelnden Client neben das Schiff zurück); der Server sieht stehende Mitfahrer bis zu ≈ 3 Ticks
  hinter dem Schiff. Beim Dimensionswechsel mit > 1 Block/Tick kann ein stehender Spieler (nicht der Pilot) dadurch
  außerhalb des Kastens liegen und zurückbleiben – nicht geprüft.
  Die Ausnahme gilt im ganzen Bereich (Schiffskasten + 5 Ticks Weg): ein veränderter Client kann dort beliebig weit
  springen. Besser: Prüfung behalten und nur die Schiffsbewegung zur erlaubten Strecke addieren.
- Über 10 Blöcke/Tick nicht geprüft: Bei per Befehl gesetzter Drift von 20 und 50 Blöcken/Tick (festgehaltenes Schiff)
  blieb der sitzende Pilot zurück. Der Reiseantrieb kappt bei 10; wer schneller will (Navigation, Entwurf 7), muss das
  Mitnehmen des Piloten bei hoher Geschwindigkeit zuerst lösen.

## Mond (Teil 10)

- Mare sind an der Oberfläche nicht dunkler: wie im Steckbrief liegt überall Regolith oben, der Mare-Basalt erst
  darunter. Wenn die Maria von oben dunkel wirken sollen: dunkler Mare-Regolith oder Basalt an der Oberfläche – Nutzer
  fragen (ändert den freigegebenen Steckbrief).
- Krater sind reine Höhenform (keine Auswurfstrahlen, keine Blöcke anderer Art); ein großer Krater kann im Mare liegen.
- Polgebiet (|z| > 7.500) hat keine eigene Form; Mondeis in Polkratern mit den Rohstoffen (Teil 12).
- Wasser verdampft über das Vanilla-Attribut `water_evaporates`; nicht im Spiel geprüft.
- Die Erde am Mondhimmel steht immer an derselben Stelle (nicht nach Länge/Breite), einfarbig ohne Textur; ihre Phase
  folgt Vanillas Sonnenstand, nicht der echten Lage von Sonne, Erde und Mond im Systemraum.
- Musik und Umgebungsgeräusche wie in der Overworld (Teil 15).
- Lebewesen im Systemraum haben Vanilla-Schwerkraft (Überleben/Schwerelosigkeit: Teil 11).
- Ein festgehaltenes Schiff mit `drift` (Testbefehl) wartet nicht auf geladene Chunks: Mitfahrer können zurückbleiben.
- Testschiffe nur mit Hubtriebwerken können im All nicht vor- oder zurückfliegen (siehe Teil 8); im Test per `drift`
  in die Anflugkugel geschoben. Ein außermittiges Heck-Triebwerk bringt ein kleines Schiff ins Rollen.
- Weltgrenze: wer sie mit `/worldborder` im Mond ändert, behält seine Grenze; der Mod setzt sie nur, solange sie Vanillas
  Standard ist. Die Werft-Ausnahme gilt für den ganzen Werftstreifen jeder Dimension.
- Freie Schiffe bewegen sich nur in Chunks, deren Entities ticken (Simulationsweite): ein Schiff, das ein Spieler nur
  von weit weg sieht, steht dort still in der Luft (wie Vanilla-Mobs). Vorher fuhren Schiffe in solche Chunks und ließen
  Sitz und Mitfahrer zurück.

## Sauerstoff und Anzug (Teil 11a)

- Dicht = volle Kollisionsblöcke, Treppen (`#minecraft:stairs`) und Glasscheiben (`#c:glass_panes`), je ganze
  Blockposition. Türen, Falltüren, Halbstufen und Gitter lassen Luft durch; Luftschleusen erst mit dicht schließenden Türen.
- Der Raum wird jede Sekunde neu gesucht (≤ 2.000 Blöcke je Erzeuger); viele Erzeuger in großen Basen kosten mehr –
  dann nur bei Blockänderungen neu suchen. Zwei Erzeuger im selben Raum rechnen doppelt.
- Ein Raum, der nach einem Leck noch Luft „hat“, verliert sie sofort (kein langsames Entweichen, kein Sog).
- Die Anzeige zeigt den Sauerstoff, sobald der Anzug getragen wird, auch auf der Erde.
- Anzug hat keine Animation (keine Datei; GeckoLib lehnt leere Animationsdateien ab) und kein Equipment-Asset.
- Overworld über y ≈ 660 ist nicht atembar (halbe Luftdichte); Mobs auf hohen Schiffen ersticken dort.
- Raumsuche des Sauerstofferzeugers nur von Hand geprüft; GameTest (Glaskasten dicht/undicht) fehlt.

## Review Teil 12 (05.12.2026)

- Volle Tanks/Akkus als Item zeigen ihren Inhalt nicht im Tooltip und stapeln nicht mit leeren.
- Setzen eines vollen Items nur über den Bytecode geprüft (`BlockItem.place` → `applyComponentsFromItemStack`), nicht
  im Spiel; Kern-Verfolgung (Phase 3) und Fortsetzen nach Neuladen (Phase 2) nicht im Kampf nachgespielt.
- Offen aus dem Review: kein GameTest für den Elektrolyseur in allen vier Richtungen und das Kabelnetz; Beschwörer
  `.replaceable()`; ≈ 12 überflüssige Zeilen in Core/Satellite/Room.

## Temperatur und Wiedereintritt (Teil 11b)

- Wiedereintritt ist nicht gespeichert (Neustart mitten im Glühen beendet ihn); er wirkt nur auf Blöcke, nicht auf
  Mitfahrer an der Front.
- Verbrannte Blöcke geben nichts zurück; Block-Entities (Tanks) verlieren ihren Inhalt.
- Hitzeschild-Multiblock: Kosten hängen nicht von der Luftdichte ab (Mars kostet so viel wie die Erde); die
  Steuerung zeigt nur Energie, kein Menü. Ein ungeladener oder unvollständiger Schild schützt gar nicht (kein Teilschutz).
- Der Testflug mit Spieler an Bord (Drift 3 Blöcke/Tick hinauf, dann in die Erde) nahm den Spieler beim Wechsel in den
  Systemraum und zurück nicht mit; bei Drift 1 (Teil 11b) ging es. Ursache nicht untersucht.
- Temperatur in Höhlen = Oberfläche (keine Dämpfung unter Tage); Wetter ändert sie nicht.
- Kein besserer Anzug für Merkur/Venus (> 150 °C), kein Heizen/Kühlen außer dichten Räumen.
- Der dichte Raum schützt vor Temperatur nur im RCON-ungeprüften Weg über `inSealedRoom` (wie beim Atmen).

## Grundkette (Teil 12a)

- Elektrolyseur ohne GeckoLib-Modell für die fertige Maschine und ohne Bausatz-Item (SQ-Nuclear hat beides); die
  Blöcke bleiben sichtbar, das Glasfenster zeigt kein Wasser.
- Panels zählen den Abstand zur Sonne nicht (erst mit Mars nötig).
- Keine GUI: Maschinenzustand nur als Meldung beim Klick auf die Steuerung.
- Fortschritt „Heimkehr“ zählt jeden Flug aus dem Systemraum zur Erde, nicht nur den vom Mond.
- Treibstoffbedarf für den Mondflug nur geschätzt (8–10 Eimer), im Überleben einmal ganz nachfliegen.
- Zwei Steuerungen, die sich Blöcke teilen, laufen beide; Anschlüsse geben die erste gefundene.

## Mondrohstoffe, Titan, Strom (Teil 12c)

- Helium-3 hat noch keine Verwendung (Fusion später; Beute in 12b).
- Mondeis → Wasser nur per Rezept mit Eimer; keine Schmelzmaschine, kein Mondeis direkt in den Wasseranschluss.
- Kabel sucht das Netz bei jedem Einspeisen neu (≤ 512 Kabel); bei vielen Panels an langen Kabeln je Netz zwischenspeichern.
  Kabel-Arme verbinden sich nur optisch beim Setzen/Nachbaränderung; ein Elektrolyseur, der erst später vollständig
  wird, zeigt am Energieanschluss keinen Arm (Strom fließt trotzdem). Kabel-Modell ist schlicht (Teil 15).
- Jade zeigt Akku-Ladung (über die Capability) nur, wenn Jade auch auf dem Server läuft; keine eigene Jade-Anbindung.
- JEI zeigt Rezepte nur, wenn JEI auch auf dem Server liegt (26.3 schickt Rezepte nicht an den Client).
- Mondeis-Platzierung nutzt den festen Polwert des Mondes (|z| > 7.500), nicht den Körper.
- Kein Titanblock, keine Titanwerkzeuge/-rüstung.

## Monddungeon (Teil 12b)

- Schritt 3 offen: Phasen 2/3, Mondkern, Trophäe, Erfolg; Kammerbasalt wird nach dem Sieg zu Mare-Basalt.
- Kern: Die Geschosse der Trabanten stoßen Spieler in Mondschwerkraft weit weg (bis an die Kuppelwand); prüfen, ob das
  im echten Kampf zu stark ist (Rückstoß des `Shard` ggf. abschwächen).
- Kern: Die dunklen Platten sind ohne Nachtsicht kaum zu sehen, nur die leuchtenden Fugen (gewollt? Nutzer fragen).
- Kern: Phasenwechsel und Sieg nur mit Befehlen geprüft (Leben gesetzt, `damage … by Dev`); ein ganzer Kampf mit
  dem Schwert von 300 bis 0 steht aus (Balance: Dauer, Schaden der Splitter, Sog-Stärke).
- Mondkern hat noch keine Verwendung (Schwerkraftgenerator, Teil 14).
- Räume sind achsparallel; läuft eine Röhre schräg hinein, ist die Öffnung etwas unregelmäßig.
- Staubgeist zieht nur den Sauerstoff des Anzugs ab, nicht den der Flaschen im Inventar.
- Irrlicht schwebt über dem Boden, hält aber keinen Abstand nach hinten (Vanillas `RangedAttackGoal` bleibt in Reichweite stehen).
- Basaltwächter tötet einen Spieler im vollen Raumanzug in drei Schlägen (8 Schaden laut Entwurf, Anzug schützt wenig); vom Nutzer zurückgestellt (04.12.2026).
- Ein Dungeon unter einem großen Krater: die Kuppel hält 7 Blöcke Abstand zur Oberfläche über ihrer Mitte, nicht am Rand.
- Die drei Versuche nahe am Nullpunkt (`lava_tube_first`) können auf einem Seed ohne Mare in 1.350 Blöcken leer
  ausgehen; dann ist der nächste Dungeon der aus `random_spread`.
- Siegelwand: wer sie mit Befehlen nachbaut, bekommt keine wachende Wand (nur die generierte hat den geplanten Tick).


## Mars-Gelände (Teil 13a)

- Nach der Recherche noch nicht gebaut: Hellas-großes Einschlagbecken, Rinnen an Kraterwänden (Gullies).
- Die Grubenketten auf den Vulkanflanken sind nur Schächte (Höhenfeld); die Lavaröhren darunter und die Lava am Grund
  kommen mit den Kreaturen (Teil 13c).
- Dünen nur als Querdünen; echte Barchane (Sicheln) wären eine eigene Zellen-Form.
- Mars-Gelände liegt als Höhenfeld in Java (`world/MarsTerrain`), keine Überhänge außer den Vanilla-Höhlen.
- Polkappen-Temperatur (−120 °C laut Steckbrief) wirkt noch nicht: `Heat` kennt je Körper nur Tag/Nacht.
- Anflug auf den Mars mit einem Schiff nicht eigens geprüft (gleicher Weg wie beim Mond über `celestial_body`).

## Mars-Kreaturen (Teil 13c)

- Lebendiger gemacht (Entscheidung 5 in `docs/planeten/mars-kreaturen.md`) sind nur die fünf Mars-Kreaturen
  (`client/LivelyRenderer`, gemalte Texturen, Partikel). Die Mond-Gegner (Milbe, Wächter, Irrlicht, Schemen, Splitter)
  und der Kern bekommen dieselbe Überarbeitung später.
- Koloss: Die Risse glühen in allen Phasen gleich (eine Leuchtmaske); stärkeres Glühen je Phase bräuchte je Phase
  eine Textur mit Maske und einen eigenen Renderer (`getRenderType` plus `AutoGlowingGeoLayer#getTextureResource`).
- Koloss: ganzer Kampf im Überleben ohne Befehle nicht durchgespielt (Phasen am Testclient per `data merge` gesetzt);
  Balance (300 Leben, Fontänen 8 Schaden, Stampfen 5) offen.
- Magmakern ist nur ein Item; sein Rezept kommt mit einem späteren Körper (wie beim Olivin). Phobos/Deimos bringen
  keine neue Stufe (Nutzer, 09.12.2026).
- Kopf-Folgen, Zuschnappen und Treffer-Zucken kommen aus dem Renderer, nicht aus der Animationsdatei; Mobs ohne
  `swingForAttack` beim Angriff schnappen nicht.

## Navigationscomputer (Teil 14a)

- Die Ankunftszeit lässt die Bahnbewegung des Ziels weg (`shortcut:` in `ShipHud.course`); für den Autopilot (14b)
  mitrechnen, falls Ankunftszeiten springen.
- Der Navigationscomputer verbrennt beim Wiedereintritt ohne Hitzeschild wie jeder andere Block; dann ist das Ziel weg.
  Gewollt, aber für Spieler überraschend – eventuell Hinweis im HUD oder Ziel im Schiff statt im Block speichern.
- Kein Weg für Trichter oder Computer (CC:Tweaked ist abgewählt), das Ziel nur über den Bildschirm.


## Autopilot (Teil 14b)

- `ShipPhysics.step` ruft `thrust` (verbrennt Treibstoff) vor der Prüfung, ob die Chunks am Schiff laden; wartet ein
  Schiff auf Chunks, verbraucht es Treibstoff ohne Bewegung. Fiel beim RCON-Test mit `tick sprint` auf (Tank in
  30.000 Ticks leer); mit Spieler selten. Prüfung vor `thrust` ziehen, falls es im Spiel auffällt.
- Ein Schiff ohne Seitentriebwerke taucht beim Abflug aus 30 Blöcken über der Atmosphäre kurz ein paar Blöcke ab (es
  muss erst gieren, um auswärts zu schieben); gemessen 5 Blöcke. Wird es bei schweren Schiffen zu knapp: den
  Ankunftsabstand `Space.MARGIN` vergrößern.
- Nach der Ankunft hält der Flugassistent nur mit Gegenschub; ein Schiff nur mit Heck-Triebwerken treibt mit dem Rest
  (< 0,05 Blöcke/Tick) weiter, bei 100 Blöcken Abstand frühestens nach ~100 s in die Atmosphäre.
- Ohne Spieler auf dem Schiff laden keine Chunks: Der Autopilot fliegt dann nicht (wie jedes freie Schiff).
- Gemessen (63-t-Testschiff, 2 Heck-, je 1 Hoch-/Runter-Triebwerk): Erde → Mond vom ungünstigsten Startpunkt
  (Erdseite gegenüber dem Mond) ~7.300 Ticks (6 min), 14.300 mB; Halt 763–765 vom Mondmittelpunkt (Soll 760).
- Ein Schiff ohne Längstriebwerke (nur Hoch/Runter) nimmt den Autopiloten an, bewegt sich aber nicht (Bremskraft 0 →
  Soll 0) und meldet nichts. Bei Bedarf in `Autopilot.stop` abschalten.

## Sprungantrieb (Teil 14c)

- Sprungantrieb und Sprungkristall haben noch kein Rezept (Wunsch des Nutzers: vorerst ohne); Herkunft des Kristalls
  festlegen (Teil 15 oder später).
- Kein Aufladen, keine Effekte am Antrieb (Partikel, Leuchten bei voller Ladung); nur Abblende und Ton.
- Ladestand nur in der HUD-Zeile (als Pilot) oder per `data get`; Jade/Tooltip zeigen ihn nicht.
- Unter 50 Blöcken vor dem Haltepunkt wird nicht gesprungen („schon am Ziel“); darüber kostet jeder Sprung
  mindestens einen Kristall.
- Der Haltepunkt liegt auf der Linie Ziel → Schiff; liegt dort ausnahmsweise ein anderer Körper, landet das Schiff
  trotzdem dort (bei den heutigen Bahnen nicht möglich: Monde sind weit genug von ihren Planeten).

## Ölkette (06.12.2026)

- Ölsand nur per Rechtsklick auf die Raffinerie-Steuerung (kein Trichter, kein Item-Anschluss).
- Versteckte Gehäuse behalten ihre volle Kollision: Man steht auf unsichtbaren Kanten, wo das Modell tiefer ist.
- Teertümpel nur an Land; an steilen Hängen fällt er weg (über Wasser liegt stattdessen ein Ölteppich).
- Pleuel und Kurbel sind gerechnet; das Pleuel in der Animation hat eine feste Länge, kleine Abweichung zwischen den
  24 Stützstellen.
- Seismik-Station: vermisst nur geladene Chunks, die Messung wird nicht gespeichert (nach dem Neuladen von vorn);
  zählt nur Rohöl-Quellblöcke, kein Ölsand.
- Ölfeldkarte vom Kartografen nur in Stufe 2, zufällig unter den Angeboten (wie die anderen Karten), kein
  Handwerksrezept.
- Ölteppich hat kein Item und lässt sich nicht abschöpfen.

## Kompatibilität und Release (Teil 15a, 07.12.2026)

- Iris: in Mond und Systemraum sind Shader aus (`IrisMixin`, Entwurf 12, 07.12.2026). Mars zeigt den Overworld-Teil
  des Packs (Wolken, Dämmerung in Orange statt Blau). Oberhalb der Bauhöhe der Erde bleibt der Pack-Himmel hell (unser
  Abdunkeln bis zur Weltraumgrenze wirkt nur ohne Shader). Hängt an Iris-Interna (`Iris.getCurrentDimension`,
  `createPipeline`): nach Iris-Updates prüfen.
- Distant Horizons: Werft-Chunks gehen auf dem Client durch unsere eigene Ablage; ob DH sie als LOD bei x 27 Mio.
  speichert, nicht geprüft (unsichtbar, nur Speicher). Schiffe selbst haben keine LODs (verschwinden jenseits der
  normalen Sichtweite).
- Schiff im Überleben zerlegen (Landebasis) geht nur mit `/spacers ship disassemble`; kein Schleich-Klick dafür.
- Beim Zusammensetzen fragt jeder Block `mayInteract` (Spawnschutz); Claim-Mods, die nur über Abbau-Events schützen, werden nicht gefragt.
- Kein Hinweis im Spiel (Tooltip), dass Shift + Rechtsklick den Steuerstand aktiviert; steht im README.

## Werftportal (Teil 15c)

- Zerlegen im Überleben gibt es weiter nicht (nur `/spacers ship disassemble`). Naheliegend: Schiff landet zwischen
  den Schienen, das Portal zerlegt es. Erst mit dem Nutzer klären.
- Der Teleskoparm sucht nur die Spalte genau unter dem Brenner ab (Client); zwischen zwei Blöcken fährt er kurz durch
  bis zum nächsten tieferen Block.
- Licht der ganzen Brücke aus einem Punkt unter der Brückenmitte; Brücke und Fahrwerke haben keine Kollision.
- Geräusche nur aus Vanilla (Zischen beim Schweißen, Amboss am Ende); eigene Geräusche in 15b.
- Ein Schiff, das während der Fahrt umgebaut wird, wird am Ende neu gesammelt; der Strom wurde für den alten Stand
  bezahlt.

## Phobos und Deimos (Teil 13d)

- Sonne nicht verkleinert (Steckbrief: 0,7× wie auf dem Mars); auch auf dem Mars gibt es das noch nicht.
- Mars-Breite am Himmel steht im Renderer (`SystemRenderer.LOCKED_WIDTH`, `shortcut:`); bei einem dritten gebundenen
  Mond ins Datenformat verschieben (Codec in zwei Teile teilen, er hat 16 Felder).
- Keine Mars-Finsternis (Phobos im Marsschatten) und kein Marslicht auf der Nachtseite: nachts ist die Marsseite so
  dunkel wie die Rückseite.
- Monolith (Teil 13e) steht ([Monolith](bilder/teil13e-monolith.png)). Das Sondenwrack ist durch den gestrandeten
  Frachter ersetzt (Teil 13g, `world/FreighterWreck`). Häufigkeit: `random_spread` Abstand 40, Trennung 20 Chunks
  (≈ ein Frachter je 640 × 640 Blöcke, in allen vier Biomen); nur mit `place structure` am Server geprüft, nicht
  gezählt; bei Bedarf in `worldgen/structure_set/freighter_wreck.json` ändern. Schleifspur und Solarflügel
  folgen nur der Drehung, nicht der Neigung (Boden), die Kette hängt immer senkrecht.
- **Kreaturen (Teil 13f):** Leuchtfalter fertig (`mob/PhobosMob.Moth`, `client/MothRenderer`; Server und Client geprüft, siehe `docs/PLAN.md`).
  Die Gegner (Brockenroller, Staubspringer) sind danach fertig geworden, siehe den Abschnitt „Phobos-Gegner“.
- Leuchtfalter: Er sucht Lichtquellen mit einem Würfelscan (33 × 17 × 33), nur nachts und höchstens alle 5–15 s je
  Falter (nach einem leeren Scan erst nach 15–20 s wieder); bei sehr vielen Faltern ggf. durch Chunk-Abfrage ersetzen.
  Nicht geprüft: Größe der Jungtiere im Client, Umschalten Sitzen/Fliegen beim Streifen über dem Boden (Flackern?),
  Spawnen am Tag getrennt gezählt, Ton, Tick-Zeit mit vielen Faltern.

## Phobos-Gegner (Teil 13f)

- Spawn-Licht: Die Dimensionen setzen das Monster-Spawnlicht auf 0, aber die Nacht lässt ≈ 4 Himmelslicht übrig
  (Zeitleiste `sky_light_level` × 0,2667), im Freien spawnte so nie etwas. `PhobosMob.surfaceSpawn` prüft deshalb
  selbst: Licht ≤ 7 und kein Blocklicht (Dämmerung bis Morgen und Höhlen, nie Mittag). Entschieden vom Umsetzer, siehe
  `docs/ENTWURF.md`, Abschnitt 12. Mond und Mars haben dieselbe Zeitleiste und dasselbe Licht 0; falls dort einmal
  Oberflächen-Monster hinzukommen, gilt dasselbe Problem.
- Dichte: Auf Phobos füllen Springer (Gewicht 100, Gruppen 2–3) und Roller nach 2.000 Ticks Nacht das ganze
  Monster-Limit (61 Springer, 10 Roller in der Nähe des Spielers). Wenn das zu viel ist: Gewichte oder Gruppengröße in
  den Biomen senken.
- Springer-Bogen: bei 1/20 g steigt der Sprung nur ≈ 2,2 Blöcke und dauert ≈ 3,3 s für 12 Blöcke (Abstoßgeschwindigkeit
  0,16, `PhobosMob.Hopper.launch`). Wirkt eher wie ein langer Segelflug als ein hoher Bogen; höher ginge mit größerem
  Wert, dann dauert der Flug länger. Entwurfsfrage.
- Nicht geprüft: Deimos (gleiche Spawnregel, nur Phobos per `tick sprint` getestet), Pfeile am geschlossenen Roller
  (Prall, halber Nahkampfschaden), Geräusche (kein Audiogerät, Vanilla-Klänge als Platzhalter), mehrere Spieler.
- Testhinweis: Spieler im Vakuum ohne Anzug stirbt schnell; für Kampftests `effect give <Spieler> minecraft:resistance
  infinite 4 true` und `regeneration infinite 5 true`.

## Merkur-Gelände (Teil 13h)

- Erledigt 11.12.2026: Sonne nach Abstand vergrößert (`SkyRendererMixin`, `CelestialBody.sunScale`: Merkur 2,5×,
  Mars 0,71×, Monde wie ihr Planet), die zwei Planeten mit den nächsten Bahnen als helle Punkte auf der Sonnenbahn
  (Merkur: Venus, Erde), flache Höhlen (Vanilla-Carver `worldgen/carver/mercury_cave.json`, y 20–60, selten),
  Mulden gelappt und oft doppelt statt rund.
- Strahlen nur bei mittleren Kratern (r ≤ 40).
- Planetenpunkte zeigen keine Phase und keine Helligkeit nach Abstand; auf dem Mars stehen jetzt Erde und Venus am Himmel.
- Im Testclient angesehen (11.12.2026): Mulden, Höhlen, Sonne, Hitzeschutz-Items, Hochleistungstriebwerk
  ([Mulden](bilder/merkur-mulden.png), [Höhle](bilder/merkur-hoehle.png), [Sonne](bilder/merkur-sonne.png)).
- Erledigt 11.12.2026: Höhlen und Schatten haben das Mittel aus Tag und Nacht (`Heat.temperature`, ENTWURF 12).

## Eisstation (Teil 13k)

- Förderarm nur in 4 Richtungen (Achsen), nicht 8; Modul bleibt ein Quader (muss dicht sein), gebrochen sind Turm und Flügel.
- Polkrater sind oft kleiner als die Station: sie steht dann eher neben als in einem Krater.
- Häufigkeit nur über `locate` von drei Punkten geschätzt (nach 64/30 gemessen, dann auf 56/28 gesenkt, nicht neu gemessen).
- Glutgräber aus dem Spawner im Eisschacht nicht im Kampf beobachtet.

## Graphit-Stufe (Teil 13i)

- Hochleistungstriebwerk ist ein JSON-Blockmodell (erbt die Form vom Titan-Modell, nur dunkle Texturen), kein GeckoLib-Modell: Maschinenstil für Schiffsblöcke gemeinsam in Teil 15b.
- Texturen von Kohlefaser, Hitzeschutz und Triebwerk im Testclient geprüft (11.12.2026); der geschützte Anzug sieht
  aus wie der normale, nur der Tooltip zeigt „Heat protected“.
- Der Hitzeschutz gilt nur am Brustteil (`space_suit`); Helm, Hose und Stiefel brauchen nichts.

## Merkur-Kreaturen (Teil 13j)

- Glutgräber kühlt über die Nacht nicht ab (Textur glüht gleich stark); Hitzeflimmern nur als Rauch.
- Klippenschreiter lauert nicht gezielt an Kanten von Steilstufen; er springt nur, wenn er zufällig höher steht.
- Graphitfresser: Wut beim Abbau von Graphit-Erz (`BreakBlockEvent`) nicht mit echtem Spieler geprüft.
- Merkur hat keine Höhlen; kommen welche, gilt die Spawnregel `MercuryMob.spawn` dort von selbst (dunkel).
- Ton: nur Vanilla-Klänge (Gürteltier, Magmawürfel, Amethyst, Schleim).

## Feinschliff (Teil 15b)

- Sounds nur am Server und im Spektrum geprüft: der Testclient hat kein OpenAL, gehört wurde nichts (Lautstärken,
  Triebwerk folgt dem Schiff, Umgebung/Musik auf Mond und Mars im Spiel anhören).
- Steuerstände, die vor 15b gesetzt wurden, haben keine Block-Entity und zeigen die Kugel erst nach neuem Setzen.
- Masse des Treibstoffs zählt nicht zur Schiffsmasse; Eisenhüllen sind absichtlich schwer (320 t heben mit 4
  Triebwerken nicht ab), leichte Hüllenplatten gibt es nicht.
- Bosskämpfe nur gerechnet, nicht im Überleben gespielt (braucht einen Spieler am echten Client): mit Diamantschwert
  und Raumanzug je 2–3 min. Der Koloss-Schlag (12) trifft im Anzug (7 Rüstung) mit ~11, zwei Schläge töten auf
  „Normal“ – gleiche Ursache wie beim Basaltwächter (Anzug schützt wenig, vom Nutzer zurückgestellt).

## Tellur und Schwefel (Teil 13n)

- Schwefelsäure verbessert Akkus (Steckbrief Venus, Entscheidung 5A) – eigener Teil, Entwurf mit Nutzer.

## Venus-Kreaturen (Teil 13o)

- Nicht geprüft: Wolkenqualle an der Leine auf einem Schiff, Lavaschlinger beim Vulkanausbruch
  (`VenusVolcanoes` → `Slinger.comeWithLava`), Kämpfe im Überleben ohne Resistenz, Ton.

## Venus-Kreaturen (Teil 13p)

- Rissbrut: Wer auf einer Kuppel bleibt und jeden Schwarm erlegt, bekommt etwa alle 8 s einen neuen (Feuerstein und
  Kieselgestein ohne Ende). Falls das stört: Abklingzeit je Spieler.
- Reiffresser: Panzer wächst wie beim Graphitfresser bis Stufe 3 (+6 Rüstung), daher höchstens 1 + 3 Tellur; ohne
  sichtbare Stufen am Modell (fester Kristallkamm).
- Nicht geprüft: Pfeil eines echten Spielers gegen den Reiffresser (nur beschworener Pfeil), Ätzbiss gegen die Rüstung
  eines echten Spielers (nur Zombie), Zorn beim Abbau von Metallreif durch einen Spieler, Ton.
- Auf der Venus liefert `ServerLevel.getHeightmapPos` an der Oberfläche y ≈ −61 (Höhenkarten der Venus-Chunks unbrauchbar);
  `tickBrood` sucht den Boden deshalb selbst. Ursache im Generator nicht untersucht.

## Cleopatra-Wächter (Teil 13q)

- Nicht geprüft: ganzer Kampf im Überleben ohne Befehle (Phasen per `data merge` gesetzt), Ton (kein Audiogerät).
- Die Splitter verlangsamen nach Neuladen der Welt nicht mehr, sondern blenden (Merkmal nicht gespeichert, Splitter
  leben nur 5 s).

## Venus-Bauwerke (Teil 13r)

- Nicht geprüft: Kapsel an steilen Hängen (Anker ist die Mittelsäule, der Hitzeschild folgt dem Boden, die Kapsel
  nicht), Häufigkeit über eine große Fläche (nur `locate` und `place structure`).
- Schwefelmine (13s): die Vulkane der Venus sind flach; die Mine sucht nur den steilsten Anstieg im Umkreis von 24
  Blöcken. Bei wenig Anstieg ragt die Ausmauerung von Eingang und Schachtkragen als Ziegelsockel aus dem Boden (wirkt
  als Fundament, aber nicht in jeder Lage). Maschinenhaus nur per JUnit auf Dichtheit geprüft, nicht mit Strom am
  Server. Häufigkeit (`random_spread` 32/12) nur mit `locate` geprüft.

