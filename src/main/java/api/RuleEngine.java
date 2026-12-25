package api;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;

import boards.TikTokToeBoard;
import game.Board;
import game.Cell;
import game.GameInfo;
import game.GameInfoBuilder;
import game.GameState;
import game.Move;
import game.Player;

public class RuleEngine {

    // A registry-like map keeps each board type's rules together. Each Tic-Tac-Toe
    // entry is a small rule function, so getState can execute the set in order.
    // This is a learning step toward pluggable rule sets, not yet a generic engine.
    Map<String, List<Rule<TikTokToeBoard>>> ruleMap = new HashMap<>();

    public RuleEngine() {
        // Rules are registered here rather than hard-coded directly inside getState.
        // Registration could later move to game configuration or a factory.
        String key = TikTokToeBoard.class.getName();
        ruleMap.put(key, new ArrayList<>());
        ruleMap.get(key).add(new Rule<>(board -> outerTraversal((i, j) -> board.getSymbol(i, j))));
        ruleMap.get(key).add(new Rule<>(board -> outerTraversal((i, j) -> board.getSymbol(j, i))));
        ruleMap.get(key).add(new Rule<>(board -> traverse(i -> board.getSymbol(i, i))));
        ruleMap.get(key).add(new Rule<>(board -> traverse(i -> board.getSymbol(i, 2 - i))));
        ruleMap.get(key).add(new Rule<>(board -> {
            int countOfFilledCells = 0;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    // The draw check shares the same fixed-size assumption as the win checks.
                    if (board.getSymbol(j, i) != null) {
                        countOfFilledCells++;
                    }
                }
            }

            if (countOfFilledCells == 9) {
                return new GameState(true, "-");
            }
            return new GameState(false, "-");
        }));
    }

    // Keeping completion checks here gives rule evaluation one clear responsibility
    // and lets tests exercise it separately. The implementation remains specific to
    // Tic-Tac-Toe's 3x3 layout.
    public GameState getState(Board board) {
        if (board instanceof TikTokToeBoard) {
            TikTokToeBoard b = (TikTokToeBoard) board;

            for (Rule<TikTokToeBoard> r : ruleMap.get(TikTokToeBoard.class.getName())) {
                GameState gameState = r.condition.apply(b);
                if (gameState.isOver()) {
                    return gameState;
                }
            }

            return new GameState(false, "-");
        } else {
            throw new IllegalArgumentException();
        }
    }

    public GameInfo getInfo(Board board) {
        // This is an initial fork-information API. It explores copied positions,
        // but the search is not yet a reliable fork detector: candidate occupied
        // cells are not skipped, copies are not consistently based on the candidate
        // state, and the inspected winner should come from the simulated state.
        if (board instanceof TikTokToeBoard) {
            GameState gameState = getState(board);

            // Fork detection is conceptually: for a candidate move, check whether
            // the acting player could create multiple winning opportunities.
            // The example grid in earlier notes illustrated this uncertainty:
            // X - O / - O - / X - X
            String[] players = new String[] { "X", "O" };
            for (int index = 0; index < 2; index++) {
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        Board b = board.copy();
                        Player player = new Player(players[index]);
                        b.move(new Move(new Cell(i, j), player));
                        boolean canStillWins = false;
                        for (int k = 0; k < 3; k++) {
                            for (int l = 0; l < 3; l++) {
                                Board b1 = board.copy();
                                b1.move(new Move(new Cell(k, l), player.flip()));
                                if (gameState.getWinner().equals(player.flip().symbol())) {
                                    canStillWins = true;
                                    break;
                                }
                            }
                            if (canStillWins) {
                                break;
                            }
                        }
                        if (canStillWins) {
                            return new GameInfoBuilder().isOver(gameState.isOver()).winner(gameState.getWinner())
                                    .hasFork(true)
                                    .player(player.flip()).build();
                        }
                    }
                }
            }
            return new GameInfoBuilder().isOver(gameState.isOver()).winner(gameState.getWinner()).build();
        } else {
            throw new IllegalArgumentException();
        }
    }

    private GameState outerTraversal(BiFunction<Integer, Integer, String> next) {
        // Treat each row or column as a line, avoiding separate copies of the
        // same outer scan for each direction.
        GameState result = new GameState(false, "-");
        for (int i = 0; i < 3; i++) {
            final int ii = i;
            GameState traversal = traverse(j -> next.apply(ii, j));
            if (traversal.isOver()) {
                result = traversal;
                break;
            }
        }
        return result;
    }

    private GameState traverse(Function<Integer, String> traversal) {
        // A function supplies the cell for each position, so rows, columns, and
        // both diagonals can share one streak-checking implementation.
        GameState result = new GameState(false, "-");
        boolean possibleStreak = true;
        for (int j = 0; j < 3; j++) {
            if (traversal.apply(j) == null || !traversal.apply(0).equals(traversal.apply(j))) {
                possibleStreak = false;
                break;
            }
        }

        if (possibleStreak) {
            result = new GameState(possibleStreak, traversal.apply(0));
        }
        return result;
    }
}

class Rule<T extends Board> {
    // A rule wraps a board-specific predicate/evaluation function. This is a small
    // Strategy/Command-like function object, not a separately injected AI strategy.
    Function<T, GameState> condition;

    public Rule(Function<T, GameState> condition) {
        this.condition = condition;
    }
}