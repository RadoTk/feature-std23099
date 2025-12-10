package snake;

import java.util.Deque;
import java.util.LinkedList;

/** Modélise le serpent et ses déplacements */
class Snake {

    private final Deque<Position> segments;
    private Direction currentDirection;

    public Snake(Position startingPosition, Direction initialDirection) {
        this.segments = new LinkedList<>();
        this.currentDirection = initialDirection;

        // 3 segments alignés derrière la tête
        segments.add(startingPosition);
        segments.add(startingPosition.move(initialDirection.opposite()));
        segments.add(startingPosition.move(initialDirection.opposite()).move(initialDirection.opposite()));
    }

    public Position getHead() { return segments.getFirst(); }
    public Direction getCurrentDirection() { return currentDirection; }
    public Deque<Position> getSegments() { return segments; }

    /** Empêche un demi-tour */
    public void changeDirection(Direction newDirection) {
        if (newDirection != null && newDirection != currentDirection.opposite()) {
            this.currentDirection = newDirection;
        }
    }

    /** Déplace le serpent (+1 segment si grow=true) */
    public void move(boolean grow) {
        segments.addFirst(getHead().move(currentDirection));
        if (!grow) segments.removeLast();
    }

    /** Collision avec un segment du serpent */
    public boolean contains(Position position) {
        return segments.contains(position);
    }
}
