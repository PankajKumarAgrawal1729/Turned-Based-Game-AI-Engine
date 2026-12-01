package api;

import game.Board;
import game.GameResult;
import game.Move;
import game.Player;
import boards.TikTokToeBoard;

public class GameEngine {

    // V2 moves engine logic into the api package, but game setup, move handling, and
    // game-specific end-state rules are still combined in this class.
    public Board start() {
        // The engine is not yet configurable by game, and this returns the generic
        // Board rather than constructing a TikTokToeBoard.
        return new Board();
    }

    public void move(Board board, Player player, Move move) {
        // Move application, validation, and turn progression are not implemented yet.
    }

    // The engine depends directly on one concrete game's board and rules, so adding
    // another game still requires changing this method.
    public GameResult isComplete(Board board) {
        if (board instanceof TikTokToeBoard) {
            TikTokToeBoard board1 = (TikTokToeBoard) board;
            String firstCharacter = "-";

            boolean rowComplete = true;
            for (int i = 0; i < 3; i++) {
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
                    // This returns the row flag instead of colComplete. Since rowComplete
                    // may have been reset by the row scan, the result can be incorrect.
                    return new GameResult(rowComplete, firstCharacter);
                }
            }

            boolean diagComplete = true;
            for (int i = 0; i < 3; i++) {
                // Empty cells are not excluded before comparing diagonal values.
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
