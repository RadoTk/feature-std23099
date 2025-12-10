package snake;

/** Position immuable sur la grille */
record Position(int row, int column) {

    /** Nouvelle position après déplacement */
    public Position move(Direction direction) {
        return new Position(
            row + direction.deltaRow(),
            column + direction.deltaColumn()
        );
    }
}
