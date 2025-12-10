package snake;

import java.util.Random;

/** Gère la taille du plateau et les limites */
record GameBoard(int boardHeight, int boardWidth) {

    /** Position jouable (pas un mur) */
    public boolean isInsidePlayableArea(Position position) {
        return position.row() > 0
            && position.row() < boardHeight - 1
            && position.column() > 0
            && position.column() < boardWidth - 1;
    }

    /** Cases des murs */
    public boolean isWall(Position position) {
        return position.row() == 0
            || position.row() == boardHeight - 1
            || position.column() == 0
            || position.column() == boardWidth - 1;
    }

    /** Position aléatoire hors mur */
    public Position randomPlayablePosition() {
        var rng = new Random();
        return new Position(
            rng.nextInt(boardHeight - 2) + 1,
            rng.nextInt(boardWidth - 2) + 1
        );
    }
}
