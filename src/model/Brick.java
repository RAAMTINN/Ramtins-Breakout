package model;

import util.Constants;

public class Brick {
    private final double x;
    private final double y;
    private final int width;
    private final int height;
    private final int row;
    private final int maxHitPoints;
    private int hitPoints;

    public Brick(int row, int col) {
        this.row = row;
        this.width = Constants.BRICK_WIDTH;
        this.height = Constants.BRICK_HEIGHT;
        this.x = Constants.BRICK_OFFSET_X + col * Constants.BRICK_STEP_X;
        this.y = Constants.BRICK_OFFSET_Y + row * Constants.BRICK_STEP_Y;

        this.maxHitPoints = (row == 0) ? 2 : 1;
        this.hitPoints = this.maxHitPoints;
    }

    public int hit() {
        if (hitPoints > 0) {
            hitPoints--;
            if (hitPoints == 0) {
                return Constants.BRICK_POINTS;
            }
        }
        return 0;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getRow() { return row; }
    public int getHitPoints() { return hitPoints; }
    public boolean isDamaged() { return hitPoints > 0 && hitPoints < maxHitPoints; }
    public boolean isDestroyed() { return hitPoints <= 0; }
}