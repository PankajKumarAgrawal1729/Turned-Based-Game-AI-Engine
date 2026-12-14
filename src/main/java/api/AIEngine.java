package main.java.api;

import main.java.boards.TikTokToeBoard;
import main.java.game.Board;
import main.java.game.Cell;
import main.java.game.Move;
import main.java.game.Player;

public class AIEngine {

    public Move suggestMove(Player computer, Board board) {
        // AI decision-making is separate from move execution. This baseline strategy
        // scans row-major order and returns the first empty cell, making it predictable
        // for the gameplay tests but not strategically strong.
        if (board instanceof TikTokToeBoard) {
            TikTokToeBoard board1 = (TikTokToeBoard) board;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    // Fixed dimensions tie this strategy to a 3x3 Tic-Tac-Toe board.
                    if (board1.getCell(i, j) == null) {
                        return new Move(new Cell(i, j), computer);
                    }
                }
            }
            throw new IllegalStateException();
        } else {
            throw new IllegalArgumentException();
        }
    }
}
