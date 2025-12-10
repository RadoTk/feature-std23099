package snake;

/** Directions du serpent + touche associée */
enum Direction {
    UP(-1, 0, 'w'),
    DOWN(1, 0, 's'),
    LEFT(0, -1, 'a'),
    RIGHT(0, 1, 'd');

    private final int deltaRow;
    private final int deltaColumn;
    private final char inputKey;

    Direction(int deltaRow, int deltaColumn, char inputKey) {
        this.deltaRow = deltaRow;
        this.deltaColumn = deltaColumn;
        this.inputKey = inputKey;
    }

    public int deltaRow() { return deltaRow; }
    public int deltaColumn() { return deltaColumn; }

    /** Direction opposée pour éviter les demi-tours */
    public Direction opposite() {
        return switch (this) {
            case UP -> DOWN;
            case DOWN -> UP;
            case LEFT -> RIGHT;
            case RIGHT -> LEFT;
        };
    }

    /** Convertit une touche clavier en direction */
    public static Direction fromInputKey(char key) {
        for (Direction d : values()) if (d.inputKey == key) return d;
        return null;
    }
}
