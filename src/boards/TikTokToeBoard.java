package boards;

import game.Board;
import game.Cell;

public class TikTokToeBoard extends Board {
    // V3 adds board access methods so code in another package can read and update
    // cells. The representation is still a mutable, fixed-size string array.
    String[][] cells = new String[3][3];

    public String getCell(int i, int j) {
        // Centralizing reads is a step toward encapsulation, but coordinates are not
        // checked and callers still need to understand this board's grid.
        return cells[i][j];
    }

    public void setCell(Cell cell, String symbol) {
        // A Cell gives the update a named coordinate, but this operation does not
        // check bounds, occupancy, or whether the symbol belongs to a player.
        cells[cell.getRow()][cell.getCol()] = symbol;
    }
}
