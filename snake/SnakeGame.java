package snake;

import java.io.IOException;

/** Gère la boucle de jeu et les règles */
class SnakeGame {

    private static final int BOARD_HEIGHT = 20;
    private static final int BOARD_WIDTH = 40;
    private static final int FRAME_DELAY_MS = 120;

    private static final char SNAKE_CHAR = '#';
    private static final char FOOD_CHAR = '*';
    private static final char WALL_CHAR = 'X';
    private static final char EMPTY_CHAR = ' ';

    private static final String CLEAR = "\033[H\033[2J";

    private final GameBoard board;
    private final Snake snake;

    private Position foodPosition;
    private int score;
    private boolean isGameOver;

    public SnakeGame() {
        board = new GameBoard(BOARD_HEIGHT, BOARD_WIDTH);
        snake = new Snake(new Position(10, 10), Direction.RIGHT);
        foodPosition = board.randomPlayablePosition();
        score = 0;
        isGameOver = false;
    }

    /** Lecture clavier */
    private void handleInput() throws IOException {
        if (System.in.available() > 0) {
            Direction dir = Direction.fromInputKey((char) System.in.read());
            snake.changeDirection(dir);
        }
    }

    /** Mise à jour de l'état du jeu */
    private void update() {
        Position nextHead = snake.getHead().move(snake.getCurrentDirection());

        if (!board.isInsidePlayableArea(nextHead) || snake.contains(nextHead)) {
            isGameOver = true;
            return;
        }

        boolean ateFood = nextHead.equals(foodPosition);
        if (ateFood) {
            score++;
            foodPosition = generateFood();
        }

        snake.move(ateFood);
    }

    private Position generateFood() {
        Position pos;
        do pos = board.randomPlayablePosition();
        while (snake.contains(pos));
        return pos;
    }

    /** Affichage simple */
    private void render() {
        StringBuilder frame = new StringBuilder();

        for (int row = 0; row < board.boardHeight(); row++) {
            for (int col = 0; col < board.boardWidth(); col++) {
                Position cell = new Position(row, col);
                char c =
                    cell.equals(foodPosition) ? FOOD_CHAR :
                    snake.contains(cell)     ? SNAKE_CHAR :
                    board.isWall(cell)       ? WALL_CHAR :
                                               EMPTY_CHAR;
                frame.append(c);
            }
            frame.append('\n');
        }

        System.out.print(CLEAR);
        System.out.flush();
        System.out.println(frame);
        System.out.println("Score: " + score);
    }

    /** Boucle principale */
    public void run() throws Exception {
        while (!isGameOver) {
            handleInput();
            update();
            render();
            Thread.sleep(FRAME_DELAY_MS);
        }
        System.out.println("GAME OVER - SCORE = " + score);
    }
}
