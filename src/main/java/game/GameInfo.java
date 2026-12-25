package game;

public class GameInfo {
    // V8 adds richer state for fork analysis: completion, fork presence, and the
    // related player can travel together. Accessors/typed outcomes remain future work.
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
