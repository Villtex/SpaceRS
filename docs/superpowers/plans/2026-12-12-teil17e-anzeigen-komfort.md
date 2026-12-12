# Teil 17e – Anzeigen und Komfort an Maschinen (Detailplan, 12.12.2026)

> Ausführung: selbst in dieser Session (superpowers:executing-plans).

**Ziel:** Die in `docs/PLAN.md` 17e genannten Lücken an Maschinen schließen. Nutzer (12.12.2026): Elektrolyseur und
Hitzeschild bekommen ein eigenes Fenster (nur Anzeige, keine Slots); volle Items stapeln wie heute (gleich volle
zusammen), dazu Tooltip.

## Aufgaben

1. **Tooltip für gespeicherten Inhalt:** Komponenten `stored_energy`, `stored_water`, `stored_fuel`,
   `stored_hydrogen` zeigen ihren Wert im Tooltip (Akku, Tanks, Sprungantrieb mit Ladestand in %, Steuerungen).
2. **Sprungantrieb leuchtet voll:** Blockzustand `lit`, gesetzt wenn die Ladung voll ist; Lichtwert und
   leuchtende Textur.
3. **Fenster Elektrolyseur/Hitzeschild:** Rechtsklick öffnet ein Anzeige-Fenster (Menü mit `ContainerData`, Balken im
   Modern-Stil, wie `TankScreen`).
4. **Zwei Steuerungen, geteilte Blöcke:** `Multiblock.update` setzt `FORMED` nicht, wenn eine andere fertige Steuerung
   derselben Form schon eine der Zellen belegt (`controller` sucht alle Spalten eines Buchstabens).
5. **Kabel-Arm:** Beim Wechsel von `FORMED` die Nachbarn der Anschlüsse neu formen lassen.
6. **Ölsand über Trichter:** Item-Capability an der Raffinerie-Steuerung, nimmt nur Ölsand, wie `insert`.
7. **Seismik speichert:** `survey` und `next` in `saveAdditional`/`loadAdditional`.
8. **Versteckte Gehäuse:** Kollision folgt der Modellhöhe (Höhe je Zelle beim Verstecken gesetzt).
9. **Alte Steuerstände:** fehlende Block-Entity beim Laden/Benutzen nachholen.

## Prüfen

GameTests in `ServerTests` (Doppelsteuerung, Trichter → Raffinerie, Seismik speichern/laden); Fenster, Tooltip,
Leuchten per Screenshot im Testclient; Rest RCON.
