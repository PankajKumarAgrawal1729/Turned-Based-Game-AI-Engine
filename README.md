# Turn-Based Game AI Engine

This repository is a hands-on Low-Level Design (LLD) learning journey. It evolves
a Tic-Tac-Toe engine from tightly coupled code toward separate game, rule, AI,
board, and result responsibilities.

## Version journey

- **V1:** combined setup, moves, and completion logic in one place.
- **V2:** introduced packages and separated source files.
- **V3:** introduced `Cell`, `Move`, player symbols, and board access.
- **V4:** added a human-versus-computer console loop.
- **V5:** separated `GameEngine`, `RuleEngine`, and `AIEngine`.
- **V6:** introduced tactical AI and board-copy simulation.
- **V7:** reused traversal functions to reduce row, column, and diagonal win-check
  duplication.
- **V8:** introduced `GameInfo` as an initial richer result for fork analysis.

V8's fork API is exploratory rather than complete. It may report incorrect
forks because candidate occupied cells and copied states are not consistently
handled, and `GameInfo` does not yet expose accessors or a reliable fork contract.

## Current structure

```text
src/main/java/
├── App.java
├── api/
│   ├── AIEngine.java
│   ├── GameEngine.java
│   └── RuleEngine.java
├── boards/
│   └── TikTokToeBoard.java
└── game/
    ├── Board.java
    ├── Cell.java
    ├── GameInfo.java
    ├── GameState.java
    ├── Move.java
    └── Player.java

src/test/java/
└── GamePlayTest.java
```

## Design patterns and techniques used

DRY is a design principle, not a design pattern. The items below distinguish formal
or partial patterns from reusable coding techniques.

| Pattern or technique | Location | Current status |
| --- | --- | --- |
| **Prototype-style copying** | `Board.copy()`, `TikTokToeBoard.copy()`, AI simulation | Used for isolated what-if board states. It is not a prototype registry or generic clone framework. |
| **Simple factory-like creation** | `GameEngine.start(String)` | A conditional constructs the selected board. It is not a configurable Factory Method and still edits for new games. |
| **Interface-based polymorphism** | `Board` and `TikTokToeBoard` | The shared interface is a start, but engines still use concrete-board checks. |
| **Composition root** | `App` | Wires engines and console input; composition root is an architectural role rather than a GoF pattern. |
| **DRY** | `RuleEngine.outerTraversal/traverse`; repeated AI candidate simulation | Shared mechanics reduce duplication, while coordinate mappings remain explicit. DRY is a principle, not a pattern. |

AI policies are methods in one `AIEngine`; therefore the **Strategy pattern is not
yet implemented**. `GameState` and `GameInfo` are result data, not the GoF State
pattern.

## SOLID principles used so far

| Principle | Current evidence | Remaining gap |
| --- | --- | --- |
| **S - Single Responsibility** | Partially: game creation/moves, rules, AI, board storage, and application flow are separate. | `AIEngine` combines multiple policies; `App` owns console flow; `RuleEngine` now also performs fork exploration. |
| **O - Open/Closed** | `Board` introduces shared move/copy operations. | Concrete `instanceof` checks and fixed 3×3 rules require changes for new games or boards. |
| **L - Liskov Substitution** | A common `Board` interface exists. | Only one implementation exists and callers still assume Tic-Tac-Toe, so substitutability is not proven. |
| **I - Interface Segregation** | `Board` is small: move and copy operations. | New game clients may need other operations, and current cohesion should be reconsidered. |
| **D - Dependency Inversion** | Code uses `Board` for move/copy operations. | Engines construct/cast concrete types and rule/AI abstractions are not injected. |

The clearest SOLID progress is partial **Single Responsibility** separation. The
other principles are design goals rather than fully achieved guarantees.

## Rules and AI

`RuleEngine.getState` shares line traversal across rows, columns, and diagonals.
It checks four directions and a full-board draw using fixed 3×3 coordinates.

`AIEngine`:

- chooses a basic available move early;
- searches for an immediate win or defensive block using board copies; and
- falls back to the first available cell.

This is fixed AI behavior, not interchangeable strategy implementations.

`RuleEngine.getInfo` is an exploratory fork-analysis API. It currently has known
state-copy and occupied-move risks and should not be treated as a correct fork
detector yet.

## Tests

`GamePlayTest` uses JUnit 4 and explicit coordinate sequences to test:

- row win;
- column win;
- main-diagonal win;
- reverse-diagonal win; and
- a selected computer win.

It does not yet cover draw rules, invalid moves, bounds, full turn-order behavior,
or reliable fork detection.

## Current limitations

- game selection remains string/conditional and concrete;
- rule and AI code remain Tic-Tac-Toe-specific;
- board dimensions and win checks are fixed at 3×3;
- move validation is incomplete;
- `GameInfo` lacks accessors and its fork search is not reliable;
- `GameState`/`GameInfo` are mutable/string-based in important fields;
- Strategy and full factory abstractions are not implemented;
- turn order is coordinated by `App` and tests rather than a game-session object.

## Maven and JUnit

```bash
mvn compile
mvn test
```

Production sources are under `src/main/java/`; tests are under `src/test/java/`.

## Next design directions

- make fork detection operate from each candidate copy and only on empty cells;
- add accessors or typed fields to `GameInfo`;
- introduce typed outcomes and result objects;
- introduce an AI strategy interface;
- inject game/rule implementations instead of concrete checks;
- validate coordinates and occupied moves consistently;
- add draw, bounds, invalid-move, turn-order, and fork tests;
- add another game to verify substitutability.
