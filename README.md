# Turn-Based Game AI Engine

This project is a practical learning journey in Low-Level Design (LLD). The
long-term goal is to explore how one engine could support different turn-based
games and AI players. Each version starts from what the previous version taught
us, rather than pretending the first design is already complete.

Tic-Tac-Toe is the example game. V3 is still an early prototype: it compiles, but
the game is not yet robust or fully playable.

## The journey so far

### V1 — Start with a working idea

V1 placed the game concepts and most logic in one source file. It introduced
simple `Board`, `Player`, `Move`, and `GameResult` types and an initial attempt at
checking Tic-Tac-Toe completion.

Keeping the first version small made it easier to get started, while also showing
how quickly responsibilities became tangled:

- Setup, move handling, and end-state rules were placed in one class.
- The engine knew the concrete Tic-Tac-Toe board representation.
- The board used a fixed 3×3 array of strings.
- `Player` and `Move` had no useful data.
- There was no complete game loop, turn management, input handling, or AI.
- The completion checks had correctness and empty-cell edge cases.

**What V1 taught us:** a small prototype is a useful way to discover the problem,
but putting everything together makes extension and isolated testing harder.

### V2 — Organize concepts into packages

V2 moved the types into separate source files and grouped them by role:

```text
src/
├── api/
│   └── GameEngine.java
├── boards/
│   └── TikTokToeBoard.java
└── game/
    ├── Board.java
    ├── GameResult.java
    ├── Move.java
    └── Player.java
```

This made the boundaries between engine operations, shared game concepts, and
the Tic-Tac-Toe board easier to see. `TikTokToeBoard` also became a subclass of
the shared `Board` type.

**What V2 taught us:** separating files and packages improves readability and
gives concepts a home, but it does not automatically make the engine extensible.
The base types still need useful contracts, and the engine still contained
game-specific rules. V2 also exposed a package-access problem: the engine needed
to read board cells but the board did not yet provide an accessor.

### V3 — Connect the first game operations

V3 builds on the package structure and adds a few concrete links between the
engine and Tic-Tac-Toe:

- `GameEngine.start(String type)` can select and create a
  `TikTokToeBoard` for the supported game name.
- `TikTokToeBoard` now provides `getCell` and `setCell` methods, allowing code
  outside the `boards` package to read and update cells.
- A `Cell` type represents a row and column as one coordinate object.
- `Player` now stores a symbol, which the engine passes to the board when applying
  a move.
- `GameEngine.move` now connects a `Move`, a `Player`, and the selected board in
  an initial move-application flow.

The current package layout is:

```text
src/
├── api/
│   └── GameEngine.java
├── boards/
│   └── TikTokToeBoard.java
└── game/
    ├── Board.java
    ├── Cell.java
    ├── GameResult.java
    ├── Move.java
    └── Player.java
```

**What V3 taught us:** adding methods and data makes the model more connected,
but those connections expose new design questions. Where should validation live?
Should a move own its coordinate? How should the engine work with multiple board
types without knowing each concrete class?

## What we are learning across versions

1. **Start from behavior.** A concrete game helps reveal the concepts an engine
   needs.
2. **Separate responsibilities deliberately.** Board state, game rules, turn
   orchestration, player behavior, and AI decisions are related but do not have to
   belong to one class.
3. **Organization is not the same as extensibility.** Packages make code easier
   to navigate; contracts and substitutable game-specific rules are needed to
   support other games.
4. **Give domain types real meaning.** Moves, players, cells, and outcomes should
   represent valid game concepts rather than simply wrap primitive values.
5. **Make correctness part of the design.** Legal moves, empty cells, bounds,
   wins, draws, and turn order all need explicit handling and tests.
6. **Keep the design testable.** Separating state, rules, and orchestration makes
   it easier to test behavior without relying on a full game session.
7. **Add AI on top of clear game contracts.** An AI needs to inspect a state and
   choose a legal move; that strategy boundary has not been introduced yet.

## Current status and known limitations

- The source currently compiles, but a normal move is not yet safe: `Move.cell`
  is static and is never initialized, so it is shared by all moves and is `null`
  by default. `GameEngine.move` can therefore pass `null` to `setCell`, which
  dereferences the cell.
- `GameEngine.move` does not validate coordinates, prevent overwriting occupied
  cells, or manage turns.
- `GameEngine.start` uses a hard-coded string name and constructs the concrete
  board itself. Unsupported names throw an `IllegalArgumentException` without a
  helpful message; a null name causes a `NullPointerException`.
- `GameEngine` still uses a concrete type check and cast. `Board` has no shared
  operations, so adding another game would require changing engine code.
- `isComplete` remains Tic-Tac-Toe-specific and assumes a 3×3 board.
- The row, column, and diagonal scans can call `equals` on a null cell. The
  column-win branch returns `rowComplete` instead of `colComplete`.
- `Cell` does not check coordinate bounds, and the board does not validate cells
  or symbols before updating its mutable string array.
- `Player` has a symbol, but no identity, turn ownership, or human/AI behavior.
- `GameResult` remains mutable, uses package-visible fields, and represents the
  winner as a string.
- There is no game loop, user input, AI strategy, or automated test suite.

These are learning observations about the current implementation, not features
that V3 has already solved.

## Possible next steps

Future versions could explore:

- Making each `Move` own an initialized, immutable coordinate.
- Validating a move and board state before applying it.
- Defining useful board and game-rule contracts so the engine can avoid concrete
  board checks.
- Separating game selection and game-specific win/draw rules from orchestration.
- Modeling game outcomes and player types more explicitly.
- Adding turn management, a playable loop, and tests for edge cases.
- Introducing an AI strategy that can choose among legal moves.
- Adding a second game to test whether the design can be extended without
  rewriting the engine.

The guiding question for each version is: **what becomes easier, and what new
trade-offs appear, as the design evolves?**
