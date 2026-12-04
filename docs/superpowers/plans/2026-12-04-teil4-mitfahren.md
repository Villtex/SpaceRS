# Teil 4 – Mitfahren, Kollision (Detailplan, 04.12.2026)

Ziel: M1-Kriterien (Entwurf 12) – Spieler steht auf dem drehenden Floß, fährt mit, ohne durchzufallen oder zu
zittern; bauen, Kiste, zweiter Spieler sieht dasselbe. Danach Machbarkeitsentscheidung mit dem Nutzer.

Grundsatz: Entities leben in der Welt. Schiffsblöcke werden in Schiffskoordinaten gegen sie gerechnet.

1. **Kollision** (`EntityMixin`, `collide` RETURN): nach der Vanilla-Kollision je Schiff in der Nähe die Hitbox
   (gleich groß) und die Bewegung in die Werft drehen, `collide` dort noch einmal laufen lassen (Treppenstufen,
   Halbstufen, `onGround` wie Vanilla), Ergebnis zurückdrehen. Nur wenn das Schiff etwas ändert.
2. **Mitfahren:** Server verschiebt Entities im Schiffsvolumen (Werft-Box + 3 Blöcke darüber) um die Lageänderung
   eines Ticks (Position, Gierwinkel, Geschwindigkeit); Spieler nur bei Sprüngen (`move`, `rotate`) per Teleport.
   Der eigene Spieler fährt im Client mit (`ClientShips.tick` nach dem Tick, damit die Interpolation passt).
3. **Server-Prüfungen:** `ServerPlayer` ohne Schiffskollision (Client entscheidet, keine „moved wrongly“ durch
   Lageversatz); Flug-Kick: `noBlocksAround` sieht Schiffsblöcke.
4. **Ein-/Ausloggen:** beim Ausloggen Schiff und Werft-Position in den Spielerdaten, beim Einloggen zurück an die
   aktuelle Schiffslage.
5. **Setzen:** `BlockItem.canPlace` prüft Entities an der Weltposition (TODO aus Teil 3).
6. **Gleiten** zum Prüfen: `/spacers ship drift <id> <dx dy dz>` (Blöcke je Tick).
7. Prüfen mit Client (stehen, laufen, springen, Wand, Treppe), zwei Clients, Ein-/Ausloggen; Messwerte.
