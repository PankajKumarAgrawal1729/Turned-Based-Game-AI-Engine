package main.java.api;

import main.java.boards.TikTokToeBoard;
import main.java.game.Board;
import main.java.game.Move;

public class GameEngine {

    // Game creation and move dispatch are separated from rule evaluation and AI.
    // This is an SRP-oriented step, though game selection still depends on a concrete
    // board type and name.
    public Board start(String type) {
        // This is a simple factory-like conditional, not a configurable Factory
        // Method or registry; adding games still requires editing this method.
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
