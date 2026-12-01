package api;

import game.Board;
import game.GameResult;
import game.Move;
import game.Player;
import boards.TikTokToeBoard;

public class GameEngine {

    // V3 adds a first path for choosing a game, but the engine still names and
    // constructs each supported game's concrete board itself.
    public Board start(String type) {
        // A string switch is a simple start, but callers must know the engine's
        // accepted name and invalid or null values are not described clearly.
        if (type.equals("TikTokToe")) {
            return new TikTokToeBoard();
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void move(Board board, Player player, Move move) {
        // V3 connects a move to the board, but it does not yet validate the cell,
        // reject occupied positions, or manage turns.
        if (board instanceof TikTokToeBoard) {
            TikTokToeBoard board1 = (TikTokToeBoard) board;
            board1.setCell(move.getCell(), player.symbol());
        } else {
            throw new IllegalArgumentException();
        }
    }

    // Completion rules remain coupled to Tic-Tac-Toe, so a new game still requires
    // changing this engine rather than supplying its own rules.
    public GameResult isComplete(Board board) {
        if (board instanceof TikTokToeBoard) {
            TikTokToeBoard board1 = (TikTokToeBoard) board;
            String firstCharacter = "-";

            boolean rowComplete = true;
            for (int i = 0; i < 3; i++) {
                // The scan assumes every compared cell contains a value; an empty
                // position can cause a null dereference before a result is returned.
                rowComplete = true;
                firstCharacter = board1.getCell(i, 0);

                for (int j = 1; j < 3; j++) {
                    if (!board1.getCell(i, j).equals(firstCharacter)) {
                        rowComplete = false;
                        break;
                    }
                }
                if (rowComplete) {
                    return new GameResult(rowComplete, firstCharacter);
                }
            }

            boolean colComplete = true;
            for (int i = 0; i < 3; i++) {
                colComplete = true;
                firstCharacter = board1.getCell(0, i);

                for (int j = 1; j < 3; j++) {
                    if (!board1.getCell(j, i).equals(firstCharacter)) {
                        colComplete = false;
                        break;
                    }
                }
                if (colComplete) {
                    // This returns the row flag instead of colComplete, so a winning
                    // column may be reported as an unfinished game.
                    return new GameResult(rowComplete, firstCharacter);
                }
            }

            boolean diagComplete = true;
            for (int i = 0; i < 3; i++) {
                // Diagonal cells are also compared without checking that they are filled.
                firstCharacter = board1.getCell(0, 0);

                if (!board1.getCell(i, i).equals(firstCharacter)) {
                    diagComplete = false;
                    break;
                }
            }

            boolean revDiagComplete = true;
            for (int i = 0; i < 3; i++) {
                // The reverse diagonal has the same empty-cell risk as the main diagonal.
                firstCharacter = board1.getCell(0, 2);

                if (!board1.getCell(i, 2 - i).equals(firstCharacter)) {
                    revDiagComplete = false;
                    break;
                }
            }

            if (diagComplete || revDiagComplete) {
                return new GameResult(true, firstCharacter);
            }

            int countOfFilledCells = 0;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    // Fixed dimensions keep this check tied to Tic-Tac-Toe's 3x3 board.
                    if (board1.getCell(j, i) != null) {
                        countOfFilledCells++;
                    }
                }
            }

            if (countOfFilledCells == 9) {
                return new GameResult(true, "-");
            }

            return new GameResult(false, "-");
        }
        return new GameResult(false, "-");
    }
}
