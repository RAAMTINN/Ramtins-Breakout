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
    private boolean leftPressed = false;
    private boolean rightPressed = false;

    @Override
    public void init() {
        initCanvas();
        paddle = new Paddle();
        ball = new Ball(paddle);
        gameState = GameState.READY;

        createEntitiesView(paddle, ball);
        addKeyListeners();
    }

    @Override
    public void run() {
        while (true) {
            updateGame();
            render(paddle, ball);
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
            checkWallCollisions();
        }
    }

    private void checkWallCollisions() {
        if (ball.getX() <= 0) {
            ball.setX(0);
            ball.reverseX();
        }
        if (ball.getX() + ball.getDiameter() >= Constants.CANVAS_WIDTH) {
            ball.setX(Constants.CANVAS_WIDTH - ball.getDiameter());
            ball.reverseX();
        }
        if (ball.getY() <= Constants.HUD_HEIGHT) {
            ball.setY(Constants.HUD_HEIGHT);
            ball.reverseY();
        }
        if (ball.getY() + ball.getDiameter() >= Constants.CANVAS_HEIGHT) {
            gameState = GameState.READY;
            ball.resetOnPaddle(paddle);
        }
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