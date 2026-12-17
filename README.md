# Turn-Based Game AI Engine

This project is a hands-on learning journey in Low-Level Design (LLD). It explores
how a turn-based game engine can evolve from a tightly coupled prototype toward
clearer responsibilities, reusable rules, and configurable AI players. Tic-Tac-Toe
is the first example game.

## The journey so far

### V1 - Put the problem into code

V1 combined the board, player, move, result, setup, and completion logic. It showed
how quickly responsibilities become tangled in even a small game and why that
makes behavior harder to extend and test.

### V2 - Introduce package boundaries

V2 separated shared game concepts, the Tic-Tac-Toe board, and engine operations
into `game`, `boards`, and `api` packages. This improved readability, but packages
alone did not create extensibility.

### V3 - Connect the game model

V3 introduced `Cell`, board access operations, player symbols, and move data. It
showed that domain objects need meaningful state and that move validation has to
be considered.

### V4 - Create a playable console loop

V4 added a human-versus-computer console loop, board rendering, and an initial AI
that chose an available move.

### V5 - Separate engine, rules, and AI

V5 gave game creation and move dispatch, outcome evaluation, and move suggestion
separate homes in `GameEngine`, `RuleEngine`, and `AIEngine`. It also introduced a
shared `Board` interface and `GameState`.

### V6 - Simulate AI choices and test outcomes

The AI now looks for a winning move, then a defensive block, before falling back to
an available cell. To evaluate candidates without changing the live game, the AI
uses `Board.copy()` and tests each hypothetical move on a copied board.

This is **Prototype-style copying**: an existing board creates another board with
equivalent state. It is currently a direct `copy()` operation, not a prototype
registry or a general object-creation framework.

JUnit tests use explicit move sequences to verify human row, column, main-diagonal,
and reverse-diagonal wins, plus a computer win. They avoid depending on console
input, making the tested scenarios repeatable.

**Learning so far:** separate responsibilities and testable board copies make it
easier to reason about rule evaluation and AI experiments. The game is still
Tic-Tac-Toe-specific, so these steps are not yet a general multi-game engine.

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
    ├── GameState.java
    ├── Move.java
    └── Player.java

src/test/java/
└── GamePlayTest.java
```

## Patterns and design techniques used

These are descriptions of what the current code demonstrates. Some are partial
learning steps rather than complete pattern implementations.

| Pattern or technique | Where it appears | What it means here |
| --- | --- | --- |
| **Prototype-style copying** | `Board.copy()`, `TikTokToeBoard.copy()`, used by `AIEngine` | The current board creates an independent copy so the AI can try hypothetical moves. There is no prototype registry or generic clone framework. |
| **Simple factory-like creation** | `GameEngine.start(String)` | A conditional creates the selected board. This is not a configurable Factory Method; it still names and constructs `TikTokToeBoard` directly. |
| **Interface-based polymorphism** | `Board` and `TikTokToeBoard` | The shared interface defines `move` and `copy`, but engines still check for the concrete board type. |
| **Composition root** | `App` | The application wires the engine, rules, and AI together. This is a useful architectural role, not a GoF pattern implementation. |

`AIEngine` has basic, winning, and blocking move logic, but the **Strategy pattern
is not implemented yet**: these policies are methods inside one concrete class,
not interchangeable implementations behind a strategy interface. `GameState` is
result data; it is not the GoF State pattern.

## SOLID principles so far

| Principle | Current application | Current gap |
| --- | --- | --- |
| **S - Single Responsibility** | Partially applied: game operations, rule checking, and AI move selection are separate classes. | `AIEngine` still combines multiple AI policies and board-specific handling; `App` still owns console interaction. |
| **O - Open/Closed** | `Board` starts to abstract board operations. | Adding another game requires edits to engines because they branch on concrete board types and fixed rules. |
| **L - Liskov Substitution** | A common `Board` interface exists. | There is only one implementation, and clients still assume `TikTokToeBoard`; substitutability has not been demonstrated. |
| **I - Interface Segregation** | `Board` is a small interface with `move` and `copy`. | More games and clients are needed to prove that this contract stays cohesive. |
| **D - Dependency Inversion** | Some operations use the `Board` abstraction. | High-level engines still construct or cast to concrete classes; rule and AI abstractions are not injected. |

The clearest SOLID progress is **partial Single Responsibility separation**. The
other principles are useful design goals, but the current implementation does not
fully satisfy them.

## What we are learning

1. A working prototype helps reveal responsibilities before designing abstractions.
2. Package organization improves navigation but does not guarantee extensibility.
3. Moves should carry their coordinate and acting player.
4. Rules and AI decisions should be separated from move execution.
5. Board copies support safe what-if evaluation when mutable state is copied
   independently.
6. Patterns should solve a real design problem; using a `copy()` method alone does
   not make an entire system a reusable Prototype framework.
7. Tests should cover wins, draws, invalid moves, turn order, and AI decisions.

## Current limitations

- `GameEngine.start` uses a hard-coded game name and constructs a concrete board.
- `GameEngine`, `RuleEngine`, and `AIEngine` still depend on `TikTokToeBoard`.
- Board state, win conditions, and AI scanning assume a 3×3 grid.
- Occupied-cell moves are rejected, but coordinate bounds and symbols are not
  comprehensively validated.
- `Move`, `Cell`, and `GameState` are mutable and have limited validation.
- `GameState` uses `"-"` as a draw/no-winner sentinel.
- AI policies cannot be swapped independently through a Strategy interface.
- Turn order remains coordinated by `App`, not a game-session abstraction.
- Current tests cover selected win scenarios but not draws, invalid moves,
  out-of-range coordinates, or broader turn-order rules.

## Maven and JUnit

The project uses Maven and JUnit 4.13.2:

```bash
mvn compile
mvn test
```

Production sources are in `src/main/java/`; tests are in `src/test/java/`.
Generated Maven output and `.class` files are ignored.

## Possible next steps

- Inject a game factory and rule implementation instead of using concrete checks.
- Define a Strategy interface for interchangeable AI policies.
- Strengthen the board contract and validate moves and coordinates.
- Model outcomes with typed values rather than strings and sentinels.
- Add draw, invalid-move, bounds, and turn-order tests.
- Add another game to verify whether the abstractions actually support extension.
