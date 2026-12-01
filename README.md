# Turn-Based Game AI Engine

This repository is a hands-on learning journey in Low-Level Design (LLD). The
long-term idea is to explore how a game engine might support different turn-based
games and AI players. Instead of starting with a large design, the project grows
version by version: first making a simple prototype, then learning from its
limitations and improving the structure.

Tic-Tac-Toe is the example game. The current code is an early learning prototype,
not a complete or playable game engine.

## The journey so far

### V1 — Start with the problem

V1 put the game concepts and most of the logic together in one source file. It
introduced simple types for a board, player, move, and game result, plus an
initial attempt at checking whether a Tic-Tac-Toe game had ended.

Starting simply helped make the first problem concrete: even a small game has
several responsibilities. The prototype also made the costs of mixing those
responsibilities visible:

- The engine logic knew the specific Tic-Tac-Toe board representation.
- Setup, move handling, and completion checking were grouped together.
- The board used a fixed 3×3 array of strings.
- `Player` and `Move` had no meaningful data or behavior.
- There was no complete game loop, turn management, input handling, or AI.
- The completion-checking logic had correctness and empty-cell edge cases.

**V1 lesson:** getting a first version on the screen is useful, but a design that
works for one small example may be difficult to extend, test, or reason about.

### V2 — Give the code some structure

V2 takes an initial step toward organization by moving concepts into separate
packages and source files:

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

The changes in V2 include:

- **Separation into files:** each main type now has its own Java source file,
  instead of being declared together in the V1 application file.
- **Grouping by role:** engine operations are in `api`, the concrete Tic-Tac-Toe
  board is in `boards`, and shared game concepts are in `game`.
- **A first shared type:** `TikTokToeBoard` extends `Board`, beginning to express
  the idea that a game-specific board is a kind of board.
- **More visible boundaries:** package separation makes it easier to see which
  code belongs to engine operations, general game concepts, and one specific game.
- **Comments that capture design questions:** the source comments call out
  remaining coupling, missing behavior, and places where the model needs to grow.

**V2 lesson:** splitting code into packages and files improves organization and
makes responsibilities easier to discuss. It does not, by itself, create a
reusable design. The base types still need useful contracts, and the engine still
contains game-specific rules.

## What we are learning

This project is intended to show the process of evolving a design, not just the
final class diagram. So far, the journey highlights:

1. **Start from behavior.** A small game provides a concrete way to discover the
   concepts an engine needs.
2. **Notice responsibility boundaries.** Board state, game rules, turn
   orchestration, players, and AI decisions are related but are not necessarily
   the responsibility of one class.
3. **Distinguish organization from extensibility.** Separate files and packages
   help readability, but support for new games requires appropriate abstractions
   and game-specific implementations.
4. **Model the domain explicitly.** Moves, players, game outcomes, and board
   operations need meaningful types and rules if the engine is to validate and
   apply actions reliably.
5. **Treat correctness as part of design.** Null handling, legal moves, win/draw
   detection, and turn order need to be testable—not just present in an algorithm.
6. **Keep the design testable.** Separating rules and state behind clear APIs can
   make game behavior easier to test without tying every test to the whole engine.
7. **Add AI after the game model is clear.** An AI needs a way to inspect a game
   state and choose a legal move; those contracts are not present yet.

## Current status and known limitations

V2 is a structural step, not a finished implementation:

- `GameEngine.start()` returns a plain `Board` rather than creating a
  `TikTokToeBoard`.
- `GameEngine.move()` is empty. Moves are not validated or applied, turns do not
  advance, and there is no playable game loop.
- `GameEngine.isComplete()` contains Tic-Tac-Toe rules directly and assumes a
  fixed 3×3 board. Adding another game would require changing the engine.
- `GameEngine` calls `TikTokToeBoard.getCell(...)`, but that method does not
  currently exist. The board's `cells` field is package-private, so it cannot be
  accessed directly from `api`.
- As a result, **the current V2 Java sources do not compile** until the board and
  engine agree on an access method or contract.
- The diagonal checks can compare empty cells, and the column-win branch returns
  `rowComplete` instead of `colComplete`.
- `Move` and `Player` are empty types. `GameResult` has package-visible fields and
  represents the winner as a string.
- There is no AI strategy, human input, or automated test suite yet.

These are intentional learning notes, not claims that the current version already
solves these problems.

## Where the learning can go next

Possible future steps, to be considered as the project evolves:

- Define what operations a board must support, including safe state access and
  applying a legal move.
- Separate game rules from engine orchestration so different games can provide
  their own rules.
- Represent moves, players, and outcomes with explicit data and stronger types.
- Add turn management and a complete game lifecycle.
- Add tests for legal moves, win conditions, draws, and edge cases.
- Introduce an AI strategy contract that can choose from legal moves.
- Add a second game to test whether the design is genuinely reusable.

The key question for each version is not only “does it work for Tic-Tac-Toe?” but
also “what becomes difficult when we add another game, player type, or AI?”
