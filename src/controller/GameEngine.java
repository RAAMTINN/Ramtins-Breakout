package controller;

import model.Paddle;
import util.Constants;
import view.BreakoutCanvas;

import java.awt.event.KeyEvent;

public class GameEngine extends BreakoutCanvas {
    private Paddle paddle;
    private boolean leftPressed = false;
    private boolean rightPressed = false;

    @Override
    public void init() {
        initCanvas();
        paddle = new Paddle();
        createPaddleView(paddle);
        addKeyListeners();
    }

    @Override
    public void run() {
        while (true) {
            updateGame();
            render(paddle);
            pause(Constants.TICK_DELAY_MS);
        }
    }

    private void updateGame() {
        if (leftPressed) {
            paddle.moveLeft();
        }
        if (rightPressed) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            leftPressed = true;
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            leftPressed = false;
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
    }

    public static void main(String[] args) {
        new GameEngine().start(args);
    }
}