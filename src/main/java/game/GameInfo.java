package game;

public class GameInfo {
    // GameInfo carries completion, fork presence, related player, and move-count
    // metadata together. Accessors and typed outcomes remain future work.
    private boolean isOver;
    private String winner;
    private boolean hasFork;
    private Player player;
    private int numberOfMoves;

    public GameInfo(boolean isOver, String winner, boolean hasFork, Player player, int numberOfMoves) {
        this.isOver = isOver;
        this.winner = winner;
        this.hasFork = hasFork;
        this.player = player;
        this.numberOfMoves = numberOfMoves;
    }
}