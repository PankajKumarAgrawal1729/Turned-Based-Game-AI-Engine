package game;

public class Player {
    // V3 gives a player a symbol so the engine can place that mark on the board.
    // Player identity, turn ownership, and human-versus-AI behavior remain future work.
    private String playerSymbol;

    public Player(String playerSymbol) {
        this.playerSymbol = playerSymbol;
    }

    public String symbol() {
        return playerSymbol;
    }
}
