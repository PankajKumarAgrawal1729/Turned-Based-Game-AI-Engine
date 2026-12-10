package game;

public class Move {
    // V4 fixes the V3 design by giving each Move constructor a Cell. The field is
    // still static, however, so shared state remains even though Move now also
    // offers instance-style construction. It should eventually be an instance field.
    private static Cell cell;
    

    public Move(Cell cell) {
        // Constructor assignment makes the latest move's coordinate available, but
        // static storage means moves can overwrite one another.
        this.cell = cell;
    }


    public static Cell getCell() {
        return cell;
    }
}