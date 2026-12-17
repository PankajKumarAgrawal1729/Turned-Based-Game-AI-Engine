package main.java.game;

public class Player {
    // A symbol lets a move identify which mark to place. Player identity and the
    // distinction between a human and an AI strategy are not modeled yet.
    private String playerSymbol;

    public Player(String playerSymbol) {
        this.playerSymbol = playerSymbol;
    }

    public String symbol() {
        return playerSymbol;
    }

    public Player flip() {
        return new Player(playerSymbol.equals("X") ? "O" : "X");
    }
}
