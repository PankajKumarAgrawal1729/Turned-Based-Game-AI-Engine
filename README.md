# Turn-Based Game AI Engine

This repository is a Low-Level Design (LLD) learning project based on Tic-Tac-Toe.
It evolves from one tightly coupled prototype toward separate board, move, rule,
AI, game-result, and application responsibilities.

## Version journey

- **V1:** setup, move, board, and completion logic in one place.
- **V2:** package boundaries and separate source files.
- **V3:** `Cell`, `Move`, player symbols, and board access.
- **V4:** human-versus-computer console play.
- **V5:** separate `GameEngine`, `RuleEngine`, and `AIEngine`.
- **V6:** tactical AI and board-copy simulation.
- **V7:** reusable row/column/diagonal traversal and DRY rule checks.
- **V8:** initial `GameInfo` and fork-analysis exploration.
- **Current:** `RuleEngine` registers rule functions in a board-type map, allowing
  completion rules to be executed as a set rather than only from one inlined method.

The fork API is exploratory and may be unreliable: candidates can include occupied
cells, copied states are not consistently used, and `GameInfo` lacks accessors.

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

## Patterns and design techniques used

DRY is a design principle, not a design pattern.

| Pattern or technique | Location | Current status |
| --- | --- | --- |
| **Prototype-style copying** | `Board.copy()`, `TikTokToeBoard.copy()`, AI and fork simulations | Creates independent what-if states. It is not a generic prototype registry/framework. |
| **Rule/strategy-like function objects** | `Rule<T>` and `RuleEngine.ruleMap` | Each rule wraps a board function that evaluates game state. This is a small Strategy/Command-inspired structure, not a fully general rule engine. |
| **Registry-like rule lookup** | `ruleMap` keyed by board class name | Registers and executes groups of rules for a board type. It is an introductory registry, not a configurable plugin system. |
| **Builder** | `GameInfoBuilder` and `GameInfo` | A fluent builder assembles optional result fields and constructs `GameInfo`. It is a partial/simple Builder rather than a validated immutable domain model. |
| **Simple factory-like creation** | `GameEngine.start(String)` | String/conditional construction of `TikTokToeBoard`; not a configurable Factory Method or abstract factory. |
| **Interface-based polymorphism** | `Board` and `TikTokToeBoard` | A shared interface exists, but engines still use concrete Tic-Tac-Toe checks. |
| **Composition root** | `App` | Wires console input and engines together; an architectural role, not a GoF pattern implementation. |
| **DRY** | `outerTraversal`, `traverse`, AI candidate loops | Shares traversal/simulation mechanics; coordinate mappings remain explicit. |

AI policies are private methods in `AIEngine`, so the **Strategy pattern is not yet
fully implemented**. Rule objects are closer to interchangeable function/strategy
objects, but no shared rule interface or dependency injection framework is present.
`GameState` and `GameInfo` are result data, not the GoF State pattern.

The latest result-construction step also uses a **Builder pattern**: named fluent
methods make `isOver`, `winner`, `hasFork`, `player`, and `numberOfMoves` easier
to assemble. It is not yet complete Builder design because `GameInfo` is not
validated or immutable.

## SOLID principles used so far

| Principle | Current evidence | Remaining gap |
| --- | --- | --- |
| **S - Single Responsibility** | Partial separation of game setup/moves, rules, AI, board storage, and console application. | `AIEngine` combines several policies, `RuleEngine` combines rules and fork exploration, and `App` owns console flow. |
| **O - Open/Closed** | Rules can be added to a board-keyed list and `Board` abstracts move/copy operations. | Concrete `instanceof` checks and fixed 3×3 implementations still require edits for another game. |
| **L - Liskov Substitution** | `Board` provides a common move/copy contract. | Only one implementation exists and callers still assume Tic-Tac-Toe. |
| **I - Interface Segregation** | `Board` is small (move/copy). | Future games may need operations that do not fit the same interface. |
| **D - Dependency Inversion** | AI/rule code can receive `Board` abstractions for copying/simulation. | Concrete boards are constructed/cast by high-level engines and rule/AI abstractions are not injected. |

The strongest SOLID progress is partial **Single Responsibility** and an emerging
**Open/Closed** attempt through rule registration. Other principles are goals rather
than fully demonstrated guarantees.

## Rules and fork analysis

`RuleEngine` stores a map of board type names to `Rule<TikTokToeBoard>` objects.
Constructor registration includes:

- row,
- column,
- main diagonal,
- reverse diagonal, and
- draw-state rules.

`getState` iterates the registered rules and returns the first terminal state.

`getInfo` is an initial fork-analysis API using copies and candidate moves. It is
not reliable yet because occupied coordinates are not filtered and simulated states
are not consistently the basis of win checks.

## Tests

`GamePlayTest` uses JUnit 4 and explicit coordinates to test row, column, both
diagonal wins, and a selected computer win. It does not yet cover draws, invalid
moves, bounds, complete turn order, or fork detection.

## Current limitations

- game selection is string/conditional and concrete;
- rule/AI code is Tic-Tac-Toe-specific;
- board and win checks remain fixed at 3×3;
- move validation is incomplete;
- `GameInfo` has no accessors and fork search is unreliable;
- `GameState`/`GameInfo` use mutable/string/sentinel fields;
- Strategy and factory abstractions are not complete;
- turn order is coordinated outside a game-session object.

## Maven and JUnit

```bash
mvn compile
mvn test
```

## Next steps

- make fork search operate on independent valid candidate copies;
- add accessors and typed fields to `GameInfo`;
- extract rule and AI interfaces;
- introduce game/AI registries or factories;
- validate coordinates and occupied moves;
- add draw, bounds, invalid-move, turn-order, and fork tests;
- add another game to test substitution and rule registration.
