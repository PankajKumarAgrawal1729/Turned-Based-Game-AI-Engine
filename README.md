# Turn-Based Game AI Engine

This project is a hands-on learning journey in Low-Level Design (LLD). It explores
how a turn-based game engine can evolve from a tightly coupled prototype into a
set of clearer responsibilities that could support different games and AI players.
Tic-Tac-Toe is the first example game.

## The journey so far

### V1 - Put the problem into code

V1 combined the board, player, move, result, setup, and completion logic together.
It showed that a small game quickly mixes responsibilities and that code can become
difficult to extend or test.

### V2 - Introduce package boundaries

V2 separated shared game concepts, the Tic-Tac-Toe board, and engine operations
into `game`, `boards`, and `api` packages. This improved readability but did not
automatically create extensibility.

### V3 - Connect the game model

V3 introduced `Cell`, board access operations, player symbols, and move data.
It showed that domain types need meaningful state and validation.

### V4 - Create a playable console loop

V4 added a complete human-versus-computer console loop, board rendering, and a
first AI that chooses the first empty cell.

### V5 - Separate engine, rules, and AI

V5 separates major responsibilities:

```text
App
├── GameEngine  -> creates a game and applies moves
├── RuleEngine  -> calculates game state
└── AIEngine    -> suggests the next move
```

The current package layout is:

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

V5 improvements include rule separation, AI separation, an abstract `Board.move`
contract, a move containing both `Cell` and `Player`, and a `GameState` used by the
console loop.

### V6 - Verify game outcomes with tests

V6 adds a JUnit 4 test class that drives the game with explicit coordinates rather
than reading from the console. A shared helper alternates each supplied human move
with the current first-empty-cell AI, then checks the terminal game state.

The tests cover:

- Human wins by row, column, main diagonal, and reverse diagonal.
- A computer win produced by the current AI strategy.

**V6 lesson:** tests make the rules and turn interaction repeatable, and they catch
regressions without requiring manual console play. These tests verify selected
outcomes; they do not yet cover draws, invalid moves, input errors, or broader
turn-order rules.

## What we are learning

1. Separate responsibilities before they become hidden dependencies.
2. Organization is not the same as extensibility.
3. Moves should contain their coordinate and acting player.
4. Rules and AI decisions should be separate from move execution.
5. Board operations and coordinates need validation.
6. Game selection should use factories or registries rather than string branches.
7. Test wins, draws, invalid moves, turn order, and AI choices independently.
8. A deterministic test helper can verify a whole game scenario, while unit-level
   tests are still needed to isolate individual rules and behaviors.

## Current limitations

- `GameEngine.start` uses a hard-coded `"TikTokToe"` name.
- `RuleEngine` and `AIEngine` depend on the concrete Tic-Tac-Toe board.
- Board and win rules remain fixed at 3×3.
- `TikTokToeBoard` does not reject occupied or out-of-bounds moves.
- `Move` does not validate whether it is legal for the current board or turn.
- Human input does not handle invalid or non-numeric values.
- `GameState` is mutable and uses `"-"` as a draw sentinel.
- Turn order is implicit in `App` and the test helper rather than enforced by a
  game-session object.
- The current tests cover four human win patterns and one AI win, but not draws,
  invalid moves, full-board edge cases, or input failures.

## Maven and JUnit

The project is configured with Maven and JUnit 4.13.2:

```bash
mvn compile
mvn test
```

Production sources are under `src/main/java/`, and tests are under
`src/test/java/`. Generated Maven output and Java class files are ignored.
