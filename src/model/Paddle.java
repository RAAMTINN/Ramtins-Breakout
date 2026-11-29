package model;

import util.Constants;

public class Paddle {
    private double x;
    private final double y;
    private final int width;
    private final int height;
    private final int speed;

    public Paddle() {
        this.width = Constants.PADDLE_WIDTH;
        this.height = Constants.PADDLE_HEIGHT;
        this.x = Constants.PADDLE_START_X;
        this.y = Constants.PADDLE_Y;
        this.speed = Constants.PADDLE_SPEED;
    }

    public void moveLeft() {
        x = Math.max(0, x - speed);
    }

    public void moveRight() {
        x = Math.min(Constants.PADDLE_MAX_X, x + speed);
    }

    public void reset() {
        this.x = Constants.PADDLE_START_X;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}