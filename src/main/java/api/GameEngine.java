package main.java.api;

import main.java.boards.TikTokToeBoard;
import main.java.game.Board;
import main.java.game.Move;

public class GameEngine {

    // The engine owns game creation and move dispatch. Separating these operations
    // from rules and AI clarifies responsibilities, though game selection remains
    // tied to a concrete type and name.
    public Board start(String type) {
        // A string-based choice is easy to follow for one game, but a factory or
        // registry would avoid hard-coding every new game into this method.
        if (type.equals("TikTokToe")) {
            return new TikTokToeBoard();
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void move(Board board, Move move) {
        // Delegating placement to Board.move() keeps the engine from knowing how a
        // specific board stores or updates cells.
        if (board instanceof TikTokToeBoard) {
            board.move(move);
        } else {
            throw new IllegalArgumentException();
        }
    }
}
