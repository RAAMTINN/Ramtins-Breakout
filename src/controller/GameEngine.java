package controller;

import model.Ball;
import model.Brick;
import model.GameState;
import model.Paddle;
import storage.FileScoreStorage;
import storage.HighScoreStorage;
import storage.InMemoryScoreStorage;
import util.Constants;
import view.BreakoutCanvas;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class GameEngine extends BreakoutCanvas {
    private Paddle paddle;
    private Ball ball;
    private List<Brick> bricks;

    private HighScoreStorage inMemoryStorage;
    private HighScoreStorage fileStorage;
    private HighScoreStorage activeStorage;
    private boolean usingFileStorage = false;

    private GameState gameState;
    private int lives;
    private int score;
    private boolean leftPressed = false;
    private boolean rightPressed = false;

    @Override
    public void init() {
        initCanvas();
        inMemoryStorage = new InMemoryScoreStorage();
        fileStorage = new FileScoreStorage();
        activeStorage = inMemoryStorage;

        paddle = new Paddle();
        ball = new Ball(paddle);
        bricks = new ArrayList<>();
        resetGame();

        createEntitiesView(paddle, ball, bricks, lives, score, activeStorage.loadHighScore(), getStorageModeLabel());
        addKeyListeners();
    }

    private void resetGame() {
        paddle.reset();
        ball.resetOnPaddle(paddle);
        bricks.clear();
        for (int r = 0; r < Constants.BRICK_ROWS; r++) {
            for (int c = 0; c < Constants.BRICK_COLS; c++) {
                bricks.add(new Brick(r, c));
            }
        }
        lives = Constants.INITIAL_LIVES;
        score = 0;
        gameState = GameState.READY;
    }

    private void toggleScoreStorage() {
        usingFileStorage = !usingFileStorage;
        activeStorage = usingFileStorage ? fileStorage : inMemoryStorage;
        activeStorage.saveHighScore(score);
    }

    private String getStorageModeLabel() {
        return usingFileStorage ? "File" : "Memory";
    }

    @Override
    public void run() {
        resizeToExactCanvas();
        while (true) {
            updateGame();
            render(paddle, ball, bricks, lives, score, activeStorage.loadHighScore(), getStorageModeLabel(), gameState);
            pause(Constants.TICK_DELAY_MS);
        }
    }

    private void updateGame() {
        if (gameState == GameState.READY || gameState == GameState.RUNNING) {
            if (leftPressed) {
                paddle.moveLeft();
            }
            if (rightPressed) {
                paddle.moveRight();
            }
        }

        if (gameState == GameState.READY) {
            ball.resetOnPaddle(paddle);
        } else if (gameState == GameState.RUNNING) {
            ball.move();
            checkCollisions();
        }
    }

    private void checkCollisions() {
        if (ball.getX() <= 0) {
            ball.setX(0);
            ball.reverseX();
        } else if (ball.getX() + ball.getDiameter() >= Constants.CANVAS_WIDTH) {
            ball.setX(Constants.CANVAS_WIDTH - ball.getDiameter());
            ball.reverseX();
        }

        if (ball.getY() <= Constants.HUD_HEIGHT) {
            ball.setY(Constants.HUD_HEIGHT);
            ball.reverseY();
        }

        if (ball.getVy() > 0 && isColliding(ball.getX(), ball.getY(), ball.getDiameter(), ball.getDiameter(),
                paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight())) {
            ball.bounceOffPaddle(paddle);
        }

        checkBrickCollisions();

        if (ball.getY() + ball.getDiameter() > Constants.CANVAS_HEIGHT) {
            lives--;
            if (lives > 0) {
                gameState = GameState.READY;
                ball.resetOnPaddle(paddle);
            } else {
                activeStorage.saveHighScore(score);
                gameState = GameState.GAME_OVER;
            }
        }
    }

    private void checkBrickCollisions() {
        double ballLeft = ball.getX();
        double ballRight = ballLeft + ball.getDiameter();
        double ballTop = ball.getY();
        double ballBottom = ballTop + ball.getDiameter();

        Brick bestBrick = null;
        double maxOverlapArea = 0;

        for (Brick brick : bricks) {
            if (brick.isDestroyed()) continue;

            double brickLeft = brick.getX();
            double brickRight = brickLeft + brick.getWidth();
            double brickTop = brick.getY();
            double brickBottom = brickTop + brick.getHeight();

            if (isColliding(ballLeft, ballTop, ball.getDiameter(), ball.getDiameter(),
                    brickLeft, brickTop, brick.getWidth(), brick.getHeight())) {

                double overlapX = Math.min(ballRight, brickRight) - Math.max(ballLeft, brickLeft);
                double overlapY = Math.min(ballBottom, brickBottom) - Math.max(ballTop, brickTop);
                double overlapArea = overlapX * overlapY;

                if (overlapArea > maxOverlapArea) {
                    maxOverlapArea = overlapArea;
                    bestBrick = brick;
                }
            }
        }

        if (bestBrick != null) {
            double brickLeft = bestBrick.getX();
            double brickRight = brickLeft + bestBrick.getWidth();
            double brickTop = bestBrick.getY();
            double brickBottom = brickTop + bestBrick.getHeight();

            double overlapLeft = ballRight - brickLeft;
            double overlapRight = brickRight - ballLeft;
            double overlapTop = ballBottom - brickTop;
            double overlapBottom = brickBottom - ballTop;

            double minOverlapX = Math.min(overlapLeft, overlapRight);
            double minOverlapY = Math.min(overlapTop, overlapBottom);

            if (minOverlapX < minOverlapY) {
                if (ballLeft < brickLeft) {
                    ball.setX(brickLeft - ball.getDiameter());
                } else {
                    ball.setX(brickRight);
                }
                ball.reverseX();
            } else {
                if (ballTop < brickTop) {
                    ball.setY(brickTop - ball.getDiameter());
                } else {
                    ball.setY(brickBottom);
                }
                ball.reverseY();
            }

            score += bestBrick.hit();
            activeStorage.saveHighScore(score);

            if (allBricksDestroyed()) {
                gameState = GameState.VICTORY;
            }
        }
    }

    private boolean allBricksDestroyed() {
        for (Brick brick : bricks) {
            if (!brick.isDestroyed()) return false;
        }
        return true;
    }

    private boolean isColliding(double x1, double y1, double w1, double h1,
                                double x2, double y2, double w2, double h2) {
        return x1 + w1 >= x2 && x1 <= x2 + w2 &&
                y1 + h1 >= y2 && y1 <= y2 + h2;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT) {
            leftPressed = true;
        } else if (code == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        } else if (code == KeyEvent.VK_SPACE && gameState == GameState.READY) {
            gameState = GameState.RUNNING;
            ball.launch();
        } else if (code == KeyEvent.VK_P) {
            if (gameState == GameState.RUNNING) {
                gameState = GameState.PAUSED;
            } else if (gameState == GameState.PAUSED) {
                gameState = GameState.RUNNING;
            }
        } else if (code == KeyEvent.VK_R) {
            resetGame();
        } else if (code == KeyEvent.VK_M) {
            toggleScoreStorage();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT) {
            leftPressed = false;
        } else if (code == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
    }

    public static void main(String[] args) {
        System.setProperty("sun.java2d.uiScale", "1.0");
        new GameEngine().start(args);
    }
}