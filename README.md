# DooR DasH: Scare vs Laugh Touchdown

A competitive two-player board game set in Monstropolis, built in Java with a JavaFX
interface. Two monsters race across a 100-cell zigzag board collecting energy from
children's doors — one betting on screams, the other on laughter. Reaching the final cell
isn't enough: you need **1000 energy** in your canister to win.

University project (GIU, Informatics & Computer Science).

---

## Gameplay

Roll a six-sided die, move forward, resolve whatever cell you land on. The twist over
classic Snakes & Ladders is that **position alone doesn't win** — you manage an energy
economy at the same time, and every monster type changes the math differently.

**Win condition:** land exactly on cell 99 *and* hold at least 1000 energy.

## Board

A 10×10 zigzag grid (cells 0–99) that wraps around — move past the last cell and you loop
back to the first.

| Cell type | Count | Effect |
|---|---|---|
| Doors | 50 | Alternating SCARER / LAUGHER on every odd cell. Match your role → gain the door's energy. Mismatch → lose it. One-time use: once activated, a door is exhausted forever. |
| Monster Cells | 6 | Hold the six monsters not chosen as player or opponent. Same role → trigger their powerup for free. Opposite role → energies swap if you have more. |
| Conveyor Belts | 5 | Transport you forward. |
| Contamination Socks | 5 | Transport you backward and drain 100 energy. |
| Card Cells | 10 | Draw from a shuffled 25-card pile. |
| Normal Cells | 24 | Nothing happens. |

Transport and card movement don't trigger the destination cell's effect.

## Monsters

Eight monsters across two teams (SCARER / LAUGHER), each with a type that rewrites the
rules for them:

| Type | Trait | Powerup |
|---|---|---|
| **Dasher** | Dice movement doubled | *Momentum Rush* — 3× movement for 3 turns |
| **Dynamo** | All energy gains doubled — and all losses too | *Energy Freeze* — opponent skips their next turn |
| **Multitasker** | Movement halved, but every energy change gets +200 | *Focus Mode* — normal speed for 2 turns |
| **Schemer** | Every energy change gets +10 (bigger gains, smaller losses) | *Chain Attack* — steals 10 energy from every monster on the board, shields don't block it |

Powerups cost 500 energy on your own turn, or fire for free when you land on a Monster
Cell holding a monster of your role.

## Cards

25 cards in five families: position swaps, energy steals (50/100/150), start-overs that
send you *or* the opponent back to cell 0, shields that block the next energy loss for
your whole team, and confusion cards that swap both players' roles for 2–3 turns — which
inverts every door on the board while active.

## Turn sequence

1. Optionally activate a powerup (500 energy)
2. Roll the die
3. Attempt to move — if the destination is occupied by the opponent, the move is invalid
   and you roll again
4. Resolve the cell's effect
5. Update the board
6. Pass the turn, unless the win condition is met

---

## Built with

- **Java** (JDK 17+)
- **JavaFX 21** — UI, styled with a custom CSS stylesheet
- **JUnit 4** — milestone test suites
- CSV-driven game data (`cards.csv`, `cells.csv`, `monsters.csv`) parsed at startup by
  `DataLoader`, with custom exceptions for malformed input

## Structure

```
src/game/
├── controller/   Main (JavaFX entry point) and GameController
├── engine/       Board, Game, Constants, Role
│   ├── cards/    Card hierarchy — swapper, steal, shield, start-over, confusion
│   ├── cells/    Cell hierarchy — doors, monster cells, transport, card cells
│   ├── monsters/ Monster base class and the four types
│   ├── dataloader/  CSV parsing
│   ├── exceptions/  Game-specific checked exceptions
│   └── interfaces/  CanisterModifier
├── view/         JavaFX views — board, dice, monster cards, event log, win screen
└── tests/        JUnit milestone tests
resources/        Images and stylesheet
```

## Running it

Requires a JDK and the JavaFX SDK (the JavaFX modules are not bundled with the JDK).

```bash
# compile
javac --module-path /path/to/javafx-sdk/lib \
      --add-modules javafx.controls,javafx.fxml \
      -d bin $(find src -name "*.java")

# run
java --module-path /path/to/javafx-sdk/lib \
     --add-modules javafx.controls,javafx.fxml \
     -cp "bin:resources:." game.controller.Main
```

In Eclipse: import as an existing project, add the JavaFX SDK jars to the build path, and
run `Main` with the same `--module-path` / `--add-modules` VM arguments.

The CSV files are read from the working directory, so run from the project root.

---

*Student project. Monsters, Inc. characters and imagery belong to Disney/Pixar; this is a
non-commercial coursework exercise and is not affiliated with or endorsed by them.*
