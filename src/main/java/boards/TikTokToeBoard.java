package main.java.boards;

import main.java.game.Board;
import main.java.game.Cell;
import main.java.game.Move;

public class TikTokToeBoard implements Board {
    // The board owns its game state and implements the shared move operation.
    // Its fixed-size string array is simple, but moves are not validated.
    String[][] cells = new String[3][3];

    public String getSymbol(int i, int j) {
        // Centralizing reads is a step toward encapsulation, but coordinates are not
        // checked and callers still need to understand this board's grid.
        return cells[i][j];
    }

    public void setCell(Cell cell, String symbol) {
        // A named coordinate makes the update explicit, but this operation does not
        // check bounds, occupancy, or whether the symbol belongs to a valid player.
        if (cells[cell.getRow()][cell.getCol()] == null)
            cells[cell.getRow()][cell.getCol()] = symbol;
        else 
            throw new IllegalArgumentException();
    }

    @Override
    public String toString() {
        // Rendering makes the state visible to the console and tests, though empty
        // cells currently appear as the string "null".
        String result = "";

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result += cells[i][j] + " |";
            }
            result += "\n";
        }

        return result;
    }

    @Override
    public void move(Move move) {
        // The board translates a complete move into its own storage representation.
        setCell(move.getSymbol(), move.getPlayer().symbol());
    }

    @Override
    public TikTokToeBoard copy() {
        // This concrete copy supports Prototype-style what-if analysis in AIEngine:
        // copy each row so candidate moves cannot change the original board.
        TikTokToeBoard tikTokToeBoard = new TikTokToeBoard();
        for (int i = 0; i < 3; i++) {
            System.arraycopy(cells[i], 0, tikTokToeBoard.cells[i], 0, 3);
        }
        return tikTokToeBoard;
    }
}
