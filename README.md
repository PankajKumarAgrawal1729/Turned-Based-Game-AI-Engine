# Turn-Based Game AI Engine

This project is a hands-on learning journey in Low-Level Design (LLD). The
long-term goal is to explore how a reusable engine could support different
turn-based games and AI players. The repository grows by version, showing which
parts improve and which limitations remain visible.

Tic-Tac-Toe is the first example game. V4 is the first version that has a complete
console interaction loop, although it is still a prototype rather than a reusable
game engine.

## The journey so far

### V1 — Start with the problem

V1 combined the board, player, move, and game-result concepts with an initial
Tic-Tac-Toe completion algorithm in one source file.

It made the first design lesson visible:

- Setup, move handling, and completion rules were mixed together.
- The engine knew the concrete Tic-Tac-Toe board.
- The board used a fixed 3×3 string array.
- `Player` and `Move` had no useful state.
- There was no game loop, user input, turn management, or AI.
- Win and empty-cell checks were not robust.

**V1 lesson:** a prototype makes a problem concrete, but placing every
responsibility together makes behavior difficult to extend and test.

### V2 — Organize the code

V2 separated the classes into files and introduced package boundaries:

```text
src/
├── api/
├── boards/
└── game/
```

Engine operations moved to `api`, shared concepts moved to `game`, and
Tic-Tac-Toe moved to `boards`. `TikTokToeBoard` also began to inherit from
`Board`.

**V2 lesson:** files and packages improve organization, but organization alone
does not create extensibility. The engine still needed a useful board contract,
and concrete game rules were not separated from engine orchestration.

### V3 — Connect the first data and operations

V3 made the game model more concrete:

- `GameEngine.start(String type)` could create a Tic-Tac-Toe board.
- `TikTokToeBoard` gained `getCell` and `setCell` operations.
- `Cell` represented a row and column.
- `Player` stored a symbol.
- `Move` began carrying a coordinate.
- `GameResult` gained accessors and readable output.

**V3 lesson:** introducing domain data connects the classes, but it creates new
questions. Who validates coordinates? Does a move belong to an instance or a
shared field? Which parts are engine responsibilities and which belong to the
game?

### V4 — Play a complete turn loop

V4 is the first version that demonstrates the basic game lifecycle in the
console:

1. The application creates a `GameEngine`.
2. The engine creates a Tic-Tac-Toe board.
3. The player enters a row and column.
4. The human move is applied as `X`.
5. The board is displayed.
6. The engine checks whether the game is complete.
7. If play continues, the computer receives a move suggestion.
8. The computer move is applied as `O`.
9. The loop repeats until there is a winner or draw.

V4 also introduced several practical improvements:

- **Playable console flow:** [App.java](/Users/pankaj-13162/TurnedBasedGameAIEngine/TurnedBasedGameAIEngine/src/App.java)
  now alternates human and computer turns.
- **Move construction:** [Move.java](/Users/pankaj-13162/TurnedBasedGameAIEngine/TurnedBasedGameAIEngine/src/game/Move.java)
  accepts a `Cell` in its constructor.
- **Board access:** [TikTokToeBoard.java](/Users/pankaj-13162/TurnedBasedGameAIEngine/TurnedBasedGameAIEngine/src/boards/TikTokToeBoard.java)
  supports reading and updating coordinates.
- **Board display:** `toString()` prints the current grid for the console loop.
- **A first AI hook:** `suggestMove` searches from the first row and column and
  chooses the first empty Tic-Tac-Toe cell.
- **Safer completion checks:** V4 avoids comparing a null first cell in the row,
  column, and diagonal scans and returns `colComplete` for the column branch.
- **Game-result output:** `GameResult` exposes `isOver`, `getWinner`, and
  `toString`, allowing the console loop to stop and print an outcome.

**V4 lesson:** a visible end-to-end flow makes the missing abstractions easier
to understand. The code can now play, but the game is still controlled through
concrete types, fixed board dimensions, and local validation choices.

## What we are learning across versions

1. **Start from behavior.** A concrete game reveals the concepts the engine needs.
2. **Separate responsibilities deliberately.** Board state, rules, turn
   orchestration, player behavior, and AI decisions should have clear owners.
3. **Organization is not extensibility.** Packages and files are useful, but
   interfaces and game-specific implementations determine whether another game can
   fit the engine.
4. **Model moves explicitly.** A move needs stable, instance-owned coordinate
   data and validation.
5. **Validate at the board boundary.** Bounds and occupied-cell checks should
   prevent an engine or player from corrupting board state.
6. **Keep AI replaceable.** The first empty-cell AI is a strategy for learning,
   not a permanent engine implementation.
7. **Separate game rules from the engine.** Win, draw, legal moves, and next
   turns should ideally come from the game rather than `GameEngine`.
8. **Test the lifecycle.** Turn order, invalid input, wins, draws, full boards,
   and legal moves need repeatable tests.

## Current structure

```text
src/
├── App.java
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

## Current status and known limitations

- V4 plays a basic Tic-Tac-Toe console loop and compiles successfully.
- Human input is not validated; wrong types, missing values, or coordinates outside
  the board can cause input or runtime exceptions.
- A human move can overwrite an existing cell because move validation is missing.
- `Move.cell` is still declared `static`, although the constructor assigns it. This
  allows moves to share and overwrite a single coordinate.
- `setCell` does not reject out-of-bounds coordinates or occupied cells.
- `suggestMove` is a first-empty-cell strategy, not a tactical or optimal AI.
- `GameEngine` still checks for `TikTokToeBoard` directly and contains
  Tic-Tac-Toe-specific completion logic.
- Board dimensions and win patterns remain fixed at 3×3.
- `GameEngine.start` chooses a game through a hard-coded string name.
- `Board` has no shared contract for moves, board state, or completion rules.
- `Player` is currently only a mark holder; it has no identity or strategy object.
- `GameResult` is mutable and uses `"-"` as the draw/no-winner sentinel.
- The loop recreates human and computer `Player` objects repeatedly.
- There is no automated test suite and no AI abstraction interface.

These limitations are part of the learning path. V4 demonstrates how a game can
become playable before resolving the engine-level design concerns.

## Next design directions

Future versions could improve the engine by:

- Making `Move.cell` a private instance field with constructor validation.
- Defining immutable or strongly typed coordinates and game outcomes.
- Rejecting occupied cells and coordinates outside board bounds.
- Moving turn order and move validation into a dedicated game lifecycle.
- Extracting win and draw rules behind a game/rule interface.
- Defining board operations in `Board` instead of casting to a concrete board.
- Replacing string-based game selection with a registry or factory.
- Introducing a `PlayerStrategy` interface for human and AI players.
- Replacing the first-empty AI with a minimax or heuristic strategy.
- Adding a second game to verify whether the architecture is reusable.
- Adding tests for wins, draws, invalid moves, turn order, and AI moves.

The central question for V5 and later is: **can the engine orchestrate a game
without knowing the details of that specific board and win rules?**
