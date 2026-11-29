package model;

import util.Constants;

public class Ball {
    private double x;
    private double y;
    private double vx;
    private double vy;
    private final int radius;
    private final int diameter;

    public Ball(Paddle paddle) {
        this.radius = Constants.BALL_RADIUS;
        this.diameter = Constants.BALL_DIAMETER;
        resetOnPaddle(paddle);
    }

    public void resetOnPaddle(Paddle paddle) {
        this.x = paddle.getX() + (paddle.getWidth() / 2.0) - radius;
        this.y = paddle.getY() - diameter;
        this.vx = 0;
        this.vy = 0;
    }

    public void launch() {
        double angle = Math.toRadians(30.0);
        this.vx = Constants.BALL_BASE_SPEED * Math.sin(angle);
        this.vy = -Constants.BALL_BASE_SPEED * Math.cos(angle);
    }

    public void move() {
        x += vx;
        y += vy;
    }

    public void reverseX() {
        vx = -vx;
    }

    public void reverseY() {
        vy = -vy;
    }

    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
    public void setVx(double vx) { this.vx = vx; }
    public void setVy(double vy) { this.vy = vy; }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getVx() { return vx; }
    public double getVy() { return vy; }
    public int getRadius() { return radius; }
    public int getDiameter() { return diameter; }
}