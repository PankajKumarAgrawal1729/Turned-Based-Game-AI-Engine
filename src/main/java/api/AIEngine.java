package main.java.api;

import main.java.api.RuleEngine;
import main.java.boards.TikTokToeBoard;
import main.java.game.Board;
import main.java.game.Cell;
import main.java.game.Move;
import main.java.game.Player;

public class AIEngine {

    public Move suggestMove(Player computer, Board board) {
        // V6 adds tactical checks after the opening moves. AI decisions remain
        // separate from move execution, but the concrete board check limits reuse.
        if (board instanceof TikTokToeBoard) {
            TikTokToeBoard board1 = (TikTokToeBoard) board;
            Move suggestion;
            int threshold = 3;
            if (countMoves(board1) < threshold) {
                suggestion = getBasicMove(computer, board1);
            } else {
                suggestion = getSmartMove(computer, board1);
            }
            if (suggestion != null)
                return suggestion;
            throw new IllegalStateException();
        } else {
            throw new IllegalArgumentException();
        }
    }

    private Move getBasicMove(Player computer, TikTokToeBoard board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // This deterministic fallback chooses the first available cell;
                // fixed dimensions tie it to the current Tic-Tac-Toe board.
                if (board.getSymbol(i, j) == null) {
                    return new Move(new Cell(i, j), computer);
                }
            }
        }
        return null;
    }

    private Move getSmartMove(Player player, TikTokToeBoard board) {
        // Copying lets the AI explore a candidate without mutating the live game.
        // This is Prototype-style use of copy(), not yet a general prototype registry.
        RuleEngine ruleEngine = new RuleEngine();

        // Prefer an immediate winning move by applying each candidate to a copy.
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board.getSymbol(i, j) == null) {
                    Move move = new Move(new Cell(i, j), player);
                    TikTokToeBoard boardCopy = board.copy();
                    boardCopy.move(move);
                    if(ruleEngine.getState(boardCopy).isOver()) {
                        return move;
                    }
                }
            }
        }

        // If no win is available, simulate the opponent's mark and block a win.
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board.getSymbol(i, j) == null) {
                    Move move = new Move(new Cell(i, j), player.flip());
                    TikTokToeBoard boardCopy = board.copy();
                    boardCopy.move(move);
                    if(ruleEngine.getState(boardCopy).isOver()) {
                        return new Move(new Cell(i, j), player);
                    }
                }
            }
        }

        return getBasicMove(player, board);
    }

    // This helper is private because it only supports this AI's move-count policy.
    private int countMoves(TikTokToeBoard board) {
        int count = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board.getSymbol(i, j) != null) {
                    count++;
                }
            }
        }
        return count;
    }
}
