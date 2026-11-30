package controller;

import model.Ball;
import model.GameState;
import model.Paddle;
import util.Constants;
import view.BreakoutCanvas;

import java.awt.event.KeyEvent;

public class GameEngine extends BreakoutCanvas {
    private Paddle paddle;
    private Ball ball;
    private GameState gameState;
    private int lives;
    private boolean leftPressed = false;
    private boolean rightPressed = false;

    @Override
    public void init() {
        initCanvas();
        paddle = new Paddle();
        ball = new Ball(paddle);
        lives = Constants.INITIAL_LIVES;
        gameState = GameState.READY;

        createEntitiesView(paddle, ball, lives);
        addKeyListeners();
    }

    @Override
    public void run() {
        resizeToExactCanvas();
        while (true) {
            updateGame();
            render(paddle, ball, lives);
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

        if (ball.getVy() > 0 && isCollidingWithPaddle()) {
            ball.bounceOffPaddle(paddle);
        }

        if (ball.getY() + ball.getDiameter() > Constants.CANVAS_HEIGHT) {
            lives--;
            if (lives > 0) {
                gameState = GameState.READY;
                ball.resetOnPaddle(paddle);
            } else {
                gameState = GameState.GAME_OVER;
            }
        }
    }

    private boolean isCollidingWithPaddle() {
        return ball.getX() + ball.getDiameter() >= paddle.getX() &&
                ball.getX() <= paddle.getX() + paddle.getWidth() &&
                ball.getY() + ball.getDiameter() >= paddle.getY() &&
                ball.getY() <= paddle.getY() + paddle.getHeight();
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
        new GameEngine().start(args);
    }
}