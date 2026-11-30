# Turn-Based Game AI Engine — V1

This project is a learning prototype for exploring how to build an engine that can
support turn-based games and AI players. V1 intentionally keeps the implementation
small and loosely structured so its limitations are visible before introducing
Low-Level Design (LLD).

## What V1 currently contains

- A minimal `Board`, `Player`, `Move`, and `GameResult` model.
- A `TikTokToeBoard` with a fixed 3×3 grid.
- A partial `isComplete` implementation for Tic-Tac-Toe.

The application entry point and move handling are unfinished. There is no playable
game loop or AI implementation yet. The code is being kept as-is for this learning
stage; comments in `src/App.java` call out design and implementation concerns.

## Difficulties visible in this version

- **Game-specific coupling:** `App` checks for a concrete board type and contains its
  win/draw rules. Supporting another game would require adding more game-specific
  logic to the same class.
- **Mixed responsibilities:** setup and completion checking are in `App`, while
  `move` has no implementation. It is not clear which component should validate
  moves, update a board, or manage turns.
- **Weak domain model:** `Move` and `Player` carry no data, and board cells are
  mutable strings. The model cannot express legal moves or player identity.
- **Incomplete game lifecycle:** there is no turn progression, game loop, input
  handling, or AI decision-making.
- **Difficult extension and testing:** fixed board dimensions and direct access to
  internal cells make it harder to reuse rules or test components independently.

These are examples of the kinds of problems that better separation of game rules,
board state, players, and turn orchestration can address in a later design.

## Known issues in V1

- `start()` returns a plain `Board`, not a `TikTokToeBoard`.
- `move()` and `main()` are empty, so the game cannot currently be played.
- The diagonal checks can dereference empty (`null`) cells.
- The completion logic is tied to a 3×3 board and a specific concrete type.
- The column-win branch returns the row-check variable rather than its own
  completion variable.
- `Player`, `Move`, and `GameResult` do not yet provide a complete or strongly typed
  game model.
