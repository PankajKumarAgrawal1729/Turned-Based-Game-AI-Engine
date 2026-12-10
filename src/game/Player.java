package game;

public class Player {
    // V4 uses Player as a thin mark holder: App creates X and O, and the engine
    // places those symbols. Identity and human/AI strategy remain separate concerns
    // that are not modeled in the player itself.
    private String playerSymbol;

    public Player(String playerSymbol) {
        this.playerSymbol = playerSymbol;
    }

    public String symbol() {
        return playerSymbol;
    }
}
