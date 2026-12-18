package main.java.api;

import java.util.function.BiFunction;
import java.util.function.Function;

import main.java.boards.TikTokToeBoard;
import main.java.game.Board;
import main.java.game.GameState;

public class RuleEngine {
    // Keeping completion checks here gives rule evaluation one clear responsibility
    // and lets tests exercise it separately. The implementation remains specific to
    // Tic-Tac-Toe's 3x3 layout.
    public GameState getState(Board board) {
        if (board instanceof TikTokToeBoard) {
            TikTokToeBoard board1 = (TikTokToeBoard) board;
            String firstCharacter = "-";
            // Reuse the same line-checking functions for rows and columns. The
            // coordinate mapping changes, while the streak rule stays in one place.
            GameState rowWin = outerTraversal((i, j) -> board1.getSymbol(i, j));
            if (rowWin.isOver()) {
                return rowWin;
            }

            GameState colWin = outerTraversal((i, j) -> board1.getSymbol(j, i));
            if (colWin.isOver()) {
                return colWin;
            }

            GameState diagWin = traverse(i -> board1.getSymbol(i, i));
            if (diagWin.isOver()) {
                return diagWin;
            }

            GameState revDiagWin = traverse(i -> board1.getSymbol(i, 2 - i));
            if (revDiagWin.isOver()) {
                return revDiagWin;
            }

            int countOfFilledCells = 0;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    // The draw check shares the same fixed-size assumption as the win checks.
                    if (board1.getSymbol(j, i) != null) {
                        countOfFilledCells++;
                    }
                }
            }

            if (countOfFilledCells == 9) {
                return new GameState(true, "-");
            }

            return new GameState(false, "-");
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
