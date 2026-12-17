package main.java.api;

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

            boolean rowComplete = true;
            for (int i = 0; i < 3; i++) {
                // A missing first cell marks this row as incomplete; only a non-null
                // starting mark is compared with the remaining cells.
                firstCharacter = board1.getSymbol(i, 0);
                rowComplete = firstCharacter != null;

                if (firstCharacter != null) {
                    for (int j = 1; j < 3; j++) {
                        if (!firstCharacter.equals(board1.getSymbol(i, j))) {
                            rowComplete = false;
                            break;
                        }
                    }
                }
                if (rowComplete) {
                    break;
                }
            }
            if (rowComplete) {
                return new GameState(rowComplete, firstCharacter);
            }

            boolean colComplete = true;
            for (int i = 0; i < 3; i++) {
                firstCharacter = board1.getSymbol(0, i);
                colComplete = firstCharacter != null;

                if (firstCharacter != null) {
                    for (int j = 1; j < 3; j++) {
                        if (!firstCharacter.equals(board1.getSymbol(j, i))) {
                            colComplete = false;
                            break;
                        }
                    }
                }
                if (colComplete) {
                    break;
                }
            }
            if (colComplete) {
                // Use the column's own result so a previous row scan cannot affect it.
                return new GameState(colComplete, firstCharacter);
            }

            firstCharacter = board1.getSymbol(0, 0);
            boolean diagComplete = firstCharacter != null;
            for (int i = 0; i < 3; i++) {
                // A non-null starting mark is required; comparing it to null safely
                // makes an incomplete diagonal fail to match.
                if (firstCharacter != null && !firstCharacter.equals(board1.getSymbol(i, i))) {
                    diagComplete = false;
                    break;
                }
            }

            if (diagComplete) {
                return new GameState(true, firstCharacter);
            }

            firstCharacter = board1.getSymbol(0, 2);
            boolean revDiagComplete = firstCharacter != null;
            for (int i = 0; i < 3; i++) {
                // The fixed reverse-diagonal coordinates are specific to this board size.
                if (firstCharacter != null && !firstCharacter.equals(board1.getSymbol(i, 2 - i))) {
                    revDiagComplete = false;
                    break;
                }
            }

            if (revDiagComplete) {
                return new GameState(true, firstCharacter);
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
        }
        return new GameState(false, "-");
    }
}
