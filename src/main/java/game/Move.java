package main.java.game;

public class Move {
    // A move packages its coordinate and acting player so the engine and board can
    // pass one meaningful action object. Legality still belongs to another layer.
    private Cell cell;
    private Player player;

    public Move(Cell cell, Player player) {
        // Keeping both facts together makes a move descriptive and reusable.
        this.cell = cell;
        this.player = player;
    }

    public Cell getSymbol() {
        return cell;
    }

    public Player getPlayer() {
        return player;
    }
}
