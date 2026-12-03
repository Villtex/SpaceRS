# Offene Punkte

Nach Thema; erledigte Punkte löschen.

## Gerüst

- GeckoLib (Pflicht) wird erst in dem Teil eingebunden, der es zuerst braucht (`docs/PLAN.md`, Abhängigkeiten).

## Werft und Schiffe (Teil 1)

- Zusammensetzen/Zerlegen ohne Nachbar- und Form-Updates (`Shipyard.FLAGS`): Wasser fließt nicht von selbst in die
  Lücke, Zäune/Mauern am Rand verbinden sich nicht neu, geplante Ticks (Repeater, Beobachter) gehen verloren.
- Entities auf dem Floß (Spieler, Items, Mobs) werden noch nicht mitgenommen (Teil 4).
- Schiffs-ID = Platznummer je Dimension; frei gewordene Nummern werden wiederverwendet. Beim Dimensionswechsel
  (Teil 8) neu überlegen.
- Flood-Fill nimmt alles Zusammenhängende außer Luft, Flüssigkeiten und Unzerstörbarem: ein Floß auf dem Boden
  zieht Gelände mit (bricht bei 20.000 Blöcken ab). Später Bauregel (z. B. Rumpf-Block, Werkzeug) überlegen.
