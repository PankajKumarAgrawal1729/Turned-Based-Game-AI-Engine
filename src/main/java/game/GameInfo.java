package game;

public class GameInfo {
    // V8 adds richer state for fork analysis: a result may now carry whether a
    // fork was found and which player it concerns, in addition to completion data.
    // Accessors are intentionally not added here yet; the type is still evolving.
    private boolean isOver;
    private String winner;
    private boolean hasFork;
    private Player player;

    public GameInfo(GameState gameState, boolean hasFork, Player player) {
        isOver = gameState.isOver();
        winner = gameState.getWinner();
        this.hasFork = hasFork;
        this.player = player;
    }
}
