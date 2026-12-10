package api;

import game.Board;
import game.Cell;
import game.GameResult;
import game.Move;
import game.Player;
import boards.TikTokToeBoard;

public class GameEngine {

    // V4 keeps game construction simple: choosing a game still means comparing a
    // string and constructing that game's concrete board here.
    public Board start(String type) {
        // A string-based registry is an improvement over V1/V2, but callers still
        // must know the accepted name and invalid values are not well described.
        if (type.equals("TikTokToe")) {
            return new TikTokToeBoard();
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void move(Board board, Player player, Move move) {
        // V4 can apply a move and now receives an instance-specific Cell from Move.
        // It still does not validate bounds, occupied cells, player turns, or symbols.
        if (board instanceof TikTokToeBoard) {
            TikTokToeBoard board1 = (TikTokToeBoard) board;
            board1.setCell(move.getCell(), player.symbol());
        } else {
            throw new IllegalArgumentException();
        }
    }

    // V4's completion and AI behavior remain coupled to Tic-Tac-Toe, so a new
    // game would still require engine-specific branches and fixed 3x3 assumptions.
    public GameResult isComplete(Board board) {
        if (board instanceof TikTokToeBoard) {
            TikTokToeBoard board1 = (TikTokToeBoard) board;
            String firstCharacter = "-";

            boolean rowComplete = true;
            for (int i = 0; i < 3; i++) {
                // The scan assumes every compared cell contains a value; an empty
                // position can cause a null dereference before a result is returned.
                firstCharacter = board1.getCell(i, 0);
                rowComplete = firstCharacter != null;

                if (firstCharacter != null) {
                    for (int j = 1; j < 3; j++) {
                        if (!firstCharacter.equals(board1.getCell(i, j))) {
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
                return new GameResult(rowComplete, firstCharacter);
            }

            boolean colComplete = true;
            for (int i = 0; i < 3; i++) {
                firstCharacter = board1.getCell(0, i);
                colComplete = firstCharacter != null;

                if (firstCharacter != null) {
                    for (int j = 1; j < 3; j++) {
                        if (!firstCharacter.equals(board1.getCell(j, i))) {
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
                // V4 returns colComplete directly, keeping the column result tied
                // to the column scan rather than the earlier row flag.
                return new GameResult(colComplete, firstCharacter);
            }

            firstCharacter = board1.getCell(0, 0);
            boolean diagComplete = firstCharacter != null;
            for (int i = 0; i < 3; i++) {
                // Diagonal cells are also compared without checking that they are filled.

                if (firstCharacter != null && !firstCharacter.equals(board1.getCell(i, i))) {
                    diagComplete = false;
                    break;
                }
            }

            if (diagComplete) {
                return new GameResult(true, firstCharacter);
            }

            firstCharacter = board1.getCell(0, 2);
            boolean revDiagComplete = firstCharacter != null;
            for (int i = 0; i < 3; i++) {
                // V4 handles null values more safely, but both diagonal rules still
                // use fixed positions and cannot be reused by another board shape.
                if (firstCharacter != null && !firstCharacter.equals(board1.getCell(i, 2 - i))) {
                    revDiagComplete = false;
                    break;
                }
            }

            if (revDiagComplete) {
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

    public Move suggestMove(Player computer, Board board) {
        // V4 introduces the first AI hook. It is intentionally a basic rule:
        // scan row-major order and return the first empty Tic-Tac-Toe cell.
        if (board instanceof TikTokToeBoard) {
            TikTokToeBoard board1 = (TikTokToeBoard) board;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    // Fixed dimensions keep this check tied to Tic-Tac-Toe's 3x3 board.
                    if (board1.getCell(i, j) == null) {
                        return new Move(new Cell(i, j));
                    }
                }
            }
            throw new IllegalStateException();
        } else {
            throw new IllegalArgumentException();
        }
    }
}
