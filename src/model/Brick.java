package model;

import util.Constants;

public class Brick {
    private final double x;
    private final double y;
    private final int width;
    private final int height;
    private final int row;
    private boolean destroyed;

    public Brick(int row, int col) {
        this.row = row;
        this.width = Constants.BRICK_WIDTH;
        this.height = Constants.BRICK_HEIGHT;
        this.x = Constants.BRICK_OFFSET_X + col * Constants.BRICK_STEP_X;
        this.y = Constants.BRICK_OFFSET_Y + row * Constants.BRICK_STEP_Y;
        this.destroyed = false;
    }

    public int hit() {
        if (!destroyed) {
            destroyed = true;
            return Constants.BRICK_POINTS;
        }
        return 0;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getRow() { return row; }
    public boolean isDestroyed() { return destroyed; }
}