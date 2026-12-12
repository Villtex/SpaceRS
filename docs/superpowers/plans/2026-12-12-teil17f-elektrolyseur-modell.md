# Teil 17f – Elektrolyseur als GeckoLib-Maschine, Sauerstoff, schöneres Fenster (Detailplan, 12.12.2026)

> Ausführung: selbst in dieser Session (superpowers:executing-plans).

Nutzer (12.12.2026): schönes Modell für den Multiblock; Sauerstoff kommt mit heraus, und zwar **beides**: als Gas an
einem eigenen Anschluss und zum Füllen von Flasche/Anzug in einem Slot im Fenster; das Fenster schöner; kein Bausatz.

## Aufgaben

1. **Flüssigkeit Sauerstoff** wie Wasserstoff (Typ, Quelle/fließend, Block, Eimer, Textur, Flüssigkeitsmodell),
   Komponente `stored_oxygen` (Tooltip, Loot).
2. **Elektrolyseur als `RigBlock`** (unsichtbare Steuerung, versteckte Gehäuse, Animation „run“, Ton, Renderer wie
   die Ölmaschinen): `ElectrolyzerBlockEntity extends RigBlockEntity`. Neuer Block `oxygen_port`, im Layout hinten
   unten in der Mitte (`X`). 1 mB Wasser → 1 mB Wasserstoff + ½ mB Sauerstoff (Tank 4.000 mB); steht, wenn ein Tank
   voll ist. Ein Slot füllt Flasche/Anzug aus dem Sauerstofftank (1 mB = 1 s, 5 je Tick).
3. **Fenster** als Menü (Slot + Inventar, `ContainerData`) im Modern-Stil (`spacers-style`): Kopfzeile mit Zustands-
   Plakette, vier senkrechte Tankanzeigen (Energie, Wasser, Wasserstoff, Sauerstoff), Fluss Wasser → H₂ + O₂, Slot.
   Das Fenster des Hitzeschilds bekommt denselben Stil.
4. **Modell** in `tools/textures.py` (`MOBS["electrolyzer"]`): Sockel mit Anschlüssen (Energie rot, Wasserstoff hellblau,
   Wasser blau oben, Sauerstoff weiß hinten), Zelle mit Glas und Wasser (Füllhöhe aus dem Tank), Elektroden,
   Gasblasen (Animation), Wasserstoff- und Sauerstoffbehälter an den Seiten, Rohre, Gleichrichter, Bildschirm.
5. **Prüfen:** GameTests (Elektrolyseur in vier Richtungen mit Sauerstoff, Flasche füllen), Vorschau
   `tools/model_preview.py`, Testclient von drei Seiten und Fenster.
