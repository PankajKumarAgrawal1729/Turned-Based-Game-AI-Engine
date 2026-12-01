package game;

public class Move {
    // V3 introduces a Cell concept for positions, but this static field is shared
    // across every Move and is never initialized by the current class.
    // A move should eventually own its own position so separate turns cannot
    // accidentally share or omit move data.
    private static Cell cell;

    public static Cell getCell() {
        return cell;
    }
}